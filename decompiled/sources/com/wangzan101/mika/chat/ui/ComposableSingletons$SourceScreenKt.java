package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.ui.components.PagePartsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SourceScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SourceScreenKt {
    public static final ComposableSingletons$SourceScreenKt INSTANCE = new ComposableSingletons$SourceScreenKt();

    /* JADX INFO: renamed from: lambda$-990204681, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f166lambda$990204681 = ComposableLambdaKt.composableLambdaInstance(-990204681, false, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.chat.ui.ComposableSingletons$SourceScreenKt$lambda$-990204681$1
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
                ComposerKt.traceEventStart(-990204681, i, -1, "com.wangzan101.mika.chat.ui.ComposableSingletons$SourceScreenKt.lambda$-990204681.<anonymous> (SourceScreen.kt:90)");
            }
            PagePartsKt.EmptyNote(StringResources_androidKt.stringResource(R.string.source_none, composer, 0), null, composer, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda$-990204681$app_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m7415getLambda$990204681$app_release() {
        return f166lambda$990204681;
    }
}
