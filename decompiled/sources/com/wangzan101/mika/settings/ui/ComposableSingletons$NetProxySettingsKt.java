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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetProxySettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$NetProxySettingsKt {
    public static final ComposableSingletons$NetProxySettingsKt INSTANCE = new ComposableSingletons$NetProxySettingsKt();

    /* JADX INFO: renamed from: lambda$-1630113182, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f269lambda$1630113182 = ComposableLambdaKt.composableLambdaInstance(-1630113182, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt$lambda$-1630113182$1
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
                ComposerKt.traceEventStart(-1630113182, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt.lambda$-1630113182.<anonymous> (NetProxySettings.kt:62)");
            }
            TextKt.m2375Text4IGK_g(NetProxyCopy.INSTANCE.getTITLE(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-389097790, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f271lambda$389097790 = ComposableLambdaKt.composableLambdaInstance(-389097790, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt$lambda$-389097790$1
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
                ComposerKt.traceEventStart(-389097790, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt.lambda$-389097790.<anonymous> (NetProxySettings.kt:68)");
            }
            TextKt.m2375Text4IGK_g("http://127.0.0.1:7890", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$285742561 = ComposableLambdaKt.composableLambdaInstance(285742561, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt$lambda$285742561$1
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
                ComposerKt.traceEventStart(285742561, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt.lambda$285742561.<anonymous> (NetProxySettings.kt:73)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-188283422, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f270lambda$188283422 = ComposableLambdaKt.composableLambdaInstance(-188283422, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt$lambda$-188283422$1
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
                ComposerKt.traceEventStart(-188283422, i, -1, "com.wangzan101.mika.settings.ui.ComposableSingletons$NetProxySettingsKt.lambda$-188283422.<anonymous> (NetProxySettings.kt:74)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1630113182$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8468getLambda$1630113182$app_release() {
        return f269lambda$1630113182;
    }

    /* JADX INFO: renamed from: getLambda$-188283422$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8469getLambda$188283422$app_release() {
        return f270lambda$188283422;
    }

    /* JADX INFO: renamed from: getLambda$-389097790$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8470getLambda$389097790$app_release() {
        return f271lambda$389097790;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$285742561$app_release() {
        return lambda$285742561;
    }
}
