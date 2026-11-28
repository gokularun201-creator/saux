package com.wangzan101.mika.task;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: KeepAwake.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u000eH\u0002J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/task/KeepAwake;", "", "lock", "Lcom/wangzan101/mika/task/WakeLockPort;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/task/WakeLockPort;Lkotlinx/coroutines/CoroutineScope;)V", "held", "", "pendingRelease", "Lkotlinx/coroutines/Job;", AppsAfterTask.KEY_CLOSED, "onState", "", "state", "Lcom/wangzan101/mika/core/agent/TaskState;", "hold", "releaseLater", "release", AppAfterTask.CLOSE, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeepAwake {
    public static final long GRACE_MS = 30000;
    private boolean closed;
    private boolean held;
    private final WakeLockPort lock;
    private Job pendingRelease;
    private final CoroutineScope scope;
    public static final int $stable = 8;

    public KeepAwake(WakeLockPort lock, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(lock, "lock");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.lock = lock;
        this.scope = scope;
    }

    public final synchronized void onState(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.closed) {
            return;
        }
        if (state instanceof TaskState.Running) {
            hold();
        } else if (state instanceof TaskState.Held) {
            if (((TaskState.Held) state).getReason().getQueued()) {
                hold();
            } else {
                releaseLater();
            }
        } else if (Intrinsics.areEqual(state, TaskState.Idle.INSTANCE) || (state instanceof TaskState.Succeeded) || (state instanceof TaskState.Failed) || Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
            release();
        } else {
            releaseLater();
        }
    }

    private final void hold() {
        Job job = this.pendingRelease;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pendingRelease = null;
        if (this.held) {
            return;
        }
        this.lock.acquire();
        this.held = true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.KeepAwake$releaseLater$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeepAwake.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.KeepAwake$releaseLater$1", f = "KeepAwake.kt", i = {}, l = {CapsuleController.PILL_DP}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return KeepAwake.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(30000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            KeepAwake keepAwake = KeepAwake.this;
            synchronized (keepAwake) {
                keepAwake.pendingRelease = null;
                keepAwake.release();
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    private final void releaseLater() {
        if (this.held && this.pendingRelease == null) {
            this.pendingRelease = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
        }
    }

    public final synchronized void release() {
        Job job = this.pendingRelease;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.pendingRelease = null;
        if (this.held) {
            this.lock.release();
            this.held = false;
        }
    }

    public final synchronized void close() {
        this.closed = true;
        release();
    }
}
