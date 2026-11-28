package com.wangzan101.mika.proactive;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.SpanDigest;
import com.wangzan101.mika.core.proactive.SpanKind;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$SpanPage$1$1$1$4 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ SpanDigest $d;
    final /* synthetic */ boolean $isWeek;
    final /* synthetic */ SpanKind $kind;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$SpanPage$1$1$1$4(SpanDigest spanDigest, KnowUi knowUi, boolean z, SpanKind spanKind) {
        this.$d = spanDigest;
        this.$ui = knowUi;
        this.$isWeek = z;
        this.$kind = spanKind;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(KnowUi knowUi, final boolean z) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$SpanPage$1$1$1$4.invoke$lambda$3$lambda$2$lambda$1(z, (LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(boolean z, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        if (z) {
            LearnDigestOpsKt.digestWeek(onLearn);
        } else {
            LearnDigestOpsKt.digestMonth(onLearn);
        }
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        int i2;
        String strStringResource;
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
            ComposerKt.traceEventStart(1268253053, i2, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:611)");
        }
        SpanDigest spanDigest = this.$d;
        composer.startReplaceGroup(-979526610);
        if (spanDigest == null) {
            strStringResource = null;
        } else {
            KnowUi knowUi = this.$ui;
            Date date = new Date(spanDigest.getMadeAtMs());
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_day_made, new Object[]{knowUi.getDateFormat().format(date) + StringUtils.SPACE + knowUi.getTimeFormat().format(date)}, composer, 0);
        }
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changed(this.$isWeek);
        final KnowUi knowUi2 = this.$ui;
        final boolean z2 = this.$isWeek;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$SpanPage$1$1$1$4.invoke$lambda$3$lambda$2(knowUi2, z2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        final Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        String strStringResource2 = StringResources_androidKt.stringResource(this.$isWeek ? R.string.proactive_learn_week_make : R.string.proactive_learn_month_make, composer, 0);
        String blockedNote = this.$ui.getBlockedNote();
        if (blockedNote != null) {
            strStringResource = blockedNote;
        }
        Function0 function1 = this.$ui.getBlockedNote() != null ? null : function0;
        final KnowUi knowUi3 = this.$ui;
        final SpanKind spanKind = this.$kind;
        RowsKt.m9161ListRowkE2Emc(null, strStringResource2, strStringResource, z, 0L, null, null, null, 0L, function1, null, 0, null, ComposableLambdaKt.rememberComposableLambda(128364988, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$SpanPage$1$1$1$4.1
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
                    ComposerKt.traceEventStart(128364988, i3, -1, "com.wangzan101.mika.proactive.SpanPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:620)");
                }
                if (knowUi3.getBlockedNote() == null) {
                    Function0<Unit> function2 = function0;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    String lowerCase = spanKind.name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    ButtonKt.TextButton(function2, TestTagKt.testTag(companion, "proactive-learn-" + lowerCase + "-make"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.m8200getLambda$2074496156$app_release(), composer2, LZMA2Options.DICT_SIZE_MAX, TarConstants.XSTAR_MAGIC_OFFSET);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, composer, 54), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
