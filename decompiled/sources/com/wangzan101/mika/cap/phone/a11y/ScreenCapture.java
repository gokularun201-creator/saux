package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenFacts;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiTreeNode;
import com.wangzan101.mika.core.screen.uistate.UiWindowTree;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenCapture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0002\b\tJ\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007H\u0086@¢\u0006\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\fJ\u000e\u0010\u0015\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\fJ\u000e\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\fJ\u0018\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\"J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J\u0010\u0010&\u001a\u0004\u0018\u00010'H\u0086@¢\u0006\u0002\u0010\fJ\r\u0010(\u001a\u00020\u001aH\u0000¢\u0006\u0002\b)J\u0018\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0011H\u0080@¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u0007H\u0086@¢\u0006\u0002\u0010\fJ\u0010\u00100\u001a\u0004\u0018\u000101H\u0086@¢\u0006\u0002\u0010\fJ\u000e\u00102\u001a\u000203H\u0086@¢\u0006\u0002\u0010\fJ\u0016\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010-J\u0016\u00106\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010-J(\u00107\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010\u000b2\u0006\u00105\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010:J\u001d\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000bH\u0000¢\u0006\u0002\b?J*\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010B\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u000b2\u0006\u00105\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010:J6\u0010D\u001a\b\u0012\u0004\u0012\u00020A0\u00072\u0006\u0010B\u001a\u00020\u000b2\b\u0010C\u001a\u0004\u0018\u00010\u000b2\u0006\u0010E\u001a\u00020\u00112\u0006\u0010F\u001a\u00020GH\u0086@¢\u0006\u0002\u0010HR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenCapture;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "windows", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "windows$app_release", "accessPackages", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenRead;", "read$app_release", "treeHash", "", "treeHash$app_release", "ensureDisplay", "", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "smsSnapshot", "register", "", "smsSnapshot$app_release", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "capture", "fullResourceIds", "capture$app_release", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundTaskPackage", "foregroundTaskPackage$app_release", "foregroundApps", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$TargetApp;", "screenshotPng", "", "frameServable", "frameServable$app_release", "awaitFrameAfter", "startedAt", "awaitFrameAfter$app_release", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readVisibleText", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "waitStable", "timeoutMs", "awaitChange", "waitFor", "condition", "value", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsText", "node", "Lcom/wangzan101/mika/core/screen/uistate/UiTreeNode;", "text", "containsText$app_release", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "packageName", "watchEvents", "durationMs", "maxEvents", "", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenCapture {
    public static final int $stable = 8;
    private final AndroidScreen screen;

    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FrameFreshness.Serve.values().length];
            try {
                iArr[FrameFreshness.Serve.Guarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FrameFreshness.Serve.Fresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ScreenCapture(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
    }

    public final List<AccessibilityWindowInfo> windows$app_release() {
        return this.screen.getA11y().windowsOn(this.screen.getDisplayId$app_release());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$accessPackages$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$accessPackages$2", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new AnonymousClass2(continuation);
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
            CharSequence packageName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenCapture.this.screen.getHasDisplay$app_release()) {
                    return CollectionsKt.emptyList();
                }
                List<AccessibilityWindowInfo> listWindows$app_release = ScreenCapture.this.windows$app_release();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listWindows$app_release) {
                    if (((AccessibilityWindowInfo) obj2).getType() == 1) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo root = ((AccessibilityWindowInfo) it.next()).getRoot();
                    arrayList3.add((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString());
                }
                ArrayList arrayList4 = arrayList3;
                return arrayList4.isEmpty() ? CollectionsKt.listOfNotNull(ScreenCapture.this.foregroundTaskPackage$app_release()) : arrayList4;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object accessPackages(Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    public final ScreenRead read$app_release() {
        return ScreenReader.INSTANCE.read(windows$app_release(), this.screen.getScreenWidth$app_release(), this.screen.getScreenHeight$app_release());
    }

    public final long treeHash$app_release() {
        return ScreenReader.INSTANCE.hash(windows$app_release());
    }

    public final Object ensureDisplay(Continuation<? super Unit> continuation) {
        Object obj = this.screen.getDisplay$app_release().get(continuation);
        return obj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    public final Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        return capture$app_release$default(this, true, false, continuation, 2, null);
    }

    public final Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return capture$app_release$default(this, false, false, continuation, 2, null);
    }

    public final Object smsSnapshot$app_release(boolean z, Continuation<? super ScreenSnapshot> continuation) {
        return capture$app_release(z, true, continuation);
    }

    public static /* synthetic */ Object capture$app_release$default(ScreenCapture screenCapture, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return screenCapture.capture$app_release(z, z2, continuation);
    }

    public final Object capture$app_release(boolean z, boolean z2, Continuation<? super ScreenSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ScreenCapture$capture$2(this, z, z2, null), continuation);
    }

    public final String foregroundTaskPackage$app_release() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        if (!this.screen.getHasDisplay$app_release()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenCapture screenCapture = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = -1;
        }
        int iIntValue = ((Number) objM9749constructorimpl).intValue();
        if (iIntValue < 0) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ScreenCapture screenCapture2 = this;
            objM9749constructorimpl2 = Result.m9749constructorimpl(this.screen.getShell().packageOfTask(iIntValue));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = null;
        }
        String str = (String) objM9749constructorimpl2;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$1", f = "ScreenCapture.kt", i = {0}, l = {113, 114}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ScreenCapture.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                this.L$0 = flowCollector;
                this.label = 1;
                if (flowCollector.emit(Unit.INSTANCE, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    flowCollector = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.L$0 = null;
            this.label = 2;
            if (FlowKt.emitAll(flowCollector, ScreenCapture.this.screen.getA11y().windowChanges(), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    public final Flow<AndroidScreen.TargetApp> foregroundApps() {
        final Flow flowConflate = FlowKt.conflate(FlowKt.flow(new AnonymousClass1(null)));
        return FlowKt.distinctUntilChanged(new Flow<AndroidScreen.TargetApp>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$$inlined$mapNotNull$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super AndroidScreen.TargetApp> flowCollector, Continuation continuation) {
                Object objCollect = flowConflate.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ ScreenCapture this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$foregroundApps$$inlined$mapNotNull$1$2", f = "ScreenCapture.kt", i = {}, l = {57}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(FlowCollector flowCollector, ScreenCapture screenCapture) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = screenCapture;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object objM9749constructorimpl;
                    Object objM9749constructorimpl2;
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
                        AndroidScreen.TargetApp targetApp = null;
                        if (this.this$0.screen.getHasDisplay$app_release()) {
                            ScreenCapture screenCapture = this.this$0;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(screenCapture.screen.getShell().topTaskId(screenCapture.screen.getDisplayId$app_release())));
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            Integer numBoxInt = Boxing.boxInt(-1);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = numBoxInt;
                            }
                            int iIntValue = ((Number) objM9749constructorimpl).intValue();
                            if (iIntValue >= 0) {
                                ScreenCapture screenCapture2 = this.this$0;
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM9749constructorimpl2 = Result.m9749constructorimpl(screenCapture2.screen.getShell().packageOfTask(iIntValue));
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                                }
                                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                                    objM9749constructorimpl2 = null;
                                }
                                String str = (String) objM9749constructorimpl2;
                                if (str != null) {
                                    if (StringsKt.isBlank(str)) {
                                        str = null;
                                    }
                                    if (str != null) {
                                        targetApp = new AndroidScreen.TargetApp(str, iIntValue, this.this$0.screen.userOf$app_release(iIntValue));
                                    }
                                }
                            }
                        }
                        if (targetApp != null) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(targetApp, anonymousClass1) == coroutine_suspended) {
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
        }, new Function2() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(ScreenCapture.foregroundApps$lambda$7((AndroidScreen.TargetApp) obj, (AndroidScreen.TargetApp) obj2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean foregroundApps$lambda$7(AndroidScreen.TargetApp a, AndroidScreen.TargetApp b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a.getPackageName(), b.getPackageName()) && a.getUserId() == b.getUserId();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$screenshotPng$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$screenshotPng$2", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        int label;

        C09612(Continuation<? super C09612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09612(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C09612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AgentDisplay current;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!ScreenCapture.this.frameServable$app_release() || Intrinsics.areEqual(ScreenCapture.this.screen.frameBlack$app_release(), Boxing.boxBoolean(true)) || (current = ScreenCapture.this.screen.getDisplay$app_release().getCurrent()) == null) {
                return null;
            }
            return current.latestFramePng();
        }
    }

    public final Object screenshotPng(Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09612(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long frameServable$lambda$8(ScreenCapture screenCapture) {
        AgentDisplay current = screenCapture.screen.getDisplay$app_release().getCurrent();
        if (current != null) {
            return current.lastFrameAt();
        }
        return null;
    }

    public final boolean frameServable$app_release() {
        int i = WhenMappings.$EnumSwitchMapping$0[FrameFreshness.INSTANCE.serve(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenCapture.frameServable$lambda$8(this.f$0);
            }
        }, this.screen.getFrameGuardSince()).ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        this.screen.setFrameGuardSince$app_release(null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitFrameAfter$app_release(long j, Continuation<? super Unit> continuation) {
        ScreenCapture$awaitFrameAfter$1 screenCapture$awaitFrameAfter$1;
        if (continuation instanceof ScreenCapture$awaitFrameAfter$1) {
            screenCapture$awaitFrameAfter$1 = (ScreenCapture$awaitFrameAfter$1) continuation;
            if ((screenCapture$awaitFrameAfter$1.label & Integer.MIN_VALUE) != 0) {
                screenCapture$awaitFrameAfter$1.label -= Integer.MIN_VALUE;
            } else {
                screenCapture$awaitFrameAfter$1 = new ScreenCapture$awaitFrameAfter$1(this, continuation);
            }
        } else {
            screenCapture$awaitFrameAfter$1 = new ScreenCapture$awaitFrameAfter$1(this, continuation);
        }
        ScreenCapture$awaitFrameAfter$1 screenCapture$awaitFrameAfter$2 = screenCapture$awaitFrameAfter$1;
        Object objAwaitNewFrame = screenCapture$awaitFrameAfter$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenCapture$awaitFrameAfter$2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAwaitNewFrame);
            this.screen.setFrameGuardSince$app_release(Boxing.boxLong(j));
            FrameFreshness frameFreshness = FrameFreshness.INSTANCE;
            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(SystemClock.uptimeMillis());
                }
            };
            ScreenCapture$awaitFrameAfter$3 screenCapture$awaitFrameAfter$3 = ScreenCapture$awaitFrameAfter$3.INSTANCE;
            Function0 function1 = new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScreenCapture.awaitFrameAfter$lambda$10(this.f$0);
                }
            };
            screenCapture$awaitFrameAfter$2.label = 1;
            objAwaitNewFrame = frameFreshness.awaitNewFrame(function0, screenCapture$awaitFrameAfter$3, function1, j, (16 & 16) != 0 ? 1500L : 0L, screenCapture$awaitFrameAfter$2);
            if (objAwaitNewFrame == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwaitNewFrame);
        }
        if (((Boolean) objAwaitNewFrame).booleanValue()) {
            this.screen.setFrameGuardSince$app_release(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long awaitFrameAfter$lambda$10(ScreenCapture screenCapture) {
        AgentDisplay current = screenCapture.screen.getDisplay$app_release().getCurrent();
        if (current != null) {
            return current.lastFrameAt();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2", f = "ScreenCapture.kt", i = {}, l = {TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
    static final class C09602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VisibleTextLine>>, Object> {
        int label;

        C09602(Continuation<? super C09602> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09602(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VisibleTextLine>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<VisibleTextLine>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VisibleTextLine>> continuation) {
            return ((C09602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenCapture.this.screen.getHasDisplay$app_release() || !ScreenCapture.this.frameServable$app_release() || Intrinsics.areEqual(ScreenCapture.this.screen.frameBlack$app_release(), Boxing.boxBoolean(true))) {
                    return null;
                }
                this.label = 1;
                obj = StillFrameRead.INSTANCE.read(AnonymousClass1.INSTANCE, new C01612(null), new AnonymousClass3(ScreenCapture.this.screen), new AnonymousClass4(ScreenCapture.this, null), this);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                return Long.valueOf(SystemClock.uptimeMillis());
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$2", f = "ScreenCapture.kt", i = {}, l = {TarConstants.PREFIXLEN}, m = "invokeSuspend", n = {}, s = {})
        static final class C01612 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
            /* synthetic */ long J$0;
            int label;

            C01612(Continuation<? super C01612> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01612 c01612 = new C01612(continuation);
                c01612.J$0 = ((Number) obj).longValue();
                return c01612;
            }

            public final Object invoke(long j, Continuation<? super Unit> continuation) {
                return ((C01612) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
                return invoke(l.longValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(this.J$0, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<int[]> {
            AnonymousClass3(Object obj) {
                super(0, obj, AndroidScreen.class, "frameSignature", "frameSignature$app_release()[I", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final int[] invoke() {
                return ((AndroidScreen) this.receiver).frameSignature$app_release();
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$readVisibleText$2$4", f = "ScreenCapture.kt", i = {}, l = {TarConstants.LF_OFFSET}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super List<? extends VisibleTextLine>>, Object> {
            int label;
            final /* synthetic */ ScreenCapture this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(ScreenCapture screenCapture, Continuation<? super AnonymousClass4> continuation) {
                super(1, continuation);
                this.this$0 = screenCapture;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends VisibleTextLine>> continuation) {
                return invoke2((Continuation<? super List<VisibleTextLine>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Continuation<? super List<VisibleTextLine>> continuation) {
                return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Exception {
                Bitmap bitmapLatestFrameBitmap;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AgentDisplay current = this.this$0.screen.getDisplay$app_release().getCurrent();
                    if (current == null || (bitmapLatestFrameBitmap = current.latestFrameBitmap()) == null) {
                        return null;
                    }
                    PhoneOcr phoneOcr = PhoneOcr.INSTANCE;
                    this.label = 1;
                    obj = phoneOcr.read(bitmapLatestFrameBitmap, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return (List) obj;
            }
        }
    }

    public final Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09602(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$frameGrid$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$frameGrid$2", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FrameGrid>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C09582(Continuation<? super C09582> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09582 c09582 = ScreenCapture.this.new C09582(continuation);
            c09582.L$0 = obj;
            return c09582;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FrameGrid> continuation) {
            return ((C09582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AgentDisplay current;
            StateFlow<Bitmap> frames;
            Bitmap value;
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!ScreenCapture.this.frameServable$app_release() || (current = ScreenCapture.this.screen.getDisplay$app_release().getCurrent()) == null || (frames = current.getFrames()) == null || (value = frames.getValue()) == null) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(FrameGrid.INSTANCE.sample(value.getWidth(), value.getHeight(), new ScreenCapture$frameGrid$2$1$1(value)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                return null;
            }
            return objM9749constructorimpl;
        }
    }

    public final Object frameGrid(Continuation<? super FrameGrid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09582(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$checkScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$checkScreen$2", f = "ScreenCapture.kt", i = {1, 1}, l = {171, 176}, m = "invokeSuspend", n = {"black", "quiet"}, s = {"L$0", "Z$0"})
    static final class C09572 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenCheck>, Object> {
        Object L$0;
        boolean Z$0;
        int label;

        C09572(Continuation<? super C09572> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09572(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenCheck> continuation) {
            return ((C09572) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:35:0x0103  */
        /* JADX WARN: Code duplicated, block: B:38:0x010d  */
        /* JADX WARN: Code duplicated, block: B:45:0x0135  */
        /* JADX WARN: Code duplicated, block: B:49:0x011d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:52:0x0107 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objWithEventClock$app_release;
            boolean zBooleanValue;
            List list;
            boolean z;
            List list2;
            List<NodeEntry> entries;
            Iterator<T> it;
            Boolean boolFrameBlack$app_release;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objWithEventClock$app_release = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z = this.Z$0;
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                boolFrameBlack$app_release = ScreenCapture.this.screen.frameBlack$app_release();
                if (boolFrameBlack$app_release != null) {
                    Boxing.boxBoolean(list2.add(Boxing.boxBoolean(boolFrameBlack$app_release.booleanValue())));
                }
                list = list2;
                zBooleanValue = z;
                ScreenRead screenRead = ScreenCapture.this.read$app_release();
                ScreenDiagnosis screenDiagnosis = ScreenDiagnosis.INSTANCE;
                String topPackage = screenRead.getTopPackage();
                boolean hasAppWindow = screenRead.getHasAppWindow();
                boolean anyAppWindow = screenRead.getAnyAppWindow();
                entries = screenRead.getEntries();
                int i2 = 0;
                if ((entries instanceof Collection) || !entries.isEmpty()) {
                    it = entries.iterator();
                    while (it.hasNext()) {
                        if (!((NodeEntry) it.next()).getElement().getMeaningful() && (i2 = i2 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                return screenDiagnosis.classify(new ScreenFacts(topPackage, hasAppWindow, i2, !zBooleanValue, list, screenRead.getTexts(), screenRead.getPasswordField(), anyAppWindow, screenRead.getTopPackage() == null ? ScreenCapture.this.foregroundTaskPackage$app_release() : null));
            }
            ResultKt.throwOnFailure(obj);
            if (ScreenCapture.this.screen.getHasDisplay$app_release()) {
                this.label = 1;
                objWithEventClock$app_release = ScreenCapture.this.screen.withEventClock$app_release(new ScreenCapture$checkScreen$2$quiet$1(null), this);
                if (objWithEventClock$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return ScreenDiagnosis.INSTANCE.classify(new ScreenFacts(null, false, 0, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, false, null, 384, null));
            }
            zBooleanValue = ((Boolean) objWithEventClock$app_release).booleanValue();
            ArrayList arrayList = new ArrayList();
            Boolean boolFrameBlack$app_release2 = ScreenCapture.this.screen.frameBlack$app_release();
            if (boolFrameBlack$app_release2 != null) {
                Boxing.boxBoolean(arrayList.add(Boxing.boxBoolean(boolFrameBlack$app_release2.booleanValue())));
            }
            if (zBooleanValue) {
                this.L$0 = arrayList;
                this.Z$0 = zBooleanValue;
                this.label = 2;
                if (ScreenCapture.this.screen.withEventClock$app_release(new C01582(null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBooleanValue;
                list2 = arrayList;
                boolFrameBlack$app_release = ScreenCapture.this.screen.frameBlack$app_release();
                if (boolFrameBlack$app_release != null) {
                    Boxing.boxBoolean(list2.add(Boxing.boxBoolean(boolFrameBlack$app_release.booleanValue())));
                }
                list = list2;
                zBooleanValue = z;
            } else {
                list = arrayList;
            }
            ScreenRead screenRead2 = ScreenCapture.this.read$app_release();
            ScreenDiagnosis screenDiagnosis2 = ScreenDiagnosis.INSTANCE;
            String topPackage2 = screenRead2.getTopPackage();
            boolean hasAppWindow2 = screenRead2.getHasAppWindow();
            boolean anyAppWindow2 = screenRead2.getAnyAppWindow();
            entries = screenRead2.getEntries();
            int i3 = 0;
            if (entries instanceof Collection) {
                it = entries.iterator();
                while (it.hasNext()) {
                    if (!((NodeEntry) it.next()).getElement().getMeaningful()) {
                    }
                }
            } else {
                it = entries.iterator();
                while (it.hasNext()) {
                    if (!((NodeEntry) it.next()).getElement().getMeaningful()) {
                    }
                }
            }
            return screenDiagnosis2.classify(new ScreenFacts(topPackage2, hasAppWindow2, i3, !zBooleanValue, list, screenRead2.getTexts(), screenRead2.getPasswordField(), anyAppWindow2, screenRead2.getTopPackage() == null ? ScreenCapture.this.foregroundTaskPackage$app_release() : null));
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$checkScreen$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$checkScreen$2$2", f = "ScreenCapture.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
        static final class C01582 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C01582(Continuation<? super C01582> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01582 c01582 = new C01582(continuation);
                c01582.L$0 = obj;
                return c01582;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((C01582) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = ((AndroidScreen.EventClock) this.L$0).awaitQuiet(300L, 800L, this);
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
    }

    public final Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09572(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitStable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitStable$2", f = "ScreenCapture.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
    static final class C09632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09632(long j, Continuation<? super C09632> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09632(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!ScreenCapture.this.screen.getHasDisplay$app_release()) {
                    return Boxing.boxBoolean(true);
                }
                this.label = 1;
                obj = ScreenCapture.this.screen.withEventClock$app_release(new AnonymousClass1(this.$timeoutMs, null), this);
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

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitStable$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitStable$2$1", f = "ScreenCapture.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AndroidScreen.EventClock, Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $timeoutMs;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMs, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(AndroidScreen.EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = ((AndroidScreen.EventClock) this.L$0).awaitQuiet(500L, this.$timeoutMs, this);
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
    }

    public final Object waitStable(long j, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09632(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2", f = "ScreenCapture.kt", i = {}, l = {202, 203}, m = "invokeSuspend", n = {}, s = {})
    static final class C09562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09562(long j, Continuation<? super C09562> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09562(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09562) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/view/accessibility/AccessibilityEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2$1", f = "ScreenCapture.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AccessibilityEvent>, Object> {
            int label;
            final /* synthetic */ ScreenCapture this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenCapture screenCapture, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = screenCapture;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AccessibilityEvent> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ScreenCapture.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroid/view/accessibility/AccessibilityEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$awaitChange$2$1$1", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01571 extends SuspendLambda implements Function2<AccessibilityEvent, Continuation<? super Boolean>, Object> {
                /* synthetic */ Object L$0;
                int label;

                C01571(Continuation<? super C01571> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01571 c01571 = new C01571(continuation);
                    c01571.L$0 = obj;
                    return c01571;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AccessibilityEvent accessibilityEvent, Continuation<? super Boolean> continuation) {
                    return ((C01571) create(accessibilityEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean((((AccessibilityEvent) this.L$0).getEventType() & AndroidScreen.IGNORED_EVENTS) == 0);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = FlowKt.first(this.this$0.screen.getA11y().eventsFor(this.this$0.screen.getDisplayId$app_release()), new C01571(null), this);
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

        /* JADX WARN: Code duplicated, block: B:21:0x0065  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(false);
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(obj != null);
            }
            ResultKt.throwOnFailure(obj);
            if (!ScreenCapture.this.screen.getHasDisplay$app_release()) {
                this.label = 1;
                if (DelayKt.delay(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Boxing.boxBoolean(false);
            }
            this.label = 2;
            obj = TimeoutKt.withTimeoutOrNull(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), new AnonymousClass1(ScreenCapture.this, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(obj != null);
        }
    }

    public final Object awaitChange(long j, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09562(j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2", f = "ScreenCapture.kt", i = {}, l = {208, 210}, m = "invokeSuspend", n = {}, s = {})
    static final class C09622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $condition;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09622(String str, long j, String str2, Continuation<? super C09622> continuation) {
            super(2, continuation);
            this.$condition = str;
            this.$timeoutMs = j;
            this.$value = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScreenCapture.this.new C09622(this.$condition, this.$timeoutMs, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C09622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!ScreenCapture.this.screen.getHasDisplay$app_release()) {
                return Boxing.boxBoolean(false);
            }
            if (Intrinsics.areEqual(this.$condition, "stable")) {
                this.label = 1;
                obj = ScreenCapture.this.waitStable(this.$timeoutMs, this);
                return obj == coroutine_suspended ? coroutine_suspended : obj;
            }
            if (!SetsKt.setOf((Object[]) new String[]{"appear", "disappear", MainScreenWatch.KEY_ACTIVITY}).contains(this.$condition) || (str = this.$value) == null || StringsKt.isBlank(str)) {
                return Boxing.boxBoolean(false);
            }
            this.label = 2;
            obj = CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$timeoutMs, ScreenCapture.this, this.$condition, this.$value, null), this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1", f = "ScreenCapture.kt", i = {0, 0}, l = {231}, m = "invokeSuspend", n = {"changed", "job"}, s = {"L$0", "L$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $condition;
            final /* synthetic */ long $timeoutMs;
            final /* synthetic */ String $value;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ ScreenCapture this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, ScreenCapture screenCapture, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
                this.this$0 = screenCapture;
                this.$condition = str;
                this.$value = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMs, this.this$0, this.$condition, this.$value, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Job job;
                Channel channel;
                Object objWithTimeoutOrNull;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    Channel channelChannel$default = ChannelKt.Channel$default(-1, null, null, 6, null);
                    Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new ScreenCapture$waitFor$2$1$job$1(this.this$0, this.$condition, this.$value, channelChannel$default, null), 1, null);
                    try {
                        if (!invokeSuspend$matched(this.$condition, coroutineScope, this.this$0, this.$value)) {
                            this.L$0 = channelChannel$default;
                            this.L$1 = jobLaunch$default;
                            this.label = 1;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), new C01621(channelChannel$default, this.$condition, coroutineScope, this.this$0, this.$value, null), this);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            job = jobLaunch$default;
                            channel = channelChannel$default;
                        } else {
                            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                            SendChannel.DefaultImpls.close$default(channelChannel$default, null, 1, null);
                            return boolBoxBoolean;
                        }
                    } catch (Throwable th) {
                        th = th;
                        job = jobLaunch$default;
                        channel = channelChannel$default;
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job = (Job) this.L$1;
                    channel = (Channel) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objWithTimeoutOrNull = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                        throw th;
                    }
                }
                Boolean bool = (Boolean) objWithTimeoutOrNull;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                SendChannel.DefaultImpls.close$default(channel, null, 1, null);
                return Boxing.boxBoolean(zBooleanValue);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:47:0x00ce  */
            /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
            /* JADX WARN: Code duplicated, block: B:60:0x00eb A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:61:0x00e9 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:62:? A[LOOP:0: B:48:0x00d2->B:62:?, LOOP_END, SYNTHETIC] */
            public static final boolean invokeSuspend$matched(String str, CoroutineScope coroutineScope, ScreenCapture screenCapture, String str2) {
                Object objM9749constructorimpl;
                boolean z;
                List<String> texts;
                Iterator<T> it;
                boolean z2 = true;
                if (Intrinsics.areEqual(str, MainScreenWatch.KEY_ACTIVITY)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String str3 = screenCapture.screen.getShell().topActivity(screenCapture.screen.getDisplayId$app_release());
                        if (str3 == null || !StringsKt.contains((CharSequence) str3, (CharSequence) str2, true)) {
                            z2 = false;
                        }
                        objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(z2));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = false;
                    }
                    return ((Boolean) objM9749constructorimpl).booleanValue();
                }
                ScreenRead screenRead = screenCapture.read$app_release();
                List<UiWindowTree> windows = screenRead.getWindows();
                if ((windows instanceof Collection) && windows.isEmpty()) {
                    texts = screenRead.getTexts();
                    if (texts instanceof Collection) {
                        it = texts.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (StringsKt.contains((CharSequence) it.next(), (CharSequence) str2, true)) {
                                    z = true;
                                }
                            }
                        }
                    } else {
                        it = texts.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (StringsKt.contains((CharSequence) it.next(), (CharSequence) str2, true)) {
                                    z = true;
                                }
                            }
                        }
                    }
                    z = false;
                } else {
                    Iterator<T> it2 = windows.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            UiWindowTree uiWindowTree = (UiWindowTree) it2.next();
                            String title = uiWindowTree.getTitle();
                            if (title == null || !StringsKt.contains((CharSequence) title, (CharSequence) str2, true)) {
                                List<UiTreeNode> nodes = uiWindowTree.getNodes();
                                if (!(nodes instanceof Collection) || !nodes.isEmpty()) {
                                    Iterator<T> it3 = nodes.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            continue;
                                        } else if (screenCapture.containsText$app_release((UiTreeNode) it3.next(), str2)) {
                                        }
                                    }
                                }
                            }
                        } else {
                            texts = screenRead.getTexts();
                            if ((texts instanceof Collection) || !texts.isEmpty()) {
                                it = texts.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (StringsKt.contains((CharSequence) it.next(), (CharSequence) str2, true)) {
                                        }
                                    }
                                }
                            }
                            z = false;
                        }
                        z = true;
                    }
                }
                return z == Intrinsics.areEqual(str, "appear");
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ScreenCapture.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$waitFor$2$1$1", f = "ScreenCapture.kt", i = {}, l = {233}, m = "invokeSuspend", n = {}, s = {})
            static final class C01621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                final /* synthetic */ CoroutineScope $$this$coroutineScope;
                final /* synthetic */ Channel<Boolean> $changed;
                final /* synthetic */ String $condition;
                final /* synthetic */ String $value;
                int label;
                final /* synthetic */ ScreenCapture this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01621(Channel<Boolean> channel, String str, CoroutineScope coroutineScope, ScreenCapture screenCapture, String str2, Continuation<? super C01621> continuation) {
                    super(2, continuation);
                    this.$changed = channel;
                    this.$condition = str;
                    this.$$this$coroutineScope = coroutineScope;
                    this.this$0 = screenCapture;
                    this.$value = str2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C01621(this.$changed, this.$condition, this.$$this$coroutineScope, this.this$0, this.$value, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                    return ((C01621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:14:0x0038 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:15:0x003a  */
                /* JADX WARN: Code duplicated, block: B:17:0x003f  */
                /* JADX WARN: Code duplicated, block: B:19:0x004d  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:12:0x0028). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x004d
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                    /*
                        r5 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r5.label
                        r2 = 1
                        if (r1 == 0) goto L17
                        if (r1 != r2) goto Lf
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L28
                    Lf:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L17:
                        kotlin.ResultKt.throwOnFailure(r6)
                    L1a:
                        kotlinx.coroutines.channels.Channel<java.lang.Boolean> r6 = r5.$changed
                        r1 = r5
                        kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                        r5.label = r2
                        java.lang.Object r6 = r6.receive(r1)
                        if (r6 != r0) goto L28
                        return r0
                    L28:
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r6 = r6.booleanValue()
                        java.lang.String r1 = r5.$condition
                        java.lang.String r3 = "activity"
                        boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                        if (r1 == 0) goto L3f
                        if (r6 == 0) goto L1a
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                        return r5
                    L3f:
                        java.lang.String r6 = r5.$condition
                        kotlinx.coroutines.CoroutineScope r1 = r5.$$this$coroutineScope
                        com.wangzan101.mika.cap.phone.a11y.ScreenCapture r3 = r5.this$0
                        java.lang.String r4 = r5.$value
                        boolean r6 = com.wangzan101.mika.cap.phone.a11y.ScreenCapture.C09622.AnonymousClass1.access$invokeSuspend$matched(r6, r1, r3, r4)
                        if (r6 == 0) goto L1a
                        java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.ScreenCapture.C09622.AnonymousClass1.C01621.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        }
    }

    public final Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09622(str, j, str2, null), continuation);
    }

    public final boolean containsText$app_release(UiTreeNode node, String text) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!node.getSecret()) {
            String text2 = node.getText();
            if (text2 != null && StringsKt.contains((CharSequence) text2, (CharSequence) text, true)) {
                return true;
            }
            String description = node.getDescription();
            if (description != null && StringsKt.contains((CharSequence) description, (CharSequence) text, true)) {
                return true;
            }
        }
        List<UiTreeNode> children = node.getChildren();
        if (!(children instanceof Collection) || !children.isEmpty()) {
            Iterator<T> it = children.iterator();
            while (it.hasNext()) {
                if (containsText$app_release((UiTreeNode) it.next(), text)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2", f = "ScreenCapture.kt", i = {}, l = {249, 253}, m = "invokeSuspend", n = {}, s = {})
    static final class C09592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
        final /* synthetic */ String $kind;
        final /* synthetic */ String $packageName;
        final /* synthetic */ long $timeoutMs;
        int label;
        final /* synthetic */ ScreenCapture this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09592(String str, long j, ScreenCapture screenCapture, String str2, Continuation<? super C09592> continuation) {
            super(2, continuation);
            this.$kind = str;
            this.$timeoutMs = j;
            this.this$0 = screenCapture;
            this.$packageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09592(this.$kind, this.$timeoutMs, this.this$0, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
            return ((C09592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$1", f = "ScreenCapture.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
            final /* synthetic */ String $packageName;
            int label;
            final /* synthetic */ ScreenCapture this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ScreenCapture screenCapture, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = screenCapture;
                this.$packageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$packageName, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ScreenCapture.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$1$1", f = "ScreenCapture.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01591 extends SuspendLambda implements Function2<ScreenEvent, Continuation<? super Boolean>, Object> {
                final /* synthetic */ String $packageName;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01591(String str, Continuation<? super C01591> continuation) {
                    super(2, continuation);
                    this.$packageName = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01591 c01591 = new C01591(this.$packageName, continuation);
                    c01591.L$0 = obj;
                    return c01591;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ScreenEvent screenEvent, Continuation<? super Boolean> continuation) {
                    return ((C01591) create(screenEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.$packageName == null || Intrinsics.areEqual(((ScreenEvent) this.L$0).getPackageName(), this.$packageName));
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = FlowKt.first(this.this$0.screen.getA11y().notificationEvents(), new C01591(this.$packageName, null), this);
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$kind, "notification")) {
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new AnonymousClass1(this.this$0, this.$packageName, null), this);
                return obj == coroutine_suspended ? coroutine_suspended : obj;
            }
            if (!this.this$0.screen.getHasDisplay$app_release()) {
                return null;
            }
            this.label = 2;
            obj = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new C01602(this.this$0, this.$packageName, this.$kind, null), this);
            return obj == coroutine_suspended ? coroutine_suspended : obj;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$nextEvent$2$2", f = "ScreenCapture.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
        static final class C01602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
            final /* synthetic */ String $kind;
            final /* synthetic */ String $packageName;
            int label;
            final /* synthetic */ ScreenCapture this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01602(ScreenCapture screenCapture, String str, String str2, Continuation<? super C01602> continuation) {
                super(2, continuation);
                this.this$0 = screenCapture;
                this.$packageName = str;
                this.$kind = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01602(this.this$0, this.$packageName, this.$kind, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
                return ((C01602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = FlowKt.first(this.this$0.screen.getA11y().eventsFor(this.this$0.screen.getDisplayId$app_release()), new ScreenCapture$nextEvent$2$2$event$1(this.$packageName, this.$kind, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AccessibilityEvent accessibilityEvent = (AccessibilityEvent) obj;
                String strEventTypeToString = AccessibilityEvent.eventTypeToString(accessibilityEvent.getEventType());
                Intrinsics.checkNotNullExpressionValue(strEventTypeToString, "eventTypeToString(...)");
                CharSequence packageName = accessibilityEvent.getPackageName();
                String string = packageName != null ? packageName.toString() : null;
                List<CharSequence> text = accessibilityEvent.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                return new ScreenEvent(strEventTypeToString, string, StringsKt.take(CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null), 2000));
            }
        }
    }

    public final Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09592(str, j, this, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenCapture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2", f = "ScreenCapture.kt", i = {0}, l = {279}, m = "invokeSuspend", n = {"collected"}, s = {"L$0"})
    static final class C09642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ScreenEvent>>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ String $kind;
        final /* synthetic */ int $maxEvents;
        final /* synthetic */ String $packageName;
        Object L$0;
        int label;
        final /* synthetic */ ScreenCapture this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09642(String str, ScreenCapture screenCapture, long j, String str2, int i, Continuation<? super C09642> continuation) {
            super(2, continuation);
            this.$kind = str;
            this.this$0 = screenCapture;
            this.$durationMs = j;
            this.$packageName = str2;
            this.$maxEvents = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09642(this.$kind, this.this$0, this.$durationMs, this.$packageName, this.$maxEvents, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ScreenEvent>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ScreenEvent>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ScreenEvent>> continuation) {
            return ((C09642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Flow<ScreenEvent> flow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                return list;
            }
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$kind, "notification") && !this.this$0.screen.getHasDisplay$app_release()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (Intrinsics.areEqual(this.$kind, "notification")) {
                final Flow<ScreenEvent> flowNotificationEvents = this.this$0.screen.getA11y().notificationEvents();
                final String str = this.$packageName;
                flow = new Flow<ScreenEvent>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super ScreenEvent> flowCollector, Continuation continuation) {
                        Object objCollect = flowNotificationEvents.collect(new AnonymousClass2(flowCollector, str), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ String $packageName$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$1$2", f = "ScreenCapture.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$packageName$inlined = str;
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
                                ScreenEvent screenEvent = (ScreenEvent) obj;
                                if (this.$packageName$inlined == null || Intrinsics.areEqual(screenEvent.getPackageName(), this.$packageName$inlined)) {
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
            } else {
                final Flow<AccessibilityEvent> flowEventsFor = this.this$0.screen.getA11y().eventsFor(this.this$0.screen.getDisplayId$app_release());
                final String str2 = this.$packageName;
                final String str3 = this.$kind;
                final Flow<AccessibilityEvent> flow2 = new Flow<AccessibilityEvent>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$2
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation continuation) {
                        Object objCollect = flowEventsFor.collect(new AnonymousClass2(flowCollector, str2, str3), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ String $kind$inlined;
                        final /* synthetic */ String $packageName$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$filter$2$2", f = "ScreenCapture.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector, String str, String str2) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$packageName$inlined = str;
                            this.$kind$inlined = str2;
                        }

                        /* JADX WARN: Code duplicated, block: B:22:0x0055  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0090 A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            String str;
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
                                AccessibilityEvent accessibilityEvent = (AccessibilityEvent) obj;
                                if (this.$packageName$inlined == null) {
                                    str = this.$kind$inlined;
                                    if (Intrinsics.areEqual(str, "window") ? !Intrinsics.areEqual(str, "content") || accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 16 : accessibilityEvent.getEventType() == 32 || accessibilityEvent.getEventType() == 4194304) {
                                        anonymousClass1.label = 1;
                                        if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    }
                                } else {
                                    CharSequence packageName = accessibilityEvent.getPackageName();
                                    if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$packageName$inlined)) {
                                        str = this.$kind$inlined;
                                        if (Intrinsics.areEqual(str, "window")) {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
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
                flow = new Flow<ScreenEvent>() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super ScreenEvent> flowCollector, Continuation continuation) {
                        Object objCollect = flow2.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$invokeSuspend$$inlined$map$1$2", f = "ScreenCapture.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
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
                                AccessibilityEvent accessibilityEvent = (AccessibilityEvent) obj;
                                String strEventTypeToString = AccessibilityEvent.eventTypeToString(accessibilityEvent.getEventType());
                                Intrinsics.checkNotNullExpressionValue(strEventTypeToString, "eventTypeToString(...)");
                                CharSequence packageName = accessibilityEvent.getPackageName();
                                String string = packageName != null ? packageName.toString() : null;
                                List<CharSequence> text = accessibilityEvent.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                String strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                                if (StringsKt.isBlank(strJoinToString$default)) {
                                    CharSequence className = accessibilityEvent.getClassName();
                                    String string2 = className != null ? className.toString() : null;
                                    strJoinToString$default = string2 == null ? "" : string2;
                                }
                                ScreenEvent screenEvent = new ScreenEvent(strEventTypeToString, string, StringsKt.take(strJoinToString$default, 2000));
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(screenEvent, anonymousClass1) == coroutine_suspended) {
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
            this.L$0 = arrayList;
            this.label = 1;
            return TimeoutKt.withTimeoutOrNull(this.$durationMs, new AnonymousClass1(flow, this.$maxEvents, arrayList, null), this) == coroutine_suspended ? coroutine_suspended : arrayList;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ScreenCapture.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenCapture$watchEvents$2$1", f = "ScreenCapture.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ScreenEvent> $collected;
            final /* synthetic */ int $maxEvents;
            final /* synthetic */ Flow<ScreenEvent> $stream;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Flow<ScreenEvent> flow, int i, List<ScreenEvent> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$stream = flow;
                this.$maxEvents = i;
                this.$collected = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$stream, this.$maxEvents, this.$collected, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowTake = FlowKt.take(this.$stream, this.$maxEvents);
                    final List<ScreenEvent> list = this.$collected;
                    this.label = 1;
                    if (flowTake.collect(new FlowCollector() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenCapture.watchEvents.2.1.1
                        public final Object emit(ScreenEvent screenEvent, Continuation<? super Unit> continuation) {
                            list.add(screenEvent);
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ScreenEvent) obj2, (Continuation<? super Unit>) continuation);
                        }
                    }, this) == coroutine_suspended) {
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
    }

    public final Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09642(str, this, j, str2, i, null), continuation);
    }
}
