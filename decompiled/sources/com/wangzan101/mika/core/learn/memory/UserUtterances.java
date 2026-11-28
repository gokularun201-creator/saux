package com.wangzan101.mika.core.learn.memory;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserUtterances.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u001e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\tJ\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J*\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\fJ\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006J,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0006J\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0002\b#J!\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\f2\u0006\u0010\u0016\u001a\u00020\u0006H\u0000¢\u0006\u0002\b%J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\f2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002J\u000e\u0010(\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0006J\u001e\u0010)\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060+2\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0002J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006."}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "", "<init>", "()V", "texts", "", "", "previousConfirmation", "add", "", "text", McpCategory.ALL, "", "getAll", "()Ljava/util/List;", "addPreviousConfirmation", "confirmation", "proposal", "proposalStatus", "clear", "unsupportedSpecifics", "content", "quote", "unsupportedEditSpecifics", "known", "unsupportedMemorySpecifics", "sources", "comparable", "s", "ordinaryWord", "", "m", "Lkotlin/text/MatchResult;", "contains", "matchingCurrentMessages", "matchingCurrentMessages$core", "quotedClauses", "quotedClauses$core", "clauses", "Lkotlin/ranges/IntRange;", "containsMemoryQuote", "matches", "matchingMessages", "Lkotlin/sequences/Sequence;", "norm", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserUtterances {

    @Deprecated
    public static final int MIN_QUOTE = 2;
    private String previousConfirmation;
    private final List<String> texts = new ArrayList();
    private static final Companion Companion = new Companion(null);
    private static final Regex CLAUSE_END = new Regex("[,，。;；!！?？\\n]|\\.(?=\\s|$)");
    private static final Regex CONFIRMATION = new Regex("^(?:(?:嗯+|恩+|呃|哦|噢|啊)[\\s,，。.!！~～]*)?(?:好的?|好呀|好嘞|行|可以|对的?|是的?|没错|同意|就这样|就这么|ok(?:ay)?|yes|yeah|yep|sure|correct|exactly|agreed|sounds\\s+good|go\\s+ahead)(?=$|[\\s,，。.!！:：;；~～])", RegexOption.IGNORE_CASE);
    private static final Regex NEGATION = new Regex("不|别|算了|取消|但是|不过|\\b(?:no|not|don't|do\\s+not|stop|cancel|wrong|but)\\b", RegexOption.IGNORE_CASE);
    private static final Regex PROPOSAL = new Regex("建议|推荐|可以叫|叫我|命名为|起名|名字|要不要|不如|我可以|你觉得|怎么样|suggest|recommend|how\\s+about|would\\s+you\\s+like|shall\\s+(?:i|we)|you\\s+can\\s+call|i\\s+(?:can|could)|let['’]s", RegexOption.IGNORE_CASE);
    private static final Regex QUOTED = new Regex("[「『“\"]([^「」『』“”\"\n]+)[」』”\"]");
    private static final Regex DIGITS = new Regex("\\d+");
    private static final Regex LATIN = new Regex("[A-Za-z][A-Za-z0-9._-]{2,}");
    private static final Regex PLACE = new Regex("\\p{IsHan}{2}(?:小区|大厦|广场|公寓|花园|单元|路|街|巷|弄|镇|村|号|楼|栋|室|区|县|市|省|园|苑|城|道|里|湾)");
    private static final Regex PERSON = new Regex("用户的|用户|我的|我");
    private static final Set<String> ORDINARY_ENDINGS = SetsKt.setOf((Object[]) new String[]{"知道", "味道", "频道", "渠道", "通道", "地道", "报道", "难道", "道路", "思路", "套路", "出路", "销路", "这里", "那里", "哪里", "家里", "心里", "手里", "夜里", "屋里", "城里", "公里", "城市", "超市", "都市", "上市", "门市", "夜市", "公园", "校园", "乐园", "果园", "账号", "帐号", "型号", "编号", "信号", "符号", "称号", "问号", "外号", "口号", "手机号", "微信号", "公众号", "订单号", "地区", "市区", "郊区", "上楼", "下楼", "节省", "反省", "教室", "卧室", "浴室", "办公室", "会议室", "实验室", "休息室", "上街", "逛街", "乡村", "农村", "城镇", "乡镇"});
    private static final Set<String> ORDINARY_STARTS = SetsKt.setOf((Object[]) new String[]{"城市", "道理", "道歉", "道具", "道德", "里面", "里边", "里头", "号码", "号称", "号召", "楼梯", "室内", "室外", "栋梁"});

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean quotedClauses$lambda$15$lambda$11(int i) {
        return i >= 0;
    }

    public final synchronized void add(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!StringsKt.isBlank(text)) {
            this.texts.add(text);
        }
    }

    public final synchronized List<String> getAll() {
        return CollectionsKt.toList(this.texts);
    }

    public final synchronized void addPreviousConfirmation(String confirmation, String proposal, String proposalStatus) {
        Intrinsics.checkNotNullParameter(confirmation, "confirmation");
        Intrinsics.checkNotNullParameter(proposal, "proposal");
        Intrinsics.checkNotNullParameter(proposalStatus, "proposalStatus");
        this.previousConfirmation = null;
        if (Intrinsics.areEqual(proposalStatus, "succeeded") || Intrinsics.areEqual(proposalStatus, "unverified")) {
            if (StringsKt.contains$default((CharSequence) proposal, '?', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) proposal, (char) 65311, false, 2, (Object) null) || PROPOSAL.containsMatchIn(proposal)) {
                String string = StringsKt.trim((CharSequence) confirmation).toString();
                if (string.length() != 0 && !NEGATION.containsMatchIn(string) && CONFIRMATION.containsMatchIn(string)) {
                    this.previousConfirmation = string;
                }
            }
        }
    }

    public final synchronized void clear() {
        this.texts.clear();
        this.previousConfirmation = null;
    }

    public final synchronized List<String> unsupportedSpecifics(String content, String quote) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(quote, "quote");
        return unsupportedSpecifics(content, quote, this.texts);
    }

    public final synchronized List<String> unsupportedEditSpecifics(String content, String quote, List<String> known) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(quote, "quote");
        Intrinsics.checkNotNullParameter(known, "known");
        return unsupportedSpecifics(content, quote, CollectionsKt.plus((Collection) this.texts, (Iterable) known));
    }

    public final synchronized List<String> unsupportedMemorySpecifics(String content, String quote) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(quote, "quote");
        return unsupportedSpecifics(content, quote, matches(quote, this.texts) ? this.texts : CollectionsKt.plus((Collection) this.texts, (Iterable) CollectionsKt.listOfNotNull(this.previousConfirmation)));
    }

    private final List<String> unsupportedSpecifics(String content, String quote, List<String> sources) {
        final String strComparable = comparable(content);
        List listPlus = CollectionsKt.plus((Collection<? extends String>) sources, quote);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            arrayList.add(comparable((String) it.next()));
        }
        final ArrayList arrayList2 = arrayList;
        String str = strComparable;
        return SequencesKt.toList(SequencesKt.filter(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(SequencesKt.plus(SequencesKt.plus(SequencesKt.plus(SequencesKt.map(Regex.findAll$default(QUOTED, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$0((MatchResult) obj);
            }
        }), SequencesKt.map(Regex.findAll$default(DIGITS, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$1((MatchResult) obj);
            }
        })), SequencesKt.map(Regex.findAll$default(LATIN, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$2((MatchResult) obj);
            }
        })), SequencesKt.map(SequencesKt.filterNot(Regex.findAll$default(PLACE, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.unsupportedSpecifics$lambda$3(this.f$0, strComparable, (MatchResult) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$4((MatchResult) obj);
            }
        })), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserUtterances.unsupportedSpecifics$lambda$5((String) obj);
            }
        }), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.unsupportedSpecifics$lambda$6((String) obj));
            }
        })), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.unsupportedSpecifics$lambda$8(arrayList2, (String) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unsupportedSpecifics$lambda$3(UserUtterances userUtterances, String str, MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return userUtterances.ordinaryWord(str, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$4(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String unsupportedSpecifics$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unsupportedSpecifics$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean unsupportedSpecifics$lambda$8(List list, String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains((CharSequence) it.next(), (CharSequence) v, true)) {
                return false;
            }
        }
        return true;
    }

    private final String comparable(String s) {
        return PERSON.replace(NumberText.INSTANCE.collapse(s), "");
    }

    private final boolean ordinaryWord(String text, MatchResult m) {
        String value = m.getValue();
        if (value.length() != 3) {
            return false;
        }
        Set<String> set = ORDINARY_ENDINGS;
        String strSubstring = value.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (set.contains(strSubstring) || set.contains(value)) {
            return true;
        }
        Character orNull = StringsKt.getOrNull(text, m.getRange().getLast() + 1);
        if (orNull == null) {
            return false;
        }
        char cCharValue = orNull.charValue();
        return ORDINARY_STARTS.contains(new StringBuilder().append(value.charAt(2)).append(cCharValue).toString());
    }

    public final synchronized boolean contains(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return matches(quote, this.texts);
    }

    public final synchronized List<String> matchingCurrentMessages$core(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return SequencesKt.toList(matchingMessages(quote, this.texts));
    }

    public final synchronized List<List<String>> quotedClauses$core(String quote) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(quote, "quote");
        final String strNorm = norm(quote);
        if (strNorm.length() < 2) {
            return CollectionsKt.emptyList();
        }
        List<String> list = this.texts;
        ArrayList<String> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(norm((String) it.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        for (final String str : arrayList2) {
            List list2 = SequencesKt.toList(SequencesKt.takeWhile(SequencesKt.generateSequence(Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, strNorm, 0, false, 6, (Object) null)), (Function1<? super Integer, ? extends Integer>) new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UserUtterances.quotedClauses$lambda$15$lambda$10(str, strNorm, ((Integer) obj).intValue());
                }
            }), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UserUtterances.quotedClauses$lambda$15$lambda$11(((Integer) obj).intValue()));
                }
            }));
            if (list2.isEmpty()) {
                arrayList = null;
            } else {
                List<IntRange> listClauses = clauses(str);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : listClauses) {
                    IntRange intRange = (IntRange) obj;
                    List list3 = list2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            int iIntValue = ((Number) it2.next()).intValue();
                            if (intRange.getFirst() < strNorm.length() + iIntValue && iIntValue <= intRange.getLast()) {
                                arrayList4.add(obj);
                                break;
                            }
                        }
                    }
                }
                ArrayList<IntRange> arrayList5 = arrayList4;
                ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                for (IntRange intRange2 : arrayList5) {
                    String strSubstring = str.substring(intRange2.getFirst(), intRange2.getLast() + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    arrayList6.add(strSubstring);
                }
                arrayList = arrayList6;
            }
            if (arrayList != null) {
                arrayList3.add(arrayList);
            }
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer quotedClauses$lambda$15$lambda$10(String str, String str2, int i) {
        return Integer.valueOf(StringsKt.indexOf$default((CharSequence) str, str2, i + 1, false, 4, (Object) null));
    }

    private final List<IntRange> clauses(String m) {
        ArrayList arrayList = new ArrayList();
        int last = 0;
        for (MatchResult matchResult : Regex.findAll$default(CLAUSE_END, m, 0, 2, null)) {
            if (matchResult.getRange().getFirst() > last) {
                arrayList.add(RangesKt.until(last, matchResult.getRange().getFirst()));
            }
            last = matchResult.getRange().getLast() + 1;
        }
        if (last < m.length()) {
            arrayList.add(RangesKt.until(last, m.length()));
        }
        return arrayList;
    }

    public final synchronized boolean containsMemoryQuote(String quote) {
        Intrinsics.checkNotNullParameter(quote, "quote");
        return matches(quote, CollectionsKt.plus((Collection) this.texts, (Iterable) CollectionsKt.listOfNotNull(this.previousConfirmation)));
    }

    private final boolean matches(String quote, List<String> sources) {
        return SequencesKt.any(matchingMessages(quote, sources));
    }

    private final Sequence<String> matchingMessages(String quote, List<String> sources) {
        final String strNorm = norm(quote);
        return strNorm.length() < 2 ? SequencesKt.emptySequence() : SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(sources), new AnonymousClass1(this)), new Function1() { // from class: com.wangzan101.mika.core.learn.memory.UserUtterances$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(UserUtterances.matchingMessages$lambda$16(strNorm, (String) obj));
            }
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.memory.UserUtterances$matchingMessages$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserUtterances.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, UserUtterances.class, "norm", "norm(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((UserUtterances) this.receiver).norm(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean matchingMessages$lambda$16(String str, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.contains$default((CharSequence) it, (CharSequence) str, false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String norm(String s) {
        String strNormalize = Normalizer.normalize(s, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        return StringsKt.trim((CharSequence) strNormalize).toString();
    }

    /* JADX INFO: compiled from: UserUtterances.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Lcom/wangzan101/mika/core/learn/memory/UserUtterances$Companion;", "", "<init>", "()V", "MIN_QUOTE", "", "CLAUSE_END", "Lkotlin/text/Regex;", "getCLAUSE_END", "()Lkotlin/text/Regex;", "CONFIRMATION", "getCONFIRMATION", "NEGATION", "getNEGATION", "PROPOSAL", "getPROPOSAL", "QUOTED", "getQUOTED", "DIGITS", "getDIGITS", "LATIN", "getLATIN", "PLACE", "getPLACE", "PERSON", "getPERSON", "ORDINARY_ENDINGS", "", "", "getORDINARY_ENDINGS", "()Ljava/util/Set;", "ORDINARY_STARTS", "getORDINARY_STARTS", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getCLAUSE_END() {
            return UserUtterances.CLAUSE_END;
        }

        public final Regex getCONFIRMATION() {
            return UserUtterances.CONFIRMATION;
        }

        public final Regex getNEGATION() {
            return UserUtterances.NEGATION;
        }

        public final Regex getPROPOSAL() {
            return UserUtterances.PROPOSAL;
        }

        public final Regex getQUOTED() {
            return UserUtterances.QUOTED;
        }

        public final Regex getDIGITS() {
            return UserUtterances.DIGITS;
        }

        public final Regex getLATIN() {
            return UserUtterances.LATIN;
        }

        public final Regex getPLACE() {
            return UserUtterances.PLACE;
        }

        public final Regex getPERSON() {
            return UserUtterances.PERSON;
        }

        public final Set<String> getORDINARY_ENDINGS() {
            return UserUtterances.ORDINARY_ENDINGS;
        }

        public final Set<String> getORDINARY_STARTS() {
            return UserUtterances.ORDINARY_STARTS;
        }
    }
}
