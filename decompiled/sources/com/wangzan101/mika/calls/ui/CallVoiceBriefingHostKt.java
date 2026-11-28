package com.wangzan101.mika.calls.ui;

import android.content.Context;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallPhase;
import com.wangzan101.mika.calls.CallPolicy;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallSim;
import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.calls.CallVoiceOpsKt;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.briefing.VoiceBriefingActivity;
import com.wangzan101.mika.calls.briefing.VoiceBriefingAuthorization;
import com.wangzan101.mika.calls.briefing.VoiceBriefingController;
import com.wangzan101.mika.calls.briefing.VoiceBriefingState;
import com.wangzan101.mika.core.remote.RemoteStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: CallVoiceBriefingHost.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0001¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\u0016\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002"}, d2 = {"rememberCallVoiceBriefing", "Lcom/wangzan101/mika/calls/ui/VoiceBriefingLauncher;", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "draft", "Lcom/wangzan101/mika/calls/ui/CallTaskDraft;", "allowed", "", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "onAuthorized", "Lkotlin/Function1;", "Lcom/wangzan101/mika/calls/ui/CallTaskSubmission;", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lcom/wangzan101/mika/calls/ui/CallTaskDraft;ZLcom/wangzan101/mika/calls/CallVoiceProfile;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/calls/ui/VoiceBriefingLauncher;", "app_release", "voice", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingState;", "currentAllowed", "currentAuthorized", AbstractCircuitBreaker.PROPERTY_NAME, RemoteStatus.STARTING, "detail", "", "label", "attempt", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallVoiceBriefingHostKt {
    /* JADX WARN: Code duplicated, block: B:48:0x0236  */
    public static final VoiceBriefingLauncher rememberCallVoiceBriefing(final CallRuntime runtime, final CallTaskDraft draft, boolean z, final CallVoiceProfile profile, Function1<? super CallTaskSubmission, Unit> onAuthorized, Composer composer, int i) {
        SnapshotMutationPolicy snapshotMutationPolicy;
        boolean z2;
        VoiceBriefingController voiceBriefingController;
        Lifecycle lifecycle;
        int i2;
        MutableState mutableState;
        boolean z3;
        final MutableState mutableState2;
        final MutableIntState mutableIntState;
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(onAuthorized, "onAuthorized");
        composer.startReplaceGroup(191591869);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(191591869, i, -1, "com.wangzan101.mika.calls.ui.rememberCallVoiceBriefing (CallVoiceBriefingHost.kt:37)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        final CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Lifecycle lifecycle2 = ((LifecycleOwner) objConsume2).getLifecycle();
        Object endpoint = profile.getEndpoint();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(endpoint) | composer.changed(runtime);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new VoiceBriefingController(context, coroutineScope, profile.getEndpoint());
            composer.updateRememberedValue(objRememberedValue2);
        }
        final VoiceBriefingController voiceBriefingController2 = (VoiceBriefingController) objRememberedValue2;
        composer.endReplaceGroup();
        final State stateCollectAsState = SnapshotStateKt.collectAsState(voiceBriefingController2.getState(), null, composer, 0, 1);
        int i3 = (i >> 6) & 14;
        final State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Boolean.valueOf(z), composer, i3);
        final State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(onAuthorized, composer, (i >> 12) & 14);
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer.updateRememberedValue(objMutableStateOf$default);
            objRememberedValue3 = objMutableStateOf$default;
        }
        MutableState mutableState4 = (MutableState) objRememberedValue3;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            snapshotMutationPolicy = null;
            Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer.updateRememberedValue(objMutableStateOf$default2);
            objRememberedValue4 = objMutableStateOf$default2;
        } else {
            snapshotMutationPolicy = null;
        }
        final MutableState mutableState5 = (MutableState) objRememberedValue4;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue5 = composer.rememberedValue();
        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(snapshotMutationPolicy, snapshotMutationPolicy, 2, snapshotMutationPolicy);
            composer.updateRememberedValue(objRememberedValue5);
        }
        final MutableState mutableState6 = (MutableState) objRememberedValue5;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue6 = composer.rememberedValue();
        if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
            composer.updateRememberedValue(objRememberedValue6);
        }
        final MutableState mutableState7 = (MutableState) objRememberedValue6;
        composer.endReplaceGroup();
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue7 = composer.rememberedValue();
        if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue7 = SnapshotIntStateKt.mutableIntStateOf(0);
            composer.updateRememberedValue(objRememberedValue7);
        }
        final MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue7;
        composer.endReplaceGroup();
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(context);
        Object objRememberedValue8 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue8 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$20$lambda$19(context, mutableState6, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue8);
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue8, composer, 0);
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance2 = composer.changedInstance(voiceBriefingController2) | composer.changedInstance(lifecycle2);
        Object objRememberedValue9 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue9 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$24$lambda$23(lifecycle2, voiceBriefingController2, mutableIntState2, mutableState5, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue9);
        }
        composer.endReplaceGroup();
        EffectsKt.DisposableEffect(lifecycle2, voiceBriefingController2, (Function1) objRememberedValue9, composer, 0);
        Boolean boolValueOf = Boolean.valueOf(z);
        String number = draft.getNumber();
        String simOverride = draft.getSimOverride();
        composer.startReplaceGroup(-1224400529);
        if (((i & 896) ^ 384) > 256 && composer.changed(z)) {
            z2 = true;
        } else if ((i & 384) == 256) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean zChanged2 = z2 | composer.changed(stateCollectAsState) | composer.changedInstance(voiceBriefingController2);
        Object objRememberedValue10 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue10 = (Function2) new CallVoiceBriefingHostKt$rememberCallVoiceBriefing$2$1(z, mutableState5, stateCollectAsState, voiceBriefingController2, mutableIntState2, null);
            composer.updateRememberedValue(objRememberedValue10);
        }
        composer.endReplaceGroup();
        MutableIntState mutableIntState3 = mutableIntState2;
        MutableState mutableState8 = mutableState4;
        EffectsKt.LaunchedEffect(boolValueOf, number, simOverride, (Function2) objRememberedValue10, composer, i3);
        composer.startReplaceGroup(-563748171);
        if (rememberCallVoiceBriefing$lambda$5(mutableState8)) {
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-voice-briefing");
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance3 = composer.changedInstance(voiceBriefingController2);
            Object objRememberedValue11 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState5;
                mutableIntState = mutableIntState3;
                mutableState3 = mutableState8;
                objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$27$lambda$26(voiceBriefingController2, mutableIntState, mutableState2, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue11);
            } else {
                mutableState2 = mutableState5;
                mutableIntState = mutableIntState3;
                mutableState3 = mutableState8;
            }
            composer.endReplaceGroup();
            z3 = true;
            lifecycle = lifecycle2;
            voiceBriefingController = voiceBriefingController2;
            mutableIntState3 = mutableIntState;
            final MutableState mutableState9 = mutableState2;
            mutableState = mutableState2;
            mutableState8 = mutableState3;
            i2 = -1224400529;
            AndroidAlertDialog_androidKt.m1442AlertDialogOix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(2021339920, true, new AnonymousClass4(voiceBriefingController2, mutableIntState, mutableState2, mutableState3, stateCollectAsState), composer, 54), modifierTestTag, null, null, ComposableSingletons$CallVoiceBriefingHostKt.INSTANCE.getLambda$285485196$app_release(), ComposableLambdaKt.rememberComposableLambda(-148478485, true, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt.rememberCallVoiceBriefing.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    int i5;
                    if ((i4 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-148478485, i4, -1, "com.wangzan101.mika.calls.ui.rememberCallVoiceBriefing.<anonymous> (CallVoiceBriefingHost.kt:69)");
                    }
                    Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.m716heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(400), 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM563spacedBy0680j_4 = Arrangement.INSTANCE.m563spacedBy0680j_4(Dp.m6302constructorimpl(12));
                    CallVoiceProfile callVoiceProfile = profile;
                    MutableState<String> mutableState10 = mutableState7;
                    MutableState<Boolean> mutableState11 = mutableState9;
                    State<VoiceBriefingState> state = stateCollectAsState;
                    MutableState<String> mutableState12 = mutableState6;
                    ComposerKt.sourceInformationMarkerStart(composer2, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM563spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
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
                    TextKt.m2375Text4IGK_g(CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$14(mutableState10), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$8(mutableState11) || CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getActivity() == VoiceBriefingActivity.CONNECTING) {
                        i5 = R.string.calls_connecting;
                    } else if (CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getActivity() == VoiceBriefingActivity.LISTENING) {
                        i5 = R.string.calls_live_waiting;
                    } else if (CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getActivity() == VoiceBriefingActivity.CLOSING) {
                        i5 = CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getMessage() != null ? R.string.calls_voice_briefing_stopped : R.string.calls_disconnecting;
                    } else if (CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getActivity() == VoiceBriefingActivity.AUTHORIZED) {
                        i5 = R.string.calls_voice_briefing_authorized;
                    } else {
                        i5 = CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getMessage() != null ? R.string.calls_voice_briefing_stopped : R.string.calls_voice_briefing_start;
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(i5, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_voice_briefing_note, new Object[]{VoiceBriefingAuthorization.PHRASE}, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    composer2.startReplaceGroup(-779484010);
                    if (!StringsKt.isBlank(CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getAssistantTranscript())) {
                        TextKt.m2375Text4IGK_g(callVoiceProfile.getName() + StringUtils.LF + CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getAssistantTranscript(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    }
                    composer2.endReplaceGroup();
                    composer2.startReplaceGroup(-779480129);
                    if (!StringsKt.isBlank(CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getOwnerTranscript()) || !StringsKt.isBlank(CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getOwnerPartial())) {
                        TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_record_brief, composer2, 0) + StringUtils.LF + CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getOwnerTranscript() + StringUtils.LF + CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getOwnerPartial(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    }
                    composer2.endReplaceGroup();
                    String strRememberCallVoiceBriefing$lambda$11 = CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$11(mutableState12);
                    if (strRememberCallVoiceBriefing$lambda$11 == null) {
                        strRememberCallVoiceBriefing$lambda$11 = CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getMessage();
                    }
                    composer2.startReplaceGroup(-779472315);
                    if (strRememberCallVoiceBriefing$lambda$11 != null) {
                        TextKt.m2375Text4IGK_g(strRememberCallVoiceBriefing$lambda$11, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    }
                    composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composer, 1769904, 0, 16280);
        } else {
            voiceBriefingController = voiceBriefingController2;
            lifecycle = lifecycle2;
            i2 = -1224400529;
            mutableState = mutableState5;
            z3 = true;
        }
        composer.endReplaceGroup();
        boolean z4 = (rememberCallVoiceBriefing$lambda$8(mutableState) || rememberCallVoiceBriefing$lambda$1(stateCollectAsState).getActive()) ? z3 : false;
        composer.startReplaceGroup(i2);
        boolean zChanged3 = composer.changed(stateRememberUpdatedState) | composer.changed(stateCollectAsState) | composer.changedInstance(context) | composer.changedInstance(r51);
        if ((((i & 112) ^ 48) <= 32 || !composer.changed(draft)) && (i & 48) != 32) {
            z3 = false;
        }
        final Lifecycle lifecycle3 = lifecycle;
        final VoiceBriefingController voiceBriefingController3 = voiceBriefingController;
        boolean zChangedInstance4 = z3 | zChanged3 | composer.changedInstance(runtime) | composer.changedInstance(profile) | composer.changedInstance(lifecycle3) | composer.changedInstance(r28) | composer.changedInstance(voiceBriefingController3) | composer.changed(stateRememberUpdatedState2);
        Object objRememberedValue12 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
            final MutableState mutableState10 = mutableState;
            final MutableState mutableState11 = mutableState8;
            final MutableIntState mutableIntState4 = mutableIntState3;
            Object obj = new Function3() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$33$lambda$32(context, managedActivityResultLauncherRememberLauncherForActivityResult, draft, runtime, profile, coroutineScope, stateRememberUpdatedState, mutableState10, stateCollectAsState, mutableState11, mutableState6, mutableState7, mutableIntState4, lifecycle3, voiceBriefingController3, stateRememberUpdatedState2, (String) obj2, (String) obj3, (String) obj4);
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue12 = obj;
        }
        composer.endReplaceGroup();
        VoiceBriefingLauncher voiceBriefingLauncher = new VoiceBriefingLauncher(z4, (Function3) objRememberedValue12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return voiceBriefingLauncher;
    }

    private static final boolean rememberCallVoiceBriefing$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallVoiceBriefing$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberCallVoiceBriefing$lambda$8(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallVoiceBriefing$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberCallVoiceBriefing$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String rememberCallVoiceBriefing$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int rememberCallVoiceBriefing$lambda$17(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallVoiceBriefing$lambda$20$lambda$19(Context context, MutableState mutableState, boolean z) {
        mutableState.setValue(context.getString(z ? R.string.calls_voice_briefing_permission_granted : R.string.calls_voice_briefing_permission_denied));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallVoiceBriefing$cancel(VoiceBriefingController voiceBriefingController, MutableIntState mutableIntState, MutableState<Boolean> mutableState) {
        mutableIntState.setIntValue(rememberCallVoiceBriefing$lambda$17(mutableIntState) + 1);
        rememberCallVoiceBriefing$lambda$9(mutableState, false);
        VoiceBriefingController.cancel$default(voiceBriefingController, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberCallVoiceBriefing$lambda$24$lambda$23(final Lifecycle lifecycle, final VoiceBriefingController voiceBriefingController, final MutableIntState mutableIntState, final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$24$lambda$23$lambda$21(voiceBriefingController, mutableIntState, mutableState, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$lambda$24$lambda$23$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycle.removeObserver(lifecycleEventObserver);
                voiceBriefingController.close();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallVoiceBriefing$lambda$24$lambda$23$lambda$21(VoiceBriefingController voiceBriefingController, MutableIntState mutableIntState, MutableState mutableState, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_PAUSE || event == Lifecycle.Event.ON_STOP) {
            mutableIntState.setIntValue(rememberCallVoiceBriefing$lambda$17(mutableIntState) + 1);
            rememberCallVoiceBriefing$lambda$9(mutableState, false);
            voiceBriefingController.cancel("已离开前台，未拨号");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallVoiceBriefing$lambda$27$lambda$26(VoiceBriefingController voiceBriefingController, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
        rememberCallVoiceBriefing$cancel(voiceBriefingController, mutableIntState, mutableState);
        rememberCallVoiceBriefing$lambda$6(mutableState2, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$4, reason: invalid class name */
    /* JADX INFO: compiled from: CallVoiceBriefingHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableIntState $attempt$delegate;
        final /* synthetic */ VoiceBriefingController $controller;
        final /* synthetic */ MutableState<Boolean> $open$delegate;
        final /* synthetic */ MutableState<Boolean> $starting$delegate;
        final /* synthetic */ State<VoiceBriefingState> $voice$delegate;

        AnonymousClass4(VoiceBriefingController voiceBriefingController, MutableIntState mutableIntState, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<VoiceBriefingState> state) {
            this.$controller = voiceBriefingController;
            this.$attempt$delegate = mutableIntState;
            this.$starting$delegate = mutableState;
            this.$open$delegate = mutableState2;
            this.$voice$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(VoiceBriefingController voiceBriefingController, MutableIntState mutableIntState, MutableState mutableState, MutableState mutableState2) {
            CallVoiceBriefingHostKt.rememberCallVoiceBriefing$cancel(voiceBriefingController, mutableIntState, mutableState);
            CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$6(mutableState2, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer composer, int i) {
            if ((i & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2021339920, i, -1, "com.wangzan101.mika.calls.ui.rememberCallVoiceBriefing.<anonymous> (CallVoiceBriefingHost.kt:88)");
            }
            composer.startReplaceGroup(-1224400529);
            boolean zChangedInstance = composer.changedInstance(this.$controller);
            final VoiceBriefingController voiceBriefingController = this.$controller;
            final MutableIntState mutableIntState = this.$attempt$delegate;
            final MutableState<Boolean> mutableState = this.$starting$delegate;
            final MutableState<Boolean> mutableState2 = this.$open$delegate;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$rememberCallVoiceBriefing$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CallVoiceBriefingHostKt.AnonymousClass4.invoke$lambda$1$lambda$0(voiceBriefingController, mutableIntState, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "call-voice-cancel");
            final State<VoiceBriefingState> state = this.$voice$delegate;
            final MutableState<Boolean> mutableState3 = this.$starting$delegate;
            ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(885569395, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt.rememberCallVoiceBriefing.4.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope TextButton, Composer composer2, int i2) {
                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                    if ((i2 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(885569395, i2, -1, "com.wangzan101.mika.calls.ui.rememberCallVoiceBriefing.<anonymous>.<anonymous> (CallVoiceBriefingHost.kt:89)");
                    }
                    TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource((CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$1(state).getActive() || CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$8(mutableState3)) ? R.string.calls_cancel : R.string.back, composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallVoiceBriefing$lambda$33$lambda$32(Context context, ManagedActivityResultLauncher managedActivityResultLauncher, final CallTaskDraft callTaskDraft, final CallRuntime callRuntime, final CallVoiceProfile callVoiceProfile, CoroutineScope coroutineScope, final State state, MutableState mutableState, State state2, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, final MutableIntState mutableIntState, final Lifecycle lifecycle, VoiceBriefingController voiceBriefingController, State state3, final String number, final String str, String simLabel) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(simLabel, "simLabel");
        if (!rememberCallVoiceBriefing$lambda$2(state) || rememberCallVoiceBriefing$lambda$8(mutableState) || rememberCallVoiceBriefing$lambda$1(state2).getActive()) {
            return Unit.INSTANCE;
        }
        rememberCallVoiceBriefing$lambda$6(mutableState2, true);
        CallTaskBrief callTaskBriefValidatedSnapshot = null;
        mutableState3.setValue(null);
        mutableState4.setValue(number + " · " + simLabel);
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
        } else {
            mutableIntState.setIntValue(rememberCallVoiceBriefing$lambda$17(mutableIntState) + 1);
            final int iRememberCallVoiceBriefing$lambda$17 = rememberCallVoiceBriefing$lambda$17(mutableIntState);
            final List<String> listSnapshotFields = callTaskDraft.snapshotFields();
            final long jLongValue = callRuntime.getVoiceProfiles().getRevision().getValue().longValue();
            String str2 = number + "|" + (str == null ? "" : str);
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceBriefingHostKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(CallVoiceBriefingHostKt.rememberCallVoiceBriefing$lambda$33$lambda$32$lambda$28(iRememberCallVoiceBriefing$lambda$17, lifecycle, callRuntime, jLongValue, callVoiceProfile, callTaskDraft, listSnapshotFields, number, str, mutableIntState, state));
                }
            };
            try {
                Result.Companion companion = Result.INSTANCE;
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{callTaskDraft.getGoal(), callTaskDraft.getQuestions(), callTaskDraft.getContext(), callTaskDraft.getConstraints()});
                if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                    Iterator it = listListOf.iterator();
                    while (it.hasNext()) {
                        if (!StringsKt.isBlank((String) it.next())) {
                            String goal = callTaskDraft.getGoal();
                            List<String> listLines = StringsKt.lines(callTaskDraft.getQuestions());
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listLines) {
                                if (!StringsKt.isBlank((String) obj)) {
                                    arrayList.add(obj);
                                }
                            }
                            callTaskBriefValidatedSnapshot = new CallTaskBrief(goal, arrayList, callTaskDraft.getContext(), callTaskDraft.getConstraints()).validatedSnapshot();
                            break;
                        }
                    }
                }
                objM9749constructorimpl = Result.m9749constructorimpl(callTaskBriefValidatedSnapshot);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
                rememberCallVoiceBriefing$lambda$9(mutableState, true);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallVoiceBriefingHostKt$rememberCallVoiceBriefing$6$1$1(iRememberCallVoiceBriefing$lambda$17, function0, context, voiceBriefingController, str2, callVoiceProfile, objM9749constructorimpl, callRuntime, mutableIntState, mutableState, mutableState3, callTaskDraft, number, str, simLabel, mutableState2, state3, null), 3, null);
            } else {
                mutableState3.setValue(context.getString(R.string.calls_voice_briefing_incomplete));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberCallVoiceBriefing$lambda$33$lambda$32$lambda$28(int i, Lifecycle lifecycle, CallRuntime callRuntime, long j, CallVoiceProfile callVoiceProfile, CallTaskDraft callTaskDraft, List list, String str, String str2, MutableIntState mutableIntState, State state) {
        if (i == rememberCallVoiceBriefing$lambda$17(mutableIntState) && rememberCallVoiceBriefing$lambda$2(state) && lifecycle.getState().isAtLeast(Lifecycle.State.RESUMED) && callRuntime.getState().getValue().getPhase() == CallPhase.IDLE && callRuntime.getState().getValue().getLockedDialRequestId() == null && callRuntime.getVoiceProfiles().getRevision().getValue().longValue() == j && Intrinsics.areEqual(CallVoiceOpsKt.activeVoiceProfile(callRuntime), callVoiceProfile) && Intrinsics.areEqual(callTaskDraft.snapshotFields(), list) && Intrinsics.areEqual(CallPolicy.INSTANCE.outgoingNumber(callTaskDraft.getNumber()), str)) {
            CallSim callSimChooseOutgoingSim = CallPolicy.INSTANCE.chooseOutgoingSim(callRuntime.getState().getValue().getSimOptions(), callTaskDraft.getSimOverride(), callRuntime.getSettings().getState().getValue().getDefaultOutgoingSimId());
            if (Intrinsics.areEqual(callSimChooseOutgoingSim != null ? callSimChooseOutgoingSim.getId() : null, str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceBriefingState rememberCallVoiceBriefing$lambda$1(State<VoiceBriefingState> state) {
        return state.getValue();
    }

    private static final boolean rememberCallVoiceBriefing$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<CallTaskSubmission, Unit> rememberCallVoiceBriefing$lambda$3(State<? extends Function1<? super CallTaskSubmission, Unit>> state) {
        return (Function1) state.getValue();
    }
}
