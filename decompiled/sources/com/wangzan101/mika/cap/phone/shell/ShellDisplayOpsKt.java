package com.wangzan101.mika.cap.phone.shell;

import android.hardware.display.VirtualDisplay;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShellDisplayOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0014\u0010\n\u001a\u00020\t*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0000\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\t*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0000\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0002H\u0000\u001a\f\u0010\u0011\u001a\u00020\u0010*\u00020\u0002H\u0001\u001a\u0014\u0010\u0012\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0001\u001a\u0014\u0010\u0013\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0001H\u0001¨\u0006\u0014"}, d2 = {"createVirtualDisplay", "", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "surface", "Landroid/view/Surface;", "width", "height", "dpi", "trusted", "", "pokeDisplay", "displayId", "displayGroup", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;I)Ljava/lang/Integer;", "ownDisplay", "ensureOrientationWatch", "", "syncDisplayOrientations", "setFullscreenWindowingMode", "setImePolicy", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellDisplayOpsKt {
    public static final int createVirtualDisplay(ShellService shellService, Surface surface, int i, int i2, int i3, boolean z) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(surface, "surface");
        int iDisplayFlags$app_release = ShellService.INSTANCE.displayFlags$app_release(Build.VERSION.SDK_INT, z);
        VirtualDisplay virtualDisplayCreateVirtualDisplay = shellService.getDisplayManager().createVirtualDisplay("mika-agent", i, i2, i3, surface, iDisplayFlags$app_release);
        int displayId = virtualDisplayCreateVirtualDisplay.getDisplay().getDisplayId();
        synchronized (shellService.getDisplays$app_release()) {
            shellService.getDisplays$app_release().put(Integer.valueOf(displayId), virtualDisplayCreateVirtualDisplay);
            Unit unit = Unit.INSTANCE;
        }
        setFullscreenWindowingMode(shellService, displayId);
        ensureOrientationWatch(shellService);
        setImePolicy(shellService, displayId);
        if (DisplayAwake.INSTANCE.needed(iDisplayFlags$app_release, 2048, displayGroup(shellService, displayId))) {
            shellService.getAwake$app_release().start(displayId);
        }
        return displayId;
    }

    public static final boolean pokeDisplay(ShellService shellService, int i) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Pair<Object, Method> userActivity$app_release = shellService.getUserActivity$app_release();
        if (userActivity$app_release == null) {
            return false;
        }
        Object objComponent1 = userActivity$app_release.component1();
        try {
            userActivity$app_release.component2().invoke(objComponent1, Integer.valueOf(i), Long.valueOf(SystemClock.uptimeMillis()), 2, 0);
            return true;
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "userActivity failed, display keep-awake off", th);
            return false;
        }
    }

    public static final Integer displayGroup(ShellService shellService, int i) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = Class.forName("android.hardware.display.DisplayManagerGlobal").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(objInvoke);
            Object objInvoke2 = objInvoke.getClass().getMethod("getDisplayInfo", Integer.TYPE).invoke(objInvoke, Integer.valueOf(i));
            Intrinsics.checkNotNull(objInvoke2);
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(objInvoke2.getClass().getField("displayGroupId").getInt(objInvoke2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public static final boolean ownDisplay(ShellService shellService, int i) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        synchronized (shellService.getDisplays$app_release()) {
            zContainsKey = shellService.getDisplays$app_release().containsKey(Integer.valueOf(i));
        }
        return zContainsKey;
    }

    public static final void ensureOrientationWatch(final ShellService shellService) {
        boolean z;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        if (Build.VERSION.SDK_INT >= 34) {
            synchronized (shellService.getDisplays$app_release()) {
                z = shellService.getOrientationWatch() != null;
            }
            if (z) {
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(new DisplayOrientationWatch(shellService.getTaskManager$app_release(), new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellDisplayOpsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ShellDisplayOpsKt.ensureOrientationWatch$lambda$8$lambda$5(shellService));
                    }
                }, new Function2() { // from class: com.wangzan101.mika.cap.phone.shell.ShellDisplayOpsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ShellDisplayOpsKt.ensureOrientationWatch$lambda$8$lambda$6(shellService, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                }, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellDisplayOpsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShellDisplayOpsKt.ensureOrientationWatch$lambda$8$lambda$7(shellService, ((Integer) obj).intValue());
                    }
                }, new ShellDisplayOpsKt$ensureOrientationWatch$watch$1$4(shellService)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(ShellService.TAG, "display orientation watcher unavailable", thM9752exceptionOrNullimpl);
            }
            DisplayOrientationWatch displayOrientationWatch = null;
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            DisplayOrientationWatch displayOrientationWatch2 = (DisplayOrientationWatch) objM9749constructorimpl;
            if (displayOrientationWatch2 == null) {
                return;
            }
            synchronized (shellService.getDisplays$app_release()) {
                if (shellService.getOrientationWatch() != null || shellService.getDisplays$app_release().isEmpty()) {
                    displayOrientationWatch = displayOrientationWatch2;
                } else {
                    shellService.setOrientationWatch$app_release(displayOrientationWatch2);
                }
            }
            if (displayOrientationWatch != null) {
                displayOrientationWatch.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureOrientationWatch$lambda$8$lambda$5(ShellService shellService) {
        boolean z;
        synchronized (shellService.getDisplays$app_release()) {
            z = !shellService.getDisplays$app_release().isEmpty();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureOrientationWatch$lambda$8$lambda$6(ShellService shellService, int i, int i2) {
        shellService.getRequestedOrientations$app_release().put(Integer.valueOf(i), Integer.valueOf(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureOrientationWatch$lambda$8$lambda$7(ShellService shellService, int i) {
        shellService.getRequestedOrientations$app_release().remove(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final void syncDisplayOrientations(ShellService shellService) throws IllegalAccessException, InvocationTargetException {
        Map map;
        Object objM9749constructorimpl;
        Object objFirstOrNull;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Object objM9749constructorimpl4;
        Object objM9749constructorimpl5;
        Object objM9749constructorimpl6;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        synchronized (shellService.getDisplays$app_release()) {
            map = MapsKt.toMap(shellService.getDisplays$app_release());
        }
        if (map.isEmpty()) {
            return;
        }
        List<Object> listAllTasks = ShellTaskOpsKt.allTasks(shellService);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : listAllTasks) {
            Integer numValueOf = Integer.valueOf(ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId").getInt(obj));
            Object obj2 = linkedHashMap.get(numValueOf);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            VirtualDisplay virtualDisplay = (VirtualDisplay) entry.getValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                List list = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
                if (list != null && (objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) list)) != null) {
                    int i = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(objFirstOrNull);
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("appCompatTaskInfo").get(objFirstOrNull));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = null;
                    }
                    if (objM9749constructorimpl2 != null) {
                        objFirstOrNull = objM9749constructorimpl2;
                    }
                    Class<?> cls = objFirstOrNull.getClass();
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(Boolean.valueOf(cls.getField("topActivityBoundsLetterboxed").getBoolean(objFirstOrNull)));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                        objM9749constructorimpl3 = true;
                    }
                    if (((Boolean) objM9749constructorimpl3).booleanValue()) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            objM9749constructorimpl4 = Result.m9749constructorimpl(Integer.valueOf(cls.getField("topActivityLetterboxWidth").getInt(objFirstOrNull)));
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.INSTANCE;
                            objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                            objM9749constructorimpl4 = 0;
                        }
                        int iIntValue2 = ((Number) objM9749constructorimpl4).intValue();
                        try {
                            Result.Companion companion8 = Result.INSTANCE;
                            objM9749constructorimpl5 = Result.m9749constructorimpl(Integer.valueOf(cls.getField("topActivityLetterboxHeight").getInt(objFirstOrNull)));
                        } catch (Throwable th4) {
                            Result.Companion companion9 = Result.INSTANCE;
                            objM9749constructorimpl5 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                            objM9749constructorimpl5 = 0;
                        }
                        int iIntValue3 = ((Number) objM9749constructorimpl5).intValue();
                        Display display = virtualDisplay.getDisplay();
                        Display.Mode mode = display.getMode();
                        DisplayOrientation displayOrientation = DisplayOrientation.INSTANCE;
                        int physicalWidth = mode.getPhysicalWidth();
                        int physicalHeight = mode.getPhysicalHeight();
                        int rotation = display.getRotation();
                        Integer num = shellService.getRequestedOrientations$app_release().get(Integer.valueOf(i));
                        Integer numRotation = displayOrientation.rotation(physicalWidth, physicalHeight, rotation, iIntValue2, iIntValue3, num != null ? num.intValue() : -1);
                        if (numRotation != null) {
                            int iIntValue4 = numRotation.intValue();
                            if (ownDisplay(shellService, iIntValue)) {
                                try {
                                    Result.Companion companion10 = Result.INSTANCE;
                                    Object objInvoke = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
                                    Intrinsics.checkNotNull(objInvoke);
                                    Method[] methods = objInvoke.getClass().getMethods();
                                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                                    Method[] methodArr = methods;
                                    int length = methodArr.length;
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 < length) {
                                            Method method = methodArr[i2];
                                            if (Intrinsics.areEqual(method.getName(), "freezeDisplayRotation")) {
                                                Method method2 = method;
                                                objM9749constructorimpl6 = Result.m9749constructorimpl(method2.getParameterTypes().length == 3 ? method2.invoke(objInvoke, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue4), "mika") : method2.invoke(objInvoke, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue4)));
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                                        }
                                    }
                                } catch (Throwable th5) {
                                    Result.Companion companion11 = Result.INSTANCE;
                                    objM9749constructorimpl6 = Result.m9749constructorimpl(ResultKt.createFailure(th5));
                                }
                                if (!Result.m9756isSuccessimpl(objM9749constructorimpl6)) {
                                    ShellExecOpsKt.exec(shellService, "wm", "user-rotation", "-d", String.valueOf(iIntValue), "lock", String.valueOf(iIntValue4));
                                }
                            }
                        }
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th6) {
                Result.Companion companion12 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(ShellService.TAG, "orientation sync failed on display " + iIntValue, thM9752exceptionOrNullimpl);
            }
        }
    }

    public static final void setFullscreenWindowingMode(ShellService shellService, int i) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(objInvoke);
            objM9749constructorimpl = Result.m9749constructorimpl(objInvoke.getClass().getMethod("setWindowingMode", Integer.TYPE, Integer.TYPE).invoke(objInvoke, Integer.valueOf(i), 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(ShellService.TAG, "setWindowingMode failed, falling back to wm", thM9752exceptionOrNullimpl);
            if (ShellExecOpsKt.exec(shellService, "wm", "set-display-windowing-mode", "-d", String.valueOf(i), "1") != 0) {
                Log.w(ShellService.TAG, "could not set fullscreen windowing mode on display " + i);
            }
        }
    }

    public static final void setImePolicy(ShellService shellService, int i) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = Class.forName("android.view.WindowManagerGlobal").getMethod("getWindowManagerService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(objInvoke);
            objM9749constructorimpl = Result.m9749constructorimpl(objInvoke.getClass().getMethod("setDisplayImePolicy", Integer.TYPE, Integer.TYPE).invoke(objInvoke, Integer.valueOf(i), 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(ShellService.TAG, "setDisplayImePolicy failed", thM9752exceptionOrNullimpl);
        }
    }
}
