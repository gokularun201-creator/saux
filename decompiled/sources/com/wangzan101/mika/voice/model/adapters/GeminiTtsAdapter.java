package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.model.GeminiTtsModel;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.settings.Provider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.ResolvedAccount;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: TtsAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/GeminiTtsAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/TtsAdapter;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "protocol", "Lcom/wangzan101/mika/voice/model/TtsProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/TtsProtocol;", "create", "Lcom/wangzan101/mika/core/model/TtsModel;", "context", "Landroid/content/Context;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeminiTtsAdapter implements TtsAdapter {
    public static final int $stable = 8;
    private final OkHttpClient http;
    private final TtsProtocol protocol;

    /* JADX WARN: Multi-variable type inference failed */
    public GeminiTtsAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public GeminiTtsAdapter(OkHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
        this.protocol = TtsProtocol.GeminiTts;
    }

    public /* synthetic */ GeminiTtsAdapter(OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? TtsAdaptersKt.getTtsHttp() : okHttpClient);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.TtsAdapter
    public TtsModel create(Context context, final ResolvedVoiceModel model, final TtsCapabilities capabilities) throws VoiceModelError.MissingCredentials, VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        final Provider providerLegacyProvider = SttAdaptersKt.legacyProvider(model, TtsAdaptersKt.ttsBinding(model, getProtocol()).getEndpoint(), true);
        final String apiKey = model.getAccount().getCredentials().getApiKey();
        if (StringsKt.isBlank(apiKey)) {
            throw new VoiceModelError.MissingCredentials(null, 1, null);
        }
        return TtsAdaptersKt.categorized((GeminiTtsModel) TtsAdaptersKt.categorizedCreation(new Function0() { // from class: com.wangzan101.mika.voice.model.adapters.GeminiTtsAdapter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GeminiTtsAdapter.create$lambda$0(providerLegacyProvider, apiKey, model, capabilities, this);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeminiTtsModel create$lambda$0(Provider provider, String str, ResolvedVoiceModel resolvedVoiceModel, TtsCapabilities ttsCapabilities, GeminiTtsAdapter geminiTtsAdapter) {
        String baseUrl = provider.getBaseUrl();
        String id = resolvedVoiceModel.getModel().getId();
        OkHttpClient okHttpClient = geminiTtsAdapter.http;
        ResolvedAccount account = resolvedVoiceModel.getAccount();
        ResolvedAccount.ExistingProvider existingProvider = account instanceof ResolvedAccount.ExistingProvider ? (ResolvedAccount.ExistingProvider) account : null;
        Map<String, String> headers = existingProvider != null ? existingProvider.getHeaders() : null;
        return new GeminiTtsModel(baseUrl, str, id, ttsCapabilities, okHttpClient, headers == null ? MapsKt.emptyMap() : headers);
    }
}
