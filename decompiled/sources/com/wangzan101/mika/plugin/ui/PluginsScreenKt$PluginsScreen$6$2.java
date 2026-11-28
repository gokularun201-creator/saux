package com.wangzan101.mika.plugin.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.plugin.PluginDisclosure;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PluginsScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class PluginsScreenKt$PluginsScreen$6$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<PluginDisclosure> $pendingDisclosure$delegate;

    PluginsScreenKt$PluginsScreen$6$2(MutableState<PluginDisclosure> mutableState) {
        this.$pendingDisclosure$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        mutableState.setValue(null);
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
            ComposerKt.traceEventStart(-152877510, i, -1, "com.wangzan101.mika.plugin.ui.PluginsScreen.<anonymous>.<anonymous> (PluginsScreen.kt:138)");
        }
        composer.startReplaceGroup(5004770);
        final MutableState<PluginDisclosure> mutableState = this.$pendingDisclosure$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.plugin.ui.PluginsScreenKt$PluginsScreen$6$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PluginsScreenKt$PluginsScreen$6$2.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$PluginsScreenKt.INSTANCE.m8178getLambda$275627145$app_release(), composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
