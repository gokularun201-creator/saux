package com.wangzan101.mika.device;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.PowerManager;
import android.os.UserManager;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility;
import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.core.device.DeviceAccessPort;
import com.wangzan101.mika.core.device.DeviceCredential;
import com.wangzan101.mika.core.device.DeviceState;
import com.wangzan101.mika.shell.IMikaShell;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: AndroidDeviceAccess.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u0000 ,2\u00020\u0001:\u0003*+,B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0016\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0017\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0002\u0010\u0012J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0096@¢\u0006\u0002\u0010\u0012J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eH\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0016\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u000b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/device/AndroidDeviceAccessPort;", "Lcom/wangzan101/mika/core/device/DeviceAccessPort;", "context", "Landroid/content/Context;", "helper", "Lkotlin/Function0;", "Lcom/wangzan101/mika/shell/IMikaShell;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "power", "Landroid/os/PowerManager;", "kotlin.jvm.PlatformType", "keyguard", "Landroid/app/KeyguardManager;", "user", "Landroid/os/UserManager;", "state", "Lcom/wangzan101/mika/core/device/DeviceState;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wake", "", "dismiss", "revealCredential", "revealCredentialFallback", "credentialReady", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "(Lcom/wangzan101/mika/core/device/CredentialKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectedCredentialKind", "credentialDiagnostics", "", "", "credentialFields", "Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$CredentialTarget;", "scanCredentialFields", "Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$CredentialScan;", "enter", "credential", "Lcom/wangzan101/mika/core/device/DeviceCredential;", "(Lcom/wangzan101/mika/core/device/DeviceCredential;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "residualClear", "", "CredentialTarget", "CredentialScan", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidDeviceAccessPort implements DeviceAccessPort {

    @Deprecated
    public static final int MAX_CLEAR = 16;

    @Deprecated
    public static final int MAX_DIAGNOSTICS = 20;

    @Deprecated
    public static final int MAX_FIELD_DIAGNOSTICS = 8;

    @Deprecated
    public static final int MAX_WINDOW_DIAGNOSTICS = 6;

    @Deprecated
    public static final float MIN_FALLBACK_AREA_FRACTION = 0.08f;

    @Deprecated
    public static final String SYSTEM_UI = "com.android.systemui";

    @Deprecated
    public static final String TAG = "MikaDeviceAccess";
    private final Function0<IMikaShell> helper;
    private final KeyguardManager keyguard;
    private final PowerManager power;
    private final UserManager user;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$enter$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort", f = "AndroidDeviceAccess.kt", i = {0}, l = {199, 200}, m = "enter", n = {"credential"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidDeviceAccessPort.this.enter(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidDeviceAccessPort(Context context, Function0<? extends IMikaShell> helper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.helper = helper;
        this.power = (PowerManager) context.getSystemService(PowerManager.class);
        this.keyguard = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        this.user = (UserManager) context.getSystemService(UserManager.class);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$state$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/DeviceState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$state$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15242 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DeviceState>, Object> {
        int label;

        C15242(Continuation<? super C15242> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceAccessPort.this.new C15242(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DeviceState> continuation) {
            return ((C15242) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new DeviceState(AndroidDeviceAccessPort.this.power.isInteractive(), AndroidDeviceAccessPort.this.keyguard.isKeyguardLocked(), AndroidDeviceAccessPort.this.keyguard.isDeviceLocked(), AndroidDeviceAccessPort.this.keyguard.isDeviceSecure(), AndroidDeviceAccessPort.this.helper.invoke() != null, AndroidDeviceAccessPort.this.user.isUserUnlocked());
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object state(Continuation<? super DeviceState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15242(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$wake$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$wake$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15252 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C15252(Continuation<? super C15252> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15252 c15252 = AndroidDeviceAccessPort.this.new C15252(continuation);
            c15252.L$0 = obj;
            return c15252;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15252) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AndroidDeviceAccessPort androidDeviceAccessPort = AndroidDeviceAccessPort.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell iMikaShell = (IMikaShell) androidDeviceAccessPort.helper.invoke();
                if (iMikaShell != null) {
                    z = true;
                    if (!iMikaShell.wakeDevice()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$dismiss$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$dismiss$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C15202(Continuation<? super C15202> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15202 c15202 = AndroidDeviceAccessPort.this.new C15202(continuation);
            c15202.L$0 = obj;
            return c15202;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15202) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AndroidDeviceAccessPort androidDeviceAccessPort = AndroidDeviceAccessPort.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell iMikaShell = (IMikaShell) androidDeviceAccessPort.helper.invoke();
                if (iMikaShell != null) {
                    z = true;
                    if (!iMikaShell.dismissDeviceKeyguard()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object wake(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15252(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$revealCredential$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$revealCredential$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C15222(Continuation<? super C15222> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15222 c15222 = AndroidDeviceAccessPort.this.new C15222(continuation);
            c15222.L$0 = obj;
            return c15222;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0027  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AndroidDeviceAccessPort androidDeviceAccessPort = AndroidDeviceAccessPort.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                IMikaShell iMikaShell = (IMikaShell) androidDeviceAccessPort.helper.invoke();
                if (iMikaShell != null) {
                    z = true;
                    if (!iMikaShell.revealDeviceCredential()) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9755isFailureimpl(objM9749constructorimpl) ? Boxing.boxBoolean(false) : objM9749constructorimpl;
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object dismiss(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15202(null), continuation);
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object revealCredential(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15222(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$revealCredentialFallback$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$revealCredentialFallback$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C15232(Continuation<? super C15232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15232 c15232 = AndroidDeviceAccessPort.this.new C15232(continuation);
            c15232.L$0 = obj;
            return c15232;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00de  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Build.VERSION.SDK_INT < 33) {
                return Boxing.boxBoolean(false);
            }
            if (!AndroidDeviceAccessPort.this.power.isInteractive() || !AndroidDeviceAccessPort.this.keyguard.isKeyguardLocked() || !AndroidDeviceAccessPort.this.keyguard.isDeviceLocked()) {
                return Boxing.boxBoolean(false);
            }
            ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
            if (value == null) {
                return Boxing.boxBoolean(false);
            }
            for (AccessibilityWindowInfo accessibilityWindowInfo : value.windowsOn(0)) {
                AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
                if (root != null) {
                    CharSequence packageName = root.getPackageName();
                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, "com.android.systemui")) {
                        Rect rect = new Rect();
                        accessibilityWindowInfo.getBoundsInScreen(rect);
                        ArrayList arrayList = new ArrayList();
                        invokeSuspend$visit(arrayList, root, 0);
                        KeyguardReveal.Bounds boundsFallbackTarget = KeyguardReveal.INSTANCE.fallbackTarget(arrayList, new KeyguardReveal.Bounds(rect.left, rect.top, rect.right, rect.bottom), 0.08f);
                        if (boundsFallbackTarget != null) {
                            Pair<Integer, Integer> pairCenter = KeyguardReveal.INSTANCE.center(boundsFallbackTarget);
                            int iIntValue = pairCenter.component1().intValue();
                            int iIntValue2 = pairCenter.component2().intValue();
                            AndroidDeviceAccessPort androidDeviceAccessPort = AndroidDeviceAccessPort.this;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                IMikaShell iMikaShell = (IMikaShell) androidDeviceAccessPort.helper.invoke();
                                if (iMikaShell != null) {
                                    z = true;
                                    if (!iMikaShell.revealDeviceCredentialTap(iIntValue, iIntValue2)) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = boolBoxBoolean;
                            }
                            boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
                            Log.i(AndroidDeviceAccessPort.TAG, "keyguard: credential fallback tap at (" + iIntValue + "," + iIntValue2 + ") sent=" + zBooleanValue);
                            return Boxing.boxBoolean(zBooleanValue);
                        }
                    } else {
                        continue;
                    }
                }
            }
            return Boxing.boxBoolean(false);
        }

        private static final void invokeSuspend$visit(List<KeyguardReveal.Candidate> list, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
            if (i > 40) {
                return;
            }
            String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
            if (viewIdResourceName == null) {
                viewIdResourceName = "";
            }
            String lowerCase = viewIdResourceName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            boolean zContains$default = StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "sim", false, 2, (Object) null);
            if (accessibilityNodeInfo.isVisibleToUser() && !zContains$default && accessibilityNodeInfo.isEnabled() && accessibilityNodeInfo.isClickable()) {
                KeyguardFields keyguardFields = KeyguardFields.INSTANCE;
                CharSequence text = accessibilityNodeInfo.getText();
                String string = text != null ? text.toString() : null;
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                boolean z = keyguardFields.digitKey(string, contentDescription != null ? contentDescription.toString() : null) != null;
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                list.add(new KeyguardReveal.Candidate(new KeyguardReveal.Bounds(rect.left, rect.top, rect.right, rect.bottom), true, z));
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
                if (child != null) {
                    invokeSuspend$visit(list, child, i + 1);
                }
            }
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object revealCredentialFallback(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15232(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$credentialReady$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$credentialReady$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ CredentialKind $kind;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15182(CredentialKind credentialKind, Continuation<? super C15182> continuation) {
            super(2, continuation);
            this.$kind = credentialKind;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceAccessPort.this.new C15182(this.$kind, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List listCredentialFields = AndroidDeviceAccessPort.this.credentialFields();
                CredentialKind credentialKind = this.$kind;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listCredentialFields) {
                    if (((CredentialTarget) obj2).getKind() == credentialKind) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                CredentialTarget credentialTarget = (CredentialTarget) CollectionsKt.singleOrNull((List) arrayList2);
                boolean zIsFocused = false;
                if (credentialTarget == null) {
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    CredentialKind credentialKind2 = this.$kind;
                    boolBoxBoolean.booleanValue();
                    Log.i(AndroidDeviceAccessPort.TAG, "keyguard: " + arrayList2.size() + " matching field(s) for " + credentialKind2);
                    return boolBoxBoolean;
                }
                AccessibilityNodeInfo node = credentialTarget.getNode();
                AccessibilityWindowInfo window = credentialTarget.getWindow();
                if (node == null) {
                    zIsFocused = window.isFocused();
                } else if (node.isFocused() || node.performAction(1) || node.performAction(16) || window.isFocused()) {
                    zIsFocused = true;
                }
                if (!zIsFocused) {
                    Log.i(AndroidDeviceAccessPort.TAG, "keyguard: target found but its SystemUI window is not focused");
                }
                return Boxing.boxBoolean(zIsFocused);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object credentialReady(CredentialKind credentialKind, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15182(credentialKind, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$detectedCredentialKind$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/device/CredentialKind;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$detectedCredentialKind$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CredentialKind>, Object> {
        int label;

        C15192(Continuation<? super C15192> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceAccessPort.this.new C15192(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CredentialKind> continuation) {
            return ((C15192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CredentialTarget credentialTarget = (CredentialTarget) CollectionsKt.singleOrNull((List) AndroidDeviceAccessPort.this.scanCredentialFields().getTargets());
                if (credentialTarget != null) {
                    return credentialTarget.getKind();
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object detectedCredentialKind(Continuation<? super CredentialKind> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15192(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$credentialDiagnostics$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$credentialDiagnostics$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidDeviceAccessPort.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<String> diagnostics = AndroidDeviceAccessPort.this.scanCredentialFields().getDiagnostics();
                Log.i(AndroidDeviceAccessPort.TAG, "keyguard diagnostics: " + CollectionsKt.joinToString$default(diagnostics, null, null, null, 0, null, null, 63, null));
                return diagnostics;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object credentialDiagnostics(Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$CredentialTarget;", "", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "window", "Landroid/view/accessibility/AccessibilityWindowInfo;", "kind", "Lcom/wangzan101/mika/core/device/CredentialKind;", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;Landroid/view/accessibility/AccessibilityWindowInfo;Lcom/wangzan101/mika/core/device/CredentialKind;)V", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getWindow", "()Landroid/view/accessibility/AccessibilityWindowInfo;", "getKind", "()Lcom/wangzan101/mika/core/device/CredentialKind;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class CredentialTarget {
        private final CredentialKind kind;
        private final AccessibilityNodeInfo node;
        private final AccessibilityWindowInfo window;

        public static /* synthetic */ CredentialTarget copy$default(CredentialTarget credentialTarget, AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityWindowInfo accessibilityWindowInfo, CredentialKind credentialKind, int i, Object obj) {
            if ((i & 1) != 0) {
                accessibilityNodeInfo = credentialTarget.node;
            }
            if ((i & 2) != 0) {
                accessibilityWindowInfo = credentialTarget.window;
            }
            if ((i & 4) != 0) {
                credentialKind = credentialTarget.kind;
            }
            return credentialTarget.copy(accessibilityNodeInfo, accessibilityWindowInfo, credentialKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AccessibilityWindowInfo getWindow() {
            return this.window;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CredentialKind getKind() {
            return this.kind;
        }

        public final CredentialTarget copy(AccessibilityNodeInfo node, AccessibilityWindowInfo window, CredentialKind kind) {
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(kind, "kind");
            return new CredentialTarget(node, window, kind);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CredentialTarget)) {
                return false;
            }
            CredentialTarget credentialTarget = (CredentialTarget) other;
            return Intrinsics.areEqual(this.node, credentialTarget.node) && Intrinsics.areEqual(this.window, credentialTarget.window) && this.kind == credentialTarget.kind;
        }

        public int hashCode() {
            AccessibilityNodeInfo accessibilityNodeInfo = this.node;
            return ((((accessibilityNodeInfo == null ? 0 : accessibilityNodeInfo.hashCode()) * 31) + this.window.hashCode()) * 31) + this.kind.hashCode();
        }

        public String toString() {
            return "CredentialTarget(node=" + this.node + ", window=" + this.window + ", kind=" + this.kind + ")";
        }

        public CredentialTarget(AccessibilityNodeInfo accessibilityNodeInfo, AccessibilityWindowInfo window, CredentialKind kind) {
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.node = accessibilityNodeInfo;
            this.window = window;
            this.kind = kind;
        }

        public final CredentialKind getKind() {
            return this.kind;
        }

        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }

        public final AccessibilityWindowInfo getWindow() {
            return this.window;
        }
    }

    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$CredentialScan;", "", "targets", "", "Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$CredentialTarget;", "diagnostics", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getTargets", "()Ljava/util/List;", "getDiagnostics", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class CredentialScan {
        private final List<String> diagnostics;
        private final List<CredentialTarget> targets;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CredentialScan copy$default(CredentialScan credentialScan, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = credentialScan.targets;
            }
            if ((i & 2) != 0) {
                list2 = credentialScan.diagnostics;
            }
            return credentialScan.copy(list, list2);
        }

        public final List<CredentialTarget> component1() {
            return this.targets;
        }

        public final List<String> component2() {
            return this.diagnostics;
        }

        public final CredentialScan copy(List<CredentialTarget> targets, List<String> diagnostics) {
            Intrinsics.checkNotNullParameter(targets, "targets");
            Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            return new CredentialScan(targets, diagnostics);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CredentialScan)) {
                return false;
            }
            CredentialScan credentialScan = (CredentialScan) other;
            return Intrinsics.areEqual(this.targets, credentialScan.targets) && Intrinsics.areEqual(this.diagnostics, credentialScan.diagnostics);
        }

        public int hashCode() {
            return (this.targets.hashCode() * 31) + this.diagnostics.hashCode();
        }

        public String toString() {
            return "CredentialScan(targets=" + this.targets + ", diagnostics=" + this.diagnostics + ")";
        }

        public CredentialScan(List<CredentialTarget> targets, List<String> diagnostics) {
            Intrinsics.checkNotNullParameter(targets, "targets");
            Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
            this.targets = targets;
            this.diagnostics = diagnostics;
        }

        public final List<String> getDiagnostics() {
            return this.diagnostics;
        }

        public final List<CredentialTarget> getTargets() {
            return this.targets;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CredentialTarget> credentialFields() {
        return scanCredentialFields().getTargets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    public final CredentialScan scanCredentialFields() {
        int i;
        int i2;
        int i3;
        Iterator it;
        Pair pair;
        if (Build.VERSION.SDK_INT < 33) {
            return new CredentialScan(CollectionsKt.emptyList(), CollectionsKt.listOf("api_below_33"));
        }
        if (!this.power.isInteractive() || !this.keyguard.isKeyguardLocked() || !this.keyguard.isDeviceLocked()) {
            return new CredentialScan(CollectionsKt.emptyList(), CollectionsKt.listOf("keyguard_not_active"));
        }
        ScreenAccessibility value = ScreenAccessibility.INSTANCE.getInstance().getValue();
        if (value == null) {
            CredentialScan credentialScan = new CredentialScan(CollectionsKt.emptyList(), CollectionsKt.listOf("accessibility_unavailable"));
            Log.i(TAG, "keyguard: accessibility off");
            return credentialScan;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        List<AccessibilityWindowInfo> listWindowsOn = value.windowsOn(0);
        ArrayList arrayList4 = arrayList3;
        arrayList4.add("display_windows=" + listWindowsOn.size());
        List<AccessibilityWindowInfo> list = listWindowsOn;
        int i4 = 0;
        for (Object obj : CollectionsKt.take(list, 6)) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) obj;
            KeyguardDiagnostics keyguardDiagnostics = KeyguardDiagnostics.INSTANCE;
            int type = accessibilityWindowInfo.getType();
            AccessibilityNodeInfo root = accessibilityWindowInfo.getRoot();
            arrayList4.add(keyguardDiagnostics.windowInfo(i4, type, root != null ? root.getPackageName() : null, accessibilityWindowInfo.isFocused(), accessibilityWindowInfo.isActive()));
            i4 = i5;
        }
        ArrayList arrayList5 = new ArrayList();
        for (AccessibilityWindowInfo accessibilityWindowInfo2 : list) {
            AccessibilityNodeInfo root2 = accessibilityWindowInfo2.getRoot();
            if (root2 == null) {
                pair = null;
            } else {
                CharSequence packageName = root2.getPackageName();
                if (!Intrinsics.areEqual(packageName != null ? packageName.toString() : null, "com.android.systemui")) {
                    root2 = null;
                }
                if (root2 != null) {
                    pair = TuplesKt.to(accessibilityWindowInfo2, root2);
                } else {
                    pair = null;
                }
            }
            if (pair != null) {
                arrayList5.add(pair);
            }
        }
        ArrayList arrayList6 = arrayList5;
        arrayList4.add("systemui_windows=" + arrayList6.size());
        Iterator it2 = arrayList6.iterator();
        int i6 = 0;
        int i7 = 0;
        while (it2.hasNext()) {
            int i8 = i7 + 1;
            Pair pair2 = (Pair) it2.next();
            AccessibilityWindowInfo accessibilityWindowInfo3 = (AccessibilityWindowInfo) pair2.component1();
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) pair2.component2();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            scanCredentialFields$visit$default(arrayList7, linkedHashSet, arrayList8, accessibilityNodeInfo, 0, false, 32, null);
            int size = i6 + arrayList7.size();
            boolean zIsDigitPad = KeyguardFields.INSTANCE.isDigitPad(linkedHashSet);
            Rect rect = new Rect();
            accessibilityWindowInfo3.getBoundsInScreen(rect);
            Iterator it3 = it2;
            boolean zMatches = KeyguardPinPad.INSTANCE.matches(arrayList8, new KeyguardPinPad.Bounds(rect.left, rect.top, rect.right, rect.bottom));
            arrayList4.add(KeyguardDiagnostics.INSTANCE.window(i7, accessibilityWindowInfo3.isFocused(), arrayList7.size(), linkedHashSet.size(), arrayList8.size(), zMatches));
            Iterator it4 = arrayList7.iterator();
            while (it4.hasNext()) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it4.next();
                boolean z = (accessibilityNodeInfo2.getInputType() & 15) == 2;
                boolean z2 = accessibilityNodeInfo2.getInputType() == 0;
                Iterator<CredentialKind> it5 = CredentialKind.getEntries().iterator();
                CredentialKind credentialKind = null;
                boolean z3 = false;
                while (true) {
                    if (!it5.hasNext()) {
                        if (!z3) {
                            break;
                        }
                        break;
                    }
                    CredentialKind next = it5.next();
                    CredentialKind credentialKind2 = next;
                    KeyguardFields keyguardFields = KeyguardFields.INSTANCE;
                    String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                    String str = viewIdResourceName == null ? "" : viewIdResourceName;
                    CharSequence className = accessibilityNodeInfo2.getClassName();
                    String string = className != null ? className.toString() : null;
                    if (keyguardFields.matches(credentialKind2, str, string == null ? "" : string, accessibilityNodeInfo2.isPassword(), accessibilityNodeInfo2.isEditable(), z, z2, zIsDigitPad)) {
                        if (!z3) {
                            z3 = true;
                            credentialKind = next;
                        }
                    }
                    credentialKind = null;
                    break;
                }
                CredentialKind credentialKind3 = credentialKind;
                ArrayList arrayList9 = arrayList3;
                if ((arrayList9 instanceof Collection) && arrayList9.isEmpty()) {
                    i2 = size;
                    i3 = i8;
                    it = it4;
                    i = 0;
                } else {
                    Iterator it6 = arrayList9.iterator();
                    i = 0;
                    while (it6.hasNext()) {
                        int i9 = size;
                        int i10 = i8;
                        Iterator it7 = it4;
                        Iterator it8 = it6;
                        if (StringsKt.startsWith$default((String) it6.next(), "field[", false, 2, (Object) null) && (i = i + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                        it6 = it8;
                        i8 = i10;
                        size = i9;
                        it4 = it7;
                    }
                    i2 = size;
                    i3 = i8;
                    it = it4;
                }
                if (i < 8) {
                    arrayList4.add(KeyguardDiagnostics.INSTANCE.field(accessibilityNodeInfo2.getViewIdResourceName(), accessibilityNodeInfo2.getClassName(), accessibilityNodeInfo2.isEditable(), z, z2, zIsDigitPad, accessibilityNodeInfo2.isFocused(), credentialKind3));
                }
                if (credentialKind3 != null) {
                    arrayList.add(new CredentialTarget(accessibilityNodeInfo2, accessibilityWindowInfo3, credentialKind3));
                }
                i8 = i3;
                size = i2;
                it4 = it;
            }
            int i11 = size;
            int i12 = i8;
            if (zMatches) {
                arrayList2.add(new CredentialTarget(null, accessibilityWindowInfo3, CredentialKind.Pin));
            }
            i7 = i12;
            it2 = it3;
            i6 = i11;
        }
        if (i6 == 0) {
            arrayList = arrayList2;
        }
        return new CredentialScan(arrayList, CollectionsKt.take(arrayList3, 20));
    }

    static /* synthetic */ void scanCredentialFields$visit$default(List list, Set set, List list2, AccessibilityNodeInfo accessibilityNodeInfo, int i, boolean z, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            z = false;
        }
        scanCredentialFields$visit(list, set, list2, accessibilityNodeInfo, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    private static final void scanCredentialFields$visit(List<AccessibilityNodeInfo> list, Set<Character> set, List<KeyguardPinPad.DigitKey> list2, AccessibilityNodeInfo accessibilityNodeInfo, int i, boolean z) {
        boolean z2;
        if (i > 40) {
            return;
        }
        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
        if (viewIdResourceName == null) {
            viewIdResourceName = "";
        }
        if (z) {
            z2 = true;
        } else {
            String lowerCase = viewIdResourceName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "sim", false, 2, (Object) null)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (accessibilityNodeInfo.isVisibleToUser() && !z2) {
            if (accessibilityNodeInfo.isPassword()) {
                list.add(accessibilityNodeInfo);
            } else {
                KeyguardFields keyguardFields = KeyguardFields.INSTANCE;
                CharSequence text = accessibilityNodeInfo.getText();
                String string = text != null ? text.toString() : null;
                CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
                Character chDigitKey = keyguardFields.digitKey(string, contentDescription != null ? contentDescription.toString() : null);
                if (chDigitKey != null) {
                    char cCharValue = chDigitKey.charValue();
                    set.add(Character.valueOf(cCharValue));
                    if (accessibilityNodeInfo.isEnabled() && (accessibilityNodeInfo.isClickable() || accessibilityNodeInfo.isFocusable())) {
                        Rect rect = new Rect();
                        accessibilityNodeInfo.getBoundsInScreen(rect);
                        list2.add(new KeyguardPinPad.DigitKey(cCharValue, new KeyguardPinPad.Bounds(rect.left, rect.top, rect.right, rect.bottom)));
                    }
                }
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
            if (child != null) {
                scanCredentialFields$visit(list, set, list2, child, i + 1, z2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.device.DeviceAccessPort
    public Object enter(DeviceCredential deviceCredential, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objCredentialReady = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                deviceCredential = (DeviceCredential) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objCredentialReady);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCredentialReady);
            }
        }
        ResultKt.throwOnFailure(objCredentialReady);
        CredentialKind kind = deviceCredential.getKind();
        anonymousClass1.L$0 = deviceCredential;
        anonymousClass1.label = 1;
        objCredentialReady = credentialReady(kind, anonymousClass1);
        if (objCredentialReady == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) objCredentialReady).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        C15212 c15212 = new C15212(deviceCredential, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        objCredentialReady = BuildersKt.withContext(io2, c15212, anonymousClass1);
        return objCredentialReady == coroutine_suspended ? coroutine_suspended : objCredentialReady;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.device.AndroidDeviceAccessPort$enter$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.device.AndroidDeviceAccessPort$enter$2", f = "AndroidDeviceAccess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15212 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ DeviceCredential $credential;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15212(DeviceCredential deviceCredential, Continuation<? super C15212> continuation) {
            super(2, continuation);
            this.$credential = deviceCredential;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15212 c15212 = AndroidDeviceAccessPort.this.new C15212(this.$credential, continuation);
            c15212.L$0 = obj;
            return c15212;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C15212) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0057  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                int iResidualClear = AndroidDeviceAccessPort.this.residualClear(this.$credential.getKind());
                int length = this.$credential.getValue().length;
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    bArr[i] = (byte) this.$credential.getValue()[i];
                }
                try {
                    AndroidDeviceAccessPort androidDeviceAccessPort = AndroidDeviceAccessPort.this;
                    DeviceCredential deviceCredential = this.$credential;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        IMikaShell iMikaShell = (IMikaShell) androidDeviceAccessPort.helper.invoke();
                        if (iMikaShell != null) {
                            boolean zEnterDeviceCredential = iMikaShell.enterDeviceCredential(deviceCredential.getKind().ordinal(), bArr, iResidualClear);
                            z = true;
                            if (!zEnterDeviceCredential) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = boolBoxBoolean;
                    }
                    boolean zBooleanValue = ((Boolean) objM9749constructorimpl).booleanValue();
                    ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (Object) null);
                    return Boxing.boxBoolean(zBooleanValue);
                } catch (Throwable th2) {
                    ArraysKt.fill$default(bArr, (byte) 0, 0, 0, 6, (Object) null);
                    throw th2;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int residualClear(CredentialKind kind) {
        AccessibilityNodeInfo node;
        Object objM9749constructorimpl;
        Iterator<T> it = credentialFields().iterator();
        Object obj = null;
        Object obj2 = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (((CredentialTarget) next).getKind() == kind) {
                if (z) {
                    break;
                }
                z = true;
                obj2 = next;
            }
        }
        CredentialTarget credentialTarget = (CredentialTarget) obj;
        if (credentialTarget == null || (node = credentialTarget.getNode()) == null) {
            return 0;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidDeviceAccessPort androidDeviceAccessPort = this;
            CharSequence text = node.getText();
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(text != null ? text.length() : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = 0;
        }
        return RangesKt.coerceIn(((Number) objM9749constructorimpl).intValue(), 0, 16);
    }

    /* JADX INFO: compiled from: AndroidDeviceAccess.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/device/AndroidDeviceAccessPort$Companion;", "", "<init>", "()V", "TAG", "", "SYSTEM_UI", "MAX_WINDOW_DIAGNOSTICS", "", "MAX_FIELD_DIAGNOSTICS", "MAX_DIAGNOSTICS", "MAX_CLEAR", "MIN_FALLBACK_AREA_FRACTION", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
