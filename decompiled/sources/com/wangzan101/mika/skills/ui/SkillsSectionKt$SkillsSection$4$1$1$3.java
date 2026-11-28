package com.wangzan101.mika.skills.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.wangzan101.mika.memory.ui.MemoryViewModel;
import com.wangzan101.mika.memory.ui.SkillRow;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SkillsSectionKt$SkillsSection$4$1$1$3 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ SkillRow $s;
    final /* synthetic */ MemoryViewModel $vm;

    SkillsSectionKt$SkillsSection$4$1$1$3(SkillRow skillRow, MemoryViewModel memoryViewModel) {
        this.$s = skillRow;
        this.$vm = memoryViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, SkillRow skillRow, boolean z) {
        String name = skillRow.getName();
        if (z) {
            memoryViewModel.restoreSkill(name);
        } else {
            memoryViewModel.suspendSkill(name);
        }
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1787370332, i, -1, "com.wangzan101.mika.skills.ui.SkillsSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SkillsSection.kt:97)");
        }
        boolean z = !this.$s.getSuspended();
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$s);
        final MemoryViewModel memoryViewModel = this.$vm;
        final SkillRow skillRow = this.$s;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.skills.ui.SkillsSectionKt$SkillsSection$4$1$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkillsSectionKt$SkillsSection$4$1$1$3.invoke$lambda$1$lambda$0(memoryViewModel, skillRow, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(z, (Function1) objRememberedValue, null, false, composer, 0, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
