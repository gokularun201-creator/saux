package com.wangzan101.mika.core.learn.knowledge;

import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChannelAdvisor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\b\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ2\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/learn/knowledge/ChannelAdvisor;", "", "<init>", "()V", "HEADER", "", "MAX_CHANNELS", "", "line", "entries", "", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeEntry;", "skills", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "facts", "Lcom/wangzan101/mika/core/learn/knowledge/ChannelFacts;", "channel", "name", "same", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelAdvisor {
    private static final String HEADER = "Available channels: ";
    public static final ChannelAdvisor INSTANCE = new ChannelAdvisor();
    private static final int MAX_CHANNELS = 3;

    private ChannelAdvisor() {
    }

    public final String line(List<KnowledgeEntry> entries, GuideCatalog skills, ChannelFacts facts) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(facts, "facts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : entries) {
            String service = ((KnowledgeEntry) obj).getService();
            Object obj2 = linkedHashMap.get(service);
            if (obj2 == null) {
                obj2 = (List) new ArrayList();
                linkedHashMap.put(service, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String strChannel = INSTANCE.channel((String) entry.getKey(), (List) entry.getValue(), skills, facts);
            if (strChannel != null) {
                arrayList.add(strChannel);
            }
        }
        List listTake = CollectionsKt.take(arrayList, 3);
        if (listTake.isEmpty()) {
            return null;
        }
        return HEADER + CollectionsKt.joinToString$default(listTake, " | ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01e1  */
    private final String channel(String name, List<KnowledgeEntry> same, GuideCatalog skills, ChannelFacts facts) {
        Object next;
        String str;
        String strJoinToString$default;
        List<KnowledgeEntry> list = same;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((KnowledgeEntry) it.next()).getPackages());
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (KnowledgeEntry knowledgeEntry : list) {
            CollectionsKt.addAll(arrayList2, CollectionsKt.plus((Collection) knowledgeEntry.getDomains(), (Iterable) (knowledgeEntry.getSurface() == Surface.Android ? knowledgeEntry.getRelated() : CollectionsKt.emptyList())));
        }
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList4.add(StringsKt.removePrefix(lowerCase, (CharSequence) "www."));
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList4) {
            if (((String) obj).length() > 0) {
                arrayList5.add(obj);
            }
        }
        List listDistinct2 = CollectionsKt.distinct(arrayList5);
        if (listDistinct.isEmpty()) {
            str = null;
        } else {
            Iterator it3 = listDistinct.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!facts.getInstalled().contains((String) next));
            String str2 = (String) next;
            if (str2 == null || (str = "app: installed (" + str2 + ")") == null) {
                str = "app: not installed";
            }
            if (skills != null && skills.hasRoute(name, SystemPickers.SYSTEM_PACKAGE)) {
                str = str + ", known way to do it in the app";
            }
        }
        String str3 = (String) CollectionsKt.firstOrNull(listDistinct2);
        if (str3 == null) {
            strJoinToString$default = null;
        } else {
            if (!facts.getWebAvailable()) {
                str3 = null;
            }
            if (str3 != null) {
                String strChannel$lambda$14$ofSite = channel$lambda$14$ofSite(listDistinct2, facts.getLoggedInSites());
                String strChannel$lambda$14$ofSite2 = channel$lambda$14$ofSite(listDistinct2, facts.getChallengedSites());
                String[] strArr = new String[3];
                strArr[0] = (skills == null || !skills.hasRoute(name, LazyWebPort.UNAVAILABLE)) ? null : "known way to do it on the web";
                strArr[1] = strChannel$lambda$14$ofSite != null ? "signed in within Mika (" + strChannel$lambda$14$ofSite + ")" : null;
                strArr[2] = strChannel$lambda$14$ofSite2 != null ? "recently hit a verification or block here (" + strChannel$lambda$14$ofSite2 + "); the user can clear this site's data in settings" : null;
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf("web: " + str3), (Iterable) CollectionsKt.listOfNotNull((Object[]) strArr)), ", ", null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
        }
        if (str == null && strJoinToString$default == null) {
            return null;
        }
        return ((KnowledgeEntry) CollectionsKt.first((List) same)).getDisplay() + " — " + CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, strJoinToString$default}), "; ", null, null, 0, null, null, 62, null);
    }

    private static final String channel$lambda$14$ofSite(List<String> list, Set<String> set) {
        Object next;
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            next = it.next();
            String str = (String) next;
            List<String> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (UrlHost.INSTANCE.sameSite("https://" + ((String) it2.next()), "https://" + str)) {
                        return (String) next;
                    }
                }
            }
        }
        next = null;
        return (String) next;
    }
}
