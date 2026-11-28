package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallActionResult;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.CallVoiceProfileStore;
import com.wangzan101.mika.calls.CallVoiceProtocol;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.components.PageKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TextFieldsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001aI\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00010\u000eH\u0003¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"CallVoiceProfilesScreen", "", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "onBack", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CallVoiceProfileDialog", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "externalBusy", "", "onDismiss", "onSave", "Lkotlin/Function2;", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "app_release", "profiles", "", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "busy", "feedback", "Lcom/wangzan101/mika/calls/CallActionResult;", "editing", "adding", "deleting", "protocol", "Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "name", "", "endpoint", ProviderStore.USE_MODEL, "speaker", VoiceVendors.F_API_KEY, VoiceVendors.F_APP_ID, "accessKey", "legacy"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallVoiceProfilesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfileDialog$lambda$59(CallVoiceProfile callVoiceProfile, boolean z, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        CallVoiceProfileDialog(callVoiceProfile, z, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$29(CallRuntime callRuntime, Function0 function0, int i, Composer composer, int i2) {
        CallVoiceProfilesScreen(callRuntime, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CallVoiceProfilesScreen(final CallRuntime callRuntime, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final CoroutineScope coroutineScope;
        final String str;
        final MutableState mutableState;
        Composer composer2;
        final MutableState mutableState2;
        final MutableState mutableState3;
        final CallRuntime runtime = callRuntime;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(475321602);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(runtime) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(475321602, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreen (CallVoiceProfilesScreen.kt:27)");
            }
            State stateCollectAsState = SnapshotStateKt.collectAsState(callRuntime.getVoiceProfiles().getState(), null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(callRuntime.getSettings().getState(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                objRememberedValue = compositionScopedCoroutineScopeCanceller;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strStringResource = StringResources_androidKt.stringResource(R.string.calls_action_failed, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(1849434622);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            PageKt.PageScaffold(StringResources_androidKt.stringResource(R.string.calls_voice_service, composerStartRestartGroup, 0), onBack, TestTagKt.testTag(Modifier.INSTANCE, "call-voice-profiles"), null, null, ComposableLambdaKt.rememberComposableLambda(-1776253559, true, new AnonymousClass1(mutableState5, stateCollectAsState, callRuntime, stateCollectAsState2, mutableState6, coroutineScope2, strStringResource, mutableState4, mutableState8, mutableState7), composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & 112) | 196992, 24);
            composerStartRestartGroup.startReplaceGroup(1517660325);
            if (CallVoiceProfilesScreen$lambda$12(mutableState7)) {
                boolean zCallVoiceProfilesScreen$lambda$3 = CallVoiceProfilesScreen$lambda$3(mutableState4);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState7;
                    objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$18$lambda$17(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState3 = mutableState7;
                }
                Function0 function0 = (Function0) objRememberedValue7;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                str = strStringResource;
                coroutineScope = coroutineScope2;
                runtime = callRuntime;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope2) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changedInstance(runtime);
                Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState9 = mutableState3;
                    Function2 function2 = new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$20$lambda$19(callRuntime, mutableState9, coroutineScope, mutableState4, mutableState5, str, (CallVoiceProfile) obj, (VolcRealtimeCredentials) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function2);
                    objRememberedValue8 = function2;
                }
                composerStartRestartGroup.endReplaceGroup();
                CallVoiceProfileDialog(null, zCallVoiceProfilesScreen$lambda$3, function0, (Function2) objRememberedValue8, composerStartRestartGroup, 390);
            } else {
                coroutineScope = coroutineScope2;
                str = strStringResource;
                runtime = callRuntime;
            }
            composerStartRestartGroup.endReplaceGroup();
            CallVoiceProfile callVoiceProfileCallVoiceProfilesScreen$lambda$9 = CallVoiceProfilesScreen$lambda$9(mutableState6);
            composerStartRestartGroup.startReplaceGroup(1517669105);
            if (callVoiceProfileCallVoiceProfilesScreen$lambda$9 != null) {
                boolean zCallVoiceProfilesScreen$lambda$4 = CallVoiceProfilesScreen$lambda$3(mutableState4);
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState6;
                    objRememberedValue9 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$25$lambda$22$lambda$21(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    mutableState2 = mutableState6;
                }
                Function0 function1 = (Function0) objRememberedValue9;
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.startReplaceGroup(-1224400529);
                boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changed(str) | composerStartRestartGroup.changedInstance(runtime);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState10 = mutableState2;
                    final CoroutineScope coroutineScope3 = coroutineScope;
                    final String str2 = str;
                    Function2 function3 = new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$25$lambda$24$lambda$23(callRuntime, mutableState10, coroutineScope3, mutableState4, mutableState5, str2, (CallVoiceProfile) obj, (VolcRealtimeCredentials) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function3);
                    objRememberedValue10 = function3;
                }
                composerStartRestartGroup.endReplaceGroup();
                CallVoiceProfileDialog(callVoiceProfileCallVoiceProfilesScreen$lambda$9, zCallVoiceProfilesScreen$lambda$4, function1, (Function2) objRememberedValue10, composerStartRestartGroup, 384);
                Unit unit = Unit.INSTANCE;
            }
            composerStartRestartGroup.endReplaceGroup();
            final CallVoiceProfile callVoiceProfileCallVoiceProfilesScreen$lambda$15 = CallVoiceProfilesScreen$lambda$15(mutableState8);
            if (callVoiceProfileCallVoiceProfilesScreen$lambda$15 == null) {
                composer2 = composerStartRestartGroup;
            } else {
                composerStartRestartGroup.startReplaceGroup(5004770);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState8;
                    objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$28$lambda$27$lambda$26(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState = mutableState8;
                }
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
                AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-463658361, true, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$2(coroutineScope, str, callRuntime, callVoiceProfileCallVoiceProfilesScreen$lambda$15, mutableState, mutableState4, mutableState5), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1738582007, true, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$3(mutableState), composer2, 54), null, ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.getLambda$1281461643$app_release(), ComposableLambdaKt.rememberComposableLambda(-1503483828, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i4) {
                        if ((i4 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1503483828, i4, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreen.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:123)");
                        }
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_voice_delete_confirm, new Object[]{callVoiceProfileCallVoiceProfilesScreen$lambda$15.getName()}, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$29(runtime, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallVoiceProfilesScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfilesScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallActionResult CallVoiceProfilesScreen$lambda$6(MutableState<CallActionResult> mutableState) {
        return mutableState.getValue();
    }

    private static final CallVoiceProfile CallVoiceProfilesScreen$lambda$9(MutableState<CallVoiceProfile> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean CallVoiceProfilesScreen$lambda$12(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfilesScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final CallVoiceProfile CallVoiceProfilesScreen$lambda$15(MutableState<CallVoiceProfile> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfilesScreen$perform(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<CallActionResult> mutableState2, String str, Function1<? super Continuation<? super CallActionResult>, ? extends Object> function1) {
        if (CallVoiceProfilesScreen$lambda$3(mutableState)) {
            return;
        }
        CallVoiceProfilesScreen$lambda$4(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$perform$1(function1, str, mutableState2, mutableState, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ MutableState<Boolean> $busy$delegate;
        final /* synthetic */ State<CallConfig> $config$delegate;
        final /* synthetic */ MutableState<CallVoiceProfile> $deleting$delegate;
        final /* synthetic */ MutableState<CallVoiceProfile> $editing$delegate;
        final /* synthetic */ String $failureText;
        final /* synthetic */ MutableState<CallActionResult> $feedback$delegate;
        final /* synthetic */ State<List<CallVoiceProfile>> $profiles$delegate;
        final /* synthetic */ CallRuntime $runtime;
        final /* synthetic */ CoroutineScope $scope;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(MutableState<CallActionResult> mutableState, State<? extends List<CallVoiceProfile>> state, CallRuntime callRuntime, State<CallConfig> state2, MutableState<CallVoiceProfile> mutableState2, CoroutineScope coroutineScope, String str, MutableState<Boolean> mutableState3, MutableState<CallVoiceProfile> mutableState4, MutableState<Boolean> mutableState5) {
            this.$feedback$delegate = mutableState;
            this.$profiles$delegate = state;
            this.$runtime = callRuntime;
            this.$config$delegate = state2;
            this.$editing$delegate = mutableState2;
            this.$scope = coroutineScope;
            this.$failureText = str;
            this.$busy$delegate = mutableState3;
            this.$deleting$delegate = mutableState4;
            this.$adding$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState mutableState) {
            CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$13(mutableState, true);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1776253559, i, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreen.<anonymous> (CallVoiceProfilesScreen.kt:56)");
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_voice_profiles_intro, composer, 0), null, 0L, composer, 0, 6);
            CallActionResult callActionResultCallVoiceProfilesScreen$lambda$6 = CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$6(this.$feedback$delegate);
            composer.startReplaceGroup(-1877650719);
            if (callActionResultCallVoiceProfilesScreen$lambda$6 != null) {
                CallSettingsScreenKt.CallFeedback(callActionResultCallVoiceProfilesScreen$lambda$6, composer, 0);
                Unit unit = Unit.INSTANCE;
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1877646791);
            List<CallVoiceProfile> listCallVoiceProfilesScreen$lambda$0 = CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$0(this.$profiles$delegate);
            CallRuntime callRuntime = this.$runtime;
            State<CallConfig> state = this.$config$delegate;
            MutableState<CallVoiceProfile> mutableState = this.$editing$delegate;
            CoroutineScope coroutineScope = this.$scope;
            String str = this.$failureText;
            MutableState<Boolean> mutableState2 = this.$busy$delegate;
            MutableState<CallActionResult> mutableState3 = this.$feedback$delegate;
            MutableState<CallVoiceProfile> mutableState4 = this.$deleting$delegate;
            for (CallVoiceProfile callVoiceProfile : listCallVoiceProfilesScreen$lambda$0) {
                boolean zAreEqual = Intrinsics.areEqual(callVoiceProfile.getId(), CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$1(state).getActiveVoiceProfileId());
                MutableState<CallVoiceProfile> mutableState5 = mutableState4;
                MutableState<CallActionResult> mutableState6 = mutableState3;
                SurfacesKt.MikaCard(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-voice-profile-" + callVoiceProfile.getId()), null, ComposableLambdaKt.rememberComposableLambda(942462012, true, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$2$1(callVoiceProfile, CallVoiceProfileStore.isAudioVerified$default(callRuntime.getVoiceProfiles(), callVoiceProfile.getId(), CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$1(state).getAudioMode(), null, 4, null), mutableState, zAreEqual, coroutineScope, str, callRuntime, mutableState2, mutableState6, mutableState5), composer, 54), composer, 384, 2);
                state = state;
                str = str;
                mutableState2 = mutableState2;
                coroutineScope = coroutineScope;
                mutableState = mutableState;
                mutableState4 = mutableState5;
                mutableState3 = mutableState6;
            }
            composer.endReplaceGroup();
            String strStringResource = StringResources_androidKt.stringResource(R.string.calls_voice_add, composer, 0);
            boolean zCallVoiceProfilesScreen$lambda$3 = true ^ CallVoiceProfilesScreenKt.CallVoiceProfilesScreen$lambda$3(this.$busy$delegate);
            composer.startReplaceGroup(5004770);
            final MutableState<Boolean> mutableState7 = this.$adding$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceProfilesScreenKt.AnonymousClass1.invoke$lambda$3$lambda$2(mutableState7);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            CallSettingsScreenKt.CallPrimaryButton(strStringResource, zCallVoiceProfilesScreen$lambda$3, (Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "call-voice-add"), composer, 3456, 0);
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_voice_test_note, composer, 0), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$18$lambda$17(MutableState mutableState) {
        CallVoiceProfilesScreen$lambda$13(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$20$lambda$19(CallRuntime callRuntime, MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str, CallVoiceProfile profile, VolcRealtimeCredentials volcRealtimeCredentials) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        CallVoiceProfilesScreen$perform(coroutineScope, mutableState2, mutableState3, str, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$3$1$1(callRuntime, profile, volcRealtimeCredentials, mutableState, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$25$lambda$22$lambda$21(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$25$lambda$24$lambda$23(CallRuntime callRuntime, MutableState mutableState, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, String str, CallVoiceProfile edited, VolcRealtimeCredentials volcRealtimeCredentials) {
        Intrinsics.checkNotNullParameter(edited, "edited");
        CallVoiceProfilesScreen$perform(coroutineScope, mutableState2, mutableState3, str, new CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$4$2$1$1(callRuntime, edited, volcRealtimeCredentials, mutableState, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfilesScreen$lambda$28$lambda$27$lambda$26(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void CallVoiceProfileDialog(final CallVoiceProfile callVoiceProfile, final boolean z, final Function0<Unit> function0, final Function2<? super CallVoiceProfile, ? super VolcRealtimeCredentials, Unit> function2, Composer composer, final int i) {
        int i2;
        CallVoiceProtocol protocol;
        String name;
        String endpoint;
        String model;
        String speaker;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1212063920);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(callVoiceProfile) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1212063920, i2, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog (CallVoiceProfilesScreen.kt:140)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.calls_voice_default_name, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (callVoiceProfile == null || (protocol = callVoiceProfile.getProtocol()) == null) {
                    protocol = CallVoiceProtocol.VOLC_DUPLEX;
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(protocol, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            boolean z2 = CallVoiceProfileDialog$lambda$31(mutableState) == CallVoiceProtocol.OPENAI_REALTIME;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged2 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                if (callVoiceProfile == null || (name = callVoiceProfile.getName()) == null) {
                    name = strStringResource;
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged3 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                if (callVoiceProfile == null || (endpoint = callVoiceProfile.getEndpoint()) == null) {
                    endpoint = VolcRealtimeProtocol.ENDPOINT;
                }
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(endpoint, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged4 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                if (callVoiceProfile == null || (model = callVoiceProfile.getModel()) == null) {
                    model = VolcRealtimeConfig.MODEL;
                }
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(model, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged5 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                if (callVoiceProfile == null || (speaker = callVoiceProfile.getSpeaker()) == null) {
                    speaker = VolcRealtimeConfig.DEFAULT_SPEAKER;
                }
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(speaker, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged6 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged7 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged8 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged9 = composerStartRestartGroup.changed(callVoiceProfile);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            String id = callVoiceProfile != null ? callVoiceProfile.getId() : null;
            String str = id == null ? "" : id;
            boolean z3 = callVoiceProfile != null && callVoiceProfile.getCredentialsConfigured();
            boolean z4 = !StringsKt.isBlank(CallVoiceProfileDialog$lambda$34(mutableState2)) && StringsKt.startsWith$default(CallVoiceProfileDialog$lambda$37(mutableState3), "wss://", false, 2, (Object) null) && !StringsKt.isBlank(CallVoiceProfileDialog$lambda$40(mutableState4)) && (!CallVoiceProfileDialog$lambda$55(mutableState9) || ((StringsKt.isBlank(CallVoiceProfileDialog$lambda$49(mutableState7)) && StringsKt.isBlank(CallVoiceProfileDialog$lambda$52(mutableState8))) || !(StringsKt.isBlank(CallVoiceProfileDialog$lambda$49(mutableState7)) || StringsKt.isBlank(CallVoiceProfileDialog$lambda$52(mutableState8)))));
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z5 = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$58$lambda$57(z, function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue10, ComposableLambdaKt.rememberComposableLambda(-572725240, true, new AnonymousClass2(z4, z, mutableState9, mutableState7, mutableState8, mutableState6, function2, str, mutableState2, mutableState, mutableState3, mutableState4, mutableState5, z3, callVoiceProfile), composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1358723130, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt.CallVoiceProfileDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1358723130, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous> (CallVoiceProfilesScreen.kt:226)");
                    }
                    ButtonKt.TextButton(function0, null, !z, null, null, null, null, null, null, ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.m6995getLambda$1373203287$app_release(), composer3, LZMA2Options.DICT_SIZE_MAX, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-2144721020, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt.CallVoiceProfileDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2144721020, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous> (CallVoiceProfilesScreen.kt:158)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(callVoiceProfile == null ? R.string.calls_voice_add : R.string.calls_voice_edit, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1757247331, true, new AnonymousClass5(z, mutableState2, z2, mutableState3, mutableState4, mutableState5, mutableState7, mutableState9, mutableState8, mutableState6, callVoiceProfile, mutableState, strStringResource, z3), composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer2, 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$59(callVoiceProfile, z, function0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallVoiceProtocol CallVoiceProfileDialog$lambda$31(MutableState<CallVoiceProtocol> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$34(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$37(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$40(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$43(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$46(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$49(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CallVoiceProfileDialog$lambda$52(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CallVoiceProfileDialog$lambda$55(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$56(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallVoiceProfileDialog$lambda$58$lambda$57(boolean z, Function0 function0) {
        if (!z) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $accessKey$delegate;
        final /* synthetic */ MutableState<String> $apiKey$delegate;
        final /* synthetic */ MutableState<String> $appId$delegate;
        final /* synthetic */ boolean $configured;
        final /* synthetic */ String $defaultName;
        final /* synthetic */ MutableState<String> $endpoint$delegate;
        final /* synthetic */ boolean $externalBusy;
        final /* synthetic */ MutableState<Boolean> $legacy$delegate;
        final /* synthetic */ MutableState<String> $model$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ boolean $openAi;
        final /* synthetic */ CallVoiceProfile $profile;
        final /* synthetic */ MutableState<CallVoiceProtocol> $protocol$delegate;
        final /* synthetic */ MutableState<String> $speaker$delegate;

        AnonymousClass5(boolean z, MutableState<String> mutableState, boolean z2, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, MutableState<String> mutableState5, MutableState<Boolean> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, CallVoiceProfile callVoiceProfile, MutableState<CallVoiceProtocol> mutableState9, String str, boolean z3) {
            this.$externalBusy = z;
            this.$name$delegate = mutableState;
            this.$openAi = z2;
            this.$endpoint$delegate = mutableState2;
            this.$model$delegate = mutableState3;
            this.$speaker$delegate = mutableState4;
            this.$appId$delegate = mutableState5;
            this.$legacy$delegate = mutableState6;
            this.$accessKey$delegate = mutableState7;
            this.$apiKey$delegate = mutableState8;
            this.$profile = callVoiceProfile;
            this.$protocol$delegate = mutableState9;
            this.$defaultName = str;
            this.$configured = z3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$3$lambda$2$lambda$1$lambda$0(CallVoiceProtocol callVoiceProtocol, String str, String str2, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            if (CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$31(mutableState) != callVoiceProtocol) {
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$32(mutableState, callVoiceProtocol);
                boolean z = callVoiceProtocol == CallVoiceProtocol.OPENAI_REALTIME;
                if (!z) {
                    str = str2;
                }
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$35(mutableState2, str);
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$38(mutableState3, z ? OpenAiCallProtocol.ENDPOINT : VolcRealtimeProtocol.ENDPOINT);
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$41(mutableState4, z ? OpenAiCallProtocol.MODEL : VolcRealtimeConfig.MODEL);
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$44(mutableState5, z ? OpenAiCallProtocol.VOICE : VolcRealtimeConfig.DEFAULT_SPEAKER);
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$47(mutableState6, "");
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$50(mutableState7, "");
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$53(mutableState8, "");
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$56(mutableState9, false);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$5$lambda$4(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$35(mutableState, StringsKt.take(it, 64));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$7$lambda$6(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$38(mutableState, StringsKt.take(it, 2048));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$9$lambda$8(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$41(mutableState, StringsKt.take(it, 128));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$11$lambda$10(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$44(mutableState, StringsKt.take(it, 100));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$14$lambda$13$lambda$12(MutableState mutableState, boolean z) {
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$56(mutableState, z);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$16$lambda$15(MutableState mutableState, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$50(mutableState, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$19$lambda$18$lambda$17(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState)) {
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$53(mutableState2, it);
            } else {
                CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$47(mutableState3, it);
            }
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            int i2;
            boolean z;
            Composer composer2 = composer;
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1757247331, i, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous> (CallVoiceProfilesScreen.kt:160)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(520), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            float f = 8;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            boolean z2 = this.$externalBusy;
            MutableState<String> mutableState = this.$name$delegate;
            boolean z3 = this.$openAi;
            MutableState<String> mutableState2 = this.$endpoint$delegate;
            MutableState<String> mutableState3 = this.$model$delegate;
            MutableState<String> mutableState4 = this.$speaker$delegate;
            MutableState<String> mutableState5 = this.$appId$delegate;
            MutableState<Boolean> mutableState6 = this.$legacy$delegate;
            boolean z4 = z3;
            MutableState<String> mutableState7 = this.$accessKey$delegate;
            MutableState<String> mutableState8 = this.$apiKey$delegate;
            CallVoiceProfile callVoiceProfile = this.$profile;
            MutableState<CallVoiceProtocol> mutableState9 = this.$protocol$delegate;
            MutableState<Boolean> mutableState10 = mutableState6;
            String str = this.$defaultName;
            boolean z5 = this.$configured;
            MutableState<String> mutableState11 = mutableState7;
            ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            String str2 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
            MutableState<String> mutableState12 = mutableState5;
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            MutableState<String> mutableState13 = mutableState8;
            MutableState<String> mutableState14 = mutableState4;
            String str3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_5 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(f));
            String str4 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer2.createNode(constructor2);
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
            String str5 = "C101@5126L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composer2.startReplaceGroup(-756105366);
            Iterator<CallVoiceProtocol> it = CallVoiceProtocol.getEntries().iterator();
            while (it.hasNext()) {
                final CallVoiceProtocol next = it.next();
                final String str6 = next == CallVoiceProtocol.OPENAI_REALTIME ? "OpenAI Realtime" : "Doubao";
                boolean z6 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$31(mutableState9) == next;
                boolean z7 = callVoiceProfile == null && !z2;
                composer2.startReplaceGroup(-1224400529);
                String str7 = str5;
                final MutableState<String> mutableState15 = mutableState14;
                CallVoiceProfile callVoiceProfile2 = callVoiceProfile;
                final MutableState<String> mutableState16 = mutableState13;
                String str8 = str4;
                final MutableState<String> mutableState17 = mutableState12;
                String str9 = str3;
                final MutableState<String> mutableState18 = mutableState11;
                boolean z8 = z2;
                final MutableState<Boolean> mutableState19 = mutableState10;
                boolean zChanged = composer2.changed(mutableState9) | composer2.changed(next.ordinal()) | composer2.changed(mutableState) | composer2.changed(str6) | composer2.changed(str) | composer2.changed(mutableState2) | composer2.changed(mutableState3) | composer2.changed(mutableState15) | composer2.changed(mutableState16) | composer2.changed(mutableState17) | composer2.changed(mutableState18) | composer2.changed(mutableState19);
                String str10 = str2;
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final String str11 = str6;
                    final String str12 = str;
                    final MutableState<CallVoiceProtocol> mutableState20 = mutableState9;
                    final MutableState<String> mutableState21 = mutableState;
                    final MutableState<String> mutableState22 = mutableState2;
                    final MutableState<String> mutableState23 = mutableState3;
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$3$lambda$2$lambda$1$lambda$0(next, str11, str12, mutableState20, mutableState21, mutableState22, mutableState23, mutableState15, mutableState16, mutableState17, mutableState18, mutableState19);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                mutableState12 = mutableState17;
                mutableState13 = mutableState16;
                mutableState10 = mutableState19;
                ChipKt.FilterChip(z6, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-776170623, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                        invoke(composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i3) {
                        if ((i3 & 3) == 2 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-776170623, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:178)");
                        }
                        TextKt.m2375Text4IGK_g(str6, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, z7, null, null, null, null, null, null, null, composer, 384, 0, 4072);
                mutableState14 = mutableState15;
                composer2 = composer;
                str = str;
                callVoiceProfile = callVoiceProfile2;
                mutableState9 = mutableState9;
                mutableState11 = mutableState18;
                mutableState = mutableState;
                z2 = z8;
                mutableState3 = mutableState3;
                mutableState2 = mutableState2;
                z5 = z5;
                str5 = str7;
                str4 = str8;
                str3 = str9;
                z4 = z4;
                str2 = str10;
            }
            final boolean z9 = z5;
            String str13 = str5;
            String str14 = str4;
            String str15 = str3;
            final MutableState<String> mutableState24 = mutableState3;
            final MutableState<String> mutableState25 = mutableState2;
            String str16 = str2;
            final MutableState<String> mutableState26 = mutableState;
            final boolean z10 = z4;
            final MutableState<String> mutableState27 = mutableState11;
            final MutableState<String> mutableState28 = mutableState14;
            boolean z11 = z2;
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_voice_protocol, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            String strCallVoiceProfileDialog$lambda$34 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$34(mutableState26);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-voice-name");
            boolean z12 = !z11;
            composer.startReplaceGroup(5004770);
            boolean zChanged2 = composer.changed(mutableState26);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$5$lambda$4(mutableState26, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$34, (Function1<? super String, Unit>) objRememberedValue2, modifierTestTag, z12, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.getLambda$565662563$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            String strCallVoiceProfileDialog$lambda$37 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$37(mutableState25);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-voice-endpoint");
            if (z11 || z10) {
                i2 = 5004770;
                z = false;
            } else {
                z = true;
                i2 = 5004770;
            }
            composer.startReplaceGroup(i2);
            boolean zChanged3 = composer.changed(mutableState25);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$7$lambda$6(mutableState25, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$37, (Function1<? super String, Unit>) objRememberedValue3, modifierTestTag2, z, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.m6994getLambda$1362049652$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            String strCallVoiceProfileDialog$lambda$40 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$40(mutableState24);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-voice-model");
            boolean z13 = !z11;
            composer.startReplaceGroup(5004770);
            boolean zChanged4 = composer.changed(mutableState24);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$9$lambda$8(mutableState24, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$40, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag3, z13, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.m6996getLambda$190840981$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            String strCallVoiceProfileDialog$lambda$43 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$43(mutableState28);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            boolean z14 = !z11;
            composer.startReplaceGroup(5004770);
            boolean zChanged5 = composer.changed(mutableState28);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$11$lambda$10(mutableState28, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$43, (Function1<? super String, Unit>) objRememberedValue5, modifierFillMaxWidth$default, z14, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.getLambda$980367690$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1935050723, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$1$6
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1935050723, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous>.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:190)");
                    }
                    if (!z10) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_speaker_edit_note, composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12583296, 913328);
            DividerKt.m1754HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer, 0, 7);
            composer.startReplaceGroup(-1526397348);
            if (!z10) {
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 693286680, str14);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1323940314, str16);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -692256719, str15);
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
                Updater.m3342setimpl(composerM3335constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3342setimpl(composerM3335constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3335constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM3335constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3335constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    composerM3335constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3342setimpl(composerM3335constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, -407840262, str13);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                boolean zCallVoiceProfileDialog$lambda$55 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState10);
                composer.startReplaceGroup(5004770);
                final MutableState<Boolean> mutableState29 = mutableState10;
                boolean zChanged6 = composer.changed(mutableState29);
                Object objRememberedValue6 = composer.rememberedValue();
                if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$14$lambda$13$lambda$12(mutableState29, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue6);
                }
                composer.endReplaceGroup();
                CheckboxKt.Checkbox(zCallVoiceProfileDialog$lambda$55, (Function1) objRememberedValue6, null, !z11, null, null, composer, 0, 52);
                mutableState10 = mutableState29;
                TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_legacy_credentials, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(-1526387246);
            if (CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState10)) {
                String strCallVoiceProfileDialog$lambda$49 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$49(mutableState12);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                boolean z15 = !z11;
                composer.startReplaceGroup(5004770);
                final MutableState<String> mutableState30 = mutableState12;
                boolean zChanged7 = composer.changed(mutableState30);
                Object objRememberedValue7 = composer.rememberedValue();
                if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$16$lambda$15(mutableState30, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue7);
                }
                composer.endReplaceGroup();
                TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$49, (Function1<? super String, Unit>) objRememberedValue7, modifierFillMaxWidth$default2, z15, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.getLambda$1714633937$app_release(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12582912, 917424);
            }
            composer.endReplaceGroup();
            String strCallVoiceProfileDialog$lambda$52 = CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState10) ? CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$52(mutableState27) : CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$46(mutableState13);
            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "call-voice-credential");
            PasswordVisualTransformation passwordVisualTransformation = new PasswordVisualTransformation((char) 0, 1, null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m6024getPasswordPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            boolean z16 = !z11;
            composer.startReplaceGroup(-1746271574);
            final MutableState<Boolean> mutableState31 = mutableState10;
            final MutableState<String> mutableState32 = mutableState13;
            boolean zChanged8 = composer.changed(mutableState31) | composer.changed(mutableState27) | composer.changed(mutableState32);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CallVoiceProfilesScreenKt.AnonymousClass5.invoke$lambda$19$lambda$18$lambda$17(mutableState31, mutableState27, mutableState32, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            composer.endReplaceGroup();
            TextFieldsKt.MikaTextField(strCallVoiceProfileDialog$lambda$52, (Function1<? super String, Unit>) objRememberedValue8, modifierTestTag4, z16, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-2143390935, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$1$10
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2143390935, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous>.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:202)");
                    }
                    TextKt.m2375Text4IGK_g(CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState31) ? "Access Key" : "API Key", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-763842052, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$5$1$11
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i3) {
                    String strStringResource;
                    int i4;
                    int i5;
                    Modifier modifier;
                    long j;
                    long j2;
                    FontStyle fontStyle;
                    FontWeight fontWeight;
                    FontFamily fontFamily;
                    long j3;
                    TextDecoration textDecoration;
                    TextAlign textAlign;
                    long j4;
                    boolean z17;
                    int i6;
                    int i7;
                    int i8;
                    Function1 function1;
                    TextStyle textStyle;
                    int i9;
                    if ((i3 & 3) == 2 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-763842052, i3, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfileDialog.<anonymous>.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:207)");
                    }
                    if (z9 || !z10) {
                        composer3.startReplaceGroup(387197580);
                        strStringResource = StringResources_androidKt.stringResource(z9 ? R.string.calls_voice_credentials_keep : R.string.calls_credentials_note, composer3, 0);
                        i4 = 0;
                        i5 = 131070;
                        modifier = null;
                        j = 0;
                        j2 = 0;
                        fontStyle = null;
                        fontWeight = null;
                        fontFamily = null;
                        j3 = 0;
                        textDecoration = null;
                        textAlign = null;
                        j4 = 0;
                        z17 = false;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        function1 = null;
                        textStyle = null;
                        i9 = 0;
                    } else {
                        composer3.startReplaceGroup(387196594);
                        i4 = 0;
                        i5 = 131070;
                        strStringResource = "OpenAI API Key";
                        modifier = null;
                        j = 0;
                        j2 = 0;
                        fontStyle = null;
                        fontWeight = null;
                        fontFamily = null;
                        j3 = 0;
                        textDecoration = null;
                        textAlign = null;
                        j4 = 0;
                        z17 = false;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        function1 = null;
                        textStyle = null;
                        i9 = 6;
                    }
                    TextKt.m2375Text4IGK_g(strStringResource, modifier, j, j2, fontStyle, fontWeight, fontFamily, j3, textDecoration, textAlign, j4, i6, z17, i7, i8, (Function1<? super TextLayoutResult, Unit>) function1, textStyle, composer3, i9, i4, i5);
                    composer3.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), false, (VisualTransformation) passwordVisualTransformation, keyboardOptions, (KeyboardActions) null, true, 0, 0, composer, 1573248, 12779904, 864176);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfileDialog$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $accessKey$delegate;
        final /* synthetic */ MutableState<String> $apiKey$delegate;
        final /* synthetic */ MutableState<String> $appId$delegate;
        final /* synthetic */ boolean $configured;
        final /* synthetic */ MutableState<String> $endpoint$delegate;
        final /* synthetic */ boolean $externalBusy;
        final /* synthetic */ String $id;
        final /* synthetic */ MutableState<Boolean> $legacy$delegate;
        final /* synthetic */ MutableState<String> $model$delegate;
        final /* synthetic */ MutableState<String> $name$delegate;
        final /* synthetic */ Function2<CallVoiceProfile, VolcRealtimeCredentials, Unit> $onSave;
        final /* synthetic */ CallVoiceProfile $profile;
        final /* synthetic */ MutableState<CallVoiceProtocol> $protocol$delegate;
        final /* synthetic */ MutableState<String> $speaker$delegate;
        final /* synthetic */ boolean $valid;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(boolean z, boolean z2, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<String> mutableState4, Function2<? super CallVoiceProfile, ? super VolcRealtimeCredentials, Unit> function2, String str, MutableState<String> mutableState5, MutableState<CallVoiceProtocol> mutableState6, MutableState<String> mutableState7, MutableState<String> mutableState8, MutableState<String> mutableState9, boolean z3, CallVoiceProfile callVoiceProfile) {
            this.$valid = z;
            this.$externalBusy = z2;
            this.$legacy$delegate = mutableState;
            this.$appId$delegate = mutableState2;
            this.$accessKey$delegate = mutableState3;
            this.$apiKey$delegate = mutableState4;
            this.$onSave = function2;
            this.$id = str;
            this.$name$delegate = mutableState5;
            this.$protocol$delegate = mutableState6;
            this.$endpoint$delegate = mutableState7;
            this.$model$delegate = mutableState8;
            this.$speaker$delegate = mutableState9;
            this.$configured = z3;
            this.$profile = callVoiceProfile;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v17 ??, still in use, count: 1, list:
              (r3v17 ?? I:java.lang.Object) from 0x00e0: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r3v17 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:234)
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
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v17 ??, still in use, count: 1, list:
              (r3v17 ?? I:java.lang.Object) from 0x00e0: INVOKE (r26v0 ?? I:androidx.compose.runtime.Composer), (r3v17 ?? I:java.lang.Object) INTERFACE call: androidx.compose.runtime.Composer.updateRememberedValue(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:234)
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
            	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
            	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
            */
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r26v0 ??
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function2 function2, String str, boolean z, CallVoiceProfile callVoiceProfile, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9) {
            VolcRealtimeCredentials volcRealtimeCredentials;
            if (!CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState) || StringsKt.isBlank(CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$49(mutableState2)) || StringsKt.isBlank(CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$52(mutableState3))) {
                volcRealtimeCredentials = (CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$55(mutableState) || StringsKt.isBlank(CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$46(mutableState4))) ? null : new VolcRealtimeCredentials(CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$46(mutableState4), null, null, 6, null);
            } else {
                volcRealtimeCredentials = new VolcRealtimeCredentials(null, CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$49(mutableState2), CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$52(mutableState3), 1, null);
            }
            function2.invoke(new CallVoiceProfile(str, CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$34(mutableState5), CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$31(mutableState6), CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$37(mutableState7), CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$40(mutableState8), CallVoiceProfilesScreenKt.CallVoiceProfileDialog$lambda$43(mutableState9), z, callVoiceProfile != null && callVoiceProfile.getConnectionTested(), (Set) null, 256, (DefaultConstructorMarker) null), volcRealtimeCredentials);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CallVoiceProfile> CallVoiceProfilesScreen$lambda$0(State<? extends List<CallVoiceProfile>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallConfig CallVoiceProfilesScreen$lambda$1(State<CallConfig> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$32(MutableState<CallVoiceProtocol> mutableState, CallVoiceProtocol callVoiceProtocol) {
        mutableState.setValue(callVoiceProtocol);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$35(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$38(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$41(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$44(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$47(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$50(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CallVoiceProfileDialog$lambda$53(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }
}
