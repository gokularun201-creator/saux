package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.core.proactive.ObservedContact;
import java.text.DateFormat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ ObservedContact $c;
    final /* synthetic */ Function1<ObservedContact, Unit> $onRelation;
    final /* synthetic */ Map<String, String> $topicLabels;
    final /* synthetic */ KnowUi $ui;

    /* JADX WARN: Multi-variable type inference failed */
    ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1(ObservedContact observedContact, KnowUi knowUi, Map<String, String> map, Function1<? super ObservedContact, Unit> function1) {
        this.$c = observedContact;
        this.$ui = knowUi;
        this.$topicLabels = map;
        this.$onRelation = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, ObservedContact observedContact) {
        function1.invoke(observedContact);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(KnowUi knowUi, final ObservedContact observedContact) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1.invoke$lambda$4$lambda$3$lambda$2(observedContact, (LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(ObservedContact observedContact, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnTopicOpsKt.deleteContact(onLearn, observedContact.getId());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        if ((i & 6) == 0) {
            i |= composer.changed(z) ? 4 : 2;
        }
        if ((i & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-954932240, i, -1, "com.wangzan101.mika.proactive.ContactsPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:793)");
        }
        ObservedContact observedContact = this.$c;
        Function1<String, String> label = this.$ui.getLabel();
        Map<String, String> map = this.$topicLabels;
        DateFormat dateFormat = this.$ui.getDateFormat();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onRelation) | composer.changedInstance(this.$c);
        final Function1<ObservedContact, Unit> function1 = this.$onRelation;
        final ObservedContact observedContact2 = this.$c;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1.invoke$lambda$1$lambda$0(function1, observedContact2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changedInstance(this.$c);
        final KnowUi knowUi = this.$ui;
        final ObservedContact observedContact3 = this.$c;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$ContactsPage$2$1$1$1$1.invoke$lambda$4$lambda$3(knowUi, observedContact3);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ProactiveLearnScreenKt.ContactRow(observedContact, z, label, map, dateFormat, function0, (Function0) objRememberedValue2, composer, (i << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
