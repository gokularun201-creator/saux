package com.wangzan101.mika.workflow.ui;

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

/* JADX INFO: compiled from: WorkflowsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WorkflowsScreenKt {
    public static final ComposableSingletons$WorkflowsScreenKt INSTANCE = new ComposableSingletons$WorkflowsScreenKt();

    /* JADX INFO: renamed from: lambda$-1239726200, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f411lambda$1239726200 = ComposableLambdaKt.composableLambdaInstance(-1239726200, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-1239726200$1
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
                ComposerKt.traceEventStart(-1239726200, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-1239726200.<anonymous> (WorkflowsScreen.kt:101)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_retry_step, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1802777063, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f414lambda$1802777063 = ComposableLambdaKt.composableLambdaInstance(-1802777063, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-1802777063$1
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
                ComposerKt.traceEventStart(-1802777063, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-1802777063.<anonymous> (WorkflowsScreen.kt:110)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_run_again, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$608201590 = ComposableLambdaKt.composableLambdaInstance(608201590, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$608201590$1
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
                ComposerKt.traceEventStart(608201590, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$608201590.<anonymous> (WorkflowsScreen.kt:132)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_delete_record, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1280020773 = ComposableLambdaKt.composableLambdaInstance(1280020773, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1280020773$1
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
                ComposerKt.traceEventStart(1280020773, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1280020773.<anonymous> (WorkflowsScreen.kt:140)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_edit, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$188038350 = ComposableLambdaKt.composableLambdaInstance(188038350, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$188038350$1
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
                ComposerKt.traceEventStart(188038350, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$188038350.<anonymous> (WorkflowsScreen.kt:141)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_duplicate, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$961080301 = ComposableLambdaKt.composableLambdaInstance(961080301, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$961080301$1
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
                ComposerKt.traceEventStart(961080301, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$961080301.<anonymous> (WorkflowsScreen.kt:142)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$381516670 = ComposableLambdaKt.composableLambdaInstance(381516670, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$381516670$1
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
                ComposerKt.traceEventStart(381516670, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$381516670.<anonymous> (WorkflowsScreen.kt:175)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_retry_step, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2092167517 = ComposableLambdaKt.composableLambdaInstance(2092167517, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$2092167517$1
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
                ComposerKt.traceEventStart(2092167517, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$2092167517.<anonymous> (WorkflowsScreen.kt:176)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_retry_note, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-100072929, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f408lambda$100072929 = ComposableLambdaKt.composableLambdaInstance(-100072929, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-100072929$1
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
                ComposerKt.traceEventStart(-100072929, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-100072929.<anonymous> (WorkflowsScreen.kt:177)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_retry_step, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1610577918 = ComposableLambdaKt.composableLambdaInstance(1610577918, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1610577918$1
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
                ComposerKt.traceEventStart(1610577918, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1610577918.<anonymous> (WorkflowsScreen.kt:178)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1655465896 = ComposableLambdaKt.composableLambdaInstance(1655465896, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1655465896$1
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
                ComposerKt.traceEventStart(1655465896, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1655465896.<anonymous> (WorkflowsScreen.kt:181)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_result_label, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1330833409 = ComposableLambdaKt.composableLambdaInstance(1330833409, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1330833409$1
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
                ComposerKt.traceEventStart(1330833409, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1330833409.<anonymous> (WorkflowsScreen.kt:185)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_view_chat, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1173876297 = ComposableLambdaKt.composableLambdaInstance(1173876297, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1173876297$1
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
                ComposerKt.traceEventStart(1173876297, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1173876297.<anonymous> (WorkflowsScreen.kt:186)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.ok_got_it, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1813886409 = ComposableLambdaKt.composableLambdaInstance(1813886409, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$1813886409$1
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
                ComposerKt.traceEventStart(1813886409, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$1813886409.<anonymous> (WorkflowsScreen.kt:194)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1317499702, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f412lambda$1317499702 = ComposableLambdaKt.composableLambdaInstance(-1317499702, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-1317499702$1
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
                ComposerKt.traceEventStart(-1317499702, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-1317499702.<anonymous> (WorkflowsScreen.kt:195)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1153057451, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f409lambda$1153057451 = ComposableLambdaKt.composableLambdaInstance(-1153057451, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-1153057451$1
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
                ComposerKt.traceEventStart(-1153057451, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-1153057451.<anonymous> (WorkflowsScreen.kt:209)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_title_label, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-632005238, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f416lambda$632005238 = ComposableLambdaKt.composableLambdaInstance(-632005238, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-632005238$1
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
                ComposerKt.traceEventStart(-632005238, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-632005238.<anonymous> (WorkflowsScreen.kt:215)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_step_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$666235201 = ComposableLambdaKt.composableLambdaInstance(666235201, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$666235201$1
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
                ComposerKt.traceEventStart(666235201, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$666235201.<anonymous> (WorkflowsScreen.kt:218)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_instruction, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-399643679, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f415lambda$399643679 = ComposableLambdaKt.composableLambdaInstance(-399643679, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-399643679$1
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
                ComposerKt.traceEventStart(-399643679, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-399643679.<anonymous> (WorkflowsScreen.kt:221)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_move_up, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$433981080 = ComposableLambdaKt.composableLambdaInstance(433981080, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$433981080$1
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
                ComposerKt.traceEventStart(433981080, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$433981080.<anonymous> (WorkflowsScreen.kt:222)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_move_down, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$295195673 = ComposableLambdaKt.composableLambdaInstance(295195673, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$295195673$1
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
                ComposerKt.traceEventStart(295195673, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$295195673.<anonymous> (WorkflowsScreen.kt:223)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.recommendations_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1176340798, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f410lambda$1176340798 = ComposableLambdaKt.composableLambdaInstance(-1176340798, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-1176340798$1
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
                ComposerKt.traceEventStart(-1176340798, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-1176340798.<anonymous> (WorkflowsScreen.kt:228)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.workflow_add_step, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-160495412, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f413lambda$160495412 = ComposableLambdaKt.composableLambdaInstance(-160495412, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt$lambda$-160495412$1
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
                ComposerKt.traceEventStart(-160495412, i, -1, "com.wangzan101.mika.workflow.ui.ComposableSingletons$WorkflowsScreenKt.lambda$-160495412.<anonymous> (WorkflowsScreen.kt:257)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-100072929$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9489getLambda$100072929$app_release() {
        return f408lambda$100072929;
    }

    /* JADX INFO: renamed from: getLambda$-1153057451$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9490getLambda$1153057451$app_release() {
        return f409lambda$1153057451;
    }

    /* JADX INFO: renamed from: getLambda$-1176340798$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9491getLambda$1176340798$app_release() {
        return f410lambda$1176340798;
    }

    /* JADX INFO: renamed from: getLambda$-1239726200$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9492getLambda$1239726200$app_release() {
        return f411lambda$1239726200;
    }

    /* JADX INFO: renamed from: getLambda$-1317499702$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9493getLambda$1317499702$app_release() {
        return f412lambda$1317499702;
    }

    /* JADX INFO: renamed from: getLambda$-160495412$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9494getLambda$160495412$app_release() {
        return f413lambda$160495412;
    }

    /* JADX INFO: renamed from: getLambda$-1802777063$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9495getLambda$1802777063$app_release() {
        return f414lambda$1802777063;
    }

    /* JADX INFO: renamed from: getLambda$-399643679$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m9496getLambda$399643679$app_release() {
        return f415lambda$399643679;
    }

    /* JADX INFO: renamed from: getLambda$-632005238$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m9497getLambda$632005238$app_release() {
        return f416lambda$632005238;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1173876297$app_release() {
        return lambda$1173876297;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1280020773$app_release() {
        return lambda$1280020773;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1330833409$app_release() {
        return lambda$1330833409;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1610577918$app_release() {
        return lambda$1610577918;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1655465896$app_release() {
        return lambda$1655465896;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1813886409$app_release() {
        return lambda$1813886409;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$188038350$app_release() {
        return lambda$188038350;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2092167517$app_release() {
        return lambda$2092167517;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$295195673$app_release() {
        return lambda$295195673;
    }

    public final Function2<Composer, Integer, Unit> getLambda$381516670$app_release() {
        return lambda$381516670;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$433981080$app_release() {
        return lambda$433981080;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$608201590$app_release() {
        return lambda$608201590;
    }

    public final Function2<Composer, Integer, Unit> getLambda$666235201$app_release() {
        return lambda$666235201;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$961080301$app_release() {
        return lambda$961080301;
    }
}
