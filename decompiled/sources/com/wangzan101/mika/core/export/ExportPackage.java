package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: ExportPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nJ\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/export/ExportPackage;", "", "<init>", "()V", "MANIFEST", "", "contentEntries", "", "Lcom/wangzan101/mika/core/export/ManifestEntry;", "root", "Ljava/io/File;", "writeManifest", "", "manifest", "Lcom/wangzan101/mika/core/export/ExportManifest;", ArchiveStreamFactory.ZIP, "out", "copySingle", "", "sha256", "file", "files", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExportPackage {
    public static final ExportPackage INSTANCE = new ExportPackage();
    public static final String MANIFEST = "manifest.json";

    private ExportPackage() {
    }

    public final List<ManifestEntry> contentEntries(File root) {
        Intrinsics.checkNotNullParameter(root, "root");
        List<File> listFiles = files(root);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFiles) {
            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) obj, root)), "manifest.json")) {
                arrayList.add(obj);
            }
        }
        ArrayList<File> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (File file : arrayList2) {
            arrayList3.add(new ManifestEntry(ExportNames.INSTANCE.entryPath(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file, root))), file.length(), INSTANCE.sha256(file)));
        }
        return arrayList3;
    }

    public final void writeManifest(File root, ExportManifest manifest) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        root.mkdirs();
        FilesKt.writeText$default(new File(root, "manifest.json"), ExportManifestJson.INSTANCE.encode(manifest), null, 2, null);
    }

    public final void zip(File root, File out) throws IOException {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(out, "out");
        File parentFile = out.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(out)));
        try {
            ZipOutputStream zipOutputStream2 = zipOutputStream;
            for (File file : INSTANCE.files(root)) {
                zipOutputStream2.putNextEntry(new ZipEntry(ExportNames.INSTANCE.entryPath(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(file, root)))));
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    ByteStreamsKt.copyTo$default(fileInputStream, zipOutputStream2, 0, 2, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    zipOutputStream2.closeEntry();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(zipOutputStream, th3);
                throw th4;
            }
        }
    }

    public final boolean copySingle(File root, File out) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(out, "out");
        List<File> listFiles = files(root);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFiles) {
            if (!Intrinsics.areEqual(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) obj, root)), "manifest.json")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() != 1) {
            return false;
        }
        File parentFile = out.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.copyTo$default((File) CollectionsKt.single((List) arrayList2), out, true, 0, 4, null);
        return true;
    }

    public final String sha256(File file) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(file, "file");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[65536];
            while (true) {
                int i = fileInputStream2.read(bArr);
                if (i >= 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.export.ExportPackage$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ExportPackage.sha256$lambda$6(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$6(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final List<File> files(final File root) {
        return !root.isDirectory() ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.filter(FilesKt.walkTopDown(root).onEnter(new Function1() { // from class: com.wangzan101.mika.core.export.ExportPackage$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ExportPackage.files$lambda$7(root, (File) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.export.ExportPackage$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ExportPackage.files$lambda$8((File) obj));
            }
        }), new Comparator() { // from class: com.wangzan101.mika.core.export.ExportPackage$files$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) t, root)), FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo((File) t2, root)));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean files$lambda$7(File file, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, file) || !Files.isSymbolicLink(it.toPath());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean files$lambda$8(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Files.isSymbolicLink(it.toPath());
    }
}
