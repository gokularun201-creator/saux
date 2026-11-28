package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.chat.BranchOrigin;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.ConversationSummary;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.PageOrigin;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.takeover.Takeover;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ChatDraftOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\"0!2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\"0!J\u000e\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\rJ\u0013\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0!H\u0000¢\u0006\u0002\bIJ\u001b\u0010J\u001a\u00020F2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\r0!H\u0000¢\u0006\u0002\bLJ2\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020\u00102\u000e\b\u0002\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0!2\b\b\u0002\u0010S\u001a\u00020%J\u0006\u0010T\u001a\u00020\u0010J\u0006\u0010U\u001a\u00020FJ&\u0010V\u001a\u00020\u00102\u0006\u0010N\u001a\u00020O2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020R0!2\u0006\u0010S\u001a\u00020%H\u0002J,\u0010W\u001a\u0016\u0012\u0004\u0012\u00020O\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0!\u0018\u00010X2\u0006\u0010Z\u001a\u00020\r2\u0006\u0010N\u001a\u00020OH\u0002J\u0012\u0010[\u001a\u00020F2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010OR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017*\u0004\b\u0012\u0010\u0013R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00188B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e*\u0004\b\u001a\u0010\u0013R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R+\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+*\u0004\b'\u0010\u0013R/\u0010-\u001a\u0004\u0018\u00010,2\b\u0010\u000f\u001a\u0004\u0018\u00010,8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b/\u00100\"\u0004\b1\u00102*\u0004\b.\u0010\u0013R/\u00103\u001a\u0004\u0018\u00010,2\b\u0010\u000f\u001a\u0004\u0018\u00010,8B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b5\u00100\"\u0004\b6\u00102*\u0004\b4\u0010\u0013R+\u00107\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b9\u0010\u0015\"\u0004\b:\u0010\u0017*\u0004\b8\u0010\u0013R+\u0010;\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010\u0017*\u0004\b<\u0010\u0013R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatDraftOps;", "", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "session", "Lcom/wangzan101/mika/chat/ui/ChatSession;", "<init>", "(Lcom/wangzan101/mika/chat/ui/ChatViewModel;Lcom/wangzan101/mika/chat/ui/ChatSession;)V", "_ui", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "drafts", "", "", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "<set-?>", "", "draftStateChanged", "getDraftStateChanged$delegate", "(Lcom/wangzan101/mika/chat/ui/ChatDraftOps;)Ljava/lang/Object;", "getDraftStateChanged", "()Z", "setDraftStateChanged", "(Z)V", "", "sharedDraftSerial", "getSharedDraftSerial$delegate", "getSharedDraftSerial", "()J", "setSharedDraftSerial", "(J)V", "draftConversations", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/wangzan101/mika/chat/ConversationSummary;", "getDraftConversations", "()Lkotlinx/coroutines/flow/StateFlow;", "", "liveIndex", "getLiveIndex$delegate", "getLiveIndex", "()I", "setLiveIndex", "(I)V", "Lkotlinx/coroutines/Job;", "lingerJob", "getLingerJob$delegate", "getLingerJob", "()Lkotlinx/coroutines/Job;", "setLingerJob", "(Lkotlinx/coroutines/Job;)V", "pendingStart", "getPendingStart$delegate", "getPendingStart", "setPendingStart", "screenSeen", "getScreenSeen$delegate", "getScreenSeen", "setScreenSeen", "pipClosed", "getPipClosed$delegate", "getPipClosed", "setPipClosed", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "withDrafts", "history", "input", "", "text", "saveDraftTexts", "saveDraftTexts$app_release", "restoreDraftTexts", "saved", "restoreDraftTexts$app_release", "openSharedDraft", "prepared", "Lcom/wangzan101/mika/chat/SharedDraft;", "inCurrentConversation", "rejected", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "overLimit", "confirmPendingSharedDraft", "cancelPendingSharedDraft", "applySharedDraftToCurrent", "persistSharedDraft", "Lkotlin/Pair;", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "id", "discardSharedDraft", "target", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatDraftOps {
    public static final int $stable = 8;
    private final MutableStateFlow<ChatUi> _ui;
    private final MutableStateFlow<Map<String, ComposerDraft>> drafts;
    private final ChatSession session;
    private final SharedDraftStore sharedDrafts;
    private final ConversationStore store;
    private final ChatViewModel vm;

    public ChatDraftOps(ChatViewModel vm, ChatSession session) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(session, "session");
        this.vm = vm;
        this.session = session;
        this._ui = session.get_ui();
        this.drafts = session.getDrafts();
        this.store = vm.getStore();
        this.sharedDrafts = vm.getSharedDrafts();
    }

    private final boolean getDraftStateChanged() {
        return this.session.getDraftStateChanged();
    }

    private final void setDraftStateChanged(boolean z) {
        this.session.setDraftStateChanged(z);
    }

    private final long getSharedDraftSerial() {
        return this.session.getSharedDraftSerial();
    }

    private final void setSharedDraftSerial(long j) {
        this.session.setSharedDraftSerial(j);
    }

    private final StateFlow<List<ConversationSummary>> getDraftConversations() {
        return this.vm.getDraftConversations();
    }

    private final int getLiveIndex() {
        return this.session.getLiveIndex();
    }

    private final void setLiveIndex(int i) {
        this.session.setLiveIndex(i);
    }

    private final Job getLingerJob() {
        return this.session.getLingerJob();
    }

    private final void setLingerJob(Job job) {
        this.session.setLingerJob(job);
    }

    private final Job getPendingStart() {
        return this.session.getPendingStart();
    }

    private final void setPendingStart(Job job) {
        this.session.setPendingStart(job);
    }

    private final boolean getScreenSeen() {
        return this.session.getScreenSeen();
    }

    private final void setScreenSeen(boolean z) {
        this.session.setScreenSeen(z);
    }

    private final boolean getPipClosed() {
        return this.session.getPipClosed();
    }

    private final void setPipClosed(boolean z) {
        this.session.setPipClosed(z);
    }

    public final List<ConversationSummary> withDrafts(List<ConversationSummary> history) {
        Intrinsics.checkNotNullParameter(history, "history");
        List<ConversationSummary> value = getDraftConversations().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            ConversationSummary conversationSummary = (ConversationSummary) obj;
            List<ConversationSummary> list = history;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.areEqual(((ConversationSummary) it.next()).getId(), conversationSummary.getId()));
            }
            arrayList.add(obj);
        }
        ArrayList<ConversationSummary> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (ConversationSummary conversationSummary2 : arrayList2) {
            String strTitle = this.store.title(conversationSummary2.getId());
            if (strTitle == null) {
                strTitle = conversationSummary2.getTitle();
            }
            String str = strTitle;
            Long lPinnedAt = this.store.pinnedAt(conversationSummary2.getId());
            PageOrigin pageOrigin = this.store.pageOrigin(conversationSummary2.getId());
            BranchOrigin branchOrigin = this.store.branchOrigin(conversationSummary2.getId());
            Long lArchivedAt = this.store.archivedAt(conversationSummary2.getId());
            Long lRestoredAt = this.store.restoredAt(conversationSummary2.getId());
            String strProjectId = this.store.projectId(conversationSummary2.getId());
            if (strProjectId == null) {
                strProjectId = conversationSummary2.getProjectId();
            }
            arrayList3.add(conversationSummary2.copy((511 & 1) != 0 ? conversationSummary2.id : null, (511 & 2) != 0 ? conversationSummary2.title : str, (511 & 4) != 0 ? conversationSummary2.updatedAt : 0L, (511 & 8) != 0 ? conversationSummary2.pinnedAt : lPinnedAt, (511 & 16) != 0 ? conversationSummary2.page : pageOrigin, (511 & 32) != 0 ? conversationSummary2.branchOf : branchOrigin, (511 & 64) != 0 ? conversationSummary2.archivedAt : lArchivedAt, (511 & 128) != 0 ? conversationSummary2.restoredAt : lRestoredAt, (511 & 256) != 0 ? conversationSummary2.projectId : strProjectId, (511 & 512) != 0 ? conversationSummary2.turnCount : 0));
        }
        return CollectionsKt.plus((Collection) arrayList3, (Iterable) history);
    }

    public final void input(String text) {
        SharedDraft sharedDraftCopy$default;
        Intrinsics.checkNotNullParameter(text, "text");
        if (Intrinsics.areEqual(text, this._ui.getValue().getInput())) {
            return;
        }
        String strDraftConversation = this.session.draftConversation();
        SharedDraft sharedDraft = this._ui.getValue().getSharedDraft();
        SharedDraft sharedDraft2 = (sharedDraft == null || (sharedDraftCopy$default = SharedDraft.copy$default(sharedDraft, null, text, null, 5, null)) == null || (StringsKt.isBlank(sharedDraftCopy$default.getText()) && sharedDraftCopy$default.getAttachments().isEmpty())) ? null : sharedDraftCopy$default;
        if (sharedDraft != null) {
            if (sharedDraft2 == null) {
                SharedDraftStore sharedDraftStore = this.sharedDrafts;
                if (sharedDraftStore != null) {
                    sharedDraftStore.clear(strDraftConversation);
                }
            } else {
                SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
                if (sharedDraftStore2 != null) {
                    sharedDraftStore2.save(sharedDraft2);
                }
            }
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            SharedDraft sharedDraft3 = sharedDraft2;
            if (mutableStateFlow2.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : text, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : sharedDraft3, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                return;
            }
            mutableStateFlow = mutableStateFlow2;
            sharedDraft2 = sharedDraft3;
        }
    }

    public final List<String> saveDraftTexts$app_release() {
        ChatUi value = this._ui.getValue();
        Map<String, ComposerDraft> value2 = this.drafts.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(value2.size()));
        Iterator<T> it = value2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((ComposerDraft) entry.getValue()).getInput());
        }
        String conversationId = value.getConversationId();
        Map mapPlus = MapsKt.plus(linkedHashMap, MapsKt.toMap(CollectionsKt.listOfNotNull(conversationId != null ? TuplesKt.to(conversationId, value.getInput()) : null)));
        String conversationId2 = value.getConversationId();
        if (conversationId2 == null) {
            conversationId2 = "";
        }
        List listListOf = CollectionsKt.listOf(conversationId2);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : mapPlus.entrySet()) {
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new String[]{(String) entry2.getKey(), (String) entry2.getValue()}));
        }
        return CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
    }

    public final void restoreDraftTexts$app_release(List<String> saved) {
        Intrinsics.checkNotNullParameter(saved, "saved");
        if (getDraftStateChanged() || saved.isEmpty()) {
            return;
        }
        setDraftStateChanged(true);
        List listChunked = CollectionsKt.chunked(CollectionsKt.drop(saved, 1), 2);
        ArrayList<List> arrayList = new ArrayList();
        for (Object obj : listChunked) {
            if (((List) obj).size() == 2) {
                arrayList.add(obj);
            }
        }
        for (List list : arrayList) {
            String str = (String) list.get(0);
            final String str2 = (String) list.get(1);
            this.session.updateDraft(str, new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatDraftOps$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatDraftOps.restoreDraftTexts$lambda$10$lambda$9(str2, (ComposerDraft) obj2);
                }
            });
        }
        Object objFirst = CollectionsKt.first((List<? extends Object>) saved);
        if (((String) objFirst).length() <= 0) {
            objFirst = null;
        }
        String str3 = (String) objFirst;
        if (str3 != null && this._ui.getValue().getConversationId() == null) {
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            ChatSession chatSession = this.session;
            ChatUi value = mutableStateFlow.getValue();
            mutableStateFlow.setValue(chatSession.restoreDraft(value.copy((512 & 1) != 0 ? value.conversationId : str3, (512 & 2) != 0 ? value.exchanges : this.session.saved(str3), (512 & 4) != 0 ? value.projectId : null, (512 & 8) != 0 ? value.blocked : null, (512 & 16) != 0 ? value.pip : null, (512 & 32) != 0 ? value.composer : null, (512 & 64) != 0 ? value.queued : null, (512 & 128) != 0 ? value.deskTasks : null, (512 & 256) != 0 ? value.takeoverStage : null, (512 & 512) != 0 ? value.attachEnabled : false, (512 & 1024) != 0 ? value.input : null, (512 & 2048) != 0 ? value.attachments : null, (512 & 4096) != 0 ? value.importing : false, (512 & 8192) != 0 ? value.rejectedAttachments : null, (512 & 16384) != 0 ? value.overLimit : 0, (512 & 32768) != 0 ? value.sharedDraft : null, (512 & 65536) != 0 ? value.pendingSharedDraft : null, (512 & 131072) != 0 ? value.quote : null)));
            this.session.markCurrent(new CurrentChat.Open(str3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ComposerDraft restoreDraftTexts$lambda$10$lambda$9(String str, ComposerDraft it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((247 & 1) != 0 ? it.input : str, (247 & 2) != 0 ? it.attachments : null, (247 & 4) != 0 ? it.quote : null, (247 & 8) != 0 ? it.sharedDraft : null, (247 & 16) != 0 ? it.importing : false, (247 & 32) != 0 ? it.rejected : null, (247 & 64) != 0 ? it.overLimit : 0, (247 & 128) != 0 ? it.projectId : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean openSharedDraft$default(ChatDraftOps chatDraftOps, SharedDraft sharedDraft, boolean z, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return chatDraftOps.openSharedDraft(sharedDraft, z, list, i);
    }

    public final boolean openSharedDraft(SharedDraft prepared, boolean inCurrentConversation, List<AttachmentFailure> rejected, int overLimit) {
        ChatUi value;
        ChatUi chatUi;
        Intrinsics.checkNotNullParameter(prepared, "prepared");
        Intrinsics.checkNotNullParameter(rejected, "rejected");
        SharedDraftStore sharedDraftStore = this.sharedDrafts;
        if (sharedDraftStore == null) {
            return false;
        }
        this.session.refreshParallel();
        boolean z = true;
        if (inCurrentConversation) {
            if (this._ui.getValue().getImporting() || !ChatUiStateKt.draft(this._ui.getValue()).getHasContent()) {
                return applySharedDraftToCurrent(prepared, rejected, overLimit);
            }
            SharedDraft sharedDraftCopy$default = SharedDraft.copy$default(prepared, this.session.draftConversation(), null, null, 6, null);
            if ((!sharedDraftCopy$default.getAttachments().isEmpty() && this.session.sharedAttachments(sharedDraftCopy$default).size() != sharedDraftCopy$default.getAttachments().size()) || !sharedDraftStore.savePending(sharedDraftCopy$default)) {
                sharedDraftStore.discard(sharedDraftCopy$default.getAttachments());
                return false;
            }
            this.session.setPendingSharedFailures(rejected);
            this.session.setPendingSharedOverLimit(overLimit);
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUi = value;
            } while (!mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : null, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : null, (512 & 2048) != 0 ? chatUi.attachments : null, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : null, (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : null, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : sharedDraftCopy$default, (512 & 131072) != 0 ? chatUi.quote : null)));
            return true;
        }
        Job pendingStart = getPendingStart();
        if (pendingStart != null && pendingStart.isActive() && (this._ui.getValue().getConversationId() == null || CollectionsKt.getOrNull(this._ui.getValue().getExchanges(), getLiveIndex()) == null)) {
            sharedDraftStore.discard(prepared.getAttachments());
            return false;
        }
        String strNewConversation = this.store.newConversation();
        Pair<SharedDraft, List<PendingAttachment>> pairPersistSharedDraft = persistSharedDraft(strNewConversation, prepared);
        if (pairPersistSharedDraft == null) {
            return false;
        }
        SharedDraft sharedDraftComponent1 = pairPersistSharedDraft.component1();
        List<PendingAttachment> listComponent2 = pairPersistSharedDraft.component2();
        cancelPendingSharedDraft();
        this.session.keepDraft();
        if (!Intrinsics.areEqual(this._ui.getValue().getConversationId(), strNewConversation)) {
            this.vm.getLive().parkLive();
        }
        this.vm.getSending().handOffPendingStart();
        Job lingerJob = getLingerJob();
        if (lingerJob != null) {
            Job.DefaultImpls.cancel$default(lingerJob, (CancellationException) null, 1, (Object) null);
        }
        setLiveIndex(-1);
        setScreenSeen(false);
        setPipClosed(false);
        MutableStateFlow<ChatUi> mutableStateFlow2 = this._ui;
        while (true) {
            ChatUi value2 = mutableStateFlow2.getValue();
            ChatUi chatUiRebuildForConversation = ChatUiStateKt.rebuildForConversation(value2, strNewConversation, (124 & 2) != 0 ? CollectionsKt.emptyList() : null, (124 & 4) != 0 ? Takeover.Stage.None : null, (124 & 8) != 0 ? "" : sharedDraftComponent1.getText(), (124 & 16) != 0 ? null : sharedDraftComponent1, (124 & 32) != 0 ? CollectionsKt.emptyList() : listComponent2, (124 & 64) == 0 ? null : null);
            MutableStateFlow<ChatUi> mutableStateFlow3 = mutableStateFlow2;
            String str = strNewConversation;
            boolean z2 = z;
            if (mutableStateFlow3.compareAndSet(value2, chatUiRebuildForConversation.copy((512 & 1) != 0 ? chatUiRebuildForConversation.conversationId : null, (512 & 2) != 0 ? chatUiRebuildForConversation.exchanges : null, (512 & 4) != 0 ? chatUiRebuildForConversation.projectId : null, (512 & 8) != 0 ? chatUiRebuildForConversation.blocked : null, (512 & 16) != 0 ? chatUiRebuildForConversation.pip : null, (512 & 32) != 0 ? chatUiRebuildForConversation.composer : null, (512 & 64) != 0 ? chatUiRebuildForConversation.queued : null, (512 & 128) != 0 ? chatUiRebuildForConversation.deskTasks : null, (512 & 256) != 0 ? chatUiRebuildForConversation.takeoverStage : null, (512 & 512) != 0 ? chatUiRebuildForConversation.attachEnabled : false, (512 & 1024) != 0 ? chatUiRebuildForConversation.input : null, (512 & 2048) != 0 ? chatUiRebuildForConversation.attachments : null, (512 & 4096) != 0 ? chatUiRebuildForConversation.importing : false, (512 & 8192) != 0 ? chatUiRebuildForConversation.rejectedAttachments : rejected, (512 & 16384) != 0 ? chatUiRebuildForConversation.overLimit : overLimit, (512 & 32768) != 0 ? chatUiRebuildForConversation.sharedDraft : null, (512 & 65536) != 0 ? chatUiRebuildForConversation.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiRebuildForConversation.quote : null))) {
                this.session.markCurrent(new CurrentChat.Open(str));
                return z2;
            }
            mutableStateFlow2 = mutableStateFlow3;
            z = z2;
            strNewConversation = str;
        }
    }

    public final boolean confirmPendingSharedDraft() {
        SharedDraft pendingSharedDraft = this._ui.getValue().getPendingSharedDraft();
        if (pendingSharedDraft == null) {
            return false;
        }
        return applySharedDraftToCurrent(pendingSharedDraft, this.session.getPendingSharedFailures(), this.session.getPendingSharedOverLimit());
    }

    public final void cancelPendingSharedDraft() {
        SharedDraftStore sharedDraftStore;
        ChatUi value;
        ChatUi chatUiCopy;
        SharedDraft pendingSharedDraft = this._ui.getValue().getPendingSharedDraft();
        this.session.setPendingSharedFailures(CollectionsKt.emptyList());
        this.session.setPendingSharedOverLimit(0);
        if (pendingSharedDraft != null) {
            MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
            do {
                value = mutableStateFlow.getValue();
                chatUiCopy = value;
                if (Intrinsics.areEqual(chatUiCopy.getPendingSharedDraft(), pendingSharedDraft)) {
                    chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : null, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
                }
            } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
        }
        SharedDraftStore sharedDraftStore2 = this.sharedDrafts;
        if (sharedDraftStore2 != null) {
            sharedDraftStore2.clearPending();
        }
        if (pendingSharedDraft == null || (sharedDraftStore = this.sharedDrafts) == null) {
            return;
        }
        sharedDraftStore.discard(pendingSharedDraft.getAttachments());
    }

    private final boolean applySharedDraftToCurrent(SharedDraft prepared, List<AttachmentFailure> rejected, int overLimit) {
        String conversationId = this._ui.getValue().getConversationId();
        if (conversationId == null) {
            conversationId = this.store.newConversation();
        }
        Pair<SharedDraft, List<PendingAttachment>> pairPersistSharedDraft = persistSharedDraft(conversationId, prepared);
        if (pairPersistSharedDraft == null) {
            return false;
        }
        SharedDraft sharedDraftComponent1 = pairPersistSharedDraft.component1();
        List<PendingAttachment> listComponent2 = pairPersistSharedDraft.component2();
        cancelPendingSharedDraft();
        boolean z = true;
        setDraftStateChanged(true);
        setSharedDraftSerial(getSharedDraftSerial() + 1);
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        while (true) {
            ChatUi value = mutableStateFlow.getValue();
            ChatUi chatUi = value;
            MutableStateFlow<ChatUi> mutableStateFlow2 = mutableStateFlow;
            boolean z2 = z;
            mutableStateFlow = mutableStateFlow2;
            if (mutableStateFlow.compareAndSet(value, chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : conversationId, (512 & 2) != 0 ? chatUi.exchanges : null, (512 & 4) != 0 ? chatUi.projectId : null, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : null, (512 & 32) != 0 ? chatUi.composer : null, (512 & 64) != 0 ? chatUi.queued : null, (512 & 128) != 0 ? chatUi.deskTasks : null, (512 & 256) != 0 ? chatUi.takeoverStage : null, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : sharedDraftComponent1.getText(), (512 & 2048) != 0 ? chatUi.attachments : listComponent2, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : rejected, (512 & 16384) != 0 ? chatUi.overLimit : overLimit, (512 & 32768) != 0 ? chatUi.sharedDraft : sharedDraftComponent1, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null))) {
                this.session.releaseUnusedLibraryCopies();
                this.session.markCurrent(new CurrentChat.Open(conversationId));
                return z2;
            }
            z = z2;
        }
    }

    private final Pair<SharedDraft, List<PendingAttachment>> persistSharedDraft(String id, SharedDraft prepared) {
        SharedDraftStore sharedDraftStore = this.sharedDrafts;
        if (sharedDraftStore == null) {
            return null;
        }
        SharedDraft sharedDraftCopy$default = SharedDraft.copy$default(prepared, id, null, null, 6, null);
        List<PendingAttachment> listSharedAttachments = this.session.sharedAttachments(sharedDraftCopy$default);
        if ((!sharedDraftCopy$default.getAttachments().isEmpty() && listSharedAttachments.size() != sharedDraftCopy$default.getAttachments().size()) || !sharedDraftStore.save(sharedDraftCopy$default)) {
            sharedDraftStore.discard(sharedDraftCopy$default.getAttachments());
            return null;
        }
        return TuplesKt.to(sharedDraftCopy$default, listSharedAttachments);
    }

    public static /* synthetic */ void discardSharedDraft$default(ChatDraftOps chatDraftOps, SharedDraft sharedDraft, int i, Object obj) {
        if ((i & 1) != 0) {
            sharedDraft = chatDraftOps._ui.getValue().getSharedDraft();
        }
        chatDraftOps.discardSharedDraft(sharedDraft);
    }

    public final void discardSharedDraft(SharedDraft target) {
        ChatUi value;
        ChatUi chatUiCopy;
        Map<String, ComposerDraft> value2;
        Map<String, ComposerDraft> mapPlus;
        if (target == null) {
            return;
        }
        if (!Intrinsics.areEqual(this._ui.getValue().getSharedDraft(), target)) {
            ComposerDraft composerDraft = this.drafts.getValue().get(target.getConversationId());
            if (!Intrinsics.areEqual(composerDraft != null ? composerDraft.getSharedDraft() : null, target)) {
                return;
            }
        }
        List<SharedDraftAttachment> attachments = target.getAttachments();
        ChatSession chatSession = this.session;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = attachments.iterator();
        while (it.hasNext()) {
            String strAttachmentUri = chatSession.attachmentUri((SharedDraftAttachment) it.next());
            if (strAttachmentUri != null) {
                arrayList.add(strAttachmentUri);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        SharedDraftStore sharedDraftStore = this.sharedDrafts;
        if (sharedDraftStore != null) {
            sharedDraftStore.clear(target.getConversationId());
        }
        MutableStateFlow<ChatUi> mutableStateFlow = this._ui;
        do {
            value = mutableStateFlow.getValue();
            chatUiCopy = value;
            if (Intrinsics.areEqual(chatUiCopy.getSharedDraft(), target)) {
                List<PendingAttachment> attachments2 = chatUiCopy.getAttachments();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : attachments2) {
                    if (!set.contains(((PendingAttachment) obj).getUri())) {
                        arrayList2.add(obj);
                    }
                }
                chatUiCopy = chatUiCopy.copy((512 & 1) != 0 ? chatUiCopy.conversationId : null, (512 & 2) != 0 ? chatUiCopy.exchanges : null, (512 & 4) != 0 ? chatUiCopy.projectId : null, (512 & 8) != 0 ? chatUiCopy.blocked : null, (512 & 16) != 0 ? chatUiCopy.pip : null, (512 & 32) != 0 ? chatUiCopy.composer : null, (512 & 64) != 0 ? chatUiCopy.queued : null, (512 & 128) != 0 ? chatUiCopy.deskTasks : null, (512 & 256) != 0 ? chatUiCopy.takeoverStage : null, (512 & 512) != 0 ? chatUiCopy.attachEnabled : false, (512 & 1024) != 0 ? chatUiCopy.input : null, (512 & 2048) != 0 ? chatUiCopy.attachments : arrayList2, (512 & 4096) != 0 ? chatUiCopy.importing : false, (512 & 8192) != 0 ? chatUiCopy.rejectedAttachments : null, (512 & 16384) != 0 ? chatUiCopy.overLimit : 0, (512 & 32768) != 0 ? chatUiCopy.sharedDraft : null, (512 & 65536) != 0 ? chatUiCopy.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUiCopy.quote : null);
            }
        } while (!mutableStateFlow.compareAndSet(value, chatUiCopy));
        MutableStateFlow<Map<String, ComposerDraft>> mutableStateFlow2 = this.drafts;
        do {
            value2 = mutableStateFlow2.getValue();
            mapPlus = value2;
            ComposerDraft composerDraft2 = mapPlus.get(target.getConversationId());
            if (Intrinsics.areEqual(composerDraft2 != null ? composerDraft2.getSharedDraft() : null, target)) {
                List<PendingAttachment> attachments3 = composerDraft2.getAttachments();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : attachments3) {
                    if (!set.contains(((PendingAttachment) obj2).getUri())) {
                        arrayList3.add(obj2);
                    }
                }
                ComposerDraft composerDraftCopy = composerDraft2.copy((247 & 1) != 0 ? composerDraft2.input : null, (247 & 2) != 0 ? composerDraft2.attachments : arrayList3, (247 & 4) != 0 ? composerDraft2.quote : null, (247 & 8) != 0 ? composerDraft2.sharedDraft : null, (247 & 16) != 0 ? composerDraft2.importing : false, (247 & 32) != 0 ? composerDraft2.rejected : null, (247 & 64) != 0 ? composerDraft2.overLimit : 0, (247 & 128) != 0 ? composerDraft2.projectId : null);
                mapPlus = composerDraftCopy.getHasContent() ? MapsKt.plus(mapPlus, TuplesKt.to(target.getConversationId(), composerDraftCopy)) : MapsKt.minus(mapPlus, target.getConversationId());
            }
        } while (!mutableStateFlow2.compareAndSet(value2, mapPlus));
    }
}
