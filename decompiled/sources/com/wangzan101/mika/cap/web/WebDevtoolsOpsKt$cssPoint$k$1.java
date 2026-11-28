package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebDevtoolsOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$cssPoint$k$1", f = "WebDevtoolsOps.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
final class WebDevtoolsOpsKt$cssPoint$k$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Double>, Object> {
    final /* synthetic */ WebTab $tab;
    final /* synthetic */ WebScreen $this_cssPoint;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebDevtoolsOpsKt$cssPoint$k$1(WebScreen webScreen, WebTab webTab, Continuation<? super WebDevtoolsOpsKt$cssPoint$k$1> continuation) {
        super(2, continuation);
        this.$this_cssPoint = webScreen;
        this.$tab = webTab;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebDevtoolsOpsKt$cssPoint$k$1 webDevtoolsOpsKt$cssPoint$k$1 = new WebDevtoolsOpsKt$cssPoint$k$1(this.$this_cssPoint, this.$tab, continuation);
        webDevtoolsOpsKt$cssPoint$k$1.L$0 = obj;
        return webDevtoolsOpsKt$cssPoint$k$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Double> continuation) {
        return ((WebDevtoolsOpsKt$cssPoint$k$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InputTrack inputTrack = (InputTrack) this.L$0;
            this.label = 1;
            obj = this.$this_cssPoint.cssScale$app_release(inputTrack, this.$tab, this);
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
