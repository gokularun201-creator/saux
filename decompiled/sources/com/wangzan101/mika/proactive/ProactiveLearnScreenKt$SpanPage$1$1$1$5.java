package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$SpanPage$1$1$1$5 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ SpanKind $kind;
    final /* synthetic */ long $start;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$SpanPage$1$1$1$5(KnowUi knowUi, SpanKind spanKind, long j) {
        this.$ui = knowUi;
        this.$kind = spanKind;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(KnowUi knowUi, final SpanKind spanKind, final long j) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$5$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$SpanPage$1$1$1$5.invoke$lambda$2$lambda$1$lambda$0(spanKind, j, (LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(SpanKind spanKind, long j, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnDigestOpsKt.deleteSpan(onLearn, spanKind, j);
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
            ComposerKt.traceEventStart(-1741651714, i2, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:626)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_delete, composer, 0);
        composer.startReplaceGroup(-1746271574);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$kind.ordinal()) | composer.changed(this.$start);
        final KnowUi knowUi = this.$ui;
        final SpanKind spanKind = this.$kind;
        final long j = this.$start;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$5$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$SpanPage$1$1$1$5.invoke$lambda$2$lambda$1(knowUi, spanKind, j);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(null, strStringResource, null, z, 0L, null, null, null, 0L, (Function0) objRememberedValue, null, 0, null, null, composer, ((i2 << 9) & 7168) | 6, 0, 15860);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
