package com.wangzan101.mika.calls;

import com.wangzan101.mika.settings.ProviderStore;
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
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CallVoiceProfiles.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010Bw\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u000f\u0010\u0015J\b\u0010#\u001a\u00020\u0003H\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003Ji\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001J\u0013\u0010.\u001a\u00020\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0012HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceProfile;", "", "id", "", "name", "protocol", "Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "endpoint", ProviderStore.USE_MODEL, "speaker", "credentialsConfigured", "", "connectionTested", "audioVerifications", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallVoiceProtocol;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Set;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallVoiceProtocol;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Set;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getProtocol", "()Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "getEndpoint", "getModel", "getSpeaker", "getCredentialsConfigured", "()Z", "getConnectionTested", "getAudioVerifications", "()Ljava/util/Set;", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_release", "Companion", "$serializer", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CallVoiceProfile {
    public static final String DEFAULT_ID = "default";
    public static final int MAX_ENDPOINT = 2048;
    public static final int MAX_MODEL = 128;
    public static final int MAX_NAME = 64;
    public static final int MAX_PROFILES = 20;
    private final Set<String> audioVerifications;
    private final boolean connectionTested;
    private final boolean credentialsConfigured;
    private final String endpoint;
    private final String id;
    private final String model;
    private final String name;
    private final CallVoiceProtocol protocol;
    private final String speaker;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallVoiceProfile$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallVoiceProfile._childSerializers$_anonymous_();
        }
    }), null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.calls.CallVoiceProfile$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CallVoiceProfile._childSerializers$_anonymous_$0();
        }
    })};

    public CallVoiceProfile() {
        this((String) null, (String) null, (CallVoiceProtocol) null, (String) null, (String) null, (String) null, false, false, (Set) null, 511, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return CallVoiceProtocol.INSTANCE.serializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new LinkedHashSetSerializer(StringSerializer.INSTANCE);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CallVoiceProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpeaker() {
        return this.speaker;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCredentialsConfigured() {
        return this.credentialsConfigured;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getConnectionTested() {
        return this.connectionTested;
    }

    public final Set<String> component9() {
        return this.audioVerifications;
    }

    public final CallVoiceProfile copy(String id, String name, CallVoiceProtocol protocol, String endpoint, String model, String speaker, boolean credentialsConfigured, boolean connectionTested, Set<String> audioVerifications) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(audioVerifications, "audioVerifications");
        return new CallVoiceProfile(id, name, protocol, endpoint, model, speaker, credentialsConfigured, connectionTested, audioVerifications);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallVoiceProfile)) {
            return false;
        }
        CallVoiceProfile callVoiceProfile = (CallVoiceProfile) other;
        return Intrinsics.areEqual(this.id, callVoiceProfile.id) && Intrinsics.areEqual(this.name, callVoiceProfile.name) && this.protocol == callVoiceProfile.protocol && Intrinsics.areEqual(this.endpoint, callVoiceProfile.endpoint) && Intrinsics.areEqual(this.model, callVoiceProfile.model) && Intrinsics.areEqual(this.speaker, callVoiceProfile.speaker) && this.credentialsConfigured == callVoiceProfile.credentialsConfigured && this.connectionTested == callVoiceProfile.connectionTested && Intrinsics.areEqual(this.audioVerifications, callVoiceProfile.audioVerifications);
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.protocol.hashCode()) * 31) + this.endpoint.hashCode()) * 31) + this.model.hashCode()) * 31) + this.speaker.hashCode()) * 31) + Boolean.hashCode(this.credentialsConfigured)) * 31) + Boolean.hashCode(this.connectionTested)) * 31) + this.audioVerifications.hashCode();
    }

    public /* synthetic */ CallVoiceProfile(int i, String str, String str2, CallVoiceProtocol callVoiceProtocol, String str3, String str4, String str5, boolean z, boolean z2, Set set, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.id = "";
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.name = "";
        } else {
            this.name = str2;
        }
        if ((i & 4) == 0) {
            this.protocol = CallVoiceProtocol.VOLC_DUPLEX;
        } else {
            this.protocol = callVoiceProtocol;
        }
        if ((i & 8) == 0) {
            this.endpoint = VolcRealtimeProtocol.ENDPOINT;
        } else {
            this.endpoint = str3;
        }
        if ((i & 16) == 0) {
            this.model = VolcRealtimeConfig.MODEL;
        } else {
            this.model = str4;
        }
        if ((i & 32) == 0) {
            this.speaker = VolcRealtimeConfig.DEFAULT_SPEAKER;
        } else {
            this.speaker = str5;
        }
        if ((i & 64) == 0) {
            this.credentialsConfigured = false;
        } else {
            this.credentialsConfigured = z;
        }
        if ((i & 128) == 0) {
            this.connectionTested = false;
        } else {
            this.connectionTested = z2;
        }
        if ((i & 256) == 0) {
            this.audioVerifications = SetsKt.emptySet();
        } else {
            this.audioVerifications = set;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$app_release(CallVoiceProfile self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, "")) {
            output.encodeStringElement(serialDesc, 0, self.id);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.name, "")) {
            output.encodeStringElement(serialDesc, 1, self.name);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.protocol != CallVoiceProtocol.VOLC_DUPLEX) {
            output.encodeSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.protocol);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.endpoint, VolcRealtimeProtocol.ENDPOINT)) {
            output.encodeStringElement(serialDesc, 3, self.endpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.model, VolcRealtimeConfig.MODEL)) {
            output.encodeStringElement(serialDesc, 4, self.model);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.speaker, VolcRealtimeConfig.DEFAULT_SPEAKER)) {
            output.encodeStringElement(serialDesc, 5, self.speaker);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || self.credentialsConfigured) {
            output.encodeBooleanElement(serialDesc, 6, self.credentialsConfigured);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || self.connectionTested) {
            output.encodeBooleanElement(serialDesc, 7, self.connectionTested);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 8) && Intrinsics.areEqual(self.audioVerifications, SetsKt.emptySet())) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 8, lazyArr[8].getValue(), self.audioVerifications);
    }

    public CallVoiceProfile(String id, String name, CallVoiceProtocol protocol, String endpoint, String model, String speaker, boolean z, boolean z2, Set<String> audioVerifications) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(audioVerifications, "audioVerifications");
        this.id = id;
        this.name = name;
        this.protocol = protocol;
        this.endpoint = endpoint;
        this.model = model;
        this.speaker = speaker;
        this.credentialsConfigured = z;
        this.connectionTested = z2;
        this.audioVerifications = audioVerifications;
    }

    public /* synthetic */ CallVoiceProfile(String str, String str2, CallVoiceProtocol callVoiceProtocol, String str3, String str4, String str5, boolean z, boolean z2, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? CallVoiceProtocol.VOLC_DUPLEX : callVoiceProtocol, (i & 8) != 0 ? VolcRealtimeProtocol.ENDPOINT : str3, (i & 16) != 0 ? VolcRealtimeConfig.MODEL : str4, (i & 32) != 0 ? VolcRealtimeConfig.DEFAULT_SPEAKER : str5, (i & 64) != 0 ? false : z, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? SetsKt.emptySet() : set);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final CallVoiceProtocol getProtocol() {
        return this.protocol;
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final boolean getCredentialsConfigured() {
        return this.credentialsConfigured;
    }

    public final boolean getConnectionTested() {
        return this.connectionTested;
    }

    public final Set<String> getAudioVerifications() {
        return this.audioVerifications;
    }

    public String toString() {
        return "CallVoiceProfile(id=" + this.id + ", protocol=" + this.protocol + ", model=" + this.model + ", configured=" + this.credentialsConfigured + ", tested=" + this.connectionTested + ")";
    }

    /* JADX INFO: compiled from: CallVoiceProfiles.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/CallVoiceProfile$Companion;", "", "<init>", "()V", "DEFAULT_ID", "", "MAX_PROFILES", "", "MAX_NAME", "MAX_ENDPOINT", "MAX_MODEL", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<CallVoiceProfile> serializer() {
            return CallVoiceProfile$$serializer.INSTANCE;
        }
    }
}
