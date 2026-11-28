package com.wangzan101.mika.personal.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.personal.PersonalRuntime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PersonalAgentScreenKt$PersonalAgentScreen$10$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ PersonalRuntime $runtime;
    final /* synthetic */ MutableState<String> $sendError$delegate;

    PersonalAgentScreenKt$PersonalAgentScreen$10$2(PersonalRuntime personalRuntime, MutableState<String> mutableState) {
        this.$runtime = personalRuntime;
        this.$sendError$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(PersonalRuntime personalRuntime, MutableState mutableState) {
        mutableState.setValue(null);
        personalRuntime.clearError();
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
            ComposerKt.traceEventStart(510006540, i, -1, "com.wangzan101.mika.personal.ui.PersonalAgentScreen.<anonymous>.<anonymous> (PersonalAgentScreen.kt:294)");
        }
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$runtime);
        final PersonalRuntime personalRuntime = this.$runtime;
        final MutableState<String> mutableState = this.$sendError$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$10$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PersonalAgentScreenKt$PersonalAgentScreen$10$2.invoke$lambda$1$lambda$0(personalRuntime, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PersonalAgentScreenKt.INSTANCE.getLambda$195612911$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
