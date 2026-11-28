package com.wangzan101.mika.ui.terminal;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import com.wangzan101.mika.ui.theme.MikaIcons;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TerminalScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class TerminalScreenKt$TerminalScreen$3$1$2 implements Function3<RowScope, Composer, Integer, Unit> {
    final /* synthetic */ MikaColors $c;
    final /* synthetic */ MutableState<Boolean> $confirmClose$delegate;
    final /* synthetic */ boolean $finished;
    final /* synthetic */ TerminalWebViewHandle $handle;
    final /* synthetic */ boolean $network;
    final /* synthetic */ Function0<Unit> $onBack;

    TerminalScreenKt$TerminalScreen$3$1$2(boolean z, MikaColors mikaColors, TerminalWebViewHandle terminalWebViewHandle, boolean z2, Function0<Unit> function0, MutableState<Boolean> mutableState) {
        this.$network = z;
        this.$c = mikaColors;
        this.$handle = terminalWebViewHandle;
        this.$finished = z2;
        this.$onBack = function0;
        this.$confirmClose$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
        invoke(rowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(TerminalWebViewHandle terminalWebViewHandle) {
        if (terminalWebViewHandle != null) {
            terminalWebViewHandle.copyAll();
        }
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope TopBar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TopBar, "$this$TopBar");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1252830633, i, -1, "com.wangzan101.mika.ui.terminal.TerminalScreen.<anonymous>.<anonymous>.<anonymous> (TerminalScreen.kt:170)");
        }
        TextKt.m2375Text4IGK_g(this.$network ? UiTextKt.tr(R.string.terminal_network_on, new Object[0]) : UiTextKt.tr(R.string.terminal_network_off, new Object[0]), PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m6302constructorimpl(2), 0.0f, 11, null), this.$network ? this.$c.getOk() : this.$c.getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 48, 1572864, 65528);
        ImageVector copy = MikaIcons.INSTANCE.getCopy();
        String strTr = UiTextKt.tr(R.string.terminal_copy_all, new Object[0]);
        composer.startReplaceGroup(5004770);
        boolean zChangedInstance = composer.changedInstance(this.$handle);
        final TerminalWebViewHandle terminalWebViewHandle = this.$handle;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt$TerminalScreen$3$1$2.invoke$lambda$1$lambda$0(terminalWebViewHandle);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        composer.endReplaceGroup();
        ControlsKt.BarIconButton(copy, strTr, function0, false, this.$handle != null, false, composer, 6, 40);
        ImageVector close = MikaIcons.INSTANCE.getClose();
        String strTr2 = UiTextKt.tr(R.string.terminal_close, new Object[0]);
        composer.startReplaceGroup(-1746271574);
        boolean zChanged = composer.changed(this.$finished) | composer.changed(this.$onBack);
        final boolean z = this.$finished;
        final Function0<Unit> function1 = this.$onBack;
        final MutableState<Boolean> mutableState = this.$confirmClose$delegate;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.ui.terminal.TerminalScreenKt$TerminalScreen$3$1$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TerminalScreenKt$TerminalScreen$3$1$2.invoke$lambda$3$lambda$2(z, function1, mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceGroup();
        ControlsKt.BarIconButton(close, strTr2, (Function0) objRememberedValue2, false, false, false, composer, 6, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(boolean z, Function0 function0, MutableState mutableState) {
        if (!z) {
            TerminalScreenKt.TerminalScreen$lambda$27(mutableState, true);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
