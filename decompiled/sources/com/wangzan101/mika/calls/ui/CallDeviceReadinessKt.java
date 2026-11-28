package com.wangzan101.mika.calls.ui;

import android.app.ActivityManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.calls.CallConfig;
import com.wangzan101.mika.calls.CallNotifications;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallRuntimeState;
import com.wangzan101.mika.calls.CallStandbyService;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.tool.LinkPolicy;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.SurfacesKt;
import com.wangzan101.mika.ui.components.TileTone;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaSpace;
import com.wangzan101.mika.ui.theme.MikaTheme;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: CallDeviceReadiness.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a#\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0002\u0010\r\u001a\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a3\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0002\u0010\u0018\u001a\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000\u001aE\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0001¢\u0006\u0002\u0010#\u001a\u001d\u0010$\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010%\u001a+\u0010&\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0001¢\u0006\u0002\u0010(\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)²\u0006\n\u0010*\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"phonePermissions", "", "", "notificationSettingsChannel", "block", "Lcom/wangzan101/mika/calls/ui/CallNotificationBlock;", "rememberCallDeviceControls", "Lcom/wangzan101/mika/calls/ui/CallDeviceControls;", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "onSettingsError", "Lkotlin/Function0;", "", "(Lcom/wangzan101/mika/calls/CallRuntime;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lcom/wangzan101/mika/calls/ui/CallDeviceControls;", "readCallDeviceReadiness", "Lcom/wangzan101/mika/calls/ui/CallDeviceReadiness;", "context", "Landroid/content/Context;", "CallPermissionRows", "device", "helperConnected", "", PocketGuardManager.ENABLED, "onHelperSetup", "(Lcom/wangzan101/mika/calls/ui/CallDeviceControls;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "backgroundStandbyStatus", "", "config", "Lcom/wangzan101/mika/calls/CallConfig;", "state", "Lcom/wangzan101/mika/calls/CallRuntimeState;", "CallBackgroundStandbyRow", "canStart", "onStart", "onBlocked", "(Lcom/wangzan101/mika/calls/CallConfig;Lcom/wangzan101/mika/calls/CallRuntimeState;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "CallBatterySettingsRow", "(Lcom/wangzan101/mika/calls/ui/CallDeviceControls;ZLandroidx/compose/runtime/Composer;I)V", "CallLockedDialPendingRow", "onCancel", "(Lcom/wangzan101/mika/calls/CallRuntimeState;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", NotificationCompat.CATEGORY_STATUS, "phoneDenied", "notificationDenied"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CallDeviceReadinessKt {
    private static final List<String> phonePermissions = CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_PHONE_STATE", "android.permission.CALL_PHONE"});

    /* JADX INFO: compiled from: CallDeviceReadiness.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CallNotificationBlock.values().length];
            try {
                iArr[CallNotificationBlock.CallChannel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallNotificationBlock.StandbyChannel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallNotificationBlock.Permission.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallNotificationBlock.App.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CallNotificationBlock.Unknown.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CallNotificationBlock.None.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallBatteryPolicy.values().length];
            try {
                iArr2[CallBatteryPolicy.Restricted.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallBatteryPolicy.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CallBatteryPolicy.Unrestricted.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CallBatteryPolicy.Unknown.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallBackgroundStandbyRow$lambda$39(CallConfig callConfig, CallRuntimeState callRuntimeState, boolean z, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        CallBackgroundStandbyRow(callConfig, callRuntimeState, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallBatterySettingsRow$lambda$41(CallDeviceControls callDeviceControls, boolean z, int i, Composer composer, int i2) {
        CallBatterySettingsRow(callDeviceControls, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallLockedDialPendingRow$lambda$42(CallRuntimeState callRuntimeState, boolean z, Function0 function0, int i, Composer composer, int i2) {
        CallLockedDialPendingRow(callRuntimeState, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallPermissionRows$lambda$36(CallDeviceControls callDeviceControls, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        CallPermissionRows(callDeviceControls, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String notificationSettingsChannel(CallNotificationBlock block) {
        Intrinsics.checkNotNullParameter(block, "block");
        int i = WhenMappings.$EnumSwitchMapping$0[block.ordinal()];
        if (i == 1) {
            return CallNotifications.CHANNEL;
        }
        if (i != 2) {
            return null;
        }
        return CallStandbyService.CHANNEL;
    }

    public static final CallDeviceControls rememberCallDeviceControls(final CallRuntime runtime, final Function0<Unit> onSettingsError, Composer composer, int i) {
        boolean z;
        final Intent intent;
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(onSettingsError, "onSettingsError");
        composer.startReplaceGroup(-55576263);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-55576263, i, -1, "com.wangzan101.mika.calls.ui.rememberCallDeviceControls (CallDeviceReadiness.kt:86)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) objConsume;
        ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object objConsume2 = composer.consume(localLifecycleOwner);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Lifecycle lifecycle = ((LifecycleOwner) objConsume2).getLifecycle();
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
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(context);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(readCallDeviceReadiness(context), null, 2, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final MutableState mutableState = (MutableState) objRememberedValue2;
        composer.endReplaceGroup();
        Object[] objArr = new Object[0];
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$4$lambda$3();
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        final MutableState mutableState2 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr, (Saver) null, (String) null, (Function0) objRememberedValue3, composer, 3072, 6);
        Object[] objArr2 = new Object[0];
        composer.startReplaceGroup(1849434622);
        Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$8$lambda$7();
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        final MutableState mutableState3 = (MutableState) RememberSaveableKt.m3428rememberSaveable(objArr2, (Saver) null, (String) null, (Function0) objRememberedValue4, composer, 3072, 6);
        ActivityResultContracts.RequestMultiplePermissions requestMultiplePermissions = new ActivityResultContracts.RequestMultiplePermissions();
        composer.startReplaceGroup(-1224400529);
        boolean zChanged2 = composer.changed(mutableState) | composer.changedInstance(context) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(coroutineScope) | composer.changedInstance(runtime);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
            Object obj = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$12$lambda$11(context, coroutineScope, mutableState, mutableState2, mutableState3, runtime, (Map) obj2);
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue5 = obj;
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestMultiplePermissions, (Function1) objRememberedValue5, composer, 0);
        ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
        composer.startReplaceGroup(-1224400529);
        boolean zChanged3 = composer.changed(mutableState) | composer.changedInstance(context) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(coroutineScope) | composer.changedInstance(runtime);
        Object objRememberedValue6 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
            Object obj2 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$14$lambda$13(context, coroutineScope, mutableState, mutableState2, mutableState3, runtime, ((Boolean) obj3).booleanValue());
                }
            };
            composer.updateRememberedValue(obj2);
            objRememberedValue6 = obj2;
        }
        composer.endReplaceGroup();
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue6, composer, 0);
        composer.startReplaceGroup(-1224400529);
        boolean zChanged4 = composer.changed(mutableState) | composer.changedInstance(context) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(coroutineScope) | composer.changedInstance(runtime) | composer.changedInstance(lifecycle);
        Object objRememberedValue7 = composer.rememberedValue();
        if (zChanged4 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
            Object obj3 = new Function1() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$18$lambda$17(lifecycle, context, coroutineScope, mutableState, mutableState2, mutableState3, runtime, (DisposableEffectScope) obj4);
                }
            };
            composer.updateRememberedValue(obj3);
            objRememberedValue7 = obj3;
        }
        composer.endReplaceGroup();
        EffectsKt.DisposableEffect(lifecycle, context, runtime, (Function1) objRememberedValue7, composer, (i << 6) & 896);
        final Intent intent2 = new Intent(LinkPolicy.APP_DETAILS, Uri.fromParts(MainScreenWatch.KEY_PACKAGE, context.getPackageName(), null));
        final Intent intentPutExtra = new Intent("android.settings.APP_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        boolean z2 = rememberCallDeviceControls$lambda$1(mutableState).getNotificationBlock() == CallNotificationBlock.Permission && !rememberCallDeviceControls$lambda$9(mutableState3);
        CallDeviceReadiness callDeviceReadinessRememberCallDeviceControls$lambda$1 = rememberCallDeviceControls$lambda$1(mutableState);
        int i2 = rememberCallDeviceControls$lambda$5(mutableState2) ? R.string.calls_device_open_app_settings : R.string.calls_device_allow_phone;
        int i3 = z2 ? R.string.calls_device_allow_notifications : R.string.calls_notification_settings;
        composer.startReplaceGroup(-1224400529);
        int i4 = (i & 112) ^ 48;
        boolean zChangedInstance = composer.changedInstance(context) | composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changedInstance(coroutineScope) | composer.changedInstance(runtime) | ((i4 > 32 && composer.changed(onSettingsError)) || (i & 48) == 32) | composer.changedInstance(intent2) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
        Object objRememberedValue8 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
            z = false;
            Object obj4 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$20$lambda$19(context, intent2, managedActivityResultLauncherRememberLauncherForActivityResult, coroutineScope, mutableState, mutableState2, mutableState3, runtime, onSettingsError);
                }
            };
            composer.updateRememberedValue(obj4);
            objRememberedValue8 = obj4;
        } else {
            z = false;
        }
        Function0 function0 = (Function0) objRememberedValue8;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance2 = composer.changedInstance(context) | composer.changed(mutableState3) | (((i4 <= 32 || !composer.changed(onSettingsError)) && (i & 48) != 32) ? z : true) | composer.changedInstance(intentPutExtra) | composer.changedInstance(intent2) | composer.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult2) | composer.changed(mutableState) | composer.changed(r9) | composer.changedInstance(coroutineScope) | composer.changedInstance(runtime);
        Object objRememberedValue9 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
            intent = intent2;
            Object obj5 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$22$lambda$21(context, intentPutExtra, intent2, managedActivityResultLauncherRememberLauncherForActivityResult2, mutableState3, onSettingsError, coroutineScope, mutableState, mutableState2, runtime);
                }
            };
            composer.updateRememberedValue(obj5);
            objRememberedValue9 = obj5;
        } else {
            intent = intent2;
        }
        Function0 function1 = (Function0) objRememberedValue9;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance3 = composer.changedInstance(context) | (((i4 <= 32 || !composer.changed(onSettingsError)) && (i & 48) != 32) ? z : true) | composer.changedInstance(intentPutExtra) | composer.changedInstance(intent);
        Object objRememberedValue10 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue10 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$24$lambda$23(context, intentPutExtra, intent, onSettingsError);
                }
            };
            composer.updateRememberedValue(objRememberedValue10);
        }
        Function0 function2 = (Function0) objRememberedValue10;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance4 = composer.changedInstance(context) | (((i4 <= 32 || !composer.changed(onSettingsError)) && (i & 48) != 32) ? z : true) | composer.changedInstance(intent);
        Object objRememberedValue11 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue11 = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallDeviceReadinessKt.rememberCallDeviceControls$lambda$26$lambda$25(intent, context, onSettingsError);
                }
            };
            composer.updateRememberedValue(objRememberedValue11);
        }
        composer.endReplaceGroup();
        CallDeviceControls callDeviceControls = new CallDeviceControls(callDeviceReadinessRememberCallDeviceControls$lambda$1, i2, i3, function0, function1, function2, (Function0) objRememberedValue11);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return callDeviceControls;
    }

    private static final CallDeviceReadiness rememberCallDeviceControls$lambda$1(MutableState<CallDeviceReadiness> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState rememberCallDeviceControls$lambda$4$lambda$3() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean rememberCallDeviceControls$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void rememberCallDeviceControls$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void rememberCallDeviceControls$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState rememberCallDeviceControls$lambda$8$lambda$7() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean rememberCallDeviceControls$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void rememberCallDeviceControls$readBack(Context context, CoroutineScope coroutineScope, MutableState<CallDeviceReadiness> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, CallRuntime callRuntime) {
        mutableState.setValue(readCallDeviceReadiness(context));
        if (rememberCallDeviceControls$lambda$1(mutableState).getPhoneAllowed()) {
            rememberCallDeviceControls$lambda$6(mutableState2, false);
        }
        if (rememberCallDeviceControls$lambda$1(mutableState).getNotificationBlock() != CallNotificationBlock.Permission) {
            rememberCallDeviceControls$lambda$10(mutableState3, false);
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CallDeviceReadinessKt$rememberCallDeviceControls$readBack$1(callRuntime, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$12$lambda$11(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, CallRuntime callRuntime, Map it) {
        Intrinsics.checkNotNullParameter(it, "it");
        rememberCallDeviceControls$readBack(context, coroutineScope, mutableState, mutableState2, mutableState3, callRuntime);
        rememberCallDeviceControls$lambda$6(mutableState2, !rememberCallDeviceControls$lambda$1(mutableState).getPhoneAllowed());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$14$lambda$13(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, CallRuntime callRuntime, boolean z) {
        rememberCallDeviceControls$readBack(context, coroutineScope, mutableState, mutableState2, mutableState3, callRuntime);
        rememberCallDeviceControls$lambda$10(mutableState3, rememberCallDeviceControls$lambda$1(mutableState).getNotificationBlock() == CallNotificationBlock.Permission);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberCallDeviceControls$lambda$18$lambda$17(final Lifecycle lifecycle, final Context context, final CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final CallRuntime callRuntime, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                CallDeviceReadinessKt.rememberCallDeviceControls$lambda$18$lambda$17$lambda$15(context, coroutineScope, mutableState, mutableState2, mutableState3, callRuntime, lifecycleOwner, event);
            }
        };
        lifecycle.addObserver(lifecycleEventObserver);
        return new DisposableEffectResult() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$rememberCallDeviceControls$lambda$18$lambda$17$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                lifecycle.removeObserver(lifecycleEventObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rememberCallDeviceControls$lambda$18$lambda$17$lambda$15(Context context, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, CallRuntime callRuntime, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_RESUME) {
            rememberCallDeviceControls$readBack(context, coroutineScope, mutableState, mutableState2, mutableState3, callRuntime);
        }
    }

    private static final void rememberCallDeviceControls$openSettings(Context context, Function0<Unit> function0, Intent... intentArr) {
        for (Intent intent : intentArr) {
            try {
                context.startActivity(intent);
                return;
            } catch (ActivityNotFoundException | SecurityException unused) {
            }
        }
        function0.invoke();
    }

    private static final void rememberCallDeviceControls$openChannel(Context context, Intent intent, Intent intent2, Function0<Unit> function0, String str) {
        rememberCallDeviceControls$openSettings(context, function0, new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS").putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName()).putExtra("android.provider.extra.CHANNEL_ID", str), intent, intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$20$lambda$19(Context context, Intent intent, ManagedActivityResultLauncher managedActivityResultLauncher, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, CallRuntime callRuntime, Function0 function0) {
        List<String> missingPhonePermissions = readCallDeviceReadiness(context).getMissingPhonePermissions();
        if (missingPhonePermissions.isEmpty()) {
            rememberCallDeviceControls$readBack(context, coroutineScope, mutableState, mutableState2, mutableState3, callRuntime);
        } else if (rememberCallDeviceControls$lambda$5(mutableState2)) {
            rememberCallDeviceControls$openSettings(context, function0, intent);
        } else {
            managedActivityResultLauncher.launch(missingPhonePermissions.toArray(new String[0]));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$22$lambda$21(Context context, Intent intent, Intent intent2, ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, Function0 function0, CoroutineScope coroutineScope, MutableState mutableState2, MutableState mutableState3, CallRuntime callRuntime) {
        CallNotificationBlock notificationBlock = readCallDeviceReadiness(context).getNotificationBlock();
        switch (WhenMappings.$EnumSwitchMapping$0[notificationBlock.ordinal()]) {
            case 1:
            case 2:
                String strNotificationSettingsChannel = notificationSettingsChannel(notificationBlock);
                if (strNotificationSettingsChannel == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                rememberCallDeviceControls$openChannel(context, intent, intent2, function0, strNotificationSettingsChannel);
                break;
                break;
            case 3:
                if (!rememberCallDeviceControls$lambda$9(mutableState)) {
                    managedActivityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
                } else {
                    rememberCallDeviceControls$openSettings(context, function0, intent, intent2);
                }
                break;
            case 4:
            case 5:
                rememberCallDeviceControls$openSettings(context, function0, intent, intent2);
                break;
            case 6:
                rememberCallDeviceControls$readBack(context, coroutineScope, mutableState2, mutableState3, mutableState, callRuntime);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$24$lambda$23(Context context, Intent intent, Intent intent2, Function0 function0) {
        rememberCallDeviceControls$openChannel(context, intent, intent2, function0, CallNotifications.CHANNEL);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberCallDeviceControls$lambda$26$lambda$25(Intent intent, Context context, Function0 function0) {
        rememberCallDeviceControls$openSettings(context, function0, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"), intent);
        return Unit.INSTANCE;
    }

    private static final CallDeviceReadiness readCallDeviceReadiness(Context context) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        CallBatteryPolicy callBatteryPolicy;
        CallNotificationBlock callNotificationBlock;
        List<String> list = phonePermissions;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (context.checkSelfPermission((String) obj) != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        try {
            Result.Companion companion = Result.INSTANCE;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager == null) {
                callNotificationBlock = CallNotificationBlock.Unknown;
            } else if (Build.VERSION.SDK_INT >= 33 && context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
                callNotificationBlock = CallNotificationBlock.Permission;
            } else if (notificationManager.areNotificationsEnabled()) {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(CallNotifications.CHANNEL);
                if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                    callNotificationBlock = CallNotificationBlock.CallChannel;
                } else {
                    NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(CallStandbyService.CHANNEL);
                    if (notificationChannel2 != null && notificationChannel2.getImportance() == 0) {
                        callNotificationBlock = CallNotificationBlock.StandbyChannel;
                    } else {
                        callNotificationBlock = CallNotificationBlock.None;
                    }
                }
            } else {
                callNotificationBlock = CallNotificationBlock.App;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(callNotificationBlock);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        CallNotificationBlock callNotificationBlock2 = CallNotificationBlock.Unknown;
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = callNotificationBlock2;
        }
        CallNotificationBlock callNotificationBlock3 = (CallNotificationBlock) objM9749constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
            PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
            if (activityManager != null && activityManager.isBackgroundRestricted()) {
                callBatteryPolicy = CallBatteryPolicy.Restricted;
            } else if (powerManager == null) {
                callBatteryPolicy = CallBatteryPolicy.Unknown;
            } else {
                callBatteryPolicy = powerManager.isIgnoringBatteryOptimizations(context.getPackageName()) ? CallBatteryPolicy.Unrestricted : CallBatteryPolicy.Managed;
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl(callBatteryPolicy);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        CallBatteryPolicy callBatteryPolicy2 = CallBatteryPolicy.Unknown;
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = callBatteryPolicy2;
        }
        return new CallDeviceReadiness(arrayList2, callNotificationBlock3, (CallBatteryPolicy) objM9749constructorimpl2);
    }

    public static final void CallPermissionRows(final CallDeviceControls device, final boolean z, final boolean z2, final Function0<Unit> onHelperSetup, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(onHelperSetup, "onHelperSetup");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1569551906);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(device) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onHelperSetup) ? 2048 : 1024;
        }
        if ((i2 & 1171) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1569551906, i2, -1, "com.wangzan101.mika.calls.ui.CallPermissionRows (CallDeviceReadiness.kt:198)");
            }
            CallDeviceReadiness readiness = device.getReadiness();
            String strStringResource = null;
            final Function0<Unit> phoneAction = (!z2 || readiness.getPhoneAllowed()) ? null : device.getPhoneAction();
            ImageVector phone = MikaIcons.INSTANCE.getPhone();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_device_phone_permissions, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(readiness.getPhoneAllowed() ? R.string.calls_device_permission_granted : R.string.calls_device_phone_permissions_note, composerStartRestartGroup, 0);
            TileTone tileTone = readiness.getPhoneAllowed() ? TileTone.Ok : TileTone.Warn;
            composerStartRestartGroup.startReplaceGroup(-805841491);
            String strStringResource4 = phoneAction == null ? null : StringResources_androidKt.stringResource(device.getPhoneActionLabel(), composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(phone, strStringResource2, strStringResource3, false, 0L, tileTone, null, strStringResource4, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), phoneAction, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-12310691, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallPermissionRows.2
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
                        ComposerKt.traceEventStart(-12310691, i4, -1, "com.wangzan101.mika.calls.ui.CallPermissionRows.<anonymous> (CallDeviceReadiness.kt:207)");
                    }
                    if (phoneAction != null) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7256);
            final Function0<Unit> notificationAction = (!z2 || readiness.getStandbyNotificationsAllowed()) ? null : device.getNotificationAction();
            ImageVector bell = MikaIcons.INSTANCE.getBell();
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.calls_device_notifications, composerStartRestartGroup, 0);
            switch (WhenMappings.$EnumSwitchMapping$0[readiness.getNotificationBlock().ordinal()]) {
                case 1:
                    i3 = R.string.calls_device_notifications_calls_off;
                    break;
                case 2:
                    i3 = R.string.calls_device_notifications_standby_off;
                    break;
                case 3:
                    i3 = R.string.calls_device_notifications_permission_missing;
                    break;
                case 4:
                    i3 = R.string.calls_device_notifications_app_off;
                    break;
                case 5:
                    i3 = R.string.calls_device_notifications_unknown;
                    break;
                case 6:
                    i3 = R.string.calls_device_permission_granted;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            String strStringResource6 = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            TileTone tileTone2 = readiness.getStandbyNotificationsAllowed() ? TileTone.Ok : TileTone.Warn;
            composerStartRestartGroup.startReplaceGroup(-805805676);
            String strStringResource7 = notificationAction == null ? null : StringResources_androidKt.stringResource(device.getNotificationActionLabel(), composerStartRestartGroup, 0);
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(bell, strStringResource5, strStringResource6, false, 0L, tileTone2, null, strStringResource7, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), notificationAction, null, 0, null, ComposableLambdaKt.rememberComposableLambda(1001020884, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallPermissionRows.4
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
                        ComposerKt.traceEventStart(1001020884, i4, -1, "com.wangzan101.mika.calls.ui.CallPermissionRows.<anonymous> (CallDeviceReadiness.kt:223)");
                    }
                    if (notificationAction != null) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7256);
            final Function0<Unit> function0 = z2 ? onHelperSetup : null;
            ImageVector link = MikaIcons.INSTANCE.getLink();
            String strStringResource8 = StringResources_androidKt.stringResource(R.string.calls_helper_name, composerStartRestartGroup, 0);
            String strStringResource9 = StringResources_androidKt.stringResource(z ? R.string.calls_device_helper_connected : R.string.calls_helper_disconnected, composerStartRestartGroup, 0);
            TileTone tileTone3 = z ? TileTone.Ok : TileTone.Warn;
            composerStartRestartGroup.startReplaceGroup(-805788023);
            if (function0 != null) {
                strStringResource = StringResources_androidKt.stringResource(z ? R.string.calls_helper_manage : R.string.calls_helper_set_up, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(link, strStringResource8, strStringResource9, false, 0L, tileTone3, null, strStringResource, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-446985963, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallPermissionRows.6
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
                        ComposerKt.traceEventStart(-446985963, i4, -1, "com.wangzan101.mika.calls.ui.CallPermissionRows.<anonymous> (CallDeviceReadiness.kt:233)");
                    }
                    if (function0 != null) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, 6, 3072, 7256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallDeviceReadinessKt.CallPermissionRows$lambda$36(device, z, z2, onHelperSetup, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int backgroundStandbyStatus(CallConfig config, CallRuntimeState state) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!config.getAutoAnswer()) {
            return R.string.calls_background_auto_off;
        }
        if (state.getBackgroundStandbyStarting()) {
            return R.string.calls_background_starting;
        }
        return state.getBackgroundStandbyRunning() ? R.string.calls_background_running : R.string.calls_background_not_running;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX WARN: Code duplicated, block: B:90:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:98:0x016b  */
    public static final void CallBackgroundStandbyRow(final CallConfig config, final CallRuntimeState state, final boolean z, final Function0<Unit> onStart, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        Function0<Unit> function2;
        boolean z2;
        final Function0<Unit> function3;
        TileTone tileTone;
        int i4;
        String strStringResource;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Composer composerStartRestartGroup = composer.startRestartGroup(17061202);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(config) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(state) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onStart) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & CpioConstants.C_ISBLK) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
            }
            if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                if (i5 != 0) {
                    function2 = null;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(17061202, i3, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow (CallDeviceReadiness.kt:247)");
                }
                if (state.getBackgroundStandbyStarting() && !state.getBackgroundStandbyRunning() && config.getAutoAnswer()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2 && z) {
                    function3 = onStart;
                } else if (z2) {
                    function3 = function2;
                } else {
                    function3 = null;
                }
                ImageVector shield = MikaIcons.INSTANCE.getShield();
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_background_service, composerStartRestartGroup, 0);
                String strStringResource3 = StringResources_androidKt.stringResource(backgroundStandbyStatus(config, state), composerStartRestartGroup, 0);
                if (state.getBackgroundStandbyRunning()) {
                    tileTone = TileTone.Ok;
                } else {
                    tileTone = TileTone.Neutral;
                }
                TileTone tileTone2 = tileTone;
                composerStartRestartGroup.startReplaceGroup(-784032830);
                if (function3 == null) {
                    strStringResource = null;
                } else {
                    if (z) {
                        i4 = R.string.calls_background_start;
                    } else {
                        i4 = R.string.calls_device_and_permissions;
                    }
                    strStringResource = StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                RowsKt.m9161ListRowkE2Emc(shield, strStringResource2, strStringResource3, false, 0L, tileTone2, null, strStringResource, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), function3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1134590541, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallBackgroundStandbyRow.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                        invoke(rowScope, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ListRow, Composer composer2, int i6) {
                        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                        if ((i6 & 17) == 16 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1134590541, i6, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow.<anonymous> (CallDeviceReadiness.kt:257)");
                        }
                        if (function3 != null) {
                            RowsKt.RowChevron(composer2, 0);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7256);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0<Unit> function4 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CallDeviceReadinessKt.CallBackgroundStandbyRow$lambda$39(config, state, z, onStart, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= CpioConstants.C_ISBLK;
        function1 = function0;
        if ((i3 & 9363) == 9362) {
            if (i5 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(17061202, i3, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow (CallDeviceReadiness.kt:247)");
            }
            if (state.getBackgroundStandbyStarting()) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (z2) {
                    function3 = function2;
                } else {
                    function3 = null;
                }
            } else if (z2) {
                function3 = function2;
            } else {
                function3 = null;
            }
            ImageVector shield2 = MikaIcons.INSTANCE.getShield();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.calls_background_service, composerStartRestartGroup, 0);
            String strStringResource5 = StringResources_androidKt.stringResource(backgroundStandbyStatus(config, state), composerStartRestartGroup, 0);
            if (state.getBackgroundStandbyRunning()) {
                tileTone = TileTone.Ok;
            } else {
                tileTone = TileTone.Neutral;
            }
            TileTone tileTone3 = tileTone;
            composerStartRestartGroup.startReplaceGroup(-784032830);
            if (function3 == null) {
                strStringResource = null;
            } else {
                if (z) {
                    i4 = R.string.calls_background_start;
                } else {
                    i4 = R.string.calls_device_and_permissions;
                }
                strStringResource = StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(shield2, strStringResource4, strStringResource5, false, 0L, tileTone3, null, strStringResource, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), function3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1134590541, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallBackgroundStandbyRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i6) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i6 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1134590541, i6, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow.<anonymous> (CallDeviceReadiness.kt:257)");
                    }
                    if (function3 != null) {
                        RowsKt.RowChevron(composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        } else {
            if (i5 != 0) {
                function2 = null;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(17061202, i3, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow (CallDeviceReadiness.kt:247)");
            }
            if (state.getBackgroundStandbyStarting()) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (!z2) {
                if (z2) {
                    function3 = function2;
                } else {
                    function3 = null;
                }
            } else if (z2) {
                function3 = function2;
            } else {
                function3 = null;
            }
            ImageVector shield3 = MikaIcons.INSTANCE.getShield();
            String strStringResource6 = StringResources_androidKt.stringResource(R.string.calls_background_service, composerStartRestartGroup, 0);
            String strStringResource7 = StringResources_androidKt.stringResource(backgroundStandbyStatus(config, state), composerStartRestartGroup, 0);
            if (state.getBackgroundStandbyRunning()) {
                tileTone = TileTone.Ok;
            } else {
                tileTone = TileTone.Neutral;
            }
            TileTone tileTone4 = tileTone;
            composerStartRestartGroup.startReplaceGroup(-784032830);
            if (function3 == null) {
                strStringResource = null;
            } else {
                if (z) {
                    i4 = R.string.calls_background_start;
                } else {
                    i4 = R.string.calls_device_and_permissions;
                }
                strStringResource = StringResources_androidKt.stringResource(i4, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(shield3, strStringResource6, strStringResource7, false, 0L, tileTone4, null, strStringResource, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), function3, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-1134590541, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallBackgroundStandbyRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i6) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i6 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1134590541, i6, -1, "com.wangzan101.mika.calls.ui.CallBackgroundStandbyRow.<anonymous> (CallDeviceReadiness.kt:257)");
                    }
                    if (function3 != null) {
                        RowsKt.RowChevron(composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 7256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function5 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallDeviceReadinessKt.CallBackgroundStandbyRow$lambda$39(config, state, z, onStart, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CallBatterySettingsRow(final CallDeviceControls device, final boolean z, Composer composer, final int i) {
        int i2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(device, "device");
        Composer composerStartRestartGroup = composer.startRestartGroup(1584723348);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(device) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1584723348, i2, -1, "com.wangzan101.mika.calls.ui.CallBatterySettingsRow (CallDeviceReadiness.kt:261)");
            }
            CallBatteryPolicy batteryPolicy = device.getReadiness().getBatteryPolicy();
            ImageVector gear = MikaIcons.INSTANCE.getGear();
            String strStringResource = StringResources_androidKt.stringResource(R.string.calls_background_battery, composerStartRestartGroup, 0);
            int i4 = WhenMappings.$EnumSwitchMapping$1[batteryPolicy.ordinal()];
            if (i4 == 1) {
                i3 = R.string.calls_background_battery_restricted;
            } else if (i4 == 2) {
                i3 = R.string.calls_background_battery_managed;
            } else if (i4 == 3) {
                i3 = R.string.calls_background_battery_unrestricted;
            } else {
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = R.string.calls_background_battery_unknown;
            }
            String strStringResource2 = StringResources_androidKt.stringResource(i3, composerStartRestartGroup, 0);
            TileTone tileTone = batteryPolicy == CallBatteryPolicy.Restricted ? TileTone.Warn : TileTone.Neutral;
            composerStartRestartGroup.startReplaceGroup(-1794228671);
            String strStringResource3 = z ? StringResources_androidKt.stringResource(R.string.calls_background_open_battery, composerStartRestartGroup, 0) : null;
            composerStartRestartGroup.endReplaceGroup();
            TileTone tileTone2 = tileTone;
            composer2 = composerStartRestartGroup;
            RowsKt.m9161ListRowkE2Emc(gear, strStringResource, strStringResource2, false, 0L, tileTone2, null, strStringResource3, MikaTheme.INSTANCE.getColors(composerStartRestartGroup, 6).getAccent(), z ? device.getBatteryAction() : null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-291074733, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallBatterySettingsRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                    invoke(rowScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer3, int i5) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i5 & 17) == 16 && composer3.getSkipping()) {
                        composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-291074733, i5, -1, "com.wangzan101.mika.calls.ui.CallBatterySettingsRow.<anonymous> (CallDeviceReadiness.kt:274)");
                    }
                    if (z) {
                        RowsKt.RowChevron(composer3, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composer2, 6, 3072, 7256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallDeviceReadinessKt.CallBatterySettingsRow$lambda$41(device, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void CallLockedDialPendingRow(final CallRuntimeState state, final boolean z, final Function0<Unit> onCancel, Composer composer, final int i) {
        int i2;
        final String strStringResource;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Composer composerStartRestartGroup = composer.startRestartGroup(2107337818);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCancel) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2107337818, i2, -1, "com.wangzan101.mika.calls.ui.CallLockedDialPendingRow (CallDeviceReadiness.kt:278)");
            }
            if (state.getLockedDialPreparing()) {
                composerStartRestartGroup.startReplaceGroup(-2072914859);
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_device_locked_dial_preparing, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getLockedDialRemainingSeconds() != null) {
                composerStartRestartGroup.startReplaceGroup(-2072911218);
                strStringResource = StringResources_androidKt.stringResource(R.string.calls_device_locked_dial_remaining, new Object[]{state.getLockedDialRemainingSeconds()}, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(164390147);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource = null;
            }
            SurfacesKt.GroupCard(TestTagKt.testTag(PaddingKt.m685paddingVpY3zN4$default(Modifier.INSTANCE, MikaSpace.INSTANCE.m9246getPageD9Ej5fM(), 0.0f, 2, null), "call-locked-dial-pending"), ComposableLambdaKt.rememberComposableLambda(91628013, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallLockedDialPendingRow.1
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
                        ComposerKt.traceEventStart(91628013, i3, -1, "com.wangzan101.mika.calls.ui.CallLockedDialPendingRow.<anonymous> (CallDeviceReadiness.kt:287)");
                    }
                    ImageVector phone = MikaIcons.INSTANCE.getPhone();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.calls_device_locked_dial_pending, composer2, 0);
                    String str = strStringResource;
                    final Function0<Unit> function0 = onCancel;
                    final boolean z2 = z;
                    RowsKt.m9161ListRowkE2Emc(phone, strStringResource2, str, true, 0L, null, null, null, 0L, null, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-970589682, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt.CallLockedDialPendingRow.1.1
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
                                ComposerKt.traceEventStart(-970589682, i4, -1, "com.wangzan101.mika.calls.ui.CallLockedDialPendingRow.<anonymous>.<anonymous> (CallDeviceReadiness.kt:288)");
                            }
                            ButtonKt.TextButton(function0, TestTagKt.testTag(Modifier.INSTANCE, "call-locked-dial-cancel"), z2, null, null, null, null, null, null, ComposableSingletons$CallDeviceReadinessKt.INSTANCE.m6954getLambda$1701135477$app_release(), composer3, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, 3078, 3072, 8176);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 54, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.calls.ui.CallDeviceReadinessKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CallDeviceReadinessKt.CallLockedDialPendingRow$lambda$42(state, z, onCancel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
