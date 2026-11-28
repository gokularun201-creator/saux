package com.wangzan101.mika.cap.phone.a11y;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.screen.uistate.ChoiceOption;
import com.wangzan101.mika.core.screen.uistate.LaunchChoice;
import com.wangzan101.mika.core.screen.uistate.LaunchChooser;
import com.wangzan101.mika.core.screen.uistate.OpenedElsewhere;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.UntilOutcome;
import com.wangzan101.mika.ui.NavAnim;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ScreenSpill.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0004\u0088\u0001\u0089\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010D\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\bEJ\u0015\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\rH\u0000¢\u0006\u0002\bIJ\u001c\u0010J\u001a\u0004\u0018\u00010!2\b\u0010K\u001a\u0004\u0018\u00010\u0007H\u0080@¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010!H\u0080@¢\u0006\u0004\bO\u0010PJ\"\u0010Q\u001a\u0004\u0018\u00010!2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020=H\u0080@¢\u0006\u0004\bU\u0010VJ \u0010W\u001a\u00020X2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020=H\u0080@¢\u0006\u0004\bY\u0010VJ\u0017\u0010Z\u001a\u0004\u0018\u00010[2\u0006\u0010T\u001a\u00020=H\u0000¢\u0006\u0002\b\\J\u0015\u0010]\u001a\u00020X2\u0006\u0010T\u001a\u00020=H\u0000¢\u0006\u0002\b^J\u001d\u0010_\u001a\u00020X2\u0006\u0010`\u001a\u00020[2\u0006\u0010a\u001a\u00020bH\u0000¢\u0006\u0002\bcJ \u0010d\u001a\u00020!2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020=H\u0080@¢\u0006\u0004\be\u0010VJ*\u0010f\u001a\u0004\u0018\u00010!2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020=2\u0006\u0010K\u001a\u00020\u0007H\u0080@¢\u0006\u0004\bg\u0010hJ,\u0010i\u001a\u0004\u0018\u00010!2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020=2\b\b\u0002\u0010j\u001a\u00020XH\u0080@¢\u0006\u0004\bk\u0010lJ\u001a\u0010m\u001a\u0004\u0018\u00010n2\u0006\u0010T\u001a\u00020=H\u0080@¢\u0006\u0004\bo\u0010pJ\u0010\u0010q\u001a\u0004\u0018\u00010rH\u0086@¢\u0006\u0002\u0010PJ\u0016\u0010s\u001a\u00020G2\u0006\u0010t\u001a\u00020uH\u0086@¢\u0006\u0002\u0010vJ\u0018\u0010w\u001a\u00020X2\u0006\u0010T\u001a\u00020=H\u0080@¢\u0006\u0004\bx\u0010pJ\u001c\u0010y\u001a\u0004\u0018\u00010=2\b\u0010K\u001a\u0004\u0018\u00010\u0007H\u0080@¢\u0006\u0004\bz\u0010MJ\"\u0010{\u001a\u0004\u0018\u00010=2\u0006\u0010T\u001a\u00020=2\u0006\u0010|\u001a\u00020\u0014H\u0080@¢\u0006\u0004\b}\u0010~J\u001f\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020S0\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0000¢\u0006\u0003\b\u0083\u0001J\u0019\u0010\u0084\u0001\u001a\u00020=2\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0000¢\u0006\u0003\b\u0087\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011R\u0014\u0010.\u001a\u00020/X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u000f\"\u0004\b:\u0010\u0011R!\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b>\u0010\u0016R!\u0010A\u001a\b\u0012\u0004\u0012\u00020=0<8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bB\u0010\u0016¨\u0006\u008a\u0001"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill;", "", "screen", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;", "<init>", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen;)V", "watch", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;", "getWatch$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;", "setWatch$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;)V", "consumed", "", "getConsumed$app_release", "()J", "setConsumed$app_release", "(J)V", "adopted", "", "", "getAdopted$app_release", "()Ljava/util/Set;", "_userPick", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$UserPick;", "get_userPick$app_release", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "userPick", "Lkotlinx/coroutines/flow/StateFlow;", "getUserPick$app_release", "()Lkotlinx/coroutines/flow/StateFlow;", "pendingReport", "Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;", "getPendingReport$app_release", "()Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;", "setPendingReport$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;)V", "userTaps", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Tap;", "getUserTaps$app_release", "()Ljava/util/concurrent/ConcurrentLinkedDeque;", "lastInteractions", "getLastInteractions$app_release", "setLastInteractions$app_release", "spillScope", "Lkotlinx/coroutines/CoroutineScope;", "getSpillScope$app_release", "()Lkotlinx/coroutines/CoroutineScope;", "tapWatch", "Lkotlinx/coroutines/Job;", "getTapWatch$app_release", "()Lkotlinx/coroutines/Job;", "setTapWatch$app_release", "(Lkotlinx/coroutines/Job;)V", "tapWatchUntil", "getTapWatchUntil$app_release", "setTapWatchUntil$app_release", "homeApps", "", "", "getHomeApps$app_release", "homeApps$delegate", "Lkotlin/Lazy;", "notSpills", "getNotSpills$app_release", "notSpills$delegate", "armSpillWatch", "armSpillWatch$app_release", "watchUserTaps", "", "until", "watchUserTaps$app_release", "takeSpill", "w", "takeSpill$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lateSpill", "lateSpill$app_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "leavePopup", "a", "Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;", "pkg", "leavePopup$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsUserWindow", "", "needsUserWindow$app_release", "topWindowOf", "Landroid/view/accessibility/AccessibilityWindowInfo;", "topWindowOf$app_release", "isAuthenticatorUi", "isAuthenticatorUi$app_release", "isNarrow", "window", "metrics", "Landroid/util/DisplayMetrics;", "isNarrow$app_release", UntilOutcome.POPUP, "popup$app_release", "leaveForUser", "leaveForUser$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pullBack", "byUser", "pullBack$app_release", "(Lcom/wangzan101/mika/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mainChooser", "Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;", "mainChooser$app_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitUserPick", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "afterUserStep", "r", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "(Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsUser", "needsUser$app_release", "adoptFromAdopted", "adoptFromAdopted$app_release", "inProfileOf", "userId", "inProfileOf$app_release", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseArrivals", "", "b", "Landroid/os/Bundle;", "parseArrivals$app_release", "hintLateSpill", "o", "Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;", "hintLateSpill$app_release", "Watch", "Spill", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenSpill {
    public static final int $stable = 8;
    private final MutableStateFlow<AndroidScreen.UserPick> _userPick;
    private final Set<Integer> adopted;
    private volatile long consumed;

    /* JADX INFO: renamed from: homeApps$delegate, reason: from kotlin metadata */
    private final Lazy homeApps;
    private volatile long lastInteractions;

    /* JADX INFO: renamed from: notSpills$delegate, reason: from kotlin metadata */
    private final Lazy notSpills;
    private volatile Spill pendingReport;
    private final AndroidScreen screen;
    private final CoroutineScope spillScope;
    private volatile Job tapWatch;
    private volatile long tapWatchUntil;
    private final StateFlow<AndroidScreen.UserPick> userPick;
    private final ConcurrentLinkedDeque<MainScreenSpill.Tap> userTaps;
    private volatile Watch watch;

    public ScreenSpill(AndroidScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        this.screen = screen;
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.adopted = keySetViewNewKeySet;
        MutableStateFlow<AndroidScreen.UserPick> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._userPick = MutableStateFlow;
        this.userPick = FlowKt.asStateFlow(MutableStateFlow);
        this.userTaps = new ConcurrentLinkedDeque<>();
        this.lastInteractions = -1L;
        this.spillScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.homeApps = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenSpill$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenSpill.homeApps_delegate$lambda$2(this.f$0);
            }
        });
        this.notSpills = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.cap.phone.a11y.ScreenSpill$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenSpill.notSpills_delegate$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: compiled from: ScreenSpill.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Watch;", "", "since", "", "topBefore", "", "agentTopBefore", "userActiveBefore", "", "<init>", "(JIIZ)V", "getSince", "()J", "getTopBefore", "()I", "getAgentTopBefore", "getUserActiveBefore", "()Z", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Watch {
        public static final int $stable = 0;
        private final int agentTopBefore;
        private final long since;
        private final int topBefore;
        private final boolean userActiveBefore;

        public Watch(long j, int i, int i2, boolean z) {
            this.since = j;
            this.topBefore = i;
            this.agentTopBefore = i2;
            this.userActiveBefore = z;
        }

        public final int getAgentTopBefore() {
            return this.agentTopBefore;
        }

        public final long getSince() {
            return this.since;
        }

        public final int getTopBefore() {
            return this.topBefore;
        }

        public final boolean getUserActiveBefore() {
            return this.userActiveBefore;
        }
    }

    /* JADX INFO: compiled from: ScreenSpill.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/ScreenSpill$Spill;", "", "opened", "Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;", "chooser", "Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;)V", "getOpened", "()Lcom/wangzan101/mika/core/screen/uistate/OpenedElsewhere;", "getChooser", "()Lcom/wangzan101/mika/core/screen/uistate/LaunchChoice;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Spill {
        public static final int $stable = 8;
        private final LaunchChoice chooser;
        private final OpenedElsewhere opened;

        public Spill(OpenedElsewhere opened, LaunchChoice launchChoice) {
            Intrinsics.checkNotNullParameter(opened, "opened");
            this.opened = opened;
            this.chooser = launchChoice;
        }

        public final LaunchChoice getChooser() {
            return this.chooser;
        }

        public final OpenedElsewhere getOpened() {
            return this.opened;
        }
    }

    /* JADX INFO: renamed from: getWatch$app_release, reason: from getter */
    public final Watch getWatch() {
        return this.watch;
    }

    public final void setWatch$app_release(Watch watch) {
        this.watch = watch;
    }

    /* JADX INFO: renamed from: getConsumed$app_release, reason: from getter */
    public final long getConsumed() {
        return this.consumed;
    }

    public final void setConsumed$app_release(long j) {
        this.consumed = j;
    }

    public final Set<Integer> getAdopted$app_release() {
        return this.adopted;
    }

    public final MutableStateFlow<AndroidScreen.UserPick> get_userPick$app_release() {
        return this._userPick;
    }

    public final StateFlow<AndroidScreen.UserPick> getUserPick$app_release() {
        return this.userPick;
    }

    /* JADX INFO: renamed from: getPendingReport$app_release, reason: from getter */
    public final Spill getPendingReport() {
        return this.pendingReport;
    }

    public final void setPendingReport$app_release(Spill spill) {
        this.pendingReport = spill;
    }

    public final ConcurrentLinkedDeque<MainScreenSpill.Tap> getUserTaps$app_release() {
        return this.userTaps;
    }

    /* JADX INFO: renamed from: getLastInteractions$app_release, reason: from getter */
    public final long getLastInteractions() {
        return this.lastInteractions;
    }

    public final void setLastInteractions$app_release(long j) {
        this.lastInteractions = j;
    }

    /* JADX INFO: renamed from: getSpillScope$app_release, reason: from getter */
    public final CoroutineScope getSpillScope() {
        return this.spillScope;
    }

    /* JADX INFO: renamed from: getTapWatch$app_release, reason: from getter */
    public final Job getTapWatch() {
        return this.tapWatch;
    }

    public final void setTapWatch$app_release(Job job) {
        this.tapWatch = job;
    }

    /* JADX INFO: renamed from: getTapWatchUntil$app_release, reason: from getter */
    public final long getTapWatchUntil() {
        return this.tapWatchUntil;
    }

    public final void setTapWatchUntil$app_release(long j) {
        this.tapWatchUntil = j;
    }

    public final Set<String> getHomeApps$app_release() {
        return (Set) this.homeApps.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set homeApps_delegate$lambda$2(ScreenSpill screenSpill) {
        Object objM9749constructorimpl;
        Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        Intrinsics.checkNotNullExpressionValue(intentAddCategory, "addCategory(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            List<ResolveInfo> listQueryIntentActivities = screenSpill.screen.getA11y().getPackageManager().queryIntentActivities(intentAddCategory, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            List<ResolveInfo> list = listQueryIntentActivities;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = listEmptyList;
        }
        return CollectionsKt.toSet((Iterable) objM9749constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set notSpills_delegate$lambda$3(ScreenSpill screenSpill) {
        return SetsKt.plus(screenSpill.getHomeApps$app_release(), screenSpill.screen.getA11y().getPackageName());
    }

    public final Set<String> getNotSpills$app_release() {
        return (Set) this.notSpills.getValue();
    }

    public final Watch armSpillWatch$app_release() {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        if (this.screen.getHasDisplay$app_release() && !this.screen.getHandedOver$app_release().invoke().booleanValue()) {
            long jMainInteractionCount = ScreenAccessibility.INSTANCE.mainInteractionCount();
            boolean z = this.lastInteractions >= 0 && jMainInteractionCount != this.lastInteractions;
            this.lastInteractions = jMainInteractionCount;
            long jUptimeMillis = SystemClock.uptimeMillis();
            watchUserTaps$app_release(AndroidScreen.SPILL_WINDOW_MS + jUptimeMillis);
            try {
                Result.Companion companion = Result.INSTANCE;
                ScreenSpill screenSpill = this;
                objM9749constructorimpl = Result.m9749constructorimpl(Integer.valueOf(this.screen.getShell().watchMainScreen(6000)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            Integer num = (Integer) objM9749constructorimpl;
            if (num != null) {
                int iIntValue = num.intValue();
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ScreenSpill screenSpill2 = this;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(Integer.valueOf(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = -1;
                }
                Watch watch = new Watch(jUptimeMillis, iIntValue, ((Number) objM9749constructorimpl2).intValue(), z);
                this.watch = watch;
                return watch;
            }
        }
        return null;
    }

    public final void watchUserTaps$app_release(long until) {
        this.tapWatchUntil = Math.max(this.tapWatchUntil, until);
        Job job = this.tapWatch;
        if (job == null || !job.isActive()) {
            this.tapWatch = BuildersKt__Builders_commonKt.launch$default(this.spillScope, null, CoroutineStart.UNDISPATCHED, new ScreenSpill$watchUserTaps$1(this, null), 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x017d  */
    /* JADX WARN: Code duplicated, block: B:56:0x019e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0200  */
    /* JADX WARN: Code duplicated, block: B:75:0x020d  */
    /* JADX WARN: Code duplicated, block: B:76:0x020f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0213  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0227  */
    /* JADX WARN: Code duplicated, block: B:83:0x022b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0249 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x024a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0275  */
    /* JADX WARN: Code duplicated, block: B:94:0x027b  */
    /* JADX WARN: Code duplicated, block: B:96:0x027e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0213 -> B:49:0x0177). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x0222 -> B:80:0x0224). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x024a -> B:87:0x0251). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object takeSpill$app_release(com.wangzan101.mika.cap.phone.a11y.ScreenSpill.Watch r30, kotlin.coroutines.Continuation<? super com.wangzan101.mika.cap.phone.a11y.ScreenSpill.Spill> r31) {
        /*
            Method dump skipped, instruction units count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.ScreenSpill.takeSpill$app_release(com.wangzan101.mika.cap.phone.a11y.ScreenSpill$Watch, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lateSpill$app_release(Continuation<? super Spill> continuation) {
        ScreenSpill$lateSpill$1 screenSpill$lateSpill$1;
        Watch watch;
        if (continuation instanceof ScreenSpill$lateSpill$1) {
            screenSpill$lateSpill$1 = (ScreenSpill$lateSpill$1) continuation;
            if ((screenSpill$lateSpill$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$lateSpill$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$lateSpill$1 = new ScreenSpill$lateSpill$1(this, continuation);
            }
        } else {
            screenSpill$lateSpill$1 = new ScreenSpill$lateSpill$1(this, continuation);
        }
        Object obj = screenSpill$lateSpill$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$lateSpill$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Spill spill = this.pendingReport;
            if (spill != null) {
                this.pendingReport = null;
                return spill;
            }
            Watch watch2 = this.watch;
            if (watch2 == null) {
                return null;
            }
            screenSpill$lateSpill$1.L$0 = watch2;
            screenSpill$lateSpill$1.label = 1;
            Object objTakeSpill$app_release = takeSpill$app_release(watch2, screenSpill$lateSpill$1);
            if (objTakeSpill$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            watch = watch2;
            obj = objTakeSpill$app_release;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            watch = (Watch) screenSpill$lateSpill$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Spill spill2 = (Spill) obj;
        if (SystemClock.uptimeMillis() > watch.getSince() + AndroidScreen.SPILL_WINDOW_MS) {
            this.watch = null;
        }
        return spill2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object leavePopup$app_release(MainScreenSpill.Arrival arrival, String str, Continuation<? super Spill> continuation) {
        ScreenSpill$leavePopup$1 screenSpill$leavePopup$1;
        if (continuation instanceof ScreenSpill$leavePopup$1) {
            screenSpill$leavePopup$1 = (ScreenSpill$leavePopup$1) continuation;
            if ((screenSpill$leavePopup$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$leavePopup$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$leavePopup$1 = new ScreenSpill$leavePopup$1(this, continuation);
            }
        } else {
            screenSpill$leavePopup$1 = new ScreenSpill$leavePopup$1(this, continuation);
        }
        Object objNeedsUserWindow$app_release = screenSpill$leavePopup$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$leavePopup$1.label;
        if (i != 0) {
            if (i == 1) {
                str = (String) screenSpill$leavePopup$1.L$1;
                arrival = (MainScreenSpill.Arrival) screenSpill$leavePopup$1.L$0;
                ResultKt.throwOnFailure(objNeedsUserWindow$app_release);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objNeedsUserWindow$app_release);
            }
            return (Spill) objNeedsUserWindow$app_release;
        }
        ResultKt.throwOnFailure(objNeedsUserWindow$app_release);
        screenSpill$leavePopup$1.L$0 = arrival;
        screenSpill$leavePopup$1.L$1 = str;
        screenSpill$leavePopup$1.label = 1;
        objNeedsUserWindow$app_release = needsUserWindow$app_release(arrival, str, screenSpill$leavePopup$1);
        if (objNeedsUserWindow$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
            return null;
        }
        screenSpill$leavePopup$1.L$0 = null;
        screenSpill$leavePopup$1.L$1 = null;
        screenSpill$leavePopup$1.label = 2;
        objNeedsUserWindow$app_release = popup$app_release(arrival, str, screenSpill$leavePopup$1);
        if (objNeedsUserWindow$app_release == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (Spill) objNeedsUserWindow$app_release;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object needsUserWindow$app_release(MainScreenSpill.Arrival arrival, String str, Continuation<? super Boolean> continuation) {
        ScreenSpill$needsUserWindow$1 screenSpill$needsUserWindow$1;
        Object objM9749constructorimpl;
        DisplayMetrics displayMetrics;
        AccessibilityWindowInfo accessibilityWindowInfo;
        if (continuation instanceof ScreenSpill$needsUserWindow$1) {
            screenSpill$needsUserWindow$1 = (ScreenSpill$needsUserWindow$1) continuation;
            if ((screenSpill$needsUserWindow$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$needsUserWindow$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$needsUserWindow$1 = new ScreenSpill$needsUserWindow$1(this, continuation);
            }
        } else {
            screenSpill$needsUserWindow$1 = new ScreenSpill$needsUserWindow$1(this, continuation);
        }
        Object obj = screenSpill$needsUserWindow$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$needsUserWindow$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (isAuthenticatorUi$app_release(str)) {
                return Boxing.boxBoolean(true);
            }
            String topActivity = arrival.getTopActivity();
            ActivityInfo activityInfo = null;
            if (topActivity != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ScreenSpill screenSpill = this;
                    objM9749constructorimpl = Result.m9749constructorimpl(this.screen.getA11y().getPackageManager().getActivityInfo(new ComponentName(str, topActivity), 0));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                activityInfo = (ActivityInfo) (Result.m9755isFailureimpl(objM9749constructorimpl) ? null : objM9749constructorimpl);
            }
            if (activityInfo != null && (activityInfo.flags & 32) != 0) {
                return Boxing.boxBoolean(true);
            }
            displayMetrics = this.screen.getA11y().getResources().getDisplayMetrics();
            accessibilityWindowInfo = topWindowOf$app_release(str);
            if (accessibilityWindowInfo == null) {
                screenSpill$needsUserWindow$1.L$0 = str;
                screenSpill$needsUserWindow$1.L$1 = displayMetrics;
                screenSpill$needsUserWindow$1.label = 1;
                if (DelayKt.delay(300L, screenSpill$needsUserWindow$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Intrinsics.checkNotNull(displayMetrics);
                if (isNarrow$app_release(accessibilityWindowInfo, displayMetrics)) {
                    screenSpill$needsUserWindow$1.L$0 = str;
                    screenSpill$needsUserWindow$1.L$1 = displayMetrics;
                    screenSpill$needsUserWindow$1.label = 2;
                    if (DelayKt.delay(300L, screenSpill$needsUserWindow$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    accessibilityWindowInfo = topWindowOf$app_release(str);
                    if (accessibilityWindowInfo == null) {
                        return Boxing.boxBoolean(false);
                    }
                    Intrinsics.checkNotNull(displayMetrics);
                    if (isNarrow$app_release(accessibilityWindowInfo, displayMetrics)) {
                        return Boxing.boxBoolean(true);
                    }
                }
            }
            return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), displayMetrics.widthPixels, displayMetrics.heightPixels).getPasswordField());
        }
        if (i == 1) {
            displayMetrics = (DisplayMetrics) screenSpill$needsUserWindow$1.L$1;
            str = (String) screenSpill$needsUserWindow$1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            displayMetrics = (DisplayMetrics) screenSpill$needsUserWindow$1.L$1;
            str = (String) screenSpill$needsUserWindow$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        accessibilityWindowInfo = topWindowOf$app_release(str);
        if (accessibilityWindowInfo == null) {
            return Boxing.boxBoolean(false);
        }
        Intrinsics.checkNotNull(displayMetrics);
        if (isNarrow$app_release(accessibilityWindowInfo, displayMetrics)) {
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), displayMetrics.widthPixels, displayMetrics.heightPixels).getPasswordField());
        accessibilityWindowInfo = topWindowOf$app_release(str);
        if (accessibilityWindowInfo == null) {
            return Boxing.boxBoolean(false);
        }
        Intrinsics.checkNotNull(displayMetrics);
        if (isNarrow$app_release(accessibilityWindowInfo, displayMetrics)) {
            screenSpill$needsUserWindow$1.L$0 = str;
            screenSpill$needsUserWindow$1.L$1 = displayMetrics;
            screenSpill$needsUserWindow$1.label = 2;
            if (DelayKt.delay(300L, screenSpill$needsUserWindow$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            accessibilityWindowInfo = topWindowOf$app_release(str);
            if (accessibilityWindowInfo == null) {
                return Boxing.boxBoolean(false);
            }
            Intrinsics.checkNotNull(displayMetrics);
            if (isNarrow$app_release(accessibilityWindowInfo, displayMetrics)) {
                return Boxing.boxBoolean(true);
            }
        }
        return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), displayMetrics.widthPixels, displayMetrics.heightPixels).getPasswordField());
    }

    public final AccessibilityWindowInfo topWindowOf$app_release(String pkg) {
        Object string;
        Object next;
        CharSequence packageName;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(this.screen.getA11y().windowsOn(0)).iterator();
        do {
            string = null;
            if (it.hasNext()) {
                next = it.next();
                AccessibilityNodeInfo root = ((AccessibilityWindowInfo) next).getRoot();
                if (root != null && (packageName = root.getPackageName()) != null) {
                    string = packageName.toString();
                }
            }
            return (AccessibilityWindowInfo) string;
        } while (!Intrinsics.areEqual(string, pkg));
        string = next;
        return (AccessibilityWindowInfo) string;
    }

    public final boolean isAuthenticatorUi$app_release(String pkg) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenSpill screenSpill = this;
            AuthenticatorDescription[] authenticatorTypes = AccountManager.get(this.screen.getA11y()).getAuthenticatorTypes();
            Intrinsics.checkNotNullExpressionValue(authenticatorTypes, "getAuthenticatorTypes(...)");
            ArrayList arrayList = new ArrayList();
            for (AuthenticatorDescription authenticatorDescription : authenticatorTypes) {
                String str = authenticatorDescription.packageName;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(CollectionsKt.toSet(arrayList));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Set setEmptySet = SetsKt.emptySet();
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = setEmptySet;
        }
        Set<String> set = (Set) objM9749constructorimpl;
        if (!set.contains(pkg)) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(pkg);
        Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            ScreenSpill screenSpill2 = this;
            List<ResolveInfo> listQueryIntentActivities = this.screen.getA11y().getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            objM9749constructorimpl2 = Result.m9749constructorimpl(Boolean.valueOf(!listQueryIntentActivities.isEmpty()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
            objM9749constructorimpl2 = true;
        }
        return MainScreenSpill.INSTANCE.authenticatorUi(pkg, set, ((Boolean) objM9749constructorimpl2).booleanValue());
    }

    public final boolean isNarrow$app_release(AccessibilityWindowInfo window, DisplayMetrics metrics) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Rect rect = new Rect();
        window.getBoundsInScreen(rect);
        return ((float) rect.width()) < ((float) metrics.widthPixels) * 0.8f || ((float) rect.height()) < ((float) metrics.heightPixels) * 0.8f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object popup$app_release(MainScreenSpill.Arrival arrival, String str, Continuation<? super Spill> continuation) {
        ScreenSpill$popup$1 screenSpill$popup$1;
        String str2;
        String str3;
        int i;
        if (continuation instanceof ScreenSpill$popup$1) {
            screenSpill$popup$1 = (ScreenSpill$popup$1) continuation;
            if ((screenSpill$popup$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$popup$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$popup$1 = new ScreenSpill$popup$1(this, continuation);
            }
        } else {
            screenSpill$popup$1 = new ScreenSpill$popup$1(this, continuation);
        }
        Object obj = screenSpill$popup$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = screenSpill$popup$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String strAppLabel$app_release = this.screen.appLabel$app_release(str);
            int userId = arrival.getUserId();
            screenSpill$popup$1.L$0 = str;
            screenSpill$popup$1.L$1 = strAppLabel$app_release;
            screenSpill$popup$1.I$0 = 0;
            screenSpill$popup$1.label = 1;
            Object objInProfileOf$app_release = inProfileOf$app_release(str, userId, screenSpill$popup$1);
            if (objInProfileOf$app_release == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            str3 = strAppLabel$app_release;
            obj = objInProfileOf$app_release;
            i = 0;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = screenSpill$popup$1.I$0;
            String str4 = (String) screenSpill$popup$1.L$1;
            String str5 = (String) screenSpill$popup$1.L$0;
            ResultKt.throwOnFailure(obj);
            str3 = str4;
            str2 = str5;
        }
        return new Spill(new OpenedElsewhere(str2, str3, i != 0, (String) obj, false, false, false, true, 112, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0093 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object leaveForUser$app_release(MainScreenSpill.Arrival arrival, String str, Watch watch, Continuation<? super Spill> continuation) {
        ScreenSpill$leaveForUser$1 screenSpill$leaveForUser$1;
        boolean zIsSystemPackage$app_release;
        MainScreenSpill.Arrival arrival2;
        LaunchChoice launchChoice;
        Watch watch2;
        Object obj;
        String strAppLabel$app_release;
        List<ChoiceOption> options;
        ChoiceOption choiceOption;
        String str2 = str;
        if (continuation instanceof ScreenSpill$leaveForUser$1) {
            screenSpill$leaveForUser$1 = (ScreenSpill$leaveForUser$1) continuation;
            if ((screenSpill$leaveForUser$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$leaveForUser$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$leaveForUser$1 = new ScreenSpill$leaveForUser$1(this, continuation);
            }
        } else {
            screenSpill$leaveForUser$1 = new ScreenSpill$leaveForUser$1(this, continuation);
        }
        Object obj2 = screenSpill$leaveForUser$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$leaveForUser$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            zIsSystemPackage$app_release = this.screen.isSystemPackage$app_release(str2);
            if (zIsSystemPackage$app_release) {
                screenSpill$leaveForUser$1.L$0 = arrival;
                screenSpill$leaveForUser$1.L$1 = str2;
                screenSpill$leaveForUser$1.L$2 = watch;
                screenSpill$leaveForUser$1.Z$0 = zIsSystemPackage$app_release;
                screenSpill$leaveForUser$1.label = 1;
                Object objMainChooser$app_release = mainChooser$app_release(str2, screenSpill$leaveForUser$1);
                if (objMainChooser$app_release == coroutine_suspended) {
                    return coroutine_suspended;
                }
                watch2 = watch;
                obj = objMainChooser$app_release;
                arrival2 = arrival;
            } else {
                arrival2 = arrival;
                launchChoice = null;
                watch2 = watch;
            }
            if (MainScreenSpill.INSTANCE.handling(zIsSystemPackage$app_release, this.screen.getSystemPickers$app_release().contains(str2), launchChoice != null) != MainScreenSpill.Handling.LeaveForUser) {
                return null;
            }
            if (launchChoice != null || (options = launchChoice.getOptions()) == null || (choiceOption = (ChoiceOption) CollectionsKt.firstOrNull((List) options)) == null || (strAppLabel$app_release = choiceOption.getLabel()) == null) {
                strAppLabel$app_release = this.screen.appLabel$app_release(str2);
            }
            this._userPick.setValue(new AndroidScreen.UserPick(arrival2.getTaskId(), str2, strAppLabel$app_release, watch2.getTopBefore(), watch2.getAgentTopBefore(), arrival2.getAt()));
            return new Spill(new OpenedElsewhere(str2, strAppLabel$app_release, false, null, true, false, false, false, 232, null), launchChoice);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z = screenSpill$leaveForUser$1.Z$0;
        watch2 = (Watch) screenSpill$leaveForUser$1.L$2;
        String str3 = (String) screenSpill$leaveForUser$1.L$1;
        arrival2 = (MainScreenSpill.Arrival) screenSpill$leaveForUser$1.L$0;
        ResultKt.throwOnFailure(obj2);
        zIsSystemPackage$app_release = z;
        str2 = str3;
        obj = obj2;
        launchChoice = (LaunchChoice) obj;
        if (MainScreenSpill.INSTANCE.handling(zIsSystemPackage$app_release, this.screen.getSystemPickers$app_release().contains(str2), launchChoice != null) != MainScreenSpill.Handling.LeaveForUser) {
            return null;
        }
        if (launchChoice != null) {
            strAppLabel$app_release = this.screen.appLabel$app_release(str2);
        } else {
            strAppLabel$app_release = this.screen.appLabel$app_release(str2);
        }
        this._userPick.setValue(new AndroidScreen.UserPick(arrival2.getTaskId(), str2, strAppLabel$app_release, watch2.getTopBefore(), watch2.getAgentTopBefore(), arrival2.getAt()));
        return new Spill(new OpenedElsewhere(str2, strAppLabel$app_release, false, null, true, false, false, false, 232, null), launchChoice);
    }

    public static /* synthetic */ Object pullBack$app_release$default(ScreenSpill screenSpill, MainScreenSpill.Arrival arrival, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return screenSpill.pullBack$app_release(arrival, str, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0184  */
    /* JADX WARN: Code duplicated, block: B:55:0x0189  */
    /* JADX WARN: Code duplicated, block: B:57:0x019b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object pullBack$app_release(MainScreenSpill.Arrival arrival, String str, boolean z, Continuation<? super Spill> continuation) {
        ScreenSpill$pullBack$1 screenSpill$pullBack$1;
        Object objM9749constructorimpl;
        boolean z2;
        long jUptimeMillis;
        String str2;
        MainScreenSpill.Arrival arrival2;
        Object objM9749constructorimpl2;
        MainScreenSpill.Arrival arrival3;
        boolean z3;
        boolean z4;
        String str3;
        String str4;
        if (continuation instanceof ScreenSpill$pullBack$1) {
            screenSpill$pullBack$1 = (ScreenSpill$pullBack$1) continuation;
            if ((screenSpill$pullBack$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$pullBack$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$pullBack$1 = new ScreenSpill$pullBack$1(this, continuation);
            }
        } else {
            screenSpill$pullBack$1 = new ScreenSpill$pullBack$1(this, continuation);
        }
        Object objInProfileOf$app_release = screenSpill$pullBack$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$pullBack$1.label;
        if (i != 0) {
            if (i == 1) {
                long j = screenSpill$pullBack$1.J$0;
                boolean z5 = screenSpill$pullBack$1.Z$0;
                String str5 = (String) screenSpill$pullBack$1.L$1;
                MainScreenSpill.Arrival arrival4 = (MainScreenSpill.Arrival) screenSpill$pullBack$1.L$0;
                ResultKt.throwOnFailure(objInProfileOf$app_release);
                z2 = z5;
                arrival2 = arrival4;
                jUptimeMillis = j;
                str2 = str5;
            } else {
                if (i == 2) {
                    z3 = screenSpill$pullBack$1.Z$0;
                    String str6 = (String) screenSpill$pullBack$1.L$1;
                    arrival3 = (MainScreenSpill.Arrival) screenSpill$pullBack$1.L$0;
                    ResultKt.throwOnFailure(objInProfileOf$app_release);
                    screenSpill$pullBack$1 = screenSpill$pullBack$1;
                    str2 = str6;
                    if (this.screen.isSystemPackage$app_release(str2)) {
                        z4 = z3;
                        str3 = str2;
                        str4 = null;
                    } else {
                        int userId = arrival3.getUserId();
                        screenSpill$pullBack$1.L$0 = str2;
                        screenSpill$pullBack$1.L$1 = null;
                        screenSpill$pullBack$1.Z$0 = z3;
                        screenSpill$pullBack$1.label = 3;
                        objInProfileOf$app_release = inProfileOf$app_release(str2, userId, screenSpill$pullBack$1);
                        if (objInProfileOf$app_release == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return new Spill(new OpenedElsewhere(str3, this.screen.appLabel$app_release(str3), true, str4, false, false, z4, false, 176, null), null);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3 = screenSpill$pullBack$1.Z$0;
                str2 = (String) screenSpill$pullBack$1.L$0;
                ResultKt.throwOnFailure(objInProfileOf$app_release);
            }
            str4 = (String) objInProfileOf$app_release;
            z4 = z3;
            str3 = str2;
            return new Spill(new OpenedElsewhere(str3, this.screen.appLabel$app_release(str3), true, str4, false, false, z4, false, 176, null), null);
        }
        ResultKt.throwOnFailure(objInProfileOf$app_release);
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenSpill screenSpill = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(this.screen.getShell().moveTask(arrival.getTaskId(), this.screen.getDisplayId$app_release())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = boolBoxBoolean;
        }
        if (!((Boolean) objM9749constructorimpl).booleanValue()) {
            Log.w(AndroidScreen.TAG, "could not move task " + arrival.getTaskId() + " (" + str + ") from the main screen");
            return null;
        }
        this.adopted.add(Boxing.boxInt(arrival.getTaskId()));
        if (this.screen.getCheckOtherTasks()) {
            this.screen.getReserve$app_release().invoke(str);
        }
        z2 = z;
        jUptimeMillis = SystemClock.uptimeMillis() + 5000;
        str2 = str;
        arrival2 = arrival;
        do {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ScreenSpill screenSpill2 = this;
                objM9749constructorimpl2 = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().topTaskId(this.screen.getDisplayId$app_release())));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Integer numBoxInt = Boxing.boxInt(-1);
            if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                objM9749constructorimpl2 = numBoxInt;
            }
            if (((Number) objM9749constructorimpl2).intValue() == arrival2.getTaskId() || SystemClock.uptimeMillis() >= jUptimeMillis) {
                AndroidScreen androidScreen = this.screen;
                screenSpill$pullBack$1.L$0 = arrival2;
                screenSpill$pullBack$1.L$1 = str2;
                screenSpill$pullBack$1.Z$0 = z2;
                screenSpill$pullBack$1.label = 2;
                if (androidScreen.waitStable(2000L, screenSpill$pullBack$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                arrival3 = arrival2;
                z3 = z2;
                if (this.screen.isSystemPackage$app_release(str2)) {
                    z4 = z3;
                    str3 = str2;
                    str4 = null;
                } else {
                    int userId2 = arrival3.getUserId();
                    screenSpill$pullBack$1.L$0 = str2;
                    screenSpill$pullBack$1.L$1 = null;
                    screenSpill$pullBack$1.Z$0 = z3;
                    screenSpill$pullBack$1.label = 3;
                    objInProfileOf$app_release = inProfileOf$app_release(str2, userId2, screenSpill$pullBack$1);
                    if (objInProfileOf$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = (String) objInProfileOf$app_release;
                    z4 = z3;
                    str3 = str2;
                }
                return new Spill(new OpenedElsewhere(str3, this.screen.appLabel$app_release(str3), true, str4, false, false, z4, false, 176, null), null);
            }
            screenSpill$pullBack$1.L$0 = arrival2;
            screenSpill$pullBack$1.L$1 = str2;
            screenSpill$pullBack$1.Z$0 = z2;
            screenSpill$pullBack$1.J$0 = jUptimeMillis;
            screenSpill$pullBack$1.label = 1;
        } while (DelayKt.delay(100L, screenSpill$pullBack$1) != coroutine_suspended);
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mainChooser$app_release(String str, Continuation<? super LaunchChoice> continuation) {
        ScreenSpill$mainChooser$1 screenSpill$mainChooser$1;
        Object next;
        String str2;
        List<UiElement> list;
        AccessibilityNodeInfo root;
        CharSequence packageName;
        List<ChoiceOption> listOptions;
        if (continuation instanceof ScreenSpill$mainChooser$1) {
            screenSpill$mainChooser$1 = (ScreenSpill$mainChooser$1) continuation;
            if ((screenSpill$mainChooser$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$mainChooser$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$mainChooser$1 = new ScreenSpill$mainChooser$1(this, continuation);
            }
        } else {
            screenSpill$mainChooser$1 = new ScreenSpill$mainChooser$1(this, continuation);
        }
        Object obj = screenSpill$mainChooser$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$mainChooser$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator<T> it = ScreenReader.INSTANCE.contentWindows(this.screen.getA11y().windowsOn(0)).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                root = ((AccessibilityWindowInfo) next).getRoot();
            } while (!Intrinsics.areEqual((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString(), str));
            AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) next;
            if (accessibilityWindowInfo == null) {
                return null;
            }
            List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(accessibilityWindowInfo), this.screen.getDisplay$app_release().getWidth(), this.screen.getDisplay$app_release().getHeight()).getEntries();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            Iterator<T> it2 = entries.iterator();
            while (it2.hasNext()) {
                arrayList.add(((NodeEntry) it2.next()).getElement());
            }
            ArrayList arrayList2 = arrayList;
            AndroidScreen androidScreen = this.screen;
            screenSpill$mainChooser$1.L$0 = str;
            screenSpill$mainChooser$1.L$1 = arrayList2;
            screenSpill$mainChooser$1.label = 1;
            Object objOtherProfiles = androidScreen.otherProfiles(screenSpill$mainChooser$1);
            if (objOtherProfiles == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            list = arrayList2;
            obj = objOtherProfiles;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) screenSpill$mainChooser$1.L$1;
            str2 = (String) screenSpill$mainChooser$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            String str3 = (String) entry.getKey();
            List<String> list2 = (List) entry.getValue();
            String strAppLabel$app_release = this.screen.appLabel$app_release(str3);
            if (strAppLabel$app_release != null && (listOptions = LaunchChooser.INSTANCE.options(strAppLabel$app_release, list, list2)) != null) {
                return new LaunchChoice(str2, listOptions);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenSpill$awaitUserPick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScreenSpill.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/cap/phone/a11y/AndroidScreen$PickResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill$awaitUserPick$2", f = "ScreenSpill.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 4, 4, 4, 5, 6, 6, 6, 6}, l = {269, NavAnim.MS, NavAnim.MS, 283, 290, 292, 297}, m = "invokeSuspend", n = {"$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "opened", "pkg", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "opened", "pkg", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "top", "pkg", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "gone", "deadline"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "I$0", "L$0", "L$0", "L$1", "J$0", "J$1"})
    static final class C09652 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AndroidScreen.PickResult>, Object> {
        int I$0;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C09652(Continuation<? super C09652> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C09652 c09652 = ScreenSpill.this.new C09652(continuation);
            c09652.L$0 = obj;
            return c09652;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AndroidScreen.PickResult> continuation) {
            return ((C09652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:104:0x0270 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:108:0x0285 A[Catch: all -> 0x0087, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:115:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:118:0x02c4 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:132:0x032a  */
        /* JADX WARN: Code duplicated, block: B:135:0x032f A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:143:0x0362  */
        /* JADX WARN: Code duplicated, block: B:146:0x0379 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:150:0x03ab A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:173:0x01f0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:174:0x03c2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:180:0x01d5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:182:0x01b9 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:184:0x0113 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:43:0x00de A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0168  */
        /* JADX WARN: Code duplicated, block: B:67:0x016d A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x0174  */
        /* JADX WARN: Code duplicated, block: B:70:0x0177 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x01a7  */
        /* JADX WARN: Code duplicated, block: B:74:0x01a9 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:77:0x01bf A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:82:0x01db A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:86:0x020b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:89:0x0214 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x0228 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:92:0x0229  */
        /* JADX WARN: Code duplicated, block: B:95:0x0232  */
        /* JADX WARN: Code duplicated, block: B:96:0x0234 A[Catch: all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:7:0x0021, B:57:0x013e, B:62:0x0162, B:65:0x0169, B:67:0x016d, B:70:0x0177, B:71:0x017b, B:80:0x01d7, B:82:0x01db, B:84:0x01f0, B:87:0x020c, B:89:0x0214, B:93:0x022a, B:96:0x0234, B:99:0x024d, B:102:0x025e, B:104:0x0270, B:105:0x0274, B:108:0x0285, B:113:0x02b1, B:116:0x02bc, B:118:0x02c4, B:120:0x02ca, B:122:0x02da, B:125:0x0304, B:130:0x0324, B:133:0x032b, B:135:0x032f, B:136:0x0333, B:141:0x0358, B:144:0x0363, B:147:0x037a, B:140:0x034e, B:129:0x031a, B:148:0x03a3, B:150:0x03ab, B:153:0x03c2, B:112:0x02a7, B:74:0x01a9, B:75:0x01b9, B:77:0x01bf, B:61:0x0158, B:10:0x002c, B:13:0x003e, B:16:0x0049, B:19:0x005c, B:22:0x0071, B:25:0x0081, B:33:0x00a1, B:38:0x00c9, B:41:0x00d4, B:43:0x00de, B:48:0x0100, B:47:0x00f7, B:51:0x0113, B:56:0x0139, B:55:0x0130, B:37:0x00bf, B:44:0x00e0, B:109:0x0287, B:58:0x0140, B:126:0x0306, B:137:0x0336, B:34:0x00a3, B:52:0x0119), top: B:164:0x000a, inners: #0, #1, #2, #4, #5, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x024c A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AndroidScreen.UserPick value;
            CoroutineScope coroutineScope;
            Object objM9749constructorimpl;
            Integer numBoxInt;
            long j;
            long j2;
            CoroutineScope coroutineScope2;
            String packageName;
            MainScreenSpill.Arrival arrivalPicked;
            Object objNeedsUser$app_release;
            String str;
            Object objNeedsUserWindow$app_release;
            ScreenSpill screenSpill;
            Object objPullBack$app_release$default;
            int iIntValue;
            String str2;
            Object objInProfileOf$app_release;
            String strAppLabel$app_release;
            AndroidScreen.PickResult.Settled settled;
            AndroidScreen.UserPick userPick;
            Object objM9749constructorimpl2;
            String packageName2;
            Object objM9749constructorimpl3;
            Integer numBoxInt2;
            Object objM9749constructorimpl4;
            Bundle bundle;
            List<MainScreenSpill.Arrival> listEmptyList;
            Iterator<T> it;
            Long lBoxLong;
            Long lBoxLong2;
            Long l;
            Object objM9749constructorimpl5;
            Integer numBoxInt3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                        value = ScreenSpill.this.get_userPick$app_release().getValue();
                        if (value == null) {
                            return null;
                        }
                        coroutineScope = coroutineScope3;
                        do {
                            ScreenSpill screenSpill2 = ScreenSpill.this;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(screenSpill2.screen.getShell().displayOfTask(value.getTaskId())));
                                break;
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                            }
                            numBoxInt = Boxing.boxInt(-1);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = numBoxInt;
                            }
                            if (((Number) objM9749constructorimpl).intValue() == 0) {
                                ScreenSpill screenSpill3 = ScreenSpill.this;
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    Result.m9749constructorimpl(Boxing.boxInt(screenSpill3.screen.getShell().watchMainScreen(6000)));
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th2));
                                }
                                this.L$0 = coroutineScope;
                                this.L$1 = value;
                                this.label = 1;
                                break;
                            } else {
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                ScreenSpill screenSpill4 = ScreenSpill.this;
                                try {
                                    Result.Companion companion5 = Result.INSTANCE;
                                    Result.m9749constructorimpl(Boxing.boxInt(screenSpill4.screen.getShell().watchMainScreen(6000)));
                                    break;
                                } catch (Throwable th3) {
                                    Result.Companion companion6 = Result.INSTANCE;
                                    Result.m9749constructorimpl(ResultKt.createFailure(th3));
                                }
                                j = 3000 + jUptimeMillis;
                                j2 = jUptimeMillis;
                                coroutineScope2 = coroutineScope;
                                do {
                                    ScreenSpill screenSpill5 = ScreenSpill.this;
                                    try {
                                        Result.Companion companion7 = Result.INSTANCE;
                                        objM9749constructorimpl4 = Result.m9749constructorimpl(screenSpill5.screen.getShell().mainArrivals(value.getSince()));
                                    } catch (Throwable th4) {
                                        Result.Companion companion8 = Result.INSTANCE;
                                        objM9749constructorimpl4 = Result.m9749constructorimpl(ResultKt.createFailure(th4));
                                    }
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                        objM9749constructorimpl4 = null;
                                    }
                                    bundle = (Bundle) objM9749constructorimpl4;
                                    if (bundle != null) {
                                        listEmptyList = ScreenSpill.this.parseArrivals$app_release(bundle);
                                    } else {
                                        listEmptyList = null;
                                    }
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    arrivalPicked = MainScreenSpill.INSTANCE.picked(listEmptyList, value.getTaskId(), j2, 1000L, 3000L, value.getTopBefore(), ScreenSpill.this.getNotSpills$app_release(), ScreenSpill.this.getHomeApps$app_release());
                                    it = listEmptyList.iterator();
                                    if (it.hasNext()) {
                                        lBoxLong = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                        while (it.hasNext()) {
                                            lBoxLong2 = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                            if (lBoxLong.compareTo(lBoxLong2) < 0) {
                                                lBoxLong = lBoxLong2;
                                            }
                                        }
                                    } else {
                                        lBoxLong = null;
                                    }
                                    l = lBoxLong;
                                    if (l != null) {
                                        ScreenSpill screenSpill6 = ScreenSpill.this;
                                        screenSpill6.setConsumed$app_release(Math.max(screenSpill6.getConsumed(), l.longValue()));
                                    }
                                    if (arrivalPicked != null) {
                                        packageName = arrivalPicked.getPackageName();
                                        Intrinsics.checkNotNull(packageName);
                                        this.L$0 = value;
                                        this.L$1 = arrivalPicked;
                                        this.L$2 = packageName;
                                        this.label = 2;
                                        objNeedsUser$app_release = ScreenSpill.this.needsUser$app_release(packageName, this);
                                        if (objNeedsUser$app_release == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        if (!((Boolean) objNeedsUser$app_release).booleanValue()) {
                                            this.L$0 = value;
                                            this.L$1 = arrivalPicked;
                                            this.L$2 = packageName;
                                            this.label = 3;
                                            objNeedsUserWindow$app_release = ScreenSpill.this.needsUserWindow$app_release(arrivalPicked, packageName, this);
                                            if (objNeedsUserWindow$app_release == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str = packageName;
                                            if (((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
                                                screenSpill = ScreenSpill.this;
                                                this.L$0 = screenSpill;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 4;
                                                objPullBack$app_release$default = ScreenSpill.pullBack$app_release$default(screenSpill, arrivalPicked, str, false, this, 4, null);
                                                if (objPullBack$app_release$default == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                                                settled = AndroidScreen.PickResult.Settled.INSTANCE;
                                                ScreenSpill.this.get_userPick$app_release().setValue(null);
                                                return settled;
                                            }
                                            packageName = str;
                                        }
                                        int taskId = arrivalPicked.getTaskId();
                                        strAppLabel$app_release = ScreenSpill.this.screen.appLabel$app_release(packageName);
                                        if (strAppLabel$app_release == null) {
                                            strAppLabel$app_release = value.getApp();
                                        }
                                        AndroidScreen.PickResult.NeedsUser needsUser = new AndroidScreen.PickResult.NeedsUser(taskId, packageName, strAppLabel$app_release, arrivalPicked.getUserId());
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return needsUser;
                                    }
                                    ScreenSpill screenSpill7 = ScreenSpill.this;
                                    try {
                                        Result.Companion companion9 = Result.INSTANCE;
                                        objM9749constructorimpl5 = Result.m9749constructorimpl(Boxing.boxInt(screenSpill7.screen.getShell().topTaskId(screenSpill7.screen.getDisplayId$app_release())));
                                    } catch (Throwable th5) {
                                        Result.Companion companion10 = Result.INSTANCE;
                                        objM9749constructorimpl5 = Result.m9749constructorimpl(ResultKt.createFailure(th5));
                                    }
                                    numBoxInt3 = Boxing.boxInt(-1);
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                                        objM9749constructorimpl5 = numBoxInt3;
                                    }
                                    iIntValue = ((Number) objM9749constructorimpl5).intValue();
                                    if (iIntValue < 0 && iIntValue != value.getAgentTop() && !ScreenSpill.this.getAdopted$app_release().contains(Boxing.boxInt(iIntValue))) {
                                        ScreenSpill.this.getAdopted$app_release().add(Boxing.boxInt(iIntValue));
                                        this.L$0 = coroutineScope2;
                                        this.L$1 = value;
                                        this.I$0 = iIntValue;
                                        this.label = 5;
                                        if (ScreenSpill.this.screen.waitStable(2000L, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        userPick = value;
                                        int i = iIntValue;
                                        ScreenSpill screenSpill8 = ScreenSpill.this;
                                        try {
                                            Result.Companion companion11 = Result.INSTANCE;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl(screenSpill8.screen.getShell().packageOfTask(i));
                                            break;
                                        } catch (Throwable th6) {
                                            Result.Companion companion12 = Result.INSTANCE;
                                            objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th6));
                                        }
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                                            objM9749constructorimpl2 = null;
                                        }
                                        packageName2 = (String) objM9749constructorimpl2;
                                        if (packageName2 == null) {
                                            packageName2 = userPick.getPackageName();
                                        }
                                        str2 = packageName2;
                                        ScreenSpill screenSpill9 = ScreenSpill.this;
                                        try {
                                            Result.Companion companion13 = Result.INSTANCE;
                                            objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxInt(screenSpill9.screen.getShell().userOfTask(i)));
                                            break;
                                        } catch (Throwable th7) {
                                            Result.Companion companion14 = Result.INSTANCE;
                                            objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th7));
                                        }
                                        numBoxInt2 = Boxing.boxInt(-1);
                                        if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                                            objM9749constructorimpl3 = numBoxInt2;
                                        }
                                        this.L$0 = str2;
                                        this.L$1 = null;
                                        this.label = 6;
                                        objInProfileOf$app_release = screenSpill9.inProfileOf$app_release(str2, ((Number) objM9749constructorimpl3).intValue(), this);
                                        if (objInProfileOf$app_release == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(str2, ScreenSpill.this.screen.appLabel$app_release(str2), true, (String) objInProfileOf$app_release, false, false, false, false, 240, null), null));
                                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return settled;
                                    }
                                    if (SystemClock.uptimeMillis() >= j) {
                                        ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, true, false, false, 200, null), null));
                                        AndroidScreen.PickResult.Settled settled2 = AndroidScreen.PickResult.Settled.INSTANCE;
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return settled2;
                                    }
                                    this.L$0 = coroutineScope2;
                                    this.L$1 = value;
                                    this.J$0 = j2;
                                    this.J$1 = j;
                                    this.label = 7;
                                    break;
                                    break;
                                } while (DelayKt.delay(100L, this) != coroutine_suspended);
                                return coroutine_suspended;
                            }
                            ScreenSpill.this.get_userPick$app_release().setValue(null);
                            throw th;
                        } while (DelayKt.delay(300L, this) != coroutine_suspended);
                        return coroutine_suspended;
                    case 1:
                        AndroidScreen.UserPick userPick2 = (AndroidScreen.UserPick) this.L$1;
                        CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineScope = coroutineScope4;
                        value = userPick2;
                        do {
                            ScreenSpill screenSpill10 = ScreenSpill.this;
                            Result.Companion companion15 = Result.INSTANCE;
                            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(screenSpill10.screen.getShell().displayOfTask(value.getTaskId())));
                            numBoxInt = Boxing.boxInt(-1);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                                objM9749constructorimpl = numBoxInt;
                            }
                            if (((Number) objM9749constructorimpl).intValue() == 0) {
                                ScreenSpill screenSpill11 = ScreenSpill.this;
                                Result.Companion companion16 = Result.INSTANCE;
                                Result.m9749constructorimpl(Boxing.boxInt(screenSpill11.screen.getShell().watchMainScreen(6000)));
                                this.L$0 = coroutineScope;
                                this.L$1 = value;
                                this.label = 1;
                            } else {
                                long jUptimeMillis2 = SystemClock.uptimeMillis();
                                ScreenSpill screenSpill12 = ScreenSpill.this;
                                Result.Companion companion17 = Result.INSTANCE;
                                Result.m9749constructorimpl(Boxing.boxInt(screenSpill12.screen.getShell().watchMainScreen(6000)));
                                j = 3000 + jUptimeMillis2;
                                j2 = jUptimeMillis2;
                                coroutineScope2 = coroutineScope;
                                do {
                                    ScreenSpill screenSpill13 = ScreenSpill.this;
                                    Result.Companion companion18 = Result.INSTANCE;
                                    objM9749constructorimpl4 = Result.m9749constructorimpl(screenSpill13.screen.getShell().mainArrivals(value.getSince()));
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                        objM9749constructorimpl4 = null;
                                    }
                                    bundle = (Bundle) objM9749constructorimpl4;
                                    if (bundle != null) {
                                        listEmptyList = ScreenSpill.this.parseArrivals$app_release(bundle);
                                    } else {
                                        listEmptyList = null;
                                    }
                                    if (listEmptyList == null) {
                                        listEmptyList = CollectionsKt.emptyList();
                                    }
                                    arrivalPicked = MainScreenSpill.INSTANCE.picked(listEmptyList, value.getTaskId(), j2, 1000L, 3000L, value.getTopBefore(), ScreenSpill.this.getNotSpills$app_release(), ScreenSpill.this.getHomeApps$app_release());
                                    it = listEmptyList.iterator();
                                    if (it.hasNext()) {
                                        lBoxLong = null;
                                    } else {
                                        lBoxLong = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                        while (it.hasNext()) {
                                            lBoxLong2 = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                            if (lBoxLong.compareTo(lBoxLong2) < 0) {
                                                lBoxLong = lBoxLong2;
                                            }
                                        }
                                    }
                                    l = lBoxLong;
                                    if (l != null) {
                                        ScreenSpill screenSpill14 = ScreenSpill.this;
                                        screenSpill14.setConsumed$app_release(Math.max(screenSpill14.getConsumed(), l.longValue()));
                                    }
                                    if (arrivalPicked != null) {
                                        packageName = arrivalPicked.getPackageName();
                                        Intrinsics.checkNotNull(packageName);
                                        this.L$0 = value;
                                        this.L$1 = arrivalPicked;
                                        this.L$2 = packageName;
                                        this.label = 2;
                                        objNeedsUser$app_release = ScreenSpill.this.needsUser$app_release(packageName, this);
                                        if (objNeedsUser$app_release == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        if (!((Boolean) objNeedsUser$app_release).booleanValue()) {
                                            this.L$0 = value;
                                            this.L$1 = arrivalPicked;
                                            this.L$2 = packageName;
                                            this.label = 3;
                                            objNeedsUserWindow$app_release = ScreenSpill.this.needsUserWindow$app_release(arrivalPicked, packageName, this);
                                            if (objNeedsUserWindow$app_release == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            str = packageName;
                                            if (((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
                                                screenSpill = ScreenSpill.this;
                                                this.L$0 = screenSpill;
                                                this.L$1 = null;
                                                this.L$2 = null;
                                                this.label = 4;
                                                objPullBack$app_release$default = ScreenSpill.pullBack$app_release$default(screenSpill, arrivalPicked, str, false, this, 4, null);
                                                if (objPullBack$app_release$default == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                                                settled = AndroidScreen.PickResult.Settled.INSTANCE;
                                                ScreenSpill.this.get_userPick$app_release().setValue(null);
                                                return settled;
                                            }
                                            packageName = str;
                                        }
                                        int taskId2 = arrivalPicked.getTaskId();
                                        strAppLabel$app_release = ScreenSpill.this.screen.appLabel$app_release(packageName);
                                        if (strAppLabel$app_release == null) {
                                            strAppLabel$app_release = value.getApp();
                                        }
                                        AndroidScreen.PickResult.NeedsUser needsUser2 = new AndroidScreen.PickResult.NeedsUser(taskId2, packageName, strAppLabel$app_release, arrivalPicked.getUserId());
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return needsUser2;
                                    }
                                    ScreenSpill screenSpill15 = ScreenSpill.this;
                                    Result.Companion companion19 = Result.INSTANCE;
                                    objM9749constructorimpl5 = Result.m9749constructorimpl(Boxing.boxInt(screenSpill15.screen.getShell().topTaskId(screenSpill15.screen.getDisplayId$app_release())));
                                    numBoxInt3 = Boxing.boxInt(-1);
                                    if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                                        objM9749constructorimpl5 = numBoxInt3;
                                    }
                                    iIntValue = ((Number) objM9749constructorimpl5).intValue();
                                    if (iIntValue < 0) {
                                    }
                                    if (SystemClock.uptimeMillis() >= j) {
                                        ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, true, false, false, 200, null), null));
                                        AndroidScreen.PickResult.Settled settled3 = AndroidScreen.PickResult.Settled.INSTANCE;
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return settled3;
                                    }
                                    this.L$0 = coroutineScope2;
                                    this.L$1 = value;
                                    this.J$0 = j2;
                                    this.J$1 = j;
                                    this.label = 7;
                                    break;
                                } while (DelayKt.delay(100L, this) != coroutine_suspended);
                                return coroutine_suspended;
                            }
                            ScreenSpill.this.get_userPick$app_release().setValue(null);
                            throw th;
                        } while (DelayKt.delay(300L, this) != coroutine_suspended);
                        return coroutine_suspended;
                    case 2:
                        packageName = (String) this.L$2;
                        MainScreenSpill.Arrival arrival = (MainScreenSpill.Arrival) this.L$1;
                        value = (AndroidScreen.UserPick) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        arrivalPicked = arrival;
                        objNeedsUser$app_release = obj;
                        if (!((Boolean) objNeedsUser$app_release).booleanValue()) {
                            this.L$0 = value;
                            this.L$1 = arrivalPicked;
                            this.L$2 = packageName;
                            this.label = 3;
                            objNeedsUserWindow$app_release = ScreenSpill.this.needsUserWindow$app_release(arrivalPicked, packageName, this);
                            if (objNeedsUserWindow$app_release == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str = packageName;
                            if (((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
                                screenSpill = ScreenSpill.this;
                                this.L$0 = screenSpill;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 4;
                                objPullBack$app_release$default = ScreenSpill.pullBack$app_release$default(screenSpill, arrivalPicked, str, false, this, 4, null);
                                if (objPullBack$app_release$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                                settled = AndroidScreen.PickResult.Settled.INSTANCE;
                                ScreenSpill.this.get_userPick$app_release().setValue(null);
                                return settled;
                            }
                            packageName = str;
                        }
                        int taskId3 = arrivalPicked.getTaskId();
                        strAppLabel$app_release = ScreenSpill.this.screen.appLabel$app_release(packageName);
                        if (strAppLabel$app_release == null) {
                            strAppLabel$app_release = value.getApp();
                        }
                        AndroidScreen.PickResult.NeedsUser needsUser3 = new AndroidScreen.PickResult.NeedsUser(taskId3, packageName, strAppLabel$app_release, arrivalPicked.getUserId());
                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                        return needsUser3;
                    case 3:
                        String str3 = (String) this.L$2;
                        MainScreenSpill.Arrival arrival2 = (MainScreenSpill.Arrival) this.L$1;
                        value = (AndroidScreen.UserPick) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str = str3;
                        arrivalPicked = arrival2;
                        objNeedsUserWindow$app_release = obj;
                        if (((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
                            packageName = str;
                            int taskId4 = arrivalPicked.getTaskId();
                            strAppLabel$app_release = ScreenSpill.this.screen.appLabel$app_release(packageName);
                            if (strAppLabel$app_release == null) {
                                strAppLabel$app_release = value.getApp();
                            }
                            AndroidScreen.PickResult.NeedsUser needsUser4 = new AndroidScreen.PickResult.NeedsUser(taskId4, packageName, strAppLabel$app_release, arrivalPicked.getUserId());
                            ScreenSpill.this.get_userPick$app_release().setValue(null);
                            return needsUser4;
                        }
                        screenSpill = ScreenSpill.this;
                        this.L$0 = screenSpill;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        objPullBack$app_release$default = ScreenSpill.pullBack$app_release$default(screenSpill, arrivalPicked, str, false, this, 4, null);
                        if (objPullBack$app_release$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                        return settled;
                    case 4:
                        screenSpill = (ScreenSpill) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objPullBack$app_release$default = obj;
                        screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                        return settled;
                    case 5:
                        iIntValue = this.I$0;
                        value = (AndroidScreen.UserPick) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        userPick = value;
                        int i2 = iIntValue;
                        ScreenSpill screenSpill16 = ScreenSpill.this;
                        Result.Companion companion110 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(screenSpill16.screen.getShell().packageOfTask(i2));
                        if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                            objM9749constructorimpl2 = null;
                        }
                        packageName2 = (String) objM9749constructorimpl2;
                        if (packageName2 == null) {
                            packageName2 = userPick.getPackageName();
                        }
                        str2 = packageName2;
                        ScreenSpill screenSpill17 = ScreenSpill.this;
                        Result.Companion companion111 = Result.INSTANCE;
                        objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxInt(screenSpill17.screen.getShell().userOfTask(i2)));
                        numBoxInt2 = Boxing.boxInt(-1);
                        if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                            objM9749constructorimpl3 = numBoxInt2;
                        }
                        this.L$0 = str2;
                        this.L$1 = null;
                        this.label = 6;
                        objInProfileOf$app_release = screenSpill17.inProfileOf$app_release(str2, ((Number) objM9749constructorimpl3).intValue(), this);
                        if (objInProfileOf$app_release == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(str2, ScreenSpill.this.screen.appLabel$app_release(str2), true, (String) objInProfileOf$app_release, false, false, false, false, 240, null), null));
                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                        return settled;
                    case 6:
                        String str4 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str2 = str4;
                        objInProfileOf$app_release = obj;
                        ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(str2, ScreenSpill.this.screen.appLabel$app_release(str2), true, (String) objInProfileOf$app_release, false, false, false, false, 240, null), null));
                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                        return settled;
                    case 7:
                        long j3 = this.J$1;
                        j2 = this.J$0;
                        AndroidScreen.UserPick userPick3 = (AndroidScreen.UserPick) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        j = j3;
                        value = userPick3;
                        do {
                            ScreenSpill screenSpill18 = ScreenSpill.this;
                            Result.Companion companion112 = Result.INSTANCE;
                            objM9749constructorimpl4 = Result.m9749constructorimpl(screenSpill18.screen.getShell().mainArrivals(value.getSince()));
                            if (Result.m9755isFailureimpl(objM9749constructorimpl4)) {
                                objM9749constructorimpl4 = null;
                            }
                            bundle = (Bundle) objM9749constructorimpl4;
                            if (bundle != null) {
                                listEmptyList = ScreenSpill.this.parseArrivals$app_release(bundle);
                            } else {
                                listEmptyList = null;
                            }
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            arrivalPicked = MainScreenSpill.INSTANCE.picked(listEmptyList, value.getTaskId(), j2, 1000L, 3000L, value.getTopBefore(), ScreenSpill.this.getNotSpills$app_release(), ScreenSpill.this.getHomeApps$app_release());
                            it = listEmptyList.iterator();
                            if (it.hasNext()) {
                                lBoxLong = null;
                            } else {
                                lBoxLong = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                while (it.hasNext()) {
                                    lBoxLong2 = Boxing.boxLong(((MainScreenSpill.Arrival) it.next()).getAt());
                                    if (lBoxLong.compareTo(lBoxLong2) < 0) {
                                        lBoxLong = lBoxLong2;
                                    }
                                }
                            }
                            l = lBoxLong;
                            if (l != null) {
                                ScreenSpill screenSpill19 = ScreenSpill.this;
                                screenSpill19.setConsumed$app_release(Math.max(screenSpill19.getConsumed(), l.longValue()));
                            }
                            if (arrivalPicked != null) {
                                packageName = arrivalPicked.getPackageName();
                                Intrinsics.checkNotNull(packageName);
                                this.L$0 = value;
                                this.L$1 = arrivalPicked;
                                this.L$2 = packageName;
                                this.label = 2;
                                objNeedsUser$app_release = ScreenSpill.this.needsUser$app_release(packageName, this);
                                if (objNeedsUser$app_release == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                if (!((Boolean) objNeedsUser$app_release).booleanValue()) {
                                    this.L$0 = value;
                                    this.L$1 = arrivalPicked;
                                    this.L$2 = packageName;
                                    this.label = 3;
                                    objNeedsUserWindow$app_release = ScreenSpill.this.needsUserWindow$app_release(arrivalPicked, packageName, this);
                                    if (objNeedsUserWindow$app_release == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    str = packageName;
                                    if (((Boolean) objNeedsUserWindow$app_release).booleanValue()) {
                                        screenSpill = ScreenSpill.this;
                                        this.L$0 = screenSpill;
                                        this.L$1 = null;
                                        this.L$2 = null;
                                        this.label = 4;
                                        objPullBack$app_release$default = ScreenSpill.pullBack$app_release$default(screenSpill, arrivalPicked, str, false, this, 4, null);
                                        if (objPullBack$app_release$default == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        screenSpill.setPendingReport$app_release((Spill) objPullBack$app_release$default);
                                        settled = AndroidScreen.PickResult.Settled.INSTANCE;
                                        ScreenSpill.this.get_userPick$app_release().setValue(null);
                                        return settled;
                                    }
                                    packageName = str;
                                }
                                int taskId5 = arrivalPicked.getTaskId();
                                strAppLabel$app_release = ScreenSpill.this.screen.appLabel$app_release(packageName);
                                if (strAppLabel$app_release == null) {
                                    strAppLabel$app_release = value.getApp();
                                }
                                AndroidScreen.PickResult.NeedsUser needsUser5 = new AndroidScreen.PickResult.NeedsUser(taskId5, packageName, strAppLabel$app_release, arrivalPicked.getUserId());
                                ScreenSpill.this.get_userPick$app_release().setValue(null);
                                return needsUser5;
                            }
                            ScreenSpill screenSpill110 = ScreenSpill.this;
                            Result.Companion companion113 = Result.INSTANCE;
                            objM9749constructorimpl5 = Result.m9749constructorimpl(Boxing.boxInt(screenSpill110.screen.getShell().topTaskId(screenSpill110.screen.getDisplayId$app_release())));
                            numBoxInt3 = Boxing.boxInt(-1);
                            if (Result.m9755isFailureimpl(objM9749constructorimpl5)) {
                                objM9749constructorimpl5 = numBoxInt3;
                            }
                            iIntValue = ((Number) objM9749constructorimpl5).intValue();
                            if (iIntValue < 0) {
                            }
                            if (SystemClock.uptimeMillis() >= j) {
                                ScreenSpill.this.setPendingReport$app_release(new Spill(new OpenedElsewhere(value.getPackageName(), value.getApp(), false, null, true, true, false, false, 200, null), null));
                                AndroidScreen.PickResult.Settled settled4 = AndroidScreen.PickResult.Settled.INSTANCE;
                                ScreenSpill.this.get_userPick$app_release().setValue(null);
                                return settled4;
                            }
                            this.L$0 = coroutineScope2;
                            this.L$1 = value;
                            this.J$0 = j2;
                            this.J$1 = j;
                            this.label = 7;
                            break;
                        } while (DelayKt.delay(100L, this) != coroutine_suspended);
                        return coroutine_suspended;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th8) {
                ScreenSpill.this.get_userPick$app_release().setValue(null);
                throw th8;
            }
        }
    }

    public final Object awaitUserPick(Continuation<? super AndroidScreen.PickResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C09652(null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.ScreenSpill$afterUserStep$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScreenSpill.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.ScreenSpill$afterUserStep$2", f = "ScreenSpill.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AndroidScreen.PickResult.NeedsUser $r;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AndroidScreen.PickResult.NeedsUser needsUser, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$r = needsUser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ScreenSpill.this.new AnonymousClass2(this.$r, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00a4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Spill spill;
            Object objPullBack$app_release;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ScreenSpill screenSpill = ScreenSpill.this;
                AndroidScreen.PickResult.NeedsUser needsUser = this.$r;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(screenSpill.screen.getShell().displayOfTask(needsUser.getTaskId())));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Integer numBoxInt = Boxing.boxInt(-1);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = numBoxInt;
                }
                if (((Number) objM9749constructorimpl).intValue() == 0) {
                    this.label = 1;
                    objPullBack$app_release = ScreenSpill.this.pullBack$app_release(new MainScreenSpill.Arrival(this.$r.getTaskId(), this.$r.getPackageName(), this.$r.getUserId(), 0L, 0, false, true, 0, null, 256, null), this.$r.getPackageName(), true, this);
                    if (objPullBack$app_release == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    spill = null;
                }
                ScreenSpill screenSpill2 = ScreenSpill.this;
                if (spill == null) {
                    spill = new Spill(new OpenedElsewhere(this.$r.getPackageName(), this.$r.getApp(), false, null, false, false, true, false, 184, null), null);
                }
                screenSpill2.setPendingReport$app_release(spill);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objPullBack$app_release = obj;
            spill = (Spill) objPullBack$app_release;
            ScreenSpill screenSpill3 = ScreenSpill.this;
            if (spill == null) {
                spill = new Spill(new OpenedElsewhere(this.$r.getPackageName(), this.$r.getApp(), false, null, false, false, true, false, 184, null), null);
            }
            screenSpill3.setPendingReport$app_release(spill);
            return Unit.INSTANCE;
        }
    }

    public final Object afterUserStep(AndroidScreen.PickResult.NeedsUser needsUser, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(needsUser, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0104 A[EDGE_INSN: B:55:0x0104->B:56:0x0105 BREAK  A[LOOP:2: B:50:0x00ec->B:108:?]] */
    /* JADX WARN: Code duplicated, block: B:79:0x015a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:82:0x0161  */
    public final Object needsUser$app_release(String str, Continuation<? super Boolean> continuation) {
        ScreenSpill$needsUser$1 screenSpill$needsUser$1;
        Object objM9749constructorimpl;
        ScreenAccessibility.MainShot.Ok ok;
        Bitmap bitmap;
        long jUptimeMillis;
        boolean z;
        List<NodeEntry> entries;
        CharSequence packageName;
        if (continuation instanceof ScreenSpill$needsUser$1) {
            screenSpill$needsUser$1 = (ScreenSpill$needsUser$1) continuation;
            if ((screenSpill$needsUser$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$needsUser$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$needsUser$1 = new ScreenSpill$needsUser$1(this, continuation);
            }
        } else {
            screenSpill$needsUser$1 = new ScreenSpill$needsUser$1(this, continuation);
        }
        Object objTakeMainScreenshot = screenSpill$needsUser$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = screenSpill$needsUser$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objTakeMainScreenshot);
                AppAccessDenied appAccessDeniedDenial = this.screen.getAppAccess().current().denial(str);
                if (appAccessDeniedDenial != null) {
                    throw appAccessDeniedDenial;
                }
                jUptimeMillis = SystemClock.uptimeMillis() + 2000;
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(objTakeMainScreenshot);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jUptimeMillis = screenSpill$needsUser$1.J$0;
                    str = (String) screenSpill$needsUser$1.L$0;
                    ResultKt.throwOnFailure(objTakeMainScreenshot);
                }
                objM9749constructorimpl = Result.m9749constructorimpl((ScreenAccessibility.MainShot) objTakeMainScreenshot);
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                ScreenAccessibility.MainShot mainShot = (ScreenAccessibility.MainShot) objM9749constructorimpl;
                ok = mainShot instanceof ScreenAccessibility.MainShot.Ok ? (ScreenAccessibility.MainShot.Ok) mainShot : null;
                if (ok != null && (bitmap = ok.getBitmap()) != null) {
                    bitmap.recycle();
                }
                return Boxing.boxBoolean(MainScreenSpill.INSTANCE.needsUser(false, false, mainShot instanceof ScreenAccessibility.MainShot.Secure));
            }
            do {
                List<AccessibilityWindowInfo> listContentWindows = ScreenReader.INSTANCE.contentWindows(this.screen.getA11y().windowsOn(0));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listContentWindows) {
                    AccessibilityNodeInfo root = ((AccessibilityWindowInfo) obj).getRoot();
                    if (Intrinsics.areEqual((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString(), str)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2.isEmpty()) {
                    arrayList2 = null;
                }
                ScreenRead screenRead = arrayList2 != null ? ScreenReader.INSTANCE.read(arrayList2, this.screen.getDisplay$app_release().getWidth(), this.screen.getDisplay$app_release().getHeight()) : null;
                if (screenRead != null && (entries = screenRead.getEntries()) != null) {
                    List<NodeEntry> list = entries;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            if (((NodeEntry) it.next()).getElement().getMeaningful()) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
                if ((screenRead != null && screenRead.getPasswordField()) || z) {
                    return Boxing.boxBoolean(MainScreenSpill.INSTANCE.needsUser(screenRead != null && screenRead.getPasswordField(), z, false));
                }
                if (SystemClock.uptimeMillis() >= jUptimeMillis) {
                    Result.Companion companion = Result.INSTANCE;
                    ScreenSpill screenSpill = this;
                    ScreenAccessibility a11y = this.screen.getA11y();
                    screenSpill$needsUser$1.L$0 = null;
                    screenSpill$needsUser$1.label = 1;
                    objTakeMainScreenshot = a11y.takeMainScreenshot(screenSpill$needsUser$1);
                    if (objTakeMainScreenshot == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl((ScreenAccessibility.MainShot) objTakeMainScreenshot);
                    if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                        objM9749constructorimpl = null;
                    }
                    ScreenAccessibility.MainShot mainShot2 = (ScreenAccessibility.MainShot) objM9749constructorimpl;
                    if (mainShot2 instanceof ScreenAccessibility.MainShot.Ok) {
                    }
                    if (ok != null) {
                        bitmap.recycle();
                    }
                    return Boxing.boxBoolean(MainScreenSpill.INSTANCE.needsUser(false, false, mainShot2 instanceof ScreenAccessibility.MainShot.Secure));
                }
                screenSpill$needsUser$1.L$0 = str;
                screenSpill$needsUser$1.J$0 = jUptimeMillis;
                screenSpill$needsUser$1.label = 2;
            } while (DelayKt.delay(200L, screenSpill$needsUser$1) != coroutine_suspended);
            return coroutine_suspended;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Object adoptFromAdopted$app_release(Watch watch, Continuation<? super String> continuation) {
        Object objM9749constructorimpl;
        AndroidScreen.TargetApp value;
        Object objM9749constructorimpl2;
        Object objM9749constructorimpl3;
        if (watch != null && this.adopted.contains(Boxing.boxInt(watch.getAgentTopBefore()))) {
            try {
                Result.Companion companion = Result.INSTANCE;
                ScreenSpill screenSpill = this;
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
            if (iIntValue >= 0 && iIntValue != watch.getAgentTopBefore() && !this.adopted.contains(Boxing.boxInt(iIntValue)) && ((value = this.screen.get_target$app_release().getValue()) == null || iIntValue != value.getTaskId())) {
                this.adopted.add(Boxing.boxInt(iIntValue));
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    ScreenSpill screenSpill2 = this;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(this.screen.getShell().packageOfTask(iIntValue));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                    objM9749constructorimpl2 = null;
                }
                String str = (String) objM9749constructorimpl2;
                if (str == null) {
                    return null;
                }
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    ScreenSpill screenSpill3 = this;
                    objM9749constructorimpl3 = Result.m9749constructorimpl(Boxing.boxInt(this.screen.getShell().userOfTask(iIntValue)));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM9749constructorimpl3 = Result.m9749constructorimpl(ResultKt.createFailure(th3));
                }
                Integer numBoxInt2 = Boxing.boxInt(-1);
                if (Result.m9755isFailureimpl(objM9749constructorimpl3)) {
                    objM9749constructorimpl3 = numBoxInt2;
                }
                return inProfileOf$app_release(str, ((Number) objM9749constructorimpl3).intValue(), continuation);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object inProfileOf$app_release(String str, int i, Continuation<? super String> continuation) {
        ScreenSpill$inProfileOf$1 screenSpill$inProfileOf$1;
        if (continuation instanceof ScreenSpill$inProfileOf$1) {
            screenSpill$inProfileOf$1 = (ScreenSpill$inProfileOf$1) continuation;
            if ((screenSpill$inProfileOf$1.label & Integer.MIN_VALUE) != 0) {
                screenSpill$inProfileOf$1.label -= Integer.MIN_VALUE;
            } else {
                screenSpill$inProfileOf$1 = new ScreenSpill$inProfileOf$1(this, continuation);
            }
        } else {
            screenSpill$inProfileOf$1 = new ScreenSpill$inProfileOf$1(this, continuation);
        }
        Object objOtherProfiles = screenSpill$inProfileOf$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = screenSpill$inProfileOf$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objOtherProfiles);
            if (i < 0) {
                return null;
            }
            AndroidScreen androidScreen = this.screen;
            screenSpill$inProfileOf$1.L$0 = str;
            screenSpill$inProfileOf$1.I$0 = i;
            screenSpill$inProfileOf$1.label = 1;
            objOtherProfiles = androidScreen.otherProfiles(screenSpill$inProfileOf$1);
            if (objOtherProfiles == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = screenSpill$inProfileOf$1.I$0;
            str = (String) screenSpill$inProfileOf$1.L$0;
            ResultKt.throwOnFailure(objOtherProfiles);
        }
        if (((Map) objOtherProfiles).containsKey(str)) {
            return i == AndroidScreen.INSTANCE.getMyUser() ? "main" : "other";
        }
        return null;
    }

    public final List<MainScreenSpill.Arrival> parseArrivals$app_release(Bundle b) {
        Intrinsics.checkNotNullParameter(b, "b");
        int[] intArray = b.getIntArray("task");
        if (intArray == null) {
            return CollectionsKt.emptyList();
        }
        String[] stringArray = b.getStringArray(MainScreenWatch.KEY_PACKAGE);
        int[] intArray2 = b.getIntArray("user");
        long[] longArray = b.getLongArray(MainScreenWatch.KEY_AT);
        int[] intArray3 = b.getIntArray(MainScreenWatch.KEY_FROM);
        boolean[] booleanArray = b.getBooleanArray(MainScreenWatch.KEY_SAME_TASK);
        boolean[] booleanArray2 = b.getBooleanArray("standard");
        String[] stringArray2 = b.getStringArray(MainScreenWatch.KEY_ACTIVITY);
        int[] intArray4 = b.getIntArray(MainScreenWatch.KEY_NOW);
        if (stringArray == null || intArray2 == null || longArray == null || intArray3 == null || booleanArray == null || booleanArray2 == null || intArray4 == null) {
            return CollectionsKt.emptyList();
        }
        IntRange indices = ArraysKt.getIndices(intArray);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(new MainScreenSpill.Arrival(intArray[iNextInt], stringArray[iNextInt], intArray2[iNextInt], longArray[iNextInt], intArray3[iNextInt], booleanArray[iNextInt], booleanArray2[iNextInt], intArray4[iNextInt], stringArray2 != null ? (String) ArraysKt.getOrNull(stringArray2, iNextInt) : null));
            intArray4 = intArray4;
        }
        return arrayList;
    }

    public final String hintLateSpill$app_release(OpenedElsewhere o) {
        String str;
        Intrinsics.checkNotNullParameter(o, "o");
        String app = o.getApp();
        if (app == null) {
            app = o.getPackageName();
        }
        String str2 = app + " (" + o.getPackageName() + ")";
        String inProfile = o.getInProfile();
        if (Intrinsics.areEqual(inProfile, "other")) {
            str = " It is the other copy of the app (clone or other profile): if the user did not ask for that copy, go back and pick the other option.";
        } else {
            str = Intrinsics.areEqual(inProfile, "main") ? " It is the main copy of the app." : "";
        }
        if (o.getClosed()) {
            return "The user closed the system's question on their screen without picking, so nothing was opened. Decide what to do next; do not simply repeat the action.";
        }
        if (o.getByUser() && !o.getPulledBack()) {
            return str2 + " needed the user; they handled it on their own screen and tapped continue, and it has closed. Observe before acting.";
        }
        if (o.getByUser()) {
            return str2 + " needed the user; they handled it on their own screen and tapped continue. It is now in front on Mika's screen. Observe before acting.";
        }
        if (o.getNeedsUser() && o.getOnUserScreen()) {
            return "It was " + str2 + ": a popup on the user's screen that needs them (a sign-in, verification or confirmation step). It was left there on purpose; do not repeat the action. Call hand_to_user so they can finish it, then observe before acting.";
        }
        return o.getPulledBack() ? "It was " + str2 + ", now in front on Mika's screen." + str + " Observe before acting." : "It was " + str2 + ", which the user is using on their own screen, so it was left there. Do not repeat the previous action: call hand_to_user with reason other so the user can do that step there, or wait and try again later.";
    }
}
