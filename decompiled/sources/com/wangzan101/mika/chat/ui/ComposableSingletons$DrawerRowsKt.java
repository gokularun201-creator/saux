package com.wangzan101.mika.chat.ui;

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
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerRows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$DrawerRowsKt {
    public static final ComposableSingletons$DrawerRowsKt INSTANCE = new ComposableSingletons$DrawerRowsKt();
    private static Function2<Composer, Integer, Unit> lambda$334590449 = ComposableLambdaKt.composableLambdaInstance(334590449, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$334590449$1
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
                ComposerKt.traceEventStart(334590449, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$334590449.<anonymous> (DrawerRows.kt:207)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_rename_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2044521104, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f163lambda$2044521104 = ComposableLambdaKt.composableLambdaInstance(-2044521104, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$-2044521104$1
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
                ComposerKt.traceEventStart(-2044521104, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$-2044521104.<anonymous> (DrawerRows.kt:220)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1776420209 = ComposableLambdaKt.composableLambdaInstance(1776420209, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$1776420209$1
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
                ComposerKt.traceEventStart(1776420209, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$1776420209.<anonymous> (DrawerRows.kt:223)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1288012676 = ComposableLambdaKt.composableLambdaInstance(1288012676, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$1288012676$1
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
                ComposerKt.traceEventStart(1288012676, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$1288012676.<anonymous> (DrawerRows.kt:240)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_delete_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-157563291, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f162lambda$157563291 = ComposableLambdaKt.composableLambdaInstance(-157563291, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$-157563291$1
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
                ComposerKt.traceEventStart(-157563291, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$-157563291.<anonymous> (DrawerRows.kt:244)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.confirm_delete, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1719705604 = ComposableLambdaKt.composableLambdaInstance(1719705604, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$1719705604$1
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
                ComposerKt.traceEventStart(1719705604, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$1719705604.<anonymous> (DrawerRows.kt:247)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-718288549, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f164lambda$718288549 = ComposableLambdaKt.composableLambdaInstance(-718288549, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$-718288549$1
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
                ComposerKt.traceEventStart(-718288549, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$-718288549.<anonymous> (DrawerRows.kt:267)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_delete_many_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2036750874 = ComposableLambdaKt.composableLambdaInstance(2036750874, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$2036750874$1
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
                ComposerKt.traceEventStart(2036750874, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$2036750874.<anonymous> (DrawerRows.kt:271)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.confirm_delete, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1142815963 = ComposableLambdaKt.composableLambdaInstance(1142815963, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt$lambda$1142815963$1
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
                ComposerKt.traceEventStart(1142815963, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerRowsKt.lambda$1142815963.<anonymous> (DrawerRows.kt:276)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-157563291$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7411getLambda$157563291$app_release() {
        return f162lambda$157563291;
    }

    /* JADX INFO: renamed from: getLambda$-2044521104$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7412getLambda$2044521104$app_release() {
        return f163lambda$2044521104;
    }

    /* JADX INFO: renamed from: getLambda$-718288549$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7413getLambda$718288549$app_release() {
        return f164lambda$718288549;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1142815963$app_release() {
        return lambda$1142815963;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1288012676$app_release() {
        return lambda$1288012676;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1719705604$app_release() {
        return lambda$1719705604;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1776420209$app_release() {
        return lambda$1776420209;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2036750874$app_release() {
        return lambda$2036750874;
    }

    public final Function2<Composer, Integer, Unit> getLambda$334590449$app_release() {
        return lambda$334590449;
    }
}
