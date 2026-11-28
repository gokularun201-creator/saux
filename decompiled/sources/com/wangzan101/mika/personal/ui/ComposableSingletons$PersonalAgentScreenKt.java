package com.wangzan101.mika.personal.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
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
import androidx.compose.ui.unit.Dp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.theme.MikaType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$PersonalAgentScreenKt {
    public static final ComposableSingletons$PersonalAgentScreenKt INSTANCE = new ComposableSingletons$PersonalAgentScreenKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1553427120 = ComposableLambdaKt.composableLambdaInstance(1553427120, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$1553427120$1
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
                ComposerKt.traceEventStart(1553427120, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$1553427120.<anonymous> (PersonalAgentScreen.kt:210)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_view_model, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-57302375, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f211lambda$57302375 = ComposableLambdaKt.composableLambdaInstance(-57302375, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$-57302375$1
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
                ComposerKt.traceEventStart(-57302375, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$-57302375.<anonymous> (PersonalAgentScreen.kt:238)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_view_task, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MikaType.INSTANCE.getHint(), composer, 0, 1572864, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1245059838 = ComposableLambdaKt.composableLambdaInstance(1245059838, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$1245059838$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Composer composer, Integer num) {
            invoke(lazyItemScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(LazyItemScope item, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1245059838, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$1245059838.<anonymous> (PersonalAgentScreen.kt:241)");
            }
            SpacerKt.Spacer(SizeKt.m714height3ABfNKs(Modifier.INSTANCE, Dp.m6302constructorimpl(4)), composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2001031610 = ComposableLambdaKt.composableLambdaInstance(2001031610, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$2001031610$1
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
                ComposerKt.traceEventStart(2001031610, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$2001031610.<anonymous> (PersonalAgentScreen.kt:245)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_latest, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$195612911 = ComposableLambdaKt.composableLambdaInstance(195612911, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$195612911$1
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
                ComposerKt.traceEventStart(195612911, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$195612911.<anonymous> (PersonalAgentScreen.kt:294)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_ok, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$752432164 = ComposableLambdaKt.composableLambdaInstance(752432164, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt$lambda$752432164$1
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
                ComposerKt.traceEventStart(752432164, i, -1, "com.wangzan101.mika.personal.ui.ComposableSingletons$PersonalAgentScreenKt.lambda$752432164.<anonymous> (PersonalAgentScreen.kt:637)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.personal_view_replay, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-57302375$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8141getLambda$57302375$app_release() {
        return f211lambda$57302375;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1245059838$app_release() {
        return lambda$1245059838;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1553427120$app_release() {
        return lambda$1553427120;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$195612911$app_release() {
        return lambda$195612911;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2001031610$app_release() {
        return lambda$2001031610;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$752432164$app_release() {
        return lambda$752432164;
    }
}
