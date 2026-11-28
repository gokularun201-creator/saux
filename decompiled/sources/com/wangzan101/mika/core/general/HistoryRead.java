package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.core.run.record.RunSummary;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.observation.Trust;
import com.wangzan101.mika.core.screen.observation.Untrusted;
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
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: HistoryRead.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001NB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010%J$\u0010&\u001a\u00020\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J.\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u00100\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u00101J\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002030(2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050(H\u0002J\u0010\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0002J \u0010:\u001a\n \f*\u0004\u0018\u000107072\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0002J\u0018\u0010?\u001a\u0002072\u0006\u0010@\u001a\u0002072\u0006\u0010A\u001a\u00020\u0005H\u0002J\u0018\u0010B\u001a\u0002072\u0006\u0010/\u001a\u00020)2\u0006\u0010A\u001a\u00020\u0005H\u0002J:\u0010C\u001a\u0002HD\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u0002HD2\u001c\u0010-\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002HD0G\u0012\u0006\u0012\u0004\u0018\u00010H0FH\u0082@¢\u0006\u0002\u0010IR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010J\u001a\u000207X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/wangzan101/mika/core/general/HistoryRead;", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "()V", "LIST_MAX", "", "PAGE_CHARS", "ITEM_CHARS", "OUTCOME_CHARS", "GIST_CHARS", "TIME", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "concurrency", "Lcom/wangzan101/mika/core/tool/Concurrency;", "getConcurrency", "()Lcom/wangzan101/mika/core/tool/Concurrency;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "available", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "turns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "records", "Lcom/wangzan101/mika/core/run/record/RunRecords;", "(Ljava/util/List;Lcom/wangzan101/mika/core/run/record/RunRecords;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "n", "t", "offset", "(ILcom/wangzan101/mika/core/agent/Turn;Lcom/wangzan101/mika/core/run/record/RunRecords;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "Lcom/wangzan101/mika/core/general/HistoryRead$Item;", "events", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "progress", "", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent$Criteria;", "time", "ms", "", "zone", "Ljava/time/ZoneId;", "clip", "s", "max", "outcome", "safe", ExifInterface.GPS_DIRECTION_TRUE, "fallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NOTICE", "NOTE", "PROGRESS", "SOURCE", "Item", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HistoryRead implements AgentTool {
    private static final int GIST_CHARS = 200;
    public static final int ITEM_CHARS = 2000;
    public static final int LIST_MAX = 20;
    private static final String NOTE = "note";
    public static final String NOTICE = "notice";
    public static final int OUTCOME_CHARS = 3000;
    public static final int PAGE_CHARS = 8000;
    private static final String PROGRESS = "progress";
    private static final String SOURCE = "history";
    public static final HistoryRead INSTANCE = new HistoryRead();
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH);
    private static final Verb verb = Verb.HistoryRead;
    private static final Risk risk = Risk.Read;
    private static final Concurrency concurrency = Concurrency.ParallelSafe;
    private static final ToolDef def = new ToolDef(HistoryReadKt.HISTORY_READ, Prompts.INSTANCE.tool(HistoryReadKt.HISTORY_READ, TuplesKt.to("page", 8000)), MapsKt.mapOf(TuplesKt.to("turn", ToolDefKt.int$default("Which earlier turn to read: 1 = the turn just before this one, 2 = the one before that, and so on. Leave out to list the earlier turns.", 1, null, 4, null)), TuplesKt.to("offset", ToolDefKt.int$default("Item to start from, from nextOffset of the previous call (default 0).", 0, null, 4, null))), CollectionsKt.emptyList());

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.HistoryRead$list$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.HistoryRead", f = "HistoryRead.kt", i = {0, 0, 0, 0, 0}, l = {84}, m = "list", n = {"turns", "records", "shown", "zone", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.list(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.HistoryRead$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.HistoryRead", f = "HistoryRead.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 105}, m = "read", n = {"t", "records", "id", "n", "offset", "t", ShellService.KEY_COPY_SUMMARY, "n", "offset"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
    static final class C13681 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13681(Continuation<? super C13681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.read(0, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.general.HistoryRead$safe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.general.HistoryRead", f = "HistoryRead.kt", i = {0}, l = {193}, m = "safe", n = {"fallback"}, s = {"L$0"})
    static final class C13691<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13691(Continuation<? super C13691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HistoryRead.this.safe(null, null, this);
        }
    }

    private HistoryRead() {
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
        if (ctx.getConfig().getRunRecords() != null) {
            RunSpec runSpec = ctx.getConfig().getRunSpec();
            List<Turn> priorTurns = runSpec != null ? runSpec.getPriorTurns() : null;
            if (priorTurns == null) {
                priorTurns = CollectionsKt.emptyList();
            }
            List<Turn> list = priorTurns;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((Turn) it.next()).getRunId() != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        RunSpec runSpec = toolContext.getConfig().getRunSpec();
        Intrinsics.checkNotNull(runSpec);
        List<Turn> listAsReversed = CollectionsKt.asReversed(runSpec.getPriorTurns());
        RunRecords runRecords = toolContext.getConfig().getRunRecords();
        Intrinsics.checkNotNull(runRecords);
        Integer numM7932int = args.m7932int("turn", 1, Integer.MAX_VALUE);
        Integer numM7932int2 = args.m7932int("offset", 0, Integer.MAX_VALUE);
        int iIntValue = numM7932int2 != null ? numM7932int2.intValue() : 0;
        if (numM7932int == null) {
            return list(listAsReversed, runRecords, continuation);
        }
        Turn turn = (Turn) CollectionsKt.getOrNull(listAsReversed, numM7932int.intValue() - 1);
        return turn == null ? ToolResultsKt.fail$default("turn_not_found", Feedback.INSTANCE.format("history.turn_not_found", TuplesKt.to("count", Boxing.boxInt(listAsReversed.size()))), false, 4, null) : read(numM7932int.intValue(), turn, runRecords, iIntValue, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0085  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b2 -> B:23:0x00b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c8 -> B:25:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object list(java.util.List<com.wangzan101.mika.core.agent.Turn> r30, com.wangzan101.mika.core.run.record.RunRecords r31, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.tool.ToolExecution> r32) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.general.HistoryRead.list(java.util.List, com.wangzan101.mika.core.run.record.RunRecords, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit list$lambda$6(List list, List list2, List list3, ZoneId zoneId, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        List list4 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        int i = 0;
        for (Object obj : list4) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Turn turn = (Turn) obj;
            RunSummary runSummary = (RunSummary) list3.get(i);
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "turn", Integer.valueOf(i2));
            HistoryRead historyRead = INSTANCE;
            JsonElementBuildersKt.put(jsonObjectBuilder, "said", historyRead.clip(turn.getUserText(), 200));
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, turn.getStatus());
            JsonElementBuildersKt.put(jsonObjectBuilder, "outcome", historyRead.outcome(turn, 200));
            boolean z = true;
            if (NoticeTurn.INSTANCE.isNotice(turn)) {
                JsonElementBuildersKt.put(jsonObjectBuilder, NOTICE, (Boolean) true);
            }
            if (runSummary != null) {
                long startedAtMs = runSummary.getStartedAtMs();
                Intrinsics.checkNotNull(zoneId);
                JsonElementBuildersKt.put(jsonObjectBuilder, "time", historyRead.time(startedAtMs, zoneId));
            }
            if (runSummary == null) {
                z = false;
            }
            JsonElementBuildersKt.put(jsonObjectBuilder, "recorded", Boolean.valueOf(z));
            arrayList.add(jsonObjectBuilder.build());
            i = i2;
        }
        okObj.put("turns", new JsonArray(arrayList));
        if (list2.size() > list.size()) {
            JsonElementBuildersKt.put(okObj, "older", Integer.valueOf(list2.size() - list.size()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0142  */
    /* JADX WARN: Code duplicated, block: B:44:0x014e  */
    /* JADX WARN: Code duplicated, block: B:46:0x015e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0161  */
    /* JADX WARN: Code duplicated, block: B:49:0x017f  */
    /* JADX WARN: Code duplicated, block: B:56:0x010e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object read(int i, Turn turn, RunRecords runRecords, int i2, Continuation<? super ToolExecution> continuation) {
        C13681 c13681;
        String runId;
        int i3;
        Turn turn2;
        int i4;
        RunSummary runSummary;
        String str;
        final List<Item> listEmptyList;
        final RunSummary runSummary2;
        final Turn turn3;
        final int i5;
        Turn turn4;
        int i6;
        final ArrayList<Item> arrayList;
        int length;
        ArrayList arrayList2;
        ObsKind obsKind;
        Observation observation;
        Trust trust;
        ArrayList arrayList3;
        HistoryRead historyRead = this;
        RunRecords runRecords2 = runRecords;
        if (continuation instanceof C13681) {
            c13681 = (C13681) continuation;
            if ((c13681.label & Integer.MIN_VALUE) != 0) {
                c13681.label -= Integer.MIN_VALUE;
            } else {
                c13681 = historyRead.new C13681(continuation);
            }
        } else {
            c13681 = historyRead.new C13681(continuation);
        }
        Object objSafe = c13681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c13681.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objSafe);
            runId = turn.getRunId();
            if (runId != null) {
                HistoryRead historyRead2 = INSTANCE;
                HistoryRead$read$summary$1$1 historyRead$read$summary$1$1 = new HistoryRead$read$summary$1$1(runRecords2, runId, null);
                turn2 = turn;
                c13681.L$0 = turn2;
                c13681.L$1 = runRecords2;
                c13681.L$2 = runId;
                i3 = i;
                c13681.I$0 = i3;
                i4 = i2;
                c13681.I$1 = i4;
                c13681.label = 1;
                Object objSafe2 = historyRead2.safe(null, historyRead$read$summary$1$1, c13681);
                if (objSafe2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = runId;
                objSafe = objSafe2;
            } else {
                i3 = i;
                turn2 = turn;
                i4 = i2;
                runSummary = null;
            }
            if (runSummary != null) {
                List listEmptyList2 = CollectionsKt.emptyList();
                HistoryRead$read$items$1 historyRead$read$items$1 = new HistoryRead$read$items$1(runRecords2, runId, null);
                c13681.L$0 = turn2;
                c13681.L$1 = runSummary;
                c13681.L$2 = historyRead;
                c13681.I$0 = i3;
                c13681.I$1 = i4;
                c13681.label = 2;
                objSafe = historyRead.safe(listEmptyList2, historyRead$read$items$1, c13681);
                if (objSafe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                turn4 = turn2;
                i6 = i3;
                listEmptyList = historyRead.items((List) objSafe);
                i5 = i6;
                turn3 = turn4;
                runSummary2 = runSummary;
            } else {
                listEmptyList = CollectionsKt.emptyList();
                runSummary2 = runSummary;
                turn3 = turn2;
                i5 = i3;
            }
            arrayList = new ArrayList();
            length = 0;
            for (Item item : CollectionsKt.drop(listEmptyList, i4)) {
                arrayList3 = arrayList;
                if (arrayList3.isEmpty()) {
                }
                arrayList3.add(item);
                length += item.getText().length();
            }
            final int size = i4 + arrayList.size();
            final int i8 = i4;
            JsonObject jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.HistoryRead$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HistoryRead.read$lambda$13(i5, turn3, runSummary2, listEmptyList, arrayList, size, i8, (JsonObjectBuilder) obj);
                }
            });
            arrayList2 = new ArrayList();
            for (Item item2 : arrayList) {
                obsKind = item2.getObsKind();
                if (obsKind != null) {
                    String text = item2.getText();
                    String where = item2.getWhere();
                    if (item2.getUntrusted()) {
                        trust = Trust.Untrusted;
                    } else {
                        trust = Trust.Trusted;
                    }
                    observation = new Observation(obsKind, text, SOURCE, null, where, null, trust, null, null, 0, 0L, 0, 4008, null);
                } else {
                    observation = null;
                }
                if (observation != null) {
                    arrayList2.add(observation);
                }
            }
            return new ToolExecution(jsonObjectOkObj, null, null, null, null, null, null, null, null, arrayList2, null, 0L, null, null, 15870, null);
        }
        if (i7 == 1) {
            int i9 = c13681.I$1;
            int i10 = c13681.I$0;
            str = (String) c13681.L$2;
            RunRecords runRecords3 = (RunRecords) c13681.L$1;
            turn2 = (Turn) c13681.L$0;
            ResultKt.throwOnFailure(objSafe);
            i4 = i9;
            i3 = i10;
            runRecords2 = runRecords3;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = c13681.I$1;
            i6 = c13681.I$0;
            HistoryRead historyRead3 = (HistoryRead) c13681.L$2;
            runSummary = (RunSummary) c13681.L$1;
            turn4 = (Turn) c13681.L$0;
            ResultKt.throwOnFailure(objSafe);
            i4 = i11;
            historyRead = historyRead3;
        }
        listEmptyList = historyRead.items((List) objSafe);
        i5 = i6;
        turn3 = turn4;
        runSummary2 = runSummary;
        arrayList = new ArrayList();
        length = 0;
        while (r1.hasNext()) {
            arrayList3 = arrayList;
            if (arrayList3.isEmpty() && item.getText().length() + length > 8000) {
                break;
            }
            arrayList3.add(item);
            length += item.getText().length();
        }
        final int size2 = i4 + arrayList.size();
        final int i12 = i4;
        JsonObject jsonObjectOkObj2 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.HistoryRead$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryRead.read$lambda$13(i5, turn3, runSummary2, listEmptyList, arrayList, size2, i12, (JsonObjectBuilder) obj);
            }
        });
        arrayList2 = new ArrayList();
        while (r0.hasNext()) {
            obsKind = item2.getObsKind();
            if (obsKind != null) {
                String text2 = item2.getText();
                String where2 = item2.getWhere();
                if (item2.getUntrusted()) {
                    trust = Trust.Untrusted;
                } else {
                    trust = Trust.Trusted;
                }
                observation = new Observation(obsKind, text2, SOURCE, null, where2, null, trust, null, null, 0, 0L, 0, 4008, null);
            } else {
                observation = null;
            }
            if (observation != null) {
                arrayList2.add(observation);
            }
        }
        return new ToolExecution(jsonObjectOkObj2, null, null, null, null, null, null, null, null, arrayList2, null, 0L, null, null, 15870, null);
        runSummary = (RunSummary) objSafe;
        runId = str;
        if (runSummary != null) {
            List listEmptyList3 = CollectionsKt.emptyList();
            HistoryRead$read$items$1 historyRead$read$items$2 = new HistoryRead$read$items$1(runRecords2, runId, null);
            c13681.L$0 = turn2;
            c13681.L$1 = runSummary;
            c13681.L$2 = historyRead;
            c13681.I$0 = i3;
            c13681.I$1 = i4;
            c13681.label = 2;
            objSafe = historyRead.safe(listEmptyList3, historyRead$read$items$2, c13681);
            if (objSafe == coroutine_suspended) {
                return coroutine_suspended;
            }
            turn4 = turn2;
            i6 = i3;
            listEmptyList = historyRead.items((List) objSafe);
            i5 = i6;
            turn3 = turn4;
            runSummary2 = runSummary;
        } else {
            listEmptyList = CollectionsKt.emptyList();
            runSummary2 = runSummary;
            turn3 = turn2;
            i5 = i3;
        }
        arrayList = new ArrayList();
        length = 0;
        while (r1.hasNext()) {
            arrayList3 = arrayList;
            if (arrayList3.isEmpty()) {
            }
            arrayList3.add(item);
            length += item.getText().length();
        }
        final int size3 = i4 + arrayList.size();
        final int i13 = i4;
        JsonObject jsonObjectOkObj3 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.general.HistoryRead$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryRead.read$lambda$13(i5, turn3, runSummary2, listEmptyList, arrayList, size3, i13, (JsonObjectBuilder) obj);
            }
        });
        arrayList2 = new ArrayList();
        while (r0.hasNext()) {
            obsKind = item2.getObsKind();
            if (obsKind != null) {
                String text3 = item2.getText();
                String where3 = item2.getWhere();
                if (item2.getUntrusted()) {
                    trust = Trust.Untrusted;
                } else {
                    trust = Trust.Trusted;
                }
                observation = new Observation(obsKind, text3, SOURCE, null, where3, null, trust, null, null, 0, 0L, 0, 4008, null);
            } else {
                observation = null;
            }
            if (observation != null) {
                arrayList2.add(observation);
            }
        }
        return new ToolExecution(jsonObjectOkObj3, null, null, null, null, null, null, null, null, arrayList2, null, 0L, null, null, 15870, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$13(int i, Turn turn, RunSummary runSummary, List list, List list2, int i2, int i3, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "turn", Integer.valueOf(i));
        JsonElementBuildersKt.put(okObj, "said", turn.getUserText());
        JsonElementBuildersKt.put(okObj, NotificationCompat.CATEGORY_STATUS, turn.getStatus());
        JsonElementBuildersKt.put(okObj, "outcome", INSTANCE.outcome(turn, 3000));
        if (NoticeTurn.INSTANCE.isNotice(turn)) {
            JsonElementBuildersKt.put(okObj, NOTICE, (Boolean) true);
        }
        if (!turn.getSteers().isEmpty()) {
            List<String> steers = turn.getSteers();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(steers, 10));
            Iterator<T> it = steers.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive(INSTANCE.clip((String) it.next(), 200)));
            }
            okObj.put("userAddedDuringTask", new JsonArray(arrayList));
        }
        if (runSummary != null) {
            HistoryRead historyRead = INSTANCE;
            long startedAtMs = runSummary.getStartedAtMs();
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
            JsonElementBuildersKt.put(okObj, "time", historyRead.time(startedAtMs, zoneIdSystemDefault));
        }
        int i4 = 0;
        JsonElementBuildersKt.put(okObj, "recorded", Boolean.valueOf(runSummary != null));
        if (runSummary == null) {
            JsonElementBuildersKt.put(okObj, "message", Feedback.INSTANCE.get("history.not_recorded"));
        } else {
            JsonElementBuildersKt.put(okObj, "totalItems", Integer.valueOf(list.size()));
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (Object obj : list3) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) obj;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "n", Integer.valueOf(i4 + i3));
                JsonElementBuildersKt.put(jsonObjectBuilder, "kind", item.getKind());
                String where = item.getWhere();
                if (where != null) {
                    JsonElementBuildersKt.put(jsonObjectBuilder, "where", where);
                }
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", item.getUntrusted() ? Untrusted.INSTANCE.wrap(item.getText()) : item.getText());
                arrayList2.add(jsonObjectBuilder.build());
                i4 = i5;
            }
            okObj.put("items", new JsonArray(arrayList2));
            if (i2 < list.size()) {
                JsonElementBuildersKt.put(okObj, "nextOffset", Integer.valueOf(i2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: HistoryRead.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/general/HistoryRead$Item;", "", "kind", "", "text", "where", "untrusted", "", "obsKind", "Lcom/wangzan101/mika/core/screen/observation/ObsKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/screen/observation/ObsKind;)V", "getKind", "()Ljava/lang/String;", "getText", "getWhere", "getUntrusted", "()Z", "getObsKind", "()Lcom/wangzan101/mika/core/screen/observation/ObsKind;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Item {
        private final String kind;
        private final ObsKind obsKind;
        private final String text;
        private final boolean untrusted;
        private final String where;

        public Item(String kind, String text, String str, boolean z, ObsKind obsKind) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(text, "text");
            this.kind = kind;
            this.text = text;
            this.where = str;
            this.untrusted = z;
            this.obsKind = obsKind;
        }

        public final String getKind() {
            return this.kind;
        }

        public final ObsKind getObsKind() {
            return this.obsKind;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean getUntrusted() {
            return this.untrusted;
        }

        public final String getWhere() {
            return this.where;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Item> items(List<? extends RunEvent> events) {
        String name;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        for (RunEvent runEvent : events) {
            Object item = null;
            if (runEvent instanceof RunEvent.ModelReply) {
                RunEvent.ModelReply modelReply = (RunEvent.ModelReply) runEvent;
                String string = StringsKt.trim((CharSequence) modelReply.getText()).toString();
                if (!modelReply.getActed() || modelReply.getTool() == null || string.length() <= 0 || !linkedHashSet.add(string)) {
                    string = null;
                }
                if (string != null) {
                    item = new Item("note", INSTANCE.clip(string, 2000), null, false, null);
                }
            } else if (runEvent instanceof RunEvent.Observed) {
                RunEvent.Observed observed = (RunEvent.Observed) runEvent;
                String string2 = StringsKt.trim((CharSequence) observed.getText()).toString();
                if (string2.length() <= 0 || !linkedHashSet.add(string2)) {
                    string2 = null;
                }
                if (string2 != null) {
                    Observation observation = observed.observation();
                    String wire = observation.getKind().getWire();
                    String strClip = INSTANCE.clip(string2, 2000);
                    String title = observation.getTitle();
                    if (title == null) {
                        Place place = observation.getPlace();
                        name = place != null ? place.getName() : null;
                    } else {
                        name = title;
                    }
                    item = new Item(wire, strClip, name, observed.getUntrusted(), observation.getKind());
                }
            } else if (runEvent instanceof RunEvent.Criteria) {
                HistoryRead historyRead = INSTANCE;
                String strProgress = historyRead.progress((RunEvent.Criteria) runEvent);
                if (strProgress.length() <= 0 || !linkedHashSet.add(strProgress)) {
                    strProgress = null;
                }
                if (strProgress != null) {
                    item = new Item("progress", historyRead.clip(strProgress, 2000), null, false, null);
                }
            }
            if (item != null) {
                arrayList.add(item);
            }
        }
        return arrayList;
    }

    private final String progress(RunEvent.Criteria e) {
        StringBuilder sb = new StringBuilder();
        if (!e.getCriteria().isEmpty()) {
            sb.append("Acceptance: ").append(CollectionsKt.joinToString$default(e.getCriteria(), "; ", null, null, 0, null, null, 62, null));
        }
        Set<Integer> confirmedIds = e.getConfirmedIds();
        if (confirmedIds != null) {
            sb.append("\nConfirmed goals: ").append(confirmedIds.size()).append(IOUtils.DIR_SEPARATOR_UNIX).append(e.getCriteria().size());
        }
        RunEvent.Progress progress = e.getProgress();
        if (progress != null) {
            if (e.getConfirmedIds() != null) {
                progress = null;
            }
            if (progress != null) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append("Confirmed progress: ").append(progress.getName());
                if (progress.getDone() != null) {
                    sb.append(' ').append(progress.getDone().intValue());
                }
                if (progress.getTotal() != null) {
                    sb.append(IOUtils.DIR_SEPARATOR_UNIX).append(progress.getTotal().intValue());
                }
                String boundary = progress.getBoundary();
                if (boundary != null) {
                    String str = StringsKt.isBlank(boundary) ? null : boundary;
                    if (str != null) {
                        sb.append("; boundary: ").append(str);
                    }
                }
            }
        }
        if (e.getComplete()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append("All acceptance criteria were reported met.");
        }
        return sb.toString();
    }

    private final String time(long ms, ZoneId zone) {
        return TIME.format(Instant.ofEpochMilli(ms).atZone(zone));
    }

    private final String clip(String s, int max) {
        if (s.length() <= max) {
            return s;
        }
        return StringsKt.take(s, max - 1) + "…";
    }

    private final String outcome(Turn t, int max) {
        String strClip = clip(t.getOutcome(), max);
        return NoticeTurn.INSTANCE.isNotice(t) ? NoticeTurn.INSTANCE.untrusted(strClip) : strClip;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final <T> Object safe(T t, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C13691 c13691;
        if (continuation instanceof C13691) {
            c13691 = (C13691) continuation;
            if ((c13691.label & Integer.MIN_VALUE) != 0) {
                c13691.label -= Integer.MIN_VALUE;
            } else {
                c13691 = new C13691(continuation);
            }
        } else {
            c13691 = new C13691(continuation);
        }
        Object objInvoke = c13691.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13691.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                c13691.L$0 = t;
                c13691.label = 1;
                objInvoke = function1.invoke(c13691);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                t = (T) c13691.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            return objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return t;
        }
    }
}
