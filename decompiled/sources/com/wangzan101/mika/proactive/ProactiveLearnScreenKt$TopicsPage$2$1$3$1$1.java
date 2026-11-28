package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.core.proactive.ObservedTopic;
import java.text.DateFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ Function1<ObservedTopic, Unit> $merge;
    final /* synthetic */ ObservedTopic $t;
    final /* synthetic */ KnowUi $ui;

    /* JADX WARN: Multi-variable type inference failed */
    ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1(ObservedTopic observedTopic, KnowUi knowUi, Function1<? super ObservedTopic, Unit> function1) {
        this.$t = observedTopic;
        this.$ui = knowUi;
        this.$merge = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, ObservedTopic observedTopic) {
        function1.invoke(observedTopic);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(KnowUi knowUi, final ObservedTopic observedTopic) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1.invoke$lambda$5$lambda$4$lambda$3(observedTopic, (LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(ObservedTopic observedTopic, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnTopicOpsKt.deleteTopic(onLearn, observedTopic.getId());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        Function0 function0;
        if ((i & 6) == 0) {
            i |= composer.changed(z) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(959691657, i, -1, "com.wangzan101.mika.proactive.TopicsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:776)");
        }
        ObservedTopic observedTopic = this.$t;
        Function1<String, String> label = this.$ui.getLabel();
        DateFormat dateFormat = this.$ui.getDateFormat();
        final Function1<ObservedTopic, Unit> function1 = this.$merge;
        composer.startReplaceGroup(-1154284262);
        if (function1 == null) {
            function0 = null;
        } else {
            final ObservedTopic observedTopic2 = this.$t;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(function1) | composer.changedInstance(observedTopic2);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, observedTopic2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changedInstance(this.$t);
        final KnowUi knowUi = this.$ui;
        final ObservedTopic observedTopic3 = this.$t;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$TopicsPage$2$1$3$1$1.invoke$lambda$5$lambda$4(knowUi, observedTopic3);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ProactiveLearnScreenKt.TopicRow(observedTopic, z, label, dateFormat, function0, (Function0) objRememberedValue2, composer, (i << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
