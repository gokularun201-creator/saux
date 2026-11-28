package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderVoiceOffers.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/ProviderVoiceOffer;", "", "provider", "Lcom/wangzan101/mika/settings/Provider;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "<init>", "(Lcom/wangzan101/mika/settings/Provider;Lcom/wangzan101/mika/voice/model/VoiceModel;)V", "getProvider", "()Lcom/wangzan101/mika/settings/Provider;", "getModel", "()Lcom/wangzan101/mika/voice/model/VoiceModel;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProviderVoiceOffer {
    public static final int $stable = 8;
    private final VoiceModel model;
    private final Provider provider;

    public static /* synthetic */ ProviderVoiceOffer copy$default(ProviderVoiceOffer providerVoiceOffer, Provider provider, VoiceModel voiceModel, int i, Object obj) {
        if ((i & 1) != 0) {
            provider = providerVoiceOffer.provider;
        }
        if ((i & 2) != 0) {
            voiceModel = providerVoiceOffer.model;
        }
        return providerVoiceOffer.copy(provider, voiceModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Provider getProvider() {
        return this.provider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceModel getModel() {
        return this.model;
    }

    public final ProviderVoiceOffer copy(Provider provider, VoiceModel model) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(model, "model");
        return new ProviderVoiceOffer(provider, model);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProviderVoiceOffer)) {
            return false;
        }
        ProviderVoiceOffer providerVoiceOffer = (ProviderVoiceOffer) other;
        return Intrinsics.areEqual(this.provider, providerVoiceOffer.provider) && Intrinsics.areEqual(this.model, providerVoiceOffer.model);
    }

    public int hashCode() {
        return (this.provider.hashCode() * 31) + this.model.hashCode();
    }

    public String toString() {
        return "ProviderVoiceOffer(provider=" + this.provider + ", model=" + this.model + ")";
    }

    public ProviderVoiceOffer(Provider provider, VoiceModel model) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(model, "model");
        this.provider = provider;
        this.model = model;
    }

    public final VoiceModel getModel() {
        return this.model;
    }

    public final Provider getProvider() {
        return this.provider;
    }
}
