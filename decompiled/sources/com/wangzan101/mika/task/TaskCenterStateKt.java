package com.wangzan101.mika.task;

import com.wangzan101.mika.core.remote.RemoteSteer;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TaskCenterState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\b\b\u0002\u0010\n\u001a\u00020\u0001H\u0000\u001a\u001e\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0012"}, d2 = {"unconsumed", "", "Lcom/wangzan101/mika/task/SteerState;", "getUnconsumed", "(Lcom/wangzan101/mika/task/SteerState;)Z", "remoteSteers", "", "Lcom/wangzan101/mika/core/remote/RemoteSteer;", "notes", "Lcom/wangzan101/mika/task/SteerNote;", "finished", "screenConversations", "Lkotlinx/coroutines/flow/StateFlow;", "", "", "Lcom/wangzan101/mika/task/TaskCenterState;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskCenterStateKt {

    /* JADX INFO: compiled from: TaskCenterState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SteerState.values().length];
            try {
                iArr[SteerState.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SteerState.Received.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SteerState.Joined.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SteerState.Next.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SteerState.Cancelled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SteerState.Withdrawn.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean getUnconsumed(SteerState steerState) {
        Intrinsics.checkNotNullParameter(steerState, "<this>");
        return steerState == SteerState.Pending || steerState == SteerState.Received;
    }

    public static final List<RemoteSteer> remoteSteers(List<SteerNote> notes, boolean z) {
        Intrinsics.checkNotNullParameter(notes, "notes");
        ArrayList arrayList = new ArrayList();
        for (Object obj : notes) {
            if (((SteerNote) obj).getRemote()) {
                arrayList.add(obj);
            }
        }
        ArrayList<SteerNote> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (SteerNote steerNote : arrayList2) {
            String id = steerNote.getId();
            String str = "not_applied";
            switch (WhenMappings.$EnumSwitchMapping$0[steerNote.getState().ordinal()]) {
                case 1:
                case 2:
                    if (!z) {
                        str = "received";
                    }
                    break;
                case 3:
                    str = "joined";
                    break;
                case 4:
                case 5:
                case 6:
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList3.add(new RemoteSteer(id, str));
        }
        return arrayList3;
    }

    public static /* synthetic */ List remoteSteers$default(List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return remoteSteers(list, z);
    }

    public static final StateFlow<Set<String>> screenConversations(TaskCenterState taskCenterState, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(taskCenterState, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return FlowKt.stateIn(FlowKt.transformLatest(taskCenterState.getRuns(), new TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1(null)), scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), SetsKt.emptySet());
    }
}
