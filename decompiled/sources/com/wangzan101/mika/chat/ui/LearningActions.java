package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.memory.RunNotes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ChatActions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H&J\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H¦@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/LearningActions;", "", "undo", "", HelperHandoff.KEY_TOKEN, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "approve", "pendingId", "forget", "memoryId", "viewSkill", "", "draftId", "restoreSkill", "name", "deleteSkill", "save", "notes", "Lcom/wangzan101/mika/memory/RunNotes;", "(Lcom/wangzan101/mika/memory/RunNotes;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LearningActions {
    Object approve(String str, Continuation<? super Boolean> continuation);

    Object deleteSkill(String str, Continuation<? super Unit> continuation);

    Object forget(String str, Continuation<? super Boolean> continuation);

    Object restoreSkill(String str, Continuation<? super Unit> continuation);

    Object save(RunNotes runNotes, Continuation<? super Unit> continuation);

    Object undo(String str, Continuation<? super Boolean> continuation);

    void viewSkill(String draftId);
}
