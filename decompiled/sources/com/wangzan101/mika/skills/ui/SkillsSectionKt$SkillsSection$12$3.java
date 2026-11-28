package com.wangzan101.mika.skills.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.memory.ui.SkillRow;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SkillsSectionKt$SkillsSection$12$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ SkillRow $d;
    final /* synthetic */ MutableState<SkillRow> $editing$delegate;
    final /* synthetic */ MutableState<String> $text$delegate;
    final /* synthetic */ MemoryViewModel $vm;

    SkillsSectionKt$SkillsSection$12$3(MemoryViewModel memoryViewModel, SkillRow skillRow, MutableState<String> mutableState, MutableState<SkillRow> mutableState2) {
        this.$vm = memoryViewModel;
        this.$d = skillRow;
        this.$text$delegate = mutableState;
        this.$editing$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, SkillRow skillRow, MutableState mutableState, MutableState mutableState2) {
        memoryViewModel.approveSkill(skillRow.getId(), SkillsSectionKt.SkillsSection$lambda$40$lambda$36(mutableState));
        mutableState2.setValue(null);
        return Unit.INSTANCE;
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
            ComposerKt.traceEventStart(-1841990186, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous> (SkillsSection.kt:168)");
        }
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$d) | composer.changed(this.$text$delegate);
        final MemoryViewModel memoryViewModel = this.$vm;
        final SkillRow skillRow = this.$d;
        final MutableState<String> mutableState = this.$text$delegate;
        final MutableState<SkillRow> mutableState2 = this.$editing$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$12$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SkillsSectionKt$SkillsSection$12$3.invoke$lambda$1$lambda$0(memoryViewModel, skillRow, mutableState, mutableState2);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$SkillsSectionKt.INSTANCE.getLambda$1200819513$app_release(), composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
