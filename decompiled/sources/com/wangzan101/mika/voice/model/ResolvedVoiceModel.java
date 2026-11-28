package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "account", "Lcom/wangzan101/mika/voice/model/ResolvedAccount;", "configurationFingerprint", "", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceService;Lcom/wangzan101/mika/voice/model/VoiceModel;Lcom/wangzan101/mika/voice/model/ResolvedAccount;Ljava/lang/String;)V", "getService", "()Lcom/wangzan101/mika/voice/model/VoiceService;", "getModel", "()Lcom/wangzan101/mika/voice/model/VoiceModel;", "getAccount", "()Lcom/wangzan101/mika/voice/model/ResolvedAccount;", "getConfigurationFingerprint", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResolvedVoiceModel {
    public static final int $stable = 8;
    private final ResolvedAccount account;
    private final String configurationFingerprint;
    private final VoiceModel model;
    private final VoiceService service;

    public static /* synthetic */ ResolvedVoiceModel copy$default(ResolvedVoiceModel resolvedVoiceModel, VoiceService voiceService, VoiceModel voiceModel, ResolvedAccount resolvedAccount, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceService = resolvedVoiceModel.service;
        }
        if ((i & 2) != 0) {
            voiceModel = resolvedVoiceModel.model;
        }
        if ((i & 4) != 0) {
            resolvedAccount = resolvedVoiceModel.account;
        }
        if ((i & 8) != 0) {
            str = resolvedVoiceModel.configurationFingerprint;
        }
        return resolvedVoiceModel.copy(voiceService, voiceModel, resolvedAccount, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceService getService() {
        return this.service;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VoiceModel getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ResolvedAccount getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConfigurationFingerprint() {
        return this.configurationFingerprint;
    }

    public final ResolvedVoiceModel copy(VoiceService service, VoiceModel model, ResolvedAccount account, String configurationFingerprint) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(configurationFingerprint, "configurationFingerprint");
        return new ResolvedVoiceModel(service, model, account, configurationFingerprint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedVoiceModel)) {
            return false;
        }
        ResolvedVoiceModel resolvedVoiceModel = (ResolvedVoiceModel) other;
        return Intrinsics.areEqual(this.service, resolvedVoiceModel.service) && Intrinsics.areEqual(this.model, resolvedVoiceModel.model) && Intrinsics.areEqual(this.account, resolvedVoiceModel.account) && Intrinsics.areEqual(this.configurationFingerprint, resolvedVoiceModel.configurationFingerprint);
    }

    public int hashCode() {
        return (((((this.service.hashCode() * 31) + this.model.hashCode()) * 31) + this.account.hashCode()) * 31) + this.configurationFingerprint.hashCode();
    }

    public String toString() {
        return "ResolvedVoiceModel(service=" + this.service + ", model=" + this.model + ", account=" + this.account + ", configurationFingerprint=" + this.configurationFingerprint + ")";
    }

    public ResolvedVoiceModel(VoiceService service, VoiceModel model, ResolvedAccount account, String configurationFingerprint) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(configurationFingerprint, "configurationFingerprint");
        this.service = service;
        this.model = model;
        this.account = account;
        this.configurationFingerprint = configurationFingerprint;
    }

    public final VoiceService getService() {
        return this.service;
    }

    public final VoiceModel getModel() {
        return this.model;
    }

    public final ResolvedAccount getAccount() {
        return this.account;
    }

    public final String getConfigurationFingerprint() {
        return this.configurationFingerprint;
    }
}
