package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LimitNotice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/LimitNotice;", "", "<init>", "()V", "WORDS", "", "", "getWORDS", "()Ljava/util/List;", "REACHED", "Lkotlin/text/Regex;", "MAX_CHARS", "", "find", "before", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "after", "texts", "s", "compact", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LimitNotice {
    private static final int MAX_CHARS = 120;
    public static final LimitNotice INSTANCE = new LimitNotice();
    private static final List<String> WORDS = CollectionsKt.listOf((Object[]) new String[]{"次数已用完", "次数用完", "机会已用完", "额度已用完", "已达上限", "已达到上限", "达到上限", "超过上限", "超出上限", "明天再来", "明日再来", "明天再试", "明日再试", "操作过于频繁", "操作太频繁", "操作频繁", "请求过于频繁", "访问过于频繁", "limitreached", "reachedthelimit", "reachedyourlimit", "reachedthedailylimit", "reachedyourdailylimit", "dailylimit", "tryagaintomorrow", "comebacktomorrow", "toomanyrequests", "doingthattoooften"});
    private static final Regex REACHED = new Regex("(已达|达到|超过|超出)[^，,。.!！?？]{0,6}上限");

    private LimitNotice() {
    }

    public final List<String> getWORDS() {
        return WORDS;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[EDGE_INSN: B:44:0x00a8->B:36:0x00a8 BREAK  A[LOOP:1: B:15:0x004b->B:46:0x004b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x004b A[SYNTHETIC] */
    public final String find(ScreenSnapshot before, ScreenSnapshot after) {
        Object next;
        if (after == null) {
            return null;
        }
        List<String> listTexts = before != null ? texts(before) : null;
        if (listTexts == null) {
            listTexts = CollectionsKt.emptyList();
        }
        List<String> list = listTexts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(compact((String) it.next()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        Iterator<T> it2 = texts(after).iterator();
        loop1: while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String strCompact = INSTANCE.compact((String) next);
            if (strCompact.length() <= 120 && !set.contains(strCompact)) {
                List<String> list2 = WORDS;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) strCompact, (CharSequence) it3.next(), false, 2, (Object) null)) {
                            break loop1;
                        }
                    }
                    if (REACHED.containsMatchIn(strCompact)) {
                        break;
                    }
                } else if (REACHED.containsMatchIn(strCompact)) {
                    break;
                    break;
                }
            }
        }
        String str = (String) next;
        if (str != null) {
            return StringsKt.trim((CharSequence) str).toString();
        }
        return null;
    }

    private final List<String> texts(ScreenSnapshot s) {
        PageDialog dialog;
        List<UiElement> elements = s.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            UiElement uiElement = (UiElement) obj;
            if (!uiElement.getEditable() && !uiElement.getHint() && !StringsKt.isBlank(uiElement.getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((UiElement) it.next()).getName());
        }
        ArrayList arrayList4 = arrayList3;
        WebInfo web = s.getWeb();
        return CollectionsKt.plus((Collection) arrayList4, (Iterable) CollectionsKt.listOfNotNull((web == null || (dialog = web.getDialog()) == null) ? null : dialog.getMessage()));
    }

    private final String compact(String t) throws IOException {
        String str = t;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
