package com.wangzan101.mika.voice.model;

import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: VoiceCatalog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002?@BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011Bi\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0010\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u00100\u001a\u00020\rHÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003J_\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00103\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0013HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001J%\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00002\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\b>R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModel;", "", "serviceId", "", "id", "displayName", "stt", "Lcom/wangzan101/mika/voice/model/SttBinding;", "tts", "Lcom/wangzan101/mika/voice/model/TtsBinding;", "realtime", "Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "origin", "Lcom/wangzan101/mika/voice/model/VoiceModelOrigin;", "guessed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/SttBinding;Lcom/wangzan101/mika/voice/model/TtsBinding;Lcom/wangzan101/mika/voice/model/RealtimeBinding;Lcom/wangzan101/mika/voice/model/VoiceModelOrigin;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/SttBinding;Lcom/wangzan101/mika/voice/model/TtsBinding;Lcom/wangzan101/mika/voice/model/RealtimeBinding;Lcom/wangzan101/mika/voice/model/VoiceModelOrigin;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getServiceId", "()Ljava/lang/String;", "getId", "getDisplayName", "getStt", "()Lcom/wangzan101/mika/voice/model/SttBinding;", "getTts", "()Lcom/wangzan101/mika/voice/model/TtsBinding;", "getRealtime", "()Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "getOrigin", "()Lcom/wangzan101/mika/voice/model/VoiceModelOrigin;", "getGuessed", "()Z", "capabilities", "", "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "getCapabilities", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class VoiceModel {
    private final String displayName;
    private final boolean guessed;
    private final String id;
    private final VoiceModelOrigin origin;
    private final RealtimeBinding realtime;
    private final String serviceId;
    private final SttBinding stt;
    private final TtsBinding tts;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceModel$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceModel._childSerializers$_anonymous_();
        }
    }), null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return VoiceModelOrigin.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SttBinding getStt() {
        return this.stt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TtsBinding getTts() {
        return this.tts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final RealtimeBinding getRealtime() {
        return this.realtime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoiceModelOrigin getOrigin() {
        return this.origin;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getGuessed() {
        return this.guessed;
    }

    public final VoiceModel copy(String serviceId, String id, String displayName, SttBinding stt, TtsBinding tts, RealtimeBinding realtime, VoiceModelOrigin origin, boolean guessed) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new VoiceModel(serviceId, id, displayName, stt, tts, realtime, origin, guessed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceModel)) {
            return false;
        }
        VoiceModel voiceModel = (VoiceModel) other;
        return Intrinsics.areEqual(this.serviceId, voiceModel.serviceId) && Intrinsics.areEqual(this.id, voiceModel.id) && Intrinsics.areEqual(this.displayName, voiceModel.displayName) && Intrinsics.areEqual(this.stt, voiceModel.stt) && Intrinsics.areEqual(this.tts, voiceModel.tts) && Intrinsics.areEqual(this.realtime, voiceModel.realtime) && this.origin == voiceModel.origin && this.guessed == voiceModel.guessed;
    }

    public int hashCode() {
        int iHashCode = ((((this.serviceId.hashCode() * 31) + this.id.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        SttBinding sttBinding = this.stt;
        int iHashCode2 = (iHashCode + (sttBinding == null ? 0 : sttBinding.hashCode())) * 31;
        TtsBinding ttsBinding = this.tts;
        int iHashCode3 = (iHashCode2 + (ttsBinding == null ? 0 : ttsBinding.hashCode())) * 31;
        RealtimeBinding realtimeBinding = this.realtime;
        return ((((iHashCode3 + (realtimeBinding != null ? realtimeBinding.hashCode() : 0)) * 31) + this.origin.hashCode()) * 31) + Boolean.hashCode(this.guessed);
    }

    public String toString() {
        return "VoiceModel(serviceId=" + this.serviceId + ", id=" + this.id + ", displayName=" + this.displayName + ", stt=" + this.stt + ", tts=" + this.tts + ", realtime=" + this.realtime + ", origin=" + this.origin + ", guessed=" + this.guessed + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<VoiceModel> serializer() {
            return VoiceModel$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VoiceModel(int i, String str, String str2, String str3, SttBinding sttBinding, TtsBinding ttsBinding, RealtimeBinding realtimeBinding, VoiceModelOrigin voiceModelOrigin, boolean z, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, VoiceModel$$serializer.INSTANCE.getDescriptor());
        }
        this.serviceId = str;
        this.id = str2;
        this.displayName = str3;
        if ((i & 8) == 0) {
            this.stt = null;
        } else {
            this.stt = sttBinding;
        }
        if ((i & 16) == 0) {
            this.tts = null;
        } else {
            this.tts = ttsBinding;
        }
        if ((i & 32) == 0) {
            this.realtime = null;
        } else {
            this.realtime = realtimeBinding;
        }
        if ((i & 64) == 0) {
            this.origin = VoiceModelOrigin.Builtin;
        } else {
            this.origin = voiceModelOrigin;
        }
        if ((i & 128) == 0) {
            this.guessed = false;
        } else {
            this.guessed = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(VoiceModel self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.serviceId);
        output.encodeStringElement(serialDesc, 1, self.id);
        output.encodeStringElement(serialDesc, 2, self.displayName);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.stt != null) {
            output.encodeNullableSerializableElement(serialDesc, 3, SttBinding$$serializer.INSTANCE, self.stt);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.tts != null) {
            output.encodeNullableSerializableElement(serialDesc, 4, TtsBinding$$serializer.INSTANCE, self.tts);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.realtime != null) {
            output.encodeNullableSerializableElement(serialDesc, 5, RealtimeBinding$$serializer.INSTANCE, self.realtime);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.origin != VoiceModelOrigin.Builtin) {
            output.encodeSerializableElement(serialDesc, 6, lazyArr[6].getValue(), self.origin);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.guessed) {
            output.encodeBooleanElement(serialDesc, 7, self.guessed);
        }
    }

    public VoiceModel(String serviceId, String id, String displayName, SttBinding sttBinding, TtsBinding ttsBinding, RealtimeBinding realtimeBinding, VoiceModelOrigin origin, boolean z) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.serviceId = serviceId;
        this.id = id;
        this.displayName = displayName;
        this.stt = sttBinding;
        this.tts = ttsBinding;
        this.realtime = realtimeBinding;
        this.origin = origin;
        this.guessed = z;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final SttBinding getStt() {
        return this.stt;
    }

    public final TtsBinding getTts() {
        return this.tts;
    }

    public final RealtimeBinding getRealtime() {
        return this.realtime;
    }

    public /* synthetic */ VoiceModel(String str, String str2, String str3, SttBinding sttBinding, TtsBinding ttsBinding, RealtimeBinding realtimeBinding, VoiceModelOrigin voiceModelOrigin, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : sttBinding, (i & 16) != 0 ? null : ttsBinding, (i & 32) != 0 ? null : realtimeBinding, (i & 64) != 0 ? VoiceModelOrigin.Builtin : voiceModelOrigin, (i & 128) != 0 ? false : z);
    }

    public final VoiceModelOrigin getOrigin() {
        return this.origin;
    }

    public final boolean getGuessed() {
        return this.guessed;
    }

    public final Set<VoiceCapability> getCapabilities() {
        Set setCreateSetBuilder = SetsKt.createSetBuilder();
        if (this.stt != null) {
            setCreateSetBuilder.add(VoiceCapability.STT);
        }
        if (this.tts != null) {
            setCreateSetBuilder.add(VoiceCapability.TTS);
        }
        if (this.realtime != null) {
            setCreateSetBuilder.add(VoiceCapability.REALTIME);
        }
        return SetsKt.build(setCreateSetBuilder);
    }
}
