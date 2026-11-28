package com.wangzan101.mika.proactive;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$ProactiveLearnScreen$20$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $confirmClearApp$delegate;
    final /* synthetic */ String $pkg;
    final /* synthetic */ ProactiveRuntime $runtime;

    ProactiveLearnScreenKt$ProactiveLearnScreen$20$4(ProactiveRuntime proactiveRuntime, String str, MutableState<String> mutableState) {
        this.$runtime = proactiveRuntime;
        this.$pkg = str;
        this.$confirmClearApp$delegate = mutableState;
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
            ComposerKt.traceEventStart(-749972132, i, -1, "com.wangzan101.mika.proactive.ProactiveLearnScreen.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:359)");
        }
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$runtime) | composer.changed(this.$pkg);
        final ProactiveRuntime proactiveRuntime = this.$runtime;
        final String str = this.$pkg;
        final MutableState<String> mutableState = this.$confirmClearApp$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$ProactiveLearnScreen$20$4.invoke$lambda$2$lambda$1(proactiveRuntime, str, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$612861465$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(ProactiveRuntime proactiveRuntime, final String str, MutableState mutableState) {
        proactiveRuntime.onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ProactiveLearnScreen$20$4$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$ProactiveLearnScreen$20$4.invoke$lambda$2$lambda$1$lambda$0(str, (LearnRunner) obj);
            }
        });
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(String str, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnTopicOpsKt.clearApp(onLearn, str);
        return Unit.INSTANCE;
    }
}
