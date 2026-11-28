package com.wangzan101.mika.skills.ui;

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

/* JADX INFO: compiled from: SkillsSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SkillsSectionKt {
    public static final ComposableSingletons$SkillsSectionKt INSTANCE = new ComposableSingletons$SkillsSectionKt();

    /* JADX INFO: renamed from: lambda$-258979585, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f354lambda$258979585 = ComposableLambdaKt.composableLambdaInstance(-258979585, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$-258979585$1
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
                ComposerKt.traceEventStart(-258979585, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$-258979585.<anonymous> (SkillsSection.kt:106)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1754812696, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f352lambda$1754812696 = ComposableLambdaKt.composableLambdaInstance(-1754812696, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$-1754812696$1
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
                ComposerKt.traceEventStart(-1754812696, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$-1754812696.<anonymous> (SkillsSection.kt:109)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$83425899 = ComposableLambdaKt.composableLambdaInstance(83425899, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$83425899$1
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
                ComposerKt.traceEventStart(83425899, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$83425899.<anonymous> (SkillsSection.kt:143)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_import, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1348901718, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f351lambda$1348901718 = ComposableLambdaKt.composableLambdaInstance(-1348901718, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$-1348901718$1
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
                ComposerKt.traceEventStart(-1348901718, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$-1348901718.<anonymous> (SkillsSection.kt:155)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_import_confirm, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-625611285, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f355lambda$625611285 = ComposableLambdaKt.composableLambdaInstance(-625611285, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$-625611285$1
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
                ComposerKt.traceEventStart(-625611285, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$-625611285.<anonymous> (SkillsSection.kt:158)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$153312536 = ComposableLambdaKt.composableLambdaInstance(153312536, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$153312536$1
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
                ComposerKt.traceEventStart(153312536, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$153312536.<anonymous> (SkillsSection.kt:166)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_edit_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1200819513 = ComposableLambdaKt.composableLambdaInstance(1200819513, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$1200819513$1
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
                ComposerKt.traceEventStart(1200819513, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$1200819513.<anonymous> (SkillsSection.kt:168)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.skills_accept_try, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1944315496, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f353lambda$1944315496 = ComposableLambdaKt.composableLambdaInstance(-1944315496, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt$lambda$-1944315496$1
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
                ComposerKt.traceEventStart(-1944315496, i, -1, "com.wangzan101.mika.skills.ui.ComposableSingletons$SkillsSectionKt.lambda$-1944315496.<anonymous> (SkillsSection.kt:169)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1348901718$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8826getLambda$1348901718$app_release() {
        return f351lambda$1348901718;
    }

    /* JADX INFO: renamed from: getLambda$-1754812696$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8827getLambda$1754812696$app_release() {
        return f352lambda$1754812696;
    }

    /* JADX INFO: renamed from: getLambda$-1944315496$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8828getLambda$1944315496$app_release() {
        return f353lambda$1944315496;
    }

    /* JADX INFO: renamed from: getLambda$-258979585$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8829getLambda$258979585$app_release() {
        return f354lambda$258979585;
    }

    /* JADX INFO: renamed from: getLambda$-625611285$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8830getLambda$625611285$app_release() {
        return f355lambda$625611285;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1200819513$app_release() {
        return lambda$1200819513;
    }

    public final Function2<Composer, Integer, Unit> getLambda$153312536$app_release() {
        return lambda$153312536;
    }

    public final Function2<Composer, Integer, Unit> getLambda$83425899$app_release() {
        return lambda$83425899;
    }
}
