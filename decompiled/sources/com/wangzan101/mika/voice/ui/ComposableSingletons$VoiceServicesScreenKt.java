package com.wangzan101.mika.voice.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.ControlsKt;
import com.wangzan101.mika.ui.components.PillTone;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceServicesScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$VoiceServicesScreenKt {
    public static final ComposableSingletons$VoiceServicesScreenKt INSTANCE = new ComposableSingletons$VoiceServicesScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1121209414 = ComposableLambdaKt.composableLambdaInstance(1121209414, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$1121209414$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121209414, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$1121209414.<anonymous> (VoiceServicesScreen.kt:183)");
            }
            ControlsKt.StatusPill(StringResources_androidKt.stringResource(R.string.voice_services_builtin, composer, 0), PillTone.Neutral, null, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-175568190, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f397lambda$175568190 = ComposableLambdaKt.composableLambdaInstance(-175568190, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$-175568190$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-175568190, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$-175568190.<anonymous> (VoiceServicesScreen.kt:187)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1504509335, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f396lambda$1504509335 = ComposableLambdaKt.composableLambdaInstance(-1504509335, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$-1504509335$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1504509335, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$-1504509335.<anonymous> (VoiceServicesScreen.kt:209)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1308724419, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f394lambda$1308724419 = ComposableLambdaKt.composableLambdaInstance(-1308724419, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$-1308724419$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1308724419, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$-1308724419.<anonymous> (VoiceServicesScreen.kt:216)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$537017062 = ComposableLambdaKt.composableLambdaInstance(537017062, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$537017062$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(537017062, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$537017062.<anonymous> (VoiceServicesScreen.kt:218)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1336196475, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f395lambda$1336196475 = ComposableLambdaKt.composableLambdaInstance(-1336196475, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$-1336196475$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1336196475, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$-1336196475.<anonymous> (VoiceServicesScreen.kt:220)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-44394094, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f398lambda$44394094 = ComposableLambdaKt.composableLambdaInstance(-44394094, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$-44394094$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-44394094, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$-44394094.<anonymous> (VoiceServicesScreen.kt:388)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$124749681 = ComposableLambdaKt.composableLambdaInstance(124749681, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt$lambda$124749681$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(124749681, i, -1, "com.wangzan101.mika.voice.ui.ComposableSingletons$VoiceServicesScreenKt.lambda$124749681.<anonymous> (VoiceServicesScreen.kt:391)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1308724419$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9335getLambda$1308724419$app_release() {
        return f394lambda$1308724419;
    }

    /* JADX INFO: renamed from: getLambda$-1336196475$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9336getLambda$1336196475$app_release() {
        return f395lambda$1336196475;
    }

    /* JADX INFO: renamed from: getLambda$-1504509335$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9337getLambda$1504509335$app_release() {
        return f396lambda$1504509335;
    }

    /* JADX INFO: renamed from: getLambda$-175568190$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9338getLambda$175568190$app_release() {
        return f397lambda$175568190;
    }

    /* JADX INFO: renamed from: getLambda$-44394094$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9339getLambda$44394094$app_release() {
        return f398lambda$44394094;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1121209414$app_release() {
        return lambda$1121209414;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$124749681$app_release() {
        return lambda$124749681;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$537017062$app_release() {
        return lambda$537017062;
    }
}
