package com.wangzan101.mika.cap.sandbox;

import android.content.Context;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SandboxDirs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020&J2\u0010'\u001a\u0002H(\"\u0004\b\u0000\u0010(2\u001c\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H(0+\u0012\u0006\u0012\u0004\u0018\u00010\u00010*H\u0086@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020.2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020&H\u0086@¢\u0006\u0002\u00102J\u000e\u00103\u001a\u00020.2\u0006\u0010!\u001a\u00020\u0003J\u0010\u00101\u001a\u00020&2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020&H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0010¨\u00067"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxDirs;", "", "root", "Ljava/io/File;", "tmp", "nativeDir", "gate", "Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "tree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;Lcom/wangzan101/mika/core/workspace/SandboxTree;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getRoot", "()Ljava/io/File;", "getTmp", "getNativeDir", "getGate", "()Lcom/wangzan101/mika/core/workspace/WorkspaceFileGate;", "getTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", "rootfs", "getRootfs", "work", "getWork", "skills", "getSkills", "procStandIns", "getProcStandIns", "mcpCache", "getMcpCache", VoiceVendors.F_WORKSPACE, "key", "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "lib", "name", "", "exclusiveWrite", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkspace", "", "(Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkDir", "dirName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureBindSources", "conversationDirName", "id", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxDirs {
    private final WorkspaceFileGate gate;
    private final File nativeDir;
    private final File root;
    private final File tmp;
    private final SandboxTree tree;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex SAFE_ID = new Regex("^[A-Za-z0-9_-]{1,100}$");

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxDirs$deleteWorkDir$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxDirs", f = "SandboxDirs.kt", i = {0}, l = {59, 60}, m = "deleteWorkDir", n = {"dirName"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxDirs.this.deleteWorkDir(null, this);
        }
    }

    public SandboxDirs(File root, File tmp, File nativeDir, WorkspaceFileGate gate, SandboxTree tree) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(tmp, "tmp");
        Intrinsics.checkNotNullParameter(nativeDir, "nativeDir");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(tree, "tree");
        this.root = root;
        this.tmp = tmp;
        this.nativeDir = nativeDir;
        this.gate = gate;
        this.tree = tree;
    }

    public final File getNativeDir() {
        return this.nativeDir;
    }

    public final File getRoot() {
        return this.root;
    }

    public final File getTmp() {
        return this.tmp;
    }

    public final WorkspaceFileGate getGate() {
        return this.gate;
    }

    public final SandboxTree getTree() {
        return this.tree;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SandboxDirs(Context context) {
        this(new File(context.getFilesDir(), SandboxGroupKt.SANDBOX), new File(context.getCacheDir(), "proot-tmp"), new File(context.getApplicationInfo().nativeLibraryDir), AndroidFdSys.INSTANCE.getGate(), SandboxOwner.INSTANCE.of(context).getSandboxTree());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final File getRootfs() {
        return new File(this.root, "rootfs");
    }

    public final File getWork() {
        return new File(this.root, "work");
    }

    public final File getSkills() {
        return new File(this.root, "skills");
    }

    public final File getProcStandIns() {
        return new File(this.root, "proc");
    }

    public final File getMcpCache() {
        return new File(this.root, "mcp-cache");
    }

    public final File workspace(WorkspaceKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new File(getWork(), dirName(key));
    }

    public final File lib(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(this.nativeDir, name);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxDirs$exclusiveWrite$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxDirs$exclusiveWrite$2", f = "SandboxDirs.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    static final class C09992<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09992(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C09992> continuation) {
            super(1, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C09992(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super T> continuation) {
            return ((C09992) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxDirs$exclusiveWrite$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SandboxDirs.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxDirs$exclusiveWrite$2$1", f = "SandboxDirs.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$block = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$block, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    this.label = 1;
                    obj = function1.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$block, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final <T> Object exclusiveWrite(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return this.tree.exclusive(new C09992(function1, null), continuation);
    }

    public final Object deleteWorkspace(WorkspaceKey workspaceKey, Continuation<? super Unit> continuation) {
        String name = workspace(workspaceKey).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Object objDeleteWorkDir = deleteWorkDir(name, continuation);
        return objDeleteWorkDir == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteWorkDir : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxDirs$deleteWorkDir$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxDirs$deleteWorkDir$2", f = "SandboxDirs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $dirName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$dirName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SandboxDirs.this.new AnonymousClass2(this.$dirName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!Files.exists(new File(SandboxDirs.this.getWork(), this.$dirName).toPath(), LinkOption.NOFOLLOW_LINKS));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object deleteWorkDir(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, null);
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return Unit.INSTANCE;
        }
        if (((Boolean) objWithContext).booleanValue()) {
            return Unit.INSTANCE;
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(str, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (exclusiveWrite(anonymousClass3, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.sandbox.SandboxDirs$deleteWorkDir$3, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.sandbox.SandboxDirs$deleteWorkDir$3", f = "SandboxDirs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $dirName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$dirName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxDirs.this.new AnonymousClass3(this.$dirName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SandboxError {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SandboxDirs.this.getGate().deleteTree(SandboxDirs.this.getWork(), this.$dirName);
            return Unit.INSTANCE;
        }
    }

    public final void ensureBindSources(File workspace) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Iterator it = CollectionsKt.listOf((Object[]) new File[]{workspace, getSkills(), this.tmp, getMcpCache()}).iterator();
        while (it.hasNext()) {
            ((File) it.next()).mkdirs();
        }
    }

    private final String dirName(WorkspaceKey key) {
        if (key instanceof WorkspaceKey.Project) {
            return "p-" + ((WorkspaceKey.Project) key).getId();
        }
        if (key instanceof WorkspaceKey.Conversation) {
            return conversationDirName(((WorkspaceKey.Conversation) key).getId());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String conversationDirName(String id) throws NoSuchAlgorithmException {
        if (SAFE_ID.matches(id)) {
            return "c-" + id;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = id.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return "h-" + StringsKt.take(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.cap.sandbox.SandboxDirs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxDirs.conversationDirName$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence conversationDirName$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/SandboxDirs$Companion;", "", "<init>", "()V", "SAFE_ID", "Lkotlin/text/Regex;", "getSAFE_ID", "()Lkotlin/text/Regex;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getSAFE_ID() {
            return SandboxDirs.SAFE_ID;
        }
    }
}
