package com.wangzan101.mika.cap.phone.a11y;

import android.view.accessibility.AccessibilityNodeInfo;
import com.wangzan101.mika.BuildConfig;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginEvidence;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginMatcher;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginOutcome;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginScope;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0004\u0012\u00020\u00070\u000bH\u0086@¢\u0006\u0002\u0010\rJ8\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0004\u0012\u00020\u00070\u000bH\u0086@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0016J8\u0010\u0017\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0004\u0012\u00020\u00070\u000bH\u0086@¢\u0006\u0002\u0010\u0011J0\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0004\u0012\u00020\u00070\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\b\u001a\u00020\tH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0080@¢\u0006\u0004\b#\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/SmsLogin;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "prepareSmsLogin", "", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;", "authorize", "Lkotlin/Function1;", "Lkotlin/Function0;", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitSmsLogin", "code", "", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;[CLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "smsLoginOutcome", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginOutcome;", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;[CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "smsPrimaryUser", "smsPrimaryUser$app_release", "fillSmsLoginCode", "requestSmsLoginCode", "profileLoginScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "profileLoginScreen$app_release", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "smsLoginScreen", "pkg", "", "resourceId", "scope", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", "smsLoginScreen$app_release", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsLogin {
    public static final int $stable = 8;
    private final AndroidScreen screen;

    public SmsLogin(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.SmsLogin$prepareSmsLogin$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$prepareSmsLogin$2", f = "SmsLogin.kt", i = {1}, l = {18, 21}, m = "invokeSuspend", n = {"field"}, s = {"L$0"})
    static final class C09662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<Function0<Boolean>, Boolean> $authorize;
        final /* synthetic */ SmsLoginProfile $p;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09662(SmsLoginProfile smsLoginProfile, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super C09662> continuation) {
            super(2, continuation);
            this.$p = smsLoginProfile;
            this.$authorize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SmsLogin.this.new C09662(this.$p, this.$authorize, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:40:0x00cf  */
        /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
        /* JADX WARN: Code duplicated, block: B:51:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:64:0x012f  */
        /* JADX WARN: Code duplicated, block: B:66:0x0135  */
        /* JADX WARN: Code duplicated, block: B:69:0x013c  */
        /* JADX WARN: Code duplicated, block: B:73:0x0157  */
        /* JADX WARN: Code duplicated, block: B:75:0x0163  */
        /* JADX WARN: Code duplicated, block: B:86:0x0193  */
        /* JADX WARN: Code duplicated, block: B:93:0x0166 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            UiElement uiElement;
            AndroidScreen.Field.Found found;
            final AccessibilityNodeInfo node;
            CharSequence packageName;
            String string;
            boolean hint;
            String string2;
            String str;
            StringBuilder sb;
            int length;
            int i;
            String string3;
            char cCharAt;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            boolean zBooleanValue = true;
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    uiElement = (UiElement) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (obj instanceof AndroidScreen.Field.Found) {
                    found = (AndroidScreen.Field.Found) obj;
                } else {
                    found = null;
                }
                if (found == null) {
                    return Boxing.boxBoolean(false);
                }
                node = found.getNode();
                if (found.getRelocatedTo() == null && !SmsLogin.this.screen.inWebView$app_release(node) && !node.isPassword()) {
                    packageName = node.getPackageName();
                    if (packageName != null) {
                        string = packageName.toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(string, this.$p.getApp()) && Intrinsics.areEqual(node.getViewIdResourceName(), this.$p.getAccountField()) && node.refresh() && node.isEnabled()) {
                        hint = uiElement.getHint();
                        string2 = "";
                        if (!hint) {
                            CharSequence text = node.getText();
                            String string4 = text != null ? text.toString() : null;
                            string2 = StringsKt.trim((CharSequence) (string4 != null ? string4 : "")).toString();
                        }
                        str = string2;
                        sb = new StringBuilder();
                        length = str.length();
                        for (i = 0; i < length; i++) {
                            cCharAt = str.charAt(i);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            }
                        }
                        string3 = sb.toString();
                        if (str.length() <= 0 && !Intrinsics.areEqual(string3, this.$p.getAccount())) {
                            return Boxing.boxBoolean(false);
                        }
                        if (!Intrinsics.areEqual(string3, this.$p.getAccount())) {
                            Function1<Function0<Boolean>, Boolean> function1 = this.$authorize;
                            final SmsLogin smsLogin = SmsLogin.this;
                            final SmsLoginProfile smsLoginProfile = this.$p;
                            zBooleanValue = function1.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$prepareSmsLogin$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(SmsLogin.C09662.invokeSuspend$lambda$1(smsLogin, node, smsLoginProfile));
                                }
                            }).booleanValue();
                        }
                        return Boxing.boxBoolean(zBooleanValue);
                    }
                }
                return Boxing.boxBoolean(false);
            }
            ResultKt.throwOnFailure(obj);
            if (!SmsLogin.this.smsPrimaryUser$app_release()) {
                return Boxing.boxBoolean(false);
            }
            this.label = 1;
            obj = SmsLogin.this.screen.smsSnapshot$app_release(true, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
            if (!SmsLoginMatcher.target$default(SmsLoginMatcher.INSTANCE, screenSnapshot, this.$p.getApp(), this.$p.getCodeField(), null, 8, null)) {
                return Boxing.boxBoolean(false);
            }
            List<UiElement> elements = screenSnapshot.getElements();
            SmsLoginProfile smsLoginProfile2 = this.$p;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : elements) {
                if (Intrinsics.areEqual(((UiElement) obj2).getResourceId(), smsLoginProfile2.getAccountField())) {
                    arrayList.add(obj2);
                }
            }
            UiElement uiElement2 = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
            if (uiElement2 == null) {
                return Boxing.boxBoolean(false);
            }
            this.L$0 = uiElement2;
            this.label = 2;
            obj = SmsLogin.this.screen.findField$app_release(uiElement2.getRef(), screenSnapshot.getSnapshotId(), false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            uiElement = uiElement2;
            if (obj instanceof AndroidScreen.Field.Found) {
                found = (AndroidScreen.Field.Found) obj;
            } else {
                found = null;
            }
            if (found == null) {
                return Boxing.boxBoolean(false);
            }
            node = found.getNode();
            if (found.getRelocatedTo() == null) {
                packageName = node.getPackageName();
                if (packageName != null) {
                    string = packageName.toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, this.$p.getApp())) {
                    hint = uiElement.getHint();
                    string2 = "";
                    if (!hint) {
                        CharSequence text2 = node.getText();
                        if (text2 != null) {
                        }
                        string2 = StringsKt.trim((CharSequence) (string4 != null ? string4 : "")).toString();
                    }
                    str = string2;
                    sb = new StringBuilder();
                    length = str.length();
                    while (i < length) {
                        cCharAt = str.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    string3 = sb.toString();
                    if (str.length() <= 0) {
                    }
                    if (!Intrinsics.areEqual(string3, this.$p.getAccount())) {
                        Function1<Function0<Boolean>, Boolean> function2 = this.$authorize;
                        final SmsLogin smsLogin2 = SmsLogin.this;
                        final SmsLoginProfile smsLoginProfile3 = this.$p;
                        zBooleanValue = function2.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$prepareSmsLogin$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(SmsLogin.C09662.invokeSuspend$lambda$1(smsLogin2, node, smsLoginProfile3));
                            }
                        }).booleanValue();
                    }
                    return Boxing.boxBoolean(zBooleanValue);
                }
            }
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(SmsLogin smsLogin, AccessibilityNodeInfo accessibilityNodeInfo, SmsLoginProfile smsLoginProfile) {
            return smsLogin.screen.setText$app_release(accessibilityNodeInfo, smsLoginProfile.getAccount());
        }
    }

    public final Object prepareSmsLogin(SmsLoginProfile smsLoginProfile, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09662(smsLoginProfile, function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.SmsLogin$submitSmsLogin$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$submitSmsLogin$2", f = "SmsLogin.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    static final class C09692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<Function0<Boolean>, Boolean> $authorize;
        final /* synthetic */ char[] $code;
        final /* synthetic */ SmsLoginProfile $p;
        int label;
        final /* synthetic */ SmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09692(SmsLoginProfile smsLoginProfile, SmsLogin smsLogin, char[] cArr, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super C09692> continuation) {
            super(2, continuation);
            this.$p = smsLoginProfile;
            this.this$0 = smsLogin;
            this.$code = cArr;
            this.$authorize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09692(this.$p, this.this$0, this.$code, this.$authorize, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Pair<AccessibilityNodeInfo, String> pairResolve$app_release;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SmsLoginScope smsLoginScope = new SmsLoginScope(this.$p.getSender(), this.$p.getSignature(), this.$p.getAccount());
                this.label = 1;
                obj = this.this$0.smsLoginScreen$app_release(this.$p.getApp(), this.$p.getCodeField(), smsLoginScope, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
            if (screenSnapshot == null) {
                return Boxing.boxBoolean(false);
            }
            List<UiElement> elements = screenSnapshot.getElements();
            SmsLoginProfile smsLoginProfile = this.$p;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : elements) {
                if (Intrinsics.areEqual(((UiElement) obj2).getResourceId(), smsLoginProfile.getAccountField())) {
                    arrayList.add(obj2);
                }
            }
            UiElement uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
            if (uiElement == null) {
                return Boxing.boxBoolean(false);
            }
            String name = uiElement.getName();
            StringBuilder sb = new StringBuilder();
            int length = name.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = name.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            if (!Intrinsics.areEqual(sb.toString(), this.$p.getAccount())) {
                return Boxing.boxBoolean(false);
            }
            List<UiElement> elements2 = screenSnapshot.getElements();
            SmsLoginProfile smsLoginProfile2 = this.$p;
            boolean z = false;
            Object obj3 = null;
            for (Object obj4 : elements2) {
                if (Intrinsics.areEqual(((UiElement) obj4).getResourceId(), smsLoginProfile2.getCodeField())) {
                    if (z) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    z = true;
                    obj3 = obj4;
                }
            }
            if (z) {
                String name2 = ((UiElement) obj3).getName();
                StringBuilder sb2 = new StringBuilder();
                int length2 = name2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    char cCharAt2 = name2.charAt(i3);
                    if (Character.isDigit(cCharAt2)) {
                        sb2.append(cCharAt2);
                    }
                }
                if (!Intrinsics.areEqual(sb2.toString(), new String(this.$code))) {
                    return Boxing.boxBoolean(false);
                }
                List<UiElement> elements3 = screenSnapshot.getElements();
                SmsLoginProfile smsLoginProfile3 = this.$p;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : elements3) {
                    if (Intrinsics.areEqual(((UiElement) obj5).getResourceId(), smsLoginProfile3.getLoginButton())) {
                        arrayList2.add(obj5);
                    }
                }
                UiElement uiElement2 = (UiElement) CollectionsKt.singleOrNull((List) arrayList2);
                if (uiElement2 != null && new Regex("^(?:登录|登 录|登入|sign in|log in)$", RegexOption.IGNORE_CASE).matches(StringsKt.trim((CharSequence) uiElement2.getName()).toString()) && (pairResolve$app_release = this.this$0.screen.resolve$app_release(uiElement2.getRef(), screenSnapshot.getSnapshotId())) != null) {
                    final AccessibilityNodeInfo accessibilityNodeInfoComponent1 = pairResolve$app_release.component1();
                    if (pairResolve$app_release.component2() == null && !this.this$0.screen.inWebView$app_release(accessibilityNodeInfoComponent1)) {
                        CharSequence packageName = accessibilityNodeInfoComponent1.getPackageName();
                        if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$p.getApp()) && Intrinsics.areEqual(accessibilityNodeInfoComponent1.getViewIdResourceName(), this.$p.getLoginButton())) {
                            return this.$authorize.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$submitSmsLogin$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(SmsLogin.C09692.invokeSuspend$lambda$4(accessibilityNodeInfoComponent1));
                                }
                            });
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                return Boxing.boxBoolean(false);
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$4(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.refresh() && accessibilityNodeInfo.isEnabled() && accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.performAction(16);
        }
    }

    public final Object submitSmsLogin(SmsLoginProfile smsLoginProfile, char[] cArr, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09692(smsLoginProfile, this, cArr, function1, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.SmsLogin$smsLoginOutcome$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$smsLoginOutcome$2", f = "SmsLogin.kt", i = {}, l = {48, BuildConfig.VERSION_CODE, CapsuleController.PILL_DP}, m = "invokeSuspend", n = {}, s = {})
    static final class C09682 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmsLoginOutcome>, Object> {
        final /* synthetic */ char[] $code;
        final /* synthetic */ SmsLoginProfile $p;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09682(SmsLoginProfile smsLoginProfile, char[] cArr, Continuation<? super C09682> continuation) {
            super(2, continuation);
            this.$p = smsLoginProfile;
            this.$code = cArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SmsLogin.this.new C09682(this.$p, this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmsLoginOutcome> continuation) {
            return ((C09682) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007c  */
        /* JADX WARN: Code duplicated, block: B:29:0x007f  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            SmsLoginEvidence smsLoginEvidence;
            SmsLoginProfile smsLoginProfile;
            Object objSmsSnapshot$app_release;
            SmsLoginProfile smsLoginProfile2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    list = (List) obj;
                    if (list == null) {
                        return SmsLoginOutcome.Pending;
                    }
                    if (SmsLoginEvidence.INSTANCE.containsCode(CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$smsLoginOutcome$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return SmsLogin.C09682.invokeSuspend$lambda$0((VisibleTextLine) obj2);
                        }
                    }, 30, null), this.$code)) {
                        return SmsLoginOutcome.Pending;
                    }
                    smsLoginEvidence = SmsLoginEvidence.INSTANCE;
                    smsLoginProfile = this.$p;
                    this.L$0 = smsLoginEvidence;
                    this.L$1 = smsLoginProfile;
                    this.label = 3;
                    objSmsSnapshot$app_release = SmsLogin.this.screen.smsSnapshot$app_release(false, this);
                    if (objSmsSnapshot$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    smsLoginProfile2 = smsLoginProfile;
                    obj = objSmsSnapshot$app_release;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    smsLoginProfile2 = (SmsLoginProfile) this.L$1;
                    smsLoginEvidence = (SmsLoginEvidence) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return smsLoginEvidence.outcome(smsLoginProfile2, (ScreenSnapshot) obj, this.$code);
            }
            ResultKt.throwOnFailure(obj);
            if (!SmsLogin.this.smsPrimaryUser$app_release()) {
                return SmsLoginOutcome.Unsafe;
            }
            this.label = 1;
            obj = SmsLogin.this.screen.smsSnapshot$app_release(false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SmsLoginOutcome smsLoginOutcomeOutcome = SmsLoginEvidence.INSTANCE.outcome(this.$p, (ScreenSnapshot) obj, this.$code);
            if (smsLoginOutcomeOutcome != SmsLoginOutcome.Verified) {
                return smsLoginOutcomeOutcome;
            }
            this.label = 2;
            obj = TimeoutKt.withTimeoutOrNull(2000L, new SmsLogin$smsLoginOutcome$2$lines$1(SmsLogin.this, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = (List) obj;
            if (list == null) {
                return SmsLoginOutcome.Pending;
            }
            if (SmsLoginEvidence.INSTANCE.containsCode(CollectionsKt.joinToString$default(list, StringUtils.SPACE, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$smsLoginOutcome$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return SmsLogin.C09682.invokeSuspend$lambda$0((VisibleTextLine) obj2);
                }
            }, 30, null), this.$code)) {
                return SmsLoginOutcome.Pending;
            }
            smsLoginEvidence = SmsLoginEvidence.INSTANCE;
            smsLoginProfile = this.$p;
            this.L$0 = smsLoginEvidence;
            this.L$1 = smsLoginProfile;
            this.label = 3;
            objSmsSnapshot$app_release = SmsLogin.this.screen.smsSnapshot$app_release(false, this);
            if (objSmsSnapshot$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            smsLoginProfile2 = smsLoginProfile;
            obj = objSmsSnapshot$app_release;
            return smsLoginEvidence.outcome(smsLoginProfile2, (ScreenSnapshot) obj, this.$code);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence invokeSuspend$lambda$0(VisibleTextLine visibleTextLine) {
            return visibleTextLine.getText();
        }
    }

    public final Object smsLoginOutcome(SmsLoginProfile smsLoginProfile, char[] cArr, Continuation<? super SmsLoginOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09682(smsLoginProfile, cArr, null), continuation);
    }

    public final boolean smsPrimaryUser$app_release() {
        Object objM9749constructorimpl;
        if (!this.screen.getHasDisplay$app_release()) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SmsLogin smsLogin = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        return iIntValue >= 0 && this.screen.userOf$app_release(iIntValue) == 0;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.SmsLogin$fillSmsLoginCode$2, reason: invalid class name */
    /* JADX INFO: compiled from: SmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$fillSmsLoginCode$2", f = "SmsLogin.kt", i = {0, 0, 1, 1}, l = {69, 71}, m = "invokeSuspend", n = {"pkg", "resourceId", "pkg", "resourceId"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<Function0<Boolean>, Boolean> $authorize;
        final /* synthetic */ char[] $code;
        final /* synthetic */ SmsLoginProfile $p;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(SmsLoginProfile smsLoginProfile, SmsLogin smsLogin, Function1<? super Function0<Boolean>, Boolean> function1, char[] cArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = smsLoginProfile;
            this.this$0 = smsLogin;
            this.$authorize = function1;
            this.$code = cArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$p, this.this$0, this.$authorize, this.$code, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:37:0x00be  */
        /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String codeField;
            String str;
            String str2;
            String str3;
            AndroidScreen.Field.Found found;
            final AccessibilityNodeInfo node;
            CharSequence packageName;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    codeField = (String) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) this.L$1;
                    str3 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (obj instanceof AndroidScreen.Field.Found) {
                    found = (AndroidScreen.Field.Found) obj;
                } else {
                    found = null;
                }
                if (found == null) {
                    return Boxing.boxBoolean(false);
                }
                node = found.getNode();
                if (found.getRelocatedTo() == null && !this.this$0.screen.inWebView$app_release(node) && !node.isPassword()) {
                    packageName = node.getPackageName();
                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, str3) && Intrinsics.areEqual(node.getViewIdResourceName(), str2)) {
                        Function1<Function0<Boolean>, Boolean> function1 = this.$authorize;
                        final SmsLogin smsLogin = this.this$0;
                        final char[] cArr = this.$code;
                        return function1.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$fillSmsLoginCode$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(SmsLogin.AnonymousClass2.invokeSuspend$lambda$1(node, smsLogin, cArr));
                            }
                        });
                    }
                }
                return Boxing.boxBoolean(false);
            }
            ResultKt.throwOnFailure(obj);
            String app = this.$p.getApp();
            codeField = this.$p.getCodeField();
            this.L$0 = app;
            this.L$1 = codeField;
            this.label = 1;
            Object objProfileLoginScreen$app_release = this.this$0.profileLoginScreen$app_release(this.$p, this);
            if (objProfileLoginScreen$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = app;
            obj = objProfileLoginScreen$app_release;
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
            if (screenSnapshot == null) {
                return Boxing.boxBoolean(false);
            }
            Object obj2 = null;
            boolean z = false;
            for (Object obj3 : screenSnapshot.getElements()) {
                if (Intrinsics.areEqual(((UiElement) obj3).getResourceId(), codeField)) {
                    if (z) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    z = true;
                    obj2 = obj3;
                }
            }
            if (z) {
                this.L$0 = str;
                this.L$1 = codeField;
                this.label = 2;
                obj = this.this$0.screen.findField$app_release(((UiElement) obj2).getRef(), screenSnapshot.getSnapshotId(), false, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = codeField;
                str3 = str;
                if (obj instanceof AndroidScreen.Field.Found) {
                    found = (AndroidScreen.Field.Found) obj;
                } else {
                    found = null;
                }
                if (found == null) {
                    return Boxing.boxBoolean(false);
                }
                node = found.getNode();
                if (found.getRelocatedTo() == null) {
                    packageName = node.getPackageName();
                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, str3)) {
                        Function1<Function0<Boolean>, Boolean> function2 = this.$authorize;
                        final SmsLogin smsLogin2 = this.this$0;
                        final char[] cArr2 = this.$code;
                        return function2.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$fillSmsLoginCode$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(SmsLogin.AnonymousClass2.invokeSuspend$lambda$1(node, smsLogin2, cArr2));
                            }
                        });
                    }
                }
                return Boxing.boxBoolean(false);
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(AccessibilityNodeInfo accessibilityNodeInfo, SmsLogin smsLogin, char[] cArr) {
            if (accessibilityNodeInfo.refresh() && smsLogin.screen.visibleInputTarget$app_release(accessibilityNodeInfo) && accessibilityNodeInfo.isEnabled()) {
                return smsLogin.screen.setText$app_release(accessibilityNodeInfo, new String(cArr));
            }
            return false;
        }
    }

    public final Object fillSmsLoginCode(SmsLoginProfile smsLoginProfile, char[] cArr, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(smsLoginProfile, this, function1, cArr, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.SmsLogin$requestSmsLoginCode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.SmsLogin$requestSmsLoginCode$2", f = "SmsLogin.kt", i = {0, 0}, l = {86}, m = "invokeSuspend", n = {"pkg", "sendButtonId"}, s = {"L$0", "L$1"})
    static final class C09672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function1<Function0<Boolean>, Boolean> $authorize;
        final /* synthetic */ SmsLoginProfile $p;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09672(SmsLoginProfile smsLoginProfile, SmsLogin smsLogin, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super C09672> continuation) {
            super(2, continuation);
            this.$p = smsLoginProfile;
            this.this$0 = smsLogin;
            this.$authorize = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09672(this.$p, this.this$0, this.$authorize, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09672) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            String app;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                app = this.$p.getApp();
                String sendButton = this.$p.getSendButton();
                this.L$0 = app;
                this.L$1 = sendButton;
                this.label = 1;
                Object objProfileLoginScreen$app_release = this.this$0.profileLoginScreen$app_release(this.$p, this);
                if (objProfileLoginScreen$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = sendButton;
                obj = objProfileLoginScreen$app_release;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                app = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ScreenSnapshot screenSnapshot = (ScreenSnapshot) obj;
            if (screenSnapshot == null) {
                return Boxing.boxBoolean(false);
            }
            if (!StringsKt.startsWith$default(str, app + ":id/", false, 2, (Object) null)) {
                return Boxing.boxBoolean(false);
            }
            List<UiElement> elements = screenSnapshot.getElements();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : elements) {
                if (Intrinsics.areEqual(((UiElement) obj2).getResourceId(), str)) {
                    arrayList.add(obj2);
                }
            }
            UiElement uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
            if (uiElement == null) {
                return Boxing.boxBoolean(false);
            }
            if (uiElement.getClickable() && !uiElement.getEditable() && new Regex("获取验证码|发送验证码|重新获取|重新发送|send.?code|resend", RegexOption.IGNORE_CASE).containsMatchIn(uiElement.getName())) {
                Pair<AccessibilityNodeInfo, String> pairResolve$app_release = this.this$0.screen.resolve$app_release(uiElement.getRef(), screenSnapshot.getSnapshotId());
                if (pairResolve$app_release == null) {
                    return Boxing.boxBoolean(false);
                }
                final AccessibilityNodeInfo accessibilityNodeInfoComponent1 = pairResolve$app_release.component1();
                if (pairResolve$app_release.component2() == null && !this.this$0.screen.inWebView$app_release(accessibilityNodeInfoComponent1)) {
                    CharSequence packageName = accessibilityNodeInfoComponent1.getPackageName();
                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, app) && Intrinsics.areEqual(accessibilityNodeInfoComponent1.getViewIdResourceName(), str)) {
                        return this.$authorize.invoke(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.SmsLogin$requestSmsLoginCode$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(SmsLogin.C09672.invokeSuspend$lambda$1(accessibilityNodeInfoComponent1));
                            }
                        });
                    }
                }
                return Boxing.boxBoolean(false);
            }
            return Boxing.boxBoolean(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.refresh() && accessibilityNodeInfo.isEnabled() && accessibilityNodeInfo.isVisibleToUser() && accessibilityNodeInfo.isClickable() && accessibilityNodeInfo.performAction(16);
        }
    }

    public final Object requestSmsLoginCode(SmsLoginProfile smsLoginProfile, Function1<? super Function0<Boolean>, Boolean> function1, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09672(smsLoginProfile, this, function1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object profileLoginScreen$app_release(SmsLoginProfile smsLoginProfile, Continuation<? super ScreenSnapshot> continuation) throws IOException {
        SmsLogin$profileLoginScreen$1 smsLogin$profileLoginScreen$1;
        if (continuation instanceof SmsLogin$profileLoginScreen$1) {
            smsLogin$profileLoginScreen$1 = (SmsLogin$profileLoginScreen$1) continuation;
            if ((smsLogin$profileLoginScreen$1.label & Integer.MIN_VALUE) != 0) {
                smsLogin$profileLoginScreen$1.label -= Integer.MIN_VALUE;
            } else {
                smsLogin$profileLoginScreen$1 = new SmsLogin$profileLoginScreen$1(this, continuation);
            }
        } else {
            smsLogin$profileLoginScreen$1 = new SmsLogin$profileLoginScreen$1(this, continuation);
        }
        Object objSmsLoginScreen$app_release = smsLogin$profileLoginScreen$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = smsLogin$profileLoginScreen$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSmsLoginScreen$app_release);
            SmsLoginScope smsLoginScope = new SmsLoginScope(smsLoginProfile.getSender(), smsLoginProfile.getSignature(), smsLoginProfile.getAccount());
            String app = smsLoginProfile.getApp();
            String codeField = smsLoginProfile.getCodeField();
            smsLogin$profileLoginScreen$1.L$0 = smsLoginProfile;
            smsLogin$profileLoginScreen$1.label = 1;
            objSmsLoginScreen$app_release = smsLoginScreen$app_release(app, codeField, smsLoginScope, smsLogin$profileLoginScreen$1);
            if (objSmsLoginScreen$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            smsLoginProfile = (SmsLoginProfile) smsLogin$profileLoginScreen$1.L$0;
            ResultKt.throwOnFailure(objSmsLoginScreen$app_release);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objSmsLoginScreen$app_release;
        if (screenSnapshot == null) {
            return null;
        }
        List<UiElement> elements = screenSnapshot.getElements();
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (Intrinsics.areEqual(((UiElement) obj).getResourceId(), smsLoginProfile.getAccountField())) {
                arrayList.add(obj);
            }
        }
        UiElement uiElement = (UiElement) CollectionsKt.singleOrNull((List) arrayList);
        if (uiElement == null) {
            return null;
        }
        if (!uiElement.getHint()) {
            String name = uiElement.getName();
            StringBuilder sb = new StringBuilder();
            int length = name.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = name.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            if (Intrinsics.areEqual(sb.toString(), smsLoginProfile.getAccount())) {
                return screenSnapshot;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object smsLoginScreen$app_release(String str, String str2, SmsLoginScope smsLoginScope, Continuation<? super ScreenSnapshot> continuation) {
        SmsLogin$smsLoginScreen$1 smsLogin$smsLoginScreen$1;
        Object objM9749constructorimpl;
        if (continuation instanceof SmsLogin$smsLoginScreen$1) {
            smsLogin$smsLoginScreen$1 = (SmsLogin$smsLoginScreen$1) continuation;
            if ((smsLogin$smsLoginScreen$1.label & Integer.MIN_VALUE) != 0) {
                smsLogin$smsLoginScreen$1.label -= Integer.MIN_VALUE;
            } else {
                smsLogin$smsLoginScreen$1 = new SmsLogin$smsLoginScreen$1(this, continuation);
            }
        } else {
            smsLogin$smsLoginScreen$1 = new SmsLogin$smsLoginScreen$1(this, continuation);
        }
        Object objSmsSnapshot$app_release = smsLogin$smsLoginScreen$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = smsLogin$smsLoginScreen$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSmsSnapshot$app_release);
            if (!this.screen.getHasDisplay$app_release()) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                SmsLogin smsLogin = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Integer numBoxInt = Boxing.boxInt(-1);
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = numBoxInt;
            }
            int iIntValue = ((Number) objM9749constructorimpl).intValue();
            if (iIntValue < 0 || this.screen.userOf$app_release(iIntValue) != 0 || this.screen.getAppAccess().current().denial(str) != null) {
                return null;
            }
            AndroidScreen androidScreen = this.screen;
            smsLogin$smsLoginScreen$1.L$0 = str;
            smsLogin$smsLoginScreen$1.L$1 = str2;
            smsLogin$smsLoginScreen$1.L$2 = smsLoginScope;
            smsLogin$smsLoginScreen$1.label = 1;
            objSmsSnapshot$app_release = androidScreen.smsSnapshot$app_release(true, smsLogin$smsLoginScreen$1);
            if (objSmsSnapshot$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            smsLoginScope = (SmsLoginScope) smsLogin$smsLoginScreen$1.L$2;
            str2 = (String) smsLogin$smsLoginScreen$1.L$1;
            str = (String) smsLogin$smsLoginScreen$1.L$0;
            ResultKt.throwOnFailure(objSmsSnapshot$app_release);
        }
        ScreenSnapshot screenSnapshot = (ScreenSnapshot) objSmsSnapshot$app_release;
        if (SmsLoginMatcher.INSTANCE.target(screenSnapshot, str, str2, smsLoginScope)) {
            return screenSnapshot;
        }
        return null;
    }
}
