package com.wangzan101.mika.skills.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.memory.ui.SkillRow;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SkillsSectionKt$SkillsSection$2$1$1$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ SkillRow $d;
    final /* synthetic */ MutableState<SkillRow> $editing$delegate;
    final /* synthetic */ MutableState<String> $viewing$delegate;
    final /* synthetic */ MemoryViewModel $vm;

    SkillsSectionKt$SkillsSection$2$1$1$4(MemoryViewModel memoryViewModel, SkillRow skillRow, MutableState<SkillRow> mutableState, MutableState<String> mutableState2) {
        this.$vm = memoryViewModel;
        this.$d = skillRow;
        this.$editing$delegate = mutableState;
        this.$viewing$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, SkillRow skillRow) {
        MemoryViewModel.approveSkill$default(memoryViewModel, skillRow.getId(), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(SkillRow skillRow, MutableState mutableState) {
        mutableState.setValue(skillRow);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(SkillRow skillRow, MutableState mutableState) {
        SkillsSectionKt.SkillsSection$toggle(mutableState, skillRow.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(MemoryViewModel memoryViewModel, SkillRow skillRow) {
        memoryViewModel.rejectSkill(skillRow.getId());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        int i2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1768900188, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:71)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.skills_accept_try, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$d);
        final MemoryViewModel memoryViewModel = this.$vm;
        final SkillRow skillRow = this.$d;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2$1$1$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SkillsSectionKt$SkillsSection$2$1$1$4.invoke$lambda$1$lambda$0(memoryViewModel, skillRow);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, null, ButtonSize.Small, false, composer, CpioConstants.C_ISBLK, 44);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.edit_it, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance2 = composer.changedInstance(this.$d);
        final SkillRow skillRow2 = this.$d;
        final MutableState<SkillRow> mutableState = this.$editing$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2$1$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SkillsSectionKt$SkillsSection$2$1$1$4.invoke$lambda$3$lambda$2(skillRow2, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        if (Intrinsics.areEqual(SkillsSectionKt.SkillsSection$lambda$3(this.$viewing$delegate), this.$d.getId())) {
            composer.startReplaceGroup(893979373);
            i2 = R.string.skills_hide_full;
        } else {
            composer.startReplaceGroup(893980877);
            i2 = R.string.skills_view_full;
        }
        String strStringResource3 = StringResources_androidKt.stringResource(i2, composer, 0);
        composer.endReplaceGroup();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance3 = composer.changedInstance(this.$d);
        final SkillRow skillRow3 = this.$d;
        final MutableState<String> mutableState2 = this.$viewing$delegate;
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2$1$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SkillsSectionKt$SkillsSection$2$1$1$4.invoke$lambda$5$lambda$4(skillRow3, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource3, (Function0) objRememberedValue3, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        String strStringResource4 = StringResources_androidKt.stringResource(R.string.no_thanks, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance4 = composer.changedInstance(this.$vm) | composer.changedInstance(this.$d);
        final MemoryViewModel memoryViewModel2 = this.$vm;
        final SkillRow skillRow4 = this.$d;
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$2$1$1$4$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SkillsSectionKt$SkillsSection$2$1$1$4.invoke$lambda$7$lambda$6(memoryViewModel2, skillRow4);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource4, (Function0) objRememberedValue4, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
