package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DeskNeedCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class DeskNeedCardKt$DeskNeedCard$3$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onAnswer;
    final /* synthetic */ List<String> $options;

    /* JADX WARN: Multi-variable type inference failed */
    DeskNeedCardKt$DeskNeedCard$3$2(List<String> list, Function1<? super String, Unit> function1) {
        this.$options = list;
        this.$onAnswer = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2006302119, i, -1, "com.wangzan101.mika.chat.ui.DeskNeedCard.<anonymous>.<anonymous> (DeskNeedCard.kt:92)");
        }
        List<String> list = this.$options;
        final Function1<String, Unit> function1 = this.$onAnswer;
        for (final String str : list) {
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(function1) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.DeskNeedCardKt$DeskNeedCard$3$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DeskNeedCardKt$DeskNeedCard$3$2.invoke$lambda$2$lambda$1$lambda$0(function1, str);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(str, (Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ButtonKind.Tonal, ButtonSize.Medium, false, composer, 28032, 32);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
