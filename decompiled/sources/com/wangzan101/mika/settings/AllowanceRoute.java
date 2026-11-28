package com.wangzan101.mika.settings;

import com.wangzan101.mika.core.model.chatgpt.ChatGptAuth;
import com.wangzan101.mika.core.model.usage.AllowanceSource;
import com.wangzan101.mika.core.net.LocalHosts;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: AllowanceRoute.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/settings/AllowanceRoute;", "", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/core/model/usage/AllowanceSource;", "dashboard", "", "selfHosted", "", "<init>", "(Lcom/wangzan101/mika/core/model/usage/AllowanceSource;Ljava/lang/String;Z)V", "getSource", "()Lcom/wangzan101/mika/core/model/usage/AllowanceSource;", "getDashboard", "()Ljava/lang/String;", "getSelfHosted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AllowanceRoute {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> selfHostedNames;
    private final String dashboard;
    private final boolean selfHosted;
    private final AllowanceSource source;

    public AllowanceRoute() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ AllowanceRoute copy$default(AllowanceRoute allowanceRoute, AllowanceSource allowanceSource, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            allowanceSource = allowanceRoute.source;
        }
        if ((i & 2) != 0) {
            str = allowanceRoute.dashboard;
        }
        if ((i & 4) != 0) {
            z = allowanceRoute.selfHosted;
        }
        return allowanceRoute.copy(allowanceSource, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AllowanceSource getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDashboard() {
        return this.dashboard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelfHosted() {
        return this.selfHosted;
    }

    public final AllowanceRoute copy(AllowanceSource source, String dashboard, boolean selfHosted) {
        return new AllowanceRoute(source, dashboard, selfHosted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllowanceRoute)) {
            return false;
        }
        AllowanceRoute allowanceRoute = (AllowanceRoute) other;
        return this.source == allowanceRoute.source && Intrinsics.areEqual(this.dashboard, allowanceRoute.dashboard) && this.selfHosted == allowanceRoute.selfHosted;
    }

    public int hashCode() {
        AllowanceSource allowanceSource = this.source;
        int iHashCode = (allowanceSource == null ? 0 : allowanceSource.hashCode()) * 31;
        String str = this.dashboard;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.selfHosted);
    }

    public String toString() {
        return "AllowanceRoute(source=" + this.source + ", dashboard=" + this.dashboard + ", selfHosted=" + this.selfHosted + ")";
    }

    public AllowanceRoute(AllowanceSource allowanceSource, String str, boolean z) {
        this.source = allowanceSource;
        this.dashboard = str;
        this.selfHosted = z;
    }

    public /* synthetic */ AllowanceRoute(AllowanceSource allowanceSource, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : allowanceSource, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
    }

    public final AllowanceSource getSource() {
        return this.source;
    }

    public final String getDashboard() {
        return this.dashboard;
    }

    public final boolean getSelfHosted() {
        return this.selfHosted;
    }

    /* JADX INFO: compiled from: AllowanceRoute.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/settings/AllowanceRoute$Companion;", "", "<init>", "()V", "forProvider", "Lcom/wangzan101/mika/settings/AllowanceRoute;", "provider", "Lcom/wangzan101/mika/settings/Provider;", "selfHostedNames", "", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: AllowanceRoute.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProviderConfig.Kind.values().length];
                try {
                    iArr[ProviderConfig.Kind.ChatGpt.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ProviderConfig.Kind.Xai.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final AllowanceRoute forProvider(Provider provider) {
            String label;
            Intrinsics.checkNotNullParameter(provider, "provider");
            int i = WhenMappings.$EnumSwitchMapping$0[provider.getKind().ordinal()];
            if (i == 1) {
                return new AllowanceRoute(null, ChatGptAuth.USAGE_URL, false, 5, null);
            }
            if (i == 2) {
                return new AllowanceRoute(null, "https://grok.com/?_s=usage", false, 5, null);
            }
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) provider.getBaseUrl()).toString());
            if (httpUrl == null) {
                return new AllowanceRoute(null, null, false, 7, null);
            }
            if (httpUrl.username().length() > 0 || httpUrl.password().length() > 0 || httpUrl.query() != null || httpUrl.fragment() != null) {
                return new AllowanceRoute(null, null, false, 7, null);
            }
            ProviderPreset providerPresetForBaseUrl = ProviderPresets.INSTANCE.forBaseUrl(httpUrl.getUrl());
            if (LocalHosts.INSTANCE.bypassesProxy(httpUrl.host()) && ((providerPresetForBaseUrl != null && providerPresetForBaseUrl.getSelfHosted()) || AllowanceRoute.selfHostedNames.contains(provider.getName()))) {
                return new AllowanceRoute(null, null, true, 3, null);
            }
            if (Intrinsics.areEqual(StringsKt.trimEnd(httpUrl.getUrl(), IOUtils.DIR_SEPARATOR_UNIX), "https://api.deepseek.com/v1")) {
                label = "DeepSeek";
            } else {
                label = providerPresetForBaseUrl != null ? providerPresetForBaseUrl.getLabel() : null;
            }
            if (label != null) {
                switch (label.hashCode()) {
                    case -2006181024:
                        if (label.equals("OpenDesign Go")) {
                            return new AllowanceRoute(null, "https://open-design.ai/cloud/dashboard", false, 5, null);
                        }
                        break;
                    case -1986058669:
                        if (label.equals(ProviderStore.OPENROUTER_NAME)) {
                            return new AllowanceRoute(AllowanceSource.OpenRouter, "https://openrouter.ai/settings/credits", false, 4, null);
                        }
                        break;
                    case -1926713326:
                        if (label.equals("OpenAI")) {
                            return new AllowanceRoute(null, "https://platform.openai.com/settings/organization/billing/overview", false, 5, null);
                        }
                        break;
                    case -1882144175:
                        if (label.equals("OpenCode Go")) {
                            return new AllowanceRoute(null, "https://opencode.ai/console", false, 5, null);
                        }
                        break;
                    case -1565807251:
                        if (label.equals("MiniMax")) {
                            return new AllowanceRoute(null, "https://platform.minimax.cn/user-center/payment/balance", false, 5, null);
                        }
                        break;
                    case -1560826400:
                        if (label.equals("Mistral")) {
                            return new AllowanceRoute(null, "https://admin.mistral.ai/organization/usage", false, 5, null);
                        }
                        break;
                    case -127471796:
                        if (label.equals("Anthropic")) {
                            return new AllowanceRoute(null, "https://platform.claude.com/cost", false, 5, null);
                        }
                        break;
                    case 117408:
                        if (label.equals(ProviderStore.XAI_ACCOUNT)) {
                            return new AllowanceRoute(null, "https://console.x.ai/", false, 5, null);
                        }
                        break;
                    case 849143:
                        if (label.equals("智谱")) {
                            return new AllowanceRoute(null, "https://bigmodel.cn/finance/overview", false, 5, null);
                        }
                        break;
                    case 2228269:
                        if (label.equals("Groq")) {
                            return new AllowanceRoute(null, "https://console.groq.com/settings/billing", false, 5, null);
                        }
                        break;
                    case 2338714:
                        if (label.equals("Kimi")) {
                            return new AllowanceRoute(AllowanceSource.Kimi, "https://platform.kimi.com/console/account", false, 4, null);
                        }
                        break;
                    case 490867830:
                        if (label.equals("智谱 Coding Plan")) {
                            return new AllowanceRoute(null, "https://www.bigmodel.cn/usercenter/glm-coding/usage", false, 5, null);
                        }
                        break;
                    case 602621754:
                        if (label.equals("Cloudflare Workers AI")) {
                            return new AllowanceRoute(null, "https://dash.cloudflare.com/", false, 5, null);
                        }
                        break;
                    case 693128612:
                        if (label.equals("DeepSeek")) {
                            return new AllowanceRoute(AllowanceSource.DeepSeek, "https://platform.deepseek.com/usage", false, 4, null);
                        }
                        break;
                    case 880937836:
                        if (label.equals("火山方舟")) {
                            return new AllowanceRoute(null, "https://console.volcengine.com/finance/overview", false, 5, null);
                        }
                        break;
                    case 927650059:
                        if (label.equals("百度千帆")) {
                            return new AllowanceRoute(null, "https://console.bce.baidu.com/finance/", false, 5, null);
                        }
                        break;
                    case 939766940:
                        if (label.equals("硅基流动")) {
                            return new AllowanceRoute(AllowanceSource.SiliconFlow, "https://cloud.siliconflow.cn/expensebill", false, 4, null);
                        }
                        break;
                    case 1022829533:
                        if (label.equals("腾讯混元")) {
                            return new AllowanceRoute(null, "https://console.cloud.tencent.com/tokenhub", false, 5, null);
                        }
                        break;
                    case 1118948538:
                        if (label.equals("通义千问")) {
                            return new AllowanceRoute(null, "https://bailian.console.aliyun.com/", false, 5, null);
                        }
                        break;
                    case 1181305982:
                        if (label.equals("阶跃星辰")) {
                            return new AllowanceRoute(null, "https://platform.stepfun.com/", false, 5, null);
                        }
                        break;
                    case 2129296981:
                        if (label.equals("Gemini")) {
                            return new AllowanceRoute(null, "https://aistudio.google.com/usage", false, 5, null);
                        }
                        break;
                }
            }
            return new AllowanceRoute(null, null, false, 7, null);
        }
    }

    static {
        List<ProviderPreset> all = ProviderPresets.INSTANCE.getAll();
        ArrayList arrayList = new ArrayList();
        for (Object obj : all) {
            if (((ProviderPreset) obj).getSelfHosted()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((ProviderPreset) it.next()).getLabel());
        }
        selfHostedNames = CollectionsKt.toSet(arrayList3);
    }
}
