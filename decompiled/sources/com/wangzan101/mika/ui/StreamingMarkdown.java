package com.wangzan101.mika.ui;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: StreamingMarkdown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/ui/StreamingMarkdown;", "", "<init>", "()V", "unfinishedLink", "Lkotlin/text/Regex;", "unfinishedLabel", "fenceLine", "preview", "", "markdown", "insideFence", "", TaskService.EXTRA_SOURCE, "softenPendingTable", "cells", "", "line", "completeDivider", "columns", "", "runLength", RootControl.KEY_START, "c", "", "closeInline", "Open", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StreamingMarkdown {
    public static final StreamingMarkdown INSTANCE = new StreamingMarkdown();
    private static final Regex unfinishedLink = new Regex("!?\\[([^\\]\\n]*)\\]\\([^\\)\\n]*$");
    private static final Regex unfinishedLabel = new Regex("!?\\[([^\\]\\n]*)$");
    private static final Regex fenceLine = new Regex("^ {0,3}(`{3,}|~{3,})(.*)$");
    public static final int $stable = 8;

    /* JADX INFO: compiled from: StreamingMarkdown.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/ui/StreamingMarkdown$Open;", "", "marker", "", "index", "", "<init>", "(Ljava/lang/String;I)V", "getMarker", "()Ljava/lang/String;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Open {
        private final int index;
        private final String marker;

        public static /* synthetic */ Open copy$default(Open open, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = open.marker;
            }
            if ((i2 & 2) != 0) {
                i = open.index;
            }
            return open.copy(str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMarker() {
            return this.marker;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final Open copy(String marker, int index) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            return new Open(marker, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Open)) {
                return false;
            }
            Open open = (Open) other;
            return Intrinsics.areEqual(this.marker, open.marker) && this.index == open.index;
        }

        public int hashCode() {
            return (this.marker.hashCode() * 31) + Integer.hashCode(this.index);
        }

        public String toString() {
            return "Open(marker=" + this.marker + ", index=" + this.index + ")";
        }

        public Open(String marker, int i) {
            Intrinsics.checkNotNullParameter(marker, "marker");
            this.marker = marker;
            this.index = i;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getMarker() {
            return this.marker;
        }
    }

    private StreamingMarkdown() {
    }

    public final String preview(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        String str = markdown;
        if (str.length() == 0 || insideFence(markdown)) {
            return markdown;
        }
        MatchResult matchResultFind$default = Regex.find$default(unfinishedLink, str, 0, 2, null);
        if (matchResultFind$default == null) {
            matchResultFind$default = Regex.find$default(unfinishedLabel, str, 0, 2, null);
        }
        if (matchResultFind$default != null) {
            markdown = StringsKt.replaceRange((CharSequence) str, matchResultFind$default.getRange(), (CharSequence) matchResultFind$default.getGroupValues().get(1)).toString();
        }
        return closeInline(softenPendingTable(markdown));
    }

    private final boolean insideFence(String source) {
        String str;
        Iterator<String> it = StringsKt.lineSequence(source).iterator();
        loop0: while (true) {
            str = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                MatchResult matchResultMatchEntire = fenceLine.matchEntire(it.next());
                if (matchResultMatchEntire != null) {
                    String str2 = matchResultMatchEntire.getGroupValues().get(1);
                    if (str == null) {
                        str = str2;
                    } else if (StringsKt.first(str2) != StringsKt.first(str) || str2.length() < str.length() || !StringsKt.isBlank(matchResultMatchEntire.getGroupValues().get(2))) {
                    }
                }
            }
        }
        return str != null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0106  */
    private final String softenPendingTable(String source) {
        List mutableList = CollectionsKt.toMutableList((Collection) StringsKt.split$default((CharSequence) source, new char[]{'\n'}, false, 0, 6, (Object) null));
        if (mutableList.size() >= 2) {
            List<Pair> listZipWithNext = CollectionsKt.zipWithNext(mutableList);
            if (!(listZipWithNext instanceof Collection) || !listZipWithNext.isEmpty()) {
                for (Pair pair : listZipWithNext) {
                    String str = (String) pair.component1();
                    String str2 = (String) pair.component2();
                    if (StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) str).toString(), '|', false, 2, (Object) null)) {
                        StreamingMarkdown streamingMarkdown = INSTANCE;
                        if (streamingMarkdown.completeDivider(str2, streamingMarkdown.cells(str).size())) {
                            return source;
                        }
                    }
                }
            }
        }
        int lastIndex = CollectionsKt.getLastIndex(mutableList);
        String str3 = (String) mutableList.get(lastIndex);
        if (lastIndex > 0) {
            String string = StringsKt.trim((CharSequence) str3).toString();
            int i = 0;
            while (true) {
                if (i >= string.length()) {
                    int i2 = lastIndex - 1;
                    if (StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) mutableList.get(i2)).toString(), '|', false, 2, (Object) null)) {
                        mutableList.set(i2, CollectionsKt.joinToString$default(cells((String) mutableList.get(i2)), " · ", null, null, 0, null, null, 62, null));
                        mutableList.set(lastIndex, "");
                    }
                } else {
                    if (!StringsKt.contains$default((CharSequence) "|:- ", string.charAt(i), false, 2, (Object) null)) {
                        break;
                    }
                    i++;
                }
            }
            if (StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) str3).toString(), '|', false, 2, (Object) null)) {
                mutableList.set(lastIndex, CollectionsKt.joinToString$default(cells(str3), " · ", null, null, 0, null, null, 62, null));
            }
        } else if (StringsKt.startsWith$default((CharSequence) StringsKt.trimStart((CharSequence) str3).toString(), '|', false, 2, (Object) null)) {
            mutableList.set(lastIndex, CollectionsKt.joinToString$default(cells(str3), " · ", null, null, 0, null, null, 62, null));
        }
        return CollectionsKt.joinToString$default(mutableList, StringUtils.LF, null, null, 0, null, null, 62, null);
    }

    private final List<String> cells(String line) {
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim(StringsKt.trim((CharSequence) line).toString(), '|'), new char[]{'|'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it.next()).toString());
        }
        return arrayList;
    }

    private final boolean completeDivider(String line, int columns) {
        if (columns > 0) {
            List<String> listCells = cells(line);
            if (listCells.size() == columns) {
                List<String> list = listCells;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (!new Regex(":?-+:?").matches((String) it.next())) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    private final int runLength(String source, int start, char c) {
        int i = start;
        while (i < source.length() && source.charAt(i) == c) {
            i++;
        }
        return i - start;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    private final String closeInline(String source) {
        char cCharAt;
        String strRepeat;
        int length;
        String str;
        Character orNull;
        int iIndexOf$default;
        this = this;
        String strDropLast = source;
        ArrayList arrayList = new ArrayList();
        String str2 = null;
        boolean z = false;
        int i = 1;
        String str3 = null;
        String str4 = null;
        int iCoerceAtMost = 0;
        loop0: while (true) {
            ?? r6 = i;
            while (true) {
                if (iCoerceAtMost >= source.length()) {
                    break loop0;
                }
                int i2 = 2;
                if (r6 != 0) {
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strDropLast, '\n', iCoerceAtMost, false, 4, (Object) null);
                    if (iIndexOf$default2 < 0) {
                        iIndexOf$default2 = source.length();
                    }
                    Regex regex = fenceLine;
                    String strSubstring = strDropLast.substring(iCoerceAtMost, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    MatchResult matchResultMatchEntire = regex.matchEntire(strSubstring);
                    if (matchResultMatchEntire != null) {
                        String str5 = matchResultMatchEntire.getGroupValues().get(i);
                        if (str3 == null) {
                            str3 = str5;
                        } else if (StringsKt.first(str5) == StringsKt.first(str3) && str5.length() >= str3.length() && StringsKt.isBlank(matchResultMatchEntire.getGroupValues().get(2))) {
                            str3 = str2;
                        }
                        iCoerceAtMost = iIndexOf$default2;
                        break;
                    }
                    cCharAt = strDropLast.charAt(iCoerceAtMost);
                    if (cCharAt == '\n') {
                        iCoerceAtMost++;
                        break;
                        break;
                    }
                    if (str3 != null) {
                        iCoerceAtMost++;
                    } else if (cCharAt == '\\') {
                        iCoerceAtMost = RangesKt.coerceAtMost(iCoerceAtMost + 2, source.length());
                    } else if (cCharAt != ']') {
                        if (cCharAt == '`') {
                            int iRunLength = this.runLength(strDropLast, iCoerceAtMost, '`');
                            strRepeat = StringsKt.repeat("`", iRunLength);
                            if (Intrinsics.areEqual(str4, strRepeat)) {
                                arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                                str4 = str2;
                            } else if (str4 == null) {
                                arrayList.add(new Open(strRepeat, iCoerceAtMost));
                                str4 = strRepeat;
                            }
                            iCoerceAtMost += iRunLength;
                        } else {
                            if (str4 == null) {
                                iCoerceAtMost++;
                                str2 = null;
                                z = false;
                                i = 1;
                            } else {
                                iCoerceAtMost++;
                                str2 = null;
                                z = false;
                                i = 1;
                            }
                            r6 = 0;
                        }
                    } else if (cCharAt == '`') {
                        int iRunLength2 = this.runLength(strDropLast, iCoerceAtMost, '`');
                        strRepeat = StringsKt.repeat("`", iRunLength2);
                        if (Intrinsics.areEqual(str4, strRepeat)) {
                            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                            str4 = str2;
                        } else if (str4 == null) {
                            arrayList.add(new Open(strRepeat, iCoerceAtMost));
                            str4 = strRepeat;
                        }
                        iCoerceAtMost += iRunLength2;
                    } else {
                        if (str4 == null) {
                            iCoerceAtMost++;
                            str2 = null;
                            z = false;
                            i = 1;
                        } else {
                            iCoerceAtMost++;
                            str2 = null;
                            z = false;
                            i = 1;
                        }
                        r6 = 0;
                    }
                    r6 = z;
                } else {
                    cCharAt = strDropLast.charAt(iCoerceAtMost);
                    if (cCharAt == '\n') {
                        iCoerceAtMost++;
                        break;
                    }
                    if (str3 != null) {
                        iCoerceAtMost++;
                    } else if (cCharAt == '\\') {
                        iCoerceAtMost = RangesKt.coerceAtMost(iCoerceAtMost + 2, source.length());
                    } else if (cCharAt != ']' && (orNull = StringsKt.getOrNull((str = strDropLast), iCoerceAtMost + 1)) != null && orNull.charValue() == '(' && (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ')', iCoerceAtMost + 2, false, 4, (Object) null)) >= 0) {
                        iCoerceAtMost = iIndexOf$default + 1;
                    } else if (cCharAt == '`') {
                        int iRunLength3 = this.runLength(strDropLast, iCoerceAtMost, '`');
                        strRepeat = StringsKt.repeat("`", iRunLength3);
                        if (Intrinsics.areEqual(str4, strRepeat)) {
                            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                            str4 = str2;
                        } else if (str4 == null) {
                            arrayList.add(new Open(strRepeat, iCoerceAtMost));
                            str4 = strRepeat;
                        }
                        iCoerceAtMost += iRunLength3;
                    } else {
                        if (str4 == null || !StringsKt.contains$default("*_~", cCharAt, z, 2, str2)) {
                            iCoerceAtMost++;
                            str2 = null;
                            z = false;
                            i = 1;
                        } else {
                            int iRunLength4 = this.runLength(strDropLast, iCoerceAtMost, cCharAt);
                            String str6 = strDropLast;
                            Character orNull2 = StringsKt.getOrNull(str6, iCoerceAtMost - 1);
                            int i3 = iCoerceAtMost + iRunLength4;
                            Character orNull3 = StringsKt.getOrNull(str6, i3);
                            ?? r11 = (orNull2 == null || CharsKt.isWhitespace(orNull2.charValue())) ? z : i;
                            ?? r8 = ((orNull3 == null || !CharsKt.isWhitespace(orNull3.charValue())) && (orNull2 == null || CharsKt.isWhitespace(orNull2.charValue()) || StringsKt.contains$default("([{>.,:;!?", orNull2.charValue(), z, 2, str2))) ? i : z;
                            ?? r9 = z;
                            while (iRunLength4 > 0) {
                                Open open = (Open) CollectionsKt.lastOrNull((List) arrayList);
                                if (r11 == 0 || open == null || StringsKt.first(open.getMarker()) != cCharAt || open.getMarker().length() > iRunLength4) {
                                    length = iRunLength4 >= i2 ? i2 : i;
                                    if (r8 != 0 && (cCharAt != '~' || length != i)) {
                                        arrayList.add(new Open(StringsKt.repeat(String.valueOf(cCharAt), length), iCoerceAtMost + r9));
                                    }
                                } else {
                                    arrayList.remove(CollectionsKt.getLastIndex(arrayList));
                                    length = open.getMarker().length();
                                }
                                iRunLength4 -= length;
                                int i4 = r9 + length;
                                str2 = null;
                                i = 1;
                                i2 = 2;
                                r9 = i4;
                            }
                            iCoerceAtMost = i3;
                            z = false;
                        }
                        r6 = 0;
                    }
                    r6 = z;
                }
            }
        }
        for (Open open2 : CollectionsKt.asReversedMutable(arrayList)) {
            strDropLast = open2.getIndex() + open2.getMarker().length() == strDropLast.length() ? StringsKt.dropLast(strDropLast, open2.getMarker().length()) : strDropLast + open2.getMarker();
        }
        return strDropLast;
    }
}
