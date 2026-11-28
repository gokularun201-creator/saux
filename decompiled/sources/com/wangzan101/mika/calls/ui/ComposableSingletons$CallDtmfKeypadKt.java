package com.wangzan101.mika.calls.ui;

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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallDtmfKeypad.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallDtmfKeypadKt {
    public static final ComposableSingletons$CallDtmfKeypadKt INSTANCE = new ComposableSingletons$CallDtmfKeypadKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$187822954 = ComposableLambdaKt.composableLambdaInstance(187822954, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt$lambda$187822954$1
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
                ComposerKt.traceEventStart(187822954, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt.lambda$187822954.<anonymous> (CallDtmfKeypad.kt:89)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_close, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$769833136 = ComposableLambdaKt.composableLambdaInstance(769833136, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt$lambda$769833136$1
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
                ComposerKt.traceEventStart(769833136, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt.lambda$769833136.<anonymous> (CallDtmfKeypad.kt:128)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_input, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1872813555, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f96lambda$1872813555 = ComposableLambdaKt.composableLambdaInstance(-1872813555, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt$lambda$-1872813555$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1872813555, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt.lambda$-1872813555.<anonymous> (CallDtmfKeypad.kt:160)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1821189297, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f95lambda$1821189297 = ComposableLambdaKt.composableLambdaInstance(-1821189297, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt$lambda$-1821189297$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope Button, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1821189297, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallDtmfKeypadKt.lambda$-1821189297.<anonymous> (CallDtmfKeypad.kt:164)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_dtmf_send, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1821189297$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6955getLambda$1821189297$app_release() {
        return f95lambda$1821189297;
    }

    /* JADX INFO: renamed from: getLambda$-1872813555$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6956getLambda$1872813555$app_release() {
        return f96lambda$1872813555;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$187822954$app_release() {
        return lambda$187822954;
    }

    public final Function2<Composer, Integer, Unit> getLambda$769833136$app_release() {
        return lambda$769833136;
    }
}
