package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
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

/* JADX INFO: compiled from: Triggers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"com/wangzan101/mika/core/trigger/TriggerDefinition.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
public /* synthetic */ class TriggerDefinition$$serializer implements GeneratedSerializer<TriggerDefinition> {
    public static final TriggerDefinition$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    private TriggerDefinition$$serializer() {
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        TriggerDefinition$$serializer triggerDefinition$$serializer = new TriggerDefinition$$serializer();
        INSTANCE = triggerDefinition$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.wangzan101.mika.core.trigger.TriggerDefinition", triggerDefinition$$serializer, 21);
        pluginGeneratedSerialDescriptor.addElement("id", false);
        pluginGeneratedSerialDescriptor.addElement("threadId", false);
        pluginGeneratedSerialDescriptor.addElement(TaskService.EXTRA_GOAL, false);
        pluginGeneratedSerialDescriptor.addElement("nextAtMs", false);
        pluginGeneratedSerialDescriptor.addElement("intervalMs", true);
        pluginGeneratedSerialDescriptor.addElement("conditionGoal", true);
        pluginGeneratedSerialDescriptor.addElement(PocketGuardManager.ENABLED, true);
        pluginGeneratedSerialDescriptor.addElement("idleOnly", true);
        pluginGeneratedSerialDescriptor.addElement("lastConditionMet", true);
        pluginGeneratedSerialDescriptor.addElement("reminderText", true);
        pluginGeneratedSerialDescriptor.addElement("calendarTime", true);
        pluginGeneratedSerialDescriptor.addElement("calendarZone", true);
        pluginGeneratedSerialDescriptor.addElement("calendarDays", true);
        pluginGeneratedSerialDescriptor.addElement("notifyWhen", true);
        pluginGeneratedSerialDescriptor.addElement("cooldownMs", true);
        pluginGeneratedSerialDescriptor.addElement("lastValue", true);
        pluginGeneratedSerialDescriptor.addElement("baselineValue", true);
        pluginGeneratedSerialDescriptor.addElement("baselineAtMs", true);
        pluginGeneratedSerialDescriptor.addElement("lastFiredAtMs", true);
        pluginGeneratedSerialDescriptor.addElement("calendarTimes", true);
        pluginGeneratedSerialDescriptor.addElement(TaskService.EXTRA_SOURCE, true);
        descriptor = pluginGeneratedSerialDescriptor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        Lazy[] lazyArr = TriggerDefinition.$childSerializers;
        return new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE, BuiltinSerializersKt.getNullable(BooleanSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), lazyArr[12].getValue(), lazyArr[13].getValue(), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE), lazyArr[19].getValue(), lazyArr[20].getValue()};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final TriggerDefinition deserialize(Decoder decoder) {
        Long l;
        int i;
        String str;
        String str2;
        String str3;
        Long l2;
        TriggerSource triggerSource;
        List list;
        boolean z;
        long j;
        String str4;
        Long l3;
        ConditionNotify conditionNotify;
        String strDecodeStringElement;
        Long l4;
        String str5;
        String str6;
        String strDecodeStringElement2;
        List list2;
        boolean zDecodeBooleanElement;
        String str7;
        Boolean bool;
        int i2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(serialDescriptor);
        Lazy[] lazyArr = TriggerDefinition.$childSerializers;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            String strDecodeStringElement3 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
            strDecodeStringElement2 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
            strDecodeStringElement = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
            long jDecodeLongElement = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
            Long l5 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, null);
            String str8 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
            boolean zDecodeBooleanElement2 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
            Boolean bool2 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, null);
            String str9 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, null);
            String str10 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, null);
            String str11 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, null);
            List list3 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), null);
            ConditionNotify conditionNotify2 = (ConditionNotify) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), null);
            l = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, null);
            String str12 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, null);
            String str13 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, null);
            Long l6 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, null);
            Long l7 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, LongSerializer.INSTANCE, null);
            List list4 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), null);
            triggerSource = (TriggerSource) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 20, (DeserializationStrategy) lazyArr[20].getValue(), null);
            z = zDecodeBooleanElement2;
            conditionNotify = conditionNotify2;
            list2 = list3;
            str6 = str8;
            str = str13;
            str2 = str12;
            str3 = str11;
            str4 = str10;
            l2 = l6;
            list = list4;
            l4 = l7;
            bool = bool2;
            i = 2097151;
            str7 = str9;
            j = jDecodeLongElement;
            l3 = l5;
            str5 = strDecodeStringElement3;
        } else {
            int i3 = 20;
            boolean z2 = true;
            boolean zDecodeBooleanElement3 = false;
            boolean zDecodeBooleanElement4 = false;
            Long l8 = null;
            String str14 = null;
            String str15 = null;
            String strDecodeStringElement4 = null;
            String str16 = null;
            ConditionNotify conditionNotify3 = null;
            List list5 = null;
            String str17 = null;
            String str18 = null;
            Boolean bool3 = null;
            String strDecodeStringElement5 = null;
            String strDecodeStringElement6 = null;
            String str19 = null;
            Long l9 = null;
            Long l10 = null;
            List list6 = null;
            TriggerSource triggerSource2 = null;
            long jDecodeLongElement2 = 0;
            Long l11 = null;
            int i4 = 0;
            while (true) {
                strDecodeStringElement4 = strDecodeStringElement4;
                if (z2) {
                    int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(serialDescriptor);
                    switch (iDecodeElementIndex) {
                        case -1:
                            z2 = false;
                            lazyArr = lazyArr;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 0:
                            l9 = l9;
                            l10 = l10;
                            i4 |= 1;
                            strDecodeStringElement4 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 0);
                            lazyArr = lazyArr;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 1:
                            strDecodeStringElement5 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 1);
                            i4 |= 2;
                            lazyArr = lazyArr;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 2:
                            strDecodeStringElement6 = compositeDecoderBeginStructure.decodeStringElement(serialDescriptor, 2);
                            i4 |= 4;
                            lazyArr = lazyArr;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 3:
                            jDecodeLongElement2 = compositeDecoderBeginStructure.decodeLongElement(serialDescriptor, 3);
                            i4 |= 8;
                            lazyArr = lazyArr;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 4:
                            l11 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 4, LongSerializer.INSTANCE, l11);
                            i4 |= 16;
                            lazyArr = lazyArr;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 5:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            str15 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 5, StringSerializer.INSTANCE, str15);
                            i4 |= 32;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 6:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            zDecodeBooleanElement4 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 6);
                            i4 |= 64;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 7:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            zDecodeBooleanElement3 = compositeDecoderBeginStructure.decodeBooleanElement(serialDescriptor, 7);
                            i4 |= 128;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 8:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            bool3 = (Boolean) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 8, BooleanSerializer.INSTANCE, bool3);
                            i4 |= 256;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 9:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            str18 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 9, StringSerializer.INSTANCE, str18);
                            i4 |= 512;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 10:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            str14 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 10, StringSerializer.INSTANCE, str14);
                            i4 |= 1024;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 11:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            str17 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 11, StringSerializer.INSTANCE, str17);
                            i4 |= 2048;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 12:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            list5 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 12, (DeserializationStrategy) lazyArr[12].getValue(), list5);
                            i4 |= 4096;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 13:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            conditionNotify3 = (ConditionNotify) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 13, (DeserializationStrategy) lazyArr[13].getValue(), conditionNotify3);
                            i4 |= 8192;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 14:
                            l11 = l11;
                            l9 = l9;
                            l10 = l10;
                            l8 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 14, LongSerializer.INSTANCE, l8);
                            i4 |= 16384;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 15:
                            l9 = l9;
                            str16 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 15, StringSerializer.INSTANCE, str16);
                            i2 = 32768;
                            i4 |= i2;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 16:
                            l9 = l9;
                            str19 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 16, StringSerializer.INSTANCE, str19);
                            i2 = 65536;
                            i4 |= i2;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            i3 = 20;
                            l10 = l10;
                            l9 = l9;
                            break;
                        case 17:
                            i4 |= 131072;
                            l11 = l11;
                            l10 = l10;
                            l9 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 17, LongSerializer.INSTANCE, l9);
                            i3 = 20;
                            break;
                        case 18:
                            i4 |= 262144;
                            list6 = list6;
                            l11 = l11;
                            l10 = (Long) compositeDecoderBeginStructure.decodeNullableSerializableElement(serialDescriptor, 18, LongSerializer.INSTANCE, l10);
                            i3 = 20;
                            break;
                        case 19:
                            list6 = (List) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, 19, (DeserializationStrategy) lazyArr[19].getValue(), list6);
                            i4 |= 524288;
                            triggerSource2 = triggerSource2;
                            l11 = l11;
                            i3 = 20;
                            break;
                        case 20:
                            triggerSource2 = (TriggerSource) compositeDecoderBeginStructure.decodeSerializableElement(serialDescriptor, i3, (DeserializationStrategy) lazyArr[i3].getValue(), triggerSource2);
                            i4 |= 1048576;
                            strDecodeStringElement4 = strDecodeStringElement4;
                            l11 = l11;
                            break;
                        default:
                            throw new UnknownFieldException(iDecodeElementIndex);
                    }
                } else {
                    l = l8;
                    i = i4;
                    str = str19;
                    str2 = str16;
                    str3 = str17;
                    l2 = l9;
                    triggerSource = triggerSource2;
                    list = list6;
                    z = zDecodeBooleanElement3;
                    j = jDecodeLongElement2;
                    str4 = str14;
                    l3 = l11;
                    conditionNotify = conditionNotify3;
                    strDecodeStringElement = strDecodeStringElement6;
                    l4 = l10;
                    str5 = strDecodeStringElement4;
                    str6 = str15;
                    strDecodeStringElement2 = strDecodeStringElement5;
                    list2 = list5;
                    zDecodeBooleanElement = zDecodeBooleanElement4;
                    Boolean bool4 = bool3;
                    str7 = str18;
                    bool = bool4;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(serialDescriptor);
        return new TriggerDefinition(i, str5, strDecodeStringElement2, strDecodeStringElement, j, l3, str6, zDecodeBooleanElement, z, bool, str7, str4, str3, list2, conditionNotify, l, str2, str, l2, l4, list, triggerSource, (SerializationConstructorMarker) null);
    }

    @Override // kotlinx.serialization.SerializationStrategy
    public final void serialize(Encoder encoder, TriggerDefinition value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        SerialDescriptor serialDescriptor = descriptor;
        CompositeEncoder compositeEncoderBeginStructure = encoder.beginStructure(serialDescriptor);
        TriggerDefinition.write$Self$core(value, compositeEncoderBeginStructure, serialDescriptor);
        compositeEncoderBeginStructure.endStructure(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }
}
