package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.SharedDraft;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.user.UserScreenMessage;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.SteerState;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0000\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u0002\u001a\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\f\u001a\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0000\u001ab\u0010\u0018\u001a\u00020\u0017*\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00062\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0017\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004¨\u0006#"}, d2 = {"recordedRun", "", "Lcom/wangzan101/mika/chat/ui/Exchange;", "getRecordedRun", "(Lcom/wangzan101/mika/chat/ui/Exchange;)Ljava/lang/String;", "deskCards", "", "getDeskCards", "(Lcom/wangzan101/mika/chat/ui/Exchange;)Ljava/util/List;", "deskRef", "getDeskRef", "deskReplyShown", "", "ex", "liveLine", "steerLabel", "state", "Lcom/wangzan101/mika/task/SteerState;", RemoteStatus.PAUSED, "editableSteer", "text", "draft", "Lcom/wangzan101/mika/chat/ui/ComposerDraft;", "Lcom/wangzan101/mika/chat/ui/ChatUi;", "rebuildForConversation", TerminalActivity.EXTRA_CONVERSATION, "exchanges", "takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "input", "sharedDraft", "Lcom/wangzan101/mika/chat/SharedDraft;", "attachments", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "projectId", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatUiStateKt {

    /* JADX INFO: compiled from: ChatUiState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SteerState.values().length];
            try {
                iArr[SteerState.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SteerState.Withdrawn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SteerState.Received.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SteerState.Joined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SteerState.Next.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SteerState.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String getRecordedRun(Exchange exchange) {
        Intrinsics.checkNotNullParameter(exchange, "<this>");
        String runId = exchange.getRunId();
        if (runId == null || StringsKt.startsWith$default(runId, NoticeTurn.RUN_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(runId, "desk:", false, 2, (Object) null)) {
            return null;
        }
        return runId;
    }

    public static final List<String> getDeskCards(Exchange exchange) {
        Intrinsics.checkNotNullParameter(exchange, "<this>");
        int length = exchange.getGoal().length();
        List<String> deskTasks = exchange.getDeskTasks();
        return length == 0 ? CollectionsKt.drop(deskTasks, 1) : deskTasks;
    }

    public static final String getDeskRef(Exchange exchange) {
        Intrinsics.checkNotNullParameter(exchange, "<this>");
        if (exchange.getGoal().length() == 0) {
            return (String) CollectionsKt.firstOrNull((List) exchange.getDeskTasks());
        }
        return null;
    }

    public static final boolean deskReplyShown(Exchange ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        return ex.getDeskReply() != null && (Intrinsics.areEqual(ex.getStatus(), ExchangeStatus.Working.INSTANCE) || !StringsKt.isBlank(ex.getDeskReply()) || (ex.getStatus() instanceof ExchangeStatus.Failed));
    }

    public static final String liveLine(Exchange ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        ExchangeStatus status = ex.getStatus();
        if (status instanceof ExchangeStatus.NeedsTakeover) {
            return UiTextKt.tr(R.string.takeover_title, new Object[0]);
        }
        if (status instanceof ExchangeStatus.NeedsInput) {
            return UiTextKt.tr(R.string.chat_wait_answer, new Object[0]);
        }
        if (status instanceof ExchangeStatus.NeedsConfirmation) {
            return UiTextKt.tr(R.string.chat_wait_approval, new Object[0]);
        }
        if (status instanceof ExchangeStatus.Queued) {
            return UiTextKt.tr(R.string.chat_queued, new Object[0]);
        }
        if (ex.getWaitingForModel()) {
            return UiTextKt.tr(R.string.chat_working, new Object[0]);
        }
        String line = ex.getLine();
        if (line.length() == 0) {
            line = null;
        }
        String str = line;
        if (str != null) {
            return str;
        }
        StepRow stepRow = (StepRow) CollectionsKt.lastOrNull((List) ex.getSteps());
        if (stepRow != null) {
            return stepRow.getText();
        }
        return null;
    }

    public static final String steerLabel(SteerState state, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
            case 2:
                return null;
            case 3:
                return UiTextKt.tr(z ? R.string.steer_received_paused : R.string.steer_received, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.steer_joined, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.steer_next, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.steer_cancelled, new Object[0]);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static /* synthetic */ String steerLabel$default(SteerState steerState, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return steerLabel(steerState, z);
    }

    public static final boolean editableSteer(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return !UserScreenMessage.INSTANCE.has(text) && AttachedPage.INSTANCE.parse(text).getPage() == null;
    }

    public static final ComposerDraft draft(ChatUi chatUi) {
        Intrinsics.checkNotNullParameter(chatUi, "<this>");
        return new ComposerDraft(chatUi.getInput(), chatUi.getAttachments(), chatUi.getQuote(), chatUi.getSharedDraft(), chatUi.getImporting(), chatUi.getRejectedAttachments(), chatUi.getOverLimit(), chatUi.getProjectId());
    }

    public static final ChatUi rebuildForConversation(ChatUi chatUi, String str, List<Exchange> exchanges, Takeover.Stage takeoverStage, String input, SharedDraft sharedDraft, List<PendingAttachment> attachments, String str2) {
        Intrinsics.checkNotNullParameter(chatUi, "<this>");
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(takeoverStage, "takeoverStage");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        return chatUi.copy((512 & 1) != 0 ? chatUi.conversationId : str, (512 & 2) != 0 ? chatUi.exchanges : exchanges, (512 & 4) != 0 ? chatUi.projectId : str2, (512 & 8) != 0 ? chatUi.blocked : null, (512 & 16) != 0 ? chatUi.pip : new PipUi(false, null, false, false, 15, null), (512 & 32) != 0 ? chatUi.composer : ComposerMode.Idle, (512 & 64) != 0 ? chatUi.queued : CollectionsKt.emptyList(), (512 & 128) != 0 ? chatUi.deskTasks : CollectionsKt.emptyList(), (512 & 256) != 0 ? chatUi.takeoverStage : takeoverStage, (512 & 512) != 0 ? chatUi.attachEnabled : false, (512 & 1024) != 0 ? chatUi.input : input, (512 & 2048) != 0 ? chatUi.attachments : attachments, (512 & 4096) != 0 ? chatUi.importing : false, (512 & 8192) != 0 ? chatUi.rejectedAttachments : CollectionsKt.emptyList(), (512 & 16384) != 0 ? chatUi.overLimit : 0, (512 & 32768) != 0 ? chatUi.sharedDraft : sharedDraft, (512 & 65536) != 0 ? chatUi.pendingSharedDraft : null, (512 & 131072) != 0 ? chatUi.quote : null);
    }
}
