package com.wangzan101.mika.cap.phone.a11y;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.accessibilityservice.GestureDescription;
import android.app.Application;
import android.app.Notification;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallTelecomEventsKt;
import com.wangzan101.mika.cap.phone.sms.SmsLoginRuntime;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.learn.teach.TeachObservation;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.teach.TeachEvents;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenAccessibility.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 82\u00020\u0001:\u0003678B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0002J\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J&\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ,\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00142\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010'J$\u0010(\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0014H\u0082@¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-H\u0086@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u00020-H\u0082@¢\u0006\u0002\u0010.J\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u0011012\u0006\u0010\u0016\u001a\u00020\u0017J\f\u00102\u001a\b\u0012\u0004\u0012\u00020301J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000501J\u0010\u00105\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "onServiceConnected", "", "onUnbind", "", "intent", "Landroid/content/Intent;", "onDestroy", "clearInstance", "overlayHost", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayHost;", "overlays", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "windowsOn", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "displayId", "", "gesture", "path", "Landroid/graphics/Path;", "durationMs", "", "(ILandroid/graphics/Path;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paths", "(ILjava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "taps", "x", "", "y", "count", "holdMs", "gapMs", "(IFFIJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "strokes", "Landroid/accessibilityservice/GestureDescription$StrokeDescription;", "(ILjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "takeMainScreenshot", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenshotOnce", "eventsFor", "Lkotlinx/coroutines/flow/Flow;", "notificationEvents", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "windowChanges", "displayOf", "DisplayEvent", "MainShot", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ScreenAccessibility extends AccessibilityService {
    private static final int EVENT_BUFFER = 64;
    private static final long SCREENSHOT_INTERVAL_MS = 1000;
    private static final String TAG = "MikaA11y";
    private static final MutableStateFlow<ScreenAccessibility> _instance;
    private static final StateFlow<ScreenAccessibility> instance;
    private OverlayHost overlayHost;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final MutableSharedFlow<DisplayEvent> events = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);
    private static final MutableSharedFlow<Unit> windowChanges = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
    private static final AtomicLong windowGeneration = new AtomicLong();
    private static final AtomicLong mainInteractions = new AtomicLong();
    private static final Set<Integer> MAIN_INTERACTIONS = SetsKt.setOf((Object[]) new Integer[]{1, 2, 4096, 16, 1048576});
    private static final MutableSharedFlow<ScreenEvent> notifications = SharedFlowKt.MutableSharedFlow$default(0, 64, BufferOverflow.DROP_OLDEST, 1, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility", f = "ScreenAccessibility.kt", i = {}, l = {154, 154}, m = "dispatch", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenAccessibility.this.dispatch(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$takeMainScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility", f = "ScreenAccessibility.kt", i = {}, l = {169, 171, 172}, m = "takeMainScreenshot", n = {}, s = {})
    static final class C09451 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C09451(Continuation<? super C09451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenAccessibility.this.takeMainScreenshot(this);
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$DisplayEvent;", "", "displayId", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "<init>", "(ILandroid/view/accessibility/AccessibilityEvent;)V", "getDisplayId", "()I", "getEvent", "()Landroid/view/accessibility/AccessibilityEvent;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class DisplayEvent {
        private final int displayId;
        private final AccessibilityEvent event;

        public DisplayEvent(int i, AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.displayId = i;
            this.event = event;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final AccessibilityEvent getEvent() {
            return this.event;
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        AccessibilityServiceInfo serviceInfo = getServiceInfo();
        if (serviceInfo != null && (serviceInfo.flags & 2) == 0) {
            serviceInfo.flags |= 2;
            setServiceInfo(serviceInfo);
        }
        _instance.setValue(this);
        Log.i(TAG, "accessibility service connected");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Log.i(TAG, "accessibility service unbound");
        clearInstance();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        clearInstance();
        super.onDestroy();
    }

    private final void clearInstance() {
        _instance.compareAndSet(this, null);
        OverlayHost overlayHost = this.overlayHost;
        if (overlayHost != null) {
            overlayHost.closeAll();
        }
        this.overlayHost = null;
    }

    public final OverlayHost overlays() {
        OverlayHost overlayHost = this.overlayHost;
        if (overlayHost != null) {
            return overlayHost;
        }
        OverlayHost overlayHost2 = new OverlayHost(this);
        this.overlayHost = overlayHost2;
        return overlayHost2;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
        int iDisplayOf;
        Bundle bundle;
        CharSequence charSequence;
        Bundle bundle2;
        CharSequence charSequence2;
        int iDisplayOf2;
        TeachObservation teachObservationCapture;
        CallRuntime runningCalls$app_release;
        AppAccessStore appAccess;
        Intrinsics.checkNotNullParameter(event, "event");
        if (instance.getValue() != this) {
            return;
        }
        if (MAIN_INTERACTIONS.contains(Integer.valueOf(event.getEventType())) && displayOf(event) == 0) {
            mainInteractions.incrementAndGet();
        }
        if (event.getEventType() == 4194304) {
            windowChanges.tryEmit(Unit.INSTANCE);
        }
        if (event.getEventType() == 4194304 || event.getEventType() == 32) {
            windowGeneration.incrementAndGet();
        }
        Application application = getApplication();
        MikaApp mikaApp = application instanceof MikaApp ? (MikaApp) application : null;
        if (mikaApp != null) {
            if (mikaApp.getAppAccess().getSensitiveUi()) {
                CharSequence packageName = event.getPackageName();
                if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, mikaApp.getPackageName())) {
                    return;
                }
            }
            SmsLoginRuntime smsLogin = mikaApp.getPhone().getSmsLogin();
            CharSequence packageName2 = event.getPackageName();
            if (smsLogin.isPrivate(packageName2 != null ? packageName2.toString() : null)) {
                return;
            }
            if (mikaApp.getPhone().getSmsLogin().getPrivateLoginActive() && event.getEventType() == 64) {
                return;
            }
        }
        AppAccessState appAccessStateCurrent = (mikaApp == null || (appAccess = mikaApp.getAppAccess()) == null) ? null : appAccess.current();
        if (appAccessStateCurrent != null) {
            CharSequence packageName3 = event.getPackageName();
            if (appAccessStateCurrent.denial(packageName3 != null ? packageName3.toString() : null) != null) {
                return;
            }
        }
        if (mikaApp != null && (runningCalls$app_release = mikaApp.getRunningCalls$app_release()) != null) {
            CallTelecomEventsKt.onCallerLabelEvent(runningCalls$app_release, this, event);
        }
        if (mikaApp != null && mikaApp.getTeachReady() && mikaApp.getTeach().wantsEvents() && (iDisplayOf2 = displayOf(event)) != -1 && (teachObservationCapture = TeachEvents.INSTANCE.capture(event, iDisplayOf2)) != null) {
            mikaApp.getTeach().offer(teachObservationCapture);
        }
        if (event.getEventType() == 64) {
            MutableSharedFlow<ScreenEvent> mutableSharedFlow = notifications;
            if (mutableSharedFlow.getSubscriptionCount().getValue().intValue() > 0) {
                Parcelable parcelableData = event.getParcelableData();
                Notification notification = parcelableData instanceof Notification ? (Notification) parcelableData : null;
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{(notification == null || (bundle2 = notification.extras) == null || (charSequence2 = bundle2.getCharSequence(NotificationCompat.EXTRA_TITLE)) == null) ? null : charSequence2.toString(), (notification == null || (bundle = notification.extras) == null || (charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT)) == null) ? null : charSequence.toString()}), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                if (StringsKt.isBlank(strJoinToString$default)) {
                    List<CharSequence> text = event.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                }
                String str = strJoinToString$default;
                CharSequence packageName4 = event.getPackageName();
                mutableSharedFlow.tryEmit(new ScreenEvent("notification", packageName4 != null ? packageName4.toString() : null, StringsKt.take(str, 2000)));
            }
        }
        MutableSharedFlow<DisplayEvent> mutableSharedFlow2 = events;
        if (mutableSharedFlow2.getSubscriptionCount().getValue().intValue() == 0 || (iDisplayOf = displayOf(event)) == -1) {
            return;
        }
        mutableSharedFlow2.tryEmit(new DisplayEvent(iDisplayOf, new AccessibilityEvent(event)));
    }

    public final List<AccessibilityWindowInfo> windowsOn(int displayId) {
        ScreenAccessibility value = instance.getValue();
        if (value == null) {
            return CollectionsKt.emptyList();
        }
        if (Build.VERSION.SDK_INT >= 30) {
            List<AccessibilityWindowInfo> list = value.getWindowsOnAllDisplays().get(displayId);
            return list == null ? CollectionsKt.emptyList() : list;
        }
        if (displayId != 0) {
            return CollectionsKt.emptyList();
        }
        List<AccessibilityWindowInfo> windows = value.getWindows();
        return windows == null ? CollectionsKt.emptyList() : windows;
    }

    public final Object gesture(int i, Path path, long j, Continuation<? super Boolean> continuation) {
        return gesture(i, CollectionsKt.listOf(path), j, continuation);
    }

    public final Object gesture(int i, List<? extends Path> list, long j, Continuation<? super Boolean> continuation) {
        List<? extends Path> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new GestureDescription.StrokeDescription((Path) it.next(), 0L, RangesKt.coerceAtLeast(j, 1L)));
        }
        return dispatch(i, arrayList, continuation);
    }

    public final Object taps(int i, float f, float f2, int i2, long j, long j2, Continuation<? super Boolean> continuation) {
        Path path = new Path();
        path.moveTo(f, f2);
        IntRange intRangeUntil = RangesKt.until(0, i2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(new GestureDescription.StrokeDescription(path, (j + j2) * ((long) ((IntIterator) it).nextInt()), RangesKt.coerceAtLeast(j, 1L)));
        }
        return dispatch(i, arrayList, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dispatch(int i, List<? extends GestureDescription.StrokeDescription> list, Continuation<? super Boolean> continuation) {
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
        Object objDispatch$send = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objDispatch$send);
                return Boxing.boxBoolean(((Boolean) objDispatch$send).booleanValue());
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(objDispatch$send);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDispatch$send);
        ScreenAccessibility value = instance.getValue();
        if (value == null) {
            return Boxing.boxBoolean(false);
        }
        GestureDescription.Builder displayId = new GestureDescription.Builder().setDisplayId(i);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            displayId.addStroke((GestureDescription.StrokeDescription) it.next());
        }
        GestureDescription gestureDescriptionBuild = displayId.build();
        OverlayHost overlayHost = value.overlayHost;
        if (overlayHost == null) {
            anonymousClass1.label = 2;
            objDispatch$send = dispatch$send(value, gestureDescriptionBuild, anonymousClass1);
            return objDispatch$send == coroutine_suspended ? coroutine_suspended : objDispatch$send;
        }
        AnonymousClass2 anonymousClass2 = value.new AnonymousClass2(gestureDescriptionBuild, null);
        anonymousClass1.label = 1;
        objDispatch$send = overlayHost.passInjectedGesturesThrough(anonymousClass2, anonymousClass1);
        if (objDispatch$send == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(((Boolean) objDispatch$send).booleanValue());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$dispatch$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$dispatch$2", f = "ScreenAccessibility.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ GestureDescription $gesture;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GestureDescription gestureDescription, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$gesture = gestureDescription;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ScreenAccessibility.this.new AnonymousClass2(this.$gesture, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ScreenAccessibility.dispatch$send(ScreenAccessibility.this, this.$gesture, this);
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

    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "", "Ok", "Secure", "Failed", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Failed;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Ok;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Secure;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface MainShot {

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Ok;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements MainShot {
            public static final int $stable = 8;
            private final Bitmap bitmap;

            public Ok(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                this.bitmap = bitmap;
            }

            public final Bitmap getBitmap() {
                return this.bitmap;
            }
        }

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Secure;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Secure implements MainShot {
            public static final int $stable = 0;
            public static final Secure INSTANCE = new Secure();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secure)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1206428555;
            }

            public String toString() {
                return "Secure";
            }

            private Secure() {
            }
        }

        /* JADX INFO: compiled from: ScreenAccessibility.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot$Failed;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$MainShot;", "code", "", "<init>", "(I)V", "getCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements MainShot {
            public static final int $stable = 0;
            private final int code;

            public static /* synthetic */ Failed copy$default(Failed failed, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = failed.code;
                }
                return failed.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCode() {
                return this.code;
            }

            public final Failed copy(int code) {
                return new Failed(code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.code == ((Failed) other).code;
            }

            public int hashCode() {
                return Integer.hashCode(this.code);
            }

            public String toString() {
                return "Failed(code=" + this.code + ")";
            }

            public Failed(int i) {
                this.code = i;
            }

            public final int getCode() {
                return this.code;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object takeMainScreenshot(Continuation<? super MainShot> continuation) {
        C09451 c09451;
        if (continuation instanceof C09451) {
            c09451 = (C09451) continuation;
            if ((c09451.label & Integer.MIN_VALUE) != 0) {
                c09451.label -= Integer.MIN_VALUE;
            } else {
                c09451 = new C09451(continuation);
            }
        } else {
            c09451 = new C09451(continuation);
        }
        Object objScreenshotOnce = c09451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09451.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objScreenshotOnce);
            } else if (i == 2) {
                ResultKt.throwOnFailure(objScreenshotOnce);
                c09451.label = 3;
                objScreenshotOnce = screenshotOnce(c09451);
                if (objScreenshotOnce == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objScreenshotOnce);
            }
            return objScreenshotOnce;
        }
        ResultKt.throwOnFailure(objScreenshotOnce);
        c09451.label = 1;
        objScreenshotOnce = screenshotOnce(c09451);
        if (objScreenshotOnce == coroutine_suspended) {
            return coroutine_suspended;
        }
        objScreenshotOnce = (MainShot) objScreenshotOnce;
        if ((objScreenshotOnce instanceof MainShot.Failed) && ((MainShot.Failed) objScreenshotOnce).getCode() == 3) {
            c09451.label = 2;
            if (DelayKt.delay(1000L, c09451) == coroutine_suspended) {
                return coroutine_suspended;
            }
            c09451.label = 3;
            objScreenshotOnce = screenshotOnce(c09451);
            if (objScreenshotOnce == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return objScreenshotOnce;
    }

    public final Flow<AccessibilityEvent> eventsFor(final int displayId) {
        final MutableSharedFlow<DisplayEvent> mutableSharedFlow = events;
        final Flow<DisplayEvent> flow = new Flow<DisplayEvent>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ScreenAccessibility.DisplayEvent> flowCollector, Continuation continuation) {
                Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector, displayId), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ int $displayId$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$filter$1$2", f = "ScreenAccessibility.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, int i) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$displayId$inlined = i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((ScreenAccessibility.DisplayEvent) obj).getDisplayId() == this.$displayId$inlined) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
        return new Flow<AccessibilityEvent>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$eventsFor$$inlined$map$1$2", f = "ScreenAccessibility.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        AccessibilityEvent event = ((ScreenAccessibility.DisplayEvent) obj).getEvent();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(event, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    public final Flow<ScreenEvent> notificationEvents() {
        return notifications;
    }

    public final Flow<Unit> windowChanges() {
        return windowChanges;
    }

    private final int displayOf(AccessibilityEvent event) {
        if (Build.VERSION.SDK_INT >= 33) {
            return event.getDisplayId();
        }
        int windowId = event.getWindowId();
        if (windowId == -1) {
            return -1;
        }
        if (Build.VERSION.SDK_INT < 30) {
            List<AccessibilityWindowInfo> windows = getWindows();
            Intrinsics.checkNotNull(windows);
            List<AccessibilityWindowInfo> list = windows;
            if ((list instanceof Collection) && list.isEmpty()) {
                return -1;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((AccessibilityWindowInfo) it.next()).getId() == windowId) {
                    return 0;
                }
            }
            return -1;
        }
        SparseArray<List<AccessibilityWindowInfo>> windowsOnAllDisplays = getWindowsOnAllDisplays();
        Intrinsics.checkNotNullExpressionValue(windowsOnAllDisplays, "getWindowsOnAllDisplays(...)");
        int size = windowsOnAllDisplays.size();
        for (int i = 0; i < size; i++) {
            List<AccessibilityWindowInfo> listValueAt = windowsOnAllDisplays.valueAt(i);
            Intrinsics.checkNotNullExpressionValue(listValueAt, "valueAt(...)");
            List<AccessibilityWindowInfo> list2 = listValueAt;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (((AccessibilityWindowInfo) it2.next()).getId() == windowId) {
                        return windowsOnAllDisplays.keyAt(i);
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: compiled from: ScreenAccessibility.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u0012\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$Companion;", "", "<init>", "()V", "EVENT_BUFFER", "", "SCREENSHOT_INTERVAL_MS", "", "events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility$DisplayEvent;", "windowChanges", "", "windowGeneration", "Ljava/util/concurrent/atomic/AtomicLong;", "mainInteractions", "MAIN_INTERACTIONS", "", "mainInteractionCount", "notifications", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "TAG", "", "_instance", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "instance", "Lkotlinx/coroutines/flow/StateFlow;", "getInstance", "()Lkotlinx/coroutines/flow/StateFlow;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final long windowGeneration() {
            return ScreenAccessibility.windowGeneration.get();
        }

        public final long mainInteractionCount() {
            return ScreenAccessibility.mainInteractions.get();
        }

        public final StateFlow<ScreenAccessibility> getInstance() {
            return ScreenAccessibility.instance;
        }
    }

    static {
        MutableStateFlow<ScreenAccessibility> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        _instance = MutableStateFlow;
        instance = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object screenshotOnce(Continuation<? super MainShot> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        ScreenAccessibility screenAccessibility = (ScreenAccessibility) instance.getValue();
        if (screenAccessibility == null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m9749constructorimpl(new MainShot.Failed(2)));
        } else if (Build.VERSION.SDK_INT < 30) {
            Result.Companion companion2 = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m9749constructorimpl(new MainShot.Failed(1)));
        } else {
            screenAccessibility.takeScreenshot(0, screenAccessibility.getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$screenshotOnce$2$1
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Object objM9749constructorimpl;
                    Bitmap bitmapCopy;
                    Intrinsics.checkNotNullParameter(result, "result");
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        ScreenAccessibility$screenshotOnce$2$1 screenAccessibility$screenshotOnce$2$1 = this;
                        HardwareBuffer hardwareBuffer = result.getHardwareBuffer();
                        try {
                            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, result.getColorSpace());
                            if (bitmapWrapHardwareBuffer == null) {
                                AutoCloseableKt.closeFinally(hardwareBuffer, null);
                                bitmapCopy = null;
                            } else {
                                bitmapCopy = bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false);
                                bitmapWrapHardwareBuffer.recycle();
                                AutoCloseableKt.closeFinally(hardwareBuffer, null);
                            }
                            objM9749constructorimpl = Result.m9749constructorimpl(bitmapCopy);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AutoCloseableKt.closeFinally(hardwareBuffer, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                    }
                    Bitmap bitmap = (Bitmap) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
                    if (cancellableContinuationImpl2.isActive()) {
                        CancellableContinuation<ScreenAccessibility.MainShot> cancellableContinuation = cancellableContinuationImpl2;
                        ScreenAccessibility.MainShot ok = bitmap != null ? new ScreenAccessibility.MainShot.Ok(bitmap) : new ScreenAccessibility.MainShot.Failed(1);
                        Result.Companion companion5 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m9749constructorimpl(ok));
                    }
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    boolean z = Build.VERSION.SDK_INT >= 34 && errorCode == 6;
                    if (cancellableContinuationImpl2.isActive()) {
                        CancellableContinuation<ScreenAccessibility.MainShot> cancellableContinuation = cancellableContinuationImpl2;
                        Result.Companion companion3 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m9749constructorimpl(z ? ScreenAccessibility.MainShot.Secure.INSTANCE : new ScreenAccessibility.MainShot.Failed(errorCode)));
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object dispatch$send(ScreenAccessibility screenAccessibility, GestureDescription gestureDescription, Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        if (!screenAccessibility.dispatchGesture(gestureDescription, new AccessibilityService.GestureResultCallback() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenAccessibility$dispatch$send$2$callback$1
            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription2) {
                Intrinsics.checkNotNullParameter(gestureDescription2, "gestureDescription");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(true));
                }
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription2) {
                Intrinsics.checkNotNullParameter(gestureDescription2, "gestureDescription");
                if (cancellableContinuationImpl2.isActive()) {
                    CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m9749constructorimpl(false));
                }
            }
        }, null) && cancellableContinuationImpl2.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m9749constructorimpl(Boxing.boxBoolean(false)));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
