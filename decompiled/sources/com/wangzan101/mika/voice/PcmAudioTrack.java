package com.wangzan101.mika.voice;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.SystemClock;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.remote.RemoteStatus;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PcmAudioTrack.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\f\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\r\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0014J\u0016\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u000fH\u0002J\u0016\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010(R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/voice/PcmAudioTrack;", "", "attributes", "Landroid/media/AudioAttributes;", "sampleRate", "", "channels", "<init>", "(Landroid/media/AudioAttributes;II)V", "getSampleRate", "()I", "getChannels", "lock", "frameBytes", "framesWritten", "", "startFrames", "track", "Landroid/media/AudioTrack;", "pause", "", "()Lkotlin/Unit;", "resume", "setVolume", "volume", "", "(F)Ljava/lang/Integer;", AppAfterTask.CLOSE, "write", "bytes", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeSilence", "durationMillis", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drain", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "playbackHeadFrames", "awaitPlaybackProgress", "lastProgressAt", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PcmAudioTrack {

    @Deprecated
    public static final long POLL_MS = 5;

    @Deprecated
    public static final long STALL_TIMEOUT_MS = 5000;
    private final int channels;
    private final int frameBytes;
    private long framesWritten;
    private final Object lock;
    private final int sampleRate;
    private final int startFrames;
    private AudioTrack track;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.PcmAudioTrack$awaitPlaybackProgress$1, reason: invalid class name */
    /* JADX INFO: compiled from: PcmAudioTrack.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.PcmAudioTrack", f = "PcmAudioTrack.kt", i = {0, 0, 0}, l = {137}, m = "awaitPlaybackProgress", n = {"lastProgressAt", RemoteStatus.PAUSED, MainScreenWatch.KEY_NOW}, s = {"J$0", "Z$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PcmAudioTrack.this.awaitPlaybackProgress(0L, this);
        }
    }

    public PcmAudioTrack(AudioAttributes attributes, int i, int i2) throws Exception {
        int i3;
        int bufferSizeInFrames;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.sampleRate = i;
        this.channels = i2;
        this.lock = new Object();
        this.frameBytes = i2 * 2;
        if (i2 == 1) {
            i3 = 4;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException(("unsupported PCM channel count: " + i2).toString());
            }
            i3 = 12;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i, i3, 2);
        if (minBufferSize <= 0) {
            throw new IllegalStateException(("unsupported PCM format: " + i + " Hz, " + i2 + " channels").toString());
        }
        AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(attributes).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i).setChannelMask(i3).build()).setBufferSizeInBytes(minBufferSize).setTransferMode(1).build();
        Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
        try {
            if (audioTrackBuild.getState() != 1) {
                throw new IllegalStateException("cannot initialize PCM playback".toString());
            }
            if (Build.VERSION.SDK_INT >= 31) {
                bufferSizeInFrames = audioTrackBuild.setStartThresholdInFrames(RangesKt.coerceIn(i / 25, 1, audioTrackBuild.getBufferSizeInFrames()));
            } else {
                bufferSizeInFrames = audioTrackBuild.getBufferSizeInFrames();
            }
            this.startFrames = bufferSizeInFrames;
            this.track = audioTrackBuild;
        } catch (Exception e) {
            audioTrackBuild.release();
            throw e;
        }
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final Unit pause() {
        Unit unit;
        synchronized (this.lock) {
            AudioTrack audioTrack = this.track;
            if (audioTrack != null) {
                audioTrack.pause();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public final Unit resume() {
        Unit unit;
        synchronized (this.lock) {
            AudioTrack audioTrack = this.track;
            if (audioTrack != null) {
                audioTrack.play();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
        }
        return unit;
    }

    public final Integer setVolume(float volume) {
        Integer numValueOf;
        synchronized (this.lock) {
            AudioTrack audioTrack = this.track;
            numValueOf = audioTrack != null ? Integer.valueOf(audioTrack.setVolume(volume)) : null;
        }
        return numValueOf;
    }

    public final void close() {
        synchronized (this.lock) {
            AudioTrack audioTrack = this.track;
            if (audioTrack == null) {
                return;
            }
            this.track = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                PcmAudioTrack pcmAudioTrack = this;
                audioTrack.pause();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                PcmAudioTrack pcmAudioTrack2 = this;
                audioTrack.flush();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            audioTrack.release();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.PcmAudioTrack$write$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PcmAudioTrack.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.PcmAudioTrack$write$2", f = "PcmAudioTrack.kt", i = {0, 0}, l = {89}, m = "invokeSuspend", n = {"$this$withContext", "offset"}, s = {"L$0", "L$1"})
    static final class C17962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ byte[] $bytes;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PcmAudioTrack this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17962(byte[] bArr, PcmAudioTrack pcmAudioTrack, Continuation<? super C17962> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
            this.this$0 = pcmAudioTrack;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17962 c17962 = new C17962(this.$bytes, this.this$0, continuation);
            c17962.L$0 = obj;
            return c17962;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0044  */
        /* JADX WARN: Code duplicated, block: B:17:0x0058 A[Catch: all -> 0x00c6, TRY_LEAVE, TryCatch #0 {, blocks: (B:15:0x0052, B:17:0x0058, B:30:0x00c0, B:31:0x00c5), top: B:39:0x0052 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0065  */
        /* JADX WARN: Code duplicated, block: B:39:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0080 -> B:26:0x0083). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.IntRef intRef;
            long jElapsedRealtime;
            CoroutineScope coroutineScope;
            Object obj2;
            PcmAudioTrack pcmAudioTrack;
            byte[] bArr;
            AudioTrack audioTrack;
            int iWrite;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                if (this.$bytes.length % this.this$0.frameBytes != 0) {
                    throw new IllegalArgumentException("incomplete PCM frame".toString());
                }
                intRef = new Ref.IntRef();
                jElapsedRealtime = SystemClock.elapsedRealtime();
                coroutineScope = coroutineScope2;
                while (intRef.element < this.$bytes.length) {
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    obj2 = this.this$0.lock;
                    pcmAudioTrack = this.this$0;
                    bArr = this.$bytes;
                    synchronized (obj2) {
                        audioTrack = pcmAudioTrack.track;
                        if (audioTrack == null) {
                            throw new CancellationException();
                        }
                        iWrite = audioTrack.write(bArr, intRef.element, bArr.length - intRef.element, 1);
                        throw th;
                    }
                    if (iWrite < 0 && iWrite % this.this$0.frameBytes == 0) {
                        if (iWrite == 0) {
                            this.L$0 = coroutineScope;
                            this.L$1 = intRef;
                            this.label = 1;
                            obj = this.this$0.awaitPlaybackProgress(jElapsedRealtime, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            this.this$0.framesWritten += (long) (iWrite / this.this$0.frameBytes);
                            intRef.element += iWrite;
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                        }
                        while (intRef.element < this.$bytes.length) {
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            obj2 = this.this$0.lock;
                            pcmAudioTrack = this.this$0;
                            bArr = this.$bytes;
                            synchronized (obj2) {
                                audioTrack = pcmAudioTrack.track;
                                if (audioTrack == null) {
                                    throw new CancellationException();
                                }
                                iWrite = audioTrack.write(bArr, intRef.element, bArr.length - intRef.element, 1);
                                if (iWrite < 0) {
                                }
                                throw th;
                            }
                        }
                    }
                    throw new IllegalStateException(("PCM write failed: " + iWrite).toString());
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            jElapsedRealtime = ((Number) obj).longValue();
            while (intRef.element < this.$bytes.length) {
                CoroutineScopeKt.ensureActive(coroutineScope);
                obj2 = this.this$0.lock;
                pcmAudioTrack = this.this$0;
                bArr = this.$bytes;
                synchronized (obj2) {
                    audioTrack = pcmAudioTrack.track;
                    if (audioTrack == null) {
                        throw new CancellationException();
                    }
                    iWrite = audioTrack.write(bArr, intRef.element, bArr.length - intRef.element, 1);
                    if (iWrite < 0) {
                    }
                    throw new IllegalStateException(("PCM write failed: " + iWrite).toString());
                    throw th;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object write(byte[] bArr, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C17962(bArr, this, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object writeSilence(int i, Continuation<? super Unit> continuation) {
        Object objWrite = write(new byte[((this.sampleRate * i) / 1000) * this.frameBytes], continuation);
        return objWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWrite : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.PcmAudioTrack$drain$2, reason: invalid class name */
    /* JADX INFO: compiled from: PcmAudioTrack.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.PcmAudioTrack$drain$2", f = "PcmAudioTrack.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {119, 121}, m = "invokeSuspend", n = {"$this$withContext", "finalFrame", "lastPosition", "lastProgressAt", "$this$withContext", "finalFrame", "lastPosition"}, s = {"L$0", "J$0", "J$1", "J$2", "L$0", "J$0", "J$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        long J$0;
        long J$1;
        long J$2;
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PcmAudioTrack.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x005a  */
        /* JADX WARN: Code duplicated, block: B:15:0x005e  */
        /* JADX WARN: Code duplicated, block: B:16:0x0064  */
        /* JADX WARN: Code duplicated, block: B:19:0x0079  */
        /* JADX WARN: Code duplicated, block: B:21:0x009d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:24:0x00b1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00bc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00af -> B:25:0x00b2). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0079
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                r17 = this;
                r0 = r17
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L37
                if (r2 == r4) goto L29
                if (r2 != r3) goto L21
                long r5 = r0.J$1
                long r7 = r0.J$0
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                kotlin.ResultKt.throwOnFailure(r18)
                r9 = r7
                r7 = r5
                r5 = r18
                goto Lb2
            L21:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L29:
                long r5 = r0.J$2
                long r7 = r0.J$1
                long r9 = r0.J$0
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                kotlin.ResultKt.throwOnFailure(r18)
                goto L9e
            L37:
                kotlin.ResultKt.throwOnFailure(r18)
                java.lang.Object r2 = r0.L$0
                kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
                com.wangzan101.mika.voice.PcmAudioTrack r5 = com.wangzan101.mika.voice.PcmAudioTrack.this
                long r5 = com.wangzan101.mika.voice.PcmAudioTrack.access$getFramesWritten$p(r5)
                long r7 = android.os.SystemClock.elapsedRealtime()
                r9 = 0
                r15 = r5
                r5 = r9
                r9 = r15
            L4d:
                kotlinx.coroutines.CoroutineScopeKt.ensureActive(r2)
                com.wangzan101.mika.voice.PcmAudioTrack r11 = com.wangzan101.mika.voice.PcmAudioTrack.this
                long r11 = com.wangzan101.mika.voice.PcmAudioTrack.access$playbackHeadFrames(r11)
                int r13 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r13 >= 0) goto Lbc
                int r13 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
                if (r13 <= 0) goto L64
                long r5 = android.os.SystemClock.elapsedRealtime()
                r7 = r11
                goto L67
            L64:
                r15 = r5
                r5 = r7
                r7 = r15
            L67:
                com.wangzan101.mika.voice.PcmAudioTrack r13 = com.wangzan101.mika.voice.PcmAudioTrack.this
                long r13 = com.wangzan101.mika.voice.PcmAudioTrack.access$getFramesWritten$p(r13)
                long r13 = r13 - r11
                com.wangzan101.mika.voice.PcmAudioTrack r11 = com.wangzan101.mika.voice.PcmAudioTrack.this
                int r11 = com.wangzan101.mika.voice.PcmAudioTrack.access$getStartFrames$p(r11)
                long r11 = (long) r11
                int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r11 >= 0) goto L9e
                com.wangzan101.mika.voice.PcmAudioTrack r11 = com.wangzan101.mika.voice.PcmAudioTrack.this
                int r12 = com.wangzan101.mika.voice.PcmAudioTrack.access$getStartFrames$p(r11)
                int r13 = (int) r13
                int r12 = r12 - r13
                com.wangzan101.mika.voice.PcmAudioTrack r13 = com.wangzan101.mika.voice.PcmAudioTrack.this
                int r13 = com.wangzan101.mika.voice.PcmAudioTrack.access$getFrameBytes$p(r13)
                int r12 = r12 * r13
                byte[] r12 = new byte[r12]
                r13 = r0
                kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
                r0.L$0 = r2
                r0.J$0 = r9
                r0.J$1 = r7
                r0.J$2 = r5
                r0.label = r4
                java.lang.Object r11 = r11.write(r12, r13)
                if (r11 != r1) goto L9e
                return r1
            L9e:
                com.wangzan101.mika.voice.PcmAudioTrack r11 = com.wangzan101.mika.voice.PcmAudioTrack.this
                r12 = r0
                kotlin.coroutines.Continuation r12 = (kotlin.coroutines.Continuation) r12
                r0.L$0 = r2
                r0.J$0 = r9
                r0.J$1 = r7
                r0.label = r3
                java.lang.Object r5 = com.wangzan101.mika.voice.PcmAudioTrack.access$awaitPlaybackProgress(r11, r5, r12)
                if (r5 != r1) goto Lb2
                return r1
            Lb2:
                java.lang.Number r5 = (java.lang.Number) r5
                long r5 = r5.longValue()
                r15 = r5
                r5 = r7
                r7 = r15
                goto L4d
            Lbc:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.PcmAudioTrack.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object drain(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long playbackHeadFrames() {
        long playbackHeadPosition;
        synchronized (this.lock) {
            AudioTrack audioTrack = this.track;
            if (audioTrack == null) {
                throw new CancellationException();
            }
            playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        }
        return playbackHeadPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitPlaybackProgress(long j, Continuation<? super Long> continuation) {
        AnonymousClass1 anonymousClass1;
        boolean z;
        long j2;
        boolean z2;
        long j3;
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
            synchronized (this.lock) {
                AudioTrack audioTrack = this.track;
                if (audioTrack == null) {
                    throw new CancellationException();
                }
                z = audioTrack.getPlayState() == 2;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!z && jElapsedRealtime - j >= 5000) {
                throw new IllegalStateException("PCM playback stalled".toString());
            }
            anonymousClass1.J$0 = j;
            anonymousClass1.Z$0 = z;
            anonymousClass1.J$1 = jElapsedRealtime;
            anonymousClass1.label = 1;
            if (DelayKt.delay(5L, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = j;
            z2 = z;
            j3 = jElapsedRealtime;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j3 = anonymousClass1.J$1;
            z2 = anonymousClass1.Z$0;
            j2 = anonymousClass1.J$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!z2) {
            j3 = j2;
        }
        return Boxing.boxLong(j3);
    }

    /* JADX INFO: compiled from: PcmAudioTrack.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/PcmAudioTrack$Companion;", "", "<init>", "()V", "POLL_MS", "", "STALL_TIMEOUT_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
