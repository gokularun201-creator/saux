package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "", "<init>", "(Ljava/lang/String;I)V", "LOGGED_IN", "LOGIN_FAILED", "LOGIN_UNVERIFIED", "NO_TRUSTED_PROFILE", "DISABLED", "PERMISSION_REQUIRED", "BUSY", "UNAVAILABLE", "TARGET_UNVERIFIED", "REVOKED", "NOT_FILLED", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SmsLoginStatus {
    LOGGED_IN,
    LOGIN_FAILED,
    LOGIN_UNVERIFIED,
    NO_TRUSTED_PROFILE,
    DISABLED,
    PERMISSION_REQUIRED,
    BUSY,
    UNAVAILABLE,
    TARGET_UNVERIFIED,
    REVOKED,
    NOT_FILLED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<SmsLoginStatus> getEntries() {
        return $ENTRIES;
    }
}
