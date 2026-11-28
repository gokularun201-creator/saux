package com.wangzan101.mika.core.cap.wechat;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatOwnerCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult$Status;", "message", "", "<init>", "(Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult$Status;Ljava/lang/String;)V", "getStatus", "()Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult$Status;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Status", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WechatOwnerResult {
    private final String message;
    private final Status status;

    /* JADX INFO: compiled from: WechatOwnerCapability.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerResult$Status;", "", "<init>", "(Ljava/lang/String;I)V", "Delivered", "Uncertain", "Failed", "Unavailable", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        Delivered,
        Uncertain,
        Failed,
        Unavailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ WechatOwnerResult copy$default(WechatOwnerResult wechatOwnerResult, Status status, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            status = wechatOwnerResult.status;
        }
        if ((i & 2) != 0) {
            str = wechatOwnerResult.message;
        }
        return wechatOwnerResult.copy(status, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final WechatOwnerResult copy(Status status, String message) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new WechatOwnerResult(status, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WechatOwnerResult)) {
            return false;
        }
        WechatOwnerResult wechatOwnerResult = (WechatOwnerResult) other;
        return this.status == wechatOwnerResult.status && Intrinsics.areEqual(this.message, wechatOwnerResult.message);
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "WechatOwnerResult(status=" + this.status + ", message=" + this.message + ")";
    }

    public WechatOwnerResult(Status status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.message = str;
    }

    public /* synthetic */ WechatOwnerResult(Status status, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(status, (i & 2) != 0 ? null : str);
    }

    public final String getMessage() {
        return this.message;
    }

    public final Status getStatus() {
        return this.status;
    }
}
