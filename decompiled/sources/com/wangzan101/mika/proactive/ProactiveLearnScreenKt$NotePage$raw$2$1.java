package com.wangzan101.mika.proactive;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.proactive.DigestNote;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/wangzan101/mika/proactive/RawNotices;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$raw$2$1", f = "ProactiveLearnScreen.kt", i = {}, l = {723}, m = "invokeSuspend", n = {}, s = {})
final class ProactiveLearnScreenKt$NotePage$raw$2$1 extends SuspendLambda implements Function2<ProduceStateScope<RawNotices>, Continuation<? super Unit>, Object> {
    final /* synthetic */ DigestNote $n;
    final /* synthetic */ KnowUi $ui;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveLearnScreenKt$NotePage$raw$2$1(KnowUi knowUi, DigestNote digestNote, Continuation<? super ProactiveLearnScreenKt$NotePage$raw$2$1> continuation) {
        super(2, continuation);
        this.$ui = knowUi;
        this.$n = digestNote;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProactiveLearnScreenKt$NotePage$raw$2$1 proactiveLearnScreenKt$NotePage$raw$2$1 = new ProactiveLearnScreenKt$NotePage$raw$2$1(this.$ui, this.$n, continuation);
        proactiveLearnScreenKt$NotePage$raw$2$1.L$0 = obj;
        return proactiveLearnScreenKt$NotePage$raw$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<RawNotices> produceStateScope, Continuation<? super Unit> continuation) {
        return ((ProactiveLearnScreenKt$NotePage$raw$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProduceStateScope produceStateScope2 = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope2;
            this.label = 1;
            Object objLearnRaw$app_release = this.$ui.getRuntime().learnRaw$app_release(this.$n, this);
            if (objLearnRaw$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objLearnRaw$app_release;
            produceStateScope = produceStateScope2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        produceStateScope.setValue(obj);
        return Unit.INSTANCE;
    }
}
