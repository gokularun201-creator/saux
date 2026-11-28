package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/selfcheck/CheckOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$runScreenOffStages$treeReadable$1", f = "AndroidSelfCheck.kt", i = {0}, l = {277}, m = "invokeSuspend", n = {"readFailure"}, s = {"L$0"})
final class AndroidSelfCheck$runScreenOffStages$treeReadable$1 extends SuspendLambda implements Function1<Continuation<? super CheckOutcome>, Object> {
    final /* synthetic */ String $pkg;
    final /* synthetic */ AndroidScreen $s;
    final /* synthetic */ Function0<Boolean> $valid;
    Object L$0;
    int label;
    final /* synthetic */ AndroidSelfCheck this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$runScreenOffStages$treeReadable$1(AndroidSelfCheck androidSelfCheck, AndroidScreen androidScreen, String str, Function0<Boolean> function0, Continuation<? super AndroidSelfCheck$runScreenOffStages$treeReadable$1> continuation) {
        super(1, continuation);
        this.this$0 = androidSelfCheck;
        this.$s = androidScreen;
        this.$pkg = str;
        this.$valid = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$runScreenOffStages$treeReadable$1(this.this$0, this.$s, this.$pkg, this.$valid, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super CheckOutcome> continuation) {
        return ((AndroidSelfCheck$runScreenOffStages$treeReadable$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.IntRef intRef;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = R.string.selfcheck_screen_off_no_app_window;
            this.L$0 = intRef2;
            this.label = 1;
            Object objPoll = this.this$0.poll(5000L, new AndroidSelfCheck$runScreenOffStages$treeReadable$1$readable$1(this.$s, this.$pkg, intRef2, this.$valid, null), this);
            if (objPoll == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objPoll;
            intRef = intRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return CheckOutcome.INSTANCE.pass(UiTextKt.tr(R.string.selfcheck_screen_off_tree_readable, new Object[0]));
        }
        return CheckOutcome.INSTANCE.fail(UiTextKt.tr(intRef.element, new Object[0]), Advice.ReadFailed);
    }
}
