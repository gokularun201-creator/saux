package com.wangzan101.mika.cap.phone.shell;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ShellTaskOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001a\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u001a\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u0002H\u0000\u001a\u0016\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H\u0000\u001a9\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0002\u0010\u0014\u001a&\u0010\u0015\u001a\u00020\u0016*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000\u001a\u001c\u0010\u001a\u001a\u00020\u001b*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u001a0\u0010\u001c\u001a\u00020\u001d*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\n2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!\u0018\u00010 H\u0000\u001a7\u0010\"\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\n2\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!\u0018\u00010 H\u0000¢\u0006\u0002\u0010#\u001a \u0010$\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040!\u0018\u00010 *\u00020\u0002H\u0000\u001a\u0014\u0010%\u001a\u00020&*\u00020\u00022\u0006\u0010'\u001a\u00020\nH\u0000\u001a \u0010(\u001a\b\u0012\u0004\u0012\u00020)0\t*\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0000\u001a\u001c\u0010+\u001a\u0004\u0018\u00010\u0019*\u00020\u00022\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0000\u001a\u001a\u0010-\u001a\u00020\u001b*\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0000\u001a\u001c\u0010.\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0000\u001a\u0014\u0010/\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H\u0000\u001a \u00100\u001a\u00020\u0001*\u00020\u00022\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001b02H\u0001\u001a,\u00103\u001a\u00020\u001b*\u00020\u00022\u0006\u00104\u001a\u00020\n2\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\n2\u0006\u00107\u001a\u00020\u0001H\u0001\u001a\"\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a$\u00109\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u001c\u0010:\u001a\u00020\u001b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0012\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\t*\u00020\u0002H\u0000\u001a\u001b\u0010=\u001a\u0004\u0018\u00010\u0006*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0006H\u0000¢\u0006\u0002\u0010>¨\u0006?"}, d2 = {"inUseOnMainScreen", "", "Lcom/wangzan101/mika/cap/phone/shell/ShellService;", "packageName", "", "userId", "", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/String;Ljava/lang/Integer;)Z", "tasksOn", "", "", "displayId", "allTasks", "task", "taskId", "sortAndMove", "Lcom/wangzan101/mika/cap/phone/shell/ShellService$Sorting;", "keep", "", AppAfterTask.CLOSE, "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;I[Ljava/lang/String;[Ljava/lang/String;)Lcom/wangzan101/mika/cap/phone/shell/ShellService$Sorting;", "closeOut", "Landroid/os/Bundle;", "sorting", "settled", "Lcom/wangzan101/mika/cap/phone/shell/SettleBehind$Plan$Done;", "sendBackToClose", "", "afterTaskRow", "Lcom/wangzan101/mika/cap/phone/shell/AppsAfterTask$Task;", "t", "playing", "", "", "playingIn", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Boolean;", "playingUids", "keepBehind", "Lcom/wangzan101/mika/cap/phone/shell/ShellService$Behind;", "row", "seenOnMain", "Lcom/wangzan101/mika/cap/phone/shell/SettleBehind$Seen;", "ids", "settleBehind", "moved", "sendToBack", "moveRoot", "removeTask", "transact", "build", "Lkotlin/Function1;", "wctCall", "wct", "method", HelperHandoff.KEY_TOKEN, "flag", "keptOnMain", "resumeKept", "dropKept", "taskRows", "Lcom/wangzan101/mika/cap/phone/shell/MainScreenLog$Task;", "topTaskUid", "(Lcom/wangzan101/mika/cap/phone/shell/ShellService;I)Ljava/lang/Integer;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShellTaskOpsKt {

    /* JADX INFO: compiled from: ShellTaskOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ShellService.Behind.values().length];
            try {
                iArr[ShellService.Behind.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ShellService.Behind.HIDDEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ShellService.Behind.UNSUPPORTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ boolean inUseOnMainScreen$default(ShellService shellService, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        return inUseOnMainScreen(shellService, str, num);
    }

    public static final boolean inUseOnMainScreen(ShellService shellService, String packageName, Integer num) throws IllegalAccessException {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Field field = (Field) objM9749constructorimpl;
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(tasksOn(shellService, 0));
        if ((iterableWithIndex instanceof Collection) && ((Collection) iterableWithIndex).isEmpty()) {
            return false;
        }
        for (IndexedValue indexedValue : iterableWithIndex) {
            int index = indexedValue.getIndex();
            Object objComponent2 = indexedValue.component2();
            if (ShellLaunchOpsKt.isCopy(shellService, objComponent2, packageName, num)) {
                if (field != null ? field.getBoolean(objComponent2) : index == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final List<Object> tasksOn(ShellService shellService, int i) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Object next;
        Method method;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Method[] methods = shellService.getTaskManager$app_release().getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        ArrayList arrayList = new ArrayList();
        for (Method method2 : methods) {
            if (Intrinsics.areEqual(method2.getName(), "getTasks")) {
                arrayList.add(method2);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Method) next).getParameterTypes().length != 4);
        Method method3 = (Method) next;
        if (method3 != null) {
            objInvoke = method3.invoke(shellService.getTaskManager$app_release(), 100, false, false, Integer.valueOf(i));
        } else {
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                method = (Method) it2.next();
            } while (method.getParameterTypes().length != 3);
            objInvoke = method.invoke(shellService.getTaskManager$app_release(), 100, false, false);
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId");
        List listFilterNotNull = CollectionsKt.filterNotNull((List) objInvoke);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (field.getInt(obj) == i) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public static final List<Object> allTasks(ShellService shellService) throws IllegalAccessException, InvocationTargetException {
        Object next;
        Object objInvoke;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Method[] methods = shellService.getTaskManager$app_release().getClass().getMethods();
        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        ArrayList arrayList = new ArrayList();
        for (Method method : methods) {
            if (Intrinsics.areEqual(method.getName(), "getTasks")) {
                arrayList.add(method);
            }
        }
        ArrayList<Method> arrayList2 = arrayList;
        Iterator it = arrayList2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Method) next).getParameterTypes().length != 4);
        Method method2 = (Method) next;
        if (method2 != null) {
            objInvoke = method2.invoke(shellService.getTaskManager$app_release(), 100, false, false, -1);
        } else {
            for (Method method3 : arrayList2) {
                if (method3.getParameterTypes().length == 3) {
                    objInvoke = method3.invoke(shellService.getTaskManager$app_release(), 100, false, false);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<*>");
        return CollectionsKt.filterNotNull((List) objInvoke);
    }

    public static final Object task(ShellService shellService, int i) throws NoSuchFieldException {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
        for (Object obj : allTasks(shellService)) {
            if (field.getInt(obj) == i) {
                return obj;
            }
        }
        return null;
    }

    public static final ShellService.Sorting sortAndMove(ShellService shellService, int i, String[] strArr, String[] strArr2) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        try {
            Map<Integer, Set<String>> mapPlayingUids = playingUids(shellService);
            if (mapPlayingUids == null) {
                linkedHashSet.add(AppsAfterTask.NOTE_PLAYBACK_UNKNOWN);
            }
            List<Object> listTasksOn = tasksOn(shellService, i);
            Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
            List<Object> list = listTasksOn;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(Integer.valueOf(field.getInt(obj)), obj);
            }
            AppsAfterTask appsAfterTask = AppsAfterTask.INSTANCE;
            List<Object> list2 = listTasksOn;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList3.add(afterTaskRow(shellService, it.next(), mapPlayingUids));
            }
            boolean z = true;
            for (AppsAfterTask.Fate fate : appsAfterTask.decide(arrayList3, AppsAfterTask.INSTANCE.normalize(strArr, shellService.getMyUser()), AppsAfterTask.INSTANCE.normalize(strArr2, shellService.getMyUser()))) {
                if (!fate.getKeep()) {
                    arrayList.add(AppsAfterTask.INSTANCE.closedEntry(fate));
                } else if (z) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[keepBehind(shellService, MapsKt.getValue(linkedHashMap, Integer.valueOf(fate.getTask().getId()))).ordinal()];
                    if (i2 == 1) {
                        arrayList2.add(fate);
                    } else if (i2 == 2) {
                        arrayList2.add(fate);
                        hashSet.add(Integer.valueOf(fate.getTask().getId()));
                    } else {
                        if (i2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        linkedHashSet.add(AppsAfterTask.NOTE_MOVE_UNSUPPORTED);
                        arrayList.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(fate, null, false, AppsAfterTask.Why.MoveUnsupported, 1, null)));
                        z = false;
                    }
                } else {
                    arrayList.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(fate, null, false, AppsAfterTask.Why.MoveUnsupported, 1, null)));
                }
            }
            Map<Integer, Set<String>> mapPlayingUids2 = arrayList2.isEmpty() ? null : playingUids(shellService);
            ArrayList<AppsAfterTask.Fate> arrayList4 = arrayList2;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            for (AppsAfterTask.Fate fate2 : arrayList4) {
                AppsAfterTask appsAfterTask2 = AppsAfterTask.INSTANCE;
                Object objTask = task(shellService, fate2.getTask().getId());
                arrayList5.add(appsAfterTask2.recheck(fate2, objTask != null ? playingIn(shellService, objTask, mapPlayingUids2) : null));
            }
            ArrayList<AppsAfterTask.Fate> arrayList6 = new ArrayList();
            for (Object obj2 : arrayList5) {
                if (!((AppsAfterTask.Fate) obj2).getKeep()) {
                    arrayList6.add(obj2);
                }
            }
            for (final AppsAfterTask.Fate fate3 : arrayList6) {
                sendBackToClose(shellService, fate3.getTask().getId(), i);
                CollectionsKt.removeAll((List) arrayList2, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return Boolean.valueOf(ShellTaskOpsKt.sortAndMove$lambda$15(fate3, (AppsAfterTask.Fate) obj3));
                    }
                });
                arrayList.add(AppsAfterTask.INSTANCE.closedEntry(fate3));
            }
        } catch (Throwable th) {
            Log.e(ShellService.TAG, "finishDisplay: cannot inspect tasks, closing the rest with the display", th);
            linkedHashSet.add("error " + th.getClass().getSimpleName());
        }
        return new ShellService.Sorting(arrayList2, arrayList, linkedHashSet, hashSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sortAndMove$lambda$15(AppsAfterTask.Fate fate, AppsAfterTask.Fate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTask().getId() == fate.getTask().getId();
    }

    public static final Bundle closeOut(ShellService shellService, int i, ShellService.Sorting sorting, SettleBehind.Plan.Done done) {
        int i2;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(sorting, "sorting");
        Triple triple = new Triple(sorting.getMoved(), sorting.getClosed(), sorting.getNotes());
        List<AppsAfterTask.Fate> list = (List) triple.component1();
        List list2 = (List) triple.component2();
        Set set = (Set) triple.component3();
        if (done == null) {
            set.add(AppsAfterTask.NOTE_SETTLE_UNKNOWN);
        } else {
            try {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(Integer.valueOf(((AppsAfterTask.Fate) it.next()).getTask().getId()));
                }
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                final SettleBehind.Plan.Done doneCloseOut = SettleBehind.INSTANCE.closeOut(linkedHashSet2, done.getFallback(), seenOnMain(shellService, linkedHashSet2));
                ArrayList<AppsAfterTask.Fate> arrayList = new ArrayList();
                for (Object obj : list) {
                    if (doneCloseOut.getFallback().contains(Integer.valueOf(((AppsAfterTask.Fate) obj).getTask().getId()))) {
                        arrayList.add(obj);
                    }
                }
                for (AppsAfterTask.Fate fate : arrayList) {
                    Log.w(ShellService.TAG, "task " + fate.getTask().getId() + " is still in front on the main screen, closing it with display " + i);
                    sendBackToClose(shellService, fate.getTask().getId(), i);
                    list2.add(AppsAfterTask.INSTANCE.closedEntry(AppsAfterTask.Fate.copy$default(fate, null, false, AppsAfterTask.Why.StillInFront, 1, null)));
                }
                if (!doneCloseOut.getFallback().isEmpty()) {
                    set.add(AppsAfterTask.NOTE_STILL_IN_FRONT);
                }
                if (!doneCloseOut.getGone().isEmpty()) {
                    Log.i(ShellService.TAG, "tasks " + doneCloseOut.getGone() + " left the main screen while settling; not keeping them");
                }
                Boolean.valueOf(CollectionsKt.removeAll(list, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(ShellTaskOpsKt.closeOut$lambda$18(doneCloseOut, (AppsAfterTask.Fate) obj2));
                    }
                }));
            } catch (Throwable th) {
                Log.e(ShellService.TAG, "finishDisplay: cannot recheck the main screen", th);
                set.add("error " + th.getClass().getSimpleName());
                Unit unit = Unit.INSTANCE;
            }
        }
        List list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it2 = list3.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (sorting.getHidden().contains(Integer.valueOf(((AppsAfterTask.Fate) it2.next()).getTask().getId())) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        if (i2 > 0) {
            set.add(i2 + " left hidden on main");
        }
        synchronized (shellService.getKept$app_release()) {
            for (AppsAfterTask.Fate fate2 : list) {
                shellService.getKept$app_release().put(Integer.valueOf(fate2.getTask().getId()), fate2.getKey());
            }
            Unit unit2 = Unit.INSTANCE;
        }
        shellService.releaseDisplay(i);
        Bundle bundle = new Bundle();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((AppsAfterTask.Fate) it3.next()).getKey());
        }
        bundle.putStringArray(AppsAfterTask.KEY_KEPT, (String[]) arrayList2.toArray(new String[0]));
        bundle.putStringArray(AppsAfterTask.KEY_CLOSED, (String[]) list2.toArray(new String[0]));
        String strJoinToString$default = CollectionsKt.joinToString$default(set, "; ", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = null;
        }
        bundle.putString(AppsAfterTask.KEY_NOTE, strJoinToString$default);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean closeOut$lambda$18(SettleBehind.Plan.Done done, AppsAfterTask.Fate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !done.getKept().contains(Integer.valueOf(it.getTask().getId()));
    }

    public static final void sendBackToClose(ShellService shellService, int i, int i2) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        if (moveRoot(shellService, i, i2)) {
            return;
        }
        removeTask(shellService, i);
    }

    public static final AppsAfterTask.Task afterTaskRow(ShellService shellService, Object t, Map<Integer, ? extends Set<String>> map) throws IllegalAccessException {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(t, "t");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(ShellService.INSTANCE.getTASK_INFO$app_release().getField("userId").getInt(t)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(shellService.getMyUser());
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = numValueOf;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        List listDistinct = CollectionsKt.distinct(ShellLaunchOpsKt.packagesOf(shellService, t));
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(Integer.valueOf(ShellService.INSTANCE.getTASK_INFO$app_release().getField("topActivityType").getInt(t)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        Integer num = (Integer) objM9749constructorimpl2;
        int i = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(t);
        List list = listDistinct;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AppsAfterTask.INSTANCE.keyOf((String) it.next(), iIntValue, shellService.getMyUser()));
        }
        ArrayList arrayList2 = arrayList;
        boolean z3 = num == null || num.intValue() == 0 || num.intValue() == 1;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (shellService.getOwnPackages$app_release().contains((String) it2.next())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        Boolean boolPlayingIn = playingIn(shellService, t, map);
        synchronized (shellService.getMuted()) {
            List list2 = listDistinct;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                z2 = false;
            } else {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    if (shellService.getMuted().contains(AppsAfterTask.INSTANCE.keyOf((String) it3.next(), iIntValue, shellService.getMyUser()))) {
                        z2 = true;
                    }
                }
                z2 = false;
            }
        }
        return new AppsAfterTask.Task(i, arrayList2, z3, z, boolPlayingIn, z2);
    }

    public static final Boolean playingIn(ShellService shellService, Object task, Map<Integer, ? extends Set<String>> map) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(task, "task");
        if (map == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(ShellService.INSTANCE.getTASK_INFO$app_release().getField("userId").getInt(task)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Integer num = (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        List<String> listPackagesOf = ShellLaunchOpsKt.packagesOf(shellService, task);
        boolean z = false;
        if (!map.isEmpty()) {
            loop0: for (Map.Entry<Integer, ? extends Set<String>> entry : map.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                Set<String> value = entry.getValue();
                if (num == null || iIntValue / 100000 == num.intValue()) {
                    List<String> list = listPackagesOf;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (value.contains((String) it.next())) {
                                z = true;
                                break loop0;
                            }
                        }
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:41:0x012e  */
    /* JADX WARN: Code duplicated, block: B:44:0x014a  */
    /* JADX WARN: Code duplicated, block: B:49:0x015c  */
    /* JADX WARN: Code duplicated, block: B:51:0x015f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x019d A[Catch: all -> 0x01a8, TryCatch #0 {all -> 0x01a8, blocks: (B:56:0x018d, B:58:0x019d, B:60:0x01a3), top: B:73:0x018d }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2 A[SYNTHETIC] */
    public static final Map<Integer, Set<String>> playingUids(ShellService shellService) {
        Object objM9749constructorimpl;
        Throwable thM9752exceptionOrNullimpl;
        Set<Integer> setPlayingUids;
        LinkedHashMap linkedHashMap;
        Object objM9749constructorimpl2;
        Set setEmptySet;
        String[] packagesForUid;
        Set set;
        Pair<Integer, String> pairSh;
        String second;
        Set set2;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<AudioPlaybackConfiguration> activePlaybackConfigurations = ((AudioManager) shellService.getContext().getSystemService(AudioManager.class)).getActivePlaybackConfigurations();
            Intrinsics.checkNotNullExpressionValue(activePlaybackConfigurations, "getActivePlaybackConfigurations(...)");
            Method method = AudioPlaybackConfiguration.class.getMethod("getClientUid", new Class[0]);
            Method method2 = AudioPlaybackConfiguration.class.getMethod("getPlayerState", new Class[0]);
            List<AudioPlaybackConfiguration> list = activePlaybackConfigurations;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (AudioPlaybackConfiguration audioPlaybackConfiguration : list) {
                Object objInvoke = method.invoke(audioPlaybackConfiguration, new Object[0]);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                Object objInvoke2 = method2.invoke(audioPlaybackConfiguration, new Object[0]);
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Int");
                arrayList.add(TuplesKt.to((Integer) objInvoke, (Integer) objInvoke2));
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = arrayList2;
            if (!(arrayList3 instanceof Collection) || !arrayList3.isEmpty()) {
                Iterator it = arrayList3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Number) ((Pair) it.next()).getFirst()).intValue() < 0) {
                            set2 = null;
                        }
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl(set2);
                    thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                    if (thM9752exceptionOrNullimpl != null) {
                        Log.w(ShellService.TAG, "playback configurations unavailable", thM9752exceptionOrNullimpl);
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    setPlayingUids = (Set) objM9749constructorimpl;
                    if (setPlayingUids == null) {
                        pairSh = ShellExecOpsKt.sh(shellService, "dumpsys", AudioCapabilityKt.AUDIO);
                        if (pairSh.getFirst().intValue() != 0) {
                            pairSh = null;
                        }
                        if (pairSh != null || (second = pairSh.getSecond()) == null) {
                            setPlayingUids = null;
                        } else {
                            setPlayingUids = AppsAfterTask.INSTANCE.playingUids(second);
                        }
                        if (setPlayingUids == null) {
                            return null;
                        }
                    }
                    Set<Integer> set3 = setPlayingUids;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set3, 10)), 16));
                    for (Object obj : set3) {
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        int iIntValue = ((Number) obj).intValue();
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            packagesForUid = shellService.getContext().getPackageManager().getPackagesForUid(iIntValue);
                            if (packagesForUid != null) {
                                set = ArraysKt.toSet(packagesForUid);
                            } else {
                                set = null;
                            }
                            objM9749constructorimpl2 = Result.m9749constructorimpl(set);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                            objM9749constructorimpl2 = null;
                        }
                        setEmptySet = (Set) objM9749constructorimpl2;
                        if (setEmptySet == null) {
                            setEmptySet = SetsKt.emptySet();
                        }
                        linkedHashMap2.put(obj, setEmptySet);
                    }
                    return linkedHashMap;
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((Number) ((Pair) obj2).getSecond()).intValue() == 2) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it2 = arrayList5.iterator();
            while (it2.hasNext()) {
                arrayList6.add(Integer.valueOf(((Number) ((Pair) it2.next()).getFirst()).intValue()));
            }
            set2 = CollectionsKt.toSet(arrayList6);
            objM9749constructorimpl = Result.m9749constructorimpl(set2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w(ShellService.TAG, "playback configurations unavailable", thM9752exceptionOrNullimpl);
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        setPlayingUids = (Set) objM9749constructorimpl;
        if (setPlayingUids == null) {
            pairSh = ShellExecOpsKt.sh(shellService, "dumpsys", AudioCapabilityKt.AUDIO);
            if (pairSh.getFirst().intValue() != 0) {
                pairSh = null;
            }
            if (pairSh != null) {
                setPlayingUids = null;
            } else {
                setPlayingUids = null;
            }
            if (setPlayingUids == null) {
                return null;
            }
        }
        Set<Integer> set4 = setPlayingUids;
        linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set4, 10)), 16));
        while (r0.hasNext()) {
            LinkedHashMap linkedHashMap3 = linkedHashMap;
            int iIntValue2 = ((Number) obj).intValue();
            Result.Companion companion5 = Result.INSTANCE;
            packagesForUid = shellService.getContext().getPackageManager().getPackagesForUid(iIntValue2);
            if (packagesForUid != null) {
                set = ArraysKt.toSet(packagesForUid);
            } else {
                set = null;
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl(set);
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = null;
            }
            setEmptySet = (Set) objM9749constructorimpl2;
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            linkedHashMap3.put(obj, setEmptySet);
        }
        return linkedHashMap;
    }

    public static final ShellService.Behind keepBehind(final ShellService shellService, Object row) throws IllegalAccessException {
        final Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(row, "row");
        int i = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(row);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField(HelperHandoff.KEY_TOKEN).get(row));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        if (objM9749constructorimpl != null && transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShellTaskOpsKt.keepBehind$lambda$44(shellService, objM9749constructorimpl, obj);
            }
        })) {
            if (!moveRoot(shellService, i, 0)) {
                transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShellTaskOpsKt.keepBehind$lambda$45(shellService, objM9749constructorimpl, obj);
                    }
                });
                return ShellService.Behind.UNSUPPORTED;
            }
            if (transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellTaskOpsKt.keepBehind$lambda$46(shellService, objM9749constructorimpl, obj);
                }
            })) {
                return ShellService.Behind.OK;
            }
            if (transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ShellTaskOpsKt.keepBehind$lambda$47(shellService, objM9749constructorimpl, obj);
                }
            })) {
                return ShellService.Behind.OK;
            }
            Log.w(ShellService.TAG, "task " + i + " is still hidden on the main screen; resumeKept will unhide it");
            return ShellService.Behind.HIDDEN;
        }
        return ShellService.Behind.UNSUPPORTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$44(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "setHidden", obj, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$45(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "setHidden", obj, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$46(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "reorder", obj, false);
        wctCall(shellService, wct, "setHidden", obj, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit keepBehind$lambda$47(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "setHidden", obj, false);
        return Unit.INSTANCE;
    }

    public static final List<SettleBehind.Seen> seenOnMain(ShellService shellService, Set<Integer> ids) throws IllegalAccessException, NoSuchFieldException {
        Object objM9749constructorimpl;
        SettleBehind.Seen seen;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Field field2 = (Field) objM9749constructorimpl;
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(tasksOn(shellService, 0));
        ArrayList arrayList = new ArrayList();
        for (IndexedValue indexedValue : iterableWithIndex) {
            int index = indexedValue.getIndex();
            Object objComponent2 = indexedValue.component2();
            int i = field.getInt(objComponent2);
            if (ids.contains(Integer.valueOf(i))) {
                seen = new SettleBehind.Seen(i, true, field2 != null ? field2.getBoolean(objComponent2) : index == 0);
            } else {
                seen = null;
            }
            if (seen != null) {
                arrayList.add(seen);
            }
        }
        return arrayList;
    }

    public static final SettleBehind.Plan.Done settleBehind(ShellService shellService, Set<Integer> set) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Set<Integer> moved = set;
        Intrinsics.checkNotNullParameter(moved, "moved");
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            SettleBehind.Plan.Done doneCopy$default = null;
            Long l = null;
            while (doneCopy$default == null) {
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                SettleBehind.Plan plan = SettleBehind.INSTANCE.plan(moved, seenOnMain(shellService, moved), jUptimeMillis2 - jUptimeMillis, l != null ? Long.valueOf(jUptimeMillis2 - l.longValue()) : null);
                if (plan instanceof SettleBehind.Plan.Done) {
                    doneCopy$default = SettleBehind.Plan.Done.copy$default((SettleBehind.Plan.Done) plan, null, null, SetsKt.plus((Set) ((SettleBehind.Plan.Done) plan).getGone(), (Iterable) linkedHashSet), 3, null);
                } else {
                    if (!(plan instanceof SettleBehind.Plan.Wait)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    CollectionsKt.addAll(linkedHashSet, ((SettleBehind.Plan.Wait) plan).getGone());
                    moved = SetsKt.minus((Set) moved, (Iterable) ((SettleBehind.Plan.Wait) plan).getGone());
                    if (!((SettleBehind.Plan.Wait) plan).getReorder().isEmpty()) {
                        Long lValueOf = Long.valueOf(jUptimeMillis2);
                        sendToBack(shellService, ((SettleBehind.Plan.Wait) plan).getReorder());
                        l = lValueOf;
                    }
                    Thread.sleep(100L);
                }
            }
            if (!doneCopy$default.getFallback().isEmpty()) {
                Log.w(ShellService.TAG, "moved tasks " + doneCopy$default.getFallback() + " are still visible on the main screen after 2000ms");
            }
            return doneCopy$default;
        } catch (Throwable th) {
            Log.e(ShellService.TAG, "cannot watch moved tasks settle on the main screen", th);
            return null;
        }
    }

    public static final void sendToBack(final ShellService shellService, Set<Integer> ids) throws IllegalAccessException, NoSuchFieldException {
        final Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(ids, "ids");
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
        for (Object obj : tasksOn(shellService, 0)) {
            int i = field.getInt(obj);
            if (ids.contains(Integer.valueOf(i))) {
                Log.w(ShellService.TAG, "moved task " + i + " is still visible on the main screen, sending it back");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField(HelperHandoff.KEY_TOKEN).get(obj));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                if (objM9749constructorimpl != null) {
                    transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ShellTaskOpsKt.sendToBack$lambda$52(shellService, objM9749constructorimpl, obj2);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendToBack$lambda$52(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "reorder", obj, false);
        return Unit.INSTANCE;
    }

    public static final boolean moveRoot(ShellService shellService, int i, int i2) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        return shellService.moveTask(i, i2);
    }

    public static final boolean removeTask(ShellService shellService, int i) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Object objInvoke = shellService.getTaskManager$app_release().getClass().getMethod("removeTask", Integer.TYPE).invoke(shellService.getTaskManager$app_release(), Integer.valueOf(i));
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "removeTask unavailable, falling back to am", th);
            return ShellExecOpsKt.exec(shellService, "am", "stack", "remove", String.valueOf(i)) == 0;
        }
    }

    public static final boolean transact(ShellService shellService, Function1<Object, Unit> build) {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(build, "build");
        try {
            Object objNewInstance = ShellService.INSTANCE.getWCT$app_release().getConstructor(new Class[0]).newInstance(new Object[0]);
            Intrinsics.checkNotNull(objNewInstance);
            build.invoke(objNewInstance);
            Object objInvoke = shellService.getTaskManager$app_release().getClass().getMethod("getWindowOrganizerController", new Class[0]).invoke(shellService.getTaskManager$app_release(), new Object[0]);
            Intrinsics.checkNotNull(objInvoke);
            Method[] methods = objInvoke.getClass().getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            for (Method method : methods) {
                Method method2 = method;
                if (Intrinsics.areEqual(method2.getName(), "applyTransaction") && method2.getParameterTypes().length == 1) {
                    method.invoke(objInvoke, objNewInstance);
                    return true;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "window container transaction failed", th);
            return false;
        }
    }

    public static final void wctCall(ShellService shellService, Object wct, String method, Object token, boolean z) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(wct, "wct");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(token, "token");
        ShellService.INSTANCE.getWCT$app_release().getMethod(method, Class.forName("android.window.WindowContainerToken"), Boolean.TYPE).invoke(wct, token, Boolean.valueOf(z));
    }

    public static final List<Object> keptOnMain(ShellService shellService, String packageName, int i) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Set set;
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        synchronized (shellService.getKept$app_release()) {
            Set<Integer> setKeySet = shellService.getKept$app_release().keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            set = CollectionsKt.toSet(setKeySet);
        }
        if (set.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
        Field field2 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("isVisible"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Field field3 = (Field) objM9749constructorimpl;
        List<Object> listAllTasks = allTasks(shellService);
        synchronized (shellService.getKept$app_release()) {
            Set<Integer> setKeySet2 = shellService.getKept$app_release().keySet();
            List<Object> list = listAllTasks;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(field.getInt(it.next())));
            }
            setKeySet2.retainAll(CollectionsKt.toSet(arrayList));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listAllTasks) {
            if (set.contains(Integer.valueOf(field.getInt(obj))) && field2.getInt(obj) == 0 && ShellLaunchOpsKt.isCopy(shellService, obj, packageName, Integer.valueOf(i)) && (field3 == null || !field3.getBoolean(obj))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final boolean resumeKept(final ShellService shellService, int i, String packageName, int i2) throws IllegalAccessException {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(CollectionsKt.firstOrNull((List) keptOnMain(shellService, packageName, i2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        if (objM9749constructorimpl == null) {
            return false;
        }
        int i3 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(objM9749constructorimpl);
        if (!moveRoot(shellService, i3, i)) {
            return false;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField(HelperHandoff.KEY_TOKEN).get(objM9749constructorimpl));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        final Object obj = Result.m9755isFailureimpl(objM9749constructorimpl2) ? null : objM9749constructorimpl2;
        if (obj != null && !transact(shellService, new Function1() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ShellTaskOpsKt.resumeKept$lambda$61(shellService, obj, obj2);
            }
        })) {
            Log.w(ShellService.TAG, "task " + i3 + " is still hidden after moving it back to display " + i);
        }
        synchronized (shellService.getKept$app_release()) {
            shellService.getKept$app_release().remove(Integer.valueOf(i3));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resumeKept$lambda$61(ShellService shellService, Object obj, Object wct) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(wct, "wct");
        wctCall(shellService, wct, "setHidden", obj, false);
        return Unit.INSTANCE;
    }

    public static final void dropKept(ShellService shellService, String packageName, int i) throws IllegalAccessException {
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Iterator<T> it = keptOnMain(shellService, packageName, i).iterator();
        while (it.hasNext()) {
            int i2 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId").getInt(it.next());
            if (removeTask(shellService, i2)) {
                synchronized (shellService.getKept$app_release()) {
                    shellService.getKept$app_release().remove(Integer.valueOf(i2));
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    public static final List<MainScreenLog.Task> taskRows(ShellService shellService) throws IllegalAccessException, NoSuchFieldException, InvocationTargetException {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        String str;
        int i;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        Field field = ShellService.INSTANCE.getTASK_INFO$app_release().getField("taskId");
        Field field2 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("displayId");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("userId"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        Field field3 = (Field) objM9749constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ShellService.INSTANCE.getTASK_INFO$app_release().getField("topActivityType"));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        Field field4 = (Field) objM9749constructorimpl2;
        List<Object> listAllTasks = allTasks(shellService);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAllTasks, 10));
        for (Object obj : listAllTasks) {
            Object obj2 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("topActivity").get(obj);
            ComponentName componentName = obj2 instanceof ComponentName ? (ComponentName) obj2 : null;
            int i2 = field.getInt(obj);
            int i3 = field2.getInt(obj);
            if (componentName == null || (packageName = componentName.getPackageName()) == null) {
                Object obj3 = ShellService.INSTANCE.getTASK_INFO$app_release().getField("baseActivity").get(obj);
                ComponentName componentName2 = obj3 instanceof ComponentName ? (ComponentName) obj3 : null;
                if (componentName2 != null) {
                    String packageName = componentName2.getPackageName();
                    str = packageName;
                } else {
                    str = null;
                }
            } else {
                str = packageName;
            }
            int i4 = field3 != null ? field3.getInt(obj) : -1;
            String className = componentName != null ? componentName.getClassName() : null;
            boolean z = true;
            if (field4 != null && (i = field4.getInt(obj)) != 0 && i != 1) {
                z = false;
            }
            arrayList.add(new MainScreenLog.Task(i2, i3, str, i4, className, z));
        }
        return arrayList;
    }

    public static final Integer topTaskUid(final ShellService shellService, int i) {
        String packageName;
        Intrinsics.checkNotNullParameter(shellService, "<this>");
        try {
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) tasksOn(shellService, i));
            if (objFirstOrNull == null) {
                return null;
            }
            Object obj = ShellService.INSTANCE.getTASK_INFO$app_release().getField("topActivity").get(objFirstOrNull);
            ComponentName componentName = obj instanceof ComponentName ? (ComponentName) obj : null;
            if (componentName != null && (packageName = componentName.getPackageName()) != null) {
                return ShellService.INSTANCE.resolveTargetUid$app_release(Build.VERSION.SDK_INT, packageName, ShellService.INSTANCE.getTASK_INFO$app_release().getField("userId").getInt(objFirstOrNull), new Function2() { // from class: com.wangzan101.mika.cap.phone.shell.ShellTaskOpsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Integer.valueOf(ShellTaskOpsKt.topTaskUid$lambda$69(shellService, (String) obj2, ((Integer) obj3).intValue()));
                    }
                });
            }
            return null;
        } catch (Throwable th) {
            Log.w(ShellService.TAG, "resolve top task uid on display " + i + " failed", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int topTaskUid$lambda$69(ShellService shellService, String pkg, int i) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        PackageManager packageManager = shellService.getContext().getPackageManager();
        Object objInvoke = packageManager.getClass().getMethod("getPackageUidAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(packageManager, pkg, 0, Integer.valueOf(i));
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objInvoke).intValue();
    }
}
