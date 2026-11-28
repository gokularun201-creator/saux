package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.model.usage.DeepSeekCost;
import com.wangzan101.mika.core.model.usage.DeepSeekCost$$serializer;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RunMetrics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bO\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u007f2\u00020\u0001:\u0004~\u007f\u0080\u0001B¯\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$B\u0091\u0002\b\u0010\u0012\u0006\u0010%\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\f\u0012\u0006\u0010\u001c\u001a\u00020\f\u0012\u0006\u0010\u001d\u001a\u00020\f\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0004\b#\u0010(J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0006HÆ\u0003J\t\u0010W\u001a\u00020\u0006HÆ\u0003J\t\u0010X\u001a\u00020\tHÆ\u0003J\u0010\u0010Y\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00102J\t\u0010Z\u001a\u00020\fHÆ\u0003J\t\u0010[\u001a\u00020\fHÆ\u0003J\t\u0010\\\u001a\u00020\fHÆ\u0003J\t\u0010]\u001a\u00020\u0006HÆ\u0003J\t\u0010^\u001a\u00020\u0006HÆ\u0003J\t\u0010_\u001a\u00020\u0006HÆ\u0003J\u0010\u0010`\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010<J\u0010\u0010b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00102J\u0010\u0010c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00102J\t\u0010d\u001a\u00020\u0006HÆ\u0003J\t\u0010e\u001a\u00020\u0006HÆ\u0003J\t\u0010f\u001a\u00020\u0006HÆ\u0003J\t\u0010g\u001a\u00020\u0006HÆ\u0003J\t\u0010h\u001a\u00020\u0006HÆ\u0003J\t\u0010i\u001a\u00020\fHÆ\u0003J\t\u0010j\u001a\u00020\fHÆ\u0003J\t\u0010k\u001a\u00020\fHÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\"HÆ\u0003J¶\u0002\u0010p\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0002\u0010qJ\u0013\u0010r\u001a\u00020\t2\b\u0010s\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010t\u001a\u00020\fHÖ\u0001J\t\u0010u\u001a\u00020\u0003HÖ\u0001J%\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020\u00002\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|H\u0001¢\u0006\u0002\b}R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00103\u001a\u0004\b1\u00102R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b6\u00105R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b7\u00105R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b9\u0010-R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b:\u0010-R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010=\u001a\u0004\b;\u0010<R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010=\u001a\u0004\b>\u0010<R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00103\u001a\u0004\b?\u00102R\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00103\u001a\u0004\b@\u00102R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bA\u0010-R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bB\u0010-R\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010-R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bD\u0010-R\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bE\u0010-R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bF\u00105R\u0011\u0010\u001c\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bG\u00105R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bH\u00105R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010*R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010*R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010*R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0011\u0010N\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bO\u0010-R\u0011\u0010P\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bQ\u0010-R\u0011\u0010R\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bS\u00100¨\u0006\u0081\u0001"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetrics;", "", "runId", "", TaskService.EXTRA_GOAL, "startedAtMs", "", "totalMs", "ended", "", "firstFeedbackMs", "modelCalls", "", "lightCalls", "callsWithoutUsage", "inputTokens", "outputTokens", "cachedTokens", "allCalls", "allHttpCalls", "allInputTokens", "allOutputTokens", "modelMs", "retryWaitMs", "observeMs", "actMs", "uiWaitMs", "observeCalls", "actCalls", "steps", "outcome", "failKind", "judged", "deepSeekCost", "Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRunId", "()Ljava/lang/String;", "getGoal", "getStartedAtMs", "()J", "getTotalMs", "getEnded", "()Z", "getFirstFeedbackMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getModelCalls", "()I", "getLightCalls", "getCallsWithoutUsage", "getInputTokens", "getOutputTokens", "getCachedTokens", "getAllCalls", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getAllHttpCalls", "getAllInputTokens", "getAllOutputTokens", "getModelMs", "getRetryWaitMs", "getObserveMs", "getActMs", "getUiWaitMs", "getObserveCalls", "getActCalls", "getSteps", "getOutcome", "getFailKind", "getJudged", "getDeepSeekCost", "()Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;", "otherMs", "getOtherMs", "tokens", "getTokens", "succeeded", "getSucceeded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Ljava/lang/String;JJZLjava/lang/Long;IIIJJJLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;JJJJJIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/usage/DeepSeekCost;)Lcom/wangzan101/mika/core/run/record/RunMetrics;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Builder", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RunMetrics {
    private static final String ACT = "act";
    public static final int GOAL_MAX = 80;
    private static final String OBSERVE = "observe";
    private static final String ROLE_LIGHT = "light";
    public static final String UNFINISHED = "unfinished";
    private final int actCalls;
    private final long actMs;
    private final Integer allCalls;
    private final Integer allHttpCalls;
    private final Long allInputTokens;
    private final Long allOutputTokens;
    private final long cachedTokens;
    private final int callsWithoutUsage;
    private final DeepSeekCost deepSeekCost;
    private final boolean ended;
    private final String failKind;
    private final Long firstFeedbackMs;
    private final String goal;
    private final long inputTokens;
    private final String judged;
    private final int lightCalls;
    private final int modelCalls;
    private final long modelMs;
    private final int observeCalls;
    private final long observeMs;
    private final String outcome;
    private final long outputTokens;
    private final long retryWaitMs;
    private final String runId;
    private final long startedAtMs;
    private final int steps;
    private final long totalMs;
    private final long uiWaitMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> NESTED = SetsKt.setOf((Object[]) new String[]{"batch", "script"});
    private static final Set<String> SUCCESS = SetsKt.setOf((Object[]) new String[]{"succeeded", "unverified"});
    private static final Set<String> NOT_DONE = SetsKt.setOf((Object[]) new String[]{"partial", "not_possible"});

    public RunMetrics() {
        this((String) null, (String) null, 0L, 0L, false, (Long) null, 0, 0, 0, 0L, 0L, 0L, (Integer) null, (Integer) null, (Long) null, (Long) null, 0L, 0L, 0L, 0L, 0L, 0, 0, 0, (String) null, (String) null, (String) null, (DeepSeekCost) null, 268435455, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getInputTokens() {
        return this.inputTokens;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getOutputTokens() {
        return this.outputTokens;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getCachedTokens() {
        return this.cachedTokens;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getAllCalls() {
        return this.allCalls;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getAllHttpCalls() {
        return this.allHttpCalls;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Long getAllInputTokens() {
        return this.allInputTokens;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getAllOutputTokens() {
        return this.allOutputTokens;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final long getModelMs() {
        return this.modelMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getRetryWaitMs() {
        return this.retryWaitMs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final long getObserveMs() {
        return this.observeMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final long getActMs() {
        return this.actMs;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final long getUiWaitMs() {
        return this.uiWaitMs;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getObserveCalls() {
        return this.observeCalls;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getActCalls() {
        return this.actCalls;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getFailKind() {
        return this.failKind;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getJudged() {
        return this.judged;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final DeepSeekCost getDeepSeekCost() {
        return this.deepSeekCost;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getTotalMs() {
        return this.totalMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnded() {
        return this.ended;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getFirstFeedbackMs() {
        return this.firstFeedbackMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getModelCalls() {
        return this.modelCalls;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getLightCalls() {
        return this.lightCalls;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getCallsWithoutUsage() {
        return this.callsWithoutUsage;
    }

    public final RunMetrics copy(String runId, String goal, long startedAtMs, long totalMs, boolean ended, Long firstFeedbackMs, int modelCalls, int lightCalls, int callsWithoutUsage, long inputTokens, long outputTokens, long cachedTokens, Integer allCalls, Integer allHttpCalls, Long allInputTokens, Long allOutputTokens, long modelMs, long retryWaitMs, long observeMs, long actMs, long uiWaitMs, int observeCalls, int actCalls, int steps, String outcome, String failKind, String judged, DeepSeekCost deepSeekCost) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        return new RunMetrics(runId, goal, startedAtMs, totalMs, ended, firstFeedbackMs, modelCalls, lightCalls, callsWithoutUsage, inputTokens, outputTokens, cachedTokens, allCalls, allHttpCalls, allInputTokens, allOutputTokens, modelMs, retryWaitMs, observeMs, actMs, uiWaitMs, observeCalls, actCalls, steps, outcome, failKind, judged, deepSeekCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RunMetrics)) {
            return false;
        }
        RunMetrics runMetrics = (RunMetrics) other;
        return Intrinsics.areEqual(this.runId, runMetrics.runId) && Intrinsics.areEqual(this.goal, runMetrics.goal) && this.startedAtMs == runMetrics.startedAtMs && this.totalMs == runMetrics.totalMs && this.ended == runMetrics.ended && Intrinsics.areEqual(this.firstFeedbackMs, runMetrics.firstFeedbackMs) && this.modelCalls == runMetrics.modelCalls && this.lightCalls == runMetrics.lightCalls && this.callsWithoutUsage == runMetrics.callsWithoutUsage && this.inputTokens == runMetrics.inputTokens && this.outputTokens == runMetrics.outputTokens && this.cachedTokens == runMetrics.cachedTokens && Intrinsics.areEqual(this.allCalls, runMetrics.allCalls) && Intrinsics.areEqual(this.allHttpCalls, runMetrics.allHttpCalls) && Intrinsics.areEqual(this.allInputTokens, runMetrics.allInputTokens) && Intrinsics.areEqual(this.allOutputTokens, runMetrics.allOutputTokens) && this.modelMs == runMetrics.modelMs && this.retryWaitMs == runMetrics.retryWaitMs && this.observeMs == runMetrics.observeMs && this.actMs == runMetrics.actMs && this.uiWaitMs == runMetrics.uiWaitMs && this.observeCalls == runMetrics.observeCalls && this.actCalls == runMetrics.actCalls && this.steps == runMetrics.steps && Intrinsics.areEqual(this.outcome, runMetrics.outcome) && Intrinsics.areEqual(this.failKind, runMetrics.failKind) && Intrinsics.areEqual(this.judged, runMetrics.judged) && Intrinsics.areEqual(this.deepSeekCost, runMetrics.deepSeekCost);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.runId.hashCode() * 31) + this.goal.hashCode()) * 31) + Long.hashCode(this.startedAtMs)) * 31) + Long.hashCode(this.totalMs)) * 31) + Boolean.hashCode(this.ended)) * 31;
        Long l = this.firstFeedbackMs;
        int iHashCode2 = (((((((((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Integer.hashCode(this.modelCalls)) * 31) + Integer.hashCode(this.lightCalls)) * 31) + Integer.hashCode(this.callsWithoutUsage)) * 31) + Long.hashCode(this.inputTokens)) * 31) + Long.hashCode(this.outputTokens)) * 31) + Long.hashCode(this.cachedTokens)) * 31;
        Integer num = this.allCalls;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.allHttpCalls;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.allInputTokens;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.allOutputTokens;
        int iHashCode6 = (((((((((((((((((((iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31) + Long.hashCode(this.modelMs)) * 31) + Long.hashCode(this.retryWaitMs)) * 31) + Long.hashCode(this.observeMs)) * 31) + Long.hashCode(this.actMs)) * 31) + Long.hashCode(this.uiWaitMs)) * 31) + Integer.hashCode(this.observeCalls)) * 31) + Integer.hashCode(this.actCalls)) * 31) + Integer.hashCode(this.steps)) * 31) + this.outcome.hashCode()) * 31;
        String str = this.failKind;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.judged;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        DeepSeekCost deepSeekCost = this.deepSeekCost;
        return iHashCode8 + (deepSeekCost != null ? deepSeekCost.hashCode() : 0);
    }

    public String toString() {
        return "RunMetrics(runId=" + this.runId + ", goal=" + this.goal + ", startedAtMs=" + this.startedAtMs + ", totalMs=" + this.totalMs + ", ended=" + this.ended + ", firstFeedbackMs=" + this.firstFeedbackMs + ", modelCalls=" + this.modelCalls + ", lightCalls=" + this.lightCalls + ", callsWithoutUsage=" + this.callsWithoutUsage + ", inputTokens=" + this.inputTokens + ", outputTokens=" + this.outputTokens + ", cachedTokens=" + this.cachedTokens + ", allCalls=" + this.allCalls + ", allHttpCalls=" + this.allHttpCalls + ", allInputTokens=" + this.allInputTokens + ", allOutputTokens=" + this.allOutputTokens + ", modelMs=" + this.modelMs + ", retryWaitMs=" + this.retryWaitMs + ", observeMs=" + this.observeMs + ", actMs=" + this.actMs + ", uiWaitMs=" + this.uiWaitMs + ", observeCalls=" + this.observeCalls + ", actCalls=" + this.actCalls + ", steps=" + this.steps + ", outcome=" + this.outcome + ", failKind=" + this.failKind + ", judged=" + this.judged + ", deepSeekCost=" + this.deepSeekCost + ")";
    }

    public /* synthetic */ RunMetrics(int i, String str, String str2, long j, long j2, boolean z, Long l, int i2, int i3, int i4, long j3, long j4, long j5, Integer num, Integer num2, Long l2, Long l3, long j6, long j7, long j8, long j9, long j10, int i5, int i6, int i7, String str3, String str4, String str5, DeepSeekCost deepSeekCost, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.runId = "";
        } else {
            this.runId = str;
        }
        if ((i & 2) == 0) {
            this.goal = "";
        } else {
            this.goal = str2;
        }
        if ((i & 4) == 0) {
            this.startedAtMs = 0L;
        } else {
            this.startedAtMs = j;
        }
        if ((i & 8) == 0) {
            this.totalMs = 0L;
        } else {
            this.totalMs = j2;
        }
        if ((i & 16) == 0) {
            this.ended = false;
        } else {
            this.ended = z;
        }
        if ((i & 32) == 0) {
            this.firstFeedbackMs = null;
        } else {
            this.firstFeedbackMs = l;
        }
        if ((i & 64) == 0) {
            this.modelCalls = 0;
        } else {
            this.modelCalls = i2;
        }
        if ((i & 128) == 0) {
            this.lightCalls = 0;
        } else {
            this.lightCalls = i3;
        }
        if ((i & 256) == 0) {
            this.callsWithoutUsage = 0;
        } else {
            this.callsWithoutUsage = i4;
        }
        if ((i & 512) == 0) {
            this.inputTokens = 0L;
        } else {
            this.inputTokens = j3;
        }
        if ((i & 1024) == 0) {
            this.outputTokens = 0L;
        } else {
            this.outputTokens = j4;
        }
        if ((i & 2048) == 0) {
            this.cachedTokens = 0L;
        } else {
            this.cachedTokens = j5;
        }
        if ((i & 4096) == 0) {
            this.allCalls = null;
        } else {
            this.allCalls = num;
        }
        if ((i & 8192) == 0) {
            this.allHttpCalls = null;
        } else {
            this.allHttpCalls = num2;
        }
        if ((i & 16384) == 0) {
            this.allInputTokens = null;
        } else {
            this.allInputTokens = l2;
        }
        if ((32768 & i) == 0) {
            this.allOutputTokens = null;
        } else {
            this.allOutputTokens = l3;
        }
        if ((65536 & i) == 0) {
            this.modelMs = 0L;
        } else {
            this.modelMs = j6;
        }
        if ((131072 & i) == 0) {
            this.retryWaitMs = 0L;
        } else {
            this.retryWaitMs = j7;
        }
        if ((262144 & i) == 0) {
            this.observeMs = 0L;
        } else {
            this.observeMs = j8;
        }
        if ((524288 & i) == 0) {
            this.actMs = 0L;
        } else {
            this.actMs = j9;
        }
        if ((1048576 & i) == 0) {
            this.uiWaitMs = 0L;
        } else {
            this.uiWaitMs = j10;
        }
        if ((2097152 & i) == 0) {
            this.observeCalls = 0;
        } else {
            this.observeCalls = i5;
        }
        if ((4194304 & i) == 0) {
            this.actCalls = 0;
        } else {
            this.actCalls = i6;
        }
        if ((8388608 & i) == 0) {
            this.steps = 0;
        } else {
            this.steps = i7;
        }
        this.outcome = (16777216 & i) == 0 ? UNFINISHED : str3;
        if ((33554432 & i) == 0) {
            this.failKind = null;
        } else {
            this.failKind = str4;
        }
        if ((67108864 & i) == 0) {
            this.judged = null;
        } else {
            this.judged = str5;
        }
        if ((i & 134217728) == 0) {
            this.deepSeekCost = null;
        } else {
            this.deepSeekCost = deepSeekCost;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RunMetrics self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.runId, "")) {
            output.encodeStringElement(serialDesc, 0, self.runId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.goal, "")) {
            output.encodeStringElement(serialDesc, 1, self.goal);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.startedAtMs != 0) {
            output.encodeLongElement(serialDesc, 2, self.startedAtMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.totalMs != 0) {
            output.encodeLongElement(serialDesc, 3, self.totalMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.ended) {
            output.encodeBooleanElement(serialDesc, 4, self.ended);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.firstFeedbackMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.firstFeedbackMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.modelCalls != 0) {
            output.encodeIntElement(serialDesc, 6, self.modelCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.lightCalls != 0) {
            output.encodeIntElement(serialDesc, 7, self.lightCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.callsWithoutUsage != 0) {
            output.encodeIntElement(serialDesc, 8, self.callsWithoutUsage);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.inputTokens != 0) {
            output.encodeLongElement(serialDesc, 9, self.inputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.outputTokens != 0) {
            output.encodeLongElement(serialDesc, 10, self.outputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.cachedTokens != 0) {
            output.encodeLongElement(serialDesc, 11, self.cachedTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.allCalls != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, IntSerializer.INSTANCE, self.allCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || self.allHttpCalls != null) {
            output.encodeNullableSerializableElement(serialDesc, 13, IntSerializer.INSTANCE, self.allHttpCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || self.allInputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 14, LongSerializer.INSTANCE, self.allInputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || self.allOutputTokens != null) {
            output.encodeNullableSerializableElement(serialDesc, 15, LongSerializer.INSTANCE, self.allOutputTokens);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || self.modelMs != 0) {
            output.encodeLongElement(serialDesc, 16, self.modelMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 17) || self.retryWaitMs != 0) {
            output.encodeLongElement(serialDesc, 17, self.retryWaitMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 18) || self.observeMs != 0) {
            output.encodeLongElement(serialDesc, 18, self.observeMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 19) || self.actMs != 0) {
            output.encodeLongElement(serialDesc, 19, self.actMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 20) || self.uiWaitMs != 0) {
            output.encodeLongElement(serialDesc, 20, self.uiWaitMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 21) || self.observeCalls != 0) {
            output.encodeIntElement(serialDesc, 21, self.observeCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 22) || self.actCalls != 0) {
            output.encodeIntElement(serialDesc, 22, self.actCalls);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 23) || self.steps != 0) {
            output.encodeIntElement(serialDesc, 23, self.steps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 24) || !Intrinsics.areEqual(self.outcome, UNFINISHED)) {
            output.encodeStringElement(serialDesc, 24, self.outcome);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 25) || self.failKind != null) {
            output.encodeNullableSerializableElement(serialDesc, 25, StringSerializer.INSTANCE, self.failKind);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 26) || self.judged != null) {
            output.encodeNullableSerializableElement(serialDesc, 26, StringSerializer.INSTANCE, self.judged);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 27) && self.deepSeekCost == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 27, DeepSeekCost$$serializer.INSTANCE, self.deepSeekCost);
    }

    public RunMetrics(String runId, String goal, long j, long j2, boolean z, Long l, int i, int i2, int i3, long j3, long j4, long j5, Integer num, Integer num2, Long l2, Long l3, long j6, long j7, long j8, long j9, long j10, int i4, int i5, int i6, String outcome, String str, String str2, DeepSeekCost deepSeekCost) {
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this.runId = runId;
        this.goal = goal;
        this.startedAtMs = j;
        this.totalMs = j2;
        this.ended = z;
        this.firstFeedbackMs = l;
        this.modelCalls = i;
        this.lightCalls = i2;
        this.callsWithoutUsage = i3;
        this.inputTokens = j3;
        this.outputTokens = j4;
        this.cachedTokens = j5;
        this.allCalls = num;
        this.allHttpCalls = num2;
        this.allInputTokens = l2;
        this.allOutputTokens = l3;
        this.modelMs = j6;
        this.retryWaitMs = j7;
        this.observeMs = j8;
        this.actMs = j9;
        this.uiWaitMs = j10;
        this.observeCalls = i4;
        this.actCalls = i5;
        this.steps = i6;
        this.outcome = outcome;
        this.failKind = str;
        this.judged = str2;
        this.deepSeekCost = deepSeekCost;
    }

    public /* synthetic */ RunMetrics(String str, String str2, long j, long j2, boolean z, Long l, int i, int i2, int i3, long j3, long j4, long j5, Integer num, Integer num2, Long l2, Long l3, long j6, long j7, long j8, long j9, long j10, int i4, int i5, int i6, String str3, String str4, String str5, DeepSeekCost deepSeekCost, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) == 0 ? str2 : "", (i7 & 4) != 0 ? 0L : j, (i7 & 8) != 0 ? 0L : j2, (i7 & 16) != 0 ? false : z, (i7 & 32) != 0 ? null : l, (i7 & 64) != 0 ? 0 : i, (i7 & 128) != 0 ? 0 : i2, (i7 & 256) != 0 ? 0 : i3, (i7 & 512) != 0 ? 0L : j3, (i7 & 1024) != 0 ? 0L : j4, (i7 & 2048) != 0 ? 0L : j5, (i7 & 4096) != 0 ? null : num, (i7 & 8192) != 0 ? null : num2, (i7 & 16384) != 0 ? null : l2, (i7 & 32768) != 0 ? null : l3, (i7 & 65536) != 0 ? 0L : j6, (i7 & 131072) != 0 ? 0L : j7, (i7 & 262144) != 0 ? 0L : j8, (i7 & 524288) != 0 ? 0L : j9, (i7 & 1048576) != 0 ? 0L : j10, (i7 & 2097152) != 0 ? 0 : i4, (i7 & 4194304) != 0 ? 0 : i5, (i7 & 8388608) != 0 ? 0 : i6, (i7 & 16777216) != 0 ? UNFINISHED : str3, (i7 & 33554432) != 0 ? null : str4, (i7 & 67108864) != 0 ? null : str5, (i7 & 134217728) != 0 ? null : deepSeekCost);
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final long getTotalMs() {
        return this.totalMs;
    }

    public final boolean getEnded() {
        return this.ended;
    }

    public final Long getFirstFeedbackMs() {
        return this.firstFeedbackMs;
    }

    public final int getModelCalls() {
        return this.modelCalls;
    }

    public final int getLightCalls() {
        return this.lightCalls;
    }

    public final int getCallsWithoutUsage() {
        return this.callsWithoutUsage;
    }

    public final long getInputTokens() {
        return this.inputTokens;
    }

    public final long getOutputTokens() {
        return this.outputTokens;
    }

    public final long getCachedTokens() {
        return this.cachedTokens;
    }

    public final Integer getAllCalls() {
        return this.allCalls;
    }

    public final Integer getAllHttpCalls() {
        return this.allHttpCalls;
    }

    public final Long getAllInputTokens() {
        return this.allInputTokens;
    }

    public final Long getAllOutputTokens() {
        return this.allOutputTokens;
    }

    public final long getModelMs() {
        return this.modelMs;
    }

    public final long getRetryWaitMs() {
        return this.retryWaitMs;
    }

    public final long getObserveMs() {
        return this.observeMs;
    }

    public final long getActMs() {
        return this.actMs;
    }

    public final long getUiWaitMs() {
        return this.uiWaitMs;
    }

    public final int getObserveCalls() {
        return this.observeCalls;
    }

    public final int getActCalls() {
        return this.actCalls;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getFailKind() {
        return this.failKind;
    }

    public final String getJudged() {
        return this.judged;
    }

    public final DeepSeekCost getDeepSeekCost() {
        return this.deepSeekCost;
    }

    public final long getOtherMs() {
        return RangesKt.coerceAtLeast(((this.totalMs - this.modelMs) - this.observeMs) - this.actMs, 0L);
    }

    public final long getTokens() {
        return this.inputTokens + this.outputTokens;
    }

    public final boolean getSucceeded() {
        return SUCCESS.contains(this.outcome) && !CollectionsKt.contains(NOT_DONE, this.judged);
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001*B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\bH\u0002J\b\u0010(\u001a\u0004\u0018\u00010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000RR\u0010\u001e\u001aF\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00030 \u0012\u0004\u0012\u00020\u00030\u001fj\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00030 \u0012\u0004\u0012\u00020\u0003`!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetrics$Builder;", "", "runId", "", "<init>", "(Ljava/lang/String;)V", TaskService.EXTRA_GOAL, "started", "", "Ljava/lang/Long;", "last", "ended", "Lcom/wangzan101/mika/core/run/record/RunEvent$TaskEnded;", "firstFeedback", "calls", "", "light", "noUsage", "input", "output", "cached", McpCategory.ALL, "Lcom/wangzan101/mika/core/run/record/RunEvent$ModelCalls;", "modelMs", "retryMs", "steps", "judged", "tools", "", "Lcom/wangzan101/mika/core/run/record/RunMetrics$Builder$Tool;", "kinds", "Ljava/util/HashMap;", "Lkotlin/Triple;", "Lkotlin/collections/HashMap;", "add", "", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "feedback", MainScreenWatch.KEY_AT, "build", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "Tool", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private RunEvent.ModelCalls all;
        private long cached;
        private int calls;
        private RunEvent.TaskEnded ended;
        private Long firstFeedback;
        private String goal;
        private long input;
        private String judged;
        private final HashMap<Triple<String, Integer, String>, String> kinds;
        private long last;
        private int light;
        private long modelMs;
        private int noUsage;
        private long output;
        private long retryMs;
        private final String runId;
        private Long started;
        private int steps;
        private final List<Tool> tools;

        /* JADX WARN: Multi-variable type inference failed */
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: RunMetrics.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetrics$Builder$Tool;", "", "step", "", TaskService.EXTRA_SOURCE, "", "callId", "durationMs", "", "waitMs", "<init>", "(ILjava/lang/String;Ljava/lang/String;JJ)V", "getStep", "()I", "getSource", "()Ljava/lang/String;", "getCallId", "getDurationMs", "()J", "getWaitMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        static final class Tool {
            private final String callId;
            private final long durationMs;
            private final String source;
            private final int step;
            private final long waitMs;

            public Tool(int i, String source, String str, long j, long j2) {
                Intrinsics.checkNotNullParameter(source, "source");
                this.step = i;
                this.source = source;
                this.callId = str;
                this.durationMs = j;
                this.waitMs = j2;
            }

            public final String getCallId() {
                return this.callId;
            }

            public final long getDurationMs() {
                return this.durationMs;
            }

            public final String getSource() {
                return this.source;
            }

            public final int getStep() {
                return this.step;
            }

            public final long getWaitMs() {
                return this.waitMs;
            }
        }

        public Builder(String runId) {
            Intrinsics.checkNotNullParameter(runId, "runId");
            this.runId = runId;
            this.goal = "";
            this.tools = new ArrayList();
            this.kinds = new HashMap<>();
        }

        public /* synthetic */ Builder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final void add(RunEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            this.last = Math.max(this.last, e.getAtMs());
            if (e instanceof RunEvent.TaskStarted) {
                if (this.started == null) {
                    RunEvent.TaskStarted taskStarted = (RunEvent.TaskStarted) e;
                    this.started = Long.valueOf(taskStarted.getAtMs());
                    this.goal = StringsKt.take(taskStarted.getGoal(), 80);
                    return;
                }
                return;
            }
            if (e instanceof RunEvent.ModelReply) {
                this.calls++;
                RunEvent.ModelReply modelReply = (RunEvent.ModelReply) e;
                if (Intrinsics.areEqual(modelReply.getRole(), "light") || !modelReply.getActed()) {
                    this.light++;
                }
                if (modelReply.getInputTokens() == null && modelReply.getOutputTokens() == null) {
                    this.noUsage++;
                }
                long j = this.input;
                Integer inputTokens = modelReply.getInputTokens();
                this.input = j + ((long) (inputTokens != null ? inputTokens.intValue() : 0));
                long j2 = this.output;
                Integer outputTokens = modelReply.getOutputTokens();
                this.output = j2 + ((long) (outputTokens != null ? outputTokens.intValue() : 0));
                long j3 = this.cached;
                Integer cachedTokens = modelReply.getCachedTokens();
                this.cached = j3 + ((long) (cachedTokens != null ? cachedTokens.intValue() : 0));
                this.modelMs += RangesKt.coerceAtLeast(modelReply.getLatencyMs(), 0L);
                this.retryMs += RangesKt.coerceAtLeast(modelReply.getRetryWaitMs(), 0L);
                if (modelReply.getActed()) {
                    this.steps = Math.max(this.steps, modelReply.getStep());
                    Long repliedAtMs = modelReply.getRepliedAtMs();
                    feedback(repliedAtMs != null ? repliedAtMs.longValue() : modelReply.getAtMs());
                    return;
                }
                return;
            }
            if (e instanceof RunEvent.ToolResult) {
                RunEvent.ToolResult toolResult = (RunEvent.ToolResult) e;
                this.tools.add(new Tool(toolResult.getStep(), toolResult.getSource(), toolResult.getCallId(), RangesKt.coerceAtLeast(toolResult.getDurationMs(), 0L), RangesKt.coerceAtLeast(toolResult.getWaitMs(), 0L)));
                return;
            }
            if (e instanceof RunEvent.Activity) {
                RunEvent.Activity activity = (RunEvent.Activity) e;
                this.kinds.put(new Triple<>(activity.getSource(), Integer.valueOf(activity.getStep()), activity.getCallId()), activity.getKind());
                feedback(activity.getAtMs());
            } else if (e instanceof RunEvent.TaskEnded) {
                if (this.ended == null) {
                    this.ended = (RunEvent.TaskEnded) e;
                }
            } else if (e instanceof RunEvent.ModelCalls) {
                this.all = (RunEvent.ModelCalls) e;
            } else if (e instanceof RunEvent.OutcomeJudged) {
                this.judged = ((RunEvent.OutcomeJudged) e).getOutcome();
            }
        }

        private final void feedback(long at) {
            Long l = this.firstFeedback;
            if (l != null) {
                Intrinsics.checkNotNull(l);
                if (at >= l.longValue()) {
                    return;
                }
            }
            this.firstFeedback = Long.valueOf(at);
        }

        public final RunMetrics build() {
            int i;
            int i2;
            int i3;
            String outcome;
            long jCoerceAtLeast;
            Long l = this.started;
            if (l == null) {
                return null;
            }
            long jLongValue = l.longValue();
            RunEvent.TaskEnded taskEnded = this.ended;
            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.run.record.RunMetrics$Builder$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RunMetrics.Builder.build$lambda$0(this.f$0, (RunMetrics.Builder.Tool) obj);
                }
            };
            List<Tool> list = this.tools;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!RunMetrics.NESTED.contains(((Tool) obj).getSource())) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            Pair pair = new Pair(arrayList, arrayList2);
            List<Tool> list2 = (List) pair.component1();
            List list3 = (List) pair.component2();
            long durationMs = 0;
            long j = 0;
            for (Tool tool : list2) {
                String str = (String) function1.invoke(tool);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list3) {
                    if (((Tool) obj2).getStep() == tool.getStep()) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : arrayList4) {
                    if (Intrinsics.areEqual(function1.invoke((Tool) obj3), RunMetrics.OBSERVE)) {
                        arrayList5.add(obj3);
                    }
                }
                Iterator it = arrayList5.iterator();
                long durationMs2 = 0;
                while (it.hasNext()) {
                    durationMs2 += ((Tool) it.next()).getDurationMs();
                }
                Function1 function2 = function1;
                long jCoerceAtMost = RangesKt.coerceAtMost(durationMs2, tool.getDurationMs());
                if (Intrinsics.areEqual(str, RunMetrics.OBSERVE)) {
                    durationMs += tool.getDurationMs();
                } else {
                    if (!arrayList4.isEmpty()) {
                        durationMs += jCoerceAtMost;
                        jCoerceAtLeast = RangesKt.coerceAtLeast((tool.getDurationMs() - jCoerceAtMost) - tool.getWaitMs(), 0L);
                    } else if (str != null) {
                        jCoerceAtLeast = RangesKt.coerceAtLeast(tool.getDurationMs() - tool.getWaitMs(), 0L);
                    }
                    j += jCoerceAtLeast;
                }
                function1 = function2;
            }
            Collection<String> collectionValues = this.kinds.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            String str2 = this.runId;
            String str3 = this.goal;
            long jCoerceAtLeast2 = RangesKt.coerceAtLeast((taskEnded != null ? taskEnded.getAtMs() : this.last) - jLongValue, 0L);
            boolean z = taskEnded != null;
            Long l2 = this.firstFeedback;
            Long lValueOf = l2 != null ? Long.valueOf(RangesKt.coerceAtLeast(l2.longValue() - jLongValue, 0L)) : null;
            int i4 = this.calls;
            int i5 = this.light;
            int i6 = this.noUsage;
            long j2 = this.input;
            long j3 = this.output;
            long j4 = this.cached;
            RunEvent.ModelCalls modelCalls = this.all;
            Integer numValueOf = modelCalls != null ? Integer.valueOf(modelCalls.getCalls()) : null;
            RunEvent.ModelCalls modelCalls2 = this.all;
            Integer httpCalls = modelCalls2 != null ? modelCalls2.getHttpCalls() : null;
            RunEvent.ModelCalls modelCalls3 = this.all;
            Long lValueOf2 = modelCalls3 != null ? Long.valueOf(modelCalls3.getInputTokens()) : null;
            RunEvent.ModelCalls modelCalls4 = this.all;
            Long lValueOf3 = modelCalls4 != null ? Long.valueOf(modelCalls4.getOutputTokens()) : null;
            long j5 = this.modelMs;
            long j6 = this.retryMs;
            Iterator it2 = list2.iterator();
            long waitMs = 0;
            while (it2.hasNext()) {
                waitMs += ((Tool) it2.next()).getWaitMs();
            }
            Collection<String> collection = collectionValues;
            Collection<String> collection2 = collection;
            if (collection2.isEmpty()) {
                i = i4;
                i2 = 0;
            } else {
                Iterator<T> it3 = collection.iterator();
                int i7 = 0;
                while (it3.hasNext()) {
                    int i8 = i4;
                    if (Intrinsics.areEqual((String) it3.next(), RunMetrics.OBSERVE) && (i7 = i7 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                    i4 = i8;
                }
                i = i4;
                i2 = i7;
            }
            if (collection2.isEmpty()) {
                i3 = 0;
            } else {
                Iterator<T> it4 = collection.iterator();
                int i9 = 0;
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual((String) it4.next(), RunMetrics.ACT) && (i9 = i9 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i3 = i9;
            }
            int i10 = this.steps;
            if (taskEnded == null || (outcome = taskEnded.getOutcome()) == null) {
                outcome = RunMetrics.UNFINISHED;
            }
            String str4 = outcome;
            String kind = taskEnded != null ? taskEnded.getKind() : null;
            String str5 = this.judged;
            RunEvent.ModelCalls modelCalls5 = this.all;
            return new RunMetrics(str2, str3, jLongValue, jCoerceAtLeast2, z, lValueOf, i, i5, i6, j2, j3, j4, numValueOf, httpCalls, lValueOf2, lValueOf3, j5, j6, durationMs, j, waitMs, i2, i3, i10, str4, kind, str5, modelCalls5 != null ? modelCalls5.getDeepSeekCost() : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String build$lambda$0(Builder builder, Tool t) {
            Intrinsics.checkNotNullParameter(t, "t");
            return builder.kinds.get(new Triple(t.getSource(), Integer.valueOf(t.getStep()), t.getCallId()));
        }
    }

    /* JADX INFO: compiled from: RunMetrics.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0005J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/run/record/RunMetrics$Companion;", "", "<init>", "()V", "UNFINISHED", "", "GOAL_MAX", "", "OBSERVE", "ACT", "ROLE_LIGHT", "NESTED", "", "SUCCESS", "NOT_DONE", "of", "Lcom/wangzan101/mika/core/run/record/RunMetrics;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "runId", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RunMetrics> serializer() {
            return RunMetrics$$serializer.INSTANCE;
        }

        public static /* synthetic */ RunMetrics of$default(Companion companion, List list, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = "";
            }
            return companion.of(list, str);
        }

        public final RunMetrics of(List<? extends RunEvent> events, String runId) {
            Intrinsics.checkNotNullParameter(events, "events");
            Intrinsics.checkNotNullParameter(runId, "runId");
            Builder builder = new Builder(runId);
            Iterator<T> it = events.iterator();
            while (it.hasNext()) {
                builder.add((RunEvent) it.next());
            }
            return builder.build();
        }
    }
}
