package com.wangzan101.mika.calls.briefing;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import com.wangzan101.mika.calls.CallPlaybackQueue;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\b\u0001\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JL\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020%0\u000e2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0097@¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u0010H\u0016J\u000e\u0010/\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020\u00102\f\u00102\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0010\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u000fH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/AndroidVoiceBriefingAudio;", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingAudio;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Landroid/media/AudioManager;", "kotlin.jvm.PlatformType", "stopped", "Ljava/util/concurrent/atomic/AtomicBoolean;", "audioFailed", "abandoningFocus", "failureCallback", "Lkotlin/Function1;", "", "", "lock", "", "recorder", "Landroid/media/AudioRecord;", "player", "Landroid/media/AudioTrack;", "echo", "Landroid/media/audiofx/AcousticEchoCanceler;", "focus", "Landroid/media/AudioFocusRequest;", "recordingJob", "Lkotlinx/coroutines/Job;", "playbackJob", "playbackQueue", "Lcom/wangzan101/mika/calls/CallPlaybackQueue;", RootControl.KEY_START, "scope", "Lkotlinx/coroutines/CoroutineScope;", "mayUseAudio", "Lkotlin/Function0;", "", "send", "", "onFailure", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "pcm", "interrupt", "", "stopImmediately", AppAfterTask.CLOSE, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkGate", "gate", "failAudio", "message", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidVoiceBriefingAudio implements VoiceBriefingAudio {

    @Deprecated
    public static final int CHUNK_BYTES = 640;

    @Deprecated
    public static final int INPUT_RATE = 16000;

    @Deprecated
    public static final int OUTPUT_RATE = 24000;
    private final AtomicBoolean abandoningFocus;
    private final AtomicBoolean audioFailed;
    private AcousticEchoCanceler echo;
    private volatile Function1<? super String, Unit> failureCallback;
    private AudioFocusRequest focus;
    private final Object lock;
    private final AudioManager manager;
    private Job playbackJob;
    private final CallPlaybackQueue playbackQueue;
    private AudioTrack player;
    private AudioRecord recorder;
    private Job recordingJob;
    private final AtomicBoolean stopped;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio", f = "AndroidVoiceBriefingAudio.kt", i = {}, l = {206, 207, 208}, m = AppAfterTask.CLOSE, n = {}, s = {})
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
            return AndroidVoiceBriefingAudio.this.close(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio", f = "AndroidVoiceBriefingAudio.kt", i = {0, 0, 0}, l = {51}, m = RootControl.KEY_START, n = {"scope", "mayUseAudio", "send"}, s = {"L$0", "L$1", "L$2"})
    static final class C08701 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08701(Continuation<? super C08701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidVoiceBriefingAudio.this.start(null, null, null, null, this);
        }
    }

    public AndroidVoiceBriefingAudio(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.manager = (AudioManager) context.getSystemService(AudioManager.class);
        this.stopped = new AtomicBoolean(false);
        this.audioFailed = new AtomicBoolean(false);
        this.abandoningFocus = new AtomicBoolean(false);
        this.lock = new Object();
        this.playbackQueue = new CallPlaybackQueue(AndroidVoiceBriefingAudioKt.VOICE_BRIEFING_MAX_PENDING_BYTES);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingAudio
    public Object start(CoroutineScope coroutineScope, Function0<Boolean> function0, Function1<? super byte[], Boolean> function1, Function1<? super String, Unit> function2, Continuation<? super Unit> continuation) {
        C08701 c08701;
        Function1<? super byte[], Boolean> function3;
        CoroutineScope coroutineScope2;
        Function0<Boolean> function4 = function0;
        if (continuation instanceof C08701) {
            c08701 = (C08701) continuation;
            if ((c08701.label & Integer.MIN_VALUE) != 0) {
                c08701.label -= Integer.MIN_VALUE;
            } else {
                c08701 = new C08701(continuation);
            }
        } else {
            c08701 = new C08701(continuation);
        }
        Object obj = c08701.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08701.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.failureCallback = function2;
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C08712 c08712 = new C08712(function4, null);
            c08701.L$0 = coroutineScope;
            c08701.L$1 = function4;
            function3 = function1;
            c08701.L$2 = function3;
            c08701.label = 1;
            if (BuildersKt.withContext(io2, c08712, c08701) == coroutine_suspended) {
                return coroutine_suspended;
            }
            coroutineScope2 = coroutineScope;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function1<? super byte[], Boolean> function5 = (Function1) c08701.L$2;
            Function0<Boolean> function6 = (Function0) c08701.L$1;
            coroutineScope2 = (CoroutineScope) c08701.L$0;
            ResultKt.throwOnFailure(obj);
            function3 = function5;
            function4 = function6;
        }
        CoroutineScope coroutineScope3 = coroutineScope2;
        this.recordingJob = BuildersKt__Builders_commonKt.launch$default(coroutineScope3, Dispatchers.getIO(), null, new AnonymousClass3(function4, function3, null), 2, null);
        this.playbackJob = BuildersKt__Builders_commonKt.launch$default(coroutineScope3, Dispatchers.getIO(), null, new AnonymousClass4(function4, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$2", f = "AndroidVoiceBriefingAudio.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $mayUseAudio;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08712(Function0<Boolean> function0, Continuation<? super C08712> continuation) {
            super(2, continuation);
            this.$mayUseAudio = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidVoiceBriefingAudio.this.new C08712(this.$mayUseAudio, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws VoiceBriefingFailure {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidVoiceBriefingAudio.this.checkGate(this.$mayUseAudio);
                AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(2).setContentType(1).build();
                AudioFocusRequest.Builder acceptsDelayedFocusGain = new AudioFocusRequest.Builder(2).setAudioAttributes(audioAttributesBuild).setAcceptsDelayedFocusGain(false);
                final AndroidVoiceBriefingAudio androidVoiceBriefingAudio = AndroidVoiceBriefingAudio.this;
                AudioFocusRequest audioFocusRequestBuild = acceptsDelayedFocusGain.setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$2$$ExternalSyntheticLambda0
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public final void onAudioFocusChange(int i) {
                        AndroidVoiceBriefingAudio.C08712.invokeSuspend$lambda$0(androidVoiceBriefingAudio, i);
                    }
                }).build();
                AndroidVoiceBriefingAudio.this.focus = audioFocusRequestBuild;
                AudioManager audioManager = AndroidVoiceBriefingAudio.this.manager;
                if (audioManager != null && audioManager.requestAudioFocus(audioFocusRequestBuild) == 1) {
                    Object obj2 = AndroidVoiceBriefingAudio.this.lock;
                    AndroidVoiceBriefingAudio androidVoiceBriefingAudio2 = AndroidVoiceBriefingAudio.this;
                    Function0<Boolean> function0 = this.$mayUseAudio;
                    synchronized (obj2) {
                        androidVoiceBriefingAudio2.checkGate(function0);
                        int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                        int minBufferSize2 = AudioTrack.getMinBufferSize(24000, 4, 2);
                        if (minBufferSize > 0 && minBufferSize2 > 0) {
                            androidVoiceBriefingAudio2.recorder = new AudioRecord(7, 16000, 16, 2, Math.max(minBufferSize, 2560));
                            androidVoiceBriefingAudio2.player = new AudioTrack.Builder().setAudioAttributes(audioAttributesBuild).setAudioFormat(new AudioFormat.Builder().setSampleRate(24000).setChannelMask(4).setEncoding(2).build()).setTransferMode(1).setBufferSizeInBytes(Math.max(minBufferSize2, 9600)).build();
                            AudioRecord audioRecord = androidVoiceBriefingAudio2.recorder;
                            Intrinsics.checkNotNull(audioRecord);
                            if (audioRecord.getState() == 1) {
                                AudioTrack audioTrack = androidVoiceBriefingAudio2.player;
                                Intrinsics.checkNotNull(audioTrack);
                                if (audioTrack.getState() == 1) {
                                    if (AcousticEchoCanceler.isAvailable()) {
                                        AudioRecord audioRecord2 = androidVoiceBriefingAudio2.recorder;
                                        Intrinsics.checkNotNull(audioRecord2);
                                        AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioRecord2.getAudioSessionId());
                                        if (acousticEchoCancelerCreate != null) {
                                            acousticEchoCancelerCreate.setEnabled(true);
                                        } else {
                                            acousticEchoCancelerCreate = null;
                                        }
                                        androidVoiceBriefingAudio2.echo = acousticEchoCancelerCreate;
                                    }
                                    androidVoiceBriefingAudio2.checkGate(function0);
                                    AudioRecord audioRecord3 = androidVoiceBriefingAudio2.recorder;
                                    Intrinsics.checkNotNull(audioRecord3);
                                    audioRecord3.startRecording();
                                    AudioTrack audioTrack2 = androidVoiceBriefingAudio2.player;
                                    Intrinsics.checkNotNull(audioTrack2);
                                    audioTrack2.play();
                                    AudioRecord audioRecord4 = androidVoiceBriefingAudio2.recorder;
                                    Intrinsics.checkNotNull(audioRecord4);
                                    if (audioRecord4.getRecordingState() != 3) {
                                        throw new VoiceBriefingFailure("麦克风未能开始录音，未拨号");
                                    }
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                            throw new VoiceBriefingFailure("设备语音输入输出启动失败，未拨号");
                        }
                        throw new VoiceBriefingFailure("设备语音输入输出不可用，未拨号");
                    }
                    return Unit.INSTANCE;
                }
                throw new VoiceBriefingFailure("暂时无法使用麦克风和扬声器，未拨号");
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AndroidVoiceBriefingAudio androidVoiceBriefingAudio, int i) {
            if (i == 1 || androidVoiceBriefingAudio.abandoningFocus.get()) {
                return;
            }
            androidVoiceBriefingAudio.failAudio("语音被其他音频打断，未拨号；请重新交代");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$3", f = "AndroidVoiceBriefingAudio.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {112, 120}, m = "invokeSuspend", n = {"$this$launch", "pacer", "frame", "filled", "lastFrame", "$this$launch", "pacer", "frame", "filled"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $mayUseAudio;
        final /* synthetic */ Function1<byte[], Boolean> $send;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Function0<Boolean> function0, Function1<? super byte[], Boolean> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$mayUseAudio = function0;
            this.$send = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = AndroidVoiceBriefingAudio.this.new AnonymousClass3(this.$mayUseAudio, this.$send, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00a6 A[Catch: all -> 0x014b, TryCatch #2 {, blocks: (B:21:0x0096, B:23:0x00a6, B:26:0x00ad, B:27:0x00b4, B:28:0x00b5), top: B:62:0x0096, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:7:0x0020, B:47:0x012a, B:49:0x0132, B:19:0x0081, B:20:0x0095, B:29:0x00c6, B:30:0x00c7, B:32:0x00d0, B:35:0x00d6, B:37:0x00e1, B:40:0x00f9, B:41:0x0100, B:42:0x0101, B:44:0x010b, B:52:0x0143, B:53:0x014a, B:55:0x014c, B:56:0x014d, B:50:0x013b, B:51:0x0142, B:21:0x0096, B:23:0x00a6, B:26:0x00ad, B:27:0x00b4, B:28:0x00b5), top: B:61:0x0020, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0132 A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:7:0x0020, B:47:0x012a, B:49:0x0132, B:19:0x0081, B:20:0x0095, B:29:0x00c6, B:30:0x00c7, B:32:0x00d0, B:35:0x00d6, B:37:0x00e1, B:40:0x00f9, B:41:0x0100, B:42:0x0101, B:44:0x010b, B:52:0x0143, B:53:0x014a, B:55:0x014c, B:56:0x014d, B:50:0x013b, B:51:0x0142, B:21:0x0096, B:23:0x00a6, B:26:0x00ad, B:27:0x00b4, B:28:0x00b5), top: B:61:0x0020, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x0143 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0127 -> B:47:0x012a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 343
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(AndroidVoiceBriefingAudio androidVoiceBriefingAudio, Function0 function0, Function1 function1, byte[] bArr) throws VoiceBriefingFailure {
            androidVoiceBriefingAudio.checkGate(function0);
            return ((Boolean) function1.invoke(bArr)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$start$4", f = "AndroidVoiceBriefingAudio.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {139, 166}, m = "invokeSuspend", n = {"$this$launch", "pcm", "block", "offset", "lastProgress", "$this$launch", "pcm", "block", "offset", "lastProgress"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Boolean> $mayUseAudio;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Function0<Boolean> function0, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$mayUseAudio = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = AndroidVoiceBriefingAudio.this.new AnonymousClass4(this.$mayUseAudio, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0092 A[Catch: all -> 0x01b1, TRY_LEAVE, TryCatch #0 {all -> 0x01b1, blocks: (B:19:0x0084, B:21:0x0092), top: B:74:0x0084 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x00af A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d3 A[Catch: all -> 0x00e4, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e4, blocks: (B:25:0x00b5, B:32:0x00d3), top: B:78:0x00b5 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x010d A[Catch: all -> 0x01ab, TryCatch #3 {, blocks: (B:39:0x00f8, B:41:0x010d, B:52:0x0171, B:42:0x011d, B:44:0x0137, B:47:0x013d, B:49:0x0150, B:50:0x0164, B:59:0x019b, B:60:0x01a2, B:61:0x01a3, B:62:0x01aa), top: B:80:0x00f8, outer: #5 }] */
        /* JADX WARN: Code duplicated, block: B:42:0x011d A[Catch: all -> 0x01ab, TryCatch #3 {, blocks: (B:39:0x00f8, B:41:0x010d, B:52:0x0171, B:42:0x011d, B:44:0x0137, B:47:0x013d, B:49:0x0150, B:50:0x0164, B:59:0x019b, B:60:0x01a2, B:61:0x01a3, B:62:0x01aa), top: B:80:0x00f8, outer: #5 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0137 A[Catch: all -> 0x01ab, TryCatch #3 {, blocks: (B:39:0x00f8, B:41:0x010d, B:52:0x0171, B:42:0x011d, B:44:0x0137, B:47:0x013d, B:49:0x0150, B:50:0x0164, B:59:0x019b, B:60:0x01a2, B:61:0x01a3, B:62:0x01aa), top: B:80:0x00f8, outer: #5 }] */
        /* JADX WARN: Code duplicated, block: B:56:0x018f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:57:0x0190  */
        /* JADX WARN: Code duplicated, block: B:80:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v11, types: [T, com.wangzan101.mika.calls.CallPlaybackQueue$Block] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0190 -> B:58:0x0194). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 459
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingAudio
    public void enqueue(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        synchronized (this.lock) {
            if (!this.stopped.get() && this.playbackQueue.offer(pcm) == null) {
                throw new VoiceBriefingFailure("语音播放缓冲已满，未拨号");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingAudio
    public long interrupt() {
        long jLongValue;
        Object objM9749constructorimpl;
        synchronized (this.lock) {
            this.playbackQueue.invalidate();
            AudioTrack audioTrack = this.player;
            jLongValue = 0;
            if (audioTrack != null && !this.stopped.get()) {
                audioTrack.pause();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AndroidVoiceBriefingAudio androidVoiceBriefingAudio = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(Long.valueOf(((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = 0L;
                }
                jLongValue = ((Number) objM9749constructorimpl).longValue();
                audioTrack.flush();
                audioTrack.play();
            }
        }
        return jLongValue;
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingAudio
    public void stopImmediately() {
        Unit unit;
        Unit unit2;
        this.stopped.set(true);
        synchronized (this.lock) {
            this.playbackQueue.close();
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidVoiceBriefingAudio androidVoiceBriefingAudio = this;
                AudioRecord audioRecord = this.recorder;
                if (audioRecord != null) {
                    audioRecord.stop();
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
                AndroidVoiceBriefingAudio androidVoiceBriefingAudio2 = this;
                AudioTrack audioTrack = this.player;
                if (audioTrack != null) {
                    audioTrack.pause();
                }
                AudioTrack audioTrack2 = this.player;
                if (audioTrack2 != null) {
                    audioTrack2.flush();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m9749constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
        }
        Job job = this.recordingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.playbackJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingAudio
    public Object close(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        CoroutineDispatcher io2;
        AnonymousClass2 anonymousClass2;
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
            stopImmediately();
            Job job = this.recordingJob;
            if (job != null) {
                anonymousClass1.label = 1;
                if (JobKt.cancelAndJoin(job, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                io2 = Dispatchers.getIO();
                anonymousClass2 = new AnonymousClass2(null);
                anonymousClass1.label = 3;
                if (BuildersKt.withContext(io2, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        Job job2 = this.playbackJob;
        if (job2 != null) {
            anonymousClass1.label = 2;
            if (JobKt.cancelAndJoin(job2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        io2 = Dispatchers.getIO();
        anonymousClass2 = new AnonymousClass2(null);
        anonymousClass1.label = 3;
        if (BuildersKt.withContext(io2, anonymousClass2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$close$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.calls.briefing.AndroidVoiceBriefingAudio$close$2", f = "AndroidVoiceBriefingAudio.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AndroidVoiceBriefingAudio.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Unit unit;
            Unit unit2;
            Unit unit3;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = AndroidVoiceBriefingAudio.this.lock;
                AndroidVoiceBriefingAudio androidVoiceBriefingAudio = AndroidVoiceBriefingAudio.this;
                synchronized (obj2) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AcousticEchoCanceler acousticEchoCanceler = androidVoiceBriefingAudio.echo;
                        if (acousticEchoCanceler != null) {
                            acousticEchoCanceler.release();
                            unit3 = Unit.INSTANCE;
                        } else {
                            unit3 = null;
                        }
                        Result.m9749constructorimpl(unit3);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    androidVoiceBriefingAudio.echo = null;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        AudioRecord audioRecord = androidVoiceBriefingAudio.recorder;
                        if (audioRecord != null) {
                            audioRecord.release();
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.m9749constructorimpl(unit2);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th2));
                    }
                    androidVoiceBriefingAudio.recorder = null;
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        AudioTrack audioTrack = androidVoiceBriefingAudio.player;
                        if (audioTrack != null) {
                            audioTrack.release();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m9749constructorimpl(unit);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    androidVoiceBriefingAudio.player = null;
                    Unit unit4 = Unit.INSTANCE;
                }
                AndroidVoiceBriefingAudio.this.abandoningFocus.set(true);
                AudioFocusRequest audioFocusRequest = AndroidVoiceBriefingAudio.this.focus;
                if (audioFocusRequest != null) {
                    AndroidVoiceBriefingAudio androidVoiceBriefingAudio2 = AndroidVoiceBriefingAudio.this;
                    try {
                        Result.Companion companion7 = Result.INSTANCE;
                        AudioManager audioManager = androidVoiceBriefingAudio2.manager;
                        objM9749constructorimpl = Result.m9749constructorimpl(audioManager != null ? Boxing.boxInt(audioManager.abandonAudioFocusRequest(audioFocusRequest)) : null);
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                    }
                    Result.m9748boximpl(objM9749constructorimpl);
                }
                AndroidVoiceBriefingAudio.this.focus = null;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkGate(Function0<Boolean> gate) throws VoiceBriefingFailure {
        VoiceBriefingAudioGateKt.requireVoiceBriefingAudioActive(this.stopped.get(), gate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failAudio(String message) {
        if (this.audioFailed.compareAndSet(false, true)) {
            try {
                Function1<? super String, Unit> function1 = this.failureCallback;
                if (function1 != null) {
                    function1.invoke(message);
                }
            } finally {
                stopImmediately();
            }
        }
    }

    /* JADX INFO: compiled from: AndroidVoiceBriefingAudio.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/AndroidVoiceBriefingAudio$Companion;", "", "<init>", "()V", "INPUT_RATE", "", "OUTPUT_RATE", "CHUNK_BYTES", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
