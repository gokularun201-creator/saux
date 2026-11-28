package com.wangzan101.mika.proactive;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ boolean $isWeek;
    final /* synthetic */ long $key;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1(boolean z, KnowUi knowUi, long j) {
        this.$isWeek = z;
        this.$ui = knowUi;
        this.$key = j;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(KnowUi knowUi, long j) {
        knowUi.getOpen().invoke(new KnowPage.Day(j));
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        int i2;
        String strStringResource;
        Function0 function0;
        String strStringResource2;
        Function0 function1;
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
            ComposerKt.traceEventStart(-185961993, i2, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:695)");
        }
        if (this.$isWeek) {
            composer.startReplaceGroup(514133683);
            final boolean zContains = this.$ui.getData().dayKeys().contains(Long.valueOf(this.$key));
            String strInvoke = this.$ui.getDayText().invoke(Long.valueOf(this.$key));
            if (zContains) {
                composer.startReplaceGroup(1679157606);
                strStringResource2 = ProactiveLearnScreenKt.daySub(this.$ui, this.$key, composer, 0);
            } else {
                composer.startReplaceGroup(1679158307);
                strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_know_gone, composer, 0);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1679161484);
            if (zContains) {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$key);
                final KnowUi knowUi = this.$ui;
                final long j = this.$key;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1.invoke$lambda$1$lambda$0(knowUi, j);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                function1 = (Function0) objRememberedValue;
            } else {
                function1 = null;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strInvoke, strStringResource2, z, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-2080503779, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2080503779, i3, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:700)");
                    }
                    if (zContains) {
                        RowsKt.RowChevron(composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(514547223);
            final boolean z2 = this.$ui.getData().span(SpanKind.Week, this.$key) != null;
            String strSpanName = this.$ui.spanName(SpanKind.Week, this.$key);
            if (z2) {
                composer.startReplaceGroup(1679172790);
                strStringResource = ProactiveLearnScreenKt.spanSub(this.$ui, SpanKind.Week, this.$key, composer, 48);
            } else {
                composer.startReplaceGroup(1679173987);
                strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_gone, composer, 0);
            }
            composer.endReplaceGroup();
            String str = strStringResource;
            composer.startReplaceGroup(1679177180);
            if (z2) {
                composer.startReplaceGroup(-1633490746);
                boolean zChangedInstance2 = composer.changedInstance(this.$ui) | composer.changed(this.$key);
                final KnowUi knowUi2 = this.$ui;
                final long j2 = this.$key;
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1.invoke$lambda$3$lambda$2(knowUi2, j2);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                composer.endReplaceGroup();
                function0 = (Function0) objRememberedValue2;
            } else {
                function0 = null;
            }
            composer.endReplaceGroup();
            RowsKt.m9161ListRowkE2Emc(null, strSpanName, str, z, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-180685004, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanLinePage$1$1$4$1$1.4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer2, Integer num) {
                    invoke(rowScope, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ListRow, Composer composer2, int i3) {
                    Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
                    if ((i3 & 17) == 16 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-180685004, i3, -1, "com.wangzan101.mika.proactive.SpanLinePage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:707)");
                    }
                    if (z2) {
                        RowsKt.RowChevron(composer2, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(KnowUi knowUi, long j) {
        knowUi.getOpen().invoke(new KnowPage.Span(SpanKind.Week, j));
        return Unit.INSTANCE;
    }
}
