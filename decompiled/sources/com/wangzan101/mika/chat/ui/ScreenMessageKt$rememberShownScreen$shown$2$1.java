package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.ProduceStateScope;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ScreenMessage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/chat/ui/ShownScreen;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ScreenMessageKt$rememberShownScreen$shown$2$1", f = "ScreenMessage.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
final class ScreenMessageKt$rememberShownScreen$shown$2$1 extends SuspendLambda implements Function2<ProduceStateScope<ShownScreen>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $conversationId;
    final /* synthetic */ String $id;
    final /* synthetic */ ScreenShots $shots;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenMessageKt$rememberShownScreen$shown$2$1(String str, ScreenShots screenShots, String str2, Continuation<? super ScreenMessageKt$rememberShownScreen$shown$2$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$shots = screenShots;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenMessageKt$rememberShownScreen$shown$2$1 screenMessageKt$rememberShownScreen$shown$2$1 = new ScreenMessageKt$rememberShownScreen$shown$2$1(this.$conversationId, this.$shots, this.$id, continuation);
        screenMessageKt$rememberShownScreen$shown$2$1.L$0 = obj;
        return screenMessageKt$rememberShownScreen$shown$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<ShownScreen> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ScreenMessageKt$rememberShownScreen$shown$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Throwable th;
        ProduceStateScope produceStateScope2;
        Object objM9749constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Object obj2 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
            String str = this.$conversationId;
            if (str != null) {
                ScreenShots screenShots = this.$shots;
                String str2 = this.$id;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.L$0 = produceStateScope;
                    this.label = 1;
                    Object objLoad = screenShots.load(str, str2, this);
                    if (objLoad == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objLoad;
                    produceStateScope2 = produceStateScope;
                } catch (Throwable th2) {
                    th = th2;
                    produceStateScope2 = produceStateScope;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            produceStateScope.setValue(obj2);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        produceStateScope2 = (ProduceStateScope) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
        } catch (Throwable th3) {
            th = th3;
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        objM9749constructorimpl = Result.m9749constructorimpl((ShownScreen) obj);
        obj2 = (ShownScreen) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        produceStateScope = produceStateScope2;
        produceStateScope.setValue(obj2);
        return Unit.INSTANCE;
    }
}
