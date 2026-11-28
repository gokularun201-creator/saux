package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.safety.guard.OperationGuards;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AgentLoopBatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001að\u0001\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0014\u0010\u001c\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2(\u0010$\u001a$\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010'\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00180%H\u0080@¢\u0006\u0002\u0010)\u001a\"\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0000\u001a\u0014\u0010+\u001a\u00020#*\u00020\u00022\u0006\u0010,\u001a\u00020-H\u0000\u001a\u001e\u0010.\u001a\u00020\u001e*\u00020\u00022\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010,\u001a\u00020-H\u0000\u001a\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001e0\"*\u00020\u00022\u0006\u00102\u001a\u00020\u0018H\u0000¨\u00063"}, d2 = {"batch", "Lcom/wangzan101/mika/core/agent/TaskState;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "first", "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "calls", "Lcom/wangzan101/mika/core/agent/ReplyCalls;", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "specs", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "guards", "Lcom/wangzan101/mika/core/safety/guard/OperationGuards;", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "track", "Lcom/wangzan101/mika/core/agent/StepTrack;", "eachLoop", "Lcom/wangzan101/mika/core/agent/EachLoopDetector;", "step", "", AppsAfterTask.KEY_NOTE, "", "tool", HelperHandoff.KEY_REASON, "narration", "recordReply", "Lkotlin/Function1;", "", KnowledgeIndex.APP, "Lcom/wangzan101/mika/core/screen/observation/Place;", "steerWaiting", "Lkotlin/Function0;", "", "noteVerdicts", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/agent/BatchStep;", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/agent/ReplyCalls;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/safety/guard/OperationGuards;Lcom/wangzan101/mika/core/action/ActionExecutor;Lcom/wangzan101/mika/core/agent/StepTrack;Lcom/wangzan101/mika/core/agent/EachLoopDetector;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "previewFor", "ranAnyStep", "content", "Lkotlinx/serialization/json/JsonObject;", "noteResultEvents", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "showMcpCall", "connector", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentLoopBatchKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoopBatchKt$batch$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoopBatch.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoopBatchKt", f = "AgentLoopBatch.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {BuildConfig.VERSION_CODE, 59}, m = "batch", n = {"$this$batch", "first", "calls", "history", "guards", "executor", "track", "recordReply", KnowledgeIndex.APP, "steps", "runner", "step", "started", "$this$batch", "first", "history", "guards", "executor", "track", "recordReply", KnowledgeIndex.APP, "runner", "exec", "step", "durationMs", "isError"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "J$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentLoopBatchKt.batch(null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0484  */
    /* JADX WARN: Code duplicated, block: B:102:0x0487  */
    /* JADX WARN: Code duplicated, block: B:107:0x0498  */
    /* JADX WARN: Code duplicated, block: B:110:0x04a5 A[PHI: r7
  0x04a5: PHI (r7v15 boolean) = (r7v17 boolean), (r7v18 boolean) binds: [B:109:0x04a3, B:105:0x0495] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:113:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:117:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:119:0x04cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:129:0x0521  */
    /* JADX WARN: Code duplicated, block: B:130:0x0528 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x02cf A[LOOP:0: B:56:0x02c9->B:58:0x02cf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0345  */
    /* JADX WARN: Code duplicated, block: B:71:0x0374  */
    /* JADX WARN: Code duplicated, block: B:72:0x0385  */
    /* JADX WARN: Code duplicated, block: B:74:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:79:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:83:0x0413  */
    /* JADX WARN: Code duplicated, block: B:84:0x0418  */
    /* JADX WARN: Code duplicated, block: B:87:0x043a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0455  */
    /* JADX WARN: Code duplicated, block: B:94:0x046f  */
    /* JADX WARN: Code duplicated, block: B:97:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public static final Object batch(AgentLoop agentLoop, Part.ToolCall toolCall, ReplyCalls replyCalls, List<Message> list, List<ToolSpec> list2, OperationGuards operationGuards, ActionExecutor actionExecutor, StepTrack stepTrack, EachLoopDetector eachLoopDetector, int i, String str, String str2, String str3, String str4, Function1<? super String, Unit> function1, Function1<? super Place, Unit> function2, Function0<Boolean> function0, Function3<? super BatchStep, ? super ToolExecution, ? super List<GuardVerdict>, String> function3, Continuation<? super TaskState> continuation) {
        AnonymousClass1 anonymousClass1;
        String str5;
        TaskState.Running running;
        long jNow$core;
        Part.ToolCall toolCall2;
        ReplyCalls replyCalls2;
        List<Message> list3;
        OperationGuards operationGuards2;
        ActionExecutor actionExecutor2;
        StepTrack stepTrack2;
        Object obj;
        BatchRunner batchRunner;
        long j;
        AgentLoop agentLoop2;
        List<BatchStep> list4;
        Object obj2;
        Function1<? super String, Unit> function4;
        Function1<? super Place, Unit> function5;
        ToolExecution toolExecution;
        List<BatchStep> list5;
        BatchRunner batchRunner2;
        long jNow$core2;
        boolean z;
        int i2;
        BatchRunner batchRunner3;
        boolean z2;
        Function1<? super Place, Unit> function6;
        ArrayList arrayList;
        Iterator it;
        ToolExecution toolExecution2;
        int i3;
        Function1<? super Place, Unit> function7;
        BatchRunner batchRunner4;
        long j2;
        int i4;
        AgentLoop agentLoop3;
        int i5;
        ActionExecutor actionExecutor3;
        Function1<? super Place, Unit> function8;
        List<Message> list6;
        OperationGuards operationGuards3;
        Part.ToolCall toolCall3;
        BatchRunner batchRunner5;
        int i6;
        StepTrack stepTrack3;
        Function1<? super String, Unit> function9;
        long j3;
        ?? r14;
        byte[] frame;
        Integer numBoxInt;
        long waitedMs;
        Place place;
        boolean z3;
        boolean z4;
        boolean z5;
        String name;
        GuardVerdict stop;
        Map<Integer, List<Integer>> media$core;
        Integer numBoxInt2;
        ArrayList arrayList2;
        List<GuardVerdict> verdicts;
        ToolDispatcher.Glance glance;
        byte[] image;
        Part.Image imageModelImage;
        int i7 = i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj3 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = anonymousClass2.label;
        String str6 = "error";
        if (i8 == 0) {
            ResultKt.throwOnFailure(obj3);
            eachLoopDetector.reset();
            BatchRunner.Companion companion = BatchRunner.INSTANCE;
            String argsJson = toolCall.getArgsJson();
            List<ToolSpec> listDefinitions = agentLoop.getTools().definitions();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDefinitions, 10));
            Iterator it2 = listDefinitions.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ToolSpec) it2.next()).getName());
            }
            Pair<List<BatchStep>, String> pair = companion.parse(argsJson, CollectionsKt.toSet(arrayList3), agentLoop.getTools().batchable());
            List<BatchStep> listComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            String strMixedSurface = listComponent1 != null ? BatchRunner.INSTANCE.mixedSurface(listComponent1, new AgentLoopBatchKt$batch$mixed$1$1(agentLoop.getTools())) : null;
            List<BatchStep> list7 = strMixedSurface == null ? listComponent1 : null;
            List<BatchStep> list8 = list7;
            str5 = "ok";
            TaskState.Running running2 = new TaskState.Running(i, str, str2, list7 != null ? new RunProgress.Batch(list7.size()) : null, str3, str4, null, null, 192, null);
            if (list8 != null) {
                running = running2;
                agentLoop.get_state$core().setValue(running);
            } else {
                running = running2;
            }
            jNow$core = agentLoop.now$core();
            if (list8 != null) {
                agentLoop.setGateState$core(running);
                BatchRunner batchRunner6 = new BatchRunner(agentLoop.getTools(), operationGuards, actionExecutor, function3, function0);
                String id = toolCall.getId();
                anonymousClass2.L$0 = agentLoop;
                toolCall2 = toolCall;
                anonymousClass2.L$1 = toolCall2;
                replyCalls2 = replyCalls;
                anonymousClass2.L$2 = replyCalls2;
                list3 = list;
                anonymousClass2.L$3 = list3;
                operationGuards2 = operationGuards;
                anonymousClass2.L$4 = operationGuards2;
                actionExecutor2 = actionExecutor;
                anonymousClass2.L$5 = actionExecutor2;
                stepTrack2 = stepTrack;
                anonymousClass2.L$6 = stepTrack2;
                anonymousClass2.L$7 = function1;
                anonymousClass2.L$8 = function2;
                anonymousClass2.L$9 = list8;
                anonymousClass2.L$10 = batchRunner6;
                anonymousClass2.I$0 = i7;
                anonymousClass2.J$0 = jNow$core;
                anonymousClass2.label = 1;
                Object objRun = batchRunner6.run(list8, id, i7, anonymousClass2);
                obj = coroutine_suspended;
                if (objRun == obj) {
                    return obj;
                }
                batchRunner = batchRunner6;
                j = jNow$core;
                agentLoop2 = agentLoop;
                list4 = list8;
                obj2 = objRun;
                function4 = function1;
                function5 = function2;
            } else {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, str5, Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", strMixedSurface != null ? "mixed_surface" : "invalid_arguments");
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", strMixedSurface == null ? strComponent2 : strMixedSurface);
                JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                toolCall2 = toolCall;
                replyCalls2 = replyCalls;
                list3 = list;
                operationGuards2 = operationGuards;
                actionExecutor2 = actionExecutor;
                stepTrack2 = stepTrack;
                function5 = function2;
                toolExecution = new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                list5 = list8;
                function4 = function1;
                agentLoop2 = agentLoop;
                obj = coroutine_suspended;
                batchRunner2 = null;
            }
            jNow$core2 = agentLoop2.now$core() - jNow$core;
            Object obj4 = obj;
            boolean zAreEqual = Intrinsics.areEqual(toolExecution.getContent().get((Object) str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
            z = !zAreEqual;
            List<Message> list9 = list3;
            String id2 = toolCall2.getId();
            i2 = i7;
            ScreenElementTable screenElementTable = ScreenElementTable.INSTANCE;
            batchRunner3 = batchRunner2;
            JsonObject content = toolExecution.getContent();
            if (agentLoop2.getFlags().getTablesAtBirth() || !zAreEqual) {
                z2 = false;
            } else {
                z2 = true;
            }
            String strText = screenElementTable.text(content, z2);
            List<Observation> observations = toolExecution.getObservations();
            function6 = function5;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations, 10));
            it = observations.iterator();
            while (it.hasNext()) {
                arrayList.add(ObservationKt.getTag((Observation) it.next()));
            }
            list9.add(replyCalls2.results(new Part.ToolResult(id2, strText, z, arrayList)));
            if (list5 == null && ranAnyStep(agentLoop2, toolExecution.getContent())) {
                ToolDispatcher tools = agentLoop2.getTools();
                anonymousClass2.L$0 = agentLoop2;
                anonymousClass2.L$1 = toolCall2;
                anonymousClass2.L$2 = list3;
                anonymousClass2.L$3 = operationGuards2;
                anonymousClass2.L$4 = actionExecutor2;
                anonymousClass2.L$5 = stepTrack2;
                anonymousClass2.L$6 = function4;
                anonymousClass2.L$7 = function6;
                anonymousClass2.L$8 = batchRunner3;
                toolExecution2 = toolExecution;
                anonymousClass2.L$9 = toolExecution2;
                anonymousClass2.L$10 = null;
                anonymousClass2.I$0 = i2;
                List<Message> list10 = list3;
                anonymousClass2.J$0 = jNow$core2;
                anonymousClass2.I$1 = z ? 1 : 0;
                i4 = 2;
                anonymousClass2.label = 2;
                Object objLookNow = tools.lookNow(anonymousClass2);
                if (objLookNow == obj4) {
                    return obj4;
                }
                agentLoop3 = agentLoop2;
                obj3 = objLookNow;
                i5 = z ? 1 : 0;
                actionExecutor3 = actionExecutor2;
                function8 = function6;
                list6 = list10;
                operationGuards3 = operationGuards2;
                toolCall3 = toolCall2;
                batchRunner5 = batchRunner3;
                i6 = i2;
                stepTrack3 = stepTrack2;
                function9 = function4;
                j3 = jNow$core2;
                glance = (ToolDispatcher.Glance) obj3;
                if (glance != null) {
                    List<Message> list11 = list6;
                    Role role = Role.User;
                    Part[] partArr = new Part[i4];
                    partArr[0] = new Part.Text(AgentLoopKt.batchViewNote(ScreenElementTable.INSTANCE.text(glance.getContent(), agentLoop3.getFlags().getTablesAtBirth())));
                    image = glance.getImage();
                    if (image != null) {
                        imageModelImage = agentLoop3.getTools().modelImage(image, Boxing.boxInt(glance.getImageId()));
                    } else {
                        imageModelImage = null;
                    }
                    partArr[1] = imageModelImage;
                    list11.add(new Message(role, CollectionsKt.listOfNotNull((Object[]) partArr), Author.Mika, false, 8, null));
                    Unit unit = Unit.INSTANCE;
                }
                j2 = j3;
                batchRunner4 = batchRunner5;
                toolCall2 = toolCall3;
                function7 = function8;
                function4 = function9;
                stepTrack2 = stepTrack3;
                agentLoop2 = agentLoop3;
                actionExecutor2 = actionExecutor3;
                r14 = i5;
                i3 = i6;
                operationGuards2 = operationGuards3;
            } else {
                toolExecution2 = toolExecution;
                i3 = i2;
                function7 = function6;
                batchRunner4 = batchRunner3;
                j2 = jNow$core2;
                r14 = z;
            }
            function4.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
            frame = toolExecution2.getFrame();
            if (frame != null) {
                numBoxInt = Boxing.boxInt(actionExecutor2.getRecorder().nextShot());
            } else {
                numBoxInt = null;
            }
            long jNow$core3 = agentLoop2.now$core();
            String name2 = toolCall2.getName();
            String strClipResult = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
            Boolean changed = toolExecution2.getChanged();
            if (batchRunner4 != null) {
                waitedMs = batchRunner4.getWaitedMs();
            } else {
                waitedMs = 0;
            }
            agentLoop2.emit$core(new RunEvent.ToolResult(jNow$core3, i3, name2, strClipResult, changed, numBoxInt, j2, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
            place = toolExecution2.getPlace();
            if (place != null) {
                function7.invoke(place);
                Unit unit2 = Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(toolExecution2.getContent().get((Object) str6), JsonElementKt.JsonPrimitive("confirmation_required"))) {
                z3 = true;
            } else {
                z3 = true;
            }
            Verb verb = agentLoop2.getTools().verb(toolCall2.getName());
            if (r14 != 0) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (batchRunner4 == null) {
                z5 = true;
                if (toolExecution2.getContent().get((Object) "advice") != null) {
                }
                Boolean changed2 = toolExecution2.getChanged();
                if (place != null) {
                    name = place.getName();
                } else {
                    name = null;
                }
                stepTrack2.after(verb, z4, z, changed2, false, name);
                if (r14 != 0) {
                    stepTrack2.markRecovery();
                }
                if (frame != null) {
                    agentLoop2.getSink().media(numBoxInt.intValue(), frame);
                    media$core = agentLoop2.getMedia$core();
                    numBoxInt2 = Boxing.boxInt(i3);
                    arrayList2 = media$core.get(numBoxInt2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        media$core.put(numBoxInt2, arrayList2);
                    }
                    arrayList2.add(numBoxInt);
                    agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
                }
                stop = operationGuards2.getStop();
                if (stop != null) {
                    return StopRules.INSTANCE.guard(stop);
                }
                return null;
            }
            z5 = true;
            if (toolExecution2.getContent().get((Object) "advice") != null) {
            }
            Boolean changed3 = toolExecution2.getChanged();
            if (place != null) {
                name = place.getName();
            } else {
                name = null;
            }
            stepTrack2.after(verb, z4, z, changed3, false, name);
            if (r14 != 0) {
                stepTrack2.markRecovery();
            }
            if (frame != null) {
                agentLoop2.getSink().media(numBoxInt.intValue(), frame);
                media$core = agentLoop2.getMedia$core();
                numBoxInt2 = Boxing.boxInt(i3);
                arrayList2 = media$core.get(numBoxInt2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    media$core.put(numBoxInt2, arrayList2);
                }
                arrayList2.add(numBoxInt);
                agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
            }
            stop = operationGuards2.getStop();
            if (stop != null) {
                return StopRules.INSTANCE.guard(stop);
            }
            return null;
            Boolean changed4 = toolExecution2.getChanged();
            if (place != null) {
                name = place.getName();
            } else {
                name = null;
            }
            stepTrack2.after(verb, z4, z, changed4, false, name);
            if (r14 != 0) {
                stepTrack2.markRecovery();
            }
            if (frame != null) {
                agentLoop2.getSink().media(numBoxInt.intValue(), frame);
                media$core = agentLoop2.getMedia$core();
                numBoxInt2 = Boxing.boxInt(i3);
                arrayList2 = media$core.get(numBoxInt2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    media$core.put(numBoxInt2, arrayList2);
                }
                arrayList2.add(numBoxInt);
                agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
            }
            stop = operationGuards2.getStop();
            if (stop != null) {
                return StopRules.INSTANCE.guard(stop);
            }
            return null;
        }
        if (i8 == 1) {
            long j4 = anonymousClass2.J$0;
            int i9 = anonymousClass2.I$0;
            BatchRunner batchRunner7 = (BatchRunner) anonymousClass2.L$10;
            list4 = (List) anonymousClass2.L$9;
            Function1<? super Place, Unit> function10 = (Function1) anonymousClass2.L$8;
            Function1<? super String, Unit> function11 = (Function1) anonymousClass2.L$7;
            StepTrack stepTrack4 = (StepTrack) anonymousClass2.L$6;
            ActionExecutor actionExecutor4 = (ActionExecutor) anonymousClass2.L$5;
            OperationGuards operationGuards4 = (OperationGuards) anonymousClass2.L$4;
            List<Message> list12 = (List) anonymousClass2.L$3;
            ReplyCalls replyCalls3 = (ReplyCalls) anonymousClass2.L$2;
            Part.ToolCall toolCall4 = (Part.ToolCall) anonymousClass2.L$1;
            AgentLoop agentLoop4 = (AgentLoop) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj3);
            j = j4;
            batchRunner = batchRunner7;
            function5 = function10;
            function4 = function11;
            replyCalls2 = replyCalls3;
            toolCall2 = toolCall4;
            obj2 = obj3;
            agentLoop2 = agentLoop4;
            obj = coroutine_suspended;
            str5 = "ok";
            stepTrack2 = stepTrack4;
            list3 = list12;
            actionExecutor2 = actionExecutor4;
            operationGuards2 = operationGuards4;
            i7 = i9;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i5 = anonymousClass2.I$1;
            j3 = anonymousClass2.J$0;
            i6 = anonymousClass2.I$0;
            toolExecution2 = (ToolExecution) anonymousClass2.L$9;
            batchRunner5 = (BatchRunner) anonymousClass2.L$8;
            function8 = (Function1) anonymousClass2.L$7;
            function9 = (Function1) anonymousClass2.L$6;
            stepTrack3 = (StepTrack) anonymousClass2.L$5;
            actionExecutor3 = (ActionExecutor) anonymousClass2.L$4;
            operationGuards3 = (OperationGuards) anonymousClass2.L$3;
            list6 = (List) anonymousClass2.L$2;
            toolCall3 = (Part.ToolCall) anonymousClass2.L$1;
            agentLoop3 = (AgentLoop) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj3);
            str6 = "error";
            i4 = 2;
        }
        glance = (ToolDispatcher.Glance) obj3;
        if (glance != null) {
            List<Message> list13 = list6;
            Role role2 = Role.User;
            Part[] partArr2 = new Part[i4];
            partArr2[0] = new Part.Text(AgentLoopKt.batchViewNote(ScreenElementTable.INSTANCE.text(glance.getContent(), agentLoop3.getFlags().getTablesAtBirth())));
            image = glance.getImage();
            if (image != null) {
                imageModelImage = agentLoop3.getTools().modelImage(image, Boxing.boxInt(glance.getImageId()));
            } else {
                imageModelImage = null;
            }
            partArr2[1] = imageModelImage;
            list13.add(new Message(role2, CollectionsKt.listOfNotNull((Object[]) partArr2), Author.Mika, false, 8, null));
            Unit unit3 = Unit.INSTANCE;
        }
        j2 = j3;
        batchRunner4 = batchRunner5;
        toolCall2 = toolCall3;
        function7 = function8;
        function4 = function9;
        stepTrack2 = stepTrack3;
        agentLoop2 = agentLoop3;
        actionExecutor2 = actionExecutor3;
        r14 = i5;
        i3 = i6;
        operationGuards2 = operationGuards3;
        function4.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
        frame = toolExecution2.getFrame();
        if (frame != null) {
            numBoxInt = Boxing.boxInt(actionExecutor2.getRecorder().nextShot());
        } else {
            numBoxInt = null;
        }
        long jNow$core4 = agentLoop2.now$core();
        String name3 = toolCall2.getName();
        String strClipResult2 = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
        Boolean changed5 = toolExecution2.getChanged();
        if (batchRunner4 != null) {
            waitedMs = batchRunner4.getWaitedMs();
        } else {
            waitedMs = 0;
        }
        agentLoop2.emit$core(new RunEvent.ToolResult(jNow$core4, i3, name3, strClipResult2, changed5, numBoxInt, j2, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
        place = toolExecution2.getPlace();
        if (place != null) {
            function7.invoke(place);
            Unit unit4 = Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(toolExecution2.getContent().get((Object) str6), JsonElementKt.JsonPrimitive("confirmation_required")) || Intrinsics.areEqual(toolExecution2.getContent().get((Object) HelperHandoff.KEY_REASON), JsonElementKt.JsonPrimitive("skipped_for_new_message"))) {
            z3 = true;
        } else {
            z3 = false;
        }
        Verb verb2 = agentLoop2.getTools().verb(toolCall2.getName());
        if (r14 != 0 || z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (batchRunner4 == null && (verdicts = batchRunner4.getVerdicts()) != null) {
            z5 = true;
            boolean z6 = verdicts.isEmpty() ^ true ? z5 : false;
            Boolean changed6 = toolExecution2.getChanged();
            if (place != null) {
                name = place.getName();
            } else {
                name = null;
            }
            stepTrack2.after(verb2, z4, z6, changed6, false, name);
            if (r14 != 0) {
                stepTrack2.markRecovery();
            }
            if (frame != null && numBoxInt != null) {
                try {
                    agentLoop2.getSink().media(numBoxInt.intValue(), frame);
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable unused) {
                }
                media$core = agentLoop2.getMedia$core();
                numBoxInt2 = Boxing.boxInt(i3);
                arrayList2 = media$core.get(numBoxInt2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    media$core.put(numBoxInt2, arrayList2);
                }
                arrayList2.add(numBoxInt);
                agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
            }
            stop = operationGuards2.getStop();
            if (stop != null) {
                return StopRules.INSTANCE.guard(stop);
            }
            return null;
        }
        z5 = true;
        if (toolExecution2.getContent().get((Object) "advice") != null) {
        }
        Boolean changed7 = toolExecution2.getChanged();
        if (place != null) {
            name = place.getName();
        } else {
            name = null;
        }
        stepTrack2.after(verb2, z4, z6, changed7, false, name);
        if (r14 != 0) {
            stepTrack2.markRecovery();
        }
        if (frame != null) {
            agentLoop2.getSink().media(numBoxInt.intValue(), frame);
            media$core = agentLoop2.getMedia$core();
            numBoxInt2 = Boxing.boxInt(i3);
            arrayList2 = media$core.get(numBoxInt2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                media$core.put(numBoxInt2, arrayList2);
            }
            arrayList2.add(numBoxInt);
            agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
        }
        stop = operationGuards2.getStop();
        if (stop != null) {
            return StopRules.INSTANCE.guard(stop);
        }
        return null;
        toolExecution = (ToolExecution) obj2;
        batchRunner2 = batchRunner;
        long j5 = j;
        list5 = list4;
        jNow$core = j5;
        jNow$core2 = agentLoop2.now$core() - jNow$core;
        Object obj5 = obj;
        boolean zAreEqual2 = Intrinsics.areEqual(toolExecution.getContent().get((Object) str5), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)));
        z = !zAreEqual2;
        List<Message> list14 = list3;
        String id3 = toolCall2.getId();
        i2 = i7;
        ScreenElementTable screenElementTable2 = ScreenElementTable.INSTANCE;
        batchRunner3 = batchRunner2;
        JsonObject content2 = toolExecution.getContent();
        if (agentLoop2.getFlags().getTablesAtBirth()) {
            z2 = false;
        } else {
            z2 = false;
        }
        String strText2 = screenElementTable2.text(content2, z2);
        List<Observation> observations2 = toolExecution.getObservations();
        function6 = function5;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(observations2, 10));
        it = observations2.iterator();
        while (it.hasNext()) {
            arrayList.add(ObservationKt.getTag((Observation) it.next()));
        }
        list14.add(replyCalls2.results(new Part.ToolResult(id3, strText2, z, arrayList)));
        if (list5 == null) {
        }
        toolExecution2 = toolExecution;
        i3 = i2;
        function7 = function6;
        batchRunner4 = batchRunner3;
        j2 = jNow$core2;
        r14 = z;
        function4.invoke(BatchRunner.INSTANCE.redactArgs(toolCall2.getArgsJson()));
        frame = toolExecution2.getFrame();
        if (frame != null) {
            numBoxInt = Boxing.boxInt(actionExecutor2.getRecorder().nextShot());
        } else {
            numBoxInt = null;
        }
        long jNow$core5 = agentLoop2.now$core();
        String name4 = toolCall2.getName();
        String strClipResult3 = RunEvent.INSTANCE.clipResult(Redactor.INSTANCE.text(toolExecution2.getContent().toString()));
        Boolean changed8 = toolExecution2.getChanged();
        if (batchRunner4 != null) {
            waitedMs = batchRunner4.getWaitedMs();
        } else {
            waitedMs = 0;
        }
        agentLoop2.emit$core(new RunEvent.ToolResult(jNow$core5, i3, name4, strClipResult3, changed8, numBoxInt, j2, waitedMs, (String) null, toolCall2.getId(), 256, (DefaultConstructorMarker) null));
        place = toolExecution2.getPlace();
        if (place != null) {
            function7.invoke(place);
            Unit unit5 = Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(toolExecution2.getContent().get((Object) str6), JsonElementKt.JsonPrimitive("confirmation_required"))) {
            z3 = true;
        } else {
            z3 = true;
        }
        Verb verb3 = agentLoop2.getTools().verb(toolCall2.getName());
        if (r14 != 0) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (batchRunner4 == null) {
            z5 = true;
            if (toolExecution2.getContent().get((Object) "advice") != null) {
            }
            Boolean changed9 = toolExecution2.getChanged();
            if (place != null) {
                name = place.getName();
            } else {
                name = null;
            }
            stepTrack2.after(verb3, z4, z6, changed9, false, name);
            if (r14 != 0) {
                stepTrack2.markRecovery();
            }
            if (frame != null) {
                agentLoop2.getSink().media(numBoxInt.intValue(), frame);
                media$core = agentLoop2.getMedia$core();
                numBoxInt2 = Boxing.boxInt(i3);
                arrayList2 = media$core.get(numBoxInt2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    media$core.put(numBoxInt2, arrayList2);
                }
                arrayList2.add(numBoxInt);
                agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
            }
            stop = operationGuards2.getStop();
            if (stop != null) {
                return StopRules.INSTANCE.guard(stop);
            }
            return null;
        }
        z5 = true;
        if (toolExecution2.getContent().get((Object) "advice") != null) {
        }
        Boolean changed10 = toolExecution2.getChanged();
        if (place != null) {
            name = place.getName();
        } else {
            name = null;
        }
        stepTrack2.after(verb3, z4, z6, changed10, false, name);
        if (r14 != 0) {
            stepTrack2.markRecovery();
        }
        if (frame != null) {
            agentLoop2.getSink().media(numBoxInt.intValue(), frame);
            media$core = agentLoop2.getMedia$core();
            numBoxInt2 = Boxing.boxInt(i3);
            arrayList2 = media$core.get(numBoxInt2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                media$core.put(numBoxInt2, arrayList2);
            }
            arrayList2.add(numBoxInt);
            agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
        }
        stop = operationGuards2.getStop();
        if (stop != null) {
            return StopRules.INSTANCE.guard(stop);
        }
        return null;
        Boolean changed11 = toolExecution2.getChanged();
        if (place != null) {
            name = place.getName();
        } else {
            name = null;
        }
        stepTrack2.after(verb3, z4, z6, changed11, false, name);
        if (r14 != 0) {
            stepTrack2.markRecovery();
        }
        if (frame != null) {
            agentLoop2.getSink().media(numBoxInt.intValue(), frame);
            media$core = agentLoop2.getMedia$core();
            numBoxInt2 = Boxing.boxInt(i3);
            arrayList2 = media$core.get(numBoxInt2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                media$core.put(numBoxInt2, arrayList2);
            }
            arrayList2.add(numBoxInt);
            agentLoop2.emit$core(new RunEvent.Media(agentLoop2.now$core(), numBoxInt.intValue(), i3, RunEvent.INSTANCE.placeLabel(place)));
        }
        stop = operationGuards2.getStop();
        if (stop != null) {
            return StopRules.INSTANCE.guard(stop);
        }
        return null;
    }

    public static final Function1<String, Unit> previewFor(final AgentLoop agentLoop, final int i) {
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        if (agentLoop.getStreamReplies()) {
            return new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoopBatchKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AgentLoopBatchKt.previewFor$lambda$12(agentLoop, i, (String) obj);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewFor$lambda$12(AgentLoop agentLoop, int i, String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        String strVisible = CompletionPlanBlock.INSTANCE.visible(raw);
        TaskState value = agentLoop.get_state$core().getValue();
        TaskState.Running running = value instanceof TaskState.Running ? (TaskState.Running) value : null;
        if (running != null && running.getStep() == i && agentLoop.getInterruptedStep() != i) {
            agentLoop.get_state$core().setValue(running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : strVisible.length() > 0 ? strVisible : null, (253 & 128) != 0 ? running.mcpConnector : null));
        }
        return Unit.INSTANCE;
    }

    public static final boolean ranAnyStep(AgentLoop agentLoop, JsonObject content) {
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Object obj = content.get("steps");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null) {
            return false;
        }
        JsonArray jsonArray2 = jsonArray;
        if ((jsonArray2 instanceof Collection) && jsonArray2.isEmpty()) {
            return false;
        }
        for (JsonElement jsonElement : jsonArray2) {
            JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (!Intrinsics.areEqual(jsonObject != null ? (JsonElement) jsonObject.get((Object) "executed") : null, JsonElementKt.JsonPrimitive((Boolean) false))) {
                return true;
            }
        }
        return false;
    }

    public static final void noteResultEvents(AgentLoop agentLoop, Verb verb, JsonObject content) {
        JsonPrimitive jsonPrimitive;
        String content2;
        JsonPrimitive jsonPrimitive2;
        String content3;
        JsonPrimitive jsonPrimitive3;
        String content4;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (verb == Verb.HandleObstacle && Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            Object obj = content.get("kind");
            JsonPrimitive jsonPrimitive4 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive4 != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive4)) != null) {
                agentLoop.emit$core(new RunEvent.Barrier(agentLoop.now$core(), contentOrNull));
            }
        }
        String strViewedPersonal = GuideRecommender.INSTANCE.viewedPersonal(verb, content);
        if (strViewedPersonal != null) {
            agentLoop.emit$core(new RunEvent.SkillUsed(agentLoop.now$core(), strViewedPersonal, "viewed"));
        }
        if (verb == Verb.MemorySave && Intrinsics.areEqual(content.get("ok"), JsonElementKt.JsonPrimitive((Boolean) true))) {
            long jNow$core = agentLoop.now$core();
            JsonElement jsonElement = (JsonElement) content.get("id");
            String str = (jsonElement == null || (jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement)) == null || (content4 = jsonPrimitive3.getContent()) == null) ? "" : content4;
            JsonElement jsonElement2 = (JsonElement) content.get("kind");
            String str2 = (jsonElement2 == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (content3 = jsonPrimitive2.getContent()) == null) ? "" : content3;
            JsonElement jsonElement3 = (JsonElement) content.get(NotificationCompat.CATEGORY_STATUS);
            agentLoop.emit$core(new RunEvent.MemorySaved(jNow$core, str, str2, (jsonElement3 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement3)) == null || (content2 = jsonPrimitive.getContent()) == null) ? "" : content2));
        }
    }

    public static final Function0<Unit> showMcpCall(final AgentLoop agentLoop, String connector) {
        Intrinsics.checkNotNullParameter(agentLoop, "<this>");
        Intrinsics.checkNotNullParameter(connector, "connector");
        final TaskState value = agentLoop.get_state$core().getValue();
        if (!(value instanceof TaskState.Running)) {
            return new Function0() { // from class: com.wangzan101.mika.core.agent.AgentLoopBatchKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        TaskState.Running running = (TaskState.Running) value;
        final TaskState.Running runningCopy = running.copy((253 & 1) != 0 ? running.step : 0, (253 & 2) != 0 ? running.note : null, (253 & 4) != 0 ? running.tool : null, (253 & 8) != 0 ? running.progress : null, (253 & 16) != 0 ? running.reason : null, (253 & 32) != 0 ? running.narration : null, (253 & 64) != 0 ? running.preview : null, (253 & 128) != 0 ? running.mcpConnector : connector);
        agentLoop.get_state$core().compareAndSet(value, runningCopy);
        return new Function0() { // from class: com.wangzan101.mika.core.agent.AgentLoopBatchKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AgentLoopBatchKt.showMcpCall$lambda$17(agentLoop, runningCopy, value);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMcpCall$lambda$17(AgentLoop agentLoop, TaskState.Running running, TaskState taskState) {
        agentLoop.get_state$core().compareAndSet(running, taskState);
        return Unit.INSTANCE;
    }
}
