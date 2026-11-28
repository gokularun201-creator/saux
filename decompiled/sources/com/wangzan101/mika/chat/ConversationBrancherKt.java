package com.wangzan101.mika.chat;

import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.media.AndroidAudioPort;
import com.wangzan101.mika.media.AndroidImagePort;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ConversationBrancher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\bj\u0002`\tH\u0002\u001a,\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001aL\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0000\u001a\"\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a\"\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a2\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0001H\u0002\u001a\"\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a'\u0010!\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010%\u001a\u0010\u0010&\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020#H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"INBOX", "", "INBOX_PREFIX", "retryRelative", "path", "failureStatus", "Lcom/wangzan101/mika/chat/RetryAttachmentStatus;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "checkRetryAttachments", "", "Lcom/wangzan101/mika/chat/RetryAttachmentResult;", VoiceVendors.F_WORKSPACE, "Ljava/io/File;", "paths", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "copyRetryAttachments", TaskService.EXTRA_SOURCE, "target", "maxBytes", "", "ensureActive", "Lkotlin/Function0;", "", "copyInboxTree", "Lcom/wangzan101/mika/chat/BranchCopyResult;", "copyGeneratedImagesTree", "copyTree", "sub", "tmpPrefix", "copyGeneratedAudioTree", "copyFile", "dest", "Ljava/nio/file/Path;", "max", "(Ljava/io/File;Ljava/nio/file/Path;J)Ljava/lang/Long;", "mkdirs", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ConversationBrancherKt {
    private static final String INBOX = "inbox";
    private static final String INBOX_PREFIX = "/workspace/inbox/";

    private static final String retryRelative(String str) {
        if (!StringsKt.startsWith$default(str, INBOX_PREFIX, false, 2, (Object) null)) {
            return null;
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(str, (CharSequence) INBOX_PREFIX), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
            for (String str2 : listSplit$default) {
                String str3 = str2;
                if (str3.length() == 0 || Intrinsics.areEqual(str2, ".") || Intrinsics.areEqual(str2, "..") || StringsKt.contains$default((CharSequence) str3, '\\', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str3, (char) 0, false, 2, (Object) null)) {
                    return null;
                }
            }
        }
        return "inbox/" + CollectionsKt.joinToString$default(listSplit$default, "/", null, null, 0, null, null, 62, null);
    }

    private static final RetryAttachmentStatus failureStatus(Exception exc) {
        return ((exc instanceof SandboxError) && Intrinsics.areEqual(((SandboxError) exc).getCode(), WorkspaceFileGate.FILE_NOT_FOUND)) ? RetryAttachmentStatus.MISSING : RetryAttachmentStatus.FAILED;
    }

    public static final List<RetryAttachmentResult> checkRetryAttachments(File workspace, List<String> paths, WorkspaceFileGate gate) {
        RetryAttachmentResult retryAttachmentResult;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(gate, "gate");
        List<String> list = paths;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            String strRetryRelative = retryRelative(str);
            if (strRetryRelative == null) {
                retryAttachmentResult = new RetryAttachmentResult(str, RetryAttachmentStatus.FAILED, null, 4, null);
            } else {
                try {
                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(gate, workspace, strRetryRelative, null, 4, null);
                    try {
                        RetryAttachmentResult retryAttachmentResult2 = new RetryAttachmentResult(str, RetryAttachmentStatus.COPIED, Long.valueOf(gatedFileOpenRead$default.currentSize()));
                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                        retryAttachmentResult = retryAttachmentResult2;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                            throw th2;
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    retryAttachmentResult = new RetryAttachmentResult(str, failureStatus(e2), null, 4, null);
                }
            }
            arrayList.add(retryAttachmentResult);
        }
        return arrayList;
    }

    public static /* synthetic */ List copyRetryAttachments$default(File file, File file2, List list, long j, WorkspaceFileGate workspaceFileGate, Function0 function0, int i, Object obj) {
        if ((i & 32) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.chat.ConversationBrancherKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return copyRetryAttachments(file, file2, list, j, workspaceFileGate, function0);
    }

    public static final List<RetryAttachmentResult> copyRetryAttachments(File source, File target, List<String> paths, long j, WorkspaceFileGate gate, Function0<Unit> ensureActive) {
        Iterator it;
        LinkedHashMap linkedHashMap;
        long j2;
        List<String> list;
        String str;
        List<String> list2;
        String str2;
        LinkedHashMap linkedHashMap2;
        GatedFile gatedFile;
        Throwable th;
        Throwable th2;
        byte[] bArrCopyOf;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(paths, "paths");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(ensureActive, "ensureActive");
        List<String> list3 = paths;
        LinkedHashSet linkedHashSet = new LinkedHashSet(CollectionsKt.distinct(list3));
        copyRetryAttachments$collect(ensureActive, linkedHashSet, new File(source, INBOX), INBOX_PREFIX);
        long j3 = 0;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = linkedHashSet.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        long j4 = jCoerceAtLeast;
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            ensureActive.invoke();
            Intrinsics.checkNotNull(str3);
            String strRetryRelative = retryRelative(str3);
            if (strRetryRelative == null) {
                linkedHashMap3.put(str3, new RetryAttachmentResult(str3, RetryAttachmentStatus.FAILED, null, 4, null));
            } else {
                boolean z = false;
                try {
                    try {
                        GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(gate, source, strRetryRelative, null, 4, null);
                        try {
                            GatedFile gatedFile2 = gatedFileOpenRead$default;
                            z = true;
                            try {
                                try {
                                    if (gatedFile2.currentSize() > j4) {
                                        try {
                                            gatedFile = gatedFileOpenRead$default;
                                            try {
                                                linkedHashMap3.put(str3, new RetryAttachmentResult(str3, RetryAttachmentStatus.OVER_LIMIT, null, 4, null));
                                                it = it2;
                                                linkedHashMap = linkedHashMap3;
                                                j2 = j3;
                                                list = list3;
                                                str = str3;
                                                th2 = null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                th = th;
                                                it = it2;
                                                linkedHashMap = linkedHashMap3;
                                                j2 = j3;
                                                list = list3;
                                                str = str3;
                                                gatedFile = gatedFile;
                                                try {
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    CloseableKt.closeFinally(gatedFile, th);
                                                    throw th4;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            gatedFile = gatedFileOpenRead$default;
                                            th = th;
                                            it = it2;
                                            linkedHashMap = linkedHashMap3;
                                            j2 = j3;
                                            list = list3;
                                            str = str3;
                                            gatedFile = gatedFile;
                                            throw th;
                                        }
                                    } else {
                                        gatedFile = gatedFileOpenRead$default;
                                        try {
                                            if (!target.isDirectory() && !target.mkdirs()) {
                                                throw new IOException("cannot create target workspace");
                                            }
                                            it = it2;
                                            linkedHashMap = linkedHashMap3;
                                            j2 = j3;
                                            list = list3;
                                            str = str3;
                                            GatedFile gatedFileCreateNew$default = WorkspaceFileGate.createNew$default(gate, target, strRetryRelative, null, 4, null);
                                            try {
                                                GatedFile gatedFile3 = gatedFileCreateNew$default;
                                                int i = 65536;
                                                try {
                                                    byte[] bArr = new byte[65536];
                                                    InputStream inputStreamInput = gatedFile2.input();
                                                    long j5 = j2;
                                                    while (true) {
                                                        ensureActive.invoke();
                                                        int i2 = inputStreamInput.read(bArr);
                                                        if (i2 < 0) {
                                                            j4 -= j5;
                                                            linkedHashMap.put(str, new RetryAttachmentResult(str, RetryAttachmentStatus.COPIED, Long.valueOf(j5)));
                                                            Unit unit = Unit.INSTANCE;
                                                            th2 = null;
                                                            CloseableKt.closeFinally(gatedFileCreateNew$default, null);
                                                            break;
                                                        }
                                                        long j6 = i2;
                                                        if (j6 > j4 - j5) {
                                                            throw new RetryLimitException();
                                                        }
                                                        if (i2 == i) {
                                                            bArrCopyOf = bArr;
                                                        } else {
                                                            bArrCopyOf = Arrays.copyOf(bArr, i2);
                                                            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                                                        }
                                                        gatedFile3.write(bArrCopyOf);
                                                        j5 += j6;
                                                        i = 65536;
                                                        str2 = str;
                                                        list2 = list;
                                                        linkedHashMap2 = linkedHashMap;
                                                        linkedHashMap2.put(str2, new RetryAttachmentResult(str2, RetryAttachmentStatus.OVER_LIMIT, null, 4, null));
                                                        linkedHashMap3 = linkedHashMap2;
                                                        it2 = it;
                                                        list3 = list2;
                                                        j3 = j2;
                                                    }
                                                } catch (Throwable th6) {
                                                    try {
                                                        gatedFile3.delete();
                                                        throw th6;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        Throwable th8 = th;
                                                        try {
                                                            throw th8;
                                                        } catch (Throwable th9) {
                                                            try {
                                                                CloseableKt.closeFinally(gatedFileCreateNew$default, th8);
                                                                throw th9;
                                                            } catch (Throwable th10) {
                                                                th = th10;
                                                                th = th;
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            it = it2;
                                            linkedHashMap = linkedHashMap3;
                                            j2 = j3;
                                            list = list3;
                                            str = str3;
                                            gatedFile = gatedFile;
                                            th = th;
                                            throw th;
                                        }
                                    }
                                    CloseableKt.closeFinally(gatedFile, th2);
                                    list3 = list;
                                    linkedHashMap3 = linkedHashMap;
                                    it2 = it;
                                } catch (RetryLimitException unused) {
                                    str2 = str;
                                    list2 = list;
                                    linkedHashMap2 = linkedHashMap;
                                    linkedHashMap2.put(str2, new RetryAttachmentResult(str2, RetryAttachmentStatus.OVER_LIMIT, null, 4, null));
                                    linkedHashMap3 = linkedHashMap2;
                                    it2 = it;
                                    list3 = list2;
                                } catch (Exception e) {
                                    e = e;
                                    list2 = list;
                                    linkedHashMap2 = linkedHashMap;
                                    linkedHashMap2.put(str, new RetryAttachmentResult(str, z ? RetryAttachmentStatus.FAILED : failureStatus(e), null, 4, null));
                                    linkedHashMap3 = linkedHashMap2;
                                    it2 = it;
                                    list3 = list2;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            } catch (Throwable th13) {
                                th = th13;
                                gatedFile = gatedFile;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            gatedFile = gatedFileOpenRead$default;
                            it = it2;
                            linkedHashMap = linkedHashMap3;
                            j2 = j3;
                            list = list3;
                            str = str3;
                        }
                    } catch (CancellationException e2) {
                        throw e2;
                    }
                } catch (RetryLimitException unused2) {
                    it = it2;
                    j2 = j3;
                    list2 = list3;
                    str2 = str3;
                    linkedHashMap2 = linkedHashMap3;
                } catch (Exception e3) {
                    e = e3;
                    it = it2;
                    linkedHashMap = linkedHashMap3;
                    j2 = j3;
                    list = list3;
                    str = str3;
                }
                j3 = j2;
            }
        }
        List<String> list4 = list3;
        LinkedHashMap linkedHashMap4 = linkedHashMap3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList.add((RetryAttachmentResult) MapsKt.getValue(linkedHashMap4, (String) it3.next()));
        }
        return arrayList;
    }

    private static final void copyRetryAttachments$collect(Function0<Unit> function0, LinkedHashSet<String> linkedHashSet, File file, String str) {
        function0.invoke();
        if (Files.isSymbolicLink(file.toPath())) {
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationBrancherKt$copyRetryAttachments$collect$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        })) {
            if (!Files.isSymbolicLink(file2.toPath())) {
                String str2 = str + file2.getName();
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    copyRetryAttachments$collect(function0, linkedHashSet, file2, str2 + "/");
                } else if (file2.isFile() && retryRelative(str2) != null) {
                    linkedHashSet.add(str2);
                }
            }
        }
    }

    public static final BranchCopyResult copyInboxTree(File source, File target, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        return copyTree(source, target, INBOX, j, ".inbox-tmp-");
    }

    public static final BranchCopyResult copyGeneratedImagesTree(File source, File target, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        return copyTree(source, target, AndroidImagePort.DIRECTORY, j, ".images-tmp-");
    }

    private static final BranchCopyResult copyTree(File file, File file2, String str, long j, String str2) throws IOException {
        File file3 = new File(file, str);
        if (!file3.isDirectory() || Files.isSymbolicLink(file3.toPath())) {
            return null;
        }
        Path path = file3.getCanonicalFile().toPath();
        if (!file2.isDirectory() && !file2.mkdirs()) {
            return null;
        }
        File file4 = new File(file2, str);
        if (file4.exists() || Files.isSymbolicLink(file4.toPath())) {
            return new BranchCopyResult(0, 1, false, 4, null);
        }
        File parentFile = file4.getParentFile();
        if (parentFile != null) {
            Path path2 = parentFile.toPath();
            Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
            mkdirs(path2);
        }
        File file5 = new File(file2, str2 + UUID.randomUUID());
        if (!file5.mkdirs()) {
            return null;
        }
        Path path3 = file5.getCanonicalFile().toPath();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Path path4 = Paths.get("", new String[0]);
            Intrinsics.checkNotNullExpressionValue(path4, "get(...)");
            copyTree$walk(booleanRef, intRef2, path, path3, j, longRef, intRef, file3, path4);
            if (booleanRef.element) {
                FilesKt.deleteRecursively(file5);
                return new BranchCopyResult(0, 0, true, 2, null);
            }
            if (!file5.renameTo(file4)) {
                FilesKt.deleteRecursively(file5);
                return null;
            }
            return new BranchCopyResult(intRef.element, intRef2.element, false, 4, null);
        } catch (Exception unused) {
            FilesKt.deleteRecursively(file5);
            return null;
        }
    }

    private static final void copyTree$walk(Ref.BooleanRef booleanRef, Ref.IntRef intRef, Path path, Path path2, long j, Ref.LongRef longRef, Ref.IntRef intRef2, File file, Path path3) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("cannot list: " + file);
        }
        for (File file2 : ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationBrancherKt$copyTree$walk$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        })) {
            if (booleanRef.element) {
                return;
            }
            if (Files.isSymbolicLink(file2.toPath())) {
                intRef.element++;
            } else if (!file2.getCanonicalFile().toPath().startsWith(path)) {
                intRef.element++;
            } else {
                Path pathNormalize = path2.resolve(path3.resolve(file2.getName())).normalize();
                if (!pathNormalize.startsWith(path2)) {
                    intRef.element++;
                } else if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(pathNormalize);
                    mkdirs(pathNormalize);
                    Intrinsics.checkNotNull(file2);
                    Path pathResolve = path3.resolve(file2.getName());
                    Intrinsics.checkNotNullExpressionValue(pathResolve, "resolve(...)");
                    copyTree$walk(booleanRef, intRef, path, path2, j, longRef, intRef2, file2, pathResolve);
                } else if (file2.isFile()) {
                    Intrinsics.checkNotNull(file2);
                    Intrinsics.checkNotNull(pathNormalize);
                    Long lCopyFile = copyFile(file2, pathNormalize, j - longRef.element);
                    if (lCopyFile == null) {
                        booleanRef.element = true;
                        return;
                    } else {
                        longRef.element += lCopyFile.longValue();
                        intRef2.element++;
                    }
                } else {
                    intRef.element++;
                }
            }
        }
    }

    public static final BranchCopyResult copyGeneratedAudioTree(File source, File target, long j) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        File file = new File(source, AndroidAudioPort.DIRECTORY);
        if (!file.isDirectory() || Files.isSymbolicLink(file.toPath())) {
            return null;
        }
        Path path = file.getCanonicalFile().toPath();
        if (!target.isDirectory() && !target.mkdirs()) {
            return null;
        }
        File file2 = new File(target, AndroidAudioPort.DIRECTORY);
        if (file2.exists() || Files.isSymbolicLink(file2.toPath())) {
            return new BranchCopyResult(0, 1, false, 4, null);
        }
        File file3 = new File(target, ".audio-tmp-" + UUID.randomUUID());
        if (!file3.mkdirs()) {
            return null;
        }
        Path path2 = file3.getCanonicalFile().toPath();
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        try {
            Path path3 = Paths.get("", new String[0]);
            Intrinsics.checkNotNullExpressionValue(path3, "get(...)");
            copyGeneratedAudioTree$walk$11(booleanRef, intRef2, path, path2, j, longRef, intRef, file, path3);
            if (booleanRef.element) {
                FilesKt.deleteRecursively(file3);
                return new BranchCopyResult(0, 0, true, 2, null);
            }
            if (!file3.renameTo(file2)) {
                FilesKt.deleteRecursively(file3);
                return null;
            }
            return new BranchCopyResult(intRef.element, intRef2.element, false, 4, null);
        } catch (Exception unused) {
            FilesKt.deleteRecursively(file3);
            return null;
        }
    }

    private static final void copyGeneratedAudioTree$walk$11(Ref.BooleanRef booleanRef, Ref.IntRef intRef, Path path, Path path2, long j, Ref.LongRef longRef, Ref.IntRef intRef2, File file, Path path3) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("cannot list: " + file);
        }
        for (File file2 : ArraysKt.sortedWith(fileArrListFiles, new Comparator() { // from class: com.wangzan101.mika.chat.ConversationBrancherKt$copyGeneratedAudioTree$walk$11$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
            }
        })) {
            if (booleanRef.element) {
                return;
            }
            if (Files.isSymbolicLink(file2.toPath())) {
                intRef.element++;
            } else if (!file2.getCanonicalFile().toPath().startsWith(path)) {
                intRef.element++;
            } else {
                Path pathNormalize = path2.resolve(path3.resolve(file2.getName())).normalize();
                if (!pathNormalize.startsWith(path2)) {
                    intRef.element++;
                } else if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(pathNormalize);
                    mkdirs(pathNormalize);
                    Intrinsics.checkNotNull(file2);
                    Path pathResolve = path3.resolve(file2.getName());
                    Intrinsics.checkNotNullExpressionValue(pathResolve, "resolve(...)");
                    copyGeneratedAudioTree$walk$11(booleanRef, intRef, path, path2, j, longRef, intRef2, file2, pathResolve);
                } else if (file2.isFile()) {
                    Intrinsics.checkNotNull(file2);
                    Intrinsics.checkNotNull(pathNormalize);
                    Long lCopyFile = copyFile(file2, pathNormalize, j - longRef.element);
                    if (lCopyFile == null) {
                        booleanRef.element = true;
                        return;
                    } else {
                        longRef.element += lCopyFile.longValue();
                        intRef2.element++;
                    }
                } else {
                    intRef.element++;
                }
            }
        }
    }

    private static final Long copyFile(File file, Path path, long j) throws IOException {
        Path parent = path.getParent();
        if (parent != null) {
            mkdirs(parent);
        }
        InputStream inputStreamNewInputStream = Files.newInputStream(file.toPath(), new OpenOption[0]);
        try {
            InputStream inputStream = inputStreamNewInputStream;
            OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
            try {
                OutputStream outputStream = outputStreamNewOutputStream;
                byte[] bArr = new byte[65536];
                long j2 = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStreamNewOutputStream, null);
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStreamNewInputStream, null);
                        return Long.valueOf(j2);
                    }
                    j2 += (long) i;
                    if (j2 > j) {
                        CloseableKt.closeFinally(outputStreamNewOutputStream, null);
                        CloseableKt.closeFinally(inputStreamNewInputStream, null);
                        return null;
                    }
                    outputStream.write(bArr, 0, i);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(inputStreamNewInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(outputStreamNewOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    private static final void mkdirs(Path path) throws IOException {
        File file = path.toFile();
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("cannot create directory: " + path);
        }
    }
}
