package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.cap.phone.setup.PhoneSetupPrompt;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.SteerState;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatRows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a1\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\u0010\t\u001aW\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0000¢\u0006\u0002\u0010\u0012\u001aQ\u0010\u0013\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0000¢\u0006\u0002\u0010\u0014\u001a\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0000\u001a\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0001H\u0000\u001a-\u0010\u001e\u001a\u0004\u0018\u00010\u00182\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\u0010\u001f\u001a \u0010 \u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010!\u001a\u00020\"H\u0000\u001a\u001a\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0001H\u0002\u001a\u0018\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\bH\u0002\"\u000e\u0010\u0017\u001a\u00020\u0018X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0018*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0018\u0010'\u001a\u00020\u0001*\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"phoneSetupRow", "", "need", "Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;", TerminalActivity.EXTRA_CONVERSATION, "", "exchanges", "", "Lcom/wangzan101/mika/chat/ui/Exchange;", "(Lcom/wangzan101/mika/cap/phone/setup/PhoneSetupPrompt$Need;Ljava/lang/String;Ljava/util/List;)Ljava/lang/Integer;", "chatItemKeys", AppsAfterTask.KEY_KEPT, "Lcom/wangzan101/mika/cap/web/KeptPage;", "hasBlocked", "", "calls", "Lcom/wangzan101/mika/chat/ui/CallMarks;", "needs", "(Ljava/util/List;Lcom/wangzan101/mika/cap/web/KeptPage;Ljava/lang/Integer;ZLcom/wangzan101/mika/chat/ui/CallMarks;Ljava/util/List;)Ljava/util/List;", "chatItemCount", "(Ljava/util/List;Lcom/wangzan101/mika/cap/web/KeptPage;Ljava/lang/Integer;ZLcom/wangzan101/mika/chat/ui/CallMarks;Ljava/util/List;)I", "needCardKey", "taskId", "TIME_MARK_GAP_MS", "", "timeMarkKey", "index", "timeMs", "getTimeMs", "(Lcom/wangzan101/mika/chat/ui/Exchange;)Ljava/lang/Long;", "timeMarkAt", "(Ljava/util/List;ILcom/wangzan101/mika/chat/ui/CallMarks;)Ljava/lang/Long;", "chatTargetKey", "target", "Lcom/wangzan101/mika/chat/ui/ChatTarget;", "visibleSteer", "Lcom/wangzan101/mika/task/SteerNote;", "ex", "turnStartKey", "turnIndex", "getTurnIndex", "(Lcom/wangzan101/mika/chat/ui/ChatTarget;)I", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatRowsKt {
    public static final long TIME_MARK_GAP_MS = 300000;

    public static final Integer phoneSetupRow(PhoneSetupPrompt.Need need, String str, List<Exchange> exchanges) {
        int i;
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        if (need == null || exchanges.isEmpty()) {
            return null;
        }
        if (need.getConversationId() != null && !Intrinsics.areEqual(need.getConversationId(), str)) {
            return null;
        }
        String runId = need.getRunId();
        if (runId != null) {
            Iterator<Exchange> it = exchanges.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(it.next().getRunId(), runId)) {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (i >= 0) {
            return Integer.valueOf(i);
        }
        return -1;
    }

    public static /* synthetic */ List chatItemKeys$default(List list, KeptPage keptPage, Integer num, boolean z, CallMarks callMarks, List list2, int i, Object obj) {
        if ((i & 16) != 0) {
            callMarks = CallMarks.INSTANCE.getNone();
        }
        CallMarks callMarks2 = callMarks;
        if ((i & 32) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return chatItemKeys(list, keptPage, num, z, callMarks2, list2);
    }

    public static final List<String> chatItemKeys(List<Exchange> exchanges, KeptPage keptPage, Integer num, boolean z, CallMarks calls, List<String> needs) {
        String draft;
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(calls, "calls");
        Intrinsics.checkNotNullParameter(needs, "needs");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (exchanges.isEmpty() && !z && calls.isEmpty()) {
            listCreateListBuilder.add("empty");
        }
        int i = 0;
        for (Object obj : exchanges) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Exchange exchange = (Exchange) obj;
            Iterator<T> it = calls.before(i).iterator();
            while (it.hasNext()) {
                listCreateListBuilder.add(ChatCallMarksKt.getKey((CallMark) it.next()));
            }
            if (timeMarkAt(exchanges, i, calls) != null) {
                listCreateListBuilder.add(timeMarkKey(i));
            }
            if (exchange.getDeskReply() != null) {
                if (exchange.getGoal().length() > 0) {
                    listCreateListBuilder.add("u" + i);
                }
                listCreateListBuilder.add("r" + i);
            } else {
                if (exchange.getGoal().length() > 0) {
                    listCreateListBuilder.add("u" + i);
                }
                boolean z2 = ChatTurnKt.isActive(exchange.getStatus()) && !(Intrinsics.areEqual(exchange.getStatus(), ExchangeStatus.Working.INSTANCE) && (draft = exchange.getDraft()) != null && !StringsKt.isBlank(draft));
                if (!z2) {
                    List<SteerNote> steers = exchange.getSteers();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : steers) {
                        if (((SteerNote) obj2).getState() != SteerState.Withdrawn) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        listCreateListBuilder.add("m" + i + "-" + ((SteerNote) it2.next()).getId());
                    }
                }
                if (z2) {
                    listCreateListBuilder.add("s" + i);
                }
                String draft2 = exchange.getDraft();
                if (draft2 != null && !StringsKt.isBlank(draft2)) {
                    listCreateListBuilder.add("d" + i);
                }
                listCreateListBuilder.add("r" + i);
                if (KeptRow.INSTANCE.of(exchange, keptPage) != null) {
                    listCreateListBuilder.add("k" + i);
                }
                if (!exchange.getFiles().isEmpty()) {
                    listCreateListBuilder.add("f" + i);
                }
                if (exchange.getRunId() != null && (!exchange.getMemoryNotes().isEmpty() || !exchange.getSkillNotes().isEmpty())) {
                    listCreateListBuilder.add("m" + i);
                }
                if (num != null && num.intValue() == i) {
                    listCreateListBuilder.add("ps" + i);
                }
            }
            i = i2;
        }
        Iterator<T> it3 = calls.getTail().iterator();
        while (it3.hasNext()) {
            listCreateListBuilder.add(ChatCallMarksKt.getKey((CallMark) it3.next()));
        }
        Iterator<T> it4 = needs.iterator();
        while (it4.hasNext()) {
            listCreateListBuilder.add(needCardKey((String) it4.next()));
        }
        if (num != null && num.intValue() == -1 && !exchanges.isEmpty()) {
            listCreateListBuilder.add("phone-setup");
        }
        if (z) {
            listCreateListBuilder.add("blocked");
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public static /* synthetic */ int chatItemCount$default(List list, KeptPage keptPage, Integer num, boolean z, CallMarks callMarks, List list2, int i, Object obj) {
        if ((i & 16) != 0) {
            callMarks = CallMarks.INSTANCE.getNone();
        }
        CallMarks callMarks2 = callMarks;
        if ((i & 32) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return chatItemCount(list, keptPage, num, z, callMarks2, list2);
    }

    public static final int chatItemCount(List<Exchange> exchanges, KeptPage keptPage, Integer num, boolean z, CallMarks calls, List<String> needs) {
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(calls, "calls");
        Intrinsics.checkNotNullParameter(needs, "needs");
        return chatItemKeys(exchanges, keptPage, num, z, calls, needs).size();
    }

    public static final String needCardKey(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return "need-" + taskId;
    }

    public static final String timeMarkKey(int i) {
        return "t" + i;
    }

    public static final Long getTimeMs(Exchange exchange) {
        Intrinsics.checkNotNullParameter(exchange, "<this>");
        Long atMs = exchange.getAtMs();
        if (atMs != null) {
            return atMs;
        }
        Long lValueOf = Long.valueOf(exchange.getStartedAt());
        if (lValueOf.longValue() > 0) {
            return lValueOf;
        }
        return null;
    }

    public static final Long timeMarkAt(List<Exchange> exchanges, int i, CallMarks calls) {
        Exchange exchange;
        Long timeMs;
        Long timeMs2;
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(calls, "calls");
        if (!calls.before(i).isEmpty() || (exchange = (Exchange) CollectionsKt.getOrNull(exchanges, i)) == null || (timeMs = getTimeMs(exchange)) == null) {
            return null;
        }
        long jLongValue = timeMs.longValue();
        Iterator<Integer> it = RangesKt.downTo(i - 1, 0).iterator();
        do {
            if (!it.hasNext()) {
                timeMs2 = null;
                break;
            }
            timeMs2 = getTimeMs(exchanges.get(((IntIterator) it).nextInt()));
        } while (timeMs2 == null);
        Long lValueOf = Long.valueOf(jLongValue);
        lValueOf.longValue();
        if (timeMs2 == null || jLongValue - timeMs2.longValue() > 300000) {
            return lValueOf;
        }
        return null;
    }

    public static final String chatTargetKey(List<Exchange> exchanges, ChatTarget target) {
        String draft;
        Intrinsics.checkNotNullParameter(exchanges, "exchanges");
        Intrinsics.checkNotNullParameter(target, "target");
        boolean z = target instanceof ChatTarget.Call;
        if (z) {
            return ChatCallMarksKt.callStartKey(((ChatTarget.Call) target).getCallId());
        }
        int turnIndex = getTurnIndex(target);
        Exchange exchange = (Exchange) CollectionsKt.getOrNull(exchanges, turnIndex);
        if (exchange == null) {
            return null;
        }
        if (target instanceof ChatTarget.Message) {
            ChatTarget.Message message = (ChatTarget.Message) target;
            Integer steerIndex = message.getSteerIndex();
            SteerNote steerNoteVisibleSteer = steerIndex != null ? visibleSteer(exchange, steerIndex.intValue()) : null;
            return (message.getSteerIndex() == null || steerNoteVisibleSteer == null || (ChatTurnKt.isActive(exchange.getStatus()) && (!Intrinsics.areEqual(exchange.getStatus(), ExchangeStatus.Working.INSTANCE) || (draft = exchange.getDraft()) == null || StringsKt.isBlank(draft)))) ? turnStartKey(turnIndex, exchange) : "m" + turnIndex + "-" + steerNoteVisibleSteer.getId();
        }
        if (target instanceof ChatTarget.Reply) {
            return turnStartKey(turnIndex, exchange);
        }
        if (target instanceof ChatTarget.Files) {
            return !exchange.getFiles().isEmpty() ? "f" + turnIndex : turnStartKey(turnIndex, exchange);
        }
        if (target instanceof ChatTarget.Status) {
            return "r" + turnIndex;
        }
        if (!z) {
            throw new NoWhenBranchMatchedException();
        }
        return ChatCallMarksKt.callStartKey(((ChatTarget.Call) target).getCallId());
    }

    private static final SteerNote visibleSteer(Exchange exchange, int i) {
        List<SteerNote> steers = exchange.getSteers();
        ArrayList arrayList = new ArrayList();
        for (Object obj : steers) {
            if (((SteerNote) obj).getState() != SteerState.Withdrawn) {
                arrayList.add(obj);
            }
        }
        return (SteerNote) CollectionsKt.getOrNull(arrayList, i);
    }

    private static final String turnStartKey(int i, Exchange exchange) {
        return (exchange.getGoal().length() > 0 ? new StringBuilder("u") : new StringBuilder("r")).append(i).toString();
    }

    private static final int getTurnIndex(ChatTarget chatTarget) {
        if (chatTarget instanceof ChatTarget.Message) {
            return ((ChatTarget.Message) chatTarget).getTurnIndex();
        }
        if (chatTarget instanceof ChatTarget.Reply) {
            return ((ChatTarget.Reply) chatTarget).getTurnIndex();
        }
        if (chatTarget instanceof ChatTarget.Files) {
            return ((ChatTarget.Files) chatTarget).getTurnIndex();
        }
        if (chatTarget instanceof ChatTarget.Status) {
            return ((ChatTarget.Status) chatTarget).getTurnIndex();
        }
        if (chatTarget instanceof ChatTarget.Call) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }
}
