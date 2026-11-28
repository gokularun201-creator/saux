package com.wangzan101.mika.wechat.ui;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.QrCodeImageKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.DialogKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import com.wangzan101.mika.wechat.WechatConnectionState;
import com.wangzan101.mika.wechat.WechatRuntime;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: WechatSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a/\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0003¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0002\u001a\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\n\u0010\u0004\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"WechatEntryStatus", "", "state", "Lcom/wangzan101/mika/wechat/WechatConnectionState;", "bound", "", "(Lcom/wangzan101/mika/wechat/WechatConnectionState;ZLandroidx/compose/runtime/Composer;I)V", "WechatSettingsScreen", "runtime", "Lcom/wangzan101/mika/wechat/WechatRuntime;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/wechat/WechatRuntime;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "wechatStateCopy", "Lkotlin/Triple;", "", "Lcom/wangzan101/mika/ui/components/TileTone;", "(Lcom/wangzan101/mika/wechat/WechatConnectionState;ZLandroidx/compose/runtime/Composer;I)Lkotlin/Triple;", "app_release", "allowUnlock", "loginContent", "loginBusy", "loginError", "loginGeneration", "", "loginJob", "Lkotlinx/coroutines/Job;", "actionBusy", "actionError", "confirmUnbind"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatSettingsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WechatEntryStatus$lambda$0(WechatConnectionState wechatConnectionState, boolean z, int i, Composer composer, int i2) {
        WechatEntryStatus(wechatConnectionState, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WechatSettingsScreen$lambda$38(WechatRuntime wechatRuntime, Function0 function0, int i, Composer composer, int i2) {
        WechatSettingsScreen(wechatRuntime, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WechatEntryStatus(final WechatConnectionState state, final boolean z, Composer composer, final int i) {
        int i2;
        Pair pair;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer composerStartRestartGroup = composer.startRestartGroup(1855841293);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(state) : composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1855841293, i2, -1, "com.wangzan101.mika.wechat.ui.WechatEntryStatus (WechatSettings.kt:56)");
            }
            if (Intrinsics.areEqual(state, WechatConnectionState.Connected.INSTANCE)) {
                pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_connected), PillTone.Ok);
            } else if (Intrinsics.areEqual(state, WechatConnectionState.Connecting.INSTANCE)) {
                pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_connecting), PillTone.Accent);
            } else if (Intrinsics.areEqual(state, WechatConnectionState.Off.INSTANCE)) {
                pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_paused), PillTone.Neutral);
            } else if (state instanceof WechatConnectionState.Failed) {
                pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_failed), PillTone.Warn);
            } else {
                if (!Intrinsics.areEqual(state, WechatConnectionState.NeedsBinding.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (z) {
                    pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_rebind), PillTone.Warn);
                } else {
                    pair = TuplesKt.to(Integer.valueOf(R.string.wechat_status_disconnected), PillTone.Neutral);
                }
            }
            ControlsKt.StatusPill(StringResources_androidKt.stringResource(((Number) pair.component1()).intValue(), composerStartRestartGroup, 0), (PillTone) pair.component2(), null, composerStartRestartGroup, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WechatSettingsKt.WechatEntryStatus$lambda$0(state, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void WechatSettingsScreen(final WechatRuntime runtime, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-615698155);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-615698155, i2, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen (WechatSettings.kt:71)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(runtime.getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(runtime.getAllowUnlock(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(runtime.getStore().account() != null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                i3 = 0;
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                i3 = 0;
            }
            MutableState mutableState9 = (MutableState) objRememberedValue10;
            composerStartRestartGroup.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.wechat_login_failed, composerStartRestartGroup, i3);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.wechat_qr_expired, composerStartRestartGroup, i3);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.wechat_action_failed, composerStartRestartGroup, i3);
            WechatConnectionState wechatConnectionStateWechatSettingsScreen$lambda$1 = WechatSettingsScreen$lambda$1(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(runtime);
            WechatSettingsKt$WechatSettingsScreen$1$1 wechatSettingsKt$WechatSettingsScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || wechatSettingsKt$WechatSettingsScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                wechatSettingsKt$WechatSettingsScreen$1$1RememberedValue = new WechatSettingsKt$WechatSettingsScreen$1$1(runtime, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(wechatSettingsKt$WechatSettingsScreen$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(wechatConnectionStateWechatSettingsScreen$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) wechatSettingsKt$WechatSettingsScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(5004770);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function1() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WechatSettingsKt.WechatSettingsScreen$lambda$33$lambda$32(mutableState6, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue11, composerStartRestartGroup, 54);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.wechat_title, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WechatSettingsKt.WechatSettingsScreen$lambda$35$lambda$34(onBack, mutableIntState, mutableState6, mutableState3, mutableState4, mutableState5);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue12 = function0;
            }
            composerStartRestartGroup.endReplaceGroup();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(coroutineScope, runtime, strStringResource2, strStringResource, mutableState3, mutableState4, stateCollectAsState, mutableState2, mutableState5, mutableState6, mutableState8, mutableIntState, strStringResource3, mutableState7, stateCollectAsState2, mutableState9);
            composer2 = composerStartRestartGroup;
            PageKt.PageScaffold(strStringResource4, (Function0) objRememberedValue12, null, null, null, ComposableLambdaKt.rememberComposableLambda(-836076370, true, anonymousClass4, composer2, 54), composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (WechatSettingsScreen$lambda$28(mutableState9)) {
                composer2.startReplaceGroup(5004770);
                Object objRememberedValue13 = composer2.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState9;
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WechatSettingsKt.WechatSettingsScreen$lambda$37$lambda$36(mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue13);
                } else {
                    mutableState = mutableState9;
                }
                composer2.endReplaceGroup();
                DialogKt.MikaDialog((Function0) objRememberedValue13, null, ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$686367953$app_release(), ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$1765910000$app_release(), ComposableLambdaKt.rememberComposableLambda(-1449515249, true, new AnonymousClass6(coroutineScope, runtime, strStringResource3, mutableState, mutableState7, mutableState8, mutableState2), composer2, 54), ComposableLambdaKt.rememberComposableLambda(-369973202, true, new AnonymousClass7(mutableState), composer2, 54), null, composer2, 224646, 66);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WechatSettingsKt.WechatSettingsScreen$lambda$38(runtime, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WechatSettingsScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WechatSettingsScreen$lambda$7(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WechatSettingsScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WechatSettingsScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int WechatSettingsScreen$lambda$16(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Job WechatSettingsScreen$lambda$19(MutableState<Job> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WechatSettingsScreen$lambda$22(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String WechatSettingsScreen$lambda$25(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean WechatSettingsScreen$lambda$28(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$changeUnlockAllowed(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, String str, WechatRuntime wechatRuntime, boolean z) {
        if (WechatSettingsScreen$lambda$22(mutableState) || WechatSettingsScreen$lambda$10(mutableState2)) {
            return;
        }
        WechatSettingsScreen$lambda$23(mutableState, true);
        mutableState3.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WechatSettingsKt$WechatSettingsScreen$changeUnlockAllowed$1(str, wechatRuntime, z, mutableState3, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$cancelLogin(MutableIntState mutableIntState, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3, MutableState<String> mutableState4) {
        mutableIntState.setIntValue(WechatSettingsScreen$lambda$16(mutableIntState) + 1);
        Job jobWechatSettingsScreen$lambda$19 = WechatSettingsScreen$lambda$19(mutableState);
        if (jobWechatSettingsScreen$lambda$19 != null) {
            Job.DefaultImpls.cancel$default(jobWechatSettingsScreen$lambda$19, (CancellationException) null, 1, (Object) null);
        }
        mutableState.setValue(null);
        mutableState2.setValue(null);
        WechatSettingsScreen$lambda$11(mutableState3, false);
        mutableState4.setValue(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$startLogin(CoroutineScope coroutineScope, MutableState<Job> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<Boolean> mutableState5, MutableIntState mutableIntState, WechatRuntime wechatRuntime, String str, String str2, MutableState<Boolean> mutableState6) {
        if (WechatSettingsScreen$lambda$19(mutableState) != null) {
            return;
        }
        mutableState2.setValue(null);
        mutableState3.setValue(null);
        mutableState4.setValue(null);
        WechatSettingsScreen$lambda$11(mutableState5, true);
        mutableIntState.setIntValue(WechatSettingsScreen$lambda$16(mutableIntState) + 1);
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WechatSettingsKt$WechatSettingsScreen$startLogin$1(wechatRuntime, WechatSettingsScreen$lambda$16(mutableIntState), str, str2, mutableIntState, mutableState4, mutableState5, mutableState3, mutableState6, mutableState, null), 3, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: WechatSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $actionBusy$delegate;
        final /* synthetic */ MutableState<String> $actionError$delegate;
        final /* synthetic */ String $actionFailedText;
        final /* synthetic */ State<Boolean> $allowUnlock$delegate;
        final /* synthetic */ MutableState<Boolean> $bound$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmUnbind$delegate;
        final /* synthetic */ String $expiredText;
        final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
        final /* synthetic */ MutableState<String> $loginContent$delegate;
        final /* synthetic */ MutableState<String> $loginError$delegate;
        final /* synthetic */ String $loginFailedText;
        final /* synthetic */ MutableIntState $loginGeneration$delegate;
        final /* synthetic */ MutableState<Job> $loginJob$delegate;
        final /* synthetic */ WechatRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ State<WechatConnectionState> $state$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(CoroutineScope coroutineScope, WechatRuntime wechatRuntime, String str, String str2, MutableState<String> mutableState, MutableState<Boolean> mutableState2, State<? extends WechatConnectionState> state, MutableState<Boolean> mutableState3, MutableState<String> mutableState4, MutableState<Job> mutableState5, MutableState<String> mutableState6, MutableIntState mutableIntState, String str3, MutableState<Boolean> mutableState7, State<Boolean> state2, MutableState<Boolean> mutableState8) {
            this.$scope = coroutineScope;
            this.$runtime = wechatRuntime;
            this.$expiredText = str;
            this.$loginFailedText = str2;
            this.$loginContent$delegate = mutableState;
            this.$loginBusy$delegate = mutableState2;
            this.$state$delegate = state;
            this.$bound$delegate = mutableState3;
            this.$loginError$delegate = mutableState4;
            this.$loginJob$delegate = mutableState5;
            this.$actionError$delegate = mutableState6;
            this.$loginGeneration$delegate = mutableIntState;
            this.$actionFailedText = str3;
            this.$actionBusy$delegate = mutableState7;
            this.$allowUnlock$delegate = state2;
            this.$confirmUnbind$delegate = mutableState8;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$4$4, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WechatSettings.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C03234 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $actionBusy$delegate;
            final /* synthetic */ MutableState<String> $actionError$delegate;
            final /* synthetic */ String $actionFailedText;
            final /* synthetic */ State<Boolean> $allowUnlock$delegate;
            final /* synthetic */ MutableState<Boolean> $loginBusy$delegate;
            final /* synthetic */ WechatRuntime $runtime;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ State<WechatConnectionState> $state$delegate;

            /* JADX WARN: Multi-variable type inference failed */
            C03234(CoroutineScope coroutineScope, WechatRuntime wechatRuntime, String str, State<? extends WechatConnectionState> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, State<Boolean> state2, MutableState<Boolean> mutableState3) {
                this.$scope = coroutineScope;
                this.$runtime = wechatRuntime;
                this.$actionFailedText = str;
                this.$state$delegate = state;
                this.$actionBusy$delegate = mutableState;
                this.$actionError$delegate = mutableState2;
                this.$allowUnlock$delegate = state2;
                this.$loginBusy$delegate = mutableState3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(boolean z, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, String str, WechatRuntime wechatRuntime) {
                WechatSettingsKt.WechatSettingsScreen$lambda$23(mutableState, true);
                WechatSettingsKt.WechatSettingsScreen$lambda$26(mutableState2, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WechatSettingsKt$WechatSettingsScreen$4$4$1$1$1(str, wechatRuntime, !z, mutableState2, mutableState, null), 3, null);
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
                    ComposerKt.traceEventStart(1439363369, i, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous>.<anonymous> (WechatSettings.kt:211)");
                }
                final boolean z = ((WechatSettingsKt.WechatSettingsScreen$lambda$1(this.$state$delegate) instanceof WechatConnectionState.Off) || (WechatSettingsKt.WechatSettingsScreen$lambda$1(this.$state$delegate) instanceof WechatConnectionState.NeedsBinding)) ? false : true;
                ImageVector message = MikaIcons.INSTANCE.getMessage();
                String strStringResource = StringResources_androidKt.stringResource(R.string.wechat_receive, composer, 0);
                composer.startReplaceGroup(248737557);
                if (WechatSettingsKt.WechatSettingsScreen$lambda$22(this.$actionBusy$delegate)) {
                    function0 = null;
                } else {
                    composer.startReplaceGroup(-1224400529);
                    boolean zChanged = composer.changed(z) | composer.changedInstance(this.$scope) | composer.changedInstance(this.$runtime) | composer.changed(this.$actionFailedText);
                    final CoroutineScope coroutineScope = this.$scope;
                    final MutableState<Boolean> mutableState = this.$actionBusy$delegate;
                    final MutableState<String> mutableState2 = this.$actionError$delegate;
                    final String str = this.$actionFailedText;
                    final WechatRuntime wechatRuntime = this.$runtime;
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final boolean z2 = z;
                        Function0 function1 = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$4$4$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return WechatSettingsKt.AnonymousClass4.C03234.invoke$lambda$1$lambda$0(z2, coroutineScope, mutableState, mutableState2, str, wechatRuntime);
                            }
                        };
                        composer.updateRememberedValue(function1);
                        objRememberedValue = function1;
                    }
                    composer.endReplaceGroup();
                    function0 = (Function0) objRememberedValue;
                }
                composer.endReplaceGroup();
                final MutableState<Boolean> mutableState3 = this.$actionBusy$delegate;
                RowsKt.m9161ListRowkE2Emc(message, strStringResource, null, true, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-941097112, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt.WechatSettingsScreen.4.4.2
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
                            ComposerKt.traceEventStart(-941097112, i2, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous>.<anonymous>.<anonymous> (WechatSettings.kt:231)");
                        }
                        ControlsKt.MikaSwitch(z, null, TestTagKt.testTag(Modifier.INSTANCE, "wechat-enabled"), !WechatSettingsKt.WechatSettingsScreen$lambda$22(mutableState3), composer2, 432, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7668);
                ImageVector key = MikaIcons.INSTANCE.getKey();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.wechat_allow_unlock, composer, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.wechat_allow_unlock_sub, composer, 0);
                final CoroutineScope coroutineScope2 = this.$scope;
                final WechatRuntime wechatRuntime2 = this.$runtime;
                final String str2 = this.$actionFailedText;
                final State<Boolean> state = this.$allowUnlock$delegate;
                final MutableState<Boolean> mutableState4 = this.$actionBusy$delegate;
                final MutableState<Boolean> mutableState5 = this.$loginBusy$delegate;
                final MutableState<String> mutableState6 = this.$actionError$delegate;
                RowsKt.m9161ListRowkE2Emc(key, strStringResource2, null, false, 0L, null, null, null, 0L, null, null, 0, strStringResource3, ComposableLambdaKt.rememberComposableLambda(1206086815, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt.WechatSettingsScreen.4.4.3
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
                            ComposerKt.traceEventStart(1206086815, i2, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous>.<anonymous>.<anonymous> (WechatSettings.kt:237)");
                        }
                        boolean zWechatSettingsScreen$lambda$2 = WechatSettingsKt.WechatSettingsScreen$lambda$2(state);
                        composer2.startReplaceGroup(-1224400529);
                        boolean zChangedInstance = composer2.changedInstance(coroutineScope2) | composer2.changedInstance(wechatRuntime2) | composer2.changed(str2);
                        CoroutineScope coroutineScope3 = coroutineScope2;
                        MutableState<Boolean> mutableState7 = mutableState4;
                        MutableState<Boolean> mutableState8 = mutableState5;
                        MutableState<String> mutableState9 = mutableState6;
                        String str3 = str2;
                        WechatRuntime wechatRuntime3 = wechatRuntime2;
                        WechatSettingsKt$WechatSettingsScreen$4$4$3$1$1 wechatSettingsKt$WechatSettingsScreen$4$4$3$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || wechatSettingsKt$WechatSettingsScreen$4$4$3$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            wechatSettingsKt$WechatSettingsScreen$4$4$3$1$1RememberedValue = new WechatSettingsKt$WechatSettingsScreen$4$4$3$1$1(coroutineScope3, mutableState7, mutableState8, mutableState9, str3, wechatRuntime3);
                            composer2.updateRememberedValue(wechatSettingsKt$WechatSettingsScreen$4$4$3$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(zWechatSettingsScreen$lambda$2, (Function1) ((KFunction) wechatSettingsKt$WechatSettingsScreen$4$4$3$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "wechat-allow-unlock"), (WechatSettingsKt.WechatSettingsScreen$lambda$22(mutableState4) || WechatSettingsKt.WechatSettingsScreen$lambda$10(mutableState5)) ? false : true, composer2, 384, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 6, 3072, 4092);
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getChats(), StringResources_androidKt.stringResource(R.string.wechat_bound_account, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$1854314272$app_release(), composer, 6, 3072, 8188);
                RowsKt.m9161ListRowkE2Emc(MikaIcons.INSTANCE.getShield(), StringResources_androidKt.stringResource(R.string.wechat_message_scope, composer, 0), null, false, 0L, null, null, null, 0L, null, null, 0, null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9479getLambda$1792425567$app_release(), composer, 6, 3072, 8188);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState) {
            WechatSettingsKt.WechatSettingsScreen$lambda$29(mutableState, true);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Triple tripleWechatStateCopy;
            int i2;
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-836076370, i, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous> (WechatSettings.kt:159)");
            }
            if (WechatSettingsKt.WechatSettingsScreen$lambda$7(this.$loginContent$delegate) != null) {
                composer.startReplaceGroup(-310504934);
                tripleWechatStateCopy = new Triple(StringResources_androidKt.stringResource(R.string.wechat_status_waiting, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_waiting_detail, composer, 0), TileTone.Accent);
                composer.endReplaceGroup();
            } else if (WechatSettingsKt.WechatSettingsScreen$lambda$10(this.$loginBusy$delegate)) {
                composer.startReplaceGroup(-310498594);
                tripleWechatStateCopy = new Triple(StringResources_androidKt.stringResource(R.string.wechat_status_preparing, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_preparing_detail, composer, 0), TileTone.Accent);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-310492437);
                tripleWechatStateCopy = WechatSettingsKt.wechatStateCopy(WechatSettingsKt.WechatSettingsScreen$lambda$1(this.$state$delegate), WechatSettingsKt.WechatSettingsScreen$lambda$4(this.$bound$delegate), composer, 0);
                composer.endReplaceGroup();
            }
            SurfacesKt.StateCard(MikaIcons.INSTANCE.getChats(), (String) tripleWechatStateCopy.getFirst(), (String) tripleWechatStateCopy.getSecond(), (TileTone) tripleWechatStateCopy.getThird(), TestTagKt.testTag(Modifier.INSTANCE, "wechat-status"), null, composer, 24582, 32);
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.wechat_how, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9478getLambda$1232111685$app_release(), composer, 48, 1);
            composer.startReplaceGroup(-310478306);
            if (WechatSettingsKt.WechatSettingsScreen$lambda$4(this.$bound$delegate) || WechatSettingsKt.WechatSettingsScreen$lambda$7(this.$loginContent$delegate) != null) {
                i2 = -1224400529;
            } else {
                String strStringResource = StringResources_androidKt.stringResource(WechatSettingsKt.WechatSettingsScreen$lambda$13(this.$loginError$delegate) == null ? R.string.wechat_bind : R.string.wechat_bind_retry, composer, 0);
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$runtime) | composer.changed(this.$expiredText) | composer.changed(this.$loginFailedText);
                CoroutineScope coroutineScope = this.$scope;
                MutableState<Job> mutableState = this.$loginJob$delegate;
                MutableState<String> mutableState2 = this.$actionError$delegate;
                MutableState<String> mutableState3 = this.$loginError$delegate;
                MutableState<String> mutableState4 = this.$loginContent$delegate;
                MutableState<Boolean> mutableState5 = this.$loginBusy$delegate;
                MutableIntState mutableIntState = this.$loginGeneration$delegate;
                WechatRuntime wechatRuntime = this.$runtime;
                String str = this.$expiredText;
                String str2 = this.$loginFailedText;
                MutableState<Boolean> mutableState6 = this.$bound$delegate;
                WechatSettingsKt$WechatSettingsScreen$4$1$1 wechatSettingsKt$WechatSettingsScreen$4$1$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance || wechatSettingsKt$WechatSettingsScreen$4$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    wechatSettingsKt$WechatSettingsScreen$4$1$1RememberedValue = new WechatSettingsKt$WechatSettingsScreen$4$1$1(coroutineScope, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, mutableIntState, wechatRuntime, str, str2, mutableState6);
                    composer.updateRememberedValue(wechatSettingsKt$WechatSettingsScreen$4$1$1RememberedValue);
                }
                composer.endReplaceGroup();
                i2 = -1224400529;
                ControlsKt.MikaButton(strStringResource, (Function0) ((KFunction) wechatSettingsKt$WechatSettingsScreen$4$1$1RememberedValue), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, !WechatSettingsKt.WechatSettingsScreen$lambda$10(this.$loginBusy$delegate), composer, 384, 24);
            }
            composer.endReplaceGroup();
            String strWechatSettingsScreen$lambda$13 = WechatSettingsKt.WechatSettingsScreen$lambda$13(this.$loginError$delegate);
            composer.startReplaceGroup(-310469150);
            if (strWechatSettingsScreen$lambda$13 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strWechatSettingsScreen$lambda$13, null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0, 2);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            final String strWechatSettingsScreen$lambda$7 = WechatSettingsKt.WechatSettingsScreen$lambda$7(this.$loginContent$delegate);
            composer.startReplaceGroup(-310465721);
            if (strWechatSettingsScreen$lambda$7 != null) {
                final MutableIntState mutableIntState2 = this.$loginGeneration$delegate;
                final MutableState<Job> mutableState7 = this.$loginJob$delegate;
                final MutableState<String> mutableState8 = this.$loginContent$delegate;
                final MutableState<Boolean> mutableState9 = this.$loginBusy$delegate;
                final MutableState<String> mutableState10 = this.$loginError$delegate;
                SurfacesKt.MikaCard(TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), "wechat-login"), null, ComposableLambdaKt.rememberComposableLambda(-46500330, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$4$3$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer2, Integer num) {
                        invoke(columnScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MikaCard, Composer composer2, int i3) {
                        Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
                        if ((i3 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-46500330, i3, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous>.<anonymous>.<anonymous> (WechatSettings.kt:190)");
                        }
                        Modifier modifierM683padding3ABfNKs = PaddingKt.m683padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6302constructorimpl(20));
                        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                        String str3 = strWechatSettingsScreen$lambda$7;
                        MutableIntState mutableIntState3 = mutableIntState2;
                        MutableState<Job> mutableState11 = mutableState7;
                        MutableState<String> mutableState12 = mutableState8;
                        MutableState<Boolean> mutableState13 = mutableState9;
                        MutableState<String> mutableState14 = mutableState10;
                        ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM683padding3ABfNKs);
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
                        Updater.m3342setimpl(composerM3335constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3342setimpl(composerM3335constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3335constructorimpl.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3335constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM3335constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m3342setimpl(composerM3335constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_qr_title, composer2, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getBodyStrong(), composer2, 0, 1572864, 65530);
                        QrCodeImageKt.QrCodeImage(str3, StringResources_androidKt.stringResource(R.string.wechat_qr_title, composer2, 0), TestTagKt.testTag(SizeKt.m728size3ABfNKs(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(16), 1, null), Dp.m6302constructorimpl(240)), "wechat-qr"), composer2, 384, 0);
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.wechat_qr_help, composer2, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer2, 6).getInk2(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m6184boximpl(TextAlign.INSTANCE.m6191getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 0, 1572864, 65018);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.cancel, composer2, 0);
                        composer2.startReplaceGroup(-1224400529);
                        WechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1 wechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1RememberedValue = composer2.rememberedValue();
                        if (wechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            wechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1RememberedValue = new WechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1(mutableIntState3, mutableState11, mutableState12, mutableState13, mutableState14);
                            composer2.updateRememberedValue(wechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaButton(strStringResource2, (Function0) ((KFunction) wechatSettingsKt$WechatSettingsScreen$4$3$1$1$1$1RememberedValue), PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), ButtonKind.Text, null, false, composer2, 3504, 48);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 390, 2);
                Unit unit2 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-310430088);
            if (WechatSettingsKt.WechatSettingsScreen$lambda$4(this.$bound$delegate) && WechatSettingsKt.WechatSettingsScreen$lambda$7(this.$loginContent$delegate) == null) {
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.wechat_connection, composer, 0), null, composer, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1439363369, true, new C03234(this.$scope, this.$runtime, this.$actionFailedText, this.$state$delegate, this.$actionBusy$delegate, this.$actionError$delegate, this.$allowUnlock$delegate, this.$loginBusy$delegate), composer, 54), composer, 48, 1);
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.wechat_allow_unlock_foot, new Object[]{StringResources_androidKt.stringResource(R.string.mcp_title, composer, 0), StringResources_androidKt.stringResource(R.string.mcp_advanced, composer, 0), StringResources_androidKt.stringResource(R.string.device_access_title, composer, 0)}, composer, 0), null, 0L, composer, 0, 6);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.wechat_rebind, composer, 0);
                composer.startReplaceGroup(i2);
                boolean zChangedInstance2 = composer.changedInstance(this.$scope) | composer.changedInstance(this.$runtime) | composer.changed(this.$expiredText) | composer.changed(this.$loginFailedText);
                CoroutineScope coroutineScope2 = this.$scope;
                MutableState<Job> mutableState11 = this.$loginJob$delegate;
                MutableState<String> mutableState12 = this.$actionError$delegate;
                MutableState<String> mutableState13 = this.$loginError$delegate;
                MutableState<String> mutableState14 = this.$loginContent$delegate;
                MutableState<Boolean> mutableState15 = this.$loginBusy$delegate;
                MutableIntState mutableIntState3 = this.$loginGeneration$delegate;
                WechatRuntime wechatRuntime2 = this.$runtime;
                String str3 = this.$expiredText;
                String str4 = this.$loginFailedText;
                MutableState<Boolean> mutableState16 = this.$bound$delegate;
                WechatSettingsKt$WechatSettingsScreen$4$5$1 wechatSettingsKt$WechatSettingsScreen$4$5$1RememberedValue = composer.rememberedValue();
                if (zChangedInstance2 || wechatSettingsKt$WechatSettingsScreen$4$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    wechatSettingsKt$WechatSettingsScreen$4$5$1RememberedValue = new WechatSettingsKt$WechatSettingsScreen$4$5$1(coroutineScope2, mutableState11, mutableState12, mutableState13, mutableState14, mutableState15, mutableIntState3, wechatRuntime2, str3, str4, mutableState16);
                    composer.updateRememberedValue(wechatSettingsKt$WechatSettingsScreen$4$5$1RememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource2, (Function0) ((KFunction) wechatSettingsKt$WechatSettingsScreen$4$5$1RememberedValue), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonKind.Secondary, null, (WechatSettingsKt.WechatSettingsScreen$lambda$10(this.$loginBusy$delegate) || WechatSettingsKt.WechatSettingsScreen$lambda$22(this.$actionBusy$delegate)) ? false : true, composer, 3456, 16);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState17 = this.$confirmUnbind$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WechatSettingsKt.AnonymousClass4.invoke$lambda$5$lambda$4(mutableState17);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                composer.endReplaceGroup();
                ButtonKt.TextButton(function0, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), (WechatSettingsKt.WechatSettingsScreen$lambda$22(this.$actionBusy$delegate) || WechatSettingsKt.WechatSettingsScreen$lambda$10(this.$loginBusy$delegate)) ? false : true, null, null, null, null, null, null, ComposableSingletons$WechatSettingsKt.INSTANCE.getLambda$1970951359$app_release(), composer, 805306422, TarConstants.SPARSELEN_GNU_SPARSE);
            }
            composer.endReplaceGroup();
            String strWechatSettingsScreen$lambda$25 = WechatSettingsKt.WechatSettingsScreen$lambda$25(this.$actionError$delegate);
            composer.startReplaceGroup(-310342718);
            if (strWechatSettingsScreen$lambda$25 != null) {
                RowsKt.m9157FooterNoteFNF3uiM(strWechatSettingsScreen$lambda$25, null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), composer, 0, 2);
                Unit unit3 = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(R.string.wechat_capabilities, composer, 0), null, composer, 0, 2);
            SurfacesKt.GroupCard(null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9481getLambda$251385116$app_release(), composer, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.wechat_footer, composer, 0), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WechatSettingsScreen$lambda$35$lambda$34(Function0 function0, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        WechatSettingsScreen$cancelLogin(mutableIntState, mutableState, mutableState2, mutableState3, mutableState4);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WechatSettingsScreen$lambda$37$lambda$36(MutableState mutableState) {
        WechatSettingsScreen$lambda$29(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: WechatSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $actionBusy$delegate;
        final /* synthetic */ MutableState<String> $actionError$delegate;
        final /* synthetic */ String $actionFailedText;
        final /* synthetic */ MutableState<Boolean> $bound$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmUnbind$delegate;
        final /* synthetic */ WechatRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass6(CoroutineScope coroutineScope, WechatRuntime wechatRuntime, String str, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4) {
            this.$scope = coroutineScope;
            this.$runtime = wechatRuntime;
            this.$actionFailedText = str;
            this.$confirmUnbind$delegate = mutableState;
            this.$actionBusy$delegate = mutableState2;
            this.$actionError$delegate = mutableState3;
            this.$bound$delegate = mutableState4;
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
                ComposerKt.traceEventStart(-1449515249, i, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous> (WechatSettings.kt:289)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$runtime) | composer.changed(this.$actionFailedText);
            final CoroutineScope coroutineScope = this.$scope;
            final MutableState<Boolean> mutableState = this.$confirmUnbind$delegate;
            final MutableState<Boolean> mutableState2 = this.$actionBusy$delegate;
            final MutableState<String> mutableState3 = this.$actionError$delegate;
            final String str = this.$actionFailedText;
            final WechatRuntime wechatRuntime = this.$runtime;
            final MutableState<Boolean> mutableState4 = this.$bound$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WechatSettingsKt.AnonymousClass6.invoke$lambda$1$lambda$0(coroutineScope, mutableState, mutableState2, mutableState3, str, wechatRuntime, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9480getLambda$1857159118$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String str, WechatRuntime wechatRuntime, MutableState mutableState4) {
            WechatSettingsKt.WechatSettingsScreen$lambda$29(mutableState, false);
            WechatSettingsKt.WechatSettingsScreen$lambda$23(mutableState2, true);
            WechatSettingsKt.WechatSettingsScreen$lambda$26(mutableState3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new WechatSettingsKt$WechatSettingsScreen$6$1$1$1(str, wechatRuntime, mutableState4, mutableState3, mutableState2, null), 3, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: WechatSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmUnbind$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$confirmUnbind$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            WechatSettingsKt.WechatSettingsScreen$lambda$29(mutableState, false);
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
                ComposerKt.traceEventStart(-369973202, i, -1, "com.wangzan101.mika.wechat.ui.WechatSettingsScreen.<anonymous> (WechatSettings.kt:307)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$confirmUnbind$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WechatSettingsKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$WechatSettingsKt.INSTANCE.m9484getLambda$777617071$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple<String, String, TileTone> wechatStateCopy(WechatConnectionState wechatConnectionState, boolean z, Composer composer, int i) {
        Triple<String, String, TileTone> triple;
        composer.startReplaceGroup(715037877);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(715037877, i, -1, "com.wangzan101.mika.wechat.ui.wechatStateCopy (WechatSettings.kt:313)");
        }
        if (Intrinsics.areEqual(wechatConnectionState, WechatConnectionState.Connected.INSTANCE)) {
            composer.startReplaceGroup(-43361797);
            triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_connected, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_connected_detail, composer, 0), TileTone.Ok);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(wechatConnectionState, WechatConnectionState.Connecting.INSTANCE)) {
            composer.startReplaceGroup(-43356191);
            triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_connecting, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_connecting_detail, composer, 0), TileTone.Accent);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(wechatConnectionState, WechatConnectionState.Off.INSTANCE)) {
            composer.startReplaceGroup(-43350630);
            triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_paused, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_paused_detail, composer, 0), TileTone.Neutral);
            composer.endReplaceGroup();
        } else if (wechatConnectionState instanceof WechatConnectionState.Failed) {
            composer.startReplaceGroup(-43345098);
            triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_failed, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_failed_detail, composer, 0), TileTone.Bad);
            composer.endReplaceGroup();
        } else {
            if (!Intrinsics.areEqual(wechatConnectionState, WechatConnectionState.NeedsBinding.INSTANCE)) {
                composer.startReplaceGroup(-43362613);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(-43339427);
            if (z) {
                composer.startReplaceGroup(-43339241);
                triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_rebind, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_rebind_detail, composer, 0), TileTone.Warn);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-43334746);
                triple = new Triple<>(StringResources_androidKt.stringResource(R.string.wechat_status_disconnected, composer, 0), StringResources_androidKt.stringResource(R.string.wechat_state_disconnected_detail, composer, 0), TileTone.Neutral);
                composer.endReplaceGroup();
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return triple;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WechatConnectionState WechatSettingsScreen$lambda$1(State<? extends WechatConnectionState> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean WechatSettingsScreen$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void WechatSettingsScreen$lambda$26(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult WechatSettingsScreen$lambda$33$lambda$32(final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.wechat.ui.WechatSettingsKt$WechatSettingsScreen$lambda$33$lambda$32$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Job jobWechatSettingsScreen$lambda$19 = WechatSettingsKt.WechatSettingsScreen$lambda$19(mutableState);
                if (jobWechatSettingsScreen$lambda$19 != null) {
                    Job.DefaultImpls.cancel$default(jobWechatSettingsScreen$lambda$19, (CancellationException) null, 1, (Object) null);
                }
            }
        };
    }
}
