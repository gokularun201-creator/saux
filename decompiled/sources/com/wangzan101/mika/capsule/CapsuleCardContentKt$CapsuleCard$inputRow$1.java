package com.wangzan101.mika.capsule;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CapsuleCardContent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class CapsuleCardContentKt$CapsuleCard$inputRow$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ CardActions $actions;
    final /* synthetic */ CardInput $field;
    final /* synthetic */ CardInputUi $input;
    final /* synthetic */ String $stopKey;

    CapsuleCardContentKt$CapsuleCard$inputRow$1(CardInput cardInput, CardInputUi cardInputUi, CardActions cardActions, String str) {
        this.$field = cardInput;
        this.$input = cardInputUi;
        this.$actions = cardActions;
        this.$stopKey = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0(CardActions cardActions, String str) {
        cardActions.stop(str);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        Function0 function0;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1319568177, i, -1, "com.wangzan101.mika.capsule.CapsuleCard.<anonymous> (CapsuleCardContent.kt:186)");
        }
        CardInput cardInput = this.$field;
        if (cardInput != null) {
            CardInputUi cardInputUi = this.$input;
            final CardActions cardActions = this.$actions;
            final String str = this.$stopKey;
            composer.startReplaceGroup(-1089663569);
            if (str == null) {
                function0 = null;
            } else {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(cardActions) | composer.changed(str);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleCardContentKt$CapsuleCard$inputRow$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CapsuleCardContentKt$CapsuleCard$inputRow$1.invoke$lambda$3$lambda$2$lambda$1$lambda$0(cardActions, str);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue;
            }
            composer.endReplaceGroup();
            CapsuleInputRowKt.InputRow(cardInput, cardInputUi, cardActions, function0, composer, 0, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
