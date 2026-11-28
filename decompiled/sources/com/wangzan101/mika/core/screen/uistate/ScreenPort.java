package com.wangzan101.mika.core.screen.uistate;

import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DelayKt;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: ScreenPort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\rH¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0096@¢\u0006\u0002\u0010\bJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ*\u0010\u001e\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001f\u001a\u00020\u0014H¦@¢\u0006\u0002\u0010 J\"\u0010!\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H¦@¢\u0006\u0002\u0010\u0016J&\u0010\"\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001bJ*\u0010%\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010&\u001a\u00020'H¦@¢\u0006\u0002\u0010(J8\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/H¦@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020'2\u0006\u00102\u001a\u000203H\u0096@¢\u0006\u0002\u00104J6\u00105\u001a\u00020\u00122\u001e\u00106\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019070\u000f0\u000f2\u0006\u0010.\u001a\u00020/H\u0096@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u0012H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0019H¦@¢\u0006\u0002\u0010<J \u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\b\b\u0002\u0010?\u001a\u00020'H¦@¢\u0006\u0002\u0010@J(\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u00192\b\b\u0002\u0010?\u001a\u00020'H\u0096@¢\u0006\u0002\u0010CJ(\u0010D\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00142\b\u0010B\u001a\u0004\u0018\u00010\u00192\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010GJ,\u0010H\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u00142\b\u0010J\u001a\u0004\u0018\u00010\u00142\b\u0010>\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010 J\u001e\u0010K\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010\u0016J(\u0010O\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010 J(\u0010S\u001a\u00020\u00122\u0006\u0010>\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0002\u0010 J\u0016\u0010T\u001a\u00020U2\u0006\u0010I\u001a\u00020VH\u0096@¢\u0006\u0002\u0010WJ\u001c\u0010X\u001a\u00020U2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0\u000fH\u0096@¢\u0006\u0002\u0010[J&\u0010\\\u001a\u00020]2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010 J\u0016\u0010_\u001a\u00020'2\u0006\u0010F\u001a\u00020/H¦@¢\u0006\u0002\u0010`J\u0016\u0010a\u001a\u00020'2\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010`J(\u0010b\u001a\u00020'2\u0006\u0010c\u001a\u00020\u00142\b\u0010^\u001a\u0004\u0018\u00010\u00142\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010dJ*\u0010e\u001a\u0004\u0018\u00010f2\u0006\u0010g\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u00142\u0006\u0010F\u001a\u00020/H\u0096@¢\u0006\u0002\u0010dJ6\u0010h\u001a\b\u0012\u0004\u0012\u00020f0\u000f2\u0006\u0010g\u001a\u00020\u00142\b\u0010>\u001a\u0004\u0018\u00010\u00142\u0006\u0010.\u001a\u00020/2\u0006\u0010i\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010jJ\u0018\u0010k\u001a\u0004\u0018\u00010l2\u0006\u0010m\u001a\u00020\u0014H\u0096@¢\u0006\u0002\u0010nJ \u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014070\u000fH¦@¢\u0006\u0002\u0010\bJ \u0010p\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u000f0qH\u0096@¢\u0006\u0002\u0010\bJ\u0014\u0010r\u001a\b\u0012\u0004\u0012\u00020s0\u000fH\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010x\u001a\u0004\u0018\u00010yH\u0096@¢\u0006\u0002\u0010\bJ\u000e\u0010z\u001a\u00020'H\u0096@¢\u0006\u0002\u0010\bJ\u0010\u0010{\u001a\u0004\u0018\u00010|H\u0096@¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010L\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0016\u0010t\u001a\u0004\u0018\u00010u8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010w¨\u0006}"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "checkAppAccess", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "screenshotPng", "", "readVisibleText", "", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "tapRef", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "ref", "", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "typeText", "text", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAt", "scroll", "down", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "packageName", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "timeoutMs", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "action", "uri", "shareText", "canShareAudio", "getCanShareAudio", "()Z", "shareAudio", "path", "canShareImage", "getCanShareImage", "shareImage", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "value", "waitStable", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "waitFor", "condition", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listApps", "otherProfiles", "", "appCopies", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "isProtected", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScreenPort {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenPort$awaitChange$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {}, l = {312}, m = "awaitChange", n = {}, s = {})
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
            return DefaultImpls.awaitChange(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenPort$clearAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {0}, l = {230, 230}, m = "clearAt", n = {"$this"}, s = {"L$0"})
    static final class C14721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14721(Continuation<? super C14721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.clearAt(null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenPort$typeAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {0, 0}, l = {226, 226}, m = "typeAt", n = {"$this", "text"}, s = {"L$0", "L$1"})
    static final class C14731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C14731(Continuation<? super C14731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.typeAt(null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.ScreenPort$watchEvents$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.ScreenPort$DefaultImpls", f = "ScreenPort.kt", i = {}, l = {319}, m = "watchEvents", n = {}, s = {})
    static final class C14741 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C14741(Continuation<? super C14741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DefaultImpls.watchEvents(null, null, null, 0L, 0, this);
        }
    }

    Object appCopies(Continuation<? super List<AppCopy>> continuation);

    Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation);

    Object awaitChange(long j, Continuation<? super Boolean> continuation);

    Object back(Continuation<? super ActionResult> continuation);

    Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation);

    Object checkAppAccess(Continuation<? super Unit> continuation);

    Object checkScreen(Continuation<? super ScreenCheck> continuation);

    Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation);

    Object clearText(String str, String str2, Continuation<? super ActionResult> continuation);

    Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation);

    Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation);

    Object frameGrid(Continuation<? super FrameGrid> continuation);

    Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation);

    AfterTaskMarks getAfterTask();

    AppAccessPolicy getAppAccess();

    boolean getCanShareAudio();

    boolean getCanShareImage();

    Object idleScroll(double d, Continuation<? super Boolean> continuation);

    Object isProtected(Continuation<? super Boolean> continuation);

    Object listApps(Continuation<? super List<Pair<String, String>>> continuation);

    Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation);

    Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation);

    Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation);

    Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation);

    Object peek(Continuation<? super ScreenSnapshot> continuation);

    Object pressKey(int i, Continuation<? super ActionResult> continuation);

    Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation);

    Object screenshotPng(Continuation<? super byte[]> continuation);

    Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation);

    Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation);

    Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object shareText(String str, String str2, Continuation<? super ActionResult> continuation);

    Object snapshot(Continuation<? super ScreenSnapshot> continuation);

    Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation);

    Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation);

    Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation);

    Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation);

    Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation);

    Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation);

    Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation);

    Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation);

    Object waitStable(long j, Continuation<? super Boolean> continuation);

    Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation);

    /* JADX INFO: compiled from: ScreenPort.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object checkScreen(ScreenPort screenPort, Continuation<? super ScreenCheck> continuation) {
            return null;
        }

        public static Object frameGrid(ScreenPort screenPort, Continuation<? super FrameGrid> continuation) {
            return null;
        }

        public static AfterTaskMarks getAfterTask(ScreenPort screenPort) {
            return null;
        }

        public static boolean getCanShareAudio(ScreenPort screenPort) {
            return false;
        }

        public static boolean getCanShareImage(ScreenPort screenPort) {
            return false;
        }

        public static Object nextEvent(ScreenPort screenPort, String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
            return null;
        }

        public static Object readVisibleText(ScreenPort screenPort, Continuation<? super List<VisibleTextLine>> continuation) {
            return null;
        }

        public static Object systemCommand(ScreenPort screenPort, String str, Continuation<? super SystemCommandResult> continuation) {
            return null;
        }

        public static AppAccessPolicy getAppAccess(ScreenPort screenPort) {
            return AppAccessPolicy.INSTANCE.getALLOW();
        }

        public static Object checkAppAccess(ScreenPort screenPort, Continuation<? super Unit> continuation) {
            return Unit.INSTANCE;
        }

        public static Object peek(ScreenPort screenPort, Continuation<? super ScreenSnapshot> continuation) {
            return screenPort.snapshot(continuation);
        }

        public static Object doubleTapRef(ScreenPort screenPort, String str, String str2, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(ScreenPortKt.DOUBLE_TAP_UNSUPPORTED, null, 2, null);
        }

        public static Object doubleTapXY(ScreenPort screenPort, int i, int i2, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed(ScreenPortKt.DOUBLE_TAP_UNSUPPORTED, null, 2, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object typeAt(ScreenPort screenPort, int i, int i2, String str, Continuation<? super ActionResult> continuation) {
            C14731 c14731;
            if (continuation instanceof C14731) {
                c14731 = (C14731) continuation;
                if ((c14731.label & Integer.MIN_VALUE) != 0) {
                    c14731.label -= Integer.MIN_VALUE;
                } else {
                    c14731 = new C14731(continuation);
                }
            } else {
                c14731 = new C14731(continuation);
            }
            Object objTapXY = c14731.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = c14731.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    str = (String) c14731.L$1;
                    screenPort = (ScreenPort) c14731.L$0;
                    ResultKt.throwOnFailure(objTapXY);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objTapXY);
                }
                return (ActionResult) objTapXY;
            }
            ResultKt.throwOnFailure(objTapXY);
            c14731.L$0 = screenPort;
            c14731.L$1 = str;
            c14731.label = 1;
            objTapXY = screenPort.tapXY(i, i2, c14731);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
            ActionResult actionResult = (ActionResult) objTapXY;
            if (!(actionResult instanceof ActionResult.Ok)) {
                return actionResult;
            }
            c14731.L$0 = null;
            c14731.L$1 = null;
            c14731.label = 2;
            objTapXY = screenPort.typeText(null, null, str, c14731);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) objTapXY;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object clearAt(ScreenPort screenPort, int i, int i2, Continuation<? super ActionResult> continuation) {
            C14721 c14721;
            if (continuation instanceof C14721) {
                c14721 = (C14721) continuation;
                if ((c14721.label & Integer.MIN_VALUE) != 0) {
                    c14721.label -= Integer.MIN_VALUE;
                } else {
                    c14721 = new C14721(continuation);
                }
            } else {
                c14721 = new C14721(continuation);
            }
            Object objTapXY = c14721.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = c14721.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    screenPort = (ScreenPort) c14721.L$0;
                    ResultKt.throwOnFailure(objTapXY);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objTapXY);
                }
                return (ActionResult) objTapXY;
            }
            ResultKt.throwOnFailure(objTapXY);
            c14721.L$0 = screenPort;
            c14721.label = 1;
            objTapXY = screenPort.tapXY(i, i2, c14721);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
            ActionResult actionResult = (ActionResult) objTapXY;
            if (!(actionResult instanceof ActionResult.Ok)) {
                return actionResult;
            }
            c14721.L$0 = null;
            c14721.label = 2;
            objTapXY = screenPort.clearText(null, null, c14721);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) objTapXY;
        }

        public static /* synthetic */ Object swipe$default(ScreenPort screenPort, int i, int i2, int i3, int i4, long j, Continuation continuation, int i5, Object obj) {
            if (obj == null) {
                return screenPort.swipe(i, i2, i3, i4, (i5 & 16) != 0 ? 400L : j, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: swipe");
        }

        public static Object idleScroll(ScreenPort screenPort, double d, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        public static Object gesture(ScreenPort screenPort, List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static /* synthetic */ Object openApp$default(ScreenPort screenPort, String str, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openApp");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return screenPort.openApp(str, z, continuation);
        }

        public static Object openAppCopy(ScreenPort screenPort, String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static /* synthetic */ Object openAppCopy$default(ScreenPort screenPort, String str, int i, boolean z, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openAppCopy");
            }
            if ((i2 & 4) != 0) {
                z = false;
            }
            return screenPort.openAppCopy(str, i, z, continuation);
        }

        public static Object awaitAppFree(ScreenPort screenPort, String str, Integer num, long j, Continuation<? super AppWait> continuation) {
            return AppWait.Unsupported;
        }

        public static Object openLink(ScreenPort screenPort, String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object shareText(ScreenPort screenPort, String str, String str2, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object shareAudio(ScreenPort screenPort, String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object shareImage(ScreenPort screenPort, String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return new ActionResult.Failed("unsupported", null, 2, null);
        }

        public static Object systemAction(ScreenPort screenPort, SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
            return new SystemActionResult(new ActionResult.Failed("unsupported", null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }

        public static Object bulkCalendarInsert(ScreenPort screenPort, List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
            return new SystemActionResult(new ActionResult.Failed(SystemActionResult.NOT_SUPPORTED, null, 2, null), null, null, null, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
        }

        public static Object setWheel(ScreenPort screenPort, String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
            return new WheelOutcome(false, null, null, 0, ProviderStore.USE_NONE, "unsupported", null, 64, null);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object awaitChange(ScreenPort screenPort, long j, Continuation<? super Boolean> continuation) {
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
            Object obj = anonymousClass1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = anonymousClass1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
                anonymousClass1.label = 1;
                if (DelayKt.delay(jCoerceAtLeast, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(false);
        }

        public static Object waitFor(ScreenPort screenPort, String str, String str2, long j, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public static Object watchEvents(ScreenPort screenPort, String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
            C14741 c14741;
            if (continuation instanceof C14741) {
                c14741 = (C14741) continuation;
                if ((c14741.label & Integer.MIN_VALUE) != 0) {
                    c14741.label -= Integer.MIN_VALUE;
                } else {
                    c14741 = new C14741(continuation);
                }
            } else {
                c14741 = new C14741(continuation);
            }
            C14741 c14742 = c14741;
            Object objNextEvent = c14742.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c14742.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objNextEvent);
                c14742.label = 1;
                objNextEvent = screenPort.nextEvent(str, str2, j, c14742);
                if (objNextEvent == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objNextEvent);
            }
            return CollectionsKt.listOfNotNull(objNextEvent);
        }

        public static Object otherProfiles(ScreenPort screenPort, Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return MapsKt.emptyMap();
        }

        public static Object appCopies(ScreenPort screenPort, Continuation<? super List<AppCopy>> continuation) {
            return CollectionsKt.emptyList();
        }

        public static Object isProtected(ScreenPort screenPort, Continuation<? super Boolean> continuation) {
            return Boxing.boxBoolean(false);
        }
    }
}
