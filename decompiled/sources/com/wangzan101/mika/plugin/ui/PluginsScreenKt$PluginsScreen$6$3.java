package com.wangzan101.mika.plugin.ui;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.plugin.PluginDisclosure;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PluginsScreenKt$PluginsScreen$6$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ PluginDisclosure $d;
    final /* synthetic */ String $promptLine;
    final /* synthetic */ String $readsLine;

    PluginsScreenKt$PluginsScreen$6$3(PluginDisclosure pluginDisclosure, String str, String str2) {
        this.$d = pluginDisclosure;
        this.$promptLine = str;
        this.$readsLine = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        String str;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-43059713, i, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous> (PluginsScreen.kt:132)");
        }
        composer.startReplaceGroup(1569290311);
        String str2 = "";
        if (this.$d.getTools().isEmpty()) {
            str = "";
        } else {
            List<Pair<String, String>> tools = this.$d.getTools();
            composer.startReplaceGroup(1849434622);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$6$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PluginsScreenKt$PluginsScreen$6$3.invoke$lambda$1$lambda$0((Pair) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            str = CollectionsKt.joinToString$default(tools, str, null, null, 0, null, (Function1) objRememberedValue, 30, null) + "\n\n";
        }
        composer.endReplaceGroup();
        if (this.$d.getRewritesPrompt()) {
            str2 = "• " + this.$promptLine + "\n\n";
        }
        TextKt.m2375Text4IGK_g(str + str2 + this.$readsLine, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invoke$lambda$1$lambda$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "• " + it.getFirst() + " (" + it.getSecond() + ")";
    }
}
