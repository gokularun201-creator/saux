package com.wangzan101.mika.selfcheck;

import android.graphics.Bitmap;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.FrameMath;
import com.wangzan101.mika.core.selfcheck.Advice;
import com.wangzan101.mika.core.selfcheck.CheckOutcome;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$frameReadable$1", f = "AndroidSelfCheck.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$runScreenOffStages$frameReadable$1 extends SuspendLambda implements Function1<Continuation<? super CheckOutcome>, Object> {
    final /* synthetic */ AgentDisplay $d;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$runScreenOffStages$frameReadable$1(AndroidSelfCheck androidSelfCheck, AgentDisplay agentDisplay, Continuation<? super AndroidSelfCheck$runScreenOffStages$frameReadable$1> continuation) {
        super(1, continuation);
        this.this$0 = androidSelfCheck;
        this.$d = agentDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$runScreenOffStages$frameReadable$1(this.this$0, this.$d, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CheckOutcome> continuation) {
        return ((AndroidSelfCheck$runScreenOffStages$frameReadable$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.awaitFrame(this.$d, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap == null) {
            return CheckOutcome.INSTANCE.fail(UiTextKt.tr(R.string.selfcheck_screen_off_no_frame, new Object[0]), Advice.BlankFrames);
        }
        try {
            boolean zIsBlack = FrameMath.INSTANCE.isBlack(bitmap.getWidth(), bitmap.getHeight(), new AndroidSelfCheck$runScreenOffStages$frameReadable$1$black$1(bitmap));
            bitmap.recycle();
            if (zIsBlack) {
                return CheckOutcome.INSTANCE.fail(UiTextKt.tr(R.string.selfcheck_screen_off_black_frame, new Object[0]), Advice.BlankFrames);
            }
            return CheckOutcome.INSTANCE.pass(UiTextKt.tr(R.string.selfcheck_screen_off_frame_readable, new Object[0]));
        } catch (Throwable th) {
            bitmap.recycle();
            throw th;
        }
    }
}
