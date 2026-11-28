package com.wangzan101.mika.export;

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

/* JADX INFO: compiled from: ExportConversationDialog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ExportConversationDialogKt {
    public static final ComposableSingletons$ExportConversationDialogKt INSTANCE = new ComposableSingletons$ExportConversationDialogKt();

    /* JADX INFO: renamed from: lambda$-715497927, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f175lambda$715497927 = ComposableLambdaKt.composableLambdaInstance(-715497927, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$-715497927$1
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
                ComposerKt.traceEventStart(-715497927, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$-715497927.<anonymous> (ExportConversationDialog.kt:246)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_close, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1982538608 = ComposableLambdaKt.composableLambdaInstance(1982538608, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$1982538608$1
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
                ComposerKt.traceEventStart(1982538608, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$1982538608.<anonymous> (ExportConversationDialog.kt:248)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1680165424, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f173lambda$1680165424 = ComposableLambdaKt.composableLambdaInstance(-1680165424, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$-1680165424$1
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
                ComposerKt.traceEventStart(-1680165424, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$-1680165424.<anonymous> (ExportConversationDialog.kt:274)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_button, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-304887561, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f174lambda$304887561 = ComposableLambdaKt.composableLambdaInstance(-304887561, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$-304887561$1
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
                ComposerKt.traceEventStart(-304887561, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$-304887561.<anonymous> (ExportConversationDialog.kt:279)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1258785293 = ComposableLambdaKt.composableLambdaInstance(1258785293, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$1258785293$1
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
                ComposerKt.traceEventStart(1258785293, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$1258785293.<anonymous> (ExportConversationDialog.kt:175)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$647841021 = ComposableLambdaKt.composableLambdaInstance(647841021, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt$lambda$647841021$1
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
                ComposerKt.traceEventStart(647841021, i, -1, "com.wangzan101.mika.export.ComposableSingletons$ExportConversationDialogKt.lambda$647841021.<anonymous> (ExportConversationDialog.kt:210)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.export_select_all, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1680165424$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7954getLambda$1680165424$app_release() {
        return f173lambda$1680165424;
    }

    /* JADX INFO: renamed from: getLambda$-304887561$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7955getLambda$304887561$app_release() {
        return f174lambda$304887561;
    }

    /* JADX INFO: renamed from: getLambda$-715497927$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7956getLambda$715497927$app_release() {
        return f175lambda$715497927;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1258785293$app_release() {
        return lambda$1258785293;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1982538608$app_release() {
        return lambda$1982538608;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$647841021$app_release() {
        return lambda$647841021;
    }
}
