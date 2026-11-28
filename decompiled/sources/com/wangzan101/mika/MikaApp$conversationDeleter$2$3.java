package com.wangzan101.mika;

import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.task.ui.TaskReportViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "id", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$conversationDeleter$2$3", f = "MikaApp.kt", i = {}, l = {TaskReportViewModel.TRANSITION_MS}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$conversationDeleter$2$3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$conversationDeleter$2$3(MikaApp mikaApp, Continuation<? super MikaApp$conversationDeleter$2$3> continuation) {
        super(2, continuation);
        this.$app = mikaApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MikaApp$conversationDeleter$2$3 mikaApp$conversationDeleter$2$3 = new MikaApp$conversationDeleter$2$3(this.$app, continuation);
        mikaApp$conversationDeleter$2$3.L$0 = obj;
        return mikaApp$conversationDeleter$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((MikaApp$conversationDeleter$2$3) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            if (new SandboxDirs(this.$app).deleteWorkspace(new WorkspaceKey.Conversation(str), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
