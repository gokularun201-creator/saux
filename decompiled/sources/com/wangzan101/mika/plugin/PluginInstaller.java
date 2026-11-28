package com.wangzan101.mika.plugin;

import android.content.ContentResolver;
import android.net.Uri;
import com.wangzan101.mika.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: PluginInstaller.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0014\u0010\u001e\u001a\u00020\u0005*\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J \u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006("}, d2 = {"Lcom/wangzan101/mika/plugin/PluginInstaller;", "", "filesDir", "Ljava/io/File;", "appVersion", "", "maxBytes", "", "cacheDir", "<init>", "(Ljava/io/File;Ljava/lang/String;JLjava/io/File;)V", "pluginsDir", "getPluginsDir", "()Ljava/io/File;", "install", "Lkotlin/Result;", "Lcom/wangzan101/mika/plugin/PluginRecord;", "uri", "Landroid/net/Uri;", "resolver", "Landroid/content/ContentResolver;", "install-gIAlu-s", "(Landroid/net/Uri;Landroid/content/ContentResolver;)Ljava/lang/Object;", "installZip", ArchiveStreamFactory.ZIP, "installZip-IoAF18A", "(Ljava/io/File;)Ljava/lang/Object;", "installZipOrThrow", "checkName", "raw", "readLimited", "Ljava/io/InputStream;", "limit", "", "copyLimited", "input", "output", "Ljava/io/OutputStream;", "remaining", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginInstaller {
    public static final long DEFAULT_MAX_BYTES = 20971520;
    public static final String MANIFEST = "manifest.json";
    public static final int MANIFEST_LIMIT = 262144;
    public static final int MAX_ENTRIES = 2000;
    private static final String STAGING = ".staging";
    private static final String TRASH = ".trash";
    private final String appVersion;
    private final File cacheDir;
    private final File filesDir;
    private final long maxBytes;
    public static final int $stable = 8;

    public PluginInstaller(File filesDir, String appVersion, long j, File cacheDir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.filesDir = filesDir;
        this.appVersion = appVersion;
        this.maxBytes = j;
        this.cacheDir = cacheDir;
    }

    public /* synthetic */ PluginInstaller(File file, String str, long j, File file2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2 = (i & 2) != 0 ? BuildConfig.VERSION_NAME : str;
        long j2 = (i & 4) != 0 ? 20971520L : j;
        if ((i & 8) != 0) {
            File parentFile = file.getParentFile();
            file2 = new File(parentFile == null ? file : parentFile, "cache");
        }
        this(file, str2, j2, file2);
    }

    private final File getPluginsDir() {
        return new File(this.filesDir, "plugins");
    }

    /* JADX INFO: renamed from: install-gIAlu-s, reason: not valid java name */
    public final Object m8169installgIAlus(Uri uri, ContentResolver resolver) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginInstaller pluginInstaller = this;
            File file = new File(this.cacheDir, "plugin-install");
            file.mkdirs();
            File file2 = new File(file, UUID.randomUUID() + ".zip");
            try {
                InputStream inputStreamOpenInputStream = resolver.openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    throw new PluginInstallException(PluginErrors.IO, "cannot open the selected file", null, 4, null);
                }
                InputStream inputStream = inputStreamOpenInputStream;
                try {
                    InputStream inputStream2 = inputStream;
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        if (file2.length() > this.maxBytes) {
                            throw new PluginInstallException("too_large", "zip is too large", null, 4, null);
                        }
                        PluginRecord pluginRecordInstallZipOrThrow = installZipOrThrow(file2);
                        file2.delete();
                        return Result.m9749constructorimpl(pluginRecordInstallZipOrThrow);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                file2.delete();
                throw th5;
            }
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(th6));
        }
    }

    /* JADX INFO: renamed from: installZip-IoAF18A, reason: not valid java name */
    public final Object m8170installZipIoAF18A(File zip) {
        Intrinsics.checkNotNullParameter(zip, "zip");
        try {
            Result.Companion companion = Result.INSTANCE;
            PluginInstaller pluginInstaller = this;
            return Result.m9749constructorimpl(installZipOrThrow(zip));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x035e  */
    private final PluginRecord installZipOrThrow(File zip) {
        String str;
        Object next;
        Iterator it;
        String str2;
        getPluginsDir().mkdirs();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        File file = new File(new File(getPluginsDir(), ".staging"), string);
        File file2 = new File(new File(getPluginsDir(), ".trash"), string);
        try {
            ZipFile zipFile = new ZipFile(zip);
            try {
                ZipFile zipFile2 = zipFile;
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                Intrinsics.checkNotNullExpressionValue(enumerationEntries, "entries(...)");
                ArrayList list = Collections.list(enumerationEntries);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                ArrayList arrayList = list;
                if (arrayList.isEmpty()) {
                    throw new PluginInstallException(PluginErrors.MISSING_MANIFEST, "zip is empty", null, 4, null);
                }
                if (arrayList.size() > 2000) {
                    throw new PluginInstallException("too_large", "too many files", null, 4, null);
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    str = "getName(...)";
                    if (!it2.hasNext()) {
                        break;
                    }
                    String name = ((ZipEntry) it2.next()).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    checkName(name);
                }
                Iterator it3 = arrayList.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.areEqual(((ZipEntry) next).getName(), "manifest.json"));
                ZipEntry zipEntry = (ZipEntry) next;
                if (zipEntry == null) {
                    throw new PluginInstallException(PluginErrors.MISSING_MANIFEST, "manifest.json missing at the root", null, 4, null);
                }
                InputStream inputStream = zipFile2.getInputStream(zipEntry);
                try {
                    InputStream inputStream2 = inputStream;
                    Intrinsics.checkNotNull(inputStream2);
                    String limited = readLimited(inputStream2, 262144);
                    CloseableKt.closeFinally(inputStream, null);
                    try {
                        PluginManifest pluginManifest = PluginManifest.INSTANCE.parse(limited);
                        List<String> listValidate = pluginManifest.validate(this.appVersion);
                        if (!listValidate.isEmpty()) {
                            throw new PluginInstallException((String) CollectionsKt.first((List) listValidate), "manifest rejected: " + CollectionsKt.joinToString$default(listValidate, null, null, null, 0, null, null, 63, null), null, 4, null);
                        }
                        file.mkdirs();
                        String str3 = file.getCanonicalPath() + File.separator;
                        Iterator it4 = arrayList.iterator();
                        long jCopyLimited = 0;
                        while (it4.hasNext()) {
                            ZipEntry zipEntry2 = (ZipEntry) it4.next();
                            String name2 = zipEntry2.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, str);
                            String strCheckName = checkName(name2);
                            if (zipEntry2.isDirectory()) {
                                it = it4;
                                str2 = str;
                            } else {
                                String name3 = zipEntry2.getName();
                                Intrinsics.checkNotNullExpressionValue(name3, str);
                                it = it4;
                                str2 = str;
                                if (!StringsKt.endsWith$default(name3, "/", false, 2, (Object) null)) {
                                    File canonicalFile = new File(file, strCheckName).getCanonicalFile();
                                    String path = canonicalFile.getPath();
                                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                    if (!StringsKt.startsWith$default(path, str3, false, 2, (Object) null)) {
                                        throw new PluginInstallException("unsafe_path", "entry escapes the package: " + zipEntry2.getName(), null, 4, null);
                                    }
                                    File parentFile = canonicalFile.getParentFile();
                                    if (parentFile != null) {
                                        Boolean.valueOf(parentFile.mkdirs());
                                    }
                                    InputStream inputStream3 = zipFile2.getInputStream(zipEntry2);
                                    try {
                                        InputStream inputStream4 = inputStream3;
                                        Intrinsics.checkNotNull(canonicalFile);
                                        FileOutputStream fileOutputStream = new FileOutputStream(canonicalFile);
                                        try {
                                            Intrinsics.checkNotNull(inputStream4);
                                            jCopyLimited += copyLimited(inputStream4, fileOutputStream, this.maxBytes - jCopyLimited);
                                            Unit unit = Unit.INSTANCE;
                                            CloseableKt.closeFinally(fileOutputStream, null);
                                            Unit unit2 = Unit.INSTANCE;
                                            CloseableKt.closeFinally(inputStream3, null);
                                        } catch (Throwable th) {
                                            try {
                                                throw th;
                                            } catch (Throwable th2) {
                                                CloseableKt.closeFinally(fileOutputStream, th);
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (Throwable th4) {
                                            CloseableKt.closeFinally(inputStream3, th3);
                                            throw th4;
                                        }
                                    }
                                }
                                it4 = it;
                                str = str2;
                            }
                            new File(file, strCheckName).mkdirs();
                            it4 = it;
                            str = str2;
                        }
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipFile, null);
                        Intrinsics.checkNotNull(pluginManifest);
                        for (PluginSkillDecl pluginSkillDecl : pluginManifest.getSkills()) {
                            if (!new File(file, pluginSkillDecl.getPath() + "/SKILL.md").isFile()) {
                                throw new PluginInstallException(PluginErrors.INVALID_MANIFEST, "skill " + pluginSkillDecl.getName() + " has no SKILL.md", null, 4, null);
                            }
                        }
                        File file3 = new File(getPluginsDir(), pluginManifest.getId());
                        boolean zExists = file3.exists();
                        if (zExists) {
                            File parentFile2 = file2.getParentFile();
                            if (parentFile2 != null) {
                                Boolean.valueOf(parentFile2.mkdirs());
                            }
                            if (!file3.renameTo(file2)) {
                                throw new PluginInstallException(PluginErrors.IO, "could not move the old version aside", null, 4, null);
                            }
                        }
                        if (!file.renameTo(file3)) {
                            if (zExists) {
                                file2.renameTo(file3);
                            }
                            throw new PluginInstallException(PluginErrors.IO, "could not move the new version into place", null, 4, null);
                        }
                        if (file2.exists()) {
                            FilesKt.deleteRecursively(file2);
                        }
                        String id = pluginManifest.getId();
                        String name4 = pluginManifest.getName();
                        String version = pluginManifest.getVersion();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        List<PluginSkillDecl> skills = pluginManifest.getSkills();
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(skills, 10));
                        Iterator<T> it5 = skills.iterator();
                        while (it5.hasNext()) {
                            arrayList2.add(((PluginSkillDecl) it5.next()).getName());
                        }
                        PluginRecord pluginRecord = new PluginRecord(id, name4, version, true, jCurrentTimeMillis, arrayList2, pluginManifest.getDescription(), pluginManifest.getPermissions());
                        if (file.exists()) {
                            FilesKt.deleteRecursively(file);
                        }
                        return pluginRecord;
                    } catch (Exception e) {
                        throw new PluginInstallException(PluginErrors.INVALID_MANIFEST, "manifest.json is not valid", e);
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        CloseableKt.closeFinally(inputStream, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    CloseableKt.closeFinally(zipFile, th7);
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            if (file.exists()) {
                FilesKt.deleteRecursively(file);
            }
            throw th9;
        }
        if (file.exists()) {
            FilesKt.deleteRecursively(file);
        }
        throw th9;
    }

    private final String checkName(String raw) throws PluginInstallException {
        String str = raw;
        if (str.length() == 0 || StringsKt.startsWith$default(raw, "/", false, 2, (Object) null) || StringsKt.startsWith$default(raw, "\\", false, 2, (Object) null)) {
            throw new PluginInstallException("unsafe_path", "absolute path: " + raw, null, 4, null);
        }
        if (StringsKt.contains$default((CharSequence) str, '\\', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, AbstractJsonLexerKt.COLON, false, 2, (Object) null)) {
            throw new PluginInstallException("unsafe_path", "unsafe path: " + raw, null, 4, null);
        }
        String strRemoveSuffix = StringsKt.removeSuffix(raw, (CharSequence) "/");
        String str2 = strRemoveSuffix;
        if (str2.length() == 0) {
            throw new PluginInstallException("unsafe_path", "empty path", null, 4, null);
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str2, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str3 : listSplit$default) {
                if (str3.length() == 0 || Intrinsics.areEqual(str3, ".") || Intrinsics.areEqual(str3, "..")) {
                    throw new PluginInstallException("unsafe_path", "path escape: " + raw, null, 4, null);
                }
            }
        }
        return strRemoveSuffix;
    }

    private final String readLimited(InputStream inputStream, int i) throws PluginInstallException, IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 < 0) {
                String string = byteArrayOutputStream.toString(Charsets.UTF_8.name());
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            i2 += i3;
            if (i2 > i) {
                throw new PluginInstallException("too_large", "manifest is too large", null, 4, null);
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    private final long copyLimited(InputStream input, OutputStream output, long remaining) throws PluginInstallException, IOException {
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i = input.read(bArr);
            if (i < 0) {
                return j;
            }
            j += (long) i;
            if (j > remaining) {
                throw new PluginInstallException("too_large", "package is too large", null, 4, null);
            }
            output.write(bArr, 0, i);
        }
    }
}
