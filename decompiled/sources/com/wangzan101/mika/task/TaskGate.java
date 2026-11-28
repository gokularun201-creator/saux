package com.wangzan101.mika.task;

import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.agent.GateReason;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TaskGate.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B«\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012 \b\u0002\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\n\u0012\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u001b\u001a\u00020\bJ\u0006\u0010\u001f\u001a\u00020\bJ\u0006\u0010\"\u001a\u00020\bJ4\u0010#\u001a\u00020\u00042\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\b0\nH\u0086@¢\u0006\u0002\u0010'J,\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\f2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\b0\nH\u0086@¢\u0006\u0002\u0010*J6\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020\f2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010,\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010-R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001c\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010 \u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b!\u0010\u001e¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/task/TaskGate;", "", "locked", "Lkotlinx/coroutines/flow/StateFlow;", "", "shellAvailable", "refreshLocked", "Lkotlin/Function0;", "", "unattendedUnlock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "unlockFailureMessage", "recoverUnlockFailure", "onRecoveryFailure", "moveBack", "<init>", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "movedAway", "Lkotlinx/coroutines/flow/MutableStateFlow;", "userOnPage", "resumes", "", "hasPassed", "resumesAtMove", "onTaskMovedAway", "movedAwayPending", "getMovedAwayPending", "()Z", "onUserOnPage", "userOnPagePending", "getUserOnPagePending", "resume", "pass", "phone", "setWaiting", "Lcom/wangzan101/mika/core/agent/TaskState;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseForUser", "why", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pauseUntilResume", "seen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskGate {
    private boolean hasPassed;
    private final StateFlow<Boolean> locked;
    private final Function1<Continuation<? super Boolean>, Object> moveBack;
    private final MutableStateFlow<Boolean> movedAway;
    private final Function1<String, Unit> onRecoveryFailure;
    private final Function0<Boolean> recoverUnlockFailure;
    private final Function0<Unit> refreshLocked;
    private final MutableStateFlow<Integer> resumes;
    private volatile int resumesAtMove;
    private final StateFlow<Boolean> shellAvailable;
    private final Function1<Continuation<? super String>, Object> unattendedUnlock;
    private final Function0<String> unlockFailureMessage;
    private final MutableStateFlow<Boolean> userOnPage;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final GateReason LOCKED = new GateReason("waiting_unlock", null, false, false, 14, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pass$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate", f = "TaskGate.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7}, l = {80, 83, 86, 87, 87, 94, TarConstants.SPARSELEN_GNU, LocationRequestCompat.QUALITY_LOW_POWER}, m = "pass", n = {"phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun", "phone", "setWaiting", "recoveredMidRun"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskGate.this.pass(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pass$lambda$4() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaskGate(StateFlow<Boolean> locked, StateFlow<Boolean> shellAvailable, Function0<Unit> function0, Function1<? super Continuation<? super String>, ? extends Object> function1, Function0<String> unlockFailureMessage, Function0<Boolean> recoverUnlockFailure, Function1<? super String, Unit> onRecoveryFailure, Function1<? super Continuation<? super Boolean>, ? extends Object> moveBack) {
        Intrinsics.checkNotNullParameter(locked, "locked");
        Intrinsics.checkNotNullParameter(shellAvailable, "shellAvailable");
        Intrinsics.checkNotNullParameter(unlockFailureMessage, "unlockFailureMessage");
        Intrinsics.checkNotNullParameter(recoverUnlockFailure, "recoverUnlockFailure");
        Intrinsics.checkNotNullParameter(onRecoveryFailure, "onRecoveryFailure");
        Intrinsics.checkNotNullParameter(moveBack, "moveBack");
        this.locked = locked;
        this.shellAvailable = shellAvailable;
        this.refreshLocked = function0;
        this.unattendedUnlock = function1;
        this.unlockFailureMessage = unlockFailureMessage;
        this.recoverUnlockFailure = recoverUnlockFailure;
        this.onRecoveryFailure = onRecoveryFailure;
        this.moveBack = moveBack;
        this.movedAway = StateFlowKt.MutableStateFlow(false);
        this.userOnPage = StateFlowKt.MutableStateFlow(false);
        this.resumes = StateFlowKt.MutableStateFlow(0);
    }

    public /* synthetic */ TaskGate(StateFlow stateFlow, StateFlow stateFlow2, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateFlow, stateFlow2, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.TaskGate$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskGate._init_$lambda$0();
            }
        } : function2, (i & 32) != 0 ? new Function0() { // from class: com.wangzan101.mika.task.TaskGate$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TaskGate._init_$lambda$1());
            }
        } : function3, (i & 64) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.TaskGate$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskGate._init_$lambda$2((String) obj);
            }
        } : function4, function5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0() {
        return UiTextKt.tr(R.string.trigger_unlock_failed, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final void onTaskMovedAway() {
        if (!this.movedAway.getValue().booleanValue()) {
            this.resumesAtMove = this.resumes.getValue().intValue();
        }
        this.movedAway.setValue(true);
    }

    public final boolean getMovedAwayPending() {
        return this.movedAway.getValue().booleanValue();
    }

    public final void onUserOnPage() {
        this.userOnPage.setValue(true);
    }

    public final boolean getUserOnPagePending() {
        return this.userOnPage.getValue().booleanValue();
    }

    public final void resume() {
        Integer value;
        MutableStateFlow<Integer> mutableStateFlow = this.resumes;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, Integer.valueOf(value.intValue() + 1)));
        this.userOnPage.setValue(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object pass$default(TaskGate taskGate, Function0 function0, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.task.TaskGate$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TaskGate.pass$lambda$4());
                }
            };
        }
        return taskGate.pass(function0, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x015c  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:60:0x0197  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e6 -> B:33:0x00ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0192 -> B:49:0x014e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01f5 -> B:33:0x00ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0228 -> B:100:0x026b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x025a -> B:100:0x026b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object pass(kotlin.jvm.functions.Function0<java.lang.Boolean> r16, kotlin.jvm.functions.Function1<? super com.wangzan101.mika.core.agent.TaskState, kotlin.Unit> r17, kotlin.coroutines.Continuation<? super java.lang.Boolean> r18) {
        /*
            Method dump skipped, instruction units count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.TaskGate.pass(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pass$3, reason: invalid class name */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate$pass$3", f = "TaskGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.Z$0);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pass$4, reason: invalid class name */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate$pass$4", f = "TaskGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass4) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.Z$0);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pass$5, reason: invalid class name */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate$pass$5", f = "TaskGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass5) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!this.Z$0);
        }
    }

    public final Object pauseForUser(String str, Function1<? super TaskState, Unit> function1, Continuation<? super Unit> continuation) {
        int iIntValue = this.resumes.getValue().intValue();
        function1.invoke(new TaskState.Held(new GateReason(RemoteStatus.PAUSED, str, true, true)));
        Object objFirst = FlowKt.first(this.resumes, new AnonymousClass2(iIntValue, null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pauseForUser$2, reason: invalid class name */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate$pauseForUser$2", f = "TaskGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
        final /* synthetic */ int $seen;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$seen = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$seen, continuation);
            anonymousClass2.I$0 = ((Number) obj).intValue();
            return anonymousClass2;
        }

        public final Object invoke(int i, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.I$0 != this.$seen);
        }
    }

    static /* synthetic */ Object pauseUntilResume$default(TaskGate taskGate, String str, Function1 function1, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = taskGate.resumes.getValue().intValue();
        }
        return taskGate.pauseUntilResume(str, function1, i, continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskGate$pauseUntilResume$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskGate$pauseUntilResume$2", f = "TaskGate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C17272 extends SuspendLambda implements Function2<Integer, Continuation<? super Boolean>, Object> {
        final /* synthetic */ int $seen;
        /* synthetic */ int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17272(int i, Continuation<? super C17272> continuation) {
            super(2, continuation);
            this.$seen = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17272 c17272 = new C17272(this.$seen, continuation);
            c17272.I$0 = ((Number) obj).intValue();
            return c17272;
        }

        public final Object invoke(int i, Continuation<? super Boolean> continuation) {
            return ((C17272) create(Integer.valueOf(i), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Boolean> continuation) {
            return invoke(num.intValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.I$0 != this.$seen);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object pauseUntilResume(String str, Function1<? super TaskState, Unit> function1, int i, Continuation<? super Unit> continuation) {
        function1.invoke(new TaskState.Held(INSTANCE.paused(str)));
        Object objFirst = FlowKt.first(this.resumes, new C17272(i, null), continuation);
        return objFirst == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFirst : Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: TaskGate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u0010\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/task/TaskGate$Companion;", "", "<init>", "()V", "LOCKED", "Lcom/wangzan101/mika/core/agent/GateReason;", "getLOCKED", "()Lcom/wangzan101/mika/core/agent/GateReason;", RemoteStatus.PAUSED, "why", "", "userStep", "pickCopy", KnowledgeIndex.APP, "finishCopy", "MOVED_AWAY", "getMOVED_AWAY", "()Ljava/lang/String;", "MOVE_BACK_FAILED", "getMOVE_BACK_FAILED", "SHELL_DOWN", "getSHELL_DOWN", "USER_ON_PAGE", "getUSER_ON_PAGE", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final GateReason getLOCKED() {
            return TaskGate.LOCKED;
        }

        public final GateReason paused(String why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new GateReason(RemoteStatus.PAUSED, why, true, false, 8, null);
        }

        public final GateReason userStep(String why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new GateReason("waiting_user", why, false, true, 4, null);
        }

        public final String pickCopy(String app) {
            String strTr;
            return (app == null || (strTr = UiTextKt.tr(R.string.gate_pick_app, app)) == null) ? UiTextKt.tr(R.string.gate_pick_system, new Object[0]) : strTr;
        }

        public final String finishCopy(String app) {
            String strTr;
            return (app == null || (strTr = UiTextKt.tr(R.string.gate_finish_app, app)) == null) ? UiTextKt.tr(R.string.gate_finish_unknown, new Object[0]) : strTr;
        }

        public final String getMOVED_AWAY() {
            return UiTextKt.tr(R.string.gate_moved_away, new Object[0]);
        }

        public final String getMOVE_BACK_FAILED() {
            return UiTextKt.tr(R.string.gate_move_back_failed, new Object[0]);
        }

        public final String getSHELL_DOWN() {
            return UiTextKt.tr(R.string.gate_shell_down, new Object[0]);
        }

        public final String getUSER_ON_PAGE() {
            return UiTextKt.tr(R.string.gate_user_on_page, new Object[0]);
        }
    }
}
