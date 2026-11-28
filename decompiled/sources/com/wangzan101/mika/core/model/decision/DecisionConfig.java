package com.wangzan101.mika.core.model.decision;

import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DecisionConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002()B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\fHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J%\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0001¢\u0006\u0002\b'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", "", PocketGuardManager.ENABLED, "", "endpoint", "", ProviderStore.USE_MODEL, "protocol", "Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEnabled", "()Z", "getEndpoint", "()Ljava/lang/String;", "getModel", "getProtocol", "()Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class DecisionConfig {
    public static final String GOOGLE_ENDPOINT = "https://generativelanguage.googleapis.com/v1beta/decisions";
    public static final String GOOGLE_MODEL = "gemini-decision-1";
    public static final String OPEN_ROUTER_ENDPOINT = "https://openrouter.ai/api/v1/systemone";
    public static final String OPEN_ROUTER_MODEL = "typesafe/jev-1.14";
    public static final String TYPE_SAFE_ENDPOINT = "https://api.typesafe.ai/v1/systemone";
    public static final String TYPE_SAFE_MODEL = "jev-1.14.0";
    private final boolean enabled;
    private final String endpoint;
    private final String model;
    private final DecisionProtocol protocol;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.wangzan101.mika.core.model.decision.DecisionConfig$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DecisionConfig._childSerializers$_anonymous_();
        }
    })};

    public DecisionConfig() {
        this(false, (String) null, (String) null, (DecisionProtocol) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return DecisionProtocol.INSTANCE.serializer();
    }

    public static /* synthetic */ DecisionConfig copy$default(DecisionConfig decisionConfig, boolean z, String str, String str2, DecisionProtocol decisionProtocol, int i, Object obj) {
        if ((i & 1) != 0) {
            z = decisionConfig.enabled;
        }
        if ((i & 2) != 0) {
            str = decisionConfig.endpoint;
        }
        if ((i & 4) != 0) {
            str2 = decisionConfig.model;
        }
        if ((i & 8) != 0) {
            decisionProtocol = decisionConfig.protocol;
        }
        return decisionConfig.copy(z, str, str2, decisionProtocol);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndpoint() {
        return this.endpoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DecisionProtocol getProtocol() {
        return this.protocol;
    }

    public final DecisionConfig copy(boolean enabled, String endpoint, String model, DecisionProtocol protocol) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        return new DecisionConfig(enabled, endpoint, model, protocol);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecisionConfig)) {
            return false;
        }
        DecisionConfig decisionConfig = (DecisionConfig) other;
        return this.enabled == decisionConfig.enabled && Intrinsics.areEqual(this.endpoint, decisionConfig.endpoint) && Intrinsics.areEqual(this.model, decisionConfig.model) && this.protocol == decisionConfig.protocol;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.enabled) * 31) + this.endpoint.hashCode()) * 31) + this.model.hashCode()) * 31) + this.protocol.hashCode();
    }

    public String toString() {
        return "DecisionConfig(enabled=" + this.enabled + ", endpoint=" + this.endpoint + ", model=" + this.model + ", protocol=" + this.protocol + ")";
    }

    public /* synthetic */ DecisionConfig(int i, boolean z, String str, String str2, DecisionProtocol decisionProtocol, SerializationConstructorMarker serializationConstructorMarker) {
        this.enabled = (i & 1) == 0 ? false : z;
        if ((i & 2) == 0) {
            this.endpoint = GOOGLE_ENDPOINT;
        } else {
            this.endpoint = str;
        }
        if ((i & 4) == 0) {
            this.model = GOOGLE_MODEL;
        } else {
            this.model = str2;
        }
        if ((i & 8) == 0) {
            this.protocol = INSTANCE.inferredProtocol(this.endpoint, this.model);
        } else {
            this.protocol = decisionProtocol;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(DecisionConfig self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.enabled) {
            output.encodeBooleanElement(serialDesc, 0, self.enabled);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.endpoint, GOOGLE_ENDPOINT)) {
            output.encodeStringElement(serialDesc, 1, self.endpoint);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.model, GOOGLE_MODEL)) {
            output.encodeStringElement(serialDesc, 2, self.model);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.protocol == INSTANCE.inferredProtocol(self.endpoint, self.model)) {
            return;
        }
        output.encodeSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.protocol);
    }

    public DecisionConfig(boolean z, String endpoint, String model, DecisionProtocol protocol) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.enabled = z;
        this.endpoint = endpoint;
        this.model = model;
        this.protocol = protocol;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DecisionConfig(boolean z, String str, String str2, DecisionProtocol decisionProtocol, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? false : z;
        str = (i & 2) != 0 ? GOOGLE_ENDPOINT : str;
        str2 = (i & 4) != 0 ? GOOGLE_MODEL : str2;
        this(z, str, str2, (i & 8) != 0 ? INSTANCE.inferredProtocol(str, str2) : decisionProtocol);
    }

    public final String getEndpoint() {
        return this.endpoint;
    }

    public final String getModel() {
        return this.model;
    }

    public final DecisionProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: compiled from: DecisionConfig.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0015J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/model/decision/DecisionConfig$Companion;", "", "<init>", "()V", "GOOGLE_ENDPOINT", "", "GOOGLE_MODEL", "TYPE_SAFE_ENDPOINT", "OPEN_ROUTER_ENDPOINT", "TYPE_SAFE_MODEL", "OPEN_ROUTER_MODEL", "isValidEndpoint", "", "endpoint", "isAiPlatformEndpoint", "isGoogleEndpoint", "inferredProtocol", "Lcom/wangzan101/mika/core/model/decision/DecisionProtocol;", ProviderStore.USE_MODEL, "endpointUrl", "Lokhttp3/HttpUrl;", "endpointUrl$core", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/wangzan101/mika/core/model/decision/DecisionConfig;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<DecisionConfig> serializer() {
            return DecisionConfig$$serializer.INSTANCE;
        }

        public final boolean isValidEndpoint(String endpoint) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            return endpointUrl$core(endpoint) != null;
        }

        public final boolean isAiPlatformEndpoint(String endpoint) {
            String strHost;
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) endpoint).toString());
            if (httpUrl == null || (strHost = httpUrl.host()) == null) {
                return false;
            }
            return StringsKt.endsWith$default(strHost, "aiplatform.googleapis.com", false, 2, (Object) null);
        }

        public final boolean isGoogleEndpoint(String endpoint) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            HttpUrl httpUrlEndpointUrl$core = endpointUrl$core(endpoint);
            if (httpUrlEndpointUrl$core == null || isAiPlatformEndpoint(endpoint)) {
                return false;
            }
            return Intrinsics.areEqual(httpUrlEndpointUrl$core.host(), "generativelanguage.googleapis.com") || StringsKt.endsWith$default(StringsKt.trimEnd(httpUrlEndpointUrl$core.encodedPath(), IOUtils.DIR_SEPARATOR_UNIX), "/decisions", false, 2, (Object) null);
        }

        public final DecisionProtocol inferredProtocol(String endpoint, String model) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            Intrinsics.checkNotNullParameter(model, "model");
            if (Intrinsics.areEqual(StringsKt.trim((CharSequence) model).toString(), DecisionConfig.GOOGLE_MODEL) || isGoogleEndpoint(endpoint)) {
                return DecisionProtocol.Google;
            }
            return DecisionProtocol.SystemOne;
        }

        public final HttpUrl endpointUrl$core(String endpoint) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            String string = StringsKt.trim((CharSequence) endpoint).toString();
            String str = string;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (CharsKt.isWhitespace(cCharAt) || Character.isISOControl(cCharAt)) {
                    return null;
                }
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(string);
            if (httpUrl == null || httpUrl.username().length() != 0 || httpUrl.password().length() != 0 || httpUrl.query() != null || httpUrl.fragment() != null) {
                return null;
            }
            if (httpUrl.getIsHttps() || LocalHosts.INSTANCE.isLocal(httpUrl.host())) {
                return httpUrl;
            }
            return null;
        }
    }
}
