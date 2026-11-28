package com.wangzan101.mika.chat;

import com.wangzan101.mika.cap.sandbox.AttachmentFailureReason;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedDraftImporter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/wangzan101/mika/chat/SharedDraftCopyException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", HelperHandoff.KEY_REASON, "Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "message", "", "<init>", "(Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;Ljava/lang/String;)V", "getReason", "()Lcom/wangzan101/mika/cap/sandbox/AttachmentFailureReason;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedDraftCopyException extends IllegalStateException {
    public static final int $stable = 8;
    private final AttachmentFailureReason reason;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedDraftCopyException(AttachmentFailureReason reason, String message) {
        super(message);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        this.reason = reason;
    }

    public final AttachmentFailureReason getReason() {
        return this.reason;
    }
}
