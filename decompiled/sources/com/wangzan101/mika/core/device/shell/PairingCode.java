package com.wangzan101.mika.core.device.shell;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BuiltinShell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007J\u0015\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/device/shell/PairingCode;", "", "<init>", "()V", "LENGTH", "", "DASHES", "", "normalize", "input", "port", "(Ljava/lang/String;)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingCode {
    private static final String DASHES = "-－‐‑–—";
    public static final PairingCode INSTANCE = new PairingCode();
    public static final int LENGTH = 6;

    private PairingCode() {
    }

    public final Integer port(String input) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(input, "input");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) input).toString());
        if (intOrNull == null || 1 > (iIntValue = intOrNull.intValue()) || iIntValue >= 65536) {
            return null;
        }
        return intOrNull;
    }

    public final String normalize(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String str = input;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt) && !StringsKt.contains$default((CharSequence) DASHES, cCharAt, false, 2, (Object) null)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        ArrayList arrayList = new ArrayList(string.length());
        for (int i2 = 0; i2 < string.length(); i2++) {
            char cCharAt2 = string.charAt(i2);
            if (65296 <= cCharAt2 && cCharAt2 < 65306) {
                cCharAt2 = (char) (cCharAt2 - 65248);
            }
            arrayList.add(Character.valueOf(cCharAt2));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() != 6) {
            return null;
        }
        String str2 = strJoinToString$default;
        for (int i3 = 0; i3 < str2.length(); i3++) {
            char cCharAt3 = str2.charAt(i3);
            if ('0' > cCharAt3 || cCharAt3 >= ':') {
                return null;
            }
        }
        return strJoinToString$default;
    }
}
