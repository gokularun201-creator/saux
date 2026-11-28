package com.wangzan101.mika.cap.web;

import android.util.Log;
import android.webkit.WebView;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import com.wangzan101.mika.cap.web.cdp.NetworkTracker;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.cap.web.ElementProbe;
import com.wangzan101.mika.core.cap.web.WebPoint;
import com.wangzan101.mika.core.cap.web.WebPortKt;
import com.wangzan101.mika.core.cap.web.WebTabCrashed;
import com.wangzan101.mika.core.cap.web.WebTabHandedOver;
import com.wangzan101.mika.core.cap.web.cdp.CdpGeometry;
import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.cap.web.cdp.CdpTimeoutException;
import com.wangzan101.mika.core.cap.web.cdp.InputOutcome;
import com.wangzan101.mika.core.cap.web.cdp.InputPacing;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import com.wangzan101.mika.core.screen.uistate.AccuracyKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.Relocation;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: WebDevtoolsOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002H\u0000\u001a$\u0010\u0005\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a,\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0011\u001aF\u0010\u0012\u001a\u0004\u0018\u00010\r*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0080@¢\u0006\u0002\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u001b*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u001d\u001a\u001a\u0010\u001e\u001a\u00020\u001f*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010 \u001a\u001c\u0010!\u001a\u0004\u0018\u00010\"*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010 \u001a*\u0010#\u001a\u00020\t*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0080@¢\u0006\u0002\u0010'\u001a\u0016\u0010(\u001a\u0004\u0018\u00010)*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0000\u001aK\u0010*\u001a\u00020\t*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00042'\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/\u0012\u0006\u0012\u0004\u0018\u0001010-¢\u0006\u0002\b2H\u0080@¢\u0006\u0002\u00103\u001a\u001a\u00104\u001a\u00020\t*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010 \u001a$\u00105\u001a\u000200*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u00106\u001a\u00020)2\u0006\u00107\u001a\u000208H\u0000\u001a\"\u00109\u001a\u000200*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010:\u001a\u00020;H\u0080@¢\u0006\u0002\u0010<\u001a\"\u0010=\u001a\u00020>*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010?\u001a\u00020@H\u0080@¢\u0006\u0002\u0010A\u001a&\u0010B\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D0C*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0001H\u0080@¢\u0006\u0002\u0010 \u001a\u001c\u0010E\u001a\u00020D*\u00020\u00022\u0006\u0010F\u001a\u00020D2\u0006\u0010G\u001a\u00020HH\u0000¨\u0006I"}, d2 = {"netTab", "Lcom/wangzan101/mika/cap/web/WebTab;", "Lcom/wangzan101/mika/cap/web/WebScreen;", "crashedTab", "", "uploadResult", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "r", "handed", "", "prepared", "Lcom/wangzan101/mika/cap/web/WebFiles$Upload$Ok;", "resolve", "Lcom/wangzan101/mika/cap/web/WebScreen$Target;", "tab", "ref", "snapshotId", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "devtoolsTarget", "snap", "Lcom/wangzan101/mika/cap/web/WebScreen$Snap;", "key", InterfacesKt.DESCRIBED_ELEMENT, "Lcom/wangzan101/mika/core/screen/uistate/UiElement;", "relocatedTo", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/WebScreen$Snap;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/uistate/UiElement;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reachable", "Lcom/wangzan101/mika/cap/web/WebScreen$Reach;", "t", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/WebScreen$Target;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "Lcom/wangzan101/mika/cap/web/WebScreen$PageState;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network", "Lcom/wangzan101/mika/cap/web/cdp/NetworkTracker;", "awaitQuiet", "quietMs", "", "capMs", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "devtools", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "cdp", "what", "block", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wheelable", "stuckIfTimedOut", "s", "e", "", "click", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Point;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/cap/web/WebScreen$Reach$Point;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cssPoint", "Lcom/wangzan101/mika/cap/web/WebScreen$Spot;", MainScreenWatch.KEY_AT, "Lcom/wangzan101/mika/core/cap/web/WebPoint;", "(Lcom/wangzan101/mika/cap/web/WebScreen;Lcom/wangzan101/mika/cap/web/WebTab;Lcom/wangzan101/mika/core/cap/web/WebPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "viewSize", "Lkotlin/Pair;", "", "px", "css", "scale", "", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebDevtoolsOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$awaitQuiet$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4}, l = {137, 138, 141, 145, 146}, m = "awaitQuiet", n = {"$this$awaitQuiet", "tab", "s", "quietMs", "deadline", "$this$awaitQuiet", "tab", "s", "quietMs", "deadline", "lastMut", "$this$awaitQuiet", "tab", "s", "lastUrl", "quietMs", "deadline", "lastMut", "since", "$this$awaitQuiet", "tab", "s", "lastUrl", "quietMs", "deadline", "lastMut", "since", "$this$awaitQuiet", "tab", "s", "lastUrl", "quietMs", "deadline", "lastMut", "since", "m"}, s = {"L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "J$2", "J$3", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "J$2", "J$3", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "J$2", "J$3", "J$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        long J$3;
        long J$4;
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
            return WebDevtoolsOpsKt.awaitQuiet(null, null, 0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$cdp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 0, 0}, l = {170}, m = "cdp", n = {"$this$cdp", "tab", "what", "s"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C10711 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C10711(Continuation<? super C10711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.cdp(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$click$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 0}, l = {196, 196}, m = "click", n = {"$this$click", "tab", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX}, s = {"L$0", "L$1", "L$2"})
    static final class C10721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10721(Continuation<? super C10721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.click(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$cssPoint$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 1, 2}, l = {202, 203, 209}, m = "cssPoint", n = {"$this$cssPoint", "tab", "t", MainScreenWatch.KEY_AT}, s = {"L$0", "L$1", "L$0", "L$0"})
    static final class C10731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10731(Continuation<? super C10731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.cssPoint(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$devtoolsTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {94, 95}, m = "devtoolsTarget", n = {"$this$devtoolsTarget", "tab", "snap", "key", InterfacesKt.DESCRIBED_ELEMENT, "relocatedTo", "anchor", "snap", "key", InterfacesKt.DESCRIBED_ELEMENT, "relocatedTo", "anchor", "placed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C10741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C10741(Continuation<? super C10741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.devtoolsTarget(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$network$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {}, l = {129}, m = "network", n = {}, s = {})
    static final class C10751 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C10751(Continuation<? super C10751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.network(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$reachable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0}, l = {110}, m = "reachable", n = {"$this$reachable", "t"}, s = {"L$0", "L$1"})
    static final class C10761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10761(Continuation<? super C10761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.reachable(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$resolve$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 4, 4, 4, 4}, l = {75, 77, 80, DesktopProfile.WINDOW_CHROME_PX, 86}, m = "resolve", n = {"$this$resolve", "tab", "snap", InterfacesKt.DESCRIBED_ELEMENT, "s", "pageRef", "index", "$this$resolve", "tab", "snap", "s", "index", "$this$resolve", "tab", "snap", "s", "key", "index", "key", "fresh", MainScreenWatch.KEY_NOW, "freshRef"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3"})
    static final class C10771 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C10771(Continuation<? super C10771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.resolve(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$state$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt", f = "WebDevtoolsOps.kt", i = {0, 0, 1, 1}, l = {121, 124}, m = "state", n = {"$this$state", "tab", "snap", "fingerprint"}, s = {"L$0", "L$1", "L$0", "I$0"})
    static final class C10781 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C10781(Continuation<? super C10781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDevtoolsOpsKt.state(null, null, this);
        }
    }

    public static final WebTab netTab(WebScreen webScreen) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        String strCrashedTab = crashedTab(webScreen);
        if (strCrashedTab != null) {
            if (webScreen.getCurrentTab$app_release().invoke() != null) {
                strCrashedTab = null;
            }
            if (strCrashedTab != null) {
                throw new WebTabCrashed(strCrashedTab);
            }
        }
        WebTab webTabInvoke = webScreen.getCurrentTab$app_release().invoke();
        if (webTabInvoke == null) {
            return null;
        }
        if (webTabInvoke.getCrashed()) {
            throw new WebTabCrashed(webTabInvoke.getId());
        }
        WebTabPool pool = webScreen.getPool();
        if (pool == null || !pool.isLocked(webTabInvoke.getId())) {
            return webTabInvoke;
        }
        throw new WebTabHandedOver(webTabInvoke.getId());
    }

    public static final String crashedTab(WebScreen webScreen) {
        WebTabPool pool;
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        String taskId = webScreen.getTaskId();
        if (taskId == null || (pool = webScreen.getPool()) == null) {
            return null;
        }
        return pool.crashedTab(taskId);
    }

    public static final ActionResult uploadResult(WebScreen webScreen, ActionResult r, boolean z, WebFiles.Upload.Ok prepared) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(prepared, "prepared");
        if (!(r instanceof ActionResult.Ok)) {
            return r;
        }
        if (z) {
            ActionResult.Ok ok = (ActionResult.Ok) r;
            return ok.copy((32237 & 1) != 0 ? ok.changed : true, (32237 & 2) != 0 ? ok.appSwitched : null, (32237 & 4) != 0 ? ok.relocated : false, (32237 & 8) != 0 ? ok.relocatedTo : null, (32237 & 16) != 0 ? ok.switchedByTarget : false, (32237 & 32) != 0 ? ok.verification : null, (32237 & 64) != 0 ? ok.hint : CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{ok.getHint(), "Gave " + prepared.getNames().size() + " file(s) to the page: " + CollectionsKt.joinToString$default(prepared.getNames(), null, null, null, 0, null, null, 63, null) + "."}), StringUtils.SPACE, null, null, 0, null, null, 62, null), (32237 & 128) != 0 ? ok.secret : false, (32237 & 256) != 0 ? ok.settled : null, (32237 & 512) != 0 ? ok.coveredBy : null, (32237 & 1024) != 0 ? ok.chooser : null, (32237 & 2048) != 0 ? ok.opened : null, (32237 & 4096) != 0 ? ok.inProfile : null, (32237 & 8192) != 0 ? ok.profileUser : null, (32237 & 16384) != 0 ? ok.requestedUser : null);
        }
        return new ActionResult.Failed(WebScreen.UPLOAD_NOT_OPENED, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0177  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x023b  */
    /* JADX WARN: Code duplicated, block: B:70:0x023f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0242 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0243  */
    /* JADX WARN: Code duplicated, block: B:75:0x0270  */
    /* JADX WARN: Code duplicated, block: B:77:0x0289 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x028a A[PHI: r1
  0x028a: PHI (r1v35 java.lang.Object) = (r1v34 java.lang.Object), (r1v1 java.lang.Object) binds: [B:76:0x0287, B:18:0x005e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x028b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x029e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x029f  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x02a8  */
    public static final Object resolve(WebScreen webScreen, WebTab webTab, String str, String str2, Continuation<? super WebScreen.Target> continuation) {
        C10771 c10771;
        WebScreen.Snap next;
        WebScreen.Snap snap;
        PageScript pageScriptScript$app_release;
        int i;
        WebTab webTab2;
        WebScreen.Snap snap2;
        Object objCenterOf;
        String str3;
        UiElement uiElement;
        int i2;
        WebScreen.Snap snap3;
        WebTab webTab3;
        WebScreen.Snap snap4;
        WebTab webTab4;
        WebTab webTab5;
        WebScreen webScreen2;
        int i3;
        WebScreen.Snap snap5;
        String str4;
        PageScript pageScript;
        WebScreen.Target target;
        WebScreen.Snap snap6;
        Relocation relocationRelocate;
        Relocation.Found found;
        String str5;
        UiElement uiElement2;
        String strPageRef;
        Object objCenterOf2;
        String str6;
        WebScreen.Snap snap7;
        String str7;
        UiElement uiElement3;
        WebScreen webScreen3 = webScreen;
        if (continuation instanceof C10771) {
            c10771 = (C10771) continuation;
            if ((c10771.label & Integer.MIN_VALUE) != 0) {
                c10771.label -= Integer.MIN_VALUE;
            } else {
                c10771 = new C10771(continuation);
            }
        } else {
            c10771 = new C10771(continuation);
        }
        C10771 c10772 = c10771;
        Object objDevtoolsTarget = c10772.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c10772.label;
        Relocation.Found found2 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objDevtoolsTarget);
            synchronized (webScreen.getHistory$app_release()) {
                Iterator<WebScreen.Snap> it = webScreen.getHistory$app_release().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(next.getId(), str2));
                snap = next;
            }
            if (snap == null) {
                return null;
            }
            if (snap.getTab() != webTab || snap.getKey() == null) {
                return null;
            }
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(str, (CharSequence) "@e"));
            if (intOrNull == null) {
                return null;
            }
            int iIntValue = intOrNull.intValue() - 1;
            UiElement uiElement4 = (UiElement) CollectionsKt.getOrNull(snap.getSnapshot().getElements(), iIntValue);
            if (uiElement4 == null) {
                return null;
            }
            pageScriptScript$app_release = webScreen.script$app_release(webTab);
            String strPageRef2 = snap.pageRef(str);
            if (strPageRef2 != null) {
                String key = snap.getKey();
                c10772.L$0 = webScreen3;
                c10772.L$1 = webTab;
                c10772.L$2 = snap;
                c10772.L$3 = uiElement4;
                c10772.L$4 = pageScriptScript$app_release;
                c10772.L$5 = strPageRef2;
                c10772.I$0 = iIntValue;
                c10772.label = 1;
                objCenterOf = pageScriptScript$app_release.centerOf(strPageRef2, key, c10772);
                if (objCenterOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str3 = strPageRef2;
                uiElement = uiElement4;
                i2 = iIntValue;
                snap3 = snap;
                webTab3 = webTab;
                if (objCenterOf != null) {
                    return new WebScreen.Target(snap3.getKey(), str3, uiElement, null, snap3.getScale(), false, null, false, null, 480, null);
                }
                snap4 = snap3;
                found2 = null;
                webTab4 = webTab3;
            } else {
                String key2 = snap.getKey();
                c10772.L$0 = webScreen3;
                c10772.L$1 = webTab;
                c10772.L$2 = snap;
                c10772.L$3 = pageScriptScript$app_release;
                c10772.I$0 = iIntValue;
                c10772.label = 2;
                i = iIntValue;
                objDevtoolsTarget = devtoolsTarget(webScreen, webTab, snap, str, key2, uiElement4, null, c10772);
                if (objDevtoolsTarget == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webTab2 = webTab;
                pageScriptScript$app_release = pageScriptScript$app_release;
                snap2 = snap;
                target = (WebScreen.Target) objDevtoolsTarget;
                if (target != null) {
                    return target;
                }
                snap4 = snap2;
                webTab4 = webTab2;
                i2 = i;
            }
        } else if (i4 == 1) {
            int i5 = c10772.I$0;
            String str8 = (String) c10772.L$5;
            PageScript pageScript2 = (PageScript) c10772.L$4;
            UiElement uiElement5 = (UiElement) c10772.L$3;
            snap3 = (WebScreen.Snap) c10772.L$2;
            webTab3 = (WebTab) c10772.L$1;
            WebScreen webScreen4 = (WebScreen) c10772.L$0;
            ResultKt.throwOnFailure(objDevtoolsTarget);
            str3 = str8;
            pageScriptScript$app_release = pageScript2;
            uiElement = uiElement5;
            objCenterOf = objDevtoolsTarget;
            i2 = i5;
            webScreen3 = webScreen4;
            if (objCenterOf != null) {
                return new WebScreen.Target(snap3.getKey(), str3, uiElement, null, snap3.getScale(), false, null, false, null, 480, null);
            }
            snap4 = snap3;
            found2 = null;
            webTab4 = webTab3;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 == 4) {
                        ResultKt.throwOnFailure(objDevtoolsTarget);
                        return objDevtoolsTarget;
                    }
                    if (i4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str9 = (String) c10772.L$3;
                    UiElement uiElement6 = (UiElement) c10772.L$2;
                    snap7 = (WebScreen.Snap) c10772.L$1;
                    String str10 = (String) c10772.L$0;
                    ResultKt.throwOnFailure(objDevtoolsTarget);
                    str6 = str9;
                    uiElement3 = uiElement6;
                    str7 = str10;
                    found2 = null;
                    if (objDevtoolsTarget == null) {
                        return found2;
                    }
                    return new WebScreen.Target(str7, str6, uiElement3, uiElement3.getName(), snap7.getScale(), false, null, false, null, 480, null);
                }
                i3 = c10772.I$0;
                String str11 = (String) c10772.L$4;
                pageScript = (PageScript) c10772.L$3;
                snap5 = (WebScreen.Snap) c10772.L$2;
                WebTab webTab6 = (WebTab) c10772.L$1;
                webScreen2 = (WebScreen) c10772.L$0;
                ResultKt.throwOnFailure(objDevtoolsTarget);
                str4 = str11;
                webTab5 = webTab6;
                found2 = null;
                snap6 = (WebScreen.Snap) objDevtoolsTarget;
                relocationRelocate = AccuracyKt.relocate(snap5.getLocators().get(i3), snap5.getLocators(), snap6.getLocators(), Math.min(snap6.getSnapshot().getWidth(), snap6.getSnapshot().getHeight()));
                if (relocationRelocate instanceof Relocation.Found) {
                    found = (Relocation.Found) relocationRelocate;
                } else {
                    found = found2;
                }
                if (found == null) {
                    return found2;
                }
                str5 = "@e" + (found.getIndex() + 1);
                uiElement2 = snap6.getSnapshot().getElements().get(found.getIndex());
                strPageRef = snap6.pageRef(str5);
                if (strPageRef == null) {
                    String name = uiElement2.getName();
                    c10772.L$0 = found2;
                    c10772.L$1 = found2;
                    c10772.L$2 = found2;
                    c10772.L$3 = found2;
                    c10772.L$4 = found2;
                    c10772.label = 4;
                    objDevtoolsTarget = devtoolsTarget(webScreen2, webTab5, snap6, str5, str4, uiElement2, name, c10772);
                    if (objDevtoolsTarget == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objDevtoolsTarget;
                }
                c10772.L$0 = str4;
                c10772.L$1 = snap6;
                c10772.L$2 = uiElement2;
                c10772.L$3 = strPageRef;
                c10772.L$4 = found2;
                c10772.label = 5;
                objCenterOf2 = pageScript.centerOf(strPageRef, str4, c10772);
                if (objCenterOf2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = strPageRef;
                snap7 = snap6;
                str7 = str4;
                uiElement3 = uiElement2;
                objDevtoolsTarget = objCenterOf2;
                if (objDevtoolsTarget == null) {
                    return found2;
                }
                return new WebScreen.Target(str7, str6, uiElement3, uiElement3.getName(), snap7.getScale(), false, null, false, null, 480, null);
            }
            int i6 = c10772.I$0;
            pageScriptScript$app_release = (PageScript) c10772.L$3;
            snap2 = (WebScreen.Snap) c10772.L$2;
            webTab2 = (WebTab) c10772.L$1;
            WebScreen webScreen5 = (WebScreen) c10772.L$0;
            ResultKt.throwOnFailure(objDevtoolsTarget);
            i = i6;
            webScreen3 = webScreen5;
            target = (WebScreen.Target) objDevtoolsTarget;
            if (target != null) {
                return target;
            }
            snap4 = snap2;
            webTab4 = webTab2;
            i2 = i;
        }
        String id = webTab4.getId();
        webScreen3.setInternalReads$app_release(webScreen3.getInternalReads() + 1);
        String str12 = "w" + id + "-r" + webScreen3.getInternalReads();
        c10772.L$0 = webScreen3;
        c10772.L$1 = webTab4;
        c10772.L$2 = snap4;
        c10772.L$3 = pageScriptScript$app_release;
        c10772.L$4 = str12;
        c10772.L$5 = found2;
        c10772.I$0 = i2;
        c10772.label = 3;
        webTab5 = webTab4;
        Object obj = WebSnapshotOpsKt.read(webScreen3, webTab4, str12, str12, true, c10772);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        webScreen2 = webScreen3;
        i3 = i2;
        objDevtoolsTarget = obj;
        snap5 = snap4;
        str4 = str12;
        pageScript = pageScriptScript$app_release;
        snap6 = (WebScreen.Snap) objDevtoolsTarget;
        relocationRelocate = AccuracyKt.relocate(snap5.getLocators().get(i3), snap5.getLocators(), snap6.getLocators(), Math.min(snap6.getSnapshot().getWidth(), snap6.getSnapshot().getHeight()));
        if (relocationRelocate instanceof Relocation.Found) {
            found = (Relocation.Found) relocationRelocate;
        } else {
            found = found2;
        }
        if (found == null) {
            return found2;
        }
        str5 = "@e" + (found.getIndex() + 1);
        uiElement2 = snap6.getSnapshot().getElements().get(found.getIndex());
        strPageRef = snap6.pageRef(str5);
        if (strPageRef == null) {
            String name2 = uiElement2.getName();
            c10772.L$0 = found2;
            c10772.L$1 = found2;
            c10772.L$2 = found2;
            c10772.L$3 = found2;
            c10772.L$4 = found2;
            c10772.label = 4;
            objDevtoolsTarget = devtoolsTarget(webScreen2, webTab5, snap6, str5, str4, uiElement2, name2, c10772);
            if (objDevtoolsTarget == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objDevtoolsTarget;
        }
        c10772.L$0 = str4;
        c10772.L$1 = snap6;
        c10772.L$2 = uiElement2;
        c10772.L$3 = strPageRef;
        c10772.L$4 = found2;
        c10772.label = 5;
        objCenterOf2 = pageScript.centerOf(strPageRef, str4, c10772);
        if (objCenterOf2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        str6 = strPageRef;
        snap7 = snap6;
        str7 = str4;
        uiElement3 = uiElement2;
        objDevtoolsTarget = objCenterOf2;
        if (objDevtoolsTarget == null) {
            return found2;
        }
        return new WebScreen.Target(str7, str6, uiElement3, uiElement3.getName(), snap7.getScale(), false, null, false, null, 480, null);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object devtoolsTarget(WebScreen webScreen, WebTab webTab, WebScreen.Snap snap, String str, String str2, UiElement uiElement, String str3, Continuation<? super WebScreen.Target> continuation) {
        C10741 c10741;
        CdpSession cdpSessionSession;
        WebScreen webScreen2;
        WebScreen.Snap snap2;
        UiElement uiElement2;
        String str4;
        WebTab webTab2;
        String str5;
        ElementProbe.Anchor anchor;
        ElementProbe.Anchor anchor2;
        String str6;
        ElementProbe.Placed placed;
        WebScreen.Snap snap3;
        int iRoundToInt;
        Pair pair;
        if (continuation instanceof C10741) {
            c10741 = (C10741) continuation;
            if ((c10741.label & Integer.MIN_VALUE) != 0) {
                c10741.label -= Integer.MIN_VALUE;
            } else {
                c10741 = new C10741(continuation);
            }
        } else {
            c10741 = new C10741(continuation);
        }
        Object obj = c10741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10741.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ElementProbe.Anchor anchor3 = snap.getAnchors().get(str);
            if (anchor3 == null || (cdpSessionSession = webTab.getDevtools().session(webTab)) == null) {
                return null;
            }
            ElementProbe elementProbe = new ElementProbe(cdpSessionSession, 0L, 2, null);
            webScreen2 = webScreen;
            c10741.L$0 = webScreen2;
            c10741.L$1 = webTab;
            snap2 = snap;
            c10741.L$2 = snap2;
            c10741.L$3 = str2;
            uiElement2 = uiElement;
            c10741.L$4 = uiElement2;
            str4 = str3;
            c10741.L$5 = str4;
            c10741.L$6 = anchor3;
            c10741.label = 1;
            Object objLocate = elementProbe.locate(anchor3, c10741);
            if (objLocate == coroutine_suspended) {
                return coroutine_suspended;
            }
            webTab2 = webTab;
            str5 = str2;
            anchor = anchor3;
            obj = objLocate;
        } else {
            if (i == 1) {
                ElementProbe.Anchor anchor4 = (ElementProbe.Anchor) c10741.L$6;
                String str7 = (String) c10741.L$5;
                UiElement uiElement3 = (UiElement) c10741.L$4;
                String str8 = (String) c10741.L$3;
                snap2 = (WebScreen.Snap) c10741.L$2;
                webTab2 = (WebTab) c10741.L$1;
                WebScreen webScreen3 = (WebScreen) c10741.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = str7;
                anchor = anchor4;
                str5 = str8;
                webScreen2 = webScreen3;
                uiElement2 = uiElement3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                placed = (ElementProbe.Placed) c10741.L$5;
                anchor2 = (ElementProbe.Anchor) c10741.L$4;
                String str9 = (String) c10741.L$3;
                UiElement uiElement4 = (UiElement) c10741.L$2;
                String str10 = (String) c10741.L$1;
                snap3 = (WebScreen.Snap) c10741.L$0;
                ResultKt.throwOnFailure(obj);
                str4 = str9;
                uiElement2 = uiElement4;
                str6 = str10;
            }
            Pair pair2 = (Pair) obj;
            int iIntValue = ((Number) pair2.component1()).intValue();
            int iIntValue2 = ((Number) pair2.component2()).intValue();
            iRoundToInt = MathKt.roundToInt(placed.getX() * snap3.getScale());
            int iRoundToInt2 = MathKt.roundToInt(placed.getY() * snap3.getScale());
            Pair pair3 = TuplesKt.to(Boxing.boxInt(iRoundToInt), Boxing.boxInt(iRoundToInt2));
            if (iRoundToInt >= 0 || iRoundToInt >= iIntValue || iRoundToInt2 < 0 || iRoundToInt2 >= iIntValue2) {
                pair = null;
            } else {
                pair = pair3;
            }
            return new WebScreen.Target(str6, WebScreen.DEVTOOLS_REF + anchor2.getBackendId(), uiElement2, str4, snap3.getScale(), true, pair, Intrinsics.areEqual(placed.getOnTop(), Boxing.boxBoolean(false)), TuplesKt.to(Boxing.boxInt(MathKt.roundToInt(placed.getX())), Boxing.boxInt(MathKt.roundToInt(placed.getY()))));
        }
        ElementProbe.Placed placed2 = (ElementProbe.Placed) obj;
        if (placed2 == null) {
            return null;
        }
        c10741.L$0 = snap2;
        c10741.L$1 = str5;
        c10741.L$2 = uiElement2;
        c10741.L$3 = str4;
        c10741.L$4 = anchor;
        c10741.L$5 = placed2;
        c10741.L$6 = null;
        c10741.label = 2;
        Object objViewSize = viewSize(webScreen2, webTab2, c10741);
        if (objViewSize == coroutine_suspended) {
            return coroutine_suspended;
        }
        anchor2 = anchor;
        WebScreen.Snap snap4 = snap2;
        str6 = str5;
        placed = placed2;
        obj = objViewSize;
        snap3 = snap4;
        Pair pair4 = (Pair) obj;
        int iIntValue3 = ((Number) pair4.component1()).intValue();
        int iIntValue4 = ((Number) pair4.component2()).intValue();
        iRoundToInt = MathKt.roundToInt(placed.getX() * snap3.getScale());
        int iRoundToInt3 = MathKt.roundToInt(placed.getY() * snap3.getScale());
        Pair pair5 = TuplesKt.to(Boxing.boxInt(iRoundToInt), Boxing.boxInt(iRoundToInt3));
        if (iRoundToInt >= 0) {
            pair = null;
        } else {
            pair = null;
        }
        return new WebScreen.Target(str6, WebScreen.DEVTOOLS_REF + anchor2.getBackendId(), uiElement2, str4, snap3.getScale(), true, pair, Intrinsics.areEqual(placed.getOnTop(), Boxing.boxBoolean(false)), TuplesKt.to(Boxing.boxInt(MathKt.roundToInt(placed.getX())), Boxing.boxInt(MathKt.roundToInt(placed.getY()))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object reachable(WebScreen webScreen, WebTab webTab, WebScreen.Target target, Continuation<? super WebScreen.Reach> continuation) {
        C10761 c10761;
        if (continuation instanceof C10761) {
            c10761 = (C10761) continuation;
            if ((c10761.label & Integer.MIN_VALUE) != 0) {
                c10761.label -= Integer.MIN_VALUE;
            } else {
                c10761 = new C10761(continuation);
            }
        } else {
            c10761 = new C10761(continuation);
        }
        Object objHitTest = c10761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10761.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objHitTest);
            if (target.getDevtools()) {
                if (target.getPoint() == null || target.getCssPoint() == null) {
                    return new WebScreen.Reach.Blocked(new ActionResult.Failed(WebScreen.OFFSCREEN, null, 2, null));
                }
                return target.getCovered() ? new WebScreen.Reach.Blocked(new ActionResult.Failed(WebScreen.OBSCURED, null, 2, null)) : new WebScreen.Reach.Point(target.getPoint().getFirst().intValue(), target.getPoint().getSecond().intValue(), target.getCssPoint().getFirst().intValue(), target.getCssPoint().getSecond().intValue());
            }
            PageScript pageScriptScript$app_release = webScreen.script$app_release(webTab);
            String ref = target.getRef();
            String key = target.getKey();
            c10761.L$0 = webScreen;
            c10761.L$1 = target;
            c10761.label = 1;
            objHitTest = pageScriptScript$app_release.hitTest(ref, key, c10761);
            if (objHitTest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            target = (WebScreen.Target) c10761.L$1;
            webScreen = (WebScreen) c10761.L$0;
            ResultKt.throwOnFailure(objHitTest);
        }
        HitResult hitResult = (HitResult) objHitTest;
        if (hitResult instanceof HitResult.Hit) {
            HitResult.Hit hit = (HitResult.Hit) hitResult;
            return new WebScreen.Reach.Point(px(webScreen, hit.getX(), target.getScale()), px(webScreen, hit.getY(), target.getScale()), hit.getX(), hit.getY());
        }
        if (hitResult instanceof HitResult.Obscured) {
            String byName = ((HitResult.Obscured) hitResult).getByName();
            if (StringsKt.isBlank(byName)) {
                byName = null;
            }
            return new WebScreen.Reach.Blocked(new ActionResult.Failed(WebScreen.OBSCURED, byName != null ? "Covered by 「" + byName + "」." : null));
        }
        if (Intrinsics.areEqual(hitResult, HitResult.Offscreen.INSTANCE)) {
            return new WebScreen.Reach.Blocked(new ActionResult.Failed(WebScreen.OFFSCREEN, null, 2, null));
        }
        if (Intrinsics.areEqual(hitResult, HitResult.Gone.INSTANCE)) {
            return new WebScreen.Reach.Blocked(WebScreen.INSTANCE.getSTALE());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object state(WebScreen webScreen, WebTab webTab, Continuation<? super WebScreen.PageState> continuation) {
        C10781 c10781;
        WebScreen webScreen2;
        WebTab webTab2;
        Object obj;
        ScreenSnapshot snapshot;
        int iHashCode;
        ScreenSnapshot screenSnapshot;
        int i;
        long jLongValue;
        if (continuation instanceof C10781) {
            c10781 = (C10781) continuation;
            if ((c10781.label & Integer.MIN_VALUE) != 0) {
                c10781.label -= Integer.MIN_VALUE;
            } else {
                c10781 = new C10781(continuation);
            }
        } else {
            c10781 = new C10781(continuation);
        }
        Object objMutationCount = c10781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c10781.label;
        if (i2 != 0) {
            if (i2 == 1) {
                WebTab webTab3 = (WebTab) c10781.L$1;
                WebScreen webScreen3 = (WebScreen) c10781.L$0;
                ResultKt.throwOnFailure(objMutationCount);
                webTab2 = webTab3;
                obj = objMutationCount;
                webScreen2 = webScreen3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = c10781.I$0;
                screenSnapshot = (ScreenSnapshot) c10781.L$0;
                ResultKt.throwOnFailure(objMutationCount);
            }
            int i3 = i;
            snapshot = screenSnapshot;
            jLongValue = ((Number) objMutationCount).longValue();
            iHashCode = i3;
            WebInfo web = snapshot.getWeb();
            return new WebScreen.PageState(web != null ? web.getUrl() : null, jLongValue, iHashCode);
        }
        ResultKt.throwOnFailure(objMutationCount);
        String str = "w" + webTab.getId() + "-state";
        webScreen2 = webScreen;
        c10781.L$0 = webScreen2;
        webTab2 = webTab;
        c10781.L$1 = webTab2;
        c10781.label = 1;
        obj = WebSnapshotOpsKt.read$default(webScreen, webTab, null, str, false, c10781, 8, null);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        snapshot = ((WebScreen.Snap) obj).getSnapshot();
        List<UiElement> elements = snapshot.getElements();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(elements, 10));
        for (UiElement uiElement : elements) {
            arrayList.add(CollectionsKt.listOf(uiElement.getRole(), uiElement.getName(), uiElement.getBounds(), Boxing.boxBoolean(uiElement.getEditable() && uiElement.getFocused())));
        }
        iHashCode = arrayList.hashCode();
        WebInfo web2 = snapshot.getWeb();
        if ((web2 != null ? web2.getDialog() : null) != null) {
            jLongValue = -1;
        } else {
            PageScript pageScriptScript$app_release = webScreen2.script$app_release(webTab2);
            c10781.L$0 = snapshot;
            c10781.L$1 = null;
            c10781.I$0 = iHashCode;
            c10781.label = 2;
            objMutationCount = pageScriptScript$app_release.mutationCount(c10781);
            if (objMutationCount == coroutine_suspended) {
                return coroutine_suspended;
            }
            screenSnapshot = snapshot;
            i = iHashCode;
            int i4 = i;
            snapshot = screenSnapshot;
            jLongValue = ((Number) objMutationCount).longValue();
            iHashCode = i4;
        }
        WebInfo web3 = snapshot.getWeb();
        return new WebScreen.PageState(web3 != null ? web3.getUrl() : null, jLongValue, iHashCode);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object network(WebScreen webScreen, WebTab webTab, Continuation<? super NetworkTracker> continuation) {
        C10751 c10751;
        if (continuation instanceof C10751) {
            c10751 = (C10751) continuation;
            if ((c10751.label & Integer.MIN_VALUE) != 0) {
                c10751.label -= Integer.MIN_VALUE;
            } else {
                c10751 = new C10751(continuation);
            }
        } else {
            c10751 = new C10751(continuation);
        }
        Object objOf = c10751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10751.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objOf);
            NetworkTracker.Companion companion = NetworkTracker.INSTANCE;
            Function0<Long> clock$app_release = webScreen.getClock$app_release();
            c10751.label = 1;
            objOf = companion.of(webTab, clock$app_release, c10751);
            if (objOf == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objOf);
        }
        NetworkTracker networkTracker = (NetworkTracker) objOf;
        if (networkTracker == null) {
            return null;
        }
        networkTracker.markAction();
        return networkTracker;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0185  */
    /* JADX WARN: Code duplicated, block: B:42:0x018d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0193  */
    /* JADX WARN: Code duplicated, block: B:46:0x019d  */
    /* JADX WARN: Code duplicated, block: B:48:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x0201  */
    /* JADX WARN: Code duplicated, block: B:61:0x020d  */
    /* JADX WARN: Code duplicated, block: B:64:0x021a  */
    /* JADX WARN: Code duplicated, block: B:70:0x022d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0232  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x01e5 -> B:55:0x01ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object awaitQuiet(com.wangzan101.mika.cap.web.WebScreen r26, com.wangzan101.mika.cap.web.WebTab r27, long r28, long r30, kotlin.coroutines.Continuation<? super java.lang.Boolean> r32) {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt.awaitQuiet(com.wangzan101.mika.cap.web.WebScreen, com.wangzan101.mika.cap.web.WebTab, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final CdpSession devtools(WebScreen webScreen, WebTab tab) {
        Object objM9749constructorimpl;
        CdpSession cdpSession;
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        Intrinsics.checkNotNullParameter(tab, "tab");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(tab.getDevtools().session(tab));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        CdpSession cdpSession2 = (CdpSession) objM9749constructorimpl;
        if (cdpSession2 != null) {
            if (cdpSession2.getClosed().getValue().booleanValue()) {
                cdpSession2 = null;
            }
            if (cdpSession2 != null) {
                synchronized (webScreen.getInputStuck$app_release()) {
                    cdpSession = webScreen.getInputStuck$app_release().get(tab);
                }
                if (cdpSession != cdpSession2) {
                    return cdpSession2;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object cdp(WebScreen webScreen, WebTab webTab, String str, Function2<? super InputTrack, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Boolean> continuation) {
        C10711 c10711;
        CdpSession cdpSessionDevtools;
        Object objInput;
        if (continuation instanceof C10711) {
            c10711 = (C10711) continuation;
            if ((c10711.label & Integer.MIN_VALUE) != 0) {
                c10711.label -= Integer.MIN_VALUE;
            } else {
                c10711 = new C10711(continuation);
            }
        } else {
            c10711 = new C10711(continuation);
        }
        C10711 c10712 = c10711;
        Object obj = c10712.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10712.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            cdpSessionDevtools = devtools(webScreen, webTab);
            if (cdpSessionDevtools == null) {
                return Boxing.boxBoolean(false);
            }
            InputPacing pacing = webScreen.getPacing();
            c10712.L$0 = webScreen;
            c10712.L$1 = webTab;
            c10712.L$2 = str;
            c10712.L$3 = cdpSessionDevtools;
            c10712.label = 1;
            objInput = CdpInputKt.input(cdpSessionDevtools, 3000L, pacing, function2, c10712);
            if (objInput == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            CdpSession cdpSession = (CdpSession) c10712.L$3;
            str = (String) c10712.L$2;
            webTab = (WebTab) c10712.L$1;
            WebScreen webScreen2 = (WebScreen) c10712.L$0;
            ResultKt.throwOnFailure(obj);
            cdpSessionDevtools = cdpSession;
            webScreen = webScreen2;
            objInput = obj;
        }
        InputOutcome inputOutcome = (InputOutcome) objInput;
        if (inputOutcome instanceof InputOutcome.Done) {
            z = true;
        } else if (inputOutcome instanceof InputOutcome.NotSent) {
            InputOutcome.NotSent notSent = (InputOutcome.NotSent) inputOutcome;
            stuckIfTimedOut(webScreen, webTab, cdpSessionDevtools, notSent.getError());
            Log.w(WebScreen.TAG, "devtools " + str + " not sent, using native input", notSent.getError());
        } else {
            if (!(inputOutcome instanceof InputOutcome.Uncertain)) {
                throw new NoWhenBranchMatchedException();
            }
            InputOutcome.Uncertain uncertain = (InputOutcome.Uncertain) inputOutcome;
            stuckIfTimedOut(webScreen, webTab, cdpSessionDevtools, uncertain.getError());
            Log.w(WebScreen.TAG, "devtools " + str + " failed after sending input; not retrying", uncertain.getError());
            throw new WebScreen.InputUncertain();
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$wheelable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$wheelable$2", f = "WebDevtoolsOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ WebTab $tab;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10802(WebTab webTab, Continuation<? super C10802> continuation) {
            super(2, continuation);
            this.$tab = webTab;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10802(this.$tab, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C10802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView view = this.$tab.getView();
            return Boxing.boxBoolean(view.isAttachedToWindow() && view.isShown() && view.getWindowVisibility() == 0);
        }
    }

    public static final Object wheelable(WebScreen webScreen, WebTab webTab, Continuation<? super Boolean> continuation) {
        return !webTab.getDevtools().isMobile(webTab) ? BuildersKt.withContext(Dispatchers.getMain(), new C10802(webTab, null), continuation) : Boxing.boxBoolean(false);
    }

    public static final void stuckIfTimedOut(WebScreen webScreen, WebTab tab, CdpSession s, Throwable e) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof CdpTimeoutException) {
            synchronized (webScreen.getInputStuck$app_release()) {
                webScreen.getInputStuck$app_release().put(tab, s);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$click$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$click$2", f = "WebDevtoolsOps.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebScreen.Reach.Point $p;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebScreen.Reach.Point point, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$p = point;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$p, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CdpInputKt.mouseClick((InputTrack) this.L$0, this.$p.getCssX(), this.$p.getCssY(), this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object click(WebScreen webScreen, WebTab webTab, WebScreen.Reach.Point point, Continuation<? super Unit> continuation) {
        C10721 c10721;
        if (continuation instanceof C10721) {
            c10721 = (C10721) continuation;
            if ((c10721.label & Integer.MIN_VALUE) != 0) {
                c10721.label -= Integer.MIN_VALUE;
            } else {
                c10721 = new C10721(continuation);
            }
        } else {
            c10721 = new C10721(continuation);
        }
        Object objCdp = c10721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10721.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCdp);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(point, null);
            c10721.L$0 = webScreen;
            c10721.L$1 = webTab;
            c10721.L$2 = point;
            c10721.label = 1;
            objCdp = cdp(webScreen, webTab, "click", anonymousClass2, c10721);
            if (objCdp == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                point = (WebScreen.Reach.Point) c10721.L$2;
                webTab = (WebTab) c10721.L$1;
                webScreen = (WebScreen) c10721.L$0;
                ResultKt.throwOnFailure(objCdp);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCdp);
            }
            return Unit.INSTANCE;
        }
        if (((Boolean) objCdp).booleanValue()) {
            return Unit.INSTANCE;
        }
        WebInput webInputInput$app_release = webScreen.input$app_release(webTab);
        int x = point.getX();
        int y = point.getY();
        c10721.L$0 = null;
        c10721.L$1 = null;
        c10721.L$2 = null;
        c10721.label = 2;
        if (webInputInput$app_release.tap(x, y, c10721) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x009c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:56:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object cssPoint(WebScreen webScreen, WebTab webTab, WebPoint webPoint, Continuation<? super WebScreen.Spot> continuation) {
        C10731 c10731;
        InputOutcome inputOutcome;
        WebScreen.Target target;
        WebScreen.Target target2;
        WebScreen.Reach reach;
        InputOutcome.Done done;
        Double d;
        if (continuation instanceof C10731) {
            c10731 = (C10731) continuation;
            if ((c10731.label & Integer.MIN_VALUE) != 0) {
                c10731.label -= Integer.MIN_VALUE;
            } else {
                c10731 = new C10731(continuation);
            }
        } else {
            c10731 = new C10731(continuation);
        }
        Object objInput = c10731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c10731.label;
        if (i != 0) {
            if (i == 1) {
                webTab = (WebTab) c10731.L$1;
                webScreen = (WebScreen) c10731.L$0;
                ResultKt.throwOnFailure(objInput);
                target = (WebScreen.Target) objInput;
                if (target == null) {
                    return new WebScreen.Spot.Fail(WebScreen.INSTANCE.getSTALE());
                }
                c10731.L$0 = target;
                c10731.L$1 = null;
                c10731.label = 2;
                objInput = reachable(webScreen, webTab, target, c10731);
                if (objInput == coroutine_suspended) {
                    return coroutine_suspended;
                }
                target2 = target;
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    webPoint = (WebPoint) c10731.L$0;
                    ResultKt.throwOnFailure(objInput);
                    inputOutcome = (InputOutcome) objInput;
                    if (inputOutcome instanceof InputOutcome.Done) {
                        done = (InputOutcome.Done) inputOutcome;
                    } else {
                        done = null;
                    }
                    if (done != null) {
                        d = (Double) done.getValue();
                    } else {
                        d = null;
                    }
                    if (d == null) {
                        return new WebScreen.Spot.Fail(new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null));
                    }
                    WebPoint.Xy xy = (WebPoint.Xy) webPoint;
                    return new WebScreen.Spot.At(CdpGeometry.INSTANCE.toCss(xy.getX(), d.doubleValue()), CdpGeometry.INSTANCE.toCss(xy.getY(), d.doubleValue()), null);
                }
                target2 = (WebScreen.Target) c10731.L$0;
                ResultKt.throwOnFailure(objInput);
            }
            reach = (WebScreen.Reach) objInput;
            if (reach instanceof WebScreen.Reach.Point) {
                WebScreen.Reach.Point point = (WebScreen.Reach.Point) reach;
                return new WebScreen.Spot.At(point.getCssX(), point.getCssY(), target2.getRelocatedTo());
            }
            if (reach instanceof WebScreen.Reach.Blocked) {
                return new WebScreen.Spot.Fail(((WebScreen.Reach.Blocked) reach).getResult());
            }
            throw new NoWhenBranchMatchedException();
        }
        ResultKt.throwOnFailure(objInput);
        if (!(webPoint instanceof WebPoint.Ref)) {
            if (!(webPoint instanceof WebPoint.Xy)) {
                throw new NoWhenBranchMatchedException();
            }
            CdpSession cdpSessionDevtools = devtools(webScreen, webTab);
            if (cdpSessionDevtools != null) {
                WebDevtoolsOpsKt$cssPoint$k$1 webDevtoolsOpsKt$cssPoint$k$1 = new WebDevtoolsOpsKt$cssPoint$k$1(webScreen, webTab, null);
                c10731.L$0 = webPoint;
                c10731.label = 3;
                objInput = CdpInputKt.input(cdpSessionDevtools, 3000L, webDevtoolsOpsKt$cssPoint$k$1, c10731);
                if (objInput == coroutine_suspended) {
                    return coroutine_suspended;
                }
                inputOutcome = (InputOutcome) objInput;
            } else {
                inputOutcome = null;
            }
            if (inputOutcome instanceof InputOutcome.Done) {
                done = (InputOutcome.Done) inputOutcome;
            } else {
                done = null;
            }
            if (done != null) {
                d = (Double) done.getValue();
            } else {
                d = null;
            }
            if (d == null) {
                return new WebScreen.Spot.Fail(new ActionResult.Failed(WebPortKt.DEVTOOLS_UNAVAILABLE, null, 2, null));
            }
            WebPoint.Xy xy2 = (WebPoint.Xy) webPoint;
            return new WebScreen.Spot.At(CdpGeometry.INSTANCE.toCss(xy2.getX(), d.doubleValue()), CdpGeometry.INSTANCE.toCss(xy2.getY(), d.doubleValue()), null);
        }
        WebPoint.Ref ref = (WebPoint.Ref) webPoint;
        String ref2 = ref.getRef();
        String snapshotId = ref.getSnapshotId();
        c10731.L$0 = webScreen;
        c10731.L$1 = webTab;
        c10731.label = 1;
        objInput = resolve(webScreen, webTab, ref2, snapshotId, c10731);
        if (objInput == coroutine_suspended) {
            return coroutine_suspended;
        }
        target = (WebScreen.Target) objInput;
        if (target == null) {
            return new WebScreen.Spot.Fail(WebScreen.INSTANCE.getSTALE());
        }
        c10731.L$0 = target;
        c10731.L$1 = null;
        c10731.label = 2;
        objInput = reachable(webScreen, webTab, target, c10731);
        if (objInput == coroutine_suspended) {
            return coroutine_suspended;
        }
        target2 = target;
        reach = (WebScreen.Reach) objInput;
        if (reach instanceof WebScreen.Reach.Point) {
            WebScreen.Reach.Point point2 = (WebScreen.Reach.Point) reach;
            return new WebScreen.Spot.At(point2.getCssX(), point2.getCssY(), target2.getRelocatedTo());
        }
        if (reach instanceof WebScreen.Reach.Blocked) {
            return new WebScreen.Spot.Fail(((WebScreen.Reach.Blocked) reach).getResult());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$viewSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDevtoolsOps.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebDevtoolsOpsKt$viewSize$2", f = "WebDevtoolsOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Integer, ? extends Integer>>, Object> {
        final /* synthetic */ WebTab $tab;
        final /* synthetic */ WebScreen $this_viewSize;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10792(WebTab webTab, WebScreen webScreen, Continuation<? super C10792> continuation) {
            super(2, continuation);
            this.$tab = webTab;
            this.$this_viewSize = webScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10792(this.$tab, this.$this_viewSize, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Integer, ? extends Integer>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<Integer, Integer>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Integer, Integer>> continuation) {
            return ((C10792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WebView view = this.$tab.getView();
            return (view.getWidth() <= 0 || view.getHeight() <= 0) ? TuplesKt.to(Boxing.boxInt(this.$this_viewSize.getHost().getWidth()), Boxing.boxInt(this.$this_viewSize.getHost().getHeight())) : TuplesKt.to(Boxing.boxInt(view.getWidth()), Boxing.boxInt(view.getHeight()));
        }
    }

    public static final Object viewSize(WebScreen webScreen, WebTab webTab, Continuation<? super Pair<Integer, Integer>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new C10792(webTab, webScreen, null), continuation);
    }

    public static final int px(WebScreen webScreen, int i, double d) {
        Intrinsics.checkNotNullParameter(webScreen, "<this>");
        return MathKt.roundToInt(((double) i) * d);
    }
}
