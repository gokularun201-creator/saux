package com.wangzan101.mika.about;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.selfcheck.DeviceFacts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: Releases.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rJ;\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0013J+\u0010\u0014\u001a\u0004\u0018\u00010\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0000¢\u0006\u0002\b\u0015J%\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0000¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u0011*\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\nJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\u001bJ\u0016\u0010 \u001a\u0004\u0018\u00010\b*\u00020\u001b2\u0006\u0010!\u001a\u00020\bH\u0002J\u0016\u0010\"\u001a\u0004\u0018\u00010\b*\u00020\u001b2\u0006\u0010!\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/about/Releases;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "ABI_APK_SUFFIX", "", "", "fromGitHub", "Lcom/wangzan101/mika/about/ReleaseInfo;", "text", "deviceAbis", "", "fromPage", "tag", "assets", "Lcom/wangzan101/mika/about/Releases$ReleaseAsset;", "releasesUrl", "fromPage$app_release", "pickAsset", "pickAsset$app_release", "apkPreference", "", ImagesContract.URL, "apkPreference$app_release", "toAsset", "Lkotlinx/serialization/json/JsonObject;", "toJson", "r", "fromJson", "o", "str", "key", "strOrNumber", "ReleaseAsset", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Releases {
    public static final Releases INSTANCE = new Releases();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.about.Releases$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Releases.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    private static final Map<String, String> ABI_APK_SUFFIX = MapsKt.mapOf(TuplesKt.to(DeviceFacts.ARM64, "arm64"));
    public static final int $stable = 8;

    private Releases() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Releases.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/about/Releases$ReleaseAsset;", "", "name", "", ImagesContract.URL, "size", "", "digest", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getUrl", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDigest", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/wangzan101/mika/about/Releases$ReleaseAsset;", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ReleaseAsset {
        public static final int $stable = 0;
        private final String digest;
        private final String name;
        private final Long size;
        private final String url;

        public static /* synthetic */ ReleaseAsset copy$default(ReleaseAsset releaseAsset, String str, String str2, Long l, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = releaseAsset.name;
            }
            if ((i & 2) != 0) {
                str2 = releaseAsset.url;
            }
            if ((i & 4) != 0) {
                l = releaseAsset.size;
            }
            if ((i & 8) != 0) {
                str3 = releaseAsset.digest;
            }
            return releaseAsset.copy(str, str2, l, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDigest() {
            return this.digest;
        }

        public final ReleaseAsset copy(String name, String url, Long size, String digest) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(url, "url");
            return new ReleaseAsset(name, url, size, digest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReleaseAsset)) {
                return false;
            }
            ReleaseAsset releaseAsset = (ReleaseAsset) other;
            return Intrinsics.areEqual(this.name, releaseAsset.name) && Intrinsics.areEqual(this.url, releaseAsset.url) && Intrinsics.areEqual(this.size, releaseAsset.size) && Intrinsics.areEqual(this.digest, releaseAsset.digest);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.url.hashCode()) * 31;
            Long l = this.size;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            String str = this.digest;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ReleaseAsset(name=" + this.name + ", url=" + this.url + ", size=" + this.size + ", digest=" + this.digest + ")";
        }

        public ReleaseAsset(String name, String url, Long l, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(url, "url");
            this.name = name;
            this.url = url;
            this.size = l;
            this.digest = str;
        }

        public /* synthetic */ ReleaseAsset(String str, String str2, Long l, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : str3);
        }

        public final String getDigest() {
            return this.digest;
        }

        public final String getName() {
            return this.name;
        }

        public final Long getSize() {
            return this.size;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReleaseInfo fromGitHub$default(Releases releases, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return releases.fromGitHub(str, list);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    public final ReleaseInfo fromGitHub(String text, List<String> deviceAbis) {
        ArrayList arrayList;
        String str;
        String strTake;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(deviceAbis, "deviceAbis");
        JsonObject jsonObject = JsonElementKt.getJsonObject(json.parseToJsonElement(text));
        String str2 = str(jsonObject, "tag_name");
        if (str2 == null) {
            throw new IllegalStateException("no tag_name".toString());
        }
        String str3 = str(jsonObject, "body");
        if (str3 == null) {
            str3 = "";
        }
        Object obj = jsonObject.get("assets");
        JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
        if (jsonArray != null) {
            ArrayList arrayList2 = new ArrayList();
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                ReleaseAsset asset = jsonObject2 != null ? INSTANCE.toAsset(jsonObject2) : null;
                if (asset != null) {
                    arrayList2.add(asset);
                }
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ReleaseAsset releaseAssetPickAsset$app_release = pickAsset$app_release(arrayList == null ? CollectionsKt.emptyList() : arrayList, deviceAbis);
        String strNormalize = AppVersion.INSTANCE.normalize(str2);
        String str4 = str(jsonObject, "name");
        if (str4 == null) {
            str = strNormalize;
        } else {
            if (StringsKt.isBlank(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                str = strNormalize;
            } else {
                str = str4;
            }
        }
        String string = StringsKt.trim((CharSequence) str3).toString();
        String str5 = str(jsonObject, "published_at");
        String str6 = (str5 == null || (strTake = StringsKt.take(str5, 10)) == null || strTake.length() != 10) ? null : strTake;
        String str7 = str(jsonObject, "html_url");
        if (str7 == null) {
            str7 = "https://github.com/Arvindvincentz/mika-phone/releases/tag/" + str2;
        }
        return new ReleaseInfo(strNormalize, str, string, str6, str7, releaseAssetPickAsset$app_release != null ? releaseAssetPickAsset$app_release.getUrl() : null, releaseAssetPickAsset$app_release != null ? releaseAssetPickAsset$app_release.getSize() : null, releaseAssetPickAsset$app_release != null ? releaseAssetPickAsset$app_release.getDigest() : null, arrayList != null);
    }

    public final ReleaseInfo fromPage$app_release(String tag, List<ReleaseAsset> assets, List<String> deviceAbis, String releasesUrl) {
        String str;
        String url;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(deviceAbis, "deviceAbis");
        Intrinsics.checkNotNullParameter(releasesUrl, "releasesUrl");
        String strTrimEnd = StringsKt.trimEnd(releasesUrl, IOUtils.DIR_SEPARATOR_UNIX);
        ReleaseAsset releaseAssetPickAsset$app_release = assets != null ? INSTANCE.pickAsset$app_release(assets, deviceAbis) : null;
        String strNormalize = AppVersion.INSTANCE.normalize(tag);
        String str2 = strTrimEnd + "/tag/" + tag;
        if (releaseAssetPickAsset$app_release == null || (url = releaseAssetPickAsset$app_release.getUrl()) == null) {
            str = assets == null ? strTrimEnd + "/download/" + tag + "/Mika-" + tag + ".apk" : null;
        } else {
            str = url;
        }
        return new ReleaseInfo(strNormalize, strNormalize, "", null, str2, str, releaseAssetPickAsset$app_release != null ? releaseAssetPickAsset$app_release.getSize() : null, releaseAssetPickAsset$app_release != null ? releaseAssetPickAsset$app_release.getDigest() : null, assets != null);
    }

    public final ReleaseAsset pickAsset$app_release(List<ReleaseAsset> assets, List<String> deviceAbis) {
        Object obj;
        ReleaseAsset releaseAssetPickAsset$named;
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(deviceAbis, "deviceAbis");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : assets) {
            if (StringsKt.endsWith(((ReleaseAsset) obj2).getName(), ".apk", true)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it = deviceAbis.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                releaseAssetPickAsset$named = null;
                break;
            }
            String str = ABI_APK_SUFFIX.get((String) it.next());
            releaseAssetPickAsset$named = str != null ? pickAsset$named(arrayList2, str) : null;
        } while (releaseAssetPickAsset$named == null);
        loop2: for (Object obj3 : arrayList2) {
            ReleaseAsset releaseAsset = (ReleaseAsset) obj3;
            Collection<String> collectionValues = ABI_APK_SUFFIX.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator<T> it2 = collectionValues.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (StringsKt.endsWith(releaseAsset.getName(), "-" + ((String) it2.next()) + ".apk", true)) {
                        }
                    }
                }
            }
            obj = obj3;
        }
        return releaseAssetPickAsset$named == null ? (ReleaseAsset) obj : releaseAssetPickAsset$named;
    }

    private static final ReleaseAsset pickAsset$named(List<ReleaseAsset> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (StringsKt.endsWith(((ReleaseAsset) next).getName(), "-" + str + ".apk", true)) {
                return (ReleaseAsset) next;
            }
        }
        next = null;
        return (ReleaseAsset) next;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final int apkPreference$app_release(String url, List<String> deviceAbis) {
        Intrinsics.checkNotNullParameter(deviceAbis, "deviceAbis");
        if (url == null) {
            return 0;
        }
        Object obj = null;
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        for (Object obj2 : ABI_APK_SUFFIX.values()) {
            if (StringsKt.endsWith(strSubstringAfterLast$default, "-" + ((String) obj2) + ".apk", true)) {
                obj = obj2;
                break;
            }
        }
        String str = (String) obj;
        if (str == null) {
            return 1;
        }
        Iterator<String> it = deviceAbis.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(ABI_APK_SUFFIX.get(it.next()), str)) {
                if (i < 0) {
                    return 0;
                }
                return (deviceAbis.size() - i) + 1;
            }
            i++;
        }
        i = -1;
        if (i < 0) {
            return 0;
        }
        return (deviceAbis.size() - i) + 1;
    }

    private final ReleaseAsset toAsset(JsonObject jsonObject) {
        String str;
        String str2 = str(jsonObject, "name");
        if (str2 == null || (str = str(jsonObject, "browser_download_url")) == null) {
            return null;
        }
        String strStrOrNumber = strOrNumber(jsonObject, "size");
        return new ReleaseAsset(str2, str, strStrOrNumber != null ? StringsKt.toLongOrNull(strStrOrNumber) : null, str(jsonObject, "digest"));
    }

    public final ReleaseInfo fromJson(JsonObject o) {
        Object objM9749constructorimpl;
        String str;
        Intrinsics.checkNotNullParameter(o, "o");
        try {
            Result.Companion companion = Result.INSTANCE;
            Releases releases = this;
            String str2 = str(o, "version");
            Intrinsics.checkNotNull(str2);
            String str3 = str(o, "name");
            if (str3 == null) {
                String str4 = str(o, "version");
                Intrinsics.checkNotNull(str4);
                str = str4;
            } else {
                str = str3;
            }
            String str5 = str(o, "notes");
            if (str5 == null) {
                str5 = "";
            }
            String str6 = str5;
            String str7 = str(o, "date");
            String str8 = str(o, "pageUrl");
            if (str8 == null) {
                str8 = MikaLinks.RELEASES;
            }
            String str9 = str8;
            String str10 = str(o, "apkUrl");
            String strStrOrNumber = strOrNumber(o, "apkSize");
            Long longOrNull = strStrOrNumber != null ? StringsKt.toLongOrNull(strStrOrNumber) : null;
            String str11 = str(o, "apkDigest");
            Object obj = o.get("apkListKnown");
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            objM9749constructorimpl = Result.m9749constructorimpl(new ReleaseInfo(str2, str, str6, str7, str9, str10, longOrNull, str11, jsonPrimitive != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive), (Object) true) : false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (ReleaseInfo) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    private final String str(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        if (!jsonPrimitive.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    private final String strOrNumber(JsonObject jsonObject, String str) {
        Object obj = jsonObject.get((Object) str);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    public final JsonObject toJson(ReleaseInfo r) {
        Intrinsics.checkNotNullParameter(r, "r");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", r.getVersion());
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", r.getName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "notes", r.getNotes());
        String date = r.getDate();
        if (date != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "date", date);
        }
        JsonElementBuildersKt.put(jsonObjectBuilder, "pageUrl", r.getPageUrl());
        String apkUrl = r.getApkUrl();
        if (apkUrl != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "apkUrl", apkUrl);
        }
        Long apkSize = r.getApkSize();
        if (apkSize != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "apkSize", Long.valueOf(apkSize.longValue()));
        }
        String apkDigest = r.getApkDigest();
        if (apkDigest != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "apkDigest", apkDigest);
        }
        if (r.getApkListKnown()) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "apkListKnown", (Boolean) true);
        }
        return jsonObjectBuilder.build();
    }
}
