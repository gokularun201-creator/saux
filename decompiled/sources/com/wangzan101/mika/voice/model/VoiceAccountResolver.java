package com.wangzan101.mika.voice.model;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderConfig;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceAccountResolver;", "", "providers", "Lcom/wangzan101/mika/voice/model/VoiceProviderAccountSource;", "owned", "Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceProviderAccountSource;Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;)V", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "(Lcom/wangzan101/mika/settings/ProviderStore;Lcom/wangzan101/mika/voice/model/VoiceOwnedAccountSource;)V", "resolve", "Lcom/wangzan101/mika/voice/model/ResolvedAccount;", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/voice/model/VoiceService;", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/VoiceModel;", "configurationFingerprint", "", "credentialsConfigured", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceAccountResolver {
    public static final int $stable = 0;
    private final VoiceOwnedAccountSource owned;
    private final VoiceProviderAccountSource providers;

    public VoiceAccountResolver(VoiceProviderAccountSource providers, VoiceOwnedAccountSource owned) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(owned, "owned");
        this.providers = providers;
        this.owned = owned;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceAccountResolver(ProviderStore store, VoiceOwnedAccountSource owned) {
        this(new ProviderStoreVoiceAccountSource(store), owned);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(owned, "owned");
    }

    public final ResolvedAccount resolve(VoiceService service) throws VoiceModelError.MissingAccount, VoiceModelError.MissingCredentials {
        Intrinsics.checkNotNullParameter(service, "service");
        VoiceAccount account = service.getAccount();
        if (account instanceof VoiceAccount.ExistingProvider) {
            VoiceAccount.ExistingProvider existingProvider = (VoiceAccount.ExistingProvider) account;
            Provider provider = this.providers.provider(existingProvider.getProviderId());
            if (provider == null) {
                throw new VoiceModelError.MissingAccount(existingProvider.getProviderId());
            }
            String strActiveApiKey = this.providers.activeApiKey(provider.getId());
            if (strActiveApiKey == null) {
                strActiveApiKey = "";
            }
            return new ResolvedAccount.ExistingProvider(provider, new VoiceCredentials(strActiveApiKey, null, null, 6, null), this.providers.headers(provider), this.providers.keyRevision(provider.getId()), this.providers.hasKey(provider.getId()));
        }
        if (account instanceof VoiceAccount.VoiceOwned) {
            VoiceAccount.VoiceOwned voiceOwned = (VoiceAccount.VoiceOwned) account;
            VoiceCredentials voiceCredentials = this.owned.read(voiceOwned.getSecretId());
            if (voiceCredentials == null) {
                throw new VoiceModelError.MissingCredentials(null, 1, null);
            }
            return new ResolvedAccount.VoiceOwned(voiceOwned.getSecretId(), voiceCredentials, false, this.owned.configurationToken(voiceOwned.getSecretId()), 4, null);
        }
        if (Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
            return ResolvedAccount.None.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ResolvedVoiceModel resolve(VoiceService service, VoiceModel model) throws VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(model, "model");
        if (!Intrinsics.areEqual(service.getId(), model.getServiceId())) {
            throw new VoiceModelError.IncompleteConfig("Voice model belongs to another service");
        }
        return new ResolvedVoiceModel(service, model, resolve(service), configurationFingerprint(service, model));
    }

    public final String configurationFingerprint(VoiceService service, VoiceModel model) throws VoiceModelError.MissingAccount {
        String strAccount;
        String baseUrl;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(model, "model");
        VoiceAccount account = service.getAccount();
        if (account instanceof VoiceAccount.ExistingProvider) {
            VoiceAccount.ExistingProvider existingProvider = (VoiceAccount.ExistingProvider) account;
            Provider provider = this.providers.provider(existingProvider.getProviderId());
            if (provider == null) {
                throw new VoiceModelError.MissingAccount(existingProvider.getProviderId());
            }
            VoiceFingerprints voiceFingerprints = VoiceFingerprints.INSTANCE;
            String id = provider.getId();
            ProviderConfig.Kind kind = provider.getKind();
            String baseUrl2 = provider.getBaseUrl();
            String sessionHeader = provider.getSessionHeader();
            if (sessionHeader == null) {
                sessionHeader = "";
            }
            strAccount = voiceFingerprints.account("provider:" + id + "|" + kind + "|" + baseUrl2 + "|" + sessionHeader + "|" + this.providers.keyRevision(provider.getId()));
            baseUrl = provider.getBaseUrl();
        } else {
            if (account instanceof VoiceAccount.VoiceOwned) {
                VoiceAccount.VoiceOwned voiceOwned = (VoiceAccount.VoiceOwned) account;
                strAccount = VoiceFingerprints.INSTANCE.account("owned:" + voiceOwned.getSecretId() + "|" + this.owned.configurationToken(voiceOwned.getSecretId()));
            } else {
                if (!Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                strAccount = VoiceFingerprints.INSTANCE.account(ProviderStore.USE_NONE);
            }
            baseUrl = null;
        }
        return VoiceFingerprints.INSTANCE.model(strAccount, baseUrl, model);
    }

    public final boolean credentialsConfigured(VoiceService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        VoiceAccount account = service.getAccount();
        if (account instanceof VoiceAccount.ExistingProvider) {
            return this.providers.hasKey(((VoiceAccount.ExistingProvider) account).getProviderId());
        }
        if (account instanceof VoiceAccount.VoiceOwned) {
            if (StringsKt.isBlank(this.owned.configurationToken(((VoiceAccount.VoiceOwned) account).getSecretId()))) {
                return false;
            }
        } else if (!Intrinsics.areEqual(account, VoiceAccount.None.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return true;
    }
}
