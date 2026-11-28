package com.wangzan101.mika.calls;

import com.wangzan101.mika.cap.phone.shell.ShellService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CallHistory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/calls/CallRecord.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/calls/CallRecord;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class CallRecord$$serializer implements GeneratedSerializer<CallRecord> {
    public static final int $stable;
    public static final CallRecord$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private CallRecord$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        CallRecord$$serializer callRecord$$serializer = new CallRecord$$serializer();
        INSTANCE = callRecord$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.calls.CallRecord", callRecord$$serializer, 12);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("number", false);
        pluginGeneratedSerialDescriptor.addElement("direction", false);
        pluginGeneratedSerialDescriptor.addElement("startedAtMs", false);
        pluginGeneratedSerialDescriptor.addElement("endedAtMs", false);
        pluginGeneratedSerialDescriptor.addElement("result", false);
        pluginGeneratedSerialDescriptor.addElement("transcript", false);
        pluginGeneratedSerialDescriptor.addElement("handled", true);
        pluginGeneratedSerialDescriptor.addElement("task", true);
        pluginGeneratedSerialDescriptor.addElement("audioReport", true);
        pluginGeneratedSerialDescriptor.addElement(ShellService.KEY_COPY_SUMMARY, true);
        pluginGeneratedSerialDescriptor.addElement("summaryStatus", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = CallRecord.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[2].getValue(), LongSerializer.INSTANCE, LongSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[6].getValue(), BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(CallTaskBrief$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(CallAudioReport$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(CallSummary$$serializer.INSTANCE), lazyArr[11].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final CallRecord deserialize(Decoder decoder) {
        CallSummary callSummary;
        CallTaskBrief callTaskBrief;
        CallAudioReport callAudioReport;
        boolean z;
        SummaryStatus summaryStatus;
        CallDirection callDirection;
        int i;
        String str;
        String str2;
        long j;
        String str3;
        List list;
        long j2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = CallRecord.$childSerializers;
        int i2 = 10;
        int i3 = 9;
        int i4 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String str4 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, null);
            CallDirection callDirection2 = (CallDirection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
            long jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 4);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
            List list2 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            CallTaskBrief callTaskBrief2 = (CallTaskBrief) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, CallTaskBrief$$serializer.INSTANCE, null);
            CallAudioReport callAudioReport2 = (CallAudioReport) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, CallAudioReport$$serializer.INSTANCE, null);
            CallSummary callSummary2 = (CallSummary) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, CallSummary$$serializer.INSTANCE, null);
            summaryStatus = (SummaryStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            callSummary = callSummary2;
            callAudioReport = callAudioReport2;
            callTaskBrief = callTaskBrief2;
            callDirection = callDirection2;
            j2 = jDecodeLongElement;
            str = strDecodeStringElement;
            str2 = strDecodeStringElement2;
            z = zDecodeBooleanElement;
            list = list2;
            i = 4095;
            str3 = str4;
            j = jDecodeLongElement2;
        } else {
            int i5 = 11;
            CallSummary callSummary3 = null;
            CallTaskBrief callTaskBrief3 = null;
            CallAudioReport callAudioReport3 = null;
            SummaryStatus summaryStatus2 = null;
            List list3 = null;
            String str5 = null;
            boolean z2 = true;
            long jDecodeLongElement3 = 0;
            long jDecodeLongElement4 = 0;
            CallDirection callDirection3 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            boolean zDecodeBooleanElement2 = false;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i5 = 11;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 0:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i4 |= 1;
                        i5 = 11;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 1:
                        str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, StringSerializer.INSTANCE, str5);
                        i4 |= 2;
                        i5 = 11;
                        i2 = 10;
                        i3 = 9;
                        break;
                    case 2:
                        callDirection3 = (CallDirection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), callDirection3);
                        i4 |= 4;
                        i5 = 11;
                        i2 = 10;
                        break;
                    case 3:
                        jDecodeLongElement3 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                        i4 |= 8;
                        i5 = 11;
                        i2 = 10;
                        break;
                    case 4:
                        jDecodeLongElement4 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 4);
                        i4 |= 16;
                        i5 = 11;
                        i2 = 10;
                        break;
                    case 5:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 5);
                        i4 |= 32;
                        i5 = 11;
                        i2 = 10;
                        break;
                    case 6:
                        list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list3);
                        i4 |= 64;
                        i5 = 11;
                        i2 = 10;
                        break;
                    case 7:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i4 |= 128;
                        break;
                    case 8:
                        callTaskBrief3 = (CallTaskBrief) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, CallTaskBrief$$serializer.INSTANCE, callTaskBrief3);
                        i4 |= 256;
                        break;
                    case 9:
                        callAudioReport3 = (CallAudioReport) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i3, CallAudioReport$$serializer.INSTANCE, callAudioReport3);
                        i4 |= 512;
                        break;
                    case 10:
                        callSummary3 = (CallSummary) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, CallSummary$$serializer.INSTANCE, callSummary3);
                        i4 |= 1024;
                        break;
                    case 11:
                        summaryStatus2 = (SummaryStatus) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i5, (DeserializationStrategy) lazyArr[i5].getValue(), summaryStatus2);
                        i4 |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            String str6 = str5;
            callSummary = callSummary3;
            callTaskBrief = callTaskBrief3;
            callAudioReport = callAudioReport3;
            z = zDecodeBooleanElement2;
            summaryStatus = summaryStatus2;
            callDirection = callDirection3;
            i = i4;
            str = strDecodeStringElement3;
            str2 = strDecodeStringElement4;
            j = jDecodeLongElement4;
            str3 = str6;
            list = list3;
            j2 = jDecodeLongElement3;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new CallRecord(i, str, str3, callDirection, j2, j, str2, list, z, callTaskBrief, callAudioReport, callSummary, summaryStatus, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, CallRecord value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        CallRecord.write$Self$app_release(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
