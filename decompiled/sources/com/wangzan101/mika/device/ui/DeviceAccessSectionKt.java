package com.wangzan101.mika.device.ui;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.text.input.KeyboardType;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.settings.DeviceAccessConfig;
import com.wangzan101.mika.settings.DeviceAccessSettings;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DeviceAccessSection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u000e\u0010\u0007\u001a\u0004\u0018\u00010\b*\u00020\tH\u0002¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"DeviceAccessSection", "", "settings", "Lcom/wangzan101/mika/settings/DeviceAccessSettings;", "localTasks", "", "(Lcom/wangzan101/mika/settings/DeviceAccessSettings;ZLandroidx/compose/runtime/Composer;II)V", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "Landroid/content/Context;", "app_release", "config", "Lcom/wangzan101/mika/settings/DeviceAccessConfig;", "editing", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "value", "", "repeat", "busy", "failed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccessSectionKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DeviceAccessSection$lambda$23(DeviceAccessSettings deviceAccessSettings, boolean z, int i, int i2, Composer composer, int i3) {
        DeviceAccessSection(deviceAccessSettings, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ String access$DeviceAccessSection$lambda$11(MutableState mutableState) {
        return DeviceAccessSection$lambda$11(mutableState);
    }

    public static final /* synthetic */ boolean access$DeviceAccessSection$lambda$14(MutableState mutableState) {
        return DeviceAccessSection$lambda$14(mutableState);
    }

    public static final /* synthetic */ CredentialKind access$DeviceAccessSection$lambda$5(MutableState mutableState) {
        return DeviceAccessSection$lambda$5(mutableState);
    }

    public static final /* synthetic */ String access$DeviceAccessSection$lambda$8(MutableState mutableState) {
        return DeviceAccessSection$lambda$8(mutableState);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:57:0x015d  */
    /* JADX WARN: Code duplicated, block: B:60:0x018c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0191  */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:77:0x021b  */
    /* JADX WARN: Code duplicated, block: B:79:0x024c  */
    /* JADX WARN: Code duplicated, block: B:80:0x024f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0261  */
    /* JADX WARN: Code duplicated, block: B:85:0x026c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0282  */
    /* JADX WARN: Code duplicated, block: B:92:0x028d  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public static final void DeviceAccessSection(final DeviceAccessSettings settings, boolean z, Composer composer, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        Object objRememberedValue;
        CoroutineScope coroutineScope;
        Object objRememberedValue2;
        final MutableState mutableState;
        Object objRememberedValue3;
        MutableState mutableState2;
        Object objRememberedValue4;
        MutableState mutableState3;
        Object objRememberedValue5;
        MutableState mutableState4;
        Object objRememberedValue6;
        MutableState mutableState5;
        Object objRememberedValue7;
        MutableState mutableState6;
        Activity activity;
        final Window window;
        boolean zChangedInstance;
        Object objRememberedValue8;
        int i4;
        int i5;
        int i6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1513568470);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(settings) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i3 & 19) == 18 || !composerStartRestartGroup.getSkipping()) {
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1513568470, i3, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection (DeviceAccessSection.kt:46)");
                }
                State stateCollectAsState = SnapshotStateKt.collectAsState(settings.getConfig(), null, composerStartRestartGroup, 0, 1);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CredentialKind.Pin, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState4 = (MutableState) objRememberedValue5;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState5 = (MutableState) objRememberedValue6;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(1849434622);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                mutableState6 = (MutableState) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                activity = activity((Context) objConsume);
                if (activity != null) {
                    window = activity.getWindow();
                } else {
                    window = null;
                }
                Boolean boolValueOf = Boolean.valueOf(DeviceAccessSection$lambda$2(mutableState));
                composerStartRestartGroup.startReplaceGroup(-1633490746);
                zChangedInstance = composerStartRestartGroup.changedInstance(window);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceAccessSectionKt.DeviceAccessSection$lambda$21$lambda$20(window, mutableState, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.DisposableEffect(boolValueOf, window, (Function1) objRememberedValue8, composerStartRestartGroup, 0);
                if (z3) {
                    i4 = R.string.device_local_group;
                } else {
                    i4 = R.string.device_access_group;
                }
                RowsKt.GroupLabel(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-45430659, true, new AnonymousClass2(z3, stateCollectAsState, coroutineScope, settings, mutableState5, mutableState6, mutableState2, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (z3) {
                    i5 = R.string.device_local_foot;
                } else {
                    i5 = R.string.device_access_foot;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
                composerStartRestartGroup.startReplaceGroup(1454715327);
                if (DeviceAccessSection$lambda$2(mutableState)) {
                    SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-67538344, true, new AnonymousClass3(mutableState2, mutableState5, mutableState3, mutableState4, coroutineScope, settings, mutableState, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                    if (DeviceAccessSection$lambda$5(mutableState2) == CredentialKind.Pin) {
                        i6 = R.string.device_access_pin_hint;
                    } else {
                        i6 = R.string.device_access_password_hint;
                    }
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (DeviceAccessSection$lambda$17(mutableState6)) {
                    RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_access_save_failed, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z2 = z3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return DeviceAccessSectionKt.DeviceAccessSection$lambda$23(settings, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) == 18) {
            if (i7 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1513568470, i3, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection (DeviceAccessSection.kt:46)");
            }
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(settings.getConfig(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CredentialKind.Pin, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState5 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            activity = activity((Context) objConsume2);
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            Boolean boolValueOf2 = Boolean.valueOf(DeviceAccessSection$lambda$2(mutableState));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(window);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.DeviceAccessSection$lambda$21$lambda$20(window, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.DeviceAccessSection$lambda$21$lambda$20(window, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(boolValueOf2, window, (Function1) objRememberedValue8, composerStartRestartGroup, 0);
            if (z3) {
                i4 = R.string.device_local_group;
            } else {
                i4 = R.string.device_access_group;
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-45430659, true, new AnonymousClass2(z3, stateCollectAsState2, coroutineScope, settings, mutableState5, mutableState6, mutableState2, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (z3) {
                i5 = R.string.device_local_foot;
            } else {
                i5 = R.string.device_access_foot;
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1454715327);
            if (DeviceAccessSection$lambda$2(mutableState)) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-67538344, true, new AnonymousClass3(mutableState2, mutableState5, mutableState3, mutableState4, coroutineScope, settings, mutableState, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (DeviceAccessSection$lambda$5(mutableState2) == CredentialKind.Pin) {
                    i6 = R.string.device_access_pin_hint;
                } else {
                    i6 = R.string.device_access_password_hint;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (DeviceAccessSection$lambda$17(mutableState6)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_access_save_failed, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        } else {
            if (i7 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1513568470, i3, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection (DeviceAccessSection.kt:46)");
            }
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(settings.getConfig(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CredentialKind.Pin, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState3 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState4 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState5 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            mutableState6 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext3);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            activity = activity((Context) objConsume3);
            if (activity != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            Boolean boolValueOf3 = Boolean.valueOf(DeviceAccessSection$lambda$2(mutableState));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            zChangedInstance = composerStartRestartGroup.changedInstance(window);
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.DeviceAccessSection$lambda$21$lambda$20(window, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.DeviceAccessSection$lambda$21$lambda$20(window, mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(boolValueOf3, window, (Function1) objRememberedValue8, composerStartRestartGroup, 0);
            if (z3) {
                i4 = R.string.device_local_group;
            } else {
                i4 = R.string.device_access_group;
            }
            RowsKt.GroupLabel(StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0), null, composerStartRestartGroup, 0, 2);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-45430659, true, new AnonymousClass2(z3, stateCollectAsState3, coroutineScope, settings, mutableState5, mutableState6, mutableState2, mutableState), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            if (z3) {
                i5 = R.string.device_local_foot;
            } else {
                i5 = R.string.device_access_foot;
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i5, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            composerStartRestartGroup.startReplaceGroup(1454715327);
            if (DeviceAccessSection$lambda$2(mutableState)) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-67538344, true, new AnonymousClass3(mutableState2, mutableState5, mutableState3, mutableState4, coroutineScope, settings, mutableState, mutableState6), composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
                if (DeviceAccessSection$lambda$5(mutableState2) == CredentialKind.Pin) {
                    i6 = R.string.device_access_pin_hint;
                } else {
                    i6 = R.string.device_access_password_hint;
                }
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(i6, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (DeviceAccessSection$lambda$17(mutableState6)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.device_access_save_failed, composerStartRestartGroup, 0), null, 0L, composerStartRestartGroup, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z2 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DeviceAccessSectionKt.DeviceAccessSection$lambda$23(settings, z2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceAccessSection$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CredentialKind DeviceAccessSection$lambda$5(MutableState<CredentialKind> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceAccessSection$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DeviceAccessSection$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DeviceAccessSection$lambda$14(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean DeviceAccessSection$lambda$17(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult DeviceAccessSection$lambda$21$lambda$20(final Window window, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        boolean z = false;
        if (window != null && (attributes = window.getAttributes()) != null && (attributes.flags & 8192) == 0) {
            z = true;
        }
        final boolean z2 = true ^ z;
        if (DeviceAccessSection$lambda$2(mutableState) && window != null) {
            window.addFlags(8192);
        }
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$lambda$21$lambda$20$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                Window window2;
                if (!DeviceAccessSectionKt.DeviceAccessSection$lambda$2(mutableState) || z2 || (window2 = window) == null) {
                    return;
                }
                window2.clearFlags(8192);
            }
        };
    }

    static /* synthetic */ void DeviceAccessSection$change$default(CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 16) != 0) {
            function1 = new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        DeviceAccessSection$change(coroutineScope, mutableState, mutableState2, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$change(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Function0<Unit> function0, Function0<Unit> function1) {
        if (DeviceAccessSection$lambda$14(mutableState)) {
            return;
        }
        DeviceAccessSection$lambda$15(mutableState, true);
        DeviceAccessSection$lambda$18(mutableState2, false);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new DeviceAccessSectionKt$DeviceAccessSection$change$2(function1, function0, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$closeEditor(MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Boolean> mutableState3) {
        mutableState.setValue("");
        mutableState2.setValue("");
        DeviceAccessSection$lambda$3(mutableState3, false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceAccessSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ State<DeviceAccessConfig> $config$delegate;
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ MutableState<CredentialKind> $kind$delegate;
        final /* synthetic */ boolean $localTasks;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ DeviceAccessSettings $settings;

        AnonymousClass2(boolean z, State<DeviceAccessConfig> state, CoroutineScope coroutineScope, DeviceAccessSettings deviceAccessSettings, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<CredentialKind> mutableState3, MutableState<Boolean> mutableState4) {
            this.$localTasks = z;
            this.$config$delegate = state;
            this.$scope = coroutineScope;
            this.$settings = deviceAccessSettings;
            this.$busy$delegate = mutableState;
            this.$failed$delegate = mutableState2;
            this.$kind$delegate = mutableState3;
            this.$editing$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: DeviceAccessSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<RowScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $busy$delegate;
            final /* synthetic */ State<DeviceAccessConfig> $config$delegate;
            final /* synthetic */ MutableState<Boolean> $failed$delegate;
            final /* synthetic */ boolean $localTasks;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ DeviceAccessSettings $settings;

            AnonymousClass1(boolean z, CoroutineScope coroutineScope, DeviceAccessSettings deviceAccessSettings, State<DeviceAccessConfig> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                this.$localTasks = z;
                this.$scope = coroutineScope;
                this.$settings = deviceAccessSettings;
                this.$config$delegate = state;
                this.$busy$delegate = mutableState;
                this.$failed$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope ListRow, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1013130718, i, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection.<anonymous>.<anonymous> (DeviceAccessSection.kt:79)");
                }
                boolean localEnabled = this.$localTasks ? DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getLocalEnabled() : DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getEnabled();
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changed(this.$localTasks) | composer.changedInstance(this.$settings);
                final boolean z = this.$localTasks;
                final DeviceAccessSettings deviceAccessSettings = this.$settings;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$busy$delegate;
                final MutableState<Boolean> mutableState2 = this.$failed$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DeviceAccessSectionKt.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1(z, deviceAccessSettings, coroutineScope, mutableState, mutableState2, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                composer.endReplaceGroup();
                ControlsKt.MikaSwitch(localEnabled, function1, TestTagKt.testTag(Modifier.INSTANCE, this.$localTasks ? "device-access-local-enabled" : "device-access-enabled"), !DeviceAccessSectionKt.DeviceAccessSection$lambda$14(this.$busy$delegate), composer, 0, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(final boolean z, final DeviceAccessSettings deviceAccessSettings, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, final boolean z2) {
                DeviceAccessSectionKt.DeviceAccessSection$change$default(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass2.AnonymousClass1.invoke$lambda$2$lambda$1$lambda$0(z, deviceAccessSettings, z2);
                    }
                }, null, 16, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(boolean z, DeviceAccessSettings deviceAccessSettings, boolean z2) {
                if (z) {
                    deviceAccessSettings.setLocalEnabled(z2);
                } else {
                    deviceAccessSettings.setEnabled(z2);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: DeviceAccessSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $busy$delegate;
            final /* synthetic */ MutableState<Boolean> $failed$delegate;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ DeviceAccessSettings $settings;

            AnonymousClass3(CoroutineScope coroutineScope, DeviceAccessSettings deviceAccessSettings, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                this.$scope = coroutineScope;
                this.$settings = deviceAccessSettings;
                this.$busy$delegate = mutableState;
                this.$failed$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(final DeviceAccessSettings deviceAccessSettings, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2) {
                DeviceAccessSectionKt.DeviceAccessSection$change$default(coroutineScope, mutableState, mutableState2, new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass2.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(deviceAccessSettings);
                    }
                }, null, 16, null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(DeviceAccessSettings deviceAccessSettings) {
                deviceAccessSettings.clearCredential();
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1367498415, i, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection.<anonymous>.<anonymous> (DeviceAccessSection.kt:93)");
                }
                String strStringResource = StringResources_androidKt.stringResource(R.string.device_access_clear, composer, 0);
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$settings);
                final DeviceAccessSettings deviceAccessSettings = this.$settings;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Boolean> mutableState = this.$busy$delegate;
                final MutableState<Boolean> mutableState2 = this.$failed$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$3$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DeviceAccessSectionKt.AnonymousClass2.AnonymousClass3.invoke$lambda$2$lambda$1(deviceAccessSettings, coroutineScope, mutableState, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, ButtonKind.Tonal, ButtonSize.Small, !DeviceAccessSectionKt.DeviceAccessSection$lambda$14(this.$busy$delegate), composer, 27648, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, State state, MutableState mutableState2, MutableState mutableState3) {
            if (!DeviceAccessSectionKt.DeviceAccessSection$lambda$14(mutableState)) {
                CredentialKind kind = DeviceAccessSectionKt.DeviceAccessSection$lambda$0(state).getKind();
                if (kind == null) {
                    kind = CredentialKind.Pin;
                }
                DeviceAccessSectionKt.DeviceAccessSection$lambda$6(mutableState2, kind);
                DeviceAccessSectionKt.DeviceAccessSection$lambda$3(mutableState3, true);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-45430659, i, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection.<anonymous> (DeviceAccessSection.kt:76)");
            }
            RowsKt.m9161ListRowkE2Emc(this.$localTasks ? MikaIcons.INSTANCE.getPhone() : MikaIcons.INSTANCE.getDesktop(), StringResources_androidKt.stringResource(this.$localTasks ? R.string.device_local_title : R.string.device_access_title, composer, 0), null, true, 0L, null, null, null, 0L, null, null, 0, StringResources_androidKt.stringResource(this.$localTasks ? R.string.device_local_sub : R.string.device_access_sub, composer, 0), ComposableLambdaKt.rememberComposableLambda(1013130718, true, new AnonymousClass1(this.$localTasks, this.$scope, this.$settings, this.$config$delegate, this.$busy$delegate, this.$failed$delegate), composer, 54), composer, 3072, 3072, 4084);
            if (DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getBlocked()) {
                i2 = R.string.device_access_blocked;
            } else if (DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getKind() == CredentialKind.Pin) {
                i2 = R.string.device_access_pin_saved;
            } else {
                i2 = DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getKind() == CredentialKind.Password ? R.string.device_access_password_saved : R.string.device_access_no_credential;
            }
            ImageVector key = MikaIcons.INSTANCE.getKey();
            String strStringResource = StringResources_androidKt.stringResource(R.string.device_access_credential, composer, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(i2, composer, 0);
            TileTone tileTone = DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getBlocked() ? TileTone.Bad : TileTone.Neutral;
            composer.startReplaceGroup(-1224400529);
            boolean zChanged = composer.changed(this.$config$delegate);
            final MutableState<Boolean> mutableState = this.$busy$delegate;
            final State<DeviceAccessConfig> state = this.$config$delegate;
            final MutableState<CredentialKind> mutableState2 = this.$kind$delegate;
            final MutableState<Boolean> mutableState3 = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, state, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(key, strStringResource, strStringResource2, false, 0L, tileTone, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, 6, 0, 15832);
            if (DeviceAccessSectionKt.DeviceAccessSection$lambda$0(this.$config$delegate).getKind() != null && !DeviceAccessSectionKt.DeviceAccessSection$lambda$2(this.$editing$delegate)) {
                PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-1367498415, true, new AnonymousClass3(this.$scope, this.$settings, this.$busy$delegate, this.$failed$delegate), composer, 54), composer, 48, 1);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceAccessSection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ MutableState<CredentialKind> $kind$delegate;
        final /* synthetic */ MutableState<String> $repeat$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ DeviceAccessSettings $settings;
        final /* synthetic */ MutableState<String> $value$delegate;

        AnonymousClass3(MutableState<CredentialKind> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, CoroutineScope coroutineScope, DeviceAccessSettings deviceAccessSettings, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6) {
            this.$kind$delegate = mutableState;
            this.$busy$delegate = mutableState2;
            this.$value$delegate = mutableState3;
            this.$repeat$delegate = mutableState4;
            this.$scope = coroutineScope;
            this.$settings = deviceAccessSettings;
            this.$editing$delegate = mutableState5;
            this.$failed$delegate = mutableState6;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            DeviceAccessSectionKt.DeviceAccessSection$lambda$6(mutableState, CredentialKind.Pin);
            DeviceAccessSectionKt.DeviceAccessSection$lambda$9(mutableState2, "");
            DeviceAccessSectionKt.DeviceAccessSection$lambda$12(mutableState3, "");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            DeviceAccessSectionKt.DeviceAccessSection$lambda$6(mutableState, CredentialKind.Password);
            DeviceAccessSectionKt.DeviceAccessSection$lambda$9(mutableState2, "");
            DeviceAccessSectionKt.DeviceAccessSection$lambda$12(mutableState3, "");
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!DeviceAccessSectionKt.DeviceAccessSection$lambda$14(mutableState)) {
                DeviceAccessSectionKt.DeviceAccessSection$lambda$9(mutableState2, StringsKt.take(it, 64));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(MutableState mutableState, MutableState mutableState2, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!DeviceAccessSectionKt.DeviceAccessSection$lambda$14(mutableState)) {
                DeviceAccessSectionKt.DeviceAccessSection$lambda$12(mutableState2, StringsKt.take(it, 64));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$5, reason: invalid class name */
        /* JADX INFO: compiled from: DeviceAccessSection.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $busy$delegate;
            final /* synthetic */ MutableState<Boolean> $editing$delegate;
            final /* synthetic */ MutableState<Boolean> $failed$delegate;
            final /* synthetic */ MutableState<CredentialKind> $kind$delegate;
            final /* synthetic */ MutableState<String> $repeat$delegate;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ DeviceAccessSettings $settings;
            final /* synthetic */ MutableState<String> $value$delegate;

            AnonymousClass5(CoroutineScope coroutineScope, DeviceAccessSettings deviceAccessSettings, MutableState<CredentialKind> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6) {
                this.$scope = coroutineScope;
                this.$settings = deviceAccessSettings;
                this.$kind$delegate = mutableState;
                this.$value$delegate = mutableState2;
                this.$repeat$delegate = mutableState3;
                this.$editing$delegate = mutableState4;
                this.$busy$delegate = mutableState5;
                this.$failed$delegate = mutableState6;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1(MutableState mutableState, MutableState mutableState2, final DeviceAccessSettings deviceAccessSettings, MutableState mutableState3, MutableState mutableState4, CoroutineScope coroutineScope, MutableState mutableState5, MutableState mutableState6) {
                final CredentialKind credentialKindDeviceAccessSection$lambda$5 = DeviceAccessSectionKt.DeviceAccessSection$lambda$5(mutableState);
                final String strDeviceAccessSection$lambda$8 = DeviceAccessSectionKt.DeviceAccessSection$lambda$8(mutableState2);
                DeviceAccessSectionKt.DeviceAccessSection$change(coroutineScope, mutableState5, mutableState6, new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass3.AnonymousClass5.invoke$lambda$2$lambda$1$lambda$0(deviceAccessSettings, credentialKindDeviceAccessSection$lambda$5, strDeviceAccessSection$lambda$8);
                    }
                }, new DeviceAccessSectionKt$DeviceAccessSection$3$5$1$1$2(mutableState2, mutableState3, mutableState4));
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(DeviceAccessSettings deviceAccessSettings, CredentialKind credentialKind, String str) {
                deviceAccessSettings.setCredential(credentialKind, str);
                return Unit.INSTANCE;
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v6 ??, still in use, count: 1, list:
                  (r13v6 ?? I:java.lang.Object) from 0x005e: INVOKE (r12v0 ?? I:androidx.compose.runtime.Composer), (r13v6 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:134)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            public final void invoke(
            /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v6 ??, still in use, count: 1, list:
                  (r13v6 ?? I:java.lang.Object) from 0x005e: INVOKE (r12v0 ?? I:androidx.compose.runtime.Composer), (r13v6 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:134)
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                */
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-67538344, i, -1, "com.wangzan101.mika.device.ui.DeviceAccessSection.<anonymous> (DeviceAccessSection.kt:99)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.device_access_pin, composer, 0);
            boolean z = DeviceAccessSectionKt.DeviceAccessSection$lambda$5(this.$kind$delegate) == CredentialKind.Pin;
            boolean z2 = !DeviceAccessSectionKt.DeviceAccessSection$lambda$14(this.$busy$delegate);
            composer.startReplaceGroup(-1746271574);
            final MutableState<CredentialKind> mutableState = this.$kind$delegate;
            final MutableState<String> mutableState2 = this.$value$delegate;
            final MutableState<String> mutableState3 = this.$repeat$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource, z, (Function0) objRememberedValue, null, true, z2, null, null, null, null, null, composer, 24960, 0, 1992);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.device_access_password, composer, 0);
            boolean z3 = DeviceAccessSectionKt.DeviceAccessSection$lambda$5(this.$kind$delegate) == CredentialKind.Password;
            composer.startReplaceGroup(-1746271574);
            final MutableState<CredentialKind> mutableState4 = this.$kind$delegate;
            final MutableState<String> mutableState5 = this.$value$delegate;
            final MutableState<String> mutableState6 = this.$repeat$delegate;
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeviceAccessSectionKt.AnonymousClass3.invoke$lambda$3$lambda$2(mutableState4, mutableState5, mutableState6);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            RowsKt.RadioRow(strStringResource2, z3, (Function0) objRememberedValue2, null, false, !DeviceAccessSectionKt.DeviceAccessSection$lambda$14(this.$busy$delegate), null, null, null, null, null, composer, 384, 0, 2008);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.device_access_value, composer, 0);
            String strDeviceAccessSection$lambda$8 = DeviceAccessSectionKt.DeviceAccessSection$lambda$8(this.$value$delegate);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.device_access_value_hint, composer, 0);
            int iM6023getNumberPasswordPjHm6EE = DeviceAccessSectionKt.DeviceAccessSection$lambda$5(this.$kind$delegate) == CredentialKind.Pin ? KeyboardType.INSTANCE.m6023getNumberPasswordPjHm6EE() : KeyboardType.INSTANCE.m6024getPasswordPjHm6EE();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "device-access-credential");
            composer.startReplaceGroup(-1633490746);
            final MutableState<Boolean> mutableState7 = this.$busy$delegate;
            final MutableState<String> mutableState8 = this.$value$delegate;
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.AnonymousClass3.invoke$lambda$5$lambda$4(mutableState7, mutableState8, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strStringResource3, strDeviceAccessSection$lambda$8, (Function1) objRememberedValue3, strStringResource4, false, iM6023getNumberPasswordPjHm6EE, true, 0.0f, modifierTestTag, null, null, null, null, composer, 102236544, 0, 7824);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.device_access_repeat, composer, 0);
            String strDeviceAccessSection$lambda$11 = DeviceAccessSectionKt.DeviceAccessSection$lambda$11(this.$repeat$delegate);
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.device_access_repeat_hint, composer, 0);
            int iM6023getNumberPasswordPjHm6EE2 = DeviceAccessSectionKt.DeviceAccessSection$lambda$5(this.$kind$delegate) == CredentialKind.Pin ? KeyboardType.INSTANCE.m6023getNumberPasswordPjHm6EE() : KeyboardType.INSTANCE.m6024getPasswordPjHm6EE();
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.INSTANCE, "device-access-repeat");
            composer.startReplaceGroup(-1633490746);
            final MutableState<Boolean> mutableState9 = this.$busy$delegate;
            final MutableState<String> mutableState10 = this.$repeat$delegate;
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.device.ui.DeviceAccessSectionKt$DeviceAccessSection$3$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DeviceAccessSectionKt.AnonymousClass3.invoke$lambda$7$lambda$6(mutableState9, mutableState10, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            RowsKt.m9160InputRowzpcZPOU(strStringResource5, strDeviceAccessSection$lambda$11, (Function1) objRememberedValue4, strStringResource6, false, iM6023getNumberPasswordPjHm6EE2, true, 0.0f, modifierTestTag2, null, null, null, null, composer, 102236544, 0, 7824);
            PagePartsKt.RowActions(null, ComposableLambdaKt.rememberComposableLambda(-34753753, true, new AnonymousClass5(this.$scope, this.$settings, this.$kind$delegate, this.$value$delegate, this.$repeat$delegate, this.$editing$delegate, this.$busy$delegate, this.$failed$delegate), composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final Activity activity(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext == context) {
                baseContext = null;
            }
            if (baseContext != null) {
                return activity(baseContext);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeviceAccessConfig DeviceAccessSection$lambda$0(State<DeviceAccessConfig> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$6(MutableState<CredentialKind> mutableState, CredentialKind credentialKind) {
        mutableState.setValue(credentialKind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$9(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DeviceAccessSection$lambda$12(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
