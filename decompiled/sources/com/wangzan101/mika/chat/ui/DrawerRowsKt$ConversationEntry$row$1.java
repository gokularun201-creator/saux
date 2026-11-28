package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSizeKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerRows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class DrawerRowsKt$ConversationEntry$row$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Rect> $bounds;
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ boolean $deletable;
    final /* synthetic */ HapticFeedback $haptic;
    final /* synthetic */ DrawerConversation $item;
    final /* synthetic */ Function2<DrawerConversation, Rect, Unit> $onActions;
    final /* synthetic */ Function1<DrawerConversation, Unit> $onOpen;
    final /* synthetic */ Function1<DrawerConversation, Unit> $onToggleSelect;
    final /* synthetic */ boolean $selectable;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ boolean $selecting;
    final /* synthetic */ boolean $showArchivedMark;
    final /* synthetic */ boolean $showProjectMark;
    final /* synthetic */ List<String> $terms;

    /* JADX WARN: Multi-variable type inference failed */
    DrawerRowsKt$ConversationEntry$row$1(MikaColors mikaColors, DrawerConversation drawerConversation, boolean z, boolean z2, Function1<? super DrawerConversation, Unit> function1, boolean z3, boolean z4, HapticFeedback hapticFeedback, Function2<? super DrawerConversation, ? super Rect, Unit> function2, Function1<? super DrawerConversation, Unit> function3, MutableState<Rect> mutableState, List<String> list, boolean z5, boolean z6) {
        this.$c = mikaColors;
        this.$item = drawerConversation;
        this.$selectable = z;
        this.$selected = z2;
        this.$onToggleSelect = function1;
        this.$selecting = z3;
        this.$deletable = z4;
        this.$haptic = hapticFeedback;
        this.$onActions = function2;
        this.$onOpen = function3;
        this.$bounds = mutableState;
        this.$terms = list;
        this.$showArchivedMark = z5;
        this.$showProjectMark = z6;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(RectKt.m3641Recttz77jQw(LayoutCoordinatesKt.positionInWindow(it), IntSizeKt.m6484toSizeozmzZPI(it.mo5186getSizeYbymL2g())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, DrawerConversation drawerConversation, boolean z) {
        function1.invoke(drawerConversation);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(HapticFeedback hapticFeedback, Function2 function2, DrawerConversation drawerConversation, MutableState mutableState) {
        hapticFeedback.mo4570performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m4578getLongPress5zf0vsI());
        function2.invoke(drawerConversation, mutableState.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(DrawerConversation drawerConversation, Function1 function1) {
        if (drawerConversation.getEnabled()) {
            function1.invoke(drawerConversation);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(Function1 function1, DrawerConversation drawerConversation) {
        function1.invoke(drawerConversation);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Modifier.Companion companionM271clickableXHw0xAI$default;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(470893152, i, -1, "com.wangzan101.mika.chat.ui.ConversationEntry.<anonymous> (DrawerRows.kt:92)");
        }
        float f = 12;
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m6302constructorimpl(f), 0.0f, 2, null), 0.0f, 1, null);
        composer.startReplaceGroup(5004770);
        final MutableState<Rect> mutableState = this.$bounds;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$ConversationEntry$row$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DrawerRowsKt$ConversationEntry$row$1.invoke$lambda$1$lambda$0(mutableState, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierClip = ClipKt.clip(BackgroundKt.m237backgroundbw27NRU(OnGloballyPositionedModifierKt.onGloballyPositioned(modifierFillMaxWidth$default, (Function1) objRememberedValue), this.$c.getBg(), DrawerStylesKt.getNavShape()).then(this.$item.getCurrent() ? BackgroundKt.m237backgroundbw27NRU(Modifier.INSTANCE, this.$c.getFill(), DrawerStylesKt.getNavShape()) : Modifier.INSTANCE), DrawerStylesKt.getNavShape());
        if (this.$selectable) {
            composer.startReplaceGroup(1556770172);
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z = this.$selected;
            Role roleM5590boximpl = Role.m5590boximpl(Role.INSTANCE.m5598getCheckboxo7Vup1c());
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onToggleSelect) | composer.changedInstance(this.$item);
            final Function1<DrawerConversation, Unit> function1 = this.$onToggleSelect;
            final DrawerConversation drawerConversation = this.$item;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$ConversationEntry$row$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DrawerRowsKt$ConversationEntry$row$1.invoke$lambda$3$lambda$2(function1, drawerConversation, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            companionM271clickableXHw0xAI$default = ToggleableKt.m942toggleableXHw0xAI$default(companion, z, false, roleM5590boximpl, (Function1) objRememberedValue2, 2, null);
            composer.endReplaceGroup();
        } else if (this.$selecting) {
            composer.startReplaceGroup(1556775912);
            composer.endReplaceGroup();
            companionM271clickableXHw0xAI$default = Modifier.INSTANCE;
        } else if (this.$deletable) {
            composer.startReplaceGroup(1556778099);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            String strStringResource = StringResources_androidKt.stringResource(R.string.drawer_actions, composer, 0);
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$haptic) | composer.changed(this.$onActions) | composer.changedInstance(this.$item);
            final HapticFeedback hapticFeedback = this.$haptic;
            final Function2<DrawerConversation, Rect, Unit> function2 = this.$onActions;
            final DrawerConversation drawerConversation2 = this.$item;
            final MutableState<Rect> mutableState2 = this.$bounds;
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$ConversationEntry$row$1$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRowsKt$ConversationEntry$row$1.invoke$lambda$5$lambda$4(hapticFeedback, function2, drawerConversation2, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composer.changedInstance(this.$item) | composer.changed(this.$onOpen);
            final DrawerConversation drawerConversation3 = this.$item;
            final Function1<DrawerConversation, Unit> function3 = this.$onOpen;
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$ConversationEntry$row$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRowsKt$ConversationEntry$row$1.invoke$lambda$7$lambda$6(drawerConversation3, function3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            companionM271clickableXHw0xAI$default = ClickableKt.m274combinedClickablecJG_KMw(companion2, (39 & 1) != 0, (39 & 2) != 0 ? null : null, (39 & 4) != 0 ? null : null, (39 & 8) != 0 ? null : strStringResource, (39 & 16) != 0 ? null : function0, (39 & 32) != 0 ? null : null, (Function0) objRememberedValue4);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1556792989);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            boolean enabled = this.$item.getEnabled();
            composer.startReplaceGroup(-1633490746);
            boolean zChanged2 = composer.changed(this.$onOpen) | composer.changedInstance(this.$item);
            final Function1<DrawerConversation, Unit> function4 = this.$onOpen;
            final DrawerConversation drawerConversation4 = this.$item;
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.wangzan101.mika.chat.ui.DrawerRowsKt$ConversationEntry$row$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DrawerRowsKt$ConversationEntry$row$1.invoke$lambda$9$lambda$8(function4, drawerConversation4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            companionM271clickableXHw0xAI$default = ClickableKt.m271clickableXHw0xAI$default(companion3, enabled, null, null, (Function0) objRememberedValue5, 6, null);
            composer.endReplaceGroup();
        }
        Modifier modifierTestTag = TestTagKt.testTag(modifierClip.then(companionM271clickableXHw0xAI$default), "conversation-row");
        float f2 = 10;
        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(AlphaKt.alpha(modifierTestTag, (this.$item.getEnabled() || this.$selectable) ? 1.0f : 0.45f), Dp.m6302constructorimpl(f), Dp.m6302constructorimpl(f2));
        boolean z2 = this.$selectable;
        boolean z3 = this.$selected;
        DrawerConversation drawerConversation5 = this.$item;
        List<String> list = this.$terms;
        boolean z4 = this.$showArchivedMark;
        boolean z5 = this.$showProjectMark;
        ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM684paddingVpY3zN4);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
        Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f2));
        ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
        Modifier.Companion companion4 = Modifier.INSTANCE;
        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, centerVertically, composer, 54);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion4);
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor2);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl2 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
            composerM3335constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
            composerM3335constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
        }
        Updater.m3342setimpl(composerM3335constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        composer.startReplaceGroup(894096414);
        if (z2) {
            DrawerRowsKt.SelectMark(z3, composer, 0);
        }
        composer.endReplaceGroup();
        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
        ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
        if (!(composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor3);
        } else {
            composer.useNode();
        }
        Composer composerM3335constructorimpl3 = Updater.m3335constructorimpl(composer);
        Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
            composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
            composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
        }
        Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        DrawerRowsKt.ConversationRowContent(drawerConversation5, list, z4, z5, composer, 0, 0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
