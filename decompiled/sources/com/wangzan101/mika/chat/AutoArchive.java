package com.wangzan101.mika.chat;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: AutoArchive.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\nJ2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012JR\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00062\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\f\u001a\u00020\n2\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001b0\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u001c\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/chat/AutoArchive;", "", "<init>", "()V", "DAYS", "", "", "getDAYS", "()Ljava/util/List;", "cutoff", "", "days", MainScreenWatch.KEY_NOW, "candidates", "", McpCategory.ALL, "Lcom/wangzan101/mika/chat/ConversationSummary;", "keep", "", "run", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "running", "", "currentId", "isRunning", "Lkotlin/Function1;", "", "DAY_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoArchive {
    private static final long DAY_MS = 86400000;
    public static final AutoArchive INSTANCE = new AutoArchive();
    private static final List<Integer> DAYS = CollectionsKt.listOf((Object[]) new Integer[]{0, 7, 30, 90, 180});
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public final long cutoff(int days, long now) {
        return now - (((long) days) * 86400000);
    }

    private AutoArchive() {
    }

    public final List<Integer> getDAYS() {
        return DAYS;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List candidates$default(AutoArchive autoArchive, List list, long j, Set set, int i, Object obj) {
        if ((i & 4) != 0) {
            set = SetsKt.emptySet();
        }
        return autoArchive.candidates(list, j, set);
    }

    public final List<String> candidates(List<ConversationSummary> all, final long cutoff, final Set<String> keep) {
        Intrinsics.checkNotNullParameter(all, "all");
        Intrinsics.checkNotNullParameter(keep, "keep");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(SequencesKt.filter(CollectionsKt.asSequence(all), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AutoArchive.candidates$lambda$0((ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AutoArchive.candidates$lambda$1(cutoff, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AutoArchive.candidates$lambda$2(cutoff, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AutoArchive.candidates$lambda$3(keep, (ConversationSummary) obj));
            }
        }), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoArchive.candidates$lambda$4((ConversationSummary) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean candidates$lambda$0(ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getArchivedAt() == null && it.getPinnedAt() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean candidates$lambda$1(long j, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUpdatedAt() < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean candidates$lambda$2(long j, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRestoredAt() == null || it.getRestoredAt().longValue() < j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean candidates$lambda$3(Set set, ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String candidates$lambda$4(ConversationSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public final int run(ConversationStore store, int days, Collection<String> running, String currentId, long now, Function1<? super String, Boolean> isRunning) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(running, "running");
        Intrinsics.checkNotNullParameter(isRunning, "isRunning");
        int i = 0;
        if (days <= 0) {
            return 0;
        }
        final Set setPlus = SetsKt.plus(CollectionsKt.toSet(running), (Iterable) CollectionsKt.listOfNotNull(currentId));
        long jCutoff = cutoff(days, now);
        Iterator it = SequencesKt.filter(CollectionsKt.asSequence(store.autoArchiveCandidates$app_release()), new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AutoArchive.run$lambda$6(setPlus, (ConversationStore.ArchiveCandidate) obj));
            }
        }).iterator();
        while (it.hasNext()) {
            if (store.archiveIfStillEligible$app_release((ConversationStore.ArchiveCandidate) it.next(), jCutoff, now, isRunning) && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean run$lambda$6(Set set, ConversationStore.ArchiveCandidate it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !set.contains(it.getId());
    }
}
