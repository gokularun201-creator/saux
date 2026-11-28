package com.wangzan101.mika.personal;

import android.graphics.Bitmap;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/personal/PersonalPhonePreview;", "", TerminalActivity.EXTRA_CONVERSATION, "", "frame", "Landroid/graphics/Bitmap;", "<init>", "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "getConversationId", "()Ljava/lang/String;", "getFrame", "()Landroid/graphics/Bitmap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PersonalPhonePreview {
    public static final int $stable = 8;
    private final String conversationId;
    private final Bitmap frame;

    public static /* synthetic */ PersonalPhonePreview copy$default(PersonalPhonePreview personalPhonePreview, String str, Bitmap bitmap, int i, Object obj) {
        if ((i & 1) != 0) {
            str = personalPhonePreview.conversationId;
        }
        if ((i & 2) != 0) {
            bitmap = personalPhonePreview.frame;
        }
        return personalPhonePreview.copy(str, bitmap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getFrame() {
        return this.frame;
    }

    public final PersonalPhonePreview copy(String conversationId, Bitmap frame) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new PersonalPhonePreview(conversationId, frame);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalPhonePreview)) {
            return false;
        }
        PersonalPhonePreview personalPhonePreview = (PersonalPhonePreview) other;
        return Intrinsics.areEqual(this.conversationId, personalPhonePreview.conversationId) && Intrinsics.areEqual(this.frame, personalPhonePreview.frame);
    }

    public int hashCode() {
        return (this.conversationId.hashCode() * 31) + this.frame.hashCode();
    }

    public String toString() {
        return "PersonalPhonePreview(conversationId=" + this.conversationId + ", frame=" + this.frame + ")";
    }

    public PersonalPhonePreview(String conversationId, Bitmap frame) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.conversationId = conversationId;
        this.frame = frame;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final Bitmap getFrame() {
        return this.frame;
    }
}
