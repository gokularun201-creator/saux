package com.wangzan101.mika.voice;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PartialStitch.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0003\b\u0001\u0018\u0000 &2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0013J'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/voice/PartialStitch;", "", "<init>", "()V", "value", "", "carried", "getCarried", "()Ljava/lang/String;", "tail", "getTail", "anchor", "", "lastStart", "", "lastDuration", "seen", "", "reset", "", "feed", "partial", "startMs", "durationMs", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "merge", HelperHandoff.KEY_NEXT, RootControl.KEY_START, "letters", "", "Lcom/wangzan101/mika/voice/PartialStitch$Letter;", "text", "midWord", "index", "latin", "c", "", "Letter", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PartialStitch {
    public static final int HOLD = 8;
    public static final int LOOK = 12;
    public static final int REACH = 12;
    public static final int RUN = 2;
    public static final int SLACK = 2;
    private int anchor;
    private long lastDuration;
    private long lastStart;
    private boolean seen;
    public static final int $stable = 8;
    private static final List<Integer> SHIFTS = CollectionsKt.sortedWith(new IntRange(-2, 2), new Comparator() { // from class: com.wangzan101.mika.voice.PartialStitch$special$$inlined$sortedBy$1
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(Math.abs(((Number) t).intValue())), Integer.valueOf(Math.abs(((Number) t2).intValue())));
        }
    });
    private String carried = "";
    private String tail = "";

    public final String getCarried() {
        return this.carried;
    }

    public final String getTail() {
        return this.tail;
    }

    public final void reset() {
        this.carried = "";
        this.tail = "";
        this.anchor = 0;
        this.lastStart = 0L;
        this.lastDuration = 0L;
        this.seen = false;
    }

    public final void feed(String partial, Long startMs, Long durationMs) {
        Intrinsics.checkNotNullParameter(partial, "partial");
        if (partial.length() == 0) {
            return;
        }
        long jLongValue = startMs != null ? startMs.longValue() : this.lastStart;
        if (!this.seen || (jLongValue <= this.lastStart && this.carried.length() <= 0)) {
            this.tail = partial;
            this.anchor = this.carried.length();
        } else {
            merge(partial, jLongValue);
        }
        this.seen = true;
        this.lastStart = jLongValue;
        this.lastDuration = durationMs != null ? durationMs.longValue() : this.lastDuration;
    }

    private final void merge(String next, long start) {
        int i;
        double size;
        List<Letter> list;
        String str = this.carried + this.tail;
        List<Letter> listLetters = letters(str);
        List<Letter> listLetters2 = letters(next);
        Iterator<Letter> it = listLetters.iterator();
        int size2 = 0;
        while (true) {
            if (!it.hasNext()) {
                size2 = -1;
                break;
            } else if (it.next().getIndex() >= this.anchor) {
                break;
            } else {
                size2++;
            }
        }
        if (size2 < 0) {
            size2 = listLetters.size();
        }
        long j = this.lastDuration - this.lastStart;
        if (j > 0) {
            i = size2;
            size = ((double) size2) + (((double) (listLetters.size() - size2)) * ((start - this.lastStart) / j));
        } else {
            i = size2;
            size = i;
        }
        int iMin = Math.min(12, listLetters2.size());
        int size3 = listLetters.size();
        double d = 0.0d;
        int i2 = i;
        int i3 = -1;
        int i4 = 0;
        while (i2 < size3) {
            int i5 = size3;
            int iMin2 = Math.min(iMin, listLetters.size() - i2);
            if (iMin2 < 2) {
                break;
            }
            int i6 = iMin;
            int i7 = 0;
            int i8 = 0;
            while (i7 < iMin2) {
                List<Letter> list2 = listLetters2;
                if (listLetters.get(i2 + i7).getChar() == listLetters2.get(i7).getChar()) {
                    i8++;
                }
                i7++;
                listLetters2 = list2;
            }
            List<Letter> list3 = listLetters2;
            if (i8 >= Math.min(3, iMin2) && i8 * 2 >= iMin2) {
                double dAbs = Math.abs(((double) i2) - size);
                if (i3 < 0 || i8 > i4 || (i8 == i4 && dAbs < d)) {
                    d = dAbs;
                    i4 = i8;
                    i3 = i2;
                }
            }
            i2++;
            size3 = i5;
            iMin = i6;
            listLetters2 = list3;
        }
        List<Letter> list4 = listLetters2;
        if (i3 < 0) {
            int iCoerceIn = RangesKt.coerceIn((int) Math.floor(size + 0.5d), i, listLetters.size());
            int index = iCoerceIn < listLetters.size() ? listLetters.get(iCoerceIn).getIndex() : str.length();
            String strSubstring = str.substring(0, index);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            this.carried = strSubstring;
            this.tail = next;
            this.anchor = index;
            return;
        }
        int index2 = listLetters.get(i3).getIndex();
        for (int i9 = 8; i9 < 20; i9++) {
            Iterator<Integer> it2 = SHIFTS.iterator();
            while (it2.hasNext()) {
                int iIntValue = i3 + i9 + it2.next().intValue();
                if (iIntValue >= i3 && iIntValue + 2 <= listLetters.size() && i9 + 2 <= list4.size()) {
                    Iterable iterableUntil = RangesKt.until(0, 2);
                    if ((iterableUntil instanceof Collection) && ((Collection) iterableUntil).isEmpty()) {
                        list = list4;
                        if (!midWord(str, listLetters.get(iIntValue).getIndex())) {
                            String strSubstring2 = str.substring(0, listLetters.get(iIntValue).getIndex());
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            this.carried = strSubstring2;
                            String strSubstring3 = next.substring(list.get(i9).getIndex());
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            this.tail = strSubstring3;
                            this.anchor = index2;
                            return;
                        }
                    } else {
                        Iterator it3 = iterableUntil.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                int iNextInt = ((IntIterator) it3).nextInt();
                                list = list4;
                                if (listLetters.get(iIntValue + iNextInt).getChar() == list.get(iNextInt + i9).getChar()) {
                                    list4 = list;
                                }
                            } else {
                                list = list4;
                                if (!midWord(str, listLetters.get(iIntValue).getIndex()) && !midWord(next, list.get(i9).getIndex())) {
                                    String strSubstring4 = str.substring(0, listLetters.get(iIntValue).getIndex());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                    this.carried = strSubstring4;
                                    String strSubstring5 = next.substring(list.get(i9).getIndex());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                                    this.tail = strSubstring5;
                                    this.anchor = index2;
                                    return;
                                }
                            }
                        }
                    }
                    list4 = list;
                }
            }
        }
        String strSubstring6 = str.substring(0, index2);
        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
        this.carried = strSubstring6;
        this.tail = next;
        this.anchor = index2;
    }

    /* JADX INFO: compiled from: PartialStitch.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/voice/PartialStitch$Letter;", "", "index", "", "char", "", "<init>", "(IC)V", "getIndex", "()I", "getChar", "()C", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Letter {
        private final char char;
        private final int index;

        public Letter(int i, char c) {
            this.index = i;
            this.char = c;
        }

        public final char getChar() {
            return this.char;
        }

        public final int getIndex() {
            return this.index;
        }
    }

    private final List<Letter> letters(String text) {
        Iterable<IndexedValue<Character>> iterableWithIndex = StringsKt.withIndex(text);
        ArrayList arrayList = new ArrayList();
        for (IndexedValue<Character> indexedValue : iterableWithIndex) {
            if (Character.isLetterOrDigit(indexedValue.getValue().charValue())) {
                arrayList.add(indexedValue);
            }
        }
        ArrayList<IndexedValue> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (IndexedValue indexedValue2 : arrayList2) {
            arrayList3.add(new Letter(indexedValue2.getIndex(), Character.toLowerCase(((Character) indexedValue2.getValue()).charValue())));
        }
        return arrayList3;
    }

    private final boolean midWord(String text, int index) {
        return index > 0 && latin(text.charAt(index)) && latin(text.charAt(index - 1));
    }

    private final boolean latin(char c) {
        return c < 128 && Character.isLetterOrDigit(c);
    }
}
