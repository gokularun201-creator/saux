package com.wangzan101.mika.core.cap.sandbox;

import com.wangzan101.mika.cap.web.UploadStaging;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.workspace.GatedFile;
import com.wangzan101.mika.core.workspace.WorkspaceFileGate;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.SandboxTools$shareFile$3$1", f = "SandboxTools.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {})
final class SandboxTools$shareFile$3$1 extends SuspendLambda implements Function1<Continuation<? super ToolExecution>, Object> {
    final /* synthetic */ Args $a;
    final /* synthetic */ String $target;
    final /* synthetic */ String $ws;
    int label;
    final /* synthetic */ SandboxTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$shareFile$3$1(SandboxTools sandboxTools, String str, Args args, String str2, Continuation<? super SandboxTools$shareFile$3$1> continuation) {
        super(1, continuation);
        this.this$0 = sandboxTools;
        this.$ws = str;
        this.$a = args;
        this.$target = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SandboxTools$shareFile$3$1(this.this$0, this.$ws, this.$a, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ToolExecution> continuation) {
        return ((SandboxTools$shareFile$3$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.sandbox.SandboxTools$shareFile$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.sandbox.SandboxTools$shareFile$3$1$1", f = "SandboxTools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Args $a;
        final /* synthetic */ String $target;
        final /* synthetic */ String $ws;
        int label;
        final /* synthetic */ SandboxTools this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SandboxTools sandboxTools, String str, Args args, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sandboxTools;
            this.$ws = str;
            this.$a = args;
            this.$target = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$ws, this.$a, this.$target, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SandboxTools sandboxTools = this.this$0;
            String str = this.$ws;
            String strStr$default = Args.str$default(this.$a, "path", 0, 4096, 2, null);
            Intrinsics.checkNotNull(strStr$default);
            SandboxTools.Target targetResolve = sandboxTools.resolve(str, strStr$default, false);
            if (targetResolve == null) {
                return this.this$0.outside();
            }
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.this$0.sandbox.getFiles(), targetResolve.getRoot(), targetResolve.getRel(), null, 4, null);
            SandboxTools sandboxTools2 = this.this$0;
            Args args = this.$a;
            String str2 = this.$target;
            try {
                GatedFile gatedFile = gatedFileOpenRead$default;
                if (gatedFile.getSize() > 1048576) {
                    ToolExecution toolExecutionFail$default = SandboxTools.fail$default(sandboxTools2, UploadStaging.FILE_TOO_LARGE, "Granted-folder text files are limited to 1 MiB.", false, 4, null);
                    CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                    return toolExecutionFail$default;
                }
                ToolExecution toolExecutionWriteFolder = sandboxTools2.writeFolder(args, str2, gatedFile.read(0L, (int) gatedFile.getSize()), false);
                if (Intrinsics.areEqual(toolExecutionWriteFolder.getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                    toolExecutionWriteFolder = new ToolExecution(new JsonObject(MapsKt.plus(toolExecutionWriteFolder.getContent(), TuplesKt.to("savedAs", JsonElementKt.JsonPrimitive(str2)))), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                }
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return toolExecutionWriteFolder;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, this.$ws, this.$a, this.$target, null), this);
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
