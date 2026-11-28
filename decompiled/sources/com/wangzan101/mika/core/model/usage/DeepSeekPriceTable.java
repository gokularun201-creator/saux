package com.wangzan101.mika.core.model.usage;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: DeepSeekPricing.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB)\b\u0002\u0012\u001e\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000bR&\u0010\u0002\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceTable;", "", "models", "", "", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/model/usage/DeepSeekRates;", "<init>", "(Ljava/util/Map;)V", "rates", ProviderStore.USE_MODEL, "rates$core", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepSeekPriceTable {
    private final Map<String, Pair<DeepSeekRates, DeepSeekRates>> models;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> directUrls = SetsKt.setOf((Object[]) new String[]{"https://api.deepseek.com", "https://api.deepseek.com/v1", "https://api.deepseek.com/anthropic"});
    private static final Regex modelId = new Regex("(deepseek-[a-z0-9-]+)(?:\\([0-9]+\\))?");
    private static final Regex yuan = new Regex("([0-9]{1,7}(?:\\.[0-9]{1,8})?)元");
    private static final Regex peakPolicy = new Regex("北京时间周一至周五[（(]不含中国法定节假日[）)]9:00[-–]12:00、14:00[-–]18:00为高峰时段");

    public /* synthetic */ DeepSeekPriceTable(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    private DeepSeekPriceTable(Map<String, Pair<DeepSeekRates, DeepSeekRates>> map) {
        this.models = map;
    }

    public final Pair<DeepSeekRates, DeepSeekRates> rates$core(String model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return this.models.get(model);
    }

    /* JADX INFO: compiled from: DeepSeekPricing.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0011R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceTable$Companion;", "", "<init>", "()V", "directUrls", "", "", "modelId", "Lkotlin/text/Regex;", "yuan", "peakPolicy", "isOfficialEndpoint", "", "baseUrl", "parse", "Lcom/wangzan101/mika/core/model/usage/DeepSeekPriceTable;", "markdown", "parse$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isOfficialEndpoint(String baseUrl) {
            String url;
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            Set set = DeepSeekPriceTable.directUrls;
            HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.trim((CharSequence) baseUrl).toString());
            return CollectionsKt.contains(set, (httpUrl == null || (url = httpUrl.getUrl()) == null) ? null : StringsKt.trimEnd(url, IOUtils.DIR_SEPARATOR_UNIX));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean parse$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) it).toString(), '|', false, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List parse$lambda$2(String row) {
            Intrinsics.checkNotNullParameter(row, "row");
            List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((CharSequence) row).toString(), (CharSequence) "|"), (CharSequence) "|"), new char[]{'|'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim(StringsKt.trim((CharSequence) it.next()).toString(), '`'));
            }
            return arrayList;
        }

        private static final DeepSeekRates parse$lambda$9$at(Map<Pair<Boolean, Integer>, List<BigDecimal>> map, int i, boolean z) {
            return new DeepSeekRates((BigDecimal) ((List) MapsKt.getValue(map, TuplesKt.to(Boolean.valueOf(z), 0))).get(i), (BigDecimal) ((List) MapsKt.getValue(map, TuplesKt.to(Boolean.valueOf(z), 1))).get(i), (BigDecimal) ((List) MapsKt.getValue(map, TuplesKt.to(Boolean.valueOf(z), 2))).get(i));
        }

        public final DeepSeekPriceTable parse$core(String markdown) throws IOException {
            int i;
            Object next;
            int i2;
            boolean z;
            List<String> groupValues;
            String str;
            BigDecimal bigDecimalOrNull;
            List<String> groupValues2;
            String str2;
            Intrinsics.checkNotNullParameter(markdown, "markdown");
            String str3 = markdown;
            StringBuilder sb = new StringBuilder();
            for (int i3 = 0; i3 < str3.length(); i3++) {
                char cCharAt = str3.charAt(i3);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!DeepSeekPriceTable.peakPolicy.containsMatchIn(string)) {
                return null;
            }
            List list = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(StringsKt.lineSequence(str3), new Function1() { // from class: com.wangzan101.mika.core.model.usage.DeepSeekPriceTable$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DeepSeekPriceTable.Companion.parse$lambda$0((String) obj));
                }
            }), new Function1() { // from class: com.wangzan101.mika.core.model.usage.DeepSeekPriceTable$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeepSeekPriceTable.Companion.parse$lambda$2((String) obj);
                }
            }));
            Iterator it = list.iterator();
            loop1: while (true) {
                i = 3;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List list2 = (List) next;
                if (list2.size() >= 4) {
                    List listTake = CollectionsKt.take(list2, 3);
                    if (!(listTake instanceof Collection) || !listTake.isEmpty()) {
                        Iterator it2 = listTake.iterator();
                        do {
                            if (!it2.hasNext()) {
                                break loop1;
                            }
                        } while (Intrinsics.areEqual((String) it2.next(), "模型"));
                    } else {
                        break;
                    }
                }
            }
            List list3 = (List) next;
            if (list3 == null) {
                return null;
            }
            List listDrop = CollectionsKt.drop(list3, 3);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
            Iterator it3 = listDrop.iterator();
            while (true) {
                int i4 = 1;
                if (it3.hasNext()) {
                    MatchResult matchResultMatchEntire = DeepSeekPriceTable.modelId.matchEntire((String) it3.next());
                    if (matchResultMatchEntire == null || (groupValues2 = matchResultMatchEntire.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null) {
                        return null;
                    }
                    arrayList.add(str2);
                } else {
                    ArrayList arrayList2 = arrayList;
                    ArrayList arrayList3 = arrayList2;
                    if (CollectionsKt.distinct(arrayList3).size() != arrayList2.size()) {
                        return null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList<List> arrayList4 = new ArrayList();
                    for (Object obj : list) {
                        String str4 = (String) CollectionsKt.firstOrNull((List) obj);
                        if (str4 != null && StringsKt.startsWith$default(str4, "价格", false, 2, (Object) null)) {
                            arrayList4.add(obj);
                        }
                    }
                    for (List list4 : arrayList4) {
                        if (list4.size() != list3.size()) {
                            return null;
                        }
                        String str5 = (String) list4.get(i4);
                        StringBuilder sb2 = new StringBuilder();
                        for (int i5 = 0; i5 < str5.length(); i5++) {
                            char cCharAt2 = str5.charAt(i5);
                            if (!CharsKt.isWhitespace(cCharAt2)) {
                                sb2.append(cCharAt2);
                            }
                        }
                        String string2 = sb2.toString();
                        if (StringsKt.startsWith$default(string2, "百万tokens输入", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) string2, (CharSequence) "缓存未命中", false, 2, (Object) null)) {
                            i2 = 1;
                        } else {
                            if (!StringsKt.startsWith$default(string2, "百万tokens输入", false, 2, (Object) null) || !StringsKt.contains$default((CharSequence) string2, (CharSequence) "缓存命中", false, 2, (Object) null)) {
                                if (Intrinsics.areEqual(string2, "百万tokens输出")) {
                                    i2 = 2;
                                }
                                return null;
                            }
                            i2 = 0;
                        }
                        String str6 = (String) list4.get(2);
                        if (Intrinsics.areEqual(str6, "高峰时段")) {
                            z = true;
                        } else {
                            if (!Intrinsics.areEqual(str6, "空闲时段")) {
                                return null;
                            }
                            z = false;
                        }
                        List listDrop2 = CollectionsKt.drop(list4, i);
                        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop2, 10));
                        Iterator it4 = listDrop2.iterator();
                        while (it4.hasNext()) {
                            MatchResult matchResultMatchEntire2 = DeepSeekPriceTable.yuan.matchEntire((String) it4.next());
                            if (matchResultMatchEntire2 == null || (groupValues = matchResultMatchEntire2.getGroupValues()) == null || (str = groupValues.get(1)) == null || (bigDecimalOrNull = StringsKt.toBigDecimalOrNull(str)) == null) {
                                return null;
                            }
                            arrayList5.add(bigDecimalOrNull);
                        }
                        if (linkedHashMap.put(TuplesKt.to(Boolean.valueOf(z), Integer.valueOf(i2)), arrayList5) != null) {
                            return null;
                        }
                        i = 3;
                        i4 = 1;
                    }
                    if (linkedHashMap.size() != 6) {
                        return null;
                    }
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    int i6 = 0;
                    for (Object obj2 : arrayList3) {
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList6.add(TuplesKt.to((String) obj2, TuplesKt.to(parse$lambda$9$at(linkedHashMap, i6, false), parse$lambda$9$at(linkedHashMap, i6, true))));
                        i6 = i7;
                    }
                    Map mutableMap = MapsKt.toMutableMap(MapsKt.toMap(arrayList6));
                    Pair pair = (Pair) mutableMap.get("deepseek-flash");
                    if (pair != null && StringsKt.contains$default((CharSequence) string, (CharSequence) "按Flash价格计费", false, 2, (Object) null)) {
                        for (String str7 : CollectionsKt.listOf((Object[]) new String[]{"deepseek-v4-flash", "deepseek-v4-flash-vision-exp"})) {
                            if (StringsKt.contains$default((CharSequence) str3, (CharSequence) ("`" + str7 + "`"), false, 2, (Object) null)) {
                                mutableMap.putIfAbsent(str7, pair);
                            }
                        }
                    }
                    return new DeepSeekPriceTable(mutableMap, defaultConstructorMarker);
                }
            }
        }
    }
}
