package com.wangzan101.mika.core.trigger;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduleAdmin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH&J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H&J \u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H&J.\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0013H\u0016¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;", "", "list", "", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "threadId", "", "setEnabled", "", "id", PocketGuardManager.ENABLED, "remove", "reschedule", "atMs", "", "runNow", "edit", "Lcom/wangzan101/mika/core/trigger/EditedSchedule;", "change", "Lkotlin/Function1;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScheduleAdmin {

    /* JADX INFO: compiled from: ScheduleAdmin.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static EditedSchedule edit(ScheduleAdmin scheduleAdmin, String threadId, String id, Function1<? super TriggerDefinition, TriggerDefinition> change) {
            Intrinsics.checkNotNullParameter(threadId, "threadId");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(change, "change");
            return null;
        }
    }

    EditedSchedule edit(String threadId, String id, Function1<? super TriggerDefinition, TriggerDefinition> change);

    List<TriggerDefinition> list(String threadId);

    boolean remove(String threadId, String id);

    boolean reschedule(String threadId, String id, long atMs);

    boolean runNow(String threadId, String id);

    boolean setEnabled(String threadId, String id, boolean enabled);
}
