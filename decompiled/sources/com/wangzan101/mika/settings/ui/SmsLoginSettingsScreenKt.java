package com.wangzan101.mika.settings.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.profileinstaller.ProfileVerifier;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.SmsLoginConsent;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aE\u0010\u0005\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\r0\nH\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"SmsLoginSettingsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SmsProfileEditor", "initial", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "onCancel", "onSave", "Lkotlin/Function1;", "", "", "", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "consent", "Lcom/wangzan101/mika/settings/SmsLoginConsent;", "permitted", "disclosure", "editing", UiStates.SELECTED, "error", "failed"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmsLoginSettingsScreen$lambda$35(Function0 function0, int i, Composer composer, int i2) {
        SmsLoginSettingsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmsProfileEditor$lambda$43(SmsLoginProfile smsLoginProfile, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        SmsProfileEditor(smsLoginProfile, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SmsLoginSettingsScreen(final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final MutableState mutableState;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1184512064);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(onBack) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1184512064, i2, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen (SmsLoginSettingsScreen.kt:30)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = PhoneServices.INSTANCE.of(context).getSmsLogin();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final SmsLoginRuntime smsLoginRuntime = (SmsLoginRuntime) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                objRememberedValue2 = ((MikaApp) applicationContext).getAppAccess();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final AppAccessStore appAccessStore = (AppAccessStore) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(appAccessStore);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$4$lambda$3(appAccessStore, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(appAccessStore, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composerStartRestartGroup, 0);
            State stateCollectAsState = SnapshotStateKt.collectAsState(smsLoginRuntime.getSettings().getState(), null, composerStartRestartGroup, 0, 1);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(smsLoginRuntime.permitted(context)), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(smsLoginRuntime);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$23$lambda$22(mutableState2, smsLoginRuntime, mutableState6, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            composerStartRestartGroup.endReplaceGroup();
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue9, composerStartRestartGroup, 0);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            composerStartRestartGroup.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(smsLoginRuntime) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(lifecycleOwner);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$27$lambda$26(lifecycleOwner, smsLoginRuntime, context, mutableState2, mutableState6, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue10, composerStartRestartGroup, 0);
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.sms_login_title, composerStartRestartGroup, 0), onBack, null, null, null, ComposableLambdaKt.rememberComposableLambda(-433904231, true, new AnonymousClass3(smsLoginRuntime, stateCollectAsState, mutableState3, mutableState6, mutableState5, mutableState4, context, mutableState2), composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            composerStartRestartGroup.startReplaceGroup(-149658706);
            if (SmsLoginSettingsScreen$lambda$13(mutableState4)) {
                SmsLoginProfile smsLoginProfileSmsLoginSettingsScreen$lambda$16 = SmsLoginSettingsScreen$lambda$16(mutableState5);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState4;
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$29$lambda$28(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState = mutableState4;
                }
                Function0 function0 = (Function0) objRememberedValue11;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1746271574);
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(smsLoginRuntime) | composerStartRestartGroup.changedInstance(context);
                Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function1() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$32$lambda$31(smsLoginRuntime, context, mutableState, (Map) obj));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                composerStartRestartGroup.endReplaceGroup();
                SmsProfileEditor(smsLoginProfileSmsLoginSettingsScreen$lambda$16, function0, (Function1) objRememberedValue12, composerStartRestartGroup, 48);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (SmsLoginSettingsScreen$lambda$10(mutableState3)) {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$34$lambda$33(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(1801071094, true, new AnonymousClass7(smsLoginRuntime, context, managedActivityResultLauncherRememberLauncherForActivityResult, mutableState3, mutableState2, mutableState6), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(13201272, true, new AnonymousClass8(mutableState3), composerStartRestartGroup, 54), null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.m8513getLambda$1774668550$app_release(), ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$1626363835$app_release(), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
            } else {
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$35(onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SmsLoginSettingsScreen$lambda$4$lambda$3(AppAccessStore appAccessStore, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AutoCloseable autoCloseableProtectUi = appAccessStore.protectUi();
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$lambda$4$lambda$3$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() throws Exception {
                autoCloseableProtectUi.close();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SmsLoginSettingsScreen$lambda$7(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SmsLoginSettingsScreen$lambda$10(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SmsLoginSettingsScreen$lambda$13(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final SmsLoginProfile SmsLoginSettingsScreen$lambda$16(MutableState<SmsLoginProfile> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SmsLoginSettingsScreen$lambda$19(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$save(SmsLoginRuntime smsLoginRuntime, MutableState<Boolean> mutableState, boolean z) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            smsLoginRuntime.getSettings().setEnabled(z);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        SmsLoginSettingsScreen$lambda$20(mutableState, Result.m9755isFailureimpl(objM9749constructorimpl));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmsLoginSettingsScreen$lambda$23$lambda$22(MutableState mutableState, SmsLoginRuntime smsLoginRuntime, MutableState mutableState2, boolean z) {
        SmsLoginSettingsScreen$lambda$8(mutableState, z);
        if (z) {
            SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState2, true);
        } else {
            SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState2, false);
            SmsLoginSettingsScreen$lambda$20(mutableState2, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SmsLoginSettingsScreen$lambda$27$lambda$26(final LifecycleOwner lifecycleOwner, final SmsLoginRuntime smsLoginRuntime, final Context context, final MutableState mutableState, final MutableState mutableState2, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$27$lambda$26$lambda$24(smsLoginRuntime, context, mutableState, mutableState2, lifecycleOwner2, event);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$lambda$27$lambda$26$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycleOwner.getLifecycle().removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$27$lambda$26$lambda$24(SmsLoginRuntime smsLoginRuntime, Context context, MutableState mutableState, MutableState mutableState2, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            SmsLoginSettingsScreen$lambda$8(mutableState, smsLoginRuntime.permitted(context));
            if (SmsLoginSettingsScreen$lambda$7(mutableState) || !smsLoginRuntime.getSettings().getState().getValue().getEnabled()) {
                return;
            }
            SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState2, false);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<SmsLoginConsent> $consent$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $disclosure$delegate;
        final /* synthetic */ MutableState<Boolean> $editing$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $permitted$delegate;
        final /* synthetic */ SmsLoginRuntime $runtime;
        final /* synthetic */ MutableState<SmsLoginProfile> $selected$delegate;

        AnonymousClass3(SmsLoginRuntime smsLoginRuntime, State<SmsLoginConsent> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<SmsLoginProfile> mutableState3, MutableState<Boolean> mutableState4, Context context, MutableState<Boolean> mutableState5) {
            this.$runtime = smsLoginRuntime;
            this.$consent$delegate = state;
            this.$disclosure$delegate = mutableState;
            this.$error$delegate = mutableState2;
            this.$selected$delegate = mutableState3;
            this.$editing$delegate = mutableState4;
            this.$context = context;
            this.$permitted$delegate = mutableState5;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ State<SmsLoginConsent> $consent$delegate;
            final /* synthetic */ MutableState<Boolean> $disclosure$delegate;
            final /* synthetic */ MutableState<Boolean> $error$delegate;
            final /* synthetic */ SmsLoginRuntime $runtime;

            AnonymousClass1(SmsLoginRuntime smsLoginRuntime, State<SmsLoginConsent> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
                this.$runtime = smsLoginRuntime;
                this.$consent$delegate = state;
                this.$disclosure$delegate = mutableState;
                this.$error$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1773502438, i, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous>.<anonymous> (SmsLoginSettingsScreen.kt:62)");
                }
                ImageVector shield = MikaIcons.INSTANCE.getShield();
                String strStringResource = StringResources_androidKt.stringResource(R.string.sms_login_enable, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.sms_login_default_off, composer, 0);
                composer.startReplaceGroup(-1224400529);
                boolean zChangedInstance = composer.changedInstance(this.$runtime) | composer.changed(this.$consent$delegate);
                final State<SmsLoginConsent> state = this.$consent$delegate;
                final MutableState<Boolean> mutableState = this.$disclosure$delegate;
                final SmsLoginRuntime smsLoginRuntime = this.$runtime;
                final MutableState<Boolean> mutableState2 = this.$error$delegate;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SmsLoginSettingsScreenKt.AnonymousClass3.AnonymousClass1.invoke$lambda$1$lambda$0(state, mutableState, smsLoginRuntime, mutableState2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                final SmsLoginRuntime smsLoginRuntime2 = this.$runtime;
                final State<SmsLoginConsent> state2 = this.$consent$delegate;
                final MutableState<Boolean> mutableState3 = this.$disclosure$delegate;
                final MutableState<Boolean> mutableState4 = this.$error$delegate;
                RowsKt.m9161ListRowkE2Emc(shield, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-97331099, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt.SmsLoginSettingsScreen.3.1.2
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
                            ComposerKt.traceEventStart(-97331099, i2, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SmsLoginSettingsScreen.kt:64)");
                        }
                        boolean enabled = SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$5(state2).getEnabled();
                        composer2.startReplaceGroup(-1746271574);
                        boolean zChangedInstance2 = composer2.changedInstance(smsLoginRuntime2);
                        MutableState<Boolean> mutableState5 = mutableState3;
                        SmsLoginRuntime smsLoginRuntime3 = smsLoginRuntime2;
                        MutableState<Boolean> mutableState6 = mutableState4;
                        SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1 smsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1RememberedValue = composer2.rememberedValue();
                        if (zChangedInstance2 || smsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                            smsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1RememberedValue = new SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1(mutableState5, smsLoginRuntime3, mutableState6);
                            composer2.updateRememberedValue(smsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1RememberedValue);
                        }
                        composer2.endReplaceGroup();
                        ControlsKt.MikaSwitch(enabled, (Function1) ((KFunction) smsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$1$2$1$1RememberedValue), TestTagKt.testTag(Modifier.INSTANCE, "sms-login-enabled"), false, composer2, 384, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 3078, 3072, 7664);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(State state, MutableState mutableState, SmsLoginRuntime smsLoginRuntime, MutableState mutableState2) {
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$toggle(mutableState, smsLoginRuntime, mutableState2, !SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$5(state).getEnabled());
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState, MutableState mutableState2) {
            SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$17(mutableState, null);
            SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$14(mutableState2, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<Boolean> $permitted$delegate;

            AnonymousClass4(Context context, MutableState<Boolean> mutableState) {
                this.$context = context;
                this.$permitted$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
                Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
                if ((i & 17) == 16 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-924915377, i, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous>.<anonymous> (SmsLoginSettingsScreen.kt:78)");
                }
                ImageVector shield = MikaIcons.INSTANCE.getShield();
                String strStringResource = StringResources_androidKt.stringResource(R.string.sms_login_permission, composer, 0);
                String strStringResource2 = StringResources_androidKt.stringResource(SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$7(this.$permitted$delegate) ? R.string.state_on : R.string.state_off, composer, 0);
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$context);
                final Context context = this.$context;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SmsLoginSettingsScreenKt.AnonymousClass3.AnonymousClass4.invoke$lambda$1$lambda$0(context);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(shield, strStringResource, strStringResource2, true, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$795352590$app_release(), composer, 3078, 3072, 7664);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Context context) {
                context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.parse("package:" + context.getPackageName())));
                return Unit.INSTANCE;
            }
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-433904231, i, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous> (SmsLoginSettingsScreen.kt:61)");
            }
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(1773502438, true, new AnonymousClass1(this.$runtime, this.$consent$delegate, this.$disclosure$delegate, this.$error$delegate), composer, 54), composer, 48, 1);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.sms_login_limits, composer, 0), null, 0L, composer, 0, 6);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_profile_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            composer.startReplaceGroup(-1633490746);
            final MutableState<SmsLoginProfile> mutableState = this.$selected$delegate;
            final MutableState<Boolean> mutableState2 = this.$editing$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmsLoginSettingsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.m8512getLambda$1337638404$app_release(), composer, 805306374, 510);
            composer.startReplaceGroup(-370119411);
            List<SmsLoginProfile> profiles = SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$5(this.$consent$delegate).getProfiles();
            SmsLoginRuntime smsLoginRuntime = this.$runtime;
            MutableState<SmsLoginProfile> mutableState3 = this.$selected$delegate;
            MutableState<Boolean> mutableState4 = this.$editing$delegate;
            MutableState<Boolean> mutableState5 = this.$error$delegate;
            Iterator<T> it = profiles.iterator();
            while (it.hasNext()) {
                SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-1428626172, true, new SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$3$3$1((SmsLoginProfile) it.next(), smsLoginRuntime, mutableState3, mutableState4, mutableState5), composer, 54), composer, 48, 1);
            }
            composer.endReplaceGroup();
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.sms_profile_help, composer, 0), null, 0L, composer, 0, 6);
            SurfacesKt.GroupCard(null, ComposableLambdaKt.rememberComposableLambda(-924915377, true, new AnonymousClass4(this.$context, this.$permitted$delegate), composer, 54), composer, 48, 1);
            if (SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$19(this.$error$delegate)) {
                RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.sms_login_error, composer, 0), null, 0L, composer, 0, 6);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$toggle(MutableState<Boolean> mutableState, SmsLoginRuntime smsLoginRuntime, MutableState<Boolean> mutableState2, boolean z) {
        if (z) {
            SmsLoginSettingsScreen$lambda$11(mutableState, true);
        } else {
            SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmsLoginSettingsScreen$lambda$29$lambda$28(MutableState mutableState) {
        SmsLoginSettingsScreen$lambda$14(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SmsLoginSettingsScreen$lambda$32$lambda$31(SmsLoginRuntime smsLoginRuntime, Context context, MutableState mutableState, Map fields) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(fields, "fields");
        String strSigner = smsLoginRuntime.signer(context, (String) MapsKt.getValue(fields, KnowledgeIndex.APP));
        if (strSigner == null) {
            return false;
        }
        SmsLoginProfile smsLoginProfile = new SmsLoginProfile((String) MapsKt.getValue(fields, KnowledgeIndex.APP), strSigner, (String) MapsKt.getValue(fields, "sender"), (String) MapsKt.getValue(fields, "signature"), (String) MapsKt.getValue(fields, "account"), (String) MapsKt.getValue(fields, "marker"), (String) MapsKt.getValue(fields, "accountField"), (String) MapsKt.getValue(fields, "codeField"), (String) MapsKt.getValue(fields, "send"), (String) MapsKt.getValue(fields, "login"), (String) MapsKt.getValue(fields, "success"), (String) MapsKt.getValue(fields, "successText"), (String) MapsKt.getValue(fields, "successAccount"));
        try {
            Result.Companion companion = Result.INSTANCE;
            smsLoginRuntime.getSettings().saveProfile(smsLoginProfile);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        if (zM9756isSuccessimpl) {
            SmsLoginSettingsScreen$lambda$14(mutableState, false);
        }
        return zM9756isSuccessimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmsLoginSettingsScreen$lambda$34$lambda$33(MutableState mutableState) {
        SmsLoginSettingsScreen$lambda$11(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$7, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $disclosure$delegate;
        final /* synthetic */ MutableState<Boolean> $error$delegate;
        final /* synthetic */ MutableState<Boolean> $permitted$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<String, Boolean> $request;
        final /* synthetic */ SmsLoginRuntime $runtime;

        AnonymousClass7(SmsLoginRuntime smsLoginRuntime, Context context, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
            this.$runtime = smsLoginRuntime;
            this.$context = context;
            this.$request = managedActivityResultLauncher;
            this.$disclosure$delegate = mutableState;
            this.$permitted$delegate = mutableState2;
            this.$error$delegate = mutableState3;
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
                ComposerKt.traceEventStart(1801071094, i, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous> (SmsLoginSettingsScreen.kt:97)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$runtime) | composer.changedInstance(this.$context) | composer.changedInstance(this.$request);
            final SmsLoginRuntime smsLoginRuntime = this.$runtime;
            final Context context = this.$context;
            final ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher = this.$request;
            final MutableState<Boolean> mutableState = this.$disclosure$delegate;
            final MutableState<Boolean> mutableState2 = this.$permitted$delegate;
            final MutableState<Boolean> mutableState3 = this.$error$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$7$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmsLoginSettingsScreenKt.AnonymousClass7.invoke$lambda$1$lambda$0(smsLoginRuntime, context, managedActivityResultLauncher, mutableState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$2049013043$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(SmsLoginRuntime smsLoginRuntime, Context context, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
            SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$11(mutableState, false);
            if (smsLoginRuntime.permitted(context)) {
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$8(mutableState2, true);
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState3, true);
            } else {
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$8(mutableState2, false);
                SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$save(smsLoginRuntime, mutableState3, false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$8, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $disclosure$delegate;

        AnonymousClass8(MutableState<Boolean> mutableState) {
            this.$disclosure$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
            SmsLoginSettingsScreenKt.SmsLoginSettingsScreen$lambda$11(mutableState, false);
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
                ComposerKt.traceEventStart(13201272, i, -1, "com.wangzan101.mika.settings.ui.SmsLoginSettingsScreen.<anonymous> (SmsLoginSettingsScreen.kt:102)");
            }
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState = this.$disclosure$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsLoginSettingsScreen$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmsLoginSettingsScreenKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$261143221$app_release(), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void SmsProfileEditor(final SmsLoginProfile smsLoginProfile, final Function0<Unit> function0, final Function1<? super Map<String, String>, Boolean> function1, Composer composer, final int i) {
        List list;
        Object obj;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(265774264);
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(smsLoginProfile) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(265774264, i2, -1, "com.wangzan101.mika.settings.ui.SmsProfileEditor (SmsLoginSettingsScreen.kt:108)");
            }
            int i3 = i2;
            List listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(KnowledgeIndex.APP, Integer.valueOf(R.string.sms_profile_package)), TuplesKt.to("sender", Integer.valueOf(R.string.sms_login_sender)), TuplesKt.to("signature", Integer.valueOf(R.string.sms_login_signature)), TuplesKt.to("account", Integer.valueOf(R.string.sms_profile_accountvalue)), TuplesKt.to("marker", Integer.valueOf(R.string.sms_login_account)), TuplesKt.to("accountField", Integer.valueOf(R.string.sms_profile_accountfield)), TuplesKt.to("codeField", Integer.valueOf(R.string.sms_profile_codefield)), TuplesKt.to("send", Integer.valueOf(R.string.sms_profile_sendbutton)), TuplesKt.to("login", Integer.valueOf(R.string.sms_profile_loginbutton)), TuplesKt.to("success", Integer.valueOf(R.string.sms_profile_successview)), TuplesKt.to("successText", Integer.valueOf(R.string.sms_profile_successtext)), TuplesKt.to("successAccount", Integer.valueOf(R.string.sms_profile_successaccount))});
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(smsLoginProfile);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
                for (Iterator it = listListOf.iterator(); it.hasNext(); it = it) {
                    snapshotStateMapMutableStateMapOf.put(((Pair) it.next()).getFirst(), "");
                    listListOf = listListOf;
                }
                list = listListOf;
                if (smsLoginProfile != null) {
                    snapshotStateMapMutableStateMapOf.putAll(MapsKt.mapOf(TuplesKt.to(KnowledgeIndex.APP, smsLoginProfile.getApp()), TuplesKt.to("sender", smsLoginProfile.getSender()), TuplesKt.to("signature", smsLoginProfile.getSignature()), TuplesKt.to("account", smsLoginProfile.getAccount()), TuplesKt.to("marker", smsLoginProfile.getAccountMarker()), TuplesKt.to("accountField", smsLoginProfile.getAccountField()), TuplesKt.to("codeField", smsLoginProfile.getCodeField()), TuplesKt.to("send", smsLoginProfile.getSendButton()), TuplesKt.to("login", smsLoginProfile.getLoginButton()), TuplesKt.to("success", smsLoginProfile.getSuccessView()), TuplesKt.to("successText", smsLoginProfile.getSuccessText()), TuplesKt.to("successAccount", smsLoginProfile.getSuccessAccountView())));
                }
                composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf);
                obj = snapshotStateMapMutableStateMapOf;
            } else {
                list = listListOf;
                obj = objRememberedValue;
            }
            SnapshotStateMap snapshotStateMap = (SnapshotStateMap) obj;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            Composer composer3 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-720105216, true, new AnonymousClass1(function1, snapshotStateMap, mutableState), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1211020418, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt.SmsProfileEditor.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                    invoke(composer4, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer4, int i4) {
                    if ((i4 & 3) == 2 && composer4.getSkipping()) {
                        composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1211020418, i4, -1, "com.wangzan101.mika.settings.ui.SmsProfileEditor.<anonymous> (SmsLoginSettingsScreen.kt:134)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.getLambda$13202111$app_release(), composer4, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.m8511getLambda$1152821244$app_release(), ComposableLambdaKt.rememberComposableLambda(-187258427, true, new C16523(list, snapshotStateMap, mutableState), composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer3, ((i3 >> 3) & 14) | 1772592, 0, 16276);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SmsLoginSettingsScreenKt.SmsProfileEditor$lambda$43(smsLoginProfile, function0, function1, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsProfileEditor$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C16523 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ List<Pair<String, Integer>> $labels;
        final /* synthetic */ SnapshotStateMap<String, String> $values;

        C16523(List<Pair<String, Integer>> list, SnapshotStateMap<String, String> snapshotStateMap, MutableState<Boolean> mutableState) {
            this.$labels = list;
            this.$values = snapshotStateMap;
            this.$failed$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(SnapshotStateMap snapshotStateMap, String str, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            snapshotStateMap.put(str, StringsKt.take(StringsKt.trim((CharSequence) it).toString(), 250));
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            boolean z;
            Object obj;
            PasswordVisualTransformation none;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-187258427, i, -1, "com.wangzan101.mika.settings.ui.SmsProfileEditor.<anonymous> (SmsLoginSettingsScreen.kt:126)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(520), 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(8));
            List<Pair<String, Integer>> list = this.$labels;
            SnapshotStateMap<String, String> snapshotStateMap = this.$values;
            MutableState<Boolean> mutableState = this.$failed$delegate;
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            SnapshotStateMap<String, String> snapshotStateMap2 = snapshotStateMap;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_profile_help, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            Composer composer2 = composer;
            composer2.startReplaceGroup(327029961);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str = (String) pair.component1();
                final int iIntValue = ((Number) pair.component2()).intValue();
                final SnapshotStateMap<String, String> snapshotStateMap3 = snapshotStateMap2;
                String str2 = (String) MapsKt.getValue(snapshotStateMap3, str);
                if (Intrinsics.areEqual(str, "account")) {
                    z = true;
                    obj = null;
                    none = new PasswordVisualTransformation((char) 0, 1, null);
                } else {
                    z = true;
                    obj = null;
                    none = VisualTransformation.INSTANCE.getNone();
                }
                VisualTransformation visualTransformation = none;
                composer2.startReplaceGroup(-1633490746);
                boolean zChanged = composer2.changed(snapshotStateMap3) | composer2.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsProfileEditor$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SmsLoginSettingsScreenKt.C16523.invoke$lambda$3$lambda$2$lambda$1$lambda$0(snapshotStateMap3, str, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(str2, (Function1<? super String, Unit>) objRememberedValue, (Modifier) null, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1393978486, z, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsProfileEditor$3$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2) {
                        if ((i2 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1393978486, i2, -1, "com.wangzan101.mika.settings.ui.SmsProfileEditor.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SmsLoginSettingsScreen.kt:129)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(iIntValue, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, visualTransformation, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1572864, 12582912, 901052);
                composer2 = composer;
                snapshotStateMap2 = snapshotStateMap3;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(327039797);
            if (SmsLoginSettingsScreenKt.SmsProfileEditor$lambda$41(mutableState)) {
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.sms_login_error, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SmsProfileEditor$lambda$41(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsProfileEditor$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsProfileEditor$1, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLoginSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ Function1<Map<String, String>, Boolean> $onSave;
        final /* synthetic */ SnapshotStateMap<String, String> $values;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super Map<String, String>, Boolean> function1, SnapshotStateMap<String, String> snapshotStateMap, MutableState<Boolean> mutableState) {
            this.$onSave = function1;
            this.$values = snapshotStateMap;
            this.$failed$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 function1, SnapshotStateMap snapshotStateMap, MutableState mutableState) {
            SmsLoginSettingsScreenKt.SmsProfileEditor$lambda$42(mutableState, !((Boolean) function1.invoke(snapshotStateMap.toMap())).booleanValue());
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
                ComposerKt.traceEventStart(-720105216, i, -1, "com.wangzan101.mika.settings.ui.SmsProfileEditor.<anonymous> (SmsLoginSettingsScreen.kt:133)");
            }
            composer.startReplaceGroup(-1746271574);
            boolean zChanged = composer.changed(this.$onSave) | composer.changed(this.$values);
            final Function1<Map<String, String>, Boolean> function1 = this.$onSave;
            final SnapshotStateMap<String, String> snapshotStateMap = this.$values;
            final MutableState<Boolean> mutableState = this.$failed$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.SmsLoginSettingsScreenKt$SmsProfileEditor$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmsLoginSettingsScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(function1, snapshotStateMap, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SmsLoginSettingsScreenKt.INSTANCE.m8514getLambda$1917923523$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SmsLoginConsent SmsLoginSettingsScreen$lambda$5(State<SmsLoginConsent> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SmsLoginSettingsScreen$lambda$17(MutableState<SmsLoginProfile> mutableState, SmsLoginProfile smsLoginProfile) {
        mutableState.setValue(smsLoginProfile);
    }
}
