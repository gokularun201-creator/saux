package com.wangzan101.mika.core.cap.phone.sms;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ*\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginMatcher;", "", "<init>", "()V", "forbidden", "Lkotlin/text/Regex;", "codeAfter", "codeBefore", "otpField", "code", "", "scope", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "sender", "", "body", "target", "", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "pkg", "resourceId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLoginMatcher {
    public static final SmsLoginMatcher INSTANCE = new SmsLoginMatcher();
    private static final Regex forbidden = new Regex("支付|付款|转账|交易|扣款|提现|银行|改密|重置|找回|注册|绑定|解绑|注销|payment|transfer|reset|register", RegexOption.IGNORE_CASE);
    private static final Regex codeAfter = new Regex("(?:验证码|校验码)[：:是为\\s]*([0-9]{4,8})(?![0-9])");
    private static final Regex codeBefore = new Regex("(?<![0-9])([0-9]{4,8})[，,。\\s]*(?:是|为)?(?:您的)?(?:登录)?验证码");
    private static final Regex otpField = new Regex("验证码|校验码|verification.?code|otp", RegexOption.IGNORE_CASE);

    private SmsLoginMatcher() {
    }

    public final char[] code(final SmsLoginScope scope, String sender, String body) {
        int length;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(body, "body");
        if (scope.getValid() && Intrinsics.areEqual(sender, scope.getSender()) && 1 <= (length = body.length()) && length < 2001) {
            String str = body;
            if (!forbidden.containsMatchIn(str)) {
                if (!StringsKt.startsWith$default(body, "【" + scope.getSignature() + "】", false, 2, (Object) null)) {
                    if (!StringsKt.startsWith$default(body, "[" + scope.getSignature() + "]", false, 2, (Object) null)) {
                        return null;
                    }
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) "登录", false, 2, (Object) null) && scope.accountMatches(body)) {
                    List list = SequencesKt.toList(SequencesKt.plus(SequencesKt.map(Regex.findAll$default(codeAfter, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmsLoginMatcher.code$lambda$0((MatchResult) obj);
                        }
                    }), SequencesKt.map(Regex.findAll$default(codeBefore, str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmsLoginMatcher.code$lambda$1((MatchResult) obj);
                        }
                    })));
                    if (list.size() != 1 || Intrinsics.areEqual(CollectionsKt.single(list), scope.getAccountMarker()) || !Intrinsics.areEqual(SequencesKt.toList(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(new Regex("(?<![0-9])[0-9]{4,8}(?![0-9])"), str, 0, 2, null), new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SmsLoginMatcher.code$lambda$2((MatchResult) obj);
                        }
                    }), new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(SmsLoginMatcher.code$lambda$3(scope, (String) obj));
                        }
                    })), list)) {
                        return null;
                    }
                    char[] charArray = ((String) CollectionsKt.single(list)).toCharArray();
                    Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                    return charArray;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String code$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String code$lambda$1(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupValues().get(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String code$lambda$2(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean code$lambda$3(SmsLoginScope smsLoginScope, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it, smsLoginScope.getAccountMarker());
    }

    public static /* synthetic */ boolean target$default(SmsLoginMatcher smsLoginMatcher, ScreenSnapshot screenSnapshot, String str, String str2, SmsLoginScope smsLoginScope, int i, Object obj) {
        if ((i & 8) != 0) {
            smsLoginScope = null;
        }
        return smsLoginMatcher.target(screenSnapshot, str, str2, smsLoginScope);
    }

    public final boolean target(ScreenSnapshot screen, String pkg, String resourceId, SmsLoginScope scope) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        if (!Intrinsics.areEqual(screen.getPackageName(), pkg) || screen.getProtected() || screen.getChangedDuringRead() || !screen.getHasWindow() || !StringsKt.startsWith$default(resourceId, pkg + ":id/", false, 2, (Object) null)) {
            return false;
        }
        List<UiWindowTree> windows = screen.getWindows();
        if (!(windows instanceof Collection) || !windows.isEmpty()) {
            for (UiWindowTree uiWindowTree : windows) {
                if (Intrinsics.areEqual(uiWindowTree.getType(), "application") && !Intrinsics.areEqual(uiWindowTree.getPackageName(), pkg)) {
                    return false;
                }
            }
        }
        List<UiElement> elements = screen.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (Intrinsics.areEqual(((UiElement) obj).getResourceId(), resourceId)) {
                arrayList.add(obj);
            }
        }
        UiElement uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
        if (uiElement == null || !uiElement.getEditable() || uiElement.getSecret() || uiElement.getStates().contains(UiStates.DISABLED) || StringsKt.contains((CharSequence) uiElement.getRole(), (CharSequence) "WebView", true) || !otpField.containsMatchIn(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{uiElement.getName(), uiElement.getPlaceholder(), StringsKt.substringAfter$default(resourceId, ":id/", (String) null, 2, (Object) null)}), StringUtils.SPACE, null, null, 0, null, null, 62, null))) {
            return false;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(screen.getElements(), StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return SmsLoginMatcher.target$lambda$6((UiElement) obj2);
            }
        }, 30, null);
        return scope == null || (scope.getValid() && scope.accountMatches(strJoinToString$default) && StringsKt.contains$default((CharSequence) strJoinToString$default, (CharSequence) "登录", false, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence target$lambda$6(UiElement it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }
}
