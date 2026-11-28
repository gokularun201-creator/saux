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
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnvVarSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$EnvVarSettingsKt {
    public static final ComposableSingletons$EnvVarSettingsKt INSTANCE = new ComposableSingletons$EnvVarSettingsKt();

    /* JADX INFO: renamed from: lambda$-132677588, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f262lambda$132677588 = ComposableLambdaKt.composableLambdaInstance(-132677588, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$-132677588$1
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
                ComposerKt.traceEventStart(-132677588, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$-132677588.<anonymous> (EnvVarSettings.kt:53)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$65534083 = ComposableLambdaKt.composableLambdaInstance(65534083, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$65534083$1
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
                ComposerKt.traceEventStart(65534083, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$65534083.<anonymous> (EnvVarSettings.kt:61)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_vars_add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1777904222, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f264lambda$1777904222 = ComposableLambdaKt.composableLambdaInstance(-1777904222, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$-1777904222$1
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
                ComposerKt.traceEventStart(-1777904222, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$-1777904222.<anonymous> (EnvVarSettings.kt:66)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_vars_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1843868533, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f265lambda$1843868533 = ComposableLambdaKt.composableLambdaInstance(-1843868533, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$-1843868533$1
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
                ComposerKt.traceEventStart(-1843868533, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$-1843868533.<anonymous> (EnvVarSettings.kt:71)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_vars_value, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1816974308 = ComposableLambdaKt.composableLambdaInstance(1816974308, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$1816974308$1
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
                ComposerKt.traceEventStart(1816974308, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$1816974308.<anonymous> (EnvVarSettings.kt:78)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.env_vars_add, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1398450941, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f263lambda$1398450941 = ComposableLambdaKt.composableLambdaInstance(-1398450941, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt$lambda$-1398450941$1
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
                ComposerKt.traceEventStart(-1398450941, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$EnvVarSettingsKt.lambda$-1398450941.<anonymous> (EnvVarSettings.kt:81)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-132677588$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8461getLambda$132677588$app_release() {
        return f262lambda$132677588;
    }

    /* JADX INFO: renamed from: getLambda$-1398450941$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8462getLambda$1398450941$app_release() {
        return f263lambda$1398450941;
    }

    /* JADX INFO: renamed from: getLambda$-1777904222$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8463getLambda$1777904222$app_release() {
        return f264lambda$1777904222;
    }

    /* JADX INFO: renamed from: getLambda$-1843868533$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8464getLambda$1843868533$app_release() {
        return f265lambda$1843868533;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1816974308$app_release() {
        return lambda$1816974308;
    }

    public final Function2<Composer, Integer, Unit> getLambda$65534083$app_release() {
        return lambda$65534083;
    }
}
