package com.wangzan101.mika.voice.model;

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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/voice/model/VoiceSelections.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceSelections;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class VoiceSelections$$serializer implements GeneratedSerializer<VoiceSelections> {
    public static final int $stable;
    public static final VoiceSelections$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private VoiceSelections$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        VoiceSelections$$serializer voiceSelections$$serializer = new VoiceSelections$$serializer();
        INSTANCE = voiceSelections$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.voice.model.VoiceSelections", voiceSelections$$serializer, 14);
        pluginGeneratedSerialDescriptor.addElement("stt", true);
        pluginGeneratedSerialDescriptor.addElement("tts", true);
        pluginGeneratedSerialDescriptor.addElement("realtime", true);
        pluginGeneratedSerialDescriptor.addElement("callRealtime", true);
        pluginGeneratedSerialDescriptor.addElement("callSpeaker", true);
        pluginGeneratedSerialDescriptor.addElement("engine", true);
        pluginGeneratedSerialDescriptor.addElement("think", true);
        pluginGeneratedSerialDescriptor.addElement("silenceMs", true);
        pluginGeneratedSerialDescriptor.addElement("bargeIn", true);
        pluginGeneratedSerialDescriptor.addElement("idleMinutes", true);
        pluginGeneratedSerialDescriptor.addElement("callEngine", true);
        pluginGeneratedSerialDescriptor.addElement("callStt", true);
        pluginGeneratedSerialDescriptor.addElement("callTts", true);
        pluginGeneratedSerialDescriptor.addElement("callTtsVoice", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = VoiceSelections.$childSerializers;
        return new KSerializer[]{lazyArr[0].getValue(), BuiltinSerializersKt.getNullable(VoiceModelRef$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(VoiceModelRef$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(VoiceModelRef$$serializer.INSTANCE), StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[5].getValue()), lazyArr[6].getValue(), IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable((KSerializer) lazyArr[10].getValue()), BuiltinSerializersKt.getNullable(VoiceModelRef$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(VoiceModelRef$$serializer.INSTANCE), StringSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final VoiceSelections deserialize(Decoder decoder) {
        VoiceModelRef voiceModelRef;
        ThinkModel thinkModel;
        VoiceModelRef voiceModelRef2;
        VoiceModelRef voiceModelRef3;
        CallEngine callEngine;
        String str;
        String strDecodeStringElement;
        int i;
        int i2;
        boolean z;
        VoiceModelRef voiceModelRef4;
        VoiceModelRef voiceModelRef5;
        CallEngine callEngine2;
        int i3;
        SttSelection sttSelection;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = VoiceSelections.$childSerializers;
        int i4 = 10;
        SttSelection sttSelection2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            SttSelection sttSelection3 = (SttSelection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), null);
            VoiceModelRef voiceModelRef6 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, VoiceModelRef$$serializer.INSTANCE, null);
            VoiceModelRef voiceModelRef7 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, VoiceModelRef$$serializer.INSTANCE, null);
            VoiceModelRef voiceModelRef8 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, VoiceModelRef$$serializer.INSTANCE, null);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
            CallEngine callEngine3 = (CallEngine) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            ThinkModel thinkModel2 = (ThinkModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 7);
            boolean zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
            int iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 9);
            CallEngine callEngine4 = (CallEngine) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            VoiceModelRef voiceModelRef9 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, VoiceModelRef$$serializer.INSTANCE, null);
            voiceModelRef = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, VoiceModelRef$$serializer.INSTANCE, null);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 13);
            i = iDecodeIntElement2;
            i2 = iDecodeIntElement;
            z = zDecodeBooleanElement;
            voiceModelRef3 = voiceModelRef9;
            callEngine = callEngine4;
            sttSelection = sttSelection3;
            voiceModelRef2 = voiceModelRef8;
            thinkModel = thinkModel2;
            i3 = 16383;
            str = strDecodeStringElement2;
            callEngine2 = callEngine3;
            voiceModelRef5 = voiceModelRef6;
            voiceModelRef4 = voiceModelRef7;
        } else {
            int i5 = 13;
            boolean z2 = true;
            int i6 = 0;
            int iDecodeIntElement3 = 0;
            int iDecodeIntElement4 = 0;
            boolean zDecodeBooleanElement2 = false;
            VoiceModelRef voiceModelRef10 = null;
            VoiceModelRef voiceModelRef11 = null;
            VoiceModelRef voiceModelRef12 = null;
            CallEngine callEngine5 = null;
            ThinkModel thinkModel3 = null;
            VoiceModelRef voiceModelRef13 = null;
            VoiceModelRef voiceModelRef14 = null;
            CallEngine callEngine6 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            while (z2) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z2 = false;
                        i5 = 13;
                        break;
                    case 0:
                        sttSelection2 = (SttSelection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 0, (DeserializationStrategy) lazyArr[0].getValue(), sttSelection2);
                        i6 |= 1;
                        i5 = 13;
                        i4 = 10;
                        break;
                    case 1:
                        voiceModelRef11 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, VoiceModelRef$$serializer.INSTANCE, voiceModelRef11);
                        i6 |= 2;
                        i5 = 13;
                        i4 = 10;
                        break;
                    case 2:
                        voiceModelRef10 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, VoiceModelRef$$serializer.INSTANCE, voiceModelRef10);
                        i6 |= 4;
                        i5 = 13;
                        i4 = 10;
                        break;
                    case 3:
                        voiceModelRef13 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, VoiceModelRef$$serializer.INSTANCE, voiceModelRef13);
                        i6 |= 8;
                        i5 = 13;
                        i4 = 10;
                        break;
                    case 4:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 4);
                        i6 |= 16;
                        i5 = 13;
                        break;
                    case 5:
                        callEngine5 = (CallEngine) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), callEngine5);
                        i6 |= 32;
                        i5 = 13;
                        break;
                    case 6:
                        thinkModel3 = (ThinkModel) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), thinkModel3);
                        i6 |= 64;
                        i5 = 13;
                        break;
                    case 7:
                        iDecodeIntElement4 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 7);
                        i6 |= 128;
                        i5 = 13;
                        break;
                    case 8:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 8);
                        i6 |= 256;
                        i5 = 13;
                        break;
                    case 9:
                        iDecodeIntElement3 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 9);
                        i6 |= 512;
                        i5 = 13;
                        break;
                    case 10:
                        callEngine6 = (CallEngine) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i4, (DeserializationStrategy) lazyArr[i4].getValue(), callEngine6);
                        i6 |= 1024;
                        i5 = 13;
                        break;
                    case 11:
                        voiceModelRef14 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, VoiceModelRef$$serializer.INSTANCE, voiceModelRef14);
                        i6 |= 2048;
                        i5 = 13;
                        break;
                    case 12:
                        voiceModelRef12 = (VoiceModelRef) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, VoiceModelRef$$serializer.INSTANCE, voiceModelRef12);
                        i6 |= 4096;
                        i5 = 13;
                        break;
                    case 13:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, i5);
                        i6 |= 8192;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            voiceModelRef = voiceModelRef12;
            thinkModel = thinkModel3;
            voiceModelRef2 = voiceModelRef13;
            voiceModelRef3 = voiceModelRef14;
            callEngine = callEngine6;
            str = strDecodeStringElement3;
            strDecodeStringElement = strDecodeStringElement4;
            i = iDecodeIntElement3;
            i2 = iDecodeIntElement4;
            z = zDecodeBooleanElement2;
            voiceModelRef4 = voiceModelRef10;
            voiceModelRef5 = voiceModelRef11;
            callEngine2 = callEngine5;
            i3 = i6;
            sttSelection = sttSelection2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new VoiceSelections(i3, sttSelection, voiceModelRef5, voiceModelRef4, voiceModelRef2, str, callEngine2, thinkModel, i2, z, i, callEngine, voiceModelRef3, voiceModelRef, strDecodeStringElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, VoiceSelections value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        VoiceSelections.write$Self$app_release(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
