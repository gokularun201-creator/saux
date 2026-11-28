package com.wangzan101.mika.calls;

import com.wangzan101.mika.cap.phone.shell.ShellService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CallHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0002MNB\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019B\u0093\u0001\b\u0010\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0018\u0010\u001eJ\b\u00104\u001a\u00020\u0003H\u0016J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010@\u001a\u00020\u0017HÆ\u0003J\u008f\u0001\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017HÆ\u0001J\u0013\u0010B\u001a\u00020\u000f2\b\u0010C\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010D\u001a\u00020\u001bHÖ\u0001J%\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0001¢\u0006\u0002\bLR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010 R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103¨\u0006O"}, d2 = {"Lcom/wangzan101/mika/calls/CallRecord;", "", "id", "", "number", "direction", "Lcom/wangzan101/mika/calls/CallDirection;", "startedAtMs", "", "endedAtMs", "result", "transcript", "", "Lcom/wangzan101/mika/calls/CallTranscriptLine;", "handled", "", "task", "Lcom/wangzan101/mika/calls/CallTaskBrief;", "audioReport", "Lcom/wangzan101/mika/calls/CallAudioReport;", ShellService.KEY_COPY_SUMMARY, "Lcom/wangzan101/mika/calls/CallSummary;", "summaryStatus", "Lcom/wangzan101/mika/calls/SummaryStatus;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallDirection;JJLjava/lang/String;Ljava/util/List;ZLcom/wangzan101/mika/calls/CallTaskBrief;Lcom/wangzan101/mika/calls/CallAudioReport;Lcom/wangzan101/mika/calls/CallSummary;Lcom/wangzan101/mika/calls/SummaryStatus;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallDirection;JJLjava/lang/String;Ljava/util/List;ZLcom/wangzan101/mika/calls/CallTaskBrief;Lcom/wangzan101/mika/calls/CallAudioReport;Lcom/wangzan101/mika/calls/CallSummary;Lcom/wangzan101/mika/calls/SummaryStatus;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getNumber", "getDirection", "()Lcom/wangzan101/mika/calls/CallDirection;", "getStartedAtMs", "()J", "getEndedAtMs", "getResult", "getTranscript", "()Ljava/util/List;", "getHandled", "()Z", "getTask", "()Lcom/wangzan101/mika/calls/CallTaskBrief;", "getAudioReport", "()Lcom/wangzan101/mika/calls/CallAudioReport;", "getSummary", "()Lcom/wangzan101/mika/calls/CallSummary;", "getSummaryStatus", "()Lcom/wangzan101/mika/calls/SummaryStatus;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallRecord {
    private final CallAudioReport audioReport;
    private final CallDirection direction;
    private final long endedAtMs;
    private final boolean handled;
    private final String id;
    private final String number;
    private final String result;
    private final long startedAtMs;
    private final CallSummary summary;
    private final SummaryStatus summaryStatus;
    private final CallTaskBrief task;
    private final List<CallTranscriptLine> transcript;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallRecord$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallRecord._childSerializers$_anonymous_();
        }
    }), null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallRecord$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallRecord._childSerializers$_anonymous_$0();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallRecord$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallRecord._childSerializers$_anonymous_$1();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.wangzan101.mika.calls.CallDirection", CallDirection.values());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new ArrayListSerializer(CallTranscriptLine$$serializer.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
        return SummaryStatus.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CallAudioReport getAudioReport() {
        return this.audioReport;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final CallSummary getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final SummaryStatus getSummaryStatus() {
        return this.summaryStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CallDirection getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEndedAtMs() {
        return this.endedAtMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final List<CallTranscriptLine> component7() {
        return this.transcript;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHandled() {
        return this.handled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CallTaskBrief getTask() {
        return this.task;
    }

    public final CallRecord copy(String id, String number, CallDirection direction, long startedAtMs, long endedAtMs, String result, List<CallTranscriptLine> transcript, boolean handled, CallTaskBrief task, CallAudioReport audioReport, CallSummary summary, SummaryStatus summaryStatus) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(summaryStatus, "summaryStatus");
        return new CallRecord(id, number, direction, startedAtMs, endedAtMs, result, transcript, handled, task, audioReport, summary, summaryStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallRecord)) {
            return false;
        }
        CallRecord callRecord = (CallRecord) other;
        return Intrinsics.areEqual(this.id, callRecord.id) && Intrinsics.areEqual(this.number, callRecord.number) && this.direction == callRecord.direction && this.startedAtMs == callRecord.startedAtMs && this.endedAtMs == callRecord.endedAtMs && Intrinsics.areEqual(this.result, callRecord.result) && Intrinsics.areEqual(this.transcript, callRecord.transcript) && this.handled == callRecord.handled && Intrinsics.areEqual(this.task, callRecord.task) && Intrinsics.areEqual(this.audioReport, callRecord.audioReport) && Intrinsics.areEqual(this.summary, callRecord.summary) && this.summaryStatus == callRecord.summaryStatus;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.number;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.direction.hashCode()) * 31) + Long.hashCode(this.startedAtMs)) * 31) + Long.hashCode(this.endedAtMs)) * 31) + this.result.hashCode()) * 31) + this.transcript.hashCode()) * 31) + Boolean.hashCode(this.handled)) * 31;
        CallTaskBrief callTaskBrief = this.task;
        int iHashCode3 = (iHashCode2 + (callTaskBrief == null ? 0 : callTaskBrief.hashCode())) * 31;
        CallAudioReport callAudioReport = this.audioReport;
        int iHashCode4 = (iHashCode3 + (callAudioReport == null ? 0 : callAudioReport.hashCode())) * 31;
        CallSummary callSummary = this.summary;
        return ((iHashCode4 + (callSummary != null ? callSummary.hashCode() : 0)) * 31) + this.summaryStatus.hashCode();
    }

    /* JADX INFO: compiled from: CallHistory.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/calls/CallRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallRecord;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CallRecord> serializer() {
            return CallRecord$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ CallRecord(int i, String str, String str2, CallDirection callDirection, long j, long j2, String str3, List list, boolean z, CallTaskBrief callTaskBrief, CallAudioReport callAudioReport, CallSummary callSummary, SummaryStatus summaryStatus, SerializationConstructorMarker serializationConstructorMarker) {
        if (127 != (i & 127)) {
            PluginExceptionsKt.throwMissingFieldException(i, 127, CallRecord$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.number = str2;
        this.direction = callDirection;
        this.startedAtMs = j;
        this.endedAtMs = j2;
        this.result = str3;
        this.transcript = list;
        this.handled = (i & 128) == 0 ? false : z;
        if ((i & 256) == 0) {
            this.task = null;
        } else {
            this.task = callTaskBrief;
        }
        if ((i & 512) == 0) {
            this.audioReport = null;
        } else {
            this.audioReport = callAudioReport;
        }
        if ((i & 1024) == 0) {
            this.summary = null;
        } else {
            this.summary = callSummary;
        }
        this.summaryStatus = (i & 2048) == 0 ? SummaryStatus.NOT_REQUESTED : summaryStatus;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallRecord self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.id);
        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.number);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.direction);
        output.encodeLongElement(serialDesc, 3, self.startedAtMs);
        output.encodeLongElement(serialDesc, 4, self.endedAtMs);
        output.encodeStringElement(serialDesc, 5, self.result);
        output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.transcript);
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.handled) {
            output.encodeBooleanElement(serialDesc, 7, self.handled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || self.task != null) {
            output.encodeNullableSerializableElement(serialDesc, 8, CallTaskBrief$$serializer.INSTANCE, self.task);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || self.audioReport != null) {
            output.encodeNullableSerializableElement(serialDesc, 9, CallAudioReport$$serializer.INSTANCE, self.audioReport);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.summary != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, CallSummary$$serializer.INSTANCE, self.summary);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 11) && self.summaryStatus == SummaryStatus.NOT_REQUESTED) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 11, lazyArr[11].getValue(), self.summaryStatus);
    }

    public CallRecord(String id, String str, CallDirection direction, long j, long j2, String result, List<CallTranscriptLine> transcript, boolean z, CallTaskBrief callTaskBrief, CallAudioReport callAudioReport, CallSummary callSummary, SummaryStatus summaryStatus) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(transcript, "transcript");
        Intrinsics.checkNotNullParameter(summaryStatus, "summaryStatus");
        this.id = id;
        this.number = str;
        this.direction = direction;
        this.startedAtMs = j;
        this.endedAtMs = j2;
        this.result = result;
        this.transcript = transcript;
        this.handled = z;
        this.task = callTaskBrief;
        this.audioReport = callAudioReport;
        this.summary = callSummary;
        this.summaryStatus = summaryStatus;
    }

    public final String getId() {
        return this.id;
    }

    public final String getNumber() {
        return this.number;
    }

    public final CallDirection getDirection() {
        return this.direction;
    }

    public final long getStartedAtMs() {
        return this.startedAtMs;
    }

    public final long getEndedAtMs() {
        return this.endedAtMs;
    }

    public final String getResult() {
        return this.result;
    }

    public final List<CallTranscriptLine> getTranscript() {
        return this.transcript;
    }

    public final boolean getHandled() {
        return this.handled;
    }

    public final CallTaskBrief getTask() {
        return this.task;
    }

    public final CallAudioReport getAudioReport() {
        return this.audioReport;
    }

    public final CallSummary getSummary() {
        return this.summary;
    }

    public /* synthetic */ CallRecord(String str, String str2, CallDirection callDirection, long j, long j2, String str3, List list, boolean z, CallTaskBrief callTaskBrief, CallAudioReport callAudioReport, CallSummary callSummary, SummaryStatus summaryStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, callDirection, j, j2, str3, list, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : callTaskBrief, (i & 512) != 0 ? null : callAudioReport, (i & 1024) != 0 ? null : callSummary, (i & 2048) != 0 ? SummaryStatus.NOT_REQUESTED : summaryStatus);
    }

    public final SummaryStatus getSummaryStatus() {
        return this.summaryStatus;
    }

    public String toString() {
        return "CallRecord(direction=" + this.direction + ", result=" + this.result + ")";
    }
}
