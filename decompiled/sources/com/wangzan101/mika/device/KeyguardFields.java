package com.wangzan101.mika.device;

import androidx.autofill.HintConstants;
import com.wangzan101.mika.core.device.CredentialKind;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KeyguardFields.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005J!\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u0017¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/device/KeyguardFields;", "", "<init>", "()V", "matches", "", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "id", "", "className", HintConstants.AUTOFILL_HINT_PASSWORD, "editable", "numeric", "untyped", "digitPad", "digitKey", "", "text", "description", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Character;", "isDigitPad", "keys", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyguardFields {
    public static final int $stable = 0;
    public static final KeyguardFields INSTANCE = new KeyguardFields();

    /* JADX INFO: compiled from: KeyguardFields.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CredentialKind.values().length];
            try {
                iArr[CredentialKind.Pin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CredentialKind.Password.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private KeyguardFields() {
    }

    public final boolean matches(CredentialKind kind, String id, String className, boolean password, boolean editable, boolean numeric, boolean untyped, boolean digitPad) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(className, "className");
        if (!password || !StringsKt.startsWith$default(id, "com.android.systemui:id/", false, 2, (Object) null)) {
            return false;
        }
        String lowerCase = id.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "sim", false, 2, (Object) null)) {
            return false;
        }
        boolean z = Intrinsics.areEqual(id, "com.android.systemui:id/pinEntry") && Intrinsics.areEqual(className, "com.android.keyguard.PasswordTextView");
        boolean z2 = numeric || (untyped && digitPad);
        int i = WhenMappings.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!editable || z2) {
                return false;
            }
        } else if (!z && (!editable || !z2)) {
            return false;
        }
        return true;
    }

    public final Character digitKey(String text, String description) {
        Character chValueOf;
        char cCharAt;
        Iterator it = CollectionsKt.listOfNotNull((Object[]) new String[]{text, description}).iterator();
        do {
            chValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            String string = StringsKt.trim((CharSequence) it.next()).toString();
            if (string.length() <= 0 || '0' > (cCharAt = string.charAt(0)) || cCharAt >= ':' || (string.length() != 1 && Character.isLetterOrDigit(string.charAt(1)))) {
                string = null;
            }
            if (string != null) {
                chValueOf = Character.valueOf(string.charAt(0));
            }
        } while (chValueOf == null);
        return chValueOf;
    }

    public final boolean isDigitPad(Set<Character> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Iterable charRange = new CharRange('0', '9');
        if ((charRange instanceof Collection) && ((Collection) charRange).isEmpty()) {
            return true;
        }
        Iterator it = charRange.iterator();
        while (it.hasNext()) {
            if (!keys.contains(Character.valueOf(((CharIterator) it).nextChar()))) {
                return false;
            }
        }
        return true;
    }
}
