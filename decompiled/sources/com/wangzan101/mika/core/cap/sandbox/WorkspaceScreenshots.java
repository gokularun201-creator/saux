package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: WorkspaceScreenshots.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/WorkspaceScreenshots;", "", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", VoiceVendors.F_WORKSPACE, "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;)V", "save", "raw", "png", "", "(Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WorkspaceScreenshots {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_BYTES = 20971520;

    @Deprecated
    public static final long MIN_FREE = 524288000;

    @Deprecated
    public static final long WORKSPACE_MAX = 4294967296L;
    private final SandboxPort sandbox;
    private final Function0<String> workspace;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots$save$2, reason: invalid class name */
    /* JADX INFO: compiled from: WorkspaceScreenshots.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots$save$2", f = "WorkspaceScreenshots.kt", i = {}, l = {12}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
        final /* synthetic */ byte[] $png;
        final /* synthetic */ String $raw;
        int label;
        final /* synthetic */ WorkspaceScreenshots this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, byte[] bArr, WorkspaceScreenshots workspaceScreenshots, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$raw = str;
            this.$png = bArr;
            this.this$0 = workspaceScreenshots;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$raw, this.$png, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots$save$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: WorkspaceScreenshots.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots$save$2$1", f = "WorkspaceScreenshots.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ byte[] $png;
            final /* synthetic */ String $raw;
            int label;
            final /* synthetic */ WorkspaceScreenshots this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, byte[] bArr, WorkspaceScreenshots workspaceScreenshots, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$raw = str;
                this.$png = bArr;
                this.this$0 = workspaceScreenshots;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$raw, this.$png, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws IOException, SandboxError {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String strNormalize$default = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, this.$raw, null, 2, null);
                if (strNormalize$default != null) {
                    if (!SandboxPaths.INSTANCE.isWritable(strNormalize$default) || Intrinsics.areEqual(strNormalize$default, SandboxPaths.WORKSPACE)) {
                        strNormalize$default = null;
                    }
                    if (strNormalize$default != null) {
                        if (!StringsKt.endsWith(strNormalize$default, ".png", true)) {
                            throw new SandboxError("invalid_arguments", "savePath must end in .png.", true);
                        }
                        byte[] bArr = this.$png;
                        if (bArr.length != 0 && bArr.length <= 20971520) {
                            String str = (String) this.this$0.workspace.invoke();
                            if (this.this$0.sandbox.freeBytes() - ((long) this.$png.length) >= 524288000 && this.this$0.sandbox.workspaceBytes(str) + ((long) this.$png.length) <= 4294967296L) {
                                Pair<File, String> pairHostRoot = this.this$0.sandbox.hostRoot(str, strNormalize$default, true);
                                if (pairHostRoot == null) {
                                    throw new SandboxError(WorkspaceFileGate.OUTSIDE, "savePath must be under /workspace.", true);
                                }
                                File fileComponent1 = pairHostRoot.component1();
                                String strComponent2 = pairHostRoot.component2();
                                JobKt.ensureActive(getContext());
                                GatedFile gatedFileCreateNew$default = WorkspaceFileGate.createNew$default(this.this$0.sandbox.getFiles(), fileComponent1, strComponent2, null, 4, null);
                                try {
                                    GatedFile gatedFile = gatedFileCreateNew$default;
                                    try {
                                        gatedFile.write(this.$png);
                                        JobKt.ensureActive(getContext());
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(gatedFileCreateNew$default, null);
                                        return strNormalize$default;
                                    } catch (Throwable th) {
                                        gatedFile.delete();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(gatedFileCreateNew$default, th2);
                                        throw th3;
                                    }
                                }
                            }
                            throw new SandboxError("storage_low", "Not enough space to save this screenshot.", true);
                        }
                        throw new SandboxError(UploadStaging.FILE_TOO_LARGE, "The screenshot must be nonempty and at most 20 MB.", true);
                    }
                }
                throw new SandboxError(WorkspaceFileGate.OUTSIDE, "savePath must be under /workspace.", true);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$raw, this.$png, this.this$0, null), this);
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

    public WorkspaceScreenshots(SandboxPort sandbox, Function0<String> workspace) {
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        this.sandbox = sandbox;
        this.workspace = workspace;
    }

    public final Object save(String str, byte[] bArr, Continuation<? super String> continuation) {
        return this.sandbox.getTree().shared(new AnonymousClass2(str, bArr, this, null), continuation);
    }

    /* JADX INFO: compiled from: WorkspaceScreenshots.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/WorkspaceScreenshots$Companion;", "", "<init>", "()V", "MAX_BYTES", "", "MIN_FREE", "", "WORKSPACE_MAX", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
