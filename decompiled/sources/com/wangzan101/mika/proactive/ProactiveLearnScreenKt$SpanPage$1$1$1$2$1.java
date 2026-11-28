package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$SpanPage$1$1$1$2$1 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ SpanKind $kind;
    final /* synthetic */ DigestLine $line;
    final /* synthetic */ long $start;
    final /* synthetic */ String $sub;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$SpanPage$1$1$1$2$1(DigestLine digestLine, String str, KnowUi knowUi, SpanKind spanKind, long j) {
        this.$line = digestLine;
        this.$sub = str;
        this.$ui = knowUi;
        this.$kind = spanKind;
        this.$start = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi, SpanKind spanKind, long j, DigestLine digestLine) {
        knowUi.getOpen().invoke(new KnowPage.SpanLine(spanKind, j, digestLine));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1020099450, i2, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:607)");
        }
        String text = this.$line.getText();
        String str = this.$sub;
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$kind.ordinal()) | composer.changed(this.$start) | composer.changedInstance(this.$line);
        final KnowUi knowUi = this.$ui;
        final SpanKind spanKind = this.$kind;
        final long j = this.$start;
        final DigestLine digestLine = this.$line;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$SpanPage$1$1$1$2$1.invoke$lambda$1$lambda$0(knowUi, spanKind, j, digestLine);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(null, text, str, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8193getLambda$1536243493$app_release(), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
