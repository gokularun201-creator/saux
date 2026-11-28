package com.wangzan101.mika.voice;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechChoice.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice;", "", "Auto", "System", "Off", "Provider", "Doubao", "FunAsr", "Bailian", "Lcom/wangzan101/mika/voice/SpeechChoice$Auto;", "Lcom/wangzan101/mika/voice/SpeechChoice$Bailian;", "Lcom/wangzan101/mika/voice/SpeechChoice$Doubao;", "Lcom/wangzan101/mika/voice/SpeechChoice$FunAsr;", "Lcom/wangzan101/mika/voice/SpeechChoice$Off;", "Lcom/wangzan101/mika/voice/SpeechChoice$Provider;", "Lcom/wangzan101/mika/voice/SpeechChoice$System;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechChoice {

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$Auto;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Auto implements SpeechChoice {
        public static final int $stable = 0;
        public static final Auto INSTANCE = new Auto();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Auto)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1556819915;
        }

        public String toString() {
            return "Auto";
        }

        private Auto() {
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$System;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class System implements SpeechChoice {
        public static final int $stable = 0;
        public static final System INSTANCE = new System();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof System)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -936322251;
        }

        public String toString() {
            return "System";
        }

        private System() {
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$Off;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Off implements SpeechChoice {
        public static final int $stable = 0;
        public static final Off INSTANCE = new Off();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Off)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1297133015;
        }

        public String toString() {
            return "Off";
        }

        private Off() {
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$Provider;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "providerId", "", ProviderStore.USE_MODEL, "method", "Lcom/wangzan101/mika/voice/TranscribeMethod;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/voice/TranscribeMethod;)V", "getProviderId", "()Ljava/lang/String;", "getModel", "getMethod", "()Lcom/wangzan101/mika/voice/TranscribeMethod;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Provider implements SpeechChoice {
        public static final int $stable = 0;
        private final TranscribeMethod method;
        private final String model;
        private final String providerId;

        public static /* synthetic */ Provider copy$default(Provider provider, String str, String str2, TranscribeMethod transcribeMethod, int i, Object obj) {
            if ((i & 1) != 0) {
                str = provider.providerId;
            }
            if ((i & 2) != 0) {
                str2 = provider.model;
            }
            if ((i & 4) != 0) {
                transcribeMethod = provider.method;
            }
            return provider.copy(str, str2, transcribeMethod);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProviderId() {
            return this.providerId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModel() {
            return this.model;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TranscribeMethod getMethod() {
            return this.method;
        }

        public final Provider copy(String providerId, String model, TranscribeMethod method) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(method, "method");
            return new Provider(providerId, model, method);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Provider)) {
                return false;
            }
            Provider provider = (Provider) other;
            return Intrinsics.areEqual(this.providerId, provider.providerId) && Intrinsics.areEqual(this.model, provider.model) && this.method == provider.method;
        }

        public int hashCode() {
            return (((this.providerId.hashCode() * 31) + this.model.hashCode()) * 31) + this.method.hashCode();
        }

        public String toString() {
            return "Provider(providerId=" + this.providerId + ", model=" + this.model + ", method=" + this.method + ")";
        }

        public Provider(String providerId, String model, TranscribeMethod method) {
            Intrinsics.checkNotNullParameter(providerId, "providerId");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(method, "method");
            this.providerId = providerId;
            this.model = model;
            this.method = method;
        }

        public final TranscribeMethod getMethod() {
            return this.method;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getProviderId() {
            return this.providerId;
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$Doubao;", "Lcom/wangzan101/mika/voice/SpeechChoice;", "resourceId", "", "<init>", "(Ljava/lang/String;)V", "getResourceId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Doubao implements SpeechChoice {
        public static final int $stable = 0;
        private final String resourceId;

        /* JADX WARN: Multi-variable type inference failed */
        public Doubao() {
            this(null, 1, 0 == true ? 1 : 0);
        }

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

        public /* synthetic */ Doubao(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? DoubaoProtocol.DURATION : str);
        }

        public final String getResourceId() {
            return this.resourceId;
        }
    }

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$FunAsr;", "Lcom/wangzan101/mika/voice/SpeechChoice;", ImagesContract.URL, "", "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "getUrl", "()Ljava/lang/String;", "getLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FunAsr implements SpeechChoice {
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

    /* JADX INFO: compiled from: SpeechChoice.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechChoice$Bailian;", "Lcom/wangzan101/mika/voice/SpeechChoice;", ProviderStore.USE_MODEL, "", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", VoiceVendors.F_WORKSPACE, "language", "Lcom/wangzan101/mika/voice/AsrLanguage;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/voice/BailianRegion;Ljava/lang/String;Lcom/wangzan101/mika/voice/AsrLanguage;)V", "getModel", "()Ljava/lang/String;", "getRegion", "()Lcom/wangzan101/mika/voice/BailianRegion;", "getWorkspace", "getLanguage", "()Lcom/wangzan101/mika/voice/AsrLanguage;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bailian implements SpeechChoice {
        public static final int $stable = 0;
        private final AsrLanguage language;
        private final String model;
        private final BailianRegion region;
        private final String workspace;

        public Bailian() {
            this(null, null, null, null, 15, null);
        }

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
            this((i & 1) != 0 ? BailianProtocol.DEFAULT_MODEL : str, (i & 2) != 0 ? BailianRegion.Beijing : bailianRegion, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? AsrLanguage.Auto : asrLanguage);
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

        public final AsrLanguage getLanguage() {
            return this.language;
        }
    }
}
