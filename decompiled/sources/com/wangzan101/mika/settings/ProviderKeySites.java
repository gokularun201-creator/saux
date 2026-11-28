package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.oauth.OpenRouterAuth;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: ProviderKeySites.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderKeySites;", "", "<init>", "()V", "byHost", "", "", "forBaseUrl", "baseUrl", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderKeySites {
    public static final ProviderKeySites INSTANCE = new ProviderKeySites();
    private static final Map<String, String> byHost = MapsKt.mapOf(TuplesKt.to("api.deepseek.com", "https://platform.deepseek.com/api_keys"), TuplesKt.to("dashscope.aliyuncs.com", "https://bailian.console.aliyun.com/#/api-key"), TuplesKt.to("api.moonshot.cn", "https://platform.moonshot.cn/console/api-keys"), TuplesKt.to("open.bigmodel.cn", "https://bigmodel.cn/usercenter/proj-mgmt/apikeys"), TuplesKt.to("api.siliconflow.cn", "https://cloud.siliconflow.cn/account/ak"), TuplesKt.to("ark.cn-beijing.volces.com", "https://ark.volcengine.com/region:cn-beijing/openManagement?advancedActiveKey=model"), TuplesKt.to("api.minimax.cn", "https://platform.minimaxi.com/user-center/basic-information/interface-key"), TuplesKt.to("api.stepfun.com", "https://platform.stepfun.com/interface-key"), TuplesKt.to("tokenhub.tencentmaas.com", "https://console.cloud.tencent.com/hunyuan/api-key"), TuplesKt.to("qianfan.baidubce.com", "https://console.bce.baidu.com/qianfan/ais/console/apiKey"), TuplesKt.to("openrouter.ai", OpenRouterAuth.KEYS_PAGE), TuplesKt.to("api.anthropic.com", "https://console.anthropic.com/settings/keys"), TuplesKt.to("generativelanguage.googleapis.com", "https://aistudio.google.com/app/apikey"), TuplesKt.to("api.openai.com", "https://platform.openai.com/api-keys"), TuplesKt.to("api.x.ai", "https://console.x.ai/"), TuplesKt.to("api.mistral.ai", "https://console.mistral.ai/api-keys"), TuplesKt.to("api.groq.com", "https://console.groq.com/keys"), TuplesKt.to("api.cloudflare.com", "https://dash.cloudflare.com/profile/api-tokens"));
    public static final int $stable = 8;

    private ProviderKeySites() {
    }

    public final String forBaseUrl(String baseUrl) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Map<String, String> map = byHost;
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) baseUrl).toString());
        return map.get(httpUrl != null ? httpUrl.host() : null);
    }
}
