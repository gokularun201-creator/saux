package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.core.model.KeyPoolManager;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderKeysKt;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/voice/model/ProviderStoreVoiceAccountSource;", "Lcom/wangzan101/mika/voice/model/VoiceProviderAccountSource;", "store", "Lcom/wangzan101/mika/settings/ProviderStore;", "<init>", "(Lcom/wangzan101/mika/settings/ProviderStore;)V", "provider", "Lcom/wangzan101/mika/settings/Provider;", "id", "", "activeApiKey", "hasKey", "", "keyRevision", "", "headers", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderStoreVoiceAccountSource implements VoiceProviderAccountSource {
    public static final int $stable = 8;
    private final ProviderStore store;

    public ProviderStoreVoiceAccountSource(ProviderStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
    }

    @Override // com.wangzan101.mika.voice.model.VoiceProviderAccountSource
    public Provider provider(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.store.provider(id);
    }

    @Override // com.wangzan101.mika.voice.model.VoiceProviderAccountSource
    public String activeApiKey(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String strActiveApiKey = ProviderKeysKt.activeApiKey(this.store, id);
        if (strActiveApiKey != null) {
            return strActiveApiKey;
        }
        String strProviderKey = ProviderKeysKt.providerKey(this.store, id);
        if (strProviderKey != null) {
            return (String) CollectionsKt.firstOrNull((List) KeyPoolManager.INSTANCE.getShared().parseKeys(strProviderKey));
        }
        return null;
    }

    @Override // com.wangzan101.mika.voice.model.VoiceProviderAccountSource
    public boolean hasKey(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return ProviderKeysKt.hasKey(this.store, id);
    }

    @Override // com.wangzan101.mika.voice.model.VoiceProviderAccountSource
    public long keyRevision(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Long l = this.store.getProviderKeyRevisions$app_release().getValue().get(id);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.wangzan101.mika.voice.model.VoiceProviderAccountSource
    public Map<String, String> headers(Provider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return ProviderModelFactoryKt.clientHeaders(this.store, provider);
    }
}
