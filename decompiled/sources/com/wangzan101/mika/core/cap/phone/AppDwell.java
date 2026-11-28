package com.wangzan101.mika.core.cap.phone;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.run.SteerSignalKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.DwellInterrupted;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.PageLimitReached;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.HashMap;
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
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: AppDwell.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0001:B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012$\b\u0002\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\"\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020\tJ4\u0010&\u001a\u00020'2\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\t2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0086@¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020\u0012J\u0016\u0010/\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00062\u0006\u00100\u001a\u00020\tJ\u0016\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u00103J&\u00104\u001a\u00020)2\u0006\u0010+\u001a\u00020,2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u00107J\u0012\u00108\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u000f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001b\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u001cj\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\u001cj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/AppDwell;", "", "pacing", "Lcom/wangzan101/mika/core/cap/phone/AppPacing;", "tempo", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/cap/phone/AppTempo;", "capped", "", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;", "clock", "Lkotlin/Function0;", "", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lcom/wangzan101/mika/core/cap/phone/AppPacing;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "onIdleScroll", "getOnIdleScroll", "()Lkotlin/jvm/functions/Function0;", "setOnIdleScroll", "(Lkotlin/jvm/functions/Function0;)V", "tempos", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "caps", "paced", "getPaced", "()Z", "after", KnowledgeIndex.APP, "newScreen", "counts", "before", "Lcom/wangzan101/mika/core/cap/phone/AppDwell$Dwelt;", "textChars", "", "gate", "port", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "(Ljava/lang/String;IZLcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userAnswered", "outwardEnd", "done", "pause", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleWait", "plan", "wait", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tempoOf", "cappedOf", "Dwelt", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppDwell {
    private final Function1<String, Boolean> capped;
    private final HashMap<String, Boolean> caps;
    private final Function0<Long> clock;
    private final IdleScroll idle;
    private Function0<Unit> onIdleScroll;
    private final AppPacing pacing;
    private final Function2<Long, Continuation<? super Unit>, Object> sleep;
    private final Function1<String, AppTempo> tempo;
    private final HashMap<String, AppTempo> tempos;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$before$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {0, 1}, l = {59, 59}, m = "before", n = {"wait", "wait"}, s = {"J$0", "J$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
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
            return AppDwell.this.before(null, 0, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$idleWait$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {SkinSpec.DEFAULT_SCRIM, 83, 89}, m = "idleWait", n = {"port", "step", "wait", RootControl.KEY_START, "done", "port", "wait", RootControl.KEY_START, "done", "done"}, s = {"L$0", "L$2", "J$0", "J$1", "I$0", "L$0", "J$0", "J$1", "I$0", "I$0"})
    static final class C12751 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12751(Continuation<? super C12751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppDwell.this.idleWait(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$pause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppDwell", f = "AppDwell.kt", i = {}, l = {73}, m = "pause", n = {}, s = {})
    static final class C12761 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12761(Continuation<? super C12761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AppDwell.this.pause(0L, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppDwell(AppPacing pacing, Function1<? super String, ? extends AppTempo> tempo, Function1<? super String, Boolean> capped, IdleScroll idleScroll, Function0<Long> clock, Function2<? super Long, ? super Continuation<? super Unit>, ? extends Object> sleep) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(tempo, "tempo");
        Intrinsics.checkNotNullParameter(capped, "capped");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        this.pacing = pacing;
        this.tempo = tempo;
        this.capped = capped;
        this.idle = idleScroll;
        this.clock = clock;
        this.sleep = sleep;
        this.onIdleScroll = new Function0() { // from class: com.wangzan101.mika.core.cap.phone.AppDwell$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.tempos = new HashMap<>();
        this.caps = new HashMap<>();
    }

    public /* synthetic */ AppDwell(AppPacing appPacing, Function1 function1, Function1 function2, IdleScroll idleScroll, AnonymousClass3 anonymousClass3, AnonymousClass4 anonymousClass4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(appPacing, (i & 2) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.phone.AppDwell$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppDwell._init_$lambda$0((String) obj);
            }
        } : function1, (i & 4) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.phone.AppDwell$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppDwell._init_$lambda$1((String) obj));
            }
        } : function2, (i & 8) != 0 ? null : idleScroll, (i & 16) != 0 ? AnonymousClass3.INSTANCE : anonymousClass3, (i & 32) != 0 ? new AnonymousClass4(null) : anonymousClass4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppTempo _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppTempo.NORMAL;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$3, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$4, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppDwell$4", f = "AppDwell.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.J$0 = ((Number) obj).longValue();
            return anonymousClass4;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/AppDwell$Dwelt;", "", "waitMs", "", "idleScrolls", "", "<init>", "(JI)V", "getWaitMs", "()J", "getIdleScrolls", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dwelt {
        private final int idleScrolls;
        private final long waitMs;

        public Dwelt(long j, int i) {
            this.waitMs = j;
            this.idleScrolls = i;
        }

        public final int getIdleScrolls() {
            return this.idleScrolls;
        }

        public final long getWaitMs() {
            return this.waitMs;
        }
    }

    public final Function0<Unit> getOnIdleScroll() {
        return this.onIdleScroll;
    }

    public final void setOnIdleScroll(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onIdleScroll = function0;
    }

    public final boolean getPaced() {
        return this.pacing.getPaced();
    }

    public static /* synthetic */ void after$default(AppDwell appDwell, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = z;
        }
        appDwell.after(str, z, z2);
    }

    public final void after(String app, boolean newScreen, boolean counts) {
        AppTempo appTempoTempoOf;
        if (getPaced() && (appTempoTempoOf = tempoOf(app)) != AppTempo.FAST) {
            this.pacing.noteAction(app, this.clock.invoke().longValue(), newScreen, appTempoTempoOf, counts, app != null ? cappedOf(app) : false);
        }
    }

    public static /* synthetic */ Object before$default(AppDwell appDwell, String str, int i, boolean z, ScreenPort screenPort, Continuation continuation, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            screenPort = null;
        }
        return appDwell.before(str, i, z, screenPort, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object before(String str, int i, boolean z, ScreenPort screenPort, Continuation<? super Dwelt> continuation) throws PageLimitReached {
        AnonymousClass1 anonymousClass1;
        long j;
        Integer num;
        int iIntValue;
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
        Object objIdleWait = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIdleWait);
            if (getPaced() && tempoOf(str) != AppTempo.FAST) {
                Integer screenCap = this.pacing.getScreenCap();
                if (z && str != null && screenCap != null && cappedOf(str) && this.pacing.capReached(str, true)) {
                    throw new PageLimitReached(str, this.pacing.screensIn(str), screenCap.intValue(), PageLimitReached.Scope.APP_SCREENS);
                }
                long jWaitBefore = this.pacing.waitBefore(this.clock.invoke().longValue(), i);
                if (jWaitBefore <= 0) {
                    return new Dwelt(0L, 0);
                }
                IdleScroll idleScroll = this.idle;
                IdleScroll idleScroll2 = null;
                if (idleScroll != null && screenPort != null && this.pacing.idleAllowed()) {
                    idleScroll2 = idleScroll;
                }
                if (idleScroll2 != null) {
                    Intrinsics.checkNotNull(screenPort);
                    anonymousClass2.J$0 = jWaitBefore;
                    anonymousClass2.label = 1;
                    objIdleWait = idleWait(screenPort, idleScroll2, jWaitBefore, anonymousClass2);
                    if (objIdleWait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jWaitBefore;
                    iIntValue = ((Number) objIdleWait).intValue();
                } else {
                    Integer numBoxInt = Boxing.boxInt(0);
                    numBoxInt.intValue();
                    anonymousClass2.L$0 = numBoxInt;
                    anonymousClass2.J$0 = jWaitBefore;
                    anonymousClass2.label = 2;
                    if (pause(jWaitBefore, anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = jWaitBefore;
                    num = numBoxInt;
                    iIntValue = num.intValue();
                }
            }
            return new Dwelt(0L, 0);
        }
        if (i2 == 1) {
            j = anonymousClass2.J$0;
            ResultKt.throwOnFailure(objIdleWait);
            iIntValue = ((Number) objIdleWait).intValue();
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = anonymousClass2.J$0;
            num = (Integer) anonymousClass2.L$0;
            ResultKt.throwOnFailure(objIdleWait);
            iIntValue = num.intValue();
        }
        return new Dwelt(j, iIntValue);
    }

    public final void userAnswered() {
        this.pacing.userAnswered();
    }

    public final void outwardEnd(String app, boolean done) {
        Intrinsics.checkNotNullParameter(app, "app");
        if (done) {
            this.pacing.outwardDone(app);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.AppDwell$pause$2, reason: invalid class name */
    /* JADX INFO: compiled from: AppDwell.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.AppDwell$pause$2", f = "AppDwell.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $ms;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$ms = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AppDwell.this.new AnonymousClass2(this.$ms, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2 function2 = AppDwell.this.sleep;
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
        C12761 c12761;
        if (continuation instanceof C12761) {
            c12761 = (C12761) continuation;
            if ((c12761.label & Integer.MIN_VALUE) != 0) {
                c12761.label -= Integer.MIN_VALUE;
            } else {
                c12761 = new C12761(continuation);
            }
        } else {
            c12761 = new C12761(continuation);
        }
        Object objWaitOrSteer = c12761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12761.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objWaitOrSteer);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(j, null);
            c12761.label = 1;
            objWaitOrSteer = SteerSignalKt.waitOrSteer(anonymousClass2, c12761);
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
    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f8 -> B:63:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object idleWait(com.wangzan101.mika.core.screen.uistate.ScreenPort r23, com.wangzan101.mika.core.screen.uistate.IdleScroll r24, long r25, kotlin.coroutines.Continuation<? super java.lang.Integer> r27) {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.cap.phone.AppDwell.idleWait(com.wangzan101.mika.core.screen.uistate.ScreenPort, com.wangzan101.mika.core.screen.uistate.IdleScroll, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final AppTempo tempoOf(String app) {
        AppTempo appTempo;
        if (app == null) {
            return AppTempo.NORMAL;
        }
        synchronized (this.tempos) {
            HashMap<String, AppTempo> map = this.tempos;
            AppTempo appTempoInvoke = map.get(app);
            if (appTempoInvoke == null) {
                appTempoInvoke = this.tempo.invoke(app);
                map.put(app, appTempoInvoke);
            }
            appTempo = appTempoInvoke;
        }
        return appTempo;
    }

    private final boolean cappedOf(String app) {
        boolean zBooleanValue;
        synchronized (this.caps) {
            HashMap<String, Boolean> map = this.caps;
            Boolean boolValueOf = map.get(app);
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(this.capped.invoke(app).booleanValue());
                map.put(app, boolValueOf);
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return zBooleanValue;
    }
}
