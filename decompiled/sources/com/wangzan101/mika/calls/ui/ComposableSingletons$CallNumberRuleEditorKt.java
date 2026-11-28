package com.wangzan101.mika.calls.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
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
import com.wangzan101.mika.ui.components.PagePartsKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallNumberRuleEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallNumberRuleEditorKt {
    public static final ComposableSingletons$CallNumberRuleEditorKt INSTANCE = new ComposableSingletons$CallNumberRuleEditorKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1903179194 = ComposableLambdaKt.composableLambdaInstance(1903179194, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$1903179194$1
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
                ComposerKt.traceEventStart(1903179194, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$1903179194.<anonymous> (CallNumberRuleEditor.kt:85)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1230899686 = ComposableLambdaKt.composableLambdaInstance(1230899686, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$1230899686$1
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
                ComposerKt.traceEventStart(1230899686, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$1230899686.<anonymous> (CallNumberRuleEditor.kt:90)");
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_bypass_note, composer, 0), null, 0L, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-998816521, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f121lambda$998816521 = ComposableLambdaKt.composableLambdaInstance(-998816521, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$-998816521$1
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
                ComposerKt.traceEventStart(-998816521, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$-998816521.<anonymous> (CallNumberRuleEditor.kt:113)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_type_accessibility, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1057344274 = ComposableLambdaKt.composableLambdaInstance(1057344274, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$1057344274$1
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
                ComposerKt.traceEventStart(1057344274, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$1057344274.<anonymous> (CallNumberRuleEditor.kt:155)");
            }
            RowsKt.m9157FooterNoteFNF3uiM(StringResources_androidKt.stringResource(R.string.calls_allowlist_invalid, new Object[]{100}, composer, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getError(), composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-619910351, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f119lambda$619910351 = ComposableLambdaKt.composableLambdaInstance(-619910351, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$-619910351$1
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
                ComposerKt.traceEventStart(-619910351, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$-619910351.<anonymous> (CallNumberRuleEditor.kt:161)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_number, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$366757508 = ComposableLambdaKt.composableLambdaInstance(366757508, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$366757508$1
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
                ComposerKt.traceEventStart(366757508, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$366757508.<anonymous> (CallNumberRuleEditor.kt:162)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_allowlist_hint, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1769151073, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f118lambda$1769151073 = ComposableLambdaKt.composableLambdaInstance(-1769151073, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$-1769151073$1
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
                ComposerKt.traceEventStart(-1769151073, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$-1769151073.<anonymous> (CallNumberRuleEditor.kt:167)");
            }
            ProgressIndicatorKt.m2058LinearProgressIndicatorrIrjwxo(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, composer, 6, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-638921689, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f120lambda$638921689 = ComposableLambdaKt.composableLambdaInstance(-638921689, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt$lambda$-638921689$1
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
                ComposerKt.traceEventStart(-638921689, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallNumberRuleEditorKt.lambda$-638921689.<anonymous> (CallNumberRuleEditor.kt:186)");
            }
            PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.browser_find_no_matches, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1769151073$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m6978getLambda$1769151073$app_release() {
        return f118lambda$1769151073;
    }

    /* JADX INFO: renamed from: getLambda$-619910351$app_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6979getLambda$619910351$app_release() {
        return f119lambda$619910351;
    }

    /* JADX INFO: renamed from: getLambda$-638921689$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m6980getLambda$638921689$app_release() {
        return f120lambda$638921689;
    }

    /* JADX INFO: renamed from: getLambda$-998816521$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6981getLambda$998816521$app_release() {
        return f121lambda$998816521;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1057344274$app_release() {
        return lambda$1057344274;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1230899686$app_release() {
        return lambda$1230899686;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1903179194$app_release() {
        return lambda$1903179194;
    }

    public final Function2<Composer, Integer, Unit> getLambda$366757508$app_release() {
        return lambda$366757508;
    }
}
