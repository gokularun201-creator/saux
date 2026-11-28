package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatDrawer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatDrawerKt {
    public static final ComposableSingletons$ChatDrawerKt INSTANCE = new ComposableSingletons$ChatDrawerKt();

    /* JADX INFO: renamed from: lambda$-1648335286, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f145lambda$1648335286 = ComposableLambdaKt.composableLambdaInstance(-1648335286, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$-1648335286$1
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
                ComposerKt.traceEventStart(-1648335286, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$-1648335286.<anonymous> (ChatDrawer.kt:179)");
            }
            DrawerBarsKt.SectionLabel(StringResources_androidKt.stringResource(R.string.drawer_search_results, composer, 0), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1828776520, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f146lambda$1828776520 = ComposableLambdaKt.composableLambdaInstance(-1828776520, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$-1828776520$1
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
                ComposerKt.traceEventStart(-1828776520, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$-1828776520.<anonymous> (ChatDrawer.kt:189)");
            }
            ChatSearchKt.SearchHint(StringResources_androidKt.stringResource(R.string.drawer_searching, composer, 0), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-821999370, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f149lambda$821999370 = ComposableLambdaKt.composableLambdaInstance(-821999370, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$-821999370$1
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
                ComposerKt.traceEventStart(-821999370, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$-821999370.<anonymous> (ChatDrawer.kt:198)");
            }
            ChatSearchKt.SearchHint(StringResources_androidKt.stringResource(R.string.drawer_search_truncated, new Object[]{100}, composer, 0), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-640000698, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f148lambda$640000698 = ComposableLambdaKt.composableLambdaInstance(-640000698, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$-640000698$1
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
                ComposerKt.traceEventStart(-640000698, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$-640000698.<anonymous> (ChatDrawer.kt:202)");
            }
            DrawerBarsKt.ArchiveEmpty(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1074179246 = ComposableLambdaKt.composableLambdaInstance(1074179246, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$1074179246$1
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
                ComposerKt.traceEventStart(1074179246, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$1074179246.<anonymous> (ChatDrawer.kt:267)");
            }
            DrawerBarsKt.SectionLabel(StringResources_androidKt.stringResource(R.string.drawer_pinned, composer, 0), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1416602125 = ComposableLambdaKt.composableLambdaInstance(1416602125, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$1416602125$1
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
                ComposerKt.traceEventStart(1416602125, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$1416602125.<anonymous> (ChatDrawer.kt:277)");
            }
            DrawerBarsKt.SectionLabel(StringResources_androidKt.stringResource(R.string.drawer_recent, composer, 0), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-329679483, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f147lambda$329679483 = ComposableLambdaKt.composableLambdaInstance(-329679483, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt$lambda$-329679483$1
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
                ComposerKt.traceEventStart(-329679483, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatDrawerKt.lambda$-329679483.<anonymous> (ChatDrawer.kt:290)");
            }
            BoxKt.Box(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(12)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1648335286$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7394getLambda$1648335286$app_release() {
        return f145lambda$1648335286;
    }

    /* JADX INFO: renamed from: getLambda$-1828776520$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7395getLambda$1828776520$app_release() {
        return f146lambda$1828776520;
    }

    /* JADX INFO: renamed from: getLambda$-329679483$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7396getLambda$329679483$app_release() {
        return f147lambda$329679483;
    }

    /* JADX INFO: renamed from: getLambda$-640000698$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7397getLambda$640000698$app_release() {
        return f148lambda$640000698;
    }

    /* JADX INFO: renamed from: getLambda$-821999370$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7398getLambda$821999370$app_release() {
        return f149lambda$821999370;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1074179246$app_release() {
        return lambda$1074179246;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1416602125$app_release() {
        return lambda$1416602125;
    }
}
