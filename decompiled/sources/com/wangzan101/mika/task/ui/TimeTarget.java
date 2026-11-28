package com.wangzan101.mika.task.ui;

import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlanEditorDialog.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/ui/TimeTarget;", "", "FirstRun", "Clock", "Lcom/wangzan101/mika/task/ui/TimeTarget$Clock;", "Lcom/wangzan101/mika/task/ui/TimeTarget$FirstRun;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
interface TimeTarget {

    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/task/ui/TimeTarget$FirstRun;", "Lcom/wangzan101/mika/task/ui/TimeTarget;", "date", "Ljava/time/LocalDate;", "<init>", "(Ljava/time/LocalDate;)V", "getDate", "()Ljava/time/LocalDate;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FirstRun implements TimeTarget {
        public static final int $stable = 8;
        private final LocalDate date;

        public static /* synthetic */ FirstRun copy$default(FirstRun firstRun, LocalDate localDate, int i, Object obj) {
            if ((i & 1) != 0) {
                localDate = firstRun.date;
            }
            return firstRun.copy(localDate);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LocalDate getDate() {
            return this.date;
        }

        public final FirstRun copy(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new FirstRun(date);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FirstRun) && Intrinsics.areEqual(this.date, ((FirstRun) other).date);
        }

        public int hashCode() {
            return this.date.hashCode();
        }

        public String toString() {
            return "FirstRun(date=" + this.date + ")";
        }

        public FirstRun(LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
            this.date = date;
        }

        public final LocalDate getDate() {
            return this.date;
        }
    }

    /* JADX INFO: compiled from: PlanEditorDialog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/task/ui/TimeTarget$Clock;", "Lcom/wangzan101/mika/task/ui/TimeTarget;", "index", "", "<init>", "(Ljava/lang/Integer;)V", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/wangzan101/mika/task/ui/TimeTarget$Clock;", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Clock implements TimeTarget {
        public static final int $stable = 0;
        private final Integer index;

        public static /* synthetic */ Clock copy$default(Clock clock, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                num = clock.index;
            }
            return clock.copy(num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getIndex() {
            return this.index;
        }

        public final Clock copy(Integer index) {
            return new Clock(index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Clock) && Intrinsics.areEqual(this.index, ((Clock) other).index);
        }

        public int hashCode() {
            Integer num = this.index;
            if (num == null) {
                return 0;
            }
            return num.hashCode();
        }

        public String toString() {
            return "Clock(index=" + this.index + ")";
        }

        public Clock(Integer num) {
            this.index = num;
        }

        public final Integer getIndex() {
            return this.index;
        }
    }
}
