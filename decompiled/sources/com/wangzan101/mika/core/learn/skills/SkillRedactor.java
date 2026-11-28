package com.wangzan101.mika.core.learn.skills;

import com.wangzan101.mika.core.learn.memory.NumberText;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillRedactor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007J\u001c\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011J\u001c\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/learn/skills/SkillRedactor;", "", "<init>", "()V", "PLACEHOLDER", "", "QUOTED", "", "Lkotlin/text/Regex;", "AMOUNT", "DIGITS", "ONLY_DIGITS", "PIECE_SPLIT", "KEEP_LINES", "norm", "s", "literals", "", TaskService.EXTRA_GOAL, "criteria", "textLiterals", "texts", "redact", "md", "scrubNumbers", "keepDigits", "numbers", "Lkotlin/sequences/Sequence;", "t", "keep", "values", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillRedactor {
    private static final Regex AMOUNT;
    private static final Regex DIGITS;
    public static final SkillRedactor INSTANCE = new SkillRedactor();
    private static final Regex KEEP_LINES;
    private static final Regex ONLY_DIGITS;
    private static final Regex PIECE_SPLIT;
    public static final String PLACEHOLDER = "<参数>";
    private static final List<Regex> QUOTED;

    private SkillRedactor() {
    }

    static {
        List<List> listChunked = CollectionsKt.chunked(CollectionsKt.listOf((Object[]) new String[]{"「", "」", "『", "』", "“", "”", "\"", "\"", "‘", "’", "《", "》"}), 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        for (List list : listChunked) {
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            arrayList.add(new Regex(Regex.INSTANCE.escape(str) + "([^" + Regex.INSTANCE.escape(str2) + "\\n]+)" + Regex.INSTANCE.escape(str2)));
        }
        QUOTED = arrayList;
        AMOUNT = new Regex("[¥$]\\s*\\d+(?:\\.\\d+)?|\\d+(?:\\.\\d+)?\\s*(?:元|块钱|块|万元|万|美元)");
        DIGITS = new Regex("\\d{2,}");
        ONLY_DIGITS = new Regex("\\d+");
        PIECE_SPLIT = new Regex("[\\s,.:;!?、。·]+");
        KEEP_LINES = new Regex("^(?:name|apps|packages|domains|learned_from|source):");
    }

    public final String norm(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return NumberText.INSTANCE.collapse(s);
    }

    public final Set<String> literals(String goal, List<String> criteria) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(criteria, "criteria");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strNorm = norm(goal);
        literals$quoted(linkedHashSet, strNorm);
        CollectionsKt.addAll(linkedHashSet, numbers(strNorm));
        List<String> list = criteria;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            literals$quoted(linkedHashSet, (String) it2.next());
        }
        return keep(linkedHashSet);
    }

    private static final void literals$quoted(LinkedHashSet<String> linkedHashSet, String str) {
        Iterator<T> it = QUOTED.iterator();
        while (it.hasNext()) {
            Iterator it2 = Regex.findAll$default((Regex) it.next(), str, 0, 2, null).iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(StringsKt.trim((CharSequence) ((MatchResult) it2.next()).getGroupValues().get(1)).toString());
            }
        }
    }

    public final Set<String> textLiterals(List<String> texts) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        List<String> list = texts;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            String str2 = str;
            CollectionsKt.addAll(arrayList2, CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(StringsKt.trim((CharSequence) str2).toString()), (Sequence) INSTANCE.numbers(str)), (Iterable) PIECE_SPLIT.split(str2, 0)));
        }
        return keep(arrayList2);
    }

    public final String redact(String md, Set<String> literals) {
        Intrinsics.checkNotNullParameter(md, "md");
        Intrinsics.checkNotNullParameter(literals, "literals");
        String strNorm = norm(md);
        Set<String> set = literals;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(norm((String) it.next()));
        }
        Iterator it2 = CollectionsKt.sortedWith(keep(arrayList), new Comparator() { // from class: com.wangzan101.mika.core.learn.skills.SkillRedactor$redact$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
            }
        }).iterator();
        while (true) {
            String str = strNorm;
            if (!it2.hasNext()) {
                return str;
            }
            String str2 = (String) it2.next();
            strNorm = ONLY_DIGITS.matches(str2) ? new Regex("(?<!\\d)" + str2 + "(?!\\d)").replace(str, PLACEHOLDER) : StringsKt.replace$default(str, str2, PLACEHOLDER, false, 4, (Object) null);
        }
    }

    public final String scrubNumbers(String md, final Set<String> keepDigits) {
        Intrinsics.checkNotNullParameter(md, "md");
        Intrinsics.checkNotNullParameter(keepDigits, "keepDigits");
        List<String> listLines = StringsKt.lines(norm(md));
        String str = (String) CollectionsKt.firstOrNull((List) listLines);
        Integer num = null;
        int iIntValue = -1;
        if (Intrinsics.areEqual(str != null ? StringsKt.trimEnd((CharSequence) str).toString() : null, "---")) {
            for (Integer num2 : RangesKt.until(1, listLines.size())) {
                if (Intrinsics.areEqual(StringsKt.trimEnd((CharSequence) listLines.get(num2.intValue())).toString(), "---")) {
                    num = num2;
                    break;
                }
            }
            Integer num3 = num;
            if (num3 != null) {
                iIntValue = num3.intValue();
            }
        }
        List<String> list = listLines;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String strReplace = (String) obj;
            if (1 > i || i >= iIntValue || !KEEP_LINES.containsMatchIn(strReplace)) {
                strReplace = DIGITS.replace(AMOUNT.replace(strReplace, new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillRedactor$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SkillRedactor.scrubNumbers$lambda$12$lambda$10(keepDigits, (MatchResult) obj2);
                    }
                }), new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillRedactor$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SkillRedactor.scrubNumbers$lambda$12$lambda$11(keepDigits, (MatchResult) obj2);
                    }
                });
            }
            arrayList.add(strReplace);
            i = i2;
        }
        return CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrubNumbers$lambda$12$lambda$10(Set set, MatchResult m) throws IOException {
        Intrinsics.checkNotNullParameter(m, "m");
        String value = m.getValue();
        StringBuilder sb = new StringBuilder();
        int length = value.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = value.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return set.contains(sb.toString()) ? m.getValue() : PLACEHOLDER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence scrubNumbers$lambda$12$lambda$11(Set set, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return set.contains(m.getValue()) ? m.getValue() : PLACEHOLDER;
    }

    private final Sequence<String> numbers(String t) {
        String str = t;
        return SequencesKt.plus(SequencesKt.map(Regex.findAll$default(AMOUNT, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillRedactor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRedactor.numbers$lambda$13((MatchResult) obj);
            }
        }), SequencesKt.map(Regex.findAll$default(DIGITS, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.skills.SkillRedactor$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRedactor.numbers$lambda$14((MatchResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String numbers$lambda$13(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getValue()).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String numbers$lambda$14(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    private final Set<String> keep(Iterable<String> values) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(values, 10));
        Iterator<String> it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            String str2 = str;
            if (str2.length() > 0 && (str.length() >= 2 || ONLY_DIGITS.matches(str2))) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }
}
