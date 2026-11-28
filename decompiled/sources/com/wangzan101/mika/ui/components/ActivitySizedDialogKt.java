package com.wangzan101.mika.ui.components;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ActivitySizedDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a>\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"ActivitySizedDialog", "", "onDismiss", "Lkotlin/Function0;", "dismissOnClickOutside", "", "content", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "app_release", "insets", "Landroid/graphics/Insets;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ActivitySizedDialogKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActivitySizedDialog$lambda$4(Function0 function0, boolean z, Function3 function3, int i, int i2, Composer composer, int i3) {
        ActivitySizedDialog(function0, z, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:56:0x0194  */
    /* JADX WARN: Code duplicated, block: B:60:0x019f  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public static final void ActivitySizedDialog(final Function0<Unit> onDismiss, boolean z, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        WindowManager windowManager;
        Density density;
        LayoutDirection layoutDirection;
        Rect bounds;
        Insets insetsIgnoringVisibility;
        Object objRememberedValue;
        final boolean z4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(-58808729);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(onDismiss) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(content)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-58808729, i3, -1, "com.wangzan101.mika.ui.components.ActivitySizedDialog (ActivitySizedDialog.kt:35)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                windowManager = (WindowManager) ((Context) objConsume).getSystemService(WindowManager.class);
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (Density) objConsume2;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localLayoutDirection);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (LayoutDirection) objConsume3;
                composerStartRestartGroup.startReplaceGroup(-680597261);
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                    Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                    bounds = currentWindowMetrics.getBounds();
                    Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                    insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                    Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                } else {
                    Point point = new Point();
                    windowManager.getDefaultDisplay().getRealSize(point);
                    Rect rect = new Rect(0, 0, point.x, point.y);
                    androidx.compose.foundation.layout.WindowInsets systemBars = WindowInsets_androidKt.getSystemBars(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                    Insets insetsOf = Insets.of(systemBars.getLeft(density, layoutDirection), systemBars.getTop(density), systemBars.getRight(density, layoutDirection), systemBars.getBottom(density));
                    Intrinsics.checkNotNullExpressionValue(insetsOf, "of(...)");
                    bounds = rect;
                    insetsIgnoringVisibility = insetsOf;
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(insetsIgnoringVisibility, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, z3, null, false, false, 5, null), ComposableLambdaKt.rememberComposableLambda(700958704, true, new AnonymousClass1(content, bounds, insetsIgnoringVisibility, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 384, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z4 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                z4 = z2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ActivitySizedDialogKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ActivitySizedDialogKt.ActivitySizedDialog$lambda$4(onDismiss, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(content)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) == 146) {
            if (i5 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-58808729, i3, -1, "com.wangzan101.mika.ui.components.ActivitySizedDialog (ActivitySizedDialog.kt:35)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            windowManager = (WindowManager) ((Context) objConsume4).getSystemService(WindowManager.class);
            ProvidableCompositionLocal<Density> localDensity2 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume5 = composerStartRestartGroup.consume(localDensity2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume5;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localLayoutDirection2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume6;
            composerStartRestartGroup.startReplaceGroup(-680597261);
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics2, "getCurrentWindowMetrics(...)");
                bounds = currentWindowMetrics2.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                insetsIgnoringVisibility = currentWindowMetrics2.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            } else {
                Point point2 = new Point();
                windowManager.getDefaultDisplay().getRealSize(point2);
                Rect rect2 = new Rect(0, 0, point2.x, point2.y);
                androidx.compose.foundation.layout.WindowInsets systemBars2 = WindowInsets_androidKt.getSystemBars(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                Insets insetsOf2 = Insets.of(systemBars2.getLeft(density, layoutDirection), systemBars2.getTop(density), systemBars2.getRight(density, layoutDirection), systemBars2.getBottom(density));
                Intrinsics.checkNotNullExpressionValue(insetsOf2, "of(...)");
                bounds = rect2;
                insetsIgnoringVisibility = insetsOf2;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(insetsIgnoringVisibility, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, z3, null, false, false, 5, null), ComposableLambdaKt.rememberComposableLambda(700958704, true, new AnonymousClass1(content, bounds, insetsIgnoringVisibility, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        } else {
            if (i5 != 0) {
                z3 = true;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-58808729, i3, -1, "com.wangzan101.mika.ui.components.ActivitySizedDialog (ActivitySizedDialog.kt:35)");
            }
            ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            windowManager = (WindowManager) ((Context) objConsume7).getSystemService(WindowManager.class);
            ProvidableCompositionLocal<Density> localDensity3 = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localDensity3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (Density) objConsume8;
            ProvidableCompositionLocal<LayoutDirection> localLayoutDirection3 = CompositionLocalsKt.getLocalLayoutDirection();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume9 = composerStartRestartGroup.consume(localLayoutDirection3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (LayoutDirection) objConsume9;
            composerStartRestartGroup.startReplaceGroup(-680597261);
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics3 = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics3, "getCurrentWindowMetrics(...)");
                bounds = currentWindowMetrics3.getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                insetsIgnoringVisibility = currentWindowMetrics3.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            } else {
                Point point3 = new Point();
                windowManager.getDefaultDisplay().getRealSize(point3);
                Rect rect3 = new Rect(0, 0, point3.x, point3.y);
                androidx.compose.foundation.layout.WindowInsets systemBars3 = WindowInsets_androidKt.getSystemBars(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composerStartRestartGroup, 6);
                Insets insetsOf3 = Insets.of(systemBars3.getLeft(density, layoutDirection), systemBars3.getTop(density), systemBars3.getRight(density, layoutDirection), systemBars3.getBottom(density));
                Intrinsics.checkNotNullExpressionValue(insetsOf3, "of(...)");
                bounds = rect3;
                insetsIgnoringVisibility = insetsOf3;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(insetsIgnoringVisibility, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, z3, null, false, false, 5, null), ComposableLambdaKt.rememberComposableLambda(700958704, true, new AnonymousClass1(content, bounds, insetsIgnoringVisibility, (MutableState) objRememberedValue), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 14) | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z4 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.ui.components.ActivitySizedDialogKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ActivitySizedDialogKt.ActivitySizedDialog$lambda$4(onDismiss, z4, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Insets ActivitySizedDialog$lambda$2(MutableState<Insets> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.ui.components.ActivitySizedDialogKt$ActivitySizedDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActivitySizedDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Rect $bounds;
        final /* synthetic */ Function3<Modifier, Composer, Integer, Unit> $content;
        final /* synthetic */ MutableState<Insets> $insets$delegate;
        final /* synthetic */ Insets $system;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, Rect rect, Insets insets, MutableState<Insets> mutableState) {
            this.$content = function3;
            this.$bounds = rect;
            this.$system = insets;
            this.$insets$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700958704, i, -1, "com.wangzan101.mika.ui.components.ActivitySizedDialog.<anonymous> (ActivitySizedDialog.kt:70)");
            }
            Function3<Modifier, Composer, Integer, Unit> function3 = this.$content;
            Modifier.Companion companion = Modifier.INSTANCE;
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$bounds) | composer.changedInstance(this.$system);
            final Rect rect = this.$bounds;
            final Insets insets = this.$system;
            final MutableState<Insets> mutableState = this.$insets$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.ui.components.ActivitySizedDialogKt$ActivitySizedDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ActivitySizedDialogKt.AnonymousClass1.invoke$lambda$1$lambda$0(rect, insets, mutableState, (LayoutCoordinates) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            function3.invoke(PaddingKt.padding(OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) objRememberedValue), WindowInsetsKt.asPaddingValues(WindowInsetsKt.union(WindowInsetsKt.WindowInsets(ActivitySizedDialogKt.ActivitySizedDialog$lambda$2(this.$insets$delegate).left, ActivitySizedDialogKt.ActivitySizedDialog$lambda$2(this.$insets$delegate).top, ActivitySizedDialogKt.ActivitySizedDialog$lambda$2(this.$insets$delegate).right, ActivitySizedDialogKt.ActivitySizedDialog$lambda$2(this.$insets$delegate).bottom), WindowInsets_androidKt.getIme(androidx.compose.foundation.layout.WindowInsets.INSTANCE, composer, 6)), composer, 0)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Rect rect, Insets insets, MutableState mutableState, LayoutCoordinates coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            long jPositionOnScreen = LayoutCoordinatesKt.positionOnScreen(coordinates);
            if (Math.abs(Offset.m3601getXimpl(jPositionOnScreen)) <= Float.MAX_VALUE && Math.abs(Offset.m3602getYimpl(jPositionOnScreen)) <= Float.MAX_VALUE) {
                int iRoundToInt = MathKt.roundToInt(Offset.m3601getXimpl(jPositionOnScreen));
                int iRoundToInt2 = MathKt.roundToInt(Offset.m3602getYimpl(jPositionOnScreen));
                Insets insetsOf = Insets.of(RangesKt.coerceAtLeast((rect.left + insets.left) - iRoundToInt, 0), RangesKt.coerceAtLeast((rect.top + insets.top) - iRoundToInt2, 0), RangesKt.coerceAtLeast(((iRoundToInt + IntSize.m6472getWidthimpl(coordinates.mo5186getSizeYbymL2g())) - rect.right) + insets.right, 0), RangesKt.coerceAtLeast(((iRoundToInt2 + IntSize.m6471getHeightimpl(coordinates.mo5186getSizeYbymL2g())) - rect.bottom) + insets.bottom, 0));
                Intrinsics.checkNotNullExpressionValue(insetsOf, "of(...)");
                ActivitySizedDialogKt.ActivitySizedDialog$lambda$3(mutableState, insetsOf);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ActivitySizedDialog$lambda$3(MutableState<Insets> mutableState, Insets insets) {
        mutableState.setValue(insets);
    }
}
