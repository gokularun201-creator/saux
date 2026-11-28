package com.wangzan101.mika.backup.ui;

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

/* JADX INFO: compiled from: BackupScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BackupScreenKt {
    public static final ComposableSingletons$BackupScreenKt INSTANCE = new ComposableSingletons$BackupScreenKt();

    /* JADX INFO: renamed from: lambda$-321136924, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f75lambda$321136924 = ComposableLambdaKt.composableLambdaInstance(-321136924, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$-321136924$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-321136924, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$-321136924.<anonymous> (BackupScreen.kt:167)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1858933659 = ComposableLambdaKt.composableLambdaInstance(1858933659, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$1858933659$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope ListRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(ListRow, "$this$ListRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1858933659, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$1858933659.<anonymous> (BackupScreen.kt:171)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$739845179 = ComposableLambdaKt.composableLambdaInstance(739845179, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$739845179$1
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
                ComposerKt.traceEventStart(739845179, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$739845179.<anonymous> (BackupScreen.kt:189)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_import_confirm_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-406695334, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f76lambda$406695334 = ComposableLambdaKt.composableLambdaInstance(-406695334, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$-406695334$1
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
                ComposerKt.traceEventStart(-406695334, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$-406695334.<anonymous> (BackupScreen.kt:190)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_import_confirm_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1663380836, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f73lambda$1663380836 = ComposableLambdaKt.composableLambdaInstance(-1663380836, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$-1663380836$1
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
                ComposerKt.traceEventStart(-1663380836, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$-1663380836.<anonymous> (BackupScreen.kt:197)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_replace, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1485045947 = ComposableLambdaKt.composableLambdaInstance(1485045947, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$1485045947$1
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
                ComposerKt.traceEventStart(1485045947, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$1485045947.<anonymous> (BackupScreen.kt:201)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$843629478 = ComposableLambdaKt.composableLambdaInstance(843629478, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$843629478$1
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
                ComposerKt.traceEventStart(843629478, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$843629478.<anonymous> (BackupScreen.kt:211)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_imported_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1142500443, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f72lambda$1142500443 = ComposableLambdaKt.composableLambdaInstance(-1142500443, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$-1142500443$1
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
                ComposerKt.traceEventStart(-1142500443, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$-1142500443.<anonymous> (BackupScreen.kt:223)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.backup_close_app, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2104125658, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f74lambda$2104125658 = ComposableLambdaKt.composableLambdaInstance(-2104125658, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt$lambda$-2104125658$1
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
                ComposerKt.traceEventStart(-2104125658, i, -1, "com.wangzan101.mika.backup.ui.ComposableSingletons$BackupScreenKt.lambda$-2104125658.<anonymous> (BackupScreen.kt:226)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1142500443$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6698getLambda$1142500443$app_release() {
        return f72lambda$1142500443;
    }

    /* JADX INFO: renamed from: getLambda$-1663380836$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6699getLambda$1663380836$app_release() {
        return f73lambda$1663380836;
    }

    /* JADX INFO: renamed from: getLambda$-2104125658$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6700getLambda$2104125658$app_release() {
        return f74lambda$2104125658;
    }

    /* JADX INFO: renamed from: getLambda$-321136924$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6701getLambda$321136924$app_release() {
        return f75lambda$321136924;
    }

    /* JADX INFO: renamed from: getLambda$-406695334$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6702getLambda$406695334$app_release() {
        return f76lambda$406695334;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1485045947$app_release() {
        return lambda$1485045947;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1858933659$app_release() {
        return lambda$1858933659;
    }

    public final Function2<Composer, Integer, Unit> getLambda$739845179$app_release() {
        return lambda$739845179;
    }

    public final Function2<Composer, Integer, Unit> getLambda$843629478$app_release() {
        return lambda$843629478;
    }
}
