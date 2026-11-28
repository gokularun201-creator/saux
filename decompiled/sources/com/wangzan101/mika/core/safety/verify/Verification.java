package com.wangzan101.mika.core.safety.verify;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Verifier.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003JI\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/safety/verify/Verification;", "", "verdict", "Lcom/wangzan101/mika/core/safety/verify/Verdict;", "checks", "", "Lcom/wangzan101/mika/core/safety/verify/CriterionCheck;", HelperHandoff.KEY_REASON, "", "groundedBy", "notFound", "<init>", "(Lcom/wangzan101/mika/core/safety/verify/Verdict;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getVerdict", "()Lcom/wangzan101/mika/core/safety/verify/Verdict;", "getChecks", "()Ljava/util/List;", "getReason", "()Ljava/lang/String;", "getGroundedBy", "getNotFound", "unmet", "getUnmet", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Verification {
    private final List<CriterionCheck> checks;
    private final String groundedBy;
    private final List<String> notFound;
    private final String reason;
    private final Verdict verdict;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Verification copy$default(Verification verification, Verdict verdict, List list, String str, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            verdict = verification.verdict;
        }
        if ((i & 2) != 0) {
            list = verification.checks;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            str = verification.reason;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            str2 = verification.groundedBy;
        }
        String str4 = str2;
        if ((i & 16) != 0) {
            list2 = verification.notFound;
        }
        return verification.copy(verdict, list3, str3, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Verdict getVerdict() {
        return this.verdict;
    }

    public final List<CriterionCheck> component2() {
        return this.checks;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGroundedBy() {
        return this.groundedBy;
    }

    public final List<String> component5() {
        return this.notFound;
    }

    public final Verification copy(Verdict verdict, List<CriterionCheck> checks, String reason, String groundedBy, List<String> notFound) {
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(notFound, "notFound");
        return new Verification(verdict, checks, reason, groundedBy, notFound);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Verification)) {
            return false;
        }
        Verification verification = (Verification) other;
        return this.verdict == verification.verdict && Intrinsics.areEqual(this.checks, verification.checks) && Intrinsics.areEqual(this.reason, verification.reason) && Intrinsics.areEqual(this.groundedBy, verification.groundedBy) && Intrinsics.areEqual(this.notFound, verification.notFound);
    }

    public int hashCode() {
        int iHashCode = ((((this.verdict.hashCode() * 31) + this.checks.hashCode()) * 31) + this.reason.hashCode()) * 31;
        String str = this.groundedBy;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.notFound.hashCode();
    }

    public String toString() {
        return "Verification(verdict=" + this.verdict + ", checks=" + this.checks + ", reason=" + this.reason + ", groundedBy=" + this.groundedBy + ", notFound=" + this.notFound + ")";
    }

    public Verification(Verdict verdict, List<CriterionCheck> checks, String reason, String str, List<String> notFound) {
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        Intrinsics.checkNotNullParameter(checks, "checks");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(notFound, "notFound");
        this.verdict = verdict;
        this.checks = checks;
        this.reason = reason;
        this.groundedBy = str;
        this.notFound = notFound;
    }

    public final Verdict getVerdict() {
        return this.verdict;
    }

    public final List<CriterionCheck> getChecks() {
        return this.checks;
    }

    public final String getReason() {
        return this.reason;
    }

    public final String getGroundedBy() {
        return this.groundedBy;
    }

    public /* synthetic */ Verification(Verdict verdict, List list, String str, String str2, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(verdict, list, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final List<String> getNotFound() {
        return this.notFound;
    }

    public final List<String> getUnmet() {
        List<CriterionCheck> list = this.checks;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((CriterionCheck) obj).getStatus(), "unmet")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((CriterionCheck) it.next()).getCriterion());
        }
        ArrayList arrayListListOf = arrayList3;
        if (arrayListListOf.isEmpty()) {
            arrayListListOf = this.verdict == Verdict.Fail ? CollectionsKt.listOf(this.reason) : CollectionsKt.emptyList();
        }
        return arrayListListOf;
    }
}
