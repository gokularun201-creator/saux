package com.wangzan101.mika.selfcheck;

import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidSelfCheck.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ae\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\n2\u001f\u0010\f\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0002\b\u000fH\u0000\u001a\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0011"}, d2 = {"readSelfCheckWindow", "Lcom/wangzan101/mika/selfcheck/SelfCheckWindowRead;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "packageName", "", "topTaskPackage", "expected", "", "isSystemPackage", "Lkotlin/Function1;", "", "find", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "Lkotlin/ExtensionFunctionType;", "selfCheckWindowContent", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AndroidSelfCheckKt {
    public static final SelfCheckWindowRead readSelfCheckWindow(ScreenSnapshot screen, String packageName, String str, List<String> expected, Function1<? super String, Boolean> isSystemPackage, Function2<? super ScreenSnapshot, ? super String, UiElement> find) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(expected, "expected");
        Intrinsics.checkNotNullParameter(isSystemPackage, "isSystemPackage");
        Intrinsics.checkNotNullParameter(find, "find");
        ScreenSnapshot screenSnapshotSelfCheckWindowContent = selfCheckWindowContent(screen, packageName);
        ArrayList arrayList = new ArrayList();
        for (Object obj : expected) {
            if ((screenSnapshotSelfCheckWindowContent != null ? find.invoke(screenSnapshotSelfCheckWindowContent, (String) obj) : null) == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        String packageName2 = screen.getPackageName();
        boolean z = true;
        if ((str == null || Intrinsics.areEqual(str, packageName)) && (packageName2 == null || Intrinsics.areEqual(packageName2, packageName) || (isSystemPackage.invoke(packageName2).booleanValue() && Intrinsics.areEqual(str, packageName)))) {
            z = false;
        }
        return new SelfCheckWindowRead(screenSnapshotSelfCheckWindowContent, arrayList2, z);
    }

    public static final ScreenSnapshot selfCheckWindowContent(ScreenSnapshot screen, String packageName) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        List<UiWindowTree> windows = screen.getWindows();
        ArrayList arrayList = new ArrayList();
        for (Object obj : windows) {
            UiWindowTree uiWindowTree = (UiWindowTree) obj;
            if (Intrinsics.areEqual(uiWindowTree.getType(), "application") && Intrinsics.areEqual(uiWindowTree.getPackageName(), packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            selfCheckWindowContent$lambda$4$visit(setCreateSetBuilder, ((UiWindowTree) it.next()).getNodes());
        }
        Set setBuild = SetsKt.build(setCreateSetBuilder);
        List<UiElement> elements = screen.getElements();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : elements) {
            if (setBuild.contains(((UiElement) obj2).getRef())) {
                arrayList3.add(obj2);
            }
        }
        return screen.copy((7161 & 1) != 0 ? screen.snapshotId : null, (7161 & 2) != 0 ? screen.packageName : packageName, (7161 & 4) != 0 ? screen.elements : arrayList3, (7161 & 8) != 0 ? screen.width : 0, (7161 & 16) != 0 ? screen.height : 0, (7161 & 32) != 0 ? screen.changedDuringRead : false, (7161 & 64) != 0 ? screen.protected : false, (7161 & 128) != 0 ? screen.hasWindow : false, (7161 & 256) != 0 ? screen.web : null, (7161 & 512) != 0 ? screen.unreadableApp : null, (7161 & 1024) != 0 ? screen.windows : arrayList2, (7161 & 2048) != 0 ? screen.opened : null, (7161 & 4096) != 0 ? screen.captureError : null);
    }

    private static final void selfCheckWindowContent$lambda$4$visit(Set<String> set, List<UiTreeNode> list) {
        for (UiTreeNode uiTreeNode : list) {
            String ref = uiTreeNode.getRef();
            if (ref != null) {
                set.add(ref);
            }
            selfCheckWindowContent$lambda$4$visit(set, uiTreeNode.getChildren());
        }
    }
}
