package com.wangzan101.mika.settings;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prerequisites.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/settings/Prerequisites;", "", "<init>", "()V", "MIN_SDK", "", "OWN_FOCUS_SDK", "isWarning", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/settings/Problem;", "phoneOnly", "check", "Lcom/wangzan101/mika/settings/Prerequisites$Check;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/settings/SystemStatus;", "hasMainModel", "Check", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Prerequisites {
    public static final int $stable = 0;
    public static final Prerequisites INSTANCE = new Prerequisites();
    public static final int MIN_SDK = 31;
    public static final int OWN_FOCUS_SDK = 34;

    private Prerequisites() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isWarning(Problem p) {
        return Intrinsics.areEqual(p, Problem.NotificationsOff.INSTANCE) || Intrinsics.areEqual(p, Problem.FocusMayLeak.INSTANCE) || (p instanceof Problem.AttentionLowered);
    }

    /* JADX INFO: compiled from: Prerequisites.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/settings/Prerequisites$Check;", "", "problems", "", "Lcom/wangzan101/mika/settings/Problem;", "<init>", "(Ljava/util/List;)V", "getProblems", "()Ljava/util/List;", "blockers", "getBlockers", "canStartTask", "", "getCanStartTask", "()Z", "phoneReady", "getPhoneReady", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Check {
        public static final int $stable = 8;
        private final List<Problem> problems;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Check copy$default(Check check, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = check.problems;
            }
            return check.copy(list);
        }

        public final List<Problem> component1() {
            return this.problems;
        }

        public final Check copy(List<? extends Problem> problems) {
            Intrinsics.checkNotNullParameter(problems, "problems");
            return new Check(problems);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Check) && Intrinsics.areEqual(this.problems, ((Check) other).problems);
        }

        public int hashCode() {
            return this.problems.hashCode();
        }

        public String toString() {
            return "Check(problems=" + this.problems + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Check(List<? extends Problem> problems) {
            Intrinsics.checkNotNullParameter(problems, "problems");
            this.problems = problems;
        }

        public final List<Problem> getProblems() {
            return this.problems;
        }

        public final List<Problem> getBlockers() {
            List<Problem> list = this.problems;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Problem problem = (Problem) obj;
                if (!Prerequisites.INSTANCE.isWarning(problem) && !Prerequisites.INSTANCE.phoneOnly(problem)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final boolean getCanStartTask() {
            return getBlockers().isEmpty();
        }

        public final boolean getPhoneReady() {
            List<Problem> list = this.problems;
            Prerequisites prerequisites = Prerequisites.INSTANCE;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (prerequisites.phoneOnly((Problem) it.next())) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean phoneOnly(Problem p) {
        return (p instanceof Problem.SystemTooOld) || (p instanceof Problem.PhoneHelper) || (p instanceof Problem.Accessibility);
    }

    public final Check check(SystemStatus status, boolean hasMainModel) {
        Intrinsics.checkNotNullParameter(status, "status");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (status.getSdkInt() < 31) {
            listCreateListBuilder.add(Problem.SystemTooOld.INSTANCE);
        }
        if (status.getSdkInt() >= 31 && !Intrinsics.areEqual(status.getBuiltinShell(), BuiltinShellStatus.Running.INSTANCE)) {
            listCreateListBuilder.add(new Problem.PhoneHelper(status.getBuiltinShell()));
        }
        if (status.getSdkInt() >= 31 && status.getAccessibility() != AccessibilityState.On) {
            listCreateListBuilder.add(new Problem.Accessibility(status.getAccessibility(), status.getUserLocked(), status.getRestrictedSettings()));
        }
        if (!hasMainModel) {
            listCreateListBuilder.add(Problem.NoModel.INSTANCE);
        }
        if (!status.getNotificationsAllowed()) {
            listCreateListBuilder.add(Problem.NotificationsOff.INSTANCE);
        } else if (status.getAttentionLowered() || status.getResultLowered()) {
            listCreateListBuilder.add(new Problem.AttentionLowered(status.getAttentionLowered(), status.getResultLowered()));
        }
        int sdkInt = status.getSdkInt();
        if (31 <= sdkInt && sdkInt < 34) {
            listCreateListBuilder.add(Problem.FocusMayLeak.INSTANCE);
        }
        return new Check(CollectionsKt.build(listCreateListBuilder));
    }
}
