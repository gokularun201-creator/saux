package com.wangzan101.mika.memory.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaTheme;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$MemoryScreenKt {
    public static final ComposableSingletons$MemoryScreenKt INSTANCE = new ComposableSingletons$MemoryScreenKt();

    /* JADX INFO: renamed from: lambda$-1371041646, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f206lambda$1371041646 = ComposableLambdaKt.composableLambdaInstance(-1371041646, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$-1371041646$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1371041646, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$-1371041646.<anonymous> (MemoryScreen.kt:150)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_unreadable, composer, 0), PaddingKt.m683padding3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(16)), MikaTheme.INSTANCE.getColors(composer, 6).getWarn(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 48, 1572864, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$572404120 = ComposableLambdaKt.composableLambdaInstance(572404120, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$572404120$1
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
                ComposerKt.traceEventStart(572404120, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$572404120.<anonymous> (MemoryScreen.kt:228)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2111716898, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f209lambda$2111716898 = ComposableLambdaKt.composableLambdaInstance(-2111716898, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$-2111716898$1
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
                ComposerKt.traceEventStart(-2111716898, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$-2111716898.<anonymous> (MemoryScreen.kt:347)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_content, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1535094777, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f207lambda$1535094777 = ComposableLambdaKt.composableLambdaInstance(-1535094777, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$-1535094777$1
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
                ComposerKt.traceEventStart(-1535094777, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$-1535094777.<anonymous> (MemoryScreen.kt:348)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.memory_keywords, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-902505192, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f210lambda$902505192 = ComposableLambdaKt.composableLambdaInstance(-902505192, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$-902505192$1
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
                ComposerKt.traceEventStart(-902505192, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$-902505192.<anonymous> (MemoryScreen.kt:351)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1796440103, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f208lambda$1796440103 = ComposableLambdaKt.composableLambdaInstance(-1796440103, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt$lambda$-1796440103$1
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
                ComposerKt.traceEventStart(-1796440103, i, -1, "com.wangzan101.mika.memory.ui.ComposableSingletons$MemoryScreenKt.lambda$-1796440103.<anonymous> (MemoryScreen.kt:352)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1371041646$app_release, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m8125getLambda$1371041646$app_release() {
        return f206lambda$1371041646;
    }

    /* JADX INFO: renamed from: getLambda$-1535094777$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8126getLambda$1535094777$app_release() {
        return f207lambda$1535094777;
    }

    /* JADX INFO: renamed from: getLambda$-1796440103$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8127getLambda$1796440103$app_release() {
        return f208lambda$1796440103;
    }

    /* JADX INFO: renamed from: getLambda$-2111716898$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8128getLambda$2111716898$app_release() {
        return f209lambda$2111716898;
    }

    /* JADX INFO: renamed from: getLambda$-902505192$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8129getLambda$902505192$app_release() {
        return f210lambda$902505192;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$572404120$app_release() {
        return lambda$572404120;
    }
}
