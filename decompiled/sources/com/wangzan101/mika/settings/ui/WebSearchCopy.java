package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.search.WebSearchProvider;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.settings.GroundingStatus;
import com.wangzan101.mika.settings.WebSearchConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebSearchSettings.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0005J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/settings/ui/WebSearchCopy;", "", "<init>", "()V", "name", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/search/WebSearchProvider;", AppsAfterTask.KEY_NOTE, "groundingUnavailableMessage", "grounding", "Lcom/wangzan101/mika/settings/GroundingStatus;", "keyLabel", "endpointLabel", "ENDPOINT_PLACEHOLDER", "problem", "why", "Lcom/wangzan101/mika/core/search/WebSearchProvider$Problem;", "keyPage", "value", "config", "Lcom/wangzan101/mika/settings/WebSearchConfig;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebSearchCopy {
    public static final int $stable = 0;
    public static final String ENDPOINT_PLACEHOLDER = "https://searx.example.org";
    public static final WebSearchCopy INSTANCE = new WebSearchCopy();

    /* JADX INFO: compiled from: WebSearchSettings.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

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
            int[] iArr2 = new int[WebSearchProvider.Problem.values().length];
            try {
                iArr2[WebSearchProvider.Problem.Endpoint.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[WebSearchProvider.Problem.Key.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[WebSearchProvider.Problem.UnsupportedProvider.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private WebSearchCopy() {
    }

    public final String name(WebSearchProvider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
            case 1:
                return "Google Search";
            case 2:
                return "You.com";
            case 3:
                return "Jina";
            case 4:
                return "Exa";
            case 5:
                return "DeepSeek";
            case 6:
                return "SearXNG";
            case 7:
                return "Saux";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String note(WebSearchProvider p) {
        int i;
        Intrinsics.checkNotNullParameter(p, "p");
        switch (WhenMappings.$EnumSwitchMapping$0[p.ordinal()]) {
            case 1:
                i = R.string.web_search_note_google;
                break;
            case 2:
                i = R.string.web_search_note_you;
                break;
            case 3:
                i = R.string.web_search_note_jina;
                break;
            case 4:
                i = R.string.web_search_note_exa;
                break;
            case 5:
                i = R.string.web_search_note_deepseek;
                break;
            case 6:
                i = R.string.web_search_note_searxng;
                break;
            case 7:
                return "Built-in free web search (powered by DuckDuckGo). Works without an API key (unlimited, zero-cost).";
            default:
                throw new NoWhenBranchMatchedException();
        }
        return UiTextKt.tr(i, new Object[0]);
    }

    public final String groundingUnavailableMessage(GroundingStatus grounding) {
        Intrinsics.checkNotNullParameter(grounding, "grounding");
        String providerName = grounding.getProviderName();
        if (providerName == null || StringsKt.isBlank(providerName)) {
            return UiTextKt.tr(R.string.web_search_google_unavailable_none, new Object[0]);
        }
        return UiTextKt.tr(R.string.web_search_google_unavailable_provider, grounding.getProviderName());
    }

    public final String keyLabel(WebSearchProvider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        return UiTextKt.tr(p.getKeyRequired() ? R.string.web_search_api_key_required : R.string.web_search_api_key, new Object[0]);
    }

    public final String endpointLabel() {
        return UiTextKt.tr(R.string.web_search_searxng_url, new Object[0]);
    }

    public static /* synthetic */ String problem$default(WebSearchCopy webSearchCopy, WebSearchProvider webSearchProvider, WebSearchProvider.Problem problem, GroundingStatus groundingStatus, int i, Object obj) {
        if ((i & 4) != 0) {
            groundingStatus = new GroundingStatus(false, null, 3, null);
        }
        return webSearchCopy.problem(webSearchProvider, problem, groundingStatus);
    }

    public final String problem(WebSearchProvider p, WebSearchProvider.Problem why, GroundingStatus grounding) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(why, "why");
        Intrinsics.checkNotNullParameter(grounding, "grounding");
        int i = WhenMappings.$EnumSwitchMapping$1[why.ordinal()];
        if (i == 1) {
            return UiTextKt.tr(R.string.web_search_invalid_endpoint, new Object[0]);
        }
        if (i == 2) {
            return UiTextKt.tr(R.string.web_search_missing_key, name(p));
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return groundingUnavailableMessage(grounding);
    }

    public final String keyPage(WebSearchProvider p) {
        Intrinsics.checkNotNullParameter(p, "p");
        int i = WhenMappings.$EnumSwitchMapping$0[p.ordinal()];
        if (i == 2) {
            return "https://you.com/platform/api-keys";
        }
        if (i == 3) {
            return "https://jina.ai/?sui=apikey";
        }
        if (i == 4) {
            return "https://dashboard.exa.ai/api-keys";
        }
        if (i != 5) {
            return null;
        }
        return "https://platform.deepseek.com/api_keys";
    }

    public final String value(WebSearchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.getEnabled()) {
            return UiTextKt.tr(R.string.state_off, new Object[0]);
        }
        if (config.getProvider() == WebSearchProvider.Google && !config.getGrounding().getAvailable()) {
            return UiTextKt.tr(R.string.web_search_google_unavailable_value, new Object[0]);
        }
        return name(config.getProvider());
    }
}
