package com.wangzan101.mika.calls;

import androidx.core.app.NotificationCompat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CallMediaCounters.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001MB\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0007J\u000e\u00106\u001a\u0002022\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002022\u0006\u00107\u001a\u000208J\u0006\u0010:\u001a\u000202J^\u0010;\u001a\u0002022\u0006\u00107\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u00020\u00072\b\b\u0002\u0010=\u001a\u00020\u00072\b\b\u0002\u0010>\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020\u00072\b\b\u0002\u0010@\u001a\u00020\u00072\b\b\u0002\u0010A\u001a\u00020\u00072\b\b\u0002\u0010B\u001a\u00020\u00072\b\b\u0002\u0010C\u001a\u00020\u0007J\b\u0010D\u001a\u0004\u0018\u00010EJ\u000e\u0010F\u001a\u0002022\u0006\u0010G\u001a\u00020HJ\b\u0010I\u001a\u0004\u0018\u00010JJ\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00070LR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010*\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010+R\u0012\u0010,\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010+R\u0012\u0010-\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010+R\u000e\u0010.\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/calls/CallMediaCounters;", "", "measureInputSignal", "", "<init>", "(Z)V", "inputFramesAccepted", "", "inputBytesAccepted", "inputPeakMax", "inputRmsOver200Frames", "inputFirstRmsOver200Frame", "inputLastRmsOver200Frame", "inputLastFrameNanos", "inputMaxGapNanos", "inputUnder10msGapFrames", "userSpeakingEvents", "userSpeechEndedEvents", "userTranscriptFinalEvents", "userTranscriptPartialEvents", "assistantAudioStartedEvents", "assistantAudioEndedEvents", "assistantInterruptedEvents", "assistantTextEndedEvents", "assistantAudioEvents", "assistantAudioBytes", "playbackWrittenBytes", "playbackMaxQueuedBytes", "playbackRejectedPackets", "playbackShellAcceptedBytes", "shellWriteZeroCount", "shellWriteZeroMaxMs", "shellLastWriteAgeMs", "shellPlaybackHeadFrames", "shellFlushMaxMs", "shellPlaybackRebuilds", "shellRebuildDroppedBytes", "providerFailedEvents", "providerClosedEvents", "completeUserTranscripts", "lastObservedTurn", "Lcom/wangzan101/mika/calls/CallAudioReport$Turn;", "framesWhenLastAudioEnded", "Ljava/lang/Long;", "signalFramesWhenLastAudioEnded", "captureSilencedMaxMs", "recognitionFailures", "emptyRecognitions", "providerInputCommits", "inputAccepted", "", "frame", "", "acceptedAtNanos", "outputWritten", "bytes", "", "outputQueued", "outputRejected", "outputShellAccepted", "zeroCount", "zeroMaxMs", "lastWriteAgeMs", "playbackHeadFrames", "flushMaxMs", "captureSilencedMs", "playbackRebuilds", "rebuildDroppedBytes", "playbackDiagnostic", "", "eventReceived", NotificationCompat.CATEGORY_EVENT, "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "recordReport", "Lcom/wangzan101/mika/calls/CallAudioReport;", "snapshot", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallMediaCounters {

    @Deprecated
    public static final long RMS_THRESHOLD_SQUARED = 40000;

    @Deprecated
    public static final long TEN_MS_NANOS = 10000000;
    private long assistantAudioBytes;
    private long assistantAudioEndedEvents;
    private long assistantAudioEvents;
    private long assistantAudioStartedEvents;
    private long assistantInterruptedEvents;
    private long assistantTextEndedEvents;
    private Long captureSilencedMaxMs;
    private long completeUserTranscripts;
    private long emptyRecognitions;
    private Long framesWhenLastAudioEnded;
    private long inputBytesAccepted;
    private long inputFirstRmsOver200Frame;
    private long inputFramesAccepted;
    private long inputLastFrameNanos;
    private long inputLastRmsOver200Frame;
    private long inputMaxGapNanos;
    private long inputPeakMax;
    private long inputRmsOver200Frames;
    private long inputUnder10msGapFrames;
    private CallAudioReport.Turn lastObservedTurn;
    private final boolean measureInputSignal;
    private long playbackMaxQueuedBytes;
    private long playbackRejectedPackets;
    private long playbackShellAcceptedBytes;
    private long playbackWrittenBytes;
    private long providerClosedEvents;
    private long providerFailedEvents;
    private long providerInputCommits;
    private long recognitionFailures;
    private long shellFlushMaxMs;
    private long shellLastWriteAgeMs;
    private long shellPlaybackHeadFrames;
    private long shellPlaybackRebuilds;
    private long shellRebuildDroppedBytes;
    private long shellWriteZeroCount;
    private long shellWriteZeroMaxMs;
    private Long signalFramesWhenLastAudioEnded;
    private long userSpeakingEvents;
    private long userSpeechEndedEvents;
    private long userTranscriptFinalEvents;
    private long userTranscriptPartialEvents;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public CallMediaCounters() {
        this(false, 1, null);
    }

    public CallMediaCounters(boolean z) {
        this.measureInputSignal = z;
        this.playbackShellAcceptedBytes = -1L;
        this.shellWriteZeroCount = -1L;
        this.shellWriteZeroMaxMs = -1L;
        this.shellLastWriteAgeMs = -1L;
        this.shellPlaybackHeadFrames = -1L;
        this.shellFlushMaxMs = -1L;
        this.shellPlaybackRebuilds = -1L;
        this.shellRebuildDroppedBytes = -1L;
        this.lastObservedTurn = CallAudioReport.Turn.NONE;
    }

    public /* synthetic */ CallMediaCounters(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public final void inputAccepted(byte[] frame, long acceptedAtNanos) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this.measureInputSignal) {
            int i = 0;
            int iMax = 0;
            long j = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= frame.length) {
                    break;
                }
                int i3 = (frame[i2] << 8) | (frame[i] & UByte.MAX_VALUE);
                iMax = Math.max(iMax, Math.abs(i3));
                long j2 = i3;
                j += j2 * j2;
                i += 2;
            }
            synchronized (this) {
                if (this.inputFramesAccepted > 0) {
                    long jCoerceAtLeast = RangesKt.coerceAtLeast(acceptedAtNanos - this.inputLastFrameNanos, 0L);
                    this.inputMaxGapNanos = Math.max(this.inputMaxGapNanos, jCoerceAtLeast);
                    if (jCoerceAtLeast < TEN_MS_NANOS) {
                        this.inputUnder10msGapFrames++;
                    }
                }
                this.inputLastFrameNanos = acceptedAtNanos;
                this.inputFramesAccepted++;
                this.inputBytesAccepted += (long) frame.length;
                this.inputPeakMax = Math.max(this.inputPeakMax, iMax);
                if (j > ((long) (i / 2)) * 40000) {
                    this.inputRmsOver200Frames++;
                    if (this.inputFirstRmsOver200Frame == 0) {
                        this.inputFirstRmsOver200Frame = this.inputFramesAccepted;
                    }
                    this.inputLastRmsOver200Frame = this.inputFramesAccepted;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final synchronized void outputWritten(int bytes) {
        this.playbackWrittenBytes += (long) bytes;
    }

    public final synchronized void outputQueued(int bytes) {
        this.playbackMaxQueuedBytes = Math.max(this.playbackMaxQueuedBytes, bytes);
    }

    public final synchronized void outputRejected() {
        this.playbackRejectedPackets++;
    }

    public final synchronized void outputShellAccepted(long bytes, long zeroCount, long zeroMaxMs, long lastWriteAgeMs, long playbackHeadFrames, long flushMaxMs, long captureSilencedMs, long playbackRebuilds, long rebuildDroppedBytes) {
        this.playbackShellAcceptedBytes = Math.max(this.playbackShellAcceptedBytes, bytes);
        this.shellWriteZeroCount = Math.max(this.shellWriteZeroCount, zeroCount);
        this.shellWriteZeroMaxMs = Math.max(this.shellWriteZeroMaxMs, zeroMaxMs);
        if (lastWriteAgeMs >= 0) {
            this.shellLastWriteAgeMs = lastWriteAgeMs;
        }
        if (playbackHeadFrames >= 0) {
            this.shellPlaybackHeadFrames = playbackHeadFrames;
        }
        this.shellFlushMaxMs = Math.max(this.shellFlushMaxMs, flushMaxMs);
        this.shellPlaybackRebuilds = Math.max(this.shellPlaybackRebuilds, playbackRebuilds);
        this.shellRebuildDroppedBytes = Math.max(this.shellRebuildDroppedBytes, rebuildDroppedBytes);
        if (captureSilencedMs >= 0) {
            Long l = this.captureSilencedMaxMs;
            this.captureSilencedMaxMs = Long.valueOf(Math.max(l != null ? l.longValue() : 0L, captureSilencedMs));
        }
    }

    public final synchronized String playbackDiagnostic() {
        String str;
        long j = this.assistantAudioBytes;
        if (j != 0 || this.playbackShellAcceptedBytes >= 0) {
            str = "provider_bytes=" + j + " pipe_written_bytes=" + this.playbackWrittenBytes + " peak_queued_bytes=" + this.playbackMaxQueuedBytes + " rejected_packets=" + this.playbackRejectedPackets + " shell_up_bytes=" + this.playbackShellAcceptedBytes + " shell_write_zero_count=" + this.shellWriteZeroCount + " shell_write_zero_max_ms=" + this.shellWriteZeroMaxMs + " shell_last_write_age_ms=" + this.shellLastWriteAgeMs + " shell_playback_head_frames=" + this.shellPlaybackHeadFrames + " shell_flush_max_ms=" + this.shellFlushMaxMs + " shell_playback_rebuilds=" + this.shellPlaybackRebuilds + " shell_rebuild_dropped_bytes=" + this.shellRebuildDroppedBytes;
        } else {
            str = null;
        }
        return str;
    }

    public final synchronized void eventReceived(VolcRealtimeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserSpeaking.INSTANCE)) {
            this.userSpeakingEvents++;
            this.lastObservedTurn = CallAudioReport.Turn.SPEECH_DETECTED;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserSpeechEnded.INSTANCE)) {
            this.userSpeechEndedEvents++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserTranscriptionFailed.INSTANCE)) {
            this.recognitionFailures++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.UserTranscriptionEmpty.INSTANCE)) {
            this.emptyRecognitions++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.InputAudioCommitted.INSTANCE)) {
            this.providerInputCommits++;
        } else if (event instanceof VolcRealtimeEvent.UserTranscript) {
            if (((VolcRealtimeEvent.UserTranscript) event).isFinal()) {
                this.userTranscriptFinalEvents++;
                if (((VolcRealtimeEvent.UserTranscript) event).isCompleteFinal()) {
                    this.completeUserTranscripts++;
                    if (((VolcRealtimeEvent.UserTranscript) event).isCurrentTurn()) {
                        this.lastObservedTurn = CallAudioReport.Turn.TRANSCRIPT_RECEIVED;
                    }
                }
            } else {
                this.userTranscriptPartialEvents++;
                if (((VolcRealtimeEvent.UserTranscript) event).isCurrentTurn()) {
                    this.lastObservedTurn = CallAudioReport.Turn.SPEECH_DETECTED;
                }
            }
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantAudioStarted.INSTANCE)) {
            this.assistantAudioStartedEvents++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantAudioEnded.INSTANCE)) {
            this.assistantAudioEndedEvents++;
            if (this.measureInputSignal) {
                this.framesWhenLastAudioEnded = Long.valueOf(this.inputFramesAccepted);
                this.signalFramesWhenLastAudioEnded = Long.valueOf(this.inputRmsOver200Frames);
            }
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantInterrupted.INSTANCE)) {
            this.assistantInterruptedEvents++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.AssistantTextEnded.INSTANCE)) {
            this.assistantTextEndedEvents++;
        } else if (event instanceof VolcRealtimeEvent.Audio) {
            this.assistantAudioEvents++;
            this.assistantAudioBytes += (long) ((VolcRealtimeEvent.Audio) event).getPcm().length;
            if (!(((VolcRealtimeEvent.Audio) event).getPcm().length == 0) && this.lastObservedTurn == CallAudioReport.Turn.TRANSCRIPT_RECEIVED) {
                this.lastObservedTurn = CallAudioReport.Turn.REPLY_AUDIO_RECEIVED;
            }
        } else if (event instanceof VolcRealtimeEvent.Failed) {
            this.providerFailedEvents++;
        } else if (Intrinsics.areEqual(event, VolcRealtimeEvent.Closed.INSTANCE)) {
            this.providerClosedEvents++;
        }
    }

    public final synchronized CallAudioReport recordReport() {
        Long lValueOf;
        Long lValueOf2;
        if (this.lastObservedTurn == CallAudioReport.Turn.NONE && this.assistantAudioBytes == 0 && this.playbackShellAcceptedBytes < 0 && this.captureSilencedMaxMs == null && this.recognitionFailures == 0 && this.emptyRecognitions == 0 && this.providerInputCommits == 0) {
            return null;
        }
        long j = this.userSpeakingEvents;
        long j2 = this.completeUserTranscripts;
        CallAudioReport.Turn turn = this.lastObservedTurn;
        long j3 = this.assistantAudioBytes;
        long j4 = this.playbackWrittenBytes;
        Long lValueOf3 = Long.valueOf(this.playbackShellAcceptedBytes);
        Long l = Boolean.valueOf((lValueOf3.longValue() > 0L ? 1 : (lValueOf3.longValue() == 0L ? 0 : -1)) >= 0).booleanValue() ? lValueOf3 : null;
        Long l2 = this.framesWhenLastAudioEnded;
        if (l2 != null) {
            lValueOf = Long.valueOf(this.inputFramesAccepted - l2.longValue());
        } else {
            lValueOf = null;
        }
        Long l3 = this.signalFramesWhenLastAudioEnded;
        if (l3 != null) {
            lValueOf2 = Long.valueOf(this.inputRmsOver200Frames - l3.longValue());
        } else {
            lValueOf2 = null;
        }
        return new CallAudioReport(j, j2, turn, j3, j4, l, lValueOf, lValueOf2, this.captureSilencedMaxMs, Long.valueOf(this.recognitionFailures), Long.valueOf(this.emptyRecognitions), Long.valueOf(this.providerInputCommits));
    }

    public final synchronized Map<String, Long> snapshot() {
        return MapsKt.mapOf(TuplesKt.to("input_frames_accepted", Long.valueOf(this.inputFramesAccepted)), TuplesKt.to("input_bytes_accepted", Long.valueOf(this.inputBytesAccepted)), TuplesKt.to("input_peak_max", Long.valueOf(this.inputPeakMax)), TuplesKt.to("input_rms_over_200_frames", Long.valueOf(this.inputRmsOver200Frames)), TuplesKt.to("input_first_rms_over_200_frame", Long.valueOf(this.inputFirstRmsOver200Frame)), TuplesKt.to("input_last_rms_over_200_frame", Long.valueOf(this.inputLastRmsOver200Frame)), TuplesKt.to("input_max_gap_us", Long.valueOf(this.inputMaxGapNanos / ((long) 1000))), TuplesKt.to("input_under_10ms_gap_frames", Long.valueOf(this.inputUnder10msGapFrames)), TuplesKt.to("user_speaking_events", Long.valueOf(this.userSpeakingEvents)), TuplesKt.to("user_speech_ended_events", Long.valueOf(this.userSpeechEndedEvents)), TuplesKt.to("user_transcript_final_events", Long.valueOf(this.userTranscriptFinalEvents)), TuplesKt.to("user_transcript_partial_events", Long.valueOf(this.userTranscriptPartialEvents)), TuplesKt.to("assistant_audio_started_events", Long.valueOf(this.assistantAudioStartedEvents)), TuplesKt.to("assistant_audio_ended_events", Long.valueOf(this.assistantAudioEndedEvents)), TuplesKt.to("assistant_interrupted_events", Long.valueOf(this.assistantInterruptedEvents)), TuplesKt.to("assistant_text_ended_events", Long.valueOf(this.assistantTextEndedEvents)), TuplesKt.to("assistant_audio_events", Long.valueOf(this.assistantAudioEvents)), TuplesKt.to("assistant_audio_bytes", Long.valueOf(this.assistantAudioBytes)), TuplesKt.to("playback_written_bytes", Long.valueOf(this.playbackWrittenBytes)), TuplesKt.to("playback_max_queued_bytes", Long.valueOf(this.playbackMaxQueuedBytes)), TuplesKt.to("playback_rejected_packets", Long.valueOf(this.playbackRejectedPackets)), TuplesKt.to("playback_shell_accepted_bytes", Long.valueOf(this.playbackShellAcceptedBytes)), TuplesKt.to("playback_shell_write_zero_count", Long.valueOf(this.shellWriteZeroCount)), TuplesKt.to("playback_shell_write_zero_max_ms", Long.valueOf(this.shellWriteZeroMaxMs)), TuplesKt.to("playback_shell_last_write_age_ms", Long.valueOf(this.shellLastWriteAgeMs)), TuplesKt.to("playback_shell_head_frames", Long.valueOf(this.shellPlaybackHeadFrames)), TuplesKt.to("playback_shell_flush_max_ms", Long.valueOf(this.shellFlushMaxMs)), TuplesKt.to("playback_shell_rebuilds", Long.valueOf(this.shellPlaybackRebuilds)), TuplesKt.to("playback_shell_rebuild_dropped_bytes", Long.valueOf(this.shellRebuildDroppedBytes)), TuplesKt.to("provider_failed_events", Long.valueOf(this.providerFailedEvents)), TuplesKt.to("provider_closed_events", Long.valueOf(this.providerClosedEvents)));
    }

    /* JADX INFO: compiled from: CallMediaCounters.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallMediaCounters$Companion;", "", "<init>", "()V", "TEN_MS_NANOS", "", "RMS_THRESHOLD_SQUARED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
