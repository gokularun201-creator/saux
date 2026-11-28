package com.wangzan101.mika.task.ui;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.wangzan101.mika.chat.ChecklistError;
import com.wangzan101.mika.chat.SavedChecklist;
import com.wangzan101.mika.chat.SavedChecklistStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SavedChecklistsScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SavedChecklistsScreenKt$SavedChecklistsScreen$6$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $busy$delegate;
    final /* synthetic */ MutableState<SavedChecklist> $deleting$delegate;
    final /* synthetic */ MutableState<ChecklistError> $error$delegate;
    final /* synthetic */ SavedChecklist $item;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $selectedId$delegate;
    final /* synthetic */ SavedChecklistStore $store;

    SavedChecklistsScreenKt$SavedChecklistsScreen$6$3(CoroutineScope coroutineScope, SavedChecklistStore savedChecklistStore, SavedChecklist savedChecklist, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<SavedChecklist> mutableState3, MutableState<ChecklistError> mutableState4) {
        this.$scope = coroutineScope;
        this.$store = savedChecklistStore;
        this.$item = savedChecklist;
        this.$selectedId$delegate = mutableState;
        this.$busy$delegate = mutableState2;
        this.$deleting$delegate = mutableState3;
        this.$error$delegate = mutableState4;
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
            ComposerKt.traceEventStart(175409106, i, -1, "com.wangzan101.mika.task.ui.SavedChecklistsScreen.<anonymous>.<anonymous> (SavedChecklistsScreen.kt:124)");
        }
        boolean z = !SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$54$lambda$49(this.$busy$delegate);
        Modifier modifierTestTag = TestTagKt.testTag(Modifier.INSTANCE, "checklist-delete");
        composer.startReplaceGroup(-1224400529);
        boolean zChangedInstance = composer.changedInstance(this.$scope) | composer.changedInstance(this.$store) | composer.changedInstance(this.$item) | composer.changed(this.$selectedId$delegate);
        final CoroutineScope coroutineScope = this.$scope;
        final MutableState<Boolean> mutableState = this.$busy$delegate;
        final SavedChecklistStore savedChecklistStore = this.$store;
        final SavedChecklist savedChecklist = this.$item;
        final MutableState<SavedChecklist> mutableState2 = this.$deleting$delegate;
        final MutableState<String> mutableState3 = this.$selectedId$delegate;
        final MutableState<ChecklistError> mutableState4 = this.$error$delegate;
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.wangzan101.mika.task.ui.SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SavedChecklistsScreenKt$SavedChecklistsScreen$6$3.invoke$lambda$1$lambda$0(coroutineScope, mutableState, savedChecklistStore, savedChecklist, mutableState2, mutableState3, mutableState4);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceGroup();
        ButtonKt.TextButton((Function0) objRememberedValue, modifierTestTag, z, null, null, null, null, null, null, ComposableSingletons$SavedChecklistsScreenKt.INSTANCE.m8942getLambda$1800492849$app_release(), composer, 805306416, TarConstants.SPARSELEN_GNU_SPARSE);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope coroutineScope, MutableState mutableState, SavedChecklistStore savedChecklistStore, SavedChecklist savedChecklist, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        SavedChecklistsScreenKt.SavedChecklistsScreen$lambda$54$lambda$50(mutableState, true);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SavedChecklistsScreenKt$SavedChecklistsScreen$6$3$1$1$1(savedChecklistStore, savedChecklist, mutableState, mutableState2, mutableState3, mutableState4, null), 3, null);
        return Unit.INSTANCE;
    }
}
