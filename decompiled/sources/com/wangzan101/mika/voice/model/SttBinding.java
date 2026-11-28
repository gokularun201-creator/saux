package com.wangzan101.mika.voice.model;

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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fBi\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000e\u0010\u0014J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003JY\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u0011HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018¨\u00068"}, d2 = {"Lcom/wangzan101/mika/voice/model/SttBinding;", "", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "endpoint", "", VoiceVendors.F_REGION, "resourceId", "businessSpace", "chatInputData", "Lcom/wangzan101/mika/voice/model/ChatInputAudioData;", "includeTranscriptionInstruction", "", "language", "<init>", "(Lcom/wangzan101/mika/voice/model/SttProtocol;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/ChatInputAudioData;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/wangzan101/mika/voice/model/SttProtocol;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/model/ChatInputAudioData;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "getEndpoint", "()Ljava/lang/String;", "getRegion", "getResourceId", "getBusinessSpace", "getChatInputData", "()Lcom/wangzan101/mika/voice/model/ChatInputAudioData;", "getIncludeTranscriptionInstruction", "()Z", "getLanguage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "$serializer", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class SttBinding {
    public static final int $stable = 0;
    private final String businessSpace;
    private final ChatInputAudioData chatInputData;
    private final String endpoint;
    private final boolean includeTranscriptionInstruction;
    private final String language;
    private final SttProtocol protocol;
    private final String region;
    private final String resourceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.SttBinding$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SttBinding._childSerializers$_anonymous_();
        }
    }), null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.voice.model.SttBinding$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SttBinding._childSerializers$_anonymous_$0();
        }
    }), null, null};

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return SttProtocol.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return ChatInputAudioData.INSTANCE.serializer();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SttProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getResourceId() {
        return this.resourceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBusinessSpace() {
        return this.businessSpace;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ChatInputAudioData getChatInputData() {
        return this.chatInputData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIncludeTranscriptionInstruction() {
        return this.includeTranscriptionInstruction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    public final SttBinding copy(SttProtocol protocol, String endpoint, String region, String resourceId, String businessSpace, ChatInputAudioData chatInputData, boolean includeTranscriptionInstruction, String language) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(businessSpace, "businessSpace");
        Intrinsics.checkNotNullParameter(chatInputData, "chatInputData");
        Intrinsics.checkNotNullParameter(language, "language");
        return new SttBinding(protocol, endpoint, region, resourceId, businessSpace, chatInputData, includeTranscriptionInstruction, language);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SttBinding)) {
            return false;
        }
        SttBinding sttBinding = (SttBinding) other;
        return this.protocol == sttBinding.protocol && Intrinsics.areEqual(this.endpoint, sttBinding.endpoint) && Intrinsics.areEqual(this.region, sttBinding.region) && Intrinsics.areEqual(this.resourceId, sttBinding.resourceId) && Intrinsics.areEqual(this.businessSpace, sttBinding.businessSpace) && this.chatInputData == sttBinding.chatInputData && this.includeTranscriptionInstruction == sttBinding.includeTranscriptionInstruction && Intrinsics.areEqual(this.language, sttBinding.language);
    }

    public int hashCode() {
        return (((((((((((((this.protocol.hashCode() * 31) + this.endpoint.hashCode()) * 31) + this.region.hashCode()) * 31) + this.resourceId.hashCode()) * 31) + this.businessSpace.hashCode()) * 31) + this.chatInputData.hashCode()) * 31) + Boolean.hashCode(this.includeTranscriptionInstruction)) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "SttBinding(protocol=" + this.protocol + ", endpoint=" + this.endpoint + ", region=" + this.region + ", resourceId=" + this.resourceId + ", businessSpace=" + this.businessSpace + ", chatInputData=" + this.chatInputData + ", includeTranscriptionInstruction=" + this.includeTranscriptionInstruction + ", language=" + this.language + ")";
    }

    /* JADX INFO: compiled from: VoiceCatalog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/voice/model/SttBinding$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/voice/model/SttBinding;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<SttBinding> serializer() {
            return SttBinding$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ SttBinding(int i, SttProtocol sttProtocol, String str, String str2, String str3, String str4, ChatInputAudioData chatInputAudioData, boolean z, String str5, SerializationConstructorMarker serializationConstructorMarker) {
        if (1 != (i & 1)) {
            PluginExceptionsKt.throwMissingFieldException(i, 1, SttBinding$$serializer.INSTANCE.getDescriptor());
        }
        this.protocol = sttProtocol;
        if ((i & 2) == 0) {
            this.endpoint = "";
        } else {
            this.endpoint = str;
        }
        if ((i & 4) == 0) {
            this.region = "";
        } else {
            this.region = str2;
        }
        if ((i & 8) == 0) {
            this.resourceId = "";
        } else {
            this.resourceId = str3;
        }
        if ((i & 16) == 0) {
            this.businessSpace = "";
        } else {
            this.businessSpace = str4;
        }
        if ((i & 32) == 0) {
            this.chatInputData = ChatInputAudioData.Base64;
        } else {
            this.chatInputData = chatInputAudioData;
        }
        if ((i & 64) == 0) {
            this.includeTranscriptionInstruction = true;
        } else {
            this.includeTranscriptionInstruction = z;
        }
        if ((i & 128) == 0) {
            this.language = "";
        } else {
            this.language = str5;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(SttBinding self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        output.encodeSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.protocol);
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.endpoint, "")) {
            output.encodeStringElement(serialDesc, 1, self.endpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.region, "")) {
            output.encodeStringElement(serialDesc, 2, self.region);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.resourceId, "")) {
            output.encodeStringElement(serialDesc, 3, self.resourceId);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.businessSpace, "")) {
            output.encodeStringElement(serialDesc, 4, self.businessSpace);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.chatInputData != ChatInputAudioData.Base64) {
            output.encodeSerializableElement(serialDesc, 5, lazyArr[5].getValue(), self.chatInputData);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !self.includeTranscriptionInstruction) {
            output.encodeBooleanElement(serialDesc, 6, self.includeTranscriptionInstruction);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 7) && Intrinsics.areEqual(self.language, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 7, self.language);
    }

    public SttBinding(SttProtocol protocol, String endpoint, String region, String resourceId, String businessSpace, ChatInputAudioData chatInputData, boolean z, String language) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(businessSpace, "businessSpace");
        Intrinsics.checkNotNullParameter(chatInputData, "chatInputData");
        Intrinsics.checkNotNullParameter(language, "language");
        this.protocol = protocol;
        this.endpoint = endpoint;
        this.region = region;
        this.resourceId = resourceId;
        this.businessSpace = businessSpace;
        this.chatInputData = chatInputData;
        this.includeTranscriptionInstruction = z;
        this.language = language;
    }

    public /* synthetic */ SttBinding(SttProtocol sttProtocol, String str, String str2, String str3, String str4, ChatInputAudioData chatInputAudioData, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sttProtocol, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? ChatInputAudioData.Base64 : chatInputAudioData, (i & 64) != 0 ? true : z, (i & 128) == 0 ? str5 : "");
    }

    public final SttProtocol getProtocol() {
        return this.protocol;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getRegion() {
        return this.region;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final String getBusinessSpace() {
        return this.businessSpace;
    }

    public final ChatInputAudioData getChatInputData() {
        return this.chatInputData;
    }

    public final boolean getIncludeTranscriptionInstruction() {
        return this.includeTranscriptionInstruction;
    }

    public final String getLanguage() {
        return this.language;
    }
}
