package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.device.shell.PairingCode;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: PhoneSetupScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/settings/ui/ConnectPortInput;", "", "<init>", "()V", "parse", "", "text", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectPortInput {
    public static final int $stable = 0;
    public static final ConnectPortInput INSTANCE = new ConnectPortInput();

    private ConnectPortInput() {
    }

    public final Integer parse(String text) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(text, AbstractJsonLexerKt.COLON, (String) null, 2, (Object) null), (char) 65306, (String) null, 2, (Object) null);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strSubstringAfterLast$default.length(); i++) {
            char cCharAt = strSubstringAfterLast$default.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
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
        return PairingCode.INSTANCE.port(CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null));
    }
}
