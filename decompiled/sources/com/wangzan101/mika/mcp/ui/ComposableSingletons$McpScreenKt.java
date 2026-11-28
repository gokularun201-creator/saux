package com.wangzan101.mika.mcp.ui;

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

/* JADX INFO: compiled from: McpScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$McpScreenKt {
    public static final ComposableSingletons$McpScreenKt INSTANCE = new ComposableSingletons$McpScreenKt();

    /* JADX INFO: renamed from: lambda$-1247682627, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f197lambda$1247682627 = ComposableLambdaKt.composableLambdaInstance(-1247682627, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$-1247682627$1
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
                ComposerKt.traceEventStart(-1247682627, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$-1247682627.<anonymous> (McpScreen.kt:106)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_regenerate_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$733479452 = ComposableLambdaKt.composableLambdaInstance(733479452, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$733479452$1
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
                ComposerKt.traceEventStart(733479452, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$733479452.<anonymous> (McpScreen.kt:107)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_regenerate_body, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-55477794, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f200lambda$55477794 = ComposableLambdaKt.composableLambdaInstance(-55477794, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$-55477794$1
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
                ComposerKt.traceEventStart(-55477794, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$-55477794.<anonymous> (McpScreen.kt:108)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_regenerate_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1925684285 = ComposableLambdaKt.composableLambdaInstance(1925684285, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$1925684285$1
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
                ComposerKt.traceEventStart(1925684285, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$1925684285.<anonymous> (McpScreen.kt:109)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1982818475, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f199lambda$1982818475 = ComposableLambdaKt.composableLambdaInstance(-1982818475, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$-1982818475$1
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
                ComposerKt.traceEventStart(-1982818475, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$-1982818475.<anonymous> (McpScreen.kt:207)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_port_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$531925236 = ComposableLambdaKt.composableLambdaInstance(531925236, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$531925236$1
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
                ComposerKt.traceEventStart(531925236, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$531925236.<anonymous> (McpScreen.kt:217)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_port_custom, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1386389046 = ComposableLambdaKt.composableLambdaInstance(1386389046, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$1386389046$1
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
                ComposerKt.traceEventStart(1386389046, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$1386389046.<anonymous> (McpScreen.kt:228)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_port_apply, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1826769963, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f198lambda$1826769963 = ComposableLambdaKt.composableLambdaInstance(-1826769963, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt$lambda$-1826769963$1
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
                ComposerKt.traceEventStart(-1826769963, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpScreenKt.lambda$-1826769963.<anonymous> (McpScreen.kt:230)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1247682627$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8053getLambda$1247682627$app_release() {
        return f197lambda$1247682627;
    }

    /* JADX INFO: renamed from: getLambda$-1826769963$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8054getLambda$1826769963$app_release() {
        return f198lambda$1826769963;
    }

    /* JADX INFO: renamed from: getLambda$-1982818475$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8055getLambda$1982818475$app_release() {
        return f199lambda$1982818475;
    }

    /* JADX INFO: renamed from: getLambda$-55477794$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8056getLambda$55477794$app_release() {
        return f200lambda$55477794;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1386389046$app_release() {
        return lambda$1386389046;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1925684285$app_release() {
        return lambda$1925684285;
    }

    public final Function2<Composer, Integer, Unit> getLambda$531925236$app_release() {
        return lambda$531925236;
    }

    public final Function2<Composer, Integer, Unit> getLambda$733479452$app_release() {
        return lambda$733479452;
    }
}
