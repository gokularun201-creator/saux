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
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: McpCustomServerScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$McpCustomServerScreenKt {
    public static final ComposableSingletons$McpCustomServerScreenKt INSTANCE = new ComposableSingletons$McpCustomServerScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1777113713 = ComposableLambdaKt.composableLambdaInstance(1777113713, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$1777113713$1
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
                ComposerKt.traceEventStart(1777113713, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$1777113713.<anonymous> (McpCustomServerScreen.kt:138)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-174316554, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f194lambda$174316554 = ComposableLambdaKt.composableLambdaInstance(-174316554, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$-174316554$1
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
                ComposerKt.traceEventStart(-174316554, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$-174316554.<anonymous> (McpCustomServerScreen.kt:147)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_command, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1049502643, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f192lambda$1049502643 = ComposableLambdaKt.composableLambdaInstance(-1049502643, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$-1049502643$1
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
                ComposerKt.traceEventStart(-1049502643, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$-1049502643.<anonymous> (McpCustomServerScreen.kt:152)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_url, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-719974190, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f195lambda$719974190 = ComposableLambdaKt.composableLambdaInstance(-719974190, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$-719974190$1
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
                ComposerKt.traceEventStart(-719974190, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$-719974190.<anonymous> (McpCustomServerScreen.kt:156)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_token, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1444802225 = ComposableLambdaKt.composableLambdaInstance(1444802225, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$1444802225$1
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
                ComposerKt.traceEventStart(1444802225, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$1444802225.<anonymous> (McpCustomServerScreen.kt:172)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_custom_header_name, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1502971682, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f193lambda$1502971682 = ComposableLambdaKt.composableLambdaInstance(-1502971682, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$-1502971682$1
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
                ComposerKt.traceEventStart(-1502971682, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$-1502971682.<anonymous> (McpCustomServerScreen.kt:175)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_delete, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-770550763, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f196lambda$770550763 = ComposableLambdaKt.composableLambdaInstance(-770550763, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$-770550763$1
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
                ComposerKt.traceEventStart(-770550763, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$-770550763.<anonymous> (McpCustomServerScreen.kt:179)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_custom_header_value, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$675769257 = ComposableLambdaKt.composableLambdaInstance(675769257, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$675769257$1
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
                ComposerKt.traceEventStart(675769257, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$675769257.<anonymous> (McpCustomServerScreen.kt:193)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.mcp_servers_allowlist, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1870002325 = ComposableLambdaKt.composableLambdaInstance(1870002325, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt$lambda$1870002325$1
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
                ComposerKt.traceEventStart(1870002325, i, -1, "com.wangzan101.mika.mcp.ui.ComposableSingletons$McpCustomServerScreenKt.lambda$1870002325.<anonymous> (McpCustomServerScreen.kt:200)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1049502643$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8048getLambda$1049502643$app_release() {
        return f192lambda$1049502643;
    }

    /* JADX INFO: renamed from: getLambda$-1502971682$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8049getLambda$1502971682$app_release() {
        return f193lambda$1502971682;
    }

    /* JADX INFO: renamed from: getLambda$-174316554$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8050getLambda$174316554$app_release() {
        return f194lambda$174316554;
    }

    /* JADX INFO: renamed from: getLambda$-719974190$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8051getLambda$719974190$app_release() {
        return f195lambda$719974190;
    }

    /* JADX INFO: renamed from: getLambda$-770550763$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8052getLambda$770550763$app_release() {
        return f196lambda$770550763;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1444802225$app_release() {
        return lambda$1444802225;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1777113713$app_release() {
        return lambda$1777113713;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1870002325$app_release() {
        return lambda$1870002325;
    }

    public final Function2<Composer, Integer, Unit> getLambda$675769257$app_release() {
        return lambda$675769257;
    }
}
