package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.wangzan101.mika.ui.components.RowsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatPlusSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ChatPlusSheetKt {
    public static final ComposableSingletons$ChatPlusSheetKt INSTANCE = new ComposableSingletons$ChatPlusSheetKt();
    private static Function2<Composer, Integer, Unit> lambda$1494120144 = ComposableLambdaKt.composableLambdaInstance(1494120144, false, new Function2<Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt$lambda$1494120144$1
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
                ComposerKt.traceEventStart(1494120144, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt.lambda$1494120144.<anonymous> (ChatPlusSheet.kt:129)");
            }
            ChatPlusSheetKt.PlusHandle(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });
    private static Function3<RowScope, Composer, Integer, Unit> lambda$345256841 = ComposableLambdaKt.composableLambdaInstance(345256841, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt$lambda$345256841$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope PlusRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PlusRow, "$this$PlusRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(345256841, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt.lambda$345256841.<anonymous> (ChatPlusSheet.kt:173)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1235046733, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f151lambda$1235046733 = ComposableLambdaKt.composableLambdaInstance(-1235046733, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt$lambda$-1235046733$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope PlusRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PlusRow, "$this$PlusRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1235046733, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt.lambda$-1235046733.<anonymous> (ChatPlusSheet.kt:183)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-1198690740, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f150lambda$1198690740 = ComposableLambdaKt.composableLambdaInstance(-1198690740, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt$lambda$-1198690740$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope PlusRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PlusRow, "$this$PlusRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1198690740, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt.lambda$-1198690740.<anonymous> (ChatPlusSheet.kt:375)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda$-2129403773, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f152lambda$2129403773 = ComposableLambdaKt.composableLambdaInstance(-2129403773, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt$lambda$-2129403773$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope PlusRow, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(PlusRow, "$this$PlusRow");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2129403773, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$ChatPlusSheetKt.lambda$-2129403773.<anonymous> (ChatPlusSheet.kt:376)");
            }
            RowsKt.RowChevron(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-1198690740$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7399getLambda$1198690740$app_release() {
        return f150lambda$1198690740;
    }

    /* JADX INFO: renamed from: getLambda$-1235046733$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7400getLambda$1235046733$app_release() {
        return f151lambda$1235046733;
    }

    /* JADX INFO: renamed from: getLambda$-2129403773$app_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m7401getLambda$2129403773$app_release() {
        return f152lambda$2129403773;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1494120144$app_release() {
        return lambda$1494120144;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$345256841$app_release() {
        return lambda$345256841;
    }
}
