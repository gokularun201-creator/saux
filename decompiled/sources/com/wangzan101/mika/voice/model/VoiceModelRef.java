package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.plugin.PluginManifest;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002$%B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "", "serviceId", "", "modelId", PluginManifest.KIND_CAPABILITY, "Lcom/wangzan101/mika/voice/model/VoiceCapability;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/VoiceCapability;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/VoiceCapability;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getServiceId", "()Ljava/lang/String;", "getModelId", "getCapability", "()Lcom/wangzan101/mika/voice/model/VoiceCapability;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class VoiceModelRef {
    public static final int $stable = 0;
    private final VoiceCapability capability;
    private final String modelId;
    private final String serviceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.VoiceModelRef$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VoiceModelRef._childSerializers$_anonymous_();
        }
    })};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return VoiceCapability.INSTANCE.serializer();
    }

    public static /* synthetic */ VoiceModelRef copy$default(VoiceModelRef voiceModelRef, String str, String str2, VoiceCapability voiceCapability, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voiceModelRef.serviceId;
        }
        if ((i & 2) != 0) {
            str2 = voiceModelRef.modelId;
        }
        if ((i & 4) != 0) {
            voiceCapability = voiceModelRef.capability;
        }
        return voiceModelRef.copy(str, str2, voiceCapability);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final VoiceCapability getCapability() {
        return this.capability;
    }

    public final VoiceModelRef copy(String serviceId, String modelId, VoiceCapability capability) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(capability, "capability");
        return new VoiceModelRef(serviceId, modelId, capability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceModelRef)) {
            return false;
        }
        VoiceModelRef voiceModelRef = (VoiceModelRef) other;
        return Intrinsics.areEqual(this.serviceId, voiceModelRef.serviceId) && Intrinsics.areEqual(this.modelId, voiceModelRef.modelId) && this.capability == voiceModelRef.capability;
    }

    public int hashCode() {
        return (((this.serviceId.hashCode() * 31) + this.modelId.hashCode()) * 31) + this.capability.hashCode();
    }

    public String toString() {
        return "VoiceModelRef(serviceId=" + this.serviceId + ", modelId=" + this.modelId + ", capability=" + this.capability + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceModelRef$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<VoiceModelRef> serializer() {
            return VoiceModelRef$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ VoiceModelRef(int i, String str, String str2, VoiceCapability voiceCapability, SerializationConstructorMarker serializationConstructorMarker) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, VoiceModelRef$$serializer.INSTANCE.getDescriptor());
        }
        this.serviceId = str;
        this.modelId = str2;
        this.capability = voiceCapability;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(VoiceModelRef self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.serviceId);
        output.encodeStringElement(serialDesc, 1, self.modelId);
        output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.capability);
    }

    public VoiceModelRef(String serviceId, String modelId, VoiceCapability capability) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(capability, "capability");
        this.serviceId = serviceId;
        this.modelId = modelId;
        this.capability = capability;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getModelId() {
        return this.modelId;
    }

    public final VoiceCapability getCapability() {
        return this.capability;
    }
}
