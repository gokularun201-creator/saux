package com.wangzan101.mika.capsule;

import com.wangzan101.mika.R;
import com.wangzan101.mika.chat.ui.ChatEvidenceKt;
import com.wangzan101.mika.chat.ui.ChatTurnKt;
import com.wangzan101.mika.chat.ui.ChatUiStateKt;
import com.wangzan101.mika.chat.ui.Exchange;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CapsuleThread.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JV\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\t0\u0012J0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\u0015\u001a\u00020\u00102\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\n2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ2\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\u001c\u001a\u00020\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ>\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\t2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010#\u001a\u00020$H\u0002J\u001c\u0010%\u001a\u00020\u00102\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\u0006\u0010 \u001a\u00020!J.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\t2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleThreads;", "", "<init>", "()V", "PAGE", "", "build", "Lcom/wangzan101/mika/capsule/ChatThread;", "past", "", "Lcom/wangzan101/mika/capsule/PastTurn;", "shown", "live", "Lcom/wangzan101/mika/capsule/CardRun;", "summarizing", "", "", "livePlaces", "Lkotlin/Function1;", "liveTail", "runs", TerminalActivity.EXTRA_CONVERSATION, "recorded", "pastItems", "Lcom/wangzan101/mika/capsule/ThreadItem;", "index", "t", "liveItems", "r", "places", "ended", "base", "kind", "Lcom/wangzan101/mika/capsule/CapsuleKind;", TaskService.EXTRA_ANSWER, "pending", "", "appLine", "acts", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "appLabel", "SITE_PREFIX", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleThreads {
    public static final int $stable = 0;
    public static final CapsuleThreads INSTANCE = new CapsuleThreads();
    public static final int PAGE = 10;
    private static final String SITE_PREFIX = "网站 ";

    /* JADX INFO: compiled from: CapsuleThread.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CapsuleKind.values().length];
            try {
                iArr[CapsuleKind.Done.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CapsuleKind.Failed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CapsuleThreads() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChatThread build$default(CapsuleThreads capsuleThreads, List list, int i, List list2, Set set, Function1 function1, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            set = SetsKt.emptySet();
        }
        Set set2 = set;
        if ((i2 & 16) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.capsule.CapsuleThreads$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return CapsuleThreads.build$lambda$0((CardRun) obj2);
                }
            };
        }
        return capsuleThreads.build(list, i, list2, set2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List build$lambda$0(CardRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.emptyList();
    }

    public final ChatThread build(List<PastTurn> past, int shown, List<CardRun> live, Set<String> summarizing, Function1<? super CardRun, ? extends List<String>> livePlaces) {
        String goal;
        CapsuleRun run;
        Turn turn;
        Intrinsics.checkNotNullParameter(past, "past");
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(summarizing, "summarizing");
        Intrinsics.checkNotNullParameter(livePlaces, "livePlaces");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(past.size() - shown, 0);
        IntRange intRangeUntil = RangesKt.until(iCoerceAtLeast, past.size());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            CollectionsKt.addAll(arrayList, INSTANCE.pastItems(iNextInt, past.get(iNextInt), summarizing));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (CardRun cardRun : live) {
            CollectionsKt.addAll(arrayList3, INSTANCE.liveItems(cardRun, livePlaces.invoke(cardRun), summarizing));
        }
        List listPlus = CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3);
        PastTurn pastTurn = (PastTurn) CollectionsKt.firstOrNull((List) past);
        String str = null;
        if (pastTurn == null || (turn = pastTurn.getTurn()) == null || (goal = turn.getUserText()) == null) {
            CardRun cardRun2 = (CardRun) CollectionsKt.firstOrNull((List) live);
            goal = (cardRun2 == null || (run = cardRun2.getRun()) == null) ? null : run.getGoal();
        }
        boolean z = iCoerceAtLeast > 0;
        if (goal != null && !StringsKt.isBlank(goal)) {
            str = goal;
        }
        return new ChatThread(listPlus, z, str);
    }

    public final List<CardRun> liveTail(List<CardRun> runs, String conversationId, Set<String> recorded) {
        Intrinsics.checkNotNullParameter(runs, "runs");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(recorded, "recorded");
        ArrayList arrayList = new ArrayList();
        for (Object obj : runs) {
            CardRun cardRun = (CardRun) obj;
            if (Intrinsics.areEqual(cardRun.getRun().getConversationId(), conversationId)) {
                String runId = cardRun.getRun().getRunId();
                if (runId != null ? !recorded.contains(runId) : cardRun.getKind().getActive()) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((CardRun) obj2).getKind().getActive()) {
                arrayList2.add(obj2);
            } else {
                arrayList3.add(obj2);
            }
        }
        Pair pair = new Pair(arrayList2, arrayList3);
        return CollectionsKt.plus((Collection) CollectionsKt.reversed((List) pair.component2()), (Iterable) pair.component1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List pastItems$default(CapsuleThreads capsuleThreads, int i, PastTurn pastTurn, Set set, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            set = SetsKt.emptySet();
        }
        return capsuleThreads.pastItems(i, pastTurn, set);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0168  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b0  */
    public final List<ThreadItem> pastItems(int index, PastTurn t, Set<String> summarizing) {
        String str;
        CapsuleKind capsuleKind;
        String strFailure;
        ThreadItem.Answer answer;
        ThreadItem.Answer answer2;
        Intrinsics.checkNotNullParameter(t, "t");
        Intrinsics.checkNotNullParameter(summarizing, "summarizing");
        Turn turn = t.getTurn();
        String runId = turn.getRunId();
        if (runId == null || (str = "r" + runId) == null) {
            str = PhoneGroupKt.PHONE_SNAPSHOT_PREFIX + index;
        }
        String str2 = str;
        if (Conversation.INSTANCE.replied(turn)) {
            capsuleKind = CapsuleKind.Done;
        } else {
            capsuleKind = Intrinsics.areEqual(turn.getStatus(), RemoteStatus.CANCELLED) ? CapsuleKind.Cancelled : CapsuleKind.Failed;
        }
        CapsuleKind capsuleKind2 = capsuleKind;
        int i = WhenMappings.$EnumSwitchMapping$0[capsuleKind2.ordinal()];
        boolean z = true;
        String str3 = null;
        if (i == 1) {
            strFailure = (String) ChatEvidenceKt.answerParts$default(turn.getOutcome(), null, 2, null).getFirst();
        } else if (i == 2) {
            strFailure = DeskTurn.INSTANCE.failure(turn);
            if (strFailure == null) {
                strFailure = turn.getOutcome();
            }
        } else {
            strFailure = Conversation.INSTANCE.stopSummary(turn);
            if (strFailure == null) {
                strFailure = "";
            }
        }
        String userText = turn.getUserText();
        String str4 = !StringsKt.isBlank(userText) ? userText : null;
        List listListOfNotNull = CollectionsKt.listOfNotNull(str4 != null ? new ThreadItem.User(str2 + "-u0", str4, null, 4, null) : null);
        Iterable iterableWithIndex = CollectionsKt.withIndex(turn.getSteers());
        ArrayList<IndexedValue> arrayList = new ArrayList();
        for (Object obj : iterableWithIndex) {
            if (!StringsKt.isBlank((CharSequence) ((IndexedValue) obj).getValue())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (IndexedValue indexedValue : arrayList) {
            int index2 = indexedValue.getIndex();
            String str5 = (String) indexedValue.component2();
            ThreadItem[] threadItemArr = new ThreadItem[3];
            String str6 = (String) CollectionsKt.getOrNull(turn.getFinishedReplies(), index2);
            if (str6 == null) {
                answer = null;
            } else {
                String str7 = !StringsKt.isBlank(str6) ? str6 : str3;
                if (str7 != null) {
                    answer = new ThreadItem.Answer(str2 + "-f" + (index2 + 1), str7, false, false, 12, null);
                } else {
                    answer = null;
                }
            }
            threadItemArr[0] = answer;
            String str8 = (String) CollectionsKt.getOrNull(turn.getInterruptedReplies(), index2);
            if (str8 == null) {
                answer2 = null;
            } else {
                String str9 = !StringsKt.isBlank(str8) ? str8 : null;
                if (str9 != null) {
                    answer2 = new ThreadItem.Answer(str2 + "-c" + (index2 + 1), str9, false, true, 4, null);
                } else {
                    answer2 = null;
                }
            }
            z = true;
            threadItemArr[1] = answer2;
            threadItemArr[2] = new ThreadItem.User(str2 + "-u" + (index2 + 1), str5, null, 4, null);
            CollectionsKt.addAll(arrayList2, CollectionsKt.listOfNotNull((Object[]) threadItemArr));
            str3 = null;
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) listListOfNotNull, (Iterable) arrayList2), (Iterable) ended(str2, capsuleKind2, t.getPlaces(), strFailure, (capsuleKind2 == CapsuleKind.Cancelled && CollectionsKt.contains(summarizing, turn.getRunId())) ? z : false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List liveItems$default(CapsuleThreads capsuleThreads, CardRun cardRun, List list, Set set, int i, Object obj) {
        if ((i & 4) != 0) {
            set = SetsKt.emptySet();
        }
        return capsuleThreads.liveItems(cardRun, list, set);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x02df  */
    public final List<ThreadItem> liveItems(CardRun r, List<String> places, Set<String> summarizing) {
        String str;
        ThreadItem.Note note;
        ThreadItem.Note answer;
        String draft;
        List<ThreadItem> listListOfNotNull;
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(places, "places");
        Intrinsics.checkNotNullParameter(summarizing, "summarizing");
        CapsuleRun run = r.getRun();
        String runId = run.getRunId();
        if (runId == null || (str = "r" + runId) == null) {
            str = "l" + run.getKey();
        }
        String str2 = str;
        boolean z = r.getKind() == CapsuleKind.NeedTakeover || r.getKind() == CapsuleKind.NeedConfirm || r.getKind() == CapsuleKind.NeedAnswer || r.getKind() == CapsuleKind.NeedStep || r.getKind() == CapsuleKind.Held;
        Pair<List<SteerNote>, List<SteerNote>> pairSteersAroundDraft = ChatTurnKt.steersAroundDraft(run.getSteers());
        List<SteerNote> listComponent1 = pairSteersAroundDraft.component1();
        List<SteerNote> listComponent2 = pairSteersAroundDraft.component2();
        String goal = run.getGoal();
        ThreadItem.Note note2 = null;
        String str3 = !StringsKt.isBlank(goal) ? goal : null;
        List listListOfNotNull2 = CollectionsKt.listOfNotNull(str3 != null ? new ThreadItem.User(str2 + "-u0", str3, null, 4, null) : null);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listComponent1.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, liveItems$steer(str2, z, (SteerNote) it.next()));
        }
        List listPlus = CollectionsKt.plus((Collection) listListOfNotNull2, (Iterable) arrayList);
        TaskState state = run.getState();
        if (state instanceof TaskState.Succeeded) {
            listListOfNotNull = ended$default(this, str2, CapsuleKind.Done, places, ((TaskState.Succeeded) state).getAnswer(), false, 16, null);
        } else if (state instanceof TaskState.Failed) {
            listListOfNotNull = ended$default(this, str2, CapsuleKind.Failed, places, ((TaskState.Failed) state).getReason(), false, 16, null);
        } else if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
            listListOfNotNull = ended(str2, CapsuleKind.Cancelled, places, "", CollectionsKt.contains(summarizing, run.getRunId()));
        } else {
            ThreadItem.Note note3 = !places.isEmpty() ? new ThreadItem.Note(str2 + "-n", appLine(places, r.getKind()), r.getKind()) : null;
            CardContent cardContentContent = CapsuleCards.INSTANCE.content(r);
            if (cardContentContent instanceof CardContent.Question) {
                answer = new ThreadItem.Answer(str2 + "-a", ((CardContent.Question) cardContentContent).getPrompt(), false, false, 12, null);
            } else if (cardContentContent instanceof CardContent.Confirm) {
                CardContent.Confirm confirm = (CardContent.Confirm) cardContentContent;
                answer = new ThreadItem.Answer(str2 + "-a", confirm.getTitle() + StringUtils.LF + confirm.getBody(), false, false, 12, null);
            } else if (!(cardContentContent instanceof CardContent.Takeover)) {
                if (cardContentContent instanceof CardContent.Held) {
                    answer = new ThreadItem.Note(str2 + "-a", ((CardContent.Held) cardContentContent).getWhy(), r.getKind());
                } else {
                    Exchange exchange = run.getExchange();
                    if (exchange == null || (draft = exchange.getDraft()) == null) {
                        note = new ThreadItem.Note(str2 + "-a", r.getLine(), r.getKind());
                        if (note3 == null && !StringsKt.isBlank(r.getLine())) {
                            note2 = note;
                        }
                        answer = note2;
                    } else {
                        String str4 = !StringsKt.isBlank(draft) ? draft : null;
                        if (str4 != null) {
                            answer = new ThreadItem.Answer(str2 + "-a", str4, true, false, 8, null);
                        } else {
                            note = new ThreadItem.Note(str2 + "-a", r.getLine(), r.getKind());
                            if (note3 == null) {
                                note2 = note;
                            }
                            answer = note2;
                        }
                    }
                }
            } else {
                String str5 = str2 + "-a";
                CardContent.Takeover takeover = (CardContent.Takeover) cardContentContent;
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{takeover.getNeed(), takeover.getBody()});
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listListOf) {
                    if (!StringsKt.isBlank((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                answer = new ThreadItem.Answer(str5, CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null), false, false, 12, null);
            }
            listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new ThreadItem[]{note3, answer});
        }
        List listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) listListOfNotNull);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = listComponent2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList3, liveItems$steer(str2, z, (SteerNote) it2.next()));
        }
        return CollectionsKt.plus((Collection) listPlus2, (Iterable) arrayList3);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003f  */
    private static final List<ThreadItem> liveItems$steer(String str, boolean z, SteerNote steerNote) {
        ThreadItem.Answer answer;
        ThreadItem[] threadItemArr = new ThreadItem[3];
        String finished = steerNote.getFinished();
        ThreadItem.Answer answer2 = null;
        if (finished == null) {
            answer = null;
        } else {
            String str2 = !StringsKt.isBlank(finished) ? finished : null;
            if (str2 != null) {
                answer = new ThreadItem.Answer(str + "-f" + steerNote.getId(), str2, false, false, 12, null);
            } else {
                answer = null;
            }
        }
        threadItemArr[0] = answer;
        String interrupted = steerNote.getInterrupted();
        if (interrupted != null) {
            String str3 = !StringsKt.isBlank(interrupted) ? interrupted : null;
            if (str3 != null) {
                answer2 = new ThreadItem.Answer(str + "-c" + steerNote.getId(), str3, false, true, 4, null);
            }
        }
        threadItemArr[1] = answer2;
        threadItemArr[2] = new ThreadItem.User(str + "-s" + steerNote.getId(), steerNote.getText(), ChatUiStateKt.steerLabel(steerNote.getState(), z));
        return CollectionsKt.listOfNotNull((Object[]) threadItemArr);
    }

    static /* synthetic */ List ended$default(CapsuleThreads capsuleThreads, String str, CapsuleKind capsuleKind, List list, String str2, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return capsuleThreads.ended(str, capsuleKind, list, str2, z);
    }

    private final List<ThreadItem> ended(String base, CapsuleKind kind, List<String> places, String answer, boolean pending) {
        String strStatus;
        if (places.isEmpty()) {
            strStatus = (kind == CapsuleKind.Failed || kind == CapsuleKind.Cancelled) ? CapsuleCards.INSTANCE.status(kind) : null;
        } else {
            strStatus = appLine(places, kind);
        }
        String string = StringsKt.trim((CharSequence) answer).toString();
        ThreadItem[] threadItemArr = new ThreadItem[3];
        threadItemArr[0] = strStatus != null ? new ThreadItem.Note(base + "-n", strStatus, kind) : null;
        threadItemArr[1] = (pending && string.length() == 0) ? new ThreadItem.Note(base + "-s", StatusCopy.INSTANCE.getSTOP_SUMMARIZING(), kind) : null;
        String str = string.length() > 0 ? string : null;
        threadItemArr[2] = str != null ? new ThreadItem.Answer(base + "-a", str, false, false, 12, null) : null;
        return CollectionsKt.listOfNotNull((Object[]) threadItemArr);
    }

    public final String appLine(List<String> places, CapsuleKind kind) {
        Intrinsics.checkNotNullParameter(places, "places");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return (kind == CapsuleKind.Done ? "✓ " : "") + (CollectionsKt.joinToString$default(CollectionsKt.take(places, 2), UiTextKt.tr(R.string.list_sep, new Object[0]), null, null, 0, null, null, 62, null) + (places.size() > 2 ? UiTextKt.tr(R.string.and_more, new Object[0]) : "")) + " · " + CapsuleCards.INSTANCE.status(kind);
    }

    public final List<String> places(List<RunEvent.Activity> acts, Function1<? super String, String> appLabel) {
        Intrinsics.checkNotNullParameter(acts, "acts");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = acts.iterator();
        while (it.hasNext()) {
            String target = ((RunEvent.Activity) it.next()).getTarget();
            String strInvoke = null;
            String string = target != null ? StringsKt.trim((CharSequence) target).toString() : null;
            if (string == null) {
                string = "";
            }
            if (StringsKt.startsWith$default(string, "网站 ", false, 2, (Object) null)) {
                String string2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(string, (CharSequence) "网站 ")).toString();
                strInvoke = string2.length() != 0 ? string2 : null;
            } else if (ToolsKt.getPACKAGE_NAME_RE().matches(string)) {
                strInvoke = appLabel.invoke(string);
            }
            if (strInvoke != null) {
                arrayList.add(strInvoke);
            }
        }
        return CollectionsKt.distinct(arrayList);
    }
}
