package com.wangzan101.mika.voice.cascade;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.proactive.ReplyJson;
import com.wangzan101.mika.voice.Pcm16;
import com.wangzan101.mika.voice.StreamingRecorder;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: FeedRecorder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bJ\b\u0010\u001f\u001a\u00020\bH\u0016J\b\u0010 \u001a\u00020\u001dH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/FeedRecorder;", "Lcom/wangzan101/mika/voice/StreamingRecorder;", "maxMs", "", "<init>", "(I)V", AudioCapabilityKt.AUDIO, "Lkotlinx/coroutines/channels/Channel;", "", "chunks", "Lkotlinx/coroutines/channels/ReceiveChannel;", "getChunks", "()Lkotlinx/coroutines/channels/ReceiveChannel;", "_level", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "level", "Lkotlinx/coroutines/flow/StateFlow;", "getLevel", "()Lkotlinx/coroutines/flow/StateFlow;", "lock", "", "started", "", "stopped", "pcm", "size", RootControl.KEY_START, "feed", "", "samples", "stop", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeedRecorder implements StreamingRecorder {
    public static final int $stable = 8;
    private final MutableStateFlow<Float> _level;
    private final Channel<short[]> audio;
    private final ReceiveChannel<short[]> chunks;
    private final StateFlow<Float> level;
    private final Object lock;
    private final int maxMs;
    private short[] pcm;
    private int size;
    private boolean started;
    private boolean stopped;

    public FeedRecorder() {
        this(0, 1, null);
    }

    public FeedRecorder(int i) {
        this.maxMs = i;
        Channel<short[]> channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.audio = channelChannel$default;
        this.chunks = channelChannel$default;
        MutableStateFlow<Float> MutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._level = MutableStateFlow;
        this.level = MutableStateFlow;
        this.lock = new Object();
        this.pcm = new short[ReplyJson.MAX_CHARS];
    }

    public /* synthetic */ FeedRecorder(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 60000 : i);
    }

    @Override // com.wangzan101.mika.voice.StreamingRecorder
    public ReceiveChannel<short[]> getChunks() {
        return this.chunks;
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public StateFlow<Float> getLevel() {
        return this.level;
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public boolean start() {
        synchronized (this.lock) {
            if (!this.started && !this.stopped) {
                this.started = true;
                return true;
            }
            return false;
        }
    }

    public final void feed(short[] samples) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (samples.length == 0) {
            return;
        }
        synchronized (this.lock) {
            if (this.stopped) {
                return;
            }
            int i = (this.maxMs * 16000) / 1000;
            int iMin = Math.min(samples.length, i - this.size);
            if (iMin > 0) {
                int i2 = this.size;
                int i3 = i2 + iMin;
                short[] sArr = this.pcm;
                if (i3 > sArr.length) {
                    short[] sArrCopyOf = Arrays.copyOf(sArr, Math.min(i, Math.max(i2 + iMin, sArr.length * 2)));
                    Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
                    this.pcm = sArrCopyOf;
                }
                System.arraycopy(samples, 0, this.pcm, this.size, iMin);
                this.size += iMin;
            }
            this._level.setValue(Float.valueOf(RangesKt.coerceIn(Pcm16.level$default(Pcm16.INSTANCE, samples, 0, 2, null) * 4.0f, 0.0f, 1.0f)));
            Channel<short[]> channel = this.audio;
            short[] sArrCopyOf2 = Arrays.copyOf(samples, samples.length);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf2, "copyOf(...)");
            channel.mo11252trySendJP2dKIU(sArrCopyOf2);
        }
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public short[] stop() {
        short[] sArrCopyOf;
        synchronized (this.lock) {
            this.stopped = true;
            SendChannel.DefaultImpls.close$default(this.audio, null, 1, null);
            this._level.setValue(Float.valueOf(0.0f));
            sArrCopyOf = Arrays.copyOf(this.pcm, this.size);
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        }
        return sArrCopyOf;
    }

    @Override // com.wangzan101.mika.voice.Recorder
    public void cancel() {
        synchronized (this.lock) {
            this.stopped = true;
            this.size = 0;
            this._level.setValue(Float.valueOf(0.0f));
            ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.audio, (CancellationException) null, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
    }
}
