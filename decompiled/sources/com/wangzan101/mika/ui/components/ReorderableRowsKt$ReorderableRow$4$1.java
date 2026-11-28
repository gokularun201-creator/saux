package com.wangzan101.mika.ui.components;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ReorderableRowsKt$ReorderableRow$4$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $colors;
    final /* synthetic */ String $dragTag;
    final /* synthetic */ MutableFloatState $handleTop$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ List<String> $ids;
    final /* synthetic */ boolean $moving;
    final /* synthetic */ ReorderableRowsState $state;

    ReorderableRowsKt$ReorderableRow$4$1(boolean z, ReorderableRowsState reorderableRowsState, String str, String str2, List<String> list, MutableFloatState mutableFloatState, MikaColors mikaColors) {
        this.$moving = z;
        this.$state = reorderableRowsState;
        this.$dragTag = str;
        this.$id = str2;
        this.$ids = list;
        this.$handleTop$delegate = mutableFloatState;
        this.$colors = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(boolean z, ReorderableRowsState reorderableRowsState, MutableFloatState mutableFloatState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (z || reorderableRowsState.getDraggedId$app_release() == null) {
            mutableFloatState.setFloatValue(LayoutCoordinatesKt.boundsInWindow(it).getTop());
        }
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(732125741, i, -1, "com.wangzan101.mika.ui.components.ReorderableRow.<anonymous>.<anonymous> (ReorderableRows.kt:163)");
        }
        Modifier modifierM728size3ABfNKs = SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9240getIconButtonD9Ej5fM());
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$moving) | composer.changedInstance(this.$state);
        final boolean z = this.$moving;
        final ReorderableRowsState reorderableRowsState = this.$state;
        final MutableFloatState mutableFloatState = this.$handleTop$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$ReorderableRow$4$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReorderableRowsKt$ReorderableRow$4$1.invoke$lambda$1$lambda$0(z, reorderableRowsState, mutableFloatState, (LayoutCoordinates) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierTestTag = TestTagKt.testTag(OnGloballyPositionedModifierKt.onGloballyPositioned(modifierM728size3ABfNKs, (Function1) objRememberedValue), this.$dragTag);
        Object[] objArr = {this.$id, this.$ids, Boolean.valueOf(this.$state.getSaving$app_release())};
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$state) | composer.changed(this.$id) | composer.changedInstance(this.$ids);
        ReorderableRowsState reorderableRowsState2 = this.$state;
        String str = this.$id;
        List<String> list = this.$ids;
        MutableFloatState mutableFloatState2 = this.$handleTop$delegate;
        ReorderableRowsKt$ReorderableRow$4$1$2$1 reorderableRowsKt$ReorderableRow$4$1$2$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance || reorderableRowsKt$ReorderableRow$4$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            reorderableRowsKt$ReorderableRow$4$1$2$1RememberedValue = new ReorderableRowsKt$ReorderableRow$4$1$2$1(reorderableRowsState2, str, list, mutableFloatState2, null);
            composer.updateRememberedValue(reorderableRowsKt$ReorderableRow$4$1$2$1RememberedValue);
        }
        composer.endReplaceGroup();
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierTestTag, objArr, (Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object>) reorderableRowsKt$ReorderableRow$4$1$2$1RememberedValue);
        Alignment center = Alignment.INSTANCE.getCenter();
        MikaColors mikaColors = this.$colors;
        ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPointerInput);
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
        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
        ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        IconKt.m1832Iconww6aTOc(MikaIcons.INSTANCE.getMenu(), StringResources_androidKt.stringResource(R.string.recommendations_drag, composer, 0), SizeKt.m728size3ABfNKs(Modifier.INSTANCE, MikaSize.INSTANCE.m9239getIconD9Ej5fM()), mikaColors.getInk3(), composer, 390, 0);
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
