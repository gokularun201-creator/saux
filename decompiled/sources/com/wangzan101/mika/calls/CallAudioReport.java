package com.wangzan101.mika.calls;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: CallHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0003DEFB\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011B\u008b\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\u0006\u0010'\u001a\u00020(J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0094\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0013HÖ\u0001J\t\u0010;\u001a\u00020(HÖ\u0001J%\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0001¢\u0006\u0002\bCR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b#\u0010\u001fR\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b%\u0010\u001fR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001f¨\u0006G"}, d2 = {"Lcom/wangzan101/mika/calls/CallAudioReport;", "", "speechStarts", "", "completeTranscripts", "lastObservedTurn", "Lcom/wangzan101/mika/calls/CallAudioReport$Turn;", "receivedAudioBytes", "pipeWrittenBytes", "deviceAcceptedBytes", "inputFramesAfterLastReply", "inputSignalFramesAfterLastReply", "captureSilencedMaxMs", "recognitionFailures", "emptyRecognitions", "providerInputCommits", "<init>", "(JJLcom/wangzan101/mika/calls/CallAudioReport$Turn;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJLcom/wangzan101/mika/calls/CallAudioReport$Turn;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSpeechStarts", "()J", "getCompleteTranscripts", "getLastObservedTurn", "()Lcom/wangzan101/mika/calls/CallAudioReport$Turn;", "getReceivedAudioBytes", "getPipeWrittenBytes", "getDeviceAcceptedBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInputFramesAfterLastReply", "getInputSignalFramesAfterLastReply", "getCaptureSilencedMaxMs", "getRecognitionFailures", "getEmptyRecognitions", "getProviderInputCommits", "supportSummary", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(JJLcom/wangzan101/mika/calls/CallAudioReport$Turn;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/wangzan101/mika/calls/CallAudioReport;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Turn", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallAudioReport {
    public static final int $stable = 0;
    private final Long captureSilencedMaxMs;
    private final long completeTranscripts;
    private final Long deviceAcceptedBytes;
    private final Long emptyRecognitions;
    private final Long inputFramesAfterLastReply;
    private final Long inputSignalFramesAfterLastReply;
    private final Turn lastObservedTurn;
    private final long pipeWrittenBytes;
    private final Long providerInputCommits;
    private final long receivedAudioBytes;
    private final Long recognitionFailures;
    private final long speechStarts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallAudioReport$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallAudioReport._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, null, null, null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return Turn.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSpeechStarts() {
        return this.speechStarts;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getRecognitionFailures() {
        return this.recognitionFailures;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getEmptyRecognitions() {
        return this.emptyRecognitions;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getProviderInputCommits() {
        return this.providerInputCommits;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCompleteTranscripts() {
        return this.completeTranscripts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Turn getLastObservedTurn() {
        return this.lastObservedTurn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getReceivedAudioBytes() {
        return this.receivedAudioBytes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getPipeWrittenBytes() {
        return this.pipeWrittenBytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getDeviceAcceptedBytes() {
        return this.deviceAcceptedBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getInputFramesAfterLastReply() {
        return this.inputFramesAfterLastReply;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getInputSignalFramesAfterLastReply() {
        return this.inputSignalFramesAfterLastReply;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCaptureSilencedMaxMs() {
        return this.captureSilencedMaxMs;
    }

    public final CallAudioReport copy(long speechStarts, long completeTranscripts, Turn lastObservedTurn, long receivedAudioBytes, long pipeWrittenBytes, Long deviceAcceptedBytes, Long inputFramesAfterLastReply, Long inputSignalFramesAfterLastReply, Long captureSilencedMaxMs, Long recognitionFailures, Long emptyRecognitions, Long providerInputCommits) {
        Intrinsics.checkNotNullParameter(lastObservedTurn, "lastObservedTurn");
        return new CallAudioReport(speechStarts, completeTranscripts, lastObservedTurn, receivedAudioBytes, pipeWrittenBytes, deviceAcceptedBytes, inputFramesAfterLastReply, inputSignalFramesAfterLastReply, captureSilencedMaxMs, recognitionFailures, emptyRecognitions, providerInputCommits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallAudioReport)) {
            return false;
        }
        CallAudioReport callAudioReport = (CallAudioReport) other;
        return this.speechStarts == callAudioReport.speechStarts && this.completeTranscripts == callAudioReport.completeTranscripts && this.lastObservedTurn == callAudioReport.lastObservedTurn && this.receivedAudioBytes == callAudioReport.receivedAudioBytes && this.pipeWrittenBytes == callAudioReport.pipeWrittenBytes && Intrinsics.areEqual(this.deviceAcceptedBytes, callAudioReport.deviceAcceptedBytes) && Intrinsics.areEqual(this.inputFramesAfterLastReply, callAudioReport.inputFramesAfterLastReply) && Intrinsics.areEqual(this.inputSignalFramesAfterLastReply, callAudioReport.inputSignalFramesAfterLastReply) && Intrinsics.areEqual(this.captureSilencedMaxMs, callAudioReport.captureSilencedMaxMs) && Intrinsics.areEqual(this.recognitionFailures, callAudioReport.recognitionFailures) && Intrinsics.areEqual(this.emptyRecognitions, callAudioReport.emptyRecognitions) && Intrinsics.areEqual(this.providerInputCommits, callAudioReport.providerInputCommits);
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.speechStarts) * 31) + Long.hashCode(this.completeTranscripts)) * 31) + this.lastObservedTurn.hashCode()) * 31) + Long.hashCode(this.receivedAudioBytes)) * 31) + Long.hashCode(this.pipeWrittenBytes)) * 31;
        Long l = this.deviceAcceptedBytes;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.inputFramesAfterLastReply;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.inputSignalFramesAfterLastReply;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.captureSilencedMaxMs;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.recognitionFailures;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.emptyRecognitions;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.providerInputCommits;
        return iHashCode7 + (l7 != null ? l7.hashCode() : 0);
    }

    public String toString() {
        return "CallAudioReport(speechStarts=" + this.speechStarts + ", completeTranscripts=" + this.completeTranscripts + ", lastObservedTurn=" + this.lastObservedTurn + ", receivedAudioBytes=" + this.receivedAudioBytes + ", pipeWrittenBytes=" + this.pipeWrittenBytes + ", deviceAcceptedBytes=" + this.deviceAcceptedBytes + ", inputFramesAfterLastReply=" + this.inputFramesAfterLastReply + ", inputSignalFramesAfterLastReply=" + this.inputSignalFramesAfterLastReply + ", captureSilencedMaxMs=" + this.captureSilencedMaxMs + ", recognitionFailures=" + this.recognitionFailures + ", emptyRecognitions=" + this.emptyRecognitions + ", providerInputCommits=" + this.providerInputCommits + ")";
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallAudioReport$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallAudioReport;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CallAudioReport> serializer() {
            return CallAudioReport$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CallAudioReport(int i, long j, long j2, Turn turn, long j3, long j4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, SerializationConstructorMarker serializationConstructorMarker) {
        if (63 != (i & 63)) {
            PluginExceptionsKt.throwMissingFieldException(i, 63, CallAudioReport$$serializer.INSTANCE.getDescriptor());
        }
        this.speechStarts = j;
        this.completeTranscripts = j2;
        this.lastObservedTurn = turn;
        this.receivedAudioBytes = j3;
        this.pipeWrittenBytes = j4;
        this.deviceAcceptedBytes = l;
        if ((i & 64) == 0) {
            this.inputFramesAfterLastReply = null;
        } else {
            this.inputFramesAfterLastReply = l2;
        }
        if ((i & 128) == 0) {
            this.inputSignalFramesAfterLastReply = null;
        } else {
            this.inputSignalFramesAfterLastReply = l3;
        }
        if ((i & 256) == 0) {
            this.captureSilencedMaxMs = null;
        } else {
            this.captureSilencedMaxMs = l4;
        }
        if ((i & 512) == 0) {
            this.recognitionFailures = null;
        } else {
            this.recognitionFailures = l5;
        }
        if ((i & 1024) == 0) {
            this.emptyRecognitions = null;
        } else {
            this.emptyRecognitions = l6;
        }
        if ((i & 2048) == 0) {
            this.providerInputCommits = null;
        } else {
            this.providerInputCommits = l7;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallAudioReport self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeLongElement(serialDesc, 0, self.speechStarts);
        output.encodeLongElement(serialDesc, 1, self.completeTranscripts);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.lastObservedTurn);
        output.encodeLongElement(serialDesc, 3, self.receivedAudioBytes);
        output.encodeLongElement(serialDesc, 4, self.pipeWrittenBytes);
        output.encodeNullableSerializableElement(serialDesc, 5, LongSerializer.INSTANCE, self.deviceAcceptedBytes);
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.inputFramesAfterLastReply != null) {
            output.encodeNullableSerializableElement(serialDesc, 6, LongSerializer.INSTANCE, self.inputFramesAfterLastReply);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.inputSignalFramesAfterLastReply != null) {
            output.encodeNullableSerializableElement(serialDesc, 7, LongSerializer.INSTANCE, self.inputSignalFramesAfterLastReply);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.captureSilencedMaxMs != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, LongSerializer.INSTANCE, self.captureSilencedMaxMs);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.recognitionFailures != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, LongSerializer.INSTANCE, self.recognitionFailures);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.emptyRecognitions != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, LongSerializer.INSTANCE, self.emptyRecognitions);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.providerInputCommits == null) {
            return;
        }
        output.encodeNullableSerializableElement(serialDesc, 11, LongSerializer.INSTANCE, self.providerInputCommits);
    }

    public CallAudioReport(long j, long j2, Turn lastObservedTurn, long j3, long j4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7) {
        Intrinsics.checkNotNullParameter(lastObservedTurn, "lastObservedTurn");
        this.speechStarts = j;
        this.completeTranscripts = j2;
        this.lastObservedTurn = lastObservedTurn;
        this.receivedAudioBytes = j3;
        this.pipeWrittenBytes = j4;
        this.deviceAcceptedBytes = l;
        this.inputFramesAfterLastReply = l2;
        this.inputSignalFramesAfterLastReply = l3;
        this.captureSilencedMaxMs = l4;
        this.recognitionFailures = l5;
        this.emptyRecognitions = l6;
        this.providerInputCommits = l7;
    }

    public /* synthetic */ CallAudioReport(long j, long j2, Turn turn, long j3, long j4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, turn, j3, j4, l, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? null : l3, (i & 256) != 0 ? null : l4, (i & 512) != 0 ? null : l5, (i & 1024) != 0 ? null : l6, (i & 2048) != 0 ? null : l7);
    }

    public final long getSpeechStarts() {
        return this.speechStarts;
    }

    public final long getCompleteTranscripts() {
        return this.completeTranscripts;
    }

    public final Turn getLastObservedTurn() {
        return this.lastObservedTurn;
    }

    public final long getReceivedAudioBytes() {
        return this.receivedAudioBytes;
    }

    public final long getPipeWrittenBytes() {
        return this.pipeWrittenBytes;
    }

    public final Long getDeviceAcceptedBytes() {
        return this.deviceAcceptedBytes;
    }

    public final Long getInputFramesAfterLastReply() {
        return this.inputFramesAfterLastReply;
    }

    public final Long getInputSignalFramesAfterLastReply() {
        return this.inputSignalFramesAfterLastReply;
    }

    public final Long getCaptureSilencedMaxMs() {
        return this.captureSilencedMaxMs;
    }

    public final Long getRecognitionFailures() {
        return this.recognitionFailures;
    }

    public final Long getEmptyRecognitions() {
        return this.emptyRecognitions;
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/calls/CallAudioReport$Turn;", "", "<init>", "(Ljava/lang/String;I)V", AppKnowledgeDrafter.NOTHING, "SPEECH_DETECTED", "TRANSCRIPT_RECEIVED", "REPLY_AUDIO_RECEIVED", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Turn {
        NONE,
        SPEECH_DETECTED,
        TRANSCRIPT_RECEIVED,
        REPLY_AUDIO_RECEIVED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallAudioReport$Turn$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CallAudioReport.Turn._init_$_anonymous_();
            }
        });

        public static EnumEntries<Turn> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: compiled from: CallHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallAudioReport$Turn$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallAudioReport$Turn;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Turn.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Turn> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.wangzan101.mika.calls.CallAudioReport.Turn", values());
        }
    }

    public final Long getProviderInputCommits() {
        return this.providerInputCommits;
    }

    public final String supportSummary() {
        Object obj;
        long j = this.speechStarts;
        long j2 = this.completeTranscripts;
        String strName = this.lastObservedTurn.name();
        long j3 = this.receivedAudioBytes;
        long j4 = this.pipeWrittenBytes;
        Object obj2 = this.deviceAcceptedBytes;
        if (obj2 == null) {
            obj2 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Object obj3 = this.inputFramesAfterLastReply;
        if (obj3 == null) {
            obj3 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Object obj4 = this.inputSignalFramesAfterLastReply;
        if (obj4 == null) {
            obj4 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Object obj5 = this.captureSilencedMaxMs;
        if (obj5 == null) {
            obj5 = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Object obj6 = this.recognitionFailures;
        if (obj6 == null) {
            obj6 = EnvironmentCompat.MEDIA_UNKNOWN;
            obj = obj6;
        } else {
            obj = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Object obj7 = this.emptyRecognitions;
        if (obj7 == null) {
            obj7 = obj;
        }
        Long l = this.providerInputCommits;
        if (l != null) {
            obj = l;
        }
        return "Mika audio: speech_starts=" + j + " complete_transcripts=" + j2 + " last_observed_turn=" + strName + " reply_bytes=" + j3 + " pipe_bytes=" + j4 + " device_bytes=" + obj2 + " input_frames_after_audio_done=" + obj3 + " input_frames_rms_gt_200_after_audio_done=" + obj4 + " android_silenced_max_ms=" + obj5 + " asr_failures=" + obj6 + " asr_empty=" + obj7 + " provider_input_commits=" + obj;
    }
}
