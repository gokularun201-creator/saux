package com.wangzan101.mika.chat;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.remote.RemoteCompanion;
import com.wangzan101.mika.core.remote.RemoteConversation;
import com.wangzan101.mika.core.remote.RemoteConversationPage;
import com.wangzan101.mika.core.remote.RemoteRunning;
import com.wangzan101.mika.core.remote.RemoteRunningView;
import com.wangzan101.mika.core.remote.RemoteText;
import com.wangzan101.mika.core.remote.RemoteTurn;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RemoteConversationReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006H\u0016J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/chat/RemoteConversationReader;", "Lcom/wangzan101/mika/core/remote/RemoteCompanion;", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "runs", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/task/TaskRun;", "<init>", "(Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/jvm/functions/Function0;)V", "conversations", "Lcom/wangzan101/mika/core/remote/RemoteConversation;", "limit", "", TaskService.EXTRA_CONVERSATION, "Lcom/wangzan101/mika/core/remote/RemoteConversationPage;", "id", "", MainScreenWatch.KEY_FROM, "running", "Lcom/wangzan101/mika/core/remote/RemoteRunning;", "clip", "text", "max", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteConversationReader implements RemoteCompanion {
    public static final int $stable = 8;
    private final Function0<List<TaskRun>> runs;
    private final ConversationStore store;

    /* JADX WARN: Multi-variable type inference failed */
    public RemoteConversationReader(ConversationStore store, Function0<? extends List<TaskRun>> runs) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(runs, "runs");
        this.store = store;
        this.runs = runs;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteCompanion
    public List<RemoteConversation> conversations(int limit) {
        List<ConversationSummary> listListForConsole = this.store.listForConsole(limit);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListForConsole, 10));
        for (ConversationSummary conversationSummary : listListForConsole) {
            arrayList.add(new RemoteConversation(conversationSummary.getId(), clip(conversationSummary.getTitle(), 200), conversationSummary.getUpdatedAt(), conversationSummary.getPinnedAt(), conversationSummary.getTurnCount()));
        }
        return arrayList;
    }

    @Override // com.wangzan101.mika.core.remote.RemoteCompanion
    public RemoteConversationPage conversation(String id, int from, int limit) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.store.exists(id)) {
            return null;
        }
        List<Turn> listTurns = this.store.turns(id);
        String strTitle = this.store.title(id);
        if (strTitle == null) {
            Turn turn = (Turn) CollectionsKt.firstOrNull((List) listTurns);
            strTitle = turn != null ? turn.getUserText() : null;
            if (strTitle == null) {
                strTitle = id;
            }
        }
        int iCoerceAtLeast = from < 0 ? RangesKt.coerceAtLeast(listTurns.size() - limit, 0) : from;
        List listTake = CollectionsKt.take(CollectionsKt.drop(listTurns, iCoerceAtLeast), limit);
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        int i2 = 0;
        for (Object obj : listTake) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn turn2 = (Turn) obj;
            RemoteText.Clipped clippedClip = RemoteText.INSTANCE.clip(turn2.getUserText(), 2000);
            RemoteText.Clipped clippedClip2 = RemoteText.INSTANCE.clip(turn2.getOutcome(), 4000);
            String note = turn2.getNote();
            RemoteText.Clipped clippedClip3 = note != null ? RemoteText.INSTANCE.clip(note, 500) : null;
            List listTake2 = CollectionsKt.take(turn2.getSteers(), i);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, i));
            Iterator it = listTake2.iterator();
            while (it.hasNext()) {
                arrayList2.add(RemoteText.INSTANCE.clip((String) it.next(), 500));
            }
            ArrayList arrayList3 = arrayList2;
            int i4 = iCoerceAtLeast + i2;
            String text = clippedClip.getText();
            String text2 = clippedClip2.getText();
            String status = turn2.getStatus();
            String text3 = clippedClip3 != null ? clippedClip3.getText() : null;
            String runId = turn2.getRunId();
            ArrayList arrayList4 = arrayList3;
            i = 10;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((RemoteText.Clipped) it2.next()).getText());
            }
            ArrayList arrayList6 = arrayList5;
            if (clippedClip.getTruncated() || clippedClip2.getTruncated() || (clippedClip3 != null && clippedClip3.getTruncated())) {
                z = true;
            } else {
                if (!(arrayList4 instanceof Collection) || !arrayList4.isEmpty()) {
                    Iterator it3 = arrayList4.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((RemoteText.Clipped) it3.next()).getTruncated()) {
                                z = true;
                            }
                        }
                    }
                }
                z = false;
            }
            arrayList.add(new RemoteTurn(i4, text, text2, status, text3, runId, arrayList6, z));
            i2 = i3;
        }
        return new RemoteConversationPage(id, RemoteText.INSTANCE.clip(strTitle, 200).getText(), listTurns.size(), iCoerceAtLeast, arrayList);
    }

    @Override // com.wangzan101.mika.core.remote.RemoteCompanion
    public List<RemoteRunning> running() {
        List<TaskRun> listTake = CollectionsKt.take(this.runs.invoke(), 20);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (TaskRun taskRun : listTake) {
            arrayList.add(RemoteRunningView.INSTANCE.of(taskRun.getConversationId(), taskRun.getGoal(), taskRun.getState().getValue(), taskRun.getRunId().getValue()));
        }
        return arrayList;
    }

    private final String clip(String text, int max) {
        return RemoteText.INSTANCE.clip(text, max).getText();
    }
}
