package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.sandbox.AttachmentFailure;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.core.agent.QuoteMessage;
import com.wangzan101.mika.core.frontdesk.DeskTaskView;
import com.wangzan101.mika.settings.Problem;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b7\b\u0087\b\u0018\u00002\u00020\u0001Bë\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\t\u0010G\u001a\u00020\rHÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005HÆ\u0003J\u000f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0013HÆ\u0003J\t\u0010K\u001a\u00020\u0015HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000f\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0015HÆ\u0003J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u001dHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\"HÆ\u0003Jí\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00152\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001J\u0013\u0010U\u001a\u00020\u00152\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u001dHÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010(R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010(R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0011\u0010\u0019\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b7\u00104R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010@\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\bA\u00104¨\u0006Y"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ChatUi;", "", TerminalActivity.EXTRA_CONVERSATION, "", "exchanges", "", "Lcom/wangzan101/mika/chat/ui/Exchange;", "projectId", "blocked", "Lcom/wangzan101/mika/settings/Problem;", "pip", "Lcom/wangzan101/mika/chat/ui/PipUi;", "composer", "Lcom/wangzan101/mika/chat/ui/ComposerMode;", "queued", "Lcom/wangzan101/mika/task/QueuedFollowUp;", "deskTasks", "Lcom/wangzan101/mika/core/frontdesk/DeskTaskView;", "takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "attachEnabled", "", "input", "attachments", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "importing", "rejectedAttachments", "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "overLimit", "", "sharedDraft", "Lcom/wangzan101/mika/chat/SharedDraft;", "pendingSharedDraft", "quote", "Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/chat/ui/PipUi;Lcom/wangzan101/mika/chat/ui/ComposerMode;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/takeover/Takeover$Stage;ZLjava/lang/String;Ljava/util/List;ZLjava/util/List;ILcom/wangzan101/mika/chat/SharedDraft;Lcom/wangzan101/mika/chat/SharedDraft;Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;)V", "getConversationId", "()Ljava/lang/String;", "getExchanges", "()Ljava/util/List;", "getProjectId", "getBlocked", "getPip", "()Lcom/wangzan101/mika/chat/ui/PipUi;", "getComposer", "()Lcom/wangzan101/mika/chat/ui/ComposerMode;", "getQueued", "getDeskTasks", "getTakeoverStage", "()Lcom/wangzan101/mika/takeover/Takeover$Stage;", "getAttachEnabled", "()Z", "getInput", "getAttachments", "getImporting", "getRejectedAttachments", "getOverLimit", "()I", "getSharedDraft", "()Lcom/wangzan101/mika/chat/SharedDraft;", "getPendingSharedDraft", "getQuote", "()Lcom/wangzan101/mika/core/agent/QuoteMessage$Quote;", "operatingPhone", "getOperatingPhone", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatUi {
    public static final int $stable = 8;
    private final boolean attachEnabled;
    private final List<PendingAttachment> attachments;
    private final List<Problem> blocked;
    private final ComposerMode composer;
    private final String conversationId;
    private final List<DeskTaskView> deskTasks;
    private final List<Exchange> exchanges;
    private final boolean importing;
    private final String input;
    private final int overLimit;
    private final SharedDraft pendingSharedDraft;
    private final PipUi pip;
    private final String projectId;
    private final List<QueuedFollowUp> queued;
    private final QuoteMessage.Quote quote;
    private final List<AttachmentFailure> rejectedAttachments;
    private final SharedDraft sharedDraft;
    private final Takeover.Stage takeoverStage;

    public ChatUi() {
        this(null, null, null, null, null, null, null, null, null, false, null, null, false, null, 0, null, null, null, 262143, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAttachEnabled() {
        return this.attachEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    public final List<PendingAttachment> component12() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getImporting() {
        return this.importing;
    }

    public final List<AttachmentFailure> component14() {
        return this.rejectedAttachments;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getOverLimit() {
        return this.overLimit;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final SharedDraft getSharedDraft() {
        return this.sharedDraft;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final SharedDraft getPendingSharedDraft() {
        return this.pendingSharedDraft;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final QuoteMessage.Quote getQuote() {
        return this.quote;
    }

    public final List<Exchange> component2() {
        return this.exchanges;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProjectId() {
        return this.projectId;
    }

    public final List<Problem> component4() {
        return this.blocked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PipUi getPip() {
        return this.pip;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ComposerMode getComposer() {
        return this.composer;
    }

    public final List<QueuedFollowUp> component7() {
        return this.queued;
    }

    public final List<DeskTaskView> component8() {
        return this.deskTasks;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Takeover.Stage getTakeoverStage() {
        return this.takeoverStage;
    }

    public final ChatUi copy(String conversationId, List<Exchange> exchanges, String projectId, List<? extends Problem> blocked, PipUi pip, ComposerMode composer, List<QueuedFollowUp> queued, List<DeskTaskView> deskTasks, Takeover.Stage takeoverStage, boolean attachEnabled, String input, List<PendingAttachment> attachments, boolean importing, List<AttachmentFailure> rejectedAttachments, int overLimit, SharedDraft sharedDraft, SharedDraft pendingSharedDraft, QuoteMessage.Quote quote) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(pip, "pip");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(queued, "queued");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        Intrinsics.checkNotNullParameter(takeoverStage, "takeoverStage");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(rejectedAttachments, "rejectedAttachments");
        return new ChatUi(conversationId, exchanges, projectId, blocked, pip, composer, queued, deskTasks, takeoverStage, attachEnabled, input, attachments, importing, rejectedAttachments, overLimit, sharedDraft, pendingSharedDraft, quote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatUi)) {
            return false;
        }
        ChatUi chatUi = (ChatUi) other;
        return Intrinsics.areEqual(this.conversationId, chatUi.conversationId) && Intrinsics.areEqual(this.exchanges, chatUi.exchanges) && Intrinsics.areEqual(this.projectId, chatUi.projectId) && Intrinsics.areEqual(this.blocked, chatUi.blocked) && Intrinsics.areEqual(this.pip, chatUi.pip) && this.composer == chatUi.composer && Intrinsics.areEqual(this.queued, chatUi.queued) && Intrinsics.areEqual(this.deskTasks, chatUi.deskTasks) && this.takeoverStage == chatUi.takeoverStage && this.attachEnabled == chatUi.attachEnabled && Intrinsics.areEqual(this.input, chatUi.input) && Intrinsics.areEqual(this.attachments, chatUi.attachments) && this.importing == chatUi.importing && Intrinsics.areEqual(this.rejectedAttachments, chatUi.rejectedAttachments) && this.overLimit == chatUi.overLimit && Intrinsics.areEqual(this.sharedDraft, chatUi.sharedDraft) && Intrinsics.areEqual(this.pendingSharedDraft, chatUi.pendingSharedDraft) && Intrinsics.areEqual(this.quote, chatUi.quote);
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.exchanges.hashCode()) * 31;
        String str2 = this.projectId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Problem> list = this.blocked;
        int iHashCode3 = (((((((((((((((((((((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.pip.hashCode()) * 31) + this.composer.hashCode()) * 31) + this.queued.hashCode()) * 31) + this.deskTasks.hashCode()) * 31) + this.takeoverStage.hashCode()) * 31) + Boolean.hashCode(this.attachEnabled)) * 31) + this.input.hashCode()) * 31) + this.attachments.hashCode()) * 31) + Boolean.hashCode(this.importing)) * 31) + this.rejectedAttachments.hashCode()) * 31) + Integer.hashCode(this.overLimit)) * 31;
        SharedDraft sharedDraft = this.sharedDraft;
        int iHashCode4 = (iHashCode3 + (sharedDraft == null ? 0 : sharedDraft.hashCode())) * 31;
        SharedDraft sharedDraft2 = this.pendingSharedDraft;
        int iHashCode5 = (iHashCode4 + (sharedDraft2 == null ? 0 : sharedDraft2.hashCode())) * 31;
        QuoteMessage.Quote quote = this.quote;
        return iHashCode5 + (quote != null ? quote.hashCode() : 0);
    }

    public String toString() {
        return "ChatUi(conversationId=" + this.conversationId + ", exchanges=" + this.exchanges + ", projectId=" + this.projectId + ", blocked=" + this.blocked + ", pip=" + this.pip + ", composer=" + this.composer + ", queued=" + this.queued + ", deskTasks=" + this.deskTasks + ", takeoverStage=" + this.takeoverStage + ", attachEnabled=" + this.attachEnabled + ", input=" + this.input + ", attachments=" + this.attachments + ", importing=" + this.importing + ", rejectedAttachments=" + this.rejectedAttachments + ", overLimit=" + this.overLimit + ", sharedDraft=" + this.sharedDraft + ", pendingSharedDraft=" + this.pendingSharedDraft + ", quote=" + this.quote + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatUi(String str, List<Exchange> exchanges, String str2, List<? extends Problem> list, PipUi pip, ComposerMode composer, List<QueuedFollowUp> queued, List<DeskTaskView> deskTasks, Takeover.Stage takeoverStage, boolean z, String input, List<PendingAttachment> attachments, boolean z2, List<AttachmentFailure> rejectedAttachments, int i, SharedDraft sharedDraft, SharedDraft sharedDraft2, QuoteMessage.Quote quote) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(pip, "pip");
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(queued, "queued");
        Intrinsics.checkNotNullParameter(deskTasks, "deskTasks");
        Intrinsics.checkNotNullParameter(takeoverStage, "takeoverStage");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(rejectedAttachments, "rejectedAttachments");
        this.conversationId = str;
        this.exchanges = exchanges;
        this.projectId = str2;
        this.blocked = list;
        this.pip = pip;
        this.composer = composer;
        this.queued = queued;
        this.deskTasks = deskTasks;
        this.takeoverStage = takeoverStage;
        this.attachEnabled = z;
        this.input = input;
        this.attachments = attachments;
        this.importing = z2;
        this.rejectedAttachments = rejectedAttachments;
        this.overLimit = i;
        this.sharedDraft = sharedDraft;
        this.pendingSharedDraft = sharedDraft2;
        this.quote = quote;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public /* synthetic */ ChatUi(String str, List list, String str2, List list2, PipUi pipUi, ComposerMode composerMode, List list3, List list4, Takeover.Stage stage, boolean z, String str3, List list5, boolean z2, List list6, int i, SharedDraft sharedDraft, SharedDraft sharedDraft2, QuoteMessage.Quote quote, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : list2, (i2 & 16) != 0 ? new PipUi(false, null, false, false, 15, null) : pipUi, (i2 & 32) != 0 ? ComposerMode.Idle : composerMode, (i2 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 128) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 256) != 0 ? Takeover.Stage.None : stage, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? "" : str3, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list5, (i2 & 4096) != 0 ? false : z2, (i2 & 8192) != 0 ? CollectionsKt.emptyList() : list6, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? null : sharedDraft, (i2 & 65536) != 0 ? null : sharedDraft2, (i2 & 131072) != 0 ? null : quote);
    }

    public final List<Exchange> getExchanges() {
        return this.exchanges;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final List<Problem> getBlocked() {
        return this.blocked;
    }

    public final PipUi getPip() {
        return this.pip;
    }

    public final ComposerMode getComposer() {
        return this.composer;
    }

    public final List<QueuedFollowUp> getQueued() {
        return this.queued;
    }

    public final List<DeskTaskView> getDeskTasks() {
        return this.deskTasks;
    }

    public final Takeover.Stage getTakeoverStage() {
        return this.takeoverStage;
    }

    public final boolean getAttachEnabled() {
        return this.attachEnabled;
    }

    public final String getInput() {
        return this.input;
    }

    public final List<PendingAttachment> getAttachments() {
        return this.attachments;
    }

    public final boolean getImporting() {
        return this.importing;
    }

    public final List<AttachmentFailure> getRejectedAttachments() {
        return this.rejectedAttachments;
    }

    public final int getOverLimit() {
        return this.overLimit;
    }

    public final SharedDraft getSharedDraft() {
        return this.sharedDraft;
    }

    public final SharedDraft getPendingSharedDraft() {
        return this.pendingSharedDraft;
    }

    public final QuoteMessage.Quote getQuote() {
        return this.quote;
    }

    public final boolean getOperatingPhone() {
        if (this.pip.getVisible() && this.pip.getMode() == PipMode.Running) {
            Exchange exchange = (Exchange) CollectionsKt.lastOrNull((List) this.exchanges);
            if (Intrinsics.areEqual(exchange != null ? exchange.getStatus() : null, ExchangeStatus.Working.INSTANCE)) {
                return true;
            }
        }
        return false;
    }
}
