package com.wangzan101.mika.chat.ui;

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
import com.wangzan101.mika.ui.theme.MikaTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerProjects.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$DrawerProjectsKt {
    public static final ComposableSingletons$DrawerProjectsKt INSTANCE = new ComposableSingletons$DrawerProjectsKt();

    /* JADX INFO: renamed from: lambda$-1872545797, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f157lambda$1872545797 = ComposableLambdaKt.composableLambdaInstance(-1872545797, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$-1872545797$1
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
                ComposerKt.traceEventStart(-1872545797, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$-1872545797.<anonymous> (DrawerProjects.kt:147)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_project_name_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1362386200 = ComposableLambdaKt.composableLambdaInstance(1362386200, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$1362386200$1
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
                ComposerKt.traceEventStart(1362386200, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$1362386200.<anonymous> (DrawerProjects.kt:156)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-579792265, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f159lambda$579792265 = ComposableLambdaKt.composableLambdaInstance(-579792265, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$-579792265$1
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
                ComposerKt.traceEventStart(-579792265, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$-579792265.<anonymous> (DrawerProjects.kt:159)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-998873820, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f161lambda$998873820 = ComposableLambdaKt.composableLambdaInstance(-998873820, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$-998873820$1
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
                ComposerKt.traceEventStart(-998873820, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$-998873820.<anonymous> (DrawerProjects.kt:178)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.drawer_project_delete_title, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-665169117, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f160lambda$665169117 = ComposableLambdaKt.composableLambdaInstance(-665169117, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$-665169117$1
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
                ComposerKt.traceEventStart(-665169117, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$-665169117.<anonymous> (DrawerProjects.kt:182)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.confirm_delete, composer, 0), (Modifier) null, MikaTheme.INSTANCE.getColors(composer, 6).getBad(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-472237916, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f158lambda$472237916 = ComposableLambdaKt.composableLambdaInstance(-472237916, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt$lambda$-472237916$1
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
                ComposerKt.traceEventStart(-472237916, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$DrawerProjectsKt.lambda$-472237916.<anonymous> (DrawerProjects.kt:185)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1872545797$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7406getLambda$1872545797$app_release() {
        return f157lambda$1872545797;
    }

    /* JADX INFO: renamed from: getLambda$-472237916$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7407getLambda$472237916$app_release() {
        return f158lambda$472237916;
    }

    /* JADX INFO: renamed from: getLambda$-579792265$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7408getLambda$579792265$app_release() {
        return f159lambda$579792265;
    }

    /* JADX INFO: renamed from: getLambda$-665169117$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7409getLambda$665169117$app_release() {
        return f160lambda$665169117;
    }

    /* JADX INFO: renamed from: getLambda$-998873820$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7410getLambda$998873820$app_release() {
        return f161lambda$998873820;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1362386200$app_release() {
        return lambda$1362386200;
    }
}
