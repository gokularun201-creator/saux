package com.wangzan101.mika.cap.sandbox;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/cap/sandbox/AttachmentFailure;", "", "name", "", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;)V", "getName", "()Ljava/lang/String;", "getReason", "()Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AttachmentFailure {
    public static final int $stable = 0;
    private final String name;
    private final AttachmentFailureReason reason;

    public static /* synthetic */ AttachmentFailure copy$default(AttachmentFailure attachmentFailure, String str, AttachmentFailureReason attachmentFailureReason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = attachmentFailure.name;
        }
        if ((i & 2) != 0) {
            attachmentFailureReason = attachmentFailure.reason;
        }
        return attachmentFailure.copy(str, attachmentFailureReason);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AttachmentFailureReason getReason() {
        return this.reason;
    }

    public final AttachmentFailure copy(String name, AttachmentFailureReason reason) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new AttachmentFailure(name, reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentFailure)) {
            return false;
        }
        AttachmentFailure attachmentFailure = (AttachmentFailure) other;
        return Intrinsics.areEqual(this.name, attachmentFailure.name) && this.reason == attachmentFailure.reason;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.reason.hashCode();
    }

    public String toString() {
        return "AttachmentFailure(name=" + this.name + ", reason=" + this.reason + ")";
    }

    public AttachmentFailure(String name, AttachmentFailureReason reason) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.name = name;
        this.reason = reason;
    }

    public final String getName() {
        return this.name;
    }

    public final AttachmentFailureReason getReason() {
        return this.reason;
    }
}
