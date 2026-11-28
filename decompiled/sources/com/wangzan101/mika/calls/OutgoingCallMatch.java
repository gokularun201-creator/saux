package com.wangzan101.mika.calls;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OutgoingCallMatch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/calls/OutgoingCallMatch;", "", "<init>", "()V", "matches", "", "requestedNumber", "", "observedNumber", "direction", "Lcom/wangzan101/mika/calls/CallDirection;", "accountMatches", "requestedToken", "observedToken", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OutgoingCallMatch {
    public static final int $stable = 0;
    public static final OutgoingCallMatch INSTANCE = new OutgoingCallMatch();

    private OutgoingCallMatch() {
    }

    public final boolean matches(String requestedNumber, String observedNumber, CallDirection direction, boolean accountMatches, String requestedToken, String observedToken) {
        String str;
        String strIncomingMatchKey;
        if (direction != CallDirection.OUTGOING || !accountMatches || (str = requestedToken) == null || StringsKt.isBlank(str) || !Intrinsics.areEqual(observedToken, requestedToken) || requestedNumber == null || observedNumber == null || CallPolicy.INSTANCE.outgoingNumber(requestedNumber) == null || CallPolicy.INSTANCE.outgoingNumber(observedNumber) == null || (strIncomingMatchKey = CallPolicy.INSTANCE.incomingMatchKey(requestedNumber)) == null) {
            return false;
        }
        return Intrinsics.areEqual(strIncomingMatchKey, CallPolicy.INSTANCE.incomingMatchKey(observedNumber));
    }
}
