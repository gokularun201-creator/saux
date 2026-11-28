package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.trigger.PlanDraft;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PlanEditorDialogKt$PlanEditorDialog$5$1$1$12 implements Function3<FlowRowScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<PlanDraft> $draft$delegate;

    PlanEditorDialogKt$PlanEditorDialog$5$1$1$12(MutableState<PlanDraft> mutableState) {
        this.$draft$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(FlowRowScope flowRowScope, Composer composer, Integer num) {
        invoke(flowRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState mutableState, int i) {
        PlanDraft planDraftPlanEditorDialog$lambda$2 = PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState);
        Set mutableSet = CollectionsKt.toMutableSet(PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays());
        if (!mutableSet.add(Integer.valueOf(i))) {
            mutableSet.remove(Integer.valueOf(i));
        }
        Unit unit = Unit.INSTANCE;
        PlanEditorDialogKt.PlanEditorDialog$lambda$3(mutableState, planDraftPlanEditorDialog$lambda$2.copy((7151 & 1) != 0 ? planDraftPlanEditorDialog$lambda$2.content : null, (7151 & 2) != 0 ? planDraftPlanEditorDialog$lambda$2.reminder : false, (7151 & 4) != 0 ? planDraftPlanEditorDialog$lambda$2.condition : null, (7151 & 8) != 0 ? planDraftPlanEditorDialog$lambda$2.repeat : null, (7151 & 16) != 0 ? planDraftPlanEditorDialog$lambda$2.firstAt : null, (7151 & 32) != 0 ? planDraftPlanEditorDialog$lambda$2.intervalMinutes : null, (7151 & 64) != 0 ? planDraftPlanEditorDialog$lambda$2.clock : null, (7151 & 128) != 0 ? planDraftPlanEditorDialog$lambda$2.zone : null, (7151 & 256) != 0 ? planDraftPlanEditorDialog$lambda$2.weekdays : mutableSet, (7151 & 512) != 0 ? planDraftPlanEditorDialog$lambda$2.whenIdle : false, (7151 & 1024) != 0 ? planDraftPlanEditorDialog$lambda$2.enabled : false, (7151 & 2048) != 0 ? planDraftPlanEditorDialog$lambda$2.notifyWhen : null, (7151 & 4096) != 0 ? planDraftPlanEditorDialog$lambda$2.cooldownMinutes : null));
        return Unit.INSTANCE;
    }

    public final void invoke(FlowRowScope FlowRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(213992280, i, -1, "com.wangzan101.mika.task.ui.PlanEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlanEditorDialog.kt:267)");
        }
        IntRange intRange = new IntRange(1, 7);
        final MutableState<PlanDraft> mutableState = this.$draft$delegate;
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            final int iNextInt = ((IntIterator) it).nextInt();
            String displayName = DayOfWeek.of(iNextInt).getDisplayName(TextStyle.SHORT, UiTextKt.uiLocale());
            Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(mutableState) | composer.changed(iNextInt);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.PlanEditorDialogKt$PlanEditorDialog$5$1$1$12$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlanEditorDialogKt$PlanEditorDialog$5$1$1$12.invoke$lambda$3$lambda$2$lambda$1(mutableState, iNextInt);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            composer.endReplaceGroup();
            ControlsKt.MikaButton(displayName, function0, TestTagKt.testTag(Modifier.INSTANCE, "plan-editor-weekday-" + iNextInt), PlanEditorDialogKt.PlanEditorDialog$lambda$2(mutableState).getWeekdays().contains(Integer.valueOf(iNextInt)) ? ButtonKind.Primary : ButtonKind.Tonal, ButtonSize.Small, false, composer, CpioConstants.C_ISBLK, 32);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
