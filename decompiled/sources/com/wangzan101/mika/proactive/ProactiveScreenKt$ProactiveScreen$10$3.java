package com.wangzan101.mika.proactive;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.proactive.TriageTarget;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveScreenKt$ProactiveScreen$10$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $confirmEnables$delegate;
    final /* synthetic */ MutableState<TriageTarget> $confirmModel$delegate;
    final /* synthetic */ ProactiveRuntime $runtime;
    final /* synthetic */ TriageTarget $t;

    ProactiveScreenKt$ProactiveScreen$10$3(ProactiveRuntime proactiveRuntime, TriageTarget triageTarget, MutableState<Boolean> mutableState, MutableState<TriageTarget> mutableState2) {
        this.$runtime = proactiveRuntime;
        this.$t = triageTarget;
        this.$confirmEnables$delegate = mutableState;
        this.$confirmModel$delegate = mutableState2;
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
            ComposerKt.traceEventStart(874407317, i, -1, "com.wangzan101.mika.proactive.ProactiveScreen.<anonymous>.<anonymous> (ProactiveScreen.kt:314)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$runtime) | composer.changedInstance(this.$t);
        final ProactiveRuntime proactiveRuntime = this.$runtime;
        final TriageTarget triageTarget = this.$t;
        final MutableState<Boolean> mutableState = this.$confirmEnables$delegate;
        final MutableState<TriageTarget> mutableState2 = this.$confirmModel$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveScreenKt$ProactiveScreen$10$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveScreenKt$ProactiveScreen$10$3.invoke$lambda$1$lambda$0(proactiveRuntime, triageTarget, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-consent"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveScreenKt.INSTANCE.m8208getLambda$1698158574$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ProactiveRuntime proactiveRuntime, TriageTarget triageTarget, MutableState mutableState, MutableState mutableState2) {
        if (ProactiveScreenKt.ProactiveScreen$lambda$27(mutableState)) {
            proactiveRuntime.setEnabled(true, triageTarget);
        } else {
            proactiveRuntime.confirmModel(triageTarget);
        }
        ProactiveScreenKt.ProactiveScreen$lambda$25(mutableState2, null);
        return Unit.INSTANCE;
    }
}
