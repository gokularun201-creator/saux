package com.wangzan101.mika.cap.phone.shell;

import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.Log;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.uistate.AppCopies;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ShellLaunchOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a$\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001a\u001e\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0001\u001a3\u0010\u000f\u001a\u00020\b*\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0003\u001a\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0016\u001a$\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019*\u00020\u0002H\u0001\u001a\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0005H\u0000\u001a\u001c\u0010\u001d\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u000eH\u0000\u001a2\u0010\u001f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050 \u0018\u00010\u0019*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¨\u0006#²\u0006\u0016\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020&0%X\u008a\u0084\u0002"}, d2 = {RootControl.KEY_START, "", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "displayId", "packageName", "", "userId", "startAsLauncher", "", "component", "Landroid/content/ComponentName;", "options", "Landroid/os/Bundle;", "launchIntent", "Landroid/content/Intent;", "onOtherOwnDisplay", "packages", "", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/util/Collection;ILjava/lang/Integer;)Z", "isCopy", "task", "", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;)Z", "restart", ShellService.KEY_COPY_USERS, "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopies$User;", "flagNames", "s", "startOwnPage", "intent", "activitiesFor", "Lkotlin/Pair;", "type", "packagesOf", "app_release", "dumped", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopies$Dumped;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellLaunchOpsKt {

    /* JADX INFO: compiled from: ShellLaunchOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ColdStart.values().length];
            try {
                iArr[ColdStart.IN_USE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ColdStart.WARM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ColdStart.RESTART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01af  */
    public static final int start(ShellService shellService, int i, String packageName, int i2) {
        String strFlattenToShortString;
        String[] strArr;
        int i3;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (shellService.getLaunchLock()) {
            if (!ShellDisplayOpsKt.ownDisplay(shellService, i)) {
                return 3;
            }
            try {
                int i4 = 1;
                if (ShellTaskOpsKt.inUseOnMainScreen(shellService, packageName, Integer.valueOf(i2))) {
                    return 1;
                }
                if (onOtherOwnDisplay(shellService, CollectionsKt.listOf(packageName), i, Integer.valueOf(i2))) {
                    return 7;
                }
                if (ShellTaskOpsKt.resumeKept(shellService, i, packageName, i2)) {
                    return 0;
                }
                Intent intentLaunchIntent = launchIntent(shellService, packageName, i2);
                int i5 = 2;
                if (intentLaunchIntent == null) {
                    return 2;
                }
                intentLaunchIntent.addFlags(268435456);
                Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(i).toBundle();
                ComponentName component = intentLaunchIntent.getComponent();
                if (i2 != shellService.getMyUser() && component != null) {
                    Intrinsics.checkNotNull(bundle);
                    if (startAsLauncher(shellService, component, i2, bundle)) {
                        return 0;
                    }
                }
                try {
                    Method[] methods = shellService.getTaskManager$app_release().getClass().getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                    Method[] methodArr = methods;
                    int length = methodArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            Method method = methodArr[i6];
                            Method method2 = method;
                            try {
                                if (Intrinsics.areEqual(method2.getName(), "startActivityAsUser") && method2.getParameterTypes().length == 12) {
                                    Object objInvoke = method.invoke(shellService.getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intentLaunchIntent, null, null, null, 0, 0, null, bundle, Integer.valueOf(i2 == shellService.getMyUser() ? -2 : i2));
                                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                                    int iIntValue = ((Integer) objInvoke).intValue();
                                    if (iIntValue < 0) {
                                        Log.w(ShellService.TAG, "startActivityAsUser(" + packageName + ", user " + i2 + ") -> " + iIntValue);
                                    }
                                    if (iIntValue >= 0) {
                                        i3 = 0;
                                    } else {
                                        i3 = 3;
                                    }
                                    return i3;
                                }
                                try {
                                    i6++;
                                    i5 = 2;
                                    bundle = bundle;
                                    i4 = 1;
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i4 = 2;
                            }
                        } else {
                            throw new NoSuchElementException("Array contains no element matching the predicate.");
                        }
                        Log.w(ShellService.TAG, "startActivityAsUser unavailable, falling back to am start", th);
                        ComponentName component2 = intentLaunchIntent.getComponent();
                        if (component2 != null && (strFlattenToShortString = component2.flattenToShortString()) != null) {
                            if (i2 == shellService.getMyUser()) {
                                strArr = new String[0];
                            } else {
                                String[] strArr2 = new String[i4];
                                strArr2[0] = "--user";
                                strArr2[1] = String.valueOf(i2);
                                strArr = strArr2;
                            }
                            SpreadBuilder spreadBuilder = new SpreadBuilder(7);
                            spreadBuilder.add("am");
                            spreadBuilder.add(RootControl.KEY_START);
                            spreadBuilder.addSpread(strArr);
                            spreadBuilder.add("--display");
                            spreadBuilder.add(String.valueOf(i));
                            spreadBuilder.add("-n");
                            spreadBuilder.add(strFlattenToShortString);
                            if (ShellExecOpsKt.exec(shellService, (String[]) spreadBuilder.toArray(new String[spreadBuilder.size()])) == 0) {
                                i3 = 0;
                            } else {
                                i3 = 3;
                            }
                            return i3;
                        }
                        return i4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i4 = i5;
                }
            } catch (Throwable th4) {
                Log.e(ShellService.TAG, "cannot inspect main-screen tasks", th4);
                return 3;
            }
        }
    }

    public static final boolean startAsLauncher(ShellService shellService, ComponentName component, int i, Bundle options) {
        int length;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(options, "options");
        try {
            Object launcherApps$app_release = shellService.getLauncherApps$app_release();
            if (launcherApps$app_release == null) {
                throw new IllegalStateException("no launcherapps service");
            }
            UserHandle userHandleForUid = UserHandle.getUserHandleForUid(100000 * i);
            Method[] methods = launcherApps$app_release.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                Method method2 = method;
                if (Intrinsics.areEqual(method2.getName(), "startActivityAsUser") && 6 <= (length = method2.getParameterTypes().length) && length < 8) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (ArraysKt.contains(parameterTypes, ComponentName.class)) {
                        Method method3 = method;
                        Object[] objArr = method3.getParameterTypes().length == 7 ? new Object[]{null, ShellContext.SHELL_PACKAGE, null, component, null, options, userHandleForUid} : new Object[]{null, ShellContext.SHELL_PACKAGE, component, null, options, userHandleForUid};
                        method3.invoke(launcherApps$app_release, Arrays.copyOf(objArr, objArr.length));
                        return true;
                    }
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "launcher-style start of " + component.flattenToShortString() + " in user " + i + " failed", th);
            return false;
        }
    }

    public static final Intent launchIntent(ShellService shellService, String packageName, int i) {
        ArrayList arrayList;
        String second;
        Object next;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (i == shellService.getMyUser()) {
            return shellService.getContext().getPackageManager().getLaunchIntentForPackage(packageName);
        }
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(packageName);
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        try {
            PackageManager packageManager = shellService.getContext().getPackageManager();
            Object objInvoke = packageManager.getClass().getMethod("queryIntentActivitiesAsUser", Intent.class, Integer.TYPE, Integer.TYPE).invoke(packageManager, intent, 0, Integer.valueOf(i));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : (List) objInvoke) {
                if (obj instanceof ResolveInfo) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<ResolveInfo> arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            for (ResolveInfo resolveInfo : arrayList3) {
                arrayList4.add(TuplesKt.to(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
            }
            arrayList = arrayList4;
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "queryIntentActivitiesAsUser failed, asking the package service", th);
            String[] strArr = (String[]) ActivityQuery.INSTANCE.args("android.intent.action.MAIN", (32 & 2) != 0 ? null : null, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : "android.intent.category.LAUNCHER", (32 & 16) == 0 ? packageName : null, (32 & 32) != 0 ? "current" : String.valueOf(i)).toArray(new String[0]);
            Pair<Integer, String> pairSh = ShellExecOpsKt.sh(shellService, (String[]) Arrays.copyOf(strArr, strArr.length));
            if (pairSh.getFirst().intValue() != 0) {
                pairSh = null;
            }
            arrayList = (pairSh == null || (second = pairSh.getSecond()) == null) ? null : ActivityQuery.INSTANCE.parse(second);
        }
        if (arrayList != null) {
            Iterator<T> it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Pair) next).getFirst(), packageName));
            Pair pair = (Pair) next;
            if (pair != null) {
                return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setComponent(new ComponentName((String) pair.component1(), (String) pair.component2()));
            }
        }
        return null;
    }

    public static /* synthetic */ boolean onOtherOwnDisplay$default(ShellService shellService, Collection collection, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        return onOtherOwnDisplay(shellService, collection, i, num);
    }

    public static final boolean onOtherOwnDisplay(ShellService shellService, Collection<String> packages, int i, Integer num) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Set set;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packages, "packages");
        synchronized (shellService.getDisplays$app_release()) {
            Set<Integer> setKeySet = shellService.getDisplays$app_release().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            set = CollectionsKt.toSet(setKeySet);
        }
        Set setMinus = SetsKt.minus((Set<? extends Integer>) set, Integer.valueOf(i));
        if (setMinus.isEmpty()) {
            return false;
        }
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId");
        List<Object> listAllTasks = ShellTaskOpsKt.allTasks(shellService);
        if ((listAllTasks instanceof Collection) && listAllTasks.isEmpty()) {
            return false;
        }
        for (Object obj : listAllTasks) {
            if (setMinus.contains(Integer.valueOf(field.getInt(obj)))) {
                Collection<String> collection = packages;
                if (collection.isEmpty()) {
                    continue;
                } else {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        if (isCopy(shellService, obj, (String) it.next(), num)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isCopy(ShellService shellService, Object task, String packageName, Integer num) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        ShellService.Companion companion = ShellService.INSTANCE;
        List<String> listPackagesOf = packagesOf(shellService, task);
        try {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(ShellService.INSTANCE.getTASK_INFO$app_release().getField("userId").getInt(task)));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return companion.sameCopy$app_release(listPackagesOf, (Integer) objM9749constructorimpl, packageName, num);
    }

    public static final int restart(ShellService shellService, int i, String packageName, int i2) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (shellService.getLaunchLock()) {
            if (!ShellDisplayOpsKt.ownDisplay(shellService, i)) {
                return 3;
            }
            try {
                if (onOtherOwnDisplay(shellService, CollectionsKt.listOf(packageName), i, Integer.valueOf(i2))) {
                    return 7;
                }
                ShellTaskOpsKt.dropKept(shellService, packageName, i2);
                Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId");
                List<Object> listAllTasks = ShellTaskOpsKt.allTasks(shellService);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listAllTasks) {
                    if (isCopy(shellService, obj, packageName, Integer.valueOf(i2))) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Integer.valueOf(field.getInt(it.next())));
                }
                ColdStart coldStartDecide = ColdStart.INSTANCE.decide(arrayList3, i, ShellTaskOpsKt.inUseOnMainScreen(shellService, packageName, Integer.valueOf(i2)));
                if (launchIntent(shellService, packageName, i2) == null) {
                    return 2;
                }
                int i3 = WhenMappings.$EnumSwitchMapping$0[coldStartDecide.ordinal()];
                int iStart = 1;
                if (i3 != 1) {
                    if (i3 == 2) {
                        int iStart2 = start(shellService, i, packageName, i2);
                        iStart = iStart2 == 0 ? 4 : iStart2;
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (ShellExecOpsKt.exec(shellService, "am", "force-stop", "--user", i2 == shellService.getMyUser() ? "current" : String.valueOf(i2), packageName) != 0) {
                            return 3;
                        }
                        iStart = start(shellService, i, packageName, i2);
                    }
                }
                return iStart;
            } catch (Throwable th) {
                Log.e(ShellService.TAG, "cannot inspect tasks", th);
                return 3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0278  */
    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b5  */
    public static final List<AppCopies.User> users(final ShellService shellService) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        Object objM9749constructorimpl4;
        Object objM9749constructorimpl5;
        List<String> flagNames;
        List<String> list;
        Object objM9749constructorimpl6;
        Object objM9749constructorimpl7;
        Object objM9749constructorimpl8;
        Object objM9749constructorimpl9;
        boolean z;
        Object objM9749constructorimpl10;
        Integer num;
        AppCopies.Dumped dumped;
        AppCopies.Dumped dumped2;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl((UserManager) shellService.getContext().getSystemService(UserManager.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        UserManager userManager = (UserManager) objM9749constructorimpl;
        if (userManager == null) {
            Object objInvoke = UserManager.class.getMethod("get", Context.class).invoke(null, shellService.getContext());
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.UserManager");
            userManager = (UserManager) objInvoke;
        }
        UserManager userManager2 = userManager;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(userManager2.getClass().getMethod("getAliveUsers", new Class[0]).invoke(userManager2, new Object[0]));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        if (objM9749constructorimpl2 == null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(userManager2.getClass().getMethod("getUsers", new Class[0]).invoke(userManager2, new Object[0]));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
        }
        List list2 = objM9749constructorimpl2 instanceof List ? (List) objM9749constructorimpl2 : null;
        if (list2 == null) {
            return null;
        }
        Class<?> cls = Class.forName("android.content.pm.UserInfo");
        try {
            Result.Companion companion7 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(cls.getMethod("flagsToString", Integer.TYPE));
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.INSTANCE;
            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
            objM9749constructorimpl3 = null;
        }
        Method method = (Method) objM9749constructorimpl3;
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.ShellLaunchOpsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShellLaunchOpsKt.users$lambda$20(shellService);
            }
        });
        List listFilterNotNull = CollectionsKt.filterNotNull(list2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object obj : listFilterNotNull) {
            int i = cls.getField("id").getInt(obj);
            int i2 = cls.getField("flags").getInt(obj);
            UserHandle userHandleForUid = UserHandle.getUserHandleForUid(100000 * i);
            try {
                Result.Companion companion9 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(userManager2.getClass().getMethod("getUserProperties", UserHandle.class).invoke(userManager2, userHandleForUid));
            } catch (Throwable th5) {
                Result.Companion companion10 = Result.INSTANCE;
                objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th5));
            }
            Object obj2 = Result.m9755isFailureimpl(objM9749constructorimpl4) ? null : objM9749constructorimpl4;
            if (method != null) {
                try {
                    Result.Companion companion11 = Result.INSTANCE;
                    Object objInvoke2 = method.invoke(null, Integer.valueOf(i2));
                    String str = objInvoke2 instanceof String ? (String) objInvoke2 : null;
                    objM9749constructorimpl5 = Result.m9749constructorimpl(str != null ? flagNames(shellService, str) : null);
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.INSTANCE;
                    objM9749constructorimpl5 = Result.m9749constructorimpl(ResultKt.createFailure(th6));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                    objM9749constructorimpl5 = null;
                }
                flagNames = (List) objM9749constructorimpl5;
                if (flagNames == null) {
                    dumped2 = users$lambda$21(lazy).get(Integer.valueOf(i));
                    if (dumped2 != null) {
                        flagNames = dumped2.getFlagNames();
                        list = flagNames;
                    } else {
                        list = null;
                    }
                } else {
                    list = flagNames;
                }
            } else {
                dumped2 = users$lambda$21(lazy).get(Integer.valueOf(i));
                if (dumped2 != null) {
                    flagNames = dumped2.getFlagNames();
                    list = flagNames;
                } else {
                    list = null;
                }
            }
            try {
                Result.Companion companion13 = Result.INSTANCE;
                objM9749constructorimpl6 = Result.m9749constructorimpl(Integer.valueOf(cls.getField("profileGroupId").getInt(obj)));
            } catch (Throwable th7) {
                Result.Companion companion14 = Result.INSTANCE;
                objM9749constructorimpl6 = Result.m9749constructorimpl(ResultKt.createFailure(th7));
            }
            Integer numValueOf = Integer.valueOf(AppCopies.NO_PROFILE_GROUP);
            if (Result.m9755isFailureimpl(objM9749constructorimpl6)) {
                objM9749constructorimpl6 = numValueOf;
            }
            int iIntValue = ((Number) objM9749constructorimpl6).intValue();
            try {
                Result.Companion companion15 = Result.INSTANCE;
                objM9749constructorimpl7 = Result.m9749constructorimpl(Boolean.valueOf(userManager2.isUserRunning(userHandleForUid)));
            } catch (Throwable th8) {
                Result.Companion companion16 = Result.INSTANCE;
                objM9749constructorimpl7 = Result.m9749constructorimpl(ResultKt.createFailure(th8));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl7)) {
                objM9749constructorimpl7 = false;
            }
            boolean zBooleanValue = ((Boolean) objM9749constructorimpl7).booleanValue();
            try {
                Result.Companion companion17 = Result.INSTANCE;
                Object obj3 = cls.getField("userType").get(obj);
                objM9749constructorimpl8 = Result.m9749constructorimpl(obj3 instanceof String ? (String) obj3 : null);
            } catch (Throwable th9) {
                Result.Companion companion18 = Result.INSTANCE;
                objM9749constructorimpl8 = Result.m9749constructorimpl(ResultKt.createFailure(th9));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl8)) {
                objM9749constructorimpl8 = null;
            }
            String str2 = (String) objM9749constructorimpl8;
            if (zBooleanValue) {
                try {
                    Result.Companion companion19 = Result.INSTANCE;
                    objM9749constructorimpl9 = Result.m9749constructorimpl(Boolean.valueOf(userManager2.isUserUnlocked(userHandleForUid)));
                } catch (Throwable th10) {
                    Result.Companion companion20 = Result.INSTANCE;
                    objM9749constructorimpl9 = Result.m9749constructorimpl(ResultKt.createFailure(th10));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl9)) {
                    objM9749constructorimpl9 = false;
                }
                if (((Boolean) objM9749constructorimpl9).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            try {
                Result.Companion companion21 = Result.INSTANCE;
                objM9749constructorimpl10 = Result.m9749constructorimpl(Boolean.valueOf(userManager2.isQuietModeEnabled(userHandleForUid)));
            } catch (Throwable th11) {
                Result.Companion companion22 = Result.INSTANCE;
                objM9749constructorimpl10 = Result.m9749constructorimpl(ResultKt.createFailure(th11));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl10)) {
                objM9749constructorimpl10 = false;
            }
            boolean zBooleanValue2 = ((Boolean) objM9749constructorimpl10).booleanValue();
            Object objUsers$lambda$35$prop = users$lambda$35$prop(obj2, shellService, "isMediaSharedWithParent");
            Boolean bool = objUsers$lambda$35$prop instanceof Boolean ? (Boolean) objUsers$lambda$35$prop : null;
            Object objUsers$lambda$35$prop2 = users$lambda$35$prop(obj2, shellService, "getProfileApiVisibility");
            Integer num2 = objUsers$lambda$35$prop2 instanceof Integer ? (Integer) objUsers$lambda$35$prop2 : null;
            Boolean boolValueOf = num2 != null ? Boolean.valueOf(num2.intValue() == 1) : null;
            Integer numValueOf2 = Integer.valueOf(iIntValue);
            int iIntValue2 = numValueOf2.intValue();
            if (iIntValue2 == i || iIntValue2 == -10000) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                num = numValueOf2;
            } else if (method != null || (dumped = users$lambda$21(lazy).get(Integer.valueOf(i))) == null) {
                num = null;
            } else {
                numValueOf2 = dumped.getParentId();
                num = numValueOf2;
            }
            arrayList.add(new AppCopies.User(i, i2, str2, iIntValue, zBooleanValue, z, zBooleanValue2, bool, boolValueOf, list, num));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map users$lambda$20(ShellService shellService) {
        String second;
        Pair<Integer, String> pairSh = ShellExecOpsKt.sh(shellService, "dumpsys", "user");
        Map<Integer, AppCopies.Dumped> dumpsys = null;
        if (pairSh.getFirst().intValue() != 0) {
            pairSh = null;
        }
        if (pairSh != null && (second = pairSh.getSecond()) != null) {
            dumpsys = AppCopies.INSTANCE.parseDumpsys(second);
        }
        return dumpsys == null ? MapsKt.emptyMap() : dumpsys;
    }

    private static final Map<Integer, AppCopies.Dumped> users$lambda$21(Lazy<? extends Map<Integer, AppCopies.Dumped>> lazy) {
        return lazy.getValue();
    }

    private static final Object users$lambda$35$prop(Object obj, ShellService shellService, String str) {
        Object objM9749constructorimpl;
        if (obj == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(obj.getClass().getMethod(str, new Class[0]).invoke(obj, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }

    public static final List<String> flagNames(ShellService shellService, String s) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(s, "s");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim(s, AbstractJsonLexerKt.BEGIN_OBJ, AbstractJsonLexerKt.END_OBJ, ' '), new char[]{'|', ' ', AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final int startOwnPage(ShellService shellService, int i, Intent intent) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ComponentName component = intent.getComponent();
        if (component == null) {
            return 6;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String[] packagesForUid = shellService.getContext().getPackageManager().getPackagesForUid(shellService.getAllowedUid());
            objM9749constructorimpl = Result.m9749constructorimpl(packagesForUid != null ? ArraysKt.toList(packagesForUid) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = (List) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (!Intrinsics.areEqual(component.getClassName(), SystemIntents.OWN_PAGE_CLASS) || (!listEmptyList.isEmpty() && !listEmptyList.contains(component.getPackageName()))) {
            return 6;
        }
        Intent intentAddFlags = new Intent().setComponent(component).addFlags(268468224);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        Bundle bundle = ActivityOptions.makeBasic().setLaunchDisplayId(i).toBundle();
        try {
            Method[] methods = shellService.getTaskManager$app_release().getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                Method method2 = method;
                if (Intrinsics.areEqual(method2.getName(), "startActivityAsUser") && method2.getParameterTypes().length == 12) {
                    Object objInvoke = method.invoke(shellService.getTaskManager$app_release(), null, ShellContext.SHELL_PACKAGE, null, intentAddFlags, null, null, null, 0, 0, null, bundle, -2);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) objInvoke).intValue();
                    if (iIntValue < 0) {
                        Log.w(ShellService.TAG, "startActivityAsUser(own page) -> " + iIntValue);
                    }
                    return iIntValue >= 0 ? 0 : 3;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th2) {
            Log.w(ShellService.TAG, "startActivityAsUser unavailable, falling back to am start", th2);
            if (ShellExecOpsKt.exec(shellService, "am", RootControl.KEY_START, "--display", String.valueOf(i), "--activity-clear-task", "-n", component.flattenToShortString()) != 0) {
                return 3;
            }
        }
    }

    public static final List<Pair<String, String>> activitiesFor(ShellService shellService, Intent intent, String str) {
        String second;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            List<ResolveInfo> listQueryIntentActivities = shellService.getContext().getPackageManager().queryIntentActivities(intent, 65536);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            List<ResolveInfo> list = listQueryIntentActivities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (ResolveInfo resolveInfo : list) {
                arrayList.add(TuplesKt.to(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name));
            }
            return arrayList;
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "queryIntentActivities failed, asking the package service", th);
            ActivityQuery activityQuery = ActivityQuery.INSTANCE;
            String action = intent.getAction();
            Intrinsics.checkNotNull(action);
            String dataString = intent.getDataString();
            Set<String> categories = intent.getCategories();
            List<Pair<String, String>> list2 = null;
            String[] strArr = (String[]) activityQuery.args(action, (32 & 2) != 0 ? null : str, (32 & 4) != 0 ? null : dataString, (32 & 8) != 0 ? null : categories != null ? (String) CollectionsKt.firstOrNull(categories) : null, (32 & 16) == 0 ? intent.getPackage() : null, (32 & 32) != 0 ? "current" : null).toArray(new String[0]);
            Pair<Integer, String> pairSh = ShellExecOpsKt.sh(shellService, (String[]) Arrays.copyOf(strArr, strArr.length));
            if (pairSh.getFirst().intValue() != 0) {
                pairSh = null;
            }
            if (pairSh != null && (second = pairSh.getSecond()) != null) {
                list2 = ActivityQuery.INSTANCE.parse(second);
            }
            if (list2 != null) {
                return list2;
            }
            Log.e(ShellService.TAG, "cannot resolve " + intent.getAction());
            return list2;
        }
    }

    public static final List<String> packagesOf(ShellService shellService, Object task) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"baseActivity", "topActivity"});
        ArrayList arrayList = new ArrayList();
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            Object obj = ShellService.INSTANCE.getTASK_INFO$app_release().getField((String) it.next()).get(task);
            ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
            String packageName = componentName != null ? componentName.getPackageName() : null;
            if (packageName != null) {
                arrayList.add(packageName);
            }
        }
        return arrayList;
    }
}
