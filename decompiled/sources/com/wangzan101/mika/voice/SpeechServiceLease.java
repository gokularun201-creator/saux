package com.wangzan101.mika.voice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentTransaction;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechServiceLease.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0001\u0018\u0000 \u001d2\u00060\u0001j\u0002`\u0002:\u0003\u001c\u001d\u001eB+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\u000eJ\b\u0010\u0017\u001a\u00020\u0007H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0002J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechServiceLease;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", HelperHandoff.KEY_BINDER, "Lcom/wangzan101/mika/voice/SpeechServiceLease$Binder;", "onReady", "Lkotlin/Function0;", "", "onUnavailable", "<init>", "(Lcom/wangzan101/mika/voice/SpeechServiceLease$Binder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "lock", "", "started", "", "binding", HelperHandoff.KEY_ACCEPTED, AppsAfterTask.KEY_CLOSED, "unbound", "ready", "pendingReady", "pendingUnavailable", RootControl.KEY_START, "connected", "unavailable", AppAfterTask.CLOSE, "takeUnbind", "unbindQuietly", "Binder", "Companion", "ServiceBinder", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechServiceLease implements AutoCloseable {
    private boolean accepted;
    private final Binder binder;
    private boolean binding;
    private boolean closed;
    private final Object lock;
    private final Function0<Unit> onReady;
    private final Function0<Unit> onUnavailable;
    private boolean pendingReady;
    private boolean pendingUnavailable;
    private boolean ready;
    private boolean started;
    private boolean unbound;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SpeechServiceLease.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\b\u0010\b\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechServiceLease$Binder;", "", "bind", "", "onConnected", "Lkotlin/Function0;", "", "onUnavailable", "unbind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Binder {
        boolean bind(Function0<Unit> onConnected, Function0<Unit> onUnavailable);

        void unbind();
    }

    public SpeechServiceLease(Binder binder, Function0<Unit> onReady, Function0<Unit> onUnavailable) {
        Intrinsics.checkNotNullParameter(binder, "binder");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        Intrinsics.checkNotNullParameter(onUnavailable, "onUnavailable");
        this.binder = binder;
        this.onReady = onReady;
        this.onUnavailable = onUnavailable;
        this.lock = new Object();
    }

    public final boolean start() {
        boolean zBind;
        boolean z;
        boolean z2;
        synchronized (this.lock) {
            boolean z3 = false;
            if (this.closed) {
                return false;
            }
            if (this.started) {
                return this.binding || this.accepted;
            }
            this.started = true;
            this.binding = true;
            Unit unit = Unit.INSTANCE;
            try {
                zBind = this.binder.bind(new SpeechServiceLease$start$bound$1(this), new SpeechServiceLease$start$bound$2(this));
            } catch (Exception unused) {
                zBind = false;
            }
            synchronized (this.lock) {
                this.binding = false;
                this.accepted = zBind;
                if (!zBind) {
                    this.closed = true;
                }
                if (this.closed && takeUnbind()) {
                    z3 = true;
                }
            }
            if (z3) {
                unbindQuietly();
            }
            if (zBind) {
                synchronized (this.lock) {
                    z = this.pendingUnavailable;
                }
                if (z) {
                    unavailable();
                } else {
                    synchronized (this.lock) {
                        z2 = this.pendingReady;
                    }
                    if (z2) {
                        connected();
                    }
                }
            }
            return zBind;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connected() {
        synchronized (this.lock) {
            if (!this.closed && !this.pendingUnavailable && !this.ready) {
                if (this.binding) {
                    this.pendingReady = true;
                } else {
                    this.ready = true;
                    try {
                        this.onReady.invoke();
                    } catch (Exception e) {
                        close();
                        throw e;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unavailable() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            if (this.binding) {
                this.pendingUnavailable = true;
                return;
            }
            this.closed = true;
            boolean zTakeUnbind = takeUnbind();
            if (zTakeUnbind) {
                unbindQuietly();
            }
            this.onUnavailable.invoke();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            boolean zTakeUnbind = takeUnbind();
            if (zTakeUnbind) {
                unbindQuietly();
            }
        }
    }

    private final boolean takeUnbind() {
        if (!this.started || this.binding || this.unbound) {
            return false;
        }
        this.unbound = true;
        return true;
    }

    private final void unbindQuietly() {
        try {
            this.binder.unbind();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: compiled from: SpeechServiceLease.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechServiceLease$Companion;", "", "<init>", "()V", "forService", "Lcom/wangzan101/mika/voice/SpeechServiceLease;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_SERVICE, "Landroid/content/ComponentName;", "onReady", "Lkotlin/Function0;", "", "onUnavailable", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SpeechServiceLease forService(Context context, ComponentName service, Function0<Unit> onReady, Function0<Unit> onUnavailable) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(onReady, "onReady");
            Intrinsics.checkNotNullParameter(onUnavailable, "onUnavailable");
            if (Build.VERSION.SDK_INT < 30) {
                return null;
            }
            try {
                Context applicationContext = context.getApplicationContext();
                ServiceInfo serviceInfo = applicationContext.getPackageManager().getServiceInfo(service, 0);
                Intrinsics.checkNotNullExpressionValue(serviceInfo, "getServiceInfo(...)");
                if (!serviceInfo.exported) {
                    return null;
                }
                String str = serviceInfo.permission;
                String str2 = str;
                if (str2 != null && str2.length() != 0 && applicationContext.checkSelfPermission(str) != 0) {
                    return null;
                }
                Intrinsics.checkNotNull(applicationContext);
                return new SpeechServiceLease(new ServiceBinder(applicationContext, service), onReady, onUnavailable);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SpeechServiceLease.kt */
    @Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\r\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\b\u0010\u0013\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechServiceLease$ServiceBinder;", "Lcom/wangzan101/mika/voice/SpeechServiceLease$Binder;", "context", "Landroid/content/Context;", NotificationCompat.CATEGORY_SERVICE, "Landroid/content/ComponentName;", "<init>", "(Landroid/content/Context;Landroid/content/ComponentName;)V", "connected", "Lkotlin/Function0;", "", "unavailable", "connection", "com/wangzan101/mika/voice/SpeechServiceLease$ServiceBinder$connection$1", "Lcom/wangzan101/mika/voice/SpeechServiceLease$ServiceBinder$connection$1;", "bind", "", "onConnected", "onUnavailable", "unbind", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class ServiceBinder implements Binder {
        private Function0<Unit> connected;
        private final SpeechServiceLease$ServiceBinder$connection$1 connection;
        private final Context context;
        private final ComponentName service;
        private Function0<Unit> unavailable;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.wangzan101.mika.voice.SpeechServiceLease$ServiceBinder$connection$1] */
        public ServiceBinder(Context context, ComponentName service) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(service, "service");
            this.context = context;
            this.service = service;
            this.connection = new ServiceConnection() { // from class: com.wangzan101.mika.voice.SpeechServiceLease$ServiceBinder$connection$1
                @Override // android.content.ServiceConnection
                public void onServiceConnected(ComponentName name, IBinder service2) {
                    Function0 function0 = this.this$0.connected;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onServiceDisconnected(ComponentName name) {
                    Function0 function0 = this.this$0.unavailable;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onNullBinding(ComponentName name) {
                    Function0 function0 = this.this$0.unavailable;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }

                @Override // android.content.ServiceConnection
                public void onBindingDied(ComponentName name) {
                    Function0 function0 = this.this$0.unavailable;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            };
        }

        @Override // com.wangzan101.mika.voice.SpeechServiceLease.Binder
        public boolean bind(Function0<Unit> onConnected, Function0<Unit> onUnavailable) {
            Intrinsics.checkNotNullParameter(onConnected, "onConnected");
            Intrinsics.checkNotNullParameter(onUnavailable, "onUnavailable");
            this.connected = onConnected;
            this.unavailable = onUnavailable;
            return this.context.bindService(new Intent("android.speech.RecognitionService").setComponent(this.service), this.connection, FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
        }

        @Override // com.wangzan101.mika.voice.SpeechServiceLease.Binder
        public void unbind() {
            this.connected = null;
            this.unavailable = null;
            this.context.unbindService(this.connection);
        }
    }
}
