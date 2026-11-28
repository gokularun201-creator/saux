package com.wangzan101.mika.core.export;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: ExportManifest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/export/ExportManifest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/export/ExportManifest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class ExportManifest$$serializer implements GeneratedSerializer<ExportManifest> {
    public static final ExportManifest$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private ExportManifest$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        ExportManifest$$serializer exportManifest$$serializer = new ExportManifest$$serializer();
        INSTANCE = exportManifest$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.core.export.ExportManifest", exportManifest$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("format", true);
        pluginGeneratedSerialDescriptor.addElement("version", true);
        pluginGeneratedSerialDescriptor.addElement("appVersion", false);
        pluginGeneratedSerialDescriptor.addElement("exportedAt", false);
        pluginGeneratedSerialDescriptor.addElement(TaskService.EXTRA_CONVERSATION, false);
        pluginGeneratedSerialDescriptor.addElement("selection", false);
        pluginGeneratedSerialDescriptor.addElement("content", false);
        pluginGeneratedSerialDescriptor.addElement("counts", false);
        pluginGeneratedSerialDescriptor.addElement("entries", false);
        pluginGeneratedSerialDescriptor.addElement("warnings", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = ExportManifest.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, ManifestConversation$$serializer.INSTANCE, ManifestSelection$$serializer.INSTANCE, ManifestContent$$serializer.INSTANCE, ManifestCounts$$serializer.INSTANCE, lazyArr[8].getValue(), lazyArr[9].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final ExportManifest deserialize(Decoder decoder) {
        String str;
        String str2;
        List list;
        List list2;
        String str3;
        ManifestCounts manifestCounts;
        int i;
        ManifestContent manifestContent;
        int i2;
        ManifestSelection manifestSelection;
        ManifestConversation manifestConversation;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = ExportManifest.$childSerializers;
        int i3 = 7;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            int iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            ManifestConversation manifestConversation2 = (ManifestConversation) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, ManifestConversation$$serializer.INSTANCE, null);
            ManifestSelection manifestSelection2 = (ManifestSelection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, ManifestSelection$$serializer.INSTANCE, null);
            ManifestContent manifestContent2 = (ManifestContent) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, ManifestContent$$serializer.INSTANCE, null);
            ManifestCounts manifestCounts2 = (ManifestCounts) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, ManifestCounts$$serializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            manifestCounts = manifestCounts2;
            manifestContent = manifestContent2;
            manifestSelection = manifestSelection2;
            list2 = list3;
            str2 = strDecodeStringElement3;
            i = 1023;
            str = strDecodeStringElement2;
            i2 = iDecodeIntElement;
            manifestConversation = manifestConversation2;
            str3 = strDecodeStringElement;
        } else {
            boolean z = true;
            int i4 = 0;
            List list4 = null;
            ManifestCounts manifestCounts3 = null;
            List list5 = null;
            ManifestContent manifestContent3 = null;
            ManifestSelection manifestSelection3 = null;
            String strDecodeStringElement4 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            ManifestConversation manifestConversation3 = null;
            int iDecodeIntElement2 = 0;
            while (z) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        i4 |= 1;
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 = 7;
                        break;
                    case 1:
                        i4 |= 2;
                        iDecodeIntElement2 = compositeDecoderBeginStructure.decodeIntElement(serialDescriptor, 1);
                        i3 = 7;
                        break;
                    case 2:
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i4 |= 4;
                        i3 = 7;
                        break;
                    case 3:
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i4 |= 8;
                        i3 = 7;
                        break;
                    case 4:
                        manifestConversation3 = (ManifestConversation) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, ManifestConversation$$serializer.INSTANCE, manifestConversation3);
                        i4 |= 16;
                        i3 = 7;
                        break;
                    case 5:
                        manifestSelection3 = (ManifestSelection) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, ManifestSelection$$serializer.INSTANCE, manifestSelection3);
                        i4 |= 32;
                        i3 = 7;
                        break;
                    case 6:
                        manifestContent3 = (ManifestContent) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, ManifestContent$$serializer.INSTANCE, manifestContent3);
                        i4 |= 64;
                        i3 = 7;
                        break;
                    case 7:
                        manifestCounts3 = (ManifestCounts) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, ManifestCounts$$serializer.INSTANCE, manifestCounts3);
                        i4 |= 128;
                        break;
                    case 8:
                        list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), list5);
                        i4 |= 256;
                        break;
                    case 9:
                        list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), list4);
                        i4 |= 512;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            str = strDecodeStringElement5;
            str2 = strDecodeStringElement6;
            list = list4;
            list2 = list5;
            str3 = strDecodeStringElement4;
            manifestCounts = manifestCounts3;
            i = i4;
            int i5 = iDecodeIntElement2;
            manifestContent = manifestContent3;
            i2 = i5;
            ManifestConversation manifestConversation4 = manifestConversation3;
            manifestSelection = manifestSelection3;
            manifestConversation = manifestConversation4;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new ExportManifest(i, str3, i2, str, str2, manifestConversation, manifestSelection, manifestContent, manifestCounts, list2, list, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, ExportManifest value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        ExportManifest.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
