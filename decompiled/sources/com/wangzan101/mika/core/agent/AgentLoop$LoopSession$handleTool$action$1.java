package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.action.FollowUp;
import com.wangzan101.mika.core.action.Presented;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.Outcome;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000;\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"com/wangzan101/mika/core/agent/AgentLoop$LoopSession$handleTool$action$1", "Lcom/wangzan101/mika/core/action/FollowUp;", "resolve", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "exec", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "Lcom/wangzan101/mika/core/action/Presented;", "verdicts", "", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refused", "", "content", "Lkotlinx/serialization/json/JsonObject;", "approve", "request", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "(Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentLoop$LoopSession$handleTool$action$1 implements FollowUp {
    final /* synthetic */ Ref.ObjectRef<String> $advice;
    final /* synthetic */ JsonObject $args;
    final /* synthetic */ ReplyCalls $calls;
    final /* synthetic */ Part.ToolCall $first;
    final /* synthetic */ Function1<String, Unit> $recordReply;
    final /* synthetic */ TaskState.Running $running;
    final /* synthetic */ int $step;
    final /* synthetic */ Verb $verb;
    final /* synthetic */ Ref.BooleanRef $waitsForUser;
    final /* synthetic */ AgentLoop this$0;
    final /* synthetic */ AgentLoop.LoopSession this$1;

    /* JADX WARN: Multi-variable type inference failed */
    AgentLoop$LoopSession$handleTool$action$1(Ref.BooleanRef booleanRef, Function1<? super String, Unit> function1, AgentLoop agentLoop, Part.ToolCall toolCall, int i, TaskState.Running running, AgentLoop.LoopSession loopSession, Verb verb, JsonObject jsonObject, Ref.ObjectRef<String> objectRef, ReplyCalls replyCalls) {
        this.$waitsForUser = booleanRef;
        this.$recordReply = function1;
        this.this$0 = agentLoop;
        this.$first = toolCall;
        this.$step = i;
        this.$running = running;
        this.this$1 = loopSession;
        this.$verb = verb;
        this.$args = jsonObject;
        this.$advice = objectRef;
        this.$calls = replyCalls;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:52:0x013f A[PHI: r10
  0x013f: PHI (r10v13 kotlin.jvm.internal.Ref$ObjectRef) = (r10v10 kotlin.jvm.internal.Ref$ObjectRef), (r10v20 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:43:0x00f8, B:51:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x014b  */
    /* JADX WARN: Code duplicated, block: B:55:0x014e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:59:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0172  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v28, types: [T, com.wangzan101.mika.core.tool.ToolExecution] */
    @Override // com.wangzan101.mika.core.action.FollowUp
    public Object resolve(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) throws Throwable {
        AgentLoop$LoopSession$handleTool$action$1$resolve$1 agentLoop$LoopSession$handleTool$action$1$resolve$1;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        T t;
        Ref.ObjectRef objectRef3;
        boolean z;
        Outcome outcome;
        Outcome.Input input;
        AgentLoop.LoopSession loopSession;
        Object objInput;
        Ref.ObjectRef objectRef4;
        AgentLoop.LoopSession loopSession2;
        Outcome outcome2;
        Outcome.Takeover takeover;
        Object objTakeover;
        Ref.ObjectRef objectRef5;
        T t2;
        Object obj;
        ?? r11;
        if (continuation instanceof AgentLoop$LoopSession$handleTool$action$1$resolve$1) {
            agentLoop$LoopSession$handleTool$action$1$resolve$1 = (AgentLoop$LoopSession$handleTool$action$1$resolve$1) continuation;
            if ((agentLoop$LoopSession$handleTool$action$1$resolve$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$LoopSession$handleTool$action$1$resolve$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$LoopSession$handleTool$action$1$resolve$1 = new AgentLoop$LoopSession$handleTool$action$1$resolve$1(this, continuation);
            }
        } else {
            agentLoop$LoopSession$handleTool$action$1$resolve$1 = new AgentLoop$LoopSession$handleTool$action$1$resolve$1(this, continuation);
        }
        Object obj2 = agentLoop$LoopSession$handleTool$action$1$resolve$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = agentLoop$LoopSession$handleTool$action$1$resolve$1.label;
        if (i != 0) {
            if (i == 1) {
                objectRef3 = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1;
                objectRef2 = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0;
                ResultKt.throwOnFailure(obj2);
                t = obj2;
            } else {
                if (i == 2) {
                    objectRef = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3;
                    input = (Outcome.Input) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2;
                    loopSession2 = (AgentLoop.LoopSession) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1;
                    objectRef4 = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    t2 = obj2;
                    objectRef.element = t2;
                    if (Intrinsics.areEqual(((ToolExecution) objectRef4.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        loopSession2.answered = input.getPrompt();
                    }
                    objectRef = objectRef4;
                    outcome2 = ((ToolExecution) objectRef.element).getOutcome();
                    if (outcome2 instanceof Outcome.Takeover) {
                        takeover = (Outcome.Takeover) outcome2;
                    } else {
                        takeover = null;
                    }
                    if (takeover != null) {
                        AgentLoop agentLoop = this.this$0;
                        TaskState.Running running = this.$running;
                        agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
                        agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef;
                        agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = null;
                        agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = null;
                        agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 3;
                        objTakeover = agentLoop.getUser().takeover(takeover, running, agentLoop$LoopSession$handleTool$action$1$resolve$1);
                        if (objTakeover == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef5 = objectRef;
                        obj = objTakeover;
                    }
                    return objectRef.element;
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef5 = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1;
                objectRef = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
            }
            r11 = (ToolExecution) obj;
            if (r11 == 0) {
                return null;
            }
            objectRef5.element = r11;
            return objectRef.element;
        }
        ResultKt.throwOnFailure(obj2);
        Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        objectRef6.element = toolExecution;
        Outcome outcome3 = ((ToolExecution) objectRef6.element).getOutcome();
        Outcome.Confirm confirm = outcome3 instanceof Outcome.Confirm ? (Outcome.Confirm) outcome3 : null;
        if (confirm != null) {
            AgentLoop agentLoop2 = this.this$0;
            int i2 = this.$step;
            TaskState.Running running2 = this.$running;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef6;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef6;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 1;
            Object objConfirm = agentLoop2.getUser().confirm(confirm, i2, running2, agentLoop$LoopSession$handleTool$action$1$resolve$1);
            if (objConfirm == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef2 = objectRef6;
            t = objConfirm;
            objectRef3 = objectRef2;
        } else {
            objectRef = objectRef6;
        }
        Ref.BooleanRef booleanRef = this.$waitsForUser;
        if (!(((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Input) || (((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Takeover)) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        if (this.$waitsForUser.element) {
            this.$recordReply.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(this.$first.getName()), this.$first.getArgsJson(), true));
        }
        outcome = ((ToolExecution) objectRef.element).getOutcome();
        if (outcome instanceof Outcome.Input) {
            input = (Outcome.Input) outcome;
        } else {
            input = null;
        }
        if (input != null) {
            AgentLoop agentLoop3 = this.this$0;
            TaskState.Running running3 = this.$running;
            loopSession = this.this$1;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = loopSession;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = input;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = objectRef;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 2;
            objInput = agentLoop3.getUser().input(input, running3, agentLoop$LoopSession$handleTool$action$1$resolve$1);
            if (objInput == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef4 = objectRef;
            loopSession2 = loopSession;
            t2 = objInput;
            objectRef.element = t2;
            if (Intrinsics.areEqual(((ToolExecution) objectRef4.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                loopSession2.answered = input.getPrompt();
            }
            objectRef = objectRef4;
            outcome2 = ((ToolExecution) objectRef.element).getOutcome();
            if (outcome2 instanceof Outcome.Takeover) {
                takeover = (Outcome.Takeover) outcome2;
            } else {
                takeover = null;
            }
            if (takeover != null) {
                AgentLoop agentLoop4 = this.this$0;
                TaskState.Running running4 = this.$running;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 3;
                objTakeover = agentLoop4.getUser().takeover(takeover, running4, agentLoop$LoopSession$handleTool$action$1$resolve$1);
                if (objTakeover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef5 = objectRef;
                obj = objTakeover;
                r11 = (ToolExecution) obj;
                if (r11 == 0) {
                    return null;
                }
                objectRef5.element = r11;
            }
        } else {
            outcome2 = ((ToolExecution) objectRef.element).getOutcome();
            if (outcome2 instanceof Outcome.Takeover) {
                takeover = (Outcome.Takeover) outcome2;
            } else {
                takeover = null;
            }
            if (takeover != null) {
                AgentLoop agentLoop5 = this.this$0;
                TaskState.Running running5 = this.$running;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 3;
                objTakeover = agentLoop5.getUser().takeover(takeover, running5, agentLoop$LoopSession$handleTool$action$1$resolve$1);
                if (objTakeover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef5 = objectRef;
                obj = objTakeover;
                r11 = (ToolExecution) obj;
                if (r11 == 0) {
                    return null;
                }
                objectRef5.element = r11;
            }
        }
        return objectRef.element;
        objectRef3.element = t;
        objectRef = objectRef2;
        Ref.BooleanRef booleanRef2 = this.$waitsForUser;
        if (((ToolExecution) objectRef.element).getOutcome() instanceof Outcome.Input) {
            z = true;
        } else {
            z = true;
        }
        booleanRef2.element = z;
        if (this.$waitsForUser.element) {
            this.$recordReply.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(this.$first.getName()), this.$first.getArgsJson(), true));
        }
        outcome = ((ToolExecution) objectRef.element).getOutcome();
        if (outcome instanceof Outcome.Input) {
            input = (Outcome.Input) outcome;
        } else {
            input = null;
        }
        if (input != null) {
            AgentLoop agentLoop6 = this.this$0;
            TaskState.Running running6 = this.$running;
            loopSession = this.this$1;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = loopSession;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = input;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = objectRef;
            agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 2;
            objInput = agentLoop6.getUser().input(input, running6, agentLoop$LoopSession$handleTool$action$1$resolve$1);
            if (objInput == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef4 = objectRef;
            loopSession2 = loopSession;
            t2 = objInput;
            objectRef.element = t2;
            if (Intrinsics.areEqual(((ToolExecution) objectRef4.element).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                loopSession2.answered = input.getPrompt();
            }
            objectRef = objectRef4;
            outcome2 = ((ToolExecution) objectRef.element).getOutcome();
            if (outcome2 instanceof Outcome.Takeover) {
                takeover = (Outcome.Takeover) outcome2;
            } else {
                takeover = null;
            }
            if (takeover != null) {
                AgentLoop agentLoop7 = this.this$0;
                TaskState.Running running7 = this.$running;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 3;
                objTakeover = agentLoop7.getUser().takeover(takeover, running7, agentLoop$LoopSession$handleTool$action$1$resolve$1);
                if (objTakeover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef5 = objectRef;
                obj = objTakeover;
                r11 = (ToolExecution) obj;
                if (r11 == 0) {
                    return null;
                }
                objectRef5.element = r11;
            }
        } else {
            outcome2 = ((ToolExecution) objectRef.element).getOutcome();
            if (outcome2 instanceof Outcome.Takeover) {
                takeover = (Outcome.Takeover) outcome2;
            } else {
                takeover = null;
            }
            if (takeover != null) {
                AgentLoop agentLoop8 = this.this$0;
                TaskState.Running running8 = this.$running;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$0 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$1 = objectRef;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$2 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.L$3 = null;
                agentLoop$LoopSession$handleTool$action$1$resolve$1.label = 3;
                objTakeover = agentLoop8.getUser().takeover(takeover, running8, agentLoop$LoopSession$handleTool$action$1$resolve$1);
                if (objTakeover == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef5 = objectRef;
                obj = objTakeover;
                r11 = (ToolExecution) obj;
                if (r11 == 0) {
                    return null;
                }
                objectRef5.element = r11;
            }
        }
        return objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [T, java.lang.String] */
    @Override // com.wangzan101.mika.core.action.FollowUp
    public Object present(ToolExecution toolExecution, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
        Map mapMapOf;
        Map mapEmptyMap;
        JsonObject jsonObject;
        this.$advice.element = this.this$1.stuckAdvice(list, StuckAdvice.INSTANCE.typedText(this.$verb, this.$args, toolExecution.getContent()));
        if (list.isEmpty() && this.$advice.element == null) {
            jsonObject = toolExecution.getContent();
        } else {
            JsonObject content = toolExecution.getContent();
            if (list.isEmpty()) {
                mapMapOf = MapsKt.emptyMap();
            } else {
                List<GuardVerdict> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GuardVerdict) it.next()).toJson());
                }
                mapMapOf = MapsKt.mapOf(TuplesKt.to("guard", new JsonArray(arrayList)));
            }
            Map mapPlus = MapsKt.plus(content, mapMapOf);
            String str = this.$advice.element;
            if (str == null || (mapEmptyMap = MapsKt.mapOf(TuplesKt.to("advice", JsonElementKt.JsonPrimitive(str)))) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            jsonObject = new JsonObject(MapsKt.plus(mapPlus, mapEmptyMap));
        }
        Object obj = toolExecution.getContent().get("ok");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        boolean zAreEqual = jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false)) : false;
        List list3 = this.this$1.history;
        ReplyCalls replyCalls = this.$calls;
        String id = this.$first.getId();
        String strText = ScreenElementTable.INSTANCE.text(jsonObject, this.this$0.getFlags().getTablesAtBirth() && !zAreEqual);
        List<Observation> observations = toolExecution.getObservations();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations, 10));
        Iterator<T> it2 = observations.iterator();
        while (it2.hasNext()) {
            arrayList2.add(ObservationKt.getTag((Observation) it2.next()));
        }
        list3.add(replyCalls.results(new Part.ToolResult(id, strText, zAreEqual, arrayList2)));
        Object obj2 = toolExecution.getContent().get("secret");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        boolean z = !(jsonPrimitive2 != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive2), Boxing.boxBoolean(false)) : false);
        if (!this.$waitsForUser.element) {
            this.$recordReply.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(this.$first.getName()), this.$first.getArgsJson(), z));
        }
        return new Presented(toolExecution, jsonObject);
    }

    @Override // com.wangzan101.mika.core.action.FollowUp
    public void refused(JsonObject content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.this$1.history.add(this.$calls.results(new Part.ToolResult(this.$first.getId(), content.toString(), true, (List) null, 8, (DefaultConstructorMarker) null)));
        this.$recordReply.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(this.$first.getName()), this.$first.getArgsJson(), true));
    }

    @Override // com.wangzan101.mika.core.action.FollowUp
    public Object approve(ConfirmationRequest confirmationRequest, Continuation<? super ToolExecution> continuation) {
        return this.this$0.getUser().confirm(new Outcome.Confirm(confirmationRequest, confirmationRequest.getApp()), this.$step, this.$running, continuation);
    }
}
