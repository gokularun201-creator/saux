package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import java.util.Map;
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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: KnowledgeIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/learn/knowledge/IndexEntry.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/learn/knowledge/IndexEntry;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class IndexEntry$$serializer implements GeneratedSerializer<IndexEntry> {
    public static final IndexEntry$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private IndexEntry$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        IndexEntry$$serializer indexEntry$$serializer = new IndexEntry$$serializer();
        INSTANCE = indexEntry$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.core.learn.knowledge.IndexEntry", indexEntry$$serializer, 17);
        pluginGeneratedSerialDescriptor.addElement("kind", false);
        pluginGeneratedSerialDescriptor.addElement("name", false);
        pluginGeneratedSerialDescriptor.addElement("display", false);
        pluginGeneratedSerialDescriptor.addElement("description", false);
        pluginGeneratedSerialDescriptor.addElement("packages", true);
        pluginGeneratedSerialDescriptor.addElement("domains", true);
        pluginGeneratedSerialDescriptor.addElement("aliases", true);
        pluginGeneratedSerialDescriptor.addElement("terms", true);
        pluginGeneratedSerialDescriptor.addElement("apps", true);
        pluginGeneratedSerialDescriptor.addElement("sites", true);
        pluginGeneratedSerialDescriptor.addElement(AbstractCircuitBreaker.PROPERTY_NAME, true);
        pluginGeneratedSerialDescriptor.addElement("mode", true);
        pluginGeneratedSerialDescriptor.addElement("pace", true);
        pluginGeneratedSerialDescriptor.addElement("links", true);
        pluginGeneratedSerialDescriptor.addElement("packageAliases", true);
        pluginGeneratedSerialDescriptor.addElement("files", true);
        pluginGeneratedSerialDescriptor.addElement(RootControl.KEY_COMMANDS, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = IndexEntry.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), lazyArr[7].getValue(), lazyArr[8].getValue(), lazyArr[9].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[13].getValue(), lazyArr[14].getValue(), lazyArr[15].getValue(), lazyArr[16].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final IndexEntry deserialize(Decoder decoder) {
        String str;
        String str2;
        String str3;
        String str4;
        List list;
        List list2;
        List list3;
        String str5;
        String str6;
        List list4;
        List list5;
        Map map;
        List list6;
        List list7;
        int i;
        List list8;
        String str7;
        List list9;
        List list10;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = IndexEntry.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            String strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
            List list11 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            List list12 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            List list13 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            List list14 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), null);
            List list15 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), null);
            List list16 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            List list17 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            Map map2 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), null);
            List list18 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            map = map2;
            list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 16, (DeserializationStrategy) lazyArr[16].getValue(), null);
            list3 = list18;
            list8 = list15;
            list7 = list16;
            str4 = strDecodeStringElement3;
            list6 = list12;
            str6 = strDecodeStringElement2;
            list4 = list11;
            str7 = strDecodeStringElement4;
            str5 = strDecodeStringElement;
            list5 = list17;
            str3 = str8;
            i = 131071;
            list = list14;
            list2 = list13;
            str = str10;
            str2 = str9;
        } else {
            int i2 = 16;
            Map map3 = null;
            List list19 = null;
            List list20 = null;
            String str11 = null;
            List list21 = null;
            List list22 = null;
            String str12 = null;
            String str13 = null;
            List list23 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            String strDecodeStringElement7 = null;
            String strDecodeStringElement8 = null;
            List list24 = null;
            List list25 = null;
            boolean z = true;
            int i3 = 0;
            List list26 = null;
            List list27 = null;
            while (z) {
                List list28 = list26;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        lazyArr = lazyArr;
                        map3 = map3;
                        list27 = list27;
                        list26 = list28;
                        z = false;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 0:
                        list10 = list28;
                        strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        list26 = list10;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 1:
                        list10 = list28;
                        strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i3 |= 2;
                        list26 = list10;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 2:
                        list10 = list28;
                        strDecodeStringElement7 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                        i3 |= 4;
                        list26 = list10;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 3:
                        list10 = list28;
                        strDecodeStringElement8 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 3);
                        i3 |= 8;
                        list26 = list10;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 4:
                        list10 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list28);
                        i3 |= 16;
                        list26 = list10;
                        lazyArr = lazyArr;
                        i2 = 16;
                        list27 = list27;
                        map3 = map3;
                        break;
                    case 5:
                        i3 |= 32;
                        map3 = map3;
                        i2 = 16;
                        list27 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), list27);
                        list26 = list28;
                        break;
                    case 6:
                        list20 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list20);
                        i3 |= 64;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 7:
                        list19 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 7, (DeserializationStrategy) lazyArr[7].getValue(), list19);
                        i3 |= 128;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 8:
                        list21 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 8, (DeserializationStrategy) lazyArr[8].getValue(), list21);
                        i3 |= 256;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 9:
                        list23 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 9, (DeserializationStrategy) lazyArr[9].getValue(), list23);
                        i3 |= 512;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 10:
                        str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str13);
                        i3 |= 1024;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 11:
                        str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str12);
                        i3 |= 2048;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 12:
                        str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str11);
                        i3 |= 4096;
                        map3 = map3;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 13:
                        list27 = list27;
                        list22 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), list22);
                        i3 |= 8192;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 14:
                        list27 = list27;
                        map3 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 14, (DeserializationStrategy) lazyArr[14].getValue(), map3);
                        i3 |= 16384;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 15:
                        list27 = list27;
                        list25 = list25;
                        list24 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), list24);
                        i3 |= 32768;
                        list26 = list28;
                        list27 = list27;
                        i2 = 16;
                        break;
                    case 16:
                        list25 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list25);
                        i3 |= 65536;
                        list26 = list28;
                        list27 = list27;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Map map4 = map3;
            List list29 = list27;
            str = str11;
            str2 = str12;
            str3 = str13;
            str4 = strDecodeStringElement7;
            list = list19;
            list2 = list20;
            list3 = list24;
            str5 = strDecodeStringElement5;
            str6 = strDecodeStringElement6;
            list4 = list26;
            list5 = list22;
            map = map4;
            list6 = list29;
            list7 = list23;
            i = i3;
            list8 = list21;
            str7 = strDecodeStringElement8;
            list9 = list25;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new IndexEntry(i, str5, str6, str4, str7, list4, list6, list2, list, list8, list7, str3, str2, str, list5, map, list3, list9, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, IndexEntry value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        IndexEntry.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
