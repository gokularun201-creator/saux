package com.wangzan101.mika.chat.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.wangzan101.mika.R;
import com.wangzan101.mika.core.learn.memory.MemoryNote;
import com.wangzan101.mika.memory.ui.MemoryScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LearningNotes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class LearningNotesKt$learningNotes$1$1$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MemoryNote $n;
    final /* synthetic */ String $runId;
    final /* synthetic */ ChatViewModel $vm;

    LearningNotesKt$learningNotes$1$1$1$1(MemoryNote memoryNote, ChatViewModel chatViewModel, String str) {
        this.$n = memoryNote;
        this.$vm = chatViewModel;
        this.$runId = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel chatViewModel, String str, MemoryNote memoryNote) {
        chatViewModel.approveNote(str, memoryNote);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(ChatViewModel chatViewModel, String str, MemoryNote memoryNote) {
        chatViewModel.rejectNote(str, memoryNote);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(ChatViewModel chatViewModel, String str, MemoryNote memoryNote) {
        chatViewModel.undoNote(str, memoryNote);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-702876086, i, -1, "com.wangzan101.mika.chat.ui.learningNotes.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LearningNotes.kt:27)");
        }
        if (this.$n.getPendingId() != null) {
            composer.startReplaceGroup(-1415856983);
            String strStringResource = StringResources_androidKt.stringResource(R.string.ok_yes, composer, 0);
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance = composer.changedInstance(this.$vm) | composer.changed(this.$runId) | composer.changedInstance(this.$n);
            final ChatViewModel chatViewModel = this.$vm;
            final String str = this.$runId;
            final MemoryNote memoryNote = this.$n;
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.wangzan101.mika.chat.ui.LearningNotesKt$learningNotes$1$1$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LearningNotesKt$learningNotes$1$1$1$1.invoke$lambda$1$lambda$0(chatViewModel, str, memoryNote);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceGroup();
            MemoryScreenKt.Link(strStringResource, (Function0) objRememberedValue, composer, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.no_thanks, composer, 0);
            composer.startReplaceGroup(-1746271574);
            boolean zChangedInstance2 = composer.changedInstance(this.$vm) | composer.changed(this.$runId) | composer.changedInstance(this.$n);
            final ChatViewModel chatViewModel2 = this.$vm;
            final String str2 = this.$runId;
            final MemoryNote memoryNote2 = this.$n;
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.wangzan101.mika.chat.ui.LearningNotesKt$learningNotes$1$1$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LearningNotesKt$learningNotes$1$1$1$1.invoke$lambda$3$lambda$2(chatViewModel2, str2, memoryNote2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceGroup();
            MemoryScreenKt.Link(strStringResource2, (Function0) objRememberedValue2, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (this.$n.getUndoToken() != null) {
                composer.startReplaceGroup(-1154043993);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.undo, composer, 0);
                composer.startReplaceGroup(-1746271574);
                boolean zChangedInstance3 = composer.changedInstance(this.$vm) | composer.changed(this.$runId) | composer.changedInstance(this.$n);
                final ChatViewModel chatViewModel3 = this.$vm;
                final String str3 = this.$runId;
                final MemoryNote memoryNote3 = this.$n;
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.wangzan101.mika.chat.ui.LearningNotesKt$learningNotes$1$1$1$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LearningNotesKt$learningNotes$1$1$1$1.invoke$lambda$5$lambda$4(chatViewModel3, str3, memoryNote3);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                composer.endReplaceGroup();
                MemoryScreenKt.Link(strStringResource3, (Function0) objRememberedValue3, composer, 0);
            } else {
                composer.startReplaceGroup(-1415566792);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
