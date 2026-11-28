package com.wangzan101.mika.skills;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.learn.knowledge.FrontMatter;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: SkillMarket.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bJ \u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/skills/SkillMarket;", "", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "<init>", "(Lokhttp3/OkHttpClient;)V", "list", "", "Lcom/wangzan101/mika/skills/MarketEntry;", "repo", "", "preview", "entry", "read", "path", "limit", "", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillMarket {
    public static final String DEFAULT_REPO = "";
    private final OkHttpClient http;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final OkHttpClient client = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).callTimeout(15, TimeUnit.SECONDS).build();
    private static final Regex repoPattern = new Regex("[A-Za-z0-9][A-Za-z0-9-]{0,38}/[A-Za-z0-9_][A-Za-z0-9_.-]{0,99}");
    private static final Regex hash = new Regex("[0-9a-f]{64}");
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.skills.SkillMarket$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return SkillMarket.json$lambda$3((JsonBuilder) obj);
        }
    }, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    public SkillMarket() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: compiled from: SkillMarket.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/skills/SkillMarket$Companion;", "", "<init>", "()V", "DEFAULT_REPO", "", "client", "Lokhttp3/OkHttpClient;", "repoPattern", "Lkotlin/text/Regex;", "validRepo", "", "value", "hash", "json", "Lkotlinx/serialization/json/Json;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean validRepo(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return SkillMarket.repoPattern.matches(value);
        }
    }

    public SkillMarket(OkHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
    }

    public /* synthetic */ SkillMarket(OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? client : okHttpClient);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$3(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public final List<MarketEntry> list(String repo) throws IOException {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Json json2 = json;
        String str = read(repo, "index.json", 131072);
        json2.getSerializersModule();
        MarketIndex marketIndex = (MarketIndex) json2.decodeFromString(MarketIndex.INSTANCE.serializer(), str);
        if (marketIndex.getVersion() == 1 && marketIndex.getSkills().size() <= 100) {
            List<MarketEntry> skills = marketIndex.getSkills();
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : skills) {
                if (hashSet.add(((MarketEntry) obj).getName())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == marketIndex.getSkills().size()) {
                List<MarketEntry> skills2 = marketIndex.getSkills();
                if (!(skills2 instanceof Collection) || !skills2.isEmpty()) {
                    for (MarketEntry marketEntry : skills2) {
                        if (marketEntry.getName().length() > 64 || !PersonalSkills.INSTANCE.getNAME().matches(marketEntry.getName()) || StringsKt.isBlank(marketEntry.getDisplay()) || marketEntry.getDisplay().length() > 80 || StringsKt.isBlank(marketEntry.getDescription()) || marketEntry.getDescription().length() > 300 || !hash.matches(marketEntry.getSha256())) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                }
                return marketIndex.getSkills();
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final String preview(String repo, MarketEntry entry) throws IOException {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!PersonalSkills.INSTANCE.getNAME().matches(entry.getName())) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        String str = read(repo, "skills/" + entry.getName() + "/SKILL.md", 16000);
        Map<String, Object> mapComponent1 = FrontMatter.INSTANCE.parse(str).component1();
        if (str.length() <= 4000 && Intrinsics.areEqual(PersonalSkills.INSTANCE.fingerprint(str), entry.getSha256()) && Intrinsics.areEqual(mapComponent1.get("name"), entry.getName()) && Intrinsics.areEqual(mapComponent1.get("display"), entry.getDisplay()) && Intrinsics.areEqual(mapComponent1.get("description"), entry.getDescription())) {
            return str;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    private final String read(String repo, String path, int limit) throws IOException {
        BufferedSource bodySource;
        if (!INSTANCE.validRepo(repo)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Response responseExecute = this.http.newCall(new Request.Builder().url("https://raw.githubusercontent.com/" + repo + "/main/" + path).build()).execute();
        try {
            Response response = responseExecute;
            if (!response.isSuccessful()) {
                throw new IOException("HTTP " + response.code());
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null || (bodySource = responseBodyBody.getBodySource()) == null) {
                throw new IOException("Empty response");
            }
            if (bodySource.request(((long) limit) + 1)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            String strDecodeToString$default = StringsKt.decodeToString$default(bodySource.readByteArray(), 0, 0, true, 3, null);
            CloseableKt.closeFinally(responseExecute, null);
            return strDecodeToString$default;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }
}
