package com.wangzan101.mika.core.run;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH&J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/run/RunStore;", "", "save", "", "record", "Lcom/wangzan101/mika/core/run/StoredRun;", "get", "id", "Lcom/wangzan101/mika/core/run/RunId;", "get-YFe6Kiw", "(Ljava/lang/String;)Lcom/wangzan101/mika/core/run/StoredRun;", McpCategory.ALL, "", "interruptUnfinished", "live", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunStore {
    List<StoredRun> all();

    /* JADX INFO: renamed from: get-YFe6Kiw */
    StoredRun mo7850getYFe6Kiw(String id);

    List<StoredRun> interruptUnfinished(Set<RunId> live);

    void save(StoredRun record);

    /* JADX INFO: compiled from: RunStore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ List interruptUnfinished$default(RunStore runStore, Set set, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: interruptUnfinished");
            }
            if ((i & 1) != 0) {
                set = SetsKt.emptySet();
            }
            return runStore.interruptUnfinished(set);
        }

        public static List<StoredRun> interruptUnfinished(RunStore runStore, Set<RunId> live) {
            Intrinsics.checkNotNullParameter(live, "live");
            List<StoredRun> listAll = runStore.all();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAll) {
                StoredRun storedRun = (StoredRun) obj;
                if (!Intrinsics.areEqual(storedRun.getPhase(), RunPhase.Ended.INSTANCE) && !Intrinsics.areEqual(storedRun.getPhase(), RunPhase.Interrupted.INSTANCE) && !live.contains(RunId.m7853boximpl(storedRun.m7869getIda2qh2mg()))) {
                    arrayList.add(obj);
                }
            }
            ArrayList<StoredRun> arrayList2 = arrayList;
            for (StoredRun storedRun2 : arrayList2) {
                runStore.save(storedRun2.m7868copyulYrBcw((14207 & 1) != 0 ? storedRun2.id : null, (14207 & 2) != 0 ? storedRun2.threadId : null, (14207 & 4) != 0 ? storedRun2.goal : null, (14207 & 8) != 0 ? storedRun2.phase : RunPhase.Interrupted.INSTANCE, (14207 & 16) != 0 ? storedRun2.reply : null, (14207 & 32) != 0 ? storedRun2.deliveryId : null, (14207 & 64) != 0 ? storedRun2.roundInProgress : false, (14207 & 128) != 0 ? storedRun2.triggerWindowKey : null, (14207 & 256) != 0 ? storedRun2.runSucceeded : null, (14207 & 512) != 0 ? storedRun2.channelPeer : null, (14207 & 1024) != 0 ? storedRun2.channelMessageId : null, (14207 & 2048) != 0 ? storedRun2.userText : null, (14207 & 4096) != 0 ? storedRun2.followUpId : null, (14207 & 8192) != 0 ? storedRun2.recordId : null));
            }
            return arrayList2;
        }
    }
}
