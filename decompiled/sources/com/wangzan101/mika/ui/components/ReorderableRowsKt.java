package com.wangzan101.mika.ui.components;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ReorderableRows.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001a[\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2(\u0010\n\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u000bH\u0007¢\u0006\u0002\u0010\u000f\u001au\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042F\u0010\u0016\u001aB\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u001a¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0002\u0010\u001c¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u001fX\u008a\u0084\u0002"}, d2 = {"rememberReorderableRowsState", "Lcom/wangzan101/mika/ui/components/ReorderableRowsState;", "ids", "", "", "scroll", "Landroidx/compose/foundation/ScrollState;", "onStart", "Lkotlin/Function0;", "", "onSave", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Ljava/util/List;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/ui/components/ReorderableRowsState;", "ReorderableRow", "state", "id", "index", "", "dragTag", "content", "Lkotlin/ParameterName;", "name", "first", "Landroidx/compose/runtime/Composable;", "dragHandle", "(Lcom/wangzan101/mika/ui/components/ReorderableRowsState;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "app_release", "handleTop", "", "offset"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReorderableRowsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReorderableRow$lambda$21(ReorderableRowsState reorderableRowsState, String str, int i, String str2, Function4 function4, int i2, Composer composer, int i3) {
        ReorderableRow(reorderableRowsState, str, i, str2, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final ReorderableRowsState rememberReorderableRowsState(List<String> ids, ScrollState scroll, Function0<Unit> onStart, Function2<? super List<String>, ? super Continuation<? super Boolean>, ? extends Object> onSave, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(scroll, "scroll");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        composer.startReplaceGroup(-1095047151);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1095047151, i, -1, "com.wangzan101.mika.ui.components.rememberReorderableRowsState (ReorderableRows.kt:81)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.startReplaceGroup(5004770);
        int i2 = (i & 112) ^ 48;
        boolean z = true;
        boolean z2 = (i2 > 32 && composer.changed(scroll)) || (i & 48) == 32;
        Object objRememberedValue2 = composer.rememberedValue();
        if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new ReorderableRowsState(scroll, coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        ReorderableRowsState reorderableRowsState = (ReorderableRowsState) objRememberedValue2;
        composer.endReplaceGroup();
        reorderableRowsState.setIds$app_release(ids);
        reorderableRowsState.setOnStart$app_release(onStart);
        reorderableRowsState.setOnSave$app_release(onSave);
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float density = ((Density) objConsume).getDensity();
        Object[] objArr = {ids, reorderableRowsState.getDraggedId$app_release(), Boolean.valueOf(reorderableRowsState.getSaving$app_release()), reorderableRowsState.getPreviewOrder$app_release()};
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(reorderableRowsState) | composer.changedInstance(ids);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (Function2) new ReorderableRowsKt$rememberReorderableRowsState$1$1(reorderableRowsState, ids, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
        String draggedId$app_release = reorderableRowsState.getDraggedId$app_release();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance2 = composer.changedInstance(reorderableRowsState) | composer.changed(density);
        if ((i2 <= 32 || !composer.changed(scroll)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = zChangedInstance2 | z;
        Object objRememberedValue4 = composer.rememberedValue();
        if (z3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (Function2) new ReorderableRowsKt$rememberReorderableRowsState$2$1(reorderableRowsState, density, scroll, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(draggedId$app_release, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return reorderableRowsState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public static final void ReorderableRow(final ReorderableRowsState state, final String id, final int i, final String dragTag, final Function4<? super Boolean, ? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2) {
        int i3;
        ?? r6;
        Object obj;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dragTag, "dragTag");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-839922663);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(id) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(dragTag) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 16384 : 8192;
        }
        int i4 = i3;
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-839922663, i4, -1, "com.wangzan101.mika.ui.components.ReorderableRow (ReorderableRows.kt:116)");
            }
            final List<String> ids$app_release = state.getIds$app_release();
            List<String> previewOrder$app_release = state.getPreviewOrder$app_release();
            if (previewOrder$app_release == null) {
                previewOrder$app_release = ids$app_release;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(previewOrder$app_release.indexOf(id), 0);
            Iterator it = CollectionsKt.take(ids$app_release, i).iterator();
            int iIntValue = 0;
            while (it.hasNext()) {
                Integer num = state.getHeights$app_release().get((String) it.next());
                iIntValue += num != null ? num.intValue() : 0;
            }
            Iterator it2 = CollectionsKt.take(previewOrder$app_release, iCoerceAtLeast).iterator();
            int iIntValue2 = 0;
            while (it2.hasNext()) {
                Integer num2 = state.getHeights$app_release().get((String) it2.next());
                iIntValue2 += num2 != null ? num2.intValue() : 0;
            }
            final boolean zAreEqual = Intrinsics.areEqual(state.getDraggedId$app_release(), id);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startMovableGroup(288191533, ids$app_release);
            final State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(zAreEqual ? (state.getDragDistance$app_release() + state.getScroll().getValue()) - state.getStartScroll$app_release() : iIntValue2 - iIntValue, AnimationSpecKt.tween$default(zAreEqual ? 0 : 180, 0, null, 6, null), 0.0f, "reorder position", null, composerStartRestartGroup, 3072, 20);
            composerStartRestartGroup.endMovableGroup();
            final String strStringResource = StringResources_androidKt.stringResource(R.string.recommendations_move_up, composerStartRestartGroup, 0);
            final String strStringResource2 = StringResources_androidKt.stringResource(R.string.recommendations_move_down, composerStartRestartGroup, 0);
            MikaColors colors = MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6);
            Modifier modifierZIndex = ZIndexModifierKt.zIndex(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), zAreEqual ? 1.0f : 0.0f);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(stateAnimateFloatAsState) | composerStartRestartGroup.changed(zAreEqual);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ReorderableRowsKt.ReorderableRow$lambda$10$lambda$9(zAreEqual, stateAnimateFloatAsState, (GraphicsLayerScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierM238backgroundbw27NRU$default = BackgroundKt.m238backgroundbw27NRU$default(GraphicsLayerModifierKt.graphicsLayer(modifierZIndex, (Function1) objRememberedValue2), colors.getSurface(), null, 2, null);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(state) | ((i4 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ReorderableRowsKt.ReorderableRow$lambda$12$lambda$11(state, id, (IntSize) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnSizeChanged = OnRemeasuredModifierKt.onSizeChanged(modifierM238backgroundbw27NRU$default, (Function1) objRememberedValue3);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChanged2 = composerStartRestartGroup.changed(strStringResource) | ((i4 & 896) == 256) | composerStartRestartGroup.changedInstance(state) | composerStartRestartGroup.changedInstance(ids$app_release) | composerStartRestartGroup.changed(strStringResource2);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                r6 = 0;
                obj = null;
                Function1 function1 = new Function1() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ReorderableRowsKt.ReorderableRow$lambda$19$lambda$18(i, strStringResource, ids$app_release, strStringResource2, state, (SemanticsPropertyReceiver) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue4 = function1;
            } else {
                obj = null;
                r6 = 0;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierOnSizeChanged, r6, (Function1) objRememberedValue4, 1, obj);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), r6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, r6);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composerStartRestartGroup);
            Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = composerStartRestartGroup;
            content.invoke(Boolean.valueOf(iCoerceAtLeast == 0 ? 1 : r6), ComposableLambdaKt.rememberComposableLambda(732125741, true, new ReorderableRowsKt$ReorderableRow$4$1(zAreEqual, state, dragTag, id, ids$app_release, mutableFloatState, colors), composer2, 54), composer2, Integer.valueOf(((i4 >> 6) & 896) | 48));
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ReorderableRowsKt.ReorderableRow$lambda$21(state, id, i, dragTag, content, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ReorderableRow$lambda$6(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ReorderableRow$save(ReorderableRowsState reorderableRowsState, List<String> list) {
        reorderableRowsState.setSaving$app_release(true);
        reorderableRowsState.getOnStart$app_release().invoke();
        reorderableRowsState.setPreviewOrder$app_release(list);
        reorderableRowsState.setDraggedId$app_release(null);
        BuildersKt__Builders_commonKt.launch$default(reorderableRowsState.getScope(), null, null, new ReorderableRowsKt$ReorderableRow$save$1(reorderableRowsState, list, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReorderableRow$lambda$10$lambda$9(boolean z, State state, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setTranslationY(ReorderableRow$lambda$8(state));
        graphicsLayer.setShadowElevation(z ? graphicsLayer.mo375toPx0680j_4(Dp.m6302constructorimpl(8)) : 0.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReorderableRow$lambda$12$lambda$11(ReorderableRowsState reorderableRowsState, String str, IntSize intSize) {
        reorderableRowsState.getHeights$app_release().put(str, Integer.valueOf(IntSize.m6471getHeightimpl(intSize.getPackedValue())));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReorderableRow$lambda$19$lambda$18(final int i, String str, final List list, String str2, final ReorderableRowsState reorderableRowsState, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i > 0) {
            listCreateListBuilder.add(new CustomAccessibilityAction(str, new Function0() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ReorderableRowsKt.ReorderableRow$lambda$19$lambda$18$lambda$17$lambda$14(reorderableRowsState, list, i));
                }
            }));
        }
        if (i < CollectionsKt.getLastIndex(list)) {
            listCreateListBuilder.add(new CustomAccessibilityAction(str2, new Function0() { // from class: com.wangzan101.mika.ui.components.ReorderableRowsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(ReorderableRowsKt.ReorderableRow$lambda$19$lambda$18$lambda$17$lambda$16(reorderableRowsState, list, i));
                }
            }));
        }
        SemanticsPropertiesKt.setCustomActions(semantics, CollectionsKt.build(listCreateListBuilder));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ReorderableRow$lambda$19$lambda$18$lambda$17$lambda$14(ReorderableRowsState reorderableRowsState, List list, int i) {
        if (reorderableRowsState.getBusy()) {
            return true;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.add(i - 1, mutableList.remove(i));
        ReorderableRow$save(reorderableRowsState, mutableList);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ReorderableRow$lambda$19$lambda$18$lambda$17$lambda$16(ReorderableRowsState reorderableRowsState, List list, int i) {
        if (reorderableRowsState.getBusy()) {
            return true;
        }
        List mutableList = CollectionsKt.toMutableList((Collection) list);
        mutableList.add(i + 1, mutableList.remove(i));
        ReorderableRow$save(reorderableRowsState, mutableList);
        return true;
    }

    private static final float ReorderableRow$lambda$8(State<Float> state) {
        return state.getValue().floatValue();
    }
}
