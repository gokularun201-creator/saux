package com.wangzan101.mika.task.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.theme.MikaIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PlanEditorDialogKt$PlanEditorDialog$5$1$1$5 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $pickingDate$delegate;

    PlanEditorDialogKt$PlanEditorDialog$5$1$1$5(MutableState<Boolean> mutableState) {
        this.$pickingDate$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1969772823, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlanEditorDialog.kt:228)");
        }
        ImageVector calendar = MikaIcons.INSTANCE.getCalendar();
        String strTr = UiTextKt.tr(R.string.plans_pick_time, new Object[0]);
        composer.startReplaceGroup(5004770);
        boolean zChanged = composer.changed(this.$pickingDate$delegate);
        final MutableState<Boolean> mutableState = this.$pickingDate$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlanEditorDialogKt$PlanEditorDialog$5$1$1$5.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        PlanEditorDialogKt.FieldIconButton(calendar, strTr, "plan-editor-first-at-pick", (Function0) objRememberedValue, composer, 390);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        PlanEditorDialogKt.PlanEditorDialog$lambda$9(mutableState, true);
        return Unit.INSTANCE;
    }
}
