package com.wangzan101.mika.voicecall.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.app.ActivityCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LifecycleEffectKt;
import com.wangzan101.mika.browser.ui.BrowserScreenKt;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.voicecall.VoiceCallFeedItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: VoiceCallController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aM\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0007¢\u0006\u0002\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u008a\u0084\u0002"}, d2 = {"rememberVoiceCallController", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;", "deps", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallDeps;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;", "VoiceCallHost", "", "controller", "openSignal", "", "onGoConfigure", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voicecall/ui/VoiceCallGateStage;", "showPage", "Lkotlin/Function0;", "hidePage", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VoiceCallScreen", "onGone", "(Lcom/wangzan101/mika/voicecall/ui/VoiceCallController;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "calls", "", "Lcom/wangzan101/mika/chat/ConversationCall;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallControllerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$15(VoiceCallController voiceCallController, int i, Function1 function1, Function0 function0, Function0 function2, int i2, Composer composer, int i3) {
        VoiceCallHost(voiceCallController, i, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$23(VoiceCallController voiceCallController, int i, Function1 function1, Function0 function0, Function0 function2, int i2, Composer composer, int i3) {
        VoiceCallHost(voiceCallController, i, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallScreen$lambda$25(VoiceCallController voiceCallController, Function0 function0, int i, Composer composer, int i2) {
        VoiceCallScreen(voiceCallController, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallScreen$lambda$35(VoiceCallController voiceCallController, Function0 function0, int i, Composer composer, int i2) {
        VoiceCallScreen(voiceCallController, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final VoiceCallController rememberVoiceCallController(VoiceCallDeps deps, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(deps, "deps");
        composer.startReplaceGroup(1672321688);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1672321688, i, -1, "com.wangzan101.mika.voicecall.ui.rememberVoiceCallController (VoiceCallController.kt:455)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(deps);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new VoiceCallController(deps, new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(VoiceCallControllerKt.rememberVoiceCallController$lambda$3$lambda$0(context));
                }
            }, new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(VoiceCallControllerKt.rememberVoiceCallController$lambda$3$lambda$1(context));
                }
            }, new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return VoiceCallControllerKt.rememberVoiceCallController$lambda$3$lambda$2(context);
                }
            });
            composer.updateRememberedValue(objRememberedValue);
        }
        VoiceCallController voiceCallController = (VoiceCallController) objRememberedValue;
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return voiceCallController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberVoiceCallController$lambda$3$lambda$0(Context context) {
        return context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean rememberVoiceCallController$lambda$3$lambda$1(Context context) {
        Activity activityFindActivity = BrowserScreenKt.findActivity(context);
        return (context.checkSelfPermission("android.permission.RECORD_AUDIO") == 0 || !context.getSharedPreferences("voice_call", 0).getBoolean("mic_denied", false) || activityFindActivity == null || ActivityCompat.shouldShowRequestPermissionRationale(activityFindActivity, "android.permission.RECORD_AUDIO")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberVoiceCallController$lambda$3$lambda$2(Context context) {
        context.getSharedPreferences("voice_call", 0).edit().putBoolean("mic_denied", true).apply();
        return Unit.INSTANCE;
    }

    public static final void VoiceCallHost(final VoiceCallController controller, final int i, final Function1<? super VoiceCallGateStage, Unit> onGoConfigure, final Function0<Unit> showPage, final Function0<Unit> hidePage, Composer composer, final int i2) {
        int i3;
        final VoiceCallStage.Gate gate;
        VoiceCallControllerKt$VoiceCallHost$5$1 voiceCallControllerKt$VoiceCallHost$5$1;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(onGoConfigure, "onGoConfigure");
        Intrinsics.checkNotNullParameter(showPage, "showPage");
        Intrinsics.checkNotNullParameter(hidePage, "hidePage");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1475488511);
        if ((i2 & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(controller) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onGoConfigure) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(showPage) ? 2048 : 1024;
        }
        if ((i2 & CpioConstants.C_ISBLK) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(hidePage) ? 16384 : 8192;
        }
        int i4 = i3;
        if ((i4 & 9363) != 9362 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1475488511, i4, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallHost (VoiceCallController.kt:489)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            int i5 = i4 & 14;
            boolean z = (i5 == 4) | ((i4 & 7168) == 2048) | ((57344 & i4) == 16384);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$5$lambda$4(controller, showPage, hidePage);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.SideEffect((Function0) objRememberedValue, composerStartRestartGroup, 0);
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z2 = i5 == 4;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$7$lambda$6(controller, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            Integer numValueOf = Integer.valueOf(i);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean z3 = ((i4 & 112) == 32) | (i5 == 4);
            VoiceCallControllerKt$VoiceCallHost$2$1 voiceCallControllerKt$VoiceCallHost$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || voiceCallControllerKt$VoiceCallHost$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                voiceCallControllerKt$VoiceCallHost$2$1RememberedValue = new VoiceCallControllerKt$VoiceCallHost$2$1(i, controller, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallControllerKt$VoiceCallHost$2$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallControllerKt$VoiceCallHost$2$1RememberedValue, composerStartRestartGroup, (i4 >> 3) & 14);
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z4 = i5 == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$10$lambda$9(controller);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceGroup();
            LifecycleEffectKt.LifecycleEventEffect(event, null, (Function0) objRememberedValue3, composerStartRestartGroup, 6, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z5 = i5 == 4;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (z5 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$13$lambda$12(controller, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.DisposableEffect(controller, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, i5);
            VoiceCallStage stage = controller.getStage();
            VoiceCallStage.InCall inCall = stage instanceof VoiceCallStage.InCall ? (VoiceCallStage.InCall) stage : null;
            VoiceCallHolder call = inCall != null ? inCall.getCall() : null;
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(call);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                gate = null;
                voiceCallControllerKt$VoiceCallHost$5$1 = new VoiceCallControllerKt$VoiceCallHost$5$1(call, null);
                composerStartRestartGroup.updateRememberedValue(voiceCallControllerKt$VoiceCallHost$5$1);
            } else {
                voiceCallControllerKt$VoiceCallHost$5$1 = objRememberedValue5;
                gate = null;
            }
            composerStartRestartGroup.endReplaceGroup();
            EffectsKt.LaunchedEffect(call, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallControllerKt$VoiceCallHost$5$1, composerStartRestartGroup, 0);
            VoiceCallStage stage2 = controller.getStage();
            if (stage2 instanceof VoiceCallStage.Gate) {
                gate = (VoiceCallStage.Gate) stage2;
            }
            if (gate == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallControllerKt.VoiceCallHost$lambda$15(controller, i, onGoConfigure, showPage, hidePage, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            VoiceCallGateStage stage3 = gate.getStage();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$17$lambda$16(managedActivityResultLauncherRememberLauncherForActivityResult);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            Function0 function0 = (Function0) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$19$lambda$18(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            Function0 function1 = (Function0) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1746271574);
            boolean zChanged2 = ((i4 & 896) == 256) | (i5 == 4) | composerStartRestartGroup.changed(gate);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallHost$lambda$21$lambda$20(controller, onGoConfigure, gate);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            Function0 function2 = (Function0) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z6 = i5 == 4;
            VoiceCallControllerKt$VoiceCallHost$9$1 voiceCallControllerKt$VoiceCallHost$9$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z6 || voiceCallControllerKt$VoiceCallHost$9$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                voiceCallControllerKt$VoiceCallHost$9$1RememberedValue = new VoiceCallControllerKt$VoiceCallHost$9$1(controller);
                composerStartRestartGroup.updateRememberedValue(voiceCallControllerKt$VoiceCallHost$9$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            VoiceCallPageKt.VoiceCallGate(stage3, function0, function1, function2, (Function0) ((KFunction) voiceCallControllerKt$VoiceCallHost$9$1RememberedValue), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallControllerKt.VoiceCallHost$lambda$23(controller, i, onGoConfigure, showPage, hidePage, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$5$lambda$4(VoiceCallController voiceCallController, Function0 function0, Function0 function1) {
        voiceCallController.setShowPage(function0);
        voiceCallController.setHidePage(function1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$7$lambda$6(VoiceCallController voiceCallController, boolean z) {
        voiceCallController.onPermissionResult(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$10$lambda$9(VoiceCallController voiceCallController) {
        voiceCallController.onResume();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$17$lambda$16(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$19$lambda$18(Context context) {
        context.startActivity(new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, context.getPackageName(), null)).addFlags(268435456));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallHost$lambda$21$lambda$20(VoiceCallController voiceCallController, Function1 function1, VoiceCallStage.Gate gate) {
        voiceCallController.collapse();
        function1.invoke(gate.getStage());
        return Unit.INSTANCE;
    }

    public static final void VoiceCallScreen(final VoiceCallController controller, final Function0<Unit> onGone, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(onGone, "onGone");
        Composer composerStartRestartGroup = composer.startRestartGroup(-189322807);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(controller) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onGone) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-189322807, i2, -1, "com.wangzan101.mika.voicecall.ui.VoiceCallScreen (VoiceCallController.kt:545)");
            }
            VoiceCallStage stage = controller.getStage();
            VoiceCallStage.InCall inCall = stage instanceof VoiceCallStage.InCall ? (VoiceCallStage.InCall) stage : null;
            final VoiceCallHolder call = inCall != null ? inCall.getCall() : null;
            composerStartRestartGroup.startReplaceGroup(-1550585989);
            if (call == null) {
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.startReplaceGroup(5004770);
                boolean z = (i2 & 112) == 32;
                VoiceCallControllerKt$VoiceCallScreen$1$1 voiceCallControllerKt$VoiceCallScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (z || voiceCallControllerKt$VoiceCallScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    voiceCallControllerKt$VoiceCallScreen$1$1RememberedValue = new VoiceCallControllerKt$VoiceCallScreen$1$1(onGone, null);
                    composerStartRestartGroup.updateRememberedValue(voiceCallControllerKt$VoiceCallScreen$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceGroup();
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) voiceCallControllerKt$VoiceCallScreen$1$1RememberedValue, composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VoiceCallControllerKt.VoiceCallScreen$lambda$25(controller, onGone, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(5004770);
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoiceCallControllerKt.VoiceCallScreen$lambda$27$lambda$26(controller);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue, composerStartRestartGroup, 0, 1);
            final VoiceCallDeps deps = controller.getDeps();
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean zChanged = composerStartRestartGroup.changed(call);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (Flow) deps.getCalls().invoke(call.getConversationId());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            State stateCollectAsState = SnapshotStateKt.collectAsState((Flow) objRememberedValue2, CollectionsKt.emptyList(), null, composerStartRestartGroup, 48, 2);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z3 = i3 == 4;
            VoiceCallControllerKt$VoiceCallScreen$4$1 voiceCallControllerKt$VoiceCallScreen$4$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || voiceCallControllerKt$VoiceCallScreen$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                voiceCallControllerKt$VoiceCallScreen$4$1RememberedValue = new VoiceCallControllerKt$VoiceCallScreen$4$1(controller);
                composerStartRestartGroup.updateRememberedValue(voiceCallControllerKt$VoiceCallScreen$4$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceGroup();
            Function0 function0 = (Function0) ((KFunction) voiceCallControllerKt$VoiceCallScreen$4$1RememberedValue);
            composerStartRestartGroup.startReplaceGroup(5004770);
            boolean z4 = i3 == 4;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z4 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallControllerKt.VoiceCallScreen$lambda$32$lambda$31(controller, (VoiceCallFeedItem.Task) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            composerStartRestartGroup.endReplaceGroup();
            List<ConversationCall> listVoiceCallScreen$lambda$29 = VoiceCallScreen$lambda$29(stateCollectAsState);
            composerStartRestartGroup.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(deps) | composerStartRestartGroup.changed(call);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCallControllerKt.VoiceCallScreen$lambda$34$lambda$33(deps, call, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            composerStartRestartGroup.endReplaceGroup();
            VoiceCallPageKt.VoiceCallPage(call, function0, function1, listVoiceCallScreen$lambda$29, (Function1) objRememberedValue4, composerStartRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceCallControllerKt.VoiceCallScreen$lambda$35(controller, onGone, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallScreen$lambda$27$lambda$26(VoiceCallController voiceCallController) {
        voiceCallController.collapse();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallScreen$lambda$32$lambda$31(VoiceCallController voiceCallController, VoiceCallFeedItem.Task it) {
        Intrinsics.checkNotNullParameter(it, "it");
        voiceCallController.openTask(it.getTaskId(), it.getPhase());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallScreen$lambda$34$lambda$33(VoiceCallDeps voiceCallDeps, VoiceCallHolder voiceCallHolder, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        voiceCallDeps.getOpenCallRecord().invoke(voiceCallHolder.getConversationId(), it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult VoiceCallHost$lambda$13$lambda$12(final VoiceCallController voiceCallController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.voicecall.ui.VoiceCallControllerKt$VoiceCallHost$lambda$13$lambda$12$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                voiceCallController.teardown();
            }
        };
    }

    private static final List<ConversationCall> VoiceCallScreen$lambda$29(State<? extends List<ConversationCall>> state) {
        return state.getValue();
    }
}
