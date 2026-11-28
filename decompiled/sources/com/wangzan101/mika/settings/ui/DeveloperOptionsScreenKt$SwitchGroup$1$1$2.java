package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperOptionsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class DeveloperOptionsScreenKt$SwitchGroup$1$1$2 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<SpeedFlags, Unit> $onSpeed;
    final /* synthetic */ DevSwitch $s;

    /* JADX WARN: Multi-variable type inference failed */
    DeveloperOptionsScreenKt$SwitchGroup$1$1$2(DevSwitch devSwitch, Function1<? super SpeedFlags, Unit> function1) {
        this.$s = devSwitch;
        this.$onSpeed = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DevSwitch devSwitch, boolean z) {
        function1.invoke(devSwitch.getChange().invoke(Boolean.valueOf(z)));
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(972032803, i, -1, "com.wangzan101.mika.settings.ui.SwitchGroup.<anonymous>.<anonymous>.<anonymous> (DeveloperOptionsScreen.kt:113)");
        }
        boolean checked = this.$s.getChecked();
        composer.startReplaceGroup(-1633490746);
        boolean zChanged = composer.changed(this.$onSpeed) | composer.changed(this.$s);
        final Function1<SpeedFlags, Unit> function1 = this.$onSpeed;
        final DevSwitch devSwitch = this.$s;
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.wangzan101.mika.settings.ui.DeveloperOptionsScreenKt$SwitchGroup$1$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeveloperOptionsScreenKt$SwitchGroup$1$1$2.invoke$lambda$1$lambda$0(function1, devSwitch, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ControlsKt.MikaSwitch(checked, (Function1) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "dev-" + this.$s.getId()), false, composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
