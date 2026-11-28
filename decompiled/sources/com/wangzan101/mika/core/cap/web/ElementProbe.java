package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.mlkit.common.MlKitException;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.cap.web.cdp.CdpEvaluationException;
import com.wangzan101.mika.core.cap.web.cdp.CdpSession;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.InterfacesKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: ElementProbe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 C2\u00020\u0001:\u0006>?@ABCB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0014J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0002J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010 J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0082@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010$\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00162\u0006\u0010$\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010%J$\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u00103J\"\u00104\u001a\u0004\u0018\u0001002\u0006\u00105\u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u00020)H\u0082@¢\u0006\u0002\u00107J(\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u0001092\u0006\u0010:\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u000100H\u0002J$\u0010;\u001a\u0004\u0018\u00010\u001f2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001009H\u0082@¢\u0006\u0002\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe;", "", "session", "Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;", "timeoutMs", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/cdp/CdpSession;J)V", "callTimeoutMs", "enrich", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome;", "page", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "refNodes", "", "scale", "", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Ljava/lang/String;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "started", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;Ljava/lang/String;DJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "framesToRead", "", "input", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Input;", "frames", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Frame;", "refs", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Ref;", "expression", "expected", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameTree", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "frameOwner", "frameId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "axTree", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "listens", "", "objectId", "place", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Placed;", "anchor", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;", "clip", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "(Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "locate", "(Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boxOf", "backendId", "content", "(IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleCenter", "Lkotlin/Pair;", "box", "hitAt", MainScreenWatch.KEY_AT, "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Outcome", "Anchor", "Placed", "Ref", "Skip", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ElementProbe {
    public static final long DEFAULT_TIMEOUT_MS = 1500;
    private static final String GROUP = "mika-elements";
    public static final long LOCATE_TIMEOUT_MS = 1000;
    public static final int MAX_FRAMES = 12;
    private static final long RELEASE_TIMEOUT_MS = 300;
    private final long callTimeoutMs;
    private final CdpSession session;
    private final long timeoutMs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> POINTER_EVENTS = SetsKt.setOf((Object[]) new String[]{"click", "mousedown", "mouseup", "pointerdown", "pointerup", "touchstart", "touchend"});

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$axTree$1, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0}, l = {195}, m = "axTree", n = {"frameId"}, s = {"L$0"})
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
            return ElementProbe.this.axTree(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$boxOf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0}, l = {235}, m = "boxOf", n = {"content"}, s = {"Z$0"})
    static final class C12991 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12991(Continuation<? super C12991> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.boxOf(0, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$enrich$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {69, 77, 77, 77, 77}, m = "enrich", n = {}, s = {})
    static final class C13001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13001(Continuation<? super C13001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.enrich(null, null, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$frameOwner$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {191}, m = "frameOwner", n = {}, s = {})
    static final class C13011 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13011(Continuation<? super C13011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.frameOwner(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$frameTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {186}, m = "frameTree", n = {}, s = {})
    static final class C13021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13021(Continuation<? super C13021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.frameTree(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$hitAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {249}, m = "hitAt", n = {}, s = {})
    static final class C13031 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13031(Continuation<? super C13031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.hitAt(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$listens$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {}, l = {200}, m = "listens", n = {}, s = {})
    static final class C13041 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13041(Continuation<? super C13041> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.listens(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$place$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe", f = "ElementProbe.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {209, 212, 214, 218}, m = "place", n = {"anchor", "clip", "anchor", "clip", "box", MainScreenWatch.KEY_AT, "anchor", "clip", "box", MainScreenWatch.KEY_AT, "hit", "anchor", "box", MainScreenWatch.KEY_AT, "hit", "shifted", "at2"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    static final class C13061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C13061(Continuation<? super C13061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ElementProbe.this.place(null, null, this);
        }
    }

    public ElementProbe(CdpSession session, long j) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        this.timeoutMs = j;
        this.callTimeoutMs = j + ((long) 1000);
    }

    public /* synthetic */ ElementProbe(CdpSession cdpSession, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cdpSession, (i & 2) != 0 ? 1500L : j);
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome;", "", "Fused", "Skipped", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome$Fused;", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome$Skipped;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome$Fused;", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome;", "result", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Result;", "anchors", "", "", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;", "stats", "<init>", "(Lcom/wangzan101/mika/core/cap/web/ElementFusion$Result;Ljava/util/Map;Ljava/lang/String;)V", "getResult", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$Result;", "getAnchors", "()Ljava/util/Map;", "getStats", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Fused implements Outcome {
            private final Map<String, Anchor> anchors;
            private final ElementFusion.Result result;
            private final String stats;

            public Fused(ElementFusion.Result result, Map<String, Anchor> anchors, String stats) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(anchors, "anchors");
                Intrinsics.checkNotNullParameter(stats, "stats");
                this.result = result;
                this.anchors = anchors;
                this.stats = stats;
            }

            public final Map<String, Anchor> getAnchors() {
                return this.anchors;
            }

            public final ElementFusion.Result getResult() {
                return this.result;
            }

            public final String getStats() {
                return this.stats;
            }
        }

        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome$Skipped;", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Skipped implements Outcome {
            private final String reason;

            public Skipped(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ4\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;", "", "backendId", "", "hits", "", "ownerId", "<init>", "(ILjava/util/Set;Ljava/lang/Integer;)V", "getBackendId", "()I", "getHits", "()Ljava/util/Set;", "getOwnerId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(ILjava/util/Set;Ljava/lang/Integer;)Lcom/wangzan101/mika/core/cap/web/ElementProbe$Anchor;", "equals", "", "other", "hashCode", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Anchor {
        private final int backendId;
        private final Set<Integer> hits;
        private final Integer ownerId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Anchor copy$default(Anchor anchor, int i, Set set, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = anchor.backendId;
            }
            if ((i2 & 2) != 0) {
                set = anchor.hits;
            }
            if ((i2 & 4) != 0) {
                num = anchor.ownerId;
            }
            return anchor.copy(i, set, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getBackendId() {
            return this.backendId;
        }

        public final Set<Integer> component2() {
            return this.hits;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getOwnerId() {
            return this.ownerId;
        }

        public final Anchor copy(int backendId, Set<Integer> hits, Integer ownerId) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            return new Anchor(backendId, hits, ownerId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) other;
            return this.backendId == anchor.backendId && Intrinsics.areEqual(this.hits, anchor.hits) && Intrinsics.areEqual(this.ownerId, anchor.ownerId);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.backendId) * 31) + this.hits.hashCode()) * 31;
            Integer num = this.ownerId;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "Anchor(backendId=" + this.backendId + ", hits=" + this.hits + ", ownerId=" + this.ownerId + ")";
        }

        public Anchor(int i, Set<Integer> hits, Integer num) {
            Intrinsics.checkNotNullParameter(hits, "hits");
            this.backendId = i;
            this.hits = hits;
            this.ownerId = num;
        }

        public final int getBackendId() {
            return this.backendId;
        }

        public final Set<Integer> getHits() {
            return this.hits;
        }

        public final Integer getOwnerId() {
            return this.ownerId;
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Placed;", "", "box", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "onTop", "", "x", "", "y", "<init>", "(Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;Ljava/lang/Boolean;DD)V", "getBox", "()Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "getOnTop", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getX", "()D", "getY", "component1", "component2", "component3", "component4", "copy", "(Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;Ljava/lang/Boolean;DD)Lcom/wangzan101/mika/core/cap/web/ElementProbe$Placed;", "equals", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Placed {
        private final ElementFusion.Box box;
        private final Boolean onTop;
        private final double x;
        private final double y;

        public static /* synthetic */ Placed copy$default(Placed placed, ElementFusion.Box box, Boolean bool, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                box = placed.box;
            }
            if ((i & 2) != 0) {
                bool = placed.onTop;
            }
            Boolean bool2 = bool;
            if ((i & 4) != 0) {
                d = placed.x;
            }
            double d3 = d;
            if ((i & 8) != 0) {
                d2 = placed.y;
            }
            return placed.copy(box, bool2, d3, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ElementFusion.Box getBox() {
            return this.box;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Boolean getOnTop() {
            return this.onTop;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getY() {
            return this.y;
        }

        public final Placed copy(ElementFusion.Box box, Boolean onTop, double x, double y) {
            Intrinsics.checkNotNullParameter(box, "box");
            return new Placed(box, onTop, x, y);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Placed)) {
                return false;
            }
            Placed placed = (Placed) other;
            return Intrinsics.areEqual(this.box, placed.box) && Intrinsics.areEqual(this.onTop, placed.onTop) && Double.compare(this.x, placed.x) == 0 && Double.compare(this.y, placed.y) == 0;
        }

        public int hashCode() {
            int iHashCode = this.box.hashCode() * 31;
            Boolean bool = this.onTop;
            return ((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + Double.hashCode(this.x)) * 31) + Double.hashCode(this.y);
        }

        public String toString() {
            return "Placed(box=" + this.box + ", onTop=" + this.onTop + ", x=" + this.x + ", y=" + this.y + ")";
        }

        public Placed(ElementFusion.Box box, Boolean bool, double d, double d2) {
            Intrinsics.checkNotNullParameter(box, "box");
            this.box = box;
            this.onTop = bool;
            this.x = d;
            this.y = d2;
        }

        public /* synthetic */ Placed(ElementFusion.Box box, Boolean bool, double d, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(box, bool, (i & 4) != 0 ? box.getCx() : d, (i & 8) != 0 ? box.getCy() : d2);
        }

        public final ElementFusion.Box getBox() {
            return this.box;
        }

        public final Boolean getOnTop() {
            return this.onTop;
        }

        public final double getX() {
            return this.x;
        }

        public final double getY() {
            return this.y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Ref;", "", "objectId", "", "backendId", "", "frameId", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getObjectId", "()Ljava/lang/String;", "getBackendId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFrameId", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Ref {
        private final Integer backendId;
        private final String frameId;
        private final String objectId;

        public Ref(String str, Integer num, String str2) {
            this.objectId = str;
            this.backendId = num;
            this.frameId = str2;
        }

        public final Integer getBackendId() {
            return this.backendId;
        }

        public final String getFrameId() {
            return this.frameId;
        }

        public final String getObjectId() {
            return this.objectId;
        }
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Skip;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Skip extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Skip(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0141 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object enrich(ScreenSnapshot screenSnapshot, String str, double d, Continuation<? super Outcome> continuation) {
        C13001 c13001;
        ?? r3;
        ?? r4;
        ?? r19;
        ?? r5;
        Throwable th;
        NonCancellable nonCancellable;
        AnonymousClass3 anonymousClass3;
        ?? r6;
        Object obj;
        ?? r11 = "timeout after ";
        if (continuation instanceof C13001) {
            c13001 = (C13001) continuation;
            r6 = -2147483648;
            if ((c13001.label & Integer.MIN_VALUE) != 0) {
                c13001.label -= Integer.MIN_VALUE;
            } else {
                c13001 = new C13001(continuation);
            }
        } else {
            c13001 = new C13001(continuation);
        }
        C13001 c13002 = c13001;
        Object objWithTimeout = c13002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13002.label;
        ?? r7 = 0;
        r7 = 0;
        r7 = 0;
        r7 = 0;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objWithTimeout);
                    long jNanoTime = System.nanoTime();
                    try {
                        long j = this.timeoutMs;
                        double d2 = d;
                        obj = "timeout after ";
                        r11 = 1;
                        try {
                            AnonymousClass2 anonymousClass2 = new AnonymousClass2(screenSnapshot, str, d2, jNanoTime, null);
                            c13002.label = 1;
                            objWithTimeout = TimeoutKt.withTimeout(j, anonymousClass2, c13002);
                            r7 = d2;
                            obj = obj;
                            if (objWithTimeout == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (TimeoutCancellationException unused) {
                            r4 = 0;
                            r19 = obj;
                            Outcome.Skipped skipped = new Outcome.Skipped(((String) r19) + this.timeoutMs + "ms");
                            NonCancellable nonCancellable2 = NonCancellable.INSTANCE;
                            AnonymousClass3 anonymousClass4 = new AnonymousClass3(r4);
                            c13002.L$0 = skipped;
                            c13002.label = 3;
                            return BuildersKt.withContext(nonCancellable2, anonymousClass4, c13002) == coroutine_suspended ? coroutine_suspended : skipped;
                        } catch (CancellationException e) {
                            throw e;
                        } catch (Exception e2) {
                            e = e2;
                            r3 = 0;
                            String message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            Outcome.Skipped skipped2 = new Outcome.Skipped(message);
                            NonCancellable nonCancellable3 = NonCancellable.INSTANCE;
                            AnonymousClass3 anonymousClass5 = new AnonymousClass3(r3);
                            c13002.L$0 = skipped2;
                            c13002.label = 4;
                            return BuildersKt.withContext(nonCancellable3, anonymousClass5, c13002) == coroutine_suspended ? coroutine_suspended : skipped2;
                        } catch (Throwable th2) {
                            th = th2;
                            r6 = 0;
                            th = th;
                            r5 = r6;
                            nonCancellable = NonCancellable.INSTANCE;
                            anonymousClass3 = new AnonymousClass3(r5);
                            c13002.L$0 = th;
                            c13002.label = 5;
                            if (BuildersKt.withContext(nonCancellable, anonymousClass3, c13002) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r6 = 0;
                        th = th;
                        r5 = r6;
                        nonCancellable = NonCancellable.INSTANCE;
                        anonymousClass3 = new AnonymousClass3(r5);
                        c13002.L$0 = th;
                        c13002.label = 5;
                        if (BuildersKt.withContext(nonCancellable, anonymousClass3, c13002) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2 || i == 3 || i == 4) {
                            Outcome outcome = (Outcome) c13002.L$0;
                            ResultKt.throwOnFailure(objWithTimeout);
                            return outcome;
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th4 = (Throwable) c13002.L$0;
                        ResultKt.throwOnFailure(objWithTimeout);
                        throw th4;
                    }
                    try {
                        ResultKt.throwOnFailure(objWithTimeout);
                        obj = "timeout after ";
                        r11 = r11;
                    } catch (Throwable th5) {
                        th = th5;
                        r5 = 0;
                        nonCancellable = NonCancellable.INSTANCE;
                        anonymousClass3 = new AnonymousClass3(r5);
                        c13002.L$0 = th;
                        c13002.label = 5;
                        if (BuildersKt.withContext(nonCancellable, anonymousClass3, c13002) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw th;
                    }
                }
                Outcome outcome2 = (Outcome) objWithTimeout;
                NonCancellable nonCancellable4 = NonCancellable.INSTANCE;
                AnonymousClass3 anonymousClass6 = new AnonymousClass3(null);
                c13002.L$0 = outcome2;
                c13002.label = 2;
                return BuildersKt.withContext(nonCancellable4, anonymousClass6, c13002) == coroutine_suspended ? coroutine_suspended : outcome2;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (TimeoutCancellationException unused2) {
            r4 = r7;
            r19 = r11;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e4) {
            e = e4;
            r3 = r7;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$enrich$2, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$enrich$2", f = "ElementProbe.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome>, Object> {
        final /* synthetic */ ScreenSnapshot $page;
        final /* synthetic */ String $refNodes;
        final /* synthetic */ double $scale;
        final /* synthetic */ long $started;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ScreenSnapshot screenSnapshot, String str, double d, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$page = screenSnapshot;
            this.$refNodes = str;
            this.$scale = d;
            this.$started = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ElementProbe.this.new AnonymousClass2(this.$page, this.$refNodes, this.$scale, this.$started, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ElementProbe.this.run(this.$page, this.$refNodes, this.$scale, this.$started, this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$enrich$3, reason: invalid class name */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$enrich$3", f = "ElementProbe.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JsonObject>>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ElementProbe.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JsonObject>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<JsonObject>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<JsonObject>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$enrich$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: ElementProbe.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$enrich$3$1", f = "ElementProbe.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends JsonObject>>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ElementProbe this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ElementProbe elementProbe, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = elementProbe;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends JsonObject>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<JsonObject>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<JsonObject>> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM9749constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ElementProbe elementProbe = this.this$0;
                        Result.Companion companion = Result.INSTANCE;
                        CdpSession cdpSession = elementProbe.session;
                        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "objectGroup", ElementProbe.GROUP);
                        Unit unit = Unit.INSTANCE;
                        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                        this.label = 1;
                        obj = CdpSession.send$default(cdpSession, "Runtime.releaseObjectGroup", jsonObjectBuild, null, 300L, this, 4, null);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl((JsonObject) obj);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m9748boximpl(objM9749constructorimpl);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(300L, new AnonymousClass1(ElementProbe.this, null), this);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Outcome$Fused;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$run$2", f = "ElementProbe.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {88, 90, 97, MlKitException.NOT_ENOUGH_SPACE, MlKitException.NOT_ENOUGH_SPACE, 114, 115}, m = "invokeSuspend", n = {"$this$coroutineScope", "frames", "mainAx", "$this$coroutineScope", "mainAx", "refs", "tIds", "$this$coroutineScope", "mainAx", "refs", "frameList", "owners", "tIds", "$this$coroutineScope", "refs", "frameList", "owners", "pageIds", "wanted", "tIds", "$this$coroutineScope", "refs", "frameList", "owners", "pageIds", "wanted", "tIds", "frameList", "owners", "pageIds", "wanted", "ax", "candidates", "anchors", "heard", "tIds", "tAx", "frameList", "owners", "pageIds", "wanted", "ax", "candidates", "anchors", "boxes", "tIds", "tAx"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1"})
    static final class C13082 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome.Fused>, Object> {
        final /* synthetic */ ScreenSnapshot $page;
        final /* synthetic */ String $refNodes;
        final /* synthetic */ double $scale;
        final /* synthetic */ long $started;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13082(String str, ScreenSnapshot screenSnapshot, long j, double d, Continuation<? super C13082> continuation) {
            super(2, continuation);
            this.$refNodes = str;
            this.$page = screenSnapshot;
            this.$started = j;
            this.$scale = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13082 c13082 = ElementProbe.this.new C13082(this.$refNodes, this.$page, this.$started, this.$scale, continuation);
            c13082.L$0 = obj;
            return c13082;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome.Fused> continuation) {
            return ((C13082) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x05f3  */
        /* JADX WARN: Code duplicated, block: B:106:0x0647  */
        /* JADX WARN: Code duplicated, block: B:112:0x0682  */
        /* JADX WARN: Code duplicated, block: B:114:0x06a4  */
        /* JADX WARN: Code duplicated, block: B:115:0x06a9  */
        /* JADX WARN: Code duplicated, block: B:120:0x06c9  */
        /* JADX WARN: Code duplicated, block: B:123:0x06d3  */
        /* JADX WARN: Code duplicated, block: B:126:0x06dd  */
        /* JADX WARN: Code duplicated, block: B:136:0x05f6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:138:0x065f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:140:0x0641 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:142:0x06ac A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:145:0x067c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:148:0x06e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x06d7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:156:0x043a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:163:0x01a6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:166:0x0194 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:169:0x01f5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:172:0x01de A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:19:0x017e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x017f  */
        /* JADX WARN: Code duplicated, block: B:24:0x019a  */
        /* JADX WARN: Code duplicated, block: B:32:0x01e4  */
        /* JADX WARN: Code duplicated, block: B:38:0x021f A[LOOP:13: B:36:0x0219->B:38:0x021f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:41:0x026c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x026d  */
        /* JADX WARN: Code duplicated, block: B:46:0x0281 A[LOOP:9: B:44:0x027b->B:46:0x0281, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:50:0x02bc A[LOOP:10: B:48:0x02b6->B:50:0x02bc, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:53:0x0321 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x0322  */
        /* JADX WARN: Code duplicated, block: B:58:0x0346 A[LOOP:8: B:56:0x0340->B:58:0x0346, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x038c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:62:0x038d  */
        /* JADX WARN: Code duplicated, block: B:66:0x03f2  */
        /* JADX WARN: Code duplicated, block: B:68:0x0402  */
        /* JADX WARN: Code duplicated, block: B:69:0x042c  */
        /* JADX WARN: Code duplicated, block: B:71:0x0437  */
        /* JADX WARN: Code duplicated, block: B:76:0x046a A[LOOP:6: B:74:0x0464->B:76:0x046a, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:80:0x04b8 A[LOOP:7: B:78:0x04b2->B:80:0x04b8, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:83:0x050c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:84:0x050d  */
        /* JADX WARN: Code duplicated, block: B:87:0x0542 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x0543  */
        /* JADX WARN: Code duplicated, block: B:92:0x0586 A[LOOP:0: B:90:0x0580->B:92:0x0586, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:96:0x05bf  */
        /* JADX WARN: Code duplicated, block: B:98:0x05db  */
        /* JADX WARN: Code duplicated, block: B:99:0x05ee  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Deferred deferredAsync$default;
            Object objRefs;
            CoroutineScope coroutineScope;
            Deferred deferred;
            List list;
            long jMs;
            Object objAwait;
            Deferred deferred2;
            CoroutineScope coroutineScope2;
            List<Ref> list2;
            long j;
            List list3;
            HashMap map;
            Set set;
            ArrayList arrayList;
            ElementProbe elementProbe;
            ArrayList arrayList2;
            Iterator it;
            HashMap map2;
            Object objAwaitAll;
            CoroutineScope coroutineScope3;
            HashMap map3;
            ArrayList arrayList3;
            Iterator it2;
            ArrayList arrayList4;
            List listFramesToRead;
            Object objAwait2;
            List list4;
            CoroutineScope coroutineScope4;
            List list5;
            List list6;
            List list7;
            Collection collection;
            ElementProbe elementProbe2;
            ArrayList arrayList5;
            Iterator it3;
            Object objAwaitAll2;
            HashMap map4;
            Collection collection2;
            List<ElementFusion.AxNode> listPlus;
            long jMs2;
            ElementFusion.Input input;
            List<ElementFusion.Candidate> listCandidates;
            ArrayList arrayList6;
            Iterator it4;
            long j2;
            Map map5;
            ElementProbe elementProbe3;
            ArrayList arrayList7;
            Iterator<T> it5;
            ElementProbe elementProbe4;
            ArrayList arrayList8;
            Iterator<T> it6;
            ArrayList arrayList9;
            List<ElementFusion.Candidate> list8;
            Object objAwaitAll3;
            Object obj2;
            List list9;
            Map map6;
            List<ElementFusion.AxNode> list10;
            List list11;
            long j3;
            List list12;
            HashMap map7;
            long j4;
            ElementFusion.Candidate candidate;
            Integer backendId;
            Pair pair;
            List listFilterNotNull;
            long j5;
            Object objAwaitAll4;
            long j6;
            List list13;
            Map map8;
            List<ElementFusion.Candidate> list14;
            long j7;
            LinkedHashMap linkedHashMap;
            Iterator it7;
            ArrayList arrayList10;
            Iterator it8;
            ElementFusion.Result resultFuse;
            LinkedHashMap linkedHashMap2;
            ArrayList arrayList11;
            List list15;
            Iterator it9;
            String str;
            Anchor anchor;
            Pair pair2;
            int iIntValue;
            Boolean onTop;
            Pair pair3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Continuation continuation = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope5 = (CoroutineScope) this.L$0;
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope5, null, null, new ElementProbe$run$2$frames$1(ElementProbe.this, null), 3, null);
                    Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope5, null, null, new ElementProbe$run$2$mainAx$1(deferredAsync$default, ElementProbe.this, null), 3, null);
                    this.L$0 = coroutineScope5;
                    this.L$1 = deferredAsync$default;
                    this.L$2 = deferredAsync$default2;
                    this.label = 1;
                    objRefs = ElementProbe.this.refs(this.$refNodes, this.$page.getElements().size(), this);
                    if (objRefs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope5;
                    deferred = deferredAsync$default2;
                    list = (List) objRefs;
                    jMs = ElementProbe.INSTANCE.ms(this.$started);
                    this.L$0 = coroutineScope;
                    this.L$1 = deferred;
                    this.L$2 = list;
                    this.J$0 = jMs;
                    this.label = 2;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deferred2 = deferred;
                    coroutineScope2 = coroutineScope;
                    list2 = list;
                    j = jMs;
                    list3 = (List) objAwait;
                    map = new HashMap();
                    for (Ref ref : list2) {
                        if (ref.getBackendId() == null && ref.getFrameId() != null) {
                            map.put(ref.getBackendId(), ref.getFrameId());
                        }
                    }
                    Collection collectionValues = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    set = CollectionsKt.toSet(collectionValues);
                    List listDrop = CollectionsKt.drop(list3, 1);
                    arrayList = new ArrayList();
                    for (Object obj3 : listDrop) {
                        if (!set.contains(((ElementFusion.Frame) obj3).getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    List listTake = CollectionsKt.take(arrayList, 12);
                    elementProbe = ElementProbe.this;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                    it = listTake.iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList12 = arrayList2;
                        arrayList12.add(BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new ElementProbe$run$2$3$1(elementProbe, (ElementFusion.Frame) it.next(), continuation), 3, null));
                        arrayList2 = arrayList12;
                        map = map;
                        elementProbe = elementProbe;
                        continuation = null;
                    }
                    map2 = map;
                    this.L$0 = coroutineScope2;
                    this.L$1 = deferred2;
                    this.L$2 = list2;
                    this.L$3 = list3;
                    this.L$4 = map2;
                    this.J$0 = j;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope3 = coroutineScope2;
                    map3 = map2;
                    for (Pair pair4 : CollectionsKt.filterNotNull((Iterable) objAwaitAll)) {
                        map3.put(Boxing.boxInt(((Number) pair4.component1()).intValue()), (String) pair4.component2());
                    }
                    List list16 = list2;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list16, 10));
                    it2 = list16.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Ref) it2.next()).getBackendId());
                    }
                    arrayList4 = arrayList3;
                    listFramesToRead = ElementProbe.this.framesToRead(new ElementFusion.Input(this.$page.getElements(), arrayList4, map3, list3, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null), list3);
                    this.L$0 = coroutineScope3;
                    this.L$1 = list2;
                    this.L$2 = list3;
                    this.L$3 = map3;
                    this.L$4 = arrayList4;
                    this.L$5 = listFramesToRead;
                    this.J$0 = j;
                    this.label = 4;
                    objAwait2 = deferred2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = list2;
                    coroutineScope4 = coroutineScope3;
                    list5 = list3;
                    list6 = arrayList4;
                    list7 = listFramesToRead;
                    collection = (Collection) objAwait2;
                    List list17 = list7;
                    elementProbe2 = ElementProbe.this;
                    arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list17, 10));
                    for (it3 = list17.iterator(); it3.hasNext(); it3 = it3) {
                        arrayList5.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, (String) it3.next(), null), 3, null));
                    }
                    this.L$0 = coroutineScope4;
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = map3;
                    this.L$4 = list6;
                    this.L$5 = list7;
                    this.L$6 = collection;
                    this.J$0 = j;
                    this.label = 5;
                    objAwaitAll2 = AwaitKt.awaitAll(arrayList5, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map4 = map3;
                    collection2 = collection;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list18 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list18.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue2 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue2), new Anchor(iIntValue2, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj4 = coroutine_suspended;
                    List<ElementFusion.Candidate> list19 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list18, 10));
                    it5 = list18.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList13 = arrayList7;
                    List<Integer> listListenerProbes = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes, 10));
                    it6 = listListenerProbes.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list19;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList13, this);
                    obj2 = obj4;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j8 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j8;
                    Set set2 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements = this.$page.getElements();
                    HashMap map9 = map7;
                    List list20 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list20, 10)), 16));
                    it7 = list20.iterator();
                    while (it7.hasNext()) {
                        Pair pair5 = (Pair) it7.next();
                        Iterator it10 = it7;
                        Pair pair6 = TuplesKt.to(pair5.getFirst(), ((Placed) pair5.getSecond()).getBox());
                        linkedHashMap.put(pair6.getFirst(), pair6.getSecond());
                        it7 = it10;
                    }
                    arrayList10 = new ArrayList();
                    for (it8 = list20.iterator(); it8.hasNext(); it8 = it8) {
                        Pair pair7 = (Pair) it8.next();
                        iIntValue = ((Number) pair7.component1()).intValue();
                        onTop = ((Placed) pair7.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j9 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements, list12, map9, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set2, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Integer> entry : backendIds.entrySet()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map10 = MapsKt.toMap(arrayList11);
                    int size = this.$page.getElements().size();
                    list15 = list12;
                    int i = 0;
                    if ((list15 instanceof Collection) || !list15.isEmpty()) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map10, "els=" + size + " matched=" + i + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map10.size() + " listeners=" + set2.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j9 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 1:
                    deferred = (Deferred) this.L$2;
                    deferredAsync$default = (Deferred) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objRefs = obj;
                    list = (List) objRefs;
                    jMs = ElementProbe.INSTANCE.ms(this.$started);
                    this.L$0 = coroutineScope;
                    this.L$1 = deferred;
                    this.L$2 = list;
                    this.J$0 = jMs;
                    this.label = 2;
                    objAwait = deferredAsync$default.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deferred2 = deferred;
                    coroutineScope2 = coroutineScope;
                    list2 = list;
                    j = jMs;
                    list3 = (List) objAwait;
                    map = new HashMap();
                    while (r10.hasNext()) {
                        if (ref.getBackendId() == null) {
                        }
                    }
                    Collection collectionValues2 = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                    set = CollectionsKt.toSet(collectionValues2);
                    List listDrop2 = CollectionsKt.drop(list3, 1);
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        if (!set.contains(((ElementFusion.Frame) obj3).getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    List listTake2 = CollectionsKt.take(arrayList, 12);
                    elementProbe = ElementProbe.this;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
                    it = listTake2.iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList14 = arrayList2;
                        arrayList14.add(BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new ElementProbe$run$2$3$1(elementProbe, (ElementFusion.Frame) it.next(), continuation), 3, null));
                        arrayList2 = arrayList14;
                        map = map;
                        elementProbe = elementProbe;
                        continuation = null;
                    }
                    map2 = map;
                    this.L$0 = coroutineScope2;
                    this.L$1 = deferred2;
                    this.L$2 = list2;
                    this.L$3 = list3;
                    this.L$4 = map2;
                    this.J$0 = j;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope3 = coroutineScope2;
                    map3 = map2;
                    while (r3.hasNext()) {
                        map3.put(Boxing.boxInt(((Number) pair4.component1()).intValue()), (String) pair4.component2());
                    }
                    List list110 = list2;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list110, 10));
                    it2 = list110.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Ref) it2.next()).getBackendId());
                    }
                    arrayList4 = arrayList3;
                    listFramesToRead = ElementProbe.this.framesToRead(new ElementFusion.Input(this.$page.getElements(), arrayList4, map3, list3, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null), list3);
                    this.L$0 = coroutineScope3;
                    this.L$1 = list2;
                    this.L$2 = list3;
                    this.L$3 = map3;
                    this.L$4 = arrayList4;
                    this.L$5 = listFramesToRead;
                    this.J$0 = j;
                    this.label = 4;
                    objAwait2 = deferred2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = list2;
                    coroutineScope4 = coroutineScope3;
                    list5 = list3;
                    list6 = arrayList4;
                    list7 = listFramesToRead;
                    collection = (Collection) objAwait2;
                    List list111 = list7;
                    elementProbe2 = ElementProbe.this;
                    arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list111, 10));
                    while (it3.hasNext()) {
                        arrayList5.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, (String) it3.next(), null), 3, null));
                    }
                    this.L$0 = coroutineScope4;
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = map3;
                    this.L$4 = list6;
                    this.L$5 = list7;
                    this.L$6 = collection;
                    this.J$0 = j;
                    this.label = 5;
                    objAwaitAll2 = AwaitKt.awaitAll(arrayList5, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map4 = map3;
                    collection2 = collection;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list112 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list112.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue3 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue3), new Anchor(iIntValue3, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj5 = coroutine_suspended;
                    List<ElementFusion.Candidate> list113 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list112, 10));
                    it5 = list112.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList15 = arrayList7;
                    List<Integer> listListenerProbes2 = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes2, 10));
                    it6 = listListenerProbes2.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list113;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList15, this);
                    obj2 = obj5;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j10 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j10;
                    Set set3 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements2 = this.$page.getElements();
                    HashMap map11 = map7;
                    List list21 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list21, 10)), 16));
                    it7 = list21.iterator();
                    while (it7.hasNext()) {
                        Pair pair8 = (Pair) it7.next();
                        Iterator it11 = it7;
                        Pair pair9 = TuplesKt.to(pair8.getFirst(), ((Placed) pair8.getSecond()).getBox());
                        linkedHashMap.put(pair9.getFirst(), pair9.getSecond());
                        it7 = it11;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair10 = (Pair) it8.next();
                        iIntValue = ((Number) pair10.component1()).intValue();
                        onTop = ((Placed) pair10.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j11 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements2, list12, map11, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set3, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds2 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map12 = MapsKt.toMap(arrayList11);
                    int size2 = this.$page.getElements().size();
                    list15 = list12;
                    int i2 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map12, "els=" + size2 + " matched=" + i2 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map12.size() + " listeners=" + set3.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j11 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 2:
                    j = this.J$0;
                    List list22 = (List) this.L$2;
                    Deferred deferred3 = (Deferred) this.L$1;
                    CoroutineScope coroutineScope6 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    deferred2 = deferred3;
                    objAwait = obj;
                    list2 = list22;
                    coroutineScope2 = coroutineScope6;
                    list3 = (List) objAwait;
                    map = new HashMap();
                    while (r10.hasNext()) {
                        if (ref.getBackendId() == null) {
                        }
                    }
                    Collection collectionValues3 = map.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
                    set = CollectionsKt.toSet(collectionValues3);
                    List listDrop3 = CollectionsKt.drop(list3, 1);
                    arrayList = new ArrayList();
                    while (r11.hasNext()) {
                        if (!set.contains(((ElementFusion.Frame) obj3).getId())) {
                            arrayList.add(obj3);
                        }
                    }
                    List listTake3 = CollectionsKt.take(arrayList, 12);
                    elementProbe = ElementProbe.this;
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake3, 10));
                    it = listTake3.iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList16 = arrayList2;
                        arrayList16.add(BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new ElementProbe$run$2$3$1(elementProbe, (ElementFusion.Frame) it.next(), continuation), 3, null));
                        arrayList2 = arrayList16;
                        map = map;
                        elementProbe = elementProbe;
                        continuation = null;
                    }
                    map2 = map;
                    this.L$0 = coroutineScope2;
                    this.L$1 = deferred2;
                    this.L$2 = list2;
                    this.L$3 = list3;
                    this.L$4 = map2;
                    this.J$0 = j;
                    this.label = 3;
                    objAwaitAll = AwaitKt.awaitAll(arrayList2, this);
                    if (objAwaitAll == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope3 = coroutineScope2;
                    map3 = map2;
                    while (r3.hasNext()) {
                        map3.put(Boxing.boxInt(((Number) pair4.component1()).intValue()), (String) pair4.component2());
                    }
                    List list114 = list2;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list114, 10));
                    it2 = list114.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Ref) it2.next()).getBackendId());
                    }
                    arrayList4 = arrayList3;
                    listFramesToRead = ElementProbe.this.framesToRead(new ElementFusion.Input(this.$page.getElements(), arrayList4, map3, list3, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null), list3);
                    this.L$0 = coroutineScope3;
                    this.L$1 = list2;
                    this.L$2 = list3;
                    this.L$3 = map3;
                    this.L$4 = arrayList4;
                    this.L$5 = listFramesToRead;
                    this.J$0 = j;
                    this.label = 4;
                    objAwait2 = deferred2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = list2;
                    coroutineScope4 = coroutineScope3;
                    list5 = list3;
                    list6 = arrayList4;
                    list7 = listFramesToRead;
                    collection = (Collection) objAwait2;
                    List list115 = list7;
                    elementProbe2 = ElementProbe.this;
                    arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list115, 10));
                    while (it3.hasNext()) {
                        arrayList5.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, (String) it3.next(), null), 3, null));
                    }
                    this.L$0 = coroutineScope4;
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = map3;
                    this.L$4 = list6;
                    this.L$5 = list7;
                    this.L$6 = collection;
                    this.J$0 = j;
                    this.label = 5;
                    objAwaitAll2 = AwaitKt.awaitAll(arrayList5, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map4 = map3;
                    collection2 = collection;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list116 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list116.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue4 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue4), new Anchor(iIntValue4, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj6 = coroutine_suspended;
                    List<ElementFusion.Candidate> list117 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list116, 10));
                    it5 = list116.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList17 = arrayList7;
                    List<Integer> listListenerProbes3 = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes3, 10));
                    it6 = listListenerProbes3.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list117;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList17, this);
                    obj2 = obj6;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j12 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j12;
                    Set set4 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements3 = this.$page.getElements();
                    HashMap map13 = map7;
                    List list23 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list23, 10)), 16));
                    it7 = list23.iterator();
                    while (it7.hasNext()) {
                        Pair pair11 = (Pair) it7.next();
                        Iterator it12 = it7;
                        Pair pair12 = TuplesKt.to(pair11.getFirst(), ((Placed) pair11.getSecond()).getBox());
                        linkedHashMap.put(pair12.getFirst(), pair12.getSecond());
                        it7 = it12;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair13 = (Pair) it8.next();
                        iIntValue = ((Number) pair13.component1()).intValue();
                        onTop = ((Placed) pair13.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j13 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements3, list12, map13, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set4, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds3 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map14 = MapsKt.toMap(arrayList11);
                    int size3 = this.$page.getElements().size();
                    list15 = list12;
                    int i3 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map14, "els=" + size3 + " matched=" + i3 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map14.size() + " listeners=" + set4.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j13 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 3:
                    j = this.J$0;
                    map3 = (HashMap) this.L$4;
                    list3 = (List) this.L$3;
                    list2 = (List) this.L$2;
                    deferred2 = (Deferred) this.L$1;
                    coroutineScope3 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitAll = obj;
                    while (r3.hasNext()) {
                        map3.put(Boxing.boxInt(((Number) pair4.component1()).intValue()), (String) pair4.component2());
                    }
                    List list118 = list2;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list118, 10));
                    it2 = list118.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((Ref) it2.next()).getBackendId());
                    }
                    arrayList4 = arrayList3;
                    listFramesToRead = ElementProbe.this.framesToRead(new ElementFusion.Input(this.$page.getElements(), arrayList4, map3, list3, CollectionsKt.emptyList(), null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null), list3);
                    this.L$0 = coroutineScope3;
                    this.L$1 = list2;
                    this.L$2 = list3;
                    this.L$3 = map3;
                    this.L$4 = arrayList4;
                    this.L$5 = listFramesToRead;
                    this.J$0 = j;
                    this.label = 4;
                    objAwait2 = deferred2.await(this);
                    if (objAwait2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list4 = list2;
                    coroutineScope4 = coroutineScope3;
                    list5 = list3;
                    list6 = arrayList4;
                    list7 = listFramesToRead;
                    collection = (Collection) objAwait2;
                    List list119 = list7;
                    elementProbe2 = ElementProbe.this;
                    arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list119, 10));
                    while (it3.hasNext()) {
                        arrayList5.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, (String) it3.next(), null), 3, null));
                    }
                    this.L$0 = coroutineScope4;
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = map3;
                    this.L$4 = list6;
                    this.L$5 = list7;
                    this.L$6 = collection;
                    this.J$0 = j;
                    this.label = 5;
                    objAwaitAll2 = AwaitKt.awaitAll(arrayList5, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map4 = map3;
                    collection2 = collection;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list1110 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list1110.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue5 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue5), new Anchor(iIntValue5, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj7 = coroutine_suspended;
                    List<ElementFusion.Candidate> list1111 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1110, 10));
                    it5 = list1110.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList18 = arrayList7;
                    List<Integer> listListenerProbes4 = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes4, 10));
                    it6 = listListenerProbes4.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list1111;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList18, this);
                    obj2 = obj7;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j14 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j14;
                    Set set5 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements4 = this.$page.getElements();
                    HashMap map15 = map7;
                    List list24 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list24, 10)), 16));
                    it7 = list24.iterator();
                    while (it7.hasNext()) {
                        Pair pair14 = (Pair) it7.next();
                        Iterator it13 = it7;
                        Pair pair15 = TuplesKt.to(pair14.getFirst(), ((Placed) pair14.getSecond()).getBox());
                        linkedHashMap.put(pair15.getFirst(), pair15.getSecond());
                        it7 = it13;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair16 = (Pair) it8.next();
                        iIntValue = ((Number) pair16.component1()).intValue();
                        onTop = ((Placed) pair16.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j15 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements4, list12, map15, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set5, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds4 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map16 = MapsKt.toMap(arrayList11);
                    int size4 = this.$page.getElements().size();
                    list15 = list12;
                    int i4 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map16, "els=" + size4 + " matched=" + i4 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map16.size() + " listeners=" + set5.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j15 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 4:
                    j = this.J$0;
                    List list25 = (List) this.L$5;
                    List list26 = (List) this.L$4;
                    HashMap map17 = (HashMap) this.L$3;
                    List list27 = (List) this.L$2;
                    List list28 = (List) this.L$1;
                    CoroutineScope coroutineScope7 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    coroutineScope4 = coroutineScope7;
                    list4 = list28;
                    list5 = list27;
                    objAwait2 = obj;
                    list7 = list25;
                    map3 = map17;
                    list6 = list26;
                    collection = (Collection) objAwait2;
                    List list1112 = list7;
                    elementProbe2 = ElementProbe.this;
                    arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1112, 10));
                    while (it3.hasNext()) {
                        arrayList5.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$ax$1$1(elementProbe2, (String) it3.next(), null), 3, null));
                    }
                    this.L$0 = coroutineScope4;
                    this.L$1 = list4;
                    this.L$2 = list5;
                    this.L$3 = map3;
                    this.L$4 = list6;
                    this.L$5 = list7;
                    this.L$6 = collection;
                    this.J$0 = j;
                    this.label = 5;
                    objAwaitAll2 = AwaitKt.awaitAll(arrayList5, this);
                    if (objAwaitAll2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    map4 = map3;
                    collection2 = collection;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list1113 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list1113.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue6 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue6), new Anchor(iIntValue6, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj8 = coroutine_suspended;
                    List<ElementFusion.Candidate> list1114 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1113, 10));
                    it5 = list1113.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList19 = arrayList7;
                    List<Integer> listListenerProbes5 = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes5, 10));
                    it6 = listListenerProbes5.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list1114;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList19, this);
                    obj2 = obj8;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j16 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j16;
                    Set set6 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements5 = this.$page.getElements();
                    HashMap map18 = map7;
                    List list29 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list29, 10)), 16));
                    it7 = list29.iterator();
                    while (it7.hasNext()) {
                        Pair pair17 = (Pair) it7.next();
                        Iterator it14 = it7;
                        Pair pair18 = TuplesKt.to(pair17.getFirst(), ((Placed) pair17.getSecond()).getBox());
                        linkedHashMap.put(pair18.getFirst(), pair18.getSecond());
                        it7 = it14;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair19 = (Pair) it8.next();
                        iIntValue = ((Number) pair19.component1()).intValue();
                        onTop = ((Placed) pair19.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j17 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements5, list12, map18, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set6, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds5 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map19 = MapsKt.toMap(arrayList11);
                    int size5 = this.$page.getElements().size();
                    list15 = list12;
                    int i5 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map19, "els=" + size5 + " matched=" + i5 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map19.size() + " listeners=" + set6.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j17 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 5:
                    j = this.J$0;
                    collection2 = (Collection) this.L$6;
                    list7 = (List) this.L$5;
                    list6 = (List) this.L$4;
                    map4 = (HashMap) this.L$3;
                    list5 = (List) this.L$2;
                    list4 = (List) this.L$1;
                    coroutineScope4 = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitAll2 = obj;
                    listPlus = CollectionsKt.plus(collection2, (Iterable) CollectionsKt.flatten((Iterable) objAwaitAll2));
                    jMs2 = ElementProbe.INSTANCE.ms(this.$started);
                    input = new ElementFusion.Input(this.$page.getElements(), list6, map4, list5, listPlus, null, null, null, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2272, null);
                    listCandidates = ElementFusion.INSTANCE.candidates(input);
                    List<ElementFusion.Candidate> list1115 = listCandidates;
                    arrayList6 = new ArrayList();
                    it4 = list1115.iterator();
                    while (it4.hasNext()) {
                        candidate = (ElementFusion.Candidate) it4.next();
                        backendId = candidate.getNode().getBackendId();
                        if (backendId != null) {
                            int iIntValue7 = backendId.intValue();
                            pair = TuplesKt.to(Boxing.boxInt(iIntValue7), new Anchor(iIntValue7, ElementFusion.INSTANCE.subtreeIds(listPlus, candidate.getNode()), candidate.getOwnerId()));
                        } else {
                            pair = null;
                        }
                        if (pair != null) {
                            arrayList6.add(pair);
                        }
                        it4 = it4;
                        coroutine_suspended = coroutine_suspended;
                        j = j;
                        listCandidates = listCandidates;
                    }
                    Object obj9 = coroutine_suspended;
                    List<ElementFusion.Candidate> list1116 = listCandidates;
                    j2 = j;
                    map5 = MapsKt.toMap(arrayList6);
                    elementProbe3 = ElementProbe.this;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1115, 10));
                    it5 = list1115.iterator();
                    while (it5.hasNext()) {
                        arrayList7.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$placed$1$1((ElementFusion.Candidate) it5.next(), elementProbe3, map5, input, null), 3, null));
                    }
                    ArrayList arrayList110 = arrayList7;
                    List<Integer> listListenerProbes6 = ElementFusion.INSTANCE.listenerProbes(input);
                    elementProbe4 = ElementProbe.this;
                    arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListenerProbes6, 10));
                    it6 = listListenerProbes6.iterator();
                    while (it6.hasNext()) {
                        arrayList8.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, null, null, new ElementProbe$run$2$heard$1$1(list4, ((Number) it6.next()).intValue(), elementProbe4, null), 3, null));
                    }
                    arrayList9 = arrayList8;
                    this.L$0 = list5;
                    this.L$1 = map4;
                    this.L$2 = list6;
                    this.L$3 = list7;
                    this.L$4 = listPlus;
                    list8 = list1116;
                    this.L$5 = list8;
                    this.L$6 = map5;
                    this.L$7 = arrayList9;
                    this.J$0 = j2;
                    this.J$1 = jMs2;
                    this.label = 6;
                    objAwaitAll3 = AwaitKt.awaitAll(arrayList110, this);
                    obj2 = obj9;
                    if (objAwaitAll3 == obj2) {
                        return obj2;
                    }
                    list9 = list5;
                    map6 = map5;
                    list10 = listPlus;
                    list11 = list7;
                    j3 = jMs2;
                    list12 = list6;
                    map7 = map4;
                    j4 = j2;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j18 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j18;
                    Set set7 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements6 = this.$page.getElements();
                    HashMap map110 = map7;
                    List list210 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list210, 10)), 16));
                    it7 = list210.iterator();
                    while (it7.hasNext()) {
                        Pair pair110 = (Pair) it7.next();
                        Iterator it15 = it7;
                        Pair pair111 = TuplesKt.to(pair110.getFirst(), ((Placed) pair110.getSecond()).getBox());
                        linkedHashMap.put(pair111.getFirst(), pair111.getSecond());
                        it7 = it15;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair112 = (Pair) it8.next();
                        iIntValue = ((Number) pair112.component1()).intValue();
                        onTop = ((Placed) pair112.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j19 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements6, list12, map110, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set7, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds6 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map111 = MapsKt.toMap(arrayList11);
                    int size6 = this.$page.getElements().size();
                    list15 = list12;
                    int i6 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map111, "els=" + size6 + " matched=" + i6 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map111.size() + " listeners=" + set7.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j19 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 6:
                    long j20 = this.J$1;
                    j4 = this.J$0;
                    List list30 = (List) this.L$7;
                    map6 = (Map) this.L$6;
                    List<ElementFusion.Candidate> list31 = (List) this.L$5;
                    List<ElementFusion.AxNode> list32 = (List) this.L$4;
                    List list33 = (List) this.L$3;
                    List list34 = (List) this.L$2;
                    HashMap map20 = (HashMap) this.L$1;
                    List list35 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwaitAll3 = obj;
                    arrayList9 = list30;
                    obj2 = coroutine_suspended;
                    j3 = j20;
                    list8 = list31;
                    list10 = list32;
                    list11 = list33;
                    list12 = list34;
                    map7 = map20;
                    list9 = list35;
                    listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll3);
                    this.L$0 = list9;
                    this.L$1 = map7;
                    this.L$2 = list12;
                    this.L$3 = list11;
                    this.L$4 = list10;
                    this.L$5 = list8;
                    this.L$6 = map6;
                    this.L$7 = listFilterNotNull;
                    this.J$0 = j4;
                    this.J$1 = j3;
                    j5 = j3;
                    this.label = 7;
                    objAwaitAll4 = AwaitKt.awaitAll(arrayList9, this);
                    if (objAwaitAll4 == obj2) {
                        return obj2;
                    }
                    j6 = j5;
                    long j110 = j4;
                    list13 = listFilterNotNull;
                    map8 = map6;
                    list14 = list8;
                    j7 = j110;
                    Set set8 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements7 = this.$page.getElements();
                    HashMap map112 = map7;
                    List list211 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list211, 10)), 16));
                    it7 = list211.iterator();
                    while (it7.hasNext()) {
                        Pair pair113 = (Pair) it7.next();
                        Iterator it16 = it7;
                        Pair pair114 = TuplesKt.to(pair113.getFirst(), ((Placed) pair113.getSecond()).getBox());
                        linkedHashMap.put(pair114.getFirst(), pair114.getSecond());
                        it7 = it16;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair115 = (Pair) it8.next();
                        iIntValue = ((Number) pair115.component1()).intValue();
                        onTop = ((Placed) pair115.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j111 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements7, list12, map112, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set8, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds7 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map113 = MapsKt.toMap(arrayList11);
                    int size7 = this.$page.getElements().size();
                    list15 = list12;
                    int i7 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map113, "els=" + size7 + " matched=" + i7 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map113.size() + " listeners=" + set8.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j111 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                case 7:
                    long j21 = this.J$1;
                    j7 = this.J$0;
                    list13 = (List) this.L$7;
                    map8 = (Map) this.L$6;
                    list14 = (List) this.L$5;
                    list10 = (List) this.L$4;
                    list11 = (List) this.L$3;
                    list12 = (List) this.L$2;
                    map7 = (HashMap) this.L$1;
                    list9 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    j6 = j21;
                    objAwaitAll4 = obj;
                    Set set9 = CollectionsKt.toSet(CollectionsKt.filterNotNull((Iterable) objAwaitAll4));
                    List<UiElement> elements8 = this.$page.getElements();
                    HashMap map114 = map7;
                    List list212 = list13;
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list212, 10)), 16));
                    it7 = list212.iterator();
                    while (it7.hasNext()) {
                        Pair pair116 = (Pair) it7.next();
                        Iterator it17 = it7;
                        Pair pair117 = TuplesKt.to(pair116.getFirst(), ((Placed) pair116.getSecond()).getBox());
                        linkedHashMap.put(pair117.getFirst(), pair117.getSecond());
                        it7 = it17;
                    }
                    arrayList10 = new ArrayList();
                    while (it8.hasNext()) {
                        Pair pair118 = (Pair) it8.next();
                        iIntValue = ((Number) pair118.component1()).intValue();
                        onTop = ((Placed) pair118.component2()).getOnTop();
                        if (onTop != null) {
                            pair3 = TuplesKt.to(Boxing.boxInt(iIntValue), Boxing.boxBoolean(onTop.booleanValue()));
                        } else {
                            pair3 = null;
                        }
                        if (pair3 != null) {
                            arrayList10.add(pair3);
                        }
                    }
                    long j112 = j6;
                    resultFuse = ElementFusion.INSTANCE.fuse(new ElementFusion.Input(elements8, list12, map114, list9, list10, linkedHashMap, MapsKt.toMap(arrayList10), set9, this.$scale, this.$page.getWidth(), this.$page.getHeight(), 0, 2048, null));
                    Map<String, Integer> backendIds8 = resultFuse.getBackendIds();
                    linkedHashMap2 = new LinkedHashMap();
                    while (r3.hasNext()) {
                        if (resultFuse.getOrigins().get(entry.getKey()) == ElementFusion.Origin.AX) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    arrayList11 = new ArrayList();
                    while (r4.hasNext()) {
                        str = (String) entry2.getKey();
                        anchor = (Anchor) map8.get(Boxing.boxInt(((Number) entry2.getValue()).intValue()));
                        if (anchor != null) {
                            pair2 = TuplesKt.to(str, anchor);
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList11.add(pair2);
                        }
                    }
                    Map map115 = MapsKt.toMap(arrayList11);
                    int size8 = this.$page.getElements().size();
                    list15 = list12;
                    int i8 = 0;
                    if (list15 instanceof Collection) {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    } else {
                        it9 = list15.iterator();
                        while (it9.hasNext()) {
                            if (((Integer) it9.next()) == null) {
                            }
                        }
                    }
                    return new Outcome.Fused(resultFuse, map115, "els=" + size8 + " matched=" + i8 + " frames=" + list9.size() + "/" + (list11.size() + 1) + " ax=" + list10.size() + " candidates=" + list14.size() + " added=" + map115.size() + " listeners=" + set9.size() + " omitted=" + resultFuse.getOmitted() + " ms(ids=" + j7 + " ax=" + j112 + " total=" + ElementProbe.INSTANCE.ms(this.$started) + ")");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object run(ScreenSnapshot screenSnapshot, String str, double d, long j, Continuation<? super Outcome> continuation) {
        return CoroutineScopeKt.coroutineScope(new C13082(str, screenSnapshot, j, d, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> framesToRead(ElementFusion.Input input, List<ElementFusion.Frame> frames) {
        String str;
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Object obj : input.getPageIds()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Integer num = (Integer) obj;
            if (num != null && Intrinsics.areEqual(input.getPage().get(i).getRole(), "frame") && (str = input.getOwners().get(num)) != null) {
                hashSet.add(str);
            }
            i = i2;
        }
        List<ElementFusion.Frame> list = frames;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (ElementFusion.Frame frame : list) {
            Pair pair = TuplesKt.to(frame.getId(), frame.getParent());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        List listDrop = CollectionsKt.drop(list, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        Iterator it = listDrop.iterator();
        while (it.hasNext()) {
            arrayList.add(((ElementFusion.Frame) it.next()).getId());
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (framesToRead$underPlaceholder(hashSet, linkedHashMap, (String) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = arrayList3;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (!framesToRead$underPlaceholder(hashSet, linkedHashMap, (String) obj3)) {
                arrayList5.add(obj3);
            }
        }
        return CollectionsKt.take(CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5), 12);
    }

    private static final boolean framesToRead$underPlaceholder(HashSet<String> hashSet, Map<String, String> map, String str) {
        int i = 0;
        while (str != null) {
            int i2 = i + 1;
            if (i >= 32) {
                break;
            }
            if (hashSet.contains(str)) {
                return true;
            }
            str = map.get(str);
            i = i2;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$refs$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Ref;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$refs$2", f = "ElementProbe.kt", i = {0, 1}, l = {150, 162, 182}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope"}, s = {"L$0", "L$0"})
    static final class C13072 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Ref>>, Object> {
        final /* synthetic */ int $expected;
        final /* synthetic */ String $expression;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13072(int i, String str, Continuation<? super C13072> continuation) {
            super(2, continuation);
            this.$expected = i;
            this.$expression = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13072 c13072 = ElementProbe.this.new C13072(this.$expected, this.$expression, continuation);
            c13072.L$0 = obj;
            return c13072;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Ref>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Ref>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Ref>> continuation) {
            return ((C13072) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:33:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:35:0x0102  */
        /* JADX WARN: Code duplicated, block: B:38:0x0111  */
        /* JADX WARN: Code duplicated, block: B:40:0x011b  */
        /* JADX WARN: Code duplicated, block: B:41:0x011e  */
        /* JADX WARN: Code duplicated, block: B:50:0x0147  */
        /* JADX WARN: Code duplicated, block: B:51:0x014a  */
        /* JADX WARN: Code duplicated, block: B:53:0x014d  */
        /* JADX WARN: Code duplicated, block: B:56:0x015e  */
        /* JADX WARN: Code duplicated, block: B:58:0x0161  */
        /* JADX WARN: Code duplicated, block: B:59:0x0168  */
        /* JADX WARN: Code duplicated, block: B:63:0x0175  */
        /* JADX WARN: Code duplicated, block: B:66:0x0194 A[LOOP:1: B:64:0x018e->B:66:0x0194, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:69:0x01c1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:73:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Skip {
            CoroutineScope coroutineScope;
            Object objSend$default;
            String str;
            Object objSend$default2;
            Object obj2;
            JsonArray jsonArray;
            HashMap map;
            int size;
            int i;
            ElementProbe elementProbe;
            ArrayList arrayList;
            Iterator<Integer> it;
            Object objAwaitAll;
            JsonObject jsonObject;
            String str2;
            Integer intOrNull;
            Object obj3;
            JsonObject jsonObject2;
            String str3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                CdpSession cdpSession = ElementProbe.this.session;
                String str4 = this.$expression;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "expression", str4);
                JsonElementBuildersKt.put(jsonObjectBuilder, "returnByValue", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "objectGroup", ElementProbe.GROUP);
                JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.GROUP_KEY_SILENT, Boxing.boxBoolean(true));
                Unit unit = Unit.INSTANCE;
                this.L$0 = coroutineScope;
                this.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, "Runtime.evaluate", jsonObjectBuilder.build(), null, ElementProbe.this.callTimeoutMs, this, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objSend$default = obj;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objSend$default2 = obj;
                }
                obj2 = ((JsonObject) objSend$default2).get((Object) "result");
                if (obj2 instanceof JsonArray) {
                    jsonArray = (JsonArray) obj2;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null) {
                    throw new Skip("ref table unreadable");
                }
                map = new HashMap();
                for (JsonElement jsonElement : jsonArray) {
                    if (jsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) jsonElement;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null && (str2 = ElementProbe.INSTANCE.str(jsonObject, "name")) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
                        HashMap map2 = map;
                        Integer numBoxInt = Boxing.boxInt(intOrNull.intValue());
                        obj3 = jsonObject.get((Object) "value");
                        if (obj3 instanceof JsonObject) {
                            jsonObject2 = (JsonObject) obj3;
                        } else {
                            jsonObject2 = null;
                        }
                        if (jsonObject2 == null) {
                            str3 = null;
                        } else {
                            if (!Intrinsics.areEqual(ElementProbe.INSTANCE.str(jsonObject2, "subtype"), "node")) {
                                jsonObject2 = null;
                            }
                            if (jsonObject2 != null) {
                                str3 = ElementProbe.INSTANCE.str(jsonObject2, "objectId");
                            } else {
                                str3 = null;
                            }
                        }
                        map2.put(numBoxInt, str3);
                    }
                }
                size = map.size();
                i = this.$expected;
                if (size == i) {
                    throw new Skip("ref table has " + map.size() + " entries, page tree has " + this.$expected);
                }
                IntRange intRangeUntil = RangesKt.until(0, i);
                elementProbe = ElementProbe.this;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ElementProbe$refs$2$3$1(map, ((IntIterator) it).nextInt(), elementProbe, null), 3, null));
                }
                this.L$0 = null;
                this.label = 3;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitAll;
            }
            JsonObject jsonObject3 = (JsonObject) objSend$default;
            Object obj4 = jsonObject3.get((Object) "exceptionDetails");
            JsonObject jsonObject4 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
            if (jsonObject4 != null) {
                throw new CdpEvaluationException(jsonObject4);
            }
            Object obj5 = jsonObject3.get((Object) "result");
            JsonObject jsonObject5 = obj5 instanceof JsonObject ? (JsonObject) obj5 : null;
            if (jsonObject5 != null && (str = ElementProbe.INSTANCE.str(jsonObject5, "objectId")) != null) {
                CdpSession cdpSession2 = ElementProbe.this.session;
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, "objectId", str);
                JsonElementBuildersKt.put(jsonObjectBuilder2, "ownProperties", Boxing.boxBoolean(true));
                Unit unit2 = Unit.INSTANCE;
                this.L$0 = coroutineScope;
                this.label = 2;
                objSend$default2 = CdpSession.send$default(cdpSession2, "Runtime.getProperties", jsonObjectBuilder2.build(), null, ElementProbe.this.callTimeoutMs, this, 4, null);
                if (objSend$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj2 = ((JsonObject) objSend$default2).get((Object) "result");
                if (obj2 instanceof JsonArray) {
                    jsonArray = (JsonArray) obj2;
                } else {
                    jsonArray = null;
                }
                if (jsonArray != null) {
                    throw new Skip("ref table unreadable");
                }
                map = new HashMap();
                while (r3.hasNext()) {
                    if (jsonElement instanceof JsonObject) {
                        jsonObject = (JsonObject) jsonElement;
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        HashMap map3 = map;
                        Integer numBoxInt2 = Boxing.boxInt(intOrNull.intValue());
                        obj3 = jsonObject.get((Object) "value");
                        if (obj3 instanceof JsonObject) {
                            jsonObject2 = (JsonObject) obj3;
                        } else {
                            jsonObject2 = null;
                        }
                        if (jsonObject2 == null) {
                            str3 = null;
                        } else {
                            if (!Intrinsics.areEqual(ElementProbe.INSTANCE.str(jsonObject2, "subtype"), "node")) {
                                jsonObject2 = null;
                            }
                            if (jsonObject2 != null) {
                                str3 = ElementProbe.INSTANCE.str(jsonObject2, "objectId");
                            } else {
                                str3 = null;
                            }
                        }
                        map3.put(numBoxInt2, str3);
                    }
                }
                size = map.size();
                i = this.$expected;
                if (size == i) {
                    throw new Skip("ref table has " + map.size() + " entries, page tree has " + this.$expected);
                }
                IntRange intRangeUntil2 = RangesKt.until(0, i);
                elementProbe = ElementProbe.this;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil2, 10));
                it = intRangeUntil2.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ElementProbe$refs$2$3$1(map, ((IntIterator) it).nextInt(), elementProbe, null), 3, null));
                }
                this.L$0 = null;
                this.label = 3;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitAll;
            }
            throw new Skip("page script has no ref table");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object refs(String str, int i, Continuation<? super List<Ref>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C13072(i, str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object frameTree(Continuation<? super List<ElementFusion.Frame>> continuation) {
        C13021 c13021;
        if (continuation instanceof C13021) {
            c13021 = (C13021) continuation;
            if ((c13021.label & Integer.MIN_VALUE) != 0) {
                c13021.label -= Integer.MIN_VALUE;
            } else {
                c13021 = new C13021(continuation);
            }
        } else {
            c13021 = new C13021(continuation);
        }
        C13021 c13022 = c13021;
        Object objSend$default = c13022.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13022.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objSend$default);
            CdpSession cdpSession = this.session;
            long j = this.callTimeoutMs;
            c13022.label = 1;
            objSend$default = CdpSession.send$default(cdpSession, "Page.getFrameTree", null, null, j, c13022, 6, null);
            if (objSend$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSend$default);
        }
        Object obj = ((JsonObject) objSend$default).get((Object) "frameTree");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        return jsonObject == null ? CollectionsKt.emptyList() : INSTANCE.parseFrameTree(jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object frameOwner(String str, Continuation<? super Integer> continuation) {
        C13011 c13011;
        Object objM9749constructorimpl;
        Companion companion;
        if (continuation instanceof C13011) {
            c13011 = (C13011) continuation;
            if ((c13011.label & Integer.MIN_VALUE) != 0) {
                c13011.label -= Integer.MIN_VALUE;
            } else {
                c13011 = new C13011(continuation);
            }
        } else {
            c13011 = new C13011(continuation);
        }
        C13011 c13012 = c13011;
        Object obj = c13012.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13012.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion2 = Result.INSTANCE;
                ElementProbe elementProbe = this;
                Companion companion3 = INSTANCE;
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "frameId", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = this.callTimeoutMs;
                c13012.L$0 = companion3;
                c13012.label = 1;
                Object objSend$default = CdpSession.send$default(cdpSession, "DOM.getFrameOwner", jsonObjectBuild, null, j, c13012, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objSend$default;
                companion = companion3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = (Companion) c13012.L$0;
                ResultKt.throwOnFailure(obj);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(companion.m7569int((JsonObject) obj, "backendNodeId"));
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            return null;
        }
        return objM9749constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object axTree(String str, Continuation<? super List<ElementFusion.AxNode>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objM9749constructorimpl;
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
        Object objSend$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSend$default);
                Result.Companion companion = Result.INSTANCE;
                ElementProbe elementProbe = this;
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "frameId", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = this.callTimeoutMs;
                anonymousClass2.L$0 = str;
                anonymousClass2.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, "Accessibility.getFullAXTree", jsonObjectBuild, null, j, anonymousClass2, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objSend$default);
            }
            Object obj = ((JsonObject) objSend$default).get((Object) "nodes");
            JsonArray jsonArray = obj instanceof JsonArray ? (JsonArray) obj : null;
            Companion companion2 = INSTANCE;
            Iterable<JsonElement> iterableEmptyList = jsonArray;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : iterableEmptyList) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null) {
                    arrayList.add(jsonObject);
                }
            }
            objM9749constructorimpl = Result.m9749constructorimpl(companion2.parseAxTree(arrayList, str));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return objM9749constructorimpl;
        }
        if (thM9752exceptionOrNullimpl instanceof CancellationException) {
            throw thM9752exceptionOrNullimpl;
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object listens(String str, Continuation<? super Boolean> continuation) throws Throwable {
        C13041 c13041;
        Object objM9749constructorimpl;
        Set<String> set;
        JsonObject jsonObject;
        if (continuation instanceof C13041) {
            c13041 = (C13041) continuation;
            if ((c13041.label & Integer.MIN_VALUE) != 0) {
                c13041.label -= Integer.MIN_VALUE;
            } else {
                c13041 = new C13041(continuation);
            }
        } else {
            c13041 = new C13041(continuation);
        }
        C13041 c13042 = c13041;
        Object objSend$default = c13042.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13042.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSend$default);
                Result.Companion companion = Result.INSTANCE;
                ElementProbe elementProbe = this;
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "objectId", str);
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = this.callTimeoutMs;
                c13042.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, "DOMDebugger.getEventListeners", jsonObjectBuild, null, j, c13042, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSend$default);
            }
            Object obj = ((JsonObject) objSend$default).get((Object) "listeners");
            JsonArray jsonArrayEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (jsonArrayEmptyList == null) {
                jsonArrayEmptyList = CollectionsKt.emptyList();
            }
            Iterable iterable = jsonArrayEmptyList;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                do {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    JsonElement jsonElement = (JsonElement) it.next();
                    set = POINTER_EVENTS;
                    jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                } while (!CollectionsKt.contains(set, jsonObject != null ? INSTANCE.str(jsonObject, "type") : null));
            } else {
                z = false;
                break;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return objM9749constructorimpl;
        }
        if (thM9752exceptionOrNullimpl instanceof CancellationException) {
            throw thM9752exceptionOrNullimpl;
        }
        return Boxing.boxBoolean(false);
    }

    public static /* synthetic */ Object place$default(ElementProbe elementProbe, Anchor anchor, ElementFusion.Box box, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            box = null;
        }
        return elementProbe.place(anchor, box, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x016c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:60:0x017c  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x0205  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x020d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0218  */
    /* JADX WARN: Code duplicated, block: B:84:0x021f  */
    /* JADX WARN: Code duplicated, block: B:85:0x022a  */
    public final Object place(Anchor anchor, ElementFusion.Box box, Continuation<? super Placed> continuation) {
        C13061 c13061;
        Anchor anchor2;
        ElementFusion.Box box2;
        Pair<Double, Double> pairVisibleCenter;
        Pair<Double, Double> pair;
        Integer num;
        Anchor anchor3;
        ElementFusion.Box box3;
        ElementFusion.Box box4;
        Anchor anchor4;
        ElementFusion.Box box5;
        ElementFusion.Box box6;
        Integer ownerId;
        Integer num2;
        Anchor anchor5;
        ElementFusion.Box box7;
        ElementFusion.Box box8;
        ElementFusion.Box box9;
        ElementFusion.Box box10;
        Pair<Double, Double> pairVisibleCenter2;
        Anchor anchor6;
        ElementFusion.Box box11;
        Pair<Double, Double> pair2;
        Integer num3;
        Object objHitAt;
        Pair<Double, Double> pair3;
        ElementFusion.Box box12;
        double cx;
        double cy;
        if (continuation instanceof C13061) {
            c13061 = (C13061) continuation;
            if ((c13061.label & Integer.MIN_VALUE) != 0) {
                c13061.label -= Integer.MIN_VALUE;
            } else {
                c13061 = new C13061(continuation);
            }
        } else {
            c13061 = new C13061(continuation);
        }
        C13061 c13062 = c13061;
        Object objBoxOf$default = c13062.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13062.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objBoxOf$default);
            int backendId = anchor.getBackendId();
            anchor2 = anchor;
            c13062.L$0 = anchor2;
            box2 = box;
            c13062.L$1 = box2;
            c13062.label = 1;
            objBoxOf$default = boxOf$default(this, backendId, false, c13062, 2, null);
            if (objBoxOf$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ElementFusion.Box box13 = (ElementFusion.Box) c13062.L$1;
                Anchor anchor7 = (Anchor) c13062.L$0;
                ResultKt.throwOnFailure(objBoxOf$default);
                box2 = box13;
                anchor2 = anchor7;
            } else {
                if (i == 2) {
                    pairVisibleCenter = (Pair) c13062.L$3;
                    box6 = (ElementFusion.Box) c13062.L$2;
                    box5 = (ElementFusion.Box) c13062.L$1;
                    anchor4 = (Anchor) c13062.L$0;
                    ResultKt.throwOnFailure(objBoxOf$default);
                    box4 = box6;
                    anchor3 = anchor4;
                    pair = pairVisibleCenter;
                    box3 = box5;
                    num = (Integer) objBoxOf$default;
                    if (pair == null && num != null && anchor3.getHits().contains(num)) {
                        return new Placed(box4, Boxing.boxBoolean(true), pair.getFirst().doubleValue(), pair.getSecond().doubleValue());
                    }
                    ownerId = anchor3.getOwnerId();
                    if (ownerId != null) {
                        int iIntValue = ownerId.intValue();
                        c13062.L$0 = anchor3;
                        c13062.L$1 = box3;
                        c13062.L$2 = box4;
                        c13062.L$3 = pair;
                        c13062.L$4 = num;
                        c13062.label = 3;
                        objBoxOf$default = boxOf(iIntValue, true, c13062);
                        if (objBoxOf$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        box9 = box4;
                        box7 = (ElementFusion.Box) objBoxOf$default;
                        ElementFusion.Box box14 = box9;
                        num2 = num;
                        anchor5 = anchor3;
                        box8 = box14;
                    } else {
                        num2 = num;
                        anchor5 = anchor3;
                        box7 = null;
                        box8 = box4;
                    }
                    if (box7 != null) {
                        box10 = new ElementFusion.Box(box8.getL() + box7.getL(), box8.getT() + box7.getT(), box8.getR() + box7.getL(), box8.getB() + box7.getT());
                        pairVisibleCenter2 = visibleCenter(box10, box3);
                        if (pairVisibleCenter2 != null) {
                            c13062.L$0 = anchor5;
                            c13062.L$1 = box8;
                            c13062.L$2 = pair;
                            c13062.L$3 = num2;
                            c13062.L$4 = box10;
                            c13062.L$5 = pairVisibleCenter2;
                            c13062.label = 4;
                            objHitAt = hitAt(pairVisibleCenter2, c13062);
                            if (objHitAt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anchor6 = anchor5;
                            pair2 = pairVisibleCenter2;
                            objBoxOf$default = objHitAt;
                            pair3 = pair;
                            box12 = box10;
                        } else {
                            anchor6 = anchor5;
                            box11 = box10;
                            pair2 = pairVisibleCenter2;
                            num3 = null;
                        }
                        if (pair2 != null) {
                            return new Placed(box11, Boxing.boxBoolean(true), pair2.getFirst().doubleValue(), pair2.getSecond().doubleValue());
                        }
                    }
                    Boolean boolBoxBoolean = num2 != null ? Boxing.boxBoolean(false) : null;
                    if (pair != null) {
                        cx = pair.getFirst().doubleValue();
                    } else {
                        cx = box8.getCx();
                    }
                    double d = cx;
                    if (pair != null) {
                        cy = pair.getSecond().doubleValue();
                    } else {
                        cy = box8.getCy();
                    }
                    return new Placed(box8, boolBoxBoolean, d, cy);
                }
                if (i == 3) {
                    num = (Integer) c13062.L$4;
                    pair = (Pair) c13062.L$3;
                    box9 = (ElementFusion.Box) c13062.L$2;
                    box3 = (ElementFusion.Box) c13062.L$1;
                    anchor3 = (Anchor) c13062.L$0;
                    ResultKt.throwOnFailure(objBoxOf$default);
                    box7 = (ElementFusion.Box) objBoxOf$default;
                    ElementFusion.Box box15 = box9;
                    num2 = num;
                    anchor5 = anchor3;
                    box8 = box15;
                    if (box7 != null) {
                        box10 = new ElementFusion.Box(box8.getL() + box7.getL(), box8.getT() + box7.getT(), box8.getR() + box7.getL(), box8.getB() + box7.getT());
                        pairVisibleCenter2 = visibleCenter(box10, box3);
                        if (pairVisibleCenter2 != null) {
                            c13062.L$0 = anchor5;
                            c13062.L$1 = box8;
                            c13062.L$2 = pair;
                            c13062.L$3 = num2;
                            c13062.L$4 = box10;
                            c13062.L$5 = pairVisibleCenter2;
                            c13062.label = 4;
                            objHitAt = hitAt(pairVisibleCenter2, c13062);
                            if (objHitAt == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            anchor6 = anchor5;
                            pair2 = pairVisibleCenter2;
                            objBoxOf$default = objHitAt;
                            pair3 = pair;
                            box12 = box10;
                        } else {
                            anchor6 = anchor5;
                            box11 = box10;
                            pair2 = pairVisibleCenter2;
                            num3 = null;
                        }
                        if (pair2 != null && num3 != null && anchor6.getHits().contains(num3)) {
                            return new Placed(box11, Boxing.boxBoolean(true), pair2.getFirst().doubleValue(), pair2.getSecond().doubleValue());
                        }
                    }
                    Boolean boolBoxBoolean2 = num2 != null ? Boxing.boxBoolean(false) : null;
                    if (pair != null) {
                        cx = pair.getFirst().doubleValue();
                    } else {
                        cx = box8.getCx();
                    }
                    double d2 = cx;
                    if (pair != null) {
                        cy = pair.getSecond().doubleValue();
                    } else {
                        cy = box8.getCy();
                    }
                    return new Placed(box8, boolBoxBoolean2, d2, cy);
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair2 = (Pair) c13062.L$5;
                box12 = (ElementFusion.Box) c13062.L$4;
                num2 = (Integer) c13062.L$3;
                pair3 = (Pair) c13062.L$2;
                box8 = (ElementFusion.Box) c13062.L$1;
                anchor6 = (Anchor) c13062.L$0;
                ResultKt.throwOnFailure(objBoxOf$default);
            }
            num3 = (Integer) objBoxOf$default;
            box11 = box12;
            pair = pair3;
            if (pair2 != null) {
                return new Placed(box11, Boxing.boxBoolean(true), pair2.getFirst().doubleValue(), pair2.getSecond().doubleValue());
            }
            Boolean boolBoxBoolean3 = num2 != null ? Boxing.boxBoolean(false) : null;
            if (pair != null) {
                cx = pair.getFirst().doubleValue();
            } else {
                cx = box8.getCx();
            }
            double d3 = cx;
            if (pair != null) {
                cy = pair.getSecond().doubleValue();
            } else {
                cy = box8.getCy();
            }
            return new Placed(box8, boolBoxBoolean3, d3, cy);
        }
        ElementFusion.Box box16 = (ElementFusion.Box) objBoxOf$default;
        if (box16 == null) {
            return null;
        }
        pairVisibleCenter = visibleCenter(box16, box2);
        if (anchor2.getHits().isEmpty()) {
            return new Placed(box16, null, pairVisibleCenter != null ? pairVisibleCenter.getFirst().doubleValue() : box16.getCx(), pairVisibleCenter != null ? pairVisibleCenter.getSecond().doubleValue() : box16.getCy());
        }
        if (pairVisibleCenter != null) {
            c13062.L$0 = anchor2;
            c13062.L$1 = box2;
            c13062.L$2 = box16;
            c13062.L$3 = pairVisibleCenter;
            c13062.label = 2;
            Object objHitAt2 = hitAt(pairVisibleCenter, c13062);
            if (objHitAt2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            anchor4 = anchor2;
            box5 = box2;
            box6 = box16;
            objBoxOf$default = objHitAt2;
            box4 = box6;
            anchor3 = anchor4;
            pair = pairVisibleCenter;
            box3 = box5;
            num = (Integer) objBoxOf$default;
        } else {
            pair = pairVisibleCenter;
            num = null;
            anchor3 = anchor2;
            box3 = box2;
            box4 = box16;
        }
        if (pair == null) {
        }
        ownerId = anchor3.getOwnerId();
        if (ownerId != null) {
            int iIntValue2 = ownerId.intValue();
            c13062.L$0 = anchor3;
            c13062.L$1 = box3;
            c13062.L$2 = box4;
            c13062.L$3 = pair;
            c13062.L$4 = num;
            c13062.label = 3;
            objBoxOf$default = boxOf(iIntValue2, true, c13062);
            if (objBoxOf$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            box9 = box4;
            box7 = (ElementFusion.Box) objBoxOf$default;
            ElementFusion.Box box17 = box9;
            num2 = num;
            anchor5 = anchor3;
            box8 = box17;
        } else {
            num2 = num;
            anchor5 = anchor3;
            box7 = null;
            box8 = box4;
        }
        if (box7 != null) {
            box10 = new ElementFusion.Box(box8.getL() + box7.getL(), box8.getT() + box7.getT(), box8.getR() + box7.getL(), box8.getB() + box7.getT());
            pairVisibleCenter2 = visibleCenter(box10, box3);
            if (pairVisibleCenter2 != null) {
                c13062.L$0 = anchor5;
                c13062.L$1 = box8;
                c13062.L$2 = pair;
                c13062.L$3 = num2;
                c13062.L$4 = box10;
                c13062.L$5 = pairVisibleCenter2;
                c13062.label = 4;
                objHitAt = hitAt(pairVisibleCenter2, c13062);
                if (objHitAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                anchor6 = anchor5;
                pair2 = pairVisibleCenter2;
                objBoxOf$default = objHitAt;
                pair3 = pair;
                box12 = box10;
                num3 = (Integer) objBoxOf$default;
                box11 = box12;
                pair = pair3;
            } else {
                anchor6 = anchor5;
                box11 = box10;
                pair2 = pairVisibleCenter2;
                num3 = null;
            }
            if (pair2 != null) {
                return new Placed(box11, Boxing.boxBoolean(true), pair2.getFirst().doubleValue(), pair2.getSecond().doubleValue());
            }
        }
        Boolean boolBoxBoolean4 = num2 != null ? Boxing.boxBoolean(false) : null;
        if (pair != null) {
            cx = pair.getFirst().doubleValue();
        } else {
            cx = box8.getCx();
        }
        double d4 = cx;
        if (pair != null) {
            cy = pair.getSecond().doubleValue();
        } else {
            cy = box8.getCy();
        }
        return new Placed(box8, boolBoxBoolean4, d4, cy);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ElementProbe$locate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/cap/web/ElementProbe$Placed;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ElementProbe$locate$2", f = "ElementProbe.kt", i = {0}, l = {229, 231, 231}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    static final class C13052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Placed>, Object> {
        final /* synthetic */ Anchor $anchor;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13052(Anchor anchor, Continuation<? super C13052> continuation) {
            super(2, continuation);
            this.$anchor = anchor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13052 c13052 = ElementProbe.this.new C13052(this.$anchor, continuation);
            c13052.L$0 = obj;
            return c13052;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Placed> continuation) {
            return ((C13052) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:43:0x00ce A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:53:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM9749constructorimpl;
            Object objM9749constructorimpl2;
            ElementProbe elementProbe;
            Anchor anchor;
            ElementFusion.Box box;
            Object objBoxOf;
            Object objPlace;
            Throwable thM9752exceptionOrNullimpl;
            Object objSend$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                            objSend$default = obj;
                        } else if (i == 2) {
                            elementProbe = (ElementProbe) this.L$1;
                            anchor = (Anchor) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objBoxOf = obj;
                            box = (ElementFusion.Box) objBoxOf;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.label = 3;
                            objPlace = elementProbe.place(anchor, box, this);
                            if (objPlace == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            objPlace = obj;
                        }
                        objM9749constructorimpl2 = Result.m9749constructorimpl((Placed) objPlace);
                        thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
                        if (thM9752exceptionOrNullimpl == null) {
                            return objM9749constructorimpl2;
                        }
                        if (thM9752exceptionOrNullimpl instanceof CancellationException) {
                            throw thM9752exceptionOrNullimpl;
                        }
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ElementProbe elementProbe2 = ElementProbe.this;
                    Anchor anchor2 = this.$anchor;
                    Result.Companion companion = Result.INSTANCE;
                    CdpSession cdpSession = elementProbe2.session;
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "backendNodeId", Boxing.boxInt(anchor2.getBackendId()));
                    Unit unit = Unit.INSTANCE;
                    JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    objSend$default = CdpSession.send$default(cdpSession, "DOM.scrollIntoViewIfNeeded", jsonObjectBuild, null, 1000L, this, 4, null);
                    if (objSend$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl((JsonObject) objSend$default);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM9752exceptionOrNullimpl2 = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl2 != null && (thM9752exceptionOrNullimpl2 instanceof CancellationException)) {
                throw thM9752exceptionOrNullimpl2;
            }
            elementProbe = ElementProbe.this;
            anchor = this.$anchor;
            Result.Companion companion4 = Result.INSTANCE;
            Integer ownerId = anchor.getOwnerId();
            if (ownerId != null) {
                int iIntValue = ownerId.intValue();
                this.L$0 = anchor;
                this.L$1 = elementProbe;
                this.label = 2;
                objBoxOf = elementProbe.boxOf(iIntValue, true, this);
                if (objBoxOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                box = (ElementFusion.Box) objBoxOf;
            } else {
                box = null;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            objPlace = elementProbe.place(anchor, box, this);
            if (objPlace == coroutine_suspended) {
                return coroutine_suspended;
            }
            objM9749constructorimpl2 = Result.m9749constructorimpl((Placed) objPlace);
            thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl2);
            if (thM9752exceptionOrNullimpl == null) {
                return objM9749constructorimpl2;
            }
            if (thM9752exceptionOrNullimpl instanceof CancellationException) {
                return null;
            }
            throw thM9752exceptionOrNullimpl;
        }
    }

    public final Object locate(Anchor anchor, Continuation<? super Placed> continuation) {
        return TimeoutKt.withTimeoutOrNull(1000L, new C13052(anchor, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object boxOf(int i, boolean z, Continuation<? super ElementFusion.Box> continuation) throws Throwable {
        C12991 c12991;
        Object objM9749constructorimpl;
        JsonElement jsonElement;
        if (continuation instanceof C12991) {
            c12991 = (C12991) continuation;
            if ((c12991.label & Integer.MIN_VALUE) != 0) {
                c12991.label -= Integer.MIN_VALUE;
            } else {
                c12991 = new C12991(continuation);
            }
        } else {
            c12991 = new C12991(continuation);
        }
        C12991 c12992 = c12991;
        Object objSend$default = c12992.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12992.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objSend$default);
                Result.Companion companion = Result.INSTANCE;
                ElementProbe elementProbe = this;
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "backendNodeId", Boxing.boxInt(i));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = this.callTimeoutMs;
                c12992.Z$0 = z;
                c12992.label = 1;
                objSend$default = CdpSession.send$default(cdpSession, "DOM.getBoxModel", jsonObjectBuild, null, j, c12992, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = c12992.Z$0;
                ResultKt.throwOnFailure(objSend$default);
            }
            Object obj = ((JsonObject) objSend$default).get((Object) ProviderStore.USE_MODEL);
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            Companion companion2 = INSTANCE;
            if (jsonObject != null) {
                jsonElement = (JsonElement) jsonObject.get((Object) (z ? "content" : "border"));
            } else {
                jsonElement = null;
            }
            objM9749constructorimpl = Result.m9749constructorimpl(companion2.quadBox(jsonElement instanceof JsonArray ? (JsonArray) jsonElement : null));
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return objM9749constructorimpl;
        }
        if (thM9752exceptionOrNullimpl instanceof CancellationException) {
            throw thM9752exceptionOrNullimpl;
        }
        return null;
    }

    static /* synthetic */ Object boxOf$default(ElementProbe elementProbe, int i, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return elementProbe.boxOf(i, z, continuation);
    }

    private final Pair<Double, Double> visibleCenter(ElementFusion.Box box, ElementFusion.Box clip) {
        double dMax = Math.max(box.getL(), clip != null ? clip.getL() : box.getL());
        double dMax2 = Math.max(box.getT(), clip != null ? clip.getT() : box.getT());
        double dMin = Math.min(box.getR(), clip != null ? clip.getR() : box.getR());
        double dMin2 = Math.min(box.getB(), clip != null ? clip.getB() : box.getB());
        if (dMin <= dMax || dMin2 <= dMax2) {
            return null;
        }
        double d = dMax + dMin;
        double d2 = 2;
        return TuplesKt.to(Double.valueOf(d / d2), Double.valueOf((dMax2 + dMin2) / d2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object hitAt(Pair<Double, Double> pair, Continuation<? super Integer> continuation) throws Throwable {
        C13031 c13031;
        Object objM9749constructorimpl;
        Companion companion;
        if (continuation instanceof C13031) {
            c13031 = (C13031) continuation;
            if ((c13031.label & Integer.MIN_VALUE) != 0) {
                c13031.label -= Integer.MIN_VALUE;
            } else {
                c13031 = new C13031(continuation);
            }
        } else {
            c13031 = new C13031(continuation);
        }
        C13031 c13032 = c13031;
        Object obj = c13032.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13032.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion2 = Result.INSTANCE;
                ElementProbe elementProbe = this;
                Companion companion3 = INSTANCE;
                CdpSession cdpSession = this.session;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "x", Boxing.boxInt(MathKt.roundToInt(pair.getFirst().doubleValue())));
                JsonElementBuildersKt.put(jsonObjectBuilder, "y", Boxing.boxInt(MathKt.roundToInt(pair.getSecond().doubleValue())));
                JsonElementBuildersKt.put(jsonObjectBuilder, "includeUserAgentShadowDOM", Boxing.boxBoolean(false));
                Unit unit = Unit.INSTANCE;
                JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                long j = this.callTimeoutMs;
                c13032.L$0 = companion3;
                c13032.label = 1;
                Object objSend$default = CdpSession.send$default(cdpSession, "DOM.getNodeForLocation", jsonObjectBuild, null, j, c13032, 4, null);
                if (objSend$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objSend$default;
                companion = companion3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = (Companion) c13032.L$0;
                ResultKt.throwOnFailure(obj);
            }
            objM9749constructorimpl = Result.m9749constructorimpl(companion.m7569int((JsonObject) obj, "backendNodeId"));
        } catch (Throwable th) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl == null) {
            return objM9749constructorimpl;
        }
        if (thM9752exceptionOrNullimpl instanceof CancellationException) {
            throw thM9752exceptionOrNullimpl;
        }
        return null;
    }

    /* JADX INFO: compiled from: ElementProbe.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0016\u001a\u00020\u000bJ\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019J\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u000b*\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000bH\u0002J\u001b\u0010\u001f\u001a\u0004\u0018\u00010\t*\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ElementProbe$Companion;", "", "<init>", "()V", "DEFAULT_TIMEOUT_MS", "", "LOCATE_TIMEOUT_MS", "RELEASE_TIMEOUT_MS", "MAX_FRAMES", "", "GROUP", "", "POINTER_EVENTS", "", "parseFrameTree", "", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Frame;", "tree", "Lkotlinx/serialization/json/JsonObject;", "parseAxTree", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$AxNode;", "nodes", "frameId", "states", "props", "Lkotlinx/serialization/json/JsonArray;", "quadBox", "Lcom/wangzan101/mika/core/cap/web/ElementFusion$Box;", "q", "str", "k", "int", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "ms", "since", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ElementFusion.Frame> parseFrameTree(JsonObject tree) {
            Intrinsics.checkNotNullParameter(tree, "tree");
            ArrayList arrayList = new ArrayList();
            parseFrameTree$walk(arrayList, tree, null, 0);
            return arrayList;
        }

        private static final void parseFrameTree$walk(ArrayList<ElementFusion.Frame> arrayList, JsonObject jsonObject, String str, int i) {
            String str2;
            if (i > 32) {
                return;
            }
            Object obj = jsonObject.get("frame");
            JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
            if (jsonObject2 == null || (str2 = ElementProbe.INSTANCE.str(jsonObject2, "id")) == null) {
                return;
            }
            ArrayList<ElementFusion.Frame> arrayList2 = arrayList;
            String str3 = ElementProbe.INSTANCE.str(jsonObject2, "parentId");
            if (str3 != null) {
                str = str3;
            }
            arrayList2.add(new ElementFusion.Frame(str2, str));
            Object obj2 = jsonObject.get("childFrames");
            Iterable<JsonElement> iterableEmptyList = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            for (JsonElement jsonElement : iterableEmptyList) {
                JsonObject jsonObject3 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject3 != null) {
                    parseFrameTree$walk(arrayList, jsonObject3, str2, i + 1);
                }
            }
        }

        public final List<ElementFusion.AxNode> parseAxTree(List<JsonObject> nodes, String frameId) {
            String contentOrNull;
            Intrinsics.checkNotNullParameter(nodes, "nodes");
            Intrinsics.checkNotNullParameter(frameId, "frameId");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (JsonObject jsonObject : nodes) {
                String str = str(jsonObject, "nodeId");
                if (str != null) {
                    linkedHashMap.put(str, jsonObject);
                }
            }
            HashMap map = new HashMap();
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str2 = (String) entry.getKey();
                JsonObject jsonObject2 = (JsonObject) entry.getValue();
                String str3 = str(jsonObject2, "parentId");
                if (str3 != null) {
                    map.put(str2, str3);
                }
                Object obj = jsonObject2.get("childIds");
                Iterable<JsonElement> iterableEmptyList = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (iterableEmptyList == null) {
                    iterableEmptyList = CollectionsKt.emptyList();
                }
                for (JsonElement jsonElement : iterableEmptyList) {
                    JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                    if (jsonPrimitive != null && (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive)) != null) {
                        map.putIfAbsent(contentOrNull, str2);
                    }
                }
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Set setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str4 = (String) map.get((String) next);
                if (!(str4 != null && linkedHashMap.containsKey(str4))) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayDeque arrayDeque = new ArrayDeque(CollectionsKt.listOf((String) it2.next()));
                while (!arrayDeque.isEmpty()) {
                    String str5 = (String) arrayDeque.removeLast();
                    LinkedHashMap linkedHashMap4 = linkedHashMap3;
                    if (!linkedHashMap4.containsKey(str5) && linkedHashMap2.containsKey(str5)) {
                        linkedHashMap4.put(str5, Integer.valueOf(linkedHashMap3.size()));
                        Object obj2 = ((JsonObject) MapsKt.getValue(linkedHashMap2, str5)).get((Object) "childIds");
                        Iterable<JsonElement> iterableEmptyList2 = obj2 instanceof JsonArray ? (JsonArray) obj2 : null;
                        if (iterableEmptyList2 == null) {
                            iterableEmptyList2 = CollectionsKt.emptyList();
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (JsonElement jsonElement2 : iterableEmptyList2) {
                            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                            String contentOrNull2 = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
                            if (contentOrNull2 != null) {
                                arrayList2.add(contentOrNull2);
                            }
                        }
                        Iterator it3 = CollectionsKt.asReversed(arrayList2).iterator();
                        while (it3.hasNext()) {
                            arrayDeque.addLast((String) it3.next());
                        }
                    }
                }
            }
            Set setKeySet2 = linkedHashMap3.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            Set<String> set = setKeySet2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            for (String str6 : set) {
                JsonObject jsonObject3 = (JsonObject) MapsKt.getValue(linkedHashMap2, str6);
                Intrinsics.checkNotNull(str6);
                String str7 = (String) map.get(str6);
                String str8 = ElementProbe.INSTANCE.str(jsonObject3, "frameId");
                String str9 = str8 == null ? frameId : str8;
                int iIntValue = ((Number) MapsKt.getValue(linkedHashMap3, str6)).intValue();
                Integer numM7569int = ElementProbe.INSTANCE.m7569int(jsonObject3, "backendDOMNodeId");
                Object obj3 = jsonObject3.get((Object) InterfacesKt.DESCRIBED_ROLE);
                JsonObject jsonObject4 = obj3 instanceof JsonObject ? (JsonObject) obj3 : null;
                JsonElement jsonElement3 = jsonObject4 != null ? (JsonElement) jsonObject4.get((Object) "value") : null;
                JsonPrimitive jsonPrimitive3 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
                String contentOrNull3 = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                String str10 = contentOrNull3 == null ? "" : contentOrNull3;
                Object obj4 = jsonObject3.get((Object) "name");
                JsonObject jsonObject5 = obj4 instanceof JsonObject ? (JsonObject) obj4 : null;
                JsonElement jsonElement4 = jsonObject5 != null ? (JsonElement) jsonObject5.get((Object) "value") : null;
                JsonPrimitive jsonPrimitive4 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
                String contentOrNull4 = jsonPrimitive4 != null ? JsonElementKt.getContentOrNull(jsonPrimitive4) : null;
                String str11 = contentOrNull4 == null ? "" : contentOrNull4;
                Object obj5 = jsonObject3.get((Object) "ignored");
                JsonPrimitive jsonPrimitive5 = obj5 instanceof JsonPrimitive ? (JsonPrimitive) obj5 : null;
                boolean zAreEqual = jsonPrimitive5 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive5), (Object) true) : false;
                Companion companion = ElementProbe.INSTANCE;
                Object obj6 = jsonObject3.get((Object) "properties");
                arrayList3.add(new ElementFusion.AxNode(str6, str7, str9, iIntValue, numM7569int, str10, str11, zAreEqual, companion.states(obj6 instanceof JsonArray ? (JsonArray) obj6 : null)));
            }
            return arrayList3;
        }

        private final Set<String> states(JsonArray props) {
            String str;
            boolean zBooleanValue;
            HashSet hashSet = new HashSet();
            List<JsonElement> listEmptyList = props;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            for (JsonElement jsonElement : listEmptyList) {
                JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
                if (jsonObject != null && (str = str(jsonObject, "name")) != null) {
                    Object obj = jsonObject.get("value");
                    JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
                    JsonElement jsonElement2 = jsonObject2 != null ? (JsonElement) jsonObject2.get((Object) "value") : null;
                    JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
                    if (jsonPrimitive != null) {
                        Boolean booleanOrNull = JsonElementKt.getBooleanOrNull(jsonPrimitive);
                        if (booleanOrNull != null) {
                            zBooleanValue = booleanOrNull.booleanValue();
                        } else {
                            String contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive);
                            Boolean boolValueOf = contentOrNull != null ? Boolean.valueOf((!(contentOrNull.length() > 0) || Intrinsics.areEqual(contentOrNull, "false") || Intrinsics.areEqual(contentOrNull, "undefined")) ? false : true) : null;
                            zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
                        }
                        if (zBooleanValue) {
                            hashSet.add(str);
                        }
                    }
                }
            }
            return hashSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final ElementFusion.Box quadBox(JsonArray q) {
            if (q == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (JsonElement jsonElement : q) {
                JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                Double doubleOrNull = jsonPrimitive != null ? JsonElementKt.getDoubleOrNull(jsonPrimitive) : null;
                if (doubleOrNull != null) {
                    arrayList.add(doubleOrNull);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.size() < 8) {
                return null;
            }
            List listListOf = CollectionsKt.listOf((Object[]) new Double[]{arrayList2.get(0), arrayList2.get(2), arrayList2.get(4), arrayList2.get(6)});
            List listListOf2 = CollectionsKt.listOf((Object[]) new Double[]{arrayList2.get(1), arrayList2.get(3), arrayList2.get(5), arrayList2.get(7)});
            return new ElementFusion.Box(CollectionsKt.minOrThrow((Iterable<Double>) listListOf), CollectionsKt.minOrThrow((Iterable<Double>) listListOf2), CollectionsKt.maxOrThrow((Iterable<Double>) listListOf), CollectionsKt.maxOrThrow((Iterable<Double>) listListOf2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String str(JsonObject jsonObject, String str) {
            Object obj = jsonObject.get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive == null) {
                return null;
            }
            if (!jsonPrimitive.getIsString()) {
                jsonPrimitive = null;
            }
            if (jsonPrimitive != null) {
                return jsonPrimitive.getContent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: int, reason: not valid java name */
        public final Integer m7569int(JsonObject jsonObject, String str) {
            Object obj = jsonObject.get((Object) str);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            if (jsonPrimitive != null) {
                return JsonElementKt.getIntOrNull(jsonPrimitive);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long ms(long since) {
            return (System.nanoTime() - since) / ((long) 1000000);
        }
    }
}
