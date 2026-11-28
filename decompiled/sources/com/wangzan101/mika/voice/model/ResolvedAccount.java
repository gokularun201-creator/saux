package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/model/ResolvedAccount;", "", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "credentialsConfigured", "", "getCredentialsConfigured", "()Z", "configurationFingerprint", "", "getConfigurationFingerprint", "()Ljava/lang/String;", "ExistingProvider", "VoiceOwned", "None", "Lcom/wangzan101/mika/voice/model/ResolvedAccount$ExistingProvider;", "Lcom/wangzan101/mika/voice/model/ResolvedAccount$None;", "Lcom/wangzan101/mika/voice/model/ResolvedAccount$VoiceOwned;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ResolvedAccount {
    String getConfigurationFingerprint();

    VoiceCredentials getCredentials();

    boolean getCredentialsConfigured();

    /* JADX INFO: compiled from: VoiceAccountResolver.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u001c\u001a\u00020\bH\u0016J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/wangzan101/mika/voice/model/ResolvedAccount$ExistingProvider;", "Lcom/wangzan101/mika/voice/model/ResolvedAccount;", "provider", "Lcom/wangzan101/mika/settings/Provider;", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "headers", "", "", "keyRevision", "", "credentialsConfigured", "", "<init>", "(Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/voice/model/VoiceCredentials;Ljava/util/Map;JZ)V", "getProvider", "()Lcom/wangzan101/mika/settings/Provider;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getHeaders", "()Ljava/util/Map;", "getKeyRevision", "()J", "getCredentialsConfigured", "()Z", "configurationFingerprint", "getConfigurationFingerprint", "()Ljava/lang/String;", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExistingProvider implements ResolvedAccount {
        public static final int $stable = 8;
        private final VoiceCredentials credentials;
        private final boolean credentialsConfigured;
        private final Map<String, String> headers;
        private final long keyRevision;
        private final Provider provider;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExistingProvider copy$default(ExistingProvider existingProvider, Provider provider, VoiceCredentials voiceCredentials, Map map, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                provider = existingProvider.provider;
            }
            if ((i & 2) != 0) {
                voiceCredentials = existingProvider.credentials;
            }
            VoiceCredentials voiceCredentials2 = voiceCredentials;
            if ((i & 4) != 0) {
                map = existingProvider.headers;
            }
            Map map2 = map;
            if ((i & 8) != 0) {
                j = existingProvider.keyRevision;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                z = existingProvider.credentialsConfigured;
            }
            return existingProvider.copy(provider, voiceCredentials2, map2, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Provider getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VoiceCredentials getCredentials() {
            return this.credentials;
        }

        public final Map<String, String> component3() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getKeyRevision() {
            return this.keyRevision;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getCredentialsConfigured() {
            return this.credentialsConfigured;
        }

        public final ExistingProvider copy(Provider provider, VoiceCredentials credentials, Map<String, String> headers, long keyRevision, boolean credentialsConfigured) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new ExistingProvider(provider, credentials, headers, keyRevision, credentialsConfigured);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExistingProvider)) {
                return false;
            }
            ExistingProvider existingProvider = (ExistingProvider) other;
            return Intrinsics.areEqual(this.provider, existingProvider.provider) && Intrinsics.areEqual(this.credentials, existingProvider.credentials) && Intrinsics.areEqual(this.headers, existingProvider.headers) && this.keyRevision == existingProvider.keyRevision && this.credentialsConfigured == existingProvider.credentialsConfigured;
        }

        public int hashCode() {
            return (((((((this.provider.hashCode() * 31) + this.credentials.hashCode()) * 31) + this.headers.hashCode()) * 31) + Long.hashCode(this.keyRevision)) * 31) + Boolean.hashCode(this.credentialsConfigured);
        }

        public ExistingProvider(Provider provider, VoiceCredentials credentials, Map<String, String> headers, long j, boolean z) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.provider = provider;
            this.credentials = credentials;
            this.headers = headers;
            this.keyRevision = j;
            this.credentialsConfigured = z;
        }

        public final Provider getProvider() {
            return this.provider;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public VoiceCredentials getCredentials() {
            return this.credentials;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final long getKeyRevision() {
            return this.keyRevision;
        }

        public /* synthetic */ ExistingProvider(Provider provider, VoiceCredentials voiceCredentials, Map map, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(provider, voiceCredentials, map, j, (i & 16) != 0 ? voiceCredentials.getConfigured() : z);
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public boolean getCredentialsConfigured() {
            return this.credentialsConfigured;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public String getConfigurationFingerprint() {
            VoiceFingerprints voiceFingerprints = VoiceFingerprints.INSTANCE;
            String id = this.provider.getId();
            ProviderConfig.Kind kind = this.provider.getKind();
            String baseUrl = this.provider.getBaseUrl();
            String sessionHeader = this.provider.getSessionHeader();
            if (sessionHeader == null) {
                sessionHeader = "";
            }
            return voiceFingerprints.account("provider:" + id + "|" + kind + "|" + baseUrl + "|" + sessionHeader + "|" + this.keyRevision);
        }

        public String toString() {
            return "ExistingProvider(providerId=" + this.provider.getId() + ", baseUrl=" + this.provider.getBaseUrl() + ", keyRevision=" + this.keyRevision + ", configured=" + getCredentialsConfigured() + ")";
        }
    }

    /* JADX INFO: compiled from: VoiceAccountResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0003H\u0016J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/model/ResolvedAccount$VoiceOwned;", "Lcom/wangzan101/mika/voice/model/ResolvedAccount;", VoiceVendors.F_SECRET_ID, "", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "credentialsConfigured", "", "configurationToken", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/model/VoiceCredentials;ZLjava/lang/String;)V", "getSecretId", "()Ljava/lang/String;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getCredentialsConfigured", "()Z", "getConfigurationToken", "configurationFingerprint", "getConfigurationFingerprint", "toString", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VoiceOwned implements ResolvedAccount {
        public static final int $stable = 0;
        private final String configurationToken;
        private final VoiceCredentials credentials;
        private final boolean credentialsConfigured;
        private final String secretId;

        public static /* synthetic */ VoiceOwned copy$default(VoiceOwned voiceOwned, String str, VoiceCredentials voiceCredentials, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voiceOwned.secretId;
            }
            if ((i & 2) != 0) {
                voiceCredentials = voiceOwned.credentials;
            }
            if ((i & 4) != 0) {
                z = voiceOwned.credentialsConfigured;
            }
            if ((i & 8) != 0) {
                str2 = voiceOwned.configurationToken;
            }
            return voiceOwned.copy(str, voiceCredentials, z, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSecretId() {
            return this.secretId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VoiceCredentials getCredentials() {
            return this.credentials;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCredentialsConfigured() {
            return this.credentialsConfigured;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConfigurationToken() {
            return this.configurationToken;
        }

        public final VoiceOwned copy(String secretId, VoiceCredentials credentials, boolean credentialsConfigured, String configurationToken) {
            Intrinsics.checkNotNullParameter(secretId, "secretId");
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            Intrinsics.checkNotNullParameter(configurationToken, "configurationToken");
            return new VoiceOwned(secretId, credentials, credentialsConfigured, configurationToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceOwned)) {
                return false;
            }
            VoiceOwned voiceOwned = (VoiceOwned) other;
            return Intrinsics.areEqual(this.secretId, voiceOwned.secretId) && Intrinsics.areEqual(this.credentials, voiceOwned.credentials) && this.credentialsConfigured == voiceOwned.credentialsConfigured && Intrinsics.areEqual(this.configurationToken, voiceOwned.configurationToken);
        }

        public int hashCode() {
            return (((((this.secretId.hashCode() * 31) + this.credentials.hashCode()) * 31) + Boolean.hashCode(this.credentialsConfigured)) * 31) + this.configurationToken.hashCode();
        }

        public VoiceOwned(String secretId, VoiceCredentials credentials, boolean z, String configurationToken) {
            Intrinsics.checkNotNullParameter(secretId, "secretId");
            Intrinsics.checkNotNullParameter(credentials, "credentials");
            Intrinsics.checkNotNullParameter(configurationToken, "configurationToken");
            this.secretId = secretId;
            this.credentials = credentials;
            this.credentialsConfigured = z;
            this.configurationToken = configurationToken;
        }

        public final String getSecretId() {
            return this.secretId;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public VoiceCredentials getCredentials() {
            return this.credentials;
        }

        public /* synthetic */ VoiceOwned(String str, VoiceCredentials voiceCredentials, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, voiceCredentials, (i & 4) != 0 ? voiceCredentials.getConfigured() : z, (i & 8) != 0 ? "configured" : str2);
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public boolean getCredentialsConfigured() {
            return this.credentialsConfigured;
        }

        public final String getConfigurationToken() {
            return this.configurationToken;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public String getConfigurationFingerprint() {
            return VoiceFingerprints.INSTANCE.account("owned:" + this.secretId + "|" + this.configurationToken);
        }

        public String toString() {
            return "VoiceOwned(secretId=" + this.secretId + ", configured=" + getCredentialsConfigured() + ")";
        }
    }

    /* JADX INFO: compiled from: VoiceAccountResolver.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0010\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\rHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/ResolvedAccount$None;", "Lcom/wangzan101/mika/voice/model/ResolvedAccount;", "<init>", "()V", "credentials", "Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "getCredentials", "()Lcom/wangzan101/mika/voice/model/VoiceCredentials;", "credentialsConfigured", "", "getCredentialsConfigured", "()Z", "configurationFingerprint", "", "getConfigurationFingerprint", "()Ljava/lang/String;", "equals", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class None implements ResolvedAccount {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();
        private static final VoiceCredentials credentials = new VoiceCredentials(null, null, null, 7, null);
        private static final boolean credentialsConfigured = true;
        private static final String configurationFingerprint = VoiceFingerprints.INSTANCE.account(ProviderStore.USE_NONE);

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 247738907;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public VoiceCredentials getCredentials() {
            return credentials;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public boolean getCredentialsConfigured() {
            return credentialsConfigured;
        }

        @Override // com.wangzan101.mika.voice.model.ResolvedAccount
        public String getConfigurationFingerprint() {
            return configurationFingerprint;
        }
    }
}
