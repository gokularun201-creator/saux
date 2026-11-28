package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TeachRoute.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachRoute;", "", "steps", "", "Lcom/wangzan101/mika/core/learn/teach/RouteStep;", "apps", "Lcom/wangzan101/mika/core/learn/teach/RouteApp;", "folded", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSteps", "()Ljava/util/List;", "getApps", "getFolded", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TeachRoute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<RouteApp> apps;
    private final List<String> folded;
    private final List<RouteStep> steps;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TeachRoute copy$default(TeachRoute teachRoute, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = teachRoute.steps;
        }
        if ((i & 2) != 0) {
            list2 = teachRoute.apps;
        }
        if ((i & 4) != 0) {
            list3 = teachRoute.folded;
        }
        return teachRoute.copy(list, list2, list3);
    }

    public final List<RouteStep> component1() {
        return this.steps;
    }

    public final List<RouteApp> component2() {
        return this.apps;
    }

    public final List<String> component3() {
        return this.folded;
    }

    public final TeachRoute copy(List<RouteStep> steps, List<RouteApp> apps, List<String> folded) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(folded, "folded");
        return new TeachRoute(steps, apps, folded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TeachRoute)) {
            return false;
        }
        TeachRoute teachRoute = (TeachRoute) other;
        return Intrinsics.areEqual(this.steps, teachRoute.steps) && Intrinsics.areEqual(this.apps, teachRoute.apps) && Intrinsics.areEqual(this.folded, teachRoute.folded);
    }

    public int hashCode() {
        return (((this.steps.hashCode() * 31) + this.apps.hashCode()) * 31) + this.folded.hashCode();
    }

    public String toString() {
        return "TeachRoute(steps=" + this.steps + ", apps=" + this.apps + ", folded=" + this.folded + ")";
    }

    public TeachRoute(List<RouteStep> steps, List<RouteApp> apps, List<String> folded) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(folded, "folded");
        this.steps = steps;
        this.apps = apps;
        this.folded = folded;
    }

    public final List<RouteStep> getSteps() {
        return this.steps;
    }

    public final List<RouteApp> getApps() {
        return this.apps;
    }

    public final List<String> getFolded() {
        return this.folded;
    }

    /* JADX INFO: compiled from: TeachRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eJ8\u0010\u000f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\bH\u0002¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachRoute$Companion;", "", "<init>", "()V", "fold", "Lcom/wangzan101/mika/core/learn/teach/TeachRoute;", "steps", "", "Lcom/wangzan101/mika/core/learn/teach/TeachStep;", "launcherPackages", "", "", "browserPackages", "label", "Lkotlin/Function1;", "failOpen", "foldLine", "step", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: TeachRoute.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[TeachKind.values().length];
                try {
                    iArr[TeachKind.Window.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[TeachKind.Click.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[TeachKind.LongClick.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[TeachKind.Type.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[TeachKind.Scroll.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TeachRoute fold(List<TeachStep> steps, Set<String> launcherPackages, Set<String> browserPackages, Function1<? super String, String> label) {
            Intrinsics.checkNotNullParameter(steps, "steps");
            Intrinsics.checkNotNullParameter(launcherPackages, "launcherPackages");
            Intrinsics.checkNotNullParameter(browserPackages, "browserPackages");
            Intrinsics.checkNotNullParameter(label, "label");
            if (launcherPackages.isEmpty()) {
                return failOpen(steps, browserPackages, label);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList(steps.size());
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            String str = null;
            for (TeachStep teachStep : steps) {
                String packageName = teachStep.getPackageName();
                if (packageName != null && launcherPackages.contains(packageName)) {
                    arrayList2.add(TeachRoute.INSTANCE.foldLine(teachStep));
                    z = true;
                } else if (teachStep.getKind() != TeachKind.Window) {
                    if (packageName == null) {
                        arrayList.add(new RouteStep(null, TeachKt.teachLine(teachStep), teachStep.getKind()));
                    } else {
                        String string = StringsKt.trim((CharSequence) label.invoke(packageName)).toString();
                        if (string.length() == 0) {
                            string = packageName;
                        }
                        String str2 = string;
                        if (str == null && z) {
                            arrayList.add(new RouteStep(packageName, "启动 " + str2, null));
                        } else if (z && Intrinsics.areEqual(packageName, str)) {
                            arrayList.add(new RouteStep(packageName, "回到 " + str2, null));
                        } else if (str != null && !Intrinsics.areEqual(packageName, str)) {
                            arrayList.add(new RouteStep(packageName, (linkedHashMap.containsKey(packageName) ? "回到 " : "改用 ") + str2, null));
                        }
                        LinkedHashMap linkedHashMap2 = linkedHashMap;
                        if (linkedHashMap2.get(packageName) == null) {
                            linkedHashMap2.put(packageName, new RouteApp(packageName, str2, browserPackages.contains(packageName)));
                        }
                        if (teachStep.getKind() != TeachKind.Window) {
                            arrayList.add(new RouteStep(packageName, TeachKt.teachLine(teachStep), teachStep.getKind()));
                        }
                        z = false;
                        str = packageName;
                    }
                }
            }
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return new TeachRoute(arrayList, CollectionsKt.toList(collectionValues), arrayList2);
        }

        private final TeachRoute failOpen(List<TeachStep> steps, Set<String> browserPackages, Function1<? super String, String> label) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<TeachStep> list = steps;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String packageName = ((TeachStep) it.next()).getPackageName();
                if (packageName != null) {
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    if (linkedHashMap2.get(packageName) == null) {
                        String string = StringsKt.trim((CharSequence) label.invoke(packageName)).toString();
                        if (string.length() == 0) {
                            string = packageName;
                        }
                        linkedHashMap2.put(packageName, new RouteApp(packageName, string, browserPackages.contains(packageName)));
                    }
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (TeachStep teachStep : list) {
                arrayList.add(new RouteStep(teachStep.getPackageName(), TeachKt.teachLine(teachStep), teachStep.getKind()));
            }
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            return new TeachRoute(arrayList, CollectionsKt.toList(collectionValues), CollectionsKt.emptyList());
        }

        private final String foldLine(TeachStep step) {
            String string;
            String string2;
            String string3;
            String string4;
            String nodeName = step.getNodeName();
            if (nodeName == null) {
                nodeName = step.getViewId();
            }
            int i = WhenMappings.$EnumSwitchMapping$0[step.getKind().ordinal()];
            if (i == 1) {
                String window = step.getWindow();
                return (window == null || (string = new StringBuilder("切到「").append(window).append("」").toString()) == null) ? "切换了界面" : string;
            }
            if (i == 2) {
                return (nodeName == null || (string2 = new StringBuilder("点了「").append(nodeName).append("」").toString()) == null) ? "点了一下" : string2;
            }
            if (i == 3) {
                return (nodeName == null || (string3 = new StringBuilder("长按了「").append(nodeName).append("」").toString()) == null) ? "长按了一下" : string3;
            }
            if (i == 4) {
                return (nodeName == null || (string4 = new StringBuilder("在「").append(nodeName).append("」输入了文字").toString()) == null) ? "输入了文字" : string4;
            }
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            return "滚动";
        }
    }
}
