package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WebTypingOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebTypingOpsKt$clear$cleared$1", f = "WebTypingOps.kt", i = {0}, l = {141, 142}, m = "invokeSuspend", n = {"$this$cdp"}, s = {"L$0"})
final class WebTypingOpsKt$clear$cleared$1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    WebTypingOpsKt$clear$cleared$1(Continuation<? super WebTypingOpsKt$clear$cleared$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WebTypingOpsKt$clear$cleared$1 webTypingOpsKt$clear$cleared$1 = new WebTypingOpsKt$clear$cleared$1(continuation);
        webTypingOpsKt$clear$cleared$1.L$0 = obj;
        return webTypingOpsKt$clear$cleared$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
        return ((WebTypingOpsKt$clear$cleared$1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InputTrack inputTrack;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            inputTrack = (InputTrack) this.L$0;
            this.L$0 = inputTrack;
            this.label = 1;
            if (CdpInputKt.pressCombo(inputTrack, WebScreen.INSTANCE.getSELECT_ALL(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                inputTrack = (InputTrack) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        this.L$0 = null;
        this.label = 2;
        if (CdpInputKt.pressCombo(inputTrack, WebScreen.INSTANCE.getBACKSPACE(), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
