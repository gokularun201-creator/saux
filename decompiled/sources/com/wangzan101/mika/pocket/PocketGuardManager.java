package com.wangzan101.mika.pocket;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.frontdesk.DeskLinesKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PocketGuardManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001*\b\u0007\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0014J\b\u0010/\u001a\u00020-H\u0002J\u0006\u00100\u001a\u00020-J\b\u00101\u001a\u00020\u0014H\u0016J\b\u00102\u001a\u00020-H\u0016J\u0010\u00103\u001a\u00020-2\u0006\u00104\u001a\u000205H\u0016J\u001a\u00106\u001a\u00020-2\b\u00107\u001a\u0004\u0018\u00010\u000f2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020-H\u0002J\b\u0010;\u001a\u00020\u0014H\u0002J\b\u0010<\u001a\u00020\u0014H\u0002J\u000e\u0010=\u001a\u00020-H\u0086@¢\u0006\u0002\u0010>J\u001c\u0010?\u001a\u00020-2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00140AH\u0086@¢\u0006\u0002\u0010BJ\u001c\u0010C\u001a\u00020-2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00140AH\u0086@¢\u0006\u0002\u0010BJ\u0010\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020$H\u0002J\b\u0010F\u001a\u00020-H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0004\n\u0002\u0010+¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/pocket/PocketGuardManager;", "Landroid/hardware/SensorEventListener;", "Lcom/wangzan101/mika/pocket/GuardLifecycle$Port;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "main", "Landroid/os/Handler;", "settings", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "sensors", "Landroid/hardware/SensorManager;", "proximity", "Landroid/hardware/Sensor;", ModelCaller.ROLE_LIGHT, "lifecycle", "Lcom/wangzan101/mika/pocket/GuardLifecycle;", "active", "", "monitoring", AppsAfterTask.KEY_CLOSED, "detector", "Lcom/wangzan101/mika/pocket/PocketDetector;", "completionGate", "Lcom/wangzan101/mika/pocket/CompletionLockGate;", "guardSuspended", "distance", "", "lux", "guard", "Landroid/view/View;", "windowManager", "Landroid/view/WindowManager;", "owner", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "retryStart", "Ljava/lang/Runnable;", "timer", "com/wangzan101/mika/pocket/PocketGuardManager$timer$1", "Lcom/wangzan101/mika/pocket/PocketGuardManager$timer$1;", "setTasksActive", "", "value", "refresh", AppAfterTask.CLOSE, RootControl.KEY_START, "stop", "onSensorChanged", NotificationCompat.CATEGORY_EVENT, "Landroid/hardware/SensorEvent;", "onAccuracyChanged", "sensor", "accuracy", "", "evaluate", "isCovered", "needsLock", "onTaskResumed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockWhileWaitingIfCovered", ConversationCall.END_IDLE, "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockAfterStopIfCovered", "showGuard", NotificationCompat.CATEGORY_SERVICE, "removeGuard", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PocketGuardManager implements SensorEventListener, GuardLifecycle.Port {
    public static final String ENABLED = "enabled";
    public static final String LOCK_ON_COMPLETION = "lock_on_completion";
    public static final String PREFS = "pocket_guard";
    private static final String TAG = "MikaPocketGuard";
    private boolean active;
    private boolean closed;
    private CompletionLockGate completionGate;
    private final Context context;
    private PocketDetector detector;
    private float distance;
    private View guard;
    private boolean guardSuspended;
    private final GuardLifecycle lifecycle;
    private final Sensor light;
    private final SharedPreferences.OnSharedPreferenceChangeListener listener;
    private float lux;
    private final Handler main;
    private boolean monitoring;
    private ScreenAccessibility owner;
    private final Sensor proximity;
    private final Runnable retryStart;
    private final SensorManager sensors;
    private final SharedPreferences settings;
    private final PocketGuardManager$timer$1 timer;
    private WindowManager windowManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [com.wangzan101.mika.pocket.PocketGuardManager$timer$1] */
    public PocketGuardManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.main = new Handler(Looper.getMainLooper());
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        this.settings = sharedPreferences;
        SensorManager sensorManager = (SensorManager) context.getSystemService(SensorManager.class);
        this.sensors = sensorManager;
        this.proximity = sensorManager != null ? sensorManager.getDefaultSensor(8) : null;
        this.light = sensorManager != null ? sensorManager.getDefaultSensor(5) : null;
        this.lifecycle = new GuardLifecycle(this);
        this.detector = new PocketDetector();
        this.distance = Float.NaN;
        this.lux = Float.NaN;
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda4
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                PocketGuardManager.listener$lambda$1(this.f$0, sharedPreferences2, str);
            }
        };
        this.listener = onSharedPreferenceChangeListener;
        this.retryStart = new Runnable() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                PocketGuardManager.retryStart$lambda$2(this.f$0);
            }
        };
        this.timer = new Runnable() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$timer$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.monitoring) {
                    this.this$0.evaluate();
                    this.this$0.main.postDelayed(this, 250L);
                }
            }
        };
        sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void listener$lambda$1(final PocketGuardManager pocketGuardManager, SharedPreferences sharedPreferences, String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1609594047) {
                if (iHashCode != 1549781544 || !str.equals(LOCK_ON_COMPLETION)) {
                    return;
                }
            } else if (!str.equals(ENABLED)) {
                return;
            }
            pocketGuardManager.main.post(new Runnable() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.refresh();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryStart$lambda$2(PocketGuardManager pocketGuardManager) {
        if (pocketGuardManager.closed) {
            return;
        }
        pocketGuardManager.refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTasksActive$lambda$3(PocketGuardManager pocketGuardManager, boolean z) {
        if (pocketGuardManager.closed) {
            return;
        }
        pocketGuardManager.active = z;
        pocketGuardManager.refresh();
    }

    public final void setTasksActive(final boolean value) {
        this.main.post(new Runnable() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PocketGuardManager.setTasksActive$lambda$3(this.f$0, value);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refresh() {
        boolean z = this.settings.getBoolean(ENABLED, false);
        if (!z) {
            removeGuard();
        }
        boolean z2 = z || this.settings.getBoolean(LOCK_ON_COMPLETION, false);
        if (!z2 || !this.active) {
            this.main.removeCallbacks(this.retryStart);
        }
        this.lifecycle.update(z2, this.active);
    }

    public final void close() {
        this.main.post(new Runnable() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PocketGuardManager.close$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$4(PocketGuardManager pocketGuardManager) {
        if (pocketGuardManager.closed) {
            return;
        }
        pocketGuardManager.closed = true;
        pocketGuardManager.main.removeCallbacks(pocketGuardManager.retryStart);
        pocketGuardManager.settings.unregisterOnSharedPreferenceChangeListener(pocketGuardManager.listener);
        pocketGuardManager.lifecycle.close();
    }

    @Override // com.wangzan101.mika.pocket.GuardLifecycle.Port
    public boolean start() {
        if (this.monitoring) {
            return true;
        }
        if (this.proximity == null || this.light == null) {
            Log.w(TAG, "pocket guard unavailable: missing sensors");
            return false;
        }
        this.detector = new PocketDetector();
        this.distance = Float.NaN;
        this.lux = Float.NaN;
        PocketGuardManager pocketGuardManager = this;
        boolean zRegisterListener = this.sensors.registerListener(pocketGuardManager, this.proximity, 3);
        boolean zRegisterListener2 = this.sensors.registerListener(pocketGuardManager, this.light, 3);
        if (!zRegisterListener || !zRegisterListener2) {
            this.sensors.unregisterListener(pocketGuardManager);
            Log.w(TAG, "pocket guard unavailable: sensor registration failed");
            this.main.removeCallbacks(this.retryStart);
            this.main.postDelayed(this.retryStart, 10000L);
            return false;
        }
        this.main.removeCallbacks(this.retryStart);
        this.monitoring = true;
        this.main.post(this.timer);
        return true;
    }

    @Override // com.wangzan101.mika.pocket.GuardLifecycle.Port
    public void stop() {
        CompletionLockGate completionLockGate = this.completionGate;
        if (completionLockGate != null) {
            completionLockGate.cancel();
        }
        this.guardSuspended = false;
        this.main.removeCallbacks(this.retryStart);
        this.monitoring = false;
        this.main.removeCallbacks(this.timer);
        SensorManager sensorManager = this.sensors;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        removeGuard();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int type = event.sensor.getType();
        if (type == 5) {
            this.lux = event.values[0];
        } else if (type == 8) {
            this.distance = event.values[0];
        }
        evaluate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    public final void evaluate() {
        boolean z;
        boolean z2;
        CompletionLockGate completionLockGate;
        if (this.monitoring) {
            ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
            if (this.guard != null && this.owner != value) {
                removeGuard();
                this.detector.failed();
            }
            boolean z3 = (Float.isNaN(this.distance) || Float.isNaN(this.lux) || this.proximity == null) ? false : true;
            if (z3) {
                float f = this.distance;
                Sensor sensor = this.proximity;
                Intrinsics.checkNotNull(sensor);
                if (f >= sensor.getMaximumRange() || this.lux >= 5.0f) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z3) {
                float f2 = this.distance;
                Sensor sensor2 = this.proximity;
                Intrinsics.checkNotNull(sensor2);
                if (f2 >= sensor2.getMaximumRange()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            if (!z && (completionLockGate = this.completionGate) != null) {
                completionLockGate.cancel();
            }
            if (!this.guardSuspended && this.settings.getBoolean(ENABLED, false) && this.detector.update(z, z3, z2, SystemClock.elapsedRealtime())) {
                if (value == null || !showGuard(value)) {
                    this.detector.failed();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCovered() {
        Sensor sensor;
        return this.monitoring && !Float.isNaN(this.distance) && !Float.isNaN(this.lux) && (sensor = this.proximity) != null && this.distance < sensor.getMaximumRange() && this.lux < 5.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean needsLock() {
        KeyguardManager keyguardManager;
        PowerManager powerManager = (PowerManager) this.context.getSystemService(PowerManager.class);
        return (powerManager == null || !powerManager.isInteractive() || (keyguardManager = (KeyguardManager) this.context.getSystemService(KeyguardManager.class)) == null || keyguardManager.isKeyguardLocked()) ? false : true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.pocket.PocketGuardManager$onTaskResumed$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PocketGuardManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.pocket.PocketGuardManager$onTaskResumed$2", f = "PocketGuardManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C15672(Continuation<? super C15672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PocketGuardManager.this.new C15672(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (PocketGuardManager.this.guardSuspended) {
                    PocketGuardManager.this.guardSuspended = false;
                    PocketGuardManager.this.detector = new PocketDetector();
                    PocketGuardManager.this.evaluate();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object onTaskResumed(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new C15672(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.pocket.PocketGuardManager$lockWhileWaitingIfCovered$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PocketGuardManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.pocket.PocketGuardManager$lockWhileWaitingIfCovered$2", f = "PocketGuardManager.kt", i = {}, l = {159, 162}, m = "invokeSuspend", n = {}, s = {})
    static final class C15662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $idle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15662(Function0<Boolean> function0, Continuation<? super C15662> continuation) {
            super(2, continuation);
            this.$idle = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PocketGuardManager.this.new C15662(this.$idle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x002d  */
        /* JADX WARN: Code duplicated, block: B:21:0x005a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code duplicated, block: B:28:0x0073 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0071 -> B:11:0x001e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L1b
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5b
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
            L1e:
                com.wangzan101.mika.pocket.PocketGuardManager r7 = com.wangzan101.mika.pocket.PocketGuardManager.this
                android.content.SharedPreferences r7 = com.wangzan101.mika.pocket.PocketGuardManager.access$getSettings$p(r7)
                java.lang.String r1 = "lock_on_completion"
                r4 = 0
                boolean r7 = r7.getBoolean(r1, r4)
                if (r7 == 0) goto L66
                kotlin.jvm.functions.Function0<java.lang.Boolean> r7 = r6.$idle
                java.lang.Object r7 = r7.invoke()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L66
                com.wangzan101.mika.pocket.PocketGuardManager r7 = com.wangzan101.mika.pocket.PocketGuardManager.this
                boolean r7 = com.wangzan101.mika.pocket.PocketGuardManager.access$isCovered(r7)
                if (r7 == 0) goto L66
                com.wangzan101.mika.pocket.PocketGuardManager r7 = com.wangzan101.mika.pocket.PocketGuardManager.this
                boolean r7 = com.wangzan101.mika.pocket.PocketGuardManager.access$needsLock(r7)
                if (r7 == 0) goto L66
                com.wangzan101.mika.pocket.PocketGuardManager r7 = com.wangzan101.mika.pocket.PocketGuardManager.this
                kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r6.$idle
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                r6.label = r3
                java.lang.Object r7 = r7.lockAfterStopIfCovered(r1, r4)
                if (r7 != r0) goto L5b
                return r0
            L5b:
                com.wangzan101.mika.pocket.PocketGuardManager r7 = com.wangzan101.mika.pocket.PocketGuardManager.this
                boolean r7 = com.wangzan101.mika.pocket.PocketGuardManager.access$needsLock(r7)
                if (r7 != 0) goto L66
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L66:
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r2
                r4 = 100
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
                if (r7 != r0) goto L1e
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.pocket.PocketGuardManager.C15662.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object lockWhileWaitingIfCovered(Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new C15662(function0, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.pocket.PocketGuardManager$lockAfterStopIfCovered$2, reason: invalid class name */
    /* JADX INFO: compiled from: PocketGuardManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.pocket.PocketGuardManager$lockAfterStopIfCovered$2", f = "PocketGuardManager.kt", i = {0}, l = {174}, m = "invokeSuspend", n = {"gate"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $idle;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Boolean> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$idle = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PocketGuardManager.this.new AnonymousClass2(this.$idle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0091 A[Catch: all -> 0x0027, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0027, blocks: (B:6:0x0021, B:29:0x0091), top: B:77:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x00a5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:44:0x00d8 A[Catch: all -> 0x0116, TryCatch #1 {all -> 0x0116, blocks: (B:42:0x00d2, B:44:0x00d8, B:46:0x00e6, B:49:0x00ef, B:51:0x0101, B:50:0x00f6), top: B:75:0x00d2 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6 A[Catch: all -> 0x0116, TryCatch #1 {all -> 0x0116, blocks: (B:42:0x00d2, B:44:0x00d8, B:46:0x00e6, B:49:0x00ef, B:51:0x0101, B:50:0x00f6), top: B:75:0x00d2 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: all -> 0x0116, TryCatch #1 {all -> 0x0116, blocks: (B:42:0x00d2, B:44:0x00d8, B:46:0x00e6, B:49:0x00ef, B:51:0x0101, B:50:0x00f6), top: B:75:0x00d2 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x010b  */
        /* JADX WARN: Code duplicated, block: B:56:0x0111  */
        /* JADX WARN: Code duplicated, block: B:73:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Path cross not found for [B:73:0x00ba, B:39:0x00c6], limit reached: 81 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a3 -> B:7:0x0024). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 316
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.pocket.PocketGuardManager.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object lockAfterStopIfCovered(Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass2(function0, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final boolean showGuard(ScreenAccessibility service) {
        if (this.guard != null) {
            return true;
        }
        WindowManager windowManager = (WindowManager) service.getSystemService(WindowManager.class);
        GuardView guardView = new GuardView(service, new Function0() { // from class: com.wangzan101.mika.pocket.PocketGuardManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PocketGuardManager.showGuard$lambda$5(this.f$0);
            }
        });
        guardView.setSystemUiVisibility(5894);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2032, DeskLinesKt.DESK_RESULT_MAX_CHARS, -3);
        if (Build.VERSION.SDK_INT >= 30) {
            layoutParams.setFitInsetsTypes(0);
            layoutParams.layoutInDisplayCutoutMode = 3;
        } else {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        try {
            windowManager.addView(guardView, layoutParams);
            this.windowManager = windowManager;
            this.guard = guardView;
            this.owner = service;
            return true;
        } catch (RuntimeException e) {
            Log.w(TAG, "pocket guard could not attach", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showGuard$lambda$5(PocketGuardManager pocketGuardManager) {
        pocketGuardManager.detector.dismiss();
        pocketGuardManager.removeGuard();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeGuard() {
        Object objM9749constructorimpl;
        Unit unit;
        View view = this.guard;
        if (view != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PocketGuardManager pocketGuardManager = this;
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(view);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.guard = null;
        this.windowManager = null;
        this.owner = null;
    }

    /* JADX INFO: compiled from: PocketGuardManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/pocket/PocketGuardManager$Companion;", "", "<init>", "()V", "PREFS", "", "ENABLED", "LOCK_ON_COMPLETION", "TAG", "sensorsAvailable", "", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean sensorsAvailable(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SensorManager sensorManager = (SensorManager) context.getSystemService(SensorManager.class);
            return (sensorManager == null || sensorManager.getDefaultSensor(8) == null || sensorManager.getDefaultSensor(5) == null) ? false : true;
        }
    }
}
