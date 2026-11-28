package com.wangzan101.mika.device;

import androidx.core.os.EnvironmentCompat;
import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KeyguardDiagnostics.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J6\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fJ0\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fJL\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardDiagnostics;", "", "<init>", "()V", "name", "", "value", "", "window", "index", "", "focused", "", "passwordNodes", "digits", "padKeys", "pinLayout", "windowInfo", "type", "packageName", "active", "field", "id", "className", "editable", "numeric", "untyped", "digitPad", "match", "Lcom/wangzan101/mika/core/device/CredentialKind;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyguardDiagnostics {
    public static final int $stable = 0;
    public static final KeyguardDiagnostics INSTANCE = new KeyguardDiagnostics();

    private KeyguardDiagnostics() {
    }

    public final String name(CharSequence value) {
        String string = value != null ? value.toString() : null;
        if (string == null) {
            string = "";
        }
        String strTake = StringsKt.take(string, 160);
        ArrayList arrayList = new ArrayList(strTake.length());
        for (int i = 0; i < strTake.length(); i++) {
            char cCharAt = strTake.charAt(i);
            if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && !StringsKt.contains$default((CharSequence) "_.$:/-", cCharAt, false, 2, (Object) null)))) {
                cCharAt = '_';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return strJoinToString$default;
    }

    public final String window(int index, boolean focused, int passwordNodes, int digits, int padKeys, boolean pinLayout) {
        return "window[index=" + index + ",focused=" + focused + ",password_nodes=" + passwordNodes + ",digits=" + digits + ",pad_keys=" + padKeys + ",pin_layout=" + pinLayout + "]";
    }

    public final String windowInfo(int index, int type, CharSequence packageName, boolean focused, boolean active) {
        return "window_info[index=" + index + ",type=" + type + ",package=" + name(packageName) + ",focused=" + focused + ",active=" + active + "]";
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public final String field(CharSequence id, CharSequence className, boolean editable, boolean numeric, boolean untyped, boolean digitPad, boolean focused, CredentialKind match) {
        String lowerCase;
        String strName;
        String strName2 = name(id);
        String strName3 = name(className);
        if (match == null || (strName = match.name()) == null) {
            lowerCase = ProviderStore.USE_NONE;
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = ProviderStore.USE_NONE;
            }
        }
        return "field[id=" + strName2 + ",class=" + strName3 + ",editable=" + editable + ",numeric=" + numeric + ",untyped=" + untyped + ",digit_pad=" + digitPad + ",focused=" + focused + ",match=" + lowerCase + "]";
    }
}
