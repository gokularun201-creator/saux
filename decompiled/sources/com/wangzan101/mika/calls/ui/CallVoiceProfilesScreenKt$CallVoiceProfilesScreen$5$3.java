package com.wangzan101.mika.calls.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.calls.CallVoiceProfile;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CallVoiceProfilesScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<CallVoiceProfile> $deleting$delegate;

    CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$3(MutableState<CallVoiceProfile> mutableState) {
        this.$deleting$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        mutableState.setValue(null);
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
            ComposerKt.traceEventStart(-1738582007, i, -1, "com.wangzan101.mika.calls.ui.CallVoiceProfilesScreen.<anonymous>.<anonymous> (CallVoiceProfilesScreen.kt:129)");
        }
        composer.startReplaceGroup(5004770);
        final MutableState<CallVoiceProfile> mutableState = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.calls.ui.CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CallVoiceProfilesScreenKt$CallVoiceProfilesScreen$5$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$CallVoiceProfilesScreenKt.INSTANCE.m6997getLambda$1913767098$app_release(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
