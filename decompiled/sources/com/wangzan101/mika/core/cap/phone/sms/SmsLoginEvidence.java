package com.wangzan101.mika.core.cap.phone.sms;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.io.IOException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SmsLoginAutomation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginEvidence;", "", "<init>", "()V", "outcome", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginOutcome;", Scopes.PROFILE, "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "code", "", "containsCode", "", "text", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginEvidence {
    public static final SmsLoginEvidence INSTANCE = new SmsLoginEvidence();

    private SmsLoginEvidence() {
    }

    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0134  */
    /* JADX WARN: Code duplicated, block: B:61:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0194  */
    /* JADX WARN: Code duplicated, block: B:79:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x012e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0166 A[SYNTHETIC] */
    public final SmsLoginOutcome outcome(SmsLoginProfile profile, ScreenSnapshot screen, char[] code) {
        ArrayList arrayList;
        UiElement uiElement;
        ArrayList arrayList2;
        String name;
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(code, "code");
        if (profile.getValid() && Intrinsics.areEqual(screen.getPackageName(), profile.getApp()) && !screen.getProtected() && !screen.getChangedDuringRead() && screen.getHasWindow()) {
            List<UiWindowTree> windows = screen.getWindows();
            if (!(windows instanceof Collection) || !windows.isEmpty()) {
                for (UiWindowTree uiWindowTree : windows) {
                    if (!Intrinsics.areEqual(uiWindowTree.getType(), "application") || Intrinsics.areEqual(uiWindowTree.getPackageName(), profile.getApp())) {
                    }
                }
            }
            String str = CollectionsKt.joinToString$default(screen.getElements(), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginEvidence$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SmsLoginEvidence.outcome$lambda$1((UiElement) obj);
                }
            }, 30, null) + screen.getWindows();
            String str2 = str;
            if (new Regex("验证码错误|验证码已过期|验证码失效|登录失败|incorrect code|invalid code|expired code", RegexOption.IGNORE_CASE).containsMatchIn(str2)) {
                return SmsLoginOutcome.Rejected;
            }
            if (new Regex("支付|付款|转账|改密|重置密码|找回密码|身份核验|安全验证|风险验证|payment|password reset", RegexOption.IGNORE_CASE).containsMatchIn(str2)) {
                return SmsLoginOutcome.Unsafe;
            }
            List<UiElement> elements = screen.getElements();
            if (!(elements instanceof Collection) || !elements.isEmpty()) {
                for (UiElement uiElement2 : elements) {
                    if (Intrinsics.areEqual(uiElement2.getResourceId(), profile.getCodeField()) || Intrinsics.areEqual(uiElement2.getResourceId(), profile.getLoginButton()) || uiElement2.getSecret()) {
                    }
                }
                if (!containsCode(str, code)) {
                    List<UiElement> elements2 = screen.getElements();
                    arrayList = new ArrayList();
                    for (Object obj : elements2) {
                        if (Intrinsics.areEqual(((UiElement) obj).getResourceId(), profile.getSuccessView())) {
                            arrayList.add(obj);
                        }
                    }
                    uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
                    List<UiElement> elements3 = screen.getElements();
                    arrayList2 = new ArrayList();
                    for (Object obj2 : elements3) {
                        if (Intrinsics.areEqual(((UiElement) obj2).getResourceId(), profile.getSuccessAccountView())) {
                            arrayList2.add(obj2);
                        }
                    }
                    UiElement uiElement3 = (UiElement) CollectionsKt.singleOrNull((List) arrayList2);
                    if (uiElement != null) {
                        name = uiElement.getName();
                    } else {
                        name = null;
                    }
                    return (Intrinsics.areEqual(name, profile.getSuccessText()) || uiElement3 == null || !profile.getScope().accountMatches(uiElement3.getName())) ? SmsLoginOutcome.Pending : SmsLoginOutcome.Verified;
                }
            } else if (!containsCode(str, code)) {
                List<UiElement> elements4 = screen.getElements();
                arrayList = new ArrayList();
                while (r10.hasNext()) {
                    if (Intrinsics.areEqual(((UiElement) obj).getResourceId(), profile.getSuccessView())) {
                        arrayList.add(obj);
                    }
                }
                uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
                List<UiElement> elements5 = screen.getElements();
                arrayList2 = new ArrayList();
                while (r12.hasNext()) {
                    if (Intrinsics.areEqual(((UiElement) obj2).getResourceId(), profile.getSuccessAccountView())) {
                        arrayList2.add(obj2);
                    }
                }
                UiElement uiElement4 = (UiElement) CollectionsKt.singleOrNull((List) arrayList2);
                if (uiElement != null) {
                    name = uiElement.getName();
                } else {
                    name = null;
                }
                if (Intrinsics.areEqual(name, profile.getSuccessText())) {
                }
            }
            return SmsLoginOutcome.Pending;
        }
        return SmsLoginOutcome.Unsafe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence outcome$lambda$1(UiElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String name = it.getName();
        String placeholder = it.getPlaceholder();
        if (placeholder == null) {
            placeholder = "";
        }
        return name + StringUtils.SPACE + placeholder;
    }

    public final boolean containsCode(String text, char[] code) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(code, "code");
        String strNormalize = Normalizer.normalize(text, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "normalize(...)");
        String str = strNormalize;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return StringsKt.contains$default((CharSequence) sb.toString(), (CharSequence) new String(code), false, 2, (Object) null);
    }
}
