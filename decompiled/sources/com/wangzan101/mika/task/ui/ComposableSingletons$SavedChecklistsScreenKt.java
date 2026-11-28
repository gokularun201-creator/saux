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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SavedChecklistsScreenKt {
    public static final ComposableSingletons$SavedChecklistsScreenKt INSTANCE = new ComposableSingletons$SavedChecklistsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1364201680 = ComposableLambdaKt.composableLambdaInstance(1364201680, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$1364201680$1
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
                ComposerKt.traceEventStart(1364201680, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$1364201680.<anonymous> (SavedChecklistsScreen.kt:122)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_delete_question, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1800492849, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f373lambda$1800492849 = ComposableLambdaKt.composableLambdaInstance(-1800492849, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$-1800492849$1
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
                ComposerKt.traceEventStart(-1800492849, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$-1800492849.<anonymous> (SavedChecklistsScreen.kt:131)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-247405488, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f374lambda$247405488 = ComposableLambdaKt.composableLambdaInstance(-247405488, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$-247405488$1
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
                ComposerKt.traceEventStart(-247405488, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$-247405488.<anonymous> (SavedChecklistsScreen.kt:132)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1365153435, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f372lambda$1365153435 = ComposableLambdaKt.composableLambdaInstance(-1365153435, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$-1365153435$1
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
                ComposerKt.traceEventStart(-1365153435, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$-1365153435.<anonymous> (SavedChecklistsScreen.kt:149)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_title_label, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-258780722, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f375lambda$258780722 = ComposableLambdaKt.composableLambdaInstance(-258780722, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$-258780722$1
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
                ComposerKt.traceEventStart(-258780722, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$-258780722.<anonymous> (SavedChecklistsScreen.kt:151)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_content, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$950743719 = ComposableLambdaKt.composableLambdaInstance(950743719, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$950743719$1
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
                ComposerKt.traceEventStart(950743719, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$950743719.<anonymous> (SavedChecklistsScreen.kt:163)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2000612934 = ComposableLambdaKt.composableLambdaInstance(2000612934, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$2000612934$1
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
                ComposerKt.traceEventStart(2000612934, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$2000612934.<anonymous> (SavedChecklistsScreen.kt:164)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1231872675 = ComposableLambdaKt.composableLambdaInstance(1231872675, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$1231872675$1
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
                ComposerKt.traceEventStart(1231872675, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$1231872675.<anonymous> (SavedChecklistsScreen.kt:182)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_fill_input, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1316394685 = ComposableLambdaKt.composableLambdaInstance(1316394685, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$1316394685$1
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
                ComposerKt.traceEventStart(1316394685, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$1316394685.<anonymous> (SavedChecklistsScreen.kt:185)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1594003525 = ComposableLambdaKt.composableLambdaInstance(1594003525, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$1594003525$1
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
                ComposerKt.traceEventStart(1594003525, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$1594003525.<anonymous> (SavedChecklistsScreen.kt:209)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.checklist_source, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1238763501 = ComposableLambdaKt.composableLambdaInstance(1238763501, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt$lambda$1238763501$1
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
                ComposerKt.traceEventStart(1238763501, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$SavedChecklistsScreenKt.lambda$1238763501.<anonymous> (SavedChecklistsScreen.kt:214)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1365153435$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8941getLambda$1365153435$app_release() {
        return f372lambda$1365153435;
    }

    /* JADX INFO: renamed from: getLambda$-1800492849$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8942getLambda$1800492849$app_release() {
        return f373lambda$1800492849;
    }

    /* JADX INFO: renamed from: getLambda$-247405488$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8943getLambda$247405488$app_release() {
        return f374lambda$247405488;
    }

    /* JADX INFO: renamed from: getLambda$-258780722$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8944getLambda$258780722$app_release() {
        return f375lambda$258780722;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1231872675$app_release() {
        return lambda$1231872675;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1238763501$app_release() {
        return lambda$1238763501;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1316394685$app_release() {
        return lambda$1316394685;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1364201680$app_release() {
        return lambda$1364201680;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1594003525$app_release() {
        return lambda$1594003525;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2000612934$app_release() {
        return lambda$2000612934;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$950743719$app_release() {
        return lambda$950743719;
    }
}
