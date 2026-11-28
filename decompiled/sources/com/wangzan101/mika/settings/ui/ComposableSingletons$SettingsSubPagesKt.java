package com.wangzan101.mika.settings.ui;

import androidx.compose.foundation.layout.ColumnScope;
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
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsSubPages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SettingsSubPagesKt {
    public static final ComposableSingletons$SettingsSubPagesKt INSTANCE = new ComposableSingletons$SettingsSubPagesKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$952203095 = ComposableLambdaKt.composableLambdaInstance(952203095, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$952203095$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope PageScaffold, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PageScaffold, "$this$PageScaffold");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952203095, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$952203095.<anonymous> (SettingsSubPages.kt:54)");
            }
            AdvancedSectionKt.AdvancedSettings(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$115334042 = ComposableLambdaKt.composableLambdaInstance(115334042, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$115334042$1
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
                ComposerKt.traceEventStart(115334042, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$115334042.<anonymous> (SettingsSubPages.kt:77)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.routes_clear_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1454097465 = ComposableLambdaKt.composableLambdaInstance(1454097465, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$1454097465$1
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
                ComposerKt.traceEventStart(1454097465, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$1454097465.<anonymous> (SettingsSubPages.kt:78)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.routes_clear_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1240698747 = ComposableLambdaKt.composableLambdaInstance(1240698747, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$1240698747$1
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
                ComposerKt.traceEventStart(1240698747, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$1240698747.<anonymous> (SettingsSubPages.kt:79)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.clear, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1715505126, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f311lambda$1715505126 = ComposableLambdaKt.composableLambdaInstance(-1715505126, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$-1715505126$1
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
                ComposerKt.traceEventStart(-1715505126, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$-1715505126.<anonymous> (SettingsSubPages.kt:80)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1511404693, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f310lambda$1511404693 = ComposableLambdaKt.composableLambdaInstance(-1511404693, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt$lambda$-1511404693$1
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
                ComposerKt.traceEventStart(-1511404693, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$SettingsSubPagesKt.lambda$-1511404693.<anonymous> (SettingsSubPages.kt:94)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1511404693$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8509getLambda$1511404693$app_release() {
        return f310lambda$1511404693;
    }

    /* JADX INFO: renamed from: getLambda$-1715505126$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8510getLambda$1715505126$app_release() {
        return f311lambda$1715505126;
    }

    public final Function2<Composer, Integer, Unit> getLambda$115334042$app_release() {
        return lambda$115334042;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1240698747$app_release() {
        return lambda$1240698747;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1454097465$app_release() {
        return lambda$1454097465;
    }

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$952203095$app_release() {
        return lambda$952203095;
    }
}
