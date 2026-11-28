package com.wangzan101.mika.cap.web;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Publishes completed browser downloads from private app cache to Android public
 * Downloads storage using MediaStore.Downloads on API 29+ and legacy public
 * DIRECTORY_DOWNLOADS on API < 29 (#18).
 */
public final class MediaStoreDownloadPublisher {
    private MediaStoreDownloadPublisher() {
    }

    public static Uri publishToPublicDownloads(Context context, File cachedFile, String displayName, String mimeType) throws IOException {
        if (context == null || cachedFile == null || !cachedFile.isFile()) {
            throw new IllegalArgumentException("Cached download file does not exist");
        }
        String safeName = (displayName == null || displayName.isBlank()) ? cachedFile.getName() : displayName.trim();
        String safeMime = (mimeType == null || mimeType.isBlank()) ? "application/octet-stream" : mimeType.trim();

        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver resolver = context.getContentResolver();
            ContentValues values = new ContentValues();
            values.put(MediaStore.Downloads.DISPLAY_NAME, safeName);
            values.put(MediaStore.Downloads.MIME_TYPE, safeMime);
            values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/Saux");
            values.put(MediaStore.Downloads.IS_PENDING, 1);

            Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                throw new IOException("Failed to create MediaStore.Downloads entry for " + safeName);
            }
            try (FileInputStream in = new FileInputStream(cachedFile);
                 OutputStream out = resolver.openOutputStream(uri)) {
                if (out == null) {
                    throw new IOException("Failed to open OutputStream for " + uri);
                }
                copyStream(in, out);
            } catch (IOException e) {
                resolver.delete(uri, null, null);
                throw e;
            }
            ContentValues done = new ContentValues();
            done.put(MediaStore.Downloads.IS_PENDING, 0);
            resolver.update(uri, done, null, null);
            return uri;
        }

        File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!downloadsDir.exists()) {
            downloadsDir.mkdirs();
        }
        File target = new File(downloadsDir, safeName);
        try (FileInputStream in = new FileInputStream(cachedFile);
             FileOutputStream out = new FileOutputStream(target)) {
            copyStream(in, out);
        }
        return Uri.fromFile(target);
    }

    private static void copyStream(FileInputStream in, OutputStream out) throws IOException {
        byte[] buf = new byte[16384];
        int n;
        while ((n = in.read(buf)) > 0) {
            out.write(buf, 0, n);
        }
        out.flush();
    }
}
