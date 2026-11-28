package com.wangzan101.mika.capsule;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.chat.ui.ExchangeStatus;
import com.wangzan101.mika.chat.ui.StepRow;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.task.ConfirmationCopy;
import com.wangzan101.mika.task.ConfirmationNotifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CapsuleCardModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\u000bJ\u0012\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\u000bJ\u0010\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u000eJ\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u0007J\u000e\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0017\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\tR\u0011\u0010\u0019\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\tR\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\tR\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\t¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleCards;", "", "<init>", "()V", "STEPS", "", "QUEUED_AHEAD", "", "getQUEUED_AHEAD", "()Ljava/lang/String;", "of", "Lcom/wangzan101/mika/capsule/CardView;", "runs", "", "Lcom/wangzan101/mika/capsule/CardRun;", "follow", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/capsule/CardView$Chat;", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "taskCard", "", "r", "HINT_STEER", "getHINT_STEER", "HINT_ANSWER", "getHINT_ANSWER", "HINT_CONTINUE", "getHINT_CONTINUE", "HINT_START", "getHINT_START", "input", "Lcom/wangzan101/mika/capsule/CardInput;", "card", "inputFor", "content", "Lcom/wangzan101/mika/capsule/CardContent;", "conversationOf", "stopKey", "steps", "ex", "Lcom/wangzan101/mika/chat/ui/Exchange;", "line", NotificationCompat.CATEGORY_STATUS, "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", "showsScreen", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleCards {
    public static final int $stable = 0;
    public static final CapsuleCards INSTANCE = new CapsuleCards();
    public static final int STEPS = 50;

    /* JADX INFO: compiled from: CapsuleCardModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CapsuleKind.values().length];
            try {
                iArr[CapsuleKind.HandedOver.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleKind.NeedTakeover.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CapsuleKind.NeedConfirm.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CapsuleKind.NeedAnswer.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CapsuleKind.NeedStep.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CapsuleKind.Held.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CapsuleKind.Running.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CapsuleKind.Done.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CapsuleKind.Failed.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CapsuleKind.Cancelled.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CapsuleKind.KeptPage.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CapsuleKind.Notice.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CapsuleKind.Idle.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CapsuleCards() {
    }

    public final String getQUEUED_AHEAD() {
        return UiTextKt.tr(R.string.card_queued_ahead, new Object[0]);
    }

    public static /* synthetic */ CardView of$default(CapsuleCards capsuleCards, List list, String str, CardView.Chat chat, KeptPage keptPage, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            chat = null;
        }
        if ((i & 8) != 0) {
            keptPage = null;
        }
        return capsuleCards.of(list, str, chat, keptPage);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    public final CardView of(List<CardRun> runs, String follow, CardView.Chat idle, KeptPage kept) {
        CardRun cardRun;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(runs, "runs");
        if (follow != null) {
            List<CardRun> list = runs;
            Iterator<T> it = list.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                CardRun cardRun2 = (CardRun) next;
                if (Intrinsics.areEqual(cardRun2.getRun().getConversationId(), follow) && cardRun2.getKind().getActive()) {
                    break;
                }
            }
            cardRun = (CardRun) next;
            if (cardRun == null) {
                for (Object obj2 : list) {
                    if (Intrinsics.areEqual(((CardRun) obj2).getRun().getConversationId(), follow)) {
                        obj = obj2;
                        break;
                    }
                }
                cardRun = (CardRun) obj;
            }
            if (cardRun == null) {
                cardRun = (CardRun) CollectionsKt.firstOrNull((List) runs);
            }
        } else {
            cardRun = (CardRun) CollectionsKt.firstOrNull((List) runs);
        }
        CardRun cardRun3 = cardRun;
        if (idle != null && idle.getCurrent() && cardRun3 != null && !cardRun3.getKind().getActive() && !Intrinsics.areEqual(cardRun3.getRun().getConversationId(), idle.getConversationId())) {
            return idle;
        }
        if (cardRun3 == null) {
            return kept != null ? new CardView.Kept(kept) : idle;
        }
        return taskCard(cardRun3) ? new CardView.Detail(cardRun3, content(cardRun3)) : new CardView.Chat(cardRun3.getRun().getConversationId(), cardRun3, content(cardRun3), null, false, false, 56, null);
    }

    public final boolean taskCard(CardRun r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return r.getKind().getActive() && r.getRun().getOnScreen();
    }

    public final String getHINT_STEER() {
        return UiTextKt.tr(R.string.chat_placeholder_busy, new Object[0]);
    }

    public final String getHINT_ANSWER() {
        return UiTextKt.tr(R.string.card_hint_answer, new Object[0]);
    }

    public final String getHINT_CONTINUE() {
        return UiTextKt.tr(R.string.card_hint_continue, new Object[0]);
    }

    public final String getHINT_START() {
        return UiTextKt.tr(R.string.chat_empty_prompt, new Object[0]);
    }

    public final CardInput input(CardView card) {
        CardInput cardInput;
        Intrinsics.checkNotNullParameter(card, "card");
        if (!(card instanceof CardView.Chat)) {
            if (card instanceof CardView.Detail) {
                return inputFor(((CardView.Detail) card).getContent());
            }
            if (card instanceof CardView.Kept) {
                return null;
            }
            throw new NoWhenBranchMatchedException();
        }
        CardView.Chat chat = (CardView.Chat) card;
        CardContent content = chat.getContent();
        if (content == null || (cardInput = inputFor(content)) == null) {
            cardInput = new CardInput(getHINT_START(), CardInputKind.Start);
            if (chat.getRun() != null) {
                return null;
            }
        }
        return cardInput;
    }

    private final CardInput inputFor(CardContent content) {
        if ((content instanceof CardContent.Working) || (content instanceof CardContent.Held)) {
            return new CardInput(getHINT_STEER(), CardInputKind.Steer);
        }
        if (content instanceof CardContent.Question) {
            return new CardInput(getHINT_ANSWER(), CardInputKind.Answer);
        }
        if (content instanceof CardContent.Result) {
            return new CardInput(getHINT_CONTINUE(), CardInputKind.Continue);
        }
        if ((content instanceof CardContent.Takeover) || (content instanceof CardContent.Confirm)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String conversationOf(CardView card) {
        CapsuleRun run;
        String conversationId;
        Intrinsics.checkNotNullParameter(card, "card");
        if (card instanceof CardView.Detail) {
            return ((CardView.Detail) card).getRun().getRun().getConversationId();
        }
        if (card instanceof CardView.Chat) {
            CardView.Chat chat = (CardView.Chat) card;
            CardRun run2 = chat.getRun();
            return (run2 == null || (run = run2.getRun()) == null || (conversationId = run.getConversationId()) == null) ? chat.getTarget() : conversationId;
        }
        if (card instanceof CardView.Kept) {
            return ((CardView.Kept) card).getPage().getConversationId();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String stopKey(CardView card) {
        CardContent content;
        Pair pair;
        Intrinsics.checkNotNullParameter(card, "card");
        if (card instanceof CardView.Detail) {
            CardView.Detail detail = (CardView.Detail) card;
            pair = TuplesKt.to(detail.getRun(), detail.getContent());
        } else {
            if (!(card instanceof CardView.Chat)) {
                if (card instanceof CardView.Kept) {
                    return null;
                }
                throw new NoWhenBranchMatchedException();
            }
            CardView.Chat chat = (CardView.Chat) card;
            CardRun run = chat.getRun();
            if (run == null || (content = chat.getContent()) == null) {
                return null;
            }
            pair = TuplesKt.to(run, content);
        }
        CardRun cardRun = (CardRun) pair.component1();
        CardContent cardContent = (CardContent) pair.component2();
        boolean z = (cardContent instanceof CardContent.Working) || (cardContent instanceof CardContent.Question) || (cardContent instanceof CardContent.Held);
        String key = cardRun.getRun().getKey();
        if (z) {
            return key;
        }
        return null;
    }

    public final CardContent content(CardRun r) {
        CardContent.Confirm confirm;
        Intrinsics.checkNotNullParameter(r, "r");
        Exchange exchange = r.getRun().getExchange();
        TaskState state = r.getRun().getState();
        String strTrPlural = null;
        boolean z = false;
        if (state instanceof TaskState.WaitingTakeover) {
            String line = r.getLine();
            String[] strArr = new String[2];
            TaskState.WaitingTakeover waitingTakeover = (TaskState.WaitingTakeover) state;
            String string = StringsKt.trim((CharSequence) waitingTakeover.getMessage()).toString();
            if (string.length() == 0) {
                string = null;
            }
            strArr[0] = string;
            strArr[1] = StatusCopy.INSTANCE.paymentLines(waitingTakeover.getItem(), waitingTakeover.getAmount(), waitingTakeover.getAddress());
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.LF, null, null, 0, null, null, 62, null);
            if (r.getAhead() > 0) {
                strTrPlural = getQUEUED_AHEAD();
            } else if (r.getBehind() > 0) {
                strTrPlural = UiTextKt.trPlural(R.plurals.capsule_behind, r.getBehind(), new Object[0]);
            }
            if (r.getAhead() == 0 && r.getKind() == CapsuleKind.NeedTakeover) {
                z = true;
            }
            return new CardContent.Takeover(line, strJoinToString$default, strTrPlural, z);
        }
        if (state instanceof TaskState.WaitingConfirmation) {
            ExchangeStatus status = exchange != null ? exchange.getStatus() : null;
            ExchangeStatus.NeedsConfirmation needsConfirmation = status instanceof ExchangeStatus.NeedsConfirmation ? (ExchangeStatus.NeedsConfirmation) status : null;
            if (needsConfirmation != null) {
                confirm = new CardContent.Confirm(needsConfirmation.getTitle(), needsConfirmation.getBody(), needsConfirmation.getKey());
            } else {
                TaskState.WaitingConfirmation waitingConfirmation = (TaskState.WaitingConfirmation) state;
                confirm = new CardContent.Confirm(ConfirmationCopy.INSTANCE.title(waitingConfirmation.getRequest()), ConfirmationCopy.INSTANCE.detail(waitingConfirmation.getRequest(), waitingConfirmation.getRequest().getApp()), ConfirmationNotifier.INSTANCE.requestKey(waitingConfirmation));
            }
            return confirm;
        }
        if (!(state instanceof TaskState.WaitingInput)) {
            if (state instanceof TaskState.Held) {
                TaskState.Held held = (TaskState.Held) state;
                String string2 = StringsKt.trim((CharSequence) held.getReason().getWhy()).toString();
                if (string2.length() == 0) {
                    string2 = UiTextKt.tr(R.string.capsule_hold, new Object[0]);
                }
                return new CardContent.Held(string2, held.getReason().getResumable());
            }
            if (state instanceof TaskState.Succeeded) {
                return new CardContent.Result(CapsuleKind.Done);
            }
            if (state instanceof TaskState.Failed) {
                return new CardContent.Result(CapsuleKind.Failed);
            }
            return Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE) ? new CardContent.Result(CapsuleKind.Cancelled) : new CardContent.Working(steps(exchange, r.getLine()));
        }
        TaskState.WaitingInput waitingInput = (TaskState.WaitingInput) state;
        String string3 = StringsKt.trim((CharSequence) waitingInput.getPrompt()).toString();
        List<String> options = waitingInput.getOptions();
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : options) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new CardContent.Question(string3, arrayList);
    }

    public final List<String> steps(Exchange ex, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        List<StepRow> steps = ex != null ? ex.getSteps() : null;
        if (steps == null) {
            steps = CollectionsKt.emptyList();
        }
        List<StepRow> list = steps;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((StepRow) it.next()).getText());
        }
        ArrayList arrayListPlus = arrayList;
        if (!StringsKt.isBlank(line) && !Intrinsics.areEqual(CollectionsKt.lastOrNull((List) arrayListPlus), line)) {
            arrayListPlus = CollectionsKt.plus((Collection<? extends String>) arrayListPlus, line);
        }
        return CollectionsKt.takeLast(arrayListPlus, 50);
    }

    public final String status(CapsuleKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return UiTextKt.tr(R.string.capsule_handed_over, new Object[0]);
            case 2:
                return UiTextKt.tr(R.string.takeover_title, new Object[0]);
            case 3:
                return UiTextKt.tr(R.string.chat_wait_approval, new Object[0]);
            case 4:
                return UiTextKt.tr(R.string.chat_wait_answer, new Object[0]);
            case 5:
                return UiTextKt.tr(R.string.takeover_title, new Object[0]);
            case 6:
                return UiTextKt.tr(R.string.capsule_hold, new Object[0]);
            case 7:
                return UiTextKt.tr(R.string.capsule_running, new Object[0]);
            case 8:
                return UiTextKt.tr(R.string.capsule_done, new Object[0]);
            case 9:
                return UiTextKt.tr(R.string.capsule_failed, new Object[0]);
            case 10:
                return UiTextKt.tr(R.string.capsule_stopped, new Object[0]);
            case 11:
                return UiTextKt.tr(R.string.kept_capsule, new Object[0]);
            case 12:
                return UiTextKt.tr(R.string.notice_hint_title, new Object[0]);
            case 13:
                return "Mika";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean showsScreen(CardContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return (content instanceof CardContent.Working) || (content instanceof CardContent.Takeover) || (content instanceof CardContent.Held);
    }
}
