package com.wangzan101.mika.chat.ui;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.wangzan101.mika.settings.RecommendedTask;
import com.wangzan101.mika.ui.theme.MikaIcons;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatPlusSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatPlusSheetKt$PlusReusePage$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<RecommendedTask, Unit> $onPick;
    final /* synthetic */ List<RecommendedTask> $tasks;

    /* JADX WARN: Multi-variable type inference failed */
    ChatPlusSheetKt$PlusReusePage$1$2(List<RecommendedTask> list, Function1<? super RecommendedTask, Unit> function1) {
        this.$tasks = list;
        this.$onPick = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, RecommendedTask recommendedTask) {
        function1.invoke(recommendedTask);
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope MikaCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MikaCard, "$this$MikaCard");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1097321559, i, -1, "com.wangzan101.mika.chat.ui.PlusReusePage.<anonymous>.<anonymous> (ChatPlusSheet.kt:388)");
        }
        List<RecommendedTask> list = this.$tasks;
        final Function1<RecommendedTask, Unit> function1 = this.$onPick;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final RecommendedTask recommendedTask = (RecommendedTask) obj;
            ImageVector star = MikaIcons.INSTANCE.getStar();
            String title = recommendedTask.getTitle();
            String prompt = recommendedTask.getPrompt();
            boolean z = i2 == 0;
            composer.startReplaceGroup(-1633490746);
            boolean zChanged = composer.changed(function1) | composer.changed(recommendedTask);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.ChatPlusSheetKt$PlusReusePage$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatPlusSheetKt$PlusReusePage$1$2.invoke$lambda$2$lambda$1$lambda$0(function1, recommendedTask);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            ChatPlusSheetKt.PlusRow(star, title, prompt, z, (Function0) objRememberedValue, null, null, composer, 6, 96);
            i2 = i3;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
