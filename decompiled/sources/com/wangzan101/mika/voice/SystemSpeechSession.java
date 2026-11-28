package com.wangzan101.mika.voice;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.speech.RecognitionListener;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.SpeechRecognizer;
import com.wangzan101.mika.core.eval.RunFacts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: SystemSpeech.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000©\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004*\u0001_\b\u0007\u0018\u0000 a2\u00020\u0001:\u0001aB\u0083\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\n0\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\u001e\b\u0002\u0010\u0010\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010<\u001a\u00020\nH\u0002J\b\u0010?\u001a\u00020\nH\u0002J\b\u0010@\u001a\u00020\nH\u0002J\b\u0010A\u001a\u00020\nH\u0016J\b\u0010B\u001a\u00020\nH\u0016J\b\u0010C\u001a\u00020\u0005H\u0002J\u0010\u0010D\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0005H\u0002J\u0010\u0010F\u001a\u00020\n2\u0006\u0010G\u001a\u00020%H\u0002J\u0010\u0010H\u001a\u00020\n2\u0006\u0010I\u001a\u000200H\u0002J\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KH\u0002J\b\u0010M\u001a\u00020NH\u0002J\b\u0010O\u001a\u00020\nH\u0002J\b\u0010P\u001a\u00020\u0005H\u0002J\b\u0010Q\u001a\u00020\nH\u0002J\b\u0010R\u001a\u00020\nH\u0002J\u0010\u0010S\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u001eH\u0002J\b\u0010U\u001a\u00020\nH\u0002J\u0012\u0010V\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\u0005H\u0002J\b\u0010X\u001a\u00020\nH\u0002J\u0016\u0010Y\u001a\u00020\n2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0012\u0010[\u001a\u00020\u00072\b\u0010\\\u001a\u0004\u0018\u00010]H\u0002J\u0015\u0010^\u001a\u00020_2\u0006\u0010G\u001a\u00020%H\u0002¢\u0006\u0002\u0010`R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\n \u0015*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/wangzan101/mika/voice/SystemSpeechSession;", "Lcom/wangzan101/mika/voice/SpeechSession;", "context", "Landroid/content/Context;", "onDevice", "", "languageTag", "", "onNoResponse", "Lkotlin/Function0;", "", "onAnswered", "Lkotlin/Function1;", "attempts", "", "compatibility", "serviceWithoutMic", "Lkotlin/Function2;", "Lcom/wangzan101/mika/voice/SpeechServiceTarget;", "<init>", "(Landroid/content/Context;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/List;ZLkotlin/jvm/functions/Function2;)V", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "out", "Lcom/wangzan101/mika/voice/SessionEvents;", "segments", "Lcom/wangzan101/mika/voice/Segments;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "getLive", "()Z", "recognizer", "Landroid/speech/SpeechRecognizer;", "serviceLease", "Lcom/wangzan101/mika/voice/SpeechServiceLease;", "bindingPending", "generation", "", "usingOnDevice", "tag", "retagged", "asking", "attempt", "", "holding", "restarts", "Lcom/wangzan101/mika/voice/Restarts;", "restartPending", "answered", "reported", "notedSilent", "timeout", "Ljava/lang/Runnable;", "silence", "bindingTimeout", "concludeSilence", "askTimeout", "restart", "concludeRelease", "noteSilent", "release", "cancel", "done", AbstractCircuitBreaker.PROPERTY_NAME, "preferOnDevice", "startRecognizer", "rec", "handleError", "error", "explained", "Lcom/wangzan101/mika/voice/SpeechFailure;", "why", "request", "Landroid/content/Intent;", "listen", "retag", "toOnline", "afterSwitch", RunFacts.LEGACY_FINISH, "e", "emptySegment", "heard", "remember", "teardown", "onMain", "block", "firstText", "results", "Landroid/os/Bundle;", "listenerFor", "com/wangzan101/mika/voice/SystemSpeechSession$listenerFor$1", "(Landroid/speech/SpeechRecognizer;)Lcom/wangzan101/mika/voice/SystemSpeechSession$listenerFor$1;", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemSpeechSession implements SpeechSession {
    public static final long FINAL_WAIT_MS = 2000;
    public static final long NO_RESPONSE_MS = 3000;
    private boolean answered;
    private final Runnable askTimeout;
    private boolean asking;
    private int attempt;
    private final List<String> attempts;
    private boolean bindingPending;
    private final Runnable bindingTimeout;
    private final boolean compatibility;
    private final Context context;
    private final Flow<SpeechEvent> events;
    private long generation;
    private boolean holding;
    private final String languageTag;
    private final boolean live;
    private final Handler main;
    private boolean notedSilent;
    private final Function1<String, Unit> onAnswered;
    private final boolean onDevice;
    private final Function0<Unit> onNoResponse;
    private final SessionEvents out;
    private SpeechRecognizer recognizer;
    private boolean reported;
    private final Runnable restart;
    private boolean restartPending;
    private final Restarts restarts;
    private boolean retagged;
    private final Segments segments;
    private SpeechServiceLease serviceLease;
    private final Function2<String, Boolean, SpeechServiceTarget> serviceWithoutMic;
    private final Runnable silence;
    private String tag;
    private final Runnable timeout;
    private boolean usingOnDevice;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public SystemSpeechSession(Context context, boolean z, String languageTag, Function0<Unit> onNoResponse, Function1<? super String, Unit> onAnswered, List<String> attempts, boolean z2, Function2<? super String, ? super Boolean, SpeechServiceTarget> serviceWithoutMic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(languageTag, "languageTag");
        Intrinsics.checkNotNullParameter(onNoResponse, "onNoResponse");
        Intrinsics.checkNotNullParameter(onAnswered, "onAnswered");
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        Intrinsics.checkNotNullParameter(serviceWithoutMic, "serviceWithoutMic");
        this.onDevice = z;
        this.languageTag = languageTag;
        this.onNoResponse = onNoResponse;
        this.onAnswered = onAnswered;
        this.attempts = attempts;
        this.compatibility = z2;
        this.serviceWithoutMic = serviceWithoutMic;
        this.context = context.getApplicationContext();
        this.main = new Handler(Looper.getMainLooper());
        SessionEvents sessionEvents = new SessionEvents();
        this.out = sessionEvents;
        this.segments = new Segments();
        this.events = sessionEvents.getFlow();
        this.live = true;
        this.tag = languageTag;
        this.holding = true;
        this.restarts = new Restarts();
        this.timeout = new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.concludeRelease();
            }
        };
        this.silence = new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechSession.silence$lambda$3(this.f$0);
            }
        };
        this.bindingTimeout = new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechSession.bindingTimeout$lambda$4(this.f$0);
            }
        };
        this.askTimeout = new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechSession.askTimeout$lambda$5(this.f$0);
            }
        };
        this.restart = new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SystemSpeechSession.restart$lambda$6(this.f$0);
            }
        };
        onMain(new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SystemSpeechSession._init_$lambda$20(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return SpeechSession.DefaultImpls.getUnlimited(this);
    }

    public /* synthetic */ SystemSpeechSession(Context context, boolean z, String str, Function0 function0, Function1 function1, List list, boolean z2, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, str, (i & 8) != 0 ? new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SystemSpeechSession._init_$lambda$1((String) obj);
            }
        } : function1, (i & 32) != 0 ? CollectionsKt.listOf((Object) null) : list, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? new Function2() { // from class: com.wangzan101.mika.voice.SystemSpeechSession.3
            public final Void invoke(String str2, boolean z3) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke((String) obj, ((Boolean) obj2).booleanValue());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String str) {
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.live;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void silence$lambda$3(SystemSpeechSession systemSpeechSession) {
        if (systemSpeechSession.done()) {
            return;
        }
        if (!systemSpeechSession.answered && systemSpeechSession.holding && systemSpeechSession.attempt + 1 < systemSpeechSession.attempts.size()) {
            systemSpeechSession.attempt++;
            systemSpeechSession.open(false);
        } else {
            systemSpeechSession.concludeSilence();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindingTimeout$lambda$4(SystemSpeechSession systemSpeechSession) {
        if (!systemSpeechSession.bindingPending || systemSpeechSession.done()) {
            return;
        }
        systemSpeechSession.bindingPending = false;
        if (systemSpeechSession.holding && systemSpeechSession.attempt + 1 < systemSpeechSession.attempts.size()) {
            systemSpeechSession.attempt++;
            systemSpeechSession.open(false);
        } else {
            systemSpeechSession.concludeSilence();
        }
    }

    private final void concludeSilence() {
        if (done()) {
            return;
        }
        SystemSpeech.Outcome outcomeAfterSilence = SystemSpeech.INSTANCE.afterSilence(this.answered);
        if (outcomeAfterSilence instanceof SystemSpeech.Outcome.Fail) {
            noteSilent();
            finish(new SpeechEvent.Failed(((SystemSpeech.Outcome.Fail) outcomeAfterSilence).getWhy()));
        } else {
            finish(new SpeechEvent.Final(this.segments.full()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askTimeout$lambda$5(SystemSpeechSession systemSpeechSession) {
        if (!systemSpeechSession.asking || systemSpeechSession.done()) {
            return;
        }
        systemSpeechSession.asking = false;
        systemSpeechSession.toOnline();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void restart$lambda$6(SystemSpeechSession systemSpeechSession) {
        systemSpeechSession.restartPending = false;
        if (systemSpeechSession.done()) {
            return;
        }
        if (systemSpeechSession.holding) {
            systemSpeechSession.listen();
        } else {
            systemSpeechSession.concludeRelease();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void concludeRelease() {
        if (done()) {
            return;
        }
        SystemSpeech.Outcome outcomeAfterReleaseWait = SystemSpeech.INSTANCE.afterReleaseWait(this.answered);
        if (outcomeAfterReleaseWait instanceof SystemSpeech.Outcome.Fail) {
            noteSilent();
            finish(new SpeechEvent.Failed(((SystemSpeech.Outcome.Fail) outcomeAfterReleaseWait).getWhy()));
        } else {
            finish(new SpeechEvent.Final(this.segments.full()));
        }
    }

    private final void noteSilent() {
        if (this.notedSilent) {
            return;
        }
        this.notedSilent = true;
        this.onNoResponse.invoke();
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void release() {
        onMain(new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SystemSpeechSession.release$lambda$7(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit release$lambda$7(SystemSpeechSession systemSpeechSession) {
        SpeechRecognizer speechRecognizer;
        if (!systemSpeechSession.holding || systemSpeechSession.done()) {
            return Unit.INSTANCE;
        }
        systemSpeechSession.holding = false;
        if (systemSpeechSession.bindingPending) {
            systemSpeechSession.finish(new SpeechEvent.Final(systemSpeechSession.segments.full()));
            return Unit.INSTANCE;
        }
        if (systemSpeechSession.restartPending) {
            systemSpeechSession.finish(new SpeechEvent.Final(systemSpeechSession.segments.full()));
            return Unit.INSTANCE;
        }
        try {
            try {
                if (!systemSpeechSession.asking && (speechRecognizer = systemSpeechSession.recognizer) != null) {
                    speechRecognizer.stopListening();
                }
                if (!systemSpeechSession.done()) {
                    systemSpeechSession.main.postDelayed(systemSpeechSession.timeout, 2000L);
                }
            } catch (RuntimeException unused) {
                systemSpeechSession.handleError(5);
                if (!systemSpeechSession.done()) {
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            if (!systemSpeechSession.done()) {
                systemSpeechSession.main.postDelayed(systemSpeechSession.timeout, 2000L);
            }
            throw th;
        }
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void cancel() {
        if (this.out.cancel()) {
            onMain(new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SystemSpeechSession.cancel$lambda$8(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancel$lambda$8(SystemSpeechSession systemSpeechSession) {
        try {
            SpeechRecognizer speechRecognizer = systemSpeechSession.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.cancel();
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            systemSpeechSession.teardown();
            throw th;
        }
        systemSpeechSession.teardown();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean done() {
        return this.out.getFinished() || this.out.getCancelled();
    }

    private final void open(boolean preferOnDevice) {
        SpeechRecognizer speechRecognizer;
        SpeechServiceLease speechServiceLeaseForService;
        Object objM9749constructorimpl;
        if (done()) {
            return;
        }
        teardown();
        this.answered = false;
        this.reported = false;
        final long j = this.generation;
        if (!preferOnDevice || Build.VERSION.SDK_INT < 31) {
            speechRecognizer = null;
        } else {
            try {
                Result.Companion companion = Result.INSTANCE;
                SystemSpeechSession systemSpeechSession = this;
                objM9749constructorimpl = Result.m9749constructorimpl(SpeechRecognizer.createOnDeviceSpeechRecognizer(this.context));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            speechRecognizer = (SpeechRecognizer) objM9749constructorimpl;
        }
        this.usingOnDevice = speechRecognizer != null;
        if (speechRecognizer != null) {
            startRecognizer(speechRecognizer);
            return;
        }
        String str = (String) CollectionsKt.getOrNull(this.attempts, this.attempt);
        final ComponentName componentNameUnflattenFromString = str != null ? ComponentName.unflattenFromString(str) : null;
        if (!this.compatibility || componentNameUnflattenFromString == null) {
            speechServiceLeaseForService = null;
        } else {
            SpeechServiceLease.Companion companion3 = SpeechServiceLease.INSTANCE;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            speechServiceLeaseForService = companion3.forService(context, componentNameUnflattenFromString, new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SystemSpeechSession.open$lambda$11(this.f$0, j, componentNameUnflattenFromString);
                }
            }, new Function0() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SystemSpeechSession.open$lambda$12(this.f$0, j);
                }
            });
        }
        if (speechServiceLeaseForService != null) {
            this.serviceLease = speechServiceLeaseForService;
            this.bindingPending = true;
            this.main.postDelayed(this.bindingTimeout, 3000L);
            if (speechServiceLeaseForService.start() || done() || this.generation != j) {
                return;
            }
            this.serviceLease = null;
            this.bindingPending = false;
            this.main.removeCallbacks(this.bindingTimeout);
            speechServiceLeaseForService.close();
        }
        open$begin(this, j, componentNameUnflattenFromString);
    }

    private static final void open$begin(SystemSpeechSession systemSpeechSession, long j, ComponentName componentName) {
        Object objM9749constructorimpl;
        if (systemSpeechSession.done() || systemSpeechSession.generation != j) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(SpeechRecognizer.createSpeechRecognizer(systemSpeechSession.context, componentName));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        SpeechRecognizer speechRecognizer = (SpeechRecognizer) objM9749constructorimpl;
        if (speechRecognizer == null) {
            systemSpeechSession.handleError(5);
        } else {
            systemSpeechSession.startRecognizer(speechRecognizer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit open$lambda$11(SystemSpeechSession systemSpeechSession, long j, ComponentName componentName) {
        if (systemSpeechSession.generation == j && !systemSpeechSession.done() && systemSpeechSession.bindingPending) {
            systemSpeechSession.bindingPending = false;
            systemSpeechSession.main.removeCallbacks(systemSpeechSession.bindingTimeout);
            open$begin(systemSpeechSession, j, componentName);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit open$lambda$12(SystemSpeechSession systemSpeechSession, long j) {
        if (systemSpeechSession.generation == j && !systemSpeechSession.done()) {
            systemSpeechSession.bindingPending = false;
            systemSpeechSession.main.removeCallbacks(systemSpeechSession.bindingTimeout);
            systemSpeechSession.handleError(5);
        }
        return Unit.INSTANCE;
    }

    private final void startRecognizer(SpeechRecognizer rec) {
        this.recognizer = rec;
        try {
            rec.setRecognitionListener(listenerFor(rec));
            listen();
        } catch (RuntimeException unused) {
            handleError(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(int error) {
        if (done()) {
            return;
        }
        if (this.usingOnDevice && SystemSpeech.INSTANCE.languageMissing$app_release(error) && this.segments.full().length() == 0) {
            heard(false);
            if (retag()) {
                return;
            }
            toOnline();
            return;
        }
        SystemSpeech.Outcome outcomeAfterError = SystemSpeech.INSTANCE.afterError(error, this.holding, this.segments.full().length() > 0, this.compatibility && this.attempt + 1 < this.attempts.size());
        if (Intrinsics.areEqual(outcomeAfterError, SystemSpeech.Outcome.NextService.INSTANCE)) {
            this.attempt++;
            open(false);
            return;
        }
        heard(SystemSpeech.INSTANCE.failureOf(error) == null);
        if (Intrinsics.areEqual(outcomeAfterError, SystemSpeech.Outcome.Retry.INSTANCE)) {
            emptySegment();
            return;
        }
        if (Intrinsics.areEqual(outcomeAfterError, SystemSpeech.Outcome.Finish.INSTANCE)) {
            finish(new SpeechEvent.Final(this.segments.full()));
        } else if (outcomeAfterError instanceof SystemSpeech.Outcome.Fail) {
            finish(new SpeechEvent.Failed(explained(((SystemSpeech.Outcome.Fail) outcomeAfterError).getWhy())));
        } else if (!Intrinsics.areEqual(outcomeAfterError, SystemSpeech.Outcome.NextService.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final SpeechFailure explained(SpeechFailure why) {
        ComponentName componentNameUnflattenFromString;
        if (!Intrinsics.areEqual(why, SpeechFailure.NoPermission.INSTANCE)) {
            return why;
        }
        String str = (String) CollectionsKt.getOrNull(this.attempts, this.attempt);
        SpeechServiceTarget speechServiceTargetInvoke = this.serviceWithoutMic.invoke((str == null || (componentNameUnflattenFromString = ComponentName.unflattenFromString(str)) == null) ? null : componentNameUnflattenFromString.getPackageName(), Boolean.valueOf(this.usingOnDevice));
        return speechServiceTargetInvoke != null ? new SpeechFailure.ServiceNoPermission(speechServiceTargetInvoke) : why;
    }

    private final Intent request() {
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
        intent.putExtra("android.speech.extra.LANGUAGE", this.tag);
        intent.putExtra("calling_package", this.context.getPackageName());
        if (!this.usingOnDevice && this.onDevice) {
            intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
        }
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listen() {
        Intent intentRequest = request();
        this.main.removeCallbacks(this.silence);
        this.main.postDelayed(this.silence, 3000L);
        try {
            SpeechRecognizer speechRecognizer = this.recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.startListening(intentRequest);
            }
        } catch (RuntimeException unused) {
            handleError(5);
        }
    }

    private final boolean retag() {
        Object objM9749constructorimpl;
        final SpeechRecognizer speechRecognizer = this.recognizer;
        if (speechRecognizer == null || this.retagged || Build.VERSION.SDK_INT < 33) {
            return false;
        }
        this.retagged = true;
        RecognitionSupportCallback recognitionSupportCallback = new RecognitionSupportCallback() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$retag$callback$1
            @Override // android.speech.RecognitionSupportCallback
            public void onSupportResult(RecognitionSupport support) {
                Intrinsics.checkNotNullParameter(support, "support");
                List<String> installedOnDeviceLanguages = support.getInstalledOnDeviceLanguages();
                Intrinsics.checkNotNullExpressionValue(installedOnDeviceLanguages, "getInstalledOnDeviceLanguages(...)");
                answer(installedOnDeviceLanguages);
            }

            @Override // android.speech.RecognitionSupportCallback
            public void onError(int error) {
                answer(CollectionsKt.emptyList());
            }

            private final void answer(List<String> installed) {
                if (this.this$0.asking && this.this$0.recognizer == speechRecognizer && !this.this$0.done()) {
                    this.this$0.asking = false;
                    this.this$0.main.removeCallbacks(this.this$0.askTimeout);
                    String strInstalledTag = SystemSpeech.INSTANCE.installedTag(this.this$0.tag, installed);
                    if (strInstalledTag == null || Intrinsics.areEqual(strInstalledTag, this.this$0.tag)) {
                        this.this$0.toOnline();
                        return;
                    }
                    this.this$0.tag = strInstalledTag;
                    this.this$0.listen();
                    this.this$0.afterSwitch();
                }
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemSpeechSession systemSpeechSession = this;
            speechRecognizer.checkRecognitionSupport(request(), this.context.getMainExecutor(), recognitionSupportCallback);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        boolean zM9756isSuccessimpl = Result.m9756isSuccessimpl(objM9749constructorimpl);
        this.asking = zM9756isSuccessimpl;
        if (zM9756isSuccessimpl) {
            this.main.postDelayed(this.askTimeout, 3000L);
        }
        return this.asking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toOnline() {
        this.tag = this.languageTag;
        open(false);
        afterSwitch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterSwitch() {
        if (this.holding || done()) {
            return;
        }
        SpeechRecognizer speechRecognizer = this.recognizer;
        if (speechRecognizer != null) {
            speechRecognizer.stopListening();
        }
        this.main.removeCallbacks(this.timeout);
        this.main.postDelayed(this.timeout, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish(SpeechEvent e) {
        this.main.removeCallbacks(this.timeout);
        this.out.finish(e);
        teardown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emptySegment() {
        Restarts.Decision decisionOnEmpty = this.restarts.onEmpty(SystemClock.elapsedRealtime());
        if (Intrinsics.areEqual(decisionOnEmpty, Restarts.Decision.GiveUp.INSTANCE)) {
            finish(new SpeechEvent.Final(this.segments.full()));
        } else {
            if (!(decisionOnEmpty instanceof Restarts.Decision.Restart)) {
                throw new NoWhenBranchMatchedException();
            }
            this.restartPending = true;
            this.main.postDelayed(this.restart, ((Restarts.Decision.Restart) decisionOnEmpty).getDelayMs());
        }
    }

    static /* synthetic */ void heard$default(SystemSpeechSession systemSpeechSession, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        systemSpeechSession.heard(z);
    }

    private final void heard(boolean remember) {
        this.answered = true;
        this.main.removeCallbacks(this.silence);
        if (!remember || this.reported) {
            return;
        }
        this.reported = true;
        this.onAnswered.invoke(this.usingOnDevice ? null : (String) CollectionsKt.getOrNull(this.attempts, this.attempt));
    }

    private final void teardown() {
        Object objM9749constructorimpl;
        this.generation++;
        this.bindingPending = false;
        this.main.removeCallbacks(this.bindingTimeout);
        this.main.removeCallbacks(this.timeout);
        this.main.removeCallbacks(this.silence);
        this.main.removeCallbacks(this.restart);
        this.main.removeCallbacks(this.askTimeout);
        this.asking = false;
        this.restartPending = false;
        SpeechRecognizer speechRecognizer = this.recognizer;
        this.recognizer = null;
        this.usingOnDevice = false;
        if (speechRecognizer != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SystemSpeechSession systemSpeechSession = this;
                speechRecognizer.destroy();
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        SpeechServiceLease speechServiceLease = this.serviceLease;
        this.serviceLease = null;
        if (speechServiceLease != null) {
            speechServiceLease.close();
        }
    }

    private final void onMain(final Function0<Unit> block) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            this.main.post(new Runnable() { // from class: com.wangzan101.mika.voice.SystemSpeechSession$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String firstText(Bundle results) {
        ArrayList<String> stringArrayList;
        String str = (results == null || (stringArrayList = results.getStringArrayList("results_recognition")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayList);
        return str == null ? "" : str;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.wangzan101.mika.voice.SystemSpeechSession$listenerFor$1] */
    private final AnonymousClass1 listenerFor(final SpeechRecognizer rec) {
        return new RecognitionListener() { // from class: com.wangzan101.mika.voice.SystemSpeechSession.listenerFor.1
            private final boolean current() {
                return SystemSpeechSession.this.recognizer == rec && !SystemSpeechSession.this.done();
            }

            @Override // android.speech.RecognitionListener
            public void onReadyForSpeech(Bundle params) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onBeginningOfSpeech() {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onBufferReceived(byte[] buffer) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onEndOfSpeech() {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onEvent(int eventType, Bundle params) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onRmsChanged(float rmsdB) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                    SystemSpeechSession.this.out.send(new SpeechEvent.Level(RangesKt.coerceIn((rmsdB + 2.0f) / 12.0f, 0.0f, 1.0f)));
                }
            }

            @Override // android.speech.RecognitionListener
            public void onPartialResults(Bundle partialResults) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                    String strFirstText = SystemSpeechSession.this.firstText(partialResults);
                    if (StringsKt.isBlank(strFirstText)) {
                        return;
                    }
                    SystemSpeechSession.this.restarts.onSpeech();
                    SystemSpeechSession.this.out.send(Segments.INSTANCE.split(SystemSpeechSession.this.segments.partial(strFirstText)));
                }
            }

            @Override // android.speech.RecognitionListener
            public void onResults(Bundle results) {
                if (current()) {
                    SystemSpeechSession.heard$default(SystemSpeechSession.this, false, 1, null);
                    String strFirstText = SystemSpeechSession.this.firstText(results);
                    SystemSpeechSession.this.segments.segmentDone(strFirstText);
                    if (!SystemSpeechSession.this.holding) {
                        SystemSpeechSession.this.finish(new SpeechEvent.Final(SystemSpeechSession.this.segments.full()));
                        return;
                    }
                    if (StringsKt.isBlank(strFirstText)) {
                        SystemSpeechSession.this.emptySegment();
                        return;
                    }
                    SystemSpeechSession.this.restarts.onSpeech();
                    SystemSpeechSession.this.out.send(Segments.INSTANCE.split(SystemSpeechSession.this.segments.full()));
                    SystemSpeechSession.this.restartPending = true;
                    SystemSpeechSession.this.main.post(SystemSpeechSession.this.restart);
                }
            }

            @Override // android.speech.RecognitionListener
            public void onError(int error) {
                if (current()) {
                    SystemSpeechSession.this.handleError(error);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$20(SystemSpeechSession systemSpeechSession) {
        systemSpeechSession.open(systemSpeechSession.onDevice && CollectionsKt.firstOrNull((List) systemSpeechSession.attempts) == null);
        return Unit.INSTANCE;
    }
}
