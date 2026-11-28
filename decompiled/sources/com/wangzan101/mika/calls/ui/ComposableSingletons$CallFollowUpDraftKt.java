package com.wangzan101.mika.calls.ui;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallFollowUpDraft.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$CallFollowUpDraftKt {
    public static final ComposableSingletons$CallFollowUpDraftKt INSTANCE = new ComposableSingletons$CallFollowUpDraftKt();

    /* JADX INFO: renamed from: lambda$-1829124928, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f99lambda$1829124928 = ComposableLambdaKt.composableLambdaInstance(-1829124928, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt$lambda$-1829124928$1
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
                ComposerKt.traceEventStart(-1829124928, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt.lambda$-1829124928.<anonymous> (CallFollowUpDraft.kt:47)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_draft_edit, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1050347622 = ComposableLambdaKt.composableLambdaInstance(1050347622, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt$lambda$1050347622$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope OutlinedButton, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1050347622, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt.lambda$1050347622.<anonymous> (CallFollowUpDraft.kt:53)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_draft_copy, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-181182634, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f98lambda$181182634 = ComposableLambdaKt.composableLambdaInstance(-181182634, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt$lambda$-181182634$1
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
                ComposerKt.traceEventStart(-181182634, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt.lambda$-181182634.<anonymous> (CallFollowUpDraft.kt:57)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_draft_create, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$1234957610 = ComposableLambdaKt.composableLambdaInstance(1234957610, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt$lambda$1234957610$1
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
                ComposerKt.traceEventStart(1234957610, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt.lambda$1234957610.<anonymous> (CallFollowUpDraft.kt:82)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_save, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1128884052, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f97lambda$1128884052 = ComposableLambdaKt.composableLambdaInstance(-1128884052, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt$lambda$-1128884052$1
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
                ComposerKt.traceEventStart(-1128884052, i, -1, "com.wangzan101.mika.calls.ui.ComposableSingletons$CallFollowUpDraftKt.lambda$-1128884052.<anonymous> (CallFollowUpDraft.kt:84)");
            }
            TextKt.m2375Text4IGK_g(StringResources_androidKt.stringResource(R.string.calls_cancel, composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1128884052$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6957getLambda$1128884052$app_release() {
        return f97lambda$1128884052;
    }

    /* JADX INFO: renamed from: getLambda$-181182634$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6958getLambda$181182634$app_release() {
        return f98lambda$181182634;
    }

    /* JADX INFO: renamed from: getLambda$-1829124928$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6959getLambda$1829124928$app_release() {
        return f99lambda$1829124928;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1050347622$app_release() {
        return lambda$1050347622;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$1234957610$app_release() {
        return lambda$1234957610;
    }
}
