package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.calls.PhoneCallPortKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* JADX INFO: compiled from: VolcRealtimeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\f\u0089\u0001\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010@\u001a\u00020/H\u0080@¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020\u000bH\u0000¢\u0006\u0002\bEJ\u0010\u0010F\u001a\u00020/2\u0006\u0010D\u001a\u00020\u000bH\u0002J\u0018\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0016J \u0010L\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020K2\u0006\u0010O\u001a\u00020KH\u0002J\u0010\u0010P\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u001aH\u0016J3\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u001a2!\u0010S\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020/0TH\u0016J3\u0010X\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u001a2!\u0010S\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bU\u0012\b\bV\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020/0TH\u0016J\u0010\u0010Y\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u001aH\u0016J\b\u0010]\u001a\u00020/H\u0002J\b\u0010^\u001a\u00020/H\u0002J\b\u0010_\u001a\u00020/H\u0002J\u0010\u0010`\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u0018\u0010a\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\u001a2\u0006\u0010c\u001a\u00020dH\u0016J\b\u0010e\u001a\u00020/H\u0016J\u000e\u0010f\u001a\u00020/H\u0086@¢\u0006\u0002\u0010BJ\u0015\u0010g\u001a\u00020/2\u0006\u0010h\u001a\u00020iH\u0000¢\u0006\u0002\bjJ\b\u0010k\u001a\u00020/H\u0002J\u0010\u0010l\u001a\u00020/2\u0006\u0010Q\u001a\u00020\u001aH\u0002J\u0010\u0010m\u001a\u00020/2\u0006\u0010n\u001a\u00020dH\u0002J\u001a\u0010o\u001a\u00020/2\u0006\u0010n\u001a\u00020d2\b\u0010p\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010q\u001a\u00020\u00102\u0006\u0010r\u001a\u00020sH\u0002J\u0010\u0010t\u001a\u00020\u00102\u0006\u0010u\u001a\u00020vH\u0002J\u0010\u0010w\u001a\u00020%2\u0006\u0010x\u001a\u00020\u001aH\u0002J\b\u0010y\u001a\u00020/H\u0002J\u0012\u0010z\u001a\u0004\u0018\u00010\u001a2\u0006\u0010n\u001a\u00020dH\u0002J\u0012\u0010{\u001a\u00020\u00102\b\u0010x\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010|\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010}\u001a\u00020/2\b\u0010x\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010~\u001a\u00020/H\u0002J\u0019\u0010\u007f\u001a\u00020/2\u0006\u0010D\u001a\u00020\u000b2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J\u0012\u0010\u0081\u0001\u001a\u00020/2\u0007\u0010\u0080\u0001\u001a\u00020KH\u0002J\u0011\u0010\u0082\u0001\u001a\u00020/2\u0006\u0010r\u001a\u000203H\u0002J\u0011\u0010\u0083\u0001\u001a\u00020\u00102\u0006\u0010n\u001a\u00020\u001aH\u0002J\t\u0010\u0084\u0001\u001a\u00020\u001aH\u0002J\t\u0010\u0085\u0001\u001a\u00020/H\u0002J)\u0010\u0086\u0001\u001a\u00020/2\b\u0010h\u001a\u0004\u0018\u00010i2\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u00102\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00060\u001fj\u0002` X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020%0\u0019j\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020%`\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u001a0)j\b\u0012\u0004\u0012\u00020\u001a`*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020309X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020=X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0014\u0010Z\u001a\b\u0012\u0004\u0012\u00020\\0[X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u008f\u0001"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession;", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", "closeTimeoutMs", "", "<init>", "(Lcom/wangzan101/mika/calls/VolcRealtimeConfig;J)V", "phase", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$Phase;", "socket", "Lokhttp3/WebSocket;", "closeWatchdog", "Lkotlinx/coroutines/Job;", "sequence", "openAi", "", "resampler", "Lcom/wangzan101/mika/calls/CallPcm16To24;", "playbackTruncation", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "getPlaybackTruncation", "()Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "muted", "toolCalls", "Ljava/util/LinkedHashMap;", "", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolCall;", "Lkotlin/collections/LinkedHashMap;", "currentUserItem", "userText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "userTextTruncated", "userTurnActive", "unresolvedAnonymousTurn", "userItems", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$UserItemState;", "audioActive", "audioId", "retiredResponseIds", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "lastResponseId", "waitForAudioStart", "ready", "Lkotlinx/coroutines/CompletableDeferred;", "", AppsAfterTask.KEY_CLOSED, "output", "Lkotlinx/coroutines/channels/Channel;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "collecting", "Ljava/util/concurrent/atomic/AtomicBoolean;", "discardPending", "terminal", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lokhttp3/WebSocketListener;", "getListener$app_release", "()Lokhttp3/WebSocketListener;", "awaitReady", "awaitReady$app_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", HelperHandoff.METHOD_ATTACH, "webSocket", "attach$app_release", "opened", "sendPcm16", "bytes", "", "byteCount", "", "truncateAudio", "itemId", "contentIndex", "playedMs", "sendGreeting", "text", "sendNotice", "ended", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "spoken", "sendCue", "sendContext", "notices", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$PendingNotice;", "noticeAudioStarted", "noticeAudioDone", "cutNotices", "setMuted", "sendToolResult", "callId", "result", "Lkotlinx/serialization/json/JsonObject;", AppAfterTask.CLOSE, "awaitClosed", "abort", "error", "Lcom/wangzan101/mika/calls/VolcRealtimeException;", "abort$app_release", "invalidFrame", "received", "handleOpenAiResponse", "frame", "receiveFunctionCalls", "responseId", "canDeliverFunctionCall", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$FunctionCall;", "flushToolBatch", "batch", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolBatch;", "userItem", "id", "finishCurrentUser", "asrText", "isRetiredResponse", "acceptResponseIdentity", "retireResponse", "interruptAudio", "closing", "code", "socketClosed", "publish", "send", "nextId", "armCloseWatchdog", "end", "cancelSocket", "dropMedia", "Phase", "ToolBatch", "ToolCall", "UserItemState", "PendingNotice", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcRealtimeSession implements CallRealtimeSession {

    @Deprecated
    public static final int MAX_RETIRED_RESPONSES = 64;

    @Deprecated
    public static final int MAX_SEND_QUEUE_BYTES = 32768;

    @Deprecated
    public static final int MAX_TRACKED_USER_ITEMS = 64;

    @Deprecated
    public static final int MAX_TRANSCRIPT_CHARS = 16384;
    private boolean audioActive;
    private String audioId;
    private final long closeTimeoutMs;
    private Job closeWatchdog;
    private final CompletableDeferred<Unit> closed;
    private final AtomicBoolean collecting;
    private final VolcRealtimeConfig config;
    private String currentUserItem;
    private volatile boolean discardPending;
    private final Flow<VolcRealtimeEvent> events;
    private String lastResponseId;
    private final WebSocketListener listener;
    private boolean muted;
    private final ArrayDeque<PendingNotice> notices;
    private final boolean openAi;
    private final Channel<VolcRealtimeEvent> output;
    private Phase phase;
    private final CallPlaybackTruncation playbackTruncation;
    private final CompletableDeferred<Unit> ready;
    private final CallPcm16To24 resampler;
    private final LinkedHashSet<String> retiredResponseIds;
    private long sequence;
    private WebSocket socket;
    private VolcRealtimeEvent terminal;
    private final LinkedHashMap<String, ToolCall> toolCalls;
    private boolean unresolvedAnonymousTurn;
    private final LinkedHashMap<String, UserItemState> userItems;
    private StringBuilder userText;
    private boolean userTextTruncated;
    private boolean userTurnActive;
    private boolean waitForAudioStart;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> ASR_TEXT_FIELDS = CollectionsKt.listOf((Object[]) new String[]{"text", "delta", "transcript", "content"});
    private static final CoroutineScope cleanupScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$Phase;", "", "<init>", "(Ljava/lang/String;I)V", "CONNECTING", "CREATING", "CONFIGURING_TOOLS", "ACTIVE", "ENDING_SESSION", "ENDING_SOCKET", "ENDED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private enum Phase {
        CONNECTING,
        CREATING,
        CONFIGURING_TOOLS,
        ACTIVE,
        ENDING_SESSION,
        ENDING_SOCKET,
        ENDED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Phase> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Phase.values().length];
            try {
                iArr[Phase.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Phase.CREATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Phase.CONFIGURING_TOOLS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Phase.CONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Phase.ENDING_SESSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Phase.ENDING_SOCKET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Phase.ENDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public VolcRealtimeSession(VolcRealtimeConfig config, long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.closeTimeoutMs = j;
        this.phase = Phase.CONNECTING;
        boolean z = config.getProtocol() == CallVoiceProtocol.OPENAI_REALTIME;
        this.openAi = z;
        this.resampler = z ? new CallPcm16To24() : null;
        this.playbackTruncation = z ? new CallPlaybackTruncation(new VolcRealtimeSession$playbackTruncation$1(this)) : null;
        this.toolCalls = new LinkedHashMap<>();
        this.userText = new StringBuilder();
        this.userItems = new LinkedHashMap<>();
        this.retiredResponseIds = new LinkedHashSet<>();
        this.ready = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.closed = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.output = ChannelKt.Channel$default(32, null, null, 6, null);
        this.collecting = new AtomicBoolean(false);
        this.terminal = VolcRealtimeEvent.Closed.INSTANCE;
        this.events = FlowKt.flow(new VolcRealtimeSession$events$1(this, null));
        this.listener = new WebSocketListener() { // from class: com.wangzan101.mika.calls.VolcRealtimeSession$listener$1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.opened(webSocket);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                this.this$0.received(text);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                this.this$0.invalidFrame();
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.this$0.closing(webSocket, code);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.this$0.socketClosed(code);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                VolcRealtimeException.Kind kind;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                Integer numValueOf = response != null ? Integer.valueOf(response.code()) : null;
                if (response != null) {
                    response.close();
                }
                if ((numValueOf != null && numValueOf.intValue() == 401) || (numValueOf != null && numValueOf.intValue() == 403)) {
                    kind = VolcRealtimeException.Kind.AUTH;
                } else if (numValueOf != null && numValueOf.intValue() == 429) {
                    kind = VolcRealtimeException.Kind.RATE_LIMITED;
                } else if (numValueOf == null) {
                    kind = VolcRealtimeException.Kind.NETWORK;
                } else {
                    kind = VolcRealtimeException.Kind.PROVIDER;
                }
                this.this$0.abort$app_release(new VolcRealtimeException(kind, numValueOf != null ? Long.valueOf(numValueOf.intValue()) : null));
            }
        };
        this.notices = new ArrayDeque<>();
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputChunkBytes() {
        return CallRealtimeSession.DefaultImpls.getInputChunkBytes(this);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputSampleRate() {
        return CallRealtimeSession.DefaultImpls.getInputSampleRate(this);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getOutputSampleRate() {
        return CallRealtimeSession.DefaultImpls.getOutputSampleRate(this);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendUserText(String str) {
        return CallRealtimeSession.DefaultImpls.sendUserText(this, str);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public CallPlaybackTruncation getPlaybackTruncation() {
        return this.playbackTruncation;
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolBatch;", "", "ids", "", "", "<init>", "(Ljava/util/List;)V", "getIds", "()Ljava/util/List;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ToolBatch {
        private final List<String> ids;

        public ToolBatch(List<String> ids) {
            Intrinsics.checkNotNullParameter(ids, "ids");
            this.ids = ids;
        }

        public final List<String> getIds() {
            return this.ids;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolCall;", "", "batch", "Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolBatch;", "responseId", "", "<init>", "(Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolBatch;Ljava/lang/String;)V", "getBatch", "()Lcom/wangzan101/mika/calls/VolcRealtimeSession$ToolBatch;", "getResponseId", "()Ljava/lang/String;", "result", "Lkotlinx/serialization/json/JsonObject;", "getResult", "()Lkotlinx/serialization/json/JsonObject;", "setResult", "(Lkotlinx/serialization/json/JsonObject;)V", "sent", "", "getSent", "()Z", "setSent", "(Z)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class ToolCall {
        private final ToolBatch batch;
        private final String responseId;
        private JsonObject result;
        private boolean sent;

        public ToolCall(ToolBatch batch, String str) {
            Intrinsics.checkNotNullParameter(batch, "batch");
            this.batch = batch;
            this.responseId = str;
        }

        public final ToolBatch getBatch() {
            return this.batch;
        }

        public final String getResponseId() {
            return this.responseId;
        }

        public final JsonObject getResult() {
            return this.result;
        }

        public final void setResult(JsonObject jsonObject) {
            this.result = jsonObject;
        }

        public final boolean getSent() {
            return this.sent;
        }

        public final void setSent(boolean z) {
            this.sent = z;
        }
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$UserItemState;", "", "<init>", "()V", "text", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getText", "()Ljava/lang/StringBuilder;", "truncated", "", "getTruncated", "()Z", "setTruncated", "(Z)V", "started", "getStarted", "setStarted", "ended", "getEnded", "setEnded", "finalEmitted", "getFinalEmitted", "setFinalEmitted", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class UserItemState {
        private boolean ended;
        private boolean finalEmitted;
        private boolean started;
        private final StringBuilder text = new StringBuilder();
        private boolean truncated;

        public final StringBuilder getText() {
            return this.text;
        }

        public final boolean getTruncated() {
            return this.truncated;
        }

        public final void setTruncated(boolean z) {
            this.truncated = z;
        }

        public final boolean getStarted() {
            return this.started;
        }

        public final void setStarted(boolean z) {
            this.started = z;
        }

        public final boolean getEnded() {
            return this.ended;
        }

        public final void setEnded(boolean z) {
            this.ended = z;
        }

        public final boolean getFinalEmitted() {
            return this.finalEmitted;
        }

        public final void setFinalEmitted(boolean z) {
            this.finalEmitted = z;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public Flow<VolcRealtimeEvent> getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: getListener$app_release, reason: from getter */
    public final WebSocketListener getListener() {
        return this.listener;
    }

    public final Object awaitReady$app_release(Continuation<? super Unit> continuation) {
        Object objAwait = this.ready.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    public final synchronized void attach$app_release(WebSocket webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        if (this.phase == Phase.ENDED) {
            webSocket.cancel();
        } else {
            this.socket = webSocket;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void opened(WebSocket webSocket) {
        if (this.phase != Phase.CONNECTING) {
            webSocket.cancel();
            return;
        }
        this.socket = webSocket;
        this.phase = Phase.CREATING;
        if (!this.openAi) {
            send(VolcRealtimeProtocol.INSTANCE.create(nextId(), this.config));
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendPcm16(byte[] bytes, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.phase == Phase.ACTIVE && !this.muted && 2 <= byteCount && byteCount < 3201 && byteCount <= bytes.length && byteCount % 2 == 0) {
            CallPcm16To24 callPcm16To24 = this.resampler;
            byte[] bArrConvert = callPcm16To24 != null ? callPcm16To24.convert(bytes, byteCount) : null;
            if (bArrConvert != null && bArrConvert.length == 0) {
                return true;
            }
            VolcRealtimeProtocol volcRealtimeProtocol = VolcRealtimeProtocol.INSTANCE;
            String strNextId = nextId();
            if (bArrConvert != null) {
                bytes = bArrConvert;
            }
            if (bArrConvert != null) {
                byteCount = bArrConvert.length;
            }
            return send(volcRealtimeProtocol.audio(strNextId, bytes, byteCount));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean truncateAudio(String itemId, int contentIndex, int playedMs) {
        return this.phase == Phase.ACTIVE && send(OpenAiCallProtocol.INSTANCE.truncate(itemId, contentIndex, playedMs));
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendGreeting(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.phase == Phase.ACTIVE && !StringsKt.isBlank(text) && text.length() <= 1024) {
            return send(this.openAi ? OpenAiCallProtocol.INSTANCE.greeting(text) : VolcRealtimeProtocol.INSTANCE.greeting(nextId(), text));
        }
        return false;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendNotice(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        boolean z = false;
        if (this.phase == Phase.ACTIVE && !StringsKt.isBlank(text) && text.length() <= 2048) {
            boolean zSend = send(this.openAi ? OpenAiCallProtocol.INSTANCE.greeting(text) : VolcRealtimeProtocol.INSTANCE.greeting(nextId(), text));
            if (zSend) {
                this.notices.addLast(new PendingNotice(ended, z, 2, null));
            }
            return zSend;
        }
        return false;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendCue(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        boolean z = false;
        if (this.openAi && this.phase == Phase.ACTIVE && !StringsKt.isBlank(text) && text.length() <= 2048) {
            if (send(OpenAiCallProtocol.INSTANCE.systemNote(text)) && send(OpenAiCallProtocol.INSTANCE.respond())) {
                this.notices.addLast(new PendingNotice(ended, z, 2, null));
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendContext(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.openAi && this.phase == Phase.ACTIVE && !StringsKt.isBlank(text) && text.length() <= 2048) {
            return send(OpenAiCallProtocol.INSTANCE.systemNote(text));
        }
        return false;
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$PendingNotice;", "", "ended", "Lkotlin/Function1;", "", "", "playing", "<init>", "(Lkotlin/jvm/functions/Function1;Z)V", "getEnded", "()Lkotlin/jvm/functions/Function1;", "getPlaying", "()Z", "setPlaying", "(Z)V", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PendingNotice {
        private final Function1<Boolean, Unit> ended;
        private boolean playing;

        /* JADX WARN: Multi-variable type inference failed */
        public PendingNotice(Function1<? super Boolean, Unit> ended, boolean z) {
            Intrinsics.checkNotNullParameter(ended, "ended");
            this.ended = ended;
            this.playing = z;
        }

        public /* synthetic */ PendingNotice(Function1 function1, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(function1, (i & 2) != 0 ? false : z);
        }

        public final Function1<Boolean, Unit> getEnded() {
            return this.ended;
        }

        public final boolean getPlaying() {
            return this.playing;
        }

        public final void setPlaying(boolean z) {
            this.playing = z;
        }
    }

    private final void noticeAudioStarted() {
        PendingNotice next;
        Iterator<PendingNotice> it = this.notices.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.getPlaying());
        PendingNotice pendingNotice = next;
        if (pendingNotice != null) {
            pendingNotice.setPlaying(true);
        }
    }

    private final void noticeAudioDone() {
        PendingNotice pendingNoticeFirstOrNull = this.notices.firstOrNull();
        if (pendingNoticeFirstOrNull == null || !pendingNoticeFirstOrNull.getPlaying()) {
            return;
        }
        this.notices.removeFirst().getEnded().invoke(true);
    }

    private final void cutNotices() {
        while (!this.notices.isEmpty()) {
            this.notices.removeFirst().getEnded().invoke(false);
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean setMuted(boolean muted) {
        if (this.phase != Phase.ACTIVE) {
            return false;
        }
        if (this.muted == muted) {
            return true;
        }
        boolean z = this.openAi || send(VolcRealtimeProtocol.INSTANCE.mute(nextId(), muted));
        if (z) {
            this.muted = muted;
        }
        return z;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public synchronized boolean sendToolResult(String callId, JsonObject result) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.phase == Phase.ACTIVE && ((this.config.getEnablePhoneDtmf() || this.config.getAgentTools()) && result.toString().length() <= 2048)) {
            ToolCall toolCall = this.toolCalls.get(callId);
            if (toolCall == null) {
                return false;
            }
            if (toolCall.getResult() == null && !toolCall.getSent()) {
                toolCall.setResult(result);
                return flushToolBatch(toolCall.getBatch());
            }
            return false;
        }
        return false;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.phase == Phase.ENDED) {
            return;
        }
        this.discardPending = true;
        if (this.openAi) {
            this.phase = Phase.ENDING_SOCKET;
            WebSocket webSocket = this.socket;
            if (webSocket == null || !webSocket.close(1000, null)) {
                end$default(this, null, true, false, 4, null);
            } else {
                armCloseWatchdog();
            }
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[this.phase.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.phase = Phase.ENDING_SESSION;
                if (send(VolcRealtimeProtocol.INSTANCE.close(nextId()))) {
                    armCloseWatchdog();
                }
                break;
            case 4:
                end$default(this, null, true, false, 4, null);
                break;
            case 5:
            case 6:
            case 7:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Object awaitClosed(Continuation<? super Unit> continuation) {
        Object objAwait = this.closed.await(continuation);
        return objAwait == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwait : Unit.INSTANCE;
    }

    public final synchronized void abort$app_release(VolcRealtimeException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.discardPending) {
            error = null;
        }
        end$default(this, error, true, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void invalidFrame() {
        if (this.phase == Phase.CREATING || this.phase == Phase.CONFIGURING_TOOLS || this.phase == Phase.ACTIVE) {
            abort$app_release(new VolcRealtimeException(VolcRealtimeException.Kind.PROTOCOL, null, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v60 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final synchronized void received(String text) {
        StringBuilder sb;
        ?? r13;
        String str;
        boolean z;
        boolean z2;
        ?? r0;
        StringBuilder text2;
        StringBuilder text3;
        String str2;
        String strString;
        VolcRealtimeException.Kind kindErrorKind;
        if (this.phase != Phase.ENDED && this.phase != Phase.ENDING_SOCKET) {
            JsonObject jsonObject = VolcRealtimeProtocol.INSTANCE.parse(text);
            if (jsonObject == null) {
                invalidFrame();
                return;
            }
            String strString2 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "type");
            if (strString2 != null) {
                int iHashCode = strString2.hashCode();
                if (iHashCode != -1164925734) {
                    if (iHashCode != -453210592) {
                        if (iHashCode == 424608500 && strString2.equals("input_audio_buffer.speech_started") && this.openAi) {
                            strString2 = VolcRealtimeProtocol.USER_STARTED;
                        }
                    } else if (strString2.equals("response.output_audio_transcript.done") && this.openAi) {
                        strString2 = VolcRealtimeProtocol.TEXT_DONE;
                    }
                } else if (strString2.equals("response.output_audio_transcript.delta") && this.openAi) {
                    strString2 = VolcRealtimeProtocol.TEXT_DELTA;
                }
            }
            UserItemState userItemState = null;
            UserItemState userItemState2 = null;
            if (strString2 != null) {
                switch (strString2.hashCode()) {
                    case -1366549616:
                        if (strString2.equals(VolcRealtimeProtocol.SESSION_CREATED) && this.phase == Phase.CREATING) {
                            if (this.openAi) {
                                this.phase = Phase.CONFIGURING_TOOLS;
                                send(OpenAiCallProtocol.INSTANCE.configure(this.config));
                            } else if (this.config.getEnablePhoneDtmf() || this.config.getAgentTools()) {
                                this.phase = Phase.CONFIGURING_TOOLS;
                                send(VolcRealtimeProtocol.INSTANCE.enableTools(nextId(), this.config));
                            } else {
                                this.phase = Phase.ACTIVE;
                                this.ready.complete(Unit.INSTANCE);
                            }
                        }
                        break;
                    case 96784904:
                        if (strString2.equals("error")) {
                            Long lErrorCode = VolcRealtimeProtocol.INSTANCE.errorCode(jsonObject);
                            if (this.openAi) {
                                OpenAiCallProtocol openAiCallProtocol = OpenAiCallProtocol.INSTANCE;
                                Object obj = jsonObject.get("error");
                                kindErrorKind = openAiCallProtocol.errorKind(obj instanceof JsonObject ? (JsonObject) obj : null);
                            } else if (lErrorCode != null && lErrorCode.longValue() == 401) {
                                kindErrorKind = VolcRealtimeException.Kind.AUTH;
                            } else if (lErrorCode != null && lErrorCode.longValue() == 403) {
                                kindErrorKind = VolcRealtimeException.Kind.AUTH;
                            } else {
                                kindErrorKind = (lErrorCode != null && lErrorCode.longValue() == 429) ? VolcRealtimeException.Kind.RATE_LIMITED : VolcRealtimeException.Kind.PROVIDER;
                            }
                            abort$app_release(new VolcRealtimeException(kindErrorKind, lErrorCode));
                        }
                        break;
                    case 920522692:
                        if (strString2.equals(VolcRealtimeProtocol.SESSION_CLOSED)) {
                            if (this.phase == Phase.CREATING || this.phase == Phase.CONFIGURING_TOOLS) {
                                abort$app_release(new VolcRealtimeException(VolcRealtimeException.Kind.PROVIDER, null, 2, null));
                            } else {
                                this.phase = Phase.ENDING_SOCKET;
                                armCloseWatchdog();
                                WebSocket webSocket = this.socket;
                                if (webSocket == null || !webSocket.close(1000, null)) {
                                    end$default(this, null, true, false, 4, null);
                                }
                            }
                        }
                        break;
                    case 1665432931:
                        if (strString2.equals(VolcRealtimeProtocol.SESSION_UPDATED) && this.phase == Phase.CONFIGURING_TOOLS) {
                            this.phase = Phase.ACTIVE;
                            this.ready.complete(Unit.INSTANCE);
                        }
                        break;
                }
            }
            if (this.phase != Phase.ACTIVE) {
                return;
            }
            String strString3 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "response_id");
            if (strString3 == null || StringsKt.isBlank(strString3)) {
                strString3 = null;
            }
            if (strString2 != null) {
                switch (strString2.hashCode()) {
                    case -1732739029:
                        if (strString2.equals(VolcRealtimeProtocol.AUDIO_DONE) && !isRetiredResponse(strString3) && this.audioActive && (strString3 == null || Intrinsics.areEqual(strString3, this.audioId) || this.audioId == null)) {
                            this.audioActive = false;
                            this.audioId = null;
                            noticeAudioDone();
                            publish(VolcRealtimeEvent.AssistantAudioEnded.INSTANCE);
                        }
                        break;
                    case -1298555994:
                        if (strString2.equals(VolcRealtimeProtocol.CANCELED)) {
                            String str3 = this.audioId;
                            if (strString3 != null && (isRetiredResponse(strString3) || (str3 != null && !Intrinsics.areEqual(strString3, str3)))) {
                                return;
                            }
                            interruptAudio();
                            publish(VolcRealtimeEvent.AssistantInterrupted.INSTANCE);
                        }
                        break;
                    case -633500686:
                        if (strString2.equals(VolcRealtimeProtocol.TEXT_DONE) && !isRetiredResponse(strString3)) {
                            acceptResponseIdentity(strString3);
                            publish(VolcRealtimeEvent.AssistantTextEnded.INSTANCE);
                        }
                        break;
                    case -179323849:
                        if (strString2.equals(VolcRealtimeProtocol.USER_STARTED)) {
                            String strString4 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "item_id");
                            if (strString4 == null || StringsKt.isBlank(strString4)) {
                                strString4 = null;
                            }
                            UserItemState userItemStateUserItem = strString4 != null ? userItem(strString4) : null;
                            if ((userItemStateUserItem == null || !userItemStateUserItem.getEnded()) && (userItemStateUserItem == null || !userItemStateUserItem.getStarted())) {
                                if (userItemStateUserItem != null) {
                                    userItemStateUserItem.setStarted(true);
                                    Unit unit = Unit.INSTANCE;
                                }
                                if (this.currentUserItem == null && this.userTurnActive) {
                                    this.unresolvedAnonymousTurn = true;
                                }
                                this.currentUserItem = strString4;
                                if (userItemStateUserItem == null || (sb = userItemStateUserItem.getText()) == null) {
                                    sb = new StringBuilder();
                                }
                                this.userText = sb;
                                this.userTextTruncated = userItemStateUserItem != null ? userItemStateUserItem.getTruncated() : false;
                                this.userTurnActive = true;
                                interruptAudio();
                                publish(VolcRealtimeEvent.UserSpeaking.INSTANCE);
                                break;
                            }
                            return;
                        }
                        break;
                    case 158910919:
                        if (strString2.equals(VolcRealtimeProtocol.USER_FAILED)) {
                            String strString5 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "item_id");
                            if (strString5 == null || StringsKt.isBlank(strString5)) {
                                strString5 = null;
                            }
                            UserItemState userItemStateUserItem2 = strString5 != null ? userItem(strString5) : null;
                            if (userItemStateUserItem2 != null && userItemStateUserItem2.getEnded()) {
                                return;
                            }
                            if (userItemStateUserItem2 == null) {
                                String str4 = this.currentUserItem;
                                if (str4 != null) {
                                    userItemState2 = this.userItems.get(str4);
                                }
                            } else {
                                userItemState2 = userItemStateUserItem2;
                            }
                            if (userItemState2 != null) {
                                userItemState2.setEnded(true);
                                Unit unit2 = Unit.INSTANCE;
                                Unit unit3 = Unit.INSTANCE;
                            }
                            if (strString5 == null || Intrinsics.areEqual(strString5, this.currentUserItem)) {
                                finishCurrentUser();
                                publish(VolcRealtimeEvent.UserSpeechEnded.INSTANCE);
                            }
                            publish(VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE);
                        }
                        break;
                    case 194337921:
                        if (strString2.equals(VolcRealtimeProtocol.USER_COMPLETED)) {
                            String strString6 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "item_id");
                            if (strString6 == null || StringsKt.isBlank(strString6)) {
                                strString6 = null;
                            }
                            UserItemState userItemStateUserItem3 = strString6 != null ? userItem(strString6) : null;
                            if (userItemStateUserItem3 != null && userItemStateUserItem3.getFinalEmitted()) {
                                return;
                            }
                            boolean z3 = strString6 == null || Intrinsics.areEqual(strString6, this.currentUserItem);
                            String strAsrText = asrText(jsonObject);
                            if (strAsrText == null || StringsKt.isBlank(strAsrText)) {
                                strAsrText = null;
                            }
                            List<String> list = ASR_TEXT_FIELDS;
                            if ((list instanceof Collection) && list.isEmpty()) {
                                r13 = false;
                            } else {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        r13 = false;
                                    } else if (VolcRealtimeProtocol.INSTANCE.string(jsonObject, (String) it.next()) != null) {
                                        r13 = true;
                                    }
                                }
                            }
                            if (strAsrText == null) {
                                if (userItemStateUserItem3 == null || (text2 = userItemStateUserItem3.getText()) == null) {
                                    text2 = this.userText;
                                }
                                String string = text2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                str = string;
                            } else {
                                str = strAsrText;
                            }
                            if (!StringsKt.isBlank(str)) {
                                String strTake = StringsKt.take(str, 16384);
                                if (strAsrText != null) {
                                    z = strAsrText.length() <= 16384;
                                } else if (r13 == false) {
                                    if (!(userItemStateUserItem3 != null ? userItemStateUserItem3.getTruncated() : this.userTextTruncated)) {
                                    }
                                }
                                if (!this.unresolvedAnonymousTurn) {
                                    LinkedHashMap<String, UserItemState> linkedHashMap = this.userItems;
                                    if (linkedHashMap.isEmpty()) {
                                        r0 = false;
                                    } else {
                                        Iterator<Map.Entry<String, UserItemState>> it2 = linkedHashMap.entrySet().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                Map.Entry<String, UserItemState> next = it2.next();
                                                String key = next.getKey();
                                                UserItemState value = next.getValue();
                                                if (((Intrinsics.areEqual(key, strString6 == null ? this.currentUserItem : strString6) || value.getEnded() || (!value.getStarted() && StringsKt.isBlank(value.getText()))) ? false : true) != false) {
                                                    r0 = true;
                                                }
                                            } else {
                                                r0 = false;
                                            }
                                        }
                                    }
                                    z2 = r0 != false;
                                }
                                publish(new VolcRealtimeEvent.UserTranscript(strTake, true, z, z3, z2));
                            }
                            if (userItemStateUserItem3 == null) {
                                String str5 = this.currentUserItem;
                                if (str5 != null) {
                                    userItemState = this.userItems.get(str5);
                                }
                            } else {
                                userItemState = userItemStateUserItem3;
                            }
                            if (userItemState != null) {
                                userItemState.setEnded(true);
                                userItemState.setFinalEmitted(!StringsKt.isBlank(str));
                                StringsKt.clear(userItemState.getText());
                            }
                            if (z3) {
                                finishCurrentUser();
                                publish(VolcRealtimeEvent.UserSpeechEnded.INSTANCE);
                                if (StringsKt.isBlank(str)) {
                                    publish(VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE);
                                }
                            }
                        }
                        break;
                    case 713544251:
                        if (strString2.equals("response.created") && this.openAi) {
                            Object obj2 = jsonObject.get("response");
                            JsonObject jsonObject2 = obj2 instanceof JsonObject ? (JsonObject) obj2 : null;
                            acceptResponseIdentity(jsonObject2 != null ? VolcRealtimeProtocol.INSTANCE.string(jsonObject2, "id") : null);
                        }
                        break;
                    case 1631045903:
                        if (strString2.equals("response.done") && this.openAi) {
                            handleOpenAiResponse(jsonObject);
                        }
                        break;
                    case 1665969390:
                        if (strString2.equals(VolcRealtimeProtocol.USER_DELTA)) {
                            if (this.openAi) {
                                return;
                            }
                            String strString7 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "item_id");
                            if (strString7 == null || StringsKt.isBlank(strString7)) {
                                strString7 = null;
                            }
                            ?? r3 = (strString7 == null || this.userItems.containsKey(strString7)) ? false : true;
                            UserItemState userItemStateUserItem4 = strString7 != null ? userItem(strString7) : null;
                            if (userItemStateUserItem4 != null && userItemStateUserItem4.getEnded()) {
                                return;
                            }
                            String strAsrText2 = asrText(jsonObject);
                            if (strAsrText2 == null) {
                                return;
                            }
                            if (r3 != false) {
                                if (this.currentUserItem == null && this.userTurnActive && this.userText.length() > 0) {
                                    Intrinsics.checkNotNull(userItemStateUserItem4);
                                    userItemStateUserItem4.getText().append((CharSequence) this.userText);
                                    userItemStateUserItem4.setTruncated(this.userTextTruncated);
                                }
                                this.currentUserItem = strString7;
                                Intrinsics.checkNotNull(userItemStateUserItem4);
                                this.userText = userItemStateUserItem4.getText();
                            }
                            if (userItemStateUserItem4 == null || (text3 = userItemStateUserItem4.getText()) == null) {
                                text3 = this.userText;
                            }
                            text3.setLength(0);
                            text3.append((CharSequence) strAsrText2, 0, Math.min(16384, strAsrText2.length()));
                            boolean z4 = strAsrText2.length() > 16384;
                            if (userItemStateUserItem4 != null) {
                                userItemStateUserItem4.setTruncated(z4);
                                Unit unit4 = Unit.INSTANCE;
                            }
                            if (strString7 == null || Intrinsics.areEqual(strString7, this.currentUserItem)) {
                                this.userTurnActive = true;
                                this.userTextTruncated = z4;
                                String string2 = text3.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                publish(new VolcRealtimeEvent.UserTranscript(string2, false, false, false, false, 28, null));
                            }
                        }
                        break;
                    case 1742812984:
                        if (strString2.equals(VolcRealtimeProtocol.AUDIO_STARTED) && !isRetiredResponse(strString3)) {
                            acceptResponseIdentity(strString3);
                            if (strString3 != null && (str2 = this.audioId) != null && !Intrinsics.areEqual(strString3, str2)) {
                                retireResponse(this.audioId);
                            }
                            this.waitForAudioStart = false;
                            if (!this.audioActive || (strString3 != null && !Intrinsics.areEqual(strString3, this.audioId))) {
                                this.audioId = strString3;
                                this.audioActive = true;
                                noticeAudioStarted();
                                publish(VolcRealtimeEvent.AssistantAudioStarted.INSTANCE);
                            }
                        }
                        break;
                    case 1757290668:
                        if (strString2.equals(VolcRealtimeProtocol.INPUT_AUDIO_COMMITTED)) {
                            publish(VolcRealtimeEvent.InputAudioCommitted.INSTANCE);
                        }
                        break;
                    case 1836015944:
                        if (strString2.equals(VolcRealtimeProtocol.TEXT_DELTA) && !isRetiredResponse(strString3) && (strString = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "delta")) != null) {
                            String str6 = strString.length() > 0 ? strString : null;
                            if (str6 != null) {
                                acceptResponseIdentity(strString3);
                                publish(new VolcRealtimeEvent.AssistantTranscript(str6));
                                Unit unit5 = Unit.INSTANCE;
                                Unit unit6 = Unit.INSTANCE;
                            }
                        }
                        break;
                    case 2096310465:
                        if (strString2.equals(VolcRealtimeProtocol.FUNCTION_CALL) && !this.openAi) {
                            receiveFunctionCalls(jsonObject, strString3);
                        }
                        break;
                    case 2119365679:
                        if (strString2.equals(VolcRealtimeProtocol.AUDIO_DELTA)) {
                            if ((this.waitForAudioStart && !this.openAi) || isRetiredResponse(strString3)) {
                                return;
                            }
                            byte[] bArrPcm = VolcRealtimeProtocol.INSTANCE.pcm(jsonObject);
                            if (bArrPcm == null) {
                                VolcRealtimeSession volcRealtimeSession = this;
                                invalidFrame();
                                return;
                            }
                            if (bArrPcm.length == 0) {
                                return;
                            }
                            acceptResponseIdentity(strString3);
                            if (!this.audioActive) {
                                this.audioActive = true;
                                noticeAudioStarted();
                                publish(VolcRealtimeEvent.AssistantAudioStarted.INSTANCE);
                            }
                            if (strString3 != null) {
                                String str7 = this.audioId;
                                if (str7 != null && !Intrinsics.areEqual(strString3, str7)) {
                                    retireResponse(this.audioId);
                                }
                                this.audioId = strString3;
                            }
                            if (this.openAi) {
                                String strString8 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "item_id");
                                Object obj3 = jsonObject.get("content_index");
                                JsonPrimitive jsonPrimitive = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                                Integer intOrNull = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
                                String str8 = strString8;
                                if (str8 != null && !StringsKt.isBlank(str8) && intOrNull != null && intOrNull.intValue() >= 0) {
                                    publish(new VolcRealtimeEvent.Audio(bArrPcm, strString8, intOrNull.intValue()));
                                    break;
                                }
                                invalidFrame();
                                return;
                            }
                            publish(new VolcRealtimeEvent.Audio(bArrPcm, null, 0, 6, null));
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void handleOpenAiResponse(JsonObject frame) {
        Object obj = frame.get("response");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject == null) {
            return;
        }
        String strString = VolcRealtimeProtocol.INSTANCE.string(jsonObject, "id");
        String strString2 = VolcRealtimeProtocol.INSTANCE.string(jsonObject, NotificationCompat.CATEGORY_STATUS);
        if (strString2 != null) {
            switch (strString2.hashCode()) {
                case -1402931637:
                    if (strString2.equals("completed")) {
                        Object obj2 = jsonObject.get((Object) "output");
                        JsonArray jsonArrayEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                        if (jsonArrayEmptyList == null) {
                            jsonArrayEmptyList = CollectionsKt.emptyList();
                        }
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : jsonArrayEmptyList) {
                            if (obj3 instanceof JsonObject) {
                                arrayList.add(obj3);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj4 : arrayList) {
                            if (Intrinsics.areEqual(VolcRealtimeProtocol.INSTANCE.string((JsonObject) obj4, "type"), "function_call")) {
                                arrayList2.add(obj4);
                            }
                        }
                        ArrayList arrayList3 = arrayList2;
                        if (arrayList3.isEmpty()) {
                            return;
                        }
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        jsonObjectBuilder.put("items", new JsonArray(arrayList3));
                        receiveFunctionCalls(jsonObjectBuilder.build(), strString);
                        return;
                    }
                    return;
                case -1281977283:
                    if (!strString2.equals("failed")) {
                        return;
                    }
                    break;
                case -1010022050:
                    if (!strString2.equals("incomplete")) {
                        return;
                    }
                    break;
                case 476588369:
                    if (strString2.equals(RemoteStatus.CANCELLED) && !isRetiredResponse(strString)) {
                        String str = this.lastResponseId;
                        if (str == null || Intrinsics.areEqual(str, strString)) {
                            interruptAudio();
                            publish(VolcRealtimeEvent.AssistantInterrupted.INSTANCE);
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
            Object obj5 = jsonObject.get((Object) "status_details");
            JsonObject jsonObject2 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
            OpenAiCallProtocol openAiCallProtocol = OpenAiCallProtocol.INSTANCE;
            JsonElement jsonElement = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "error") : null;
            abort$app_release(new VolcRealtimeException(openAiCallProtocol.errorKind(jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null), null, 2, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0231  */
    /* JADX WARN: Code duplicated, block: B:111:0x0255  */
    private final void receiveFunctionCalls(JsonObject frame, String responseId) {
        int size;
        JsonObject jsonObject;
        String str;
        if (!this.config.getEnablePhoneDtmf() && !this.config.getAgentTools()) {
            invalidFrame();
            return;
        }
        Object obj = frame.get("items");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray == null || 1 > (size = jsonArray.size()) || size >= 9) {
            invalidFrame();
            return;
        }
        JsonArray jsonArray2 = jsonArray;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray2, 10));
        for (JsonElement jsonElement : jsonArray2) {
            JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
            if (jsonObject2 == null) {
                invalidFrame();
                return;
            }
            String strString = VolcRealtimeProtocol.INSTANCE.string(jsonObject2, PhoneCallPortKt.CALL_ID_FIELD);
            if (strString == null) {
                invalidFrame();
                return;
            } else {
                if (!VolcRealtimeProtocol.INSTANCE.validCallId(strString)) {
                    invalidFrame();
                    return;
                }
                arrayList.add(TuplesKt.to(strString, jsonObject2));
            }
        }
        ArrayList arrayList2 = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList2) {
            String str2 = (String) ((Pair) obj2).getFirst();
            Object obj3 = linkedHashMap.get(str2);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(str2, obj3);
            }
            ((List) obj3).add(obj2);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (List list : collectionValues) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add((JsonObject) ((Pair) it.next()).getSecond());
                }
                if (CollectionsKt.distinct(arrayList3).size() > 1) {
                    invalidFrame();
                    return;
                }
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : arrayList2) {
            if (hashSet.add((String) ((Pair) obj4).getFirst())) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : arrayList4) {
            if (!this.toolCalls.containsKey(((Pair) obj5).getFirst())) {
                arrayList5.add(obj5);
            }
        }
        ArrayList<Pair> arrayList6 = arrayList5;
        if (this.toolCalls.size() + arrayList6.size() > 128) {
            invalidFrame();
            return;
        }
        if (arrayList6.isEmpty()) {
            return;
        }
        ArrayList arrayList7 = arrayList6;
        ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList7, 10));
        Iterator it2 = arrayList7.iterator();
        while (it2.hasNext()) {
            arrayList8.add((String) ((Pair) it2.next()).getFirst());
        }
        ToolBatch toolBatch = new ToolBatch(arrayList8);
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            this.toolCalls.put((String) ((Pair) it3.next()).component1(), new ToolCall(toolBatch, responseId));
        }
        boolean zIsRetiredResponse = isRetiredResponse(responseId);
        if (!zIsRetiredResponse) {
            acceptResponseIdentity(responseId);
        }
        for (Pair pair : arrayList6) {
            String str3 = (String) pair.component1();
            JsonObject jsonObject3 = (JsonObject) pair.component2();
            String strString2 = VolcRealtimeProtocol.INSTANCE.string(jsonObject3, "name");
            String strString3 = VolcRealtimeProtocol.INSTANCE.string(jsonObject3, "arguments");
            if (strString3 == null || strString3.length() > VolcRealtimeProtocol.INSTANCE.maxArgumentCharsFor(strString2)) {
                jsonObject = null;
            } else {
                try {
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(strString3);
                    if (toJsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) toJsonElement;
                    } else {
                        jsonObject = null;
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
            if (zIsRetiredResponse) {
                str = "stale_response";
            } else if (Intrinsics.areEqual(strString2, VolcRealtimeProtocol.DTMF_FUNCTION) && this.config.getEnablePhoneDtmf()) {
                if (jsonObject == null || !VolcRealtimeProtocol.INSTANCE.validDtmfArguments(jsonObject)) {
                    str = "invalid_arguments";
                } else {
                    str = null;
                }
            } else if (CollectionsKt.contains(VolcRealtimeProtocol.INSTANCE.getPhoneDeskToolNames(), strString2) && this.config.getEnablePhoneDtmf()) {
                if (jsonObject != null) {
                    VolcRealtimeProtocol volcRealtimeProtocol = VolcRealtimeProtocol.INSTANCE;
                    Intrinsics.checkNotNull(strString2);
                    if (volcRealtimeProtocol.validDeskArguments(strString2, jsonObject)) {
                        str = null;
                    }
                }
                str = "invalid_arguments";
            } else if (CollectionsKt.contains(VolcRealtimeProtocol.INSTANCE.getDeskToolNames(), strString2) && this.config.getAgentTools()) {
                if (jsonObject != null) {
                    VolcRealtimeProtocol volcRealtimeProtocol2 = VolcRealtimeProtocol.INSTANCE;
                    Intrinsics.checkNotNull(strString2);
                    if (volcRealtimeProtocol2.validDeskArguments(strString2, jsonObject)) {
                        str = null;
                    }
                }
                str = "invalid_arguments";
            } else {
                str = "unsupported_tool";
            }
            if (str != null) {
                ToolCall toolCall = (ToolCall) MapsKt.getValue(this.toolCalls, str3);
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", str);
                toolCall.setResult(jsonObjectBuilder.build());
            } else {
                Intrinsics.checkNotNull(strString2);
                Intrinsics.checkNotNull(jsonObject);
                publish(new VolcRealtimeEvent.FunctionCall(str3, strString2, jsonObject));
                if (this.phase != Phase.ACTIVE) {
                    return;
                }
            }
        }
        flushToolBatch(toolBatch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized boolean canDeliverFunctionCall(VolcRealtimeEvent.FunctionCall event) {
        if (this.phase != Phase.ACTIVE) {
            return false;
        }
        ToolCall toolCall = this.toolCalls.get(event.getCallId());
        if (toolCall == null) {
            return false;
        }
        if (!toolCall.getSent() && toolCall.getResult() == null) {
            if (!isRetiredResponse(toolCall.getResponseId())) {
                return true;
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", (Boolean) false);
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "stale_response");
            toolCall.setResult(jsonObjectBuilder.build());
            flushToolBatch(toolCall.getBatch());
            return false;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    private final boolean flushToolBatch(ToolBatch batch) {
        List<String> ids = batch.getIds();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(ids, 10));
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            arrayList.add((ToolCall) MapsKt.getValue(this.toolCalls, (String) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        ArrayList<ToolCall> arrayList3 = arrayList2;
        boolean z = arrayList3 instanceof Collection;
        boolean zSend = false;
        if (!z || !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((ToolCall) it2.next()).getSent()) {
                    return false;
                }
            }
        }
        if (!z || !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (((ToolCall) it3.next()).getResult() == null) {
                    return true;
                }
            }
        }
        List<String> ids2 = batch.getIds();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(ids2, 10));
        for (String str : ids2) {
            JsonObject result = ((ToolCall) MapsKt.getValue(this.toolCalls, str)).getResult();
            Intrinsics.checkNotNull(result);
            arrayList4.add(TuplesKt.to(str, result));
        }
        ArrayList arrayList5 = arrayList4;
        if (this.openAi) {
            ArrayList arrayList6 = arrayList5;
            if ((arrayList6 instanceof Collection) && arrayList6.isEmpty()) {
                if (isRetiredResponse(((ToolCall) CollectionsKt.first((List) arrayList2)).getResponseId())) {
                    zSend = true;
                } else {
                    zSend = true;
                }
            } else {
                Iterator it4 = arrayList6.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Pair pair = (Pair) it4.next();
                        if (!send(OpenAiCallProtocol.INSTANCE.toolResult((String) pair.component1(), (JsonObject) pair.component2()))) {
                        }
                    } else if (isRetiredResponse(((ToolCall) CollectionsKt.first((List) arrayList2)).getResponseId()) || send("{\"type\":\"response.create\"}")) {
                        zSend = true;
                    }
                }
            }
        } else {
            zSend = send(VolcRealtimeProtocol.INSTANCE.toolResults(nextId(), arrayList5));
        }
        if (zSend) {
            for (ToolCall toolCall : arrayList3) {
                toolCall.setSent(true);
                toolCall.setResult(null);
            }
        }
        return zSend;
    }

    private final UserItemState userItem(String id) {
        Object next;
        UserItemState userItemState = this.userItems.get(id);
        if (userItemState != null) {
            return userItemState;
        }
        if (this.userItems.size() >= 64) {
            Set<String> setKeySet = this.userItems.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            Iterator<T> it = setKeySet.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (Intrinsics.areEqual((String) next, this.currentUserItem));
            String str = (String) next;
            if (str == null) {
                Set<String> setKeySet2 = this.userItems.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                Object objFirst = CollectionsKt.first(setKeySet2);
                Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                str = (String) objFirst;
            }
            UserItemState userItemStateRemove = this.userItems.remove(str);
            if (userItemStateRemove != null && !userItemStateRemove.getEnded() && (userItemStateRemove.getStarted() || !StringsKt.isBlank(userItemStateRemove.getText()))) {
                this.unresolvedAnonymousTurn = true;
            }
        }
        UserItemState userItemState2 = new UserItemState();
        this.userItems.put(id, userItemState2);
        return userItemState2;
    }

    private final void finishCurrentUser() {
        this.currentUserItem = null;
        this.userText = new StringBuilder();
        this.userTextTruncated = false;
        this.userTurnActive = false;
    }

    private final String asrText(JsonObject frame) {
        String str;
        Iterator<T> it = ASR_TEXT_FIELDS.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            String strString = VolcRealtimeProtocol.INSTANCE.string(frame, (String) it.next());
            if (strString != null && strString.length() > 0) {
                str = strString;
            }
        } while (str == null);
        return str;
    }

    private final boolean isRetiredResponse(String id) {
        return id != null && this.retiredResponseIds.contains(id);
    }

    private final void acceptResponseIdentity(String id) {
        if (id == null) {
            return;
        }
        String str = this.lastResponseId;
        if (str != null && !Intrinsics.areEqual(id, str)) {
            retireResponse(this.lastResponseId);
        }
        this.lastResponseId = id;
    }

    private final void retireResponse(String id) {
        if (id == null) {
            return;
        }
        this.retiredResponseIds.add(id);
        if (this.retiredResponseIds.size() > 64) {
            LinkedHashSet<String> linkedHashSet = this.retiredResponseIds;
            linkedHashSet.remove(CollectionsKt.first(linkedHashSet));
        }
    }

    private final void interruptAudio() {
        cutNotices();
        retireResponse(this.lastResponseId);
        this.lastResponseId = null;
        if (this.audioActive) {
            retireResponse(this.audioId);
            this.audioActive = false;
            this.audioId = null;
            this.waitForAudioStart = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void closing(WebSocket webSocket, int code) {
        if (this.phase == Phase.ENDED) {
            return;
        }
        if (this.phase != Phase.CONNECTING && this.phase != Phase.CREATING && this.phase != Phase.CONFIGURING_TOOLS && (this.discardPending || code == 1000)) {
            this.phase = Phase.ENDING_SOCKET;
            armCloseWatchdog();
            webSocket.close(1000, null);
            return;
        }
        abort$app_release(new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, Long.valueOf(code)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void socketClosed(int code) {
        end$default(this, (this.phase == Phase.ENDING_SOCKET || this.phase == Phase.ENDING_SESSION || (this.phase == Phase.ACTIVE && code == 1000)) ? null : new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, Long.valueOf(code)), false, false, 6, null);
    }

    private final void publish(VolcRealtimeEvent event) {
        if (this.phase == Phase.ACTIVE && ChannelResult.m11276isFailureimpl(this.output.mo11252trySendJP2dKIU(event))) {
            end(new VolcRealtimeException(VolcRealtimeException.Kind.BACKPRESSURE, null, 2, null), true, true);
        }
    }

    private final boolean send(String frame) {
        VolcRealtimeException.Kind kind;
        WebSocket webSocket = this.socket;
        if (webSocket != null && webSocket.queueSize() + ((long) frame.length()) <= 32768 && webSocket.send(frame)) {
            return true;
        }
        if (webSocket != null && webSocket.queueSize() + ((long) frame.length()) > 32768) {
            kind = VolcRealtimeException.Kind.BACKPRESSURE;
        } else {
            kind = VolcRealtimeException.Kind.NETWORK;
        }
        abort$app_release(new VolcRealtimeException(kind, null, 2, null));
        return false;
    }

    private final String nextId() {
        long j = this.sequence + 1;
        this.sequence = j;
        return "mika_" + j;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.VolcRealtimeSession$armCloseWatchdog$1, reason: invalid class name */
    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.VolcRealtimeSession$armCloseWatchdog$1", f = "VolcRealtimeClient.kt", i = {}, l = {733}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VolcRealtimeSession.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(VolcRealtimeSession.this.closeTimeoutMs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            VolcRealtimeSession volcRealtimeSession = VolcRealtimeSession.this;
            synchronized (volcRealtimeSession) {
                VolcRealtimeSession.end$default(volcRealtimeSession, null, true, false, 4, null);
                Unit unit = Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    private final void armCloseWatchdog() {
        if (this.closeWatchdog != null) {
            return;
        }
        this.closeWatchdog = BuildersKt__Builders_commonKt.launch$default(cleanupScope, null, null, new AnonymousClass1(null), 3, null);
    }

    static /* synthetic */ void end$default(VolcRealtimeSession volcRealtimeSession, VolcRealtimeException volcRealtimeException, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        volcRealtimeSession.end(volcRealtimeException, z, z2);
    }

    private final void end(VolcRealtimeException error, boolean cancelSocket, boolean dropMedia) {
        if (this.phase == Phase.ENDED) {
            return;
        }
        this.phase = Phase.ENDED;
        Job job = this.closeWatchdog;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        cutNotices();
        WebSocket webSocket = this.socket;
        this.socket = null;
        if (cancelSocket && webSocket != null) {
            webSocket.cancel();
        }
        if (dropMedia) {
            this.discardPending = true;
        }
        this.terminal = error != null ? new VolcRealtimeEvent.Failed(error) : VolcRealtimeEvent.Closed.INSTANCE;
        SendChannel.DefaultImpls.close$default(this.output, null, 1, null);
        CompletableDeferred<Unit> completableDeferred = this.ready;
        if (error == null) {
            error = new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null);
        }
        completableDeferred.completeExceptionally(error);
        this.closed.complete(Unit.INSTANCE);
    }

    /* JADX INFO: compiled from: VolcRealtimeClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeSession$Companion;", "", "<init>", "()V", "ASR_TEXT_FIELDS", "", "", "getASR_TEXT_FIELDS", "()Ljava/util/List;", "MAX_SEND_QUEUE_BYTES", "", "MAX_TRANSCRIPT_CHARS", "MAX_TRACKED_USER_ITEMS", "MAX_RETIRED_RESPONSES", "cleanupScope", "Lkotlinx/coroutines/CoroutineScope;", "getCleanupScope", "()Lkotlinx/coroutines/CoroutineScope;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getASR_TEXT_FIELDS() {
            return VolcRealtimeSession.ASR_TEXT_FIELDS;
        }

        public final CoroutineScope getCleanupScope() {
            return VolcRealtimeSession.cleanupScope;
        }
    }
}
