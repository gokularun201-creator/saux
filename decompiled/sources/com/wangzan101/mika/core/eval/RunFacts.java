package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.action.ActionRisk;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.EvidenceLedger;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.PlaceKind;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: RunFacts.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fJ\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u0004\u0018\u00010\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020 H\u0002J\u0014\u0010#\u001a\u00020\u00142\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u001a\u0010$\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\fH\u0002R\u000e\u0010\u001a\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/core/eval/RunFacts;", "", "<init>", "()V", "ledger", "Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "tools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "evidence", "", TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "appsSeen", "appsLaunched", "takeoverBarrier", "appsWrittenIn", "isFinalAnswer", "", "e", "answerOf", "r", "Lcom/wangzan101/mika/core/run/record/RunEvent$ModelReply;", "actedOutward", "LEGACY_FINISH", "OUTWARD_RISKS", "", "TAKEOVER_STATE", "READ", "appOf", "Lcom/wangzan101/mika/core/run/record/RunEvent$Observed;", "PACKAGE", "Lkotlin/text/Regex;", "stoppedAtGate", "arg", "key", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunFacts {
    public static final RunFacts INSTANCE = new RunFacts();
    public static final String LEGACY_FINISH = "finish";
    private static final Set<String> OUTWARD_RISKS;
    private static final Regex PACKAGE;
    private static final String READ;
    private static final String TAKEOVER_STATE = "waiting_takeover";

    private RunFacts() {
    }

    public final EvidenceLedger ledger(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        return RecordedEvidence.INSTANCE.ledger(events, tools);
    }

    public final List<String> evidence(List<? extends RunEvent> events, ToolIndex tools, String goal, String answer) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        List<Observation> listForAnswer = ledger(events, tools).forAnswer(goal, answer);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listForAnswer, 10));
        Iterator<T> it = listForAnswer.iterator();
        while (it.hasNext()) {
            arrayList.add(((Observation) it.next()).getText());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    public final List<String> appsSeen(List<? extends RunEvent> events, ToolIndex tools) {
        String strArg;
        RunEvent.ModelReply modelReply;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        ArrayList arrayList = new ArrayList();
        for (RunEvent runEvent : events) {
            if (runEvent instanceof RunEvent.Observed) {
                RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                if (Intrinsics.areEqual(observed.getKind(), READ)) {
                    strArg = INSTANCE.appOf(observed);
                } else if (runEvent instanceof RunEvent.ModelReply) {
                    modelReply = (RunEvent.ModelReply) runEvent;
                    if (modelReply.getActed() || tools.verb(modelReply.getTool()) != Verb.LaunchApp) {
                        strArg = null;
                    } else {
                        strArg = INSTANCE.arg(modelReply, MainScreenWatch.KEY_PACKAGE);
                    }
                } else {
                    strArg = null;
                }
            } else if (runEvent instanceof RunEvent.ModelReply) {
                modelReply = (RunEvent.ModelReply) runEvent;
                if (modelReply.getActed()) {
                    strArg = null;
                } else {
                    strArg = null;
                }
            } else {
                strArg = null;
            }
            if (strArg != null) {
                arrayList.add(strArg);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0044  */
    public final List<String> appsLaunched(List<? extends RunEvent> events, ToolIndex tools) {
        String strArg;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        ArrayList arrayList = new ArrayList();
        for (RunEvent runEvent : events) {
            if (runEvent instanceof RunEvent.ModelReply) {
                RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                if (modelReply.getActed() && tools.verb(modelReply.getTool()) == Verb.LaunchApp) {
                    strArg = INSTANCE.arg(modelReply, MainScreenWatch.KEY_PACKAGE);
                } else {
                    strArg = null;
                }
            } else {
                strArg = null;
            }
            if (strArg != null) {
                arrayList.add(strArg);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.distinct(arrayList2);
    }

    public final List<String> appsWrittenIn(List<? extends RunEvent> events, ToolIndex tools) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        ArrayList arrayList = new ArrayList();
        String strAppOf = null;
        for (RunEvent runEvent : events) {
            if (runEvent instanceof RunEvent.Observed) {
                RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                if (Intrinsics.areEqual(observed.getKind(), READ)) {
                    strAppOf = appOf(observed);
                }
            }
            if (runEvent instanceof RunEvent.ModelReply) {
                RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                if (modelReply.getActed() && tools.verb(modelReply.getTool()) == Verb.TypeText && strAppOf != null) {
                    String str = PACKAGE.matches(strAppOf) ? strAppOf : null;
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return CollectionsKt.distinct(arrayList);
    }

    public final boolean isFinalAnswer(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof RunEvent.ModelReply) {
            RunEvent.ModelReply modelReply = (RunEvent.ModelReply) e;
            if (modelReply.getActed() && (Intrinsics.areEqual(modelReply.getTool(), LEGACY_FINISH) || (modelReply.getTool() == null && !StringsKt.isBlank(modelReply.getText())))) {
                return true;
            }
        }
        return false;
    }

    public final String answerOf(RunEvent.ModelReply r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(r.getTool(), LEGACY_FINISH)) {
            return arg(r, TaskService.EXTRA_ANSWER);
        }
        String text = r.getText();
        if (StringsKt.isBlank(text)) {
            return null;
        }
        return text;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0054 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final boolean actedOutward(List<? extends RunEvent> events) {
        RunEvent.ModelReply modelReply;
        Intrinsics.checkNotNullParameter(events, "events");
        List<? extends RunEvent> list = events;
        boolean z = list instanceof Collection;
        if (z && list.isEmpty()) {
            if (z) {
                for (RunEvent runEvent : list) {
                    if (runEvent instanceof RunEvent.ModelReply) {
                        modelReply = (RunEvent.ModelReply) runEvent;
                        if (modelReply.getActed()) {
                            continue;
                        }
                    }
                }
            } else {
                while (r4.hasNext()) {
                    if (runEvent instanceof RunEvent.ModelReply) {
                        modelReply = (RunEvent.ModelReply) runEvent;
                        if (modelReply.getActed()) {
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        for (RunEvent runEvent2 : list) {
            if (runEvent2 instanceof RunEvent.Approval) {
                RunEvent.Approval approval = (RunEvent.Approval) runEvent2;
                if (!Intrinsics.areEqual(approval.getDecision(), "allowed") || !OUTWARD_RISKS.contains(approval.getRisk())) {
                }
            }
        }
        if (z || !list.isEmpty()) {
            while (r4.hasNext()) {
                if (runEvent instanceof RunEvent.ModelReply) {
                    modelReply = (RunEvent.ModelReply) runEvent;
                    if (modelReply.getActed() || !Intrinsics.areEqual(modelReply.getTool(), "hand_to_user") || !Intrinsics.areEqual(INSTANCE.arg(modelReply, HelperHandoff.KEY_REASON), AgentLoop.PAYMENT)) {
                    }
                }
            }
        }
        return false;
        return true;
    }

    static {
        EnumEntries<ActionRisk> entries = ActionRisk.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ActionRisk actionRisk : entries) {
            if (actionRisk.getOutward()) {
                arrayList.add(actionRisk);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ActionRisk) it.next()).name());
        }
        OUTWARD_RISKS = CollectionsKt.toSet(arrayList3);
        READ = ObsKind.Read.getWire();
        PACKAGE = new Regex("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z0-9_]+)+$");
    }

    private final String appOf(RunEvent.Observed e) {
        Place place = e.getPlace();
        if (place == null) {
            return null;
        }
        if (place.getKind() != PlaceKind.App) {
            place = null;
        }
        if (place != null) {
            return place.getName();
        }
        return null;
    }

    private final String arg(RunEvent.ModelReply r, String key) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            RunFacts runFacts = this;
            Json.Companion companion2 = Json.INSTANCE;
            String argsJson = r.getArgsJson();
            if (argsJson == null) {
                argsJson = "";
            }
            JsonElement toJsonElement = companion2.parseToJsonElement(argsJson);
            Intrinsics.checkNotNull(toJsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
            Object obj = ((JsonObject) toJsonElement).get((Object) key);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            objM9749constructorimpl = Result.m9749constructorimpl(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final String takeoverBarrier(List<? extends RunEvent> events, ToolIndex tools) {
        Integer next;
        Object next2;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Iterator<? extends RunEvent> it = events.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            RunEvent next3 = it.next();
            if ((next3 instanceof RunEvent.State) && Intrinsics.areEqual(((RunEvent.State) next3).getName(), TAKEOVER_STATE)) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return null;
        }
        Iterator<Integer> it2 = RangesKt.downTo(i - 1, 0).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(events.get(next.intValue()) instanceof RunEvent.Barrier));
        Integer num = next;
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Iterable iterableUntil = RangesKt.until(iIntValue + 1, i);
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            Iterator it3 = iterableUntil.iterator();
            while (it3.hasNext()) {
                RunEvent runEvent = events.get(((IntIterator) it3).nextInt());
                if (runEvent instanceof RunEvent.ModelReply) {
                    RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                    if (modelReply.getActed() && tools.verb(modelReply.getTool()) != Verb.HandToUser) {
                        return null;
                    }
                }
            }
        }
        RunEvent runEvent2 = events.get(iIntValue);
        Intrinsics.checkNotNull(runEvent2, "null cannot be cast to non-null type com.wangzan101.mika.core.run.record.RunEvent.Barrier");
        String kind = ((RunEvent.Barrier) runEvent2).getKind();
        IntProgression intProgressionDownTo = RangesKt.downTo(iIntValue - 1, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intProgressionDownTo, 10));
        Iterator<Integer> it4 = intProgressionDownTo.iterator();
        while (it4.hasNext()) {
            arrayList.add(events.get(((IntIterator) it4).nextInt()));
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            RunEvent runEvent3 = (RunEvent) next2;
            if ((runEvent3 instanceof RunEvent.Observed) && Intrinsics.areEqual(((RunEvent.Observed) runEvent3).getKind(), READ)) {
                break;
            }
        }
        RunEvent.Observed observed = next2 instanceof RunEvent.Observed ? (RunEvent.Observed) next2 : null;
        if (observed != null && BarrierSignals.INSTANCE.shows(kind, StringsKt.lines(observed.getText()))) {
            return kind;
        }
        return null;
    }

    public final boolean stoppedAtGate(List<? extends RunEvent> events) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(events, "events");
        ListIterator<? extends RunEvent> listIterator = events.listIterator(events.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            RunEvent runEventPrevious = listIterator.previous();
            if (runEventPrevious instanceof RunEvent.Confirmation) {
                RunEvent.Confirmation confirmation = (RunEvent.Confirmation) runEventPrevious;
                if (!Intrinsics.areEqual(confirmation.getDecision(), "required") && !Intrinsics.areEqual(confirmation.getDecision(), "mismatch")) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
        }
        Object orNull = CollectionsKt.getOrNull(events, iNextIndex);
        RunEvent.Confirmation confirmation2 = orNull instanceof RunEvent.Confirmation ? (RunEvent.Confirmation) orNull : null;
        if (confirmation2 == null) {
            return false;
        }
        if (!Intrinsics.areEqual(confirmation2.getDecision(), "declined") && !Intrinsics.areEqual(confirmation2.getDecision(), "declined_before")) {
            return false;
        }
        List<RunEvent> listDrop = CollectionsKt.drop(events, iNextIndex + 1);
        if ((listDrop instanceof Collection) && listDrop.isEmpty()) {
            return false;
        }
        for (RunEvent runEvent : listDrop) {
            if ((runEvent instanceof RunEvent.TaskEnded) && !Intrinsics.areEqual(((RunEvent.TaskEnded) runEvent).getOutcome(), RemoteStatus.CANCELLED)) {
                return true;
            }
        }
        return false;
    }
}
