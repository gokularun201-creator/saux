package com.wangzan101.mika.calls.briefing;

import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingState;", "", MainScreenWatch.KEY_ACTIVITY, "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingActivity;", "targetKey", "", "ownerTranscript", "ownerPartial", "assistantTranscript", "message", "<init>", "(Lcom/wangzan101/mika/calls/briefing/VoiceBriefingActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActivity", "()Lcom/wangzan101/mika/calls/briefing/VoiceBriefingActivity;", "getTargetKey", "()Ljava/lang/String;", "getOwnerTranscript", "getOwnerPartial", "getAssistantTranscript", "getMessage", "active", "", "getActive", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceBriefingState {
    public static final int $stable = 0;
    private final VoiceBriefingActivity activity;
    private final String assistantTranscript;
    private final String message;
    private final String ownerPartial;
    private final String ownerTranscript;
    private final String targetKey;

    public VoiceBriefingState() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ VoiceBriefingState copy$default(VoiceBriefingState voiceBriefingState, VoiceBriefingActivity voiceBriefingActivity, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            voiceBriefingActivity = voiceBriefingState.activity;
        }
        if ((i & 2) != 0) {
            str = voiceBriefingState.targetKey;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = voiceBriefingState.ownerTranscript;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = voiceBriefingState.ownerPartial;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = voiceBriefingState.assistantTranscript;
        }
        String str9 = str4;
        if ((i & 32) != 0) {
            str5 = voiceBriefingState.message;
        }
        return voiceBriefingState.copy(voiceBriefingActivity, str6, str7, str8, str9, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceBriefingActivity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTargetKey() {
        return this.targetKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOwnerTranscript() {
        return this.ownerTranscript;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOwnerPartial() {
        return this.ownerPartial;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAssistantTranscript() {
        return this.assistantTranscript;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final VoiceBriefingState copy(VoiceBriefingActivity activity, String targetKey, String ownerTranscript, String ownerPartial, String assistantTranscript, String message) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(ownerTranscript, "ownerTranscript");
        Intrinsics.checkNotNullParameter(ownerPartial, "ownerPartial");
        Intrinsics.checkNotNullParameter(assistantTranscript, "assistantTranscript");
        return new VoiceBriefingState(activity, targetKey, ownerTranscript, ownerPartial, assistantTranscript, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceBriefingState)) {
            return false;
        }
        VoiceBriefingState voiceBriefingState = (VoiceBriefingState) other;
        return this.activity == voiceBriefingState.activity && Intrinsics.areEqual(this.targetKey, voiceBriefingState.targetKey) && Intrinsics.areEqual(this.ownerTranscript, voiceBriefingState.ownerTranscript) && Intrinsics.areEqual(this.ownerPartial, voiceBriefingState.ownerPartial) && Intrinsics.areEqual(this.assistantTranscript, voiceBriefingState.assistantTranscript) && Intrinsics.areEqual(this.message, voiceBriefingState.message);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.activity.hashCode() * 31) + this.targetKey.hashCode()) * 31) + this.ownerTranscript.hashCode()) * 31) + this.ownerPartial.hashCode()) * 31) + this.assistantTranscript.hashCode()) * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "VoiceBriefingState(activity=" + this.activity + ", targetKey=" + this.targetKey + ", ownerTranscript=" + this.ownerTranscript + ", ownerPartial=" + this.ownerPartial + ", assistantTranscript=" + this.assistantTranscript + ", message=" + this.message + ")";
    }

    public VoiceBriefingState(VoiceBriefingActivity activity, String targetKey, String ownerTranscript, String ownerPartial, String assistantTranscript, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(ownerTranscript, "ownerTranscript");
        Intrinsics.checkNotNullParameter(ownerPartial, "ownerPartial");
        Intrinsics.checkNotNullParameter(assistantTranscript, "assistantTranscript");
        this.activity = activity;
        this.targetKey = targetKey;
        this.ownerTranscript = ownerTranscript;
        this.ownerPartial = ownerPartial;
        this.assistantTranscript = assistantTranscript;
        this.message = str;
    }

    public /* synthetic */ VoiceBriefingState(VoiceBriefingActivity voiceBriefingActivity, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? VoiceBriefingActivity.IDLE : voiceBriefingActivity, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) == 0 ? str4 : "", (i & 32) != 0 ? null : str5);
    }

    public final VoiceBriefingActivity getActivity() {
        return this.activity;
    }

    public final String getTargetKey() {
        return this.targetKey;
    }

    public final String getOwnerTranscript() {
        return this.ownerTranscript;
    }

    public final String getOwnerPartial() {
        return this.ownerPartial;
    }

    public final String getAssistantTranscript() {
        return this.assistantTranscript;
    }

    public final String getMessage() {
        return this.message;
    }

    public final boolean getActive() {
        return SetsKt.setOf((Object[]) new VoiceBriefingActivity[]{VoiceBriefingActivity.CONNECTING, VoiceBriefingActivity.LISTENING, VoiceBriefingActivity.CLOSING}).contains(this.activity);
    }
}
