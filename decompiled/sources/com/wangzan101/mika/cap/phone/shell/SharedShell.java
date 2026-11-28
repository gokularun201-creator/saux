package com.wangzan101.mika.cap.phone.shell;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedShell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/SharedShell;", "", "create", "Lkotlin/Function0;", "Lcom/wangzan101/mika/cap/phone/shell/ShellBinding;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "connection", ShellService.KEY_COPY_USERS, "", "main", "Landroid/os/Handler;", "acquire", "release", "", "reconnect", "onMain", "block", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedShell {
    public static final int $stable = 8;
    private ShellBinding connection;
    private final Function0<ShellBinding> create;
    private final Handler main;
    private int users;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedShell(Function0<? extends ShellBinding> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
        this.main = new Handler(Looper.getMainLooper());
    }

    public final synchronized ShellBinding acquire() {
        final ShellBinding shellBinding;
        shellBinding = this.connection;
        if (shellBinding == null) {
            ShellBinding shellBindingInvoke = this.create.invoke();
            this.connection = shellBindingInvoke;
            shellBinding = shellBindingInvoke;
        }
        int i = this.users;
        this.users = i + 1;
        if (i == 0) {
            onMain(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.SharedShell$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SharedShell.acquire$lambda$1(shellBinding);
                }
            });
        }
        return shellBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit acquire$lambda$1(ShellBinding shellBinding) {
        shellBinding.bind();
        return Unit.INSTANCE;
    }

    public final synchronized void release() {
        int i = this.users;
        if (i <= 0) {
            throw new IllegalStateException("release without acquire".toString());
        }
        int i2 = i - 1;
        this.users = i2;
        if (i2 == 0) {
            final ShellBinding shellBinding = this.connection;
            onMain(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.SharedShell$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SharedShell.release$lambda$4(this.f$0, shellBinding);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit release$lambda$4(SharedShell sharedShell, ShellBinding shellBinding) {
        synchronized (sharedShell) {
            if (sharedShell.users == 0 && shellBinding != null) {
                shellBinding.unbind();
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final synchronized void reconnect() {
        ShellBinding shellBinding = this.connection;
        if (shellBinding != null) {
            if (this.users <= 0) {
                shellBinding = null;
            }
            if (shellBinding != null) {
                shellBinding.reconnect();
            }
        }
    }

    private final void onMain(final Function0<Unit> block) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            this.main.post(new Runnable() { // from class: com.wangzan101.mika.cap.phone.shell.SharedShell$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }
}
