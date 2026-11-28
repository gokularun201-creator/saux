package com.wangzan101.mika.proactive;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.proactive.DigestLine;
import com.wangzan101.mika.core.proactive.SpanKind;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage;", "", "Topics", "Contacts", "Clear", "Day", "Span", "DayLine", "SpanLine", "Note", "Lcom/wangzan101/mika/proactive/KnowPage$Clear;", "Lcom/wangzan101/mika/proactive/KnowPage$Contacts;", "Lcom/wangzan101/mika/proactive/KnowPage$Day;", "Lcom/wangzan101/mika/proactive/KnowPage$DayLine;", "Lcom/wangzan101/mika/proactive/KnowPage$Note;", "Lcom/wangzan101/mika/proactive/KnowPage$Span;", "Lcom/wangzan101/mika/proactive/KnowPage$SpanLine;", "Lcom/wangzan101/mika/proactive/KnowPage$Topics;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface KnowPage {

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Topics;", "Lcom/wangzan101/mika/proactive/KnowPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Topics implements KnowPage {
        public static final int $stable = 0;
        public static final Topics INSTANCE = new Topics();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Topics)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1522736756;
        }

        public String toString() {
            return "Topics";
        }

        private Topics() {
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Contacts;", "Lcom/wangzan101/mika/proactive/KnowPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Contacts implements KnowPage {
        public static final int $stable = 0;
        public static final Contacts INSTANCE = new Contacts();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Contacts)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -844000861;
        }

        public String toString() {
            return "Contacts";
        }

        private Contacts() {
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Clear;", "Lcom/wangzan101/mika/proactive/KnowPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Clear implements KnowPage {
        public static final int $stable = 0;
        public static final Clear INSTANCE = new Clear();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Clear)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1906342147;
        }

        public String toString() {
            return "Clear";
        }

        private Clear() {
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Day;", "Lcom/wangzan101/mika/proactive/KnowPage;", "day", "", "<init>", "(J)V", "getDay", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Day implements KnowPage {
        public static final int $stable = 0;
        private final long day;

        public static /* synthetic */ Day copy$default(Day day, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = day.day;
            }
            return day.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDay() {
            return this.day;
        }

        public final Day copy(long day) {
            return new Day(day);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Day) && this.day == ((Day) other).day;
        }

        public int hashCode() {
            return Long.hashCode(this.day);
        }

        public String toString() {
            return "Day(day=" + this.day + ")";
        }

        public Day(long j) {
            this.day = j;
        }

        public final long getDay() {
            return this.day;
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Span;", "Lcom/wangzan101/mika/proactive/KnowPage;", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", RootControl.KEY_START, "", "<init>", "(Lcom/wangzan101/mika/core/proactive/SpanKind;J)V", "getKind", "()Lcom/wangzan101/mika/core/proactive/SpanKind;", "getStart", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Span implements KnowPage {
        public static final int $stable = 0;
        private final SpanKind kind;
        private final long start;

        public static /* synthetic */ Span copy$default(Span span, SpanKind spanKind, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                spanKind = span.kind;
            }
            if ((i & 2) != 0) {
                j = span.start;
            }
            return span.copy(spanKind, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpanKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getStart() {
            return this.start;
        }

        public final Span copy(SpanKind kind, long start) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new Span(kind, start);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Span)) {
                return false;
            }
            Span span = (Span) other;
            return this.kind == span.kind && this.start == span.start;
        }

        public int hashCode() {
            return (this.kind.hashCode() * 31) + Long.hashCode(this.start);
        }

        public String toString() {
            return "Span(kind=" + this.kind + ", start=" + this.start + ")";
        }

        public Span(SpanKind kind, long j) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.start = j;
        }

        public final SpanKind getKind() {
            return this.kind;
        }

        public final long getStart() {
            return this.start;
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$DayLine;", "Lcom/wangzan101/mika/proactive/KnowPage;", "day", "", "line", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "<init>", "(JLcom/wangzan101/mika/core/proactive/DigestLine;)V", "getDay", "()J", "getLine", "()Lcom/wangzan101/mika/core/proactive/DigestLine;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DayLine implements KnowPage {
        public static final int $stable = 8;
        private final long day;
        private final DigestLine line;

        public static /* synthetic */ DayLine copy$default(DayLine dayLine, long j, DigestLine digestLine, int i, Object obj) {
            if ((i & 1) != 0) {
                j = dayLine.day;
            }
            if ((i & 2) != 0) {
                digestLine = dayLine.line;
            }
            return dayLine.copy(j, digestLine);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getDay() {
            return this.day;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DigestLine getLine() {
            return this.line;
        }

        public final DayLine copy(long day, DigestLine line) {
            Intrinsics.checkNotNullParameter(line, "line");
            return new DayLine(day, line);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayLine)) {
                return false;
            }
            DayLine dayLine = (DayLine) other;
            return this.day == dayLine.day && Intrinsics.areEqual(this.line, dayLine.line);
        }

        public int hashCode() {
            return (Long.hashCode(this.day) * 31) + this.line.hashCode();
        }

        public String toString() {
            return "DayLine(day=" + this.day + ", line=" + this.line + ")";
        }

        public DayLine(long j, DigestLine line) {
            Intrinsics.checkNotNullParameter(line, "line");
            this.day = j;
            this.line = line;
        }

        public final long getDay() {
            return this.day;
        }

        public final DigestLine getLine() {
            return this.line;
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$SpanLine;", "Lcom/wangzan101/mika/proactive/KnowPage;", "kind", "Lcom/wangzan101/mika/core/proactive/SpanKind;", RootControl.KEY_START, "", "line", "Lcom/wangzan101/mika/core/proactive/DigestLine;", "<init>", "(Lcom/wangzan101/mika/core/proactive/SpanKind;JLcom/wangzan101/mika/core/proactive/DigestLine;)V", "getKind", "()Lcom/wangzan101/mika/core/proactive/SpanKind;", "getStart", "()J", "getLine", "()Lcom/wangzan101/mika/core/proactive/DigestLine;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SpanLine implements KnowPage {
        public static final int $stable = 8;
        private final SpanKind kind;
        private final DigestLine line;
        private final long start;

        public static /* synthetic */ SpanLine copy$default(SpanLine spanLine, SpanKind spanKind, long j, DigestLine digestLine, int i, Object obj) {
            if ((i & 1) != 0) {
                spanKind = spanLine.kind;
            }
            if ((i & 2) != 0) {
                j = spanLine.start;
            }
            if ((i & 4) != 0) {
                digestLine = spanLine.line;
            }
            return spanLine.copy(spanKind, j, digestLine);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpanKind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DigestLine getLine() {
            return this.line;
        }

        public final SpanLine copy(SpanKind kind, long start, DigestLine line) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(line, "line");
            return new SpanLine(kind, start, line);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpanLine)) {
                return false;
            }
            SpanLine spanLine = (SpanLine) other;
            return this.kind == spanLine.kind && this.start == spanLine.start && Intrinsics.areEqual(this.line, spanLine.line);
        }

        public int hashCode() {
            return (((this.kind.hashCode() * 31) + Long.hashCode(this.start)) * 31) + this.line.hashCode();
        }

        public String toString() {
            return "SpanLine(kind=" + this.kind + ", start=" + this.start + ", line=" + this.line + ")";
        }

        public SpanLine(SpanKind kind, long j, DigestLine line) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(line, "line");
            this.kind = kind;
            this.start = j;
            this.line = line;
        }

        public final SpanKind getKind() {
            return this.kind;
        }

        public final DigestLine getLine() {
            return this.line;
        }

        public final long getStart() {
            return this.start;
        }
    }

    /* JADX INFO: compiled from: ProactiveLearnScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/proactive/KnowPage$Note;", "Lcom/wangzan101/mika/proactive/KnowPage;", "id", "", "<init>", "(Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Note implements KnowPage {
        public static final int $stable = 0;
        private final String id;

        public static /* synthetic */ Note copy$default(Note note, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = note.id;
            }
            return note.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final Note copy(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Note(id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Note) && Intrinsics.areEqual(this.id, ((Note) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        public String toString() {
            return "Note(id=" + this.id + ")";
        }

        public Note(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.id = id;
        }

        public final String getId() {
            return this.id;
        }
    }
}
