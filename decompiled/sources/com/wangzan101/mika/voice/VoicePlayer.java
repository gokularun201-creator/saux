package com.wangzan101.mika.voice;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.model.StreamingTtsModel;
import com.wangzan101.mika.core.model.TtsAudioPart;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsRequest;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ContextKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoicePlayer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0002[\\B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0086@¢\u0006\u0002\u0010(J6\u0010\"\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020#00H\u0086@¢\u0006\u0002\u00101J>\u00102\u001a\u00020#2\u0006\u0010)\u001a\u00020*2\f\u00103\u001a\b\u0012\u0004\u0012\u00020,042\u0006\u0010-\u001a\u00020.2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020#00H\u0080@¢\u0006\u0004\b5\u00106J2\u00107\u001a\u00020#2\"\u00108\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020:\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0;\u0012\u0006\u0012\u0004\u0018\u00010\u000109H\u0082@¢\u0006\u0002\u0010<J<\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020:2\u0006\u0010)\u001a\u00020@2\f\u00103\u001a\b\u0012\u0004\u0012\u00020,042\f\u0010/\u001a\b\u0012\u0004\u0012\u00020#00H\u0082@¢\u0006\u0002\u0010AJ$\u0010B\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010)\u001a\u00020@2\f\u00103\u001a\b\u0012\u0004\u0012\u00020,04H\u0002J\u0018\u0010E\u001a\u00020#2\b\b\u0002\u0010F\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010GJ,\u0010H\u001a\u00020#2\u0006\u0010?\u001a\u00020:2\u0006\u0010I\u001a\u00020J2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020#00H\u0082@¢\u0006\u0002\u0010KJH\u0010L\u001a\u00020#2\u0006\u0010?\u001a\u00020:2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020#002\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010NH\u0082@¢\u0006\u0002\u0010OJ\u0006\u0010P\u001a\u00020#J\u000e\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020'J\u0018\u0010S\u001a\u00020.2\u0006\u0010?\u001a\u00020:2\u0006\u0010T\u001a\u00020\u000eH\u0002J\u001c\u0010S\u001a\u00020.2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020#0VH\u0002J\u0010\u0010X\u001a\u00020#2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010Y\u001a\u00020#2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010Z\u001a\u00020'2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\n \u001b*\u0004\u0018\u00010!0!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/voice/VoicePlayback;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "player", "Landroid/media/MediaPlayer;", "pcmTrack", "Lcom/wangzan101/mika/voice/PcmAudioTrack;", "pendingPlayback", "Lkotlinx/coroutines/Job;", "file", "Ljava/io/File;", "focus", "Landroid/media/AudioFocusRequest;", "tickets", "Lcom/wangzan101/mika/voice/PlaybackTickets;", "audioManager", "Landroid/media/AudioManager;", "kotlin.jvm.PlatformType", "getAudioManager", "()Landroid/media/AudioManager;", "audioManager$delegate", "Lkotlin/Lazy;", "attributes", "Landroid/media/AudioAttributes;", "play", "", "bytes", "", "mime", "", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/TtsModel;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "streaming", "", "onStarted", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/model/TtsModel;Lcom/wangzan101/mika/core/model/TtsRequest;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playRequests", "requests", "", "playRequests$app_release", "(Lcom/wangzan101/mika/core/model/TtsModel;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAndPlay", "block", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playStreams", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Fallback;", "ticket", "Lcom/wangzan101/mika/core/model/StreamingTtsModel;", "(JLcom/wangzan101/mika/core/model/StreamingTtsModel;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamRequests", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "drainPcm", "nextState", "(Lcom/wangzan101/mika/voice/VoicePlayback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playPcmChunk", "chunk", "Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", "(JLcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareFile", "completion", "Lkotlinx/coroutines/CompletableDeferred;", "(J[BLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CompletableDeferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "fail", "message", "requestFocus", "mp", "onFocusChange", "Lkotlin/Function1;", "", RunFacts.LEGACY_FINISH, "release", "extensionOf", "StreamEvent", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoicePlayer {

    @Deprecated
    public static final int PCM_LOOKAHEAD_CHUNKS = 24;

    @Deprecated
    public static final int SEGMENT_PAUSE_MS = 90;
    private final MutableStateFlow<VoicePlayback> _state;
    private final AudioAttributes attributes;

    /* JADX INFO: renamed from: audioManager$delegate, reason: from kotlin metadata */
    private final Lazy audioManager;
    private final Context context;
    private File file;
    private AudioFocusRequest focus;
    private PcmAudioTrack pcmTrack;
    private Job pendingPlayback;
    private MediaPlayer player;
    private final StateFlow<VoicePlayback> state;
    private final PlaybackTickets tickets;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$drainPcm$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer", f = "VoicePlayer.kt", i = {0, 0}, l = {188}, m = "drainPcm", n = {"nextState", AudioCapabilityKt.AUDIO}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoicePlayer.this.drainPcm(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$playPcmChunk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer", f = "VoicePlayer.kt", i = {0, 0}, l = {218}, m = "playPcmChunk", n = {"onStarted", "first"}, s = {"L$0", "I$0"})
    static final class C17991 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17991(Continuation<? super C17991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoicePlayer.this.playPcmChunk(0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$playStreams$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer", f = "VoicePlayer.kt", i = {0}, l = {130}, m = "playStreams", n = {"fallback"}, s = {"L$0"})
    static final class C18001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C18001(Continuation<? super C18001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoicePlayer.this.playStreams(0L, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$prepareFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer", f = "VoicePlayer.kt", i = {0, 0, 0, 0}, l = {240}, m = "prepareFile", n = {"onStarted", "completion", "f", "ticket"}, s = {"L$0", "L$1", "L$2", "J$0"})
    static final class C18021 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C18021(Continuation<? super C18021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoicePlayer.this.prepareFile(0L, null, null, null, null, this);
        }
    }

    public VoicePlayer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        MutableStateFlow<VoicePlayback> MutableStateFlow = StateFlowKt.MutableStateFlow(VoicePlayback.Idle.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.tickets = new PlaybackTickets();
        this.audioManager = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VoicePlayer.audioManager_delegate$lambda$0(this.f$0);
            }
        });
        this.attributes = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
    }

    public final StateFlow<VoicePlayback> getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioManager audioManager_delegate$lambda$0(VoicePlayer voicePlayer) {
        return (AudioManager) voicePlayer.context.getSystemService(AudioManager.class);
    }

    private final AudioManager getAudioManager() {
        return (AudioManager) this.audioManager.getValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$play$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "ticket", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$play$2", f = "VoicePlayer.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    static final class C17982 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ String $mime;
        /* synthetic */ long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17982(byte[] bArr, String str, Continuation<? super C17982> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
            this.$mime = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17982 c17982 = VoicePlayer.this.new C17982(this.$bytes, this.$mime, continuation);
            c17982.J$0 = ((Number) obj).longValue();
            return c17982;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((C17982) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.J$0;
                this.label = 1;
                if (VoicePlayer.prepareFile$default(VoicePlayer.this, j, this.$bytes, this.$mime, null, null, this, 24, null) == coroutine_suspended) {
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

    public final Object play(byte[] bArr, String str, Continuation<? super Unit> continuation) {
        Object objLoadAndPlay = loadAndPlay(new C17982(bArr, str, null), continuation);
        return objLoadAndPlay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadAndPlay : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object play$default(VoicePlayer voicePlayer, TtsModel ttsModel, TtsRequest ttsRequest, boolean z, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return voicePlayer.play(ttsModel, ttsRequest, z, function0, continuation);
    }

    public final Object play(TtsModel ttsModel, TtsRequest ttsRequest, boolean z, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        Object objPlayRequests$app_release = playRequests$app_release(ttsModel, CollectionsKt.listOf(ttsRequest), z, function0, continuation);
        return objPlayRequests$app_release == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPlayRequests$app_release : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object playRequests$app_release$default(VoicePlayer voicePlayer, TtsModel ttsModel, List list, boolean z, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return voicePlayer.playRequests$app_release(ttsModel, list, z, function0, continuation);
    }

    public final Object playRequests$app_release(TtsModel ttsModel, List<TtsRequest> list, boolean z, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        Object objLoadAndPlay = loadAndPlay(new VoicePlayer$playRequests$3(z, ttsModel, this, list, function0, null), continuation);
        return objLoadAndPlay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLoadAndPlay : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$loadAndPlay$2, reason: invalid class name */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$loadAndPlay$2", f = "VoicePlayer.kt", i = {0}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Long, Continuation<? super Unit>, Object> $block;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VoicePlayer.this.new AnonymousClass2(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0068  */
        /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: all -> 0x0014, TryCatch #1 {all -> 0x0014, blocks: (B:6:0x0010, B:30:0x0079, B:32:0x0081, B:35:0x008d, B:36:0x0095, B:39:0x009a, B:41:0x00a2, B:42:0x00ab), top: B:47:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x008b  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a2 A[Catch: all -> 0x0014, TryCatch #1 {all -> 0x0014, blocks: (B:6:0x0010, B:30:0x0079, B:32:0x0081, B:35:0x008d, B:36:0x0095, B:39:0x009a, B:41:0x00a2, B:42:0x00ab), top: B:47:0x0008 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Job job;
            Exception e;
            CancellationException e2;
            String message;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job = (Job) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (VoicePlayer.this.pendingPlayback == job) {
                            VoicePlayer.this.pendingPlayback = null;
                        }
                        return Unit.INSTANCE;
                    } catch (CancellationException e3) {
                        e2 = e3;
                        if (VoicePlayer.this.pendingPlayback == job) {
                            VoicePlayer.this.release(VoicePlayback.Idle.INSTANCE);
                        }
                        throw e2;
                    } catch (Exception e4) {
                        e = e4;
                        if (VoicePlayer.this.pendingPlayback == job) {
                            VoicePlayer voicePlayer = VoicePlayer.this;
                            message = e.getMessage();
                            if (message == null) {
                                message = "cannot play audio";
                            }
                            voicePlayer.release(new VoicePlayback.Error(message));
                        }
                        throw e;
                    }
                }
                ResultKt.throwOnFailure(obj);
                VoicePlayer.this.stop();
                long jBegin = VoicePlayer.this.tickets.begin();
                Job job2 = JobKt.getJob(getContext());
                VoicePlayer.this.pendingPlayback = job2;
                VoicePlayer.this._state.setValue(VoicePlayback.Loading.INSTANCE);
                try {
                    Function2<Long, Continuation<? super Unit>, Object> function2 = this.$block;
                    Long lBoxLong = Boxing.boxLong(jBegin);
                    this.L$0 = job2;
                    this.label = 1;
                    if (function2.invoke(lBoxLong, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    job = job2;
                    if (VoicePlayer.this.pendingPlayback == job) {
                        VoicePlayer.this.pendingPlayback = null;
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e5) {
                    job = job2;
                    e2 = e5;
                    if (VoicePlayer.this.pendingPlayback == job) {
                        VoicePlayer.this.release(VoicePlayback.Idle.INSTANCE);
                    }
                    throw e2;
                } catch (Exception e6) {
                    job = job2;
                    e = e6;
                    if (VoicePlayer.this.pendingPlayback == job) {
                        VoicePlayer voicePlayer2 = VoicePlayer.this;
                        message = e.getMessage();
                        if (message == null) {
                            message = "cannot play audio";
                        }
                        voicePlayer2.release(new VoicePlayback.Error(message));
                    }
                    throw e;
                } catch (Throwable th) {
                    coroutine_suspended = job2;
                    th = th;
                    if (VoicePlayer.this.pendingPlayback == coroutine_suspended) {
                        VoicePlayer.this.pendingPlayback = null;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadAndPlay(Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new AnonymousClass2(function2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "", "Pcm", "Fallback", "Failed", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Failed;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Fallback;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Pcm;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    interface StreamEvent {

        /* JADX INFO: compiled from: VoicePlayer.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Pcm;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "index", "", "part", "Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", "<init>", "(ILcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;)V", "getIndex", "()I", "getPart", "()Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Pcm implements StreamEvent {
            public static final int $stable = 8;
            private final int index;
            private final TtsAudioPart.Pcm part;

            public static /* synthetic */ Pcm copy$default(Pcm pcm, int i, TtsAudioPart.Pcm pcm2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = pcm.index;
                }
                if ((i2 & 2) != 0) {
                    pcm2 = pcm.part;
                }
                return pcm.copy(i, pcm2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getIndex() {
                return this.index;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TtsAudioPart.Pcm getPart() {
                return this.part;
            }

            public final Pcm copy(int index, TtsAudioPart.Pcm part) {
                Intrinsics.checkNotNullParameter(part, "part");
                return new Pcm(index, part);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Pcm)) {
                    return false;
                }
                Pcm pcm = (Pcm) other;
                return this.index == pcm.index && Intrinsics.areEqual(this.part, pcm.part);
            }

            public int hashCode() {
                return (Integer.hashCode(this.index) * 31) + this.part.hashCode();
            }

            public String toString() {
                return "Pcm(index=" + this.index + ", part=" + this.part + ")";
            }

            public Pcm(int i, TtsAudioPart.Pcm part) {
                Intrinsics.checkNotNullParameter(part, "part");
                this.index = i;
                this.part = part;
            }

            public final int getIndex() {
                return this.index;
            }

            public final TtsAudioPart.Pcm getPart() {
                return this.part;
            }
        }

        /* JADX INFO: compiled from: VoicePlayer.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Fallback;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "index", "", "response", "Lcom/wangzan101/mika/core/model/TtsResponse;", "<init>", "(ILcom/wangzan101/mika/core/model/TtsResponse;)V", "getIndex", "()I", "getResponse", "()Lcom/wangzan101/mika/core/model/TtsResponse;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Fallback implements StreamEvent {
            public static final int $stable = 8;
            private final int index;
            private final TtsResponse response;

            public static /* synthetic */ Fallback copy$default(Fallback fallback, int i, TtsResponse ttsResponse, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = fallback.index;
                }
                if ((i2 & 2) != 0) {
                    ttsResponse = fallback.response;
                }
                return fallback.copy(i, ttsResponse);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getIndex() {
                return this.index;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TtsResponse getResponse() {
                return this.response;
            }

            public final Fallback copy(int index, TtsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return new Fallback(index, response);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Fallback)) {
                    return false;
                }
                Fallback fallback = (Fallback) other;
                return this.index == fallback.index && Intrinsics.areEqual(this.response, fallback.response);
            }

            public int hashCode() {
                return (Integer.hashCode(this.index) * 31) + this.response.hashCode();
            }

            public String toString() {
                return "Fallback(index=" + this.index + ", response=" + this.response + ")";
            }

            public Fallback(int i, TtsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.index = i;
                this.response = response;
            }

            public final int getIndex() {
                return this.index;
            }

            public final TtsResponse getResponse() {
                return this.response;
            }
        }

        /* JADX INFO: compiled from: VoicePlayer.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00060\u0003j\u0002`\u0004HÆ\u0003J\u0017\u0010\n\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent$Failed;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getError", "()Ljava/lang/Exception;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements StreamEvent {
            public static final int $stable = 8;
            private final Exception error;

            public static /* synthetic */ Failed copy$default(Failed failed, Exception exc, int i, Object obj) {
                if ((i & 1) != 0) {
                    exc = failed.error;
                }
                return failed.copy(exc);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Exception getError() {
                return this.error;
            }

            public final Failed copy(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public String toString() {
                return "Failed(error=" + this.error + ")";
            }

            public Failed(Exception error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final Exception getError() {
                return this.error;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object playStreams(long j, StreamingTtsModel streamingTtsModel, List<TtsRequest> list, Function0<Unit> function0, Continuation<? super StreamEvent.Fallback> continuation) {
        C18001 c18001;
        Ref.ObjectRef objectRef;
        if (continuation instanceof C18001) {
            c18001 = (C18001) continuation;
            if ((c18001.label & Integer.MIN_VALUE) != 0) {
                c18001.label -= Integer.MIN_VALUE;
            } else {
                c18001 = new C18001(continuation);
            }
        } else {
            c18001 = new C18001(continuation);
        }
        C18001 c18002 = c18001;
        Object obj = c18002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18002.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = -1;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            Flow<StreamEvent> flowStreamRequests = streamRequests(streamingTtsModel, list);
            C18012 c18012 = new C18012(intRef, j, objectRef2, function0);
            c18002.L$0 = objectRef2;
            c18002.label = 1;
            if (flowStreamRequests.collect(c18012, c18002) == coroutine_suspended) {
                return coroutine_suspended;
            }
            objectRef = objectRef2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) c18002.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return objectRef.element;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$playStreams$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18012<T> implements FlowCollector {
        final /* synthetic */ Ref.ObjectRef<StreamEvent.Fallback> $fallback;
        final /* synthetic */ Function0<Unit> $onStarted;
        final /* synthetic */ Ref.IntRef $playingIndex;
        final /* synthetic */ long $ticket;

        C18012(Ref.IntRef intRef, long j, Ref.ObjectRef<StreamEvent.Fallback> objectRef, Function0<Unit> function0) {
            this.$playingIndex = intRef;
            this.$ticket = j;
            this.$fallback = objectRef;
            this.$onStarted = function0;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00ca A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [T, com.wangzan101.mika.voice.VoicePlayer$StreamEvent, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v1, types: [com.wangzan101.mika.voice.VoicePlayer$StreamEvent, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r11v15 */
        /* JADX WARN: Type inference failed for: r11v16 */
        /* JADX WARN: Type inference failed for: r11v17 */
        /* JADX WARN: Type inference failed for: r11v18 */
        /* JADX WARN: Type inference failed for: r11v19 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v20 */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v22 */
        /* JADX WARN: Type inference failed for: r11v23 */
        /* JADX WARN: Type inference failed for: r11v24 */
        /* JADX WARN: Type inference failed for: r11v5 */
        public final Object emit(StreamEvent streamEvent, Continuation<? super Unit> continuation) throws Exception {
            VoicePlayer$playStreams$2$emit$1 voicePlayer$playStreams$2$emit$1;
            TtsAudioPart.Pcm part;
            final ?? r11;
            TtsAudioPart.Pcm pcm;
            VoicePlayer voicePlayer;
            long j;
            Function0 function0;
            ?? r12;
            ?? r13;
            if (continuation instanceof VoicePlayer$playStreams$2$emit$1) {
                voicePlayer$playStreams$2$emit$1 = (VoicePlayer$playStreams$2$emit$1) continuation;
                if ((voicePlayer$playStreams$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                    voicePlayer$playStreams$2$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    voicePlayer$playStreams$2$emit$1 = new VoicePlayer$playStreams$2$emit$1(this, continuation);
                }
            } else {
                voicePlayer$playStreams$2$emit$1 = new VoicePlayer$playStreams$2$emit$1(this, continuation);
            }
            VoicePlayer$playStreams$2$emit$1 voicePlayer$playStreams$2$emit$2 = voicePlayer$playStreams$2$emit$1;
            Object obj = voicePlayer$playStreams$2$emit$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = voicePlayer$playStreams$2$emit$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (streamEvent instanceof StreamEvent.Pcm) {
                    StreamEvent.Pcm pcm2 = (StreamEvent.Pcm) streamEvent;
                    part = pcm2.getPart();
                    PcmAudioTrack pcmAudioTrack = VoicePlayer.this.pcmTrack;
                    r11 = streamEvent;
                    r11 = streamEvent;
                    if (pcm2.getIndex() != this.$playingIndex.element && pcmAudioTrack != null) {
                        if (pcmAudioTrack.getSampleRate() == part.getSampleRate() && pcmAudioTrack.getChannels() == part.getChannels()) {
                            voicePlayer$playStreams$2$emit$2.L$0 = streamEvent;
                            voicePlayer$playStreams$2$emit$2.L$1 = part;
                            voicePlayer$playStreams$2$emit$2.label = 1;
                            r11 = streamEvent;
                            if (pcmAudioTrack.writeSilence(90, voicePlayer$playStreams$2$emit$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            VoicePlayer voicePlayer2 = VoicePlayer.this;
                            VoicePlayback.Loading loading = VoicePlayback.Loading.INSTANCE;
                            voicePlayer$playStreams$2$emit$2.L$0 = streamEvent;
                            voicePlayer$playStreams$2$emit$2.L$1 = part;
                            voicePlayer$playStreams$2$emit$2.label = 2;
                            r11 = streamEvent;
                            if (voicePlayer2.drainPcm(loading, voicePlayer$playStreams$2$emit$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                    pcm = part;
                    voicePlayer = VoicePlayer.this;
                    j = this.$ticket;
                    final Function0<Unit> function1 = this.$onStarted;
                    function0 = new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$playStreams$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VoicePlayer.C18012.emit$lambda$0(r11, function1);
                        }
                    };
                    voicePlayer$playStreams$2$emit$2.L$0 = r11;
                    voicePlayer$playStreams$2$emit$2.L$1 = null;
                    voicePlayer$playStreams$2$emit$2.label = 3;
                    r12 = r11;
                    if (voicePlayer.playPcmChunk(j, pcm, function0, voicePlayer$playStreams$2$emit$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (!(streamEvent instanceof StreamEvent.Fallback)) {
                        if (streamEvent instanceof StreamEvent.Failed) {
                            PcmAudioTrack pcmAudioTrack2 = VoicePlayer.this.pcmTrack;
                            r13 = streamEvent;
                            if (pcmAudioTrack2 != null) {
                                voicePlayer$playStreams$2$emit$2.L$0 = streamEvent;
                                voicePlayer$playStreams$2$emit$2.label = 4;
                                r13 = streamEvent;
                                if (pcmAudioTrack2.drain(voicePlayer$playStreams$2$emit$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            throw ((StreamEvent.Failed) r13).getError();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    this.$fallback.element = streamEvent;
                }
                return Unit.INSTANCE;
            }
            if (i == 1 || i == 2) {
                TtsAudioPart.Pcm pcm3 = (TtsAudioPart.Pcm) voicePlayer$playStreams$2$emit$2.L$1;
                StreamEvent streamEvent2 = (StreamEvent) voicePlayer$playStreams$2$emit$2.L$0;
                ResultKt.throwOnFailure(obj);
                part = pcm3;
                r11 = (T) streamEvent2;
                pcm = part;
                voicePlayer = VoicePlayer.this;
                j = this.$ticket;
                final Function0 function2 = this.$onStarted;
                function0 = new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$playStreams$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VoicePlayer.C18012.emit$lambda$0(r11, function2);
                    }
                };
                voicePlayer$playStreams$2$emit$2.L$0 = r11;
                voicePlayer$playStreams$2$emit$2.L$1 = null;
                voicePlayer$playStreams$2$emit$2.label = 3;
                r12 = r11;
                if (voicePlayer.playPcmChunk(j, pcm, function0, voicePlayer$playStreams$2$emit$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    StreamEvent streamEvent3 = (StreamEvent) voicePlayer$playStreams$2$emit$2.L$0;
                    ResultKt.throwOnFailure(obj);
                    r13 = (T) streamEvent3;
                    throw ((StreamEvent.Failed) r13).getError();
                }
                StreamEvent streamEvent4 = (StreamEvent) voicePlayer$playStreams$2$emit$2.L$0;
                ResultKt.throwOnFailure(obj);
                r12 = streamEvent4;
            }
            this.$playingIndex.element = ((StreamEvent.Pcm) r12).getIndex();
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((StreamEvent) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit emit$lambda$0(StreamEvent streamEvent, Function0 function0) {
            if (((StreamEvent.Pcm) streamEvent).getIndex() == 0) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$streamRequests$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$streamRequests$1", f = "VoicePlayer.kt", i = {0, 0, 0, 0}, l = {160, 176}, m = "invokeSuspend", n = {"$this$flow", "complete", "receivedPcm", "index"}, s = {"L$0", "L$2", "L$3", "I$1"})
    static final class C18031 extends SuspendLambda implements Function2<FlowCollector<? super StreamEvent>, Continuation<? super Unit>, Object> {
        final /* synthetic */ StreamingTtsModel $model;
        final /* synthetic */ List<TtsRequest> $requests;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18031(List<TtsRequest> list, StreamingTtsModel streamingTtsModel, Continuation<? super C18031> continuation) {
            super(2, continuation);
            this.$requests = list;
            this.$model = streamingTtsModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18031 c18031 = new C18031(this.$requests, this.$model, continuation);
            c18031.L$0 = obj;
            return c18031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super StreamEvent> flowCollector, Continuation<? super Unit> continuation) {
            return ((C18031) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x004e  */
        /* JADX WARN: Code duplicated, block: B:16:0x0084 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x008d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:24:0x009e  */
        /* JADX WARN: Code duplicated, block: B:26:0x00b7 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0082 -> B:10:0x0032). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x004e
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L35
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb8
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                int r1 = r11.I$1
                int r4 = r11.I$0
                java.lang.Object r5 = r11.L$3
                kotlin.jvm.internal.Ref$BooleanRef r5 = (kotlin.jvm.internal.Ref.BooleanRef) r5
                java.lang.Object r6 = r11.L$2
                kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
                java.lang.Object r7 = r11.L$1
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                kotlin.ResultKt.throwOnFailure(r12)
            L32:
                r12 = r1
                r1 = r4
                goto L85
            L35:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r12 = (kotlinx.coroutines.flow.FlowCollector) r12
                java.util.List<com.wangzan101.mika.core.model.TtsRequest> r1 = r11.$requests
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
                r4 = 0
                r8 = r12
                r7 = r1
                r1 = r4
            L48:
                boolean r12 = r7.hasNext()
                if (r12 == 0) goto Lbb
                int r4 = r1 + 1
                java.lang.Object r12 = r7.next()
                com.wangzan101.mika.core.model.TtsRequest r12 = (com.wangzan101.mika.core.model.TtsRequest) r12
                kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
                r6.<init>()
                kotlin.jvm.internal.Ref$BooleanRef r5 = new kotlin.jvm.internal.Ref$BooleanRef
                r5.<init>()
                com.wangzan101.mika.core.model.StreamingTtsModel r9 = r11.$model
                kotlinx.coroutines.flow.Flow r12 = r9.streamAudio(r12)
                com.wangzan101.mika.voice.VoicePlayer$streamRequests$1$1 r9 = new com.wangzan101.mika.voice.VoicePlayer$streamRequests$1$1
                r9.<init>(r6, r8, r1, r5)
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                r10 = r11
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r11.L$0 = r8
                r11.L$1 = r7
                r11.L$2 = r6
                r11.L$3 = r5
                r11.I$0 = r4
                r11.I$1 = r1
                r11.label = r3
                java.lang.Object r12 = r12.collect(r9, r10)
                if (r12 != r0) goto L32
                return r0
            L85:
                T r4 = r6.element
                com.wangzan101.mika.core.model.TtsResponse r4 = (com.wangzan101.mika.core.model.TtsResponse) r4
                boolean r5 = r5.element
                if (r5 != 0) goto L9c
                if (r4 == 0) goto L90
                goto L9c
            L90:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "empty audio stream"
                java.lang.String r12 = r12.toString()
                r11.<init>(r12)
                throw r11
            L9c:
                if (r4 == 0) goto L48
                com.wangzan101.mika.voice.VoicePlayer$StreamEvent$Fallback r1 = new com.wangzan101.mika.voice.VoicePlayer$StreamEvent$Fallback
                r1.<init>(r12, r4)
                r12 = r11
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r3 = 0
                r11.L$0 = r3
                r11.L$1 = r3
                r11.L$2 = r3
                r11.L$3 = r3
                r11.label = r2
                java.lang.Object r11 = r8.emit(r1, r12)
                if (r11 != r0) goto Lb8
                return r0
            Lb8:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            Lbb:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.VoicePlayer.C18031.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$streamRequests$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VoicePlayer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02911<T> implements FlowCollector {
            final /* synthetic */ FlowCollector<StreamEvent> $$this$flow;
            final /* synthetic */ Ref.ObjectRef<TtsResponse> $complete;
            final /* synthetic */ int $index;
            final /* synthetic */ Ref.BooleanRef $receivedPcm;

            /* JADX WARN: Multi-variable type inference failed */
            C02911(Ref.ObjectRef<TtsResponse> objectRef, FlowCollector<? super StreamEvent> flowCollector, int i, Ref.BooleanRef booleanRef) {
                this.$complete = objectRef;
                this.$$this$flow = flowCollector;
                this.$index = i;
                this.$receivedPcm = booleanRef;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object emit(TtsAudioPart ttsAudioPart, Continuation<? super Unit> continuation) {
                VoicePlayer$streamRequests$1$1$emit$1 voicePlayer$streamRequests$1$1$emit$1;
                if (continuation instanceof VoicePlayer$streamRequests$1$1$emit$1) {
                    voicePlayer$streamRequests$1$1$emit$1 = (VoicePlayer$streamRequests$1$1$emit$1) continuation;
                    if ((voicePlayer$streamRequests$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        voicePlayer$streamRequests$1$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        voicePlayer$streamRequests$1$1$emit$1 = new VoicePlayer$streamRequests$1$1$emit$1(this, continuation);
                    }
                } else {
                    voicePlayer$streamRequests$1$1$emit$1 = new VoicePlayer$streamRequests$1$1$emit$1(this, continuation);
                }
                Object obj = voicePlayer$streamRequests$1$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = voicePlayer$streamRequests$1$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$complete.element != null) {
                        throw new IllegalStateException("unexpected audio after a complete response".toString());
                    }
                    if (ttsAudioPart instanceof TtsAudioPart.Pcm) {
                        FlowCollector<StreamEvent> flowCollector = this.$$this$flow;
                        StreamEvent.Pcm pcm = new StreamEvent.Pcm(this.$index, (TtsAudioPart.Pcm) ttsAudioPart);
                        voicePlayer$streamRequests$1$1$emit$1.label = 1;
                        if (flowCollector.emit(pcm, voicePlayer$streamRequests$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (!(ttsAudioPart instanceof TtsAudioPart.Complete)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (this.$receivedPcm.element) {
                            throw new IllegalStateException("unexpected complete audio after PCM".toString());
                        }
                        this.$complete.element = (T) ((TtsAudioPart.Complete) ttsAudioPart).getResponse();
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$receivedPcm.element = true;
                return Unit.INSTANCE;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((TtsAudioPart) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    private final Flow<StreamEvent> streamRequests(StreamingTtsModel model, List<TtsRequest> requests) {
        return FlowKt__ContextKt.buffer$default(FlowKt.m11289catch(FlowKt.flow(new C18031(requests, model, null)), new C18042(null)), 24, null, 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$streamRequests$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/voice/VoicePlayer$StreamEvent;", "error", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$streamRequests$2", f = "VoicePlayer.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class C18042 extends SuspendLambda implements Function3<FlowCollector<? super StreamEvent>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C18042(Continuation<? super C18042> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super StreamEvent> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C18042 c18042 = new C18042(continuation);
            c18042.L$0 = flowCollector;
            c18042.L$1 = th;
            return c18042.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                if ((th instanceof CancellationException) || !(th instanceof Exception)) {
                    throw th;
                }
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(new StreamEvent.Failed((Exception) th), this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object drainPcm(VoicePlayback voicePlayback, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        VoicePlayback voicePlayback2;
        PcmAudioTrack pcmAudioTrack;
        Object objM9749constructorimpl;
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
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PcmAudioTrack pcmAudioTrack2 = this.pcmTrack;
            if (pcmAudioTrack2 == null) {
                return Unit.INSTANCE;
            }
            anonymousClass1.L$0 = voicePlayback;
            anonymousClass1.L$1 = pcmAudioTrack2;
            anonymousClass1.label = 1;
            if (pcmAudioTrack2.drain(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            voicePlayback2 = voicePlayback;
            pcmAudioTrack = pcmAudioTrack2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pcmAudioTrack = (PcmAudioTrack) anonymousClass1.L$1;
            voicePlayback2 = (VoicePlayback) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.pcmTrack = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            VoicePlayer voicePlayer = this;
            pcmAudioTrack.close();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        AudioFocusRequest audioFocusRequest = this.focus;
        if (audioFocusRequest != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                VoicePlayer voicePlayer2 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(getAudioManager().abandonAudioFocusRequest(audioFocusRequest)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.focus = null;
        this._state.setValue(voicePlayback2);
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object drainPcm$default(VoicePlayer voicePlayer, VoicePlayback voicePlayback, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            voicePlayback = VoicePlayback.Idle.INSTANCE;
        }
        return voicePlayer.drainPcm(voicePlayback, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object playPcmChunk(final long j, TtsAudioPart.Pcm pcm, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        C17991 c17991;
        int i;
        if (continuation instanceof C17991) {
            c17991 = (C17991) continuation;
            if ((c17991.label & Integer.MIN_VALUE) != 0) {
                c17991.label -= Integer.MIN_VALUE;
            } else {
                c17991 = new C17991(continuation);
            }
        } else {
            c17991 = new C17991(continuation);
        }
        Object obj = c17991.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c17991.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            final PcmAudioTrack pcmAudioTrack = this.pcmTrack;
            int i3 = pcmAudioTrack == null ? 1 : 0;
            if (pcmAudioTrack == null) {
                AudioAttributes attributes = this.attributes;
                Intrinsics.checkNotNullExpressionValue(attributes, "attributes");
                pcmAudioTrack = new PcmAudioTrack(attributes, pcm.getSampleRate(), pcm.getChannels());
                this.pcmTrack = pcmAudioTrack;
                if (!requestFocus(new Function1() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VoicePlayer.playPcmChunk$lambda$8$lambda$6(this.f$0, pcmAudioTrack, j, ((Integer) obj2).intValue());
                    }
                })) {
                    throw new IllegalStateException("audio focus is not available".toString());
                }
                pcmAudioTrack.resume();
            }
            if (pcmAudioTrack.getSampleRate() != pcm.getSampleRate() || pcmAudioTrack.getChannels() != pcm.getChannels()) {
                throw new IllegalStateException("PCM format changed during playback".toString());
            }
            byte[] bytes = pcm.getBytes();
            c17991.L$0 = function0;
            c17991.I$0 = i3;
            c17991.label = 1;
            if (pcmAudioTrack.write(bytes, c17991) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c17991.I$0;
            function0 = (Function0) c17991.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (i != 0) {
            this._state.setValue(VoicePlayback.Playing.INSTANCE);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit playPcmChunk$lambda$8$lambda$6(VoicePlayer voicePlayer, PcmAudioTrack pcmAudioTrack, long j, int i) {
        if (voicePlayer.pcmTrack == pcmAudioTrack && voicePlayer.tickets.owns(j)) {
            if (i == -3) {
                pcmAudioTrack.setVolume(0.2f);
            } else if (i == -2) {
                pcmAudioTrack.pause();
            } else if (i == -1) {
                voicePlayer.stop();
            } else if (i == 1) {
                pcmAudioTrack.setVolume(1.0f);
                pcmAudioTrack.resume();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba A[Catch: all -> 0x003f, Exception -> 0x0103, CancellationException -> 0x0105, TRY_LEAVE, TryCatch #10 {all -> 0x003f, blocks: (B:12:0x0037, B:31:0x00b2, B:33:0x00ba, B:38:0x00c4, B:57:0x0116, B:59:0x011e, B:62:0x0128, B:71:0x013b, B:73:0x0143, B:74:0x014a), top: B:84:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[Catch: all -> 0x003f, Exception -> 0x0103, CancellationException -> 0x0105, TRY_ENTER, TRY_LEAVE, TryCatch #10 {all -> 0x003f, blocks: (B:12:0x0037, B:31:0x00b2, B:33:0x00ba, B:38:0x00c4, B:57:0x0116, B:59:0x011e, B:62:0x0128, B:71:0x013b, B:73:0x0143, B:74:0x014a), top: B:84:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff A[PHI: r5
  0x00ff: PHI (r5v7 java.io.File) = (r5v6 java.io.File), (r5v8 java.io.File) binds: [B:64:0x0132, B:40:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x011e A[Catch: all -> 0x003f, TryCatch #10 {all -> 0x003f, blocks: (B:12:0x0037, B:31:0x00b2, B:33:0x00ba, B:38:0x00c4, B:57:0x0116, B:59:0x011e, B:62:0x0128, B:71:0x013b, B:73:0x0143, B:74:0x014a), top: B:84:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143 A[Catch: all -> 0x003f, TryCatch #10 {all -> 0x003f, blocks: (B:12:0x0037, B:31:0x00b2, B:33:0x00ba, B:38:0x00c4, B:57:0x0116, B:59:0x011e, B:62:0x0128, B:71:0x013b, B:73:0x0143, B:74:0x014a), top: B:84:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final Object prepareFile(long j, byte[] bArr, String str, Function0<Unit> function0, CompletableDeferred<VoicePlayback> completableDeferred, Continuation<? super Unit> continuation) throws Throwable {
        C18021 c18021;
        final long j2;
        final CompletableDeferred<VoicePlayback> completableDeferred2;
        File file;
        Function0<Unit> function1;
        String message;
        if (continuation instanceof C18021) {
            c18021 = (C18021) continuation;
            if ((c18021.label & Integer.MIN_VALUE) != 0) {
                c18021.label -= Integer.MIN_VALUE;
            } else {
                c18021 = new C18021(continuation);
            }
        } else {
            c18021 = new C18021(continuation);
        }
        Object obj = c18021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c18021.label;
        File file2 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                File file3 = new File(this.context.getCacheDir(), "voice");
                File file4 = new File(file3, "tts-" + System.nanoTime() + "." + extensionOf(str));
                try {
                    try {
                        try {
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(file3, file4, bArr, null);
                            function1 = function0;
                            c18021.L$0 = function1;
                            completableDeferred2 = completableDeferred;
                            try {
                                c18021.L$1 = completableDeferred2;
                                c18021.L$2 = file4;
                                j2 = j;
                                try {
                                    c18021.J$0 = j2;
                                    c18021.label = 1;
                                    if (BuildersKt.withContext(io2, anonymousClass3, c18021) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    file = file4;
                                    if (!this.tickets.owns(j2)) {
                                        Unit unit = Unit.INSTANCE;
                                        if (this.file != file) {
                                            file.delete();
                                        }
                                        return unit;
                                    }
                                    this.file = file;
                                    MediaPlayer mediaPlayer = new MediaPlayer();
                                    mediaPlayer.setAudioAttributes(this.attributes);
                                    mediaPlayer.setDataSource(file.getAbsolutePath());
                                    final long j3 = j2;
                                    final Function0<Unit> function2 = function1;
                                    final CompletableDeferred<VoicePlayback> completableDeferred3 = completableDeferred2;
                                    mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda5
                                        @Override // android.media.MediaPlayer.OnPreparedListener
                                        public final void onPrepared(MediaPlayer mediaPlayer2) {
                                            VoicePlayer.prepareFile$lambda$14$lambda$11(this.f$0, j3, function2, completableDeferred3, mediaPlayer2);
                                        }
                                    });
                                    mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda6
                                        @Override // android.media.MediaPlayer.OnCompletionListener
                                        public final void onCompletion(MediaPlayer mediaPlayer2) {
                                            VoicePlayer.prepareFile$lambda$14$lambda$12(this.f$0, j2, completableDeferred2, mediaPlayer2);
                                        }
                                    });
                                    mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda7
                                        @Override // android.media.MediaPlayer.OnErrorListener
                                        public final boolean onError(MediaPlayer mediaPlayer2, int i2, int i3) {
                                            return VoicePlayer.prepareFile$lambda$14$lambda$13(this.f$0, j2, completableDeferred2, mediaPlayer2, i2, i3);
                                        }
                                    });
                                    this.player = mediaPlayer;
                                    mediaPlayer.prepareAsync();
                                    if (this.file != file) {
                                        file.delete();
                                    }
                                } catch (CancellationException e) {
                                    e = e;
                                    if (this.tickets.owns(j2)) {
                                        release(VoicePlayback.Idle.INSTANCE);
                                    }
                                    throw e;
                                } catch (Exception e2) {
                                    e = e2;
                                    file = file4;
                                    if (this.tickets.owns(j2)) {
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "cannot play audio";
                                        }
                                        prepareFile$finishSegment(this, completableDeferred2, new VoicePlayback.Error(message));
                                    }
                                    if (this.file != file) {
                                        file.delete();
                                    }
                                    return Unit.INSTANCE;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                j2 = j;
                            }
                        } catch (CancellationException e4) {
                            e = e4;
                            j2 = j;
                        }
                    } catch (Throwable th) {
                        th = th;
                        file2 = file4;
                        if (this.file != file2) {
                            file2.delete();
                        }
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                    j2 = j;
                    completableDeferred2 = completableDeferred;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j4 = c18021.J$0;
                file = (File) c18021.L$2;
                CompletableDeferred<VoicePlayback> completableDeferred4 = (CompletableDeferred) c18021.L$1;
                Function0<Unit> function3 = (Function0) c18021.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    function1 = function3;
                    j2 = j4;
                    completableDeferred2 = completableDeferred4;
                    try {
                        if (!this.tickets.owns(j2)) {
                            Unit unit2 = Unit.INSTANCE;
                            if (this.file != file) {
                                file.delete();
                            }
                            return unit2;
                        }
                        this.file = file;
                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                        mediaPlayer2.setAudioAttributes(this.attributes);
                        mediaPlayer2.setDataSource(file.getAbsolutePath());
                        final long j5 = j2;
                        final Function0 function4 = function1;
                        final CompletableDeferred completableDeferred5 = completableDeferred2;
                        mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda5
                            @Override // android.media.MediaPlayer.OnPreparedListener
                            public final void onPrepared(MediaPlayer mediaPlayer3) {
                                VoicePlayer.prepareFile$lambda$14$lambda$11(this.f$0, j5, function4, completableDeferred5, mediaPlayer3);
                            }
                        });
                        mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda6
                            @Override // android.media.MediaPlayer.OnCompletionListener
                            public final void onCompletion(MediaPlayer mediaPlayer3) {
                                VoicePlayer.prepareFile$lambda$14$lambda$12(this.f$0, j2, completableDeferred2, mediaPlayer3);
                            }
                        });
                        mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda7
                            @Override // android.media.MediaPlayer.OnErrorListener
                            public final boolean onError(MediaPlayer mediaPlayer3, int i2, int i3) {
                                return VoicePlayer.prepareFile$lambda$14$lambda$13(this.f$0, j2, completableDeferred2, mediaPlayer3, i2, i3);
                            }
                        });
                        this.player = mediaPlayer2;
                        mediaPlayer2.prepareAsync();
                        if (this.file != file) {
                            file.delete();
                        }
                    } catch (CancellationException e6) {
                        e = e6;
                        if (this.tickets.owns(j2)) {
                            release(VoicePlayback.Idle.INSTANCE);
                        }
                        throw e;
                    } catch (Exception e7) {
                        e = e7;
                        if (this.tickets.owns(j2)) {
                            message = e.getMessage();
                            if (message == null) {
                                message = "cannot play audio";
                            }
                            prepareFile$finishSegment(this, completableDeferred2, new VoicePlayback.Error(message));
                        }
                        if (this.file != file) {
                        }
                        return Unit.INSTANCE;
                    }
                } catch (CancellationException e8) {
                    e = e8;
                    j2 = j4;
                    if (this.tickets.owns(j2)) {
                        release(VoicePlayback.Idle.INSTANCE);
                    }
                    throw e;
                } catch (Exception e9) {
                    e = e9;
                    j2 = j4;
                    completableDeferred2 = completableDeferred4;
                    if (this.tickets.owns(j2)) {
                        message = e.getMessage();
                        if (message == null) {
                            message = "cannot play audio";
                        }
                        prepareFile$finishSegment(this, completableDeferred2, new VoicePlayback.Error(message));
                    }
                    if (this.file != file) {
                        file.delete();
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object prepareFile$default(VoicePlayer voicePlayer, long j, byte[] bArr, String str, Function0 function0, CompletableDeferred completableDeferred, Continuation continuation, int i, Object obj) {
        return voicePlayer.prepareFile(j, bArr, str, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? null : completableDeferred, continuation);
    }

    private static final void prepareFile$finishSegment(VoicePlayer voicePlayer, CompletableDeferred<VoicePlayback> completableDeferred, VoicePlayback voicePlayback) {
        voicePlayer.release((completableDeferred == null || !Intrinsics.areEqual(voicePlayback, VoicePlayback.Idle.INSTANCE)) ? voicePlayback : VoicePlayback.Loading.INSTANCE);
        if (completableDeferred != null) {
            completableDeferred.complete(voicePlayback);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.VoicePlayer$prepareFile$3, reason: invalid class name */
    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.VoicePlayer$prepareFile$3", f = "VoicePlayer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ File $dir;
        final /* synthetic */ File $f;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(File file, File file2, byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$dir = file;
            this.$f = file2;
            this.$bytes = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$dir, this.$f, this.$bytes, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$dir.mkdirs();
            FilesKt.writeBytes(this.$f, this.$bytes);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareFile$lambda$14$lambda$11(VoicePlayer voicePlayer, long j, Function0 function0, CompletableDeferred completableDeferred, MediaPlayer mediaPlayer) {
        if (voicePlayer.tickets.owns(j) && voicePlayer.player == mediaPlayer) {
            Intrinsics.checkNotNull(mediaPlayer);
            if (voicePlayer.requestFocus(j, mediaPlayer)) {
                voicePlayer._state.setValue(VoicePlayback.Playing.INSTANCE);
                function0.invoke();
                mediaPlayer.start();
                return;
            }
            prepareFile$finishSegment(voicePlayer, completableDeferred, new VoicePlayback.Error("audio focus is not available"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareFile$lambda$14$lambda$12(VoicePlayer voicePlayer, long j, CompletableDeferred completableDeferred, MediaPlayer mediaPlayer) {
        if (voicePlayer.tickets.owns(j) && voicePlayer.player == mediaPlayer) {
            prepareFile$finishSegment(voicePlayer, completableDeferred, VoicePlayback.Idle.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepareFile$lambda$14$lambda$13(VoicePlayer voicePlayer, long j, CompletableDeferred completableDeferred, MediaPlayer mediaPlayer, int i, int i2) {
        if (!voicePlayer.tickets.owns(j) || voicePlayer.player != mediaPlayer) {
            return true;
        }
        prepareFile$finishSegment(voicePlayer, completableDeferred, new VoicePlayback.Error("player error " + i + "/" + i2));
        return true;
    }

    public final void stop() {
        finish(VoicePlayback.Idle.INSTANCE);
    }

    public final void fail(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        finish(new VoicePlayback.Error(message));
    }

    private final boolean requestFocus(final long ticket, final MediaPlayer mp) {
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(3).setAudioAttributes(this.attributes).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda2
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                VoicePlayer.requestFocus$lambda$16(this.f$0, ticket, mp, i);
            }
        }).build();
        this.focus = audioFocusRequestBuild;
        return getAudioManager().requestAudioFocus(audioFocusRequestBuild) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocus$lambda$16(VoicePlayer voicePlayer, long j, MediaPlayer mediaPlayer, int i) {
        if (voicePlayer.tickets.owns(j) && voicePlayer.player == mediaPlayer) {
            if (i == -3) {
                mediaPlayer.setVolume(0.2f, 0.2f);
                return;
            }
            if (i == -2 || i == -1) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                }
            } else {
                if (i != 1) {
                    return;
                }
                mediaPlayer.setVolume(1.0f, 1.0f);
                if (mediaPlayer.isPlaying()) {
                    return;
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    mediaPlayer.start();
                    Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    private final boolean requestFocus(final Function1<? super Integer, Unit> onFocusChange) {
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(3).setAudioAttributes(this.attributes).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.wangzan101.mika.voice.VoicePlayer$$ExternalSyntheticLambda3
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                VoicePlayer.requestFocus$lambda$17(onFocusChange, i);
            }
        }).build();
        this.focus = audioFocusRequestBuild;
        return getAudioManager().requestAudioFocus(audioFocusRequestBuild) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocus$lambda$17(Function1 function1, int i) {
        function1.invoke(Integer.valueOf(i));
    }

    private final void finish(VoicePlayback state) {
        Job job = this.pendingPlayback;
        this.pendingPlayback = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        release(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void release(VoicePlayback state) {
        Object objM9749constructorimpl;
        Unit unit;
        Unit unit2;
        this.tickets.invalidate();
        MediaPlayer mediaPlayer = this.player;
        this.player = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            VoicePlayer voicePlayer = this;
            if (mediaPlayer != null) {
                mediaPlayer.release();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m9749constructorimpl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            VoicePlayer voicePlayer2 = this;
            PcmAudioTrack pcmAudioTrack = this.pcmTrack;
            if (pcmAudioTrack != null) {
                pcmAudioTrack.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m9749constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        this.pcmTrack = null;
        AudioFocusRequest audioFocusRequest = this.focus;
        if (audioFocusRequest != null) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                VoicePlayer voicePlayer3 = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(getAudioManager().abandonAudioFocusRequest(audioFocusRequest)));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.focus = null;
        File file = this.file;
        if (file != null) {
            file.delete();
        }
        this.file = null;
        this._state.setValue(state);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r3.equals("mpeg") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r3.equals("mp3") == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String extensionOf(java.lang.String r4) {
        /*
            r3 = this;
            r3 = 47
            java.lang.String r0 = ""
            java.lang.String r3 = kotlin.text.StringsKt.substringAfter(r4, r3, r0)
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.String r4 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            int r4 = r3.hashCode()
            java.lang.String r0 = "ogg"
            java.lang.String r1 = "mp3"
            java.lang.String r2 = "wav"
            switch(r4) {
                case 96323: goto L59;
                case 108272: goto L50;
                case 109967: goto L49;
                case 117484: goto L45;
                case 3145576: goto L3c;
                case 3358085: goto L33;
                case 3418175: goto L2a;
                case 112280599: goto L23;
                default: goto L22;
            }
        L22:
            goto L61
        L23:
            java.lang.String r4 = "x-wav"
            r3.equals(r4)
            goto L61
        L2a:
            java.lang.String r4 = "opus"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L62
            goto L61
        L33:
            java.lang.String r4 = "mpeg"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L57
            goto L61
        L3c:
            java.lang.String r0 = "flac"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
            goto L61
        L45:
            r3.equals(r2)
            goto L61
        L49:
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
            goto L61
        L50:
            boolean r3 = r3.equals(r1)
            if (r3 != 0) goto L57
            goto L61
        L57:
            r0 = r1
            goto L62
        L59:
            java.lang.String r0 = "aac"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L62
        L61:
            r0 = r2
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.VoicePlayer.extensionOf(java.lang.String):java.lang.String");
    }

    /* JADX INFO: compiled from: VoicePlayer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/VoicePlayer$Companion;", "", "<init>", "()V", "PCM_LOOKAHEAD_CHUNKS", "", "SEGMENT_PAUSE_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
