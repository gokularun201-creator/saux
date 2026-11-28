package com.wangzan101.mika.skills.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeStage;
import com.wangzan101.mika.memory.ui.AppKnowledgeRow;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SkillsSectionKt$AppKnowledgeItem$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ Function0<Unit> $onToggle;
    final /* synthetic */ AppKnowledgeRow $row;
    final /* synthetic */ MemoryViewModel $vm;

    SkillsSectionKt$AppKnowledgeItem$1$2(boolean z, Function0<Unit> function0, AppKnowledgeRow appKnowledgeRow, MemoryViewModel memoryViewModel) {
        this.$expanded = z;
        this.$onToggle = function0;
        this.$row = appKnowledgeRow;
        this.$vm = memoryViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, AppKnowledgeRow appKnowledgeRow) {
        memoryViewModel.approveAppDraft(appKnowledgeRow.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MemoryViewModel memoryViewModel, AppKnowledgeRow appKnowledgeRow) {
        memoryViewModel.rejectAppDraft(appKnowledgeRow.getId());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        int i2;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(526768931, i, -1, "com.wangzan101.mika.skills.ui.AppKnowledgeItem.<anonymous>.<anonymous> (SkillsSection.kt:189)");
        }
        if (this.$expanded) {
            composer.startReplaceGroup(-581196948);
            i2 = R.string.skills_hide_full;
        } else {
            composer.startReplaceGroup(-581195444);
            i2 = R.string.skills_view_full;
        }
        String strStringResource = StringResources_androidKt.stringResource(i2, composer, 0);
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource, this.$onToggle, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        composer.startReplaceGroup(-581191652);
        if (this.$row.getStage() == AppKnowledgeStage.Draft) {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.skills_accept_try, composer, 0);
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$row);
            final MemoryViewModel memoryViewModel = this.$vm;
            final AppKnowledgeRow appKnowledgeRow = this.$row;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$AppKnowledgeItem$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsSectionKt$AppKnowledgeItem$1$2.invoke$lambda$1$lambda$0(memoryViewModel, appKnowledgeRow);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue, null, null, ButtonSize.Small, false, composer, CpioConstants.C_ISBLK, 44);
        }
        composer.endReplaceGroup();
        if (this.$row.getStage() != AppKnowledgeStage.Verified && !this.$row.getReplaced()) {
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.skills_archive, composer, 0);
            composer.startReplaceGroup(-1633490746);
            boolean zChangedInstance2 = composer.changedInstance(this.$vm) | composer.changedInstance(this.$row);
            final MemoryViewModel memoryViewModel2 = this.$vm;
            final AppKnowledgeRow appKnowledgeRow2 = this.$row;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$AppKnowledgeItem$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SkillsSectionKt$AppKnowledgeItem$1$2.invoke$lambda$3$lambda$2(memoryViewModel2, appKnowledgeRow2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            ControlsKt.MikaButton(strStringResource3, (Function0) objRememberedValue2, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
