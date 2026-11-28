package com.wangzan101.mika.voice;

import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PcmRecorder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010*\u001a\u00020\u0005H\u0017J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0003H\u0002J\b\u0010/\u001a\u00020\u0011H\u0016J\b\u00100\u001a\u00020,H\u0016J\u0010\u00101\u001a\u00020,2\u0006\u0010-\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/wangzan101/mika/voice/PcmRecorder;", "Lcom/wangzan101/mika/voice/StreamingRecorder;", "maxMs", "", "streaming", "", "unbounded", "inputSource", "chunkMs", "<init>", "(IZZII)V", "getInputSource$app_release", "()I", "chunkSamples", "getChunkSamples$app_release", AudioCapabilityKt.AUDIO, "Lkotlinx/coroutines/channels/Channel;", "", "chunks", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getChunks", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "_level", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "level", "Lkotlinx/coroutines/flow/StateFlow;", "getLevel", "()Lkotlinx/coroutines/flow/StateFlow;", "_silenced", "silenced", "getSilenced", "lock", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "record", "Landroid/media/AudioRecord;", "job", "Lkotlinx/coroutines/Job;", "pcm", "size", RootControl.KEY_START, "readLoop", "", "rec", "chunk", "stop", "cancel", "release", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PcmRecorder implements StreamingRecorder {
    public static final int $stable = 8;
    private final MutableStateFlow<Float> _level;
    private final MutableStateFlow<Boolean> _silenced;
    private final Channel<short[]> audio;
    private final int chunkSamples;
    private final ReceiveChannel<short[]> chunks;
    private final int inputSource;
    private Job job;
    private final StateFlow<Float> level;
    private final Object lock;
    private final int maxMs;
    private short[] pcm;
    private AudioRecord record;
    private final CoroutineScope scope;
    private final StateFlow<Boolean> silenced;
    private int size;
    private final boolean streaming;
    private final boolean unbounded;

    public PcmRecorder() {
        this(0, false, false, 0, 0, 31, null);
    }

    public PcmRecorder(int i, boolean z, boolean z2, int i2, int i3) {
        this.maxMs = i;
        this.streaming = z;
        this.unbounded = z2;
        this.inputSource = i2;
        this.chunkSamples = (i3 * 16000) / 1000;
        Channel<short[]> channelChannel$default = ChannelKt.Channel$default(100, null, null, 6, null);
        this.audio = channelChannel$default;
        this.chunks = channelChannel$default;
        MutableStateFlow<Float> MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._level = MutableStateFlow;
        this.level = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this._silenced = MutableStateFlow2;
        this.silenced = MutableStateFlow2;
        this.lock = new Object();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.pcm = new short[0];
    }

    public /* synthetic */ PcmRecorder(int i, boolean z, boolean z2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 60000 : i, (i4 & 2) != 0 ? false : z, (i4 & 4) == 0 ? z2 : false, (i4 & 8) != 0 ? 1 : i2, (i4 & 16) != 0 ? 50 : i3);
    }

    /* JADX INFO: renamed from: getInputSource$app_release, reason: from getter */
    public final int getInputSource() {
        return this.inputSource;
    }

    /* JADX INFO: renamed from: getChunkSamples$app_release, reason: from getter */
    public final int getChunkSamples() {
        return this.chunkSamples;
    }

    @Override // com.wangzan101.mika.voice.StreamingRecorder
    public ReceiveChannel<short[]> getChunks() {
        return this.chunks;
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public StateFlow<Float> getLevel() {
        return this.level;
    }

    public final StateFlow<Boolean> getSilenced() {
        return this.silenced;
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public boolean start() {
        synchronized (this.lock) {
            if (this.record != null) {
                return false;
            }
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            if (minBufferSize <= 0) {
                return false;
            }
            int i = this.chunkSamples;
            try {
                AudioRecord audioRecord = new AudioRecord(this.inputSource, 16000, 16, 2, Math.max(minBufferSize, i * 8));
                if (audioRecord.getState() != 1) {
                    audioRecord.release();
                    return false;
                }
                try {
                    audioRecord.startRecording();
                    if (audioRecord.getRecordingState() != 3) {
                        audioRecord.release();
                        return false;
                    }
                    this.pcm = new short[(this.unbounded && this.streaming) ? 0 : (this.maxMs * 16000) / 1000];
                    this.size = 0;
                    this._level.setValue(Float.valueOf(0.0f));
                    this.record = audioRecord;
                    this.job = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new PcmRecorder$start$1$2(this, audioRecord, i, null), 3, null);
                    return true;
                } catch (IllegalStateException unused) {
                    audioRecord.release();
                    return false;
                }
            } catch (IllegalArgumentException unused2) {
                return false;
            } catch (SecurityException unused3) {
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1 A[Catch: all -> 0x00e5, TryCatch #0 {, blocks: (B:25:0x0060, B:29:0x0066, B:31:0x0075, B:32:0x0082, B:34:0x0086, B:38:0x0095, B:40:0x0099, B:43:0x00a9, B:45:0x00ad, B:47:0x00c2, B:48:0x00d1, B:50:0x00d5, B:52:0x00d9, B:42:0x009d, B:37:0x008b), top: B:75:0x0060 }] */
    public final void readLoop(AudioRecord rec, int chunk) {
        short[] sArr = new short[chunk];
        while (CoroutineScopeKt.isActive(this.scope)) {
            boolean z = false;
            int iMin = rec.read(sArr, 0, chunk);
            if (iMin <= 0) {
                synchronized (this.lock) {
                    if (this.streaming && this.record == rec) {
                        this.audio.close(new IOException("Audio capture failed"));
                    }
                    Unit unit = Unit.INSTANCE;
                    break;
                }
            }
            double d = 0.0d;
            for (int i = 0; i < iMin; i++) {
                short s = sArr[i];
                d += ((double) s) * ((double) s);
            }
            float fCoerceIn = (float) RangesKt.coerceIn(Math.sqrt(d / ((double) iMin)) / 8000.0d, 0.0d, 1.0d);
            synchronized (this.lock) {
                if (this.record != rec) {
                    return;
                }
                this._level.setValue(Float.valueOf(fCoerceIn));
                AudioRecordingConfiguration activeRecordingConfiguration = rec.getActiveRecordingConfiguration();
                if (activeRecordingConfiguration != null) {
                    this._silenced.setValue(Boolean.valueOf(activeRecordingConfiguration.isClientSilenced()));
                }
                if (!this.unbounded || !this.streaming) {
                    iMin = Math.min(iMin, this.pcm.length - this.size);
                }
                if (!this.unbounded || !this.streaming) {
                    System.arraycopy(sArr, 0, this.pcm, this.size, iMin);
                    this.size += iMin;
                }
                if (this.streaming) {
                    Channel<short[]> channel = this.audio;
                    short[] sArrCopyOf = Arrays.copyOf(sArr, iMin);
                    Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
                    if (ChannelResult.m11276isFailureimpl(channel.mo11252trySendJP2dKIU(sArrCopyOf))) {
                        this.audio.close(new IOException("Audio stream buffer exceeded"));
                    } else if ((this.unbounded || !this.streaming) && this.size >= this.pcm.length) {
                    }
                } else {
                    z = this.unbounded ? true : true;
                }
                if (z) {
                    break;
                }
            }
        }
        synchronized (this.lock) {
            if (this.record == rec) {
                release(rec);
                this.record = null;
                this._level.setValue(Float.valueOf(0.0f));
            }
            Unit unit2 = Unit.INSTANCE;
        }
        if (this.streaming) {
            SendChannel.DefaultImpls.close$default(this.audio, null, 1, null);
        }
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public short[] stop() throws InterruptedException {
        Pair pair;
        short[] sArrCopyOf;
        synchronized (this.lock) {
            AudioRecord audioRecord = this.record;
            this.record = null;
            if (audioRecord != null) {
                release(audioRecord);
            }
            Job job = this.job;
            this.job = null;
            pair = TuplesKt.to(audioRecord, job);
        }
        AudioRecord audioRecord2 = (AudioRecord) pair.component1();
        Job job2 = (Job) pair.component2();
        if (audioRecord2 != null) {
            BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(job2, null), 1, null);
        }
        if (this.streaming) {
            SendChannel.DefaultImpls.close$default(this.audio, null, 1, null);
        }
        synchronized (this.lock) {
            sArrCopyOf = Arrays.copyOf(this.pcm, this.size);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.pcm = new short[0];
            this.size = 0;
            this._level.setValue(Float.valueOf(0.0f));
        }
        return sArrCopyOf;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.PcmRecorder$stop$2, reason: invalid class name */
    /* JADX INFO: compiled from: PcmRecorder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.PcmRecorder$stop$2", f = "PcmRecorder.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Job $j;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Job job, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$j = job;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$j, continuation);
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
                Job job = this.$j;
                if (job == null) {
                    return null;
                }
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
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

    @Override // com.wangzan101.mika.voice.Recorder
    public void cancel() {
        synchronized (this.lock) {
            AudioRecord audioRecord = this.record;
            if (audioRecord != null) {
                release(audioRecord);
            }
            this.record = null;
            Job job = this.job;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.job = null;
            this.pcm = new short[0];
            this.size = 0;
            this._level.setValue(Float.valueOf(0.0f));
            ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.audio, (CancellationException) null, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void release(AudioRecord rec) {
        try {
            rec.stop();
        } catch (IllegalStateException unused) {
        }
        rec.release();
    }
}
