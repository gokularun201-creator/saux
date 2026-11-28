package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.chat.Project;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatDrawerKt$ChatDrawer$25$4$1$11$1 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $canSwitch;
    final /* synthetic */ boolean $collapsed;
    final /* synthetic */ DrawerProjectGroup $group;
    final /* synthetic */ Function1<String, Unit> $onNewInProject;
    final /* synthetic */ Function2<Project, Rect, Unit> $onProjectActions;
    final /* synthetic */ Function1<String, Unit> $onToggleProject;

    /* JADX WARN: Multi-variable type inference failed */
    ChatDrawerKt$ChatDrawer$25$4$1$11$1(DrawerProjectGroup drawerProjectGroup, boolean z, boolean z2, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function2<? super Project, ? super Rect, Unit> function3) {
        this.$group = drawerProjectGroup;
        this.$collapsed = z;
        this.$canSwitch = z2;
        this.$onToggleProject = function1;
        this.$onNewInProject = function2;
        this.$onProjectActions = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
        invoke(lazyItemScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1430167163, i, -1, "com.wangzan101.mika.chat.ui.ChatDrawer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatDrawer.kt:225)");
        }
        Project project = this.$group.getProject();
        int size = this.$group.getRows().size();
        boolean z = this.$collapsed;
        boolean z2 = this.$canSwitch;
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onToggleProject) | composer.changedInstance(this.$group);
        final Function1<String, Unit> function1 = this.$onToggleProject;
        final DrawerProjectGroup drawerProjectGroup = this.$group;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$11$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatDrawerKt$ChatDrawer$25$4$1$11$1.invoke$lambda$1$lambda$0(function1, drawerProjectGroup);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged2 = composer.changed(this.$onNewInProject) | composer.changedInstance(this.$group);
        final Function1<String, Unit> function2 = this.$onNewInProject;
        final DrawerProjectGroup drawerProjectGroup2 = this.$group;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$11$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatDrawerKt$ChatDrawer$25$4$1$11$1.invoke$lambda$3$lambda$2(function2, drawerProjectGroup2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function3 = (Function0) objRememberedValue2;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged3 = composer.changed(this.$onProjectActions) | composer.changedInstance(this.$group);
        final Function2<Project, Rect, Unit> function4 = this.$onProjectActions;
        final DrawerProjectGroup drawerProjectGroup3 = this.$group;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDrawerKt$ChatDrawer$25$4$1$11$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatDrawerKt$ChatDrawer$25$4$1$11$1.invoke$lambda$5$lambda$4(function4, drawerProjectGroup3, (Rect) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        DrawerProjectsKt.ProjectGroupHeader(project, size, z, z2, function0, function3, (Function1) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DrawerProjectGroup drawerProjectGroup) {
        function1.invoke(drawerProjectGroup.getProject().getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, DrawerProjectGroup drawerProjectGroup) {
        function1.invoke(drawerProjectGroup.getProject().getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function2 function2, DrawerProjectGroup drawerProjectGroup, Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        function2.invoke(drawerProjectGroup.getProject(), bounds);
        return Unit.INSTANCE;
    }
}
