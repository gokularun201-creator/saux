package com.wangzan101.mika.core.general;

import com.google.android.gms.actions.SearchIntents;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.proactive.DigestLevel;
import com.wangzan101.mika.core.proactive.DigestNote;
import com.wangzan101.mika.core.proactive.DigestView;
import com.wangzan101.mika.core.proactive.DigestViewLine;
import com.wangzan101.mika.core.proactive.DigestsView;
import com.wangzan101.mika.core.proactive.NoticeEntry;
import com.wangzan101.mika.core.proactive.NoticeFilter;
import com.wangzan101.mika.core.proactive.NoticeSource;
import com.wangzan101.mika.core.proactive.NoticeView;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: NoticesRead.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u001e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010$JB\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020(2\b\u00100\u001a\u0004\u0018\u00010'2\b\u00101\u001a\u0004\u0018\u00010'2\u0006\u00102\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00103J\u0018\u00104\u001a\u00020'2\u0006\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/wangzan101/mika/core/general/NoticesRead;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "PAGE_CHARS", "", "TEXT_CHARS", "NAME_CHARS", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "STAMP", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "concurrency", "Lcom/wangzan101/mika/core/tool/Concurrency;", "getConcurrency", "()Lcom/wangzan101/mika/core/tool/Concurrency;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LEVELS", "", "", "Lcom/wangzan101/mika/core/proactive/DigestLevel;", "DAY", "MONTH", "digests", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/proactive/NoticeSource;", "viewName", "level", KnowledgeIndex.APP, SearchIntents.EXTRA_QUERY, "offset", "(Lcom/wangzan101/mika/core/proactive/NoticeSource;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/DigestLevel;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "untrusted", "s", "max", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticesRead implements AgentTool {
    private static final int NAME_CHARS = 80;
    public static final int PAGE_CHARS = 6000;
    private static final int TEXT_CHARS = 300;
    public static final NoticesRead INSTANCE = new NoticesRead();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH);
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH);
    private static final Verb verb = Verb.NoticesRead;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef(NoticesReadKt.NOTICES_READ, Prompts.INSTANCE.tool(NoticesReadKt.NOTICES_READ, TuplesKt.to("page", 6000)), MapsKt.mapOf(TuplesKt.to("day", ToolDefKt.str("summary and messages views only. Which day: today (default) or yesterday.", CollectionsKt.listOf((Object[]) new String[]{"today", "yesterday"}))), TuplesKt.to("view", ToolDefKt.str("summary (default): counts per app and the notes already written about that day. messages: the notification text itself, oldest first. days, weeks, months: the daily, weekly or monthly digests Mika has stored, newest first.", CollectionsKt.listOf((Object[]) new String[]{ShellService.KEY_COPY_SUMMARY, "messages", "days", "weeks", "months"}))), TuplesKt.to(KnowledgeIndex.APP, ToolDefKt.str$default("Only this app: its name or package as listed by a summary call. Leave out for all apps.", null, 2, null)), TuplesKt.to(SearchIntents.EXTRA_QUERY, ToolDefKt.str$default("Not for summary. Keep only items whose chat name, sender or text contains this exact piece of text (one name or phrase, not a list of keywords).", null, 2, null)), TuplesKt.to("offset", ToolDefKt.int$default("Item to start from, taken from nextOffset of the previous call with the same day and view (default 0).", 0, null, 4, null))), CollectionsKt.emptyList());
    private static final Map<String, DigestLevel> LEVELS = MapsKt.mapOf(TuplesKt.to("days", DigestLevel.Day), TuplesKt.to("weeks", DigestLevel.Week), TuplesKt.to("months", DigestLevel.Month));
    private static final DateTimeFormatter DAY = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter MONTH = DateTimeFormatter.ofPattern("yyyy-MM", Locale.ENGLISH);

    /* JADX INFO: compiled from: NoticesRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DigestLevel.values().length];
            try {
                iArr[DigestLevel.Day.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigestLevel.Week.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DigestLevel.Month.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.NoticesRead$digests$1, reason: invalid class name */
    /* JADX INFO: compiled from: NoticesRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.NoticesRead", f = "NoticesRead.kt", i = {0, 0, 0, 0, 0, 0}, l = {170}, m = "digests", n = {TaskService.EXTRA_SOURCE, "viewName", "level", KnowledgeIndex.APP, SearchIntents.EXTRA_QUERY, "offset"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoticesRead.this.digests(null, null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.NoticesRead$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NoticesRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.NoticesRead", f = "NoticesRead.kt", i = {1, 1, 1, 1, 1, 1, 1, 1}, l = {88, 94}, m = "execute", n = {TaskService.EXTRA_SOURCE, "zone", KnowledgeIndex.APP, SearchIntents.EXTRA_QUERY, "yesterday", "messages", "offset", MainScreenWatch.KEY_FROM}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1", "I$0", "J$0"})
    static final class C13701 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C13701(Continuation<? super C13701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NoticesRead.this.execute(null, null, this);
        }
    }

    private NoticesRead() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return AgentTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return AgentTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return AgentTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return AgentTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return AgentTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return AgentTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return AgentTool.DefaultImpls.getEntry(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return AgentTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return AgentTool.DefaultImpls.getLabel(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return AgentTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return AgentTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return AgentTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return AgentTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return AgentTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return AgentTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return AgentTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return AgentTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return AgentTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return AgentTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return AgentTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return AgentTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return AgentTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return AgentTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject jsonObject, ToolExecution toolExecution, EvidenceLog evidenceLog) {
        return AgentTool.DefaultImpls.observations(this, jsonObject, toolExecution, evidenceLog);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return AgentTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return AgentTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return concurrency;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        RunSpec runSpec = ctx.getConfig().getRunSpec();
        return ctx.getConfig().getNotices() != null && (runSpec == null || (runSpec.getProvenance().getOrigin() == RunOrigin.Ui && !runSpec.getReadOnly()));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0186  */
    /* JADX WARN: Code duplicated, block: B:53:0x0192  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        C13701 c13701;
        final long j;
        final ZoneId zoneId;
        final boolean z;
        final boolean z2;
        final String str;
        final String str2;
        final int i;
        final NoticeSource noticeSource;
        String string;
        String string2;
        final NoticeView noticeView;
        ArrayList arrayList;
        if (continuation instanceof C13701) {
            c13701 = (C13701) continuation;
            if ((c13701.label & Integer.MIN_VALUE) != 0) {
                c13701.label -= Integer.MIN_VALUE;
            } else {
                c13701 = new C13701(continuation);
            }
        } else {
            c13701 = new C13701(continuation);
        }
        Object objDigests = c13701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c13701.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objDigests);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c13701.J$0;
            int i3 = c13701.I$0;
            boolean z3 = c13701.Z$1;
            boolean z4 = c13701.Z$0;
            String str3 = (String) c13701.L$3;
            String str4 = (String) c13701.L$2;
            ZoneId zoneId2 = (ZoneId) c13701.L$1;
            NoticeSource noticeSource2 = (NoticeSource) c13701.L$0;
            ResultKt.throwOnFailure(objDigests);
            i = i3;
            str = str4;
            zoneId = zoneId2;
            noticeSource = noticeSource2;
            str2 = str3;
            z2 = z3;
            z = z4;
            j = j2;
            noticeView = (NoticeView) objDigests;
            if (noticeView == null) {
                return ToolResultsKt.fail$default("notices_unavailable", "The notification record could not be read just now (it may have just been turned off, or the store is busy). This does not mean nothing came in: tell the user it could not be read.", false, 4, null);
            }
            List<NoticeEntry> entries = noticeView.getEntries();
            arrayList = new ArrayList();
            for (Object obj : entries) {
                if (execute$wanted(str, noticeSource, ((NoticeEntry) obj).getPackageName())) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.NoticesRead$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return NoticesRead.execute$lambda$22(z, noticeView, zoneId, j, z2, arrayList2, i, str2, noticeSource, str, (JsonObjectBuilder) obj2);
                }
            }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        ResultKt.throwOnFailure(objDigests);
        NoticeSource notices = toolContext.getConfig().getNotices();
        Intrinsics.checkNotNull(notices);
        ZoneId zone = notices.getZone();
        boolean zAreEqual = Intrinsics.areEqual(Args.str$default(args, "day", 0, 0, 6, null), "yesterday");
        String strStr$default = Args.str$default(args, "view", 0, 0, 6, null);
        boolean zAreEqual2 = Intrinsics.areEqual(strStr$default, "messages");
        String strStr$default2 = Args.str$default(args, KnowledgeIndex.APP, 0, 200, 2, null);
        String str5 = (strStr$default2 == null || (string2 = StringsKt.trim((CharSequence) strStr$default2).toString()) == null || string2.length() <= 0) ? null : string2;
        String strStr$default3 = Args.str$default(args, SearchIntents.EXTRA_QUERY, 0, 200, 2, null);
        String str6 = (strStr$default3 == null || (string = StringsKt.trim((CharSequence) strStr$default3).toString()) == null || string.length() <= 0) ? null : string;
        Integer numM7932int = args.m7932int("offset", 0, Integer.MAX_VALUE);
        int iIntValue = numM7932int != null ? numM7932int.intValue() : 0;
        DigestLevel digestLevel = LEVELS.get(strStr$default);
        if (digestLevel != null) {
            NoticesRead noticesRead = INSTANCE;
            Intrinsics.checkNotNull(strStr$default);
            c13701.label = 1;
            objDigests = noticesRead.digests(notices, strStr$default, digestLevel, str5, str6, iIntValue, c13701);
            return objDigests == coroutine_suspended ? coroutine_suspended : objDigests;
        }
        LocalDate localDate = Instant.ofEpochMilli(notices.now()).atZone(zone).toLocalDate();
        if (zAreEqual) {
            localDate = localDate.minusDays(1L);
        }
        long epochMilli = localDate.atStartOfDay(zone).toInstant().toEpochMilli();
        long epochMilli2 = localDate.plusDays(1L).atStartOfDay(zone).toInstant().toEpochMilli();
        c13701.L$0 = notices;
        c13701.L$1 = zone;
        c13701.L$2 = str5;
        c13701.L$3 = str6;
        c13701.Z$0 = zAreEqual;
        c13701.Z$1 = zAreEqual2;
        c13701.I$0 = iIntValue;
        c13701.J$0 = epochMilli;
        c13701.label = 2;
        int i4 = iIntValue;
        Object obj2 = notices.read(epochMilli, epochMilli2, c13701);
        if (obj2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = epochMilli;
        zoneId = zone;
        z = zAreEqual;
        z2 = zAreEqual2;
        str = str5;
        str2 = str6;
        i = i4;
        noticeSource = notices;
        objDigests = obj2;
        noticeView = (NoticeView) objDigests;
        if (noticeView == null) {
            return ToolResultsKt.fail$default("notices_unavailable", "The notification record could not be read just now (it may have just been turned off, or the store is busy). This does not mean nothing came in: tell the user it could not be read.", false, 4, null);
        }
        List<NoticeEntry> entries2 = noticeView.getEntries();
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            if (execute$wanted(str, noticeSource, ((NoticeEntry) obj).getPackageName())) {
                arrayList.add(obj);
            }
        }
        final List arrayList3 = arrayList;
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.NoticesRead$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return NoticesRead.execute$lambda$22(z, noticeView, zoneId, j, z2, arrayList3, i, str2, noticeSource, str, (JsonObjectBuilder) obj3);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    private static final String execute$label(NoticeSource noticeSource, String str) {
        return NoticeFilter.INSTANCE.appName(noticeSource.appLabel(str), str);
    }

    private static final boolean execute$wanted(String str, NoticeSource noticeSource, String str2) {
        if (str == null || StringsKt.equals(str2, str, true) || StringsKt.contains((CharSequence) noticeSource.appLabel(str2), (CharSequence) str, true)) {
            return true;
        }
        String strAppName = NoticeFilter.INSTANCE.appName(str);
        return strAppName.length() > 0 && StringsKt.contains((CharSequence) execute$label(noticeSource, str2), (CharSequence) strAppName, true);
    }

    private static final String execute$time(ZoneId zoneId, long j) {
        return TIME.format(Instant.ofEpochMilli(j).atZone(zoneId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:126:0x043c  */
    public static final Unit execute$lambda$22(boolean z, NoticeView noticeView, ZoneId zoneId, long j, boolean z2, List list, int i, String str, NoticeSource noticeSource, String str2, JsonObjectBuilder okObj) {
        ArrayList arrayList;
        Iterator it;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "day", z ? "yesterday" : "today");
        JsonElementBuildersKt.put(okObj, "recordedSince", STAMP.format(Instant.ofEpochMilli(noticeView.getSinceMs()).atZone(zoneId)));
        if (noticeView.getSinceMs() > j) {
            JsonElementBuildersKt.put(okObj, "incomplete", (Boolean) true);
        }
        if (noticeView.getWithheldApps() > 0) {
            JsonElementBuildersKt.put(okObj, "appsWithheld", Integer.valueOf(noticeView.getWithheldApps()));
        }
        String str6 = "text";
        String str7 = "nextOffset";
        int i2 = 0;
        if (z2) {
            String str8 = "text";
            String str9 = "nextOffset";
            if (str == null) {
                arrayList = list;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    NoticeEntry noticeEntry = (NoticeEntry) next;
                    List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new String[]{noticeEntry.getTitle(), noticeEntry.getSender(), noticeEntry.getText()});
                    if ((listListOfNotNull instanceof Collection) && listListOfNotNull.isEmpty()) {
                        it = it2;
                        break;
                        break;
                    }
                    Iterator it3 = listListOfNotNull.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            it = it2;
                            break;
                        }
                        it = it2;
                        if (StringsKt.contains((CharSequence) it3.next(), (CharSequence) str, true)) {
                            arrayList2.add(next);
                            break;
                        }
                        it2 = it;
                    }
                    it2 = it;
                }
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = CollectionsKt.drop(arrayList, i).iterator();
            int i3 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    str3 = str8;
                    str4 = str9;
                    break;
                }
                NoticeEntry noticeEntry2 = (NoticeEntry) it4.next();
                Iterator it5 = it4;
                str4 = str9;
                int iCoerceAtMost = RangesKt.coerceAtMost(noticeEntry2.getText().length(), 300) + RangesKt.coerceAtMost(noticeEntry2.getTitle().length(), 80);
                ArrayList arrayList4 = arrayList3;
                if (!arrayList4.isEmpty()) {
                    str3 = str8;
                    if (i3 + iCoerceAtMost > 6000) {
                        break;
                    }
                } else {
                    str3 = str8;
                }
                arrayList4.add(noticeEntry2);
                i3 += iCoerceAtMost;
                it4 = it5;
                str9 = str4;
                str8 = str3;
            }
            JsonElementBuildersKt.put(okObj, "total", Integer.valueOf(arrayList.size()));
            ArrayList arrayList5 = arrayList3;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it6 = arrayList5.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                NoticeEntry noticeEntry3 = (NoticeEntry) next2;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "n", Integer.valueOf(i + i2));
                Iterator it7 = it6;
                JsonElementBuildersKt.put(jsonObjectBuilder, "time", execute$time(zoneId, noticeEntry3.getAtMs()));
                JsonElementBuildersKt.put(jsonObjectBuilder, KnowledgeIndex.APP, execute$label(noticeSource, noticeEntry3.getPackageName()));
                Boolean group = noticeEntry3.getGroup();
                if (group != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "kind", group.booleanValue() ? "group chat" : "private chat");
                }
                if (!StringsKt.isBlank(noticeEntry3.getTitle())) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "chat", INSTANCE.untrusted(noticeEntry3.getTitle(), 80));
                }
                String sender = noticeEntry3.getSender();
                if (sender != null) {
                    if (StringsKt.isBlank(sender)) {
                        sender = null;
                    }
                    if (sender != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, "sender", INSTANCE.untrusted(sender, 80));
                    }
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, str3, INSTANCE.untrusted(noticeEntry3.getText(), 300));
                arrayList6.add(jsonObjectBuilder.build());
                i2 = i4;
                it6 = it7;
            }
            okObj.put("items", new JsonArray(arrayList6));
            int size = arrayList3.size() + i;
            if (size < arrayList.size()) {
                JsonElementBuildersKt.put(okObj, str4, Integer.valueOf(size));
            }
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                String packageName = ((NoticeEntry) obj).getPackageName();
                Object obj2 = linkedHashMap.get(packageName);
                if (obj2 == null) {
                    ArrayList arrayList7 = new ArrayList();
                    linkedHashMap.put(packageName, arrayList7);
                    obj2 = arrayList7;
                }
                ((List) obj2).add(obj);
            }
            ArrayList arrayList8 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str10 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, KnowledgeIndex.APP, execute$label(noticeSource, str10));
                JsonElementBuildersKt.put(jsonObjectBuilder2, MainScreenWatch.KEY_PACKAGE, str10);
                JsonElementBuildersKt.put(jsonObjectBuilder2, "notifications", Integer.valueOf(list2.size()));
                arrayList8.add(jsonObjectBuilder2.build());
            }
            okObj.put("apps", new JsonArray(arrayList8));
            List<DigestNote> notes = noticeView.getNotes();
            ArrayList arrayList9 = new ArrayList();
            for (Object obj3 : notes) {
                if (execute$wanted(str2, noticeSource, ((DigestNote) obj3).getPackageName())) {
                    arrayList9.add(obj3);
                }
            }
            ArrayList arrayList10 = arrayList9;
            ArrayList arrayList11 = new ArrayList();
            Iterator it8 = CollectionsKt.drop(arrayList10, i).iterator();
            int i5 = 0;
            while (true) {
                if (!it8.hasNext()) {
                    str5 = str6;
                    str7 = str7;
                    break;
                }
                DigestNote digestNote = (DigestNote) it8.next();
                Iterator it9 = it8;
                int iCoerceAtMost2 = RangesKt.coerceAtMost(digestNote.getText().length(), 300);
                String title = digestNote.getTitle();
                int iCoerceAtMost3 = iCoerceAtMost2 + RangesKt.coerceAtMost(title != null ? title.length() : 0, 80);
                ArrayList arrayList12 = arrayList11;
                if (!arrayList12.isEmpty()) {
                    str5 = str6;
                    if (i5 + iCoerceAtMost3 > 6000) {
                        break;
                    }
                } else {
                    str5 = str6;
                }
                arrayList12.add(digestNote);
                i5 += iCoerceAtMost3;
                it8 = it9;
                str7 = str7;
                str6 = str5;
            }
            if (noticeView.getNotesUnavailable()) {
                JsonElementBuildersKt.put(okObj, "notesUnavailable", (Boolean) true);
            }
            JsonElementBuildersKt.put(okObj, "notesTotal", Integer.valueOf(arrayList10.size()));
            ArrayList arrayList13 = arrayList11;
            ArrayList arrayList14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList13, 10));
            Iterator it10 = arrayList13.iterator();
            while (it10.hasNext()) {
                Object next3 = it10.next();
                int i6 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                DigestNote digestNote2 = (DigestNote) next3;
                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder3, "n", Integer.valueOf(i + i2));
                ArrayList arrayList15 = arrayList10;
                Iterator it11 = it10;
                String strExecute$time = execute$time(zoneId, digestNote2.getFromMs());
                ArrayList arrayList16 = arrayList11;
                String strExecute$time2 = execute$time(zoneId, digestNote2.getToMs());
                if (!Intrinsics.areEqual(strExecute$time2, strExecute$time)) {
                    strExecute$time = strExecute$time + "-" + strExecute$time2;
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, "time", strExecute$time);
                JsonElementBuildersKt.put(jsonObjectBuilder3, KnowledgeIndex.APP, execute$label(noticeSource, digestNote2.getPackageName()));
                String title2 = digestNote2.getTitle();
                if (title2 != null) {
                    if (StringsKt.isBlank(title2)) {
                        title2 = null;
                    }
                    if (title2 != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder3, "chat", INSTANCE.untrusted(title2, 80));
                    }
                }
                JsonElementBuildersKt.put(jsonObjectBuilder3, str5, INSTANCE.untrusted(digestNote2.getText(), 300));
                arrayList14.add(jsonObjectBuilder3.build());
                it10 = it11;
                arrayList10 = arrayList15;
                i2 = i6;
                arrayList11 = arrayList16;
            }
            okObj.put("notes", new JsonArray(arrayList14));
            int size2 = arrayList11.size() + i;
            if (size2 < arrayList10.size()) {
                JsonElementBuildersKt.put(okObj, str7, Integer.valueOf(size2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0119  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object digests(NoticeSource noticeSource, String str, DigestLevel digestLevel, String str2, String str3, int i, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        final NoticeSource noticeSource2;
        final DigestLevel digestLevel2;
        String str4;
        String str5;
        final int i2;
        final String str6;
        String str7;
        boolean z;
        String str8;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        boolean z2 = true;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = noticeSource;
            anonymousClass1.L$1 = str;
            anonymousClass1.L$2 = digestLevel;
            anonymousClass1.L$3 = str2;
            anonymousClass1.L$4 = str3;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            Object objDigests = noticeSource.digests(digestLevel, anonymousClass1);
            if (objDigests == coroutine_suspended) {
                return coroutine_suspended;
            }
            noticeSource2 = noticeSource;
            digestLevel2 = digestLevel;
            str4 = str2;
            str5 = str3;
            i2 = i;
            str6 = str;
            obj = objDigests;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = anonymousClass1.I$0;
            str5 = (String) anonymousClass1.L$4;
            str4 = (String) anonymousClass1.L$3;
            DigestLevel digestLevel3 = (DigestLevel) anonymousClass1.L$2;
            String str9 = (String) anonymousClass1.L$1;
            NoticeSource noticeSource3 = (NoticeSource) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i4;
            noticeSource2 = noticeSource3;
            digestLevel2 = digestLevel3;
            str6 = str9;
        }
        final DigestsView digestsView = (DigestsView) obj;
        if (digestsView == null) {
            return ToolResultsKt.fail$default("notices_unavailable", "The stored digests could not be read just now (they may have just been turned off, or the store is busy). This does not mean there are none: tell the user they could not be read.", false, 4, null);
        }
        final ZoneId zone = noticeSource2.getZone();
        List<DigestView> digests = digestsView.getDigests();
        ArrayList arrayList = new ArrayList();
        for (DigestView digestView : digests) {
            List<DigestViewLine> lines = digestView.getLines();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : lines) {
                DigestViewLine digestViewLine = (DigestViewLine) obj2;
                if (str4 != null) {
                    List<String> apps = digestViewLine.getApps();
                    if (!(apps instanceof Collection) || !apps.isEmpty()) {
                        Iterator<T> it = apps.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (digests$wanted$25(str4, noticeSource2, (String) it.next())) {
                                    if (str5 != null) {
                                        str8 = str5;
                                        str7 = str5;
                                        z = true;
                                        if (StringsKt.contains((CharSequence) digestViewLine.getText(), (CharSequence) str8, true)) {
                                        }
                                    } else {
                                        str7 = str5;
                                        z = true;
                                    }
                                    arrayList2.add(obj2);
                                }
                            }
                        }
                    }
                    str7 = str5;
                    z = true;
                } else {
                    if (str5 != null) {
                        str8 = str5;
                        str7 = str5;
                        z = true;
                        if (StringsKt.contains((CharSequence) digestViewLine.getText(), (CharSequence) str8, true)) {
                        }
                    } else {
                        str7 = str5;
                        z = true;
                    }
                    arrayList2.add(obj2);
                }
                z2 = z;
                str5 = str7;
            }
            String str10 = str5;
            boolean z3 = z2;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(TuplesKt.to(digestView, (DigestViewLine) it2.next()));
            }
            CollectionsKt.addAll(arrayList, arrayList4);
            z2 = z3;
            str5 = str10;
        }
        final ArrayList arrayList5 = arrayList;
        final ArrayList arrayList6 = new ArrayList();
        int i5 = 0;
        for (Pair pair : CollectionsKt.drop(arrayList5, i2)) {
            int iCoerceAtMost = RangesKt.coerceAtMost(((DigestViewLine) pair.getSecond()).getText().length(), 300);
            ArrayList arrayList7 = arrayList6;
            if (!arrayList7.isEmpty() && i5 + iCoerceAtMost > 6000) {
                break;
            }
            arrayList7.add(pair);
            i5 += iCoerceAtMost;
        }
        return new ToolExecution(ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.NoticesRead$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return NoticesRead.digests$lambda$33(str6, digestsView, arrayList5, arrayList6, i2, zone, digestLevel2, noticeSource2, (JsonObjectBuilder) obj3);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    private static final String digests$label$23(NoticeSource noticeSource, String str) {
        return NoticeFilter.INSTANCE.appName(noticeSource.appLabel(str), str);
    }

    private static final boolean digests$wanted$25(String str, NoticeSource noticeSource, String str2) {
        if (str == null || StringsKt.equals(str2, str, true) || StringsKt.contains((CharSequence) noticeSource.appLabel(str2), (CharSequence) str, true)) {
            return true;
        }
        String strAppName = NoticeFilter.INSTANCE.appName(str);
        return strAppName.length() > 0 && StringsKt.contains((CharSequence) digests$label$23(noticeSource, str2), (CharSequence) strAppName, true);
    }

    private static final String digests$date(long j) {
        return DAY.format(LocalDate.ofEpochDay(j));
    }

    private static final String digests$period(DigestLevel digestLevel, DigestView digestView) {
        int i = WhenMappings.$EnumSwitchMapping$0[digestLevel.ordinal()];
        if (i == 1) {
            return digests$date(digestView.getStart());
        }
        if (i == 2) {
            return digests$date(digestView.getStart()) + " to " + digests$date(digestView.getEnd());
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return MONTH.format(LocalDate.ofEpochDay(digestView.getEnd())) + " (" + digests$date(digestView.getStart()) + " to " + digests$date(digestView.getEnd()) + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit digests$lambda$33(String str, DigestsView digestsView, List list, ArrayList arrayList, int i, ZoneId zoneId, DigestLevel digestLevel, NoticeSource noticeSource, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "view", str);
        JsonElementBuildersKt.put(okObj, "stored", Integer.valueOf(digestsView.getDigests().size()));
        if (digestsView.getWithheldLines() > 0) {
            JsonElementBuildersKt.put(okObj, "linesWithheld", Integer.valueOf(digestsView.getWithheldLines()));
        }
        JsonElementBuildersKt.put(okObj, "total", Integer.valueOf(list.size()));
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int i2 = 0;
        for (Object obj : arrayList2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            DigestView digestView = (DigestView) pair.component1();
            DigestViewLine digestViewLine = (DigestViewLine) pair.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "n", Integer.valueOf(i + i2));
            JsonElementBuildersKt.put(jsonObjectBuilder, "period", digests$period(digestLevel, digestView));
            if (digestView.getPartial()) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "soFarAsOf", STAMP.format(Instant.ofEpochMilli(digestView.getMadeAtMs()).atZone(zoneId)));
            }
            if (digestView.getLeftOut() > 0) {
                JsonElementBuildersKt.put(jsonObjectBuilder, "inputsLeftOut", Integer.valueOf(digestView.getLeftOut()));
            }
            List<String> apps = digestViewLine.getApps();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(apps, 10));
            Iterator<T> it = apps.iterator();
            while (it.hasNext()) {
                arrayList4.add(JsonElementKt.JsonPrimitive(digests$label$23(noticeSource, (String) it.next())));
            }
            jsonObjectBuilder.put("apps", new JsonArray(arrayList4));
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", INSTANCE.untrusted(digestViewLine.getText(), 300));
            arrayList3.add(jsonObjectBuilder.build());
            i2 = i3;
        }
        okObj.put("items", new JsonArray(arrayList3));
        int size = i + arrayList.size();
        if (size < list.size()) {
            JsonElementBuildersKt.put(okObj, "nextOffset", Integer.valueOf(size));
        }
        return Unit.INSTANCE;
    }

    private final String untrusted(String s, int max) {
        NoticeTurn noticeTurn = NoticeTurn.INSTANCE;
        if (s.length() > max) {
            s = StringsKt.take(s, max - 1) + "…";
        }
        return noticeTurn.untrusted(s);
    }
}
