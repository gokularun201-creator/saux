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
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskReportExportMenu.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$TaskReportExportMenuKt {
    public static final ComposableSingletons$TaskReportExportMenuKt INSTANCE = new ComposableSingletons$TaskReportExportMenuKt();

    /* JADX INFO: renamed from: lambda$-262355882, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f379lambda$262355882 = ComposableLambdaKt.composableLambdaInstance(-262355882, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$-262355882$1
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
                ComposerKt.traceEventStart(-262355882, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$-262355882.<anonymous> (TaskReportExportMenu.kt:122)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_export, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getCaption(), composer, 0, 1572864, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$436028606 = ComposableLambdaKt.composableLambdaInstance(436028606, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$436028606$1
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
                ComposerKt.traceEventStart(436028606, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$436028606.<anonymous> (TaskReportExportMenu.kt:124)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_copy_markdown, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$2118539381 = ComposableLambdaKt.composableLambdaInstance(2118539381, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$2118539381$1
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
                ComposerKt.traceEventStart(2118539381, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$2118539381.<anonymous> (TaskReportExportMenu.kt:128)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_copy_text, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$35988022 = ComposableLambdaKt.composableLambdaInstance(35988022, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$35988022$1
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
                ComposerKt.traceEventStart(35988022, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$35988022.<anonymous> (TaskReportExportMenu.kt:132)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_share, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1773099715 = ComposableLambdaKt.composableLambdaInstance(1773099715, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$1773099715$1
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
                ComposerKt.traceEventStart(1773099715, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$1773099715.<anonymous> (TaskReportExportMenu.kt:170)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_close, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1190675510, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f378lambda$1190675510 = ComposableLambdaKt.composableLambdaInstance(-1190675510, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt$lambda$-1190675510$1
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
                ComposerKt.traceEventStart(-1190675510, i, -1, "com.wangzan101.mika.task.ui.ComposableSingletons$TaskReportExportMenuKt.lambda$-1190675510.<anonymous> (TaskReportExportMenu.kt:149)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.report_share, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1190675510$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8947getLambda$1190675510$app_release() {
        return f378lambda$1190675510;
    }

    /* JADX INFO: renamed from: getLambda$-262355882$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8948getLambda$262355882$app_release() {
        return f379lambda$262355882;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1773099715$app_release() {
        return lambda$1773099715;
    }

    public final Function2<Composer, Integer, Unit> getLambda$2118539381$app_release() {
        return lambda$2118539381;
    }

    public final Function2<Composer, Integer, Unit> getLambda$35988022$app_release() {
        return lambda$35988022;
    }

    public final Function2<Composer, Integer, Unit> getLambda$436028606$app_release() {
        return lambda$436028606;
    }
}
