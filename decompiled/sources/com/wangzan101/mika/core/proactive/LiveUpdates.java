package com.wangzan101.mika.core.proactive;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LiveUpdates.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0007\u0018\u0000 \u00142\u00020\u0001:\u0003\u0012\u0013\u0014B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LiveUpdates;", "", "capacity", "", "<init>", "(I)V", "tracks", "com/wangzan101/mika/core/proactive/LiveUpdates$tracks$1", "Lcom/wangzan101/mika/core/proactive/LiveUpdates$tracks$1;", "observe", "Lcom/wangzan101/mika/core/proactive/LiveUpdates$Verdict;", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "ended", "", "key", "", "clear", "Verdict", "Track", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LiveUpdates {
    public static final int LOUD_POSTS = 12;
    public static final long QUIET_MS = 300000;
    public static final int SILENT_POSTS = 4;
    public static final long WINDOW_MS = 60000;
    private final int capacity;
    private final LiveUpdates$tracks$1 tracks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> CONVERSATION_CATEGORIES = SetsKt.setOf((Object[]) new String[]{NotificationCompat.CATEGORY_MESSAGE, "email", NotificationCompat.CATEGORY_SOCIAL});

    /* JADX INFO: compiled from: LiveUpdates.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LiveUpdates$Verdict;", "", "<init>", "(Ljava/lang/String;I)V", "Normal", "BecameLive", "Live", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Verdict {
        Normal,
        BecameLive,
        Live;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Verdict> getEntries() {
            return $ENTRIES;
        }
    }

    public LiveUpdates() {
        this(0, 1, null);
    }

    public LiveUpdates(int i) {
        this.capacity = i;
        this.tracks = new LiveUpdates$tracks$1(this);
    }

    public /* synthetic */ LiveUpdates(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 200 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LiveUpdates.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LiveUpdates$Track;", "", "lastPostedAtMs", "", "posts", "Lkotlin/collections/ArrayDeque;", "liveUntilMs", "<init>", "(JLkotlin/collections/ArrayDeque;J)V", "getLastPostedAtMs", "()J", "setLastPostedAtMs", "(J)V", "getPosts", "()Lkotlin/collections/ArrayDeque;", "getLiveUntilMs", "setLiveUntilMs", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Track {
        private long lastPostedAtMs;
        private long liveUntilMs;
        private final ArrayDeque<Long> posts;

        public Track() {
            this(0L, null, 0L, 7, null);
        }

        public Track(long j, ArrayDeque<Long> posts, long j2) {
            Intrinsics.checkNotNullParameter(posts, "posts");
            this.lastPostedAtMs = j;
            this.posts = posts;
            this.liveUntilMs = j2;
        }

        public /* synthetic */ Track(long j, ArrayDeque arrayDeque, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? Long.MIN_VALUE : j, (i & 2) != 0 ? new ArrayDeque() : arrayDeque, (i & 4) != 0 ? Long.MIN_VALUE : j2);
        }

        public final long getLastPostedAtMs() {
            return this.lastPostedAtMs;
        }

        public final long getLiveUntilMs() {
            return this.liveUntilMs;
        }

        public final ArrayDeque<Long> getPosts() {
            return this.posts;
        }

        public final void setLastPostedAtMs(long j) {
            this.lastPostedAtMs = j;
        }

        public final void setLiveUntilMs(long j) {
            this.liveUntilMs = j;
        }
    }

    public final Verdict observe(NoticeRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (INSTANCE.conversation$core(record)) {
            return Verdict.Normal;
        }
        long postedAtMs = record.getPostedAtMs();
        LiveUpdates$tracks$1 liveUpdates$tracks$1 = this.tracks;
        String key = record.getKey();
        Track track = liveUpdates$tracks$1.get((Object) key);
        if (track == null) {
            track = new Track(0L, null, 0L, 7, null);
            liveUpdates$tracks$1.put(key, track);
        }
        Track track2 = track;
        if (postedAtMs < track2.getLastPostedAtMs() - 60000) {
            track2.getPosts().clear();
            track2.setLiveUntilMs(Long.MIN_VALUE);
            track2.setLastPostedAtMs(Long.MIN_VALUE);
        }
        boolean z = postedAtMs <= track2.getLiveUntilMs();
        if (postedAtMs != track2.getLastPostedAtMs()) {
            track2.setLastPostedAtMs(Math.max(track2.getLastPostedAtMs(), postedAtMs));
            track2.getPosts().addLast(Long.valueOf(postedAtMs));
            while (!track2.getPosts().isEmpty() && track2.getPosts().first().longValue() < postedAtMs - 60000) {
                track2.getPosts().removeFirst();
            }
            while (track2.getPosts().size() > 12) {
                track2.getPosts().removeFirst();
            }
        }
        if (z) {
            track2.setLiveUntilMs(Math.max(track2.getLiveUntilMs(), postedAtMs + 300000));
            return Verdict.Live;
        }
        if (track2.getPosts().size() >= (record.getSilent() ? 4 : 12)) {
            track2.setLiveUntilMs(postedAtMs + 300000);
            return Verdict.BecameLive;
        }
        return Verdict.Normal;
    }

    public final void ended(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.tracks.remove((Object) key);
    }

    public final void clear() {
        this.tracks.clear();
    }

    /* JADX INFO: compiled from: LiveUpdates.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/proactive/LiveUpdates$Companion;", "", "<init>", "()V", "WINDOW_MS", "", "SILENT_POSTS", "", "LOUD_POSTS", "QUIET_MS", "CONVERSATION_CATEGORIES", "", "", TaskService.EXTRA_CONVERSATION, "", "r", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "conversation$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean conversation$core(NoticeRecord r) {
            Intrinsics.checkNotNullParameter(r, "r");
            return r.getConversation() || !r.getMessages().isEmpty() || r.getGroup() != null || CollectionsKt.contains(LiveUpdates.CONVERSATION_CATEGORIES, r.getCategory());
        }
    }
}
