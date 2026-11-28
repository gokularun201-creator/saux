package com.wangzan101.mika.core.run;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ManualControl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 62\u00020\u0001:\u0006123456B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019J<\u0010\u001a\u001a\u0002H\u001b\"\u0004\b\u0000\u0010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00012\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010 Jf\u0010!\u001a\u0002H\u001b\"\u0004\b\u0000\u0010\u001b2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020#2\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u0002H\u001b\u0012\u0004\u0012\u00020#0\u001e2\b\b\u0002\u0010&\u001a\u00020\u00162\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010'J\u0018\u0010(\u001a\u00020#2\b\b\u0002\u0010)\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010*J8\u0010+\u001a\u0004\u0018\u0001H\u001b\"\b\b\u0000\u0010\u001b*\u00020\u00012\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001b0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010,J,\u0010-\u001a\u00020#2\u001c\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010,J.\u0010.\u001a\u00020\u00182\u001e\b\u0002\u0010/\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086@¢\u0006\u0002\u0010,J\u000e\u00100\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl;", "", "<init>", "()V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/core/run/ManualControl$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "ownership", "Lkotlinx/coroutines/sync/Mutex;", "activeActions", "", "input", "value", "", "version", "getVersion", "()J", "defaultObserver", "Lcom/wangzan101/mika/core/run/ManualControl$Observer;", "awaitAutomatic", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "plan", ExifInterface.GPS_DIRECTION_TRUE, "participant", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "automatic", "observation", "", "refresh", "refreshed", "observer", "(ZZLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/ManualControl$Observer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "begin", "timeoutMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInput", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reconfigure", "end", HelperHandoff.KEY_ACCEPTED, AppAfterTask.CLOSE, "State", "Interrupted", "Observer", "Lease", "Plan", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManualControl {
    public static final String CHANGED = "manual_control_changed";
    private final MutableStateFlow<State> _state;
    private final MutableStateFlow<Integer> activeActions;
    private final Observer defaultObserver;
    private final Mutex input;
    private final Mutex ownership;
    private final StateFlow<State> state;
    private volatile long version;

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$State;", "", "<init>", "(Ljava/lang/String;I)V", "Automatic", "Requesting", "Manual", "Closed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        Automatic,
        Requesting,
        Manual,
        Closed;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.Closed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.Requesting.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.Manual.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.Automatic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$automatic$1, reason: invalid class name */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {51, 54, 144, 64}, m = "automatic", n = {"refreshed", "observer", "block", "observation", "refresh", "planned", "refreshed", "observer", "block", "$this$withLock_u24default$iv", "observation", "refresh", "planned", "refreshed", "observer", "lease", "refresh"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.automatic(false, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$awaitAutomatic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {}, l = {40}, m = "awaitAutomatic", n = {}, s = {})
    static final class C14231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14231(Continuation<? super C14231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.awaitAutomatic(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$begin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0, 0, 1, 1, 1}, l = {76, 141}, m = "begin", n = {"requested", "handed", "requested", "handed", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C14241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14241(Continuation<? super C14241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.begin(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$close$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0}, l = {141}, m = AppAfterTask.CLOSE, n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C14251 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14251(Continuation<? super C14251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.close(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$end$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0, 0, 1}, l = {141, 123}, m = "end", n = {HelperHandoff.KEY_ACCEPTED, "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C14261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14261(Continuation<? super C14261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.end(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$plan$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0, 0}, l = {44, MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_15}, m = "plan", n = {"participant", "block"}, s = {"L$0", "L$1"})
    static final class C14271<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14271(Continuation<? super C14271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.plan(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$reconfigure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0, 1, 1, 2, 3, 3, 4, 4, 5, 5, 5, 6, 6}, l = {107, 141, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 152, 113, 160, 114}, m = "reconfigure", n = {"block", "block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "block", "$this$withLock_u24default$iv", "block", "$this$withLock_u24default$iv", "block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C14291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C14291(Continuation<? super C14291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.reconfigure(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$userInput$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl", f = "ManualControl.kt", i = {0, 0, 1}, l = {141, 98}, m = "userInput", n = {"block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C14311<T> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14311(Continuation<? super C14311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualControl.this.userInput(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean automatic$lambda$1(Object obj) {
        return true;
    }

    public ManualControl() {
        MutableStateFlow<State> MutableStateFlow = StateFlowKt.MutableStateFlow(State.Automatic);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.ownership = MutexKt.Mutex$default(false, 1, null);
        this.activeActions = StateFlowKt.MutableStateFlow(0);
        this.input = MutexKt.Mutex$default(false, 1, null);
        this.defaultObserver = new Observer();
    }

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Interrupted;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Interrupted extends Exception {
        public Interrupted() {
            super("The user changed the screen. Read the current screen again before acting.");
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final long getVersion() {
        return this.version;
    }

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Observer;", "", "<init>", "()V", "version", "", "getVersion$core", "()J", "setVersion$core", "(J)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Observer {
        private volatile long version;

        /* JADX INFO: renamed from: getVersion$core, reason: from getter */
        public final long getVersion() {
            return this.version;
        }

        public final void setVersion$core(long j) {
            this.version = j;
        }
    }

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Lease;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "owner", "Lcom/wangzan101/mika/core/run/ManualControl;", "<init>", "(Lcom/wangzan101/mika/core/run/ManualControl;)V", "getOwner", "()Lcom/wangzan101/mika/core/run/ManualControl;", "active", "", "getActive", "()Z", "setActive", "(Z)V", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Lease extends AbstractCoroutineContextElement {

        /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private boolean active;
        private final ManualControl owner;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lease(ManualControl owner) {
            super(INSTANCE);
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.owner = owner;
            this.active = true;
        }

        public final ManualControl getOwner() {
            return this.owner;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$Lease$Key, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ManualControl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Lease$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/run/ManualControl$Lease;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion implements CoroutineContext.Key<Lease> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public final boolean getActive() {
            return this.active;
        }

        public final void setActive(boolean z) {
            this.active = z;
        }
    }

    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Plan;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "owner", "Lcom/wangzan101/mika/core/run/ManualControl;", "participant", "", "version", "", "<init>", "(Lcom/wangzan101/mika/core/run/ManualControl;Ljava/lang/Object;J)V", "getOwner", "()Lcom/wangzan101/mika/core/run/ManualControl;", "getParticipant", "()Ljava/lang/Object;", "getVersion", "()J", "Key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Plan extends AbstractCoroutineContextElement {

        /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final ManualControl owner;
        private final Object participant;
        private final long version;

        /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$Plan$Key, reason: from kotlin metadata */
        /* JADX INFO: compiled from: ManualControl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/wangzan101/mika/core/run/ManualControl$Plan$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/wangzan101/mika/core/run/ManualControl$Plan;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion implements CoroutineContext.Key<Plan> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Plan(ManualControl owner, Object participant, long j) {
            super(INSTANCE);
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(participant, "participant");
            this.owner = owner;
            this.participant = participant;
            this.version = j;
        }

        public final ManualControl getOwner() {
            return this.owner;
        }

        public final Object getParticipant() {
            return this.participant;
        }

        public final long getVersion() {
            return this.version;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitAutomatic(Continuation<? super Unit> continuation) {
        C14231 c14231;
        if (continuation instanceof C14231) {
            c14231 = (C14231) continuation;
            if ((c14231.label & Integer.MIN_VALUE) != 0) {
                c14231.label -= Integer.MIN_VALUE;
            } else {
                c14231 = new C14231(continuation);
            }
        } else {
            c14231 = new C14231(continuation);
        }
        Object objFirst = c14231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14231.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objFirst);
            Lease lease = (Lease) c14231.getContext().get(Lease.INSTANCE);
            if (lease != null && lease.getOwner() == this && lease.getActive()) {
                return Unit.INSTANCE;
            }
            MutableStateFlow<State> mutableStateFlow = this._state;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
            c14231.label = 1;
            objFirst = FlowKt.first(mutableStateFlow, anonymousClass3, c14231);
            if (objFirst == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFirst);
        }
        if (objFirst == State.Closed) {
            throw new CancellationException("run closed");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$awaitAutomatic$3, reason: invalid class name */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/run/ManualControl$State;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl$awaitAutomatic$3", f = "ManualControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<State, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(State state, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            State state = (State) this.L$0;
            return Boxing.boxBoolean(state == State.Automatic || state == State.Closed);
        }
    }

    public static /* synthetic */ Object plan$default(ManualControl manualControl, Object obj, Function1 function1, Continuation continuation, int i, Object obj2) {
        Object obj3 = obj;
        if ((i & 1) != 0) {
            obj3 = manualControl;
        }
        return manualControl.plan(obj3, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object plan(Object obj, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C14271 c14271;
        if (continuation instanceof C14271) {
            c14271 = (C14271) continuation;
            if ((c14271.label & Integer.MIN_VALUE) != 0) {
                c14271.label -= Integer.MIN_VALUE;
            } else {
                c14271 = new C14271(continuation);
            }
        } else {
            c14271 = new C14271(continuation);
        }
        Object objWithContext = c14271.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14271.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithContext);
            c14271.L$0 = obj;
            c14271.L$1 = function1;
            c14271.label = 1;
            if (awaitAutomatic(c14271) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objWithContext);
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(objWithContext);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) c14271.L$1;
            obj = c14271.L$0;
            ResultKt.throwOnFailure(objWithContext);
        }
        Plan plan = (Plan) c14271.getContext().get(Plan.INSTANCE);
        if ((plan != null ? plan.getOwner() : null) == this && plan.getParticipant() == obj) {
            c14271.L$0 = null;
            c14271.L$1 = null;
            c14271.label = 2;
            objWithContext = function1.invoke(c14271);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
        Plan plan2 = new Plan(this, obj, this.version);
        C14282 c14282 = new C14282(function1, null);
        c14271.L$0 = null;
        c14271.L$1 = null;
        c14271.label = 3;
        objWithContext = BuildersKt.withContext(plan2, c14282, c14271);
        return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$plan$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl$plan$2", f = "ManualControl.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15}, m = "invokeSuspend", n = {}, s = {})
    static final class C14282<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C14282(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C14282> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14282(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C14282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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

    /* JADX WARN: Code duplicated, block: B:46:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f A[Catch: all -> 0x01f5, TryCatch #0 {all -> 0x01f5, blocks: (B:52:0x0133, B:55:0x013f, B:56:0x0141), top: B:93:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x015f  */
    /* JADX WARN: Code duplicated, block: B:64:0x016a A[Catch: all -> 0x01cd, TryCatch #2 {all -> 0x01cd, blocks: (B:62:0x0164, B:64:0x016a, B:67:0x0176, B:79:0x01c7, B:80:0x01cc), top: B:97:0x0164 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ee  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0127 -> B:93:0x0133). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final <T> java.lang.Object automatic(boolean r20, boolean r21, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r22, com.wangzan101.mika.core.run.ManualControl.Observer r23, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r24, kotlin.coroutines.Continuation<? super T> r25) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.run.ManualControl.automatic(boolean, boolean, kotlin.jvm.functions.Function1, com.wangzan101.mika.core.run.ManualControl$Observer, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object automatic$default(ManualControl manualControl, boolean z, boolean z2, Function1 function1, Observer observer, Function1 function2, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z3 = z;
        boolean z4 = (i & 2) != 0 ? z3 : z2;
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.core.run.ManualControl$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(ManualControl.automatic$lambda$1(obj2));
                }
            };
        }
        Function1 function3 = function1;
        if ((i & 8) != 0) {
            observer = manualControl.defaultObserver;
        }
        return manualControl.automatic(z3, z4, function3, observer, function2, continuation);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$automatic$4, reason: invalid class name */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl$automatic$4", f = "ManualControl.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function1<Continuation<? super T>, Object> function1 = this.$block;
                this.label = 1;
                obj = function1.invoke(this);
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

    public static /* synthetic */ Object begin$default(ManualControl manualControl, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 10000;
        }
        return manualControl.begin(j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0088 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:20:0x0050, B:29:0x007e, B:31:0x0088, B:38:0x009e), top: B:67:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x009e A[Catch: all -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:20:0x0050, B:29:0x007e, B:31:0x0088, B:38:0x009e), top: B:67:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object begin(long j, Continuation<? super Boolean> continuation) throws Throwable {
        C14241 c14241;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof C14241) {
            c14241 = (C14241) continuation;
            if ((c14241.label & Integer.MIN_VALUE) != 0) {
                c14241.label -= Integer.MIN_VALUE;
            } else {
                c14241 = new C14241(continuation);
            }
        } else {
            c14241 = new C14241(continuation);
        }
        Object obj = c14241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14241.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
            Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
            try {
                ManualControl$begin$ready$1 manualControl$begin$ready$1 = new ManualControl$begin$ready$1(this, booleanRef4, null);
                c14241.L$0 = booleanRef4;
                c14241.L$1 = booleanRef5;
                c14241.label = 1;
                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, manualControl$begin$ready$1, c14241);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef2 = booleanRef5;
                obj = objWithTimeoutOrNull;
                booleanRef3 = booleanRef4;
                if (!Intrinsics.areEqual(obj, Boxing.boxBoolean(true))) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (!booleanRef2.element) {
                        this._state.compareAndSet(State.Requesting, State.Automatic);
                    }
                    return boolBoxBoolean;
                }
                mutex = this.input;
                c14241.L$0 = booleanRef3;
                c14241.L$1 = booleanRef2;
                c14241.L$2 = mutex;
                c14241.label = 2;
                if (mutex.lock(null, c14241) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef3;
                mutex2 = mutex;
            } catch (Throwable th) {
                th = th;
                booleanRef = booleanRef4;
                booleanRef2 = booleanRef5;
                if (!booleanRef2.element) {
                    this._state.compareAndSet(State.Requesting, State.Automatic);
                }
                throw th;
            }
        } else if (i == 1) {
            booleanRef2 = (Ref.BooleanRef) c14241.L$1;
            booleanRef3 = (Ref.BooleanRef) c14241.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(obj, Boxing.boxBoolean(true))) {
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                    if (!booleanRef2.element && booleanRef3.element) {
                        this._state.compareAndSet(State.Requesting, State.Automatic);
                    }
                    return boolBoxBoolean2;
                }
                mutex = this.input;
                c14241.L$0 = booleanRef3;
                c14241.L$1 = booleanRef2;
                c14241.L$2 = mutex;
                c14241.label = 2;
                if (mutex.lock(null, c14241) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef3;
                mutex2 = mutex;
            } catch (Throwable th2) {
                booleanRef = booleanRef3;
                th = th2;
                if (!booleanRef2.element && booleanRef.element) {
                    this._state.compareAndSet(State.Requesting, State.Automatic);
                }
                throw th;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex2 = (Mutex) c14241.L$2;
            booleanRef2 = (Ref.BooleanRef) c14241.L$1;
            booleanRef = (Ref.BooleanRef) c14241.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                if (!booleanRef2.element) {
                    this._state.compareAndSet(State.Requesting, State.Automatic);
                }
                throw th;
            }
        }
        try {
            if (this._state.compareAndSet(State.Requesting, State.Manual)) {
                this.version++;
                booleanRef2.element = true;
                z = true;
            }
            Boolean boolBoxBoolean3 = Boxing.boxBoolean(z);
            mutex2.unlock(null);
            if (!booleanRef2.element && booleanRef.element) {
                this._state.compareAndSet(State.Requesting, State.Automatic);
            }
            return boolBoxBoolean3;
        } catch (Throwable th4) {
            mutex2.unlock(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object userInput(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) throws Throwable {
        C14311 c14311;
        Function1<? super Continuation<? super T>, ? extends Object> function2;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof C14311) {
            c14311 = (C14311) continuation;
            if ((c14311.label & Integer.MIN_VALUE) != 0) {
                c14311.label -= Integer.MIN_VALUE;
            } else {
                c14311 = new C14311(continuation);
            }
        } else {
            c14311 = new C14311(continuation);
        }
        Object objInvoke = c14311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14311.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Mutex mutex3 = this.input;
                c14311.L$0 = function1;
                c14311.L$1 = mutex3;
                c14311.label = 1;
                if (mutex3.lock(null, c14311) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function2 = function1;
                mutex = mutex3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c14311.L$0;
                    try {
                        ResultKt.throwOnFailure(objInvoke);
                        mutex = mutex2;
                        mutex.unlock(null);
                        return objInvoke;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                mutex = (Mutex) c14311.L$1;
                function2 = (Function1) c14311.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            if (this._state.getValue() != State.Manual) {
                objInvoke = null;
            } else {
                c14311.L$0 = mutex;
                c14311.L$1 = null;
                c14311.label = 2;
                objInvoke = function2.invoke(c14311);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutex2 = mutex;
                mutex = mutex2;
            }
            mutex.unlock(null);
            return objInvoke;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #3 {all -> 0x012c, blocks: (B:60:0x010e, B:68:0x011e, B:69:0x0121, B:45:0x00bb, B:47:0x00c5), top: B:108:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #1 {all -> 0x011b, blocks: (B:54:0x00f2, B:56:0x00fc, B:63:0x0115), top: B:104:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x010b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115 A[Catch: all -> 0x011b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x011b, blocks: (B:54:0x00f2, B:56:0x00fc, B:63:0x0115), top: B:104:0x00f2 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0122  */
    /* JADX WARN: Code duplicated, block: B:77:0x0132  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:81:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0149  */
    /* JADX WARN: Code duplicated, block: B:85:0x0155 A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:83:0x014b, B:85:0x0155, B:91:0x0167), top: B:111:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:91:0x0167 A[Catch: all -> 0x016f, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:83:0x014b, B:85:0x0155, B:91:0x0167), top: B:111:0x014b }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0177  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v22, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v28, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00ef -> B:104:0x00f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0122 -> B:71:0x0124). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0169 -> B:34:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:77:0x0132
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object reconfigure(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.run.ManualControl.reconfigure(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object reconfigure$resize(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, ManualControl manualControl, Continuation<? super Boolean> continuation) {
        ManualControl$reconfigure$resize$1 manualControl$reconfigure$resize$1;
        if (continuation instanceof ManualControl$reconfigure$resize$1) {
            manualControl$reconfigure$resize$1 = (ManualControl$reconfigure$resize$1) continuation;
            if ((manualControl$reconfigure$resize$1.label & Integer.MIN_VALUE) != 0) {
                manualControl$reconfigure$resize$1.label -= Integer.MIN_VALUE;
            } else {
                manualControl$reconfigure$resize$1 = new ManualControl$reconfigure$resize$1(continuation);
            }
        } else {
            manualControl$reconfigure$resize$1 = new ManualControl$reconfigure$resize$1(continuation);
        }
        Object objInvoke = manualControl$reconfigure$resize$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = manualControl$reconfigure$resize$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            manualControl$reconfigure$resize$1.L$0 = manualControl;
            manualControl$reconfigure$resize$1.label = 1;
            objInvoke = function1.invoke(manualControl$reconfigure$resize$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            manualControl = (ManualControl) manualControl$reconfigure$resize$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            manualControl.version++;
        }
        return objInvoke;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$reconfigure$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/run/ManualControl$State;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl$reconfigure$2", f = "ManualControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14302 extends SuspendLambda implements Function2<State, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C14302(Continuation<? super C14302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14302 c14302 = new C14302(continuation);
            c14302.L$0 = obj;
            return c14302;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(State state, Continuation<? super Boolean> continuation) {
            return ((C14302) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((State) this.L$0) != State.Requesting);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ManualControl$end$2, reason: invalid class name */
    /* JADX INFO: compiled from: ManualControl.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.ManualControl$end$2", f = "ManualControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object end$default(ManualControl manualControl, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new AnonymousClass2(null);
        }
        return manualControl.end(function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object end(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super Unit> continuation) throws Throwable {
        C14261 c14261;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof C14261) {
            c14261 = (C14261) continuation;
            if ((c14261.label & Integer.MIN_VALUE) != 0) {
                c14261.label -= Integer.MIN_VALUE;
            } else {
                c14261 = new C14261(continuation);
            }
        } else {
            c14261 = new C14261(continuation);
        }
        Object obj = c14261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14261.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.input;
                c14261.L$0 = function1;
                c14261.L$1 = mutex;
                c14261.label = 1;
                if (mutex.lock(null, c14261) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) c14261.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue() && this._state.getValue() == State.Manual) {
                            this.version++;
                            this._state.setValue(State.Automatic);
                        }
                        Unit unit = Unit.INSTANCE;
                        mutex2.unlock(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex3 = (Mutex) c14261.L$1;
                Function1<? super Continuation<? super Boolean>, ? extends Object> function2 = (Function1) c14261.L$0;
                ResultKt.throwOnFailure(obj);
                mutex = mutex3;
                function1 = function2;
            }
            c14261.L$0 = mutex;
            c14261.L$1 = null;
            c14261.label = 2;
            Object objInvoke = function1.invoke(c14261);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex4 = mutex;
            obj = objInvoke;
            mutex2 = mutex4;
            if (((Boolean) obj).booleanValue()) {
                this.version++;
                this._state.setValue(State.Automatic);
            }
            Unit unit2 = Unit.INSTANCE;
            mutex2.unlock(null);
            return unit2;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object close(Continuation<? super Unit> continuation) {
        C14251 c14251;
        Mutex mutex;
        if (continuation instanceof C14251) {
            c14251 = (C14251) continuation;
            if ((c14251.label & Integer.MIN_VALUE) != 0) {
                c14251.label -= Integer.MIN_VALUE;
            } else {
                c14251 = new C14251(continuation);
            }
        } else {
            c14251 = new C14251(continuation);
        }
        Object obj = c14251.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c14251.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.input;
            c14251.L$0 = mutex2;
            c14251.label = 1;
            if (mutex2.lock(null, c14251) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = (Mutex) c14251.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            this._state.setValue(State.Closed);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }
}
