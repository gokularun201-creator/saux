package com.wangzan101.mika.core.agent;

import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.safety.guard.OperationGuards;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Until;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: BatchRunner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ;2\u00020\u0001:\u0002:;B\u0088\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012W\b\u0002\u0010\b\u001aQ\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\t\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J.\u0010\"\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010$\u001a\u00020\u00132\b\b\u0002\u0010\r\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&JV\u0010'\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00102\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u000e2\u0006\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020%2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0010H\u0002J(\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J)\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00132\u0017\u00106\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020007¢\u0006\u0002\b9H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R]\u0010\b\u001aQ\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/core/agent/BatchRunner;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "guards", "Lcom/wangzan101/mika/core/safety/guard/OperationGuards;", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "noteVerdicts", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/agent/BatchStep;", "Lkotlin/ParameterName;", "name", "step", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "exec", "", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "verdicts", "", "steerWaiting", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/safety/guard/OperationGuards;Lcom/wangzan101/mika/core/action/ActionExecutor;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V", "", "getVerdicts", "()Ljava/util/List;", "advice", "value", "", "waitedMs", "getWaitedMs", "()J", "run", "steps", "callId", "", "(Ljava/util/List;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", RunFacts.LEGACY_FINISH, "done", "Lkotlinx/serialization/json/JsonElement;", "stop", "Lcom/wangzan101/mika/core/agent/BatchRunner$Stop;", "last", "seen", "Lcom/wangzan101/mika/core/screen/observation/Observation;", AppsAfterTask.KEY_NOTE, "", "s", "v", "entry", "Lkotlinx/serialization/json/JsonObject;", "tool", "b", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "Stop", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BatchRunner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String NEW_MESSAGE = "skipped_for_new_message";
    private String advice;
    private final ActionExecutor executor;
    private final OperationGuards guards;
    private final Function3<BatchStep, ToolExecution, List<GuardVerdict>, String> noteVerdicts;
    private final Function0<Boolean> steerWaiting;
    private final ToolDispatcher tools;
    private final List<GuardVerdict> verdicts;
    private long waitedMs;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.BatchRunner$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.BatchRunner", f = "BatchRunner.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {100, MlKitException.NOT_ENOUGH_SPACE, 152}, m = "run", n = {"steps", "callId", "entries", "last", "seen", "s", "step", "i", "steps", "callId", "entries", "last", "seen", "s", "step", "i", "steps", "callId", "entries", "last", "seen", "s", "exec", McpCategory.ALL, "c", "hard", "step", "i", "review"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$2", "I$3"})
    static final class C12451 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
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

        C12451(Continuation<? super C12451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BatchRunner.this.run(null, null, 0, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BatchRunner(ToolDispatcher tools, OperationGuards guards, ActionExecutor executor, Function3<? super BatchStep, ? super ToolExecution, ? super List<GuardVerdict>, String> noteVerdicts, Function0<Boolean> steerWaiting) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(guards, "guards");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(noteVerdicts, "noteVerdicts");
        Intrinsics.checkNotNullParameter(steerWaiting, "steerWaiting");
        this.tools = tools;
        this.guards = guards;
        this.executor = executor;
        this.noteVerdicts = noteVerdicts;
        this.steerWaiting = steerWaiting;
        this.verdicts = new ArrayList();
    }

    public /* synthetic */ BatchRunner(ToolDispatcher toolDispatcher, OperationGuards operationGuards, ActionExecutor actionExecutor, AnonymousClass1 anonymousClass1, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, operationGuards, actionExecutor, (i & 8) != 0 ? new Function3() { // from class: com.wangzan101.mika.core.agent.BatchRunner.1
            @Override // kotlin.jvm.functions.Function3
            public final Void invoke(BatchStep batchStep, ToolExecution toolExecution, List<GuardVerdict> list) {
                Intrinsics.checkNotNullParameter(batchStep, "<unused var>");
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                return null;
            }
        } : anonymousClass1, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.agent.BatchRunner$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BatchRunner._init_$lambda$0());
            }
        } : function0);
    }

    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/agent/BatchRunner$Stop;", "", "index", "", HelperHandoff.KEY_REASON, "", "entry", "Lkotlinx/serialization/json/JsonObject;", "executed", "", "extra", "rest", "", "Lkotlinx/serialization/json/JsonElement;", "<init>", "(ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;ZLkotlinx/serialization/json/JsonObject;Ljava/util/List;)V", "getIndex", "()I", "getReason", "()Ljava/lang/String;", "getEntry", "()Lkotlinx/serialization/json/JsonObject;", "getExecuted", "()Z", "getExtra", "getRest", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Stop {
        private final JsonObject entry;
        private final boolean executed;
        private final JsonObject extra;
        private final int index;
        private final String reason;
        private final List<JsonElement> rest;

        /* JADX WARN: Multi-variable type inference failed */
        public Stop(int i, String reason, JsonObject entry, boolean z, JsonObject extra, List<? extends JsonElement> rest) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(entry, "entry");
            Intrinsics.checkNotNullParameter(extra, "extra");
            Intrinsics.checkNotNullParameter(rest, "rest");
            this.index = i;
            this.reason = reason;
            this.entry = entry;
            this.executed = z;
            this.extra = extra;
            this.rest = rest;
        }

        public /* synthetic */ Stop(int i, String str, JsonObject jsonObject, boolean z, JsonObject jsonObject2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, jsonObject, z, (i2 & 16) != 0 ? new JsonObject(MapsKt.emptyMap()) : jsonObject2, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list);
        }

        public final JsonObject getEntry() {
            return this.entry;
        }

        public final boolean getExecuted() {
            return this.executed;
        }

        public final JsonObject getExtra() {
            return this.extra;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getReason() {
            return this.reason;
        }

        public final List<JsonElement> getRest() {
            return this.rest;
        }
    }

    public final List<GuardVerdict> getVerdicts() {
        return this.verdicts;
    }

    public final long getWaitedMs() {
        return this.waitedMs;
    }

    public static /* synthetic */ Object run$default(BatchRunner batchRunner, List list, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return batchRunner.run(list, str, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:104:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x0401  */
    /* JADX WARN: Code duplicated, block: B:115:0x0423 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0425 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0432  */
    /* JADX WARN: Code duplicated, block: B:122:0x0434  */
    /* JADX WARN: Code duplicated, block: B:128:0x047a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x047c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0481  */
    /* JADX WARN: Code duplicated, block: B:133:0x0488  */
    /* JADX WARN: Code duplicated, block: B:138:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:141:0x04f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:21:0x010e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0118  */
    /* JADX WARN: Code duplicated, block: B:27:0x0136  */
    /* JADX WARN: Code duplicated, block: B:29:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0164  */
    /* JADX WARN: Code duplicated, block: B:32:0x0183  */
    /* JADX WARN: Code duplicated, block: B:35:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:39:0x021c  */
    /* JADX WARN: Code duplicated, block: B:41:0x023e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0255  */
    /* JADX WARN: Code duplicated, block: B:44:0x0289  */
    /* JADX WARN: Code duplicated, block: B:45:0x028c  */
    /* JADX WARN: Code duplicated, block: B:48:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:53:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:55:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:56:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:62:0x02da  */
    /* JADX WARN: Code duplicated, block: B:64:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:71:0x02f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x033d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0344 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x034f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0352  */
    /* JADX WARN: Code duplicated, block: B:95:0x03a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x03cc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x03a3 -> B:97:0x03b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x03cc -> B:99:0x03ec). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object run(java.util.List<com.wangzan101.mika.core.agent.BatchStep> r33, java.lang.String r34, int r35, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.tool.ToolExecution> r36) {
        /*
            Method dump skipped, instruction units count: 1465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.BatchRunner.run(java.util.List, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Stop run$skipFrom(List<BatchStep> list, BatchRunner batchRunner, int i) {
        List listDrop = CollectionsKt.drop(list, i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        Iterator it = listDrop.iterator();
        while (it.hasNext()) {
            arrayList.add(batchRunner.entry(((BatchStep) it.next()).getTool(), new Function1() { // from class: com.wangzan101.mika.core.agent.BatchRunner$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BatchRunner.run$skipFrom$lambda$2$lambda$1((JsonObjectBuilder) obj);
                }
            }));
        }
        ArrayList arrayList2 = arrayList;
        return new Stop(i, "skipped_for_new_message", (JsonObject) CollectionsKt.first((List) arrayList2), false, null, CollectionsKt.drop(arrayList2, 1), 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$skipFrom$lambda$2$lambda$1(JsonObjectBuilder entry) {
        Intrinsics.checkNotNullParameter(entry, "$this$entry");
        JsonElementBuildersKt.put(entry, "ok", (Boolean) false);
        JsonElementBuildersKt.put(entry, "error", "skipped_for_new_message");
        JsonElementBuildersKt.put(entry, "executed", (Boolean) false);
        return Unit.INSTANCE;
    }

    private static final Stop run$notRun(int i, BatchRunner batchRunner, BatchStep batchStep, final List<GuardVerdict> list, final String str, JsonObject jsonObject, final String str2) {
        return new Stop(i, str, batchRunner.entry(batchStep.getTool(), new Function1() { // from class: com.wangzan101.mika.core.agent.BatchRunner$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BatchRunner.run$notRun$lambda$5(str, str2, list, (JsonObjectBuilder) obj);
            }
        }), false, jsonObject, null, 32, null);
    }

    static /* synthetic */ Stop run$notRun$default(int i, BatchRunner batchRunner, BatchStep batchStep, List list, String str, JsonObject jsonObject, String str2, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            jsonObject = new JsonObject(MapsKt.emptyMap());
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i2 & 64) != 0) {
            str2 = null;
        }
        return run$notRun(i, batchRunner, batchStep, list, str, jsonObject2, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$notRun$lambda$5(String str, String str2, List list, JsonObjectBuilder entry) {
        Intrinsics.checkNotNullParameter(entry, "$this$entry");
        JsonElementBuildersKt.put(entry, "ok", (Boolean) false);
        JsonElementBuildersKt.put(entry, "error", str);
        JsonElementBuildersKt.put(entry, "executed", (Boolean) false);
        if (str2 != null) {
            JsonElementBuildersKt.put(entry, "message", str2);
        }
        if (!list.isEmpty()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((GuardVerdict) it.next()).toJson());
            }
            entry.put("guard", new JsonArray(arrayList));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$27(String str, ToolExecution toolExecution, JsonObject jsonObject, UntilOutcome untilOutcome, BatchStep batchStep, List list, JsonObjectBuilder entry) {
        Until until;
        Intrinsics.checkNotNullParameter(entry, "$this$entry");
        JsonElementBuildersKt.put(entry, "ok", Boolean.valueOf(str == null));
        Boolean changed = toolExecution.getChanged();
        if (changed != null) {
            JsonElementBuildersKt.put(entry, "changed", Boolean.valueOf(changed.booleanValue()));
        }
        String strEffectKind = BatchRunnerKt.effectKind(jsonObject);
        if (strEffectKind != null) {
            JsonElementBuildersKt.put(entry, "effect", strEffectKind);
        }
        Object obj = jsonObject.get("verification");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            entry.put("verification", jsonPrimitive);
        }
        if (str != null) {
            JsonElementBuildersKt.put(entry, "error", str);
        }
        if (untilOutcome != null && !untilOutcome.getMet() && (until = batchStep.getUntil()) != null) {
            for (Map.Entry<String, JsonElement> entry2 : INSTANCE.untilFields(until).entrySet()) {
                entry.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (untilOutcome != null) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "met", Boolean.valueOf(untilOutcome.getMet()));
            String stopped = untilOutcome.getStopped();
            if (stopped != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "stopped", stopped);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "waited_ms", Long.valueOf(untilOutcome.getWaitedMs()));
            Unit unit = Unit.INSTANCE;
            entry.put("wait", jsonObjectBuilder.build());
        }
        Object obj2 = jsonObject.get(UntilOutcome.APP_SWITCHED);
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (jsonPrimitive2 != null) {
            entry.put(UntilOutcome.APP_SWITCHED, jsonPrimitive2);
        }
        Object obj3 = jsonObject.get("opened");
        JsonObject jsonObject2 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
        if (jsonObject2 != null) {
            entry.put("opened", jsonObject2);
            Object obj4 = jsonObject.get("hint");
            JsonPrimitive jsonPrimitive3 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            if (jsonPrimitive3 != null) {
                entry.put("hint", jsonPrimitive3);
            }
        }
        Object obj5 = jsonObject.get("chooser");
        JsonObject jsonObject3 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
        if (jsonObject3 != null) {
            entry.put("chooser", jsonObject3);
        }
        Object obj6 = jsonObject.get("limitReached");
        JsonPrimitive jsonPrimitive4 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
        if (jsonPrimitive4 != null) {
            entry.put("limitReached", jsonPrimitive4);
            Object obj7 = jsonObject.get("hint");
            JsonPrimitive jsonPrimitive5 = obj7 instanceof JsonPrimitive ? (JsonPrimitive) obj7 : null;
            if (jsonPrimitive5 != null) {
                entry.put("hint", jsonPrimitive5);
            }
        }
        if (!list.isEmpty()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((GuardVerdict) it.next()).toJson());
            }
            entry.put("guard", new JsonArray(arrayList));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$28(JsonObjectBuilder entry) {
        Intrinsics.checkNotNullParameter(entry, "$this$entry");
        JsonElementBuildersKt.put(entry, "ok", (Boolean) false);
        JsonElementBuildersKt.put(entry, "error", "guard_stopped");
        JsonElementBuildersKt.put(entry, "executed", (Boolean) false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0322  */
    private final ToolExecution finish(List<BatchStep> steps, List<? extends JsonElement> done, Stop stop, ToolExecution last, String callId, int step, List<Observation> seen) {
        String reason;
        StringBuilder sbAppend;
        String contentOrNull;
        String content;
        byte[] bArr;
        byte[] image;
        JsonObject content2;
        int index = stop != null ? stop.getIndex() : steps.size();
        this.executor.getRecorder().event(new RunEvent.Batch(this.executor.getRecorder().now(), index, steps.size(), stop != null, stop != null ? stop.getReason() : null));
        JsonElement jsonElement = (last == null || (content2 = last.getContent()) == null) ? null : (JsonElement) content2.get("screen");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boolean.valueOf(stop == null));
        String reason2 = stop != null ? stop.getReason() : null;
        if (reason2 == null) {
            Unit unit = Unit.INSTANCE;
        } else if (Intrinsics.areEqual(reason2, "confirmation_required")) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "confirmation_required");
            for (Map.Entry<String, JsonElement> entry : stop.getExtra().entrySet()) {
                jsonObjectBuilder.put(entry.getKey(), entry.getValue());
            }
            JsonElement jsonElement2 = (JsonElement) stop.getExtra().get("matched");
            if (jsonElement2 != null) {
                Intrinsics.checkNotNull(jsonElement2, "null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive");
                content = ((JsonPrimitive) jsonElement2).getContent();
            } else {
                content = null;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " spends money (" + content + "). It was not run, and the steps after it were not run either. Payment steps never go in do_steps: " + (this.executor.getConfirms() ? "follow the step's message (request_confirmation, or hand_to_user for a payment), then do that step on its own as a single tool call." : "do it on its own as a single tool call, not as part of a batch."));
            JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", (Boolean) false);
        } else if (Intrinsics.areEqual(reason2, "skipped_for_new_message")) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "batch_stopped");
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, "skipped_for_new_message");
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", (stop.getExecuted() ? "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " was run, but waiting for its condition was cut short" : "Steps " + (stop.getIndex() + 1) + "-" + steps.size() + " of " + steps.size() + " were skipped") + " to handle a new message from the user. Read the message first, then decide what to do next.");
            JsonElementBuildersKt.put(jsonObjectBuilder, "counts_as_failure", (Boolean) false);
        } else {
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "batch_stopped");
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, stop.getReason());
            String str = "Step " + (stop.getIndex() + 1) + " of " + steps.size();
            String str2 = " was not run (";
            if (BatchRunnerKt.appAccessDenied(stop.getReason())) {
                Object obj = stop.getEntry().get("message");
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                    contentOrNull = "Step " + (stop.getIndex() + 1) + " of " + steps.size() + " was not run (" + stop.getReason() + ").";
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", contentOrNull + " The remaining steps in this batch were not run.");
                JsonElementBuildersKt.put(jsonObjectBuilder, "retryable", (Boolean) false);
            } else {
                if (stop.getExecuted()) {
                    reason = stop.getReason();
                    sbAppend = new StringBuilder().append(str);
                    str2 = " was run but did not pass its check (";
                } else {
                    reason = stop.getReason();
                    sbAppend = new StringBuilder().append(str);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", sbAppend.append(str2).append(reason).append(")").toString() + "; the steps after it were not run. Check the screen, then continue one step at a time or with a new batch.");
            }
        }
        String str3 = this.advice;
        if (str3 != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "advice", str3);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "completed", Integer.valueOf(index));
        JsonElementBuildersKt.put(jsonObjectBuilder, "total", Integer.valueOf(steps.size()));
        List listPlus = CollectionsKt.plus((Collection) done, (Iterable) CollectionsKt.listOfNotNull(stop != null ? stop.getEntry() : null));
        List<JsonElement> rest = stop != null ? stop.getRest() : null;
        if (rest == null) {
            rest = CollectionsKt.emptyList();
        }
        jsonObjectBuilder.put("steps", new JsonArray(CollectionsKt.plus((Collection) listPlus, (Iterable) rest)));
        if (jsonElement != null) {
            jsonObjectBuilder.put("screen", jsonElement);
        }
        if (stop != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", (Boolean) true);
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Boolean changed = last != null ? last.getChanged() : null;
        if (this.executor.getRecorder().getSavesScreens()) {
            bArr = null;
        } else {
            if (last == null || (image = last.getFrame()) == null) {
                if (last != null) {
                    image = last.getImage();
                } else {
                    bArr = null;
                }
            }
            bArr = image;
        }
        JsonArray screenElements = last != null ? last.getScreenElements() : null;
        List<byte[]> images = last != null ? last.getImages() : null;
        if (images == null) {
            images = CollectionsKt.emptyList();
        }
        List<byte[]> list = images;
        List<Integer> imageIds = last != null ? last.getImageIds() : null;
        if (imageIds == null) {
            imageIds = CollectionsKt.emptyList();
        }
        return new ToolExecution(jsonObjectBuild, null, changed, null, bArr, list, null, screenElements, imageIds, seen, last != null ? last.getPlace() : null, 0L, null, null, 14410, null);
    }

    private final void note(BatchStep s, ToolExecution exec, List<GuardVerdict> v) {
        CollectionsKt.addAll(this.verdicts, v);
        String strInvoke = this.noteVerdicts.invoke(s, exec, v);
        if (strInvoke != null) {
            this.advice = strInvoke;
        }
    }

    /* JADX INFO: compiled from: BatchRunner.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0006\u001a\u0018\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J,\u0010\u0012\u001a\u0004\u0018\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u0017\u001a\u00020\u00182\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/agent/BatchRunner$Companion;", "", "<init>", "()V", "NEW_MESSAGE", "", "parse", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/agent/BatchStep;", "argsJson", "available", "", "batchable", "untilFields", "Lkotlinx/serialization/json/JsonObject;", "u", "Lcom/wangzan101/mika/core/tool/Until;", "mixedSurface", "steps", "surfaceOf", "Lkotlin/Function1;", "redactArgs", "spec", "Lcom/wangzan101/mika/core/model/ToolSpec;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:153:0x02dc  */
        /* JADX WARN: Code duplicated, block: B:169:0x0312  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v3 */
        /* JADX WARN: Type inference failed for: r9v4, types: [kotlinx.serialization.json.JsonObject] */
        /* JADX WARN: Type inference failed for: r9v6 */
        public final Pair<List<BatchStep>, String> parse(String argsJson, Set<String> available, List<String> batchable) {
            JsonObject jsonObject;
            Object next;
            Object next2;
            String content;
            JsonObject jsonObject2;
            Boolean booleanOrNull;
            boolean zBooleanValue;
            Double doubleOrNull;
            Double d;
            Double dValueOf;
            boolean z;
            Until until;
            String content2;
            String str;
            Set<String> available2 = available;
            List<String> batchable2 = batchable;
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(available2, "available");
            Intrinsics.checkNotNullParameter(batchable2, "batchable");
            JsonPrimitive jsonPrimitive = null;
            try {
                Json.Companion companion = Json.INSTANCE;
                String str2 = argsJson;
                if (StringsKt.isBlank(str2)) {
                    str2 = "{}";
                }
                JsonElement toJsonElement = companion.parseToJsonElement(str2);
                jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (SerializationException unused) {
            }
            if (jsonObject == null) {
                return TuplesKt.to(null, "arguments: must be a JSON object");
            }
            Iterator it = jsonObject.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str3 = (String) next;
                if (!Intrinsics.areEqual(str3, "steps") && !Intrinsics.areEqual(str3, HelperHandoff.KEY_REASON)) {
                    break;
                }
            }
            String str4 = (String) next;
            if (str4 != null) {
                return TuplesKt.to(null, str4 + ": unknown argument for do_steps");
            }
            Object obj = jsonObject.get((Object) "steps");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null) {
                return TuplesKt.to(null, "steps: required, an array of 1-20 steps");
            }
            int size = jsonArray.size();
            char c = 1;
            if (1 > size || size >= 21) {
                return TuplesKt.to(null, "steps: must have 1-20 items");
            }
            JsonArray jsonArray2 = jsonArray;
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            Iterator<JsonElement> it2 = jsonArray2.iterator();
            char c2 = 0;
            int i2 = 0;
            while (it2.hasNext()) {
                JsonElement next3 = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement = next3;
                ?? r9 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : jsonPrimitive;
                if (r9 == 0) {
                    return TuplesKt.to(jsonPrimitive, "steps[" + i3 + "]: must be an object with tool, args and optional expect");
                }
                Iterator it3 = r9.keySet().iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = jsonPrimitive;
                        break;
                    }
                    next2 = it3.next();
                } while (BatchRunnerKt.STEP_FIELDS.contains((String) next2));
                String str5 = (String) next2;
                if (str5 != null) {
                    return TuplesKt.to(jsonPrimitive, "steps[" + i3 + "]." + str5 + ": unknown field");
                }
                Object obj2 = r9.get("tool");
                JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : jsonPrimitive;
                if (jsonPrimitive2 != null) {
                    if (!jsonPrimitive2.getIsString()) {
                        jsonPrimitive2 = jsonPrimitive;
                    }
                    if (jsonPrimitive2 != null && (content = jsonPrimitive2.getContent()) != null) {
                        if (batchable2.contains(content) && available2.contains(content)) {
                            JsonElement jsonElement2 = (JsonElement) r9.get("args");
                            if (jsonElement2 == null) {
                                jsonObject2 = new JsonObject(MapsKt.emptyMap());
                            } else {
                                if (!(jsonElement2 instanceof JsonObject)) {
                                    return TuplesKt.to(jsonPrimitive, "steps[" + i3 + "].args: must be an object");
                                }
                                jsonObject2 = (JsonObject) jsonElement2;
                            }
                            String[] strArr = new String[3];
                            strArr[c2] = "expect";
                            strArr[c] = "expect_gone";
                            strArr[2] = "expect_app";
                            List listListOf = CollectionsKt.listOf((Object[]) strArr);
                            Iterator<JsonElement> it4 = it2;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, i)), 16));
                            Iterator it5 = listListOf.iterator();
                            while (it5.hasNext()) {
                                Object next4 = it5.next();
                                LinkedHashMap linkedHashMap2 = linkedHashMap;
                                Iterator it6 = it5;
                                String str6 = (String) next4;
                                JsonElement jsonElement3 = (JsonElement) r9.get(str6);
                                if (jsonElement3 != null) {
                                    if (jsonElement3 instanceof JsonPrimitive) {
                                        if (!((JsonPrimitive) jsonElement3).getIsString()) {
                                            jsonElement3 = null;
                                        }
                                        JsonPrimitive jsonPrimitive3 = (JsonPrimitive) jsonElement3;
                                        if (jsonPrimitive3 != null && (content2 = jsonPrimitive3.getContent()) != null) {
                                            if (StringsKt.isBlank(content2)) {
                                                content2 = null;
                                            }
                                            if (content2 == null) {
                                            }
                                        }
                                        return TuplesKt.to(null, "steps[" + i3 + "]." + str6 + ": must be a non-blank string");
                                    }
                                    return TuplesKt.to(null, "steps[" + i3 + "]." + str6 + ": must be a string");
                                }
                                content2 = null;
                                if (content2 != null) {
                                    String str7 = content2;
                                    if (content2.length() > 200) {
                                        return TuplesKt.to(null, "steps[" + i3 + "]." + str6 + ": must be at most 200 characters");
                                    }
                                    str = str7;
                                } else {
                                    str = null;
                                }
                                linkedHashMap2.put(next4, str);
                                it5 = it6;
                            }
                            LinkedHashMap linkedHashMap3 = linkedHashMap;
                            JsonElement jsonElement4 = (JsonElement) r9.get("wait_stable");
                            if (jsonElement4 == null) {
                                zBooleanValue = false;
                            } else {
                                if (!(jsonElement4 instanceof JsonPrimitive)) {
                                    return TuplesKt.to(null, "steps[" + i3 + "].wait_stable: must be true or false");
                                }
                                if (((JsonPrimitive) jsonElement4).getIsString()) {
                                    jsonElement4 = null;
                                }
                                JsonPrimitive jsonPrimitive4 = (JsonPrimitive) jsonElement4;
                                if (jsonPrimitive4 == null || (booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive4)) == null) {
                                    return TuplesKt.to(null, "steps[" + i3 + "].wait_stable: must be true or false");
                                }
                                zBooleanValue = booleanOrNull.booleanValue();
                            }
                            JsonElement jsonElement5 = (JsonElement) r9.get("timeout_s");
                            if (jsonElement5 != null) {
                                if (jsonElement5 instanceof JsonPrimitive) {
                                    if (((JsonPrimitive) jsonElement5).getIsString()) {
                                        jsonElement5 = null;
                                    }
                                    JsonPrimitive jsonPrimitive5 = (JsonPrimitive) jsonElement5;
                                    if (jsonPrimitive5 != null && (doubleOrNull = JsonElementKt.getDoubleOrNull(jsonPrimitive5)) != null) {
                                        double dDoubleValue = doubleOrNull.doubleValue();
                                        if (1.0d <= dDoubleValue) {
                                            d = doubleOrNull;
                                            if (dDoubleValue > 20) {
                                                d = null;
                                            }
                                        } else {
                                            d = null;
                                        }
                                        if (d != null) {
                                            dValueOf = Double.valueOf(d.doubleValue());
                                        }
                                    }
                                    return TuplesKt.to(null, "steps[" + i3 + "].timeout_s: must be a number of seconds, 1-20");
                                }
                                return TuplesKt.to(null, "steps[" + i3 + "].timeout_s: must be a number of seconds, 1-20");
                            }
                            dValueOf = null;
                            Collection collectionValues = linkedHashMap3.values();
                            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                Iterator it7 = collectionValues.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        if (((String) it7.next()) != null) {
                                        }
                                    } else if (zBooleanValue) {
                                        z = false;
                                    }
                                    z = true;
                                }
                            } else if (zBooleanValue) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (dValueOf != null && !z) {
                                return TuplesKt.to(null, "steps[" + i3 + "].timeout_s: only goes with expect, expect_gone, expect_app or wait_stable");
                            }
                            if (z) {
                                until = new Until((String) linkedHashMap3.get("expect"), (String) linkedHashMap3.get("expect_gone"), (String) linkedHashMap3.get("expect_app"), zBooleanValue, dValueOf != null ? (long) (dValueOf.doubleValue() * ((double) 1000)) : 8000L);
                            } else {
                                until = null;
                            }
                            arrayList.add(new BatchStep(content, jsonObject2.toString(), until));
                            available2 = available;
                            batchable2 = batchable;
                            i2 = i3;
                            it2 = it4;
                            jsonPrimitive = null;
                            c = 1;
                            i = 10;
                            c2 = 0;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : batchable) {
                                if (available.contains((String) obj3)) {
                                    arrayList2.add(obj3);
                                }
                            }
                            return TuplesKt.to(null, "steps[" + i3 + "].tool: " + content + " cannot be batched; only " + CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
                        }
                    }
                }
                return TuplesKt.to(jsonPrimitive, "steps[" + i3 + "].tool: required");
            }
            return TuplesKt.to(arrayList, jsonPrimitive);
        }

        public final String mixedSurface(List<BatchStep> steps, Function1<? super String, String> surfaceOf) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(surfaceOf, "surfaceOf");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = steps.iterator();
            while (it.hasNext()) {
                String strInvoke = surfaceOf.invoke(((BatchStep) it.next()).getTool());
                if (strInvoke != null) {
                    arrayList.add(strInvoke);
                }
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (listDistinct.size() < 2) {
                return null;
            }
            return Feedback.INSTANCE.format("batch.mixed_surface", TuplesKt.to("surfaces", CollectionsKt.joinToString$default(listDistinct, ", ", null, null, 0, null, null, 62, null)));
        }

        /* JADX WARN: Code duplicated, block: B:36:0x009d  */
        public final String redactArgs(String argsJson) {
            JsonObject jsonObject;
            JsonObject jsonObject2;
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(argsJson);
                jsonObject = toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null;
            } catch (SerializationException unused) {
            }
            if (jsonObject == null) {
                return Redactor.INSTANCE.text(argsJson);
            }
            Object obj = jsonObject.get((Object) "steps");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArray == null) {
                return Redactor.INSTANCE.text(argsJson);
            }
            JsonArray jsonArray2 = jsonArray;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
            for (JsonObject jsonObject3 : jsonArray2) {
                JsonObject jsonObject4 = jsonObject3 instanceof JsonObject ? (JsonObject) jsonObject3 : null;
                if (jsonObject4 != null) {
                    Object obj2 = jsonObject4.get((Object) "args");
                    JsonObject jsonObject5 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                    if (jsonObject5 != null) {
                        JsonObject jsonObject6 = jsonObject5;
                        if (jsonObject6.containsKey((Object) "text")) {
                            jsonObject2 = new JsonObject(MapsKt.plus(jsonObject4, TuplesKt.to("args", new JsonObject(MapsKt.plus(jsonObject6, TuplesKt.to("text", JsonElementKt.JsonPrimitive("***")))))));
                        } else {
                            jsonObject2 = (JsonObject) jsonObject3;
                        }
                    } else {
                        jsonObject2 = (JsonObject) jsonObject3;
                    }
                    jsonObject3 = jsonObject2;
                }
                arrayList.add(jsonObject3);
            }
            return Redactor.INSTANCE.text(new JsonObject(MapsKt.plus(jsonObject, TuplesKt.to("steps", new JsonArray(arrayList)))).toString());
        }

        public final ToolSpec spec(List<String> batchable) {
            Intrinsics.checkNotNullParameter(batchable, "batchable");
            String olVar = Prompts.INSTANCE.tool(BatchRunnerKt.DO_STEPS_TOOL, new Pair[0]);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "type", "object");
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "array");
            JsonElementBuildersKt.put(jsonObjectBuilder3, "minItems", (Number) 1);
            JsonElementBuildersKt.put(jsonObjectBuilder3, "maxItems", (Number) 20);
            JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "object");
            JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
            JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder6, "type", "string");
            List<String> list = batchable;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder6.put("enum", new JsonArray(arrayList));
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder5.put("tool", jsonObjectBuilder6.build());
            JsonObjectBuilder jsonObjectBuilder7 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder7, "type", "object");
            JsonElementBuildersKt.put(jsonObjectBuilder7, "description", "The arguments that tool takes on its own.");
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder5.put("args", jsonObjectBuilder7.build());
            JsonObjectBuilder jsonObjectBuilder8 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder8, "type", "string");
            JsonElementBuildersKt.put(jsonObjectBuilder8, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(jsonObjectBuilder8, "description", "Optional: after this step, wait until an element's name contains this text. Text already on screen before the step also matches, so pick text the step brings up.");
            Unit unit3 = Unit.INSTANCE;
            jsonObjectBuilder5.put("expect", jsonObjectBuilder8.build());
            JsonObjectBuilder jsonObjectBuilder9 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder9, "type", "string");
            JsonElementBuildersKt.put(jsonObjectBuilder9, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(jsonObjectBuilder9, "description", "Optional: wait until no element's name contains this text (a loading or progress label).");
            Unit unit4 = Unit.INSTANCE;
            jsonObjectBuilder5.put("expect_gone", jsonObjectBuilder9.build());
            JsonObjectBuilder jsonObjectBuilder10 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder10, "type", "string");
            JsonElementBuildersKt.put(jsonObjectBuilder10, "maxLength", (Number) 200);
            JsonElementBuildersKt.put(jsonObjectBuilder10, "description", "Optional: wait until the app in front (package name) or the page address contains this.");
            Unit unit5 = Unit.INSTANCE;
            jsonObjectBuilder5.put("expect_app", jsonObjectBuilder10.build());
            JsonObjectBuilder jsonObjectBuilder11 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder11, "type", "boolean");
            JsonElementBuildersKt.put(jsonObjectBuilder11, "description", "Optional: wait until the screen stops changing.");
            Unit unit6 = Unit.INSTANCE;
            jsonObjectBuilder5.put("wait_stable", jsonObjectBuilder11.build());
            JsonObjectBuilder jsonObjectBuilder12 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder12, "type", "number");
            JsonElementBuildersKt.put(jsonObjectBuilder12, "minimum", (Number) 1);
            JsonElementBuildersKt.put(jsonObjectBuilder12, "maximum", (Number) 20L);
            JsonElementBuildersKt.put(jsonObjectBuilder12, "description", "Optional: longest wait for this step's conditions, in seconds (default 8).");
            Unit unit7 = Unit.INSTANCE;
            jsonObjectBuilder5.put("timeout_s", jsonObjectBuilder12.build());
            Unit unit8 = Unit.INSTANCE;
            jsonObjectBuilder4.put("properties", jsonObjectBuilder5.build());
            jsonObjectBuilder4.put("required", new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive("tool"), JsonElementKt.JsonPrimitive("args")})));
            JsonElementBuildersKt.put(jsonObjectBuilder4, "additionalProperties", (Boolean) false);
            Unit unit9 = Unit.INSTANCE;
            jsonObjectBuilder3.put("items", jsonObjectBuilder4.build());
            Unit unit10 = Unit.INSTANCE;
            jsonObjectBuilder2.put("steps", jsonObjectBuilder3.build());
            JsonObjectBuilder jsonObjectBuilder13 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder13, "type", "string");
            JsonElementBuildersKt.put(jsonObjectBuilder13, "description", ToolDefKt.REASON_NOTE);
            Unit unit11 = Unit.INSTANCE;
            jsonObjectBuilder2.put(HelperHandoff.KEY_REASON, jsonObjectBuilder13.build());
            Unit unit12 = Unit.INSTANCE;
            jsonObjectBuilder.put("properties", jsonObjectBuilder2.build());
            jsonObjectBuilder.put("required", new JsonArray(CollectionsKt.listOf(JsonElementKt.JsonPrimitive("steps"))));
            JsonElementBuildersKt.put(jsonObjectBuilder, "additionalProperties", (Boolean) false);
            Unit unit13 = Unit.INSTANCE;
            return new ToolSpec(BatchRunnerKt.DO_STEPS_TOOL, olVar, jsonObjectBuilder.build().toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject untilFields(Until u) {
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            String appears = u.getAppears();
            if (appears != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "expect", appears);
            }
            String gone = u.getGone();
            if (gone != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "expect_gone", gone);
            }
            String place = u.getPlace();
            if (place != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "expect_app", place);
            }
            if (u.getStable()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "wait_stable", (Boolean) true);
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "timeout_s", Double.valueOf(u.getTimeoutMs() / 1000.0d));
            return jsonObjectBuilder.build();
        }
    }

    private final JsonObject entry(String tool, Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "tool", tool);
        b.invoke(jsonObjectBuilder);
        return jsonObjectBuilder.build();
    }
}
