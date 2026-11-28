package com.wangzan101.mika.cap.phone.a11y;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.phone.WheelMath;
import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: WheelDriver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000 M2\u00020\u0001:\u0003KLMBû\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012F\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012X\u0010\u000e\u001aT\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00100\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0012$\u0010\u0014\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u0010%J0\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020(2\u0006\u0010#\u001a\u00020$2\b\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010*\u001a\u00020+H\u0082@¢\u0006\u0002\u0010,J@\u0010-\u001a\u0004\u0018\u00010\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u0002022\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0002\u00103J\u001e\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0082@¢\u0006\u0002\u0010%J\u0016\u00106\u001a\u00020+2\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020+2\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u00107J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u000f2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u0010;\u001a\u0004\u0018\u00010$2\u0006\u0010<\u001a\u00020\"H\u0002J\u001a\u0010=\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\"2\u0006\u0010>\u001a\u00020?H\u0002J\"\u0010@\u001a\u00020(2\u0006\u0010!\u001a\u00020\"2\u0006\u0010>\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u0010B\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\"H\u0002J\u0010\u0010C\u001a\u00020\u00122\u0006\u0010<\u001a\u00020\"H\u0002J\u0012\u0010D\u001a\u0004\u0018\u00010\"2\u0006\u0010A\u001a\u00020\"H\u0002J\u0018\u0010E\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u0003H\u0002J8\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010)\u001a\u0004\u0018\u00010$2\u0006\u0010I\u001a\u00020$2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RP\u0010\u0005\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cRb\u0010\u000e\u001aT\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00100\u000f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR.\u0010\u0014\u001a \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000f0\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver;", "", "width", "", "height", "quiet", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "quietMs", "capMs", "Lkotlin/coroutines/Continuation;", "", "drag", "", "Lkotlin/Pair;", "points", "", "slow", OptionalModuleUtils.OCR, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "imeShown", "Lkotlin/Function0;", "back", "<init>", "(IILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "attempts", "set", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", RootControl.KEY_START, "Landroid/view/accessibility/AccessibilityNodeInfo;", "value", "", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dragTo", "col", "Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Column;", MainScreenWatch.KEY_FROM, "first", "Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Reading;", "(Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Column;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Reading;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dragSteps", "r", "steps", "itemHeight", "boost", "", "(Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Column;Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Reading;IIDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeInto", "field", "settled", "(Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Column;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "treeItems", "Lcom/wangzan101/mika/core/cap/phone/WheelMath$Item;", "itemLabel", "n", "scrollableWheel", "startBox", "Landroid/graphics/Rect;", "columnOf", "wheel", "scrollable", "canStep", "editableOf", "px", "size", "outcome", "reached", "method", "error", "Reading", "Column", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WheelDriver {

    @Deprecated
    public static final int ASSUMED_ROWS = 5;

    @Deprecated
    public static final long DRAG_CAP_MS = 1500;

    @Deprecated
    public static final long DRAG_QUIET_MS = 300;

    @Deprecated
    public static final int MAX_DOWN = 4;

    @Deprecated
    public static final int MAX_ITEM_CHARS = 24;

    @Deprecated
    public static final int MAX_RECHECKS = 2;

    @Deprecated
    public static final int MAX_SETTLE_READS = 5;

    @Deprecated
    public static final int MAX_STEPS = 80;

    @Deprecated
    public static final int MAX_UP = 5;

    @Deprecated
    public static final int MIN_DRAG_PX = 48;

    @Deprecated
    public static final int MIN_DRAG_ROWS = 3;

    @Deprecated
    public static final long SETTLE_MS = 350;

    @Deprecated
    public static final long STEP_CAP_MS = 700;

    @Deprecated
    public static final long STEP_QUIET_MS = 150;
    private int attempts;
    private final Function0<Boolean> back;
    private final Function3<List<Pair<Integer, Integer>>, Boolean, Continuation<? super Boolean>, Object> drag;
    private final int height;
    private final Function0<Boolean> imeShown;
    private final Function1<Continuation<? super List<VisibleTextLine>>, Object> ocr;
    private final Function3<Long, Long, Continuation<? super Unit>, Object> quiet;
    private final int width;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$dragSteps$1, reason: invalid class name */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {149, 152}, m = "dragSteps", n = {"boost", "slow", "h", "x", "top", "bottom", "dragged", "y0", "y1", "boost", "slow", "h", "x", "top", "bottom", "dragged"}, s = {"D$0", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "D$0", "Z$0", "I$0", "I$1", "I$2", "I$3", "I$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.dragSteps(null, null, 0, 0, 0.0d, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$dragTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {118, 124, WebSocketProtocol.PAYLOAD_SHORT}, m = "dragTo", n = {"col", "value", MainScreenWatch.KEY_FROM, "plan", "dragged", "rechecks", "col", "value", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_NOW, "plan", "rechecks", "col", "value", MainScreenWatch.KEY_FROM, "plan", "dragged", "rechecks"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    static final class C09711 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C09711(Continuation<? super C09711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.dragTo(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0}, l = {213}, m = "read", n = {"col"}, s = {"L$0"})
    static final class C09721 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C09721(Continuation<? super C09721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.read(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$set$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5}, l = {59, 69, 70, 84, 94, TarConstants.SPARSELEN_GNU, 106}, m = "set", n = {RootControl.KEY_START, "value", "wheel", "col", MainScreenWatch.KEY_NOW, "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "rechecks", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "done", "rechecks", "value", "wheel", "col", MainScreenWatch.KEY_NOW, MainScreenWatch.KEY_FROM, "steps", "done", "rechecks"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class C09731 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C09731(Continuation<? super C09731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.set(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$settled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 1, 1, 2, 2}, l = {180, 182, 183}, m = "settled", n = {"col", "last", "col", "last", "col", "last"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C09741 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C09741(Continuation<? super C09741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.settled(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.a11y.WheelDriver$typeInto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.a11y.WheelDriver", f = "WheelDriver.kt", i = {0, 0, 1}, l = {165, 168}, m = "typeInto", n = {"imeBefore", "set", "set"}, s = {"Z$0", "Z$1", "Z$0"})
    static final class C09751 extends ContinuationImpl {
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C09751(Continuation<? super C09751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WheelDriver.this.typeInto(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WheelDriver(int i, int i2, Function3<? super Long, ? super Long, ? super Continuation<? super Unit>, ? extends Object> quiet, Function3<? super List<Pair<Integer, Integer>>, ? super Boolean, ? super Continuation<? super Boolean>, ? extends Object> drag, Function1<? super Continuation<? super List<VisibleTextLine>>, ? extends Object> ocr, Function0<Boolean> imeShown, Function0<Boolean> back) {
        Intrinsics.checkNotNullParameter(quiet, "quiet");
        Intrinsics.checkNotNullParameter(drag, "drag");
        Intrinsics.checkNotNullParameter(ocr, "ocr");
        Intrinsics.checkNotNullParameter(imeShown, "imeShown");
        Intrinsics.checkNotNullParameter(back, "back");
        this.width = i;
        this.height = i2;
        this.quiet = quiet;
        this.drag = drag;
        this.ocr = ocr;
        this.imeShown = imeShown;
        this.back = back;
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Reading;", "", "current", "", "items", "", "Lcom/wangzan101/mika/core/cap/phone/WheelMath$Item;", UiStates.SELECTED, "", "<init>", "(Ljava/lang/String;Ljava/util/List;I)V", "getCurrent", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSelected", "()I", "texts", "getTexts", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Reading {
        private final String current;
        private final List<WheelMath.Item> items;
        private final int selected;

        public Reading(String str, List<WheelMath.Item> items, int i) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.current = str;
            this.items = items;
            this.selected = i;
        }

        public final String getCurrent() {
            return this.current;
        }

        public final List<WheelMath.Item> getItems() {
            return this.items;
        }

        public final int getSelected() {
            return this.selected;
        }

        public final List<String> getTexts() {
            List<WheelMath.Item> list = this.items;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((WheelMath.Item) it.next()).getText());
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Column;", "", "root", "Landroid/view/accessibility/AccessibilityNodeInfo;", "box", "Landroid/graphics/Rect;", "left", "", "right", "mid", "rowHeight", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;Landroid/graphics/Rect;IIII)V", "getRoot", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getBox", "()Landroid/graphics/Rect;", "getLeft", "()I", "getRight", "getMid", "getRowHeight", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Column {
        private final Rect box;
        private final int left;
        private final int mid;
        private final int right;
        private final AccessibilityNodeInfo root;
        private final int rowHeight;

        public Column(AccessibilityNodeInfo root, Rect box, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(box, "box");
            this.root = root;
            this.box = box;
            this.left = i;
            this.right = i2;
            this.mid = i3;
            this.rowHeight = i4;
        }

        public final Rect getBox() {
            return this.box;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getMid() {
            return this.mid;
        }

        public final int getRight() {
            return this.right;
        }

        public final AccessibilityNodeInfo getRoot() {
            return this.root;
        }

        public final int getRowHeight() {
            return this.rowHeight;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0306  */
    /* JADX WARN: Code duplicated, block: B:104:0x0342 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x0343  */
    /* JADX WARN: Code duplicated, block: B:108:0x0367 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0368  */
    /* JADX WARN: Code duplicated, block: B:112:0x0372  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:86:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x02da  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:94:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x02fd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0368 -> B:14:0x0066). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02c0 -> B:72:0x0247). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object set(android.view.accessibility.AccessibilityNodeInfo r25, java.lang.String r26, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.uistate.WheelOutcome> r27) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.WheelDriver.set(android.view.accessibility.AccessibilityNodeInfo, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00da A[LOOP:0: B:20:0x00d4->B:22:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:27:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x010f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0132  */
    /* JADX WARN: Code duplicated, block: B:35:0x0137  */
    /* JADX WARN: Code duplicated, block: B:37:0x014f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0153  */
    /* JADX WARN: Code duplicated, block: B:40:0x0157  */
    /* JADX WARN: Code duplicated, block: B:42:0x0173  */
    /* JADX WARN: Code duplicated, block: B:44:0x0177  */
    /* JADX WARN: Code duplicated, block: B:46:0x01b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x01db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:57:0x0207  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x014f -> B:19:0x00b5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01dc -> B:54:0x01e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dragTo(com.wangzan101.mika.cap.phone.a11y.WheelDriver.Column r23, java.lang.String r24, java.lang.String r25, com.wangzan101.mika.cap.phone.a11y.WheelDriver.Reading r26, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.screen.uistate.WheelOutcome> r27) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.WheelDriver.dragTo(com.wangzan101.mika.cap.phone.a11y.WheelDriver$Column, java.lang.String, java.lang.String, com.wangzan101.mika.cap.phone.a11y.WheelDriver$Reading, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x01af  */
    /* JADX WARN: Code duplicated, block: B:55:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0200  */
    /* JADX WARN: Code duplicated, block: B:67:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0268  */
    /* JADX WARN: Code duplicated, block: B:71:0x027b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x027d  */
    /* JADX WARN: Code duplicated, block: B:75:0x02ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02ad -> B:77:0x02b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dragSteps(com.wangzan101.mika.cap.phone.a11y.WheelDriver.Column r21, com.wangzan101.mika.cap.phone.a11y.WheelDriver.Reading r22, int r23, int r24, double r25, boolean r27, kotlin.coroutines.Continuation<? super java.lang.Integer> r28) {
        /*
            Method dump skipped, instruction units count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.WheelDriver.dragSteps(com.wangzan101.mika.cap.phone.a11y.WheelDriver$Column, com.wangzan101.mika.cap.phone.a11y.WheelDriver$Reading, int, int, double, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object typeInto(AccessibilityNodeInfo accessibilityNodeInfo, String str, Continuation<? super Boolean> continuation) {
        C09751 c09751;
        boolean z;
        boolean z2;
        boolean z3;
        if (continuation instanceof C09751) {
            c09751 = (C09751) continuation;
            if ((c09751.label & Integer.MIN_VALUE) != 0) {
                c09751.label -= Integer.MIN_VALUE;
            } else {
                c09751 = new C09751(continuation);
            }
        } else {
            c09751 = new C09751(continuation);
        }
        Object obj = c09751.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09751.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = this.imeShown.invoke().booleanValue();
            accessibilityNodeInfo.performAction(1);
            Bundle bundle = new Bundle();
            bundle.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, str);
            boolean zPerformAction = accessibilityNodeInfo.performAction(2097152, bundle);
            this.attempts++;
            accessibilityNodeInfo.performAction(2);
            Function3<Long, Long, Continuation<? super Unit>, Object> function3 = this.quiet;
            Long lBoxLong = Boxing.boxLong(150L);
            Long lBoxLong2 = Boxing.boxLong(700L);
            c09751.Z$0 = zBooleanValue;
            c09751.Z$1 = zPerformAction;
            c09751.label = 1;
            if (function3.invoke(lBoxLong, lBoxLong2, c09751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z = zPerformAction;
            z2 = zBooleanValue;
        } else {
            if (i == 1) {
                z = c09751.Z$1;
                z2 = c09751.Z$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z3 = c09751.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            z = z3;
            return Boxing.boxBoolean(z);
        }
        if (!z2 && this.imeShown.invoke().booleanValue()) {
            this.back.invoke();
            Function3<Long, Long, Continuation<? super Unit>, Object> function4 = this.quiet;
            Long lBoxLong3 = Boxing.boxLong(150L);
            Long lBoxLong4 = Boxing.boxLong(700L);
            c09751.Z$0 = z;
            c09751.label = 2;
            if (function4.invoke(lBoxLong3, lBoxLong4, c09751) == coroutine_suspended) {
                return coroutine_suspended;
            }
            z3 = z;
            z = z3;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v9, types: [T, com.wangzan101.mika.cap.phone.a11y.WheelDriver$Reading, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ae -> B:31:0x00b1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object settled(com.wangzan101.mika.cap.phone.a11y.WheelDriver.Column r11, kotlin.coroutines.Continuation<? super com.wangzan101.mika.cap.phone.a11y.WheelDriver.Reading> r12) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.cap.phone.a11y.WheelDriver.settled(com.wangzan101.mika.cap.phone.a11y.WheelDriver$Column, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bd  */
    public final Object read(Column column, Continuation<? super Reading> continuation) {
        C09721 c09721;
        Column column2;
        WheelMath.Item item;
        if (continuation instanceof C09721) {
            c09721 = (C09721) continuation;
            if ((c09721.label & Integer.MIN_VALUE) != 0) {
                c09721.label -= Integer.MIN_VALUE;
            } else {
                c09721 = new C09721(continuation);
            }
        } else {
            c09721 = new C09721(continuation);
        }
        Object objInvoke = c09721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c09721.label;
        int i2 = 0;
        if (i == 0) {
            ResultKt.throwOnFailure(objInvoke);
            column.getRoot().refresh();
            column.getRoot().getBoundsInScreen(column.getBox());
            List<WheelMath.Item> listTreeItems = treeItems(column);
            if (!listTreeItems.isEmpty()) {
                WheelMath wheelMath = WheelMath.INSTANCE;
                List<WheelMath.Item> list = listTreeItems;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Boxing.boxInt(((WheelMath.Item) it.next()).getCenterY()));
                }
                Integer numItemHeight = wheelMath.itemHeight(arrayList);
                int iSelectedIndex = WheelMath.INSTANCE.selectedIndex(listTreeItems, column.getMid(), numItemHeight);
                if (iSelectedIndex >= 0) {
                    listTreeItems = WheelMath.INSTANCE.column(listTreeItems, iSelectedIndex);
                }
                WheelMath wheelMath2 = WheelMath.INSTANCE;
                int mid = column.getMid();
                WheelMath wheelMath3 = WheelMath.INSTANCE;
                List<WheelMath.Item> list2 = listTreeItems;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Boxing.boxInt(((WheelMath.Item) it2.next()).getCenterY()));
                }
                Integer numItemHeight2 = wheelMath3.itemHeight(arrayList2);
                if (numItemHeight2 == null) {
                    numItemHeight2 = numItemHeight;
                }
                int iSelectedIndex2 = wheelMath2.selectedIndex(listTreeItems, mid, numItemHeight2);
                if (iSelectedIndex2 >= 0) {
                    return new Reading(listTreeItems.get(iSelectedIndex2).getText(), listTreeItems, iSelectedIndex2);
                }
                Iterator<WheelMath.Item> it3 = listTreeItems.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    if (it3.next().getCenterY() > column.getMid()) {
                        break;
                    }
                    i2++;
                }
                String strBetween = i2 > 0 ? WheelMath.INSTANCE.between(listTreeItems.get(i2 - 1).getText(), listTreeItems.get(i2).getText()) : null;
                if (strBetween != null) {
                    List mutableList = CollectionsKt.toMutableList((Collection) listTreeItems);
                    mutableList.add(i2, new WheelMath.Item(strBetween, (listTreeItems.get(i2 - 1).getCenterX() + listTreeItems.get(i2).getCenterX()) / 2, column.getMid(), true, 0, 16, null));
                    return new Reading(strBetween, mutableList, i2);
                }
                WheelMath wheelMath4 = WheelMath.INSTANCE;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(Boxing.boxInt(((WheelMath.Item) it4.next()).getCenterY()));
                }
                ArrayList arrayList4 = arrayList3;
                int mid2 = column.getMid();
                WheelMath wheelMath5 = WheelMath.INSTANCE;
                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(Boxing.boxInt(((WheelMath.Item) it5.next()).getCenterY()));
                }
                Integer numItemHeight3 = wheelMath5.itemHeight(arrayList5);
                if (numItemHeight3 != null) {
                    numItemHeight = numItemHeight3;
                }
                int iSelected = wheelMath4.selected(arrayList4, mid2, numItemHeight);
                WheelMath.Item item2 = (WheelMath.Item) CollectionsKt.getOrNull(listTreeItems, iSelected);
                return new Reading(item2 != null ? item2.getText() : null, listTreeItems, iSelected);
            }
            Function1<Continuation<? super List<VisibleTextLine>>, Object> function1 = this.ocr;
            c09721.L$0 = column;
            c09721.label = 1;
            objInvoke = function1.invoke(c09721);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            column2 = column;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            column2 = (Column) c09721.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        List<VisibleTextLine> listEmptyList = (List) objInvoke;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList6 = new ArrayList();
        for (VisibleTextLine visibleTextLine : listEmptyList) {
            int iPx = px((visibleTextLine.getBounds().get(0).intValue() + visibleTextLine.getBounds().get(2).intValue()) / 2, this.width);
            int iPx2 = px((visibleTextLine.getBounds().get(1).intValue() + visibleTextLine.getBounds().get(3).intValue()) / 2, this.height);
            if (column2.getBox().contains(iPx, iPx2)) {
                int left = column2.getLeft();
                if (iPx > column2.getRight() || left > iPx || StringsKt.isBlank(visibleTextLine.getText()) || StringsKt.trim((CharSequence) visibleTextLine.getText()).toString().length() > 24) {
                    item = null;
                } else {
                    item = new WheelMath.Item(StringsKt.trim((CharSequence) visibleTextLine.getText()).toString(), iPx, iPx2, false, 0, 24, null);
                }
            } else {
                item = null;
            }
            if (item != null) {
                arrayList6.add(item);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList6, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.WheelDriver$read$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WheelMath.Item) t).getCenterY()), Integer.valueOf(((WheelMath.Item) t2).getCenterY()));
            }
        });
        WheelMath wheelMath6 = WheelMath.INSTANCE;
        List list3 = listSortedWith;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it6 = list3.iterator();
        while (it6.hasNext()) {
            arrayList7.add(Boxing.boxInt(((WheelMath.Item) it6.next()).getCenterY()));
        }
        ArrayList arrayList8 = arrayList7;
        int mid3 = column2.getMid();
        WheelMath wheelMath7 = WheelMath.INSTANCE;
        ArrayList arrayList9 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it7 = list3.iterator();
        while (it7.hasNext()) {
            arrayList9.add(Boxing.boxInt(((WheelMath.Item) it7.next()).getCenterY()));
        }
        int iSelected2 = wheelMath6.selected(arrayList8, mid3, wheelMath7.itemHeight(arrayList9));
        WheelMath.Item item3 = (WheelMath.Item) CollectionsKt.getOrNull(listSortedWith, iSelected2);
        return new Reading(item3 != null ? item3.getText() : null, listSortedWith, iSelected2);
    }

    private final List<WheelMath.Item> treeItems(Column col) {
        ArrayList arrayList = new ArrayList();
        Rect rect = new Rect();
        if (col.getRoot().getChildCount() == 0) {
            treeItems$add(this, rect, col, arrayList, col.getRoot());
        } else {
            treeItems$walk(this, rect, col, arrayList, col.getRoot(), 0);
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.wangzan101.mika.cap.phone.a11y.WheelDriver$treeItems$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((WheelMath.Item) t).getCenterY()), Integer.valueOf(((WheelMath.Item) t2).getCenterY()));
            }
        });
    }

    private static final boolean treeItems$add(WheelDriver wheelDriver, Rect rect, Column column, List<WheelMath.Item> list, AccessibilityNodeInfo accessibilityNodeInfo) {
        String strItemLabel = wheelDriver.itemLabel(accessibilityNodeInfo);
        if (strItemLabel == null) {
            return false;
        }
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.isEmpty() || !column.getBox().contains(rect.centerX(), rect.centerY())) {
            return false;
        }
        int left = column.getLeft();
        int right = column.getRight();
        int iCenterX = rect.centerX();
        if (left > iCenterX || iCenterX > right) {
            return false;
        }
        List<WheelMath.Item> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            list.add(new WheelMath.Item(strItemLabel, rect.centerX(), rect.centerY(), accessibilityNodeInfo.isSelected(), rect.height()));
        } else {
            for (WheelMath.Item item : list2) {
                if (!Intrinsics.areEqual(item.getText(), strItemLabel) || Math.abs(item.getCenterY() - rect.centerY()) >= 4) {
                }
            }
            list.add(new WheelMath.Item(strItemLabel, rect.centerX(), rect.centerY(), accessibilityNodeInfo.isSelected(), rect.height()));
        }
        return true;
    }

    private static final void treeItems$walk(WheelDriver wheelDriver, Rect rect, Column column, List<WheelMath.Item> list, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i2);
            if (child != null && child.isVisibleToUser() && !treeItems$add(wheelDriver, rect, column, list, child) && i < 4) {
                treeItems$walk(wheelDriver, rect, column, list, child, i + 1);
            }
        }
    }

    private final String itemLabel(AccessibilityNodeInfo n) {
        CharSequence stateDescription;
        String string;
        String strOwnLabel = ScreenReader.INSTANCE.ownLabel(n);
        if (strOwnLabel == null) {
            return null;
        }
        String string2 = (Build.VERSION.SDK_INT < 30 || (stateDescription = n.getStateDescription()) == null || (string = stateDescription.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        String str = string2;
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(strOwnLabel, string2) && StringsKt.contains$default((CharSequence) strOwnLabel, (CharSequence) str, false, 2, (Object) null)) {
            String strReplace$default = StringsKt.replace$default(strOwnLabel, string2, "", false, 4, (Object) null);
            int length = strReplace$default.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                char cCharAt = strReplace$default.charAt(!z ? i : length);
                boolean z2 = CharsKt.isWhitespace(cCharAt) || !Character.isLetterOrDigit(cCharAt);
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            String string3 = strReplace$default.subSequence(i, length + 1).toString();
            if (string3.length() != 0) {
                strOwnLabel = string3;
            }
        }
        return strOwnLabel.length() <= 24 ? strOwnLabel : null;
    }

    private final AccessibilityNodeInfo scrollableWheel(AccessibilityNodeInfo start, Rect startBox) {
        if (scrollable(start)) {
            return start;
        }
        Rect rect = new Rect();
        AccessibilityNodeInfo parent = start.getParent();
        int i = 0;
        while (parent != null) {
            int i2 = i + 1;
            if (i >= 5) {
                break;
            }
            if (scrollable(parent)) {
                parent.getBoundsInScreen(rect);
                int i3 = startBox.left;
                int i4 = startBox.right;
                int iCenterX = rect.centerX();
                if (i3 > iCenterX || iCenterX > i4) {
                    return null;
                }
                return parent;
            }
            parent = parent.getParent();
            i = i2;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(start);
        int i5 = 0;
        while (!arrayDeque.isEmpty()) {
            int i6 = i5 + 1;
            if (i5 >= 60) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) arrayDeque.removeFirst();
            if (scrollable(accessibilityNodeInfo)) {
                return accessibilityNodeInfo;
            }
            int childCount = accessibilityNodeInfo.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                AccessibilityNodeInfo child = accessibilityNodeInfo.getChild(i7);
                if (child != null) {
                    arrayDeque.add(child);
                }
            }
            i5 = i6;
        }
        return null;
    }

    private final Column columnOf(AccessibilityNodeInfo start, Rect startBox, AccessibilityNodeInfo wheel) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(startBox.height(), 1);
        if (wheel != null && !Intrinsics.areEqual(wheel, start)) {
            Rect rect = new Rect();
            wheel.getBoundsInScreen(rect);
            if (rect.width() <= startBox.width() * 2) {
                Rect rect2 = new Rect();
                wheel.getBoundsInScreen(rect2);
                return new Column(wheel, rect2, rect2.left, rect2.right, startBox.centerY(), iCoerceAtLeast);
            }
        }
        int i = 5;
        if (start.getChildCount() > 0) {
            Column column = new Column(start, new Rect(startBox), startBox.left, startBox.right, startBox.centerY(), startBox.height() / 5);
            if (treeItems(column).size() >= 2) {
                return column;
            }
        }
        AccessibilityNodeInfo parent = start.getParent();
        Column column2 = null;
        int i2 = 0;
        while (parent != null) {
            int i3 = i2 + 1;
            if (i2 >= i) {
                break;
            }
            Rect rect3 = new Rect();
            parent.getBoundsInScreen(rect3);
            Column column3 = new Column(parent, rect3, startBox.left, startBox.right, startBox.centerY(), iCoerceAtLeast);
            int size = treeItems(column3).size();
            if (size >= 3) {
                return column3;
            }
            if (size >= 2 && column2 == null) {
                column2 = column3;
            }
            parent = parent.getParent();
            i2 = i3;
            i = 5;
        }
        return column2 == null ? new Column(start, new Rect(startBox), startBox.left, startBox.right, startBox.centerY(), iCoerceAtLeast) : column2;
    }

    private final boolean scrollable(AccessibilityNodeInfo n) {
        return n.isScrollable() || canStep(n);
    }

    private final boolean canStep(AccessibilityNodeInfo n) {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = n.getActionList();
        Intrinsics.checkNotNullExpressionValue(actionList, "getActionList(...)");
        List<AccessibilityNodeInfo.AccessibilityAction> list = actionList;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AccessibilityNodeInfo.AccessibilityAction accessibilityAction : list) {
            if (accessibilityAction.getId() == 4096 || accessibilityAction.getId() == 8192) {
                return true;
            }
        }
        return false;
    }

    private final AccessibilityNodeInfo editableOf(AccessibilityNodeInfo wheel) {
        if (wheel.isEditable()) {
            return wheel;
        }
        int childCount = wheel.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = wheel.getChild(i);
            if (child != null && child.isEditable() && child.isVisibleToUser()) {
                return child;
            }
        }
        return null;
    }

    private final int px(int n, int size) {
        return MathKt.roundToInt(((double) (n * (size - 1))) / 999.0d);
    }

    static /* synthetic */ WheelOutcome outcome$default(WheelDriver wheelDriver, boolean z, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return wheelDriver.outcome(z, str, str2, str3, str4);
    }

    private final WheelOutcome outcome(boolean reached, String value, String from, String method, String error) {
        String str;
        String str2;
        String strClean = WheelMath.INSTANCE.clean(value);
        String strClean2 = WheelMath.INSTANCE.clean(from);
        int i = this.attempts;
        if (!reached) {
            if (error == null) {
                str2 = "not_reached";
            } else {
                str = error;
            }
            return new WheelOutcome(reached, strClean, strClean2, i, method, str, null, 64, null);
        }
        str2 = null;
        str = str2;
        return new WheelOutcome(reached, strClean, strClean2, i, method, str, null, 64, null);
    }

    /* JADX INFO: compiled from: WheelDriver.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/cap/phone/a11y/WheelDriver$Companion;", "", "<init>", "()V", "MAX_STEPS", "", "MAX_UP", "MAX_DOWN", "MAX_ITEM_CHARS", "ASSUMED_ROWS", "MIN_DRAG_ROWS", "MIN_DRAG_PX", "SETTLE_MS", "", "MAX_SETTLE_READS", "MAX_RECHECKS", "STEP_QUIET_MS", "STEP_CAP_MS", "DRAG_QUIET_MS", "DRAG_CAP_MS", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
