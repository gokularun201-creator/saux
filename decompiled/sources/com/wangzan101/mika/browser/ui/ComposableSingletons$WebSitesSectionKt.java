package com.wangzan101.mika.browser.ui;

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
import com.wangzan101.mika.ui.components.RowsKt;
import com.wangzan101.mika.ui.components.ValueTone;
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebSitesSection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WebSitesSectionKt {
    public static final ComposableSingletons$WebSitesSectionKt INSTANCE = new ComposableSingletons$WebSitesSectionKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$66254484 = ComposableLambdaKt.composableLambdaInstance(66254484, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$66254484$1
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
                ComposerKt.traceEventStart(66254484, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$66254484.<anonymous> (WebSitesSection.kt:68)");
            }
            RowsKt.RowValue(UiTextKt.tr(R.string.web_manage, new Object[0]), ValueTone.Link, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-227979754, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f93lambda$227979754 = ComposableLambdaKt.composableLambdaInstance(-227979754, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$-227979754$1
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
                ComposerKt.traceEventStart(-227979754, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$-227979754.<anonymous> (WebSitesSection.kt:88)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.web_open_login, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1435736941 = ComposableLambdaKt.composableLambdaInstance(1435736941, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$1435736941$1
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
                ComposerKt.traceEventStart(1435736941, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$1435736941.<anonymous> (WebSitesSection.kt:98)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1961964729 = ComposableLambdaKt.composableLambdaInstance(1961964729, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$1961964729$1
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
                ComposerKt.traceEventStart(1961964729, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$1961964729.<anonymous> (WebSitesSection.kt:105)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.web_logout_all_q, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$513957882 = ComposableLambdaKt.composableLambdaInstance(513957882, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$513957882$1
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
                ComposerKt.traceEventStart(513957882, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$513957882.<anonymous> (WebSitesSection.kt:106)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.web_logout_all_body, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1806435080, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f92lambda$1806435080 = ComposableLambdaKt.composableLambdaInstance(-1806435080, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$-1806435080$1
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
                ComposerKt.traceEventStart(-1806435080, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$-1806435080.<anonymous> (WebSitesSection.kt:109)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.web_logout_all, new Object[0]), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1040525369 = ComposableLambdaKt.composableLambdaInstance(1040525369, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt$lambda$1040525369$1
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
                ComposerKt.traceEventStart(1040525369, i, -1, "com.wangzan101.mika.browser.ui.ComposableSingletons$WebSitesSectionKt.lambda$1040525369.<anonymous> (WebSitesSection.kt:112)");
            }
            TextKt.m2375Text4IGK_g(UiTextKt.tr(R.string.cancel, new Object[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1806435080$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6807getLambda$1806435080$app_release() {
        return f92lambda$1806435080;
    }

    /* JADX INFO: renamed from: getLambda$-227979754$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6808getLambda$227979754$app_release() {
        return f93lambda$227979754;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1040525369$app_release() {
        return lambda$1040525369;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1435736941$app_release() {
        return lambda$1435736941;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1961964729$app_release() {
        return lambda$1961964729;
    }

    public final Function2<Composer, Integer, Unit> getLambda$513957882$app_release() {
        return lambda$513957882;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$66254484$app_release() {
        return lambda$66254484;
    }
}
