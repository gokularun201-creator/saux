package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.core.cap.web.PageText;
import com.wangzan101.mika.core.cap.web.WebDialogOpen;
import com.wangzan101.mika.core.cap.web.WebTabCrashed;
import com.wangzan101.mika.core.cap.web.WebTabHandedOver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.selfcheck.AndroidSelfCheck$browser$clicked$1", f = "AndroidSelfCheck.kt", i = {}, l = {622}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSelfCheck$browser$clicked$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $clickedText;
    final /* synthetic */ AndroidSelfCheck.Web $w;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSelfCheck$browser$clicked$1(AndroidSelfCheck.Web web, String str, Continuation<? super AndroidSelfCheck$browser$clicked$1> continuation) {
        super(1, continuation);
        this.$w = web;
        this.$clickedText = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AndroidSelfCheck$browser$clicked$1(this.$w, this.$clickedText, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((AndroidSelfCheck$browser$clicked$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws WebTabCrashed, WebTabHandedOver, WebDialogOpen {
        SelfCheckText selfCheckText;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SelfCheckText selfCheckText2 = SelfCheckText.INSTANCE;
            this.L$0 = selfCheckText2;
            this.label = 1;
            Object page = this.$w.getScreen().readPage(4000, 0, false, this);
            if (page == coroutine_suspended) {
                return coroutine_suspended;
            }
            selfCheckText = selfCheckText2;
            obj = page;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            selfCheckText = (SelfCheckText) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(selfCheckText.contains(((PageText) obj).getText(), this.$clickedText));
    }
}
