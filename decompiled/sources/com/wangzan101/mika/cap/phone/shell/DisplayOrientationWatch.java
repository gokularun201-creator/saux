package com.wangzan101.mika.cap.phone.shell;

import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayOrientationWatch.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\b\u0005*\u0002\u001f$\b\u0001\u0018\u0000 '2\u00020\u0001:\u0001'B\u008a\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00128\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007\u0012#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010&\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%¨\u0006("}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch;", "", "taskManager", "active", "Lkotlin/Function0;", "", "onRequestedOrientation", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "taskId", "orientation", "", "onTaskRemoved", "Lkotlin/Function1;", "sync", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "thread", "Landroid/os/HandlerThread;", "handler", "Landroid/os/Handler;", AppsAfterTask.KEY_CLOSED, "scan", "Lcom/wangzan101/mika/cap/phone/shell/CoalescedScan;", "requestedOrientationTransactions", "", "taskRemovedTransaction", "Ljava/lang/Integer;", "signal", "com/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch$signal$1", "Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch$signal$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, MainScreenWatch.KEY_LISTENING, "poll", "com/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch$poll$1", "Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch$poll$1;", AppAfterTask.CLOSE, "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayOrientationWatch {

    @Deprecated
    public static final long POLL_MS = 500;

    @Deprecated
    public static final String TASK_LISTENER = "android.app.ITaskStackListener";
    private final Function0<Boolean> active;
    private volatile boolean closed;
    private final Handler handler;
    private final Object listener;
    private final boolean listening;
    private final Function2<Integer, Integer, Unit> onRequestedOrientation;
    private final Function1<Integer, Unit> onTaskRemoved;
    private final DisplayOrientationWatch$poll$1 poll;
    private final Set<Integer> requestedOrientationTransactions;
    private final CoalescedScan scan;
    private final DisplayOrientationWatch$signal$1 signal;
    private final Function0<Unit> sync;
    private final Object taskManager;
    private final Integer taskRemovedTransaction;
    private final HandlerThread thread;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v27, types: [com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$poll$1] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$signal$1] */
    public DisplayOrientationWatch(Object taskManager, Function0<Boolean> active, Function2<? super Integer, ? super Integer, Unit> onRequestedOrientation, Function1<? super Integer, Unit> onTaskRemoved, Function0<Unit> sync) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        Intrinsics.checkNotNullParameter(active, "active");
        Intrinsics.checkNotNullParameter(onRequestedOrientation, "onRequestedOrientation");
        Intrinsics.checkNotNullParameter(onTaskRemoved, "onTaskRemoved");
        Intrinsics.checkNotNullParameter(sync, "sync");
        this.taskManager = taskManager;
        this.active = active;
        this.onRequestedOrientation = onRequestedOrientation;
        this.onTaskRemoved = onTaskRemoved;
        this.sync = sync;
        HandlerThread handlerThread = new HandlerThread("mika-display-orientation");
        handlerThread.start();
        this.thread = handlerThread;
        this.handler = new Handler(handlerThread.getLooper());
        this.scan = new CoalescedScan(new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplayOrientationWatch.scan$lambda$3(this.f$0, (Runnable) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplayOrientationWatch.scan$lambda$4(this.f$0, (Runnable) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DisplayOrientationWatch.scan$lambda$6(this.f$0);
            }
        });
        Companion companion = Companion;
        boolean z = false;
        this.requestedOrientationTransactions = SetsKt.setOfNotNull((Object[]) new Integer[]{companion.transactionCode("onActivityRequestedOrientationChanged"), companion.transactionCode("onTaskRequestedOrientationChanged")});
        this.taskRemovedTransaction = companion.transactionCode("onTaskRemoved");
        this.signal = new Binder() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$signal$1
            {
                attachInterface(null, DisplayOrientationWatch.TASK_LISTENER);
            }

            @Override // android.os.Binder
            protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
                Object objM9749constructorimpl3;
                Object objM9749constructorimpl4;
                Intrinsics.checkNotNullParameter(data, "data");
                if (!this.this$0.requestedOrientationTransactions.contains(Integer.valueOf(code))) {
                    Integer num = this.this$0.taskRemovedTransaction;
                    if (num == null || code != num.intValue()) {
                        if (1 <= code && code < 16777216) {
                            this.this$0.scan.request();
                            return true;
                        }
                        return super.onTransact(code, data, reply, flags);
                    }
                    DisplayOrientationWatch displayOrientationWatch = this.this$0;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        DisplayOrientationWatch$signal$1 displayOrientationWatch$signal$1 = this;
                        data.enforceInterface(DisplayOrientationWatch.TASK_LISTENER);
                        displayOrientationWatch.onTaskRemoved.invoke(Integer.valueOf(data.readInt()));
                        objM9749constructorimpl3 = Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl3);
                    if (thM9752exceptionOrNullimpl != null) {
                        Log.w(ShellService.TAG, "task removal callback rejected", thM9752exceptionOrNullimpl);
                    }
                    this.this$0.scan.request();
                    return true;
                }
                DisplayOrientationWatch displayOrientationWatch2 = this.this$0;
                try {
                    Result.Companion companion4 = Result.INSTANCE;
                    DisplayOrientationWatch$signal$1 displayOrientationWatch$signal$2 = this;
                    data.enforceInterface(DisplayOrientationWatch.TASK_LISTENER);
                    displayOrientationWatch2.onRequestedOrientation.invoke(Integer.valueOf(data.readInt()), Integer.valueOf(data.readInt()));
                    objM9749constructorimpl4 = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl4);
                if (thM9752exceptionOrNullimpl2 != null) {
                    Log.w(ShellService.TAG, "display orientation callback rejected", thM9752exceptionOrNullimpl2);
                }
                this.this$0.scan.request();
                return true;
            }
        };
        try {
            Result.Companion companion2 = Result.INSTANCE;
            DisplayOrientationWatch displayOrientationWatch = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Class.forName("android.app.ITaskStackListener$Stub").getMethod("asInterface", IBinder.class).invoke(null, this.signal));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl;
        this.listener = obj;
        if (obj != null) {
            try {
                Result.Companion companion4 = Result.INSTANCE;
                DisplayOrientationWatch displayOrientationWatch2 = this;
                Method[] methods = this.taskManager.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Method[] methodArr = methods;
                int length = methodArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                    }
                    Method method = methodArr[i];
                    if (Intrinsics.areEqual(method.getName(), "registerTaskStackListener")) {
                        objM9749constructorimpl2 = Result.m9749constructorimpl(method.invoke(this.taskManager, this.listener));
                        break;
                    }
                    i++;
                }
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl2)) {
                z = true;
            }
        }
        this.listening = z;
        ?? r4 = new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$poll$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.closed || !((Boolean) this.this$0.active.invoke()).booleanValue()) {
                    return;
                }
                this.this$0.scan.request();
                this.this$0.handler.postDelayed(this, 500L);
            }
        };
        this.poll = r4;
        if (z) {
            this.scan.request();
        } else {
            this.handler.post((Runnable) r4);
        }
    }

    public /* synthetic */ DisplayOrientationWatch(Object obj, Function0 function0, Function2 function2, Function1 function1, Function0 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, function0, (i & 4) != 0 ? new Function2() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return DisplayOrientationWatch._init_$lambda$0(((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        } : function2, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.DisplayOrientationWatch$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return DisplayOrientationWatch._init_$lambda$1(((Integer) obj2).intValue());
            }
        } : function1, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(int i) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$3(DisplayOrientationWatch displayOrientationWatch, Runnable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        displayOrientationWatch.handler.postDelayed(it, 50L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$4(DisplayOrientationWatch displayOrientationWatch, Runnable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        displayOrientationWatch.handler.removeCallbacks(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit scan$lambda$6(DisplayOrientationWatch displayOrientationWatch) {
        Object objM9749constructorimpl;
        Function0<Unit> function0 = displayOrientationWatch.sync;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(function0.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(ShellService.TAG, "display orientation scan failed", thM9752exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }

    public final void close() {
        this.closed = true;
        this.scan.close();
        if (this.listening) {
            try {
                Result.Companion companion = Result.INSTANCE;
                DisplayOrientationWatch displayOrientationWatch = this;
                Method[] methods = this.taskManager.getClass().getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                for (Method method : methods) {
                    if (Intrinsics.areEqual(method.getName(), "unregisterTaskStackListener")) {
                        Result.m9749constructorimpl(method.invoke(this.taskManager, this.listener));
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
        }
        this.handler.removeCallbacksAndMessages(null);
        this.thread.quitSafely();
    }

    /* JADX INFO: compiled from: DisplayOrientationWatch.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DisplayOrientationWatch$Companion;", "", "<init>", "()V", "POLL_MS", "", "TASK_LISTENER", "", "transactionCode", "", "callback", "(Ljava/lang/String;)Ljava/lang/Integer;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Integer transactionCode(String callback) {
            Object objM9749constructorimpl;
            Intrinsics.checkNotNullParameter(callback, "callback");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Field declaredField = Class.forName("android.app.ITaskStackListener$Stub").getDeclaredField("TRANSACTION_" + callback);
                declaredField.setAccessible(true);
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(declaredField.getInt(null)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        }
    }
}
