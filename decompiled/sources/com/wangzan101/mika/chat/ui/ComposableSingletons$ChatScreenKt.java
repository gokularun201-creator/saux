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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatScreenKt {
    public static final ComposableSingletons$ChatScreenKt INSTANCE = new ComposableSingletons$ChatScreenKt();

    /* JADX INFO: renamed from: lambda$-1680326706, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f155lambda$1680326706 = ComposableLambdaKt.composableLambdaInstance(-1680326706, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$-1680326706$1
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
                ComposerKt.traceEventStart(-1680326706, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$-1680326706.<anonymous> (ChatScreen.kt:809)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_branch_attachments_skipped, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2069205645 = ComposableLambdaKt.composableLambdaInstance(2069205645, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$2069205645$1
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
                ComposerKt.traceEventStart(2069205645, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$2069205645.<anonymous> (ChatScreen.kt:811)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1552094742 = ComposableLambdaKt.composableLambdaInstance(1552094742, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$1552094742$1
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
                ComposerKt.traceEventStart(1552094742, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$1552094742.<anonymous> (ChatScreen.kt:831)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$196594327 = ComposableLambdaKt.composableLambdaInstance(196594327, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$196594327$1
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
                ComposerKt.traceEventStart(196594327, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$196594327.<anonymous> (ChatScreen.kt:832)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.share_draft_replace_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1375122709 = ComposableLambdaKt.composableLambdaInstance(1375122709, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$1375122709$1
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
                ComposerKt.traceEventStart(1375122709, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$1375122709.<anonymous> (ChatScreen.kt:834)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$19622294 = ComposableLambdaKt.composableLambdaInstance(19622294, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$19622294$1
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
                ComposerKt.traceEventStart(19622294, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$19622294.<anonymous> (ChatScreen.kt:836)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1529953779 = ComposableLambdaKt.composableLambdaInstance(1529953779, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$1529953779$1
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
                ComposerKt.traceEventStart(1529953779, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$1529953779.<anonymous> (ChatScreen.kt:868)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$174453364 = ComposableLambdaKt.composableLambdaInstance(174453364, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$174453364$1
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
                ComposerKt.traceEventStart(174453364, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$174453364.<anonymous> (ChatScreen.kt:869)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1352981746 = ComposableLambdaKt.composableLambdaInstance(1352981746, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$1352981746$1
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
                ComposerKt.traceEventStart(1352981746, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$1352981746.<anonymous> (ChatScreen.kt:874)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2518669, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f156lambda$2518669 = ComposableLambdaKt.composableLambdaInstance(-2518669, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$-2518669$1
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
                ComposerKt.traceEventStart(-2518669, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$-2518669.<anonymous> (ChatScreen.kt:876)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1220697429, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f153lambda$1220697429 = ComposableLambdaKt.composableLambdaInstance(-1220697429, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$-1220697429$1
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
                ComposerKt.traceEventStart(-1220697429, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$-1220697429.<anonymous> (ChatScreen.kt:883)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$409268426 = ComposableLambdaKt.composableLambdaInstance(409268426, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$409268426$1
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
                ComposerKt.traceEventStart(409268426, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$409268426.<anonymous> (ChatScreen.kt:884)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.share_draft_replace_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1376702196, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f154lambda$1376702196 = ComposableLambdaKt.composableLambdaInstance(-1376702196, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$-1376702196$1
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
                ComposerKt.traceEventStart(-1376702196, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$-1376702196.<anonymous> (ChatScreen.kt:893)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_example_replace_action, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$253263659 = ComposableLambdaKt.composableLambdaInstance(253263659, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt$lambda$253263659$1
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
                ComposerKt.traceEventStart(253263659, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatScreenKt.lambda$253263659.<anonymous> (ChatScreen.kt:899)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1220697429$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7402getLambda$1220697429$app_release() {
        return f153lambda$1220697429;
    }

    /* JADX INFO: renamed from: getLambda$-1376702196$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7403getLambda$1376702196$app_release() {
        return f154lambda$1376702196;
    }

    /* JADX INFO: renamed from: getLambda$-1680326706$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7404getLambda$1680326706$app_release() {
        return f155lambda$1680326706;
    }

    /* JADX INFO: renamed from: getLambda$-2518669$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7405getLambda$2518669$app_release() {
        return f156lambda$2518669;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1352981746$app_release() {
        return lambda$1352981746;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1375122709$app_release() {
        return lambda$1375122709;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1529953779$app_release() {
        return lambda$1529953779;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1552094742$app_release() {
        return lambda$1552094742;
    }

    public final Function2<Composer, Integer, Unit> getLambda$174453364$app_release() {
        return lambda$174453364;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$19622294$app_release() {
        return lambda$19622294;
    }

    public final Function2<Composer, Integer, Unit> getLambda$196594327$app_release() {
        return lambda$196594327;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2069205645$app_release() {
        return lambda$2069205645;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$253263659$app_release() {
        return lambda$253263659;
    }

    public final Function2<Composer, Integer, Unit> getLambda$409268426$app_release() {
        return lambda$409268426;
    }
}
