package com.wangzan101.mika.settings;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.search.DeepSeekSearch;
import com.wangzan101.mika.core.search.ExaSearch;
import com.wangzan101.mika.core.search.JinaSearch;
import com.wangzan101.mika.core.search.SearxngSearch;
import com.wangzan101.mika.core.search.WebSearch;
import com.wangzan101.mika.core.search.WebSearchProvider;
import com.wangzan101.mika.core.search.YouSearch;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/settings/WebSearchSettings;", "", "prefs", "Landroid/content/SharedPreferences;", "cipher", "Lcom/wangzan101/mika/settings/KeyCipher;", "groundingStatus", "Lkotlin/Function0;", "Lcom/wangzan101/mika/settings/GroundingStatus;", "googleSearch", "Lcom/wangzan101/mika/core/search/WebSearch;", "<init>", "(Landroid/content/SharedPreferences;Lcom/wangzan101/mika/settings/KeyCipher;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "get", "Lcom/wangzan101/mika/settings/WebSearchConfig;", "set", "", "config", NotificationCompat.CATEGORY_SERVICE, "legacyOfficial", "Lcom/wangzan101/mika/core/search/WebSearchProvider;", WebSearchSettings.LEGACY_ENDPOINT, "", "decrypt", "encoded", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSearchSettings {
    private static final String ENABLED = "enabled";
    private static final String LEGACY_API_KEY = "api_key_encrypted";
    private static final String LEGACY_ENDPOINT = "endpoint";
    private static final String PREFS = "web_search";
    private static final String PROVIDER = "provider";
    private final KeyCipher cipher;
    private final Function0<WebSearch> googleSearch;
    private final Function0<GroundingStatus> groundingStatus;
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WebSearchSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WebSearchProvider.values().length];
            try {
                iArr[WebSearchProvider.Google.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WebSearchProvider.You.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WebSearchProvider.Jina.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WebSearchProvider.Exa.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WebSearchProvider.DeepSeek.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WebSearchProvider.SearXNG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[WebSearchProvider.Saux.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebSearchSettings(SharedPreferences prefs, KeyCipher cipher, Function0<GroundingStatus> groundingStatus, Function0<? extends WebSearch> googleSearch) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(groundingStatus, "groundingStatus");
        Intrinsics.checkNotNullParameter(googleSearch, "googleSearch");
        this.prefs = prefs;
        this.cipher = cipher;
        this.groundingStatus = groundingStatus;
        this.googleSearch = googleSearch;
    }

    public /* synthetic */ WebSearchSettings(SharedPreferences sharedPreferences, KeyCipher keyCipher, Function0 function0, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i & 2) != 0 ? KeyCipherKt.KeystoreKeyCipher("mika-web-search-key") : keyCipher, (i & 4) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.WebSearchSettings$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WebSearchSettings._init_$lambda$0();
            }
        } : function0, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.settings.WebSearchSettings.2
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GroundingStatus _init_$lambda$0() {
        return new GroundingStatus(false, null, 3, null);
    }

    public final WebSearchConfig get() {
        String strDecrypt;
        String string;
        GroundingStatus groundingStatusInvoke = this.groundingStatus.invoke();
        EnumEntries<WebSearchProvider> entries = WebSearchProvider.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
        Iterator<WebSearchProvider> it = entries.iterator();
        while (true) {
            strDecrypt = "";
            if (!it.hasNext()) {
                break;
            }
            WebSearchProvider next = it.next();
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            WebSearchProvider webSearchProvider = next;
            if (!webSearchProvider.getNeedsEndpoint() || (string = this.prefs.getString(INSTANCE.endpointKey(webSearchProvider), null)) == null) {
                string = "";
            }
            if (webSearchProvider.getTakesKey()) {
                strDecrypt = decrypt(this.prefs.getString(INSTANCE.apiKeyKey(webSearchProvider), null));
            }
            linkedHashMap2.put(next, new WebSearchEntry(string, strDecrypt));
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        boolean z = this.prefs.getBoolean("enabled", false);
        WebSearchProvider webSearchProviderOf = WebSearchProvider.INSTANCE.of(this.prefs.getString(PROVIDER, null));
        if (webSearchProviderOf != null) {
            return new WebSearchConfig(z, webSearchProviderOf, linkedHashMap3, groundingStatusInvoke);
        }
        String string2 = this.prefs.getString(LEGACY_ENDPOINT, null);
        strDecrypt = string2 != null ? string2 : "";
        WebSearchProvider webSearchProviderLegacyOfficial = legacyOfficial(strDecrypt);
        if (webSearchProviderLegacyOfficial != null) {
            return new WebSearchConfig(z, webSearchProviderLegacyOfficial, MapsKt.plus(linkedHashMap3, TuplesKt.to(webSearchProviderLegacyOfficial, new WebSearchEntry(null, decrypt(this.prefs.getString(LEGACY_API_KEY, null)), 1, null))), groundingStatusInvoke);
        }
        if (StringsKt.isBlank(strDecrypt)) {
            return groundingStatusInvoke.getAvailable() ? new WebSearchConfig(false, WebSearchProvider.Google, linkedHashMap3, groundingStatusInvoke) : new WebSearchConfig(z, WebSearchProvider.Saux, linkedHashMap3, groundingStatusInvoke);
        }
        return new WebSearchConfig(false, WebSearchProvider.Saux, linkedHashMap3, groundingStatusInvoke);
    }

    public final synchronized void set(WebSearchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getProblem() != null) {
            throw new IllegalArgumentException(("Invalid web search configuration: " + config.getProblem()).toString());
        }
        SharedPreferences.Editor editorRemove = this.prefs.edit().putBoolean("enabled", config.getEnabled()).putString(PROVIDER, config.getProvider().getWire()).remove(LEGACY_ENDPOINT).remove(LEGACY_API_KEY);
        for (WebSearchProvider webSearchProvider : WebSearchProvider.getEntries()) {
            WebSearchEntry webSearchEntry = config.getEntries().get(webSearchProvider);
            if (webSearchEntry != null) {
                if (webSearchProvider.getNeedsEndpoint()) {
                    editorRemove.putString(INSTANCE.endpointKey(webSearchProvider), StringsKt.trim((CharSequence) webSearchEntry.getEndpoint()).toString());
                }
                if (webSearchProvider.getTakesKey()) {
                    String string = StringsKt.trim((CharSequence) webSearchEntry.getApiKey()).toString();
                    if (string.length() == 0) {
                        editorRemove.remove(INSTANCE.apiKeyKey(webSearchProvider));
                    } else {
                        String strApiKeyKey = INSTANCE.apiKeyKey(webSearchProvider);
                        Base64.Encoder encoder = Base64.getEncoder();
                        KeyCipher keyCipher = this.cipher;
                        byte[] bytes = string.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        editorRemove.putString(strApiKeyKey, encoder.encodeToString(keyCipher.encrypt(bytes)));
                    }
                }
            }
        }
        if (!editorRemove.commit()) {
            throw new IllegalStateException("Cannot save web search settings".toString());
        }
    }

    public final WebSearch service() {
        WebSearchConfig webSearchConfig = get();
        if (!webSearchConfig.getEnabled() || webSearchConfig.getProblem() != null) {
            return null;
        }
        WebSearchEntry current = webSearchConfig.getCurrent();
        switch (WhenMappings.$EnumSwitchMapping$0[webSearchConfig.getProvider().ordinal()]) {
            case 1:
                if (webSearchConfig.getGrounding().getAvailable()) {
                    return this.googleSearch.invoke();
                }
                return null;
            case 2:
                return new YouSearch(current.getApiKey(), null, null, null, 14, null);
            case 3:
                return new JinaSearch(current.getApiKey(), null, null, 6, null);
            case 4:
                return new ExaSearch(current.getApiKey(), null, null, 6, null);
            case 5:
                return new DeepSeekSearch(current.getApiKey(), null, null, 6, null);
            case 6:
                HttpUrl endpoint = WebSearch.INSTANCE.parseEndpoint(current.getEndpoint());
                if (endpoint != null) {
                    return new SearxngSearch(endpoint, null, 2, null);
                }
                throw new IllegalStateException("Required value was null.".toString());
            case 7:
                return new com.wangzan101.mika.core.search.SauxSearch();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final WebSearchProvider legacyOfficial(String endpoint) {
        HttpUrl endpoint2 = WebSearch.INSTANCE.parseEndpoint(endpoint);
        String strHost = endpoint2 != null ? endpoint2.host() : null;
        if (Intrinsics.areEqual(strHost, "api.exa.ai")) {
            return WebSearchProvider.Exa;
        }
        if (Intrinsics.areEqual(strHost, "s.jina.ai")) {
            return WebSearchProvider.Jina;
        }
        return null;
    }

    private final String decrypt(String encoded) {
        Object objM9749constructorimpl;
        String str;
        if (encoded != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                WebSearchSettings webSearchSettings = this;
                KeyCipher keyCipher = this.cipher;
                byte[] bArrDecode = Base64.getDecoder().decode(encoded);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                objM9749constructorimpl = Result.m9749constructorimpl(new String(keyCipher.decrypt(bArrDecode), Charsets.UTF_8));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = "";
            }
            str = (String) objM9749constructorimpl;
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: compiled from: WebSearchSettings.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/WebSearchSettings$Companion;", "", "<init>", "()V", "PREFS", "", "ENABLED", "PROVIDER", "LEGACY_ENDPOINT", "LEGACY_API_KEY", "endpointKey", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/search/WebSearchProvider;", "apiKeyKey", "get", "Lcom/wangzan101/mika/settings/WebSearchSettings;", "context", "Landroid/content/Context;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String endpointKey(WebSearchProvider p) {
            return "endpoint_" + p.getWire();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String apiKeyKey(WebSearchProvider p) {
            return "api_key_encrypted_" + p.getWire();
        }

        public final WebSearchSettings get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Context applicationContext = context.getApplicationContext();
            final Function0 function0 = new Function0() { // from class: com.wangzan101.mika.settings.WebSearchSettings$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebSearchSettings.Companion.get$lambda$0(applicationContext);
                }
            };
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(WebSearchSettings.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new WebSearchSettings(sharedPreferences, null, new Function0() { // from class: com.wangzan101.mika.settings.WebSearchSettings$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebSearchSettings.Companion.get$lambda$1(function0);
                }
            }, new Function0() { // from class: com.wangzan101.mika.settings.WebSearchSettings$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WebSearchSettings.Companion.get$lambda$2(function0);
                }
            }, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final ProviderStore get$lambda$0(Context context) {
            ProviderStore.Owner owner = context instanceof ProviderStore.Owner ? (ProviderStore.Owner) context : null;
            if (owner != null) {
                return owner.getProviders();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final GroundingStatus get$lambda$1(Function0 function0) {
            GroundingStatus groundingStatus;
            ProviderStore providerStore = (ProviderStore) function0.invoke();
            return (providerStore == null || (groundingStatus = ProviderServicesKt.groundingStatus(providerStore)) == null) ? new GroundingStatus(false, null, 3, null) : groundingStatus;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WebSearch get$lambda$2(Function0 function0) {
            ProviderStore providerStore = (ProviderStore) function0.invoke();
            if (providerStore != null) {
                return ProviderServicesKt.m8386googleGroundingSearchgxaFmzQ$default(providerStore, null, 1, null);
            }
            return null;
        }
    }
}
