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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/voice/model/VoiceModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class VoiceModel$$serializer implements GeneratedSerializer<VoiceModel> {
    public static final int $stable;
    public static final VoiceModel$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private VoiceModel$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        VoiceModel$$serializer voiceModel$$serializer = new VoiceModel$$serializer();
        INSTANCE = voiceModel$$serializer;
        $stable = 8;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.voice.model.VoiceModel", voiceModel$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("serviceId", false);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("displayName", false);
        pluginGeneratedSerialDescriptor.addElement("stt", true);
        pluginGeneratedSerialDescriptor.addElement("tts", true);
        pluginGeneratedSerialDescriptor.addElement("realtime", true);
        pluginGeneratedSerialDescriptor.addElement("origin", true);
        pluginGeneratedSerialDescriptor.addElement("guessed", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BuiltinSerializersKt.getNullable(SttBinding$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(TtsBinding$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(RealtimeBinding$$serializer.INSTANCE), VoiceModel.$childSerializers[6].getValue(), BooleanSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final VoiceModel deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        VoiceModelOrigin voiceModelOrigin;
        int i;
        String str;
        RealtimeBinding realtimeBinding;
        TtsBinding ttsBinding;
        String str2;
        SttBinding sttBinding;
        String str3;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = VoiceModel.$childSerializers;
        int i2 = 7;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            SttBinding sttBinding2 = (SttBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, SttBinding$$serializer.INSTANCE, null);
            TtsBinding ttsBinding2 = (TtsBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, TtsBinding$$serializer.INSTANCE, null);
            RealtimeBinding realtimeBinding2 = (RealtimeBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, RealtimeBinding$$serializer.INSTANCE, null);
            i = 255;
            voiceModelOrigin = (VoiceModelOrigin) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            realtimeBinding = realtimeBinding2;
            sttBinding = sttBinding2;
            ttsBinding = ttsBinding2;
            str = strDecodeStringElement3;
            str3 = strDecodeStringElement2;
            str2 = strDecodeStringElement;
        } else {
            boolean z = true;
            boolean zDecodeBooleanElement2 = false;
            VoiceModelOrigin voiceModelOrigin2 = null;
            RealtimeBinding realtimeBinding3 = null;
            TtsBinding ttsBinding3 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            SttBinding sttBinding3 = null;
            int i3 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        i2 = 7;
                        break;
                    case 0:
                        i3 |= 1;
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i2 = 7;
                        break;
                    case 1:
                        i3 |= 2;
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i2 = 7;
                        break;
                    case 2:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i3 |= 4;
                        i2 = 7;
                        break;
                    case 3:
                        sttBinding3 = (SttBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, SttBinding$$serializer.INSTANCE, sttBinding3);
                        i3 |= 8;
                        i2 = 7;
                        break;
                    case 4:
                        ttsBinding3 = (TtsBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, TtsBinding$$serializer.INSTANCE, ttsBinding3);
                        i3 |= 16;
                        i2 = 7;
                        break;
                    case 5:
                        realtimeBinding3 = (RealtimeBinding) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, RealtimeBinding$$serializer.INSTANCE, realtimeBinding3);
                        i3 |= 32;
                        break;
                    case 6:
                        voiceModelOrigin2 = (VoiceModelOrigin) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), voiceModelOrigin2);
                        i3 |= 64;
                        break;
                    case 7:
                        zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, i2);
                        i3 |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            zDecodeBooleanElement = zDecodeBooleanElement2;
            voiceModelOrigin = voiceModelOrigin2;
            i = i3;
            str = strDecodeStringElement6;
            realtimeBinding = realtimeBinding3;
            String str4 = strDecodeStringElement5;
            ttsBinding = ttsBinding3;
            str2 = strDecodeStringElement4;
            sttBinding = sttBinding3;
            str3 = str4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new VoiceModel(i, str2, str3, str, sttBinding, ttsBinding, realtimeBinding, voiceModelOrigin, zDecodeBooleanElement, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, VoiceModel value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        VoiceModel.write$Self$app_release(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
