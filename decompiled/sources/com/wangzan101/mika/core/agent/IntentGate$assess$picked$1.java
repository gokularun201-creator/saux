package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.decision.DecisionChoice;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.prompt.Prompts;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: IntentGate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/decision/DecisionChoice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.IntentGate$assess$picked$1", f = "IntentGate.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
final class IntentGate$assess$picked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DecisionChoice>, Object> {
    final /* synthetic */ String $prior;
    final /* synthetic */ String $task;
    int label;
    final /* synthetic */ IntentGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IntentGate$assess$picked$1(IntentGate intentGate, String str, String str2, Continuation<? super IntentGate$assess$picked$1> continuation) {
        super(2, continuation);
        this.this$0 = intentGate;
        this.$task = str;
        this.$prior = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IntentGate$assess$picked$1(this.this$0, this.$task, this.$prior, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DecisionChoice> continuation) {
        return ((IntentGate$assess$picked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DecisionModel decisionModel = this.this$0.decision;
            String str = this.$task;
            String str2 = this.$prior;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "currentMessage", str);
            JsonElementBuildersKt.put(jsonObjectBuilder, "recentContext", str2);
            this.label = 1;
            obj = decisionModel.choose(jsonObjectBuilder.build(), Prompts.INSTANCE.role("intent_decision"), IntentGate.OPTIONS, null, this);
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
