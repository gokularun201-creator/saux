package com.wangzan101.mika.task.ui;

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
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceSendRow.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$TraceSendRowKt {
    public static final ComposableSingletons$TraceSendRowKt INSTANCE = new ComposableSingletons$TraceSendRowKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$867830336 = ComposableLambdaKt.composableLambdaInstance(867830336, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$867830336$1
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
                ComposerKt.traceEventStart(867830336, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$867830336.<anonymous> (TraceSendRow.kt:63)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$620804028 = ComposableLambdaKt.composableLambdaInstance(620804028, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$620804028$1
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
                ComposerKt.traceEventStart(620804028, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$620804028.<anonymous> (TraceSendRow.kt:79)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_send, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$970360125 = ComposableLambdaKt.composableLambdaInstance(970360125, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$970360125$1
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
                ComposerKt.traceEventStart(970360125, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$970360125.<anonymous> (TraceSendRow.kt:83)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_endpoint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1394335862, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f381lambda$1394335862 = ComposableLambdaKt.composableLambdaInstance(-1394335862, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$-1394335862$1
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
                ComposerKt.traceEventStart(-1394335862, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$-1394335862.<anonymous> (TraceSendRow.kt:84)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_endpoint_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-827691340, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f382lambda$827691340 = ComposableLambdaKt.composableLambdaInstance(-827691340, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$-827691340$1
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
                ComposerKt.traceEventStart(-827691340, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$-827691340.<anonymous> (TraceSendRow.kt:86)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_header_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$457371189 = ComposableLambdaKt.composableLambdaInstance(457371189, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$457371189$1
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
                ComposerKt.traceEventStart(457371189, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$457371189.<anonymous> (TraceSendRow.kt:90)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_header_value, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1075551813, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f380lambda$1075551813 = ComposableLambdaKt.composableLambdaInstance(-1075551813, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$-1075551813$1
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
                ComposerKt.traceEventStart(-1075551813, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$-1075551813.<anonymous> (TraceSendRow.kt:96)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.trace_send, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$210930492 = ComposableLambdaKt.composableLambdaInstance(210930492, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt$lambda$210930492$1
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
                ComposerKt.traceEventStart(210930492, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TraceSendRowKt.lambda$210930492.<anonymous> (TraceSendRow.kt:97)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1075551813$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8949getLambda$1075551813$app_release() {
        return f380lambda$1075551813;
    }

    /* JADX INFO: renamed from: getLambda$-1394335862$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8950getLambda$1394335862$app_release() {
        return f381lambda$1394335862;
    }

    /* JADX INFO: renamed from: getLambda$-827691340$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8951getLambda$827691340$app_release() {
        return f382lambda$827691340;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$210930492$app_release() {
        return lambda$210930492;
    }

    public final Function2<Composer, Integer, Unit> getLambda$457371189$app_release() {
        return lambda$457371189;
    }

    public final Function2<Composer, Integer, Unit> getLambda$620804028$app_release() {
        return lambda$620804028;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$867830336$app_release() {
        return lambda$867830336;
    }

    public final Function2<Composer, Integer, Unit> getLambda$970360125$app_release() {
        return lambda$970360125;
    }
}
