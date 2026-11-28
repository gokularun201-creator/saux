package com.wangzan101.mika.about.ui;

import android.content.Context;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.about.ApkDownloadState;
import com.wangzan101.mika.about.ApkUpdater;
import com.wangzan101.mika.about.DownloadPhase;
import com.wangzan101.mika.about.ReleaseInfo;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: UpdateDownloadControls.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001aQ\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0001¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"UpdateDownloadControls", "", "release", "Lcom/wangzan101/mika/about/ReleaseInfo;", "(Lcom/wangzan101/mika/about/ReleaseInfo;Landroidx/compose/runtime/Composer;I)V", "UpdateDownloadActions", "state", "Lcom/wangzan101/mika/about/ApkDownloadState;", "busy", "", "error", "", "onDownload", "Lkotlin/Function0;", "onInstall", "onCancel", "(Lcom/wangzan101/mika/about/ApkDownloadState;ZLjava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_release", "refresh"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UpdateDownloadControlsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadActions$lambda$23(ApkDownloadState apkDownloadState, boolean z, Integer num, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        UpdateDownloadActions(apkDownloadState, z, num, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadControls$lambda$21(ReleaseInfo releaseInfo, int i, Composer composer, int i2) {
        UpdateDownloadControls(releaseInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v26 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v26 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v26 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: androidx.compose.runtime.Composer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v12 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v26 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void UpdateDownloadControls(com.wangzan101.mika.about.ReleaseInfo r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instruction units count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.about.ui.UpdateDownloadControlsKt.UpdateDownloadControls(com.wangzan101.mika.about.ReleaseInfo, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApkDownloadState UpdateDownloadControls$lambda$1(MutableState<ApkDownloadState> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean UpdateDownloadControls$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UpdateDownloadControls$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Integer UpdateDownloadControls$lambda$7(MutableState<Integer> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int UpdateDownloadControls$lambda$10(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final void UpdateDownloadControls$run(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, MikaApp mikaApp, ReleaseInfo releaseInfo, MutableIntState mutableIntState, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        if (UpdateDownloadControls$lambda$4(mutableState)) {
            return;
        }
        UpdateDownloadControls$lambda$5(mutableState, true);
        mutableState2.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new UpdateDownloadControlsKt$UpdateDownloadControls$run$1(function1, mikaApp, releaseInfo, mutableState2, mutableState, mutableIntState, null), 3, null);
    }

    private static final void UpdateDownloadControls$install(Context context, ApkUpdater apkUpdater, ReleaseInfo releaseInfo, CoroutineScope coroutineScope, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, MikaApp mikaApp, MutableIntState mutableIntState) {
        UpdateDownloadControls$run(coroutineScope, mutableState, mutableState2, mikaApp, releaseInfo, mutableIntState, new UpdateDownloadControlsKt$UpdateDownloadControls$install$1(context, apkUpdater, releaseInfo, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadControls$lambda$13$lambda$12(Context context, ApkUpdater apkUpdater, ReleaseInfo releaseInfo, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MikaApp mikaApp, MutableIntState mutableIntState, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (context.getPackageManager().canRequestPackageInstalls()) {
            UpdateDownloadControls$install(context, apkUpdater, releaseInfo, coroutineScope, mutableState, mutableState2, mikaApp, mutableIntState);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadControls$lambda$16$lambda$15(ApkUpdater apkUpdater, ReleaseInfo releaseInfo, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MikaApp mikaApp, MutableIntState mutableIntState) {
        UpdateDownloadControls$run(coroutineScope, mutableState, mutableState2, mikaApp, releaseInfo, mutableIntState, new UpdateDownloadControlsKt$UpdateDownloadControls$2$1$1(apkUpdater, releaseInfo, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadControls$lambda$20$lambda$19(MikaApp mikaApp, ReleaseInfo releaseInfo, ApkUpdater apkUpdater, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState) {
        UpdateDownloadControls$run(coroutineScope, mutableState, mutableState2, mikaApp, releaseInfo, mutableIntState, new UpdateDownloadControlsKt$UpdateDownloadControls$4$1$1(mikaApp, releaseInfo, apkUpdater, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateDownloadControls$lambda$18$lambda$17(Context context, ApkUpdater apkUpdater, ReleaseInfo releaseInfo, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, MikaApp mikaApp, MutableIntState mutableIntState, ManagedActivityResultLauncher managedActivityResultLauncher) {
        if (context.getPackageManager().canRequestPackageInstalls()) {
            UpdateDownloadControls$install(context, apkUpdater, releaseInfo, coroutineScope, mutableState, mutableState2, mikaApp, mutableIntState);
        } else {
            UpdateDownloadControls$run(coroutineScope, mutableState, mutableState2, mikaApp, releaseInfo, mutableIntState, new UpdateDownloadControlsKt$UpdateDownloadControls$3$1$1(managedActivityResultLauncher, context, null));
        }
        return Unit.INSTANCE;
    }

    public static final void UpdateDownloadActions(final ApkDownloadState state, final boolean z, final Integer num, final Function0<Unit> onDownload, final Function0<Unit> onInstall, final Function0<Unit> onCancel, Composer composer, final int i) {
        int i2;
        String strStringResource;
        int iIntValue;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDownload, "onDownload");
        Intrinsics.checkNotNullParameter(onInstall, "onInstall");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Composer composerStartRestartGroup = composer.startRestartGroup(312749651);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(num) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onDownload) ? 2048 : 1024;
        }
        if ((i & CpioConstants.C_ISBLK) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onInstall) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onCancel) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(312749651, i2, -1, "com.wangzan101.mika.about.ui.UpdateDownloadActions (UpdateDownloadControls.kt:124)");
            }
            boolean z2 = state.getPhase() == DownloadPhase.Downloading;
            boolean z3 = z2 || state.getPhase() == DownloadPhase.Paused;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-95283264);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_update_working, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (z2) {
                composerStartRestartGroup.startReplaceGroup(1341257445);
                Integer percent = state.getPercent();
                composerStartRestartGroup.startReplaceGroup(-95280563);
                if (percent == null) {
                    strStringResource = null;
                } else {
                    strStringResource = StringResources_androidKt.stringResource(R.string.about_update_progress, new Object[]{Integer.valueOf(percent.intValue())}, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (strStringResource == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.about_update_downloading, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getPhase() == DownloadPhase.Ready) {
                composerStartRestartGroup.startReplaceGroup(-95275136);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_update_install, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else if (state.getPhase() == DownloadPhase.Paused || state.getPhase() == DownloadPhase.Failed) {
                composerStartRestartGroup.startReplaceGroup(-95270914);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_update_retry, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-95268984);
                strStringResource = StringResources_androidKt.stringResource(R.string.about_update_download_in_app, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            ControlsKt.MikaButton(strStringResource, state.getPhase() == DownloadPhase.Ready ? onInstall : onDownload, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(14), 0.0f, 0.0f, 13, null), null, null, (z || z2) ? false : true, composerStartRestartGroup, 384, 24);
            composerStartRestartGroup.startReplaceGroup(-95261157);
            if (z3 || state.getPhase() == DownloadPhase.Ready) {
                ControlsKt.MikaButton(StringResources_androidKt.stringResource(R.string.about_update_cancel, composerStartRestartGroup, 0), onCancel, PaddingKt.m687paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6302constructorimpl(10), 0.0f, 0.0f, 13, null), ButtonKind.Tonal, null, !z, composerStartRestartGroup, ((i2 >> 12) & 112) | 3456, 16);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = state.getPhase() == DownloadPhase.Failed ? R.string.about_update_error : R.string.about_update_install_hint;
            }
            composer2 = composerStartRestartGroup;
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(iIntValue, composer2, 0), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m6302constructorimpl(8), 0.0f, 0.0f, 13, null), MikaTheme.INSTANCE.getColors(composer2, 6).getInk3(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer2, 48, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.wangzan101.mika.about.ui.UpdateDownloadControlsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UpdateDownloadControlsKt.UpdateDownloadActions$lambda$23(state, z, num, onDownload, onInstall, onCancel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
