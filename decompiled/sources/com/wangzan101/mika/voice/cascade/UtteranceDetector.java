package com.wangzan101.mika.voice.cascade;

import com.wangzan101.mika.task.ui.TaskReportViewModel;
import com.wangzan101.mika.voice.Pcm16;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UtteranceDetector.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0017\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 $2\u00020\u0001:\u0002#$BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00162\b\b\u0002\u0010\u001e\u001a\u00020\fJ\u0006\u0010\u001f\u001a\u00020\u0016J\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/UtteranceDetector;", "", "silenceMs", "", "sampleRate", "minSpeechMs", "bargeInSpeechMs", "maxUtteranceMs", "prerollMs", "<init>", "(IIIIII)V", "value", "", "inSpeech", "getInSpeech", "()Z", "", "floor", "getFloor", "()F", "preroll", "Lkotlin/collections/ArrayDeque;", "", "prerollSamples", "voicedMs", "silentMs", "utteranceMs", "push", "Lcom/wangzan101/mika/voice/cascade/UtteranceDetector$Signal;", "frame", "strict", "takePreroll", "reset", "", "remember", "Signal", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UtteranceDetector {

    @Deprecated
    public static final float INITIAL_FLOOR = 0.003f;

    @Deprecated
    public static final float KEEP_RATIO = 2.0f;

    @Deprecated
    public static final float MAX_FLOOR = 0.05f;

    @Deprecated
    public static final float MIN_FLOOR = 5.0E-4f;

    @Deprecated
    public static final float MIN_KEEP = 0.008f;

    @Deprecated
    public static final float MIN_START = 0.012f;

    @Deprecated
    public static final float START_RATIO = 3.5f;

    @Deprecated
    public static final float STRICT_RATIO = 2.0f;
    private final int bargeInSpeechMs;
    private float floor;
    private boolean inSpeech;
    private final int maxUtteranceMs;
    private final int minSpeechMs;
    private final ArrayDeque<short[]> preroll;
    private final int prerollMs;
    private int prerollSamples;
    private final int sampleRate;
    private final int silenceMs;
    private int silentMs;
    private int utteranceMs;
    private int voicedMs;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: UtteranceDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/UtteranceDetector$Signal;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Start", "Speech", "End", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Signal {
        None,
        Start,
        Speech,
        End;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Signal> getEntries() {
            return $ENTRIES;
        }
    }

    public UtteranceDetector(int i, int i2, int i3, int i4, int i5, int i6) {
        this.silenceMs = i;
        this.sampleRate = i2;
        this.minSpeechMs = i3;
        this.bargeInSpeechMs = i4;
        this.maxUtteranceMs = i5;
        this.prerollMs = i6;
        this.floor = 0.003f;
        this.preroll = new ArrayDeque<>();
    }

    public /* synthetic */ UtteranceDetector(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i7 & 2) != 0 ? 16000 : i2, (i7 & 4) != 0 ? 120 : i3, (i7 & 8) != 0 ? TaskReportViewModel.TRANSITION_MS : i4, (i7 & 16) != 0 ? 30000 : i5, (i7 & 32) != 0 ? 300 : i6);
    }

    public final boolean getInSpeech() {
        return this.inSpeech;
    }

    public final float getFloor() {
        return this.floor;
    }

    public static /* synthetic */ Signal push$default(UtteranceDetector utteranceDetector, short[] sArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return utteranceDetector.push(sArr, z);
    }

    public final Signal push(short[] frame, boolean strict) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (frame.length == 0) {
            return this.inSpeech ? Signal.Speech : Signal.None;
        }
        int length = (frame.length * 1000) / this.sampleRate;
        float fLevel$default = Pcm16.level$default(Pcm16.INSTANCE, frame, 0, 2, null);
        if (!this.inSpeech) {
            remember(frame);
            if (fLevel$default > Math.max(this.floor * 3.5f, 0.012f) * (strict ? 2.0f : 1.0f)) {
                this.voicedMs += length;
            } else {
                this.voicedMs = 0;
                float f3 = this.floor;
                if (fLevel$default < f3) {
                    f = f3 * 0.9f;
                    f2 = 0.1f;
                } else {
                    f = f3 * 0.995f;
                    f2 = 0.005f;
                }
                float f4 = f + (fLevel$default * f2);
                this.floor = f4;
                this.floor = RangesKt.coerceIn(f4, 5.0E-4f, 0.05f);
            }
            if (this.voicedMs >= (strict ? this.bargeInSpeechMs : this.minSpeechMs)) {
                this.inSpeech = true;
                this.silentMs = 0;
                this.utteranceMs = (this.prerollSamples * 1000) / this.sampleRate;
                return Signal.Start;
            }
            return Signal.None;
        }
        this.utteranceMs += length;
        if (fLevel$default > Math.max(this.floor * 2.0f, 0.008f)) {
            this.silentMs = 0;
        } else {
            this.silentMs += length;
        }
        if (this.silentMs >= this.silenceMs || this.utteranceMs >= this.maxUtteranceMs) {
            reset();
            return Signal.End;
        }
        return Signal.Speech;
    }

    public final short[] takePreroll() {
        short[] sArr = new short[this.prerollSamples];
        int length = 0;
        for (short[] sArr2 : this.preroll) {
            ArraysKt.copyInto$default(sArr2, sArr, length, 0, 0, 12, (Object) null);
            length += sArr2.length;
        }
        this.preroll.clear();
        this.prerollSamples = 0;
        return sArr;
    }

    public final void reset() {
        this.inSpeech = false;
        this.voicedMs = 0;
        this.silentMs = 0;
        this.utteranceMs = 0;
        this.preroll.clear();
        this.prerollSamples = 0;
    }

    private final void remember(short[] frame) {
        ArrayDeque<short[]> arrayDeque = this.preroll;
        short[] sArrCopyOf = Arrays.copyOf(frame, frame.length);
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        arrayDeque.addLast(sArrCopyOf);
        this.prerollSamples += frame.length;
        int i = (this.sampleRate * this.prerollMs) / 1000;
        while (this.prerollSamples - this.preroll.first().length >= i && this.preroll.size() > 1) {
            this.prerollSamples -= this.preroll.removeFirst().length;
        }
    }

    /* JADX INFO: compiled from: UtteranceDetector.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/UtteranceDetector$Companion;", "", "<init>", "()V", "INITIAL_FLOOR", "", "MIN_FLOOR", "MAX_FLOOR", "START_RATIO", "KEEP_RATIO", "STRICT_RATIO", "MIN_START", "MIN_KEEP", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
