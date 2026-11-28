package com.wangzan101.mika.core.run.record;

import com.wangzan101.mika.core.learn.replay.Anchors;
import com.wangzan101.mika.core.learn.replay.Anchors$$serializer;
import com.wangzan101.mika.core.learn.replay.Selector;
import com.wangzan101.mika.core.learn.replay.Selector$$serializer;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: RunEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/run/record/RunEvent.ActionTarget.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/run/record/RunEvent$ActionTarget;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class RunEvent$ActionTarget$$serializer implements GeneratedSerializer<RunEvent.ActionTarget> {
    public static final RunEvent$ActionTarget$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private RunEvent$ActionTarget$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        RunEvent$ActionTarget$$serializer runEvent$ActionTarget$$serializer = new RunEvent$ActionTarget$$serializer();
        INSTANCE = runEvent$ActionTarget$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("action_target", runEvent$ActionTarget$$serializer, 12);
        pluginGeneratedSerialDescriptor.addElement("atMs", false);
        pluginGeneratedSerialDescriptor.addElement("step", false);
        pluginGeneratedSerialDescriptor.addElement("tool", false);
        pluginGeneratedSerialDescriptor.addElement("argsJson", false);
        pluginGeneratedSerialDescriptor.addElement("target", false);
        pluginGeneratedSerialDescriptor.addElement("before", false);
        pluginGeneratedSerialDescriptor.addElement("after", false);
        pluginGeneratedSerialDescriptor.addElement("effective", false);
        pluginGeneratedSerialDescriptor.addElement("callId", true);
        pluginGeneratedSerialDescriptor.addElement("protected", true);
        pluginGeneratedSerialDescriptor.addElement(TaskService.EXTRA_SOURCE, true);
        pluginGeneratedSerialDescriptor.addElement("incomplete", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{LongSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(Selector$$serializer.INSTANCE), Anchors$$serializer.INSTANCE, Anchors$$serializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final RunEvent.ActionTarget deserialize(Decoder decoder) {
        String str;
        int i;
        boolean z;
        String str2;
        String str3;
        Anchors anchors;
        Selector selector;
        boolean zDecodeBooleanElement;
        String str4;
        int i2;
        boolean z2;
        Anchors anchors2;
        long j;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        int i3 = 11;
        int i4 = 0;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            Selector selector2 = (Selector) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Selector$$serializer.INSTANCE, null);
            Anchors anchors3 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Anchors$$serializer.INSTANCE, null);
            Anchors anchors4 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, Anchors$$serializer.INSTANCE, null);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            String str5 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, null);
            boolean zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 10);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 11);
            str3 = strDecodeStringElement3;
            z = zDecodeBooleanElement3;
            z2 = zDecodeBooleanElement2;
            anchors = anchors4;
            str4 = strDecodeStringElement2;
            str = str5;
            str2 = strDecodeStringElement;
            i = 4095;
            i2 = iDecodeIntElement;
            anchors2 = anchors3;
            selector = selector2;
            j = jDecodeLongElement;
        } else {
            boolean z3 = true;
            int iDecodeIntElement2 = 0;
            Anchors anchors5 = null;
            String str6 = null;
            Anchors anchors6 = null;
            Selector selector3 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            long jDecodeLongElement2 = 0;
            boolean zDecodeBooleanElement4 = false;
            boolean zDecodeBooleanElement5 = false;
            boolean zDecodeBooleanElement6 = false;
            while (z3) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z3 = false;
                        i3 = 11;
                        break;
                    case 0:
                        jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 0);
                        i4 |= 1;
                        i3 = 11;
                        break;
                    case 1:
                        i4 |= 2;
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i3 = 11;
                        break;
                    case 2:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i4 |= 4;
                        i3 = 11;
                        break;
                    case 3:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i4 |= 8;
                        i3 = 11;
                        break;
                    case 4:
                        selector3 = (Selector) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, Selector$$serializer.INSTANCE, selector3);
                        i4 |= 16;
                        i3 = 11;
                        break;
                    case 5:
                        anchors6 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, Anchors$$serializer.INSTANCE, anchors6);
                        i4 |= 32;
                        i3 = 11;
                        break;
                    case 6:
                        anchors5 = (Anchors) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, Anchors$$serializer.INSTANCE, anchors5);
                        i4 |= 64;
                        break;
                    case 7:
                        zDecodeBooleanElement6 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                        i4 |= 128;
                        break;
                    case 8:
                        str6 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, StringSerializer.INSTANCE, str6);
                        i4 |= 256;
                        break;
                    case 9:
                        zDecodeBooleanElement5 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 9);
                        i4 |= 512;
                        break;
                    case 10:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 10);
                        i4 |= 1024;
                        break;
                    case 11:
                        zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i3);
                        i4 |= 2048;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = str6;
            i = i4;
            z = zDecodeBooleanElement5;
            str2 = strDecodeStringElement4;
            str3 = strDecodeStringElement6;
            anchors = anchors5;
            selector = selector3;
            zDecodeBooleanElement = zDecodeBooleanElement4;
            str4 = strDecodeStringElement5;
            i2 = iDecodeIntElement2;
            z2 = zDecodeBooleanElement6;
            anchors2 = anchors6;
            j = jDecodeLongElement2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new RunEvent.ActionTarget(i, j, i2, str2, str4, selector, anchors2, anchors, z2, str, z, str3, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, RunEvent.ActionTarget value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        RunEvent.ActionTarget.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
