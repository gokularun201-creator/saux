package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.sandbox.WorkspaceUsage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdvancedSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class AdvancedSectionKt$UsageGroup$2$1$2 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ Function1<WorkspaceUsage, Unit> $onOpenTerminal;
    final /* synthetic */ WorkspaceUsage $w;

    /* JADX WARN: Multi-variable type inference failed */
    AdvancedSectionKt$UsageGroup$2$1$2(WorkspaceUsage workspaceUsage, Function1<? super WorkspaceUsage, Unit> function1, MikaColors mikaColors) {
        this.$w = workspaceUsage;
        this.$onOpenTerminal = function1;
        this.$c = mikaColors;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 function1, WorkspaceUsage workspaceUsage) {
        function1.invoke(workspaceUsage);
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope ListRow, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(230920841, i, -1, "com.wangzan101.mika.settings.ui.UsageGroup.<anonymous>.<anonymous>.<anonymous> (AdvancedSection.kt:251)");
        }
        composer.startReplaceGroup(-1423369964);
        if (this.$w.getConversationId() != null || this.$w.getProjectId() != null) {
            String strTr = UiTextKt.tr(R.string.terminal_open_action, new Object[0]);
            Modifier.Companion companion = Modifier.INSTANCE;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(this.$onOpenTerminal) | composer.changed(this.$w);
            final Function1<WorkspaceUsage, Unit> function1 = this.$onOpenTerminal;
            final WorkspaceUsage workspaceUsage = this.$w;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.settings.ui.AdvancedSectionKt$UsageGroup$2$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdvancedSectionKt$UsageGroup$2$1$2.invoke$lambda$1$lambda$0(function1, workspaceUsage);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            TextKt.m2375Text4IGK_g(strTr, TestTagKt.testTag(PaddingKt.m687paddingqDBjuR0$default(ClickableKt.m271clickableXHw0xAI$default(companion, false, null, null, (Function0) objRememberedValue, 7, null), 0.0f, 0.0f, Dp.m6302constructorimpl(12), 0.0f, 11, null), "sandbox-workspace-terminal"), this.$c.getAccent(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65528);
        }
        composer.endReplaceGroup();
        RowsKt.RowValue(SandboxCopy.INSTANCE.size(this.$w.getBytes()), null, composer, 0, 2);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
