package com.wangzan101.mika.voice.ui;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechEvent;
import com.wangzan101.mika.voice.SpeechSession;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: VoiceHold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010?\u001a\u00020\u0011J-\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020D¢\u0006\u0004\bG\u0010HJ\u0006\u0010I\u001a\u00020\u0011J\u0006\u0010J\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0016R+\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00198F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR/\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u0012\u001a\u0004\u0018\u00010 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R/\u0010'\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00198F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0018\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010\u001eR \u0010+\u001a\b\u0012\u0004\u0012\u00020\r0,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u00101\u001a\b\u0012\u0004\u0012\u00020\u00110,X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00106\u001a\u000207X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u000f\"\u0004\b>\u0010\u0016¨\u0006K"}, d2 = {"Lcom/wangzan101/mika/voice/ui/VoiceHold;", "", "voice", "Lcom/wangzan101/mika/voice/VoiceSource;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/wangzan101/mika/voice/VoiceSource;Lkotlinx/coroutines/CoroutineScope;)V", "hold", "Lcom/wangzan101/mika/voice/HoldToTalk;", "getHold", "()Lcom/wangzan101/mika/voice/HoldToTalk;", "engineUsable", "", "getEngineUsable$app_release", "()Z", "explainUnavailable", "", "<set-?>", "holding", "getHolding", "setHolding", "(Z)V", "holding$delegate", "Landroidx/compose/runtime/MutableState;", "", "engine", "getEngine", "()Ljava/lang/String;", "setEngine", "(Ljava/lang/String;)V", "engine$delegate", "Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "sheet", "getSheet", "()Lcom/wangzan101/mika/voice/ui/VoiceSheet;", "setSheet", "(Lcom/wangzan101/mika/voice/ui/VoiceSheet;)V", "sheet$delegate", "toast", "getToast", "setToast", "toast$delegate", "ensureMic", "Lkotlin/Function0;", "getEnsureMic$app_release", "()Lkotlin/jvm/functions/Function0;", "setEnsureMic$app_release", "(Lkotlin/jvm/functions/Function0;)V", "haptic", "getHaptic$app_release", "setHaptic$app_release", "collector", "Lkotlinx/coroutines/Job;", "cardAt", "Landroidx/compose/ui/geometry/Rect;", "getCardAt$app_release", "()Landroidx/compose/ui/geometry/Rect;", "setCardAt$app_release", "(Landroidx/compose/ui/geometry/Rect;)V", "canSend", "getCanSend$app_release", "setCanSend$app_release", "begin", "move", "finger", "Landroidx/compose/ui/geometry/Offset;", "upPx", "", "cancelLiftPx", "sendLiftPx", "move-M_7yMNQ", "(JFFF)V", "end", "abort", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceHold {
    public static final int $stable = 0;
    private boolean canSend;
    private Rect cardAt;
    private Job collector;

    /* JADX INFO: renamed from: engine$delegate, reason: from kotlin metadata */
    private final MutableState engine;
    private Function0<Boolean> ensureMic;
    private Function0<Unit> haptic;
    private final HoldToTalk hold;

    /* JADX INFO: renamed from: holding$delegate, reason: from kotlin metadata */
    private final MutableState holding;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: sheet$delegate, reason: from kotlin metadata */
    private final MutableState sheet;

    /* JADX INFO: renamed from: toast$delegate, reason: from kotlin metadata */
    private final MutableState toast;
    private final com.wangzan101.mika.voice.VoiceSource voice;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureMic$lambda$1() {
        return true;
    }

    public VoiceHold(com.wangzan101.mika.voice.VoiceSource voice, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(voice, "voice");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.voice = voice;
        this.scope = scope;
        this.hold = new HoldToTalk(VoiceHold$hold$1.INSTANCE, 60000L, 200L);
        this.holding = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.engine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.sheet = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.toast = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.ensureMic = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHold$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VoiceHold.ensureMic$lambda$1());
            }
        };
        this.haptic = new Function0() { // from class: com.wangzan101.mika.voice.ui.VoiceHold$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        this.cardAt = Rect.INSTANCE.getZero();
    }

    public final HoldToTalk getHold() {
        return this.hold;
    }

    public final boolean getEngineUsable$app_release() {
        return !(this.voice.spec() instanceof SpeechEngineSpec.Unavailable);
    }

    public final void explainUnavailable() {
        setToast(null);
        SpeechEngineSpec speechEngineSpecSpec = this.voice.spec();
        SpeechEngineSpec.Unavailable unavailable = speechEngineSpecSpec instanceof SpeechEngineSpec.Unavailable ? (SpeechEngineSpec.Unavailable) speechEngineSpecSpec : null;
        if (unavailable != null) {
            setSheet(new VoiceSheet.Unavailable(unavailable.getWhy()));
        }
    }

    private final void setHolding(boolean z) {
        this.holding.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getHolding() {
        return ((Boolean) this.holding.getValue()).booleanValue();
    }

    private final void setEngine(String str) {
        this.engine.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getEngine() {
        return (String) this.engine.getValue();
    }

    public final VoiceSheet getSheet() {
        return (VoiceSheet) this.sheet.getValue();
    }

    public final void setSheet(VoiceSheet voiceSheet) {
        this.sheet.setValue(voiceSheet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getToast() {
        return (String) this.toast.getValue();
    }

    public final void setToast(String str) {
        this.toast.setValue(str);
    }

    public final Function0<Boolean> getEnsureMic$app_release() {
        return this.ensureMic;
    }

    public final void setEnsureMic$app_release(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.ensureMic = function0;
    }

    public final Function0<Unit> getHaptic$app_release() {
        return this.haptic;
    }

    public final void setHaptic$app_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.haptic = function0;
    }

    /* JADX INFO: renamed from: getCardAt$app_release, reason: from getter */
    public final Rect getCardAt() {
        return this.cardAt;
    }

    public final void setCardAt$app_release(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.cardAt = rect;
    }

    /* JADX INFO: renamed from: getCanSend$app_release, reason: from getter */
    public final boolean getCanSend() {
        return this.canSend;
    }

    public final void setCanSend$app_release(boolean z) {
        this.canSend = z;
    }

    public final void begin() {
        if (getHolding()) {
            return;
        }
        setToast(null);
        this.hold.reset();
        SpeechEngineSpec speechEngineSpecSpec = this.voice.spec();
        if (speechEngineSpecSpec instanceof SpeechEngineSpec.Unavailable) {
            setSheet(new VoiceSheet.Unavailable(((SpeechEngineSpec.Unavailable) speechEngineSpecSpec).getWhy()));
            return;
        }
        if (this.ensureMic.invoke().booleanValue()) {
            this.haptic.invoke();
            SpeechSession speechSessionStart$default = com.wangzan101.mika.voice.VoiceSource.DefaultImpls.start$default(this.voice, null, 1, null);
            setEngine(VoiceCopy.INSTANCE.engine(speechEngineSpecSpec));
            this.hold.press(speechSessionStart$default);
            setHolding(true);
            Job job = this.collector;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.collector = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(speechSessionStart$default, this, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.ui.VoiceHold$begin$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceHold.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.voice.ui.VoiceHold$begin$1", f = "VoiceHold.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SpeechSession $session;
        int label;
        final /* synthetic */ VoiceHold this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SpeechSession speechSession, VoiceHold voiceHold, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$session = speechSession;
            this.this$0 = voiceHold;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$session, this.this$0, continuation);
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
                Flow<SpeechEvent> events = this.$session.getEvents();
                final VoiceHold voiceHold = this.this$0;
                this.label = 1;
                if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.voice.ui.VoiceHold.begin.1.1
                    public final Object emit(SpeechEvent speechEvent, Continuation<? super Unit> continuation) {
                        voiceHold.getHold().onEvent(speechEvent);
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((SpeechEvent) obj2, (Continuation<? super Unit>) continuation);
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

    /* JADX INFO: renamed from: move-M_7yMNQ, reason: not valid java name */
    public final void m9379moveM_7yMNQ(long finger, float upPx, float cancelLiftPx, float sendLiftPx) {
        if (getHolding()) {
            VoiceAim voiceAimM9388voiceAimULxng0E = VoiceHoldKt.m9388voiceAimULxng0E(finger, this.cardAt, upPx, cancelLiftPx, sendLiftPx);
            this.hold.aim(voiceAimM9388voiceAimULxng0E == VoiceAim.Cancel, voiceAimM9388voiceAimULxng0E == VoiceAim.Send && this.canSend);
        }
    }

    public final void end() {
        if (getHolding()) {
            setHolding(false);
            this.hold.release();
        }
    }

    public final void abort() {
        setHolding(false);
        this.hold.dispose();
        Job job = this.collector;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.collector = null;
    }
}
