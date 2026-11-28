package com.wangzan101.mika.voicecall;

import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import com.wangzan101.mika.calls.CallPlaybackQueue;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.calls.VolcRealtimeException;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: compiled from: VoiceCallSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0081\u00012\u00020\u0001:\u0004\u0080\u0001\u0081\u0001BÛ\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00121\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012M\b\u0002\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u0018\u0012#\b\u0002\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001c0\u001e\u00128\b\u0002\u0010 \u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u001c0\n\u00128\b\u0002\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u001c0\n\u0012#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001c0\u001e\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010&\u001a\u00020\u0012\u0012\b\b\u0002\u0010'\u001a\u00020\u0012\u0012\b\b\u0002\u0010(\u001a\u00020%\u0012\b\b\u0002\u0010)\u001a\u00020%\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020%0+\u0012\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020%0+¢\u0006\u0004\b-\u0010.J\u0006\u0010N\u001a\u00020\u001cJ\u0006\u0010O\u001a\u00020\u001cJ\u0010\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\bH\u0002J\u000e\u0010R\u001a\u00020\u001c2\u0006\u0010C\u001a\u00020\bJ\u0006\u0010S\u001a\u00020\u001cJ\u000e\u0010U\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u0012J\u000e\u0010V\u001a\u00020\u001c2\u0006\u0010W\u001a\u00020XJ\u000e\u0010Y\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010ZJ\u0006\u0010[\u001a\u00020\u001cJ\u0010\u0010\\\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0018\u0010]\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020_2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0016\u0010`\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010aJ\u000e\u0010b\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010ZJ\b\u0010c\u001a\u00020\u001cH\u0002J\u000e\u0010d\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010ZJ\u000e\u0010e\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010ZJ\u0010\u0010f\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u0010H\u0002J\u0016\u0010h\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010iJ\u001e\u0010j\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u00102\u0006\u0010k\u001a\u00020%H\u0082@¢\u0006\u0002\u0010lJ\u001e\u0010m\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u00102\u0006\u0010n\u001a\u00020oH\u0082@¢\u0006\u0002\u0010pJ\u0018\u0010q\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u00102\u0006\u0010r\u001a\u00020sH\u0002J\u0016\u0010t\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010iJ\u0016\u0010u\u001a\u00020\u001c2\u0006\u0010n\u001a\u00020oH\u0082@¢\u0006\u0002\u0010vJ\u000e\u0010w\u001a\u00020\u001cH\u0082@¢\u0006\u0002\u0010ZJ\u0010\u0010x\u001a\u0002082\u0006\u0010y\u001a\u00020zH\u0002J\u0018\u0010x\u001a\u0002082\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020\u000bH\u0002J\u0010\u0010~\u001a\u00020\u007f2\u0006\u0010W\u001a\u00020XH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R;\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000RS\u0010\u0017\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u001c0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001c0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010 \u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u001c0\nX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u001c0\nX\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u001c0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010%X\u0082\u0004¢\u0006\u0004\n\u0002\u00100R\u000e\u0010&\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020%0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020%0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u0002030\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0014\u00107\u001a\b\u0012\u0004\u0012\u00020802X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00109\u001a\b\u0012\u0004\u0012\u0002080\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020802X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u0002080\u0007¢\u0006\b\n\u0000\u001a\u0004\b=\u00106R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020?02X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0007¢\u0006\b\n\u0000\u001a\u0004\bA\u00106R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020\b02X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\bD\u00106R\u000e\u0010E\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallSession;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", AudioCapabilityKt.AUDIO, "Lcom/wangzan101/mika/voicecall/VoiceCallAudio;", "foregroundResumed", "Lkotlinx/coroutines/flow/StateFlow;", "", "connect", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "attempt", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "greeting", "", "echoWindow", "Lcom/wangzan101/mika/voicecall/RingBuffer;", "requestGate", "Lcom/wangzan101/mika/voicecall/VoiceCallRequest;", "onDeskCall", "Lkotlin/Function3;", "callId", "Lkotlinx/serialization/json/JsonObject;", "args", "", "onTypedText", "Lkotlin/Function1;", "text", "onUserTranscript", "isFinal", "onAssistantTranscript", "onAssistantDraft", "idleMs", "", "idleCue", "idleLine", "resumedTimeoutMs", "micCheckTimeoutMs", "clockNanos", "Lkotlin/Function0;", "nowMillis", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/wangzan101/mika/voicecall/VoiceCallAudio;Lkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/wangzan101/mika/voicecall/RingBuffer;Lcom/wangzan101/mika/voicecall/VoiceCallRequest;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/Long;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voicecall/VoiceCallState;", "state", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_micLevel", "", "micLevel", "getMicLevel", "_speakerLevel", "speakerLevel", "getSpeakerLevel", "_turn", "Lcom/wangzan101/mika/voicecall/VoiceCallTurn;", "turn", "getTurn", "_muted", "muted", "getMuted", "lastSpokeNanos", "lastActivityNanos", "idleWarned", "lock", "runJob", "Lkotlinx/coroutines/Job;", "terminal", "retryScheduled", "greeted", ConversationCall.END_HANGUP, "onActivity", "markActivity", "fromMika", "setMuted", "onLocalReply", "live", "sendUserText", "end", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/voicecall/EndReason;", "awaitFinished", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retry", "startAttempt", "fail", "error", "Lcom/wangzan101/mika/voicecall/VoiceCallError;", "runAttempt", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitResumed", "startCaptureWithFallback", "checkMic", "playTone", "greetOnce", "realtime", "runActive", "(Lcom/wangzan101/mika/calls/CallRealtimeSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchIdle", "limit", "(Lcom/wangzan101/mika/calls/CallRealtimeSession;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readEvents", "queue", "Lcom/wangzan101/mika/calls/CallPlaybackQueue;", "(Lcom/wangzan101/mika/calls/CallRealtimeSession;Lcom/wangzan101/mika/calls/CallPlaybackQueue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleFunctionCall", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent$FunctionCall;", "pumpMic", "writeLoop", "(Lcom/wangzan101/mika/calls/CallPlaybackQueue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchSpeaking", "levelOf", "chunk", "", "pcm", "", "byteCount", "endedFor", "Lcom/wangzan101/mika/voicecall/VoiceCallState$Ended;", "VoiceCallFailure", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallSession {
    public static final long DEFAULT_IDLE_MS = 300000;
    public static final long IDLE_POLL_MS = 1000;
    public static final long IDLE_WARNING_MS = 30000;
    private static final double LEVEL_FULL_SCALE = 8000.0d;
    private static final int MAX_ASSISTANT_TURN_CHARS = 1024;
    public static final long MIC_CHECK_TIMEOUT_MS = 3000;
    public static final long PHONE_CALL_POLL_MS = 1000;
    public static final long RESUMED_TIMEOUT_MS = 3000;
    public static final long SPEAKING_IDLE_MS = 700;
    public static final long TURN_POLL_MS = 100;
    private final MutableStateFlow<Float> _micLevel;
    private final MutableStateFlow<Boolean> _muted;
    private final MutableStateFlow<Float> _speakerLevel;
    private final MutableStateFlow<VoiceCallState> _state;
    private final MutableStateFlow<VoiceCallTurn> _turn;
    private final VoiceCallAudio audio;
    private final Function0<Long> clockNanos;
    private final Function2<Integer, Continuation<? super CallRealtimeSession>, Object> connect;
    private final RingBuffer<String> echoWindow;
    private final StateFlow<Boolean> foregroundResumed;
    private boolean greeted;
    private final String greeting;
    private final String idleCue;
    private final String idleLine;
    private final Long idleMs;
    private volatile boolean idleWarned;
    private volatile long lastActivityNanos;
    private volatile long lastSpokeNanos;
    private volatile CallRealtimeSession live;
    private final Object lock;
    private final long micCheckTimeoutMs;
    private final StateFlow<Float> micLevel;
    private final StateFlow<Boolean> muted;
    private final Function0<Long> nowMillis;
    private final Function1<String, Unit> onAssistantDraft;
    private final Function2<String, Boolean, Unit> onAssistantTranscript;
    private final Function3<String, String, JsonObject, Unit> onDeskCall;
    private final Function1<String, Unit> onTypedText;
    private final Function2<String, Boolean, Unit> onUserTranscript;
    private final VoiceCallRequest requestGate;
    private final long resumedTimeoutMs;
    private boolean retryScheduled;
    private Job runJob;
    private final CoroutineScope scope;
    private final StateFlow<Float> speakerLevel;
    private final StateFlow<VoiceCallState> state;
    private boolean terminal;
    private final StateFlow<VoiceCallTurn> turn;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$awaitResumed$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {}, l = {286}, m = "awaitResumed", n = {}, s = {})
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
            return VoiceCallSession.this.awaitResumed(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$checkMic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {}, l = {304}, m = "checkMic", n = {}, s = {})
    static final class C18601 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18601(Continuation<? super C18601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.checkMic(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$playTone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {}, l = {320}, m = "playTone", n = {}, s = {})
    static final class C18611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18611(Continuation<? super C18611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.playTone(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$pumpMic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {462, 477}, m = "pumpMic", n = {"realtime", "pacer", "frame", "frameBytes", "position", "realtime", "pacer", "frame", "chunk", "frameBytes", "muted", "index"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "Z$0", "I$1"})
    static final class C18621 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C18621(Continuation<? super C18621> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.pumpMic(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$readEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {}, l = {393}, m = "readEvents", n = {}, s = {})
    static final class C18631 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18631(Continuation<? super C18631> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.readEvents(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {0}, l = {339}, m = "runActive", n = {"queue"}, s = {"L$0"})
    static final class C18651 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18651(Continuation<? super C18651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.runActive(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runAttempt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {245, 252, 255, BZip2Constants.MAX_ALPHA_SIZE, 262}, m = "runAttempt", n = {"realtime", "attempt", "realtime", "attempt", "realtime", "attempt", "realtime", "attempt", "realtime", "attempt"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    static final class C18671 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18671(Continuation<? super C18671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.runAttempt(0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$watchIdle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {0, 0, 0}, l = {367}, m = "watchIdle", n = {"realtime", "limit", "warnAfter"}, s = {"L$0", "J$0", "J$1"})
    static final class C18681 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18681(Continuation<? super C18681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.watchIdle(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$watchSpeaking$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {}, l = {InputDeviceCompat.SOURCE_DPAD}, m = "watchSpeaking", n = {}, s = {})
    static final class C18691 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C18691(Continuation<? super C18691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.watchSpeaking(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$writeLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession", f = "VoiceCallSession.kt", i = {0, 0, 1, 1, 1}, l = {490, UnixStat.DEFAULT_DIR_PERM}, m = "writeLoop", n = {"queue", "pcm", "queue", "pcm", "block"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class C18701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C18701(Continuation<? super C18701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCallSession.this.writeLoop(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCallSession(CoroutineScope scope, VoiceCallAudio audio, StateFlow<Boolean> foregroundResumed, Function2<? super Integer, ? super Continuation<? super CallRealtimeSession>, ? extends Object> connect, String greeting, RingBuffer<String> echoWindow, VoiceCallRequest requestGate, Function3<? super String, ? super String, ? super JsonObject, Unit> onDeskCall, Function1<? super String, Unit> onTypedText, Function2<? super String, ? super Boolean, Unit> onUserTranscript, Function2<? super String, ? super Boolean, Unit> onAssistantTranscript, Function1<? super String, Unit> onAssistantDraft, Long l, String idleCue, String idleLine, long j, long j2, Function0<Long> clockNanos, Function0<Long> nowMillis) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(foregroundResumed, "foregroundResumed");
        Intrinsics.checkNotNullParameter(connect, "connect");
        Intrinsics.checkNotNullParameter(greeting, "greeting");
        Intrinsics.checkNotNullParameter(echoWindow, "echoWindow");
        Intrinsics.checkNotNullParameter(requestGate, "requestGate");
        Intrinsics.checkNotNullParameter(onDeskCall, "onDeskCall");
        Intrinsics.checkNotNullParameter(onTypedText, "onTypedText");
        Intrinsics.checkNotNullParameter(onUserTranscript, "onUserTranscript");
        Intrinsics.checkNotNullParameter(onAssistantTranscript, "onAssistantTranscript");
        Intrinsics.checkNotNullParameter(onAssistantDraft, "onAssistantDraft");
        Intrinsics.checkNotNullParameter(idleCue, "idleCue");
        Intrinsics.checkNotNullParameter(idleLine, "idleLine");
        Intrinsics.checkNotNullParameter(clockNanos, "clockNanos");
        Intrinsics.checkNotNullParameter(nowMillis, "nowMillis");
        this.scope = scope;
        this.audio = audio;
        this.foregroundResumed = foregroundResumed;
        this.connect = connect;
        this.greeting = greeting;
        this.echoWindow = echoWindow;
        this.requestGate = requestGate;
        this.onDeskCall = onDeskCall;
        this.onTypedText = onTypedText;
        this.onUserTranscript = onUserTranscript;
        this.onAssistantTranscript = onAssistantTranscript;
        this.onAssistantDraft = onAssistantDraft;
        this.idleMs = l;
        this.idleCue = idleCue;
        this.idleLine = idleLine;
        this.resumedTimeoutMs = j;
        this.micCheckTimeoutMs = j2;
        this.clockNanos = clockNanos;
        this.nowMillis = nowMillis;
        MutableStateFlow<VoiceCallState> MutableStateFlow = StateFlowKt.MutableStateFlow(VoiceCallState.Connecting.INSTANCE);
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        Float fValueOf = Float.valueOf(0.0f);
        MutableStateFlow<Float> MutableStateFlow2 = StateFlowKt.MutableStateFlow(fValueOf);
        this._micLevel = MutableStateFlow2;
        this.micLevel = MutableStateFlow2;
        MutableStateFlow<Float> MutableStateFlow3 = StateFlowKt.MutableStateFlow(fValueOf);
        this._speakerLevel = MutableStateFlow3;
        this.speakerLevel = MutableStateFlow3;
        MutableStateFlow<VoiceCallTurn> MutableStateFlow4 = StateFlowKt.MutableStateFlow(VoiceCallTurn.Listening);
        this._turn = MutableStateFlow4;
        this.turn = MutableStateFlow4;
        MutableStateFlow<Boolean> MutableStateFlow5 = StateFlowKt.MutableStateFlow(false);
        this._muted = MutableStateFlow5;
        this.muted = MutableStateFlow5;
        this.lock = new Object();
        startAttempt(1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ VoiceCallSession(CoroutineScope coroutineScope, VoiceCallAudio voiceCallAudio, StateFlow stateFlow, Function2 function2, String str, RingBuffer ringBuffer, VoiceCallRequest voiceCallRequest, Function3 function3, Function1 function1, Function2 function4, Function2 function5, Function1 function6, Long l, String str2, String str3, long j, long j2, Function0 function0, Function0 function7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        RingBuffer ringBuffer2 = (i & 32) != 0 ? new RingBuffer(500) : ringBuffer;
        this(coroutineScope, voiceCallAudio, stateFlow, function2, str, ringBuffer2, (i & 64) != 0 ? new VoiceCallRequest(ringBuffer2) : voiceCallRequest, (i & 128) != 0 ? new Function3() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return VoiceCallSession._init_$lambda$0((String) obj, (String) obj2, (JsonObject) obj3);
            }
        } : function3, (i & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallSession._init_$lambda$1((String) obj);
            }
        } : function1, (i & 512) != 0 ? new Function2() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoiceCallSession._init_$lambda$2((String) obj, ((Boolean) obj2).booleanValue());
            }
        } : function4, (i & 1024) != 0 ? new Function2() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VoiceCallSession._init_$lambda$3((String) obj, ((Boolean) obj2).booleanValue());
            }
        } : function5, (i & 2048) != 0 ? new Function1() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceCallSession._init_$lambda$4((String) obj);
            }
        } : function6, (i & 4096) != 0 ? 300000L : l, (i & 8192) != 0 ? "" : str2, (i & 16384) != 0 ? "" : str3, (32768 & i) != 0 ? 3000L : j, (65536 & i) != 0 ? 3000L : j2, (131072 & i) != 0 ? AnonymousClass6.INSTANCE : function0, (i & 262144) != 0 ? AnonymousClass7.INSTANCE : function7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str, String str2, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        Intrinsics.checkNotNullParameter(jsonObject, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$6, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass6 INSTANCE = new AnonymousClass6();

        AnonymousClass6() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$7, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass7 INSTANCE = new AnonymousClass7();

        AnonymousClass7() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final StateFlow<VoiceCallState> getState() {
        return this.state;
    }

    public final StateFlow<Float> getMicLevel() {
        return this.micLevel;
    }

    public final StateFlow<Float> getSpeakerLevel() {
        return this.speakerLevel;
    }

    public final StateFlow<VoiceCallTurn> getTurn() {
        return this.turn;
    }

    public final StateFlow<Boolean> getMuted() {
        return this.muted;
    }

    public final void hangup() {
        end(EndReason.Hangup);
    }

    public final void onActivity() {
        markActivity(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markActivity(boolean fromMika) {
        if (fromMika && this.idleWarned) {
            return;
        }
        if (!fromMika) {
            this.idleWarned = false;
        }
        this.lastActivityNanos = this.clockNanos.invoke().longValue();
    }

    public final void setMuted(boolean muted) {
        this._muted.setValue(Boolean.valueOf(muted));
        if (muted) {
            this._micLevel.setValue(Float.valueOf(0.0f));
        }
    }

    public final void onLocalReply() {
        this._turn.compareAndSet(VoiceCallTurn.Thinking, VoiceCallTurn.Listening);
    }

    public final void sendUserText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = StringsKt.trim((CharSequence) text).toString();
        if (string.length() != 0 && (this._state.getValue() instanceof VoiceCallState.Active)) {
            markActivity(false);
            this.onUserTranscript.invoke(string, true);
            this._turn.setValue(VoiceCallTurn.Thinking);
            this.requestGate.onUserTranscript(string);
            CallRealtimeSession callRealtimeSession = this.live;
            if (callRealtimeSession == null || !callRealtimeSession.sendUserText(string)) {
                this.requestGate.acceptTyped(string);
                this.onTypedText.invoke(string);
            }
        }
    }

    public final void end(EndReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (this.lock) {
            if (this.terminal) {
                if (this._state.getValue() instanceof VoiceCallState.Failed) {
                    this._state.setValue(endedFor(reason));
                }
                return;
            }
            this.terminal = true;
            this._state.setValue(endedFor(reason));
            Job job = this.runJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    public final Object awaitFinished(Continuation<? super Unit> continuation) {
        Job job;
        synchronized (this.lock) {
            job = this.runJob;
        }
        if (job != null) {
            Object objJoin = job.join(continuation);
            return objJoin == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJoin : Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, kotlinx.coroutines.Job] */
    public final void retry() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.IntRef intRef = new Ref.IntRef();
        synchronized (this.lock) {
            VoiceCallState value = this._state.getValue();
            VoiceCallState.Failed failed = value instanceof VoiceCallState.Failed ? (VoiceCallState.Failed) value : null;
            if (failed == null) {
                return;
            }
            if (this.terminal && !this.retryScheduled) {
                this.retryScheduled = true;
                objectRef.element = this.runJob;
                intRef.element = failed.getAttempt();
                Unit unit = Unit.INSTANCE;
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new VoiceCallSession$retry$job$1(objectRef, this, intRef, null), 3, null);
                synchronized (this.lock) {
                    this.runJob = jobLaunch$default;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    private final void startAttempt(int attempt) {
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new VoiceCallSession$startAttempt$job$1(this, attempt, null), 3, null);
        synchronized (this.lock) {
            this.runJob = jobLaunch$default;
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void fail(VoiceCallError error, int attempt) {
        synchronized (this.lock) {
            if (this.terminal) {
                return;
            }
            this.terminal = true;
            this._state.setValue(new VoiceCallState.Failed(error, attempt));
            Job job = this.runJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x01d3 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01dd A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0231 A[Catch: all -> 0x023a, TryCatch #9 {all -> 0x023a, blocks: (B:114:0x0226, B:116:0x0231, B:117:0x0236), top: B:187:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0267 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TRY_ENTER, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x026f A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x0277 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x027f A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02aa A[Catch: all -> 0x02b3, TryCatch #5 {all -> 0x02b3, blocks: (B:138:0x02a2, B:140:0x02aa, B:141:0x02af), top: B:185:0x02a2 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02d2 A[Catch: all -> 0x02dc, TryCatch #26 {all -> 0x02dc, blocks: (B:149:0x02ca, B:151:0x02d2, B:152:0x02d7), top: B:195:0x02ca }] */
    /* JADX WARN: Code duplicated, block: B:162:0x02f8 A[Catch: all -> 0x0302, TryCatch #15 {all -> 0x0302, blocks: (B:160:0x02f0, B:162:0x02f8, B:163:0x02fd), top: B:190:0x02f0 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x031a A[Catch: all -> 0x0323, TryCatch #2 {all -> 0x0323, blocks: (B:173:0x0312, B:175:0x031a, B:176:0x031f), top: B:183:0x0312 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TRY_LEAVE, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x014b A[Catch: all -> 0x0154, TryCatch #19 {all -> 0x0154, blocks: (B:82:0x0140, B:84:0x014b, B:85:0x0150), top: B:193:0x0140 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0180 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TRY_ENTER, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0188 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0190 A[Catch: all -> 0x009a, Exception -> 0x009e, VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, TryCatch #15 {VolcRealtimeException -> 0x00a1, VoiceCallFailure -> 0x00a5, CancellationException -> 0x00a9, Exception -> 0x009e, all -> 0x009a, blocks: (B:29:0x005a, B:109:0x01ea, B:32:0x0065, B:102:0x01cb, B:104:0x01d3, B:106:0x01dd, B:122:0x0267, B:123:0x026e, B:124:0x026f, B:125:0x0276, B:99:0x01b0, B:47:0x0095, B:78:0x012a, B:80:0x0132, B:91:0x0180, B:93:0x0188, B:95:0x0190, B:126:0x0277, B:127:0x027e, B:128:0x027f, B:129:0x0286), top: B:189:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x01af  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    public final Object runAttempt(final int i, Continuation<? super Unit> continuation) throws Throwable {
        C18671 c18671;
        Ref.ObjectRef objectRef;
        CallRealtimeSession callRealtimeSession;
        CallRealtimeSession callRealtimeSession2;
        CallRealtimeSession callRealtimeSession3;
        CallRealtimeSession callRealtimeSession4;
        Ref.ObjectRef objectRef2;
        Object obj;
        Object objInvoke;
        Ref.ObjectRef objectRef3;
        CallRealtimeSession callRealtimeSession5;
        T t;
        Ref.ObjectRef objectRef4;
        CallRealtimeSession callRealtimeSession6;
        if (continuation instanceof C18671) {
            c18671 = (C18671) continuation;
            if ((c18671.label & Integer.MIN_VALUE) != 0) {
                c18671.label -= Integer.MIN_VALUE;
            } else {
                c18671 = new C18671(continuation);
            }
        } else {
            c18671 = new C18671(continuation);
        }
        Object obj2 = c18671.result;
        Ref.ObjectRef coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c18671.label;
        Unit unit = null;
        try {
            try {
                if (r2 != 0) {
                    try {
                        if (r2 != 1) {
                            if (r2 == 2) {
                                i = c18671.I$0;
                                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) c18671.L$1;
                                Ref.ObjectRef objectRef6 = (Ref.ObjectRef) c18671.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    objectRef3 = objectRef5;
                                    objectRef2 = objectRef6;
                                    t = obj2;
                                    objectRef3.element = t;
                                    this._state.setValue(VoiceCallState.MicCheck.INSTANCE);
                                    startCaptureWithFallback();
                                    c18671.L$0 = objectRef2;
                                    c18671.L$1 = null;
                                    c18671.I$0 = i;
                                    c18671.label = 3;
                                    if (checkMic(c18671) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    if (this.audio.startPlayback()) {
                                        throw new VoiceCallFailure(VoiceCallError.Playback);
                                    }
                                    if (((CallRealtimeSession) objectRef2.element).setMuted(false)) {
                                        throw new VoiceCallFailure(VoiceCallError.Provider);
                                    }
                                    c18671.L$0 = objectRef2;
                                    c18671.I$0 = i;
                                    c18671.label = 4;
                                    if (playTone(c18671) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } catch (VolcRealtimeException e) {
                                    e = e;
                                    objectRef = objectRef6;
                                    fail(VoiceCallSessionKt.toVoiceCallError(e.getKind()), i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    Result.Companion companion = Result.INSTANCE;
                                    callRealtimeSession4 = (CallRealtimeSession) objectRef.element;
                                    if (callRealtimeSession4 != null) {
                                        callRealtimeSession4.close();
                                        unit = Unit.INSTANCE;
                                    }
                                    Result.m9749constructorimpl(unit);
                                } catch (VoiceCallFailure e2) {
                                    e = e2;
                                    objectRef = objectRef6;
                                    fail(e.getError(), i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    callRealtimeSession3 = (CallRealtimeSession) objectRef.element;
                                    if (callRealtimeSession3 != null) {
                                        callRealtimeSession3.close();
                                        unit = Unit.INSTANCE;
                                    }
                                    Result.m9749constructorimpl(unit);
                                } catch (CancellationException e3) {
                                    throw e3;
                                } catch (Exception unused) {
                                    objectRef = objectRef6;
                                    JobKt.ensureActive(c18671.getContext());
                                    fail(VoiceCallError.Provider, i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    Result.Companion companion3 = Result.INSTANCE;
                                    callRealtimeSession2 = (CallRealtimeSession) objectRef.element;
                                    if (callRealtimeSession2 != null) {
                                        callRealtimeSession2.close();
                                        unit = Unit.INSTANCE;
                                    }
                                    Result.m9749constructorimpl(unit);
                                } catch (Throwable th) {
                                    th = th;
                                    coroutine_suspended = objectRef6;
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    try {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        callRealtimeSession = (CallRealtimeSession) coroutine_suspended.element;
                                        if (callRealtimeSession != null) {
                                            callRealtimeSession.close();
                                            unit = Unit.INSTANCE;
                                        }
                                        Result.m9749constructorimpl(unit);
                                    } catch (Throwable th2) {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    this.audio.stopCapture();
                                    this.audio.stopPlayback();
                                    this.audio.abandonCallAudio();
                                    this._micLevel.setValue(Boxing.boxFloat(0.0f));
                                    this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                                    throw th;
                                }
                            } else if (r2 == 3) {
                                i = c18671.I$0;
                                objectRef2 = (Ref.ObjectRef) c18671.L$0;
                                ResultKt.throwOnFailure(obj2);
                                if (this.audio.startPlayback()) {
                                    throw new VoiceCallFailure(VoiceCallError.Playback);
                                }
                                if (((CallRealtimeSession) objectRef2.element).setMuted(false)) {
                                    throw new VoiceCallFailure(VoiceCallError.Provider);
                                }
                                c18671.L$0 = objectRef2;
                                c18671.I$0 = i;
                                c18671.label = 4;
                                if (playTone(c18671) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else if (r2 == 4) {
                                i = c18671.I$0;
                                objectRef2 = (Ref.ObjectRef) c18671.L$0;
                                ResultKt.throwOnFailure(obj2);
                            } else {
                                if (r2 != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                i = c18671.I$0;
                                objectRef = (Ref.ObjectRef) c18671.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj2);
                                    objectRef4 = objectRef;
                                } catch (VolcRealtimeException e4) {
                                    e = e4;
                                    fail(VoiceCallSessionKt.toVoiceCallError(e.getKind()), i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    try {
                                        Result.Companion companion6 = Result.INSTANCE;
                                        callRealtimeSession4 = (CallRealtimeSession) objectRef.element;
                                        if (callRealtimeSession4 != null) {
                                            callRealtimeSession4.close();
                                            unit = Unit.INSTANCE;
                                        }
                                        Result.m9749constructorimpl(unit);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Result.Companion companion7 = Result.INSTANCE;
                                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (VoiceCallFailure e5) {
                                    e = e5;
                                    fail(e.getError(), i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    try {
                                        Result.Companion companion8 = Result.INSTANCE;
                                        callRealtimeSession3 = (CallRealtimeSession) objectRef.element;
                                        if (callRealtimeSession3 != null) {
                                            callRealtimeSession3.close();
                                            unit = Unit.INSTANCE;
                                        }
                                        Result.m9749constructorimpl(unit);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        Result.Companion companion9 = Result.INSTANCE;
                                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (CancellationException e6) {
                                    throw e6;
                                } catch (Exception unused2) {
                                    JobKt.ensureActive(c18671.getContext());
                                    fail(VoiceCallError.Provider, i);
                                    this.audio.setOnFocusLost(null);
                                    this.live = null;
                                    try {
                                        Result.Companion companion10 = Result.INSTANCE;
                                        callRealtimeSession2 = (CallRealtimeSession) objectRef.element;
                                        if (callRealtimeSession2 != null) {
                                            callRealtimeSession2.close();
                                            unit = Unit.INSTANCE;
                                        }
                                        Result.m9749constructorimpl(unit);
                                    } catch (Throwable th5) {
                                        th = th5;
                                        Result.Companion companion11 = Result.INSTANCE;
                                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                            }
                            this.audio.stopCapture();
                            this.audio.stopPlayback();
                            this.audio.abandonCallAudio();
                            this._micLevel.setValue(Boxing.boxFloat(0.0f));
                            this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                            return Unit.INSTANCE;
                        }
                        i = c18671.I$0;
                        objectRef2 = (Ref.ObjectRef) c18671.L$0;
                        ResultKt.throwOnFailure(obj2);
                        obj = obj2;
                        if (!((Boolean) obj).booleanValue()) {
                            end(EndReason.Background);
                            Unit unit2 = Unit.INSTANCE;
                            this.audio.setOnFocusLost(null);
                            this.live = null;
                            try {
                                Result.Companion companion12 = Result.INSTANCE;
                                VoiceCallSession voiceCallSession = this;
                                callRealtimeSession5 = (CallRealtimeSession) objectRef2.element;
                                if (callRealtimeSession5 != null) {
                                    callRealtimeSession5.close();
                                    unit = Unit.INSTANCE;
                                }
                                Result.m9749constructorimpl(unit);
                            } catch (Throwable th6) {
                                Result.Companion companion13 = Result.INSTANCE;
                                Result.m9749constructorimpl(ResultKt.createFailure(th6));
                            }
                            this.audio.stopCapture();
                            this.audio.stopPlayback();
                            this.audio.abandonCallAudio();
                            this._micLevel.setValue(Boxing.boxFloat(0.0f));
                            this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                            return unit2;
                        }
                        if (!this.audio.isTelephonyBusy()) {
                            throw new VoiceCallFailure(VoiceCallError.Busy);
                        }
                        if (this.audio.requestCallAudio()) {
                            throw new VoiceCallFailure(VoiceCallError.AudioFocus);
                        }
                        this.audio.setOnFocusLost(new Function0() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceCallSession.runAttempt$lambda$12(this.f$0, i);
                            }
                        });
                        Function2<Integer, Continuation<? super CallRealtimeSession>, Object> function2 = this.connect;
                        Integer numBoxInt = Boxing.boxInt(i);
                        c18671.L$0 = objectRef2;
                        c18671.L$1 = objectRef2;
                        c18671.I$0 = i;
                        c18671.label = 2;
                        objInvoke = function2.invoke(numBoxInt, c18671);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef3 = objectRef2;
                        t = objInvoke;
                        objectRef3.element = t;
                        this._state.setValue(VoiceCallState.MicCheck.INSTANCE);
                        startCaptureWithFallback();
                        c18671.L$0 = objectRef2;
                        c18671.L$1 = null;
                        c18671.I$0 = i;
                        c18671.label = 3;
                        if (checkMic(c18671) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.audio.startPlayback()) {
                            throw new VoiceCallFailure(VoiceCallError.Playback);
                        }
                        if (((CallRealtimeSession) objectRef2.element).setMuted(false)) {
                            throw new VoiceCallFailure(VoiceCallError.Provider);
                        }
                        c18671.L$0 = objectRef2;
                        c18671.I$0 = i;
                        c18671.label = 4;
                        if (playTone(c18671) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Result.Companion companion14 = Result.INSTANCE;
                        VoiceCallSession voiceCallSession2 = this;
                        callRealtimeSession6 = (CallRealtimeSession) objectRef4.element;
                        if (callRealtimeSession6 != null) {
                            callRealtimeSession6.close();
                            unit = Unit.INSTANCE;
                        }
                        Result.m9749constructorimpl(unit);
                    } catch (Throwable th7) {
                        th = th7;
                        Result.Companion companion15 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    this.audio.setOnFocusLost(null);
                    this.live = null;
                    this.audio.stopCapture();
                    this.audio.stopPlayback();
                    this.audio.abandonCallAudio();
                    this._micLevel.setValue(Boxing.boxFloat(0.0f));
                    this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj2);
                Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                try {
                    synchronized (this.lock) {
                        this.retryScheduled = false;
                        if (this.terminal && !(this._state.getValue() instanceof VoiceCallState.Failed)) {
                            Unit unit3 = Unit.INSTANCE;
                            this.audio.setOnFocusLost(null);
                            this.live = null;
                            Result.Companion companion16 = Result.INSTANCE;
                            CallRealtimeSession callRealtimeSession7 = (CallRealtimeSession) objectRef7.element;
                            if (callRealtimeSession7 != null) {
                                callRealtimeSession7.close();
                                unit = Unit.INSTANCE;
                            }
                            Result.m9749constructorimpl(unit);
                            this.audio.stopCapture();
                            this.audio.stopPlayback();
                            this.audio.abandonCallAudio();
                            this._micLevel.setValue(Boxing.boxFloat(0.0f));
                            this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                            return unit3;
                        }
                        this.terminal = false;
                        Unit unit4 = Unit.INSTANCE;
                        this._state.setValue(VoiceCallState.Connecting.INSTANCE);
                        this._turn.setValue(VoiceCallTurn.Listening);
                        c18671.L$0 = objectRef7;
                        c18671.I$0 = i;
                        c18671.label = 1;
                        Object objAwaitResumed = awaitResumed(c18671);
                        if (objAwaitResumed == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef2 = objectRef7;
                        obj = objAwaitResumed;
                        if (!((Boolean) obj).booleanValue()) {
                            end(EndReason.Background);
                            Unit unit5 = Unit.INSTANCE;
                            this.audio.setOnFocusLost(null);
                            this.live = null;
                            Result.Companion companion17 = Result.INSTANCE;
                            VoiceCallSession voiceCallSession3 = this;
                            callRealtimeSession5 = (CallRealtimeSession) objectRef2.element;
                            if (callRealtimeSession5 != null) {
                                callRealtimeSession5.close();
                                unit = Unit.INSTANCE;
                            }
                            Result.m9749constructorimpl(unit);
                            this.audio.stopCapture();
                            this.audio.stopPlayback();
                            this.audio.abandonCallAudio();
                            this._micLevel.setValue(Boxing.boxFloat(0.0f));
                            this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                            return unit5;
                        }
                        if (!this.audio.isTelephonyBusy()) {
                            throw new VoiceCallFailure(VoiceCallError.Busy);
                        }
                        if (this.audio.requestCallAudio()) {
                            throw new VoiceCallFailure(VoiceCallError.AudioFocus);
                        }
                        this.audio.setOnFocusLost(new Function0() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VoiceCallSession.runAttempt$lambda$12(this.f$0, i);
                            }
                        });
                        Function2<Integer, Continuation<? super CallRealtimeSession>, Object> function3 = this.connect;
                        Integer numBoxInt2 = Boxing.boxInt(i);
                        c18671.L$0 = objectRef2;
                        c18671.L$1 = objectRef2;
                        c18671.I$0 = i;
                        c18671.label = 2;
                        objInvoke = function3.invoke(numBoxInt2, c18671);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef3 = objectRef2;
                        t = objInvoke;
                        objectRef3.element = t;
                        this._state.setValue(VoiceCallState.MicCheck.INSTANCE);
                        startCaptureWithFallback();
                        c18671.L$0 = objectRef2;
                        c18671.L$1 = null;
                        c18671.I$0 = i;
                        c18671.label = 3;
                        if (checkMic(c18671) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.audio.startPlayback()) {
                            throw new VoiceCallFailure(VoiceCallError.Playback);
                        }
                        if (((CallRealtimeSession) objectRef2.element).setMuted(false)) {
                            throw new VoiceCallFailure(VoiceCallError.Provider);
                        }
                        c18671.L$0 = objectRef2;
                        c18671.I$0 = i;
                        c18671.label = 4;
                        if (playTone(c18671) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } catch (VolcRealtimeException e7) {
                    objectRef = objectRef7;
                    e = e7;
                    fail(VoiceCallSessionKt.toVoiceCallError(e.getKind()), i);
                    this.audio.setOnFocusLost(null);
                    this.live = null;
                    Result.Companion companion18 = Result.INSTANCE;
                    callRealtimeSession4 = (CallRealtimeSession) objectRef.element;
                    if (callRealtimeSession4 != null) {
                        callRealtimeSession4.close();
                        unit = Unit.INSTANCE;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (VoiceCallFailure e8) {
                    objectRef = objectRef7;
                    e = e8;
                    fail(e.getError(), i);
                    this.audio.setOnFocusLost(null);
                    this.live = null;
                    Result.Companion companion19 = Result.INSTANCE;
                    callRealtimeSession3 = (CallRealtimeSession) objectRef.element;
                    if (callRealtimeSession3 != null) {
                        callRealtimeSession3.close();
                        unit = Unit.INSTANCE;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (CancellationException e9) {
                    throw e9;
                } catch (Exception unused3) {
                    objectRef = objectRef7;
                    JobKt.ensureActive(c18671.getContext());
                    fail(VoiceCallError.Provider, i);
                    this.audio.setOnFocusLost(null);
                    this.live = null;
                    Result.Companion companion110 = Result.INSTANCE;
                    callRealtimeSession2 = (CallRealtimeSession) objectRef.element;
                    if (callRealtimeSession2 != null) {
                        callRealtimeSession2.close();
                        unit = Unit.INSTANCE;
                    }
                    Result.m9749constructorimpl(unit);
                } catch (Throwable th8) {
                    th = th8;
                    coroutine_suspended = objectRef7;
                    this.audio.setOnFocusLost(null);
                    this.live = null;
                    Result.Companion companion20 = Result.INSTANCE;
                    callRealtimeSession = (CallRealtimeSession) coroutine_suspended.element;
                    if (callRealtimeSession != null) {
                        callRealtimeSession.close();
                        unit = Unit.INSTANCE;
                    }
                    Result.m9749constructorimpl(unit);
                    this.audio.stopCapture();
                    this.audio.stopPlayback();
                    this.audio.abandonCallAudio();
                    this._micLevel.setValue(Boxing.boxFloat(0.0f));
                    this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                    throw th;
                }
                greetOnce((CallRealtimeSession) objectRef2.element);
                this._state.setValue(new VoiceCallState.Active(this.nowMillis.invoke().longValue()));
                this.live = (CallRealtimeSession) objectRef2.element;
                CallRealtimeSession callRealtimeSession8 = (CallRealtimeSession) objectRef2.element;
                c18671.L$0 = objectRef2;
                c18671.I$0 = i;
                c18671.label = 5;
                if (runActive(callRealtimeSession8, c18671) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef4 = objectRef2;
                this.audio.setOnFocusLost(null);
                this.live = null;
                Result.Companion companion111 = Result.INSTANCE;
                VoiceCallSession voiceCallSession4 = this;
                callRealtimeSession6 = (CallRealtimeSession) objectRef4.element;
                if (callRealtimeSession6 != null) {
                    callRealtimeSession6.close();
                    unit = Unit.INSTANCE;
                }
                Result.m9749constructorimpl(unit);
                this.audio.stopCapture();
                this.audio.stopPlayback();
                this.audio.abandonCallAudio();
                this._micLevel.setValue(Boxing.boxFloat(0.0f));
                this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                return Unit.INSTANCE;
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (VolcRealtimeException e10) {
            e = e10;
            objectRef = r2;
        } catch (VoiceCallFailure e11) {
            e = e11;
            objectRef = r2;
        } catch (CancellationException e12) {
            throw e12;
        } catch (Exception unused4) {
            objectRef = r2;
        } catch (Throwable th10) {
            th = th10;
            coroutine_suspended = r2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runAttempt$lambda$12(VoiceCallSession voiceCallSession, int i) {
        voiceCallSession.fail(VoiceCallError.AudioFocus, i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitResumed(Continuation<? super Boolean> continuation) {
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
        Object objWithTimeoutOrNull = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            if (this.foregroundResumed.getValue().booleanValue()) {
                return Boxing.boxBoolean(true);
            }
            long j = this.resumedTimeoutMs;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass2, anonymousClass1);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$awaitResumed$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$awaitResumed$2", f = "VoiceCallSession.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoiceCallSession.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$awaitResumed$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceCallSession.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$awaitResumed$2$1", f = "VoiceCallSession.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.Z$0);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.first(VoiceCallSession.this.foregroundResumed, new AnonymousClass1(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(true);
        }
    }

    private final void startCaptureWithFallback() throws VoiceCallFailure {
        if (!this.audio.startCapture(7) && !this.audio.startCapture(1)) {
            throw new VoiceCallFailure(VoiceCallError.MicSilent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object checkMic(Continuation<? super Unit> continuation) throws VoiceCallFailure {
        C18601 c18601;
        if (continuation instanceof C18601) {
            c18601 = (C18601) continuation;
            if ((c18601.label & Integer.MIN_VALUE) != 0) {
                c18601.label -= Integer.MIN_VALUE;
            } else {
                c18601 = new C18601(continuation);
            }
        } else {
            c18601 = new C18601(continuation);
        }
        Object objWithTimeoutOrNull = c18601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18601.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
            long j = this.micCheckTimeoutMs;
            VoiceCallSession$checkMic$heard$1 voiceCallSession$checkMic$heard$1 = new VoiceCallSession$checkMic$heard$1(this, null);
            c18601.label = 1;
            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, voiceCallSession$checkMic$heard$1, c18601);
            if (objWithTimeoutOrNull == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithTimeoutOrNull);
        }
        short[] sArr = (short[]) objWithTimeoutOrNull;
        if (sArr == null) {
            throw new VoiceCallFailure(VoiceCallError.MicSilent);
        }
        this._micLevel.setValue(Boxing.boxFloat(levelOf(sArr)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object playTone(Continuation<? super Unit> continuation) throws VoiceCallFailure {
        C18611 c18611;
        if (continuation instanceof C18611) {
            c18611 = (C18611) continuation;
            if ((c18611.label & Integer.MIN_VALUE) != 0) {
                c18611.label -= Integer.MIN_VALUE;
            } else {
                c18611 = new C18611(continuation);
            }
        } else {
            c18611 = new C18611(continuation);
        }
        Object obj = c18611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18611.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                byte[] bArrConnectTonePcm$default = VoiceCallTone.connectTonePcm$default(VoiceCallTone.INSTANCE, 0, 1, null);
                VoiceCallAudio voiceCallAudio = this.audio;
                int length = bArrConnectTonePcm$default.length;
                c18611.label = 1;
                if (voiceCallAudio.writePlayback(bArrConnectTonePcm$default, length, c18611) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            JobKt.ensureActive(c18611.getContext());
            throw new VoiceCallFailure(VoiceCallError.Playback);
        }
    }

    private final void greetOnce(CallRealtimeSession realtime) throws VoiceCallFailure {
        if (this.greeted || StringsKt.isBlank(this.greeting)) {
            return;
        }
        if (!realtime.sendGreeting(this.greeting)) {
            throw new VoiceCallFailure(VoiceCallError.Provider);
        }
        this.echoWindow.append(this.greeting);
        this.greeted = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object runActive(CallRealtimeSession callRealtimeSession, Continuation<? super Unit> continuation) throws Throwable {
        C18651 c18651;
        CallPlaybackQueue callPlaybackQueue;
        if (continuation instanceof C18651) {
            c18651 = (C18651) continuation;
            if ((c18651.label & Integer.MIN_VALUE) != 0) {
                c18651.label -= Integer.MIN_VALUE;
            } else {
                c18651 = new C18651(continuation);
            }
        } else {
            c18651 = new C18651(continuation);
        }
        Object obj = c18651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18651.label;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            callPlaybackQueue = (CallPlaybackQueue) c18651.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                callPlaybackQueue.close();
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                callPlaybackQueue.close();
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        CallPlaybackQueue callPlaybackQueue2 = new CallPlaybackQueue(0, i2, null);
        try {
            C18662 c18662 = new C18662(callRealtimeSession, callPlaybackQueue2, null);
            c18651.L$0 = callPlaybackQueue2;
            c18651.label = 1;
            if (CoroutineScopeKt.coroutineScope(c18662, c18651) == coroutine_suspended) {
                return coroutine_suspended;
            }
            callPlaybackQueue = callPlaybackQueue2;
            callPlaybackQueue.close();
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            callPlaybackQueue = callPlaybackQueue2;
            callPlaybackQueue.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2", f = "VoiceCallSession.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
    static final class C18662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CallPlaybackQueue $queue;
        final /* synthetic */ CallRealtimeSession $realtime;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18662(CallRealtimeSession callRealtimeSession, CallPlaybackQueue callPlaybackQueue, Continuation<? super C18662> continuation) {
            super(2, continuation);
            this.$realtime = callRealtimeSession;
            this.$queue = callPlaybackQueue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18662 c18662 = VoiceCallSession.this.new C18662(this.$realtime, this.$queue, continuation);
            c18662.L$0 = obj;
            return c18662;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceCallSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$1", f = "VoiceCallSession.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CallPlaybackQueue $queue;
            int label;
            final /* synthetic */ VoiceCallSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(VoiceCallSession voiceCallSession, CallPlaybackQueue callPlaybackQueue, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallSession;
                this.$queue = callPlaybackQueue;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$queue, continuation);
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
                    if (this.this$0.writeLoop(this.$queue, this) == coroutine_suspended) {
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(VoiceCallSession.this, this.$queue, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C03192(VoiceCallSession.this, this.$realtime, null), 3, null);
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(VoiceCallSession.this, null), 3, null);
                Long l = VoiceCallSession.this.idleMs;
                if (l != null) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VoiceCallSession$runActive$2$4$1(VoiceCallSession.this, this.$realtime, l.longValue(), null), 3, null);
                }
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass5(VoiceCallSession.this, null), 3, null);
                this.label = 1;
                if (VoiceCallSession.this.readEvents(this.$realtime, this.$queue, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoiceCallSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$2", f = "VoiceCallSession.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
        static final class C03192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CallRealtimeSession $realtime;
            int label;
            final /* synthetic */ VoiceCallSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03192(VoiceCallSession voiceCallSession, CallRealtimeSession callRealtimeSession, Continuation<? super C03192> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallSession;
                this.$realtime = callRealtimeSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03192(this.this$0, this.$realtime, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.pumpMic(this.$realtime, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceCallSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$3", f = "VoiceCallSession.kt", i = {}, l = {342}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VoiceCallSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(VoiceCallSession voiceCallSession, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (this.this$0.watchSpeaking(this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$5, reason: invalid class name */
        /* JADX INFO: compiled from: VoiceCallSession.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voicecall.VoiceCallSession$runActive$2$5", f = "VoiceCallSession.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VoiceCallSession this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(VoiceCallSession voiceCallSession, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = voiceCallSession;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0034  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0027
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L28
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    kotlin.ResultKt.throwOnFailure(r6)
                L1a:
                    r6 = r5
                    kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                    r5.label = r2
                    r3 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r6)
                    if (r6 != r0) goto L28
                    return r0
                L28:
                    com.wangzan101.mika.voicecall.VoiceCallSession r6 = r5.this$0
                    com.wangzan101.mika.voicecall.VoiceCallAudio r6 = com.wangzan101.mika.voicecall.VoiceCallSession.access$getAudio$p(r6)
                    boolean r6 = r6.isTelephonyBusy()
                    if (r6 == 0) goto L1a
                    com.wangzan101.mika.voicecall.VoiceCallSession r5 = r5.this$0
                    com.wangzan101.mika.voicecall.EndReason r6 = com.wangzan101.mika.voicecall.EndReason.IncomingCall
                    r5.end(r6)
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession.C18662.AnonymousClass5.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0075 -> B:18:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x00ac
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object watchIdle(com.wangzan101.mika.calls.CallRealtimeSession r18, long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession.watchIdle(com.wangzan101.mika.calls.CallRealtimeSession, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readEvents(final CallRealtimeSession callRealtimeSession, final CallPlaybackQueue callPlaybackQueue, Continuation<? super Unit> continuation) throws VolcRealtimeException {
        C18631 c18631;
        if (continuation instanceof C18631) {
            c18631 = (C18631) continuation;
            if ((c18631.label & Integer.MIN_VALUE) != 0) {
                c18631.label -= Integer.MIN_VALUE;
            } else {
                c18631 = new C18631(continuation);
            }
        } else {
            c18631 = new C18631(continuation);
        }
        Object obj = c18631.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18631.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final StringBuilder sb = new StringBuilder();
            Flow<VolcRealtimeEvent> events = callRealtimeSession.getEvents();
            FlowCollector<? super VolcRealtimeEvent> flowCollector = new FlowCollector() { // from class: com.wangzan101.mika.voicecall.VoiceCallSession.readEvents.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                    return emit((VolcRealtimeEvent) obj2, (Continuation<? super Unit>) continuation2);
                }

                public final Object emit(VolcRealtimeEvent volcRealtimeEvent, Continuation<? super Unit> continuation2) throws VolcRealtimeException, VoiceCallFailure {
                    if (volcRealtimeEvent instanceof VolcRealtimeEvent.Audio) {
                        VoiceCallSession.this.markActivity(true);
                        if (callPlaybackQueue.offer(((VolcRealtimeEvent.Audio) volcRealtimeEvent).getPcm()) == null) {
                            throw new VoiceCallFailure(VoiceCallError.Playback);
                        }
                    } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserSpeaking.INSTANCE) || Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantInterrupted.INSTANCE)) {
                        if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserSpeaking.INSTANCE)) {
                            VoiceCallSession.this.markActivity(false);
                        }
                        if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserSpeaking.INSTANCE)) {
                            VoiceCallSession.this.requestGate.onUserTurnStart();
                        }
                        callPlaybackQueue.invalidate();
                        VoiceCallSession.this.audio.interruptPlayback();
                        VoiceCallSession.this._speakerLevel.setValue(Boxing.boxFloat(0.0f));
                        VoiceCallSession.readEvents$flushAssistantText(sb, VoiceCallSession.this, false);
                        VoiceCallSession.readEvents$listen(VoiceCallSession.this);
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.UserTranscript) {
                        VoiceCallSession.this.markActivity(false);
                        VolcRealtimeEvent.UserTranscript userTranscript = (VolcRealtimeEvent.UserTranscript) volcRealtimeEvent;
                        VoiceCallSession.this.onUserTranscript.invoke(userTranscript.getText(), Boxing.boxBoolean(userTranscript.isFinal()));
                        if (userTranscript.isFinal() && userTranscript.isCurrentTurn()) {
                            VoiceCallSession.this._turn.setValue(VoiceCallTurn.Thinking);
                        }
                        if (userTranscript.isFinal() && userTranscript.isCompleteFinal() && userTranscript.isCurrentTurn() && !userTranscript.getHasUnresolvedPriorTurn()) {
                            VoiceCallSession.this.requestGate.onUserTranscript(userTranscript.getText());
                        }
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.AssistantTranscript) {
                        VoiceCallSession.this.markActivity(true);
                        int length = 1024 - sb.length();
                        if (length > 0) {
                            sb.append(StringsKt.take(((VolcRealtimeEvent.AssistantTranscript) volcRealtimeEvent).getDelta(), length));
                            Function1 function1 = VoiceCallSession.this.onAssistantDraft;
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            function1.invoke(string);
                        }
                    } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.AssistantTextEnded.INSTANCE)) {
                        VoiceCallSession.readEvents$flushAssistantText(sb, VoiceCallSession.this, true);
                    } else if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE) || Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE)) {
                        VoiceCallSession.readEvents$listen(VoiceCallSession.this);
                    } else if (volcRealtimeEvent instanceof VolcRealtimeEvent.FunctionCall) {
                        VoiceCallSession.this.handleFunctionCall(callRealtimeSession, (VolcRealtimeEvent.FunctionCall) volcRealtimeEvent);
                    } else {
                        if (volcRealtimeEvent instanceof VolcRealtimeEvent.Failed) {
                            throw ((VolcRealtimeEvent.Failed) volcRealtimeEvent).getError();
                        }
                        if (Intrinsics.areEqual(volcRealtimeEvent, VolcRealtimeEvent.Closed.INSTANCE)) {
                            throw new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            c18631.label = 1;
            if (events.collect(flowCollector, c18631) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new VolcRealtimeException(VolcRealtimeException.Kind.NETWORK, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readEvents$flushAssistantText(StringBuilder sb, VoiceCallSession voiceCallSession, boolean z) {
        if (sb.length() == 0) {
            return;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringsKt.clear(sb);
        voiceCallSession.echoWindow.append(string);
        voiceCallSession.onAssistantTranscript.invoke(string, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readEvents$listen(VoiceCallSession voiceCallSession) {
        voiceCallSession._turn.setValue(VoiceCallTurn.Listening);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleFunctionCall(CallRealtimeSession realtime, VolcRealtimeEvent.FunctionCall event) {
        if (VolcRealtimeProtocol.INSTANCE.getDeskToolNames().contains(event.getName())) {
            JsonElement jsonElement = (JsonElement) event.getArguments().get("words");
            if (jsonElement == null) {
                this.onDeskCall.invoke(event.getCallId(), event.getName(), event.getArguments());
                return;
            }
            String content = null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            if (jsonPrimitive != null) {
                if (!jsonPrimitive.getIsString()) {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    content = jsonPrimitive.getContent();
                }
            }
            if (content == null) {
                content = "";
            }
            VoiceCallDecision voiceCallDecisionOffer = this.requestGate.offer(event.getCallId(), content);
            if (voiceCallDecisionOffer instanceof VoiceCallDecision.Accept) {
                this.onDeskCall.invoke(event.getCallId(), event.getName(), new JsonObject(MapsKt.plus(event.getArguments(), TuplesKt.to("words", JsonElementKt.JsonPrimitive(((VoiceCallDecision.Accept) voiceCallDecisionOffer).getText())))));
                return;
            }
            if (!Intrinsics.areEqual(voiceCallDecisionOffer, VoiceCallDecision.Reject.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            String callId = event.getCallId();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "rejected");
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, "words_not_verified");
            JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_NEXT, "Do not act on this. Only if the user says it again as a new utterance, call the tool once more with their words; the retry must use the new call_id.");
            Unit unit = Unit.INSTANCE;
            realtime.sendToolResult(callId, jsonObjectBuilder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:40:0x0136 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x0154 A[LOOP:0: B:28:0x00e3->B:47:0x0154, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:52:0x011a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0137 -> B:42:0x013d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:52:0x011a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object pumpMic(com.wangzan101.mika.calls.CallRealtimeSession r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession.pumpMic(com.wangzan101.mika.calls.CallRealtimeSession, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pumpMic$lambda$16(CallRealtimeSession callRealtimeSession, byte[] bArr) {
        return CallRealtimeSession.DefaultImpls.sendPcm16$default(callRealtimeSession, bArr, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[Catch: all -> 0x0039, CancellationException -> 0x003c, Exception -> 0x00c3, TRY_ENTER, TryCatch #3 {CancellationException -> 0x003c, Exception -> 0x00c3, blocks: (B:13:0x0035, B:36:0x0093, B:31:0x0078, B:33:0x007e), top: B:44:0x0035, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007e A[Catch: all -> 0x0039, CancellationException -> 0x003c, Exception -> 0x00c3, TryCatch #3 {CancellationException -> 0x003c, Exception -> 0x00c3, blocks: (B:13:0x0035, B:36:0x0093, B:31:0x0078, B:33:0x007e), top: B:44:0x0035, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.wangzan101.mika.calls.CallPlaybackQueue] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.wangzan101.mika.calls.CallPlaybackQueue$Block] */
    /* JADX WARN: Type inference failed for: r10v12, types: [com.wangzan101.mika.calls.CallPlaybackQueue$Block] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.wangzan101.mika.calls.CallPlaybackQueue, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.wangzan101.mika.calls.CallPlaybackQueue] */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.wangzan101.mika.calls.CallPlaybackQueue$Block] */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.wangzan101.mika.calls.CallPlaybackQueue$Block] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.wangzan101.mika.calls.CallPlaybackQueue] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.wangzan101.mika.calls.CallPlaybackQueue, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.wangzan101.mika.calls.CallPlaybackQueue] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x007c -> B:37:0x00bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0090 -> B:36:0x0093). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object writeLoop(com.wangzan101.mika.calls.CallPlaybackQueue r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession.writeLoop(com.wangzan101.mika.calls.CallPlaybackQueue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:18:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x004a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object watchSpeaking(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.wangzan101.mika.voicecall.VoiceCallSession.C18691
            if (r0 == 0) goto L14
            r0 = r9
            com.wangzan101.mika.voicecall.VoiceCallSession$watchSpeaking$1 r0 = (com.wangzan101.mika.voicecall.VoiceCallSession.C18691) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.wangzan101.mika.voicecall.VoiceCallSession$watchSpeaking$1 r0 = new com.wangzan101.mika.voicecall.VoiceCallSession$watchSpeaking$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L40
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
        L35:
            r0.label = r3
            r4 = 100
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r9 != r1) goto L40
            return r1
        L40:
            kotlinx.coroutines.flow.MutableStateFlow<com.wangzan101.mika.voicecall.VoiceCallTurn> r9 = r8._turn
            java.lang.Object r9 = r9.getValue()
            com.wangzan101.mika.voicecall.VoiceCallTurn r2 = com.wangzan101.mika.voicecall.VoiceCallTurn.Speaking
            if (r9 != r2) goto L35
            kotlin.jvm.functions.Function0<java.lang.Long> r9 = r8.clockNanos
            java.lang.Object r9 = r9.invoke()
            java.lang.Number r9 = (java.lang.Number) r9
            long r4 = r9.longValue()
            long r6 = r8.lastSpokeNanos
            long r4 = r4 - r6
            r6 = 700000000(0x29b92700, double:3.45845952E-315)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 < 0) goto L35
            kotlinx.coroutines.flow.MutableStateFlow<com.wangzan101.mika.voicecall.VoiceCallTurn> r9 = r8._turn
            com.wangzan101.mika.voicecall.VoiceCallTurn r2 = com.wangzan101.mika.voicecall.VoiceCallTurn.Listening
            r9.setValue(r2)
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Float> r9 = r8._speakerLevel
            r2 = 0
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            r9.setValue(r2)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voicecall.VoiceCallSession.watchSpeaking(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final float levelOf(short[] chunk) {
        if (chunk.length == 0) {
            return 0.0f;
        }
        double d = 0.0d;
        for (double d2 : chunk) {
            d += d2 * d2;
        }
        return (float) RangesKt.coerceIn(Math.sqrt(d / ((double) chunk.length)) / LEVEL_FULL_SCALE, 0.0d, 1.0d);
    }

    private final float levelOf(byte[] pcm, int byteCount) {
        int i = byteCount / 2;
        if (i <= 0) {
            return 0.0f;
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            double d2 = (short) ((pcm[i3 + 1] << 8) | (pcm[i3] & UByte.MAX_VALUE));
            d += d2 * d2;
        }
        return (float) RangesKt.coerceIn(Math.sqrt(d / ((double) i)) / LEVEL_FULL_SCALE, 0.0d, 1.0d);
    }

    private final VoiceCallState.Ended endedFor(EndReason reason) {
        Long l;
        int iCoerceAtLeast = 0;
        if (reason == EndReason.Idle && (l = this.idleMs) != null) {
            iCoerceAtLeast = RangesKt.coerceAtLeast((int) ((l.longValue() + 30000) / 60000), 1);
        }
        return new VoiceCallState.Ended(reason, iCoerceAtLeast);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/voicecall/VoiceCallSession$VoiceCallFailure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "Lcom/wangzan101/mika/voicecall/VoiceCallError;", "<init>", "(Lcom/wangzan101/mika/voicecall/VoiceCallError;)V", "getError", "()Lcom/wangzan101/mika/voicecall/VoiceCallError;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class VoiceCallFailure extends Exception {
        private final VoiceCallError error;

        public VoiceCallFailure(VoiceCallError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final VoiceCallError getError() {
            return this.error;
        }
    }
}
