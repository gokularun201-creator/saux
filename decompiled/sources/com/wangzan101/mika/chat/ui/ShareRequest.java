package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareCard.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/chat/ui/ShareRequest;", "", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_ANSWER, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGoal", "()Ljava/lang/String;", "getAnswer", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ShareRequest {
    public static final int $stable = 0;
    private final String answer;
    private final String goal;

    public static /* synthetic */ ShareRequest copy$default(ShareRequest shareRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shareRequest.goal;
        }
        if ((i & 2) != 0) {
            str2 = shareRequest.answer;
        }
        return shareRequest.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    public final ShareRequest copy(String goal, String answer) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        return new ShareRequest(goal, answer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareRequest)) {
            return false;
        }
        ShareRequest shareRequest = (ShareRequest) other;
        return Intrinsics.areEqual(this.goal, shareRequest.goal) && Intrinsics.areEqual(this.answer, shareRequest.answer);
    }

    public int hashCode() {
        return (this.goal.hashCode() * 31) + this.answer.hashCode();
    }

    public String toString() {
        return "ShareRequest(goal=" + this.goal + ", answer=" + this.answer + ")";
    }

    public ShareRequest(String goal, String answer) {
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.goal = goal;
        this.answer = answer;
    }

    public final String getAnswer() {
        return this.answer;
    }

    public final String getGoal() {
        return this.goal;
    }
}
