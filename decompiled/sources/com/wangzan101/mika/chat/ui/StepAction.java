package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatUiState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/chat/ui/StepAction;", "", "label", "", "target", "effect", "failed", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getTarget", "getEffect", "getFailed", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StepAction {
    public static final int $stable = 0;
    private final String effect;
    private final boolean failed;
    private final String label;
    private final String target;

    public static /* synthetic */ StepAction copy$default(StepAction stepAction, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = stepAction.label;
        }
        if ((i & 2) != 0) {
            str2 = stepAction.target;
        }
        if ((i & 4) != 0) {
            str3 = stepAction.effect;
        }
        if ((i & 8) != 0) {
            z = stepAction.failed;
        }
        return stepAction.copy(str, str2, str3, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEffect() {
        return this.effect;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getFailed() {
        return this.failed;
    }

    public final StepAction copy(String label, String target, String effect, boolean failed) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new StepAction(label, target, effect, failed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepAction)) {
            return false;
        }
        StepAction stepAction = (StepAction) other;
        return Intrinsics.areEqual(this.label, stepAction.label) && Intrinsics.areEqual(this.target, stepAction.target) && Intrinsics.areEqual(this.effect, stepAction.effect) && this.failed == stepAction.failed;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.target;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effect;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.failed);
    }

    public String toString() {
        return "StepAction(label=" + this.label + ", target=" + this.target + ", effect=" + this.effect + ", failed=" + this.failed + ")";
    }

    public StepAction(String label, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.label = label;
        this.target = str;
        this.effect = str2;
        this.failed = z;
    }

    public final String getEffect() {
        return this.effect;
    }

    public final boolean getFailed() {
        return this.failed;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getTarget() {
        return this.target;
    }
}
