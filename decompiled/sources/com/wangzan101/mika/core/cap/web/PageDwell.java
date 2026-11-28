package com.wangzan101.mika.core.cap.web;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.MotionEventCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.run.SteerSignalKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.DwellInterrupted;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.PageLimitReached;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PageDwell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 K2\u00020\u0001:\u0001KBg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012$\b\u0002\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010)\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u0006J\u0006\u0010+\u001a\u00020\u0010J\u0006\u0010,\u001a\u00020\u0010J\u000e\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u0006J\u0016\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00062\u0006\u00101\u001a\u00020&J0\u00102\u001a\u00020\f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00104\u001a\u0004\u0018\u0001052\b\b\u0002\u00106\u001a\u00020&H\u0086@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010:J&\u0010;\u001a\u00020\u00102\u0006\u00104\u001a\u0002052\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010>J\u0010\u0010?\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0006H\u0002J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J\u0010\u0010A\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002J\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010C2\u0006\u00104\u001a\u000205H\u0086@¢\u0006\u0002\u0010DJ&\u0010E\u001a\u00020\u00102\u0006\u00104\u001a\u0002052\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010CH\u0086@¢\u0006\u0002\u0010GJ\u0010\u0010H\u001a\u00020&2\u0006\u0010I\u001a\u00020JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\r\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R2\u0010\u001d\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R\u0010\u0010!\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070#j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007`$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0010\u0010-\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006L"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDwell;", "", "pacing", "Lcom/wangzan101/mika/core/cap/web/PagePacing;", "pace", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/screen/uistate/PlacePace;", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;", "clock", "Lkotlin/Function0;", "", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/web/PagePacing;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "onWait", "getOnWait", "()Lkotlin/jvm/functions/Function1;", "setOnWait", "(Lkotlin/jvm/functions/Function1;)V", "onIdleScroll", "", "getOnIdleScroll", "setOnIdleScroll", "afterIdle", "getAfterIdle", "setAfterIdle", "Lkotlin/jvm/functions/Function1;", "lastUrl", "paces", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "paced", "", "getPaced", "()Z", "seen", ImagesContract.URL, "loadedMore", "userAnswered", "outwardNow", "outwardStart", KnowledgeIndex.SITE, "outwardEnd", "done", "before", "target", "port", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "gate", "(Ljava/lang/String;Lcom/wangzan101/mika/core/cap/web/WebPort;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pause", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleWait", "plan", "wait", "(Lcom/wangzan101/mika/core/cap/web/WebPort;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paceOf", "siteKey", "hostOf", "scrollMark", "", "(Lcom/wangzan101/mika/core/cap/web/WebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterScroll", "mark", "(Lcom/wangzan101/mika/core/cap/web/WebPort;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "batch", "c", "Lcom/wangzan101/mika/core/cap/web/CapturedResponse;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageDwell {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long MORE_MIN_BYTES = 2048;
    private Function1<? super Continuation<? super Unit>, ? extends Object> afterIdle;
    private final Function0<Long> clock;
    private final IdleScroll idle;
    private String lastUrl;
    private Function1<? super Integer, Unit> onIdleScroll;
    private Function1<? super Long, Unit> onWait;
    private volatile String outwardNow;
    private final Function1<String, PlacePace> pace;
    private final HashMap<String, PlacePace> paces;
    private final PagePacing pacing;
    private final Function2<Long, Continuation<? super Unit>, Object> sleep;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$afterScroll$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0}, l = {143}, m = "afterScroll", n = {"mark"}, s = {"L$0"})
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
            return PageDwell.this.afterScroll(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$before$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0, 0, 1, 1}, l = {87, 87}, m = "before", n = {KnowledgeIndex.SITE, "wait", KnowledgeIndex.SITE, "wait"}, s = {"L$0", "J$0", "L$0", "J$0"})
    static final class C13101 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13101(Continuation<? super C13101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.before(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$idleWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell", f = "PageDwell.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 3}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 110, 115, 117, 120}, m = "idleWait", n = {"port", "done", "step", "wait", RootControl.KEY_START, "port", "done", "wait", RootControl.KEY_START, "done", "e"}, s = {"L$0", "L$1", "L$3", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$0"})
    static final class C13111 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13111(Continuation<? super C13111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.idleWait(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$pause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell", f = "PageDwell.kt", i = {}, l = {95}, m = "pause", n = {}, s = {})
    static final class C13121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13121(Continuation<? super C13121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.pause(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$scrollMark$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell", f = "PageDwell.kt", i = {}, l = {134}, m = "scrollMark", n = {}, s = {})
    static final class C13141 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13141(Continuation<? super C13141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageDwell.this.scrollMark(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageDwell(PagePacing pacing, Function1<? super String, ? extends PlacePace> pace, IdleScroll idleScroll, Function0<Long> clock, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> sleep) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(pace, "pace");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        this.pacing = pacing;
        this.pace = pace;
        this.idle = idleScroll;
        this.clock = clock;
        this.sleep = sleep;
        this.onWait = new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDwell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell.onWait$lambda$1(((Long) obj).longValue());
            }
        };
        this.onIdleScroll = new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDwell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell.onIdleScroll$lambda$2(((Integer) obj).intValue());
            }
        };
        this.afterIdle = new PageDwell$afterIdle$1(null);
        this.paces = new HashMap<>();
    }

    public /* synthetic */ PageDwell(PagePacing pagePacing, Function1 function1, IdleScroll idleScroll, AnonymousClass2 anonymousClass2, AnonymousClass3 anonymousClass3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pagePacing, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.web.PageDwell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PageDwell._init_$lambda$0((String) obj);
            }
        } : function1, (i & 4) != 0 ? null : idleScroll, (i & 8) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2, (i & 16) != 0 ? new AnonymousClass3(null) : anonymousClass3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$3, reason: invalid class name */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell$3", f = "PageDwell.kt", i = {}, l = {MotionEventCompat.AXIS_RELATIVE_Y}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.J$0 = ((Number) obj).longValue();
            return anonymousClass3;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWait$lambda$1(long j) {
        return Unit.INSTANCE;
    }

    public final Function1<Long, Unit> getOnWait() {
        return this.onWait;
    }

    public final void setOnWait(Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onWait = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onIdleScroll$lambda$2(int i) {
        return Unit.INSTANCE;
    }

    public final Function1<Integer, Unit> getOnIdleScroll() {
        return this.onIdleScroll;
    }

    public final void setOnIdleScroll(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onIdleScroll = function1;
    }

    public final Function1<Continuation<? super Unit>, Object> getAfterIdle() {
        return this.afterIdle;
    }

    public final void setAfterIdle(Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.afterIdle = function1;
    }

    public final boolean getPaced() {
        return this.pacing.getPaced();
    }

    public final synchronized void seen(String url) {
        if (url != null) {
            String strSubstringBefore$default = StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null);
            if (strSubstringBefore$default != null) {
                String str = (StringsKt.startsWith$default(strSubstringBefore$default, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(strSubstringBefore$default, "https://", false, 2, (Object) null)) ? strSubstringBefore$default : null;
                if (str != null) {
                    if (Intrinsics.areEqual(str, this.lastUrl)) {
                        return;
                    }
                    this.lastUrl = str;
                    this.pacing.noteLoad(str, this.clock.invoke().longValue(), paceOf(str));
                }
            }
        }
    }

    public final synchronized void loadedMore() {
        String str = this.lastUrl;
        if (str != null) {
            this.pacing.noteLoad(str, this.clock.invoke().longValue(), paceOf(str));
        }
    }

    public final void userAnswered() {
        this.pacing.userAnswered();
    }

    public final void outwardStart(String site) {
        Intrinsics.checkNotNullParameter(site, "site");
        this.outwardNow = siteKey(site);
    }

    public final void outwardEnd(String site, boolean done) {
        Intrinsics.checkNotNullParameter(site, "site");
        this.outwardNow = null;
        if (done) {
            this.pacing.outwardDone(site);
        }
    }

    public static /* synthetic */ Object before$default(PageDwell pageDwell, String str, WebPort webPort, boolean z, Continuation continuation, int i, Object obj) throws DwellInterrupted, PageLimitReached {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            webPort = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return pageDwell.before(str, webPort, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object before(String str, WebPort webPort, boolean z, Continuation<? super Long> continuation) throws DwellInterrupted, PageLimitReached {
        C13101 c13101;
        String str2;
        long j;
        IdleScroll idleScroll;
        if (continuation instanceof C13101) {
            c13101 = (C13101) continuation;
            if ((c13101.label & Integer.MIN_VALUE) != 0) {
                c13101.label -= Integer.MIN_VALUE;
            } else {
                c13101 = new C13101(continuation);
            }
        } else {
            c13101 = new C13101(continuation);
        }
        C13101 c13102 = c13101;
        Object obj = c13102.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13102.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (str == null) {
                synchronized (this) {
                    str = this.lastUrl;
                }
                if (str == null) {
                    return Boxing.boxLong(0L);
                }
            }
            PlacePace placePacePaceOf = paceOf(str);
            if (z && !Intrinsics.areEqual(siteKey(str), this.outwardNow) && this.pacing.capReached(str, placePacePaceOf)) {
                String strHostOf = hostOf(str);
                int iPagesOn = this.pacing.pagesOn(str);
                Integer numCapFor = this.pacing.capFor(placePacePaceOf);
                throw new PageLimitReached(strHostOf, iPagesOn, numCapFor != null ? numCapFor.intValue() : 0, PageLimitReached.Scope.WEB_PAGES);
            }
            long jWaitBefore = this.pacing.waitBefore(str, this.clock.invoke().longValue());
            if (jWaitBefore <= 0) {
                return Boxing.boxLong(0L);
            }
            if (webPort == null || (idleScroll = this.idle) == null) {
                c13102.L$0 = str;
                c13102.J$0 = jWaitBefore;
                c13102.label = 2;
                if (pause(jWaitBefore, c13102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                c13102.L$0 = str;
                c13102.J$0 = jWaitBefore;
                c13102.label = 1;
                if (idleWait(webPort, idleScroll, jWaitBefore, c13102) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            str2 = str;
            j = jWaitBefore;
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c13102.J$0;
            str2 = (String) c13102.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.pacing.served(str2);
        this.onWait.invoke(Boxing.boxLong(j));
        return Boxing.boxLong(j);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.PageDwell$pause$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.PageDwell$pause$2", f = "PageDwell.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    static final class C13132 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $ms;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13132(long j, Continuation<? super C13132> continuation) {
            super(1, continuation);
            this.$ms = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return PageDwell.this.new C13132(this.$ms, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C13132) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = PageDwell.this.sleep;
                Long lBoxLong = Boxing.boxLong(this.$ms);
                this.label = 1;
                if (function2.invoke(lBoxLong, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pause(long j, Continuation<? super Unit> continuation) throws DwellInterrupted {
        C13121 c13121;
        if (continuation instanceof C13121) {
            c13121 = (C13121) continuation;
            if ((c13121.label & Integer.MIN_VALUE) != 0) {
                c13121.label -= Integer.MIN_VALUE;
            } else {
                c13121 = new C13121(continuation);
            }
        } else {
            c13121 = new C13121(continuation);
        }
        Object objWaitOrSteer = c13121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13121.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitOrSteer);
            C13132 c13132 = new C13132(j, null);
            c13121.label = 1;
            objWaitOrSteer = SteerSignalKt.waitOrSteer(c13132, c13121);
            if (objWaitOrSteer == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWaitOrSteer);
        }
        if (((Unit) objWaitOrSteer) == null) {
            throw new DwellInterrupted();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb A[Catch: DwellInterrupted -> 0x017f, TryCatch #4 {DwellInterrupted -> 0x017f, blocks: (B:20:0x0052, B:23:0x0067, B:50:0x0127, B:55:0x0132, B:35:0x00b5, B:37:0x00bb, B:39:0x00d9, B:45:0x010c, B:47:0x011e, B:58:0x0144, B:60:0x0156, B:57:0x0143, B:34:0x00a7), top: B:83:0x002c, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9 A[Catch: DwellInterrupted -> 0x017f, TRY_LEAVE, TryCatch #4 {DwellInterrupted -> 0x017f, blocks: (B:20:0x0052, B:23:0x0067, B:50:0x0127, B:55:0x0132, B:35:0x00b5, B:37:0x00bb, B:39:0x00d9, B:45:0x010c, B:47:0x011e, B:58:0x0144, B:60:0x0156, B:57:0x0143, B:34:0x00a7), top: B:83:0x002c, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x0105  */
    /* JADX WARN: Code duplicated, block: B:49:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0132 A[Catch: DwellInterrupted -> 0x017f, TRY_ENTER, TryCatch #4 {DwellInterrupted -> 0x017f, blocks: (B:20:0x0052, B:23:0x0067, B:50:0x0127, B:55:0x0132, B:35:0x00b5, B:37:0x00bb, B:39:0x00d9, B:45:0x010c, B:47:0x011e, B:58:0x0144, B:60:0x0156, B:57:0x0143, B:34:0x00a7), top: B:83:0x002c, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.wangzan101.mika.core.cap.web.PageDwell] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v18, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0124 -> B:75:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x012f -> B:54:0x0130). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object idleWait(com.wangzan101.mika.core.cap.web.WebPort r24, com.wangzan101.mika.core.screen.uistate.IdleScroll r25, long r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) throws com.wangzan101.mika.core.screen.uistate.DwellInterrupted {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.web.PageDwell.idleWait(com.wangzan101.mika.core.cap.web.WebPort, com.wangzan101.mika.core.screen.uistate.IdleScroll, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object idleWait$scrolled(Ref.IntRef intRef, PageDwell pageDwell, Continuation<? super Unit> continuation) {
        if (intRef.element <= 0) {
            return Unit.INSTANCE;
        }
        pageDwell.onIdleScroll.invoke(Boxing.boxInt(intRef.element));
        Object objInvoke = pageDwell.afterIdle.invoke(continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    private final PlacePace paceOf(String site) {
        PlacePace placePace;
        String strHostOf = hostOf(site);
        synchronized (this.paces) {
            HashMap<String, PlacePace> map = this.paces;
            PlacePace placePaceInvoke = map.get(strHostOf);
            if (placePaceInvoke == null) {
                placePaceInvoke = this.pace.invoke(strHostOf);
                map.put(strHostOf, placePaceInvoke);
            }
            placePace = placePaceInvoke;
        }
        return placePace;
    }

    private final String siteKey(String site) {
        String strHostOf = hostOf(site);
        String strRegistrable = UrlHost.INSTANCE.registrable(strHostOf);
        return strRegistrable == null ? strHostOf : strRegistrable;
    }

    private final String hostOf(String site) {
        String strOf = UrlHost.INSTANCE.of(StringsKt.contains$default((CharSequence) site, (CharSequence) "://", false, 2, (Object) null) ? site : "https://" + site);
        return strOf == null ? site : strOf;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object scrollMark(WebPort webPort, Continuation<? super Set<String>> continuation) {
        C13141 c13141;
        if (continuation instanceof C13141) {
            c13141 = (C13141) continuation;
            if ((c13141.label & Integer.MIN_VALUE) != 0) {
                c13141.label -= Integer.MIN_VALUE;
            } else {
                c13141 = new C13141(continuation);
            }
        } else {
            c13141 = new C13141(continuation);
        }
        Object objCaptures = c13141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13141.label;
        HashSet hashSet = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCaptures);
                if (!getPaced()) {
                    return null;
                }
                c13141.label = 1;
                objCaptures = webPort.captures(null, null, false, c13141);
                if (objCaptures == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objCaptures);
            }
            HashSet hashSet2 = new HashSet();
            Iterator it = ((Iterable) objCaptures).iterator();
            while (it.hasNext()) {
                hashSet2.add(((CapturedResponse) it.next()).getId());
            }
            hashSet = hashSet2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object afterScroll(WebPort webPort, Set<String> set, Continuation<? super Unit> continuation) {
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
        Object objCaptures = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objCaptures);
                if (set == null) {
                    return Unit.INSTANCE;
                }
                anonymousClass1.L$0 = set;
                anonymousClass1.label = 1;
                objCaptures = webPort.captures(null, null, false, anonymousClass1);
                if (objCaptures == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objCaptures);
            }
            List<CapturedResponse> list = (List) objCaptures;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (CapturedResponse capturedResponse : list) {
                    if (!set.contains(capturedResponse.getId()) && batch(capturedResponse)) {
                        loadedMore();
                        break;
                    }
                }
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return Unit.INSTANCE;
        }
    }

    private final boolean batch(CapturedResponse c) {
        String lowerCase;
        if (c.getState() != CapturedResponse.State.DONE) {
            return false;
        }
        IntRange intRange = new IntRange(200, 299);
        Integer status = c.getStatus();
        if (status == null || !intRange.contains(status.intValue())) {
            return false;
        }
        String mime = c.getMime();
        if (mime != null) {
            lowerCase = mime.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "json", false, 2, (Object) null) && !StringsKt.startsWith$default(lowerCase, "text/", false, 2, (Object) null)) {
            return false;
        }
        Long size = c.getSize();
        return (size != null ? size.longValue() : 0L) >= MORE_MIN_BYTES;
    }

    /* JADX INFO: compiled from: PageDwell.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/PageDwell$Companion;", "", "<init>", "()V", "MORE_MIN_BYTES", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
