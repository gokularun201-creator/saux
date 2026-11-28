package com.wangzan101.mika.task.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.chat.SavedChecklist;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SavedChecklistsScreenKt$SavedChecklistsScreen$6$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<SavedChecklist> $deleting$delegate;

    SavedChecklistsScreenKt$SavedChecklistsScreen$6$4(MutableState<SavedChecklist> mutableState, MutableState<Boolean> mutableState2) {
        this.$deleting$delegate = mutableState;
        this.$busy$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState mutableState) {
        SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$16(mutableState, null);
        return Unit.INSTANCE;
    }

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
            ComposerKt.traceEventStart(1728496467, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:132)");
        }
        composer.startReplaceGroup(5004770);
        final MutableState<SavedChecklist> mutableState = this.$deleting$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$6$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SavedChecklistsScreenKt$SavedChecklistsScreen$6$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, null, !SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$54$lambda$49(this.$busy$delegate), null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.m8943getLambda$247405488$app_release(), composer, 805306374, 506);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
