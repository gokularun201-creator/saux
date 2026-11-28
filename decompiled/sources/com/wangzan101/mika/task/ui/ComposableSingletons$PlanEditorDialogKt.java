package com.wangzan101.mika.task.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.wangzan101.mika.R;
import com.wangzan101.mika.i18n.UiTextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PlanEditorDialogKt {
    public static final ComposableSingletons$PlanEditorDialogKt INSTANCE = new ComposableSingletons$PlanEditorDialogKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1255408225 = ComposableLambdaKt.composableLambdaInstance(1255408225, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$1255408225$1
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
                ComposerKt.traceEventStart(1255408225, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$1255408225.<anonymous> (PlanEditorDialog.kt:349)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.save, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$370672418 = ComposableLambdaKt.composableLambdaInstance(370672418, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$370672418$1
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
                ComposerKt.traceEventStart(370672418, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$370672418.<anonymous> (PlanEditorDialog.kt:351)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1324085252, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f356lambda$1324085252 = ComposableLambdaKt.composableLambdaInstance(-1324085252, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$-1324085252$1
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
                ComposerKt.traceEventStart(-1324085252, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$-1324085252.<anonymous> (PlanEditorDialog.kt:463)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.done, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-913474886, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f357lambda$913474886 = ComposableLambdaKt.composableLambdaInstance(-913474886, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$-913474886$1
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
                ComposerKt.traceEventStart(-913474886, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$-913474886.<anonymous> (PlanEditorDialog.kt:465)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$197194970 = ComposableLambdaKt.composableLambdaInstance(197194970, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$197194970$1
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
                ComposerKt.traceEventStart(197194970, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$197194970.<anonymous> (PlanEditorDialog.kt:497)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.save, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$119204699 = ComposableLambdaKt.composableLambdaInstance(119204699, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt$lambda$119204699$1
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
                ComposerKt.traceEventStart(119204699, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$PlanEditorDialogKt.lambda$119204699.<anonymous> (PlanEditorDialog.kt:499)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1324085252$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8925getLambda$1324085252$app_release() {
        return f356lambda$1324085252;
    }

    /* JADX INFO: renamed from: getLambda$-913474886$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8926getLambda$913474886$app_release() {
        return f357lambda$913474886;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$119204699$app_release() {
        return lambda$119204699;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1255408225$app_release() {
        return lambda$1255408225;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$197194970$app_release() {
        return lambda$197194970;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$370672418$app_release() {
        return lambda$370672418;
    }
}
