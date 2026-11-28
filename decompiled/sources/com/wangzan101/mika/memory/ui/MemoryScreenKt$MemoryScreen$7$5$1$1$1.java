package com.wangzan101.mika.memory.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ButtonKind;
import com.wangzan101.mika.ui.components.ButtonSize;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: MemoryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MemoryScreenKt$MemoryScreen$7$5$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Row $r;
    final /* synthetic */ MemoryViewModel $vm;

    MemoryScreenKt$MemoryScreen$7$5$1$1$1(MemoryViewModel memoryViewModel, Row row) {
        this.$vm = memoryViewModel;
        this.$r = row;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MemoryViewModel memoryViewModel, Row row) {
        memoryViewModel.approve(row.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MemoryViewModel memoryViewModel, Row row) {
        memoryViewModel.reject(row.getId());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1187446745, i, -1, "com.wangzan101.mika.memory.ui.MemoryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MemoryScreen.kt:177)");
        }
        String strStringResource = StringResources_androidKt.stringResource(R.string.ok_yes, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changedInstance(this.$r);
        final MemoryViewModel memoryViewModel = this.$vm;
        final Row row = this.$r;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.memory.ui.MemoryScreenKt$MemoryScreen$7$5$1$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryScreenKt$MemoryScreen$7$5$1$1$1.invoke$lambda$1$lambda$0(memoryViewModel, row);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource, (Function0) objRememberedValue, null, null, ButtonSize.Small, false, composer, CpioConstants.C_ISBLK, 44);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.no_thanks, composer, 0);
        composer.startReplaceGroup(-1633490746);
        boolean zChangedInstance2 = composer.changedInstance(this.$vm) | composer.changedInstance(this.$r);
        final MemoryViewModel memoryViewModel2 = this.$vm;
        final Row row2 = this.$r;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.memory.ui.MemoryScreenKt$MemoryScreen$7$5$1$1$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MemoryScreenKt$MemoryScreen$7$5$1$1$1.invoke$lambda$3$lambda$2(memoryViewModel2, row2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaButton(strStringResource2, (Function0) objRememberedValue2, null, ButtonKind.Tonal, ButtonSize.Small, false, composer, 27648, 36);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
