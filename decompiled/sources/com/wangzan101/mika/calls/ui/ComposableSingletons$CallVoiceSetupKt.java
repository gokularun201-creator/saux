package com.wangzan101.mika.calls.ui;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CallVoiceSetup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallVoiceSetupKt {
    public static final ComposableSingletons$CallVoiceSetupKt INSTANCE = new ComposableSingletons$CallVoiceSetupKt();

    /* JADX INFO: renamed from: lambda$-1466350710, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f142lambda$1466350710 = ComposableLambdaKt.composableLambdaInstance(-1466350710, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallVoiceSetupKt$lambda$-1466350710$1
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
                ComposerKt.traceEventStart(-1466350710, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallVoiceSetupKt.lambda$-1466350710.<anonymous> (CallVoiceSetup.kt:116)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_voice_device_warn, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1466350710$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7002getLambda$1466350710$app_release() {
        return f142lambda$1466350710;
    }
}
