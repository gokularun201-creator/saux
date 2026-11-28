package com.wangzan101.mika.ui.viewer;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileViewerScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$FileViewerScreenKt {
    public static final ComposableSingletons$FileViewerScreenKt INSTANCE = new ComposableSingletons$FileViewerScreenKt();

    /* JADX INFO: renamed from: lambda$-367573723, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f386lambda$367573723 = ComposableLambdaKt.composableLambdaInstance(-367573723, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt$lambda$-367573723$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-367573723, i, -1, "com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt.lambda$-367573723.<anonymous> (FileViewerScreen.kt:354)");
            }
            FileViewerScreenKt.TruncatedNote(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(4), 7, null), composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$153900508 = ComposableLambdaKt.composableLambdaInstance(153900508, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt$lambda$153900508$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153900508, i, -1, "com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt.lambda$153900508.<anonymous> (FileViewerScreen.kt:394)");
            }
            FileViewerScreenKt.TruncatedNote(PaddingKt.m687paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m6302constructorimpl(12), 7, null), composer, 6, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1294674793, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f385lambda$1294674793 = ComposableLambdaKt.composableLambdaInstance(-1294674793, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt$lambda$-1294674793$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1294674793, i, -1, "com.wangzan101.mika.ui.viewer.ComposableSingletons$FileViewerScreenKt.lambda$-1294674793.<anonymous> (FileViewerScreen.kt:401)");
            }
            BoxKt.Box(WindowInsetsPaddingKt.windowInsetsPadding(Modifier.INSTANCE, WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, composer, 6)), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1294674793$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9265getLambda$1294674793$app_release() {
        return f385lambda$1294674793;
    }

    /* JADX INFO: renamed from: getLambda$-367573723$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m9266getLambda$367573723$app_release() {
        return f386lambda$367573723;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$153900508$app_release() {
        return lambda$153900508;
    }
}
