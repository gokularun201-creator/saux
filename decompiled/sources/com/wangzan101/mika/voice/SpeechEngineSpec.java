package com.wangzan101.mika.voice;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0007\n\u000b\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "", "System", "Provider", "Doubao", "FunAsr", "Bailian", "Vendor", "Unavailable", "Why", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Bailian;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Doubao;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$FunAsr;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Provider;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$System;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Unavailable;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Vendor;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechEngineSpec {

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "NoSystemNoModel", "SystemGone", "SystemNoResponse", "SystemFailed", "ProviderGone", "DoubaoNotConfigured", "BailianNotConfigured", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Why {
        Off,
        NoSystemNoModel,
        SystemGone,
        SystemNoResponse,
        SystemFailed,
        ProviderGone,
        DoubaoNotConfigured,
        BailianNotConfigured;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Why> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$System;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "onDevice", "", "<init>", "(Z)V", "getOnDevice", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class System implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final boolean onDevice;

        public static /* synthetic */ System copy$default(System system, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = system.onDevice;
            }
            return system.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOnDevice() {
            return this.onDevice;
        }

        public final System copy(boolean onDevice) {
            return new System(onDevice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof System) && this.onDevice == ((System) other).onDevice;
        }

        public int hashCode() {
            return Boolean.hashCode(this.onDevice);
        }

        public String toString() {
            return "System(onDevice=" + this.onDevice + ")";
        }

        public System(boolean z) {
            this.onDevice = z;
        }

        public final boolean getOnDevice() {
            return this.onDevice;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Provider;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "provider", "Lcom/wangzan101/mika/settings/Provider;", ProviderStore.USE_MODEL, "", "method", "Lcom/wangzan101/mika/voice/TranscribeMethod;", "<init>", "(Lcom/wangzan101/mika/settings/Provider;Ljava/lang/String;Lcom/wangzan101/mika/voice/TranscribeMethod;)V", "getProvider", "()Lcom/wangzan101/mika/settings/Provider;", "getModel", "()Ljava/lang/String;", "getMethod", "()Lcom/wangzan101/mika/voice/TranscribeMethod;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Provider implements SpeechEngineSpec {
        public static final int $stable = 8;
        private final TranscribeMethod method;
        private final String model;
        private final com.wangzan101.mika.settings.Provider provider;

        public static /* synthetic */ Provider copy$default(Provider provider, com.wangzan101.mika.settings.Provider provider2, String str, TranscribeMethod transcribeMethod, int i, Object obj) {
            if ((i & 1) != 0) {
                provider2 = provider.provider;
            }
            if ((i & 2) != 0) {
                str = provider.model;
            }
            if ((i & 4) != 0) {
                transcribeMethod = provider.method;
            }
            return provider.copy(provider2, str, transcribeMethod);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.wangzan101.mika.settings.Provider getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TranscribeMethod getMethod() {
            return this.method;
        }

        public final Provider copy(com.wangzan101.mika.settings.Provider provider, String model, TranscribeMethod method) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(method, "method");
            return new Provider(provider, model, method);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.areEqual(this.provider, provider.provider) && Intrinsics.areEqual(this.model, provider.model) && this.method == provider.method;
        }

        public int hashCode() {
            return (((this.provider.hashCode() * 31) + this.model.hashCode()) * 31) + this.method.hashCode();
        }

        public String toString() {
            return "Provider(provider=" + this.provider + ", model=" + this.model + ", method=" + this.method + ")";
        }

        public Provider(com.wangzan101.mika.settings.Provider provider, String model, TranscribeMethod method) {
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(method, "method");
            this.provider = provider;
            this.model = model;
            this.method = method;
        }

        public final TranscribeMethod getMethod() {
            return this.method;
        }

        public final String getModel() {
            return this.model;
        }

        public final com.wangzan101.mika.settings.Provider getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Doubao;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "resourceId", "", "<init>", "(Ljava/lang/String;)V", "getResourceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Doubao implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final String resourceId;

        public static /* synthetic */ Doubao copy$default(Doubao doubao, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = doubao.resourceId;
            }
            return doubao.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getResourceId() {
            return this.resourceId;
        }

        public final Doubao copy(String resourceId) {
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            return new Doubao(resourceId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Doubao) && Intrinsics.areEqual(this.resourceId, ((Doubao) other).resourceId);
        }

        public int hashCode() {
            return this.resourceId.hashCode();
        }

        public String toString() {
            return "Doubao(resourceId=" + this.resourceId + ")";
        }

        public Doubao(String resourceId) {
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            this.resourceId = resourceId;
        }

        public final String getResourceId() {
            return this.resourceId;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$FunAsr;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ImagesContract.URL, "", "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "getUrl", "()Ljava/lang/String;", "getLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FunAsr implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final AsrLanguage language;
        private final String url;

        public static /* synthetic */ FunAsr copy$default(FunAsr funAsr, String str, AsrLanguage asrLanguage, int i, Object obj) {
            if ((i & 1) != 0) {
                str = funAsr.url;
            }
            if ((i & 2) != 0) {
                asrLanguage = funAsr.language;
            }
            return funAsr.copy(str, asrLanguage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AsrLanguage getLanguage() {
            return this.language;
        }

        public final FunAsr copy(String url, AsrLanguage language) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(language, "language");
            return new FunAsr(url, language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FunAsr)) {
                return false;
            }
            FunAsr funAsr = (FunAsr) other;
            return Intrinsics.areEqual(this.url, funAsr.url) && this.language == funAsr.language;
        }

        public int hashCode() {
            return (this.url.hashCode() * 31) + this.language.hashCode();
        }

        public String toString() {
            return "FunAsr(url=" + this.url + ", language=" + this.language + ")";
        }

        public FunAsr(String url, AsrLanguage language) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(language, "language");
            this.url = url;
            this.language = language;
        }

        public /* synthetic */ FunAsr(String str, AsrLanguage asrLanguage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? AsrLanguage.Auto : asrLanguage);
        }

        public final AsrLanguage getLanguage() {
            return this.language;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Bailian;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, "", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", VoiceVendors.F_WORKSPACE, "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/BailianRegion;Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "getModel", "()Ljava/lang/String;", "getRegion", "()Lcom/wangzan101/mika/voice/BailianRegion;", "getWorkspace", "getLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bailian implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final AsrLanguage language;
        private final String model;
        private final BailianRegion region;
        private final String workspace;

        public static /* synthetic */ Bailian copy$default(Bailian bailian, String str, BailianRegion bailianRegion, String str2, AsrLanguage asrLanguage, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bailian.model;
            }
            if ((i & 2) != 0) {
                bailianRegion = bailian.region;
            }
            if ((i & 4) != 0) {
                str2 = bailian.workspace;
            }
            if ((i & 8) != 0) {
                asrLanguage = bailian.language;
            }
            return bailian.copy(str, bailianRegion, str2, asrLanguage);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BailianRegion getRegion() {
            return this.region;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getWorkspace() {
            return this.workspace;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final AsrLanguage getLanguage() {
            return this.language;
        }

        public final Bailian copy(String model, BailianRegion region, String workspace, AsrLanguage language) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(workspace, "workspace");
            Intrinsics.checkNotNullParameter(language, "language");
            return new Bailian(model, region, workspace, language);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bailian)) {
                return false;
            }
            Bailian bailian = (Bailian) other;
            return Intrinsics.areEqual(this.model, bailian.model) && this.region == bailian.region && Intrinsics.areEqual(this.workspace, bailian.workspace) && this.language == bailian.language;
        }

        public int hashCode() {
            return (((((this.model.hashCode() * 31) + this.region.hashCode()) * 31) + this.workspace.hashCode()) * 31) + this.language.hashCode();
        }

        public String toString() {
            return "Bailian(model=" + this.model + ", region=" + this.region + ", workspace=" + this.workspace + ", language=" + this.language + ")";
        }

        public Bailian(String model, BailianRegion region, String workspace, AsrLanguage language) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(workspace, "workspace");
            Intrinsics.checkNotNullParameter(language, "language");
            this.model = model;
            this.region = region;
            this.workspace = workspace;
            this.language = language;
        }

        public /* synthetic */ Bailian(String str, BailianRegion bailianRegion, String str2, AsrLanguage asrLanguage, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, bailianRegion, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? AsrLanguage.Auto : asrLanguage);
        }

        public final AsrLanguage getLanguage() {
            return this.language;
        }

        public final String getModel() {
            return this.model;
        }

        public final BailianRegion getRegion() {
            return this.region;
        }

        public final String getWorkspace() {
            return this.workspace;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Vendor;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, "", "<init>", "(Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Vendor implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final String model;

        public static /* synthetic */ Vendor copy$default(Vendor vendor, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vendor.model;
            }
            return vendor.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        public final Vendor copy(String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new Vendor(model);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vendor) && Intrinsics.areEqual(this.model, ((Vendor) other).model);
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        public String toString() {
            return "Vendor(model=" + this.model + ")";
        }

        public Vendor(String model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }

        public final String getModel() {
            return this.model;
        }
    }

    /* JADX INFO: compiled from: SpeechResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechEngineSpec$Unavailable;", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", "why", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unavailable implements SpeechEngineSpec {
        public static final int $stable = 0;
        private final Why why;

        public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, Why why, int i, Object obj) {
            if ((i & 1) != 0) {
                why = unavailable.why;
            }
            return unavailable.copy(why);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Why getWhy() {
            return this.why;
        }

        public final Unavailable copy(Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            return new Unavailable(why);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unavailable) && this.why == ((Unavailable) other).why;
        }

        public int hashCode() {
            return this.why.hashCode();
        }

        public String toString() {
            return "Unavailable(why=" + this.why + ")";
        }

        public Unavailable(Why why) {
            Intrinsics.checkNotNullParameter(why, "why");
            this.why = why;
        }

        public final Why getWhy() {
            return this.why;
        }
    }
}
