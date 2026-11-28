package com.wangzan101.mika.calls.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallTaskBrief;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: CallSettingsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallSettingsScreenKt$CallSettingsWorkspace$17$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ CallTaskBrief $brief;
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<Boolean> $controlBusy$delegate;
    final /* synthetic */ String $number;
    final /* synthetic */ MutableState<Pair<String, CallTaskBrief>> $pendingReuse$delegate;
    final /* synthetic */ MutableState<CallWorkspaceTab> $tab$delegate;
    final /* synthetic */ CallTaskDraft $taskDraft;
    final /* synthetic */ MutableIntState $taskNavigation$delegate;

    CallSettingsScreenKt$CallSettingsWorkspace$17$2(CallTaskDraft callTaskDraft, MutableState<CallWorkspaceTab> mutableState, MutableIntState mutableIntState, String str, CallTaskBrief callTaskBrief, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3, MutableState<Pair<String, CallTaskBrief>> mutableState4) {
        this.$taskDraft = callTaskDraft;
        this.$tab$delegate = mutableState;
        this.$taskNavigation$delegate = mutableIntState;
        this.$number = str;
        this.$brief = callTaskBrief;
        this.$busy$delegate = mutableState2;
        this.$controlBusy$delegate = mutableState3;
        this.$pendingReuse$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String str, CallTaskBrief callTaskBrief, MutableState mutableState, CallTaskDraft callTaskDraft, MutableState mutableState2, MutableIntState mutableIntState) {
        mutableState.setValue(null);
        CallSettingsScreenKt.CallSettingsWorkspace$reuse(callTaskDraft, mutableState2, mutableIntState, str, callTaskBrief);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1520636934, i, -1, "com.wangzan101.mika.calls.ui.CallSettingsWorkspace.<anonymous>.<anonymous> (CallSettingsScreen.kt:373)");
        }
        boolean z = (CallSettingsScreenKt.CallSettingsWorkspace$lambda$28(this.$busy$delegate) || CallSettingsScreenKt.CallSettingsWorkspace$lambda$31(this.$controlBusy$delegate)) ? false : true;
        composer.startReplaceGroup(-1224400529);
        boolean zChanged = composer.changed(this.$taskDraft) | composer.changed(this.$tab$delegate) | composer.changed(this.$taskNavigation$delegate) | composer.changed(this.$number) | composer.changedInstance(this.$brief);
        final String str = this.$number;
        final CallTaskBrief callTaskBrief = this.$brief;
        final MutableState<Pair<String, CallTaskBrief>> mutableState = this.$pendingReuse$delegate;
        final CallTaskDraft callTaskDraft = this.$taskDraft;
        final MutableState<CallWorkspaceTab> mutableState2 = this.$tab$delegate;
        final MutableIntState mutableIntState = this.$taskNavigation$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallSettingsScreenKt$CallSettingsWorkspace$17$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallSettingsScreenKt$CallSettingsWorkspace$17$2.invoke$lambda$1$lambda$0(str, callTaskBrief, mutableState, callTaskDraft, mutableState2, mutableIntState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, z, null, null, null, null, null, null, ComposableSingletons$CallSettingsScreenKt.INSTANCE.m6987getLambda$1836403261$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
