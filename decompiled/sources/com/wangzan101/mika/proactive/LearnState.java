package com.wangzan101.mika.proactive;

import androidx.core.app.NotificationCompat;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnTypes.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0015\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fHÆ\u0003Jh\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\r\u001a\u00020\u00052\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0005HÖ\u0001J\t\u0010,\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/proactive/LearnState;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/proactive/LearnStatus;", "buffered", "", "pending", "lastDistilledAtMs", "", "feed", "", "", "Lcom/wangzan101/mika/proactive/LearnFeed;", "journal", "journalApps", "", "<init>", "(Lcom/wangzan101/mika/proactive/LearnStatus;IILjava/lang/Long;Ljava/util/Map;ILjava/util/Set;)V", "getStatus", "()Lcom/wangzan101/mika/proactive/LearnStatus;", "getBuffered", "()I", "getPending", "getLastDistilledAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFeed", "()Ljava/util/Map;", "getJournal", "getJournalApps", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Lcom/wangzan101/mika/proactive/LearnStatus;IILjava/lang/Long;Ljava/util/Map;ILjava/util/Set;)Lcom/wangzan101/mika/proactive/LearnState;", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LearnState {
    public static final int $stable = 8;
    private final int buffered;
    private final Map<String, LearnFeed> feed;
    private final int journal;
    private final Set<String> journalApps;
    private final Long lastDistilledAtMs;
    private final int pending;
    private final LearnStatus status;

    public LearnState() {
        this(null, 0, 0, null, null, 0, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LearnState copy$default(LearnState learnState, LearnStatus learnStatus, int i, int i2, Long l, Map map, int i3, Set set, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            learnStatus = learnState.status;
        }
        if ((i4 & 2) != 0) {
            i = learnState.buffered;
        }
        int i5 = i;
        if ((i4 & 4) != 0) {
            i2 = learnState.pending;
        }
        int i6 = i2;
        if ((i4 & 8) != 0) {
            l = learnState.lastDistilledAtMs;
        }
        Long l2 = l;
        if ((i4 & 16) != 0) {
            map = learnState.feed;
        }
        Map map2 = map;
        if ((i4 & 32) != 0) {
            i3 = learnState.journal;
        }
        int i7 = i3;
        if ((i4 & 64) != 0) {
            set = learnState.journalApps;
        }
        return learnState.copy(learnStatus, i5, i6, l2, map2, i7, set);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LearnStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBuffered() {
        return this.buffered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPending() {
        return this.pending;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getLastDistilledAtMs() {
        return this.lastDistilledAtMs;
    }

    public final Map<String, LearnFeed> component5() {
        return this.feed;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getJournal() {
        return this.journal;
    }

    public final Set<String> component7() {
        return this.journalApps;
    }

    public final LearnState copy(LearnStatus status, int buffered, int pending, Long lastDistilledAtMs, Map<String, LearnFeed> feed, int journal, Set<String> journalApps) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(journalApps, "journalApps");
        return new LearnState(status, buffered, pending, lastDistilledAtMs, feed, journal, journalApps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnState)) {
            return false;
        }
        LearnState learnState = (LearnState) other;
        return this.status == learnState.status && this.buffered == learnState.buffered && this.pending == learnState.pending && Intrinsics.areEqual(this.lastDistilledAtMs, learnState.lastDistilledAtMs) && Intrinsics.areEqual(this.feed, learnState.feed) && this.journal == learnState.journal && Intrinsics.areEqual(this.journalApps, learnState.journalApps);
    }

    public int hashCode() {
        int iHashCode = ((((this.status.hashCode() * 31) + Integer.hashCode(this.buffered)) * 31) + Integer.hashCode(this.pending)) * 31;
        Long l = this.lastDistilledAtMs;
        return ((((((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + this.feed.hashCode()) * 31) + Integer.hashCode(this.journal)) * 31) + this.journalApps.hashCode();
    }

    public String toString() {
        return "LearnState(status=" + this.status + ", buffered=" + this.buffered + ", pending=" + this.pending + ", lastDistilledAtMs=" + this.lastDistilledAtMs + ", feed=" + this.feed + ", journal=" + this.journal + ", journalApps=" + this.journalApps + ")";
    }

    public LearnState(LearnStatus status, int i, int i2, Long l, Map<String, LearnFeed> feed, int i3, Set<String> journalApps) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(journalApps, "journalApps");
        this.status = status;
        this.buffered = i;
        this.pending = i2;
        this.lastDistilledAtMs = l;
        this.feed = feed;
        this.journal = i3;
        this.journalApps = journalApps;
    }

    public /* synthetic */ LearnState(LearnStatus learnStatus, int i, int i2, Long l, Map map, int i3, Set set, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? LearnStatus.Off : learnStatus, (i4 & 2) != 0 ? 0 : i, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? null : l, (i4 & 16) != 0 ? MapsKt.emptyMap() : map, (i4 & 32) == 0 ? i3 : 0, (i4 & 64) != 0 ? SetsKt.emptySet() : set);
    }

    public final LearnStatus getStatus() {
        return this.status;
    }

    public final int getBuffered() {
        return this.buffered;
    }

    public final int getPending() {
        return this.pending;
    }

    public final Long getLastDistilledAtMs() {
        return this.lastDistilledAtMs;
    }

    public final Map<String, LearnFeed> getFeed() {
        return this.feed;
    }

    public final int getJournal() {
        return this.journal;
    }

    public final Set<String> getJournalApps() {
        return this.journalApps;
    }
}
