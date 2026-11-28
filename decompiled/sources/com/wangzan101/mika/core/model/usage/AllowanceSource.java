package com.wangzan101.mika.core.model.usage;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: ProviderAllowance.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/AllowanceSource;", "", ImagesContract.URL, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrl$core", "()Ljava/lang/String;", "DeepSeek", "Kimi", "SiliconFlow", ProviderStore.OPENROUTER_NAME, ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AllowanceSource {
    DeepSeek("https://api.deepseek.com/user/balance"),
    Kimi("https://api.moonshot.cn/v1/users/me/balance"),
    SiliconFlow("https://api.siliconflow.cn/v1/user/info"),
    OpenRouter("https://openrouter.ai/api/v1/key");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String url;

    public static EnumEntries<AllowanceSource> getEntries() {
        return $ENTRIES;
    }

    AllowanceSource(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: getUrl$core, reason: from getter */
    public final String getUrl() {
        return this.url;
    }
}
