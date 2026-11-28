package com.wangzan101.mika.task.ui;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunMetrics;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.ui.StatusCopy;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.components.TileTone;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RunTimelineViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aBh\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012 \b\u0002\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\t\u0012#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/task/ui/RunTimelineViewModel;", "", "store", "Lcom/wangzan101/mika/record/RunStore;", "runId", "", "toolLabels", "Lcom/wangzan101/mika/ui/ToolLabels;", "resolveMemory", "Lkotlin/Function1;", "", "alive", "Lkotlin/ParameterName;", "name", "", "<init>", "(Lcom/wangzan101/mika/record/RunStore;Ljava/lang/String;Lcom/wangzan101/mika/ui/ToolLabels;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getRunId", "()Ljava/lang/String;", "load", "Lcom/wangzan101/mika/task/ui/TimelineUi;", "screen", "Ljava/io/File;", "screenshotId", "", "usageLog", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunTimelineViewModel {
    public static final int SAID_MAX = 80;
    private final Function1<String, Boolean> alive;
    private final Function1<List<String>, List<String>> resolveMemory;
    private final String runId;
    private final RunStore store;
    private final ToolLabels toolLabels;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> DETAIL_KEYS = CollectionsKt.listOf((Object[]) new String[]{"text", MainScreenWatch.KEY_PACKAGE, SearchIntents.EXTRA_QUERY, "key", "direction", "ref", TaskService.EXTRA_ANSWER, HelperHandoff.KEY_REASON});
    private static final Regex NOT_OK = new Regex("\"ok\"\\s*:\\s*false");
    private static final Regex NOT_COUNTED = new Regex("\"counts_as_failure\"\\s*:\\s*false");
    private static final Regex ERROR = new Regex("\"error\"\\s*:\\s*\"([a-z_]+)\"");
    private static final Regex GUARD_START = new Regex("\"guard\"\\s*:\\s*\\[");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RunTimelineViewModel(RunStore store, String runId, ToolLabels toolLabels, Function1<? super List<String>, ? extends List<String>> resolveMemory, Function1<? super String, Boolean> alive) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(toolLabels, "toolLabels");
        Intrinsics.checkNotNullParameter(resolveMemory, "resolveMemory");
        Intrinsics.checkNotNullParameter(alive, "alive");
        this.store = store;
        this.runId = runId;
        this.toolLabels = toolLabels;
        this.resolveMemory = resolveMemory;
        this.alive = alive;
    }

    public final String getRunId() {
        return this.runId;
    }

    public /* synthetic */ RunTimelineViewModel(RunStore runStore, String str, ToolLabels toolLabels, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(runStore, str, (i & 4) != 0 ? new ToolLabels(TaskToolsKt.knownTools(), null, 2, null) : toolLabels, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.ui.RunTimelineViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RunTimelineViewModel._init_$lambda$0((List) obj);
            }
        } : function1, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.task.ui.RunTimelineViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RunTimelineViewModel._init_$lambda$1((String) obj));
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0213  */
    /* JADX WARN: Code duplicated, block: B:146:0x0237  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119 A[PHI: r11
  0x0119: PHI (r11v24 java.util.List<java.lang.String>) = (r11v10 java.util.List<java.lang.String>), (r11v25 java.util.List<java.lang.String>) binds: [B:73:0x012e, B:63:0x0116] A[DONT_GENERATE, DONT_INLINE]] */
    public final TimelineUi load() {
        Object next;
        Long lValueOf;
        Object objPrevious;
        String goal;
        List<String> criteria;
        List<String> list;
        String outcome;
        String outcome2;
        String outcome3;
        List<RunEvent> list2;
        String outcome4;
        boolean z;
        boolean z2;
        String verdict;
        int i;
        Object objPrevious2;
        int i2;
        Integer stepLimit;
        Iterator<T> it = this.store.list().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((RunSummary) next).getId(), this.runId));
        RunSummary runSummary = (RunSummary) next;
        List<RunEvent> listEvents = this.store.events(this.runId);
        if (runSummary == null && listEvents.isEmpty()) {
            return TimelineUi.Expired.INSTANCE;
        }
        List<RunEvent> list3 = listEvents;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (obj instanceof RunEvent.TaskStarted) {
                arrayList.add(obj);
            }
        }
        RunEvent.TaskStarted taskStarted = (RunEvent.TaskStarted) CollectionsKt.firstOrNull((List) arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list3) {
            if (obj2 instanceof RunEvent.TaskEnded) {
                arrayList2.add(obj2);
            }
        }
        RunEvent.TaskEnded taskEnded = (RunEvent.TaskEnded) CollectionsKt.lastOrNull((List) arrayList2);
        long startedAtMs = runSummary != null ? runSummary.getStartedAtMs() : ((RunEvent) CollectionsKt.first((List) listEvents)).getAtMs();
        if (runSummary == null || (lValueOf = runSummary.getEndedAtMs()) == null) {
            lValueOf = taskEnded != null ? Long.valueOf(taskEnded.getAtMs()) : null;
        }
        RunMetrics runMetricsOf = RunMetrics.INSTANCE.of(listEvents, this.runId);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            if (obj3 instanceof RunEvent.Criteria) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ListIterator listIterator = arrayList4.listIterator(arrayList4.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((RunEvent.Criteria) objPrevious).getConfirmedIds() == null);
        RunEvent.Criteria criteria2 = (RunEvent.Criteria) objPrevious;
        if (runSummary == null || (goal = runSummary.getGoal()) == null) {
            goal = taskStarted != null ? taskStarted.getGoal() : null;
            if (goal == null) {
                goal = "";
            }
        }
        String str = goal;
        if (criteria2 == null || (criteria = criteria2.getCriteria()) == null) {
            if (runSummary == null || (criteria = runSummary.getCriteria()) == null || criteria.isEmpty()) {
                criteria = null;
            }
            if (criteria == null) {
                RunEvent.Criteria criteria3 = (RunEvent.Criteria) CollectionsKt.lastOrNull((List) arrayList4);
                List<String> criteria4 = criteria3 != null ? criteria3.getCriteria() : null;
                if (criteria4 == null) {
                    criteria4 = CollectionsKt.emptyList();
                }
                list = criteria4;
            } else {
                list = criteria;
            }
        } else {
            list = criteria;
        }
        Set<Integer> confirmedIds = criteria2 != null ? criteria2.getConfirmedIds() : null;
        Companion companion = INSTANCE;
        if (runSummary == null || (outcome = runSummary.getOutcome()) == null) {
            outcome = taskEnded != null ? taskEnded.getOutcome() : null;
        }
        if (runSummary == null || (outcome2 = runSummary.getJudged()) == null) {
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Iterator it3 = it2;
                if (next2 instanceof RunEvent.OutcomeJudged) {
                    arrayList5.add(next2);
                }
                it2 = it3;
            }
            RunEvent.OutcomeJudged outcomeJudged = (RunEvent.OutcomeJudged) CollectionsKt.lastOrNull((List) arrayList5);
            outcome2 = outcomeJudged != null ? outcomeJudged.getOutcome() : null;
        }
        String strOutcomeLabel = companion.outcomeLabel(outcome, outcome2);
        Companion companion2 = INSTANCE;
        if (runSummary == null || (outcome3 = runSummary.getOutcome()) == null) {
            outcome3 = taskEnded != null ? taskEnded.getOutcome() : null;
        }
        if (runSummary == null || (outcome4 = runSummary.getJudged()) == null) {
            ArrayList arrayList6 = new ArrayList();
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                List<RunEvent> list4 = listEvents;
                Object next3 = it4.next();
                Iterator it5 = it4;
                if (next3 instanceof RunEvent.OutcomeJudged) {
                    arrayList6.add(next3);
                }
                it4 = it5;
                listEvents = list4;
            }
            list2 = listEvents;
            RunEvent.OutcomeJudged outcomeJudged2 = (RunEvent.OutcomeJudged) CollectionsKt.lastOrNull((List) arrayList6);
            outcome4 = outcomeJudged2 != null ? outcomeJudged2.getOutcome() : null;
        } else {
            list2 = listEvents;
        }
        if (taskEnded != null) {
            z = false;
        } else if ((runSummary != null ? runSummary.getEndedAtMs() : null) == null && this.alive.invoke(this.runId).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        TileTone tileToneOutcomeTone = companion2.outcomeTone(outcome3, outcome4, z);
        if (taskEnded != null) {
            z2 = false;
        } else if ((runSummary != null ? runSummary.getEndedAtMs() : null) == null && this.alive.invoke(this.runId).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Companion companion3 = INSTANCE;
        if (runSummary == null || (verdict = runSummary.getVerdict()) == null) {
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : list3) {
                if (obj4 instanceof RunEvent.Verifier) {
                    arrayList7.add(obj4);
                }
            }
            RunEvent.Verifier verifier = (RunEvent.Verifier) CollectionsKt.lastOrNull((List) arrayList7);
            verdict = verifier != null ? verifier.getVerdict() : null;
        }
        String strVerdictLabel = companion3.verdictLabel(verdict);
        String strDuration$app_release = lValueOf != null ? INSTANCE.duration$app_release(lValueOf.longValue() - startedAtMs) : null;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it6 = list3.iterator();
            int i3 = 0;
            while (it6.hasNext()) {
                if ((((RunEvent) it6.next()) instanceof RunEvent.ModelReply) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = i3;
        }
        Integer stepLimit2 = taskStarted != null ? taskStarted.getStepLimit() : null;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj5 : list3) {
            if (obj5 instanceof RunEvent.State) {
                arrayList8.add(obj5);
            }
        }
        ArrayList arrayList9 = arrayList8;
        ListIterator listIterator2 = arrayList9.listIterator(arrayList9.size());
        do {
            if (!listIterator2.hasPrevious()) {
                objPrevious2 = null;
                break;
            }
            objPrevious2 = listIterator2.previous();
        } while (!Intrinsics.areEqual(((RunEvent.State) objPrevious2).getName(), "persona"));
        RunEvent.State state = (RunEvent.State) objPrevious2;
        String detail = state != null ? state.getDetail() : null;
        if (runMetricsOf != null) {
            int steps = runMetricsOf.getSteps();
            if (taskStarted != null && (stepLimit = taskStarted.getStepLimit()) != null) {
                steps = Math.min(steps, stepLimit.intValue());
            }
            i2 = steps;
        } else {
            i2 = 0;
        }
        Long tokenBudget = taskStarted != null ? taskStarted.getTokenBudget() : null;
        long jLongValue = 0;
        if (runMetricsOf != null) {
            if (runMetricsOf.getAllInputTokens() == null && runMetricsOf.getAllOutputTokens() == null) {
                jLongValue = runMetricsOf.getTokens();
            } else {
                Long allInputTokens = runMetricsOf.getAllInputTokens();
                long jLongValue2 = allInputTokens != null ? allInputTokens.longValue() : 0L;
                Long allOutputTokens = runMetricsOf.getAllOutputTokens();
                jLongValue = (allOutputTokens != null ? allOutputTokens.longValue() : 0L) + jLongValue2;
            }
        }
        long j = jLongValue;
        Function1<List<String>, List<String>> function1 = this.resolveMemory;
        ArrayList arrayList10 = new ArrayList();
        for (Object obj6 : list3) {
            if (obj6 instanceof RunEvent.MemoryUsed) {
                arrayList10.add(obj6);
            }
        }
        RunEvent.MemoryUsed memoryUsed = (RunEvent.MemoryUsed) CollectionsKt.lastOrNull((List) arrayList10);
        List<String> ids = memoryUsed != null ? memoryUsed.getIds() : null;
        if (ids == null) {
            ids = CollectionsKt.emptyList();
        }
        return new TimelineUi.Ready(new TimelineHeader(str, list, strOutcomeLabel, tileToneOutcomeTone, z2, strVerdictLabel, strDuration$app_release, i, stepLimit2, detail, i2, tokenBudget, j, function1.invoke(ids), runMetricsOf, confirmedIds), INSTANCE.steps$app_release(list2, new AnonymousClass1(this.toolLabels)));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.ui.RunTimelineViewModel$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunTimelineViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ToolLabels) this.receiver).label(p0);
        }
    }

    public final File screen(int screenshotId) {
        return this.store.screen(this.runId, screenshotId);
    }

    public final String usageLog() {
        return this.store.usageLog(this.runId);
    }

    /* JADX INFO: compiled from: RunTimelineViewModel.kt */
    @Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0017\u0010\u001f\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\rH\u0000¢\u0006\u0002\b!J\u001f\u0010\"\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0002\u0010%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00072\u0006\u0010 \u001a\u00020\rH\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00072\u0006\u0010 \u001a\u00020\rH\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010)2\u0006\u0010\u0017\u001a\u00020\rH\u0002J\u0010\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\rH\u0002J\u0012\u00104\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\rH\u0002J$\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\r2\b\u00108\u001a\u0004\u0018\u00010\r2\u0006\u00109\u001a\u00020$H\u0002J\u001c\u0010:\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u00010\r2\b\u00108\u001a\u0004\u0018\u00010\rH\u0002J\u0012\u0010:\u001a\u00020\r2\b\u00107\u001a\u0004\u0018\u00010\rH\u0002J\u0015\u0010;\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b<R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/¨\u0006="}, d2 = {"Lcom/wangzan101/mika/task/ui/RunTimelineViewModel$Companion;", "", "<init>", "()V", "SAID_MAX", "", "steps", "", "Lcom/wangzan101/mika/task/ui/TimelineStep;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "toolLabel", "Lkotlin/Function1;", "", "steps$app_release", "timingLabel", "t", "Lcom/wangzan101/mika/task/ui/StepTiming;", "timingLabel$app_release", "shortDuration", "ms", "", "clipSaid", "s", "DETAIL_KEYS", "detailOf", "argsJson", "NOT_OK", "Lkotlin/text/Regex;", "NOT_COUNTED", "ERROR", "failureLabel", "json", "failureLabel$app_release", "resultLabel", "changed", "", "(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "guardTags", "Lcom/wangzan101/mika/task/ui/Tag;", "guardObjects", "Lkotlinx/serialization/json/JsonObject;", "GUARD_START", "parse", "GUARD_LABELS", "", "getGUARD_LABELS", "()Ljava/util/Map;", "ERROR_LABELS", "getERROR_LABELS", "verifierTag", "verdict", "verdictLabel", "outcomeTone", "Lcom/wangzan101/mika/ui/components/TileTone;", "outcome", "judged", "running", "outcomeLabel", "duration", "duration$app_release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String steps$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it;
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List steps$app_release$default(Companion companion, List list, Function1 function1, int i, Object obj) {
            if ((i & 2) != 0) {
                function1 = new Function1() { // from class: com.wangzan101.mika.task.ui.RunTimelineViewModel$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RunTimelineViewModel.Companion.steps$lambda$0((String) obj2);
                    }
                };
            }
            return companion.steps$app_release(list, function1);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0396  */
        /* JADX WARN: Code duplicated, block: B:72:0x02f4  */
        /* JADX WARN: Code duplicated, block: B:99:0x0385  */
        public final List<TimelineStep> steps$app_release(List<? extends RunEvent> events, Function1<? super String, String> toolLabel) {
            Companion companion;
            Function1<? super String, String> function1;
            Tag tag;
            List listPlus;
            String tool;
            String detail;
            Companion companion2 = this;
            Function1<? super String, String> toolLabel2 = toolLabel;
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(toolLabel2, "toolLabel");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Iterator<? extends RunEvent> it = events.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RunEvent next = it.next();
                if (next instanceof RunEvent.ModelReply) {
                    RunEvent.ModelReply modelReply = (RunEvent.ModelReply) next;
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(modelReply.getLatencyMs(), 0L) + RangesKt.coerceAtLeast(modelReply.getRetryWaitMs(), 0L);
                    if (jCoerceAtLeast > 0) {
                        linkedHashMap2.put(Integer.valueOf(modelReply.getStep()), Long.valueOf(((Number) linkedHashMap2.getOrDefault(Integer.valueOf(modelReply.getStep()), 0L)).longValue() + jCoerceAtLeast));
                    }
                    if (modelReply.getRetryWaitMs() > 0) {
                        linkedHashMap3.put(Integer.valueOf(modelReply.getStep()), Long.valueOf(((Number) linkedHashMap3.getOrDefault(Integer.valueOf(modelReply.getStep()), 0L)).longValue() + modelReply.getRetryWaitMs()));
                    }
                    if (modelReply.getActed()) {
                        TimelineStep timelineStepSteps$at = steps$at(linkedHashMap, objectRef, modelReply.getStep());
                        List listListOf = CollectionsKt.listOf((Object[]) new String[]{timelineStepSteps$at.getSaid(), StringsKt.trim((CharSequence) modelReply.getText()).toString()});
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listListOf) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                        LinkedHashMap linkedHashMap5 = linkedHashMap;
                        Integer numValueOf = Integer.valueOf(modelReply.getStep());
                        String tool2 = modelReply.getTool();
                        function1 = toolLabel;
                        if (tool2 == null || (tool = function1.invoke(tool2)) == null) {
                            tool = timelineStepSteps$at.getTool();
                        }
                        String str = tool;
                        String argsJson = modelReply.getArgsJson();
                        companion = this;
                        if (argsJson == null || (detail = companion.detailOf(argsJson)) == null) {
                            detail = timelineStepSteps$at.getDetail();
                        }
                        linkedHashMap5.put(numValueOf, timelineStepSteps$at.copy((479 & 1) != 0 ? timelineStepSteps$at.step : 0, (479 & 2) != 0 ? timelineStepSteps$at.said : strJoinToString$default, (479 & 4) != 0 ? timelineStepSteps$at.tool : str, (479 & 8) != 0 ? timelineStepSteps$at.detail : detail, (479 & 16) != 0 ? timelineStepSteps$at.result : null, (479 & 32) != 0 ? timelineStepSteps$at.tags : null, (479 & 64) != 0 ? timelineStepSteps$at.screenshotId : null, (479 & 128) != 0 ? timelineStepSteps$at.activities : null, (479 & 256) != 0 ? timelineStepSteps$at.timing : null));
                    } else {
                        companion2 = this;
                        toolLabel2 = toolLabel;
                    }
                } else {
                    companion = companion2;
                    function1 = toolLabel2;
                    if (next instanceof RunEvent.ToolResult) {
                        RunEvent.ToolResult toolResult = (RunEvent.ToolResult) next;
                        Integer numValueOf2 = Integer.valueOf(toolResult.getStep());
                        Object obj2 = linkedHashMap4.get(numValueOf2);
                        if (obj2 == null) {
                            obj2 = (List) new ArrayList();
                            linkedHashMap4.put(numValueOf2, obj2);
                        }
                        ((Collection) obj2).add(next);
                        TimelineStep timelineStepSteps$at2 = steps$at(linkedHashMap, objectRef, toolResult.getStep());
                        LinkedHashMap linkedHashMap6 = linkedHashMap;
                        Integer numValueOf3 = Integer.valueOf(toolResult.getStep());
                        String strResultLabel = companion.resultLabel(toolResult.getResultJson(), toolResult.getChanged());
                        List listPlus2 = CollectionsKt.plus((Collection) timelineStepSteps$at2.getTags(), (Iterable) companion.guardTags(toolResult.getResultJson()));
                        Integer screenshotId = timelineStepSteps$at2.getScreenshotId();
                        linkedHashMap6.put(numValueOf3, timelineStepSteps$at2.copy((479 & 1) != 0 ? timelineStepSteps$at2.step : 0, (479 & 2) != 0 ? timelineStepSteps$at2.said : null, (479 & 4) != 0 ? timelineStepSteps$at2.tool : null, (479 & 8) != 0 ? timelineStepSteps$at2.detail : null, (479 & 16) != 0 ? timelineStepSteps$at2.result : strResultLabel, (479 & 32) != 0 ? timelineStepSteps$at2.tags : listPlus2, (479 & 64) != 0 ? timelineStepSteps$at2.screenshotId : screenshotId == null ? toolResult.getScreenshotId() : screenshotId, (479 & 128) != 0 ? timelineStepSteps$at2.activities : null, (479 & 256) != 0 ? timelineStepSteps$at2.timing : null));
                    } else if (next instanceof RunEvent.Media) {
                        RunEvent.Media media = (RunEvent.Media) next;
                        TimelineStep timelineStepSteps$at3 = steps$at(linkedHashMap, objectRef, media.getStep());
                        LinkedHashMap linkedHashMap7 = linkedHashMap;
                        Integer numValueOf4 = Integer.valueOf(media.getStep());
                        Integer screenshotId2 = timelineStepSteps$at3.getScreenshotId();
                        linkedHashMap7.put(numValueOf4, timelineStepSteps$at3.copy((479 & 1) != 0 ? timelineStepSteps$at3.step : 0, (479 & 2) != 0 ? timelineStepSteps$at3.said : null, (479 & 4) != 0 ? timelineStepSteps$at3.tool : null, (479 & 8) != 0 ? timelineStepSteps$at3.detail : null, (479 & 16) != 0 ? timelineStepSteps$at3.result : null, (479 & 32) != 0 ? timelineStepSteps$at3.tags : null, (479 & 64) != 0 ? timelineStepSteps$at3.screenshotId : Integer.valueOf(screenshotId2 != null ? screenshotId2.intValue() : media.getMediaId()), (479 & 128) != 0 ? timelineStepSteps$at3.activities : null, (479 & 256) != 0 ? timelineStepSteps$at3.timing : null));
                        Unit unit = Unit.INSTANCE;
                    } else if (next instanceof RunEvent.Activity) {
                        RunEvent.Activity activity = (RunEvent.Activity) next;
                        TimelineStep timelineStepSteps$at4 = steps$at(linkedHashMap, objectRef, activity.getStep());
                        String mcpConnector = activity.getMcpConnector();
                        String strCalledMcp = mcpConnector != null ? StatusCopy.INSTANCE.calledMcp(mcpConnector) : null;
                        String kind = strCalledMcp != null ? "mcp" : activity.getKind();
                        if (strCalledMcp == null) {
                            strCalledMcp = function1.invoke(activity.getLabel());
                        }
                        TimelineActivity timelineActivity = new TimelineActivity(kind, strCalledMcp, activity.getTarget(), activity.getEffect(), 0, activity.getObsIds(), 16, null);
                        TimelineActivity timelineActivity2 = (TimelineActivity) CollectionsKt.lastOrNull((List) timelineStepSteps$at4.getActivities());
                        if (!Intrinsics.areEqual(timelineActivity.getKind(), "observe")) {
                            listPlus = CollectionsKt.plus((Collection<? extends TimelineActivity>) timelineStepSteps$at4.getActivities(), timelineActivity);
                        } else if (Intrinsics.areEqual(timelineActivity2 != null ? timelineActivity2.getKind() : null, "observe") && Intrinsics.areEqual(timelineActivity2.getTarget(), activity.getTarget())) {
                            listPlus = CollectionsKt.plus((Collection<? extends TimelineActivity>) CollectionsKt.dropLast(timelineStepSteps$at4.getActivities(), 1), TimelineActivity.copy$default(timelineActivity2, null, null, null, null, timelineActivity2.getCount() + 1, CollectionsKt.distinct(CollectionsKt.plus((Collection) timelineActivity2.getObsIds(), (Iterable) activity.getObsIds())), 15, null));
                        } else {
                            listPlus = CollectionsKt.plus((Collection<? extends TimelineActivity>) timelineStepSteps$at4.getActivities(), timelineActivity);
                        }
                        linkedHashMap.put(Integer.valueOf(activity.getStep()), timelineStepSteps$at4.copy((479 & 1) != 0 ? timelineStepSteps$at4.step : 0, (479 & 2) != 0 ? timelineStepSteps$at4.said : null, (479 & 4) != 0 ? timelineStepSteps$at4.tool : null, (479 & 8) != 0 ? timelineStepSteps$at4.detail : null, (479 & 16) != 0 ? timelineStepSteps$at4.result : null, (479 & 32) != 0 ? timelineStepSteps$at4.tags : null, (479 & 64) != 0 ? timelineStepSteps$at4.screenshotId : null, (479 & 128) != 0 ? timelineStepSteps$at4.activities : listPlus, (479 & 256) != 0 ? timelineStepSteps$at4.timing : null));
                    } else if (next instanceof RunEvent.Verifier) {
                        steps$tag(objectRef, linkedHashMap, companion.verifierTag(((RunEvent.Verifier) next).getVerdict()));
                    } else if (next instanceof RunEvent.Confirmation) {
                        String decision = ((RunEvent.Confirmation) next).getDecision();
                        if (decision == null) {
                            tag = new Tag(UiTextKt.tr(R.string.tag_needs_ok, new Object[0]), TagTone.Warn);
                        } else {
                            int iHashCode = decision.hashCode();
                            if (iHashCode != 479121584) {
                                if (iHashCode != 568196142) {
                                    if (iHashCode == 1185244855 && decision.equals("approved")) {
                                        tag = new Tag(UiTextKt.tr(R.string.tag_approved, new Object[0]), TagTone.Ok);
                                    }
                                } else if (decision.equals("declined")) {
                                    tag = new Tag(UiTextKt.tr(R.string.tag_declined, new Object[0]), TagTone.Bad);
                                }
                                tag = new Tag(UiTextKt.tr(R.string.tag_needs_ok, new Object[0]), TagTone.Warn);
                            } else if (decision.equals("declined_before")) {
                                tag = new Tag(UiTextKt.tr(R.string.tag_declined, new Object[0]), TagTone.Bad);
                            } else {
                                tag = new Tag(UiTextKt.tr(R.string.tag_needs_ok, new Object[0]), TagTone.Warn);
                            }
                        }
                        steps$tag(objectRef, linkedHashMap, tag);
                    } else if (next instanceof RunEvent.Takeover) {
                        steps$tag(objectRef, linkedHashMap, new Tag(UiTextKt.tr(R.string.tag_takeover, new Object[0]), TagTone.Warn));
                    } else if (next instanceof RunEvent.Barrier) {
                        steps$tag(objectRef, linkedHashMap, new Tag(UiTextKt.tr(R.string.tag_barrier, new Object[0]), TagTone.Warn));
                    }
                }
                toolLabel2 = function1;
                companion2 = companion;
            }
            Collection collectionValues = linkedHashMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Collection<TimelineStep> collection = collectionValues;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            for (TimelineStep timelineStep : collection) {
                List listEmptyList = (List) linkedHashMap4.get(Integer.valueOf(timelineStep.getStep()));
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list = listEmptyList;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    RunEvent.ToolResult toolResult2 = (RunEvent.ToolResult) obj3;
                    if (Intrinsics.areEqual(toolResult2.getSource(), ProviderStore.USE_MODEL) && toolResult2.getDurationMs() > 0) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                if (arrayList4.isEmpty()) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj4 : list) {
                        if (((RunEvent.ToolResult) obj4).getDurationMs() > 0) {
                            arrayList5.add(obj4);
                        }
                    }
                    arrayList4 = arrayList5;
                }
                Iterator it2 = arrayList4.iterator();
                long durationMs = 0;
                while (it2.hasNext()) {
                    durationMs += ((RunEvent.ToolResult) it2.next()).getDurationMs();
                }
                String said = timelineStep.getSaid();
                Long l = (Long) linkedHashMap2.get(Integer.valueOf(timelineStep.getStep()));
                Long lValueOf = Long.valueOf(durationMs);
                if (lValueOf.longValue() <= 0) {
                    lValueOf = null;
                }
                Long l2 = (Long) linkedHashMap3.get(Integer.valueOf(timelineStep.getStep()));
                arrayList2.add(timelineStep.copy((479 & 1) != 0 ? timelineStep.step : 0, (479 & 2) != 0 ? timelineStep.said : said, (479 & 4) != 0 ? timelineStep.tool : null, (479 & 8) != 0 ? timelineStep.detail : null, (479 & 16) != 0 ? timelineStep.result : null, (479 & 32) != 0 ? timelineStep.tags : null, (479 & 64) != 0 ? timelineStep.screenshotId : null, (479 & 128) != 0 ? timelineStep.activities : null, (479 & 256) != 0 ? timelineStep.timing : new StepTiming(l, lValueOf, l2 != null ? l2.longValue() : 0L)));
            }
            return arrayList2;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Integer] */
        private static final TimelineStep steps$at(LinkedHashMap<Integer, TimelineStep> linkedHashMap, Ref.ObjectRef<Integer> objectRef, int i) {
            LinkedHashMap<Integer, TimelineStep> linkedHashMap2 = linkedHashMap;
            Integer numValueOf = Integer.valueOf(i);
            TimelineStep timelineStep = linkedHashMap2.get(numValueOf);
            if (timelineStep == null) {
                timelineStep = new TimelineStep(i, "", null, null, null, CollectionsKt.emptyList(), null, null, null, 384, null);
                linkedHashMap2.put(numValueOf, timelineStep);
            }
            TimelineStep timelineStep2 = timelineStep;
            objectRef.element = Integer.valueOf(i);
            return timelineStep2;
        }

        private static final void steps$tag(Ref.ObjectRef<Integer> objectRef, LinkedHashMap<Integer, TimelineStep> linkedHashMap, Tag tag) {
            Integer num = objectRef.element;
            if (num != null) {
                int iIntValue = num.intValue();
                LinkedHashMap<Integer, TimelineStep> linkedHashMap2 = linkedHashMap;
                Integer numValueOf = Integer.valueOf(iIntValue);
                TimelineStep timelineStep = (TimelineStep) MapsKt.getValue(linkedHashMap2, Integer.valueOf(iIntValue));
                linkedHashMap2.put(numValueOf, timelineStep.copy((479 & 1) != 0 ? timelineStep.step : 0, (479 & 2) != 0 ? timelineStep.said : null, (479 & 4) != 0 ? timelineStep.tool : null, (479 & 8) != 0 ? timelineStep.detail : null, (479 & 16) != 0 ? timelineStep.result : null, (479 & 32) != 0 ? timelineStep.tags : CollectionsKt.plus((Collection<? extends Tag>) timelineStep.getTags(), tag), (479 & 64) != 0 ? timelineStep.screenshotId : null, (479 & 128) != 0 ? timelineStep.activities : null, (479 & 256) != 0 ? timelineStep.timing : null));
            }
        }

        public final String timingLabel$app_release(StepTiming t) {
            Intrinsics.checkNotNullParameter(t, "t");
            if (t.getModelMs() == null && t.getToolMs() == null) {
                return UiTextKt.tr(R.string.timing_unrecorded, new Object[0]);
            }
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            Long totalMs = t.getTotalMs();
            if (totalMs != null) {
                listCreateListBuilder.add(UiTextKt.tr(R.string.timing_total, RunTimelineViewModel.INSTANCE.shortDuration(totalMs.longValue())));
            }
            Long modelMs = t.getModelMs();
            if (modelMs != null) {
                listCreateListBuilder.add(UiTextKt.tr(R.string.timing_model, RunTimelineViewModel.INSTANCE.shortDuration(modelMs.longValue())));
            }
            Long toolMs = t.getToolMs();
            if (toolMs != null) {
                listCreateListBuilder.add(UiTextKt.tr(R.string.timing_tool, RunTimelineViewModel.INSTANCE.shortDuration(toolMs.longValue())));
            }
            if (t.getRetryMs() > 0) {
                listCreateListBuilder.add(UiTextKt.tr(R.string.timing_retry, RunTimelineViewModel.INSTANCE.shortDuration(t.getRetryMs())));
            }
            return CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " · ", null, null, 0, null, null, 62, null);
        }

        private final String shortDuration(long ms) {
            if (ms < 1000) {
                return UiTextKt.tr(R.string.duration_ms, Long.valueOf(ms));
            }
            if (ms < 60000) {
                int i = R.string.duration_seconds_decimal;
                String str = String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(ms / 1000.0d)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return UiTextKt.tr(i, str);
            }
            return duration$app_release(ms);
        }

        private final String clipSaid(String s) {
            if (s.length() <= 80) {
                return s;
            }
            return StringsKt.take(s, 80) + "…";
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0043  */
        /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
        private final String detailOf(String argsJson) {
            String contentOrNull;
            JsonObject jsonObject = parse(argsJson);
            if (jsonObject == null) {
                return null;
            }
            Iterator it = RunTimelineViewModel.DETAIL_KEYS.iterator();
            while (it.hasNext()) {
                Object obj = jsonObject.get(it.next());
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null || StringsKt.isBlank(contentOrNull)) {
                    contentOrNull = null;
                }
                if (contentOrNull != null) {
                    if (contentOrNull != null) {
                        return clipSaid(contentOrNull);
                    }
                    return null;
                }
            }
            contentOrNull = null;
            if (contentOrNull != null) {
                return clipSaid(contentOrNull);
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
        public final String failureLabel$app_release(String json) {
            String contentOrNull;
            List<String> groupValues;
            String string;
            String contentOrNull2;
            Intrinsics.checkNotNullParameter(json, "json");
            JsonObject jsonObject = parse(json);
            if (jsonObject != null && !Intrinsics.areEqual(jsonObject.get("ok"), JsonElementKt.JsonPrimitive((Boolean) false))) {
                return null;
            }
            if (jsonObject == null && !RunTimelineViewModel.NOT_OK.containsMatchIn(json)) {
                return null;
            }
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("error") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                MatchResult matchResultFind$default = Regex.find$default(RunTimelineViewModel.ERROR, json, 0, 2, null);
                contentOrNull = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : groupValues.get(1);
            }
            JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get("message") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive2 == null || (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null || (string = StringsKt.trim((CharSequence) contentOrNull2).toString()) == null || string.length() <= 0) {
                string = null;
            }
            String strTake = getERROR_LABELS().get(contentOrNull);
            if (strTake == null) {
                strTake = string != null ? StringsKt.take(Redactor.INSTANCE.text(string), 240) : null;
                if (strTake == null) {
                    if (contentOrNull == null) {
                        strTake = null;
                    } else {
                        if (StringsKt.isBlank(contentOrNull)) {
                            contentOrNull = null;
                        }
                        if (contentOrNull != null) {
                            strTake = StringsKt.take(contentOrNull, 100);
                        } else {
                            strTake = null;
                        }
                    }
                }
            }
            if (strTake != null) {
                return UiTextKt.tr(R.string.result_error_detail, strTake);
            }
            return null;
        }

        private final String resultLabel(String json, Boolean changed) {
            List<String> groupValues;
            String str = json;
            if (RunTimelineViewModel.NOT_OK.containsMatchIn(str)) {
                MatchResult matchResultFind$default = Regex.find$default(RunTimelineViewModel.ERROR, str, 0, 2, null);
                String str2 = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? null : groupValues.get(1);
                String strDeclinedLabel = ChatCopy.INSTANCE.declinedLabel(str2);
                if (strDeclinedLabel != null) {
                    String str3 = RunTimelineViewModel.NOT_COUNTED.containsMatchIn(str) ? strDeclinedLabel : null;
                    if (str3 != null) {
                        return str3;
                    }
                }
                String str4 = RunTimelineViewModel.INSTANCE.getERROR_LABELS().get(str2);
                return str4 != null ? UiTextKt.tr(R.string.result_error_detail, str4) : UiTextKt.tr(R.string.result_error, new Object[0]);
            }
            if (Intrinsics.areEqual((Object) changed, (Object) true)) {
                return UiTextKt.tr(R.string.result_effective, new Object[0]);
            }
            return Intrinsics.areEqual((Object) changed, (Object) false) ? UiTextKt.tr(R.string.result_unchanged, new Object[0]) : UiTextKt.tr(R.string.result_completed, new Object[0]);
        }

        private final List<Tag> guardTags(String json) {
            String contentOrNull;
            String contentOrNull2;
            List<JsonObject> listGuardObjects = guardObjects(json);
            ArrayList arrayList = new ArrayList();
            for (JsonObject jsonObject : listGuardObjects) {
                Object obj = jsonObject.get((Object) "severity");
                String tag = null;
                JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
                if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                    Object obj2 = jsonObject.get((Object) "code");
                    JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                    if (jsonPrimitive2 != null && (contentOrNull2 = JsonElementKt.getContentOrNull(jsonPrimitive2)) != null) {
                        tag = RunTimelineViewModel.INSTANCE.getGUARD_LABELS().get(contentOrNull2);
                    }
                    String strTr = Intrinsics.areEqual(contentOrNull, "stop") ? UiTextKt.tr(R.string.guard_stop, new Object[0]) : UiTextKt.tr(R.string.guard_warn, new Object[0]);
                    if (tag != null) {
                        strTr = UiTextKt.tr(R.string.guard_with_what, strTr, tag);
                    }
                    tag = new Tag(strTr, Intrinsics.areEqual(contentOrNull, "stop") ? TagTone.Bad : TagTone.Warn);
                }
                if (tag != null) {
                    arrayList.add(tag);
                }
            }
            return arrayList;
        }

        private final List<JsonObject> guardObjects(String json) {
            IntRange range;
            JsonObject jsonObject = parse(json);
            ArrayList arrayList = null;
            if (jsonObject != null) {
                Object obj = jsonObject.get("guard");
                JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (jsonArray != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (JsonElement jsonElement : jsonArray) {
                        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                        if (jsonObject2 != null) {
                            arrayList2.add(jsonObject2);
                        }
                    }
                    arrayList = arrayList2;
                }
                return arrayList == null ? CollectionsKt.emptyList() : arrayList;
            }
            MatchResult matchResult = (MatchResult) SequencesKt.lastOrNull(Regex.findAll$default(RunTimelineViewModel.GUARD_START, json, 0, 2, null));
            if (matchResult == null || (range = matchResult.getRange()) == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList3 = new ArrayList();
            int length = json.length();
            int i = -1;
            boolean z = false;
            boolean z2 = false;
            int i2 = 0;
            for (int last = range.getLast() + 1; last < length; last++) {
                char cCharAt = json.charAt(last);
                if (z) {
                    z = false;
                } else if (!z2) {
                    if (cCharAt == '\"') {
                        z2 = true;
                    } else if (cCharAt == '{') {
                        if (i2 == 0) {
                            i = last;
                        }
                        i2++;
                    } else if (cCharAt != '}') {
                        if (cCharAt == ']' && i2 == 0) {
                            break;
                        }
                    } else {
                        i2--;
                        if (i2 == 0) {
                            String strSubstring = json.substring(i, last + 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            JsonObject jsonObject3 = parse(strSubstring);
                            if (jsonObject3 != null) {
                                arrayList3.add(jsonObject3);
                            }
                        }
                    }
                } else if (cCharAt == '\"') {
                    z2 = false;
                } else if (cCharAt == '\\') {
                    z = true;
                }
            }
            return arrayList3;
        }

        private final JsonObject parse(String s) {
            try {
                JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(s);
                if (toJsonElement instanceof JsonObject) {
                    return (JsonObject) toJsonElement;
                }
                return null;
            } catch (SerializationException unused) {
                return null;
            }
        }

        private final Map<String, String> getGUARD_LABELS() {
            return MapsKt.mapOf(TuplesKt.to("repeating_action", UiTextKt.tr(R.string.guard_repeating, new Object[0])), TuplesKt.to("no_progress", UiTextKt.tr(R.string.guard_no_progress, new Object[0])), TuplesKt.to("too_many_failures", UiTextKt.tr(R.string.guard_failures, new Object[0])));
        }

        private final Map<String, String> getERROR_LABELS() {
            return MapsKt.mapOf(TuplesKt.to("ref_expired", UiTextKt.tr(R.string.err_ref_expired, new Object[0])), TuplesKt.to("no_app_open", UiTextKt.tr(R.string.err_no_app, new Object[0])), TuplesKt.to("invalid_arguments", UiTextKt.tr(R.string.err_invalid_args, new Object[0])), TuplesKt.to("operation_failed", UiTextKt.tr(R.string.err_op_failed, new Object[0])), TuplesKt.to("unknown_tool", UiTextKt.tr(R.string.err_unknown_tool, new Object[0])), TuplesKt.to("protected_content", UiTextKt.tr(R.string.err_protected, new Object[0])), TuplesKt.to("confirmation_required", UiTextKt.tr(R.string.err_confirm_required, new Object[0])), TuplesKt.to("confirmation_mismatch", UiTextKt.tr(R.string.err_confirm_mismatch, new Object[0])), TuplesKt.to("confirmation_declined", UiTextKt.tr(R.string.err_confirm_declined, new Object[0])), TuplesKt.to("action_not_applied", UiTextKt.tr(R.string.err_not_applied, new Object[0])), TuplesKt.to("verification_failed", UiTextKt.tr(R.string.verify_failed, new Object[0])), TuplesKt.to("parallel_tool_call_skipped", UiTextKt.tr(R.string.err_parallel_skipped, new Object[0])), TuplesKt.to("screenshot_unavailable", UiTextKt.tr(R.string.err_no_screenshot, new Object[0])), TuplesKt.to(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE, UiTextKt.tr(R.string.err_no_screenshot, new Object[0])), TuplesKt.to("vision_unavailable", UiTextKt.tr(R.string.err_vision, new Object[0])), TuplesKt.to("payment_requires_takeover", UiTextKt.tr(R.string.err_payment, new Object[0])), TuplesKt.to("finish_missing_evidence", UiTextKt.tr(R.string.err_no_evidence, new Object[0])), TuplesKt.to("double_click_unsupported", UiTextKt.tr(R.string.err_double_click, new Object[0])), TuplesKt.to("app_blocked", UiTextKt.tr(R.string.err_app_blocked, new Object[0])), TuplesKt.to("app_access_unverified", UiTextKt.tr(R.string.err_app_unverified, new Object[0])), TuplesKt.to("app_access_unavailable", UiTextKt.tr(R.string.err_app_unavailable, new Object[0])), TuplesKt.to("app_access_protected", UiTextKt.tr(R.string.err_app_protected, new Object[0])));
        }

        private final Tag verifierTag(String verdict) {
            if (Intrinsics.areEqual(verdict, "pass")) {
                return new Tag(UiTextKt.tr(R.string.verify_passed, new Object[0]), TagTone.Ok);
            }
            return Intrinsics.areEqual(verdict, "fail") ? new Tag(UiTextKt.tr(R.string.verify_failed, new Object[0]), TagTone.Bad) : new Tag(UiTextKt.tr(R.string.verify_unverified, new Object[0]), TagTone.Warn);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String verdictLabel(String verdict) {
            return verdict == null ? UiTextKt.tr(R.string.verify_none, new Object[0]) : verifierTag(verdict).getText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TileTone outcomeTone(String outcome, String judged, boolean running) {
            if (running) {
                return TileTone.Neutral;
            }
            if (Intrinsics.areEqual(outcome, "failed") || Intrinsics.areEqual(outcome, "error")) {
                return TileTone.Bad;
            }
            if (Intrinsics.areEqual(judged, "partial") || Intrinsics.areEqual(judged, "not_possible")) {
                return TileTone.Warn;
            }
            return Intrinsics.areEqual(outcome, "succeeded") ? TileTone.Ok : TileTone.Neutral;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String outcomeLabel(String outcome, String judged) {
            if (!Intrinsics.areEqual(outcome, "succeeded") && !Intrinsics.areEqual(outcome, "unverified")) {
                return outcomeLabel(outcome);
            }
            if (Intrinsics.areEqual(judged, "partial")) {
                return UiTextKt.tr(R.string.outcome_partial, new Object[0]);
            }
            return Intrinsics.areEqual(judged, "not_possible") ? UiTextKt.tr(R.string.outcome_not_possible, new Object[0]) : outcomeLabel(outcome);
        }

        private final String outcomeLabel(String outcome) {
            if (outcome == null) {
                return UiTextKt.tr(R.string.outcome_unfinished, new Object[0]);
            }
            switch (outcome.hashCode()) {
                case -1281977283:
                    return !outcome.equals("failed") ? outcome : UiTextKt.tr(R.string.outcome_failed, new Object[0]);
                case -468155295:
                    return !outcome.equals("unverified") ? outcome : UiTextKt.tr(R.string.outcome_unverified, new Object[0]);
                case 96784904:
                    return !outcome.equals("error") ? outcome : UiTextKt.tr(R.string.result_error, new Object[0]);
                case 476588369:
                    return !outcome.equals(RemoteStatus.CANCELLED) ? outcome : UiTextKt.tr(R.string.steer_cancelled, new Object[0]);
                case 945734241:
                    return outcome.equals("succeeded") ? UiTextKt.tr(R.string.outcome_succeeded, new Object[0]) : outcome;
                default:
                    return outcome;
            }
        }

        public final String duration$app_release(long ms) {
            long jCoerceAtLeast = RangesKt.coerceAtLeast(ms / ((long) 1000), 0L);
            if (jCoerceAtLeast < 60) {
                return UiTextKt.tr(R.string.duration_s, Long.valueOf(jCoerceAtLeast));
            }
            long j = 60;
            return UiTextKt.tr(R.string.duration_m_s, Long.valueOf(jCoerceAtLeast / j), Long.valueOf(jCoerceAtLeast % j));
        }
    }
}
