package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: NoticeDedup.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0007\u0018\u0000 \u00162\u00020\u0001:\u0003\u0014\u0015\u0016B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDedup;", "", "capacity", "", "<init>", "(I)V", "seen", "com/wangzan101/mika/core/proactive/NoticeDedup$seen$1", "Lcom/wangzan101/mika/core/proactive/NoticeDedup$seen$1;", "accept", "", "record", "Lcom/wangzan101/mika/core/proactive/NoticeRecord;", "admit", "Lcom/wangzan101/mika/core/proactive/NoticeDedup$Admitted;", "clear", "", "size", "encode", "", "Seen", "Admitted", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NoticeDedup {
    public static final long CLOCK_SKEW_MS = 120000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DEFAULT_CAPACITY = 500;
    public static final int FORMAT = 2;
    private static final String HEX = "0123456789abcdef";
    public static final int ID_HEX = 16;
    private final int capacity;
    private final NoticeDedup$seen$1 seen;

    public NoticeDedup() {
        this(0, 1, null);
    }

    public NoticeDedup(int i) {
        this.capacity = i;
        this.seen = new NoticeDedup$seen$1(this);
    }

    public /* synthetic */ NoticeDedup(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 500 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: NoticeDedup.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDedup$Seen;", "", "postedAtMs", "", "lastMessageAtMs", "sigs", "", "<init>", "(JJLjava/util/Set;)V", "getPostedAtMs", "()J", "getLastMessageAtMs", "getSigs", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Seen {
        private final long lastMessageAtMs;
        private final long postedAtMs;
        private final Set<Long> sigs;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Seen copy$default(Seen seen, long j, long j2, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                j = seen.postedAtMs;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = seen.lastMessageAtMs;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                set = seen.sigs;
            }
            return seen.copy(j3, j4, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getPostedAtMs() {
            return this.postedAtMs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLastMessageAtMs() {
            return this.lastMessageAtMs;
        }

        public final Set<Long> component3() {
            return this.sigs;
        }

        public final Seen copy(long postedAtMs, long lastMessageAtMs, Set<Long> sigs) {
            return new Seen(postedAtMs, lastMessageAtMs, sigs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Seen)) {
                return false;
            }
            Seen seen = (Seen) other;
            return this.postedAtMs == seen.postedAtMs && this.lastMessageAtMs == seen.lastMessageAtMs && Intrinsics.areEqual(this.sigs, seen.sigs);
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.postedAtMs) * 31) + Long.hashCode(this.lastMessageAtMs)) * 31;
            Set<Long> set = this.sigs;
            return iHashCode + (set == null ? 0 : set.hashCode());
        }

        public String toString() {
            return "Seen(postedAtMs=" + this.postedAtMs + ", lastMessageAtMs=" + this.lastMessageAtMs + ", sigs=" + this.sigs + ")";
        }

        public Seen(long j, long j2, Set<Long> set) {
            this.postedAtMs = j;
            this.lastMessageAtMs = j2;
            this.sigs = set;
        }

        public /* synthetic */ Seen(long j, long j2, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, j2, (i & 4) != 0 ? null : set);
        }

        public final long getLastMessageAtMs() {
            return this.lastMessageAtMs;
        }

        public final long getPostedAtMs() {
            return this.postedAtMs;
        }

        public final Set<Long> getSigs() {
            return this.sigs;
        }
    }

    /* JADX INFO: compiled from: NoticeDedup.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDedup$Admitted;", "", "newMessages", "", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "<init>", "(Ljava/util/List;)V", "getNewMessages", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Admitted {
        private final List<NoticeMessage> newMessages;

        public Admitted(List<NoticeMessage> newMessages) {
            Intrinsics.checkNotNullParameter(newMessages, "newMessages");
            this.newMessages = newMessages;
        }

        public final List<NoticeMessage> getNewMessages() {
            return this.newMessages;
        }
    }

    public final boolean accept(NoticeRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        return admit(record) != null;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:55:0x0133 A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0174 A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5 A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b5 A[Catch: all -> 0x0224, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d4 A[Catch: all -> 0x0224, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0022, B:10:0x0030, B:17:0x0053, B:19:0x005a, B:20:0x0071, B:22:0x0077, B:23:0x0089, B:25:0x008d, B:28:0x0095, B:52:0x011c, B:53:0x012d, B:55:0x0133, B:57:0x014a, B:58:0x014e, B:67:0x018c, B:69:0x0190, B:74:0x019d, B:76:0x01a5, B:80:0x01b5, B:82:0x01c0, B:84:0x01d4, B:77:0x01aa, B:61:0x015e, B:62:0x016e, B:64:0x0174, B:31:0x009f, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:37:0x00c2, B:39:0x00d0, B:41:0x00d5, B:42:0x00d9, B:43:0x00ea, B:45:0x00f0, B:47:0x0109, B:49:0x0111, B:51:0x0117, B:90:0x01df, B:96:0x01f1, B:98:0x01fd, B:101:0x0207, B:103:0x020e, B:105:0x0217), top: B:113:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    public final synchronized Admitted admit(NoticeRecord record) {
        long jLongValue;
        long j;
        ArrayList messages;
        ArrayList arrayList;
        Iterator it;
        Long lValueOf;
        Long lValueOf2;
        Long l;
        boolean z;
        long postedAtMs;
        long jLongValue2;
        Admitted admitted;
        Intrinsics.checkNotNullParameter(record, "record");
        Companion companion = INSTANCE;
        String strIdOf = companion.idOf(record.getKey());
        Seen seen = (Seen) this.seen.get((Object) strIdOf);
        if (record.getConversation() && !record.getMessages().isEmpty()) {
            if (seen != null) {
                Long lValueOf3 = Long.valueOf(seen.getLastMessageAtMs());
                long jLongValue3 = lValueOf3.longValue();
                if (!companion.trusted(jLongValue3, record.getPostedAtMs()) && jLongValue3 >= 1) {
                    lValueOf3 = null;
                }
                if (lValueOf3 != null) {
                    jLongValue = lValueOf3.longValue();
                } else {
                    jLongValue = Long.MIN_VALUE;
                }
            } else {
                jLongValue = Long.MIN_VALUE;
            }
            List<NoticeMessage> messages2 = record.getMessages();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(messages2, 10));
            Iterator<T> it2 = messages2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(companion.fingerprint((NoticeMessage) it2.next())));
            }
            ArrayList arrayList3 = arrayList2;
            Set<Long> sigs = seen != null ? seen.getSigs() : null;
            if (seen == null) {
                messages = record.getMessages();
            } else {
                if (sigs != null) {
                    List<NoticeMessage> messages3 = record.getMessages();
                    ArrayList arrayList4 = new ArrayList();
                    int i = 0;
                    for (Object obj : messages3) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        if (!sigs.contains(arrayList3.get(i))) {
                            arrayList4.add(obj);
                        }
                        i = i2;
                    }
                    messages = arrayList4;
                } else {
                    List<NoticeMessage> messages4 = record.getMessages();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj2 : messages4) {
                        NoticeMessage noticeMessage = (NoticeMessage) obj2;
                        long j2 = jLongValue;
                        if (INSTANCE.trusted(noticeMessage.getAtMs(), record.getPostedAtMs()) && noticeMessage.getAtMs() > j2) {
                            arrayList5.add(obj2);
                        }
                        jLongValue = j2;
                    }
                    j = jLongValue;
                    messages = arrayList5;
                }
                List<NoticeMessage> messages5 = record.getMessages();
                arrayList = new ArrayList();
                for (Object obj3 : messages5) {
                    if (INSTANCE.trusted(((NoticeMessage) obj3).getAtMs(), record.getPostedAtMs())) {
                        arrayList.add(obj3);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((NoticeMessage) it.next()).getAtMs());
                    while (it.hasNext()) {
                        lValueOf2 = Long.valueOf(((NoticeMessage) it.next()).getAtMs());
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                l = lValueOf;
                if (seen == null && messages.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                NoticeDedup$seen$1 noticeDedup$seen$1 = this.seen;
                if (z) {
                    postedAtMs = record.getPostedAtMs();
                } else {
                    Intrinsics.checkNotNull(seen);
                    postedAtMs = seen.getPostedAtMs();
                }
                long j3 = postedAtMs;
                if (l != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = Long.MIN_VALUE;
                }
                noticeDedup$seen$1.put(strIdOf, new Seen(j3, Math.max(jLongValue2, j), CollectionsKt.toSet(arrayList3)));
                if (z) {
                    admitted = new Admitted(messages);
                } else {
                    admitted = null;
                }
                return admitted;
            }
            j = jLongValue;
            List<NoticeMessage> messages6 = record.getMessages();
            arrayList = new ArrayList();
            while (r5.hasNext()) {
                if (INSTANCE.trusted(((NoticeMessage) obj3).getAtMs(), record.getPostedAtMs())) {
                    arrayList.add(obj3);
                }
            }
            it = arrayList.iterator();
            if (it.hasNext()) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(((NoticeMessage) it.next()).getAtMs());
                while (it.hasNext()) {
                    lValueOf2 = Long.valueOf(((NoticeMessage) it.next()).getAtMs());
                    if (lValueOf.compareTo(lValueOf2) < 0) {
                        lValueOf = lValueOf2;
                    }
                }
            }
            l = lValueOf;
            if (seen == null) {
                z = true;
            } else {
                z = true;
            }
            NoticeDedup$seen$1 noticeDedup$seen$2 = this.seen;
            if (z) {
                postedAtMs = record.getPostedAtMs();
            } else {
                Intrinsics.checkNotNull(seen);
                postedAtMs = seen.getPostedAtMs();
            }
            long j4 = postedAtMs;
            if (l != null) {
                jLongValue2 = l.longValue();
            } else {
                jLongValue2 = Long.MIN_VALUE;
            }
            noticeDedup$seen$2.put(strIdOf, new Seen(j4, Math.max(jLongValue2, j), CollectionsKt.toSet(arrayList3)));
            if (z) {
                admitted = new Admitted(messages);
            } else {
                admitted = null;
            }
            return admitted;
        }
        boolean z2 = seen == null || record.getPostedAtMs() != seen.getPostedAtMs();
        if (z2) {
            this.seen.put(strIdOf, new Seen(record.getPostedAtMs(), seen != null ? seen.getLastMessageAtMs() : Long.MIN_VALUE, seen != null ? seen.getSigs() : null));
        }
        return z2 ? new Admitted(CollectionsKt.emptyList()) : null;
    }

    public final synchronized void clear() {
        this.seen.clear();
    }

    public final synchronized int size() {
        return this.seen.size();
    }

    public final synchronized String encode() {
        Pair[] pairArr;
        pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("v", JsonElementKt.JsonPrimitive((Number) 2));
        NoticeDedup$seen$1 noticeDedup$seen$1 = this.seen;
        ArrayList arrayList = new ArrayList(noticeDedup$seen$1.size());
        for (Map.Entry<String, Seen> entry : noticeDedup$seen$1.entrySet()) {
            String key = entry.getKey();
            Seen value = entry.getValue();
            arrayList.add(new JsonArray(CollectionsKt.listOf((Object[]) new JsonPrimitive[]{JsonElementKt.JsonPrimitive(key), JsonElementKt.JsonPrimitive(Long.valueOf(value.getPostedAtMs())), JsonElementKt.JsonPrimitive(Long.valueOf(value.getLastMessageAtMs()))})));
        }
        pairArr[1] = TuplesKt.to("seen", new JsonArray(arrayList));
        return new JsonObject(MapsKt.mapOf(pairArr)).toString();
    }

    /* JADX INFO: compiled from: NoticeDedup.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001a\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/proactive/NoticeDedup$Companion;", "", "<init>", "()V", "DEFAULT_CAPACITY", "", "FORMAT", "ID_HEX", "HEX", "", "idOf", "key", "isId", "", "s", "CLOCK_SKEW_MS", "", "trusted", "atMs", "postedAtMs", "fingerprint", "m", "Lcom/wangzan101/mika/core/proactive/NoticeMessage;", "decode", "Lcom/wangzan101/mika/core/proactive/NoticeDedup;", "text", "capacity", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean trusted(long atMs, long postedAtMs) {
            return 1 <= atMs && atMs <= postedAtMs + 120000;
        }

        private Companion() {
        }

        public final String idOf(String key) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(key, "key");
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            byte[] bytes = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuilder sb = new StringBuilder(16);
            for (int i = 0; i < 8; i++) {
                byte b = bArrDigest[i];
                sb.append(NoticeDedup.HEX.charAt((b & UByte.MAX_VALUE) >>> 4));
                sb.append(NoticeDedup.HEX.charAt(b & 15));
            }
            return sb.toString();
        }

        private final boolean isId(String s) {
            if (s.length() != 16) {
                return false;
            }
            String str = s;
            for (int i = 0; i < str.length(); i++) {
                if (!StringsKt.contains$default((CharSequence) NoticeDedup.HEX, str.charAt(i), false, 2, (Object) null)) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fingerprint(NoticeMessage m) throws NoSuchAlgorithmException {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            String sender = m.getSender();
            if (sender == null) {
                sender = "";
            }
            byte[] bytes = (sender + "\u0000" + m.getText() + "\u0000" + m.getAtMs()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            long j = 0;
            for (int i = 0; i < 8; i++) {
                j = (j << 8) | (((long) bArrDigest[i]) & 255);
            }
            return j;
        }

        public static /* synthetic */ NoticeDedup decode$default(Companion companion, String str, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 500;
            }
            return companion.decode(str, i);
        }

        public final NoticeDedup decode(String text, int capacity) {
            Object objM9749constructorimpl;
            NoticeDedup noticeDedup = new NoticeDedup(capacity);
            String str = text;
            if (str != null && !StringsKt.isBlank(str)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Companion companion2 = this;
                    JsonObject jsonObject = JsonElementKt.getJsonObject(Json.INSTANCE.parseToJsonElement(text));
                    if (JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) MapsKt.getValue(jsonObject, "v"))) != 2) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    JsonArray jsonArray = JsonElementKt.getJsonArray((JsonElement) MapsKt.getValue(jsonObject, "seen"));
                    ArrayList<Pair> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
                    Iterator<JsonElement> it = jsonArray.iterator();
                    while (it.hasNext()) {
                        JsonArray jsonArray2 = JsonElementKt.getJsonArray(it.next());
                        String content = JsonElementKt.getJsonPrimitive(jsonArray2.get(0)).getContent();
                        if (!JsonElementKt.getJsonPrimitive(jsonArray2.get(0)).getIsString() || !isId(content)) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        arrayList.add(TuplesKt.to(content, new Seen(JsonElementKt.getLong(JsonElementKt.getJsonPrimitive(jsonArray2.get(1))), JsonElementKt.getLong(JsonElementKt.getJsonPrimitive(jsonArray2.get(2))), null, 4, null)));
                    }
                    for (Pair pair : arrayList) {
                        noticeDedup.seen.put((String) pair.component1(), (Seen) pair.component2());
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                    if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
                        noticeDedup.seen.clear();
                    }
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            }
            return noticeDedup;
        }
    }
}
