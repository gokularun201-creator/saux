package com.wangzan101.mika.core.cap.sandbox;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.DeviceFileSearchQuery;
import com.wangzan101.mika.core.workspace.DeviceFileSearchResult;
import com.wangzan101.mika.core.workspace.SandboxError;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: FolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0005H&J*\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles;", "", "list", "Lcom/wangzan101/mika/core/cap/sandbox/FolderPage;", "path", "", "search", "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchResult;", SearchIntents.EXTRA_QUERY, "Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;", "(Lcom/wangzan101/mika/core/workspace/DeviceFileSearchQuery;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "", "write", "content", "expectedHash", "append", "", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FolderFiles {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int MAX_BYTES = 1048576;

    FolderPage list(String path);

    byte[] read(String path);

    Object search(DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation);

    byte[] write(String path, byte[] content, String expectedHash, boolean append);

    /* JADX INFO: compiled from: FolderFiles.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object search(FolderFiles folderFiles, DeviceFileSearchQuery deviceFileSearchQuery, Continuation<? super DeviceFileSearchResult> continuation) throws SandboxError {
            throw new SandboxError("unsupported", "This folder provider does not support search.", true);
        }
    }

    /* JADX INFO: compiled from: FolderFiles.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/FolderFiles$Companion;", "", "<init>", "()V", "MAX_BYTES", "", "owns", "", "path", "", "hash", "bytes", "", "parts", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int MAX_BYTES = 1048576;

        private Companion() {
        }

        public final boolean owns(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            return Intrinsics.areEqual(path, "/folders") || StringsKt.startsWith$default(path, "/folders/", false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence hash$lambda$0(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String hash(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.core.cap.sandbox.FolderFiles$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FolderFiles.Companion.hash$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        public final List<String> parts(String path) throws SandboxError {
            Intrinsics.checkNotNullParameter(path, "path");
            List<String> listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(path, (CharSequence) "/folders/"), new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
            if (StringsKt.startsWith$default(path, "/folders/", false, 2, (Object) null) && path.length() <= 4096) {
                List<String> list = listSplit$default;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (String str : list) {
                        String str2 = str;
                        if (str2.length() != 0 && !Intrinsics.areEqual(str, ".") && !Intrinsics.areEqual(str, "..") && str.length() <= 255) {
                            for (int i = 0; i < str2.length(); i++) {
                                char cCharAt = str2.charAt(i);
                                if (cCharAt >= ' ' && cCharAt != '\\') {
                                }
                            }
                        }
                    }
                }
                return listSplit$default;
            }
            throw new SandboxError("invalid_folder_path", "Use a path returned by list_folder_files, without traversal segments.", true);
        }
    }
}
