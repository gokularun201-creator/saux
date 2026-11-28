package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SkillsSync.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ%\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0002\b!J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J!\u0010%\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0002\b&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR0\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u000e\u0010#\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SkillsSync;", "", "<init>", "()V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "packaged", "", "", "", "getPackaged", "()Ljava/util/Map;", "packaged$delegate", "Lkotlin/Lazy;", "extraForTests", "getExtraForTests$annotations", "getExtraForTests", "setExtraForTests", "(Ljava/util/Map;)V", "bundled", "getBundled", "sync", "", "dirs", "Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "files", "proceed", "Lkotlin/Function0;", "", "(Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matches", "rel", "expected", "matches$app_release", "onDisk", "MAX_ON_DISK", "", "hashOf", "hashOf$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillsSync {
    private static final long MAX_ON_DISK = 67108864;
    public static final SkillsSync INSTANCE = new SkillsSync();
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: packaged$delegate, reason: from kotlin metadata */
    private static final Lazy packaged = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SkillsSync$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SkillsSync.packaged_delegate$lambda$0();
        }
    });
    private static volatile Map<String, byte[]> extraForTests = MapsKt.emptyMap();
    public static final int $stable = 8;

    public static /* synthetic */ void getExtraForTests$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sync$lambda$1() {
        return true;
    }

    private SkillsSync() {
    }

    private final Map<String, byte[]> getPackaged() {
        return (Map) packaged.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map packaged_delegate$lambda$0() {
        return GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null).scriptFiles();
    }

    public final Map<String, byte[]> getExtraForTests() {
        return extraForTests;
    }

    public final void setExtraForTests(Map<String, byte[]> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        extraForTests = map;
    }

    public final Map<String, byte[]> getBundled() {
        boolean zIsEmpty = extraForTests.isEmpty();
        Map<String, byte[]> packaged2 = getPackaged();
        return zIsEmpty ? packaged2 : MapsKt.plus(packaged2, extraForTests);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SkillsSync$sync$3, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsSync.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SkillsSync$sync$3", f = "SkillsSync.kt", i = {0, 1}, l = {118, 41}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ SandboxDirs $dirs;
        final /* synthetic */ Map<String, byte[]> $files;
        final /* synthetic */ Function0<Boolean> $proceed;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Boolean> function0, SandboxDirs sandboxDirs, Map<String, byte[]> map, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$proceed = function0;
            this.$dirs = sandboxDirs;
            this.$files = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$proceed, this.$dirs, this.$files, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Mutex mutex;
            Function0<Boolean> function0;
            SandboxDirs sandboxDirs;
            Map<String, byte[]> map;
            Throwable th;
            Mutex mutex2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    mutex = SkillsSync.lock;
                    function0 = this.$proceed;
                    SandboxDirs sandboxDirs2 = this.$dirs;
                    Map<String, byte[]> map2 = this.$files;
                    this.L$0 = mutex;
                    this.L$1 = function0;
                    this.L$2 = sandboxDirs2;
                    this.L$3 = map2;
                    this.label = 1;
                    if (mutex.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sandboxDirs = sandboxDirs2;
                    map = map2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        mutex2 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Unit unit = Unit.INSTANCE;
                            mutex2.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            th = th2;
                            mutex2.unlock(null);
                            throw th;
                        }
                    }
                    map = (Map) this.L$3;
                    sandboxDirs = (SandboxDirs) this.L$2;
                    function0 = (Function0) this.L$1;
                    Mutex mutex3 = (Mutex) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex3;
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                SkillsSync$sync$3$1$1 skillsSync$sync$3$1$1 = new SkillsSync$sync$3$1$1(function0, sandboxDirs, map, null);
                this.L$0 = mutex;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                if (BuildersKt.withContext(io2, skillsSync$sync$3$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                Mutex mutex4 = mutex;
                th = th3;
                mutex2 = mutex4;
                mutex2.unlock(null);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object sync$default(SkillsSync skillsSync, SandboxDirs sandboxDirs, Map map, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = skillsSync.getBundled();
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.cap.sandbox.SkillsSync$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(SkillsSync.sync$lambda$1());
                }
            };
        }
        return skillsSync.sync(sandboxDirs, map, function0, continuation);
    }

    public final Object sync(SandboxDirs sandboxDirs, Map<String, byte[]> map, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        Object objShared = sandboxDirs.getTree().shared(new AnonymousClass3(function0, sandboxDirs, map, null), continuation);
        return objShared == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShared : Unit.INSTANCE;
    }

    public final boolean matches$app_release(SandboxDirs dirs, String rel, byte[] expected) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(rel, "rel");
        Intrinsics.checkNotNullParameter(expected, "expected");
        try {
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(dirs.getGate(), dirs.getSkills(), rel, null, 4, null);
            try {
                GatedFile gatedFile = gatedFileOpenRead$default;
                boolean z = gatedFile.getSize() == ((long) expected.length) && Arrays.equals(gatedFile.read(0L, expected.length), expected);
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (SandboxError | IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, byte[]> onDisk(SandboxDirs dirs) {
        Path path = dirs.getSkills().toPath();
        int i = 1;
        if (!Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Stream<Path> streamWalk = Files.walk(path, new FileVisitOption[0]);
            try {
                long size = 0;
                for (Path path2 : streamWalk) {
                    if (!Intrinsics.areEqual(path2, path)) {
                        LinkOption[] linkOptionArr = new LinkOption[i];
                        linkOptionArr[0] = LinkOption.NOFOLLOW_LINKS;
                        if (!Files.isDirectory(path2, linkOptionArr)) {
                            LinkOption[] linkOptionArr2 = new LinkOption[i];
                            linkOptionArr2[0] = LinkOption.NOFOLLOW_LINKS;
                            if (!Files.isRegularFile(path2, linkOptionArr2)) {
                                AutoCloseableKt.closeFinally(streamWalk, null);
                                return null;
                            }
                            Path pathRelativize = path.relativize(path2);
                            Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
                            String strJoinToString$default = CollectionsKt.joinToString$default(pathRelativize, "/", null, null, 0, null, null, 62, null);
                            HashMap map2 = map;
                            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(dirs.getGate(), dirs.getSkills(), strJoinToString$default, null, 4, null);
                            try {
                                GatedFile gatedFile = gatedFileOpenRead$default;
                                size += gatedFile.getSize();
                                if (size > MAX_ON_DISK) {
                                    CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                                    AutoCloseableKt.closeFinally(streamWalk, null);
                                    return null;
                                }
                                byte[] bArr = gatedFile.read(0L, (int) gatedFile.getSize());
                                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                                map2.put(strJoinToString$default, bArr);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                                    throw th2;
                                }
                            }
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                AutoCloseableKt.closeFinally(streamWalk, th);
                                throw th3;
                            }
                        }
                    }
                    map = map;
                    i = 1;
                }
                HashMap map3 = map;
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(streamWalk, null);
                return map3;
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (SandboxError | IOException | UncheckedIOException unused) {
            return null;
        }
    }

    public final String hashOf$app_release(Map<String, byte[]> files) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(files, "files");
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        for (Map.Entry entry : MapsKt.toSortedMap(files).entrySet()) {
            String str = (String) entry.getKey();
            byte[] bArr = (byte[]) entry.getValue();
            Intrinsics.checkNotNull(str);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            messageDigest.update(bytes);
            messageDigest.update((byte) 0);
            byte[] bytes2 = String.valueOf(bArr.length).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            messageDigest.update(bytes2);
            messageDigest.update((byte) 0);
            messageDigest.update(bArr);
        }
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.SkillsSync$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillsSync.hashOf$lambda$5(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashOf$lambda$5(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
