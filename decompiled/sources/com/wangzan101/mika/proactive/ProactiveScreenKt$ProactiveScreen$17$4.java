package com.wangzan101.mika.proactive;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveScreenKt$ProactiveScreen$17$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $pickApp$delegate;

    ProactiveScreenKt$ProactiveScreen$17$4(MutableState<String> mutableState) {
        this.$pickApp$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        ProactiveScreenKt.ProactiveScreen$lambda$52(mutableState, null);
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
            ComposerKt.traceEventStart(1170567634, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:387)");
        }
        composer.startReplaceGroup(5004770);
        final MutableState<String> mutableState = this.$pickApp$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$17$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveScreenKt$ProactiveScreen$17$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.getLambda$1107688143$app_release(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
