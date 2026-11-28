package com.wangzan101.mika.cap.phone.sms;

import android.content.Context;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.cap.phone.a11y.AndroidScreen;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginPort;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginProfile;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginScope;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginStatus;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginWindow;
import com.wangzan101.mika.core.cap.phone.sms.SmsPrivateScreen;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.SmsLoginConsent;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.sync.Mutex;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: AndroidSmsLogin.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJR\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\"2\u001c\u0010#\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150%\u0012\u0006\u0012\u0004\u0018\u00010&0$2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u000fH\u0082@¢\u0006\u0002\u0010(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/wangzan101/mika/cap/phone/sms/AndroidSmsLogin;", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginPort;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "runtime", "Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;", "access", "Lcom/wangzan101/mika/settings/AppAccessStore;", "guarded", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "privacy", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;", "screen", "Lkotlin/Function0;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Landroid/content/Context;Lcom/wangzan101/mika/cap/phone/sms/SmsLoginRuntime;Lcom/wangzan101/mika/settings/AppAccessStore;Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lcom/wangzan101/mika/core/cap/phone/sms/SmsPrivateScreen;Lkotlin/jvm/functions/Function0;)V", "protection", "attempted", "", AppAfterTask.CLOSE, "", "login", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "packageName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receive", "", "scope", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;", RemoteStatus.CANCELLED, "Lkotlinx/coroutines/CompletableDeferred;", "requestCode", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "authorized", "(Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginScope;Lkotlinx/coroutines/CompletableDeferred;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidSmsLogin implements SmsLoginPort, AutoCloseable {
    public static final int $stable = 8;
    private final AppAccessStore access;
    private boolean attempted;
    private final Context context;
    private final ScreenPort guarded;
    private final SmsPrivateScreen privacy;
    private AutoCloseable protection;
    private final SmsLoginRuntime runtime;
    private final Function0<AndroidScreen> screen;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSmsLogin.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin", f = "AndroidSmsLogin.kt", i = {0, 0, 0, 0}, l = {VoiceCallTone.TONE_MS, 75}, m = "login", n = {"packageName", "consent", Scopes.PROFILE, "device"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidSmsLogin.this.login(null, this);
        }
    }

    public AndroidSmsLogin(Context context, SmsLoginRuntime runtime, AppAccessStore access, ScreenPort guarded, SmsPrivateScreen privacy, Function0<AndroidScreen> screen) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(guarded, "guarded");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.context = context;
        this.runtime = runtime;
        this.access = access;
        this.guarded = guarded;
        this.privacy = privacy;
        this.screen = screen;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        AutoCloseable autoCloseable = this.protection;
        if (autoCloseable != null) {
            autoCloseable.close();
        }
        this.protection = null;
        this.privacy.close();
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0164 A[Catch: all -> 0x0036, CancellationException -> 0x0039, Exception -> 0x0170, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x0039, Exception -> 0x0170, blocks: (B:12:0x0031, B:69:0x0160, B:71:0x0164, B:21:0x0054, B:63:0x011c, B:65:0x012b, B:66:0x012e, B:54:0x00ef, B:56:0x00f9, B:59:0x0105), top: B:80:0x002b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    @Override // com.wangzan101.mika.core.cap.phone.sms.SmsLoginPort
    public Object login(String str, Continuation<? super SmsLoginStatus> continuation) {
        AnonymousClass1 anonymousClass1;
        SmsLoginStatus smsLoginStatus;
        String str2;
        SmsLoginConsent smsLoginConsent;
        SmsLoginProfile smsLoginProfile;
        AndroidScreen androidScreen;
        SmsLoginStatus smsLoginStatus2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objWithTimeoutOrNull = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    if (this.attempted) {
                        return SmsLoginStatus.UNAVAILABLE;
                    }
                    SmsLoginConsent value = this.runtime.getSettings().getState().getValue();
                    if (!value.getEnabled()) {
                        return SmsLoginStatus.DISABLED;
                    }
                    if (!this.runtime.permitted(this.context)) {
                        return SmsLoginStatus.PERMISSION_REQUIRED;
                    }
                    List<SmsLoginProfile> profiles = value.getProfiles();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : profiles) {
                        if (Intrinsics.areEqual(((SmsLoginProfile) obj).getApp(), str)) {
                            arrayList.add(obj);
                        }
                    }
                    SmsLoginProfile smsLoginProfile2 = (SmsLoginProfile) CollectionsKt.singleOrNull((List) arrayList);
                    if (smsLoginProfile2 == null) {
                        return SmsLoginStatus.NO_TRUSTED_PROFILE;
                    }
                    if (!smsLoginProfile2.getValid() || !Intrinsics.areEqual(this.runtime.signer(this.context, str), smsLoginProfile2.getSigner())) {
                        return SmsLoginStatus.TARGET_UNVERIFIED;
                    }
                    if (!Mutex.DefaultImpls.tryLock$default(this.runtime.getLock(), null, 1, null)) {
                        return SmsLoginStatus.BUSY;
                    }
                    AndroidScreen androidScreenInvoke = this.screen.invoke();
                    if (androidScreenInvoke == null) {
                        smsLoginStatus = SmsLoginStatus.UNAVAILABLE;
                    } else {
                        ScreenPort screenPort = this.guarded;
                        anonymousClass2.L$0 = str;
                        anonymousClass2.L$1 = value;
                        anonymousClass2.L$2 = smsLoginProfile2;
                        anonymousClass2.L$3 = androidScreenInvoke;
                        anonymousClass2.label = 1;
                        if (screenPort.checkAppAccess(anonymousClass2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        smsLoginConsent = value;
                        smsLoginProfile = smsLoginProfile2;
                        androidScreen = androidScreenInvoke;
                    }
                    Mutex.DefaultImpls.unlock$default(this.runtime.getLock(), null, 1, null);
                    return smsLoginStatus;
                }
                if (i == 1) {
                    AndroidScreen androidScreen2 = (AndroidScreen) anonymousClass2.L$3;
                    SmsLoginProfile smsLoginProfile3 = (SmsLoginProfile) anonymousClass2.L$2;
                    SmsLoginConsent smsLoginConsent2 = (SmsLoginConsent) anonymousClass2.L$1;
                    String str3 = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                    androidScreen = androidScreen2;
                    smsLoginProfile = smsLoginProfile3;
                    smsLoginConsent = smsLoginConsent2;
                    str2 = str3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objWithTimeoutOrNull);
                }
                smsLoginStatus2 = (SmsLoginStatus) objWithTimeoutOrNull;
                if (smsLoginStatus2 == null) {
                    smsLoginStatus2 = SmsLoginStatus.LOGIN_UNVERIFIED;
                }
                Mutex.DefaultImpls.unlock$default(this.runtime.getLock(), null, 1, null);
                return smsLoginStatus2;
                ScreenAccessibility value2 = ScreenAccessibility.INSTANCE.getInstance().getValue();
                if (value2 != null) {
                    this.attempted = true;
                    this.privacy.begin();
                    this.protection = this.runtime.protect$app_release(str2);
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(value2, this, CompletableDeferredKt.CompletableDeferred$default(null, 1, null), androidScreen, smsLoginProfile, smsLoginConsent, str2, null);
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(180000L, anonymousClass3, anonymousClass2);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    smsLoginStatus2 = (SmsLoginStatus) objWithTimeoutOrNull;
                    if (smsLoginStatus2 == null) {
                        smsLoginStatus2 = SmsLoginStatus.LOGIN_UNVERIFIED;
                    }
                    Mutex.DefaultImpls.unlock$default(this.runtime.getLock(), null, 1, null);
                    return smsLoginStatus2;
                }
                smsLoginStatus = SmsLoginStatus.UNAVAILABLE;
                Mutex.DefaultImpls.unlock$default(this.runtime.getLock(), null, 1, null);
                return smsLoginStatus;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                smsLoginStatus = SmsLoginStatus.UNAVAILABLE;
            }
        } catch (Throwable th) {
            Mutex.DefaultImpls.unlock$default(this.runtime.getLock(), null, 1, null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean login$authorized(CompletableDeferred<Unit> completableDeferred, AndroidSmsLogin androidSmsLogin, String str, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent) {
        if (!completableDeferred.isCompleted()) {
            SmsLoginConsent value = androidSmsLogin.runtime.getSettings().getState().getValue();
            if (value.getEnabled() && value.getRevision() == smsLoginConsent.getRevision() && androidSmsLogin.runtime.permitted(androidSmsLogin.context) && Intrinsics.areEqual(androidSmsLogin.runtime.signer(androidSmsLogin.context, str), smsLoginProfile.getSigner())) {
                AppAccessState appAccessStateCurrent = androidSmsLogin.access.current();
                if (appAccessStateCurrent.getAvailable() && appAccessStateCurrent.denial(str) == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidSmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2", f = "AndroidSmsLogin.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmsLoginStatus>, Object> {
        final /* synthetic */ ScreenAccessibility $a11y;
        final /* synthetic */ CompletableDeferred<Unit> $cancelled;
        final /* synthetic */ SmsLoginConsent $consent;
        final /* synthetic */ AndroidScreen $device;
        final /* synthetic */ String $packageName;
        final /* synthetic */ SmsLoginProfile $profile;
        int label;
        final /* synthetic */ AndroidSmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScreenAccessibility screenAccessibility, AndroidSmsLogin androidSmsLogin, CompletableDeferred<Unit> completableDeferred, AndroidScreen androidScreen, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$a11y = screenAccessibility;
            this.this$0 = androidSmsLogin;
            this.$cancelled = completableDeferred;
            this.$device = androidScreen;
            this.$profile = smsLoginProfile;
            this.$consent = smsLoginConsent;
            this.$packageName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$a11y, this.this$0, this.$cancelled, this.$device, this.$profile, this.$consent, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmsLoginStatus> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidSmsLogin.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginStatus;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$login$2$1", f = "AndroidSmsLogin.kt", i = {0, 0, 1, 3}, l = {147, TarConstants.SPARSELEN_GNU, TarConstants.SPARSELEN_GNU, TarConstants.SPARSELEN_GNU, TarConstants.SPARSELEN_GNU}, m = "invokeSuspend", n = {"operation", "revoked", "revoked", "revoked"}, s = {"L$0", "L$1", "L$0", "L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SmsLoginStatus>, Object> {
            final /* synthetic */ ScreenAccessibility $a11y;
            final /* synthetic */ CompletableDeferred<Unit> $cancelled;
            final /* synthetic */ SmsLoginConsent $consent;
            final /* synthetic */ AndroidScreen $device;
            final /* synthetic */ String $packageName;
            final /* synthetic */ SmsLoginProfile $profile;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ AndroidSmsLogin this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenAccessibility screenAccessibility, AndroidSmsLogin androidSmsLogin, CompletableDeferred<Unit> completableDeferred, AndroidScreen androidScreen, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$a11y = screenAccessibility;
                this.this$0 = androidSmsLogin;
                this.$cancelled = completableDeferred;
                this.$device = androidScreen;
                this.$profile = smsLoginProfile;
                this.$consent = smsLoginConsent;
                this.$packageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$a11y, this.this$0, this.$cancelled, this.$device, this.$profile, this.$consent, this.$packageName, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SmsLoginStatus> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0103 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:37:0x0117 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:38:0x0118  */
            /* JADX WARN: Code duplicated, block: B:41:0x012a A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Deferred deferredAsync$default;
                Deferred deferredAsync$default2;
                Object objDoSelect;
                Deferred deferred;
                Deferred deferred2;
                Deferred deferred3;
                SmsLoginStatus smsLoginStatus;
                Deferred deferred4;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        deferred = (Deferred) this.L$1;
                        deferred2 = (Deferred) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objDoSelect = obj;
                        } catch (Throwable th) {
                            th = th;
                            deferredAsync$default = deferred2;
                            deferredAsync$default2 = deferred;
                            this.L$0 = deferredAsync$default2;
                            this.L$1 = th;
                            this.label = 4;
                            if (JobKt.cancelAndJoin(deferredAsync$default, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            deferred3 = deferredAsync$default2;
                            this.L$0 = th;
                            this.L$1 = null;
                            this.label = 5;
                            if (JobKt.cancelAndJoin(deferred3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } else {
                        if (i != 2) {
                            if (i == 3) {
                                SmsLoginStatus smsLoginStatus2 = (SmsLoginStatus) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                return smsLoginStatus2;
                            }
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th2 = (Throwable) this.L$0;
                                ResultKt.throwOnFailure(obj);
                                throw th2;
                            }
                            th = (Throwable) this.L$1;
                            deferred3 = (Deferred) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            this.L$0 = th;
                            this.L$1 = null;
                            this.label = 5;
                            if (JobKt.cancelAndJoin(deferred3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                        smsLoginStatus = (SmsLoginStatus) this.L$1;
                        deferred4 = (Deferred) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.L$0 = smsLoginStatus;
                    this.L$1 = null;
                    this.label = 3;
                    if (JobKt.cancelAndJoin(deferred4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return smsLoginStatus;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AndroidSmsLogin$login$2$1$operation$1(this.$a11y, this.this$0, this.$cancelled, this.$device, this.$profile, this.$consent, this.$packageName, null), 3, null);
                deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new AndroidSmsLogin$login$2$1$revoked$1(this.this$0, this.$cancelled, this.$consent, null), 3, null);
                try {
                    SelectImplementation selectImplementation = new SelectImplementation(getContext());
                    SelectImplementation selectImplementation2 = selectImplementation;
                    selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new AndroidSmsLogin$login$2$1$1$1(null));
                    selectImplementation2.invoke(deferredAsync$default2.getOnAwait(), new AndroidSmsLogin$login$2$1$1$2(null));
                    this.L$0 = deferredAsync$default;
                    this.L$1 = deferredAsync$default2;
                    this.label = 1;
                    objDoSelect = selectImplementation.doSelect(this);
                    if (objDoSelect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deferred = deferredAsync$default2;
                    deferred2 = deferredAsync$default;
                } catch (Throwable th3) {
                    th = th3;
                    this.L$0 = deferredAsync$default2;
                    this.L$1 = th;
                    this.label = 4;
                    if (JobKt.cancelAndJoin(deferredAsync$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deferred3 = deferredAsync$default2;
                    this.L$0 = th;
                    this.L$1 = null;
                    this.label = 5;
                    if (JobKt.cancelAndJoin(deferred3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
                smsLoginStatus = (SmsLoginStatus) objDoSelect;
                this.L$0 = deferred;
                this.L$1 = smsLoginStatus;
                this.label = 2;
                if (JobKt.cancelAndJoin(deferred2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred4 = deferred;
                this.L$0 = smsLoginStatus;
                this.L$1 = null;
                this.label = 3;
                if (JobKt.cancelAndJoin(deferred4, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return smsLoginStatus;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$a11y, this.this$0, this.$cancelled, this.$device, this.$profile, this.$consent, this.$packageName, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean login$dispatch(final AndroidSmsLogin androidSmsLogin, final SmsLoginConsent smsLoginConsent, final CompletableDeferred<Unit> completableDeferred, final String str, final SmsLoginProfile smsLoginProfile, final Function0<Boolean> function0) {
        return androidSmsLogin.runtime.getSettings().dispatch(smsLoginConsent.getRevision(), new Function0() { // from class: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidSmsLogin.login$dispatch$lambda$3(function0, completableDeferred, androidSmsLogin, str, smsLoginProfile, smsLoginConsent));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean login$dispatch$lambda$3(Function0 function0, CompletableDeferred completableDeferred, AndroidSmsLogin androidSmsLogin, String str, SmsLoginProfile smsLoginProfile, SmsLoginConsent smsLoginConsent) {
        return login$authorized(completableDeferred, androidSmsLogin, str, smsLoginProfile, smsLoginConsent) && ((Boolean) function0.invoke()).booleanValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$receive$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidSmsLogin.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0019\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin$receive$2", f = "AndroidSmsLogin.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {127, 128}, m = "invokeSuspend", n = {"pending", "owned", "window", "receiver", "transferred", "pending", "owned", "window", "receiver", "transferred"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C09862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super char[]>, Object> {
        final /* synthetic */ Function0<Boolean> $authorized;
        final /* synthetic */ CompletableDeferred<Unit> $cancelled;
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $requestCode;
        final /* synthetic */ SmsLoginScope $scope;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ AndroidSmsLogin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09862(SmsLoginScope smsLoginScope, AndroidSmsLogin androidSmsLogin, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function0<Boolean> function0, CompletableDeferred<Unit> completableDeferred, Continuation<? super C09862> continuation) {
            super(2, continuation);
            this.$scope = smsLoginScope;
            this.this$0 = androidSmsLogin;
            this.$requestCode = function1;
            this.$authorized = function0;
            this.$cancelled = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09862(this.$scope, this.this$0, this.$requestCode, this.$authorized, this.$cancelled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super char[]> continuation) {
            return ((C09862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:28:0x00d3 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:30:0x00dc A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:40:0x0108 A[Catch: all -> 0x0184, TRY_ENTER, TryCatch #2 {all -> 0x0184, blocks: (B:43:0x012a, B:45:0x0134, B:23:0x00bb, B:40:0x0108), top: B:88:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0129 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CompletableDeferred completableDeferredCompletableDeferred$default;
            AtomicReference atomicReference;
            SmsLoginWindow smsLoginWindow;
            AndroidSmsLogin$receive$2$receiver$1 androidSmsLogin$receive$2$receiver$1;
            Object objInvoke;
            CompletableDeferred completableDeferred;
            AtomicReference atomicReference2;
            SmsLoginWindow smsLoginWindow2;
            AndroidSmsLogin$receive$2$receiver$1 androidSmsLogin$receive$2$receiver$2;
            int i;
            Object objWithTimeoutOrNull;
            char[] cArr;
            char[] cArr2;
            char[] cArr3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            int i3 = 0;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    androidSmsLogin$receive$2$receiver$2 = (AndroidSmsLogin$receive$2$receiver$1) this.L$3;
                    smsLoginWindow2 = (SmsLoginWindow) this.L$2;
                    atomicReference2 = (AtomicReference) this.L$1;
                    CompletableDeferred completableDeferred2 = (CompletableDeferred) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        completableDeferred = completableDeferred2;
                        objInvoke = obj;
                        try {
                            if (!((Boolean) objInvoke).booleanValue()) {
                                smsLoginWindow2.close();
                                try {
                                    this.this$0.context.unregisterReceiver(androidSmsLogin$receive$2$receiver$2);
                                    return null;
                                } finally {
                                    if (i == 0 && (cArr = (char[]) atomicReference2.getAndSet(null)) != null) {
                                        ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                    }
                                    Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
                                }
                            }
                            this.L$0 = completableDeferred;
                            this.L$1 = atomicReference2;
                            this.L$2 = smsLoginWindow2;
                            this.L$3 = androidSmsLogin$receive$2$receiver$2;
                            this.I$0 = i;
                            this.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(90000L, new AndroidSmsLogin$receive$2$arrived$1(completableDeferred, this.$cancelled, null), this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th) {
                            th = th;
                            i3 = i;
                            androidSmsLogin$receive$2$receiver$1 = androidSmsLogin$receive$2$receiver$2;
                            smsLoginWindow = smsLoginWindow2;
                            atomicReference = atomicReference2;
                            completableDeferredCompletableDeferred$default = completableDeferred;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i3 = i;
                        androidSmsLogin$receive$2$receiver$1 = androidSmsLogin$receive$2$receiver$2;
                        smsLoginWindow = smsLoginWindow2;
                        atomicReference = atomicReference2;
                        completableDeferredCompletableDeferred$default = completableDeferred2;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.I$0;
                    androidSmsLogin$receive$2$receiver$1 = (AndroidSmsLogin$receive$2$receiver$1) this.L$3;
                    smsLoginWindow = (SmsLoginWindow) this.L$2;
                    atomicReference = (AtomicReference) this.L$1;
                    completableDeferredCompletableDeferred$default = (CompletableDeferred) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        completableDeferred = completableDeferredCompletableDeferred$default;
                        atomicReference2 = atomicReference;
                        smsLoginWindow2 = smsLoginWindow;
                        androidSmsLogin$receive$2$receiver$2 = androidSmsLogin$receive$2$receiver$1;
                        objWithTimeoutOrNull = obj;
                    } catch (Throwable th3) {
                        th = th3;
                        i3 = i;
                    }
                }
                smsLoginWindow.close();
                try {
                    this.this$0.context.unregisterReceiver(androidSmsLogin$receive$2$receiver$1);
                    throw th;
                } finally {
                    if (i3 == 0 && (cArr2 = (char[]) atomicReference.getAndSet(null)) != null) {
                        ArraysKt.fill$default(cArr2, (char) 0, 0, 0, 6, (Object) null);
                    }
                    Job.DefaultImpls.cancel$default((Job) completableDeferredCompletableDeferred$default, (CancellationException) null, 1, (Object) null);
                }
            }
            ResultKt.throwOnFailure(obj);
            completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
            atomicReference = new AtomicReference();
            long jCurrentTimeMillis = System.currentTimeMillis();
            smsLoginWindow = new SmsLoginWindow(this.$scope, jCurrentTimeMillis);
            AndroidSmsLogin$receive$2$receiver$1 androidSmsLogin$receive$2$receiver$3 = new AndroidSmsLogin$receive$2$receiver$1(completableDeferredCompletableDeferred$default, this.$authorized, smsLoginWindow, atomicReference, jCurrentTimeMillis, this.$scope);
            ContextCompat.registerReceiver(this.this$0.context, androidSmsLogin$receive$2$receiver$3, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"), "android.permission.BROADCAST_SMS", null, 2);
            try {
                Function1<Continuation<? super Boolean>, Object> function1 = this.$requestCode;
                this.L$0 = completableDeferredCompletableDeferred$default;
                this.L$1 = atomicReference;
                this.L$2 = smsLoginWindow;
                this.L$3 = androidSmsLogin$receive$2$receiver$3;
                this.I$0 = 0;
                this.label = 1;
                objInvoke = function1.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                completableDeferred = completableDeferredCompletableDeferred$default;
                atomicReference2 = atomicReference;
                smsLoginWindow2 = smsLoginWindow;
                androidSmsLogin$receive$2$receiver$2 = androidSmsLogin$receive$2$receiver$3;
                i = 0;
                if (!((Boolean) objInvoke).booleanValue()) {
                    smsLoginWindow2.close();
                    this.this$0.context.unregisterReceiver(androidSmsLogin$receive$2$receiver$2);
                    return null;
                }
                this.L$0 = completableDeferred;
                this.L$1 = atomicReference2;
                this.L$2 = smsLoginWindow2;
                this.L$3 = androidSmsLogin$receive$2$receiver$2;
                this.I$0 = i;
                this.label = 2;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(90000L, new AndroidSmsLogin$receive$2$arrived$1(completableDeferred, this.$cancelled, null), this);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Throwable th4) {
                th = th4;
                androidSmsLogin$receive$2$receiver$1 = androidSmsLogin$receive$2$receiver$3;
            }
            char[] cArr4 = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(true)) ? (char[]) atomicReference2.get() : null;
            i3 = cArr4 != null ? 1 : 0;
            smsLoginWindow2.close();
            try {
                this.this$0.context.unregisterReceiver(androidSmsLogin$receive$2$receiver$2);
                return cArr4;
            } finally {
                if (i3 == 0 && (cArr3 = (char[]) atomicReference2.getAndSet(null)) != null) {
                    ArraysKt.fill$default(cArr3, (char) 0, 0, 0, 6, (Object) null);
                }
                Job.DefaultImpls.cancel$default((Job) completableDeferred, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object receive(SmsLoginScope smsLoginScope, CompletableDeferred<Unit> completableDeferred, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function0<Boolean> function0, Continuation<? super char[]> continuation) {
        return CoroutineScopeKt.coroutineScope(new C09862(smsLoginScope, this, function1, function0, completableDeferred, null), continuation);
    }
}
