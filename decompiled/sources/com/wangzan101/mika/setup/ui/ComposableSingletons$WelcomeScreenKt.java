package com.wangzan101.mika.setup.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WelcomeScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$WelcomeScreenKt {
    public static final ComposableSingletons$WelcomeScreenKt INSTANCE = new ComposableSingletons$WelcomeScreenKt();
    private static Function3<ColumnScope, Composer, Integer, Unit> lambda$731565551 = ComposableLambdaKt.composableLambdaInstance(731565551, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.wangzan101.mika.setup.ui.ComposableSingletons$WelcomeScreenKt$lambda$731565551$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope GroupCard, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(GroupCard, "$this$GroupCard");
            if ((i & 17) == 16 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(731565551, i, -1, "com.wangzan101.mika.setup.ui.ComposableSingletons$WelcomeScreenKt.lambda$731565551.<anonymous> (WelcomeScreen.kt:64)");
            }
            int i2 = 0;
            for (Object obj : WelcomeCopy.INSTANCE.getFEATURES()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                WelcomeCopy.Item item = (WelcomeCopy.Item) obj;
                WelcomeScreenKt.Feature(item.getIcon(), item.getTitle(), item.getBody(), i2 == 0, composer, 0);
                i2 = i3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    public final Function3<ColumnScope, Composer, Integer, Unit> getLambda$731565551$app_release() {
        return lambda$731565551;
    }
}
