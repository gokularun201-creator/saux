package com.wangzan101.mika.cap.phone.shell;

import android.util.Log;
import android.view.InputEvent;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellInputOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\u001a6\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0080\bø\u0001\u0000\u001a>\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0080\bø\u0001\u0000\u001a&\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0001H\u0001\u001a$\u0010\u000f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0001\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0002H\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, d2 = {"injectPair", "", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "down", "Landroid/view/InputEvent;", "up", "displayId", "", "fallback", "Lkotlin/Function0;", "injectPairTo", "targetUid", "inject", NotificationCompat.CATEGORY_EVENT, "waitForFinish", "injectTo", "inputManager", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellInputOpsKt {
    public static final boolean injectPair(ShellService shellService, InputEvent down, InputEvent up, int i, Function0<Boolean> fallback) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(down, "down");
        Intrinsics.checkNotNullParameter(up, "up");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ShellService.Companion companion = ShellService.Companion;
        if (inject$default(shellService, down, i, false, 4, null)) {
            return inject$default(shellService, up, i, false, 4, null) || inject$default(shellService, up, i, false, 4, null);
        }
        return fallback.invoke().booleanValue();
    }

    public static final boolean injectPairTo(ShellService shellService, InputEvent down, InputEvent up, int i, int i2, Function0<Boolean> fallback) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(down, "down");
        Intrinsics.checkNotNullParameter(up, "up");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        ShellService.Companion companion = ShellService.Companion;
        if (injectTo(shellService, down, i, i2)) {
            return injectTo(shellService, up, i, i2) || injectTo(shellService, up, i, i2);
        }
        return fallback.invoke().booleanValue();
    }

    public static /* synthetic */ boolean inject$default(ShellService shellService, InputEvent inputEvent, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return inject(shellService, inputEvent, i, z);
    }

    public static final boolean inject(ShellService shellService, InputEvent event, int i, boolean z) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            event.getClass().getMethod("setDisplayId", Integer.TYPE).invoke(event, Integer.valueOf(i));
            Object objInputManager = inputManager(shellService);
            Object objInvoke = objInputManager.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE).invoke(objInputManager, event, Integer.valueOf(ShellService.Companion.injectMode$app_release(event instanceof KeyEvent, z)));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "injectInputEvent failed", th);
            return false;
        }
    }

    public static final boolean injectTo(ShellService shellService, InputEvent event, int i, int i2) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            event.getClass().getMethod("setDisplayId", Integer.TYPE).invoke(event, Integer.valueOf(i));
            Object objInputManager = inputManager(shellService);
            Object objInvoke = objInputManager.getClass().getMethod("injectInputEvent", InputEvent.class, Integer.TYPE, Integer.TYPE).invoke(objInputManager, event, 2, Integer.valueOf(i2));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            th = th;
            Throwable cause = th.getCause();
            if (cause != null) {
                th = cause;
            }
            Log.w(ShellService.TAG, "targeted injectInputEvent failed: " + th.getClass().getSimpleName());
            return false;
        }
    }

    public static final Object inputManager(ShellService shellService) throws IllegalAccessException, InvocationTargetException {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Class.forName("android.hardware.input.InputManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        if (objM9749constructorimpl != null) {
            return objM9749constructorimpl;
        }
        Object objInvoke = Class.forName("android.hardware.input.InputManager").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        Intrinsics.checkNotNull(objInvoke);
        return objInvoke;
    }
}
