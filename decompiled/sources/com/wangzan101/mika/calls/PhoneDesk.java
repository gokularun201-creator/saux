package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.frontdesk.DeskBackground;
import com.wangzan101.mika.core.frontdesk.DeskPrompt;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.frontdesk.FrontDeskKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneDesk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 42\u00020\u0001:\u00014BÎ\u0001\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012S\b\u0002\u0010\b\u001aM\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012.\u0012,\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\t\u0012#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012#\b\u0002\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\nH\u0002J\b\u0010#\u001a\u0004\u0018\u00010\nJ\u000e\u0010$\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0011J\b\u0010'\u001a\u00020\u000fH\u0002J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\nH\u0002J3\u0010.\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0019\b\u0002\u00100\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\u0002\b2H\u0002J\b\u00103\u001a\u00020\u001fH\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000RY\u0010\b\u001aM\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012.\u0012,\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/wangzan101/mika/calls/PhoneDesk;", "", "ownerTask", "Lkotlin/Function0;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "ask", "Lcom/wangzan101/mika/calls/OwnerAsk;", "cue", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "text", "Lkotlin/Function1;", "", "spoken", "", "ended", "context", "canCue", "unrelayed", TaskService.KEY_REPLY, "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/calls/OwnerAsk;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "lock", "pending", AppsAfterTask.KEY_CLOSED, "held", "Lkotlinx/coroutines/CompletableDeferred;", "execute", "Lkotlinx/serialization/json/JsonObject;", "args", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectHint", "ownerTaskLine", "pushOwnerTaskChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppAfterTask.CLOSE, "isClosed", "relay", "attemptsLeft", "", "hold", NotificationCompat.CATEGORY_STATUS, "value", "result", HelperHandoff.KEY_NEXT, "extra", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "unavailable", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneDesk {
    public static final String CUE_MARK = "[Mika 给你的提示，不是对方说的话，不要照念] ";
    public static final int MAX_QUESTION_CHARS = 300;
    public static final String OWNER_TASK_PREFIX = "这通电话所属的任务：";
    private static final String POLICY = "以上文的通话规则和授权边界为准；与上文冲突时从严。";
    public static final String RELAY_BY_ASKING = "主人的回复不会自己送到你这里：请示之后，对方在等或过一会儿，再调用一次请示主人去取；结果是 owner_replied 就用你自己的话转告对方，是 still_waiting 就请对方稍等或说回头答复。";
    public static final String RELAY_BY_CUE = "主人的回复会以「[Mika 给你的提示…]」开头的提示送到你这里：用你自己的话转告对方，不要照念提示。";
    private final OwnerAsk ask;
    private final boolean canCue;
    private boolean closed;
    private final Function1<String, Boolean> context;
    private final Function2<String, Function1<? super Boolean, Unit>, Boolean> cue;
    private final CompletableDeferred<Unit> ended;
    private String held;
    private final Object lock;
    private final Function0<StateFlow<TaskState>> ownerTask;
    private boolean pending;
    private final Function1<String, Unit> unrelayed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhoneDesk.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OwnerReach.values().length];
            try {
                iArr[OwnerReach.Unreachable.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OwnerReach.Notified.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OwnerReach.InConversation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(function1, "<unused var>");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneDesk(Function0<? extends StateFlow<? extends TaskState>> ownerTask, OwnerAsk ask, Function2<? super String, ? super Function1<? super Boolean, Unit>, Boolean> cue, Function1<? super String, Boolean> context, boolean z, Function1<? super String, Unit> unrelayed) {
        Intrinsics.checkNotNullParameter(ownerTask, "ownerTask");
        Intrinsics.checkNotNullParameter(ask, "ask");
        Intrinsics.checkNotNullParameter(cue, "cue");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(unrelayed, "unrelayed");
        this.ownerTask = ownerTask;
        this.ask = ask;
        this.cue = cue;
        this.context = context;
        this.canCue = z;
        this.unrelayed = unrelayed;
        this.lock = new Object();
        this.ended = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
    }

    public /* synthetic */ PhoneDesk(Function0 function0, OwnerAsk ownerAsk, Function2 function2, Function1 function1, boolean z, Function1 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, ownerAsk, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(PhoneDesk._init_$lambda$0((String) obj, (Function1) obj2));
            }
        } : function2, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhoneDesk._init_$lambda$1((String) obj));
            }
        } : function1, (i & 16) != 0 ? true : z, (i & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneDesk._init_$lambda$2((String) obj);
            }
        } : function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public final Object execute(String str, JsonObject jsonObject, Continuation<? super JsonObject> continuation) {
        String strTake;
        String content;
        String string;
        if (!Intrinsics.areEqual(str, DeskTools.ASK_OWNER)) {
            return status("unsupported");
        }
        Object obj = jsonObject.get("question");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            strTake = null;
        } else {
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive == null || (content = jsonPrimitive.getContent()) == null || (string = StringsKt.trim((CharSequence) content).toString()) == null) {
                strTake = null;
            } else {
                strTake = StringsKt.take(string, 300);
            }
        }
        String str2 = strTake;
        if (str2 == null || str2.length() == 0) {
            return status("invalid_arguments");
        }
        synchronized (this.lock) {
            if (this.closed) {
                return unavailable();
            }
            final String str3 = this.held;
            if (str3 != null) {
                this.held = null;
                return result("owner_replied", "The owner has answered. Relay it to the caller in your own words; never read it out verbatim.", new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PhoneDesk.execute$lambda$6$lambda$5$lambda$4(str3, (JsonObjectBuilder) obj2);
                    }
                });
            }
            if (this.pending) {
                return this.canCue ? result$default(this, "busy", "Still waiting for the owner. Ask the caller to hold on a moment, or offer to get back to them.", null, 4, null) : result$default(this, "still_waiting", "No answer from the owner yet. Ask the caller to hold on a moment, or offer to get back to them; call ask_owner again a little later to collect the answer.", null, 4, null);
            }
            this.pending = true;
            Unit unit = Unit.INSTANCE;
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            int i = WhenMappings.$EnumSwitchMapping$0[this.ask.ask(strTake, new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PhoneDesk.execute$lambda$8(this.f$0, booleanRef, (String) obj2);
                }
            }).ordinal()];
            if (i == 1) {
                synchronized (this.lock) {
                    this.pending = false;
                    Unit unit2 = Unit.INSTANCE;
                }
                return unavailable();
            }
            if (i == 2) {
                return result$default(this, "asked", "Tell the caller you are checking and will reply shortly. " + collectHint(), null, 4, null);
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return result$default(this, "asked", "The owner may not see this right away. Tell the caller you have passed the question on; if no answer comes during this call, say the owner will get back to them. " + collectHint(), null, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$6$lambda$5$lambda$4(String str, JsonObjectBuilder result) {
        Intrinsics.checkNotNullParameter(result, "$this$result");
        JsonElementBuildersKt.put(result, TaskService.KEY_REPLY, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$8(PhoneDesk phoneDesk, Ref.BooleanRef booleanRef, String reply) {
        boolean z;
        Intrinsics.checkNotNullParameter(reply, "reply");
        synchronized (phoneDesk.lock) {
            z = false;
            if (!phoneDesk.closed && !booleanRef.element) {
                booleanRef.element = true;
                phoneDesk.pending = false;
                z = true;
            }
        }
        if (z) {
            String str = reply;
            if (!StringsKt.isBlank(str)) {
                phoneDesk.relay(StringsKt.trim((CharSequence) str).toString(), 2);
            }
        }
        return Unit.INSTANCE;
    }

    private final String collectHint() {
        return this.canCue ? "The owner's answer will reach you as a note; relay it in your own words." : "The owner's answer will NOT arrive by itself: call ask_owner again to collect it when the caller is waiting or after a short while, then relay it in your own words.";
    }

    public final String ownerTaskLine() {
        Companion companion = INSTANCE;
        StateFlow<TaskState> stateFlowInvoke = this.ownerTask.invoke();
        return companion.renderOwnerTask(stateFlowInvoke != null ? stateFlowInvoke.getValue() : null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.PhoneDesk$pushOwnerTaskChanges$2, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneDesk.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.PhoneDesk$pushOwnerTaskChanges$2", f = "PhoneDesk.kt", i = {0}, l = {124}, m = "invokeSuspend", n = {"watcher"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<TaskState> $flow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(StateFlow<? extends TaskState> stateFlow, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$flow = stateFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PhoneDesk.this.new AnonymousClass2(this.$flow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new PhoneDesk$pushOwnerTaskChanges$2$watcher$1(this.$flow, PhoneDesk.this, null), 3, null);
                this.L$0 = jobLaunch$default;
                this.label = 1;
                if (PhoneDesk.this.ended.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch$default;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                job = (Job) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            return Unit.INSTANCE;
        }
    }

    public final Object pushOwnerTaskChanges(Continuation<? super Unit> continuation) {
        Object objCoroutineScope;
        StateFlow<TaskState> stateFlowInvoke = this.ownerTask.invoke();
        return (stateFlowInvoke != null && (objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(stateFlowInvoke, null), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void close() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.pending = false;
            String str = this.held;
            this.held = null;
            this.ask.cancel();
            this.ended.complete(Unit.INSTANCE);
            if (str != null) {
                this.unrelayed.invoke(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isClosed() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed;
        }
        return z;
    }

    private final void relay(final String reply, final int attemptsLeft) {
        if (attemptsLeft <= 0) {
            hold(reply);
            return;
        }
        if (isClosed()) {
            this.unrelayed.invoke(reply);
        } else if (!this.canCue) {
            hold(reply);
        } else {
            if (this.cue.invoke(INSTANCE.replyCue(reply), new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PhoneDesk.relay$lambda$13(this.f$0, reply, attemptsLeft, ((Boolean) obj).booleanValue());
                }
            }).booleanValue()) {
                return;
            }
            hold(reply);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit relay$lambda$13(PhoneDesk phoneDesk, String str, int i, boolean z) {
        if (!z) {
            phoneDesk.relay(str, i - 1);
        }
        return Unit.INSTANCE;
    }

    private final void hold(String reply) {
        boolean z;
        synchronized (this.lock) {
            if (this.closed) {
                z = false;
            } else {
                this.held = reply;
                z = true;
            }
        }
        if (z) {
            return;
        }
        this.unrelayed.invoke(reply);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ JsonObject result$default(PhoneDesk phoneDesk, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.calls.PhoneDesk$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PhoneDesk.result$lambda$16((JsonObjectBuilder) obj2);
                }
            };
        }
        return phoneDesk.result(str, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit result$lambda$16(JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter(jsonObjectBuilder, "<this>");
        return Unit.INSTANCE;
    }

    private final JsonObject unavailable() {
        return result$default(this, "unavailable", "The owner can't be reached right now. Don't commit to anything; offer to get back to the caller later.", null, 4, null);
    }

    /* JADX INFO: compiled from: PhoneDesk.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ,\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/calls/PhoneDesk$Companion;", "", "<init>", "()V", "CUE_MARK", "", "OWNER_TASK_PREFIX", "MAX_QUESTION_CHARS", "", "replyCue", TaskService.KEY_REPLY, "background", "Lcom/wangzan101/mika/core/frontdesk/DeskBackground;", "owner", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "renderOwnerTask", "state", "systemPrompt", "phonePrompt", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "openingOwnerTask", "canCue", "", "POLICY", "standard", "protocol", "Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "RELAY_BY_CUE", "RELAY_BY_ASKING", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: PhoneDesk.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DeskTaskPhase.values().length];
                try {
                    iArr[DeskTaskPhase.Running.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DeskTaskPhase.Queued.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DeskTaskPhase.NeedsYou.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DeskTaskPhase.Done.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DeskTaskPhase.Failed.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[DeskTaskPhase.Cancelled.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String replyCue(String reply) {
            Intrinsics.checkNotNullParameter(reply, "reply");
            return "[Mika 给你的提示，不是对方说的话，不要照念] 主人回复了你刚才的请示：「" + reply + "」。用你自己的话简短转告对方。";
        }

        public final DeskBackground background(final StateFlow<? extends TaskState> owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new DeskBackground() { // from class: com.wangzan101.mika.calls.PhoneDesk$Companion$background$1
                @Override // com.wangzan101.mika.core.frontdesk.DeskBackground
                public final Object render(String str, Continuation<? super String> continuation) {
                    return PhoneDesk.INSTANCE.renderOwnerTask(owner.getValue());
                }
            };
        }

        public final String renderOwnerTask(TaskState state) {
            String str;
            if (state == null) {
                return null;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[FrontDeskKt.deskPhaseOf(state).ordinal()]) {
                case 1:
                    str = "进行中";
                    break;
                case 2:
                    str = "排队中";
                    break;
                case 3:
                    str = "等主人处理";
                    break;
                case 4:
                    str = "已完成";
                    break;
                case 5:
                    str = "没做成";
                    break;
                case 6:
                    str = Conversation.CANCELLED_OUTCOME;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return PhoneDesk.OWNER_TASK_PREFIX.concat(str);
        }

        public static /* synthetic */ String systemPrompt$default(Companion companion, String str, CallTaskBrief callTaskBrief, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.systemPrompt(str, callTaskBrief, str2, z);
        }

        /* JADX WARN: Code duplicated, block: B:6:0x0021  */
        public final String systemPrompt(String phonePrompt, CallTaskBrief task, String openingOwnerTask, boolean canCue) {
            String str;
            List<String> questions;
            Intrinsics.checkNotNullParameter(phonePrompt, "phonePrompt");
            StringBuilder sb = new StringBuilder();
            if (task != null) {
                str = "目标：" + task.getGoal();
                if (str == null) {
                    str = "本通电话没有交代具体目标。";
                }
            } else {
                str = "本通电话没有交代具体目标。";
            }
            sb.append(str);
            if (task != null && (questions = task.getQuestions()) != null) {
                if (questions.isEmpty()) {
                    questions = null;
                }
                if (questions != null) {
                    sb.append("\n必问事项：").append(CollectionsKt.joinToString$default(questions, "；", null, null, 0, null, null, 62, null));
                }
            }
            if (openingOwnerTask != null) {
                sb.append('\n').append(openingOwnerTask);
            }
            sb.append('\n').append(canCue ? PhoneDesk.RELAY_BY_CUE : PhoneDesk.RELAY_BY_ASKING);
            return phonePrompt + "\n\n" + DeskPrompt.INSTANCE.phone(sb.toString(), PhoneDesk.POLICY);
        }

        public final boolean canCue(boolean standard, CallVoiceProtocol protocol) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            return standard || protocol == CallVoiceProtocol.OPENAI_REALTIME;
        }
    }

    private final JsonObject status(String value) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, value);
        return jsonObjectBuilder.build();
    }

    private final JsonObject result(String status, String next, Function1<? super JsonObjectBuilder, Unit> extra) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, status);
        extra.invoke(jsonObjectBuilder);
        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_NEXT, next);
        String strOwnerTaskLine = ownerTaskLine();
        if (strOwnerTaskLine != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "owner_task", strOwnerTaskLine);
        }
        return jsonObjectBuilder.build();
    }
}
