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
import com.wangzan101.mika.core.proactive.DayDigest;
import com.wangzan101.mika.ui.components.RowsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProactiveLearnScreenKt$DayPage$1$1$1$4 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ DayDigest $d;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$DayPage$1$1$1$4(DayDigest dayDigest, KnowUi knowUi) {
        this.$d = dayDigest;
        this.$ui = knowUi;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, Composer composer, int i) {
        int i2;
        String strStringResource;
        Function0 function0;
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
            ComposerKt.traceEventStart(-768914495, i2, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:551)");
        }
        DayDigest dayDigest = this.$d;
        composer.startReplaceGroup(-192453363);
        if (dayDigest == null) {
            strStringResource = null;
        } else {
            strStringResource = StringResources_androidKt.stringResource(R.string.proactive_learn_day_made, new Object[]{this.$ui.getTimeFormat().format(new Date(dayDigest.getMadeAtMs()))}, composer, 0);
        }
        composer.endReplaceGroup();
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.proactive_learn_day_make, composer, 0);
        String blockedNote = this.$ui.getBlockedNote();
        if (blockedNote != null) {
            strStringResource = blockedNote;
        }
        composer.startReplaceGroup(-192442447);
        if (this.$ui.getBlockedNote() != null) {
            function0 = null;
        } else {
            composer.startReplaceGroup(5004770);
            boolean zChangedInstance = composer.changedInstance(this.$ui);
            final KnowUi knowUi = this.$ui;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProactiveLearnScreenKt$DayPage$1$1$1$4.invoke$lambda$3$lambda$2(knowUi);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            function0 = (Function0) objRememberedValue;
        }
        composer.endReplaceGroup();
        RowsKt.m9161ListRowkE2Emc(null, strStringResource2, strStringResource, z, 0L, null, null, null, 0L, function0, null, 0, null, ComposableLambdaKt.rememberComposableLambda(-363397184, true, new AnonymousClass2(this.$ui), composer, 54), composer, ((i2 << 9) & 7168) | 6, 3072, 7664);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$4$2, reason: invalid class name */
    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<RowScope, Composer, Integer, Unit> {
        final /* synthetic */ KnowUi $ui;

        AnonymousClass2(KnowUi knowUi) {
            this.$ui = knowUi;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(KnowUi knowUi) {
            knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$4$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProactiveLearnScreenKt$DayPage$1$1$1$4.AnonymousClass2.invoke$lambda$2$lambda$1$lambda$0((LearnRunner) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(LearnRunner onLearn) {
            Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
            LearnDigestOpsKt.digestToday(onLearn);
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-363397184, i, -1, "com.wangzan101.mika.proactive.DayPage.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:557)");
            }
            if (this.$ui.getBlockedNote() == null) {
                composer.startReplaceGroup(5004770);
                boolean zChangedInstance = composer.changedInstance(this.$ui);
                final KnowUi knowUi = this.$ui;
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$4$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProactiveLearnScreenKt$DayPage$1$1$1$4.AnonymousClass2.invoke$lambda$2$lambda$1(knowUi);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "proactive-learn-day-make"), false, null, null, null, null, null, null, ComposableSingletons$ProactiveLearnScreenKt.INSTANCE.getLambda$1605258088$app_release(), composer, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(KnowUi knowUi) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$DayPage$1$1$1$4$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$DayPage$1$1$1$4.invoke$lambda$3$lambda$2$lambda$1((LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnDigestOpsKt.digestToday(onLearn);
        return Unit.INSTANCE;
    }
}
