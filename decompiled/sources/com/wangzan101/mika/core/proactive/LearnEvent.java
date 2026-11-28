package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearnBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001@B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0002\u0010'J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J\u0098\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u00122\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006A"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnEvent;", "", "seq", "", "key", "", "packageName", "postedAtMs", TerminalActivity.EXTRA_TITLE, "text", "outcome", "Lcom/wangzan101/mika/core/proactive/LearnOutcome;", "state", "Lcom/wangzan101/mika/core/proactive/LearnEvent$State;", "topics", "", "sig", ProviderStore.USE_GROUP, "", "seenAtMs", "titleIsSpeaker", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/LearnOutcome;Lcom/wangzan101/mika/core/proactive/LearnEvent$State;Ljava/util/Set;JLjava/lang/Boolean;JZ)V", "getSeq", "()J", "getKey", "()Ljava/lang/String;", "getPackageName", "getPostedAtMs", "getTitle", "getText", "getOutcome", "()Lcom/wangzan101/mika/core/proactive/LearnOutcome;", "getState", "()Lcom/wangzan101/mika/core/proactive/LearnEvent$State;", "getTopics", "()Ljava/util/Set;", "getSig", "getGroup", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSeenAtMs", "getTitleIsSpeaker", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/proactive/LearnOutcome;Lcom/wangzan101/mika/core/proactive/LearnEvent$State;Ljava/util/Set;JLjava/lang/Boolean;JZ)Lcom/wangzan101/mika/core/proactive/LearnEvent;", "equals", "other", "hashCode", "", "toString", "State", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LearnEvent {
    private final Boolean group;
    private final String key;
    private final LearnOutcome outcome;
    private final String packageName;
    private final long postedAtMs;
    private final long seenAtMs;
    private final long seq;
    private final long sig;
    private final State state;
    private final String text;
    private final String title;
    private final boolean titleIsSpeaker;
    private final Set<String> topics;

    /* JADX INFO: compiled from: LearnBuffer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LearnEvent$State;", "", "<init>", "(Ljava/lang/String;I)V", "Pending", "Sending", "Done", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        Pending,
        Sending,
        Done;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSeq() {
        return this.seq;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getSig() {
        return this.sig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getSeenAtMs() {
        return this.seenAtMs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getTitleIsSpeaker() {
        return this.titleIsSpeaker;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPostedAtMs() {
        return this.postedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LearnOutcome getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final State getState() {
        return this.state;
    }

    public final Set<String> component9() {
        return this.topics;
    }

    public final LearnEvent copy(long seq, String key, String packageName, long postedAtMs, String title, String text, LearnOutcome outcome, State state, Set<String> topics, long sig, Boolean group, long seenAtMs, boolean titleIsSpeaker) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(topics, "topics");
        return new LearnEvent(seq, key, packageName, postedAtMs, title, text, outcome, state, topics, sig, group, seenAtMs, titleIsSpeaker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LearnEvent)) {
            return false;
        }
        LearnEvent learnEvent = (LearnEvent) other;
        return this.seq == learnEvent.seq && Intrinsics.areEqual(this.key, learnEvent.key) && Intrinsics.areEqual(this.packageName, learnEvent.packageName) && this.postedAtMs == learnEvent.postedAtMs && Intrinsics.areEqual(this.title, learnEvent.title) && Intrinsics.areEqual(this.text, learnEvent.text) && this.outcome == learnEvent.outcome && this.state == learnEvent.state && Intrinsics.areEqual(this.topics, learnEvent.topics) && this.sig == learnEvent.sig && Intrinsics.areEqual(this.group, learnEvent.group) && this.seenAtMs == learnEvent.seenAtMs && this.titleIsSpeaker == learnEvent.titleIsSpeaker;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Long.hashCode(this.seq) * 31) + this.key.hashCode()) * 31) + this.packageName.hashCode()) * 31) + Long.hashCode(this.postedAtMs)) * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.outcome.hashCode()) * 31) + this.state.hashCode()) * 31) + this.topics.hashCode()) * 31) + Long.hashCode(this.sig)) * 31;
        Boolean bool = this.group;
        return ((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Long.hashCode(this.seenAtMs)) * 31) + Boolean.hashCode(this.titleIsSpeaker);
    }

    public String toString() {
        return "LearnEvent(seq=" + this.seq + ", key=" + this.key + ", packageName=" + this.packageName + ", postedAtMs=" + this.postedAtMs + ", title=" + this.title + ", text=" + this.text + ", outcome=" + this.outcome + ", state=" + this.state + ", topics=" + this.topics + ", sig=" + this.sig + ", group=" + this.group + ", seenAtMs=" + this.seenAtMs + ", titleIsSpeaker=" + this.titleIsSpeaker + ")";
    }

    public LearnEvent(long j, String key, String packageName, long j2, String title, String text, LearnOutcome outcome, State state, Set<String> topics, long j3, Boolean bool, long j4, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.seq = j;
        this.key = key;
        this.packageName = packageName;
        this.postedAtMs = j2;
        this.title = title;
        this.text = text;
        this.outcome = outcome;
        this.state = state;
        this.topics = topics;
        this.sig = j3;
        this.group = bool;
        this.seenAtMs = j4;
        this.titleIsSpeaker = z;
    }

    public final long getSeq() {
        return this.seq;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final long getPostedAtMs() {
        return this.postedAtMs;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public /* synthetic */ LearnEvent(long j, String str, String str2, long j2, String str3, String str4, LearnOutcome learnOutcome, State state, Set set, long j3, Boolean bool, long j4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, j2, str3, str4, (i & 64) != 0 ? LearnOutcome.None : learnOutcome, (i & 128) != 0 ? State.Pending : state, (i & 256) != 0 ? SetsKt.emptySet() : set, (i & 512) != 0 ? 0L : j3, (i & 1024) != 0 ? null : bool, (i & 2048) != 0 ? j2 : j4, (i & 4096) != 0 ? false : z);
    }

    public final LearnOutcome getOutcome() {
        return this.outcome;
    }

    public final State getState() {
        return this.state;
    }

    public final Set<String> getTopics() {
        return this.topics;
    }

    public final long getSig() {
        return this.sig;
    }

    public final Boolean getGroup() {
        return this.group;
    }

    public final long getSeenAtMs() {
        return this.seenAtMs;
    }

    public final boolean getTitleIsSpeaker() {
        return this.titleIsSpeaker;
    }
}
