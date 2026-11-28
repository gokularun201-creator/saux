package com.wangzan101.mika.calls.ui;

import com.wangzan101.mika.calls.CallTaskBrief;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallTaskScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0003H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/calls/ui/CallTaskSubmission;", "", "number", "", "simId", "simLabel", "voiceName", TaskService.EXTRA_BRIEF, "Lcom/wangzan101/mika/calls/CallTaskBrief;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/calls/CallTaskBrief;)V", "getNumber", "()Ljava/lang/String;", "getSimId", "getSimLabel", "getVoiceName", "getBrief", "()Lcom/wangzan101/mika/calls/CallTaskBrief;", "toString", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CallTaskSubmission {
    public static final int $stable = 8;
    private final CallTaskBrief brief;
    private final String number;
    private final String simId;
    private final String simLabel;
    private final String voiceName;

    public static /* synthetic */ CallTaskSubmission copy$default(CallTaskSubmission callTaskSubmission, String str, String str2, String str3, String str4, CallTaskBrief callTaskBrief, int i, Object obj) {
        if ((i & 1) != 0) {
            str = callTaskSubmission.number;
        }
        if ((i & 2) != 0) {
            str2 = callTaskSubmission.simId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = callTaskSubmission.simLabel;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = callTaskSubmission.voiceName;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            callTaskBrief = callTaskSubmission.brief;
        }
        return callTaskSubmission.copy(str, str5, str6, str7, callTaskBrief);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNumber() {
        return this.number;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSimId() {
        return this.simId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSimLabel() {
        return this.simLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getVoiceName() {
        return this.voiceName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CallTaskBrief getBrief() {
        return this.brief;
    }

    public final CallTaskSubmission copy(String number, String simId, String simLabel, String voiceName, CallTaskBrief brief) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(simLabel, "simLabel");
        Intrinsics.checkNotNullParameter(voiceName, "voiceName");
        Intrinsics.checkNotNullParameter(brief, "brief");
        return new CallTaskSubmission(number, simId, simLabel, voiceName, brief);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallTaskSubmission)) {
            return false;
        }
        CallTaskSubmission callTaskSubmission = (CallTaskSubmission) other;
        return Intrinsics.areEqual(this.number, callTaskSubmission.number) && Intrinsics.areEqual(this.simId, callTaskSubmission.simId) && Intrinsics.areEqual(this.simLabel, callTaskSubmission.simLabel) && Intrinsics.areEqual(this.voiceName, callTaskSubmission.voiceName) && Intrinsics.areEqual(this.brief, callTaskSubmission.brief);
    }

    public int hashCode() {
        int iHashCode = this.number.hashCode() * 31;
        String str = this.simId;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.simLabel.hashCode()) * 31) + this.voiceName.hashCode()) * 31) + this.brief.hashCode();
    }

    public CallTaskSubmission(String number, String str, String simLabel, String voiceName, CallTaskBrief brief) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(simLabel, "simLabel");
        Intrinsics.checkNotNullParameter(voiceName, "voiceName");
        Intrinsics.checkNotNullParameter(brief, "brief");
        this.number = number;
        this.simId = str;
        this.simLabel = simLabel;
        this.voiceName = voiceName;
        this.brief = brief;
    }

    public final CallTaskBrief getBrief() {
        return this.brief;
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getSimId() {
        return this.simId;
    }

    public final String getSimLabel() {
        return this.simLabel;
    }

    public final String getVoiceName() {
        return this.voiceName;
    }

    public String toString() {
        return "CallTaskSubmission(redacted)";
    }
}
