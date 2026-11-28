package com.wangzan101.mika.core.mcp;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.action.ActionOutcome;
import com.wangzan101.mika.core.action.ActionOutcomeKt;
import com.wangzan101.mika.core.action.ActionRecorder;
import com.wangzan101.mika.core.action.ApprovalSettings;
import com.wangzan101.mika.core.action.Origin;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.run.RunEventBus;
import com.wangzan101.mika.core.run.RunPhase;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.RunStore;
import com.wangzan101.mika.core.run.StoredRun;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.guard.OperationGuards;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: McpServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020!0 J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020\u001dH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/wangzan101/mika/core/mcp/McpToolSession;", "", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "store", "Lcom/wangzan101/mika/core/run/RunStore;", "approvals", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/run/RunSpec;Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/run/RunStore;Lcom/wangzan101/mika/core/action/ApprovalSettings;Lkotlin/jvm/functions/Function0;)V", "getSpec", "()Lcom/wangzan101/mika/core/run/RunSpec;", "events", "Lcom/wangzan101/mika/core/run/RunEventBus;", "getEvents", "()Lcom/wangzan101/mika/core/run/RunEventBus;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "step", "", AppsAfterTask.KEY_CLOSED, "", "offered", "", "", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", NotificationCompat.CATEGORY_CALL, "Lkotlinx/serialization/json/JsonObject;", "name", "argumentsJson", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "error", "code", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpToolSession {
    private final Function0<Long> clock;
    private boolean closed;
    private final RunEventBus events;
    private final ActionExecutor executor;
    private final Mutex lock;
    private final Set<String> offered;
    private final RunSpec spec;
    private int step;
    private final RunStore store;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.mcp.McpToolSession$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: McpServer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.mcp.McpToolSession", f = "McpServer.kt", i = {0, 0, 0, 1, 1}, l = {106, 64}, m = NotificationCompat.CATEGORY_CALL, n = {"name", "argumentsJson", "$this$withLock_u24default$iv", "name", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpToolSession.this.call(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.mcp.McpToolSession$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: McpServer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.mcp.McpToolSession", f = "McpServer.kt", i = {0}, l = {106}, m = AppAfterTask.CLOSE, n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C13751 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13751(Continuation<? super C13751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return McpToolSession.this.close(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public McpToolSession(RunSpec spec, ToolDispatcher tools, RunStore store, ApprovalSettings approvals, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.spec = spec;
        this.tools = tools;
        this.store = store;
        this.clock = clock;
        this.events = new RunEventBus();
        int i = 1;
        Integer num = null;
        Object[] objArr = 0;
        this.lock = MutexKt.Mutex$default(false, 1, null);
        List<ToolSpec> listDefinitions = tools.definitions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDefinitions, 10));
        Iterator<T> it = listDefinitions.iterator();
        while (it.hasNext()) {
            arrayList.add(((ToolSpec) it.next()).getName());
        }
        this.offered = CollectionsKt.toSet(arrayList);
        this.executor = new ActionExecutor(this.tools, new OperationGuards(num, i, objArr == true ? 1 : 0), null, new McpToolSession$executor$1(null), new ActionRecorder(this.events, this.clock, null, 4, null), this.tools.offScreenGuard(), approvals, this.spec.getProvenance(), null, true, null, null, 3328, null);
        this.store.save(new StoredRun(this.spec.m7864getIda2qh2mg(), this.spec.getThreadId(), this.spec.getGoal(), RunPhase.Running.INSTANCE, null, null, true, null, null, null, null, null, null, null, 16304, null));
        this.events.event(new RunEvent.State(this.clock.invoke().longValue(), "mcp_session_started", this.spec.m7864getIda2qh2mg()));
    }

    public final RunSpec getSpec() {
        return this.spec;
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    public final List<ToolSpec> tools() {
        return this.tools.definitions();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object call(String str, String str2, Continuation<? super JsonObject> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Mutex mutex;
        String str3;
        String str4;
        Mutex mutex2;
        Mutex mutex3;
        String str5;
        JsonObject jsonObjectError;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Mutex mutex4 = this.lock;
                    anonymousClass2.L$0 = str;
                    anonymousClass2.L$1 = str2;
                    anonymousClass2.L$2 = mutex4;
                    anonymousClass2.label = 1;
                    if (mutex4.lock(null, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutex = mutex4;
                    str3 = str;
                    str4 = str2;
                } else if (i == 1) {
                    Mutex mutex5 = (Mutex) anonymousClass2.L$2;
                    String str6 = (String) anonymousClass2.L$1;
                    String str7 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj);
                    mutex = mutex5;
                    str4 = str6;
                    str3 = str7;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex3 = (Mutex) anonymousClass2.L$1;
                    String str8 = (String) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        str5 = str8;
                        JsonObject content = ActionOutcomeKt.execution((ActionOutcome) obj).getContent();
                        this.events.event(new RunEvent.ToolResult(this.clock.invoke().longValue(), this.step, str5, content.toString(), (Boolean) null, (Integer) null, 0L, 0L, (String) null, "mcp_" + this.step, 384, (DefaultConstructorMarker) null));
                        jsonObjectError = content;
                        mutex = mutex3;
                        mutex.unlock(null);
                        return jsonObjectError;
                    } catch (Throwable th) {
                        th = th;
                    }
                }
                if (!this.closed) {
                    if (this.offered.contains(str3)) {
                        this.step++;
                        ActionExecutor actionExecutor = this.executor;
                        Part.ToolCall toolCall = new Part.ToolCall("mcp_" + this.step, str3, str4, (String) null, 8, (DefaultConstructorMarker) null);
                        Origin.McpTool mcpTool = new Origin.McpTool(this.step);
                        anonymousClass2.L$0 = str3;
                        anonymousClass2.L$1 = mutex;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.label = 2;
                        mutex2 = mutex;
                        try {
                            Object objRun$default = ActionExecutor.run$default(actionExecutor, toolCall, mcpTool, null, anonymousClass2, 4, null);
                            if (objRun$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str5 = str3;
                            obj = objRun$default;
                            mutex3 = mutex2;
                            JsonObject content2 = ActionOutcomeKt.execution((ActionOutcome) obj).getContent();
                            this.events.event(new RunEvent.ToolResult(this.clock.invoke().longValue(), this.step, str5, content2.toString(), (Boolean) null, (Integer) null, 0L, 0L, (String) null, "mcp_" + this.step, 384, (DefaultConstructorMarker) null));
                            jsonObjectError = content2;
                            mutex = mutex3;
                            mutex.unlock(null);
                            return jsonObjectError;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        jsonObjectError = error("unknown_tool");
                    }
                    mutex3 = mutex2;
                    mutex3.unlock(null);
                    throw th;
                }
                jsonObjectError = error("session_closed");
                mutex.unlock(null);
                return jsonObjectError;
            } catch (Throwable th3) {
                th = th3;
                mutex3 = mutex;
            }
        } catch (Throwable th4) {
            th = th4;
            mutex2 = mutex;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object close(Continuation<? super Unit> continuation) {
        C13751 c13751;
        Mutex mutex;
        if (continuation instanceof C13751) {
            c13751 = (C13751) continuation;
            if ((c13751.label & Integer.MIN_VALUE) != 0) {
                c13751.label -= Integer.MIN_VALUE;
            } else {
                c13751 = new C13751(continuation);
            }
        } else {
            c13751 = new C13751(continuation);
        }
        Object obj = c13751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13751.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.lock;
            c13751.L$0 = mutex2;
            c13751.label = 1;
            if (mutex2.lock(null, c13751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c13751.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (!this.closed) {
                this.closed = true;
                StoredRun storedRunMo7850getYFe6Kiw = this.store.mo7850getYFe6Kiw(this.spec.m7864getIda2qh2mg());
                if (storedRunMo7850getYFe6Kiw != null) {
                    this.store.save(storedRunMo7850getYFe6Kiw.m7868copyulYrBcw((14207 & 1) != 0 ? storedRunMo7850getYFe6Kiw.id : null, (14207 & 2) != 0 ? storedRunMo7850getYFe6Kiw.threadId : null, (14207 & 4) != 0 ? storedRunMo7850getYFe6Kiw.goal : null, (14207 & 8) != 0 ? storedRunMo7850getYFe6Kiw.phase : RunPhase.Ended.INSTANCE, (14207 & 16) != 0 ? storedRunMo7850getYFe6Kiw.reply : null, (14207 & 32) != 0 ? storedRunMo7850getYFe6Kiw.deliveryId : null, (14207 & 64) != 0 ? storedRunMo7850getYFe6Kiw.roundInProgress : false, (14207 & 128) != 0 ? storedRunMo7850getYFe6Kiw.triggerWindowKey : null, (14207 & 256) != 0 ? storedRunMo7850getYFe6Kiw.runSucceeded : null, (14207 & 512) != 0 ? storedRunMo7850getYFe6Kiw.channelPeer : null, (14207 & 1024) != 0 ? storedRunMo7850getYFe6Kiw.channelMessageId : null, (14207 & 2048) != 0 ? storedRunMo7850getYFe6Kiw.userText : null, (14207 & 4096) != 0 ? storedRunMo7850getYFe6Kiw.followUpId : null, (14207 & 8192) != 0 ? storedRunMo7850getYFe6Kiw.recordId : null));
                }
                this.events.event(new RunEvent.State(this.clock.invoke().longValue(), "mcp_session_ended", this.spec.m7864getIda2qh2mg()));
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    private final JsonObject error(String code) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
        JsonElementBuildersKt.put(jsonObjectBuilder, "error", code);
        return jsonObjectBuilder.build();
    }
}
