package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.ui.components.ControlsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechModelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SpeechModelScreenKt {
    public static final ComposableSingletons$SpeechModelScreenKt INSTANCE = new ComposableSingletons$SpeechModelScreenKt();

    /* JADX INFO: renamed from: lambda$-799257876, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f389lambda$799257876 = ComposableLambdaKt.composableLambdaInstance(-799257876, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$SpeechModelScreenKt$lambda$-799257876$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope RadioRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(RadioRow, "$this$RadioRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-799257876, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$SpeechModelScreenKt.lambda$-799257876.<anonymous> (SpeechModelScreen.kt:333)");
            }
            ControlsKt.CapabilityTag(UiTextKt.tr(R.string.speech_tag_speech, new Object[0]), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-799257876$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9330getLambda$799257876$app_release() {
        return f389lambda$799257876;
    }
}
