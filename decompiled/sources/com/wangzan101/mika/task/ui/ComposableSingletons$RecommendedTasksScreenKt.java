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

/* JADX INFO: compiled from: RecommendedTasksScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RecommendedTasksScreenKt {
    public static final ComposableSingletons$RecommendedTasksScreenKt INSTANCE = new ComposableSingletons$RecommendedTasksScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$361221910 = ComposableLambdaKt.composableLambdaInstance(361221910, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$361221910$1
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
                ComposerKt.traceEventStart(361221910, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$361221910.<anonymous> (RecommendedTasksScreen.kt:162)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1487809493 = ComposableLambdaKt.composableLambdaInstance(1487809493, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$1487809493$1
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
                ComposerKt.traceEventStart(1487809493, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$1487809493.<anonymous> (RecommendedTasksScreen.kt:175)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$929825430 = ComposableLambdaKt.composableLambdaInstance(929825430, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$929825430$1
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
                ComposerKt.traceEventStart(929825430, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$929825430.<anonymous> (RecommendedTasksScreen.kt:177)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$310547085 = ComposableLambdaKt.composableLambdaInstance(310547085, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$310547085$1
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
                ComposerKt.traceEventStart(310547085, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$310547085.<anonymous> (RecommendedTasksScreen.kt:183)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_reset, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1840936050, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f365lambda$1840936050 = ComposableLambdaKt.composableLambdaInstance(-1840936050, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-1840936050$1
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
                ComposerKt.traceEventStart(-1840936050, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-1840936050.<anonymous> (RecommendedTasksScreen.kt:184)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_reset_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$601861388 = ComposableLambdaKt.composableLambdaInstance(601861388, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$601861388$1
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
                ComposerKt.traceEventStart(601861388, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$601861388.<anonymous> (RecommendedTasksScreen.kt:192)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_reset, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1549621747, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f364lambda$1549621747 = ComposableLambdaKt.composableLambdaInstance(-1549621747, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-1549621747$1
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
                ComposerKt.traceEventStart(-1549621747, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-1549621747.<anonymous> (RecommendedTasksScreen.kt:194)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$450346493 = ComposableLambdaKt.composableLambdaInstance(450346493, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$450346493$1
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
                ComposerKt.traceEventStart(450346493, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$450346493.<anonymous> (RecommendedTasksScreen.kt:235)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_title_label, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1546896012, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f363lambda$1546896012 = ComposableLambdaKt.composableLambdaInstance(-1546896012, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-1546896012$1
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
                ComposerKt.traceEventStart(-1546896012, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-1546896012.<anonymous> (RecommendedTasksScreen.kt:242)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_prompt_label, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2072256368 = ComposableLambdaKt.composableLambdaInstance(2072256368, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$2072256368$1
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
                ComposerKt.traceEventStart(2072256368, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$2072256368.<anonymous> (RecommendedTasksScreen.kt:249)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_field_add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2029479547 = ComposableLambdaKt.composableLambdaInstance(2029479547, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$2029479547$1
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
                ComposerKt.traceEventStart(2029479547, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$2029479547.<anonymous> (RecommendedTasksScreen.kt:258)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1067854332 = ComposableLambdaKt.composableLambdaInstance(1067854332, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$1067854332$1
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
                ComposerKt.traceEventStart(1067854332, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$1067854332.<anonymous> (RecommendedTasksScreen.kt:261)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2051369385, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f366lambda$2051369385 = ComposableLambdaKt.composableLambdaInstance(-2051369385, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-2051369385$1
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
                ComposerKt.traceEventStart(-2051369385, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-2051369385.<anonymous> (RecommendedTasksScreen.kt:266)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_field_add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1194162978, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f362lambda$1194162978 = ComposableLambdaKt.composableLambdaInstance(-1194162978, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-1194162978$1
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
                ComposerKt.traceEventStart(-1194162978, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-1194162978.<anonymous> (RecommendedTasksScreen.kt:273)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_field_name_invalid, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$279071778 = ComposableLambdaKt.composableLambdaInstance(279071778, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$279071778$1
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
                ComposerKt.traceEventStart(279071778, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$279071778.<anonymous> (RecommendedTasksScreen.kt:270)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_field_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-668994666, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f368lambda$668994666 = ComposableLambdaKt.composableLambdaInstance(-668994666, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-668994666$1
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
                ComposerKt.traceEventStart(-668994666, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-668994666.<anonymous> (RecommendedTasksScreen.kt:289)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.task_field_insert, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-659224105, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f367lambda$659224105 = ComposableLambdaKt.composableLambdaInstance(-659224105, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt$lambda$-659224105$1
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
                ComposerKt.traceEventStart(-659224105, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$RecommendedTasksScreenKt.lambda$-659224105.<anonymous> (RecommendedTasksScreen.kt:292)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1194162978$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8931getLambda$1194162978$app_release() {
        return f362lambda$1194162978;
    }

    /* JADX INFO: renamed from: getLambda$-1546896012$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8932getLambda$1546896012$app_release() {
        return f363lambda$1546896012;
    }

    /* JADX INFO: renamed from: getLambda$-1549621747$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8933getLambda$1549621747$app_release() {
        return f364lambda$1549621747;
    }

    /* JADX INFO: renamed from: getLambda$-1840936050$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8934getLambda$1840936050$app_release() {
        return f365lambda$1840936050;
    }

    /* JADX INFO: renamed from: getLambda$-2051369385$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8935getLambda$2051369385$app_release() {
        return f366lambda$2051369385;
    }

    /* JADX INFO: renamed from: getLambda$-659224105$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8936getLambda$659224105$app_release() {
        return f367lambda$659224105;
    }

    /* JADX INFO: renamed from: getLambda$-668994666$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8937getLambda$668994666$app_release() {
        return f368lambda$668994666;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1067854332$app_release() {
        return lambda$1067854332;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1487809493$app_release() {
        return lambda$1487809493;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2029479547$app_release() {
        return lambda$2029479547;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2072256368$app_release() {
        return lambda$2072256368;
    }

    public final Function2<Composer, Integer, Unit> getLambda$279071778$app_release() {
        return lambda$279071778;
    }

    public final Function2<Composer, Integer, Unit> getLambda$310547085$app_release() {
        return lambda$310547085;
    }

    public final Function2<Composer, Integer, Unit> getLambda$361221910$app_release() {
        return lambda$361221910;
    }

    public final Function2<Composer, Integer, Unit> getLambda$450346493$app_release() {
        return lambda$450346493;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$601861388$app_release() {
        return lambda$601861388;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$929825430$app_release() {
        return lambda$929825430;
    }
}
