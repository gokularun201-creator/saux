package com.wangzan101.mika.capsule.ui;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.capsule.CapsuleCardScale;
import com.wangzan101.mika.capsule.CapsuleIdleOpacity;
import com.wangzan101.mika.capsule.CapsuleMode;
import com.wangzan101.mika.capsule.CapsuleTileService;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aw\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"CapsuleScreen", "", "mode", "Lcom/wangzan101/mika/capsule/CapsuleMode;", "onMode", "Lkotlin/Function1;", "onBack", "Lkotlin/Function0;", "idleOpacity", "Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;", "onIdleOpacity", "cardScale", "Lcom/wangzan101/mika/capsule/CapsuleCardScale;", "onCardScale", "(Lcom/wangzan101/mika/capsule/CapsuleMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/capsule/CapsuleIdleOpacity;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/capsule/CapsuleCardScale;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_release", "hideAtEdge", "", "hideFullscreen", "quickSettings"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsuleSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleScreen$lambda$12(CapsuleMode capsuleMode, Function1 function1, Function0 function0, CapsuleIdleOpacity capsuleIdleOpacity, Function1 function2, CapsuleCardScale capsuleCardScale, Function1 function3, int i, int i2, Composer composer, int i3) {
        CapsuleScreen(capsuleMode, function1, function0, capsuleIdleOpacity, function2, capsuleCardScale, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleScreen$lambda$1$lambda$0(CapsuleIdleOpacity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleScreen$lambda$3$lambda$2(CapsuleCardScale it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014b  */
    /* JADX WARN: Code duplicated, block: B:103:0x015a  */
    /* JADX WARN: Code duplicated, block: B:105:0x016a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:111:0x019e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:121:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:124:0x0222  */
    /* JADX WARN: Code duplicated, block: B:127:0x0289  */
    /* JADX WARN: Code duplicated, block: B:131:0x029a  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0114  */
    /* JADX WARN: Code duplicated, block: B:92:0x011b  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:96:0x013a  */
    /* JADX WARN: Code duplicated, block: B:98:0x013e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0147  */
    public static final void CapsuleScreen(final CapsuleMode mode, final Function1<? super CapsuleMode, Unit> onMode, final Function0<Unit> onBack, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        final Function1<? super CapsuleIdleOpacity, Unit> function3;
        int i4;
        int iOrdinal;
        int i5;
        int i6;
        Function1<? super CapsuleCardScale, Unit> function4;
        int i7;
        int i8;
        CapsuleIdleOpacity capsuleIdleOpacity2;
        Function1<? super CapsuleIdleOpacity, Unit> function5;
        CapsuleCardScale capsuleCardScale2;
        Function1<? super CapsuleCardScale, Unit> function6;
        final Context context;
        Object objRememberedValue;
        final FeatureFlags featureFlags;
        boolean zChanged;
        Object objRememberedValue2;
        boolean zChanged2;
        Object objRememberedValue3;
        Object objRememberedValue4;
        Composer composer2;
        final CapsuleIdleOpacity capsuleIdleOpacity3;
        final CapsuleCardScale capsuleCardScale3;
        final Function1<? super CapsuleCardScale, Unit> function7;
        Object objRememberedValue5;
        Object objRememberedValue6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(onMode, "onMode");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-191453651);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mode.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onMode) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changed(capsuleIdleOpacity == null ? -1 : capsuleIdleOpacity.ordinal()) ? 2048 : 1024;
        }
        int i10 = i2 & 16;
        if (i10 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function3 = function1;
                i3 |= composerStartRestartGroup.changedInstance(function3) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (capsuleCardScale == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = capsuleCardScale.ordinal();
                }
                if (composerStartRestartGroup.changed(iOrdinal)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    function4 = function2;
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((599187 & i8) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    if (i9 != 0) {
                        capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
                    } else {
                        capsuleIdleOpacity2 = capsuleIdleOpacity;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function5 = (Function1) objRememberedValue6;
                    } else {
                        function5 = function3;
                    }
                    if (i4 != 0) {
                        capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
                    } else {
                        capsuleCardScale2 = capsuleCardScale;
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceGroup(1849434622);
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        composerStartRestartGroup.endReplaceGroup();
                        function6 = (Function1) objRememberedValue5;
                    } else {
                        function6 = function4;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = FeatureFlags.INSTANCE.get(context);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    featureFlags = (FeatureFlags) objRememberedValue;
                    composerStartRestartGroup.endReplaceGroup();
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged = composerStartRestartGroup.changed(featureFlags);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    final State stateCollectAsState = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
                    composerStartRestartGroup.startReplaceGroup(5004770);
                    zChanged2 = composerStartRestartGroup.changed(featureFlags);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    final State stateCollectAsState2 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    final MutableState mutableState = (MutableState) objRememberedValue4;
                    composerStartRestartGroup.endReplaceGroup();
                    final CapsuleIdleOpacity capsuleIdleOpacity4 = capsuleIdleOpacity2;
                    final Function1<? super CapsuleIdleOpacity, Unit> function8 = function5;
                    final CapsuleCardScale capsuleCardScale4 = capsuleCardScale2;
                    final Function1<? super CapsuleCardScale, Unit> function9 = function6;
                    composer2 = composerStartRestartGroup;
                    PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                        /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ CapsuleMode $mode;
                            final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                                this.$mode = capsuleMode;
                                this.$onMode = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                                function1.invoke(capsuleMode);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                                }
                                EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                                CapsuleMode capsuleMode = this.$mode;
                                final Function1<CapsuleMode, Unit> function1 = this.$onMode;
                                int i2 = 0;
                                for (CapsuleMode capsuleMode2 : entries) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final CapsuleMode capsuleMode3 = capsuleMode2;
                                    String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                                    boolean z = capsuleMode3 == capsuleMode;
                                    composer.startReplaceGroup(-1633490746);
                                    boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                                    Object objRememberedValue = composer.rememberedValue();
                                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                            }
                                        };
                                        composer.updateRememberedValue(objRememberedValue);
                                    }
                                    Function0 function0 = (Function0) objRememberedValue;
                                    composer.endReplaceGroup();
                                    RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                                    i2 = i3;
                                    capsuleMode = capsuleMode;
                                    function1 = function1;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                        /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                            final /* synthetic */ CapsuleMode $mode;
                            final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                            /* JADX WARN: Multi-variable type inference failed */
                            AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                                this.$mode = capsuleMode;
                                this.$idleOpacity = capsuleIdleOpacity;
                                this.$onIdleOpacity = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                                function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                                }
                                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                                CapsuleMode capsuleMode = this.$mode;
                                final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                                final Function1<CapsuleIdleOpacity, Unit> function1 = this.$onIdleOpacity;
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
                                ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                                String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                                composer.startReplaceGroup(151681550);
                                long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                        }
                                        RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 8164);
                                float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                                boolean z = capsuleMode != CapsuleMode.Off;
                                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                                composer.startReplaceGroup(5004770);
                                boolean zChanged = composer.changed(function1);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ CapsuleCardScale $cardScale;
                            final /* synthetic */ CapsuleMode $mode;
                            final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                            /* JADX WARN: Multi-variable type inference failed */
                            C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                                this.$mode = capsuleMode;
                                this.$cardScale = capsuleCardScale;
                                this.$onCardScale = function1;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                                function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                                }
                                Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                                CapsuleMode capsuleMode = this.$mode;
                                final CapsuleCardScale capsuleCardScale = this.$cardScale;
                                final Function1<CapsuleCardScale, Unit> function1 = this.$onCardScale;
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
                                ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                                String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                                composer.startReplaceGroup(799908911);
                                long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                                composer.endReplaceGroup();
                                RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                        }
                                        RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 8164);
                                float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                                boolean z = capsuleMode != CapsuleMode.Off;
                                Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                                composer.startReplaceGroup(5004770);
                                boolean zChanged = composer.changed(function1);
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                        /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                            final /* synthetic */ Context $context;
                            final /* synthetic */ FeatureFlags $flags;
                            final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                            final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                            final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                            AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                                this.$flags = featureFlags;
                                this.$hideAtEdge$delegate = state;
                                this.$hideFullscreen$delegate = state2;
                                this.$context = context;
                                this.$quickSettings$delegate = mutableState;
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                                invoke(columnScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                                featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                                featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                                return Unit.INSTANCE;
                            }

                            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                                if ((i & 17) == 16 && composer.getSkipping()) {
                                    composer.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                                }
                                ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                                String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                                final FeatureFlags featureFlags = this.$flags;
                                final State<Boolean> state = this.$hideAtEdge$delegate;
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                composer.endReplaceGroup();
                                final FeatureFlags featureFlags2 = this.$flags;
                                final State<Boolean> state2 = this.$hideAtEdge$delegate;
                                RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                        }
                                        boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                        FeatureFlags featureFlags3 = featureFlags2;
                                        composer2.startReplaceGroup(5004770);
                                        boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                        CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                        if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                            capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                            composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                        }
                                        composer2.endReplaceGroup();
                                        ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 3078, 3072, 7668);
                                ImageVector screens = MikaIcons.INSTANCE.getScreens();
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                                final FeatureFlags featureFlags3 = this.$flags;
                                final State<Boolean> state3 = this.$hideFullscreen$delegate;
                                Object objRememberedValue2 = composer.rememberedValue();
                                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue2);
                                }
                                composer.endReplaceGroup();
                                final FeatureFlags featureFlags4 = this.$flags;
                                final State<Boolean> state4 = this.$hideFullscreen$delegate;
                                RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                        }
                                        boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                        FeatureFlags featureFlags5 = featureFlags4;
                                        composer2.startReplaceGroup(5004770);
                                        boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                        CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                        if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                            capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                            composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                        }
                                        composer2.endReplaceGroup();
                                        ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7676);
                                ImageVector apps = MikaIcons.INSTANCE.getApps();
                                String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                                composer.startReplaceGroup(-1633490746);
                                boolean zChangedInstance3 = composer.changedInstance(this.$context);
                                final MutableState<Boolean> mutableState = this.$quickSettings$delegate;
                                final Context context = this.$context;
                                Object objRememberedValue3 = composer.rememberedValue();
                                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue3);
                                }
                                composer.endReplaceGroup();
                                final Context context2 = this.$context;
                                final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                                RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                        invoke(rowScope, composer2, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                        if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                            composer2.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                        }
                                        boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                        composer2.startReplaceGroup(-1633490746);
                                        boolean zChangedInstance4 = composer2.changedInstance(context2);
                                        Context context3 = context2;
                                        MutableState<Boolean> mutableState3 = mutableState2;
                                        CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                        if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                            capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                            composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                        }
                                        composer2.endReplaceGroup();
                                        ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer, 54), composer, 6, 3072, 7676);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                                CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                                return Unit.INSTANCE;
                            }
                        }

                        public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                            if ((i11 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                            }
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                            RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity4, function8), composer3, 54), composer3, 48, 1);
                            RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale4, function9), composer3, 54), composer3, 48, 1);
                            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState, stateCollectAsState2, context, mutableState), composer3, 54), composer3, 48, 1);
                            RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                            RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    capsuleIdleOpacity3 = capsuleIdleOpacity2;
                    function3 = function5;
                    capsuleCardScale3 = capsuleCardScale2;
                    function7 = function6;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    capsuleIdleOpacity3 = capsuleIdleOpacity;
                    capsuleCardScale3 = capsuleCardScale;
                    function7 = function4;
                    composer2 = composerStartRestartGroup;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CapsuleSettingsScreenKt.CapsuleScreen$lambda$12(mode, onMode, onBack, capsuleIdleOpacity3, function3, capsuleCardScale3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            function4 = function2;
            i8 = i3;
            if ((599187 & i8) == 599186) {
                if (i9 != 0) {
                    capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
                } else {
                    capsuleIdleOpacity2 = capsuleIdleOpacity;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue6;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
                } else {
                    capsuleCardScale2 = capsuleCardScale;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue5;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume2;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = FeatureFlags.INSTANCE.get(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                featureFlags = (FeatureFlags) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState3 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState4 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState<Boolean> mutableState2 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                final CapsuleIdleOpacity capsuleIdleOpacity5 = capsuleIdleOpacity2;
                final Function1<? super CapsuleIdleOpacity, Unit> function10 = function5;
                final CapsuleCardScale capsuleCardScale5 = capsuleCardScale2;
                final Function1<? super CapsuleCardScale, Unit> function11 = function6;
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$onMode = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                            function1.invoke(capsuleMode);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                            }
                            EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                            CapsuleMode capsuleMode = this.$mode;
                            final Function1 function1 = this.$onMode;
                            int i2 = 0;
                            for (CapsuleMode capsuleMode2 : entries) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CapsuleMode capsuleMode3 = capsuleMode2;
                                String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                                boolean z = capsuleMode3 == capsuleMode;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                                i2 = i3;
                                capsuleMode = capsuleMode;
                                function1 = function1;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$idleOpacity = capsuleIdleOpacity;
                            this.$onIdleOpacity = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                            final Function1 function1 = this.$onIdleOpacity;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                            composer.startReplaceGroup(151681550);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                    }
                                    RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleCardScale $cardScale;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                        /* JADX WARN: Multi-variable type inference failed */
                        C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$cardScale = capsuleCardScale;
                            this.$onCardScale = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleCardScale capsuleCardScale = this.$cardScale;
                            final Function1 function1 = this.$onCardScale;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                            composer.startReplaceGroup(799908911);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                    }
                                    RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ FeatureFlags $flags;
                        final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                        final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                        final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                        AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                            this.$flags = featureFlags;
                            this.$hideAtEdge$delegate = state;
                            this.$hideFullscreen$delegate = state2;
                            this.$context = context;
                            this.$quickSettings$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                            }
                            ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                            final FeatureFlags featureFlags = this.$flags;
                            final State state = this.$hideAtEdge$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags2 = this.$flags;
                            final State<Boolean> state2 = this.$hideAtEdge$delegate;
                            RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                    }
                                    boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                    FeatureFlags featureFlags3 = featureFlags2;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            ImageVector screens = MikaIcons.INSTANCE.getScreens();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                            final FeatureFlags featureFlags3 = this.$flags;
                            final State state3 = this.$hideFullscreen$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags4 = this.$flags;
                            final State<Boolean> state4 = this.$hideFullscreen$delegate;
                            RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                    }
                                    boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                    FeatureFlags featureFlags5 = featureFlags4;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            ImageVector apps = MikaIcons.INSTANCE.getApps();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance3 = composer.changedInstance(this.$context);
                            final MutableState mutableState = this.$quickSettings$delegate;
                            final Context context = this.$context;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            final Context context2 = this.$context;
                            final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                            RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                    }
                                    boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                    composer2.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance4 = composer2.changedInstance(context2);
                                    Context context3 = context2;
                                    MutableState<Boolean> mutableState3 = mutableState2;
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                            CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i11 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity5, function10), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale5, function11), composer3, 54), composer3, 48, 1);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState3, stateCollectAsState4, context, mutableState2), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                capsuleIdleOpacity3 = capsuleIdleOpacity2;
                function3 = function5;
                capsuleCardScale3 = capsuleCardScale2;
                function7 = function6;
            } else {
                if (i9 != 0) {
                    capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
                } else {
                    capsuleIdleOpacity2 = capsuleIdleOpacity;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue6;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
                } else {
                    capsuleCardScale2 = capsuleCardScale;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue5;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = FeatureFlags.INSTANCE.get(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                featureFlags = (FeatureFlags) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState5 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState6 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState<Boolean> mutableState3 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                final CapsuleIdleOpacity capsuleIdleOpacity6 = capsuleIdleOpacity2;
                final Function1<? super CapsuleIdleOpacity, Unit> function12 = function5;
                final CapsuleCardScale capsuleCardScale6 = capsuleCardScale2;
                final Function1<? super CapsuleCardScale, Unit> function13 = function6;
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$onMode = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                            function1.invoke(capsuleMode);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                            }
                            EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                            CapsuleMode capsuleMode = this.$mode;
                            final Function1 function1 = this.$onMode;
                            int i2 = 0;
                            for (CapsuleMode capsuleMode2 : entries) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CapsuleMode capsuleMode3 = capsuleMode2;
                                String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                                boolean z = capsuleMode3 == capsuleMode;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                                i2 = i3;
                                capsuleMode = capsuleMode;
                                function1 = function1;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$idleOpacity = capsuleIdleOpacity;
                            this.$onIdleOpacity = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                            final Function1 function1 = this.$onIdleOpacity;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                            composer.startReplaceGroup(151681550);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                    }
                                    RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleCardScale $cardScale;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                        /* JADX WARN: Multi-variable type inference failed */
                        C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$cardScale = capsuleCardScale;
                            this.$onCardScale = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleCardScale capsuleCardScale = this.$cardScale;
                            final Function1 function1 = this.$onCardScale;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                            composer.startReplaceGroup(799908911);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                    }
                                    RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ FeatureFlags $flags;
                        final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                        final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                        final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                        AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                            this.$flags = featureFlags;
                            this.$hideAtEdge$delegate = state;
                            this.$hideFullscreen$delegate = state2;
                            this.$context = context;
                            this.$quickSettings$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                            }
                            ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                            final FeatureFlags featureFlags = this.$flags;
                            final State state = this.$hideAtEdge$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags2 = this.$flags;
                            final State<Boolean> state2 = this.$hideAtEdge$delegate;
                            RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                    }
                                    boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                    FeatureFlags featureFlags3 = featureFlags2;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            ImageVector screens = MikaIcons.INSTANCE.getScreens();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                            final FeatureFlags featureFlags3 = this.$flags;
                            final State state3 = this.$hideFullscreen$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags4 = this.$flags;
                            final State<Boolean> state4 = this.$hideFullscreen$delegate;
                            RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                    }
                                    boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                    FeatureFlags featureFlags5 = featureFlags4;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            ImageVector apps = MikaIcons.INSTANCE.getApps();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance3 = composer.changedInstance(this.$context);
                            final MutableState mutableState = this.$quickSettings$delegate;
                            final Context context = this.$context;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            final Context context2 = this.$context;
                            final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                            RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                    }
                                    boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                    composer2.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance4 = composer2.changedInstance(context2);
                                    Context context3 = context2;
                                    MutableState<Boolean> mutableState3 = mutableState2;
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                            CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i11 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity6, function12), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale6, function13), composer3, 54), composer3, 48, 1);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState5, stateCollectAsState6, context, mutableState3), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                capsuleIdleOpacity3 = capsuleIdleOpacity2;
                function3 = function5;
                capsuleCardScale3 = capsuleCardScale2;
                function7 = function6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleSettingsScreenKt.CapsuleScreen$lambda$12(mode, onMode, onBack, capsuleIdleOpacity3, function3, capsuleCardScale3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function3 = function1;
        i4 = i2 & 32;
        if (i4 != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (capsuleCardScale == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = capsuleCardScale.ordinal();
            }
            if (composerStartRestartGroup.changed(iOrdinal)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i3 |= i5;
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            if ((1572864 & i) == 0) {
                function4 = function2;
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((599187 & i8) == 599186) {
                if (i9 != 0) {
                    capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
                } else {
                    capsuleIdleOpacity2 = capsuleIdleOpacity;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue6;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
                } else {
                    capsuleCardScale2 = capsuleCardScale;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue5;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
                }
                ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localContext4);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume4;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = FeatureFlags.INSTANCE.get(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                featureFlags = (FeatureFlags) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState7 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState8 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState<Boolean> mutableState4 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                final CapsuleIdleOpacity capsuleIdleOpacity7 = capsuleIdleOpacity2;
                final Function1<? super CapsuleIdleOpacity, Unit> function14 = function5;
                final CapsuleCardScale capsuleCardScale7 = capsuleCardScale2;
                final Function1<? super CapsuleCardScale, Unit> function15 = function6;
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$onMode = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                            function1.invoke(capsuleMode);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                            }
                            EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                            CapsuleMode capsuleMode = this.$mode;
                            final Function1 function1 = this.$onMode;
                            int i2 = 0;
                            for (CapsuleMode capsuleMode2 : entries) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CapsuleMode capsuleMode3 = capsuleMode2;
                                String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                                boolean z = capsuleMode3 == capsuleMode;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                                i2 = i3;
                                capsuleMode = capsuleMode;
                                function1 = function1;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$idleOpacity = capsuleIdleOpacity;
                            this.$onIdleOpacity = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                            final Function1 function1 = this.$onIdleOpacity;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                            composer.startReplaceGroup(151681550);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                    }
                                    RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleCardScale $cardScale;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                        /* JADX WARN: Multi-variable type inference failed */
                        C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$cardScale = capsuleCardScale;
                            this.$onCardScale = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleCardScale capsuleCardScale = this.$cardScale;
                            final Function1 function1 = this.$onCardScale;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                            composer.startReplaceGroup(799908911);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                    }
                                    RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ FeatureFlags $flags;
                        final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                        final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                        final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                        AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                            this.$flags = featureFlags;
                            this.$hideAtEdge$delegate = state;
                            this.$hideFullscreen$delegate = state2;
                            this.$context = context;
                            this.$quickSettings$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                            }
                            ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                            final FeatureFlags featureFlags = this.$flags;
                            final State state = this.$hideAtEdge$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags2 = this.$flags;
                            final State<Boolean> state2 = this.$hideAtEdge$delegate;
                            RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                    }
                                    boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                    FeatureFlags featureFlags3 = featureFlags2;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            ImageVector screens = MikaIcons.INSTANCE.getScreens();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                            final FeatureFlags featureFlags3 = this.$flags;
                            final State state3 = this.$hideFullscreen$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags4 = this.$flags;
                            final State<Boolean> state4 = this.$hideFullscreen$delegate;
                            RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                    }
                                    boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                    FeatureFlags featureFlags5 = featureFlags4;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            ImageVector apps = MikaIcons.INSTANCE.getApps();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance3 = composer.changedInstance(this.$context);
                            final MutableState mutableState = this.$quickSettings$delegate;
                            final Context context = this.$context;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            final Context context2 = this.$context;
                            final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                            RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                    }
                                    boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                    composer2.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance4 = composer2.changedInstance(context2);
                                    Context context3 = context2;
                                    MutableState<Boolean> mutableState3 = mutableState2;
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                            CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i11 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity7, function14), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale7, function15), composer3, 54), composer3, 48, 1);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState7, stateCollectAsState8, context, mutableState4), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                capsuleIdleOpacity3 = capsuleIdleOpacity2;
                function3 = function5;
                capsuleCardScale3 = capsuleCardScale2;
                function7 = function6;
            } else {
                if (i9 != 0) {
                    capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
                } else {
                    capsuleIdleOpacity2 = capsuleIdleOpacity;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function5 = (Function1) objRememberedValue6;
                } else {
                    function5 = function3;
                }
                if (i4 != 0) {
                    capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
                } else {
                    capsuleCardScale2 = capsuleCardScale;
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceGroup(1849434622);
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    function6 = (Function1) objRememberedValue5;
                } else {
                    function6 = function4;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
                }
                ProvidableCompositionLocal<Context> localContext5 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext5);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = FeatureFlags.INSTANCE.get(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                featureFlags = (FeatureFlags) objRememberedValue;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState9 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(5004770);
                zChanged2 = composerStartRestartGroup.changed(featureFlags);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                final State<Boolean> stateCollectAsState10 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                final MutableState<Boolean> mutableState5 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                final CapsuleIdleOpacity capsuleIdleOpacity8 = capsuleIdleOpacity2;
                final Function1<? super CapsuleIdleOpacity, Unit> function16 = function5;
                final CapsuleCardScale capsuleCardScale8 = capsuleCardScale2;
                final Function1<? super CapsuleCardScale, Unit> function17 = function6;
                composer2 = composerStartRestartGroup;
                PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$onMode = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                            function1.invoke(capsuleMode);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                            }
                            EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                            CapsuleMode capsuleMode = this.$mode;
                            final Function1 function1 = this.$onMode;
                            int i2 = 0;
                            for (CapsuleMode capsuleMode2 : entries) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                final CapsuleMode capsuleMode3 = capsuleMode2;
                                String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                                boolean z = capsuleMode3 == capsuleMode;
                                composer.startReplaceGroup(-1633490746);
                                boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                                Object objRememberedValue = composer.rememberedValue();
                                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                        }
                                    };
                                    composer.updateRememberedValue(objRememberedValue);
                                }
                                Function0 function0 = (Function0) objRememberedValue;
                                composer.endReplaceGroup();
                                RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                                i2 = i3;
                                capsuleMode = capsuleMode;
                                function1 = function1;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                        invoke(columnScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                        /* JADX WARN: Multi-variable type inference failed */
                        AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$idleOpacity = capsuleIdleOpacity;
                            this.$onIdleOpacity = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                            final Function1 function1 = this.$onIdleOpacity;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                            composer.startReplaceGroup(151681550);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                    }
                                    RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ CapsuleCardScale $cardScale;
                        final /* synthetic */ CapsuleMode $mode;
                        final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                        /* JADX WARN: Multi-variable type inference failed */
                        C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                            this.$mode = capsuleMode;
                            this.$cardScale = capsuleCardScale;
                            this.$onCardScale = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                            function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                            }
                            Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                            CapsuleMode capsuleMode = this.$mode;
                            final CapsuleCardScale capsuleCardScale = this.$cardScale;
                            final Function1 function1 = this.$onCardScale;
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
                            ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                            String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                            composer.startReplaceGroup(799908911);
                            long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                            composer.endReplaceGroup();
                            RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                    }
                                    RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 8164);
                            float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                            boolean z = capsuleMode != CapsuleMode.Off;
                            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                            composer.startReplaceGroup(5004770);
                            boolean zChanged = composer.changed(function1);
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                    /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                        final /* synthetic */ Context $context;
                        final /* synthetic */ FeatureFlags $flags;
                        final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                        final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                        final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                        AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                            this.$flags = featureFlags;
                            this.$hideAtEdge$delegate = state;
                            this.$hideFullscreen$delegate = state2;
                            this.$context = context;
                            this.$quickSettings$delegate = mutableState;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                            invoke(columnScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                            featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                            if ((i & 17) == 16 && composer.getSkipping()) {
                                composer.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                            }
                            ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                            String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                            final FeatureFlags featureFlags = this.$flags;
                            final State state = this.$hideAtEdge$delegate;
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags2 = this.$flags;
                            final State<Boolean> state2 = this.$hideAtEdge$delegate;
                            RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                    }
                                    boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                    FeatureFlags featureFlags3 = featureFlags2;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 3078, 3072, 7668);
                            ImageVector screens = MikaIcons.INSTANCE.getScreens();
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                            final FeatureFlags featureFlags3 = this.$flags;
                            final State state3 = this.$hideFullscreen$delegate;
                            Object objRememberedValue2 = composer.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue2);
                            }
                            composer.endReplaceGroup();
                            final FeatureFlags featureFlags4 = this.$flags;
                            final State<Boolean> state4 = this.$hideFullscreen$delegate;
                            RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                    }
                                    boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                    FeatureFlags featureFlags5 = featureFlags4;
                                    composer2.startReplaceGroup(5004770);
                                    boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            ImageVector apps = MikaIcons.INSTANCE.getApps();
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                            composer.startReplaceGroup(-1633490746);
                            boolean zChangedInstance3 = composer.changedInstance(this.$context);
                            final MutableState mutableState = this.$quickSettings$delegate;
                            final Context context = this.$context;
                            Object objRememberedValue3 = composer.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue3);
                            }
                            composer.endReplaceGroup();
                            final Context context2 = this.$context;
                            final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                            RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                    invoke(rowScope, composer2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                    }
                                    boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                    composer2.startReplaceGroup(-1633490746);
                                    boolean zChangedInstance4 = composer2.changedInstance(context2);
                                    Context context3 = context2;
                                    MutableState<Boolean> mutableState3 = mutableState2;
                                    CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                    if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                        capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                        composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                    }
                                    composer2.endReplaceGroup();
                                    ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer, 54), composer, 6, 3072, 7676);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                            CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                            return Unit.INSTANCE;
                        }
                    }

                    public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                        Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                        if ((i11 & 17) == 16 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                        }
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity8, function16), composer3, 54), composer3, 48, 1);
                        RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale8, function17), composer3, 54), composer3, 48, 1);
                        SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState9, stateCollectAsState10, context, mutableState5), composer3, 54), composer3, 48, 1);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                        RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                capsuleIdleOpacity3 = capsuleIdleOpacity2;
                function3 = function5;
                capsuleCardScale3 = capsuleCardScale2;
                function7 = function6;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CapsuleSettingsScreenKt.CapsuleScreen$lambda$12(mode, onMode, onBack, capsuleIdleOpacity3, function3, capsuleCardScale3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        function4 = function2;
        i8 = i3;
        if ((599187 & i8) == 599186) {
            if (i9 != 0) {
                capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
            } else {
                capsuleIdleOpacity2 = capsuleIdleOpacity;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue6;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
            } else {
                capsuleCardScale2 = capsuleCardScale;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue5;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
            }
            ProvidableCompositionLocal<Context> localContext6 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume6 = composerStartRestartGroup.consume(localContext6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume6;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = FeatureFlags.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            featureFlags = (FeatureFlags) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(featureFlags);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State<Boolean> stateCollectAsState11 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(featureFlags);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State<Boolean> stateCollectAsState12 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState<Boolean> mutableState6 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            final CapsuleIdleOpacity capsuleIdleOpacity9 = capsuleIdleOpacity2;
            final Function1<? super CapsuleIdleOpacity, Unit> function18 = function5;
            final CapsuleCardScale capsuleCardScale9 = capsuleCardScale2;
            final Function1<? super CapsuleCardScale, Unit> function19 = function6;
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$onMode = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                        function1.invoke(capsuleMode);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                        }
                        EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                        CapsuleMode capsuleMode = this.$mode;
                        final Function1 function1 = this.$onMode;
                        int i2 = 0;
                        for (CapsuleMode capsuleMode2 : entries) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final CapsuleMode capsuleMode3 = capsuleMode2;
                            String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                            boolean z = capsuleMode3 == capsuleMode;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                            i2 = i3;
                            capsuleMode = capsuleMode;
                            function1 = function1;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$idleOpacity = capsuleIdleOpacity;
                        this.$onIdleOpacity = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                        function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                        }
                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                        CapsuleMode capsuleMode = this.$mode;
                        final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                        final Function1 function1 = this.$onIdleOpacity;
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
                        ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                        String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                        composer.startReplaceGroup(151681550);
                        long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                }
                                RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 8164);
                        float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                        boolean z = capsuleMode != CapsuleMode.Off;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(function1);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleCardScale $cardScale;
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$cardScale = capsuleCardScale;
                        this.$onCardScale = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                        function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                        }
                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                        CapsuleMode capsuleMode = this.$mode;
                        final CapsuleCardScale capsuleCardScale = this.$cardScale;
                        final Function1 function1 = this.$onCardScale;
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
                        ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                        String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                        composer.startReplaceGroup(799908911);
                        long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                }
                                RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 8164);
                        float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                        boolean z = capsuleMode != CapsuleMode.Off;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(function1);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ FeatureFlags $flags;
                    final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                    final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                    final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                    AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                        this.$flags = featureFlags;
                        this.$hideAtEdge$delegate = state;
                        this.$hideFullscreen$delegate = state2;
                        this.$context = context;
                        this.$quickSettings$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                        featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                        featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                        }
                        ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                        final FeatureFlags featureFlags = this.$flags;
                        final State state = this.$hideAtEdge$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final FeatureFlags featureFlags2 = this.$flags;
                        final State<Boolean> state2 = this.$hideAtEdge$delegate;
                        RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                }
                                boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                FeatureFlags featureFlags3 = featureFlags2;
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7668);
                        ImageVector screens = MikaIcons.INSTANCE.getScreens();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                        final FeatureFlags featureFlags3 = this.$flags;
                        final State state3 = this.$hideFullscreen$delegate;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        final FeatureFlags featureFlags4 = this.$flags;
                        final State<Boolean> state4 = this.$hideFullscreen$delegate;
                        RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                }
                                boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                FeatureFlags featureFlags5 = featureFlags4;
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7676);
                        ImageVector apps = MikaIcons.INSTANCE.getApps();
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance3 = composer.changedInstance(this.$context);
                        final MutableState mutableState = this.$quickSettings$delegate;
                        final Context context = this.$context;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        final Context context2 = this.$context;
                        final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                        RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                }
                                boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                composer2.startReplaceGroup(-1633490746);
                                boolean zChangedInstance4 = composer2.changedInstance(context2);
                                Context context3 = context2;
                                MutableState<Boolean> mutableState3 = mutableState2;
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7676);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                        CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i11 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity9, function18), composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale9, function19), composer3, 54), composer3, 48, 1);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState11, stateCollectAsState12, context, mutableState6), composer3, 54), composer3, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                    RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            capsuleIdleOpacity3 = capsuleIdleOpacity2;
            function3 = function5;
            capsuleCardScale3 = capsuleCardScale2;
            function7 = function6;
        } else {
            if (i9 != 0) {
                capsuleIdleOpacity2 = CapsuleIdleOpacity.INSTANCE.getDEFAULT();
            } else {
                capsuleIdleOpacity2 = capsuleIdleOpacity;
            }
            if (i10 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleSettingsScreenKt.CapsuleScreen$lambda$1$lambda$0((CapsuleIdleOpacity) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceGroup();
                function5 = (Function1) objRememberedValue6;
            } else {
                function5 = function3;
            }
            if (i4 != 0) {
                capsuleCardScale2 = CapsuleCardScale.INSTANCE.getDEFAULT();
            } else {
                capsuleCardScale2 = capsuleCardScale;
            }
            if (i6 != 0) {
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CapsuleSettingsScreenKt.CapsuleScreen$lambda$3$lambda$2((CapsuleCardScale) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                composerStartRestartGroup.endReplaceGroup();
                function6 = (Function1) objRememberedValue5;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-191453651, i8, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen (CapsuleSettingsScreen.kt:79)");
            }
            ProvidableCompositionLocal<Context> localContext7 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext7);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = FeatureFlags.INSTANCE.get(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            featureFlags = (FeatureFlags) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged = composerStartRestartGroup.changed(featureFlags);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = featureFlags.capsuleHideAtEdgeChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State<Boolean> stateCollectAsState13 = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, Boolean.valueOf(featureFlags.capsuleHideAtEdge()), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            zChanged2 = composerStartRestartGroup.changed(featureFlags);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = featureFlags.capsuleHideFullscreenChanges();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            final State<Boolean> stateCollectAsState14 = SnapshotStateKt.collectAsState((Flow) objRememberedValue3, Boolean.valueOf(featureFlags.capsuleHideFullscreen()), null, composerStartRestartGroup, 0, 2);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(CapsuleTileService.INSTANCE.isAvailable(context)), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState<Boolean> mutableState7 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            final CapsuleIdleOpacity capsuleIdleOpacity10 = capsuleIdleOpacity2;
            final Function1<? super CapsuleIdleOpacity, Unit> function110 = function5;
            final CapsuleCardScale capsuleCardScale10 = capsuleCardScale2;
            final Function1<? super CapsuleCardScale, Unit> function111 = function6;
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(CapsuleSettingsCopy.INSTANCE.getTITLE(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(681776564, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleMode, Unit> $onMode;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(CapsuleMode capsuleMode, Function1<? super CapsuleMode, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$onMode = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, CapsuleMode capsuleMode) {
                        function1.invoke(capsuleMode);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1805608007, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:91)");
                        }
                        EnumEntries<CapsuleMode> entries = CapsuleMode.getEntries();
                        CapsuleMode capsuleMode = this.$mode;
                        final Function1 function1 = this.$onMode;
                        int i2 = 0;
                        for (CapsuleMode capsuleMode2 : entries) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final CapsuleMode capsuleMode3 = capsuleMode2;
                            String strLabel = CapsuleSettingsCopy.INSTANCE.label(capsuleMode3);
                            boolean z = capsuleMode3 == capsuleMode;
                            composer.startReplaceGroup(-1633490746);
                            boolean zChanged = composer.changed(function1) | composer.changed(capsuleMode3.ordinal());
                            Object objRememberedValue = composer.rememberedValue();
                            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(function1, capsuleMode3);
                                    }
                                };
                                composer.updateRememberedValue(objRememberedValue);
                            }
                            Function0 function0 = (Function0) objRememberedValue;
                            composer.endReplaceGroup();
                            RowsKt.RadioRow(strLabel, z, function0, CapsuleSettingsCopy.INSTANCE.detail(capsuleMode3), i2 == 0, false, null, null, null, null, null, composer, 0, 0, 2016);
                            i2 = i3;
                            capsuleMode = capsuleMode;
                            function1 = function1;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                    invoke(columnScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleIdleOpacity $idleOpacity;
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleIdleOpacity, Unit> $onIdleOpacity;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass2(CapsuleMode capsuleMode, CapsuleIdleOpacity capsuleIdleOpacity, Function1<? super CapsuleIdleOpacity, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$idleOpacity = capsuleIdleOpacity;
                        this.$onIdleOpacity = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                        function1.invoke(CapsuleIdleOpacity.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleIdleOpacity.getEntries()))));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1568005694, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:100)");
                        }
                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                        CapsuleMode capsuleMode = this.$mode;
                        final CapsuleIdleOpacity capsuleIdleOpacity = this.$idleOpacity;
                        final Function1 function1 = this.$onIdleOpacity;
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
                        ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                        String idle_opacity = CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY();
                        composer.startReplaceGroup(151681550);
                        long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(photo, idle_opacity, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(978272745, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(978272745, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:104)");
                                }
                                RowsKt.RowValue(capsuleIdleOpacity.getPercent() + "%", null, composer2, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 8164);
                        float fIndexOf = CapsuleIdleOpacity.getEntries().indexOf(capsuleIdleOpacity);
                        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                        boolean z = capsuleMode != CapsuleMode.Off;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-idle-opacity");
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(function1);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01893 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ CapsuleCardScale $cardScale;
                    final /* synthetic */ CapsuleMode $mode;
                    final /* synthetic */ Function1<CapsuleCardScale, Unit> $onCardScale;

                    /* JADX WARN: Multi-variable type inference failed */
                    C01893(CapsuleMode capsuleMode, CapsuleCardScale capsuleCardScale, Function1<? super CapsuleCardScale, Unit> function1) {
                        this.$mode = capsuleMode;
                        this.$cardScale = capsuleCardScale;
                        this.$onCardScale = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, float f) {
                        function1.invoke(CapsuleCardScale.getEntries().get(RangesKt.coerceIn(MathKt.roundToInt(f), (ClosedRange<Integer>) CollectionsKt.getIndices(CapsuleCardScale.getEntries()))));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1010021631, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:120)");
                        }
                        Modifier modifierM684paddingVpY3zN4 = PaddingKt.m684paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(16), Dp.m6302constructorimpl(12));
                        CapsuleMode capsuleMode = this.$mode;
                        final CapsuleCardScale capsuleCardScale = this.$cardScale;
                        final Function1 function1 = this.$onCardScale;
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
                        ImageVector photo = MikaIcons.INSTANCE.getPhoto();
                        String card_size = CapsuleSettingsCopy.INSTANCE.getCARD_SIZE();
                        composer.startReplaceGroup(799908911);
                        long ink3 = capsuleMode == CapsuleMode.Off ? MikaTheme.INSTANCE.getColors(composer, 6).getInk3() : Color.INSTANCE.m3878getUnspecified0d7_KjU();
                        composer.endReplaceGroup();
                        RowsKt.m9161ListRowkE2Emc(photo, card_size, null, true, ink3, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(420288682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$1$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(420288682, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:124)");
                                }
                                RowsKt.RowValue(CapsuleSettingsCopy.INSTANCE.scaleLabel(capsuleCardScale), null, composer2, 0, 2);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 8164);
                        float fIndexOf = CapsuleCardScale.getEntries().indexOf(capsuleCardScale);
                        ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 3.0f);
                        boolean z = capsuleMode != CapsuleMode.Off;
                        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "capsule-card-size");
                        composer.startReplaceGroup(5004770);
                        boolean zChanged = composer.changed(function1);
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.C01893.invoke$lambda$2$lambda$1$lambda$0(function1, ((Float) obj).floatValue());
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        SliderKt.Slider(fIndexOf, (Function1) objRememberedValue, modifierTestTag, z, closedFloatingPointRangeRangeTo, 2, null, null, null, composer, 196992, 448);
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

                /* JADX INFO: renamed from: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4, reason: invalid class name */
                /* JADX INFO: compiled from: CapsuleSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $context;
                    final /* synthetic */ FeatureFlags $flags;
                    final /* synthetic */ State<Boolean> $hideAtEdge$delegate;
                    final /* synthetic */ State<Boolean> $hideFullscreen$delegate;
                    final /* synthetic */ MutableState<Boolean> $quickSettings$delegate;

                    AnonymousClass4(FeatureFlags featureFlags, State<Boolean> state, State<Boolean> state2, Context context, MutableState<Boolean> mutableState) {
                        this.$flags = featureFlags;
                        this.$hideAtEdge$delegate = state;
                        this.$hideFullscreen$delegate = state2;
                        this.$context = context;
                        this.$quickSettings$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(FeatureFlags featureFlags, State state) {
                        featureFlags.setCapsuleHideAtEdge(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(FeatureFlags featureFlags, State state) {
                        featureFlags.setCapsuleHideFullscreen(!CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state));
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i & 17) == 16 && composer.getSkipping()) {
                            composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(452037568, i, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:139)");
                        }
                        ImageVector eyeOff = MikaIcons.INSTANCE.getEyeOff();
                        String strStringResource = StringResources_androidKt.stringResource(R.string.capsule_hide_at_edge, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance = composer.changedInstance(this.$flags) | composer.changed(this.$hideAtEdge$delegate);
                        final FeatureFlags featureFlags = this.$flags;
                        final State state = this.$hideAtEdge$delegate;
                        Object objRememberedValue = composer.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(featureFlags, state);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue);
                        }
                        composer.endReplaceGroup();
                        final FeatureFlags featureFlags2 = this.$flags;
                        final State<Boolean> state2 = this.$hideAtEdge$delegate;
                        RowsKt.m9161ListRowkE2Emc(eyeOff, strStringResource, null, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(286991009, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(286991009, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:141)");
                                }
                                boolean zCapsuleScreen$lambda$6 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$6(state2);
                                FeatureFlags featureFlags3 = featureFlags2;
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance2 = composer2.changedInstance(featureFlags3);
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance2 || capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1(featureFlags3);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$6, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-at-edge"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 3078, 3072, 7668);
                        ImageVector screens = MikaIcons.INSTANCE.getScreens();
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.capsule_hide_fullscreen, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance2 = composer.changedInstance(this.$flags) | composer.changed(this.$hideFullscreen$delegate);
                        final FeatureFlags featureFlags3 = this.$flags;
                        final State state3 = this.$hideFullscreen$delegate;
                        Object objRememberedValue2 = composer.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$3$lambda$2(featureFlags3, state3);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue2);
                        }
                        composer.endReplaceGroup();
                        final FeatureFlags featureFlags4 = this.$flags;
                        final State<Boolean> state4 = this.$hideFullscreen$delegate;
                        RowsKt.m9161ListRowkE2Emc(screens, strStringResource2, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue2, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1454695306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1454695306, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:145)");
                                }
                                boolean zCapsuleScreen$lambda$8 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$8(state4);
                                FeatureFlags featureFlags5 = featureFlags4;
                                composer2.startReplaceGroup(5004770);
                                boolean zChangedInstance3 = composer2.changedInstance(featureFlags5);
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance3 || capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1(featureFlags5);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$8, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$4$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-hide-fullscreen"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7676);
                        ImageVector apps = MikaIcons.INSTANCE.getApps();
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.capsule_tile_enabled, composer, 0);
                        composer.startReplaceGroup(-1633490746);
                        boolean zChangedInstance3 = composer.changedInstance(this.$context);
                        final MutableState mutableState = this.$quickSettings$delegate;
                        final Context context = this.$context;
                        Object objRememberedValue3 = composer.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$CapsuleScreen$3$4$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return CapsuleSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState, context);
                                }
                            };
                            composer.updateRememberedValue(objRememberedValue3);
                        }
                        composer.endReplaceGroup();
                        final Context context2 = this.$context;
                        final MutableState<Boolean> mutableState2 = this.$quickSettings$delegate;
                        RowsKt.m9161ListRowkE2Emc(apps, strStringResource3, null, false, 0L, null, null, null, 0L, (Function0) objRememberedValue3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1163248663, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt.CapsuleScreen.3.4.6
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                                invoke(rowScope, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer2, int i2) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i2 & 17) == 16 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1163248663, i2, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous>.<anonymous>.<anonymous> (CapsuleSettingsScreen.kt:149)");
                                }
                                boolean zCapsuleScreen$lambda$10 = CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState2);
                                composer2.startReplaceGroup(-1633490746);
                                boolean zChangedInstance4 = composer2.changedInstance(context2);
                                Context context3 = context2;
                                MutableState<Boolean> mutableState3 = mutableState2;
                                CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1 capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = composer2.rememberedValue();
                                if (zChangedInstance4 || capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                    capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue = new CapsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1(context3, mutableState3);
                                    composer2.updateRememberedValue(capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue);
                                }
                                composer2.endReplaceGroup();
                                ControlsKt.MikaSwitch(zCapsuleScreen$lambda$10, (Function1) ((KFunction) capsuleSettingsScreenKt$CapsuleScreen$3$4$6$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "capsule-quick-settings"), false, composer2, 384, 8);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer, 54), composer, 6, 3072, 7676);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, Context context) {
                        CapsuleSettingsScreenKt.CapsuleScreen$setQuickSettings(context, mutableState, !CapsuleSettingsScreenKt.CapsuleScreen$lambda$10(mutableState));
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer3, int i11) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i11 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(681776564, i11, -1, "com.wangzan101.mika.capsule.ui.CapsuleScreen.<anonymous> (CapsuleSettingsScreen.kt:90)");
                    }
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1805608007, true, new AnonymousClass1(mode, onMode), composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getIDLE_OPACITY(), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1568005694, true, new AnonymousClass2(mode, capsuleIdleOpacity10, function110), composer3, 54), composer3, 48, 1);
                    RowsKt.GroupLabel(CapsuleSettingsCopy.INSTANCE.getCARD_SIZE(), null, composer3, 0, 2);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1010021631, true, new C01893(mode, capsuleCardScale10, function111), composer3, 54), composer3, 48, 1);
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(452037568, true, new AnonymousClass4(featureFlags, stateCollectAsState13, stateCollectAsState14, context, mutableState7), composer3, 54), composer3, 48, 1);
                    RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getFOOTNOTE(), null, 0L, composer3, 0, 6);
                    RowsKt.m9157FooterNoteFNF3uiM(CapsuleSettingsCopy.INSTANCE.getBACKGROUND(), null, 0L, composer3, 0, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, ((i8 >> 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            capsuleIdleOpacity3 = capsuleIdleOpacity2;
            function3 = function5;
            capsuleCardScale3 = capsuleCardScale2;
            function7 = function6;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.capsule.ui.CapsuleSettingsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapsuleSettingsScreenKt.CapsuleScreen$lambda$12(mode, onMode, onBack, capsuleIdleOpacity3, function3, capsuleCardScale3, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void CapsuleScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CapsuleScreen$setQuickSettings(Context context, MutableState<Boolean> mutableState, boolean z) {
        CapsuleTileService.INSTANCE.setAvailable(context, z);
        CapsuleScreen$lambda$11(mutableState, CapsuleTileService.INSTANCE.isAvailable(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleScreen$lambda$6(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapsuleScreen$lambda$8(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
