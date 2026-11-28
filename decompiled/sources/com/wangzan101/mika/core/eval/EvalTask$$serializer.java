package com.wangzan101.mika.core.eval;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/eval/EvalTask.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/eval/EvalTask;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class EvalTask$$serializer implements GeneratedSerializer<EvalTask> {
    public static final EvalTask$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private EvalTask$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        EvalTask$$serializer evalTask$$serializer = new EvalTask$$serializer();
        INSTANCE = evalTask$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.core.eval.EvalTask", evalTask$$serializer, 19);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement(TaskService.EXTRA_GOAL, false);
        pluginGeneratedSerialDescriptor.addElement("apps", false);
        pluginGeneratedSerialDescriptor.addElement("category", false);
        pluginGeneratedSerialDescriptor.addElement("requires", true);
        pluginGeneratedSerialDescriptor.addElement("expect", false);
        pluginGeneratedSerialDescriptor.addElement("checks", false);
        pluginGeneratedSerialDescriptor.addElement("maxSteps", true);
        pluginGeneratedSerialDescriptor.addElement("timeoutSec", true);
        pluginGeneratedSerialDescriptor.addElement("marker", true);
        pluginGeneratedSerialDescriptor.addElement("answers", true);
        pluginGeneratedSerialDescriptor.addElement("probesBefore", true);
        pluginGeneratedSerialDescriptor.addElement(AppsAfterTask.KEY_NOTE, true);
        pluginGeneratedSerialDescriptor.addElement("split", true);
        pluginGeneratedSerialDescriptor.addElement("session", true);
        pluginGeneratedSerialDescriptor.addElement("variants", true);
        pluginGeneratedSerialDescriptor.addElement("channel", true);
        pluginGeneratedSerialDescriptor.addElement("partition", true);
        pluginGeneratedSerialDescriptor.addElement("acceptTakeoverOn", true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = EvalTask.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, lazyArr[2].getValue(), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), lazyArr[6].getValue(), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[10].getValue(), lazyArr[11].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[15].getValue(), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable((KSerializer) lazyArr[18].getValue())};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final EvalTask deserialize(Decoder decoder) {
        Expect expect;
        List list;
        String str;
        String str2;
        List list2;
        String str3;
        String str4;
        String strDecodeStringElement;
        List list3;
        Map map;
        List list4;
        Integer num;
        Integer num2;
        EvalCategory evalCategory;
        int i;
        String str5;
        List list5;
        String str6;
        String str7;
        Map map2;
        String str8;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = EvalTask.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            List list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), null);
            EvalCategory evalCategory2 = (EvalCategory) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), null);
            List list7 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), null);
            Expect expect2 = (Expect) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), null);
            List list8 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), null);
            Integer num3 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, null);
            Integer num4 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            Map map3 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), null);
            Map map4 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, null);
            List list9 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            String str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, null);
            list3 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, (DeserializationStrategy) lazyArr[18].getValue(), null);
            map = map3;
            num = num4;
            list4 = list8;
            num2 = num3;
            list5 = list7;
            expect = expect2;
            i = 524287;
            str5 = str9;
            evalCategory = evalCategory2;
            list = list6;
            str6 = strDecodeStringElement2;
            str7 = str14;
            str2 = str13;
            map2 = map4;
            list2 = list9;
            str4 = str10;
            str = str12;
            str3 = str11;
        } else {
            int i2 = 18;
            boolean z = true;
            Integer num5 = null;
            List list10 = null;
            EvalCategory evalCategory3 = null;
            Map map5 = null;
            String str15 = null;
            expect = null;
            Map map6 = null;
            Integer num6 = null;
            List list11 = null;
            String str16 = null;
            String strDecodeStringElement3 = null;
            String strDecodeStringElement4 = null;
            String str17 = null;
            String str18 = null;
            List list12 = null;
            String str19 = null;
            String str20 = null;
            List list13 = null;
            int i3 = 0;
            list = null;
            while (z) {
                list = list;
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        lazyArr = lazyArr;
                        num5 = num5;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        list = list;
                        z = false;
                        lazyArr = lazyArr;
                        i2 = 18;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        num5 = num5;
                        break;
                    case 0:
                        strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                        i3 |= 1;
                        list = list;
                        lazyArr = lazyArr;
                        i2 = 18;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        num5 = num5;
                        break;
                    case 1:
                        strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                        i3 |= 2;
                        list = list;
                        lazyArr = lazyArr;
                        i2 = 18;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        num5 = num5;
                        break;
                    case 2:
                        num5 = num5;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        lazyArr = lazyArr;
                        list = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 2, (DeserializationStrategy) lazyArr[2].getValue(), list);
                        i3 |= 4;
                        lazyArr = lazyArr;
                        i2 = 18;
                        evalCategory3 = evalCategory3;
                        str20 = str20;
                        num5 = num5;
                        break;
                    case 3:
                        i3 |= 8;
                        num5 = num5;
                        evalCategory3 = (EvalCategory) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 3, (DeserializationStrategy) lazyArr[3].getValue(), evalCategory3);
                        str20 = str20;
                        i2 = 18;
                        break;
                    case 4:
                        str8 = str20;
                        list10 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 4, (DeserializationStrategy) lazyArr[4].getValue(), list10);
                        i3 |= 16;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 5:
                        str8 = str20;
                        expect = (Expect) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 5, (DeserializationStrategy) lazyArr[5].getValue(), expect);
                        i3 |= 32;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 6:
                        str8 = str20;
                        list11 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 6, (DeserializationStrategy) lazyArr[6].getValue(), list11);
                        i3 |= 64;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 7:
                        str8 = str20;
                        num5 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 7, IntSerializer.INSTANCE, num5);
                        i3 |= 128;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 8:
                        str8 = str20;
                        num6 = (Integer) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, IntSerializer.INSTANCE, num6);
                        i3 |= 256;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 9:
                        str8 = str20;
                        str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str15);
                        i3 |= 512;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 10:
                        str8 = str20;
                        map6 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 10, (DeserializationStrategy) lazyArr[10].getValue(), map6);
                        i3 |= 1024;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 11:
                        str8 = str20;
                        map5 = (Map) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 11, (DeserializationStrategy) lazyArr[11].getValue(), map5);
                        i3 |= 2048;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 12:
                        str8 = str20;
                        str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 12, StringSerializer.INSTANCE, str16);
                        i3 |= 4096;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 13:
                        str8 = str20;
                        str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 13, StringSerializer.INSTANCE, str17);
                        i3 |= 8192;
                        str18 = str18;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 14:
                        str8 = str20;
                        str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, StringSerializer.INSTANCE, str18);
                        i3 |= 16384;
                        list12 = list12;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 15:
                        str8 = str20;
                        list12 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 15, (DeserializationStrategy) lazyArr[15].getValue(), list12);
                        i3 |= 32768;
                        str19 = str19;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 16:
                        str8 = str20;
                        str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str19);
                        i3 |= 65536;
                        list = list;
                        evalCategory3 = evalCategory3;
                        i2 = 18;
                        str20 = str8;
                        break;
                    case 17:
                        i3 |= 131072;
                        list13 = list13;
                        evalCategory3 = evalCategory3;
                        str20 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, StringSerializer.INSTANCE, str20);
                        i2 = 18;
                        break;
                    case 18:
                        list13 = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, i2, (DeserializationStrategy) lazyArr[i2].getValue(), list13);
                        i3 |= 262144;
                        list = list;
                        evalCategory3 = evalCategory3;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
            }
            Integer num7 = num5;
            EvalCategory evalCategory4 = evalCategory3;
            str = str18;
            str2 = str19;
            list2 = list12;
            str3 = str17;
            str4 = str16;
            strDecodeStringElement = strDecodeStringElement4;
            list3 = list13;
            map = map6;
            list4 = list11;
            num = num6;
            num2 = num7;
            Map map7 = map5;
            evalCategory = evalCategory4;
            i = i3;
            str5 = str15;
            list5 = list10;
            str6 = strDecodeStringElement3;
            str7 = str20;
            map2 = map7;
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new EvalTask(i, str6, strDecodeStringElement, list, evalCategory, list5, expect, list4, num2, num, str5, map, map2, str4, str3, str, list2, str2, str7, list3, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, EvalTask value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        EvalTask.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
