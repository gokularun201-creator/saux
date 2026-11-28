package com.wangzan101.mika.cap.phone.shell;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AsciiTextKeys.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/AsciiTextKeys;", "", "<init>", "()V", "NOT_SENT", "", "DISPATCHED", "UNCONFIRMED", "supports", "", "text", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AsciiTextKeys {
    public static final int $stable = 0;
    public static final int DISPATCHED = 1;
    public static final AsciiTextKeys INSTANCE = new AsciiTextKeys();
    public static final int NOT_SENT = 0;
    public static final int UNCONFIRMED = 2;

    private AsciiTextKeys() {
    }

    public final boolean supports(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (1 > length || length >= 257) {
            return false;
        }
        String str = text;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (' ' > cCharAt || cCharAt >= 127) {
                return false;
            }
        }
        return true;
    }
}
