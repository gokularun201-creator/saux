package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.action.ConfirmDecision;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.ModelNeed;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.StreamingChatModel;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.usage.ConversationMeter;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.tool.CallJsonKt;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ModelCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u007f2\u00020\u0001:\u0002~\u007fB\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010 \u001a\n !*\u0004\u0018\u00010\u001f0\u001f2\u0006\u0010\"\u001a\u00020\u0003H\u0002J\u000e\u0010H\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u001aJ \u0010J\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020D2\u0006\u0010K\u001a\u00020\u00032\b\u0010L\u001a\u0004\u0018\u00010MJ.\u0010N\u001a\u00020(2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020D0\u00182\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020(2\u0006\u0010R\u001a\u00020SH\u0002J\u000e\u0010Y\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\u0003J\u0010\u0010Z\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\u0003Jr\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00030-2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00182\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020(2\u0012\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0\r2\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010eJ\u0010\u0010f\u001a\u00020\u00142\u0006\u0010g\u001a\u00020hH\u0002JT\u0010i\u001a\u00020\\2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00182\u0006\u0010b\u001a\u00020(2\b\b\u0002\u0010P\u001a\u00020\u00032\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010jJ`\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00030-2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00182\u0006\u0010b\u001a\u00020(2\b\b\u0002\u0010P\u001a\u00020\u00032\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010jJ\u0010\u0010l\u001a\u00020*2\u0006\u0010m\u001a\u00020*H\u0002J$\u0010n\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\u0006\u0010o\u001a\u00020\u0003H\u0002J\u0018\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00032\u0006\u0010q\u001a\u00020\u0003H\u0002Jf\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u00030-2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00182\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020(2\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0082@¢\u0006\u0002\u0010vJh\u0010w\u001a\u00020\\2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u00182\u0006\u0010P\u001a\u00020\u00032\u0006\u0010u\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020(2\u0014\u0010d\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020(H\u0082@¢\u0006\u0002\u0010{J$\u0010|\u001a\u00020}2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020D0\u00182\f\u0010^\u001a\b\u0012\u0004\u0012\u00020_0\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020$0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010+\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020*0-0,j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020*0-`.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00100\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001a\u00103\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R:\u00108\u001a \b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0:\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u000109X\u0086\u000e¢\u0006\u0010\n\u0002\u0010?\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010@\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00030\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010E\u001a\u001a\u0012\u0004\u0012\u00020D\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020F0-0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020(0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010W\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\bX\u0010V¨\u0006\u0080\u0001"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelCaller;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "router", "Lcom/wangzan101/mika/core/agent/ModelRouter;", "flags", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "retry", "Lcom/wangzan101/mika/core/agent/RetryPolicy;", "emit", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "autonomous", "", "trace", "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "fallbacks", "", "chainProviderIds", "", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/agent/ModelRouter;Lcom/wangzan101/mika/core/agent/SpeedFlags;Lcom/wangzan101/mika/core/agent/RetryPolicy;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLcom/wangzan101/mika/core/run/trace/RunTrace;Ljava/util/List;Ljava/util/List;)V", "compressors", "Ljava/util/IdentityHashMap;", "Lcom/wangzan101/mika/core/agent/ContextCompressor;", "compressorFor", "kotlin.jvm.PlatformType", "m", "compactions", "Lcom/wangzan101/mika/core/agent/CompactionState;", "taskRetryWaitMs", "chain", "chainIndex", "", "headError", "Lcom/wangzan101/mika/core/model/ModelError;", "trialLog", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", "value", "lastMainUsed", "getLastMainUsed", "()Lcom/wangzan101/mika/core/model/ChatModel;", "systemPrompt", "getSystemPrompt", "()Ljava/lang/String;", "setSystemPrompt", "(Ljava/lang/String;)V", "promptTransform", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "getPromptTransform", "()Lkotlin/jvm/functions/Function2;", "setPromptTransform", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "lastRetryWaitMs", "getLastRetryWaitMs", "()J", "producers", "Lcom/wangzan101/mika/core/model/Message;", "anchors", "Lcom/wangzan101/mika/core/agent/UsageMeter$Anchor;", "lastOverhead", "reset", PageDialog.PROMPT, "noteReply", "used", "usage", "Lcom/wangzan101/mika/core/model/Usage;", "requestTokens", "messages", "using", "overhead", "scale", "", "routing", "getRouting", "()Z", "recordRoles", "getRecordRoles", "roleOf", "groupOf", "routed", "Lcom/wangzan101/mika/core/model/ModelReply;", "history", "specs", "Lcom/wangzan101/mika/core/model/ToolSpec;", "track", "Lcom/wangzan101/mika/core/agent/StepTrack;", "step", "restarted", "onText", "(Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/agent/StepTrack;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsMain", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "ask", "(Ljava/util/List;Ljava/util/List;ILcom/wangzan101/mika/core/model/ChatModel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askRouted", "terminalError", "e", "viewFor", "to", "belongsTo", MainScreenWatch.KEY_FROM, "complete", "pool", "Lcom/wangzan101/mika/core/agent/ModelPool;", "policy", "(Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/agent/ModelPool;Lcom/wangzan101/mika/core/agent/RetryPolicy;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "attemptMember", "clock", "Lcom/wangzan101/mika/core/agent/ModelCaller$AttemptClock;", "maxRetries", "(Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/agent/RetryPolicy;ILkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/agent/ModelCaller$AttemptClock;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needOf", "Lcom/wangzan101/mika/core/model/ModelNeed;", "AttemptClock", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelCaller {
    private static final int RATE_LIMIT_FAILOVER_RETRIES = 1;
    private static final long RATE_LIMIT_FAILOVER_WAIT_BUDGET_MS = 5000;
    public static final String ROLE_LIGHT = "light";
    public static final String ROLE_LIGHT_REJECTED = "light_rejected";
    public static final String ROLE_MAIN = "main";
    private final IdentityHashMap<Message, Pair<ChatModel, UsageMeter.Anchor>> anchors;
    private final boolean autonomous;
    private final List<ChatModel> chain;
    private int chainIndex;
    private final List<String> chainProviderIds;
    private final IdentityHashMap<ChatModel, CompactionState> compactions;
    private final IdentityHashMap<ChatModel, ContextCompressor> compressors;
    private final Function1<RunEvent, Unit> emit;
    private final List<ChatModel> fallbacks;
    private final SpeedFlags flags;
    private ModelError headError;
    private ChatModel lastMainUsed;
    private final IdentityHashMap<ChatModel, Integer> lastOverhead;
    private long lastRetryWaitMs;
    private final ChatModel model;
    private final Function0<Long> now;
    private final IdentityHashMap<Message, ChatModel> producers;
    private Function2<? super String, ? super Continuation<? super String>, ? extends Object> promptTransform;
    private final RetryPolicy retry;
    private final ModelRouter router;
    private String systemPrompt;
    private long taskRetryWaitMs;
    private final ToolDispatcher tools;
    private final RunTrace trace;
    private final ArrayList<Pair<Integer, ModelError>> trialLog;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelCaller$ask$1, reason: invalid class name */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {}, l = {190}, m = "ask", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.ask(null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelCaller$askRouted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {1, 1, 1, 1, 1}, l = {196, 203}, m = "askRouted", n = {"history", "specs", "onText", "current", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C12471 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12471(Continuation<? super C12471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.askRouted(null, null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelCaller$attemptMember$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {328, 346, 353, 390}, m = "attemptMember", n = {"history", "specs", "using", "policy", "onText", "clock", "compressor", "compaction", "current", "raw", "sent", "step", "maxRetries", "retries", "overhead", "contextTokens", "overflowRetried", "overflowRewrote", "history", "specs", "using", "policy", "onText", "clock", "compressor", "compaction", "sent", "step", "maxRetries", "retries", "overhead", "contextTokens", "overflowRetried", "overflowRewrote", "history", "specs", "using", "policy", "onText", "clock", "compressor", "compaction", "sent", "step", "maxRetries", "retries", "overhead", "contextTokens", "overflowRetried", "overflowRewrote", "history", "specs", "using", "policy", "onText", "clock", "compressor", "compaction", "step", "maxRetries", "retries", "overhead", "contextTokens", "overflowRetried", "overflowRewrote"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6"})
    static final class C12481 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C12481(Continuation<? super C12481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.attemptMember(null, null, null, null, 0, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelCaller$complete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {LZMA2Options.NICE_LEN_MAX}, m = "complete", n = {"history", "specs", "pool", "policy", "onText", "candidates", "clock", "member", "using", "step", "index", "memberBegan"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$2", "J$0"})
    static final class C12491 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C12491(Continuation<? super C12491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.complete(null, null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.ModelCaller$routed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.ModelCaller", f = "ModelCaller.kt", i = {2, 2, 2, 2, 2, 2, 2, 2}, l = {142, 144, TarConstants.CHKSUM_OFFSET, 177}, m = "routed", n = {"history", "specs", "restarted", "onText", "r", "picked", "step", "asked"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "J$0"})
    static final class C12501 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C12501(Continuation<? super C12501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModelCaller.this.routed(null, null, null, 0, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ModelCaller(ChatModel model, ToolDispatcher tools, ModelRouter modelRouter, SpeedFlags flags, RetryPolicy retry, Function1<? super RunEvent, Unit> emit, Function0<Long> now, boolean z, RunTrace runTrace, List<? extends ChatModel> fallbacks, List<String> chainProviderIds) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(fallbacks, "fallbacks");
        Intrinsics.checkNotNullParameter(chainProviderIds, "chainProviderIds");
        this.model = model;
        this.tools = tools;
        this.router = modelRouter;
        this.flags = flags;
        this.retry = retry;
        this.emit = emit;
        this.now = now;
        this.autonomous = z;
        this.trace = runTrace;
        this.fallbacks = fallbacks;
        this.chainProviderIds = chainProviderIds;
        this.compressors = new IdentityHashMap<>();
        this.compactions = new IdentityHashMap<>();
        this.chain = CollectionsKt.plus((Collection) CollectionsKt.listOf(model), (Iterable) fallbacks);
        this.trialLog = new ArrayList<>();
        this.lastMainUsed = model;
        this.systemPrompt = "";
        this.producers = new IdentityHashMap<>();
        this.anchors = new IdentityHashMap<>();
        this.lastOverhead = new IdentityHashMap<>();
    }

    public /* synthetic */ ModelCaller(ChatModel chatModel, ToolDispatcher toolDispatcher, ModelRouter modelRouter, SpeedFlags speedFlags, RetryPolicy retryPolicy, Function1 function1, Function0 function0, boolean z, RunTrace runTrace, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, toolDispatcher, modelRouter, speedFlags, retryPolicy, function1, function0, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : runTrace, (i & 512) != 0 ? CollectionsKt.emptyList() : list, (i & 1024) != 0 ? CollectionsKt.emptyList() : list2);
    }

    private final ContextCompressor compressorFor(ChatModel m) {
        IdentityHashMap<ChatModel, ContextCompressor> identityHashMap = this.compressors;
        ContextCompressor contextCompressor = identityHashMap.get(m);
        if (contextCompressor == null) {
            contextCompressor = new ContextCompressor(this.tools.getIndex(), 0, this.flags.getStructuredCompaction(), this.tools.getInlineScreen(), m.getCapabilities().getCompactionTriggerTokens(), m.getCapabilities().getCompactionEveryRounds(), 2, null);
            identityHashMap.put(m, contextCompressor);
        }
        return contextCompressor;
    }

    public final ChatModel getLastMainUsed() {
        return this.lastMainUsed;
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final void setSystemPrompt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.systemPrompt = str;
    }

    public final Function2<String, Continuation<? super String>, Object> getPromptTransform() {
        return this.promptTransform;
    }

    public final void setPromptTransform(Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2) {
        this.promptTransform = function2;
    }

    public final long getLastRetryWaitMs() {
        return this.lastRetryWaitMs;
    }

    public final void reset(String prompt) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        this.systemPrompt = prompt;
        this.compactions.clear();
        this.taskRetryWaitMs = 0L;
        this.chainIndex = 0;
        this.headError = null;
        this.trialLog.clear();
        this.lastMainUsed = this.model;
        Collection<ContextCompressor> collectionValues = this.compressors.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ContextCompressor) it.next()).forget();
        }
        this.producers.clear();
        this.anchors.clear();
        this.lastOverhead.clear();
    }

    public final void noteReply(Message m, ChatModel used, Usage usage) {
        Intrinsics.checkNotNullParameter(m, "m");
        Intrinsics.checkNotNullParameter(used, "used");
        if (m.getRole() == Role.Assistant) {
            this.producers.put(m, used);
        }
        Integer num = this.lastOverhead.get(used);
        if (usage == null || num == null) {
            return;
        }
        this.anchors.put(m, TuplesKt.to(used, new UsageMeter.Anchor(usage, num.intValue())));
    }

    private final int requestTokens(List<Message> messages, final ChatModel using, int overhead, double scale) {
        return UsageMeter.INSTANCE.of(messages, overhead, scale, new Function1() { // from class: com.wangzan101.mika.core.agent.ModelCaller$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ModelCaller.requestTokens$lambda$3(this.f$0, using, (Message) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageMeter.Anchor requestTokens$lambda$3(ModelCaller modelCaller, ChatModel chatModel, Message m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Pair<ChatModel, UsageMeter.Anchor> pair = modelCaller.anchors.get(m);
        if (pair == null) {
            return null;
        }
        if (pair.getFirst() != chatModel) {
            pair = null;
        }
        if (pair != null) {
            return pair.getSecond();
        }
        return null;
    }

    private final boolean getRouting() {
        ModelRouter modelRouter;
        return this.flags.getLightSteps() && (modelRouter = this.router) != null && modelRouter.getActive();
    }

    public final boolean getRecordRoles() {
        return this.flags.getLightSteps() && this.router != null;
    }

    public final String roleOf(ChatModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        ModelRouter modelRouter = this.router;
        return (modelRouter == null || !modelRouter.isLight(m)) ? "main" : ROLE_LIGHT;
    }

    public final String groupOf(ChatModel m) {
        String strGroupOf;
        Intrinsics.checkNotNullParameter(m, "m");
        ModelRouter modelRouter = this.router;
        if (modelRouter != null && (strGroupOf = modelRouter.groupOf(m)) != null) {
            return strGroupOf;
        }
        ModelPool modelPoolAsPool = ModelPoolKt.asPool(this.model);
        if (modelPoolAsPool == m || modelPoolAsPool.owns(m)) {
            return modelPoolAsPool.getGroupName();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x0202  */
    /* JADX WARN: Code duplicated, block: B:134:0x0209  */
    /* JADX WARN: Code duplicated, block: B:137:0x020e  */
    /* JADX WARN: Code duplicated, block: B:149:0x026d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0274  */
    /* JADX WARN: Code duplicated, block: B:155:0x0293  */
    /* JADX WARN: Code duplicated, block: B:156:0x029a  */
    /* JADX WARN: Code duplicated, block: B:158:0x029e  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:161:0x02be  */
    /* JADX WARN: Code duplicated, block: B:164:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:177:0x030b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0311  */
    /* JADX WARN: Code duplicated, block: B:182:0x0343  */
    /* JADX WARN: Code duplicated, block: B:184:0x0349 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:185:0x034b  */
    /* JADX WARN: Code duplicated, block: B:186:0x034e  */
    /* JADX WARN: Code duplicated, block: B:189:0x035a  */
    /* JADX WARN: Code duplicated, block: B:192:0x038b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x038c A[PHI: r0
  0x038c: PHI (r0v43 java.lang.Object) = (r0v39 java.lang.Object), (r0v1 java.lang.Object) binds: [B:191:0x0389, B:14:0x0039] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0187  */
    public final Object routed(List<Message> list, List<ToolSpec> list2, StepTrack stepTrack, int i, Function1<? super Long, Unit> function1, Function1<? super String, Unit> function2, Continuation<? super Pair<ModelReply, ? extends ChatModel>> continuation) throws Throwable {
        C12501 c12501;
        Function1<? super String, Unit> function3;
        long j;
        ChatModel chatModel;
        ModelRouter modelRouter;
        List<ToolSpec> list3;
        Function1<? super Long, Unit> function4;
        ChatModel chatModel2;
        ModelRouter modelRouter2;
        List<ToolSpec> list4;
        ChatModel chatModel3;
        List<Message> list5;
        int i2;
        Function1<? super String, Unit> function5;
        Pair pair;
        int status;
        Part.ToolCall toolCallFirstActionCall;
        ModelReply modelReply;
        ChatModel chatModel4;
        List<ToolSpec> list6;
        Object obj;
        String string;
        String name;
        String strArgs;
        Integer numBoxInt;
        Integer numBoxInt2;
        Integer numBoxInt3;
        String name2;
        String name3;
        Object obj2;
        Usage usage;
        Usage usage2;
        Usage usage3;
        List<Part> parts;
        ModelReply modelReply2;
        List<Part> parts2;
        List<Message> list7 = list;
        int i3 = i;
        if (continuation instanceof C12501) {
            c12501 = (C12501) continuation;
            if ((c12501.label & Integer.MIN_VALUE) != 0) {
                c12501.label -= Integer.MIN_VALUE;
            } else {
                c12501 = new C12501(continuation);
            }
        } else {
            c12501 = new C12501(continuation);
        }
        C12501 c12502 = c12501;
        Object objAskRouted$default = c12502.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c12502.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(objAskRouted$default);
                ModelRouter modelRouter3 = this.router;
                if (modelRouter3 != null) {
                    ModelRouter modelRouter4 = getRouting() ? modelRouter3 : null;
                    if (modelRouter4 != null) {
                        List<Message> list8 = list7;
                        boolean z = false;
                        if ((list8 instanceof Collection) && list8.isEmpty()) {
                            break;
                            break;
                        }
                        Iterator<T> it = list8.iterator();
                        loop1: while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            List<Part> parts3 = ((Message) it.next()).getParts();
                            if (!(parts3 instanceof Collection) || !parts3.isEmpty()) {
                                Iterator<T> it2 = parts3.iterator();
                                while (it2.hasNext()) {
                                    if (((Part) it2.next()) instanceof Part.Image) {
                                        z = true;
                                        break loop1;
                                    }
                                }
                            }
                        }
                        ChatModel chatModelPick = modelRouter4.pick(stepTrack.context(i3, z));
                        if (!modelRouter4.isLight(chatModelPick)) {
                            c12502.label = 2;
                            objAskRouted$default = askRouted$default(this, list, list2, i, null, function2, c12502, 8, null);
                            return objAskRouted$default == coroutine_suspended ? coroutine_suspended : objAskRouted$default;
                        }
                        long jLongValue = this.now.invoke().longValue();
                        try {
                            ModelPool modelPoolAsPool = ModelPoolKt.asPool(chatModelPick);
                            RetryPolicy none = RetryPolicy.INSTANCE.getNONE();
                            c12502.L$0 = list7;
                            c12502.L$1 = list2;
                            c12502.L$2 = function1;
                            function3 = function2;
                            try {
                                c12502.L$3 = function3;
                                c12502.L$4 = modelRouter4;
                                c12502.L$5 = chatModelPick;
                                c12502.I$0 = i3;
                                c12502.J$0 = jLongValue;
                                c12502.label = 3;
                                j = jLongValue;
                                chatModel = chatModelPick;
                                modelRouter = modelRouter4;
                                try {
                                    objAskRouted$default = complete(list, list2, modelPoolAsPool, none, i, function2, c12502);
                                    if (objAskRouted$default == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list3 = list2;
                                    function4 = function1;
                                    chatModel2 = chatModel;
                                    modelRouter2 = modelRouter;
                                    pair = (Pair) objAskRouted$default;
                                    list4 = list3;
                                    chatModel3 = chatModel2;
                                    list5 = list7;
                                    i2 = i3;
                                    function5 = function3;
                                    if (pair != null) {
                                        toolCallFirstActionCall = null;
                                    } else {
                                        toolCallFirstActionCall = null;
                                    }
                                    if (pair == null) {
                                    }
                                    modelRouter2.noteTrouble();
                                    if (pair != null) {
                                        modelReply = (ModelReply) pair.getFirst();
                                    } else {
                                        modelReply = null;
                                    }
                                    if (pair != null) {
                                        chatModel4 = (ChatModel) pair.getSecond();
                                    } else {
                                        chatModel4 = null;
                                    }
                                    if (modelReply != null) {
                                        list6 = list4;
                                        obj = coroutine_suspended;
                                    } else {
                                        list6 = list4;
                                        obj = coroutine_suspended;
                                    }
                                    if (string == null) {
                                        string = "";
                                    }
                                    Function1<RunEvent, Unit> function6 = this.emit;
                                    long jLongValue2 = this.now.invoke().longValue();
                                    List<Message> list9 = list5;
                                    String strClip = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                                    if (toolCallFirstActionCall != null) {
                                        name = toolCallFirstActionCall.getName();
                                    } else {
                                        name = null;
                                    }
                                    if (toolCallFirstActionCall != null) {
                                        strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                                    } else {
                                        strArgs = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt = null;
                                    } else {
                                        numBoxInt = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt2 = null;
                                    } else {
                                        numBoxInt2 = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt3 = null;
                                    } else {
                                        numBoxInt3 = null;
                                    }
                                    long jLongValue3 = this.now.invoke().longValue() - j;
                                    if (chatModel4 != null) {
                                        name2 = chatModel3.getModel();
                                    } else {
                                        name2 = chatModel3.getModel();
                                    }
                                    function6.invoke(new RunEvent.ModelReply(jLongValue2, i2, strClip, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue3, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                                    Function1<RunEvent, Unit> function7 = this.emit;
                                    long jLongValue4 = this.now.invoke().longValue();
                                    if (toolCallFirstActionCall != null) {
                                        if (pair == null) {
                                            name3 = "light_error";
                                        } else {
                                            name3 = "no_tool";
                                        }
                                    } else if (pair == null) {
                                        name3 = "light_error";
                                    } else {
                                        name3 = "no_tool";
                                    }
                                    function7.invoke(new RunEvent.State(jLongValue4, "light_to_main", name3));
                                    if (function5 != null) {
                                        function5.invoke("");
                                    }
                                    function4.invoke(this.now.invoke());
                                    c12502.L$0 = null;
                                    c12502.L$1 = null;
                                    c12502.L$2 = null;
                                    c12502.L$3 = null;
                                    c12502.L$4 = null;
                                    c12502.L$5 = null;
                                    c12502.label = 4;
                                    objAskRouted$default = askRouted$default(this, list9, list6, i2, null, function5, c12502, 8, null);
                                    obj2 = obj;
                                    if (objAskRouted$default == obj2) {
                                        return obj2;
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    list3 = list2;
                                    function4 = function1;
                                    chatModel2 = chatModel;
                                    modelRouter2 = modelRouter;
                                    if (e instanceof ModelError.Auth) {
                                        modelRouter2.disable();
                                    } else {
                                        modelRouter2.disable();
                                    }
                                    list4 = list3;
                                    chatModel3 = chatModel2;
                                    list5 = list7;
                                    i2 = i3;
                                    function5 = function3;
                                    pair = null;
                                    if (pair != null) {
                                        toolCallFirstActionCall = null;
                                    } else {
                                        toolCallFirstActionCall = null;
                                    }
                                    if (pair == null) {
                                    }
                                    modelRouter2.noteTrouble();
                                    if (pair != null) {
                                        modelReply = (ModelReply) pair.getFirst();
                                    } else {
                                        modelReply = null;
                                    }
                                    if (pair != null) {
                                        chatModel4 = (ChatModel) pair.getSecond();
                                    } else {
                                        chatModel4 = null;
                                    }
                                    if (modelReply != null) {
                                        list6 = list4;
                                        obj = coroutine_suspended;
                                    } else {
                                        list6 = list4;
                                        obj = coroutine_suspended;
                                    }
                                    if (string == null) {
                                        string = "";
                                    }
                                    Function1<RunEvent, Unit> function8 = this.emit;
                                    long jLongValue5 = this.now.invoke().longValue();
                                    List<Message> list10 = list5;
                                    String strClip2 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                                    if (toolCallFirstActionCall != null) {
                                        name = toolCallFirstActionCall.getName();
                                    } else {
                                        name = null;
                                    }
                                    if (toolCallFirstActionCall != null) {
                                        strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                                    } else {
                                        strArgs = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt = null;
                                    } else {
                                        numBoxInt = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt2 = null;
                                    } else {
                                        numBoxInt2 = null;
                                    }
                                    if (modelReply != null) {
                                        numBoxInt3 = null;
                                    } else {
                                        numBoxInt3 = null;
                                    }
                                    long jLongValue6 = this.now.invoke().longValue() - j;
                                    if (chatModel4 != null) {
                                        name2 = chatModel3.getModel();
                                    } else {
                                        name2 = chatModel3.getModel();
                                    }
                                    function8.invoke(new RunEvent.ModelReply(jLongValue5, i2, strClip2, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue6, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                                    Function1<RunEvent, Unit> function9 = this.emit;
                                    long jLongValue7 = this.now.invoke().longValue();
                                    if (toolCallFirstActionCall != null) {
                                        if (pair == null) {
                                            name3 = "light_error";
                                        } else {
                                            name3 = "no_tool";
                                        }
                                    } else if (pair == null) {
                                        name3 = "light_error";
                                    } else {
                                        name3 = "no_tool";
                                    }
                                    function9.invoke(new RunEvent.State(jLongValue7, "light_to_main", name3));
                                    if (function5 != null) {
                                        function5.invoke("");
                                    }
                                    function4.invoke(this.now.invoke());
                                    c12502.L$0 = null;
                                    c12502.L$1 = null;
                                    c12502.L$2 = null;
                                    c12502.L$3 = null;
                                    c12502.L$4 = null;
                                    c12502.L$5 = null;
                                    c12502.label = 4;
                                    objAskRouted$default = askRouted$default(this, list10, list6, i2, null, function5, c12502, 8, null);
                                    obj2 = obj;
                                    if (objAskRouted$default == obj2) {
                                        return obj2;
                                    }
                                    return objAskRouted$default;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                j = jLongValue;
                                chatModel = chatModelPick;
                                modelRouter = modelRouter4;
                                list3 = list2;
                                function4 = function1;
                                chatModel2 = chatModel;
                                modelRouter2 = modelRouter;
                                if ((e instanceof ModelError.Auth) || (e instanceof ModelError.IllegalHeader) || (e instanceof ModelError.QuotaExceeded) || (e instanceof ModelError.DailyBudgetExceeded) || (e instanceof ModelError.ModelNotFound) || (e instanceof ModelError.ModelNotAvailable) || (e instanceof ModelError.ToolsUnsupported) || (e instanceof ModelError.ChatGptLimitReached) || (e instanceof ModelError.ChatGptNotEligible) || (e instanceof ModelError.SignInExpired) || (e instanceof ModelError.AccountPlanNotAllowed) || (e instanceof ModelError.GroupUnavailable) || (e instanceof ModelError.GroupExhausted) || ((e instanceof ModelError.Server) && 400 <= (status = ((ModelError.Server) e).getStatus()) && status < 500)) {
                                    modelRouter2.disable();
                                }
                                list4 = list3;
                                chatModel3 = chatModel2;
                                list5 = list7;
                                i2 = i3;
                                function5 = function3;
                                pair = null;
                                if (pair != null) {
                                    toolCallFirstActionCall = null;
                                } else {
                                    toolCallFirstActionCall = null;
                                }
                                if (pair == null) {
                                }
                                modelRouter2.noteTrouble();
                                if (pair != null) {
                                    modelReply = (ModelReply) pair.getFirst();
                                } else {
                                    modelReply = null;
                                }
                                if (pair != null) {
                                    chatModel4 = (ChatModel) pair.getSecond();
                                } else {
                                    chatModel4 = null;
                                }
                                if (modelReply != null) {
                                    list6 = list4;
                                    obj = coroutine_suspended;
                                } else {
                                    list6 = list4;
                                    obj = coroutine_suspended;
                                }
                                if (string == null) {
                                    string = "";
                                }
                                Function1<RunEvent, Unit> function10 = this.emit;
                                long jLongValue8 = this.now.invoke().longValue();
                                List<Message> list11 = list5;
                                String strClip3 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                                if (toolCallFirstActionCall != null) {
                                    name = toolCallFirstActionCall.getName();
                                } else {
                                    name = null;
                                }
                                if (toolCallFirstActionCall != null) {
                                    strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                                } else {
                                    strArgs = null;
                                }
                                if (modelReply != null) {
                                    numBoxInt = null;
                                } else {
                                    numBoxInt = null;
                                }
                                if (modelReply != null) {
                                    numBoxInt2 = null;
                                } else {
                                    numBoxInt2 = null;
                                }
                                if (modelReply != null) {
                                    numBoxInt3 = null;
                                } else {
                                    numBoxInt3 = null;
                                }
                                long jLongValue9 = this.now.invoke().longValue() - j;
                                if (chatModel4 != null) {
                                    name2 = chatModel3.getModel();
                                } else {
                                    name2 = chatModel3.getModel();
                                }
                                function10.invoke(new RunEvent.ModelReply(jLongValue8, i2, strClip3, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue9, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                                Function1<RunEvent, Unit> function11 = this.emit;
                                long jLongValue10 = this.now.invoke().longValue();
                                if (toolCallFirstActionCall != null) {
                                    if (pair == null) {
                                        name3 = "light_error";
                                    } else {
                                        name3 = "no_tool";
                                    }
                                } else if (pair == null) {
                                    name3 = "light_error";
                                } else {
                                    name3 = "no_tool";
                                }
                                function11.invoke(new RunEvent.State(jLongValue10, "light_to_main", name3));
                                if (function5 != null) {
                                    function5.invoke("");
                                }
                                function4.invoke(this.now.invoke());
                                c12502.L$0 = null;
                                c12502.L$1 = null;
                                c12502.L$2 = null;
                                c12502.L$3 = null;
                                c12502.L$4 = null;
                                c12502.L$5 = null;
                                c12502.label = 4;
                                objAskRouted$default = askRouted$default(this, list11, list6, i2, null, function5, c12502, 8, null);
                                obj2 = obj;
                                if (objAskRouted$default == obj2) {
                                    return obj2;
                                }
                                return objAskRouted$default;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            function3 = function2;
                        }
                    }
                }
                c12502.label = 1;
                objAskRouted$default = askRouted$default(this, list, list2, i, null, function2, c12502, 8, null);
                return objAskRouted$default == coroutine_suspended ? coroutine_suspended : objAskRouted$default;
            }
            if (i4 == 1) {
                ResultKt.throwOnFailure(objAskRouted$default);
            }
            if (i4 == 2) {
                ResultKt.throwOnFailure(objAskRouted$default);
            }
            if (i4 == 3) {
                long j2 = c12502.J$0;
                int i5 = c12502.I$0;
                chatModel2 = (ChatModel) c12502.L$5;
                modelRouter2 = (ModelRouter) c12502.L$4;
                Function1<? super String, Unit> function12 = (Function1) c12502.L$3;
                function4 = (Function1) c12502.L$2;
                List<ToolSpec> list12 = (List) c12502.L$1;
                List<Message> list13 = (List) c12502.L$0;
                try {
                    ResultKt.throwOnFailure(objAskRouted$default);
                    j = j2;
                    function3 = function12;
                    list3 = list12;
                    list7 = list13;
                    i3 = i5;
                    try {
                        pair = (Pair) objAskRouted$default;
                        list4 = list3;
                        chatModel3 = chatModel2;
                        list5 = list7;
                        i2 = i3;
                        function5 = function3;
                    } catch (Exception e4) {
                        e = e4;
                        if (e instanceof ModelError.Auth) {
                            modelRouter2.disable();
                        } else {
                            modelRouter2.disable();
                        }
                        list4 = list3;
                        chatModel3 = chatModel2;
                        list5 = list7;
                        i2 = i3;
                        function5 = function3;
                        pair = null;
                    }
                } catch (Exception e5) {
                    e = e5;
                    j = j2;
                    function3 = function12;
                    list3 = list12;
                    list7 = list13;
                    i3 = i5;
                    if (e instanceof ModelError.Auth) {
                        modelRouter2.disable();
                    } else {
                        modelRouter2.disable();
                    }
                    list4 = list3;
                    chatModel3 = chatModel2;
                    list5 = list7;
                    i2 = i3;
                    function5 = function3;
                    pair = null;
                    if (pair != null) {
                        toolCallFirstActionCall = null;
                    } else {
                        toolCallFirstActionCall = null;
                    }
                    if (pair == null) {
                    }
                    modelRouter2.noteTrouble();
                    if (pair != null) {
                        modelReply = (ModelReply) pair.getFirst();
                    } else {
                        modelReply = null;
                    }
                    if (pair != null) {
                        chatModel4 = (ChatModel) pair.getSecond();
                    } else {
                        chatModel4 = null;
                    }
                    if (modelReply != null) {
                        list6 = list4;
                        obj = coroutine_suspended;
                    } else {
                        list6 = list4;
                        obj = coroutine_suspended;
                    }
                    if (string == null) {
                        string = "";
                    }
                    Function1<RunEvent, Unit> function13 = this.emit;
                    long jLongValue11 = this.now.invoke().longValue();
                    List<Message> list14 = list5;
                    String strClip4 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                    if (toolCallFirstActionCall != null) {
                        name = toolCallFirstActionCall.getName();
                    } else {
                        name = null;
                    }
                    if (toolCallFirstActionCall != null) {
                        strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                    } else {
                        strArgs = null;
                    }
                    if (modelReply != null) {
                        numBoxInt = null;
                    } else {
                        numBoxInt = null;
                    }
                    if (modelReply != null) {
                        numBoxInt2 = null;
                    } else {
                        numBoxInt2 = null;
                    }
                    if (modelReply != null) {
                        numBoxInt3 = null;
                    } else {
                        numBoxInt3 = null;
                    }
                    long jLongValue12 = this.now.invoke().longValue() - j;
                    if (chatModel4 != null) {
                        name2 = chatModel3.getModel();
                    } else {
                        name2 = chatModel3.getModel();
                    }
                    function13.invoke(new RunEvent.ModelReply(jLongValue11, i2, strClip4, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue12, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                    Function1<RunEvent, Unit> function14 = this.emit;
                    long jLongValue13 = this.now.invoke().longValue();
                    if (toolCallFirstActionCall != null) {
                        if (pair == null) {
                            name3 = "light_error";
                        } else {
                            name3 = "no_tool";
                        }
                    } else if (pair == null) {
                        name3 = "light_error";
                    } else {
                        name3 = "no_tool";
                    }
                    function14.invoke(new RunEvent.State(jLongValue13, "light_to_main", name3));
                    if (function5 != null) {
                        function5.invoke("");
                    }
                    function4.invoke(this.now.invoke());
                    c12502.L$0 = null;
                    c12502.L$1 = null;
                    c12502.L$2 = null;
                    c12502.L$3 = null;
                    c12502.L$4 = null;
                    c12502.L$5 = null;
                    c12502.label = 4;
                    objAskRouted$default = askRouted$default(this, list14, list6, i2, null, function5, c12502, 8, null);
                    obj2 = obj;
                    if (objAskRouted$default == obj2) {
                        return obj2;
                    }
                    return objAskRouted$default;
                }
                if (pair != null || (modelReply2 = (ModelReply) pair.getFirst()) == null || (parts2 = modelReply2.getParts()) == null) {
                    toolCallFirstActionCall = null;
                } else {
                    toolCallFirstActionCall = ReplyCallsKt.firstActionCall(parts2);
                }
                if (pair == null && toolCallFirstActionCall != null && !needsMain(toolCallFirstActionCall)) {
                    return pair;
                }
                modelRouter2.noteTrouble();
                if (pair != null) {
                    modelReply = (ModelReply) pair.getFirst();
                } else {
                    modelReply = null;
                }
                if (pair != null) {
                    chatModel4 = (ChatModel) pair.getSecond();
                } else {
                    chatModel4 = null;
                }
                if (modelReply != null || (parts = modelReply.getParts()) == null) {
                    list6 = list4;
                    obj = coroutine_suspended;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : parts) {
                        Object obj4 = coroutine_suspended;
                        List<ToolSpec> list15 = list4;
                        if (obj3 instanceof Part.Text) {
                            arrayList.add(obj3);
                        }
                        list4 = list15;
                        coroutine_suspended = obj4;
                    }
                    list6 = list4;
                    obj = coroutine_suspended;
                    String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ModelCaller$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj5) {
                            return ModelCaller.routed$lambda$8((Part.Text) obj5);
                        }
                    }, 30, null);
                    string = strJoinToString$default != null ? StringsKt.trim((CharSequence) strJoinToString$default).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    Function1<RunEvent, Unit> function15 = this.emit;
                    long jLongValue14 = this.now.invoke().longValue();
                    List<Message> list16 = list5;
                    String strClip5 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                    if (toolCallFirstActionCall != null) {
                        name = toolCallFirstActionCall.getName();
                    } else {
                        name = null;
                    }
                    if (toolCallFirstActionCall != null) {
                        strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                    } else {
                        strArgs = null;
                    }
                    if (modelReply != null || (usage3 = modelReply.getUsage()) == null) {
                        numBoxInt = null;
                    } else {
                        numBoxInt = Boxing.boxInt(usage3.getInputTokens());
                    }
                    if (modelReply != null || (usage2 = modelReply.getUsage()) == null) {
                        numBoxInt2 = null;
                    } else {
                        numBoxInt2 = Boxing.boxInt(usage2.getOutputTokens());
                    }
                    if (modelReply != null || (usage = modelReply.getUsage()) == null) {
                        numBoxInt3 = null;
                    } else {
                        numBoxInt3 = Boxing.boxInt(usage.getCachedInputTokens());
                    }
                    long jLongValue15 = this.now.invoke().longValue() - j;
                    if (chatModel4 != null || (name2 = chatModel4.getModel()) == null) {
                        name2 = chatModel3.getModel();
                    }
                    function15.invoke(new RunEvent.ModelReply(jLongValue14, i2, strClip5, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue15, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                    Function1<RunEvent, Unit> function16 = this.emit;
                    long jLongValue16 = this.now.invoke().longValue();
                    if (toolCallFirstActionCall != null || (name3 = toolCallFirstActionCall.getName()) == null) {
                        if (pair == null) {
                            name3 = "light_error";
                        } else {
                            name3 = "no_tool";
                        }
                    }
                    function16.invoke(new RunEvent.State(jLongValue16, "light_to_main", name3));
                    if (function5 != null) {
                        function5.invoke("");
                    }
                    function4.invoke(this.now.invoke());
                    c12502.L$0 = null;
                    c12502.L$1 = null;
                    c12502.L$2 = null;
                    c12502.L$3 = null;
                    c12502.L$4 = null;
                    c12502.L$5 = null;
                    c12502.label = 4;
                    objAskRouted$default = askRouted$default(this, list16, list6, i2, null, function5, c12502, 8, null);
                    obj2 = obj;
                    if (objAskRouted$default == obj2) {
                        return obj2;
                    }
                }
                if (string == null) {
                    string = "";
                }
                Function1<RunEvent, Unit> function17 = this.emit;
                long jLongValue17 = this.now.invoke().longValue();
                List<Message> list17 = list5;
                String strClip6 = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(string));
                if (toolCallFirstActionCall != null) {
                    name = toolCallFirstActionCall.getName();
                } else {
                    name = null;
                }
                if (toolCallFirstActionCall != null) {
                    strArgs = Redactor.INSTANCE.args(this.tools.verb(toolCallFirstActionCall.getName()), toolCallFirstActionCall.getArgsJson(), true);
                } else {
                    strArgs = null;
                }
                if (modelReply != null) {
                    numBoxInt = null;
                } else {
                    numBoxInt = null;
                }
                if (modelReply != null) {
                    numBoxInt2 = null;
                } else {
                    numBoxInt2 = null;
                }
                if (modelReply != null) {
                    numBoxInt3 = null;
                } else {
                    numBoxInt3 = null;
                }
                long jLongValue18 = this.now.invoke().longValue() - j;
                if (chatModel4 != null) {
                    name2 = chatModel3.getModel();
                } else {
                    name2 = chatModel3.getModel();
                }
                function17.invoke(new RunEvent.ModelReply(jLongValue17, i2, strClip6, name, strArgs, numBoxInt, numBoxInt2, numBoxInt3, jLongValue18, name2, ROLE_LIGHT_REJECTED, modelRouter2.groupOf(chatModel3), 0L, (Long) null, 12288, (DefaultConstructorMarker) null));
                Function1<RunEvent, Unit> function18 = this.emit;
                long jLongValue19 = this.now.invoke().longValue();
                if (toolCallFirstActionCall != null) {
                    if (pair == null) {
                        name3 = "light_error";
                    } else {
                        name3 = "no_tool";
                    }
                } else if (pair == null) {
                    name3 = "light_error";
                } else {
                    name3 = "no_tool";
                }
                function18.invoke(new RunEvent.State(jLongValue19, "light_to_main", name3));
                if (function5 != null) {
                    function5.invoke("");
                }
                function4.invoke(this.now.invoke());
                c12502.L$0 = null;
                c12502.L$1 = null;
                c12502.L$2 = null;
                c12502.L$3 = null;
                c12502.L$4 = null;
                c12502.L$5 = null;
                c12502.label = 4;
                objAskRouted$default = askRouted$default(this, list17, list6, i2, null, function5, c12502, 8, null);
                obj2 = obj;
                if (objAskRouted$default == obj2) {
                    return obj2;
                }
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAskRouted$default);
            }
            return objAskRouted$default;
        } catch (ModelError.TaskBudgetExceeded e6) {
            throw e6;
        } catch (CancellationException e7) {
            throw e7;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence routed$lambda$8(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final boolean needsMain(Part.ToolCall call) {
        return ModelRouter.INSTANCE.mainOnly(call.getName(), this.tools.verb(call.getName())) || (!this.autonomous && ConfirmDecision.INSTANCE.mayBeIrreversible(this.tools, call.getName(), CallJsonKt.parseArgs(call.getArgsJson())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object ask$default(ModelCaller modelCaller, List list, List list2, int i, ChatModel chatModel, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            chatModel = modelCaller.model;
        }
        ChatModel chatModel2 = chatModel;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        return modelCaller.ask(list, list2, i, chatModel2, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ask(List<Message> list, List<ToolSpec> list2, int i, ChatModel chatModel, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objAskRouted = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAskRouted);
            anonymousClass2.label = 1;
            objAskRouted = askRouted(list, list2, i, chatModel, function1, anonymousClass2);
            if (objAskRouted == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAskRouted);
        }
        return ((Pair) objAskRouted).getFirst();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:59|(1:61)|62|27|69|28|29|67|30|(1:32)(1:33)) */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:63:0x019c  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d1, code lost:
    
        r3 = r7;
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d7, code lost:
    
        r3 = r7;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00bd -> B:34:0x00c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00d1 -> B:40:0x00dd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00d7 -> B:40:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object askRouted(java.util.List<com.wangzan101.mika.core.model.Message> r19, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r20, int r21, com.wangzan101.mika.core.model.ChatModel r22, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, kotlin.coroutines.Continuation<? super kotlin.Pair<com.wangzan101.mika.core.model.ModelReply, ? extends com.wangzan101.mika.core.model.ChatModel>> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.ModelCaller.askRouted(java.util.List, java.util.List, int, com.wangzan101.mika.core.model.ChatModel, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object askRouted$default(ModelCaller modelCaller, List list, List list2, int i, ChatModel chatModel, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            chatModel = modelCaller.model;
        }
        ChatModel chatModel2 = chatModel;
        if ((i2 & 16) != 0) {
            function1 = null;
        }
        return modelCaller.askRouted(list, list2, i, chatModel2, function1, continuation);
    }

    private final ModelError terminalError(ModelError e) {
        Object next;
        ModelError modelError;
        if ((e instanceof ModelError.TaskBudgetExceeded) || (e instanceof ModelError.DailyBudgetExceeded)) {
            return e;
        }
        ArrayList<Pair<Integer, ModelError>> arrayList = this.trialLog;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((ModelError) ((Pair) it.next()).getSecond());
        }
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            modelError = (ModelError) next;
            if (modelError instanceof ModelError.TaskBudgetExceeded) {
                break;
            }
        } while (!(modelError instanceof ModelError.DailyBudgetExceeded));
        ModelError modelError2 = (ModelError) next;
        if (modelError2 != null) {
            return modelError2;
        }
        if (this.trialLog.size() < 2) {
            return e;
        }
        ModelError modelError3 = this.headError;
        if (modelError3 != null) {
            e = modelError3;
        }
        ArrayList<Pair<Integer, ModelError>> arrayList3 = this.trialLog;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator<T> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            Pair pair = (Pair) it3.next();
            int iIntValue = ((Number) pair.component1()).intValue();
            arrayList4.add(TuplesKt.to(this.chain.get(iIntValue).getModel(), (ModelError) pair.component2()));
        }
        return new ModelError.ChainFailed(e, arrayList4);
    }

    private final List<Message> viewFor(List<Message> history, ChatModel to) {
        Part part;
        if (this.producers.isEmpty() && to == this.model) {
            return history;
        }
        List<Message> list = history;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message messageCopy$default : list) {
            ChatModel chatModel = this.producers.get(messageCopy$default);
            if (messageCopy$default.getRole() == Role.Assistant) {
                boolean z = false;
                if (chatModel != null ? !belongsTo(to, chatModel) : !belongsTo(to, this.model)) {
                    List<Part> parts = messageCopy$default.getParts();
                    if ((parts instanceof Collection) && parts.isEmpty()) {
                        z = true;
                        break;
                    }
                    Iterator<T> it = parts.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        part = (Part) it.next();
                    } while (!((part instanceof Part.Thinking) || ((part instanceof Part.ToolCall) && ((Part.ToolCall) part).getOpaque() != null)));
                    if (!z) {
                        List<Part> parts2 = messageCopy$default.getParts();
                        ArrayList arrayList2 = new ArrayList();
                        for (Part.ToolCall toolCallCopy$default : parts2) {
                            if (toolCallCopy$default instanceof Part.Thinking) {
                                toolCallCopy$default = null;
                            } else if (toolCallCopy$default instanceof Part.ToolCall) {
                                Part.ToolCall toolCall = (Part.ToolCall) toolCallCopy$default;
                                if (toolCall.getOpaque() != null) {
                                    toolCallCopy$default = Part.ToolCall.copy$default(toolCall, null, null, null, null, 7, null);
                                }
                            }
                            if (toolCallCopy$default != null) {
                                arrayList2.add(toolCallCopy$default);
                            }
                        }
                        messageCopy$default = Message.copy$default(messageCopy$default, null, arrayList2, null, false, 13, null);
                    }
                }
            }
            arrayList.add(messageCopy$default);
        }
        return arrayList;
    }

    private final boolean belongsTo(ChatModel to, ChatModel from) {
        ModelPool modelPool = to instanceof ModelPool ? (ModelPool) to : null;
        if (modelPool != null) {
            return modelPool.owns(from);
        }
        return to == from;
    }

    /* JADX INFO: compiled from: ModelCaller.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/core/agent/ModelCaller$AttemptClock;", "", "<init>", "()V", "firstAttemptAt", "", "getFirstAttemptAt", "()Ljava/lang/Long;", "setFirstAttemptAt", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AttemptClock {
        private Long firstAttemptAt;

        public final Long getFirstAttemptAt() {
            return this.firstAttemptAt;
        }

        public final void setFirstAttemptAt(Long l) {
            this.firstAttemptAt = l;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x035a -> B:118:0x035d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x014f -> B:118:0x035d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01b7 -> B:156:0x01cc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 10601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object complete(java.util.List<com.wangzan101.mika.core.model.Message> r28, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r29, com.wangzan101.mika.core.agent.ModelPool r30, com.wangzan101.mika.core.agent.RetryPolicy r31, int r32, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, kotlin.coroutines.Continuation<? super kotlin.Pair<com.wangzan101.mika.core.model.ModelReply, ? extends com.wangzan101.mika.core.model.ChatModel>> r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1060
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.ModelCaller.complete(java.util.List, java.util.List, com.wangzan101.mika.core.agent.ModelPool, com.wangzan101.mika.core.agent.RetryPolicy, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:122:0x04d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:158:0x059a  */
    /* JADX WARN: Code duplicated, block: B:178:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:181:0x05f1 A[Catch: ModelError -> 0x0615, ContextTooLong -> 0x0617, TRY_ENTER, TryCatch #43 {ContextTooLong -> 0x0617, ModelError -> 0x0615, blocks: (B:164:0x05af, B:181:0x05f1, B:183:0x05fd), top: B:433:0x05af }] */
    /* JADX WARN: Code duplicated, block: B:183:0x05fd A[Catch: ModelError -> 0x0615, ContextTooLong -> 0x0617, TRY_LEAVE, TryCatch #43 {ContextTooLong -> 0x0617, ModelError -> 0x0615, blocks: (B:164:0x05af, B:181:0x05f1, B:183:0x05fd), top: B:433:0x05af }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0619  */
    /* JADX WARN: Code duplicated, block: B:205:0x0698 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:206:0x0699  */
    /* JADX WARN: Code duplicated, block: B:213:0x06d5 A[Catch: ModelError -> 0x06e5, ContextTooLong -> 0x06e7, TRY_LEAVE, TryCatch #63 {ContextTooLong -> 0x06e7, ModelError -> 0x06e5, blocks: (B:211:0x06bd, B:213:0x06d5), top: B:394:0x06bd }] */
    /* JADX WARN: Code duplicated, block: B:317:0x0884  */
    /* JADX WARN: Code duplicated, block: B:320:0x089d  */
    /* JADX WARN: Code duplicated, block: B:322:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:325:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:328:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:330:0x08d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:332:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:335:0x08e1  */
    /* JADX WARN: Code duplicated, block: B:339:0x08ea  */
    /* JADX WARN: Code duplicated, block: B:341:0x08ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:345:0x095f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:346:0x0960  */
    /* JADX WARN: Code duplicated, block: B:348:0x0982  */
    /* JADX WARN: Code duplicated, block: B:350:0x0a20 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:351:0x0a21  */
    /* JADX WARN: Code duplicated, block: B:353:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:382:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x05a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0466 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x048a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:437:0x036f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:51:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:54:0x0339  */
    /* JADX WARN: Code duplicated, block: B:55:0x035a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:85:0x03fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0458  */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0141: MOVE (r15 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x013b: MOVE (r4 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0150: MOVE (r4 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:27:0x014c */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0140: MOVE (r6 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x013c: MOVE (r14 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0151: MOVE (r14 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:27:0x014c */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0137: MOVE (r7 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0131: MOVE (r5 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x0133: MOVE (r2 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:24:0x012f */
    /* JADX WARN: Not initialized variable reg: 21, insn: 0x014d: MOVE (r2 I:??[OBJECT, ARRAY]) = (r21 I:??[OBJECT, ARRAY]), block:B:27:0x014c */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:344:0x08fb -> B:44:0x0297). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0393 -> B:357:0x0a61). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x03ff -> B:411:0x0416). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:206:0x0699
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object attemptMember(java.util.List<com.wangzan101.mika.core.model.Message> r34, java.util.List<com.wangzan101.mika.core.model.ToolSpec> r35, com.wangzan101.mika.core.model.ChatModel r36, com.wangzan101.mika.core.agent.RetryPolicy r37, int r38, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, com.wangzan101.mika.core.agent.ModelCaller.AttemptClock r40, int r41, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ModelReply> r42) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.ModelCaller.attemptMember(java.util.List, java.util.List, com.wangzan101.mika.core.model.ChatModel, com.wangzan101.mika.core.agent.RetryPolicy, int, kotlin.jvm.functions.Function1, com.wangzan101.mika.core.agent.ModelCaller$AttemptClock, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb A[PHI: r1
  0x00bb: PHI (r1v14 java.lang.Object) = (r1v11 java.lang.Object), (r1v1 java.lang.Object) binds: [B:34:0x00b8, B:18:0x004a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[PHI: r1
  0x00e6: PHI (r1v15 java.lang.Object) = (r1v9 java.lang.Object), (r1v1 java.lang.Object) binds: [B:40:0x00e3, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:55:0x0148  */
    /* JADX WARN: Code duplicated, block: B:57:0x014b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object attemptMember$invokeModel(ModelCaller modelCaller, Function1<? super String, Unit> function1, ChatModel chatModel, Compressed compressed, List<ToolSpec> list, Continuation<? super ModelReply> continuation) {
        ModelCaller$attemptMember$invokeModel$1 modelCaller$attemptMember$invokeModel$1;
        Function1<? super String, Unit> function2;
        Compressed compressed2;
        List<ToolSpec> list2;
        ChatModel chatModel2;
        ModelCaller modelCaller2;
        String str;
        Function1<? super String, Unit> function3;
        ArrayList arrayList;
        String str2;
        if (continuation instanceof ModelCaller$attemptMember$invokeModel$1) {
            modelCaller$attemptMember$invokeModel$1 = (ModelCaller$attemptMember$invokeModel$1) continuation;
            if ((modelCaller$attemptMember$invokeModel$1.label & Integer.MIN_VALUE) != 0) {
                modelCaller$attemptMember$invokeModel$1.label -= Integer.MIN_VALUE;
            } else {
                modelCaller$attemptMember$invokeModel$1 = new ModelCaller$attemptMember$invokeModel$1(continuation);
            }
        } else {
            modelCaller$attemptMember$invokeModel$1 = new ModelCaller$attemptMember$invokeModel$1(continuation);
        }
        Object objInvoke = modelCaller$attemptMember$invokeModel$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = modelCaller$attemptMember$invokeModel$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function2<? super String, ? super Continuation<? super String>, ? extends Object> function4 = modelCaller.promptTransform;
            if (function4 != null) {
                String str3 = modelCaller.systemPrompt;
                modelCaller$attemptMember$invokeModel$1.L$0 = modelCaller;
                function2 = function1;
                modelCaller$attemptMember$invokeModel$1.L$1 = function2;
                modelCaller$attemptMember$invokeModel$1.L$2 = chatModel;
                compressed2 = compressed;
                modelCaller$attemptMember$invokeModel$1.L$3 = compressed2;
                list2 = list;
                modelCaller$attemptMember$invokeModel$1.L$4 = list2;
                modelCaller$attemptMember$invokeModel$1.label = 1;
                objInvoke = function4.invoke(str3, modelCaller$attemptMember$invokeModel$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatModel2 = chatModel;
                modelCaller2 = modelCaller;
            } else {
                function2 = function1;
                compressed2 = compressed;
                list2 = list;
                chatModel2 = chatModel;
                modelCaller2 = modelCaller;
            }
            if (function2 == null) {
                List<Message> messages = compressed2.getMessages();
                modelCaller$attemptMember$invokeModel$1.L$0 = null;
                modelCaller$attemptMember$invokeModel$1.L$1 = null;
                modelCaller$attemptMember$invokeModel$1.L$2 = null;
                modelCaller$attemptMember$invokeModel$1.L$3 = null;
                modelCaller$attemptMember$invokeModel$1.L$4 = null;
                modelCaller$attemptMember$invokeModel$1.label = 2;
                objInvoke = chatModel2.complete(str, messages, list2, modelCaller$attemptMember$invokeModel$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            }
            if (chatModel2 instanceof StreamingChatModel) {
                List<Message> messages2 = compressed2.getMessages();
                modelCaller$attemptMember$invokeModel$1.L$0 = null;
                modelCaller$attemptMember$invokeModel$1.L$1 = null;
                modelCaller$attemptMember$invokeModel$1.L$2 = null;
                modelCaller$attemptMember$invokeModel$1.L$3 = null;
                modelCaller$attemptMember$invokeModel$1.L$4 = null;
                modelCaller$attemptMember$invokeModel$1.label = 3;
                objInvoke = ((StreamingChatModel) chatModel2).completeStreaming(str, messages2, list2, function2, modelCaller$attemptMember$invokeModel$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objInvoke;
            }
            List<Message> messages3 = compressed2.getMessages();
            modelCaller$attemptMember$invokeModel$1.L$0 = function2;
            modelCaller$attemptMember$invokeModel$1.L$1 = null;
            modelCaller$attemptMember$invokeModel$1.L$2 = null;
            modelCaller$attemptMember$invokeModel$1.L$3 = null;
            modelCaller$attemptMember$invokeModel$1.L$4 = null;
            modelCaller$attemptMember$invokeModel$1.label = 4;
            objInvoke = chatModel2.complete(str, messages3, list2, modelCaller$attemptMember$invokeModel$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            function3 = function2;
            ModelReply modelReply = (ModelReply) objInvoke;
            List<Part> parts = modelReply.getParts();
            arrayList = new ArrayList();
            for (Object obj : parts) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ModelCaller$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ModelCaller.attemptMember$invokeModel$lambda$22$lambda$21((Part.Text) obj2);
                }
            }, 30, null);
            if (strJoinToString$default.length() > 0) {
            }
            if (str2 != null) {
                function3.invoke(str2);
            }
            return modelReply;
        }
        if (i != 1) {
            if (i == 2) {
                ResultKt.throwOnFailure(objInvoke);
                return objInvoke;
            }
            if (i == 3) {
                ResultKt.throwOnFailure(objInvoke);
                return objInvoke;
            }
            if (i != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function3 = (Function1) modelCaller$attemptMember$invokeModel$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            ModelReply modelReply2 = (ModelReply) objInvoke;
            List<Part> parts2 = modelReply2.getParts();
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                if (obj instanceof Part.Text) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ModelCaller$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ModelCaller.attemptMember$invokeModel$lambda$22$lambda$21((Part.Text) obj2);
                }
            }, 30, null);
            str2 = strJoinToString$default2.length() > 0 ? strJoinToString$default2 : null;
            if (str2 != null) {
                function3.invoke(str2);
            }
            return modelReply2;
        }
        List<ToolSpec> list3 = (List) modelCaller$attemptMember$invokeModel$1.L$4;
        Compressed compressed3 = (Compressed) modelCaller$attemptMember$invokeModel$1.L$3;
        chatModel2 = (ChatModel) modelCaller$attemptMember$invokeModel$1.L$2;
        function2 = (Function1) modelCaller$attemptMember$invokeModel$1.L$1;
        modelCaller2 = (ModelCaller) modelCaller$attemptMember$invokeModel$1.L$0;
        ResultKt.throwOnFailure(objInvoke);
        list2 = list3;
        compressed2 = compressed3;
        String str4 = (String) objInvoke;
        str = str4 == null ? modelCaller2.systemPrompt : str4;
        if (function2 == null) {
            List<Message> messages4 = compressed2.getMessages();
            modelCaller$attemptMember$invokeModel$1.L$0 = null;
            modelCaller$attemptMember$invokeModel$1.L$1 = null;
            modelCaller$attemptMember$invokeModel$1.L$2 = null;
            modelCaller$attemptMember$invokeModel$1.L$3 = null;
            modelCaller$attemptMember$invokeModel$1.L$4 = null;
            modelCaller$attemptMember$invokeModel$1.label = 2;
            objInvoke = chatModel2.complete(str, messages4, list2, modelCaller$attemptMember$invokeModel$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
        }
        if (chatModel2 instanceof StreamingChatModel) {
            List<Message> messages5 = compressed2.getMessages();
            modelCaller$attemptMember$invokeModel$1.L$0 = null;
            modelCaller$attemptMember$invokeModel$1.L$1 = null;
            modelCaller$attemptMember$invokeModel$1.L$2 = null;
            modelCaller$attemptMember$invokeModel$1.L$3 = null;
            modelCaller$attemptMember$invokeModel$1.L$4 = null;
            modelCaller$attemptMember$invokeModel$1.label = 3;
            objInvoke = ((StreamingChatModel) chatModel2).completeStreaming(str, messages5, list2, function2, modelCaller$attemptMember$invokeModel$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objInvoke;
        }
        List<Message> messages6 = compressed2.getMessages();
        modelCaller$attemptMember$invokeModel$1.L$0 = function2;
        modelCaller$attemptMember$invokeModel$1.L$1 = null;
        modelCaller$attemptMember$invokeModel$1.L$2 = null;
        modelCaller$attemptMember$invokeModel$1.L$3 = null;
        modelCaller$attemptMember$invokeModel$1.L$4 = null;
        modelCaller$attemptMember$invokeModel$1.label = 4;
        objInvoke = chatModel2.complete(str, messages6, list2, modelCaller$attemptMember$invokeModel$1);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        function3 = function2;
        ModelReply modelReply3 = (ModelReply) objInvoke;
        List<Part> parts3 = modelReply3.getParts();
        arrayList = new ArrayList();
        while (r2.hasNext()) {
            if (obj instanceof Part.Text) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default3 = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.ModelCaller$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ModelCaller.attemptMember$invokeModel$lambda$22$lambda$21((Part.Text) obj2);
            }
        }, 30, null);
        if (strJoinToString$default3.length() > 0) {
        }
        if (str2 != null) {
            function3.invoke(str2);
        }
        return modelReply3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence attemptMember$invokeModel$lambda$22$lambda$21(Part.Text it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final ModelNeed needOf(List<Message> history, List<ToolSpec> specs) {
        int i;
        Iterator<T> it = history.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            List<Part> parts = ((Message) it.next()).getParts();
            if ((parts instanceof Collection) && parts.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it2 = parts.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if ((((Part) it2.next()) instanceof Part.Image) && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        int iOf = TokenEstimate.INSTANCE.of(this.systemPrompt);
        int iOf2 = 0;
        for (ToolSpec toolSpec : specs) {
            iOf2 += TokenEstimate.INSTANCE.of(toolSpec.getName() + toolSpec.getDescription() + toolSpec.getParametersJsonSchema());
        }
        return new ModelNeed(!specs.isEmpty(), i2 > 0, i2, TokenEstimate.INSTANCE.of(history) + iOf + iOf2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object attemptMember$send(ModelCaller modelCaller, ChatModel chatModel, int i, Function1<? super String, Unit> function1, Compressed compressed, List<ToolSpec> list, Continuation<? super ModelReply> continuation) {
        if (continuation.getContext().get(ConversationMeter.INSTANCE) != null && Intrinsics.areEqual(modelCaller.roleOf(chatModel), "main")) {
            return BuildersKt.withContext(new ConversationMeter.MainRequest(i), new ModelCaller$attemptMember$send$2(modelCaller, function1, chatModel, compressed, list, null), continuation);
        }
        return attemptMember$invokeModel(modelCaller, function1, chatModel, compressed, list, continuation);
    }
}
