package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.IntPredicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ReplyLanguage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003123B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\"\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0016H\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u000e\u0010'\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/wangzan101/mika/core/agent/ReplyLanguage;", "", "<init>", "()V", "MIN_USER_UNITS", "", "MIN_ANSWER_UNITS", "MISMATCH_SHARE", "", "NAME_UNITS", "KANA_SHARE", "CHINESE", "Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;", "getCHINESE", "()Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;", "JAPANESE", "getJAPANESE", "KOREAN", "getKOREAN", "mismatch", "Lcom/wangzan101/mika/core/agent/ReplyLanguage$Mismatch;", "user", "", TaskService.EXTRA_ANSWER, "units", "", "text", "skipNames", "", "stripQuoted", "runsOf", "", "Lcom/wangzan101/mika/core/agent/ReplyLanguage$Run;", "cell", "countsAsWord", "word", "", "keyOf", "cp", ReplyLanguage.HAN, ReplyLanguage.KANA, "CELL", "Lkotlin/text/Regex;", "FENCE", "INLINE_CODE", "URL", "TAG", "QUOTES", "PARENS", "Family", "Mismatch", "Run", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplyLanguage {
    private static final String HAN = "HAN";
    private static final String KANA = "KANA";
    public static final double KANA_SHARE = 0.1d;
    public static final int MIN_ANSWER_UNITS = 20;
    public static final int MIN_USER_UNITS = 3;
    public static final double MISMATCH_SHARE = 0.6d;
    public static final int NAME_UNITS = 6;
    public static final ReplyLanguage INSTANCE = new ReplyLanguage();
    private static final Family CHINESE = new Family("Chinese");
    private static final Family JAPANESE = new Family("Japanese");
    private static final Family KOREAN = new Family("Korean");
    private static final Regex CELL = new Regex("[\\n|、]");
    private static final Regex FENCE = new Regex("```[\\s\\S]*?```");
    private static final Regex INLINE_CODE = new Regex("`[^`\\n]*`");
    private static final Regex URL = new Regex("(?i)\\b(?:https?://|www\\.)\\S+");
    private static final Regex TAG = new Regex("<[^<>\\n]*>");
    private static final Regex QUOTES = new Regex("「[^」\\n]*」|『[^』\\n]*』|“[^”\\n]*”|\"[^\"\\n]*\"|《[^》\\n]*》");
    private static final Regex PARENS = new Regex("[(（][^()（）\\n]*[)）]");

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Character.UnicodeScript.values().length];
            try {
                iArr[Character.UnicodeScript.HAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Character.UnicodeScript.HIRAGANA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Character.UnicodeScript.KATAKANA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ReplyLanguage() {
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;", "", "display", "", "<init>", "(Ljava/lang/String;)V", "getDisplay", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Family {
        private final String display;

        public static /* synthetic */ Family copy$default(Family family, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = family.display;
            }
            return family.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        public final Family copy(String display) {
            Intrinsics.checkNotNullParameter(display, "display");
            return new Family(display);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Family) && Intrinsics.areEqual(this.display, ((Family) other).display);
        }

        public int hashCode() {
            return this.display.hashCode();
        }

        public String toString() {
            return "Family(display=" + this.display + ")";
        }

        public Family(String display) {
            Intrinsics.checkNotNullParameter(display, "display");
            this.display = display;
        }

        public final String getDisplay() {
            return this.display;
        }
    }

    public final Family getCHINESE() {
        return CHINESE;
    }

    public final Family getJAPANESE() {
        return JAPANESE;
    }

    public final Family getKOREAN() {
        return KOREAN;
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/agent/ReplyLanguage$Mismatch;", "", TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;", "user", "<init>", "(Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;)V", "getAnswer", "()Lcom/wangzan101/mika/core/agent/ReplyLanguage$Family;", "getUser", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Mismatch {
        private final Family answer;
        private final Family user;

        public static /* synthetic */ Mismatch copy$default(Mismatch mismatch, Family family, Family family2, int i, Object obj) {
            if ((i & 1) != 0) {
                family = mismatch.answer;
            }
            if ((i & 2) != 0) {
                family2 = mismatch.user;
            }
            return mismatch.copy(family, family2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Family getAnswer() {
            return this.answer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Family getUser() {
            return this.user;
        }

        public final Mismatch copy(Family answer, Family user) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(user, "user");
            return new Mismatch(answer, user);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mismatch)) {
                return false;
            }
            Mismatch mismatch = (Mismatch) other;
            return Intrinsics.areEqual(this.answer, mismatch.answer) && Intrinsics.areEqual(this.user, mismatch.user);
        }

        public int hashCode() {
            return (this.answer.hashCode() * 31) + this.user.hashCode();
        }

        public String toString() {
            return "Mismatch(answer=" + this.answer + ", user=" + this.user + ")";
        }

        public Mismatch(Family answer, Family user) {
            Intrinsics.checkNotNullParameter(answer, "answer");
            Intrinsics.checkNotNullParameter(user, "user");
            this.answer = answer;
            this.user = user;
        }

        public final Family getAnswer() {
            return this.answer;
        }

        public final Family getUser() {
            return this.user;
        }
    }

    public final Mismatch mismatch(String user, String answer) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Map<Family, Integer> mapUnits = units(user, false);
        Map<Family, Integer> mapUnits2 = units(stripQuoted(answer), true);
        int iSumOfInt = CollectionsKt.sumOfInt(mapUnits.values());
        int iSumOfInt2 = CollectionsKt.sumOfInt(mapUnits2.values());
        if (iSumOfInt < 3 || iSumOfInt2 < 20) {
            return null;
        }
        Iterator<T> it = mapUnits.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            int iIntValue = ((Number) ((Map.Entry) next).getValue()).intValue();
            do {
                Object next2 = it.next();
                int iIntValue2 = ((Number) ((Map.Entry) next2).getValue()).intValue();
                if (iIntValue < iIntValue2) {
                    next = next2;
                    iIntValue = iIntValue2;
                }
            } while (it.hasNext());
        }
        Family family = (Family) ((Map.Entry) next).getKey();
        Iterator<T> it2 = mapUnits2.entrySet().iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it2.next();
        if (it2.hasNext()) {
            int iIntValue3 = ((Number) ((Map.Entry) next3).getValue()).intValue();
            do {
                Object next4 = it2.next();
                int iIntValue4 = ((Number) ((Map.Entry) next4).getValue()).intValue();
                if (iIntValue3 < iIntValue4) {
                    next3 = next4;
                    iIntValue3 = iIntValue4;
                }
            } while (it2.hasNext());
        }
        Map.Entry entry = (Map.Entry) next3;
        Family family2 = (Family) entry.getKey();
        if (((Number) entry.getValue()).intValue() < ((double) iSumOfInt2) * 0.6d || Intrinsics.areEqual(family2, family)) {
            return null;
        }
        return new Mismatch(family2, family);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0198  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    public final Map<Family, Integer> units(String text, boolean skipNames) {
        Family family;
        String lowerCase;
        Intrinsics.checkNotNullParameter(text, "text");
        List<String> listSplit = CELL.split(text, 0);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit, 10));
        Iterator<T> it = listSplit.iterator();
        while (it.hasNext()) {
            List<Run> listRunsOf = INSTANCE.runsOf((String) it.next());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listRunsOf) {
                if (((Run) obj).getUnits() > 0) {
                    arrayList2.add(obj);
                }
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = arrayList;
        if (skipNames) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                List list = (List) obj2;
                if (list.size() != 1 || ((Run) list.get(0)).getUnits() > 6) {
                    arrayList4.add(obj2);
                }
            }
            arrayList3 = arrayList4;
        }
        List<Run> listFlatten = CollectionsKt.flatten(arrayList3);
        List list2 = listFlatten;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : list2) {
            if (Intrinsics.areEqual(((Run) obj3).getKey(), HAN)) {
                arrayList5.add(obj3);
            }
        }
        Iterator it2 = arrayList5.iterator();
        int units = 0;
        while (it2.hasNext()) {
            units += ((Run) it2.next()).getUnits();
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : list2) {
            if (Intrinsics.areEqual(((Run) obj4).getKey(), KANA)) {
                arrayList6.add(obj4);
            }
        }
        Iterator it3 = arrayList6.iterator();
        int units2 = 0;
        while (it3.hasNext()) {
            units2 += ((Run) it3.next()).getUnits();
        }
        Family family2 = (units2 <= 0 || ((double) units2) < ((double) (units + units2)) * 0.1d) ? CHINESE : JAPANESE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Run run : listFlatten) {
            String key = run.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 71285) {
                if (iHashCode != 2299273) {
                    if (iHashCode == 2123722377 && key.equals("HANGUL")) {
                        family = KOREAN;
                    }
                } else if (key.equals(KANA)) {
                    family = family2;
                }
                lowerCase = run.getKey().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    char upperCase = Character.toUpperCase(lowerCase.charAt(0));
                    String strSubstring = lowerCase.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    lowerCase = upperCase + strSubstring;
                }
                family = new Family(lowerCase + " script");
            } else if (key.equals(HAN)) {
                family = family2;
            } else {
                lowerCase = run.getKey().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase.length() > 0) {
                    char upperCase2 = Character.toUpperCase(lowerCase.charAt(0));
                    String strSubstring2 = lowerCase.substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    lowerCase = upperCase2 + strSubstring2;
                }
                family = new Family(lowerCase + " script");
            }
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            Integer num = (Integer) linkedHashMap.get(family);
            linkedHashMap2.put(family, Integer.valueOf((num != null ? num.intValue() : 0) + run.getUnits()));
        }
        return linkedHashMap;
    }

    public final String stripQuoted(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strReplace = FENCE.replace(text, StringUtils.SPACE);
        Iterator it = CollectionsKt.listOf((Object[]) new Regex[]{INLINE_CODE, URL, TAG, QUOTES}).iterator();
        while (it.hasNext()) {
            strReplace = ((Regex) it.next()).replace(strReplace, StringUtils.SPACE);
        }
        while (true) {
            String strReplace2 = PARENS.replace(strReplace, StringUtils.SPACE);
            if (Intrinsics.areEqual(strReplace2, strReplace)) {
                return strReplace;
            }
            strReplace = strReplace2;
        }
    }

    /* JADX INFO: compiled from: ReplyLanguage.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/ReplyLanguage$Run;", "", "key", "", "units", "", "<init>", "(Ljava/lang/String;I)V", "getKey", "()Ljava/lang/String;", "getUnits", "()I", "setUnits", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Run {
        private final String key;
        private int units;

        public static /* synthetic */ Run copy$default(Run run, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = run.key;
            }
            if ((i2 & 2) != 0) {
                i = run.units;
            }
            return run.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getUnits() {
            return this.units;
        }

        public final Run copy(String key, int units) {
            Intrinsics.checkNotNullParameter(key, "key");
            return new Run(key, units);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Run)) {
                return false;
            }
            Run run = (Run) other;
            return Intrinsics.areEqual(this.key, run.key) && this.units == run.units;
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + Integer.hashCode(this.units);
        }

        public String toString() {
            return "Run(key=" + this.key + ", units=" + this.units + ")";
        }

        public Run(String key, int i) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.units = i;
        }

        public final String getKey() {
            return this.key;
        }

        public final int getUnits() {
            return this.units;
        }

        public final void setUnits(int i) {
            this.units = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, com.wangzan101.mika.core.agent.ReplyLanguage$Run, java.lang.Object] */
    private final List<Run> runsOf(String cell) {
        Character.UnicodeScript unicodeScriptOf;
        ArrayList arrayList = new ArrayList();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (iCharCount < cell.length()) {
            int iCodePointAt = cell.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            int type = Character.getType(iCodePointAt);
            if (type != 6 && type != 8 && (!Character.isLetter(iCodePointAt) || ((unicodeScriptOf = Character.UnicodeScript.of(iCodePointAt)) != Character.UnicodeScript.COMMON && unicodeScriptOf != Character.UnicodeScript.INHERITED))) {
                if (Character.isLetter(iCodePointAt)) {
                    String strKeyOf = keyOf(iCodePointAt);
                    Run run = (Run) objectRef.element;
                    if (!Intrinsics.areEqual(run != null ? run.getKey() : null, strKeyOf)) {
                        runsOf$endWord(objectRef, sb);
                        ?? run2 = new Run(strKeyOf, 0);
                        arrayList.add(run2);
                        objectRef.element = run2;
                    }
                    if (Intrinsics.areEqual(strKeyOf, HAN) || Intrinsics.areEqual(strKeyOf, KANA)) {
                        T t = objectRef.element;
                        Intrinsics.checkNotNull(t);
                        Run run3 = (Run) t;
                        run3.setUnits(run3.getUnits() + 1);
                    } else {
                        sb.appendCodePoint(iCodePointAt);
                    }
                } else if (iCodePointAt == 32 || iCodePointAt == 45 || iCodePointAt == 39 || iCodePointAt == 8217) {
                    runsOf$endWord(objectRef, sb);
                } else {
                    runsOf$endWord(objectRef, sb);
                    objectRef.element = null;
                }
            }
        }
        runsOf$endWord(objectRef, sb);
        return arrayList;
    }

    private static final void runsOf$endWord(Ref.ObjectRef<Run> objectRef, StringBuilder sb) {
        Run run = objectRef.element;
        StringBuilder sb2 = sb;
        if (sb2.length() > 0 && run != null && INSTANCE.countsAsWord(sb2)) {
            run.setUnits(run.getUnits() + 1);
        }
        StringsKt.clear(sb);
    }

    private final boolean countsAsWord(CharSequence word) {
        Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(Character.codePointAt(word, 0));
        if (unicodeScriptOf == Character.UnicodeScript.LATIN || unicodeScriptOf == Character.UnicodeScript.CYRILLIC) {
            return word.codePoints().anyMatch(new IntPredicate() { // from class: com.wangzan101.mika.core.agent.ReplyLanguage$$ExternalSyntheticLambda0
                @Override // java.util.function.IntPredicate
                public final boolean test(int i) {
                    return Character.isLowerCase(i);
                }
            });
        }
        return true;
    }

    private final String keyOf(int cp) {
        Character.UnicodeScript unicodeScriptOf = Character.UnicodeScript.of(cp);
        int i = unicodeScriptOf == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unicodeScriptOf.ordinal()];
        if (i == 1) {
            return HAN;
        }
        if (i == 2 || i == 3) {
            return KANA;
        }
        return unicodeScriptOf.name();
    }
}
