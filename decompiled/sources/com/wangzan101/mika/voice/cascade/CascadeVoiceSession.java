package com.wangzan101.mika.voice.cascade;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.calls.CallPlaybackTruncation;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.calls.VolcRealtimeException;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.frontdesk.DeskBrain;
import com.wangzan101.mika.core.frontdesk.ReplyContext;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.Pcm16;
import com.wangzan101.mika.voice.SpeechEvent;
import com.wangzan101.mika.voice.SpeechFailure;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.VoiceErrorCategory;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: CascadeVoiceSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0002}~B\u0091\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010K\u001a\u00020\u00112\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u000fH\u0016J\u0010\u0010O\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\nH\u0016J\u0010\u0010Q\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0011H\u0016J\u0018\u0010R\u001a\u00020\u00112\u0006\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020IH\u0016J3\u0010U\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\n2!\u0010V\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bW\u0012\b\bX\u0012\u0004\b\b(Y\u0012\u0004\u0012\u00020A0\u0005H\u0016J3\u0010Z\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\n2!\u0010V\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bW\u0012\b\bX\u0012\u0004\b\b(Y\u0012\u0004\u0012\u00020A0\u0005H\u0016J\u0010\u0010[\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\nH\u0016J\b\u0010\\\u001a\u00020AH\u0016J\u0010\u0010]\u001a\u00020A2\u0006\u0010^\u001a\u00020_H\u0002J\u0012\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010b\u001a\u00020cH\u0002J\u0010\u0010d\u001a\u00020A2\u0006\u0010e\u001a\u00020\u0011H\u0002J\u000e\u0010f\u001a\u00020AH\u0082@¢\u0006\u0002\u0010gJ\u0018\u0010h\u001a\u00020\u00112\u0006\u0010T\u001a\u0002082\u0006\u0010i\u001a\u00020\u0011H\u0002J\u0012\u0010j\u001a\u00020\u00112\b\u0010k\u001a\u0004\u0018\u00010aH\u0002J\b\u0010l\u001a\u00020\u0011H\u0002J\b\u0010m\u001a\u00020AH\u0002J\b\u0010n\u001a\u00020AH\u0002JS\u0010o\u001a\u00020A2\b\b\u0002\u0010p\u001a\u00020\u00112\u0016\b\u0002\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020A\u0018\u00010\u00052\"\u0010q\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020r\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0002¢\u0006\u0002\u0010sJ2\u0010t\u001a\u00020A2\"\u0010q\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020r\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tH\u0082@¢\u0006\u0002\u0010uJ\u001c\u0010v\u001a\u00020A2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020\n0 H\u0082@¢\u0006\u0002\u0010xJ\u0010\u0010y\u001a\u00020M2\u0006\u0010z\u001a\u00020\fH\u0002J\u0010\u0010{\u001a\u00020A2\u0006\u0010|\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0014\u0010+\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(R\u000e\u0010-\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R&\u00105\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020807060 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020<0>X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010?\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020A0\u0005060@X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010G\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020I070HX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0HX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u007f"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/CascadeVoiceSession;", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "brain", "Lcom/wangzan101/mika/core/frontdesk/DeskBrain;", "listen", "Lkotlin/Function1;", "Lcom/wangzan101/mika/voice/cascade/FeedRecorder;", "Lcom/wangzan101/mika/voice/SpeechSession;", "speak", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/voice/cascade/CascadeVoiceSession$PcmAudioOut;", "", "silenceMs", "", "bargeIn", "", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "clock", "Lkotlin/Function0;", "", "aheadMs", "chunkMs", "maxFailures", "<init>", "(Lcom/wangzan101/mika/core/frontdesk/DeskBrain;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;IZLkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function0;JII)V", "Lkotlin/jvm/functions/Function2;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "out", "Lkotlinx/coroutines/channels/Channel;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "inputSampleRate", "getInputSampleRate", "()I", "outputSampleRate", "getOutputSampleRate", "inputChunkBytes", "getInputChunkBytes", "lock", "detector", "Lcom/wangzan101/mika/voice/cascade/UtteranceDetector;", AppsAfterTask.KEY_CLOSED, "muted", "recorder", "speech", "turnSerial", "turns", "Lkotlin/Pair;", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/wangzan101/mika/voice/cascade/Heard;", "held", "unheard", TaskService.KEY_REPLY, "Lkotlinx/coroutines/Job;", "replyJobs", "", "notices", "Lkotlin/collections/ArrayDeque;", "", "audibleUntil", "failures", "Ljava/util/concurrent/atomic/AtomicInteger;", "callIds", "sessionTag", "pendingTools", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/serialization/json/JsonObject;", "orphanedTools", "sendPcm16", "bytes", "", "byteCount", "sendGreeting", "text", "setMuted", "sendToolResult", "callId", "result", "sendNotice", "ended", "Lkotlin/ParameterName;", "name", "spoken", "sendCue", "sendUserText", AppAfterTask.CLOSE, "startUtterance", "preroll", "", "failureOf", "", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "endUtterance", "cancel", "thinkLoop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "think", "current", "fatal", "error", "isAudible", "interrupt", "nextNotice", "startReply", "interruptCurrent", "block", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "speakReply", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "play", "pieces", "(Lkotlinx/coroutines/channels/Channel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toOutput", AudioCapabilityKt.AUDIO, "emit", NotificationCompat.CATEGORY_EVENT, "PcmAudioOut", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CascadeVoiceSession implements CallRealtimeSession {
    private static final int FRAME = 320;
    public static final int INPUT_RATE = 16000;
    public static final int OUTPUT_RATE = 24000;
    private final long aheadMs;
    private volatile long audibleUntil;
    private final boolean bargeIn;
    private final DeskBrain brain;
    private final AtomicInteger callIds;
    private final int chunkMs;
    private final Function0<Long> clock;
    private volatile boolean closed;
    private final UtteranceDetector detector;
    private final Flow<VolcRealtimeEvent> events;
    private final AtomicInteger failures;
    private String held;
    private final Function1<FeedRecorder, SpeechSession> listen;
    private final Object lock;
    private final int maxFailures;
    private volatile boolean muted;
    private final ArrayDeque<Pair<String, Function1<Boolean, Unit>>> notices;
    private final ConcurrentHashMap<String, String> orphanedTools;
    private final Channel<VolcRealtimeEvent> out;
    private final ConcurrentHashMap<String, CompletableDeferred<JsonObject>> pendingTools;
    private FeedRecorder recorder;
    private volatile Job reply;
    private final Set<Job> replyJobs;
    private final CoroutineScope scope;
    private final String sessionTag;
    private final Function2<String, Continuation<? super PcmAudioOut>, Object> speak;
    private SpeechSession speech;
    private int turnSerial;
    private final Channel<Pair<Integer, CompletableDeferred<Heard>>> turns;
    private int unheard;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[UtteranceDetector.Signal.values().length];
            try {
                iArr[UtteranceDetector.Signal.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UtteranceDetector.Signal.Speech.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UtteranceDetector.Signal.End.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UtteranceDetector.Signal.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VoiceErrorCategory.values().length];
            try {
                iArr2[VoiceErrorCategory.RATE_LIMITED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VoiceErrorCategory.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$play$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession", f = "CascadeVoiceSession.kt", i = {0, 1, 1, 2, 2, 2, 2}, l = {404, 406, 424}, m = "play", n = {"started", "piece", "started", "pcm", "started", "chunk", MainScreenWatch.KEY_AT}, s = {"I$0", "L$1", "I$0", "L$1", "I$0", "I$1", "I$2"})
    static final class C18061 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18061(Continuation<? super C18061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CascadeVoiceSession.this.play(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$thinkLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession", f = "CascadeVoiceSession.kt", i = {1}, l = {254, 255}, m = "thinkLoop", n = {"serial"}, s = {"I$0"})
    static final class C18131 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18131(Continuation<? super C18131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CascadeVoiceSession.this.thinkLoop(this);
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputChunkBytes() {
        return 640;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getInputSampleRate() {
        return 16000;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public int getOutputSampleRate() {
        return 24000;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CascadeVoiceSession(DeskBrain brain, Function1<? super FeedRecorder, ? extends SpeechSession> listen, Function2<? super String, ? super Continuation<? super PcmAudioOut>, ? extends Object> speak, int i, boolean z, CoroutineDispatcher dispatcher, Function0<Long> clock, long j, int i2, int i3) {
        Intrinsics.checkNotNullParameter(brain, "brain");
        Intrinsics.checkNotNullParameter(listen, "listen");
        Intrinsics.checkNotNullParameter(speak, "speak");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.brain = brain;
        this.listen = listen;
        this.speak = speak;
        this.bargeIn = z;
        this.clock = clock;
        this.aheadMs = j;
        this.chunkMs = i2;
        this.maxFailures = i3;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatcher));
        this.scope = CoroutineScope;
        Channel<VolcRealtimeEvent> channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.out = channelChannel$default;
        this.events = FlowKt.receiveAsFlow(channelChannel$default);
        this.lock = new Object();
        this.detector = new UtteranceDetector(i, 16000, 0, 0, 0, 0, 60, null);
        this.turns = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.held = "";
        this.replyJobs = new LinkedHashSet();
        this.notices = new ArrayDeque<>();
        this.failures = new AtomicInteger(0);
        this.callIds = new AtomicInteger(0);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.sessionTag = StringsKt.take(string, 8);
        this.pendingTools = new ConcurrentHashMap<>();
        this.orphanedTools = new ConcurrentHashMap<>();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new AnonymousClass2(null), 3, null);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public CallPlaybackTruncation getPlaybackTruncation() {
        return CallRealtimeSession.DefaultImpls.getPlaybackTruncation(this);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendContext(String str) {
        return CallRealtimeSession.DefaultImpls.sendContext(this, str);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public /* synthetic */ CascadeVoiceSession(DeskBrain deskBrain, Function1 function1, Function2 function2, int i, boolean z, CoroutineDispatcher coroutineDispatcher, Function0 function0, long j, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(deskBrain, function1, function2, i, z, (i4 & 32) != 0 ? Dispatchers.getDefault() : coroutineDispatcher, (i4 & 64) != 0 ? AnonymousClass1.INSTANCE : function0, (i4 & 128) != 0 ? 5000L : j, (i4 & 256) != 0 ? 100 : i2, (i4 & 512) != 0 ? 3 : i3);
    }

    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/CascadeVoiceSession$PcmAudioOut;", "", "pcm", "", "sampleRate", "", "<init>", "([BI)V", "getPcm", "()[B", "getSampleRate", "()I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PcmAudioOut {
        public static final int $stable = 8;
        private final byte[] pcm;
        private final int sampleRate;

        public PcmAudioOut(byte[] pcm, int i) {
            Intrinsics.checkNotNullParameter(pcm, "pcm");
            this.pcm = pcm;
            this.sampleRate = i;
        }

        public final byte[] getPcm() {
            return this.pcm;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public Flow<VolcRealtimeEvent> getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$2", f = "CascadeVoiceSession.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CascadeVoiceSession.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CascadeVoiceSession.this.thinkLoop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendPcm16(byte[] bytes, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.closed) {
            return false;
        }
        short[] samples = Pcm16.INSTANCE.toSamples(bytes, byteCount);
        synchronized (this.lock) {
            if (this.muted) {
                return true;
            }
            boolean zIsAudible = isAudible();
            if (zIsAudible && !this.bargeIn) {
                if (this.detector.getInSpeech()) {
                    endUtterance(true);
                }
                return true;
            }
            int i = 0;
            while (i < samples.length) {
                int iMin = Math.min(samples.length, i + FRAME);
                short[] sArrCopyOfRange = ArraysKt.copyOfRange(samples, i, iMin);
                int i2 = WhenMappings.$EnumSwitchMapping$0[this.detector.push(sArrCopyOfRange, zIsAudible).ordinal()];
                if (i2 == 1) {
                    startUtterance(this.detector.takePreroll());
                } else if (i2 == 2) {
                    FeedRecorder feedRecorder = this.recorder;
                    if (feedRecorder != null) {
                        feedRecorder.feed(sArrCopyOfRange);
                    }
                } else if (i2 == 3) {
                    endUtterance(false);
                } else if (i2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i = iMin;
            }
            Unit unit = Unit.INSTANCE;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendGreeting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendGreeting$1", f = "CascadeVoiceSession.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class C18071 extends SuspendLambda implements Function2<ReplyContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18071(String str, Continuation<? super C18071> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18071 c18071 = CascadeVoiceSession.this.new C18071(this.$text, continuation);
            c18071.L$0 = obj;
            return c18071;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReplyContext replyContext, Continuation<? super Unit> continuation) {
            return ((C18071) create(replyContext, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReplyContext replyContext = (ReplyContext) this.L$0;
                CascadeVoiceSession.this.brain.remember(this.$text);
                this.label = 1;
                if (replyContext.say(this.$text, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendGreeting(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.closed || StringsKt.isBlank(text)) {
            return false;
        }
        startReply$default(this, false, null, new C18071(text, null), 3, null);
        return true;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean setMuted(boolean muted) {
        if (this.closed) {
            return false;
        }
        synchronized (this.lock) {
            this.muted = muted;
            if (muted && this.detector.getInSpeech()) {
                endUtterance(true);
            }
            if (muted) {
                this.detector.reset();
            }
            Unit unit = Unit.INSTANCE;
        }
        return true;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendToolResult(String callId, JsonObject result) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.closed) {
            return false;
        }
        CompletableDeferred<JsonObject> completableDeferredRemove = this.pendingTools.remove(callId);
        if (completableDeferredRemove != null) {
            return completableDeferredRemove.complete(result);
        }
        String strRemove = this.orphanedTools.remove(callId);
        if (strRemove == null) {
            return false;
        }
        startReply$default(this, false, null, new C18082(strRemove, result, null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendToolResult$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendToolResult$2", f = "CascadeVoiceSession.kt", i = {}, l = {TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C18082 extends SuspendLambda implements Function2<ReplyContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ JsonObject $result;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18082(String str, JsonObject jsonObject, Continuation<? super C18082> continuation) {
            super(2, continuation);
            this.$name = str;
            this.$result = jsonObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18082 c18082 = CascadeVoiceSession.this.new C18082(this.$name, this.$result, continuation);
            c18082.L$0 = obj;
            return c18082;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReplyContext replyContext, Continuation<? super Unit> continuation) {
            return ((C18082) create(replyContext, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReplyContext replyContext = (ReplyContext) this.L$0;
                this.label = 1;
                if (CascadeVoiceSession.this.brain.lateResult(this.$name, this.$result, replyContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendNotice(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        if (this.closed || StringsKt.isBlank(text)) {
            return false;
        }
        synchronized (this.lock) {
            this.notices.addLast(TuplesKt.to(text, ended));
            nextNotice();
            Unit unit = Unit.INSTANCE;
        }
        return true;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendCue(String text, Function1<? super Boolean, Unit> ended) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(ended, "ended");
        return sendNotice(text, ended);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendUserText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$sendUserText$1", f = "CascadeVoiceSession.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    static final class C18091 extends SuspendLambda implements Function2<ReplyContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18091(String str, Continuation<? super C18091> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18091 c18091 = CascadeVoiceSession.this.new C18091(this.$text, continuation);
            c18091.L$0 = obj;
            return c18091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReplyContext replyContext, Continuation<? super Unit> continuation) {
            return ((C18091) create(replyContext, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReplyContext replyContext = (ReplyContext) this.L$0;
                this.label = 1;
                if (CascadeVoiceSession.this.brain.reply(this.$text, replyContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession
    public boolean sendUserText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.closed || StringsKt.isBlank(text)) {
            return false;
        }
        startReply$default(this, false, null, new C18091(text, null), 3, null);
        return true;
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeSession, java.lang.AutoCloseable
    public void close() {
        List list;
        if (this.closed) {
            return;
        }
        this.closed = true;
        synchronized (this.lock) {
            SpeechSession speechSession = this.speech;
            if (speechSession != null) {
                speechSession.cancel();
            }
            FeedRecorder feedRecorder = this.recorder;
            if (feedRecorder != null) {
                feedRecorder.cancel();
            }
            this.speech = null;
            this.recorder = null;
            list = CollectionsKt.toList(this.notices);
            this.notices.clear();
        }
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Function1) ((Pair) it.next()).component2()).invoke(false);
        }
        Collection<CompletableDeferred<JsonObject>> collectionValues = this.pendingTools.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it2 = collectionValues.iterator();
        while (it2.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it2.next(), (CancellationException) null, 1, (Object) null);
        }
        this.out.mo11252trySendJP2dKIU(VolcRealtimeEvent.Closed.INSTANCE);
        SendChannel.DefaultImpls.close$default(this.out, null, 1, null);
    }

    private final void startUtterance(short[] preroll) {
        SpeechSession speechSessionInvoke;
        interrupt();
        emit(VolcRealtimeEvent.UserSpeaking.INSTANCE);
        FeedRecorder feedRecorder = new FeedRecorder(0, 1, null);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        try {
            speechSessionInvoke = this.listen.invoke(feedRecorder);
        } catch (Exception e) {
            completableDeferredCompletableDeferred$default.complete(new Heard.Failed(e));
            speechSessionInvoke = null;
        }
        this.recorder = feedRecorder;
        this.speech = speechSessionInvoke;
        feedRecorder.feed(preroll);
        this.unheard++;
        Channel<Pair<Integer, CompletableDeferred<Heard>>> channel = this.turns;
        int i = this.turnSerial + 1;
        this.turnSerial = i;
        channel.mo11252trySendJP2dKIU(TuplesKt.to(Integer.valueOf(i), completableDeferredCompletableDeferred$default));
        if (speechSessionInvoke != null) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C18111(speechSessionInvoke, completableDeferredCompletableDeferred$default, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$startUtterance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$startUtterance$1", f = "CascadeVoiceSession.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    static final class C18111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CompletableDeferred<Heard> $heard;
        final /* synthetic */ SpeechSession $session;
        int label;
        final /* synthetic */ CascadeVoiceSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18111(SpeechSession speechSession, CompletableDeferred<Heard> completableDeferred, CascadeVoiceSession cascadeVoiceSession, Continuation<? super C18111> continuation) {
            super(2, continuation);
            this.$session = speechSession;
            this.$heard = completableDeferred;
            this.this$0 = cascadeVoiceSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18111(this.$session, this.$heard, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow<SpeechEvent> events = this.$session.getEvents();
                    final CompletableDeferred<Heard> completableDeferred = this.$heard;
                    final CascadeVoiceSession cascadeVoiceSession = this.this$0;
                    this.label = 1;
                    if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.cascade.CascadeVoiceSession.startUtterance.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((SpeechEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(SpeechEvent speechEvent, Continuation<? super Unit> continuation) {
                            if (speechEvent instanceof SpeechEvent.Final) {
                                Boxing.boxBoolean(completableDeferred.complete(new Heard.Text(StringsKt.trim((CharSequence) ((SpeechEvent.Final) speechEvent).getText()).toString())));
                            } else if (speechEvent instanceof SpeechEvent.Failed) {
                                Boxing.boxBoolean(completableDeferred.complete(new Heard.Failed(cascadeVoiceSession.failureOf(((SpeechEvent.Failed) speechEvent).getWhy()))));
                            } else {
                                Unit unit = Unit.INSTANCE;
                            }
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                this.$heard.complete(new Heard.Failed(e2));
            }
            this.$heard.complete(new Heard.Text(""));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable failureOf(SpeechFailure why) {
        if (why instanceof SpeechFailure.Provider) {
            return ((SpeechFailure.Provider) why).getError();
        }
        if (why instanceof SpeechFailure.Unavailable) {
            return new VoiceModelError.IncompleteConfig("Speech recognition cannot listen to a call");
        }
        return null;
    }

    private final void endUtterance(boolean cancel) {
        SpeechSession speechSession = this.speech;
        this.speech = null;
        this.recorder = null;
        if (cancel) {
            this.detector.reset();
            if (speechSession != null) {
                speechSession.cancel();
                return;
            }
            return;
        }
        if (speechSession != null) {
            speechSession.release();
        }
        emit(VolcRealtimeEvent.UserSpeechEnded.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0084 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008f A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #3 {, blocks: (B:28:0x008a, B:30:0x008f), top: B:66:0x008a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0082 -> B:26:0x0085). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object thinkLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.cascade.CascadeVoiceSession.thinkLoop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean think(Heard result, boolean current) {
        if (result instanceof Heard.Failed) {
            emit(VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE);
            return fatal(((Heard.Failed) result).getError());
        }
        if (!(result instanceof Heard.Text)) {
            throw new NoWhenBranchMatchedException();
        }
        this.failures.set(0);
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{this.held, ((Heard.Text) result).getText()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.SPACE, null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            emit(VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE);
        } else if (!current) {
            this.held = strJoinToString$default;
        } else {
            this.held = "";
            emit(new VolcRealtimeEvent.UserTranscript(strJoinToString$default, true, true, true, false, 16, null));
            startReply$default(this, false, null, new C18121(strJoinToString$default, null), 3, null);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$think$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$think$1", f = "CascadeVoiceSession.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
    static final class C18121 extends SuspendLambda implements Function2<ReplyContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18121(String str, Continuation<? super C18121> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18121 c18121 = CascadeVoiceSession.this.new C18121(this.$text, continuation);
            c18121.L$0 = obj;
            return c18121;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReplyContext replyContext, Continuation<? super Unit> continuation) {
            return ((C18121) create(replyContext, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReplyContext replyContext = (ReplyContext) this.L$0;
                this.label = 1;
                if (CascadeVoiceSession.this.brain.reply(this.$text, replyContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fatal(Throwable error) {
        VolcRealtimeException.Kind kind;
        VoiceErrorCategory category = error != null ? VoiceModelError.INSTANCE.from(error).getCategory() : null;
        if (category == VoiceErrorCategory.AUTH_FAILED || category == VoiceErrorCategory.MISSING_CREDENTIALS || category == VoiceErrorCategory.INCOMPLETE_CONFIG || category == VoiceErrorCategory.UNSUPPORTED) {
            kind = VolcRealtimeException.Kind.AUTH;
        } else {
            if (this.failures.incrementAndGet() < this.maxFailures) {
                return false;
            }
            int i = category == null ? -1 : WhenMappings.$EnumSwitchMapping$1[category.ordinal()];
            if (i == 1) {
                kind = VolcRealtimeException.Kind.RATE_LIMITED;
            } else if (i == 2) {
                kind = VolcRealtimeException.Kind.TIMEOUT;
            } else {
                kind = VolcRealtimeException.Kind.NETWORK;
            }
        }
        emit(new VolcRealtimeEvent.Failed(new VolcRealtimeException(kind, null, 2, null)));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAudible() {
        return this.audibleUntil > this.clock.invoke().longValue();
    }

    private final void interrupt() {
        Job job = this.reply;
        if (job == null) {
            return;
        }
        this.reply = null;
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        if (isAudible()) {
            emit(VolcRealtimeEvent.AssistantInterrupted.INSTANCE);
        }
        this.audibleUntil = 0L;
    }

    private final void nextNotice() {
        Pair<String, Function1<Boolean, Unit>> pairRemoveFirstOrNull;
        if (this.closed) {
            return;
        }
        Job job = this.reply;
        if ((job == null || !job.isActive()) && !this.detector.getInSpeech() && this.unheard <= 0 && (pairRemoveFirstOrNull = this.notices.removeFirstOrNull()) != null) {
            startReply(false, pairRemoveFirstOrNull.component2(), new C18051(pairRemoveFirstOrNull.component1(), null));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$nextNotice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/frontdesk/ReplyContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$nextNotice$1", f = "CascadeVoiceSession.kt", i = {}, l = {332}, m = "invokeSuspend", n = {}, s = {})
    static final class C18051 extends SuspendLambda implements Function2<ReplyContext, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18051(String str, Continuation<? super C18051> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18051 c18051 = CascadeVoiceSession.this.new C18051(this.$text, continuation);
            c18051.L$0 = obj;
            return c18051;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReplyContext replyContext, Continuation<? super Unit> continuation) {
            return ((C18051) create(replyContext, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReplyContext replyContext = (ReplyContext) this.L$0;
                this.label = 1;
                if (CascadeVoiceSession.this.brain.notice(this.$text, replyContext, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void startReply$default(CascadeVoiceSession cascadeVoiceSession, boolean z, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        cascadeVoiceSession.startReply(z, function1, function2);
    }

    private final void startReply(boolean interruptCurrent, final Function1<? super Boolean, Unit> ended, Function2<? super ReplyContext, ? super Continuation<? super Unit>, ? extends Object> block) {
        synchronized (this.lock) {
            if (interruptCurrent) {
                interrupt();
            }
            List list = CollectionsKt.toList(this.replyJobs);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new CascadeVoiceSession$startReply$1$next$1(list, this, block, ended, booleanRef, null), 3, null);
            this.replyJobs.add(jobLaunch$default);
            jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CascadeVoiceSession.startReply$lambda$14$lambda$13(this.f$0, ended, booleanRef, jobLaunch$default, (Throwable) obj);
                }
            });
            this.reply = jobLaunch$default;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReply$lambda$14$lambda$13(CascadeVoiceSession cascadeVoiceSession, Function1 function1, Ref.BooleanRef booleanRef, Job job, Throwable th) {
        synchronized (cascadeVoiceSession.lock) {
            cascadeVoiceSession.replyJobs.remove(job);
            cascadeVoiceSession.nextNotice();
            Unit unit = Unit.INSTANCE;
        }
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(booleanRef.element && th == null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.cascade.CascadeVoiceSession$speakReply$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CascadeVoiceSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$speakReply$2", f = "CascadeVoiceSession.kt", i = {0, 0, 0, 1, 1}, l = {394, 395, 399}, m = "invokeSuspend", n = {"pieces", "splitter", "player", "pieces", "player"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C18102 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<ReplyContext, Continuation<? super Unit>, Object> $block;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ CascadeVoiceSession this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C18102(Function2<? super ReplyContext, ? super Continuation<? super Unit>, ? extends Object> function2, CascadeVoiceSession cascadeVoiceSession, Continuation<? super C18102> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.this$0 = cascadeVoiceSession;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18102 c18102 = new C18102(this.$block, this.this$0, continuation);
            c18102.L$0 = obj;
            return c18102;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18102) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Channel channelChannel$default;
            SentenceSplitter sentenceSplitter;
            Job job;
            Channel channel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 3;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
                int i3 = 0;
                SentenceSplitter sentenceSplitter2 = new SentenceSplitter(i3, i3, i2, defaultConstructorMarker);
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CascadeVoiceSession$speakReply$2$player$1(this.this$0, channelChannel$default, null), 3, null);
                CascadeVoiceSession$speakReply$2$ctx$1 cascadeVoiceSession$speakReply$2$ctx$1 = new CascadeVoiceSession$speakReply$2$ctx$1(sentenceSplitter2, channelChannel$default, this.this$0);
                try {
                    Function2<ReplyContext, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.L$0 = channelChannel$default;
                    this.L$1 = sentenceSplitter2;
                    this.L$2 = jobLaunch$default;
                    this.label = 1;
                    if (function2.invoke(cascadeVoiceSession$speakReply$2$ctx$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sentenceSplitter = sentenceSplitter2;
                    job = jobLaunch$default;
                } catch (Throwable th) {
                    th = th;
                    channel = channelChannel$default;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        job = (Job) this.L$1;
                        channel = (Channel) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            channelChannel$default = channel;
                            SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 3;
                            if (job.join(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                job = (Job) this.L$2;
                sentenceSplitter = (SentenceSplitter) this.L$1;
                Channel channel2 = (Channel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    channelChannel$default = channel2;
                } catch (Throwable th3) {
                    th = th3;
                    channel = channel2;
                }
                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                throw th;
            }
            String strFlush = sentenceSplitter.flush();
            if (strFlush != null) {
                this.L$0 = channelChannel$default;
                this.L$1 = job;
                this.L$2 = null;
                this.label = 2;
                if (channelChannel$default.send(strFlush, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                channel = channelChannel$default;
                channelChannel$default = channel;
            }
            SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 3;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object speakReply(Function2<? super ReplyContext, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new C18102(function2, this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x010f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00bd -> B:52:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00de -> B:45:0x00e5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x010d -> B:50:0x0110). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x016c -> B:25:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object play(kotlinx.coroutines.channels.Channel<java.lang.String> r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.cascade.CascadeVoiceSession.play(kotlinx.coroutines.channels.Channel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final byte[] toOutput(PcmAudioOut audio) {
        if (audio.getSampleRate() == 24000) {
            return audio.getPcm();
        }
        return Pcm16.toBytes$default(Pcm16.INSTANCE, Pcm16.INSTANCE.resample(Pcm16.toSamples$default(Pcm16.INSTANCE, audio.getPcm(), 0, 2, null), audio.getSampleRate(), 24000), 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emit(VolcRealtimeEvent event) {
        if (this.closed) {
            return;
        }
        this.out.mo11252trySendJP2dKIU(event);
    }
}
