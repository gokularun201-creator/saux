package com.wangzan101.mika.voice.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: VoiceModelError.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceErrorCategory;", "", "<init>", "(Ljava/lang/String;I)V", "INCOMPLETE_CONFIG", "MISSING_CREDENTIALS", "AUTH_FAILED", "UNSUPPORTED", "NETWORK", "TIMEOUT", "RATE_LIMITED", "PROTOCOL_ERROR", "SYSTEM_UNAVAILABLE", "CANCELLED", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum VoiceErrorCategory {
    INCOMPLETE_CONFIG,
    MISSING_CREDENTIALS,
    AUTH_FAILED,
    UNSUPPORTED,
    NETWORK,
    TIMEOUT,
    RATE_LIMITED,
    PROTOCOL_ERROR,
    SYSTEM_UNAVAILABLE,
    CANCELLED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<VoiceErrorCategory> getEntries() {
        return $ENTRIES;
    }
}
