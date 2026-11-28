package com.wangzan101.mika.core.assembly;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Android 13+ Scoped Storage & MediaStore fallback for search_device_files and
 * copy_device_file (#20), avoiding raw /storage/emulated/0 SecurityException crashes.
 */
public final class DeviceFileStorageCompat {
    public static final class MediaEntry {
        public final Uri uri;
        public final String displayName;
        public final String relativePath;
        public final long size;

        public MediaEntry(Uri uri, String displayName, String relativePath, long size) {
            this.uri = uri;
            this.displayName = displayName;
            this.relativePath = relativePath;
            this.size = size;
        }
    }

    private DeviceFileStorageCompat() {
    }

    public static List<MediaEntry> queryExternalFiles(Context context, String nameSubstring, int maxResults) {
        return searchMediaStore(context, nameSubstring, maxResults);
    }

    public static List<MediaEntry> searchMediaStore(Context context, String nameSubstring, int maxResults) {
        List<MediaEntry> results = new ArrayList<>();
        if (context == null || maxResults <= 0) {
            return results;
        }
        Uri collection = Build.VERSION.SDK_INT >= 29
                ? MediaStore.Files.getContentUri(MediaStore.VOLUME_EXTERNAL)
                : MediaStore.Files.getContentUri("external");
        String[] projection = new String[]{
                MediaStore.Files.FileColumns._ID,
                MediaStore.Files.FileColumns.DISPLAY_NAME,
                MediaStore.Files.FileColumns.SIZE,
                Build.VERSION.SDK_INT >= 29 ? MediaStore.Files.FileColumns.RELATIVE_PATH : MediaStore.Files.FileColumns.DATA
        };
        String selection = nameSubstring != null && !nameSubstring.isBlank()
                ? MediaStore.Files.FileColumns.DISPLAY_NAME + " LIKE ?"
                : null;
        String[] selectionArgs = selection != null ? new String[]{"%" + nameSubstring.trim() + "%"} : null;

        try (Cursor c = context.getContentResolver().query(collection, projection, selection, selectionArgs, null)) {
            if (c == null) {
                return results;
            }
            int idCol = c.getColumnIndexOrThrow(MediaStore.Files.FileColumns._ID);
            int nameCol = c.getColumnIndexOrThrow(MediaStore.Files.FileColumns.DISPLAY_NAME);
            int sizeCol = c.getColumnIndexOrThrow(MediaStore.Files.FileColumns.SIZE);
            int pathCol = c.getColumnIndex(Build.VERSION.SDK_INT >= 29 ? MediaStore.Files.FileColumns.RELATIVE_PATH : MediaStore.Files.FileColumns.DATA);
            while (c.moveToNext() && results.size() < maxResults) {
                long id = c.getLong(idCol);
                Uri itemUri = Uri.withAppendedPath(collection, String.valueOf(id));
                String name = c.getString(nameCol);
                long size = c.getLong(sizeCol);
                String relPath = pathCol >= 0 ? c.getString(pathCol) : "";
                results.add(new MediaEntry(itemUri, name == null ? "" : name, relPath == null ? "" : relPath, size));
            }
        } catch (SecurityException ignored) {
            // Gracefully return empty list instead of crashing the agent loop
        }
        return results;
    }

    public static boolean copyUriToWorkspace(Context context, Uri sourceUri, File destFile) throws IOException {
        if (context == null || sourceUri == null || destFile == null) {
            return false;
        }
        ContentResolver resolver = context.getContentResolver();
        try (InputStream in = resolver.openInputStream(sourceUri);
             FileOutputStream out = new FileOutputStream(destFile)) {
            if (in == null) {
                return false;
            }
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
            out.flush();
            return true;
        } catch (SecurityException e) {
            throw new IOException("Storage permission required to read " + sourceUri, e);
        }
    }
}
