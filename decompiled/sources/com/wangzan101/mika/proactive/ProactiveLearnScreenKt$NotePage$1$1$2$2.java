package com.wangzan101.mika.proactive;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.proactive.DigestNote;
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
final class ProactiveLearnScreenKt$NotePage$1$1$2$2 implements Function3<Boolean, Composer, Integer, Unit> {
    final /* synthetic */ DigestNote $n;
    final /* synthetic */ KnowUi $ui;

    ProactiveLearnScreenKt$NotePage$1$1$2$2(KnowUi knowUi, DigestNote digestNote) {
        this.$ui = knowUi;
        this.$n = digestNote;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
        invoke(bool.booleanValue(), composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(KnowUi knowUi, final DigestNote digestNote) {
        knowUi.getRuntime().onLearn$app_release(new Function1() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$2$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProactiveLearnScreenKt$NotePage$1$1$2$2.invoke$lambda$2$lambda$1$lambda$0(digestNote, (LearnRunner) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(DigestNote digestNote, LearnRunner onLearn) {
        Intrinsics.checkNotNullParameter(onLearn, "$this$onLearn");
        LearnDigestOpsKt.deleteNote(onLearn, digestNote.getId());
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
            ComposerKt.traceEventStart(-1853751182, i2, -1, "com.wangzan101.mika.proactive.NotePage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProactiveLearnScreen.kt:728)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.proactive_know_delete_note, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$ui) | composer.changedInstance(this.$n);
        final KnowUi knowUi = this.$ui;
        final DigestNote digestNote = this.$n;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.proactive.ProactiveLearnScreenKt$NotePage$1$1$2$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProactiveLearnScreenKt$NotePage$1$1$2$2.invoke$lambda$2$lambda$1(knowUi, digestNote);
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
