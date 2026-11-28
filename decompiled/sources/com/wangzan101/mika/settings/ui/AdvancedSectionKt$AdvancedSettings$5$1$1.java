package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.cap.sandbox.SandboxUsageReader;
import com.wangzan101.mika.cap.sandbox.WorkspaceUsage;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.AdvancedSectionKt$AdvancedSettings$5$1$1", f = "AdvancedSection.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
final class AdvancedSectionKt$AdvancedSettings$5$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ SandboxUsageReader $usageReader;
    final /* synthetic */ WorkspaceUsage $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AdvancedSectionKt$AdvancedSettings$5$1$1(SandboxUsageReader sandboxUsageReader, WorkspaceUsage workspaceUsage, Continuation<? super AdvancedSectionKt$AdvancedSettings$5$1$1> continuation) {
        super(1, continuation);
        this.$usageReader = sandboxUsageReader;
        this.$w = workspaceUsage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AdvancedSectionKt$AdvancedSettings$5$1$1(this.$usageReader, this.$w, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((AdvancedSectionKt$AdvancedSettings$5$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.$usageReader.clear(this.$w.getDirName(), this) == coroutine_suspended) {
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
