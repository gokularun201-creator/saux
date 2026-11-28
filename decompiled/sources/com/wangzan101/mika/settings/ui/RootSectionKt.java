package com.wangzan101.mika.settings.ui;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.RootGrant;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: RootSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a?\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"RootScreen", "", "helperRow", "", "onBack", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RootSection", "state", "Lcom/wangzan101/mika/cap/phone/setup/RootControl$State;", "onRequestStart", "onCommands", "Lkotlin/Function1;", "(Lcom/wangzan101/mika/cap/phone/setup/RootControl$State;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "warn"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RootSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootScreen$lambda$3(boolean z, Function0 function0, int i, Composer composer, int i2) {
        RootScreen(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootSection$lambda$11(RootControl.State state, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        RootSection(state, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RootScreen(final boolean z, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1046522081);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1046522081, i2, -1, "com.wangzan101.mika.settings.ui.RootScreen (RootSection.kt:35)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PhoneServices.INSTANCE.of(context).getShellManager().getRoot();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final RootControl rootControl = (RootControl) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(rootControl);
            RootSectionKt$RootScreen$1$1 rootSectionKt$RootScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || rootSectionKt$RootScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                rootSectionKt$RootScreen$1$1RememberedValue = new RootSectionKt$RootScreen$1$1(rootControl, null);
                composerStartRestartGroup.updateRememberedValue(rootSectionKt$RootScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rootSectionKt$RootScreen$1$1RememberedValue, composerStartRestartGroup, 6);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(rootControl.getState(), null, composerStartRestartGroup, 0, 1);
            PageKt.PageScaffold(PhoneSetupCopy.INSTANCE.getROOT_GROUP(), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(86537256, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt.RootScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope PageScaffold, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(86537256, i3, -1, "com.wangzan101.mika.settings.ui.RootScreen.<anonymous> (RootSection.kt:41)");
                    }
                    if (RootSectionKt.RootScreen$lambda$2(stateCollectAsState).getSuPresent()) {
                        RootControl.State stateRootScreen$lambda$2 = RootSectionKt.RootScreen$lambda$2(stateCollectAsState);
                        boolean z2 = z;
                        RootControl rootControl2 = rootControl;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance2 = composer2.changedInstance(rootControl2);
                        RootSectionKt$RootScreen$2$1$1 rootSectionKt$RootScreen$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || rootSectionKt$RootScreen$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            rootSectionKt$RootScreen$2$1$1RememberedValue = new RootSectionKt$RootScreen$2$1$1(rootControl2);
                            composer2.updateRememberedValue(rootSectionKt$RootScreen$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        Function0 function0 = (Function0) ((KFunction) rootSectionKt$RootScreen$2$1$1RememberedValue);
                        RootControl rootControl3 = rootControl;
                        composer2.startReplaceGroup(5004770);
                        boolean zChangedInstance3 = composer2.changedInstance(rootControl3);
                        RootSectionKt$RootScreen$2$2$1 rootSectionKt$RootScreen$2$2$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance3 || rootSectionKt$RootScreen$2$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            rootSectionKt$RootScreen$2$2$1RememberedValue = new RootSectionKt$RootScreen$2$2$1(rootControl3);
                            composer2.updateRememberedValue(rootSectionKt$RootScreen$2$2$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        RootSectionKt.RootSection(stateRootScreen$lambda$2, z2, function0, (Function1) ((KFunction) rootSectionKt$RootScreen$2$2$1RememberedValue), composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootSectionKt.RootScreen$lambda$3(z, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RootSection(final RootControl.State state, final boolean z, final Function0<Unit> onRequestStart, final Function1<? super Boolean, Unit> onCommands, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onRequestStart, "onRequestStart");
        Intrinsics.checkNotNullParameter(onCommands, "onCommands");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1378824426);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onRequestStart) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCommands) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1378824426, i2, -1, "com.wangzan101.mika.settings.ui.RootSection (RootSection.kt:52)");
            }
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z2 = (i2 & 7168) == 2048;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RootSectionKt.RootSection$lambda$8$lambda$7(onCommands, mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            Function1 function1 = (Function1) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1276081251, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt.RootSection.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                    invoke(columnScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1276081251, i3, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous> (RootSection.kt:56)");
                    }
                    ImageVector key = MikaIcons.INSTANCE.getKey();
                    String root_status_title = PhoneSetupCopy.INSTANCE.getROOT_STATUS_TITLE();
                    String strRootStatusLine = PhoneSetupCopy.INSTANCE.rootStatusLine(state.getStartGrant());
                    final RootControl.State state2 = state;
                    RowsKt.m9161ListRowkE2Emc(key, root_status_title, strRootStatusLine, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-516729374, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt.RootSection.1.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                            invoke(rowScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                            if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-516729374, i4, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous>.<anonymous> (RootSection.kt:58)");
                            }
                            RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getROOT_AVAILABLE(), state2.getStartGrant() == RootGrant.Granted ? ValueTone.Ok : ValueTone.Plain, composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3078, 3072, 8176);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            composerStartRestartGroup.startReplaceGroup(2094640613);
            if (z) {
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.settings_phone_ops, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(454047784, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt.RootSection.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope GroupCard, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(454047784, i3, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous> (RootSection.kt:63)");
                        }
                        boolean z3 = (state.getStartGrant() == RootGrant.Granted || state.getStartGrant() == RootGrant.Pending) ? false : true;
                        ImageVector refresh = MikaIcons.INSTANCE.getRefresh();
                        String root_start = PhoneSetupCopy.INSTANCE.getROOT_START();
                        String strRootStartLine = PhoneSetupCopy.INSTANCE.rootStartLine(state.getStartGrant());
                        TileTone tileTone = (state.getStartGrant() == RootGrant.Denied || state.getStartGrant() == RootGrant.NoAnswer) ? TileTone.Warn : TileTone.Neutral;
                        Function0<Unit> function0 = z3 ? onRequestStart : null;
                        final RootControl.State state2 = state;
                        RowsKt.m9161ListRowkE2Emc(refresh, root_start, strRootStartLine, true, 0L, tileTone, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1090287897, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt.RootSection.2.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope ListRow, Composer composer3, int i4) {
                                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                                if ((i4 & 17) == 16 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1090287897, i4, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous>.<anonymous> (RootSection.kt:68)");
                                }
                                RowsKt.RowValue(PhoneSetupCopy.INSTANCE.getROOT_AUTO(), state2.getStartGrant() == RootGrant.Granted ? ValueTone.Ok : ValueTone.Plain, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 3078, 3072, 7632);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(PhoneSetupCopy.INSTANCE.getROOT_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.GroupLabel(PhoneSetupCopy.INSTANCE.getROOT_COMMANDS_GROUP(), r12, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(0, ComposableLambdaKt.rememberComposableLambda(436808908, true, new AnonymousClass3(state, function1), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(PhoneSetupCopy.INSTANCE.getROOT_COMMANDS_NOTE(), null, 0L, composerStartRestartGroup, 0, 6);
            if (RootSection$lambda$5(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootSectionKt.RootSection$lambda$10$lambda$9(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue3, null, ComposableSingletons$RootSectionKt.INSTANCE.getLambda$1733073787$app_release(), ComposableSingletons$RootSectionKt.INSTANCE.m8493getLambda$209104678$app_release(), ComposableLambdaKt.rememberComposableLambda(2143684153, true, new AnonymousClass5(onCommands, mutableState), composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(201505688, true, new AnonymousClass6(mutableState), composerStartRestartGroup, 54), null, composerStartRestartGroup, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composerStartRestartGroup = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RootSectionKt.RootSection$lambda$11(state, z, onRequestStart, onCommands, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RootSection$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RootSection$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootSection$lambda$8$lambda$7(Function1 function1, MutableState mutableState, boolean z) {
        if (z) {
            RootSection$lambda$6(mutableState, true);
        } else {
            function1.invoke(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$3, reason: invalid class name */
    /* JADX INFO: compiled from: RootSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $commandsTo;
        final /* synthetic */ RootControl.State $state;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(RootControl.State state, Function1<? super Boolean, Unit> function1) {
            this.$state = state;
            this.$commandsTo = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Function0 function0;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(436808908, i, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous> (RootSection.kt:74)");
            }
            ImageVector terminal = MikaIcons.INSTANCE.getTerminal();
            String root_commands = PhoneSetupCopy.INSTANCE.getROOT_COMMANDS();
            String strRootCommandsLine = PhoneSetupCopy.INSTANCE.rootCommandsLine(this.$state.getCommands(), this.$state.getCommandsGrant());
            TileTone tileTone = this.$state.getCommands() ? TileTone.Warn : TileTone.Neutral;
            composer.startReplaceGroup(-1133425915);
            if (this.$state.getCommandsGrant() == RootGrant.Pending) {
                function0 = null;
            } else {
                composer.startReplaceGroup(-1633490746);
                boolean zChanged = composer.changed(this.$commandsTo) | composer.changed(this.$state);
                final Function1<Boolean, Unit> function1 = this.$commandsTo;
                final RootControl.State state = this.$state;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RootSectionKt.AnonymousClass3.invoke$lambda$1$lambda$0(function1, state);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(terminal, root_commands, strRootCommandsLine, true, 0L, tileTone, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-172316021, true, new AnonymousClass2(this.$state, this.$commandsTo), composer, 54), composer, 3078, 3072, 7632);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$3$2, reason: invalid class name */
        /* JADX INFO: compiled from: RootSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
            final /* synthetic */ Function1<Boolean, Unit> $commandsTo;
            final /* synthetic */ RootControl.State $state;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(RootControl.State state, Function1<? super Boolean, Unit> function1) {
                this.$state = state;
                this.$commandsTo = function1;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope ListRow, Composer composer, int i) {
                Function1<Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-172316021, i, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous>.<anonymous> (RootSection.kt:79)");
                }
                boolean commands = this.$state.getCommands();
                composer.startReplaceGroup(1908030803);
                if (this.$state.getCommandsGrant() == RootGrant.Pending) {
                    composer.startReplaceGroup(1849434622);
                    Object objRememberedValue = composer.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$3$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RootSectionKt.AnonymousClass3.AnonymousClass2.invoke$lambda$1$lambda$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (Function1) objRememberedValue;
                    composer.endReplaceGroup();
                } else {
                    function1 = this.$commandsTo;
                }
                composer.endReplaceGroup();
                ControlsKt.MikaSwitch(commands, function1, TestTagKt.testTag(Modifier.INSTANCE, "root-commands"), false, composer, 384, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(boolean z) {
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, RootControl.State state) {
            function1.invoke(Boolean.valueOf(!state.getCommands()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RootSection$lambda$10$lambda$9(MutableState mutableState) {
        RootSection$lambda$6(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$5, reason: invalid class name */
    /* JADX INFO: compiled from: RootSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $onCommands;
        final /* synthetic */ MutableState<Boolean> $warn$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(Function1<? super Boolean, Unit> function1, MutableState<Boolean> mutableState) {
            this.$onCommands = function1;
            this.$warn$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, MutableState mutableState) {
            RootSectionKt.RootSection$lambda$6(mutableState, false);
            function1.invoke(true);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143684153, i, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous> (RootSection.kt:93)");
            }
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onCommands);
            final Function1<Boolean, Unit> function1 = this.$onCommands;
            final MutableState<Boolean> mutableState = this.$warn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootSectionKt.AnonymousClass5.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RootSectionKt.INSTANCE.getLambda$1239949980$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$6, reason: invalid class name */
    /* JADX INFO: compiled from: RootSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $warn$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$warn$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            RootSectionKt.RootSection$lambda$6(mutableState, false);
            return Unit.INSTANCE;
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
                ComposerKt.traceEventStart(201505688, i, -1, "com.wangzan101.mika.settings.ui.RootSection.<anonymous> (RootSection.kt:95)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$warn$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.RootSectionKt$RootSection$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RootSectionKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$RootSectionKt.INSTANCE.m8494getLambda$702228485$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootControl.State RootScreen$lambda$2(State<RootControl.State> state) {
        return state.getValue();
    }
}
