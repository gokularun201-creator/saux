package com.wangzan101.mika.settings;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.Capabilities;
import com.wangzan101.mika.core.model.PromptCaching;
import com.wangzan101.mika.core.model.oauth.OpenRouterAuth;
import com.wangzan101.mika.core.model.oauth.XaiAuth;
import com.wangzan101.mika.core.safety.verify.EvidenceLedger;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ProviderPresets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000fH\u0002R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/settings/ProviderPresets;", "", "<init>", "()V", "caps", "Lcom/wangzan101/mika/core/model/Capabilities;", "vision", "", "context", "", "caching", "Lcom/wangzan101/mika/core/model/PromptCaching;", "forBaseUrl", "Lcom/wangzan101/mika/settings/ProviderPreset;", ImagesContract.URL, "", "matchesTemplate", "template", "forHost", McpCategory.ALL, "", "getAll", "()Ljava/util/List;", "custom", "getCustom", "()Lcom/wangzan101/mika/settings/ProviderPreset;", "pathOverlap", "presetUrl", "inputUrl", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderPresets {
    public static final int $stable;
    public static final ProviderPresets INSTANCE;
    private static final List<ProviderPreset> all;

    private ProviderPresets() {
    }

    static /* synthetic */ Capabilities caps$default(ProviderPresets providerPresets, boolean z, int i, PromptCaching promptCaching, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            i = ProviderStore.LEGACY_DEFAULT_CONTEXT_TOKENS;
        }
        if ((i2 & 4) != 0) {
            promptCaching = PromptCaching.Implicit;
        }
        return providerPresets.caps(z, i, promptCaching);
    }

    private final Capabilities caps(boolean vision, int context, PromptCaching caching) {
        return new Capabilities(true, vision, context, false, false, caching, 0, null, null, TarConstants.XSTAR_MULTIVOLUME_OFFSET, null);
    }

    public final ProviderPreset forBaseUrl(String url) {
        Object obj;
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<T> it = all.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ProviderPreset providerPreset = (ProviderPreset) next;
            if (providerPreset.getBaseUrl().length() > 0 && (Intrinsics.areEqual(StringsKt.trimEnd(url, IOUtils.DIR_SEPARATOR_UNIX), StringsKt.trimEnd(providerPreset.getBaseUrl(), IOUtils.DIR_SEPARATOR_UNIX)) || (StringsKt.contains$default((CharSequence) providerPreset.getBaseUrl(), AbstractJsonLexerKt.BEGIN_OBJ, false, 2, (Object) null) && INSTANCE.matchesTemplate(providerPreset.getBaseUrl(), url)))) {
                obj = next;
                break;
            }
        }
        return (ProviderPreset) obj;
    }

    private final boolean matchesTemplate(String template, String url) {
        List listSplit$default = StringsKt.split$default((CharSequence) template, new String[]{"{account_id}"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return false;
        }
        String str = (String) listSplit$default.get(0);
        String strTrimEnd = StringsKt.trimEnd((String) listSplit$default.get(1), IOUtils.DIR_SEPARATOR_UNIX);
        String strTrimEnd2 = StringsKt.trimEnd(StringsKt.trim((CharSequence) url).toString(), IOUtils.DIR_SEPARATOR_UNIX);
        if (!StringsKt.startsWith$default(strTrimEnd2, str, false, 2, (Object) null) || !StringsKt.endsWith$default(strTrimEnd2, strTrimEnd, false, 2, (Object) null)) {
            return false;
        }
        String strSubstring = strTrimEnd2.substring(str.length(), strTrimEnd2.length() - strTrimEnd.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str2 = strSubstring;
        return str2.length() > 0 && !StringsKt.contains$default((CharSequence) str2, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null);
    }

    public final ProviderPreset forHost(String url) {
        String strHost;
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) url).toString());
        Object next = null;
        if (httpUrl == null || (strHost = httpUrl.host()) == null) {
            return null;
        }
        List<ProviderPreset> list = all;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ProviderPreset providerPreset = (ProviderPreset) obj;
            if (!providerPreset.getSelfHosted() && providerPreset.getBaseUrl().length() > 0) {
                HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(providerPreset.getBaseUrl());
                if (Intrinsics.areEqual(httpUrl2 != null ? httpUrl2.host() : null, strHost)) {
                    arrayList.add(obj);
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iPathOverlap = INSTANCE.pathOverlap(((ProviderPreset) next).getBaseUrl(), url);
                do {
                    Object next2 = it.next();
                    int iPathOverlap2 = INSTANCE.pathOverlap(((ProviderPreset) next2).getBaseUrl(), url);
                    if (iPathOverlap < iPathOverlap2) {
                        next = next2;
                        iPathOverlap = iPathOverlap2;
                    }
                } while (it.hasNext());
            }
        }
        return (ProviderPreset) next;
    }

    public final List<ProviderPreset> getAll() {
        return all;
    }

    static {
        ProviderPresets providerPresets = new ProviderPresets();
        INSTANCE = providerPresets;
        all = CollectionsKt.listOf((Object[]) new ProviderPreset[]{new ProviderPreset("DeepSeek", ProviderConfig.Kind.OpenAiCompat, "https://api.deepseek.com", caps$default(providerPresets, false, 1000000, null, 5, null), null, false, CollectionsKt.listOf("deepseek"), CollectionsKt.listOf((Object[]) new String[]{ProviderStore.USE_NONE, "low", "high", "max"}), false, 304, null), new ProviderPreset("通义千问", ProviderConfig.Kind.OpenAiCompat, "https://dashscope.aliyuncs.com/compatible-mode/v1", caps$default(providerPresets, false, 0, PromptCaching.Explicit, 3, null), null, false, CollectionsKt.listOf("qwen"), null, false, 432, null), new ProviderPreset("Kimi", ProviderConfig.Kind.OpenAiCompat, "https://api.moonshot.cn/v1", caps$default(providerPresets, false, 0, null, 7, null), null, false, CollectionsKt.listOf((Object[]) new String[]{"kimi", "moonshot"}), null, false, 432, null), new ProviderPreset("智谱", ProviderConfig.Kind.OpenAiCompat, VoiceVendors.ZHIPU_BASE, caps$default(providerPresets, false, 0, null, 7, null), null, false, CollectionsKt.listOf("glm"), null, false, 432, null), new ProviderPreset("智谱 Coding Plan", ProviderConfig.Kind.OpenAiCompat, "https://open.bigmodel.cn/api/coding/paas/v4", caps$default(providerPresets, false, 0, null, 7, null), null, false, CollectionsKt.listOf("glm"), null, false, 432, null), new ProviderPreset("硅基流动", ProviderConfig.Kind.OpenAiCompat, VoiceVendors.SILICONFLOW_BASE, caps$default(providerPresets, false, 0, null, 7, null), null, false, null, null, false, 496, null), new ProviderPreset("火山方舟", ProviderConfig.Kind.OpenAiCompat, "https://ark.cn-beijing.volces.com/api/v3", caps$default(providerPresets, true, 128000, null, 4, null), null, false, CollectionsKt.listOf("doubao"), null, false, 432, null), new ProviderPreset("MiniMax", ProviderConfig.Kind.OpenAiCompat, "https://api.minimax.cn/v1", caps$default(providerPresets, true, 200000, null, 4, null), null, false, CollectionsKt.listOf("minimax"), null, false, 432, null), new ProviderPreset("阶跃星辰", ProviderConfig.Kind.OpenAiCompat, "https://api.stepfun.com/v1", caps$default(providerPresets, false, 0, null, 7, null), null, false, CollectionsKt.listOf("step"), null, false, 432, null), new ProviderPreset("腾讯混元", ProviderConfig.Kind.OpenAiCompat, "https://tokenhub.tencentmaas.com/v1", caps$default(providerPresets, false, 256000, null, 5, null), null, false, CollectionsKt.listOf("hunyuan"), null, false, 432, null), new ProviderPreset("百度千帆", ProviderConfig.Kind.OpenAiCompat, "https://qianfan.baidubce.com/v2", caps$default(providerPresets, false, 0, null, 7, null), null, false, CollectionsKt.listOf("ernie"), null, false, 432, null), new ProviderPreset(ProviderStore.OPENROUTER_NAME, ProviderConfig.Kind.OpenAiCompat, OpenRouterAuth.API_BASE, caps$default(providerPresets, false, 0, null, 7, null), null, false, null, null, false, 496, null), new ProviderPreset("OpenDesign Go", ProviderConfig.Kind.OpenAiCompat, "https://amr-link.open-design.ai/v1", caps$default(providerPresets, false, 0, null, 7, null), null, false, null, null, false, 496, null), new ProviderPreset("OpenCode Go", ProviderConfig.Kind.OpenAiCompat, "https://opencode.ai/zen/go/v1", caps$default(providerPresets, false, 0, null, 7, null), "x-opencode-session", false, null, null, false, 480, null), new ProviderPreset("Anthropic", ProviderConfig.Kind.Anthropic, "https://api.anthropic.com", caps$default(providerPresets, true, 200000, null, 4, null), null, false, CollectionsKt.listOf("claude"), null, false, 432, null), new ProviderPreset("Gemini", ProviderConfig.Kind.Gemini, "https://generativelanguage.googleapis.com", caps$default(providerPresets, true, 128000, null, 4, null), null, false, CollectionsKt.listOf("gemini"), null, false, 432, null), new ProviderPreset("OpenAI", ProviderConfig.Kind.OpenAiResponses, "https://api.openai.com/v1", caps$default(providerPresets, true, EvidenceLedger.STORE_CHARS, null, 4, null), null, false, CollectionsKt.listOf("gpt"), null, false, 432, null), new ProviderPreset(ProviderStore.XAI_ACCOUNT, ProviderConfig.Kind.OpenAiCompat, XaiAuth.API_BASE, caps$default(providerPresets, true, 256000, null, 4, null), null, false, CollectionsKt.listOf("grok"), null, false, 432, null), new ProviderPreset("Mistral", ProviderConfig.Kind.OpenAiCompat, "https://api.mistral.ai/v1", caps$default(providerPresets, true, 128000, null, 4, null), null, false, CollectionsKt.listOf("mistral"), null, false, 432, null), new ProviderPreset("Groq", ProviderConfig.Kind.OpenAiCompat, VoiceVendors.GROQ_BASE, caps$default(providerPresets, false, 128000, null, 5, null), null, false, null, null, false, 496, null), new ProviderPreset("Cloudflare Workers AI", ProviderConfig.Kind.OpenAiCompat, "https://api.cloudflare.com/client/v4/accounts/{account_id}/ai/v1", caps$default(providerPresets, true, 128000, null, 4, null), null, false, CollectionsKt.listOf((Object[]) new String[]{"llama-3.3", "gpt-oss", "llama-4", "llama", "gemma", "mistral"}), null, true, 176, null), new ProviderPreset("Ollama", ProviderConfig.Kind.OpenAiCompat, "http://127.0.0.1:11434/v1", caps$default(providerPresets, false, 0, null, 7, null), null, true, null, null, false, TarConstants.XSTAR_MULTIVOLUME_OFFSET, null), new ProviderPreset("LM Studio", ProviderConfig.Kind.OpenAiCompat, "http://127.0.0.1:1234/v1", caps$default(providerPresets, false, 0, null, 7, null), null, true, null, null, false, TarConstants.XSTAR_MULTIVOLUME_OFFSET, null), new ProviderPreset("自定义", ProviderConfig.Kind.OpenAiCompat, "", caps$default(providerPresets, false, 0, null, 7, null), null, false, null, null, false, 496, null)});
        $stable = 8;
    }

    public final ProviderPreset getCustom() {
        return (ProviderPreset) CollectionsKt.last((List) all);
    }

    private final int pathOverlap(String presetUrl, String inputUrl) {
        List<String> listPathSegments;
        List<String> listPathSegments2;
        int i = 0;
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trimEnd(presetUrl, IOUtils.DIR_SEPARATOR_UNIX));
        if (httpUrl != null && (listPathSegments = httpUrl.pathSegments()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPathSegments) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) inputUrl).toString());
            if (httpUrl2 != null && (listPathSegments2 = httpUrl2.pathSegments()) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listPathSegments2) {
                    if (!StringsKt.isBlank((String) obj2)) {
                        arrayList3.add(obj2);
                    }
                }
                ArrayList arrayList4 = arrayList3;
                Iterable indices = CollectionsKt.getIndices(arrayList2);
                if (!(indices instanceof Collection) || !((Collection) indices).isEmpty()) {
                    Iterator it = indices.iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        if (Intrinsics.areEqual(arrayList2.get(iNextInt), CollectionsKt.getOrNull(arrayList4, iNextInt)) && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
        }
        return i;
    }
}
