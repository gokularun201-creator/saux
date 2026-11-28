package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "", "sender", "", "signature", "accountMarker", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSender", "()Ljava/lang/String;", "getSignature", "getAccountMarker", "valid", "", "getValid", "()Z", "accountMatches", "text", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginScope {
    private final String accountMarker;
    private final String sender;
    private final String signature;

    public SmsLoginScope(String sender, String signature, String accountMarker) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(accountMarker, "accountMarker");
        this.sender = sender;
        this.signature = signature;
        this.accountMarker = accountMarker;
    }

    public final String getAccountMarker() {
        return this.accountMarker;
    }

    public final String getSender() {
        return this.sender;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final boolean getValid() {
        int length;
        if (!new Regex("[+A-Za-z0-9]{3,24}").matches(this.sender) || 2 > (length = this.signature.length()) || length >= 31) {
            return false;
        }
        String str = this.signature;
        for (int i = 0; i < str.length(); i++) {
            if (StringsKt.contains$default((CharSequence) "【】[]\r\n", str.charAt(i), false, 2, (Object) null)) {
                return false;
            }
        }
        return new Regex("[0-9]{4,11}").matches(this.accountMarker);
    }

    public final boolean accountMatches(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new Regex("(?<![0-9])" + Regex.INSTANCE.escape(this.accountMarker) + "(?![0-9])").containsMatchIn(text);
    }
}
