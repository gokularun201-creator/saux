package com.wangzan101.mika.ui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.window.layout.FoldingFeature;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AdaptiveWindow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a*\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0002\u0010\f\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\r²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002"}, d2 = {"LocalAdaptiveLayout", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/wangzan101/mika/ui/AdaptiveLayout;", "getLocalAdaptiveLayout", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "AdaptiveWindow", "", NotificationCompat.CATEGORY_NAVIGATION, "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_release", "folds", "", "Landroidx/window/layout/FoldingFeature;", "origin", "Landroidx/compose/ui/geometry/Offset;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdaptiveWindowKt {
    private static final ProvidableCompositionLocal<AdaptiveLayout> LocalAdaptiveLayout = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.wangzan101.mika.ui.AdaptiveWindowKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdaptiveWindowKt.LocalAdaptiveLayout$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdaptiveWindow$lambda$10(boolean z, Function2 function2, int i, int i2, Composer composer, int i3) {
        AdaptiveWindow(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdaptiveLayout LocalAdaptiveLayout$lambda$0() {
        return new AdaptiveLayout(new PaneBounds(0.0f, 0.0f, 0.0f, 0.0f), 0.0f, 0.0f, false, 14, null);
    }

    public static final ProvidableCompositionLocal<AdaptiveLayout> getLocalAdaptiveLayout() {
        return LocalAdaptiveLayout;
    }

    public static final void AdaptiveWindow(boolean z, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        boolean z2;
        int i3;
        final boolean z3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1419650916);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (composerStartRestartGroup.changed(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z2;
        } else {
            z3 = i4 != 0 ? false : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1419650916, i3, -1, "com.wangzan101.mika.ui.AdaptiveWindow (AdaptiveWindow.kt:43)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Activity activityFindActivity = BrowserScreenKt.findActivity((Context) objConsume);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Lifecycle lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChanged = composerStartRestartGroup.changed(activityFindActivity) | composerStartRestartGroup.changed(lifecycle);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(activityFindActivity) | composerStartRestartGroup.changedInstance(lifecycle) | composerStartRestartGroup.changed(mutableState);
            AdaptiveWindowKt$AdaptiveWindow$1$1 adaptiveWindowKt$AdaptiveWindow$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || adaptiveWindowKt$AdaptiveWindow$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                adaptiveWindowKt$AdaptiveWindow$1$1RememberedValue = new AdaptiveWindowKt$AdaptiveWindow$1$1(activityFindActivity, lifecycle, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(adaptiveWindowKt$AdaptiveWindow$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(activityFindActivity, lifecycle, (Function2) adaptiveWindowKt$AdaptiveWindow$1$1RememberedValue, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m3590boximpl(Offset.INSTANCE.m3617getZeroF1C5BW0()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Density density = (Density) objConsume3;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localLayoutDirection);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LayoutDirection layoutDirection = (LayoutDirection) objConsume4;
            final WindowInsets windowInsetsUnion = WindowInsetsKt.union(WindowInsets_androidKt.getSystemBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6), WindowInsets_androidKt.getDisplayCutout(WindowInsets.INSTANCE, composerStartRestartGroup, 6));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.ui.AdaptiveWindowKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdaptiveWindowKt.AdaptiveWindow$lambda$9$lambda$8(mutableState2, (LayoutCoordinates) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifierFillMaxSize$default, (Function1) objRememberedValue3);
            final boolean z4 = z3;
            BoxWithConstraintsKt.BoxWithConstraints(modifierOnGloballyPositioned, null, false, ComposableLambdaKt.rememberComposableLambda(1891751666, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.AdaptiveWindowKt.AdaptiveWindow.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer2, Integer num) {
                    invoke(boxWithConstraintsScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer2, int i5) {
                    int i6;
                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((i5 & 6) == 0) {
                        i6 = i5 | (composer2.changed(BoxWithConstraints) ? 4 : 2);
                    } else {
                        i6 = i5;
                    }
                    if ((i6 & 19) == 18 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1891751666, i6, -1, "com.wangzan101.mika.ui.AdaptiveWindow.<anonymous> (AdaptiveWindow.kt:61)");
                    }
                    int left = windowInsetsUnion.getLeft(density, layoutDirection);
                    int top = windowInsetsUnion.getTop(density);
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((Constraints.m6255getMaxWidthimpl(BoxWithConstraints.mo590getConstraintsmsEJaDk()) - left) - windowInsetsUnion.getRight(density, layoutDirection), 0);
                    int iCoerceAtLeast2 = RangesKt.coerceAtLeast((Constraints.m6254getMaxHeightimpl(BoxWithConstraints.mo590getConstraintsmsEJaDk()) - top) - windowInsetsUnion.getBottom(density), 0);
                    float density2 = density.getDensity();
                    List listAdaptiveWindow$lambda$2 = AdaptiveWindowKt.AdaptiveWindow$lambda$2(mutableState);
                    MutableState<Offset> mutableState3 = mutableState2;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listAdaptiveWindow$lambda$2, 10));
                    Iterator it = listAdaptiveWindow$lambda$2.iterator();
                    while (it.hasNext()) {
                        FoldingFeature foldingFeature = (FoldingFeature) it.next();
                        Rect bounds = foldingFeature.getBounds();
                        float f = left;
                        Iterator it2 = it;
                        float f2 = top;
                        arrayList.add(new FoldObstacle(new PaneBounds(((bounds.left - Offset.m3601getXimpl(AdaptiveWindowKt.AdaptiveWindow$lambda$6(mutableState3))) - f) / density2, ((bounds.top - Offset.m3602getYimpl(AdaptiveWindowKt.AdaptiveWindow$lambda$6(mutableState3))) - f2) / density2, ((bounds.right - Offset.m3601getXimpl(AdaptiveWindowKt.AdaptiveWindow$lambda$6(mutableState3))) - f) / density2, ((bounds.bottom - Offset.m3602getYimpl(AdaptiveWindowKt.AdaptiveWindow$lambda$6(mutableState3))) - f2) / density2), Intrinsics.areEqual(foldingFeature.getOrientation(), FoldingFeature.Orientation.VERTICAL)));
                        it = it2;
                        left = left;
                        top = top;
                    }
                    float f3 = iCoerceAtLeast / density2;
                    float f4 = iCoerceAtLeast2 / density2;
                    AdaptiveLayout adaptiveLayout = AdaptiveLayoutKt.adaptiveLayout(f3, f4, arrayList, z4);
                    PaneBounds content2 = adaptiveLayout.getContent();
                    float fM6302constructorimpl = Dp.m6302constructorimpl(RangesKt.coerceAtLeast(f3 - content2.getRight(), 0.0f));
                    float fM6302constructorimpl2 = Dp.m6302constructorimpl(RangesKt.coerceAtLeast(f4 - content2.getBottom(), 0.0f));
                    composer2.startReplaceGroup(1202218305);
                    Modifier.Companion companionClipToBounds = (adaptiveLayout.getHasNavigation() || !Intrinsics.areEqual(content2, new PaneBounds(0.0f, 0.0f, f3, f4))) ? ClipKt.clipToBounds(WindowInsetsPaddingKt.consumeWindowInsets(PaddingKt.m681absolutePaddingqDBjuR0(WindowInsetsPaddingKt.windowInsetsPadding(BackgroundKt.m238backgroundbw27NRU$default(Modifier.INSTANCE, MikaTheme.INSTANCE.getColors(composer2, 6).getBg(), null, 2, null), windowInsetsUnion), Dp.m6302constructorimpl(content2.getLeft()), Dp.m6302constructorimpl(content2.getTop()), fM6302constructorimpl, fM6302constructorimpl2), PaddingKt.m680PaddingValuesa9UjIt4$default(0.0f, Dp.m6302constructorimpl(content2.getTop()), 0.0f, fM6302constructorimpl2, 5, null))) : Modifier.INSTANCE;
                    composer2.endReplaceGroup();
                    Modifier modifierThen = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null).then(companionClipToBounds);
                    final Function2<Composer, Integer, Unit> function2 = content;
                    ComposerKt.sourceInformationMarkerStart(composer2, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierThen);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM3335constructorimpl = Updater.m3335constructorimpl(composer2);
                    Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    CompositionLocalKt.CompositionLocalProvider(AdaptiveWindowKt.getLocalAdaptiveLayout().provides(adaptiveLayout), ComposableLambdaKt.rememberComposableLambda(1116559032, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.AdaptiveWindowKt$AdaptiveWindow$3$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i7) {
                            if ((i7 & 3) == 2 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1116559032, i7, -1, "com.wangzan101.mika.ui.AdaptiveWindow.<anonymous>.<anonymous>.<anonymous> (AdaptiveWindow.kt:85)");
                            }
                            function2.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.AdaptiveWindowKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdaptiveWindowKt.AdaptiveWindow$lambda$10(z3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<FoldingFeature> AdaptiveWindow$lambda$2(MutableState<List<FoldingFeature>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long AdaptiveWindow$lambda$6(MutableState<Offset> mutableState) {
        return mutableState.getValue().getPackedValue();
    }

    private static final void AdaptiveWindow$lambda$7(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m3590boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdaptiveWindow$lambda$9$lambda$8(MutableState mutableState, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AdaptiveWindow$lambda$7(mutableState, LayoutCoordinatesKt.positionInWindow(it));
        return Unit.INSTANCE;
    }
}
