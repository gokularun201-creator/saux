package com.wangzan101.mika.task;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: DeviceStateWatcher.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u001c\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B2\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020 J\u0006\u0010#\u001a\u00020 R)\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/task/DeviceStateWatcher;", "", "context", "Landroid/content/Context;", "topTaskId", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "displayId", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "appContext", "kotlin.jvm.PlatformType", "power", "Landroid/os/PowerManager;", "keyguard", "Landroid/app/KeyguardManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lock", "Lcom/wangzan101/mika/task/LockState;", "locked", "Lkotlinx/coroutines/flow/StateFlow;", "", "getLocked", "()Lkotlinx/coroutines/flow/StateFlow;", "receiver", "com/wangzan101/mika/task/DeviceStateWatcher$receiver$1", "Lcom/wangzan101/mika/task/DeviceStateWatcher$receiver$1;", "taskMovedAway", "Lkotlinx/coroutines/flow/Flow;", "", "taskId", "refresh", AppAfterTask.CLOSE, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceStateWatcher {
    public static final long POLL_MS = 500;
    private final Context appContext;
    private final KeyguardManager keyguard;
    private final LockState lock;
    private final StateFlow<Boolean> locked;
    private final PowerManager power;
    private final DeviceStateWatcher$receiver$1 receiver;
    private final CoroutineScope scope;
    private final Function1<Integer, Integer> topTaskId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.wangzan101.mika.task.DeviceStateWatcher$receiver$1] */
    public DeviceStateWatcher(Context context, Function1<? super Integer, Integer> topTaskId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(topTaskId, "topTaskId");
        this.topTaskId = topTaskId;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.power = (PowerManager) applicationContext.getSystemService(PowerManager.class);
        this.keyguard = (KeyguardManager) applicationContext.getSystemService(KeyguardManager.class);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.scope = CoroutineScope;
        LockState lockState = new LockState(new Function0() { // from class: com.wangzan101.mika.task.DeviceStateWatcher$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceStateWatcher.lock$lambda$0(this.f$0);
            }
        }, CoroutineScope);
        this.lock = lockState;
        this.locked = lockState.getLocked();
        ?? r5 = new BroadcastReceiver() { // from class: com.wangzan101.mika.task.DeviceStateWatcher$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.this$0.lock.refresh();
            }
        };
        this.receiver = r5;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (Build.VERSION.SDK_INT >= 33) {
            applicationContext.registerReceiver((BroadcastReceiver) r5, intentFilter, 4);
        } else {
            applicationContext.registerReceiver((BroadcastReceiver) r5, intentFilter);
        }
        lockState.refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LockState.Reading lock$lambda$0(DeviceStateWatcher deviceStateWatcher) {
        return new LockState.Reading(deviceStateWatcher.power.isInteractive(), deviceStateWatcher.keyguard.isKeyguardLocked(), deviceStateWatcher.keyguard.isDeviceLocked());
    }

    public final StateFlow<Boolean> getLocked() {
        return this.locked;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.DeviceStateWatcher$taskMovedAway$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceStateWatcher.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.DeviceStateWatcher$taskMovedAway$1", f = "DeviceStateWatcher.kt", i = {0, 0, 1, 1}, l = {74, 77}, m = "invokeSuspend", n = {"$this$flow", MainScreenWatch.KEY_NOW, "$this$flow", "away"}, s = {"L$0", "L$1", "L$0", "I$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $displayId;
        final /* synthetic */ int $taskId;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$displayId = i;
            this.$taskId = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DeviceStateWatcher.this.new AnonymousClass1(this.$displayId, this.$taskId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0085  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8 A[PHI: r6 r12
  0x00a8: PHI (r6v1 kotlinx.coroutines.flow.FlowCollector) = (r6v2 kotlinx.coroutines.flow.FlowCollector), (r6v3 kotlinx.coroutines.flow.FlowCollector) binds: [B:28:0x00a4, B:21:0x0088] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r12v4 ??) = (r12v13 ??), (r12v14 ??) binds: [B:28:0x00a4, B:21:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:31:0x00bc A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v12 */
        /* JADX WARN: Type inference failed for: r12v13 */
        /* JADX WARN: Type inference failed for: r12v14 */
        /* JADX WARN: Type inference failed for: r12v3 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v9 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ba -> B:7:0x0019). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 0
                r3 = 0
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L30
                if (r1 == r5) goto L23
                if (r1 != r4) goto L1b
                int r1 = r11.I$0
                java.lang.Object r6 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                kotlin.ResultKt.throwOnFailure(r12)
            L19:
                r12 = r1
                goto L39
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L23:
                java.lang.Object r1 = r11.L$1
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                java.lang.Object r6 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                kotlin.ResultKt.throwOnFailure(r12)
                goto La4
            L30:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                r6 = r12
                r12 = r3
            L39:
                com.wangzan101.mika.task.DeviceStateWatcher r1 = com.wangzan101.mika.task.DeviceStateWatcher.this
                int r7 = r11.$displayId
                int r8 = r11.$taskId
                kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L74
                com.wangzan101.mika.task.DeviceStateWatcher$Companion r9 = com.wangzan101.mika.task.DeviceStateWatcher.INSTANCE     // Catch: java.lang.Throwable -> L74
                kotlin.jvm.functions.Function1 r10 = com.wangzan101.mika.task.DeviceStateWatcher.access$getTopTaskId$p(r1)     // Catch: java.lang.Throwable -> L74
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)     // Catch: java.lang.Throwable -> L74
                java.lang.Object r7 = r10.invoke(r7)     // Catch: java.lang.Throwable -> L74
                java.lang.Number r7 = (java.lang.Number) r7     // Catch: java.lang.Throwable -> L74
                int r7 = r7.intValue()     // Catch: java.lang.Throwable -> L74
                kotlin.jvm.functions.Function1 r1 = com.wangzan101.mika.task.DeviceStateWatcher.access$getTopTaskId$p(r1)     // Catch: java.lang.Throwable -> L74
                java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)     // Catch: java.lang.Throwable -> L74
                java.lang.Object r1 = r1.invoke(r10)     // Catch: java.lang.Throwable -> L74
                java.lang.Number r1 = (java.lang.Number) r1     // Catch: java.lang.Throwable -> L74
                int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L74
                boolean r1 = r9.isMovedAway$app_release(r7, r1, r8)     // Catch: java.lang.Throwable -> L74
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)     // Catch: java.lang.Throwable -> L74
                java.lang.Object r1 = kotlin.Result.m9749constructorimpl(r1)     // Catch: java.lang.Throwable -> L74
                goto L7f
            L74:
                r1 = move-exception
                kotlin.Result$Companion r7 = kotlin.Result.INSTANCE
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
                java.lang.Object r1 = kotlin.Result.m9749constructorimpl(r1)
            L7f:
                boolean r7 = kotlin.Result.m9755isFailureimpl(r1)
                if (r7 == 0) goto L86
                r1 = r2
            L86:
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                if (r1 == 0) goto La8
                boolean r7 = r1.booleanValue()
                if (r7 == 0) goto La4
                if (r12 != 0) goto La4
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                r7 = r11
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r11.L$0 = r6
                r11.L$1 = r1
                r11.label = r5
                java.lang.Object r12 = r6.emit(r12, r7)
                if (r12 != r0) goto La4
                return r0
            La4:
                boolean r12 = r1.booleanValue()
            La8:
                r1 = r12
                r12 = r11
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r11.L$0 = r6
                r11.L$1 = r2
                r11.I$0 = r1
                r11.label = r4
                r7 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r7, r12)
                if (r12 != r0) goto L19
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.task.DeviceStateWatcher.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow<Unit> taskMovedAway(int displayId, int taskId) {
        return FlowKt.flow(new AnonymousClass1(displayId, taskId, null));
    }

    public final void refresh() {
        this.lock.refresh();
    }

    public final void close() {
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceStateWatcher deviceStateWatcher = this;
            this.appContext.unregisterReceiver(this.receiver);
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
    }

    /* JADX INFO: compiled from: DeviceStateWatcher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/DeviceStateWatcher$Companion;", "", "<init>", "()V", "POLL_MS", "", "isMovedAway", "", "agentTop", "", "mainTop", "taskId", "isMovedAway$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isMovedAway$app_release(int agentTop, int mainTop, int taskId) {
            return taskId >= 0 && agentTop != taskId && mainTop == taskId;
        }

        private Companion() {
        }
    }
}
