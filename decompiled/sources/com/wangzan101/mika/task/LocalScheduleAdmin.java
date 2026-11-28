package com.wangzan101.mika.task;

import android.content.Context;
import com.wangzan101.mika.core.trigger.EditedSchedule;
import com.wangzan101.mika.core.trigger.ScheduleAdmin;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.pocket.PocketGuardManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalScheduleAdmin.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B©\u0001\b\u0000\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000b\u0012.\b\u0002\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014B\u0011\b\u0016\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0013\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0019\u001a\u00020\bH\u0016J\u0018\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J \u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\tH\u0016J\u0018\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016J \u0010\u001f\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000eH\u0016J\u0018\u0010!\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016J.\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000bH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/task/LocalScheduleAdmin;", "Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;", "plans", "Lkotlin/Function0;", "", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "changeEnabled", "Lkotlin/Function2;", "", "", "delete", "Lkotlin/Function1;", "", "changeTime", "", "executeNow", "editPlan", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/trigger/EditedSchedule;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "list", "threadId", "owned", "id", "setEnabled", PocketGuardManager.ENABLED, "remove", "reschedule", "atMs", "runNow", "edit", "change", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalScheduleAdmin implements ScheduleAdmin {
    public static final int $stable = 0;
    private final Function2<String, Boolean, Boolean> changeEnabled;
    private final Function2<String, Long, Unit> changeTime;
    private final Function1<String, Unit> delete;
    private final Function3<String, String, Function1<? super TriggerDefinition, TriggerDefinition>, EditedSchedule> editPlan;
    private final Function1<String, Unit> executeNow;
    private final Function0<List<TriggerDefinition>> plans;

    /* JADX WARN: Multi-variable type inference failed */
    public LocalScheduleAdmin(Function0<? extends List<TriggerDefinition>> plans, Function2<? super String, ? super Boolean, Boolean> changeEnabled, Function1<? super String, Unit> delete, Function2<? super String, ? super Long, Unit> changeTime, Function1<? super String, Unit> executeNow, Function3<? super String, ? super String, ? super Function1<? super TriggerDefinition, TriggerDefinition>, EditedSchedule> editPlan) {
        Intrinsics.checkNotNullParameter(plans, "plans");
        Intrinsics.checkNotNullParameter(changeEnabled, "changeEnabled");
        Intrinsics.checkNotNullParameter(delete, "delete");
        Intrinsics.checkNotNullParameter(changeTime, "changeTime");
        Intrinsics.checkNotNullParameter(executeNow, "executeNow");
        Intrinsics.checkNotNullParameter(editPlan, "editPlan");
        this.plans = plans;
        this.changeEnabled = changeEnabled;
        this.delete = delete;
        this.changeTime = changeTime;
        this.executeNow = executeNow;
        this.editPlan = editPlan;
    }

    public /* synthetic */ LocalScheduleAdmin(Function0 function0, Function2 function2, Function1 function1, Function2 function3, Function1 function4, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function2, function1, function3, function4, (i & 32) != 0 ? new Function3() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin.1
            @Override // kotlin.jvm.functions.Function3
            public final Void invoke(String str, String str2, Function1<? super TriggerDefinition, TriggerDefinition> function5) {
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                Intrinsics.checkNotNullParameter(str2, "<unused var>");
                Intrinsics.checkNotNullParameter(function5, "<unused var>");
                return null;
            }
        } : anonymousClass1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalScheduleAdmin(final Context context) {
        this(new Function0() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LocalScheduleAdmin._init_$lambda$0(context);
            }
        }, new Function2() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(LocalScheduleAdmin._init_$lambda$1(context, (String) obj, ((Boolean) obj2).booleanValue()));
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocalScheduleAdmin._init_$lambda$2(context, (String) obj);
            }
        }, new Function2() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LocalScheduleAdmin._init_$lambda$3(context, (String) obj, ((Long) obj2).longValue());
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LocalScheduleAdmin._init_$lambda$4(context, (String) obj);
            }
        }, new Function3() { // from class: com.wangzan101.mika.task.LocalScheduleAdmin$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return LocalScheduleAdmin._init_$lambda$5(context, (String) obj, (String) obj2, (Function1) obj3);
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0(Context context) {
        return TriggerRuntime.INSTANCE.list(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(Context context, String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        return TriggerRuntime.INSTANCE.setEnabled(context, id, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(Context context, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TriggerRuntime.INSTANCE.remove(context, id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(Context context, String id, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        TriggerRuntime.INSTANCE.reschedule(context, id, j);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(Context context, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        TriggerRuntime.INSTANCE.runNow(context, id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EditedSchedule _init_$lambda$5(Context context, String thread, String id, Function1 change) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        return TriggerRuntime.INSTANCE.edit(context, thread, id, change);
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public List<TriggerDefinition> list(String threadId) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        return this.plans.invoke();
    }

    private final boolean owned(String threadId, String id) {
        List<TriggerDefinition> list = list(threadId);
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((TriggerDefinition) it.next()).getId(), id)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public boolean setEnabled(String threadId, String id, boolean enabled) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        if (owned(threadId, id)) {
            return this.changeEnabled.invoke(id, Boolean.valueOf(enabled)).booleanValue();
        }
        return false;
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public boolean remove(String threadId, String id) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        if (!owned(threadId, id)) {
            return false;
        }
        this.delete.invoke(id);
        return true;
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public boolean reschedule(String threadId, String id, long atMs) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        if (!owned(threadId, id)) {
            return false;
        }
        this.changeTime.invoke(id, Long.valueOf(atMs));
        return true;
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public boolean runNow(String threadId, String id) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        if (!owned(threadId, id)) {
            return false;
        }
        this.executeNow.invoke(id);
        return true;
    }

    @Override // com.wangzan101.mika.core.trigger.ScheduleAdmin
    public EditedSchedule edit(String threadId, String id, Function1<? super TriggerDefinition, TriggerDefinition> change) {
        Object next;
        String threadId2;
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(change, "change");
        Iterator<T> it = this.plans.invoke().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((TriggerDefinition) next).getId(), id));
        TriggerDefinition triggerDefinition = (TriggerDefinition) next;
        if (triggerDefinition == null || (threadId2 = triggerDefinition.getThreadId()) == null) {
            return null;
        }
        return this.editPlan.invoke(threadId2, id, change);
    }
}
