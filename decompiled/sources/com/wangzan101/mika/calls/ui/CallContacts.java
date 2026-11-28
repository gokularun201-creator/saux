package com.wangzan101.mika.calls.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallContacts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0014J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JP\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\bHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallContacts;", "", "rows", "", "Lcom/wangzan101/mika/calls/ui/CallContact;", "loading", "", "message", "", "actionLabel", "action", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "getRows", "()Ljava/util/List;", "getLoading", "()Z", "getMessage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getActionLabel", "getAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)Lcom/wangzan101/mika/calls/ui/CallContacts;", "equals", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallContacts {
    public static final int $stable = 8;
    private final Function0<Unit> action;
    private final Integer actionLabel;
    private final boolean loading;
    private final Integer message;
    private final List<CallContact> rows;

    public CallContacts() {
        this(null, false, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CallContacts copy$default(CallContacts callContacts, List list, boolean z, Integer num, Integer num2, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            list = callContacts.rows;
        }
        if ((i & 2) != 0) {
            z = callContacts.loading;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            num = callContacts.message;
        }
        Integer num3 = num;
        if ((i & 8) != 0) {
            num2 = callContacts.actionLabel;
        }
        Integer num4 = num2;
        if ((i & 16) != 0) {
            function0 = callContacts.action;
        }
        return callContacts.copy(list, z2, num3, num4, function0);
    }

    public final List<CallContact> component1() {
        return this.rows;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getActionLabel() {
        return this.actionLabel;
    }

    public final Function0<Unit> component5() {
        return this.action;
    }

    public final CallContacts copy(List<CallContact> rows, boolean loading, Integer message, Integer actionLabel, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(action, "action");
        return new CallContacts(rows, loading, message, actionLabel, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallContacts)) {
            return false;
        }
        CallContacts callContacts = (CallContacts) other;
        return Intrinsics.areEqual(this.rows, callContacts.rows) && this.loading == callContacts.loading && Intrinsics.areEqual(this.message, callContacts.message) && Intrinsics.areEqual(this.actionLabel, callContacts.actionLabel) && Intrinsics.areEqual(this.action, callContacts.action);
    }

    public int hashCode() {
        int iHashCode = ((this.rows.hashCode() * 31) + Boolean.hashCode(this.loading)) * 31;
        Integer num = this.message;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.actionLabel;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.action.hashCode();
    }

    public String toString() {
        return "CallContacts(rows=" + this.rows + ", loading=" + this.loading + ", message=" + this.message + ", actionLabel=" + this.actionLabel + ", action=" + this.action + ")";
    }

    public CallContacts(List<CallContact> rows, boolean z, Integer num, Integer num2, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(action, "action");
        this.rows = rows;
        this.loading = z;
        this.message = num;
        this.actionLabel = num2;
        this.action = action;
    }

    public /* synthetic */ CallContacts(List list, boolean z, Integer num, Integer num2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : num, (i & 8) == 0 ? num2 : null, (i & 16) != 0 ? new Function0() { // from class: com.wangzan101.mika.calls.ui.CallContacts$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }

    public final List<CallContact> getRows() {
        return this.rows;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final Integer getMessage() {
        return this.message;
    }

    public final Integer getActionLabel() {
        return this.actionLabel;
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }
}
