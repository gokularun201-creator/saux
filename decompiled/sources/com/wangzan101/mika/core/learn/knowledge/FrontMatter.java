package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: FrontMatter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/FrontMatter;", "", "<init>", "()V", "parse", "Lkotlin/Pair;", "", "", "md", "splitList", "", "s", "unquote", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FrontMatter {
    public static final FrontMatter INSTANCE = new FrontMatter();

    private FrontMatter() {
    }

    public final Pair<Map<String, Object>, String> parse(String md) {
        Integer next;
        int iIndexOf$default;
        ArrayList arrayListUnquote;
        Intrinsics.checkNotNullParameter(md, "md");
        String strReplace$default = StringsKt.replace$default(StringsKt.removePrefix(md, (CharSequence) "\ufeff"), "\r\n", StringUtils.LF, false, 4, (Object) null);
        if (!StringsKt.startsWith$default(strReplace$default, "---\n", false, 2, (Object) null)) {
            return TuplesKt.to(MapsKt.emptyMap(), strReplace$default);
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strReplace$default, new String[]{StringUtils.LF}, false, 0, 6, (Object) null);
        Iterator<Integer> it = RangesKt.until(1, listSplit$default.size()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) listSplit$default.get(next.intValue())).toString(), "---"));
        Integer num = next;
        if (num == null) {
            return TuplesKt.to(MapsKt.emptyMap(), strReplace$default);
        }
        int iIntValue = num.intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : listSplit$default.subList(1, iIntValue)) {
            String str2 = str;
            if (!StringsKt.isBlank(str2) && !StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str2).toString(), "#", false, 2, (Object) null) && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null)) > 0) {
                String strSubstring = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string = StringsKt.trim((CharSequence) strSubstring).toString();
                String strSubstring2 = str.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                if (StringsKt.startsWith$default(string2, "[", false, 2, (Object) null) && StringsKt.endsWith$default(string2, "]", false, 2, (Object) null)) {
                    String strSubstring3 = string2.substring(1, string2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    List<String> listSplitList = splitList(strSubstring3);
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplitList, 10));
                    Iterator<T> it2 = listSplitList.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(unquote((String) it2.next()));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        if (((String) obj).length() > 0) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayListUnquote = arrayList2;
                } else {
                    arrayListUnquote = unquote(string2);
                }
                linkedHashMap2.put(string, arrayListUnquote);
            }
        }
        return TuplesKt.to(linkedHashMap, StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(CollectionsKt.drop(listSplit$default, iIntValue + 1), StringUtils.LF, null, null, 0, null, null, 62, null)).toString());
    }

    private final List<String> splitList(String s) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = s.length();
        Character chValueOf = null;
        for (int i = 0; i < length; i++) {
            char cCharAt = s.charAt(i);
            if (chValueOf != null) {
                sb.append(cCharAt);
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
                Unit unit = Unit.INSTANCE;
            } else if (cCharAt == '\"' || cCharAt == '\'') {
                chValueOf = Character.valueOf(cCharAt);
                sb.append(cCharAt);
            } else if (cCharAt == ',') {
                arrayList.add(sb.toString());
                StringsKt.clear(sb);
            } else {
                sb.append(cCharAt);
            }
        }
        arrayList.add(sb.toString());
        return arrayList;
    }

    private final String unquote(String s) {
        String string = StringsKt.trim((CharSequence) s).toString();
        if (string.length() < 2) {
            return string;
        }
        if ((string.charAt(0) != '\"' && string.charAt(0) != '\'') || StringsKt.last(string) != string.charAt(0)) {
            return string;
        }
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
