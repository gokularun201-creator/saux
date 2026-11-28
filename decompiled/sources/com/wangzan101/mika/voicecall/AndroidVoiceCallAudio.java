package com.wangzan101.mika.voicecall;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import com.wangzan101.mika.voice.PcmRecorder;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: VoiceCallAudio.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010(\u001a\u00020\u000bH\u0016J\b\u0010)\u001a\u00020\u000bH\u0016J\b\u0010*\u001a\u00020\u0019H\u0016J\u0010\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u0019H\u0016J\b\u0010/\u001a\u00020\u000bH\u0016J\u001e\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020-H\u0096@¢\u0006\u0002\u00104J\b\u00105\u001a\u00020\u0019H\u0016J\b\u00106\u001a\u00020\u0019H\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wangzan101/mika/voicecall/AndroidVoiceCallAudio;", "Lcom/wangzan101/mika/voicecall/VoiceCallAudio;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/media/AudioManager;", "kotlin.jvm.PlatformType", "_micSilenced", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "micSilenced", "Lkotlinx/coroutines/flow/StateFlow;", "getMicSilenced", "()Lkotlinx/coroutines/flow/StateFlow;", "noCapture", "Lkotlinx/coroutines/channels/Channel;", "", "captureChunks", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getCaptureChunks", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "onFocusLost", "Lkotlin/Function0;", "", "getOnFocusLost", "()Lkotlin/jvm/functions/Function0;", "setOnFocusLost", "(Lkotlin/jvm/functions/Function0;)V", "recorder", "Lcom/wangzan101/mika/voice/PcmRecorder;", "track", "Landroid/media/AudioTrack;", "focusRequest", "Landroid/media/AudioFocusRequest;", "silencedScope", "Lkotlinx/coroutines/CoroutineScope;", "silencedJob", "Lkotlinx/coroutines/Job;", "isTelephonyBusy", "requestCallAudio", "abandonCallAudio", "startCapture", "inputSource", "", "stopCapture", "startPlayback", "writePlayback", "pcm", "", "byteCount", "([BILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interruptPlayback", "stopPlayback", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidVoiceCallAudio implements VoiceCallAudio {

    @Deprecated
    public static final int WRITE_BUFFER_BYTES = 1920;
    private final MutableStateFlow<Boolean> _micSilenced;
    private AudioFocusRequest focusRequest;
    private final AudioManager manager;
    private final StateFlow<Boolean> micSilenced;
    private final Channel<short[]> noCapture;
    private volatile Function0<Unit> onFocusLost;
    private PcmRecorder recorder;
    private Job silencedJob;
    private final CoroutineScope silencedScope;
    private AudioTrack track;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.AndroidVoiceCallAudio$writePlayback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCallAudio.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.AndroidVoiceCallAudio", f = "VoiceCallAudio.kt", i = {0, 0, 0, 0}, l = {175}, m = "writePlayback", n = {"pcm", "output", "byteCount", "written"}, s = {"L$0", "L$1", "I$0", "I$1"})
    static final class C18591 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18591(Continuation<? super C18591> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidVoiceCallAudio.this.writePlayback(null, 0, this);
        }
    }

    public AndroidVoiceCallAudio(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = (AudioManager) context.getApplicationContext().getSystemService(AudioManager.class);
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this._micSilenced = MutableStateFlow;
        this.micSilenced = MutableStateFlow;
        Channel<short[]> channelChannel$default = ChannelKt.Channel$default(0, null, null, 6, null);
        SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
        this.noCapture = channelChannel$default;
        this.silencedScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public StateFlow<Boolean> getMicSilenced() {
        return this.micSilenced;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public ReceiveChannel<short[]> getCaptureChunks() {
        ReceiveChannel<short[]> chunks;
        PcmRecorder pcmRecorder = this.recorder;
        return (pcmRecorder == null || (chunks = pcmRecorder.getChunks()) == null) ? this.noCapture : chunks;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public Function0<Unit> getOnFocusLost() {
        return this.onFocusLost;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public void setOnFocusLost(Function0<Unit> function0) {
        this.onFocusLost = function0;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public boolean isTelephonyBusy() {
        int mode = this.manager.getMode();
        return mode == 2 || mode == 1;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public boolean requestCallAudio() {
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.wangzan101.mika.voicecall.AndroidVoiceCallAudio$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                AndroidVoiceCallAudio.requestCallAudio$lambda$1(this.f$0, i);
            }
        }).build();
        if (this.manager.requestAudioFocus(audioFocusRequestBuild) != 1) {
            return false;
        }
        this.focusRequest = audioFocusRequestBuild;
        this.manager.setMode(3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestCallAudio$lambda$1(AndroidVoiceCallAudio androidVoiceCallAudio, int i) {
        Function0<Unit> onFocusLost;
        if ((i == -2 || i == -1) && (onFocusLost = androidVoiceCallAudio.getOnFocusLost()) != null) {
            onFocusLost.invoke();
        }
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public void abandonCallAudio() {
        AudioFocusRequest audioFocusRequest = this.focusRequest;
        if (audioFocusRequest != null) {
            this.manager.abandonAudioFocusRequest(audioFocusRequest);
        }
        this.focusRequest = null;
        this.manager.setMode(0);
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public boolean startCapture(int inputSource) {
        PcmRecorder pcmRecorder = new PcmRecorder(0, true, true, inputSource, 20, 1, null);
        if (!pcmRecorder.start()) {
            return false;
        }
        this.recorder = pcmRecorder;
        this._micSilenced.setValue(false);
        this.silencedJob = BuildersKt__Builders_commonKt.launch$default(this.silencedScope, null, null, new AnonymousClass1(pcmRecorder, this, null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voicecall.AndroidVoiceCallAudio$startCapture$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCallAudio.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voicecall.AndroidVoiceCallAudio$startCapture$1", f = "VoiceCallAudio.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PcmRecorder $next;
        int label;
        final /* synthetic */ AndroidVoiceCallAudio this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PcmRecorder pcmRecorder, AndroidVoiceCallAudio androidVoiceCallAudio, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$next = pcmRecorder;
            this.this$0 = androidVoiceCallAudio;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$next, this.this$0, continuation);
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
                StateFlow<Boolean> silenced = this.$next.getSilenced();
                final AndroidVoiceCallAudio androidVoiceCallAudio = this.this$0;
                this.label = 1;
                if (silenced.collect(new FlowCollector() { // from class: com.wangzan101.mika.voicecall.AndroidVoiceCallAudio.startCapture.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        androidVoiceCallAudio._micSilenced.setValue(Boxing.boxBoolean(z));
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
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public void stopCapture() {
        Job job = this.silencedJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.silencedJob = null;
        PcmRecorder pcmRecorder = this.recorder;
        if (pcmRecorder != null) {
            pcmRecorder.cancel();
        }
        this.recorder = null;
        this._micSilenced.setValue(false);
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public boolean startPlayback() {
        int minBufferSize = AudioTrack.getMinBufferSize(24000, 4, 2);
        if (minBufferSize <= 0) {
            return false;
        }
        try {
            AudioTrack audioTrack = new AudioTrack(new AudioAttributes.Builder().setUsage(2).setContentType(1).build(), new AudioFormat.Builder().setSampleRate(24000).setEncoding(2).setChannelMask(4).build(), Math.max(minBufferSize, WRITE_BUFFER_BYTES), 1, 0);
            if (audioTrack.getState() != 1) {
                audioTrack.release();
                return false;
            }
            try {
                audioTrack.play();
                this.track = audioTrack;
                return true;
            } catch (IllegalStateException unused) {
                audioTrack.release();
                return false;
            }
        } catch (IllegalArgumentException unused2) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public Object writePlayback(byte[] bArr, int i, Continuation<? super Unit> continuation) throws IOException {
        C18591 c18591;
        AudioTrack audioTrack;
        int i2;
        if (continuation instanceof C18591) {
            c18591 = (C18591) continuation;
            if ((c18591.label & Integer.MIN_VALUE) != 0) {
                c18591.label -= Integer.MIN_VALUE;
            } else {
                c18591 = new C18591(continuation);
            }
        } else {
            c18591 = new C18591(continuation);
        }
        Object obj = c18591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c18591.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            AudioTrack audioTrack2 = this.track;
            if (audioTrack2 == null) {
                throw new IOException("Voice call playback is not started");
            }
            audioTrack = audioTrack2;
            i2 = 0;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c18591.I$1;
            int i4 = c18591.I$0;
            AudioTrack audioTrack3 = (AudioTrack) c18591.L$1;
            byte[] bArr2 = (byte[]) c18591.L$0;
            ResultKt.throwOnFailure(obj);
            audioTrack = audioTrack3;
            i = i4;
            bArr = bArr2;
        }
        while (i2 < i) {
            JobKt.ensureActive(c18591.get$context());
            int iWrite = audioTrack.write(bArr, i2, i - i2, 1);
            if (iWrite == 0) {
                c18591.L$0 = bArr;
                c18591.L$1 = audioTrack;
                c18591.I$0 = i;
                c18591.I$1 = i2;
                c18591.label = 1;
                if (DelayKt.delay(2L, c18591) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (1 > iWrite || iWrite > Integer.MAX_VALUE) {
                    throw new IOException("Voice call playback write failed (" + iWrite + ")");
                }
                i2 += iWrite;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public void interruptPlayback() {
        AudioTrack audioTrack = this.track;
        if (audioTrack == null) {
            return;
        }
        try {
            audioTrack.pause();
            audioTrack.flush();
            audioTrack.play();
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.wangzan101.mika.voicecall.VoiceCallAudio
    public void stopPlayback() {
        AudioTrack audioTrack = this.track;
        if (audioTrack != null) {
            try {
                audioTrack.pause();
                audioTrack.flush();
            } catch (IllegalStateException unused) {
            }
            audioTrack.release();
        }
        this.track = null;
    }

    /* JADX INFO: compiled from: VoiceCallAudio.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/voicecall/AndroidVoiceCallAudio$Companion;", "", "<init>", "()V", "WRITE_BUFFER_BYTES", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
