package com.wangzan101.mika.settings.ui;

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

/* JADX INFO: compiled from: AppAccessScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$AppAccessScreenKt {
    public static final ComposableSingletons$AppAccessScreenKt INSTANCE = new ComposableSingletons$AppAccessScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$37008205 = ComposableLambdaKt.composableLambdaInstance(37008205, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$37008205$1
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
                ComposerKt.traceEventStart(37008205, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$37008205.<anonymous> (AppAccessScreen.kt:138)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_reset, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1484543927 = ComposableLambdaKt.composableLambdaInstance(1484543927, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$1484543927$1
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
                ComposerKt.traceEventStart(1484543927, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$1484543927.<anonymous> (AppAccessScreen.kt:142)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_search, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$695104236 = ComposableLambdaKt.composableLambdaInstance(695104236, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$695104236$1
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
                ComposerKt.traceEventStart(695104236, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$695104236.<anonymous> (AppAccessScreen.kt:155)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_allow_all, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1078778168, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f248lambda$1078778168 = ComposableLambdaKt.composableLambdaInstance(-1078778168, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$-1078778168$1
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
                ComposerKt.traceEventStart(-1078778168, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$-1078778168.<anonymous> (AppAccessScreen.kt:190)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_send_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1406285543 = ComposableLambdaKt.composableLambdaInstance(1406285543, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$1406285543$1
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
                ComposerKt.traceEventStart(1406285543, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$1406285543.<anonymous> (AppAccessScreen.kt:191)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_send_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1816792279, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f249lambda$1816792279 = ComposableLambdaKt.composableLambdaInstance(-1816792279, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$-1816792279$1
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
                ComposerKt.traceEventStart(-1816792279, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$-1816792279.<anonymous> (AppAccessScreen.kt:195)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_send_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$668271432 = ComposableLambdaKt.composableLambdaInstance(668271432, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$668271432$1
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
                ComposerKt.traceEventStart(668271432, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$668271432.<anonymous> (AppAccessScreen.kt:196)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$176601201 = ComposableLambdaKt.composableLambdaInstance(176601201, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$176601201$1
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
                ComposerKt.traceEventStart(176601201, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$176601201.<anonymous> (AppAccessScreen.kt:202)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_recommend_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1025284418 = ComposableLambdaKt.composableLambdaInstance(1025284418, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$1025284418$1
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
                ComposerKt.traceEventStart(1025284418, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$1025284418.<anonymous> (AppAccessScreen.kt:215)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_block, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-385355630, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f251lambda$385355630 = ComposableLambdaKt.composableLambdaInstance(-385355630, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$-385355630$1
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
                ComposerKt.traceEventStart(-385355630, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$-385355630.<anonymous> (AppAccessScreen.kt:224)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_block_all, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-240945935, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f250lambda$240945935 = ComposableLambdaKt.composableLambdaInstance(-240945935, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$-240945935$1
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
                ComposerKt.traceEventStart(-240945935, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$-240945935.<anonymous> (AppAccessScreen.kt:226)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$565560371 = ComposableLambdaKt.composableLambdaInstance(565560371, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$565560371$1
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
                ComposerKt.traceEventStart(565560371, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$565560371.<anonymous> (AppAccessScreen.kt:230)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_edit_category, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-536910542, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f252lambda$536910542 = ComposableLambdaKt.composableLambdaInstance(-536910542, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt$lambda$-536910542$1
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
                ComposerKt.traceEventStart(-536910542, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$AppAccessScreenKt.lambda$-536910542.<anonymous> (AppAccessScreen.kt:237)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.appaccess_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1078778168$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8447getLambda$1078778168$app_release() {
        return f248lambda$1078778168;
    }

    /* JADX INFO: renamed from: getLambda$-1816792279$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8448getLambda$1816792279$app_release() {
        return f249lambda$1816792279;
    }

    /* JADX INFO: renamed from: getLambda$-240945935$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8449getLambda$240945935$app_release() {
        return f250lambda$240945935;
    }

    /* JADX INFO: renamed from: getLambda$-385355630$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8450getLambda$385355630$app_release() {
        return f251lambda$385355630;
    }

    /* JADX INFO: renamed from: getLambda$-536910542$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8451getLambda$536910542$app_release() {
        return f252lambda$536910542;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1025284418$app_release() {
        return lambda$1025284418;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1406285543$app_release() {
        return lambda$1406285543;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1484543927$app_release() {
        return lambda$1484543927;
    }

    public final Function2<Composer, Integer, Unit> getLambda$176601201$app_release() {
        return lambda$176601201;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$37008205$app_release() {
        return lambda$37008205;
    }

    public final Function2<Composer, Integer, Unit> getLambda$565560371$app_release() {
        return lambda$565560371;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$668271432$app_release() {
        return lambda$668271432;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$695104236$app_release() {
        return lambda$695104236;
    }
}
