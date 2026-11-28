package com.wangzan101.mika.core.safety.verify;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.cap.phone.a11y.SystemPickers;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.screen.observation.InputHints;
import com.wangzan101.mika.core.screen.observation.ObsKind;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: EvidenceLedger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000 12\u00020\u0001:\u00011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000bJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010!\u001a\u00020\u000bJ\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020\u0000J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bJ\u000e\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u0003J\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000bJ\u0012\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u00100\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger;", "", "capChars", "", "<init>", "(I)V", "entries", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "typed", "", "", "total", "seq", "afterTakeover", "", McpCategory.ALL, "", "getAll", "()Ljava/util/List;", "isEmpty", "()Z", "add", "o", "step", "atMs", "", "restore", "insert", "stored", "has", "kind", "Lcom/wangzan101/mika/core/screen/observation/ObsKind;", "text", "noteTyped", "", "noteTakeover", "copy", "forAnswer", TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "lastId", "getLastId", "()I", "readSince", "id", "supporting", "withoutEcho", "e", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EvidenceLedger {
    public static final int EXCERPT_CHARS = 6000;
    public static final int EXCERPT_CONTEXT = 2;
    public static final int HEAD_CHARS = 600;
    public static final int MIN_EXCERPT = 300;
    public static final int OUTPUT_CHARS = 4000;
    public static final int READ_CHARS = 6000;
    public static final int RECENT = 1;
    public static final int STORE_CHARS = 400000;
    private boolean afterTakeover;
    private final int capChars;
    private final ArrayDeque<Observation> entries;
    private int seq;
    private int total;
    private final Set<String> typed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex WS = new Regex("\\s+");
    private static final Regex PLACE_SPLIT = new Regex("[^\\p{L}\\p{N}]+");
    private static final Set<String> PLACE_NOISE = SetsKt.setOf((Object[]) new String[]{"com", VoiceVendors.REGION_CN, "net", "org", "www", ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, SystemPickers.SYSTEM_PACKAGE, KnowledgeIndex.APP, "html", "m"});

    public EvidenceLedger() {
        this(0, 1, null);
    }

    public EvidenceLedger(int i) {
        this.capChars = i;
        this.entries = new ArrayDeque<>();
        this.typed = new LinkedHashSet();
    }

    public /* synthetic */ EvidenceLedger(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? STORE_CHARS : i);
    }

    public final List<Observation> getAll() {
        return CollectionsKt.toList(this.entries);
    }

    public final boolean isEmpty() {
        return this.entries.isEmpty();
    }

    public static /* synthetic */ Observation add$default(EvidenceLedger evidenceLedger, Observation observation, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = observation.getStep();
        }
        if ((i2 & 4) != 0) {
            j = observation.getAtMs();
        }
        return evidenceLedger.add(observation, i, j);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v15, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.util.List] */
    public final Observation add(Observation o, int step, long atMs) {
        ArrayList arrayList;
        InputHints inputHints;
        String strEvidence;
        String strNorm;
        String strNorm2;
        List<String> names;
        Intrinsics.checkNotNullParameter(o, "o");
        InputHints inputs = o.getInputs();
        if (inputs == null || (names = inputs.getNames()) == null) {
            arrayList = null;
        } else {
            List<String> list = names;
            Companion companion = INSTANCE;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(companion.norm((String) it.next()));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList3.add(obj);
                }
            }
            arrayList = arrayList3;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = StringsKt.lines(Redactor.INSTANCE.evidence(o.getText()));
        if (this.afterTakeover && arrayList != null) {
            Iterable iterable = (Iterable) objectRef.element;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : iterable) {
                String strNorm3 = INSTANCE.norm((String) obj2);
                if (arrayList.contains(strNorm3)) {
                    Set<String> set = this.typed;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator<T> it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (StringsKt.contains$default((CharSequence) strNorm3, (CharSequence) it2.next(), false, 2, (Object) null)) {
                            }
                        }
                    }
                }
                arrayList4.add(obj2);
            }
            objectRef.element = arrayList4;
        }
        String authored = o.getAuthored();
        if (authored != null && (strNorm2 = INSTANCE.norm(authored)) != null) {
            if (strNorm2.length() <= 0) {
                strNorm2 = null;
            }
            if (strNorm2 != null) {
                Iterable iterable2 = (Iterable) objectRef.element;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : iterable2) {
                    String strNorm4 = INSTANCE.norm((String) obj3);
                    if (strNorm4.length() <= 0 || !StringsKt.contains$default((CharSequence) strNorm2, (CharSequence) strNorm4, false, 2, (Object) null)) {
                        arrayList5.add(obj3);
                    }
                }
                objectRef.element = arrayList5;
            }
        }
        Companion companion2 = INSTANCE;
        String strClip = companion2.clip(o.getKind(), CollectionsKt.joinToString$default((Iterable) objectRef.element, StringUtils.LF, null, null, 0, null, null, 62, null));
        if (StringsKt.isBlank(strClip)) {
            return null;
        }
        Place place = o.getPlace();
        Place placeCopy$default = place != null ? Place.copy$default(place, null, Redactor.INSTANCE.evidence(place.getName()), 1, null) : null;
        int i = this.seq + 1;
        this.seq = i;
        if (arrayList != null) {
            String focused = o.getInputs().getFocused();
            if (focused == null || (strNorm = companion2.norm(focused)) == null || strNorm.length() <= 0) {
                strNorm = null;
            }
            inputHints = new InputHints(arrayList, strNorm);
        } else {
            inputHints = null;
        }
        String title = o.getTitle();
        return insert(o.copy((4091 & 1) != 0 ? o.kind : null, (4091 & 2) != 0 ? o.text : strClip, (4091 & 4) != 0 ? o.source : null, (4091 & 8) != 0 ? o.place : placeCopy$default, (4091 & 16) != 0 ? o.title : (title == null || (strEvidence = Redactor.INSTANCE.evidence(title)) == null || StringsKt.isBlank(strEvidence)) ? null : strEvidence, (4091 & 32) != 0 ? o.media : null, (4091 & 64) != 0 ? o.trust : null, (4091 & 128) != 0 ? o.authored : null, (4091 & 256) != 0 ? o.inputs : inputHints, (4091 & 512) != 0 ? o.step : step, (4091 & 1024) != 0 ? o.atMs : atMs, (4091 & 2048) != 0 ? o.id : i));
    }

    public final Observation restore(Observation o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.seq = Math.max(this.seq, o.getId());
        return insert(o);
    }

    private final Observation insert(Observation stored) {
        Iterator<Observation> it = this.entries.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            Observation next = it.next();
            if (Intrinsics.areEqual(next.getText(), stored.getText()) && Intrinsics.areEqual(next.getPlace(), stored.getPlace())) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            this.total -= this.entries.remove(numValueOf.intValue()).getText().length();
        }
        this.entries.addLast(stored);
        this.total += stored.getText().length();
        while (this.total > this.capChars && this.entries.size() > 1) {
            this.total -= this.entries.removeFirst().getText().length();
        }
        return stored;
    }

    public final boolean has(ObsKind kind, String text) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(text, "text");
        String strClip = INSTANCE.clip(kind, Redactor.INSTANCE.evidence(text));
        ArrayDeque<Observation> arrayDeque = this.entries;
        if ((arrayDeque instanceof Collection) && arrayDeque.isEmpty()) {
            return false;
        }
        Iterator<Observation> it = arrayDeque.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getText(), strClip)) {
                return true;
            }
        }
        return false;
    }

    public final void noteTyped(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String strNorm = INSTANCE.norm(text);
        if (strNorm.length() <= 0) {
            strNorm = null;
        }
        if (strNorm != null) {
            this.typed.add(strNorm);
        }
    }

    public final void noteTakeover() {
        this.afterTakeover = true;
    }

    public final EvidenceLedger copy() {
        EvidenceLedger evidenceLedger = new EvidenceLedger(this.capChars);
        evidenceLedger.entries.addAll(this.entries);
        evidenceLedger.typed.addAll(this.typed);
        evidenceLedger.total = this.total;
        evidenceLedger.seq = this.seq;
        evidenceLedger.afterTakeover = this.afterTakeover;
        return evidenceLedger;
    }

    public final List<Observation> forAnswer(String goal, String answer) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        ArrayDeque<Observation> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        Iterator<Observation> it = arrayDeque.iterator();
        while (it.hasNext()) {
            Observation observationWithoutEcho = withoutEcho(it.next());
            if (observationWithoutEcho != null) {
                arrayList.add(observationWithoutEcho);
            }
        }
        ArrayList arrayList2 = arrayList;
        IntRange indices = CollectionsKt.getIndices(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Integer num : indices) {
            Grounding.Result resultCheck$default = Grounding.check$default(Grounding.INSTANCE, goal, answer, CollectionsKt.listOf(((Observation) arrayList2.get(num.intValue())).getText()), null, 8, null);
            if (resultCheck$default.getClaims().size() > resultCheck$default.getUnmatched().size()) {
                arrayList3.add(num);
            }
        }
        ArrayList arrayList4 = arrayList3;
        String lowerCase = (goal + StringUtils.LF + answer).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            String where = ((Observation) arrayList2.get(((Number) it2.next()).intValue())).getWhere();
            if (where != null) {
                arrayList5.add(where);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String where2 = ((Observation) it3.next()).getWhere();
            if (where2 != null) {
                arrayList7.add(where2);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj : arrayList7) {
            List listPlaceNames = INSTANCE.placeNames((String) obj);
            if (!(listPlaceNames instanceof Collection) || !listPlaceNames.isEmpty()) {
                Iterator it4 = listPlaceNames.iterator();
                while (it4.hasNext()) {
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it4.next(), false, 2, (Object) null)) {
                        arrayList8.add(obj);
                        break;
                    }
                }
            }
        }
        List<String> listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList6, (Iterable) arrayList8));
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDistinct, 10));
        for (String str : listDistinct) {
            ListIterator listIterator = arrayList2.listIterator(arrayList2.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (Intrinsics.areEqual(((Observation) listIterator.previous()).getWhere(), str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            arrayList9.add(Integer.valueOf(iNextIndex));
        }
        ArrayList arrayList10 = arrayList9;
        IntRange intRangeUntil = RangesKt.until(arrayList2.size() - 1, arrayList2.size());
        ArrayList arrayList11 = new ArrayList();
        for (Integer num2 : intRangeUntil) {
            if (num2.intValue() >= 0) {
                arrayList11.add(num2);
            }
        }
        List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList10), (Iterable) arrayList11)));
        ArrayList arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSorted, 10));
        Iterator it5 = listSorted.iterator();
        while (it5.hasNext()) {
            arrayList12.add((Observation) arrayList2.get(((Number) it5.next()).intValue()));
        }
        return arrayList12;
    }

    /* JADX INFO: renamed from: getLastId, reason: from getter */
    public final int getSeq() {
        return this.seq;
    }

    public final boolean readSince(int id) {
        ArrayDeque<Observation> arrayDeque = this.entries;
        if ((arrayDeque instanceof Collection) && arrayDeque.isEmpty()) {
            return false;
        }
        for (Observation observation : arrayDeque) {
            if (observation.getId() > id && observation.getKind() != ObsKind.Fact) {
                return true;
            }
        }
        return false;
    }

    public final List<Observation> supporting(String goal, String answer) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        ArrayDeque<Observation> arrayDeque = this.entries;
        ArrayList arrayList = new ArrayList();
        Iterator<Observation> it = arrayDeque.iterator();
        while (it.hasNext()) {
            Observation observationWithoutEcho = withoutEcho(it.next());
            if (observationWithoutEcho != null) {
                arrayList.add(observationWithoutEcho);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Grounding.Result resultCheck$default = Grounding.check$default(Grounding.INSTANCE, goal, answer, CollectionsKt.listOf(((Observation) obj).getText()), null, 8, null);
            if (resultCheck$default.getClaims().size() > resultCheck$default.getUnmatched().size()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final Observation withoutEcho(Observation e) {
        ArrayList arrayListEmptyList;
        ArrayList arrayList;
        String focused;
        if (this.typed.isEmpty() || e.getKind() != ObsKind.Read) {
            return e;
        }
        List<String> listLines = StringsKt.lines(e.getText());
        InputHints inputs = e.getInputs();
        List<String> names = inputs != null ? inputs.getNames() : null;
        if (names == null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLines) {
                if (!this.typed.contains(INSTANCE.norm((String) obj))) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : names) {
                String str = (String) obj2;
                Set<String> set = this.typed;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                            arrayList3.add(obj2);
                            break;
                        }
                    }
                }
            }
            final ArrayList arrayList4 = arrayList3;
            Map mutableMap = MapsKt.toMutableMap(GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.wangzan101.mika.core.safety.verify.EvidenceLedger$withoutEcho$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<String> sourceIterator() {
                    return arrayList4.iterator();
                }

                @Override // kotlin.collections.Grouping
                public String keyOf(String element) {
                    return element;
                }
            }));
            InputHints inputs2 = e.getInputs();
            if (inputs2 == null || (focused = inputs2.getFocused()) == null) {
                arrayListEmptyList = null;
            } else {
                Set<String> set2 = this.typed;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : set2) {
                    if (StringsKt.contains$default((CharSequence) focused, (CharSequence) obj3, false, 2, (Object) null)) {
                        arrayList5.add(obj3);
                    }
                }
                arrayListEmptyList = arrayList5;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : listLines) {
                String strNorm = INSTANCE.norm((String) obj4);
                Integer num = (Integer) mutableMap.get(strNorm);
                int iIntValue = num != null ? num.intValue() : 0;
                if (iIntValue <= 0) {
                    if (!names.contains(strNorm)) {
                        List list = arrayListEmptyList;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str2 = (String) it2.next();
                                    if (StringsKt.startsWith$default(strNorm, str2, false, 2, (Object) null) && strNorm.length() > str2.length()) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    arrayList6.add(obj4);
                    break;
                }
                mutableMap.put(strNorm, Integer.valueOf(iIntValue - 1));
            }
            arrayList = arrayList6;
        }
        if (arrayList.size() == listLines.size()) {
            return e;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, null, 62, null);
        String str3 = !StringsKt.isBlank(strJoinToString$default) ? strJoinToString$default : null;
        if (str3 != null) {
            return e.copy((4091 & 1) != 0 ? e.kind : null, (4091 & 2) != 0 ? e.text : str3, (4091 & 4) != 0 ? e.source : null, (4091 & 8) != 0 ? e.place : null, (4091 & 16) != 0 ? e.title : null, (4091 & 32) != 0 ? e.media : null, (4091 & 64) != 0 ? e.trust : null, (4091 & 128) != 0 ? e.authored : null, (4091 & 256) != 0 ? e.inputs : null, (4091 & 512) != 0 ? e.step : 0, (4091 & 1024) != 0 ? e.atMs : 0L, (4091 & 2048) != 0 ? e.id : 0);
        }
        return null;
    }

    /* JADX INFO: compiled from: EvidenceLedger.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J8\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u0018\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/EvidenceLedger$Companion;", "", "<init>", "()V", "STORE_CHARS", "", "EXCERPT_CHARS", "EXCERPT_CONTEXT", "HEAD_CHARS", "MIN_EXCERPT", "RECENT", "READ_CHARS", "OUTPUT_CHARS", "WS", "Lkotlin/text/Regex;", "norm", "", "s", "PLACE_SPLIT", "PLACE_NOISE", "", "placeNames", "", "where", "excerpt", "text", "hits", "context", "cap", "withHead", "", "clip", "kind", "Lcom/wangzan101/mika/core/screen/observation/ObsKind;", "t", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: EvidenceLedger.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ObsKind.values().length];
                try {
                    iArr[ObsKind.Read.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ObsKind.Reply.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ObsKind.UserSaid.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ObsKind.Attachment.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ObsKind.Output.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ObsKind.Fact.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String norm(String s) {
            return EvidenceLedger.WS.replace(s, "");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<String> placeNames(String where) {
            String lowerCase = where.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            List<String> listSplit = EvidenceLedger.PLACE_SPLIT.split(lowerCase, 0);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit) {
                String str = (String) obj;
                if (str.length() >= 3 && !EvidenceLedger.PLACE_NOISE.contains(str)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public static /* synthetic */ String excerpt$default(Companion companion, String str, Set set, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = Integer.MAX_VALUE;
            }
            int i4 = i2;
            if ((i3 & 16) != 0) {
                z = false;
            }
            return companion.excerpt(str, set, i, i4, z);
        }

        public final String excerpt(String text, Set<Integer> hits, int context, int cap, boolean withHead) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(hits, "hits");
            List<String> listLines = StringsKt.lines(text);
            List<String> list = listLines;
            IntRange indices = CollectionsKt.getIndices(list);
            ArrayList arrayList = new ArrayList();
            int length = 0;
            for (Integer num : indices) {
                int iIntValue = num.intValue();
                boolean z = length < 600;
                length += listLines.get(iIntValue).length() + 1;
                if (!z) {
                    break;
                }
                arrayList.add(num);
            }
            Set set = CollectionsKt.toSet(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = hits.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                CollectionsKt.addAll(arrayList2, new IntRange(iIntValue2 - context, iIntValue2 + context));
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                int iIntValue3 = ((Number) obj).intValue();
                if (iIntValue3 >= 0 && iIntValue3 < list.size()) {
                    arrayList3.add(obj);
                }
            }
            Set set2 = CollectionsKt.toSet(arrayList3);
            if (hits.isEmpty() || withHead) {
                set2 = SetsKt.plus(set, (Iterable) set2);
            }
            StringBuilder sb = new StringBuilder();
            Ref.IntRef intRef = new Ref.IntRef();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (!set2.contains(Integer.valueOf(i)) || cap <= 0) {
                    intRef.element++;
                } else {
                    excerpt$flush(intRef, sb);
                    String str = listLines.get(i);
                    if (str.length() <= cap) {
                        sb.append(str).append('\n');
                        cap -= str.length() + 1;
                    } else {
                        sb.append(StringsKt.take(str, cap)).append("[本行后面省略 " + (str.length() - cap) + " 字]\n");
                        cap = 0;
                    }
                }
            }
            excerpt$flush(intRef, sb);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.trimEnd((CharSequence) string).toString();
        }

        private static final void excerpt$flush(Ref.IntRef intRef, StringBuilder sb) {
            if (intRef.element > 0) {
                sb.append("[省略 " + intRef.element + " 行]\n");
                intRef.element = 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String clip(ObsKind kind, String t) {
            switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    return StringsKt.take(t, 6000);
                case 5:
                case 6:
                    if (t.length() <= 4000) {
                        return t;
                    }
                    return StringsKt.take(t, 3000) + "\n…(中间省略)…\n" + StringsKt.takeLast(t, 1000);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }
}
