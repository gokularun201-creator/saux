package com.wangzan101.mika.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\u0006J\u000e\u0010(\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010*\u001a\u00020$J\u000e\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010,\u001a\u00020$R7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00068F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00178F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010!\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0013¨\u0006."}, d2 = {"Lcom/wangzan101/mika/ui/NavStack;", "", "initial", "", "Lcom/wangzan101/mika/ui/Route;", NavStack.DRAWER_MARK, "", "<init>", "(Ljava/util/List;Z)V", "<set-?>", "stack", "getStack", "()Ljava/util/List;", "setStack", "(Ljava/util/List;)V", "stack$delegate", "Landroidx/compose/runtime/MutableState;", "reopenDrawer", "getReopenDrawer", "()Z", "setReopenDrawer", "(Z)V", "reopenDrawer$delegate", "", "resetSerial", "getResetSerial", "()I", "setResetSerial", "(I)V", "resetSerial$delegate", "current", "getCurrent", "()Lcom/wangzan101/mika/ui/Route;", "canGoBack", "getCanGoBack", "push", "", "route", "pushFromDrawer", "back", "bringToTop", "leave", "drawerReopened", "show", "reset", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NavStack {
    public static final int $stable = 0;
    private static final String DRAWER_MARK = "fromDrawer";
    private boolean fromDrawer;

    /* JADX INFO: renamed from: reopenDrawer$delegate, reason: from kotlin metadata */
    private final MutableState reopenDrawer;

    /* JADX INFO: renamed from: resetSerial$delegate, reason: from kotlin metadata */
    private final MutableState resetSerial;

    /* JADX INFO: renamed from: stack$delegate, reason: from kotlin metadata */
    private final MutableState stack;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<NavStack, ArrayList<String>> Saver = SaverKt.Saver(new Function2() { // from class: com.wangzan101.mika.ui.NavStack$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return NavStack.Saver$lambda$1((SaverScope) obj, (NavStack) obj2);
        }
    }, new Function1() { // from class: com.wangzan101.mika.ui.NavStack$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return NavStack.Saver$lambda$4((ArrayList) obj);
        }
    });

    /* JADX WARN: Multi-variable type inference failed */
    public NavStack() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    public NavStack(List<? extends Route> initial, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.stack = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(INSTANCE.normalize(initial), null, 2, null);
        if (z) {
            z2 = getStack().size() > 1;
        }
        this.fromDrawer = z2;
        this.reopenDrawer = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.resetSerial = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
    }

    public /* synthetic */ NavStack(List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.listOf(Route.Chat) : list, (i & 2) != 0 ? false : z);
    }

    private final void setStack(List<? extends Route> list) {
        this.stack.setValue(list);
    }

    public final List<Route> getStack() {
        return (List) this.stack.getValue();
    }

    private final void setReopenDrawer(boolean z) {
        this.reopenDrawer.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getReopenDrawer() {
        return ((Boolean) this.reopenDrawer.getValue()).booleanValue();
    }

    private final void setResetSerial(int i) {
        this.resetSerial.setValue(Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int getResetSerial() {
        return ((Number) this.resetSerial.getValue()).intValue();
    }

    public final Route getCurrent() {
        return (Route) CollectionsKt.last((List) getStack());
    }

    public final boolean getCanGoBack() {
        return getStack().size() > 1;
    }

    public final void push(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route == Route.Chat) {
            reset();
        } else if (getCurrent() != route) {
            setStack(CollectionsKt.plus((Collection<? extends Route>) getStack(), route));
        }
    }

    public final void pushFromDrawer(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.fromDrawer = true;
        push(route);
    }

    public final boolean back() {
        if (!getCanGoBack()) {
            return false;
        }
        setStack(CollectionsKt.dropLast(getStack(), 1));
        if (!getCanGoBack() && this.fromDrawer) {
            this.fromDrawer = false;
            setReopenDrawer(true);
        }
        return true;
    }

    public final void bringToTop(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route == Route.Chat) {
            reset();
        } else {
            int iIndexOf = getStack().indexOf(route);
            setStack(iIndexOf < 0 ? CollectionsKt.plus((Collection<? extends Route>) getStack(), route) : CollectionsKt.take(getStack(), iIndexOf + 1));
        }
    }

    public final void leave(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (route == Route.Chat || !getStack().contains(route)) {
            return;
        }
        if (getCurrent() == route) {
            back();
        } else {
            setStack(CollectionsKt.minus(getStack(), route));
        }
    }

    public final void drawerReopened() {
        setReopenDrawer(false);
    }

    public final void show(Route route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.fromDrawer = false;
        setStack(INSTANCE.normalize(CollectionsKt.listOf(route)));
    }

    public final void reset() {
        this.fromDrawer = false;
        setReopenDrawer(false);
        setStack(CollectionsKt.listOf(Route.Chat));
        setResetSerial(getResetSerial() + 1);
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R-\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00050\rj\b\u0012\u0004\u0012\u00020\u0005`\u000e0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/ui/NavStack$Companion;", "", "<init>", "()V", "DRAWER_MARK", "", "normalize", "", "Lcom/wangzan101/mika/ui/Route;", "list", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Lcom/wangzan101/mika/ui/NavStack;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<Route> normalize(List<? extends Route> list) {
            List listListOf = CollectionsKt.listOf(Route.Chat);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Route) obj) != Route.Chat) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
        }

        public final Saver<NavStack, ArrayList<String>> getSaver() {
            return NavStack.Saver;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList Saver$lambda$1(SaverScope Saver2, NavStack it) {
        Intrinsics.checkNotNullParameter(Saver2, "$this$Saver");
        Intrinsics.checkNotNullParameter(it, "it");
        List<Route> stack = it.getStack();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(stack, 10));
        Iterator<T> it2 = stack.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Route) it2.next()).name());
        }
        return new ArrayList(CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt.listOfNotNull(it.fromDrawer ? DRAWER_MARK : null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavStack Saver$lambda$4(ArrayList names) {
        Route next;
        Intrinsics.checkNotNullParameter(names, "names");
        ArrayList arrayList = new ArrayList();
        Iterator it = names.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator<Route> it2 = Route.getEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(next.name(), str));
            Route route = next;
            if (route != null) {
                arrayList.add(route);
            }
        }
        return new NavStack(arrayList, names.contains(DRAWER_MARK));
    }
}
