package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityWindowInfo;
import android.widget.FrameLayout;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.wangzan101.mika.i18n.AppLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: OverlayHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JN\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\b\u0015¢\u0006\u0002\u0010\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001aJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001eJ2\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H 0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\u0010J\r\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\bH\u0000¢\u0006\u0002\b+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/OverlayHost;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenAccessibility;)V", "windows", "", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", "injectedGestures", "Lcom/wangzan101/mika/cap/phone/a11y/InjectedGestures;", AbstractCircuitBreaker.PROPERTY_NAME, "placement", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayPlacement;", "onOutside", "Lkotlin/Function0;", "", "touchable", "", "secure", "content", "Landroidx/compose/runtime/Composable;", "(Lcom/wangzan101/mika/cap/phone/a11y/OverlayPlacement;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function2;)Lcom/wangzan101/mika/cap/phone/a11y/OverlayWindow;", "area", "Lcom/wangzan101/mika/cap/phone/a11y/OverlayArea;", "imeTop", "Lkotlinx/coroutines/flow/Flow;", "", "fullscreenChanges", "readImeTop", "()Ljava/lang/Integer;", "passInjectedGesturesThrough", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeAll", "wm", "Landroid/view/WindowManager;", "wm$app_release", "forget", "window", "forget$app_release", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OverlayHost {

    @Deprecated
    public static final int FALLBACK_INSET_DP = 24;

    @Deprecated
    public static final String TAG = "MikaOverlay";
    private final InjectedGestures injectedGestures;
    private final ScreenAccessibility service;
    private final List<OverlayWindow> windows;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public OverlayHost(ScreenAccessibility service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.windows = new ArrayList();
        this.injectedGestures = new InjectedGestures(new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.OverlayHost$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OverlayHost.injectedGestures$lambda$1(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit injectedGestures$lambda$1(OverlayHost overlayHost, final boolean z) throws Throwable {
        InjectedGesturesKt.forEachGestureWindow(CollectionsKt.toList(overlayHost.windows), new Function1() { // from class: com.wangzan101.mika.cap.phone.a11y.OverlayHost$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OverlayHost.injectedGestures$lambda$1$lambda$0(z, (OverlayWindow) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit injectedGestures$lambda$1$lambda$0(boolean z, OverlayWindow it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.isolateInjectedGestures$app_release(z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OverlayWindow open$default(OverlayHost overlayHost, OverlayPlacement overlayPlacement, Function0 function0, boolean z, boolean z2, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        Function0 function1 = function0;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        return overlayHost.open(overlayPlacement, function1, z3, z2, function2);
    }

    public final OverlayWindow open(OverlayPlacement placement, Function0<Unit> onOutside, boolean touchable, boolean secure, Function2<? super Composer, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        Intrinsics.checkNotNullParameter(content, "content");
        OverlayOwners overlayOwners = new OverlayOwners();
        OverlayFrame overlayFrame = new OverlayFrame(this.service);
        OverlayFrame overlayFrame2 = overlayFrame;
        ViewTreeLifecycleOwner.set(overlayFrame2, overlayOwners);
        ViewTreeSavedStateRegistryOwner.set(overlayFrame2, overlayOwners);
        ViewTreeViewModelStoreOwner.set(overlayFrame2, overlayOwners);
        ComposeView composeView = new ComposeView(AppLanguage.INSTANCE.wrap(this.service), null, 0, 6, null);
        composeView.setContent(content);
        overlayFrame.addView(composeView, new FrameLayout.LayoutParams(-2, -2));
        overlayFrame.setOnOutside(onOutside);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2032, ((!touchable || this.injectedGestures.getIsolated()) ? 16 : 0) | 262440 | (secure ? 8192 : 0), -3);
        if (Build.VERSION.SDK_INT >= 30) {
            layoutParams.setFitInsetsTypes(0);
        }
        layoutParams.layoutInDisplayCutoutMode = Build.VERSION.SDK_INT >= 30 ? 3 : 1;
        OverlayHostKt.place(layoutParams, placement);
        OverlayWindow overlayWindow = new OverlayWindow(this, overlayFrame, layoutParams, overlayOwners, touchable);
        overlayOwners.start();
        try {
            wm$app_release().addView(overlayFrame, layoutParams);
            this.windows.add(overlayWindow);
            return overlayWindow;
        } catch (RuntimeException e) {
            Log.w(TAG, "overlay unavailable", e);
            overlayOwners.destroy();
            return null;
        }
    }

    public final OverlayArea area() {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OverlayHost overlayHost = this;
            WindowMetrics currentWindowMetrics = wm$app_release().getCurrentWindowMetrics();
            Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
            Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            objM9749constructorimpl = Result.m9749constructorimpl(new OverlayArea(currentWindowMetrics.getBounds().width(), currentWindowMetrics.getBounds().height(), insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, insetsIgnoringVisibility.bottom));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9752exceptionOrNullimpl(objM9749constructorimpl) != null) {
            DisplayMetrics displayMetrics = this.service.getResources().getDisplayMetrics();
            int i = (int) (24 * displayMetrics.density);
            objM9749constructorimpl = new OverlayArea(displayMetrics.widthPixels, displayMetrics.heightPixels, 0, i, 0, i, 20, null);
        }
        return (OverlayArea) objM9749constructorimpl;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$1", f = "OverlayHost.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    static final class C09441 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C09441(Continuation<? super C09441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09441 c09441 = new C09441(continuation);
            c09441.L$0 = obj;
            return c09441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C09441) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (((FlowCollector) this.L$0).emit(Unit.INSTANCE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Flow<Integer> imeTop() {
        final Flow flowOnStart = FlowKt.onStart(this.service.windowChanges(), new C09441(null));
        return FlowKt.distinctUntilChanged(new Flow<Integer>() { // from class: com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation continuation) {
                Object objCollect = flowOnStart.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ OverlayHost this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.OverlayHost$imeTop$$inlined$map$1$2", f = "OverlayHost.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, OverlayHost overlayHost) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = overlayHost;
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
                        Integer imeTop = this.this$0.readImeTop();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(imeTop, anonymousClass1) == coroutine_suspended) {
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
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.OverlayHost$fullscreenChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.OverlayHost$fullscreenChanges$1", f = "OverlayHost.kt", i = {0, 1}, l = {203, 214}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = OverlayHost.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Boolean> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003b  */
        /* JADX WARN: Code duplicated, block: B:17:0x0068 A[Catch: all -> 0x0124, TryCatch #0 {all -> 0x0124, blocks: (B:14:0x003e, B:15:0x0062, B:17:0x0068, B:19:0x0075, B:20:0x0079, B:32:0x00b1, B:34:0x00b5, B:36:0x00bf, B:38:0x00f9, B:39:0x0106, B:23:0x008a, B:26:0x0095, B:27:0x009c, B:30:0x00ab), top: B:55:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0088  */
        /* JADX WARN: Code duplicated, block: B:23:0x008a A[Catch: all -> 0x0124, TryCatch #0 {all -> 0x0124, blocks: (B:14:0x003e, B:15:0x0062, B:17:0x0068, B:19:0x0075, B:20:0x0079, B:32:0x00b1, B:34:0x00b5, B:36:0x00bf, B:38:0x00f9, B:39:0x0106, B:23:0x008a, B:26:0x0095, B:27:0x009c, B:30:0x00ab), top: B:55:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0094  */
        /* JADX WARN: Code duplicated, block: B:26:0x0095 A[Catch: all -> 0x0124, TryCatch #0 {all -> 0x0124, blocks: (B:14:0x003e, B:15:0x0062, B:17:0x0068, B:19:0x0075, B:20:0x0079, B:32:0x00b1, B:34:0x00b5, B:36:0x00bf, B:38:0x00f9, B:39:0x0106, B:23:0x008a, B:26:0x0095, B:27:0x009c, B:30:0x00ab), top: B:55:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b5 A[Catch: all -> 0x0124, TryCatch #0 {all -> 0x0124, blocks: (B:14:0x003e, B:15:0x0062, B:17:0x0068, B:19:0x0075, B:20:0x0079, B:32:0x00b1, B:34:0x00b5, B:36:0x00bf, B:38:0x00f9, B:39:0x0106, B:23:0x008a, B:26:0x0095, B:27:0x009c, B:30:0x00ab), top: B:55:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00be  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f9 A[Catch: all -> 0x0124, TryCatch #0 {all -> 0x0124, blocks: (B:14:0x003e, B:15:0x0062, B:17:0x0068, B:19:0x0075, B:20:0x0079, B:32:0x00b1, B:34:0x00b5, B:36:0x00bf, B:38:0x00f9, B:39:0x0106, B:23:0x008a, B:26:0x0095, B:27:0x009c, B:30:0x00ab), top: B:55:0x003e }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0139  */
        /* JADX WARN: Code duplicated, block: B:48:0x0147 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x0148  */
        /* JADX WARN: Code duplicated, block: B:52:0x0158 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x0062 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0156 -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 348
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.OverlayHost.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow<Boolean> fullscreenChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass1(null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    public final Integer readImeTop() {
        Object objM9749constructorimpl;
        Object next;
        Integer numValueOf;
        try {
            Result.Companion companion = Result.INSTANCE;
            OverlayHost overlayHost = this;
            List<AccessibilityWindowInfo> windows = this.service.getWindows();
            Intrinsics.checkNotNullExpressionValue(windows, "getWindows(...)");
            Iterator<T> it = windows.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((AccessibilityWindowInfo) next).getType() != 2);
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo != null) {
                Rect rect = new Rect();
                accessibilityWindowInfo.getBoundsInScreen(rect);
                if (rect.isEmpty()) {
                    rect = null;
                }
                if (rect != null) {
                    numValueOf = Integer.valueOf(rect.top);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(numValueOf);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
    }

    public final <T> Object passInjectedGesturesThrough(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return this.injectedGestures.passThrough(function1, continuation);
    }

    public final void closeAll() {
        Iterator it = CollectionsKt.toList(this.windows).iterator();
        while (it.hasNext()) {
            ((OverlayWindow) it.next()).close();
        }
    }

    public final WindowManager wm$app_release() {
        Object systemService = this.service.getSystemService(WindowManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        return (WindowManager) systemService;
    }

    public final void forget$app_release(OverlayWindow window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.windows.remove(window);
    }

    /* JADX INFO: compiled from: OverlayHost.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/OverlayHost$Companion;", "", "<init>", "()V", "TAG", "", "FALLBACK_INSET_DP", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
