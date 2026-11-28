package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RootfsExtractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J*\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J \u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0014H\u0002J\u0018\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"H\u0002J \u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\"H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0+2\u0006\u0010,\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R \u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020)0(0'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/RootfsExtractor;", "", "<init>", "()V", "MAX_SKIPPED_NAMES", "", "extract", "Lcom/wangzan101/mika/core/cap/sandbox/ExtractReport;", "tarGz", "Ljava/io/InputStream;", "dest", "Ljava/io/File;", "maxBytes", "", "maxEntries", "extractTar", "input", "deleteTree", "", "linkTarget", "Ljava/nio/file/Path;", MainScreenWatch.KEY_AT, "linkName", "", "relativeName", "name", "resolveInside", "root", "rel", "original", "prepareParent", "target", "removeIfLinkOrFile", "dirOk", "", "setMode", "tarMode", "isDir", "permBits", "", "Lkotlin/Pair;", "Ljava/nio/file/attribute/PosixFilePermission;", "toPerms", "", "mode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsExtractor {
    public static final int MAX_SKIPPED_NAMES = 1000;
    public static final RootfsExtractor INSTANCE = new RootfsExtractor();
    private static final List<Pair<Integer, PosixFilePermission>> permBits = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(256, PosixFilePermission.OWNER_READ), TuplesKt.to(128, PosixFilePermission.OWNER_WRITE), TuplesKt.to(64, PosixFilePermission.OWNER_EXECUTE), TuplesKt.to(32, PosixFilePermission.GROUP_READ), TuplesKt.to(16, PosixFilePermission.GROUP_WRITE), TuplesKt.to(8, PosixFilePermission.GROUP_EXECUTE), TuplesKt.to(4, PosixFilePermission.OTHERS_READ), TuplesKt.to(2, PosixFilePermission.OTHERS_WRITE), TuplesKt.to(1, PosixFilePermission.OTHERS_EXECUTE)});

    private RootfsExtractor() {
    }

    public static /* synthetic */ ExtractReport extract$default(RootfsExtractor rootfsExtractor, InputStream inputStream, File file, long j, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = FileUtils.ONE_GB;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            i = 200000;
        }
        return rootfsExtractor.extract(inputStream, file, j2, i);
    }

    public final ExtractReport extract(InputStream tarGz, File dest, long maxBytes, int maxEntries) {
        Intrinsics.checkNotNullParameter(tarGz, "tarGz");
        Intrinsics.checkNotNullParameter(dest, "dest");
        return extractTar(new GzipCompressorInputStream((InputStream) new BufferedInputStream(tarGz), true), dest, maxBytes, maxEntries);
    }

    public static /* synthetic */ ExtractReport extractTar$default(RootfsExtractor rootfsExtractor, InputStream inputStream, File file, long j, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = FileUtils.ONE_GB;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            i = 200000;
        }
        return rootfsExtractor.extractTar(inputStream, file, j2, i);
    }

    public final ExtractReport extractTar(InputStream input, File dest, long maxBytes, int maxEntries) throws IOException {
        String str;
        Path path;
        boolean z;
        int i;
        int i2;
        String str2 = "getName(...)";
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Path pathNormalize = dest.toPath().toAbsolutePath().normalize();
        boolean z2 = false;
        Files.createDirectories(pathNormalize, new FileAttribute[0]);
        ArrayList arrayList = new ArrayList();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        TarArchiveInputStream tarArchiveInputStream = new TarArchiveInputStream(new BufferedInputStream(input));
        try {
            TarArchiveInputStream tarArchiveInputStream2 = tarArchiveInputStream;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                TarArchiveEntry nextEntry = tarArchiveInputStream2.getNextEntry();
                if (nextEntry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(tarArchiveInputStream, null);
                    return new ExtractReport(i3, i4, i5, i7, arrayList, intRef.element);
                }
                i6++;
                if (i6 > maxEntries) {
                    throw new UnsafeArchiveException("archive has more than " + maxEntries + " entries");
                }
                RootfsExtractor rootfsExtractor = INSTANCE;
                String name = nextEntry.getName();
                Intrinsics.checkNotNullExpressionValue(name, str2);
                String strRelativeName = rootfsExtractor.relativeName(name);
                if (strRelativeName.length() == 0) {
                    str = str2;
                    path = pathNormalize;
                    z = z2;
                    i = i4;
                    i2 = i6;
                } else {
                    Intrinsics.checkNotNull(pathNormalize);
                    String name2 = nextEntry.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, str2);
                    Path pathResolveInside = rootfsExtractor.resolveInside(pathNormalize, strRelativeName, name2);
                    if (nextEntry.isDirectory()) {
                        rootfsExtractor.removeIfLinkOrFile(pathResolveInside, true);
                        Files.createDirectories(pathResolveInside, new FileAttribute[0]);
                        rootfsExtractor.setMode(pathResolveInside, nextEntry.getMode(), true);
                        i4++;
                    } else {
                        str = str2;
                        if (nextEntry.isSymbolicLink()) {
                            rootfsExtractor.prepareParent(pathResolveInside);
                            rootfsExtractor.removeIfLinkOrFile(pathResolveInside, false);
                            String linkName = nextEntry.getLinkName();
                            Intrinsics.checkNotNullExpressionValue(linkName, "getLinkName(...)");
                            Files.createSymbolicLink(pathResolveInside, rootfsExtractor.linkTarget(pathResolveInside, linkName), new FileAttribute[0]);
                            i5++;
                            str2 = str;
                        } else {
                            i = i4;
                            if (nextEntry.isLink()) {
                                String linkName2 = nextEntry.getLinkName();
                                Intrinsics.checkNotNullExpressionValue(linkName2, "getLinkName(...)");
                                String strRelativeName2 = rootfsExtractor.relativeName(linkName2);
                                String linkName3 = nextEntry.getLinkName();
                                Intrinsics.checkNotNullExpressionValue(linkName3, "getLinkName(...)");
                                Path pathResolveInside2 = rootfsExtractor.resolveInside(pathNormalize, strRelativeName2, linkName3);
                                if (strRelativeName2.length() != 0 && Files.exists(pathResolveInside2, LinkOption.NOFOLLOW_LINKS) && !Files.isDirectory(pathResolveInside2, LinkOption.NOFOLLOW_LINKS)) {
                                    Path path2 = pathNormalize;
                                    BasicFileAttributes attributes = Files.readAttributes(pathResolveInside2, (Class<BasicFileAttributes>) BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                                    if (attributes.isRegularFile()) {
                                        extractTar$addBytes(longRef, maxBytes, attributes.size(), strRelativeName);
                                    }
                                    rootfsExtractor.prepareParent(pathResolveInside);
                                    rootfsExtractor.removeIfLinkOrFile(pathResolveInside, false);
                                    Files.copy(pathResolveInside2, pathResolveInside, LinkOption.NOFOLLOW_LINKS, StandardCopyOption.COPY_ATTRIBUTES);
                                    i7++;
                                    str2 = str;
                                    i4 = i;
                                    pathNormalize = path2;
                                }
                                path = pathNormalize;
                                i2 = i6;
                                extractTar$skip(intRef, arrayList, strRelativeName);
                                z = false;
                            } else {
                                path = pathNormalize;
                                i2 = i6;
                                if (!nextEntry.isCharacterDevice() && !nextEntry.isBlockDevice() && !nextEntry.isFIFO() && nextEntry.isFile()) {
                                    extractTar$addBytes(longRef, maxBytes, nextEntry.getSize(), strRelativeName);
                                    rootfsExtractor.prepareParent(pathResolveInside);
                                    rootfsExtractor.removeIfLinkOrFile(pathResolveInside, false);
                                    OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathResolveInside, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
                                    try {
                                        OutputStream outputStream = outputStreamNewOutputStream;
                                        Intrinsics.checkNotNull(outputStream);
                                        z = false;
                                        ByteStreamsKt.copyTo$default(tarArchiveInputStream2, outputStream, 0, 2, null);
                                        CloseableKt.closeFinally(outputStreamNewOutputStream, null);
                                        rootfsExtractor.setMode(pathResolveInside, nextEntry.getMode(), false);
                                        i3++;
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(outputStreamNewOutputStream, th);
                                            throw th2;
                                        }
                                    }
                                } else {
                                    z = false;
                                    extractTar$skip(intRef, arrayList, strRelativeName);
                                }
                            }
                        }
                    }
                    z2 = false;
                }
                i6 = i2;
                z2 = z;
                str2 = str;
                i4 = i;
                pathNormalize = path;
                longRef = longRef;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(tarArchiveInputStream, th3);
                throw th4;
            }
        }
    }

    private static final void extractTar$skip(Ref.IntRef intRef, List<String> list, String str) {
        intRef.element++;
        if (list.size() < 1000) {
            list.add(str);
        }
    }

    private static final void extractTar$addBytes(Ref.LongRef longRef, long j, long j2, String str) throws UnsafeArchiveException {
        longRef.element += j2;
        if (longRef.element > j) {
            throw new UnsafeArchiveException("archive exceeds " + j + " bytes at: " + str);
        }
    }

    public final void deleteTree(File dest) throws IOException {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Path path = dest.toPath();
        if (Files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
            Files.walkFileTree(path, new SimpleFileVisitor<Path>() { // from class: com.wangzan101.mika.core.cap.sandbox.RootfsExtractor.deleteTree.1
                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(dir, LinkOption.NOFOLLOW_LINKS);
                    Intrinsics.checkNotNullExpressionValue(posixFilePermissions, "getPosixFilePermissions(...)");
                    Set mutableSet = CollectionsKt.toMutableSet(posixFilePermissions);
                    CollectionsKt.addAll(mutableSet, CollectionsKt.listOf((Object[]) new PosixFilePermission[]{PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE}));
                    Files.setPosixFilePermissions(dir, mutableSet);
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                    Intrinsics.checkNotNullParameter(file, "file");
                    Intrinsics.checkNotNullParameter(attrs, "attrs");
                    Files.delete(file);
                    return FileVisitResult.CONTINUE;
                }

                @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
                public FileVisitResult postVisitDirectory(Path dir, IOException exc) throws IOException {
                    Intrinsics.checkNotNullParameter(dir, "dir");
                    if (exc != null) {
                        throw exc;
                    }
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                }
            });
        }
    }

    private final Path linkTarget(Path at, String linkName) throws UnsafeArchiveException {
        try {
            Path path = at.getFileSystem().getPath(linkName, new String[0]);
            Intrinsics.checkNotNull(path);
            return path;
        } catch (InvalidPathException e) {
            throw new UnsafeArchiveException("invalid symlink target: " + e.getMessage());
        }
    }

    private final String relativeName(String name) throws UnsafeArchiveException {
        if (StringsKt.startsWith$default(name, "/", false, 2, (Object) null)) {
            throw new UnsafeArchiveException("absolute path in archive: " + name);
        }
        while (StringsKt.startsWith$default(name, "./", false, 2, (Object) null)) {
            name = name.substring(2);
            Intrinsics.checkNotNullExpressionValue(name, "substring(...)");
        }
        if (Intrinsics.areEqual(name, ".")) {
            name = "";
        }
        return StringsKt.trimEnd(name, IOUtils.DIR_SEPARATOR_UNIX);
    }

    private final Path resolveInside(Path root, String rel, String original) throws UnsafeArchiveException {
        try {
            Path pathNormalize = root.resolve(rel).normalize();
            if (!pathNormalize.startsWith(root)) {
                throw new UnsafeArchiveException("path escapes destination: " + original);
            }
            Path pathRelativize = root.relativize(pathNormalize);
            Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
            Iterator it = CollectionsKt.dropLast(CollectionsKt.toList(pathRelativize), 1).iterator();
            while (it.hasNext()) {
                root = root.resolve((Path) it.next());
                Intrinsics.checkNotNullExpressionValue(root, "resolve(...)");
                if (Files.isSymbolicLink(root)) {
                    throw new UnsafeArchiveException("path goes through a symlink: " + original);
                }
            }
            Intrinsics.checkNotNull(pathNormalize);
            return pathNormalize;
        } catch (InvalidPathException e) {
            throw new UnsafeArchiveException("invalid path in archive: " + e.getMessage());
        }
    }

    private final void prepareParent(Path target) throws IOException {
        Path parent = target.getParent();
        if (parent != null) {
            Files.createDirectories(parent, new FileAttribute[0]);
        }
    }

    private final void removeIfLinkOrFile(Path target, boolean dirOk) throws IOException {
        if (Files.isSymbolicLink(target)) {
            Files.delete(target);
            return;
        }
        if (Files.isDirectory(target, LinkOption.NOFOLLOW_LINKS)) {
            if (dirOk) {
                return;
            }
            Files.delete(target);
        } else if (Files.exists(target, LinkOption.NOFOLLOW_LINKS)) {
            Files.delete(target);
        }
    }

    private final void setMode(Path target, int tarMode, boolean isDir) throws IOException {
        int i = tarMode & 511;
        int i2 = i | 384;
        if (isDir) {
            i2 = i | 448;
        }
        Files.setPosixFilePermissions(target, toPerms(i2));
    }

    private final Set<PosixFilePermission> toPerms(int mode) {
        List<Pair<Integer, PosixFilePermission>> list = permBits;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if ((((Number) ((Pair) obj).component1()).intValue() & mode) != 0) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((PosixFilePermission) ((Pair) it.next()).getSecond());
        }
        return linkedHashSet;
    }
}
