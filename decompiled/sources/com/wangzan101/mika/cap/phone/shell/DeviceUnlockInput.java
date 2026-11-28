package com.wangzan101.mika.cap.phone.shell;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.InputEvent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.core.view.InputDeviceCompat;
import com.wangzan101.mika.core.device.CredentialKind;
import com.wangzan101.mika.core.device.DeviceCredential;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DeviceUnlockInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001a\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\u0007J\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nJ \u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\nJ.\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\n2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0012*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;", "", "context", "Landroid/content/Context;", "inject", "Lkotlin/Function1;", "Landroid/view/InputEvent;", "", "injectTo", "Lkotlin/Function2;", "", "command", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "keyguard", "Landroid/app/KeyguardManager;", "kotlin.jvm.PlatformType", "power", "Landroid/os/PowerManager;", "systemUiUid", "getSystemUiUid", "()Ljava/lang/Integer;", "systemUiUid$delegate", "Lkotlin/Lazy;", "wake", "dismiss", "reveal", "tap", "x", "y", "enter", "kind", "bytes", "", "clear", "key", "code", "meta", "send", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceUnlockInput {

    @Deprecated
    public static final int MAX_CLEAR = 16;

    @Deprecated
    public static final String SYSTEM_UI = "com.android.systemui";

    @Deprecated
    public static final long TAP_MS = 30;
    private final Function1<List<String>, Boolean> command;
    private final Context context;
    private final Function1<InputEvent, Boolean> inject;
    private final Function2<InputEvent, Integer, Boolean> injectTo;
    private final KeyguardManager keyguard;
    private final PowerManager power;

    /* JADX INFO: renamed from: systemUiUid$delegate, reason: from kotlin metadata */
    private final Lazy systemUiUid;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final int[] MODIFIERS = {59, 60, 57, 58};

    /* JADX WARN: Multi-variable type inference failed */
    public DeviceUnlockInput(Context context, Function1<? super InputEvent, Boolean> inject, Function2<? super InputEvent, ? super Integer, Boolean> injectTo, Function1<? super List<String>, Boolean> command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inject, "inject");
        Intrinsics.checkNotNullParameter(injectTo, "injectTo");
        Intrinsics.checkNotNullParameter(command, "command");
        this.context = context;
        this.inject = inject;
        this.injectTo = injectTo;
        this.command = command;
        this.keyguard = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        this.power = (PowerManager) context.getSystemService(PowerManager.class);
        this.systemUiUid = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.shell.DeviceUnlockInput$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceUnlockInput.systemUiUid_delegate$lambda$1(this.f$0);
            }
        });
    }

    private final Integer getSystemUiUid() {
        return (Integer) this.systemUiUid.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer systemUiUid_delegate$lambda$1(DeviceUnlockInput deviceUnlockInput) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(deviceUnlockInput.context.getPackageManager().getPackageUid("com.android.systemui", 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        return (Integer) objM9749constructorimpl;
    }

    public final boolean wake() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceUnlockInput deviceUnlockInput = this;
            this.power.newWakeLock(268435466, "mika:wake").acquire(1000L);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m9756isSuccessimpl(objM9749constructorimpl) || key$default(this, 224, 0, this.inject, 2, null) || this.command.invoke(CollectionsKt.listOf((Object[]) new String[]{"input", "keyevent", "224"})).booleanValue();
    }

    public final boolean dismiss() {
        return this.command.invoke(CollectionsKt.listOf((Object[]) new String[]{"wm", "dismiss-keyguard"})).booleanValue();
    }

    public final boolean reveal() {
        Object objM9749constructorimpl;
        Integer systemUiUid = getSystemUiUid();
        if (systemUiUid != null) {
            int iIntValue = systemUiUid.intValue();
            if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    DeviceUnlockInput deviceUnlockInput = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(((WindowManager) this.context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                Rect rect = (Rect) objM9749constructorimpl;
                if (rect == null) {
                    return false;
                }
                float fExactCenterX = rect.exactCenterX();
                float fHeight = rect.bottom - (rect.height() * 0.15f);
                float fHeight2 = rect.top + (rect.height() * 0.45f);
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 0, jUptimeMillis, fHeight)) {
                    return false;
                }
                int i = 0;
                while (i < 6) {
                    try {
                        if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                            SystemClock.sleep(24L);
                            i++;
                            if (!reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 2, SystemClock.uptimeMillis(), fHeight + ((fHeight2 - fHeight) * (i / 6.0f)))) {
                            }
                        }
                        reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 3, SystemClock.uptimeMillis(), fHeight2);
                        return false;
                    } catch (Throwable th2) {
                        reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 3, SystemClock.uptimeMillis(), fHeight2);
                        throw th2;
                    }
                }
                if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                    boolean zReveal$send = reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 1, SystemClock.uptimeMillis(), fHeight2);
                    if (!zReveal$send) {
                        reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 3, SystemClock.uptimeMillis(), fHeight2);
                    }
                    return zReveal$send;
                }
                reveal$send(jUptimeMillis, fExactCenterX, this, iIntValue, 3, SystemClock.uptimeMillis(), fHeight2);
                return false;
            }
        }
        return false;
    }

    private static final boolean reveal$send(long j, float f, DeviceUnlockInput deviceUnlockInput, int i, int i2, long j2, float f2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j2, i2, f, f2, 0);
        try {
            motionEventObtain.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            Function2<InputEvent, Integer, Boolean> function2 = deviceUnlockInput.injectTo;
            Intrinsics.checkNotNull(motionEventObtain);
            return function2.invoke(motionEventObtain, Integer.valueOf(i)).booleanValue();
        } finally {
            motionEventObtain.recycle();
        }
    }

    public final boolean tap(int x, int y) {
        Integer systemUiUid = getSystemUiUid();
        if (systemUiUid != null) {
            int iIntValue = systemUiUid.intValue();
            if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (tap$send$5(jUptimeMillis, x, y, this, iIntValue, 0, jUptimeMillis)) {
                    return tap$send$5(jUptimeMillis, x, y, this, iIntValue, 1, jUptimeMillis + 30);
                }
                return false;
            }
        }
        return false;
    }

    private static final boolean tap$send$5(long j, int i, int i2, DeviceUnlockInput deviceUnlockInput, int i3, int i4, long j2) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j, j2, i4, i, i2, 0);
        try {
            motionEventObtain.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
            Function2<InputEvent, Integer, Boolean> function2 = deviceUnlockInput.injectTo;
            Intrinsics.checkNotNull(motionEventObtain);
            return function2.invoke(motionEventObtain, Integer.valueOf(i3)).booleanValue();
        } finally {
            motionEventObtain.recycle();
        }
    }

    public static /* synthetic */ boolean enter$default(DeviceUnlockInput deviceUnlockInput, int i, byte[] bArr, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return deviceUnlockInput.enter(i, bArr, i2);
    }

    public final boolean enter(int kind, byte[] bytes, int clear) throws Throwable {
        KeyEvent[] events;
        KeyEvent[] keyEventArr;
        int i;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i2 = 0;
        char[] cArr = new char[0];
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Integer systemUiUid = getSystemUiUid();
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) 8000);
        if (systemUiUid != null) {
            try {
                if (this.power.isInteractive() && this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked()) {
                    CredentialKind credentialKind = (CredentialKind) CollectionsKt.getOrNull(CredentialKind.getEntries(), kind);
                    if (credentialKind == null) {
                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                        if (booleanRef.element) {
                            for (int i3 : MODIFIERS) {
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                this.injectTo.invoke(new KeyEvent(jUptimeMillis2, jUptimeMillis2, 1, i3, 0, 0, -1, 0, 0, 257), systemUiUid);
                            }
                        }
                        return false;
                    }
                    int length = bytes.length;
                    for (int i4 = 0; i4 < length; i4++) {
                        byte b = bytes[i4];
                        if (!(32 <= b && b < 127)) {
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                            if (booleanRef.element) {
                                for (int i5 : MODIFIERS) {
                                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                                    this.injectTo.invoke(new KeyEvent(jUptimeMillis3, jUptimeMillis3, 1, i5, 0, 0, -1, 0, 0, 257), systemUiUid);
                                }
                            }
                            return false;
                        }
                    }
                    int length2 = bytes.length;
                    char[] cArr2 = new char[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        cArr2[i6] = (char) bytes[i6];
                    }
                    try {
                        if (!DeviceCredential.INSTANCE.valid(credentialKind, cArr2)) {
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(cArr2, (char) 0, 0, 0, 6, (Object) null);
                            if (booleanRef.element) {
                                for (int i7 : MODIFIERS) {
                                    long jUptimeMillis4 = SystemClock.uptimeMillis();
                                    this.injectTo.invoke(new KeyEvent(jUptimeMillis4, jUptimeMillis4, 1, i7, 0, 0, -1, 0, 0, 257), systemUiUid);
                                }
                            }
                            return false;
                        }
                        cArr = cArr2;
                        KeyCharacterMap keyCharacterMapLoad = KeyCharacterMap.load(-1);
                        if (credentialKind == CredentialKind.Password) {
                            events = keyCharacterMapLoad.getEvents(cArr);
                            if (events == null) {
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                if (booleanRef.element) {
                                    for (int i8 : MODIFIERS) {
                                        long jUptimeMillis5 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(jUptimeMillis5, jUptimeMillis5, 1, i8, 0, 0, -1, 0, 0, 257), systemUiUid);
                                    }
                                }
                                return false;
                            }
                        } else {
                            events = null;
                        }
                        KeyEvent[] keyEventArr2 = events;
                        if (credentialKind != CredentialKind.Pin) {
                            keyEventArr = keyEventArr2;
                            i = length2;
                            if (key(29, 12288, new AnonymousClass4(booleanRef, this, systemUiUid))) {
                                if (!key$default(this, 67, 0, new AnonymousClass5(booleanRef, this, systemUiUid), 2, null)) {
                                }
                            }
                            ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                            ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                            if (booleanRef.element) {
                                for (int i9 : MODIFIERS) {
                                    long jUptimeMillis6 = SystemClock.uptimeMillis();
                                    this.injectTo.invoke(new KeyEvent(jUptimeMillis6, jUptimeMillis6, 1, i9, 0, 0, -1, 0, 0, 257), systemUiUid);
                                }
                            }
                            return false;
                        }
                        int iCoerceIn = RangesKt.coerceIn(clear, 0, 16);
                        int i10 = 0;
                        while (i10 < iCoerceIn) {
                            int i11 = i10;
                            int i12 = iCoerceIn;
                            KeyEvent[] keyEventArr3 = keyEventArr2;
                            int i13 = length2;
                            if (!key$default(this, 67, 0, new DeviceUnlockInput$enter$3$1(booleanRef, this, systemUiUid), 2, null)) {
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                if (booleanRef.element) {
                                    for (int i14 : MODIFIERS) {
                                        long jUptimeMillis7 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(jUptimeMillis7, jUptimeMillis7, 1, i14, 0, 0, -1, 0, 0, 257), systemUiUid);
                                    }
                                }
                                return false;
                            }
                            i10 = i11 + 1;
                            keyEventArr2 = keyEventArr3;
                            length2 = i13;
                            iCoerceIn = i12;
                        }
                        keyEventArr = keyEventArr2;
                        i = length2;
                        if (credentialKind == CredentialKind.Pin) {
                            for (int i15 = 0; i15 < i; i15++) {
                                char c = cArr[i15];
                                if (SystemClock.uptimeMillis() <= jUptimeMillis && this.keyguard.isKeyguardLocked() && this.power.isInteractive()) {
                                    if (!key$default(this, c - ')', 0, new AnonymousClass6(booleanRef, this, systemUiUid), 2, null)) {
                                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                        ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                        if (booleanRef.element) {
                                            for (int i16 : MODIFIERS) {
                                                long jUptimeMillis8 = SystemClock.uptimeMillis();
                                                this.injectTo.invoke(new KeyEvent(jUptimeMillis8, jUptimeMillis8, 1, i16, 0, 0, -1, 0, 0, 257), systemUiUid);
                                            }
                                        }
                                        return false;
                                    }
                                }
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                if (booleanRef.element) {
                                    for (int i17 : MODIFIERS) {
                                        long jUptimeMillis9 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(jUptimeMillis9, jUptimeMillis9, 1, i17, 0, 0, -1, 0, 0, 257), systemUiUid);
                                    }
                                }
                                return false;
                            }
                        }
                        Intrinsics.checkNotNull(keyEventArr);
                        KeyEvent[] keyEventArr4 = keyEventArr;
                        int length3 = keyEventArr4.length;
                        int i18 = 0;
                        while (true) {
                            if (i18 < length3) {
                                KeyEvent keyEvent = keyEventArr4[i18];
                                keyEvent.setSource(257);
                                if (SystemClock.uptimeMillis() <= jUptimeMillis && this.keyguard.isKeyguardLocked() && this.power.isInteractive()) {
                                    Intrinsics.checkNotNull(keyEvent);
                                    if (enter$toKeyguard(booleanRef, this, systemUiUid, keyEvent)) {
                                        i18++;
                                    }
                                }
                                ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                                ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                                if (booleanRef.element) {
                                    for (int i19 : MODIFIERS) {
                                        long jUptimeMillis10 = SystemClock.uptimeMillis();
                                        this.injectTo.invoke(new KeyEvent(jUptimeMillis10, jUptimeMillis10, 1, i19, 0, 0, -1, 0, 0, 257), systemUiUid);
                                    }
                                }
                                return false;
                            }
                        }
                        SystemClock.sleep(200L);
                        boolean z = (this.keyguard.isKeyguardLocked() && this.keyguard.isDeviceLocked() && !key$default(this, 66, 0, new AnonymousClass7(booleanRef, this, systemUiUid), 2, null)) ? false : true;
                        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                        ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                        if (booleanRef.element) {
                            int[] iArr = MODIFIERS;
                            int length4 = iArr.length;
                            while (i2 < length4) {
                                int i20 = iArr[i2];
                                long jUptimeMillis11 = SystemClock.uptimeMillis();
                                this.injectTo.invoke(new KeyEvent(jUptimeMillis11, jUptimeMillis11, 1, i20, 0, 0, -1, 0, 0, 257), systemUiUid);
                                i2++;
                            }
                        }
                        return z;
                    } catch (Throwable th) {
                        th = th;
                        cArr = cArr2;
                    }
                    ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
                    ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
                    if (booleanRef.element && systemUiUid != null) {
                        int[] iArr2 = MODIFIERS;
                        int length5 = iArr2.length;
                        while (i2 < length5) {
                            int i21 = iArr2[i2];
                            long jUptimeMillis12 = SystemClock.uptimeMillis();
                            this.injectTo.invoke(new KeyEvent(jUptimeMillis12, jUptimeMillis12, 1, i21, 0, 0, -1, 0, 0, 257), systemUiUid);
                            i2++;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        ArraysKt.fill$default(bytes, (byte) 0, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (Object) null);
        if (booleanRef.element && systemUiUid != null) {
            for (int i22 : MODIFIERS) {
                long jUptimeMillis13 = SystemClock.uptimeMillis();
                this.injectTo.invoke(new KeyEvent(jUptimeMillis13, jUptimeMillis13, 1, i22, 0, 0, -1, 0, 0, 257), systemUiUid);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enter$toKeyguard(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num, InputEvent inputEvent) {
        booleanRef.element = true;
        Function2<InputEvent, Integer, Boolean> function2 = deviceUnlockInput.injectTo;
        Intrinsics.checkNotNull(num);
        return function2.invoke(inputEvent, num).booleanValue();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.DeviceUnlockInput$enter$4, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.DeviceUnlockInput$enter$5, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.DeviceUnlockInput$enter$6, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.shell.DeviceUnlockInput$enter$7, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<InputEvent, Boolean> {
        final /* synthetic */ Ref.BooleanRef $sent;
        final /* synthetic */ Integer $target;
        final /* synthetic */ DeviceUnlockInput this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(Ref.BooleanRef booleanRef, DeviceUnlockInput deviceUnlockInput, Integer num) {
            super(1, Intrinsics.Kotlin.class, "toKeyguard", "enter$toKeyguard(Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput;Ljava/lang/Integer;Landroid/view/InputEvent;)Z", 0);
            this.$sent = booleanRef;
            this.this$0 = deviceUnlockInput;
            this.$target = num;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(InputEvent p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(DeviceUnlockInput.enter$toKeyguard(this.$sent, this.this$0, this.$target, p0));
        }
    }

    static /* synthetic */ boolean key$default(DeviceUnlockInput deviceUnlockInput, int i, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return deviceUnlockInput.key(i, i2, function1);
    }

    private final boolean key(int code, int meta, Function1<? super InputEvent, Boolean> send) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, 0, code, 0, meta, -1, 0, 0, 257);
        if (send.invoke(keyEvent).booleanValue()) {
            KeyEvent keyEventChangeAction = KeyEvent.changeAction(keyEvent, 1);
            Intrinsics.checkNotNullExpressionValue(keyEventChangeAction, "changeAction(...)");
            if (send.invoke(keyEventChangeAction).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: DeviceUnlockInput.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/cap/phone/shell/DeviceUnlockInput$Companion;", "", "<init>", "()V", "SYSTEM_UI", "", "MAX_CLEAR", "", "TAP_MS", "", "MODIFIERS", "", "getMODIFIERS", "()[I", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int[] getMODIFIERS() {
            return DeviceUnlockInput.MODIFIERS;
        }
    }
}
