package com.wangzan101.mika.core.cap.wechat;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: WechatApi.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/cap/wechat/WechatItem.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/cap/wechat/WechatItem;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class WechatItem$$serializer implements GeneratedSerializer<WechatItem> {
    public static final WechatItem$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private WechatItem$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        WechatItem$$serializer wechatItem$$serializer = new WechatItem$$serializer();
        INSTANCE = wechatItem$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.core.cap.wechat.WechatItem", wechatItem$$serializer, 5);
        pluginGeneratedSerialDescriptor.addElement("type", true);
        pluginGeneratedSerialDescriptor.addElement("text_item", true);
        pluginGeneratedSerialDescriptor.addElement("image_item", true);
        pluginGeneratedSerialDescriptor.addElement("ref_msg", true);
        pluginGeneratedSerialDescriptor.addElement("msg_id", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        return new KSerializer[]{IntSerializer.INSTANCE, BuiltinSerializersKt.getNullable(WechatText$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(WechatImage$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(WechatReference$$serializer.INSTANCE), BuiltinSerializersKt.getNullable(FlexibleStringSerializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final WechatItem deserialize(Decoder decoder) {
        int i;
        int i2;
        WechatText wechatText;
        WechatImage wechatImage;
        WechatReference wechatReference;
        String str;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
            WechatText wechatText2 = (WechatText) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, WechatText$$serializer.INSTANCE, null);
            WechatImage wechatImage2 = (WechatImage) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, WechatImage$$serializer.INSTANCE, null);
            i = iDecodeIntElement;
            wechatReference = (WechatReference) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, WechatReference$$serializer.INSTANCE, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, FlexibleStringSerializer.INSTANCE, null);
            wechatImage = wechatImage2;
            wechatText = wechatText2;
            i2 = 31;
        } else {
            boolean z = true;
            int iDecodeIntElement2 = 0;
            WechatText wechatText3 = null;
            WechatImage wechatImage3 = null;
            WechatReference wechatReference2 = null;
            String str2 = null;
            int i3 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                if (iDecodeElementIndex == -1) {
                    z = false;
                } else if (iDecodeElementIndex == 0) {
                    iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 0);
                    i3 |= 1;
                } else if (iDecodeElementIndex == 1) {
                    wechatText3 = (WechatText) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 1, WechatText$$serializer.INSTANCE, wechatText3);
                    i3 |= 2;
                } else if (iDecodeElementIndex == 2) {
                    wechatImage3 = (WechatImage) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 2, WechatImage$$serializer.INSTANCE, wechatImage3);
                    i3 |= 4;
                } else if (iDecodeElementIndex == 3) {
                    wechatReference2 = (WechatReference) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 3, WechatReference$$serializer.INSTANCE, wechatReference2);
                    i3 |= 8;
                } else {
                    if (iDecodeElementIndex != 4) {
                        throw new UnknownFieldException(iDecodeElementIndex);
                    }
                    str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, FlexibleStringSerializer.INSTANCE, str2);
                    i3 |= 16;
                }
            }
            i = iDecodeIntElement2;
            i2 = i3;
            wechatText = wechatText3;
            wechatImage = wechatImage3;
            wechatReference = wechatReference2;
            str = str2;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new WechatItem(i2, i, wechatText, wechatImage, wechatReference, str, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, WechatItem value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        WechatItem.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
