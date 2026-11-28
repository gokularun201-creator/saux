package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.R;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.AnswerSource;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.task.TaskService;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatEvidence.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a(\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u001a*\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u001a$\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000bH\u0002\u001a\u0010\u0010\u000f\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u001a\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002\"\u000e\u0010\f\u001a\u00020\u0002X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"answerParts", "Lkotlin/Pair;", "", TaskService.EXTRA_ANSWER, "evidence", "evidenceSource", "Lcom/wangzan101/mika/chat/ui/EvidenceSource;", "events", "", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "appLabel", "Lkotlin/Function1;", "SITE_PREFIX", "placeLabel", "place", "sourceLabel", TaskService.EXTRA_SOURCE, "splitEvidence", "EVIDENCE", "Lkotlin/text/Regex;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatEvidenceKt {
    private static final Regex EVIDENCE = new Regex("(^|\\n|[。.!！?？]\\s*)[\\s*#>\\-]*\\**(?:依据|证据|来源)\\**\\s*[:：]\\**");
    public static final String SITE_PREFIX = "网站 ";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String evidenceSource$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public static /* synthetic */ Pair answerParts$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return answerParts(str, str2);
    }

    public static final Pair<String, String> answerParts(String answer, String str) {
        String string;
        Pair<String, String> pair;
        Intrinsics.checkNotNullParameter(answer, "answer");
        if (str != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null && (pair = TuplesKt.to(StringsKt.trim((CharSequence) answer).toString(), string)) != null) {
                return pair;
            }
        }
        return splitEvidence(answer);
    }

    public static /* synthetic */ EvidenceSource evidenceSource$default(List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.wangzan101.mika.chat.ui.ChatEvidenceKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ChatEvidenceKt.evidenceSource$lambda$2((String) obj2);
                }
            };
        }
        return evidenceSource(list, function1);
    }

    public static final EvidenceSource evidenceSource(List<? extends RunEvent> events, Function1<? super String, String> appLabel) {
        Integer numValueOf;
        Object objPrevious;
        String place;
        List<AnswerSource> items;
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(appLabel, "appLabel");
        List<? extends RunEvent> list = events;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof RunEvent.Sources) {
                arrayList.add(obj);
            }
        }
        RunEvent.Sources sources = (RunEvent.Sources) CollectionsKt.lastOrNull((List) arrayList);
        String strRemovePrefix = null;
        if (sources != null && (items = sources.getItems()) != null) {
            if (items.isEmpty()) {
                items = null;
            }
            if (items != null) {
                List<AnswerSource> list2 = items;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (AnswerSource answerSource : list2) {
                    arrayList2.add(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{UiTextKt.tr(R.string.step_number, Integer.valueOf(answerSource.getStep())), evidenceSource$lambda$8$where(appLabel, answerSource.getPlace()), answerSource.getTitle()}), " · ", null, null, 0, null, null, 62, null));
                }
                ArrayList arrayList3 = arrayList2;
                Iterator it = CollectionsKt.asReversed(items).iterator();
                while (it.hasNext()) {
                    String strEvidenceSource$lambda$8$where = evidenceSource$lambda$8$where(appLabel, ((AnswerSource) it.next()).getPlace());
                    if (strEvidenceSource$lambda$8$where != null) {
                        strRemovePrefix = strEvidenceSource$lambda$8$where;
                        break;
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    CollectionsKt.addAll(arrayList4, ((AnswerSource) it2.next()).getMediaIds());
                }
                return new EvidenceSource(strRemovePrefix, CollectionsKt.distinct(arrayList4), arrayList3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof RunEvent.Media) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = arrayList6;
        Iterator it3 = arrayList7.iterator();
        if (it3.hasNext()) {
            numValueOf = Integer.valueOf(((RunEvent.Media) it3.next()).getStep());
            while (it3.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((RunEvent.Media) it3.next()).getStep());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num = numValueOf;
        if (num == null) {
            return new EvidenceSource(null, CollectionsKt.emptyList(), null, 4, null);
        }
        int iIntValue = num.intValue();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj3 : arrayList7) {
            if (((RunEvent.Media) obj3).getStep() == iIntValue) {
                arrayList8.add(obj3);
            }
        }
        ArrayList arrayList9 = arrayList8;
        ListIterator listIterator = arrayList6.listIterator(arrayList6.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((RunEvent.Media) objPrevious).getPlace() == null);
        RunEvent.Media media = (RunEvent.Media) objPrevious;
        if (media != null && (place = media.getPlace()) != null) {
            strRemovePrefix = StringsKt.startsWith$default(place, "网站 ", false, 2, (Object) null) ? StringsKt.removePrefix(place, (CharSequence) "网站 ") : appLabel.invoke(place);
        }
        String str = strRemovePrefix;
        ArrayList arrayList10 = arrayList9;
        ArrayList arrayList11 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList10, 10));
        Iterator it4 = arrayList10.iterator();
        while (it4.hasNext()) {
            arrayList11.add(Integer.valueOf(((RunEvent.Media) it4.next()).getMediaId()));
        }
        return new EvidenceSource(str, CollectionsKt.distinct(arrayList11), null, 4, null);
    }

    private static final String evidenceSource$lambda$8$where(Function1<? super String, String> function1, String str) {
        if (str != null) {
            return placeLabel(str, function1);
        }
        return null;
    }

    private static final String placeLabel(String str, Function1<? super String, String> function1) {
        Object objM9749constructorimpl;
        if (StringsKt.startsWith$default(str, "网站 ", false, 2, (Object) null)) {
            return StringsKt.removePrefix(str, (CharSequence) "网站 ");
        }
        if (!StringsKt.startsWith$default(str, "http://", false, 2, (Object) null) && !StringsKt.startsWith$default(str, "https://", false, 2, (Object) null)) {
            return ToolsKt.getPACKAGE_NAME_RE().matches(str) ? function1.invoke(str) : str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(str).getHost());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        String str2 = (String) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
        return str2 == null ? str : str2;
    }

    public static final String sourceLabel(EvidenceSource evidenceSource) {
        List<Integer> screenshots;
        String[] strArr = new String[3];
        strArr[0] = UiTextKt.tr(R.string.source_label, new Object[0]);
        String strTrPlural = null;
        strArr[1] = evidenceSource != null ? evidenceSource.getPlace() : null;
        if (evidenceSource != null && (screenshots = evidenceSource.getScreenshots()) != null) {
            Integer numValueOf = Integer.valueOf(screenshots.size());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                strTrPlural = UiTextKt.trPlural(R.plurals.screenshots, numValueOf.intValue(), new Object[0]);
            }
        }
        strArr[2] = strTrPlural;
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), " · ", null, null, 0, null, null, 62, null);
    }

    public static final Pair<String, String> splitEvidence(String answer) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        String str = answer;
        MatchResult matchResultFind$default = Regex.find$default(EVIDENCE, str, 0, 2, null);
        if (matchResultFind$default == null) {
            return TuplesKt.to(StringsKt.trim((CharSequence) str).toString(), null);
        }
        String strSubstring = answer.substring(matchResultFind$default.getRange().getLast() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = answer.substring(0, matchResultFind$default.getRange().getFirst() + matchResultFind$default.getGroupValues().get(1).length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
        return (string.length() == 0 || string2.length() == 0) ? TuplesKt.to(StringsKt.trim((CharSequence) str).toString(), null) : TuplesKt.to(string2, string);
    }
}
