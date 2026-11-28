package com.wangzan101.mika.capsule;

import android.content.Context;
import android.os.SystemClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Rect;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.HoldToTalk;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechEvent;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.VoiceSource;
import com.wangzan101.mika.voice.ui.VoiceCopy;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: CapsuleVoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u0000 W2\u00020\u0001:\u0002VWB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010I\u001a\u00020J2\u0006\u0010,\u001a\u00020+2\u0006\u0010!\u001a\u00020\u0015J\u001e\u0010K\u001a\u00020\r2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020PJ\u000e\u0010Q\u001a\u00020\r2\u0006\u0010R\u001a\u00020\u000bJ\b\u0010S\u001a\u00020\rH\u0002J\u0006\u0010T\u001a\u00020\rJ\b\u0010U\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR+\u0010!\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR+\u0010%\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u001c\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010,\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020+8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010\u001c\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R+\u00102\u001a\u00020+2\u0006\u0010\u0014\u001a\u00020+8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u001c\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\u001a\u00106\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010<\u001a\u000207X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00109\"\u0004\b>\u0010;R\u0010\u0010?\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTalk;", "", "context", "Landroid/content/Context;", "voice", "Lkotlin/Function0;", "Lcom/wangzan101/mika/voice/VoiceSource;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onResult", "Lkotlin/Function2;", "Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;", "Lcom/wangzan101/mika/voice/HoldToTalk$State;", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", "hold", "Lcom/wangzan101/mika/voice/HoldToTalk;", "getHold", "()Lcom/wangzan101/mika/voice/HoldToTalk;", "<set-?>", "", "active", "getActive", "()Z", "setActive", "(Z)V", "active$delegate", "Landroidx/compose/runtime/MutableState;", "released", "getReleased", "setReleased", "released$delegate", "byTouch", "getByTouch", "setByTouch", "byTouch$delegate", "aim", "getAim", "()Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;", "setAim", "(Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;)V", "aim$delegate", "", TerminalActivity.EXTRA_TITLE, "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "title$delegate", "engine", "getEngine", "setEngine", "engine$delegate", "cancelAt", "Landroidx/compose/ui/geometry/Rect;", "getCancelAt", "()Landroidx/compose/ui/geometry/Rect;", "setCancelAt", "(Landroidx/compose/ui/geometry/Rect;)V", "editAt", "getEditAt", "setEditAt", "drop", "collector", "Lkotlinx/coroutines/Job;", "ticker", "watcher", "watchdog", "Lcom/wangzan101/mika/capsule/VoiceWait;", "waitMs", "", "startedAt", "begin", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin;", "move", "x", "", "y", "slopPx", "", RunFacts.LEGACY_FINISH, MainScreenWatch.KEY_AT, "armWatchdog", "abort", "stop", "Begin", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapsuleTalk {
    public static final long HOLD_MS = 400;
    public static final long MAX_MS = 60000;
    public static final long MIN_TOTAL_MS = 500;
    private static final long TICK_MS = 100;
    private static final long WAIT_PROVIDER_MS = 35000;
    private static final long WAIT_STREAM_MS = 25000;
    private static final long WAIT_SYSTEM_MS = 8000;

    /* JADX INFO: renamed from: active$delegate, reason: from kotlin metadata */
    private final MutableState active;

    /* JADX INFO: renamed from: aim$delegate, reason: from kotlin metadata */
    private final MutableState aim;

    /* JADX INFO: renamed from: byTouch$delegate, reason: from kotlin metadata */
    private final MutableState byTouch;
    private Rect cancelAt;
    private Job collector;
    private final Context context;
    private CapsuleVoice.Drop drop;
    private Rect editAt;

    /* JADX INFO: renamed from: engine$delegate, reason: from kotlin metadata */
    private final MutableState engine;
    private final HoldToTalk hold;
    private final Function2<CapsuleVoice.Drop, HoldToTalk.State, Unit> onResult;

    /* JADX INFO: renamed from: released$delegate, reason: from kotlin metadata */
    private final MutableState released;
    private final CoroutineScope scope;
    private long startedAt;
    private Job ticker;

    /* JADX INFO: renamed from: title$delegate, reason: from kotlin metadata */
    private final MutableState title;
    private final Function0<VoiceSource> voice;
    private long waitMs;
    private final VoiceWait watchdog;
    private Job watcher;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public CapsuleTalk(Context context, Function0<? extends VoiceSource> voice, CoroutineScope scope, Function2<? super CapsuleVoice.Drop, ? super HoldToTalk.State, Unit> onResult) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(voice, "voice");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.context = context;
        this.voice = voice;
        this.scope = scope;
        this.onResult = onResult;
        this.hold = new HoldToTalk(CapsuleTalk$hold$1.INSTANCE, 60000L, 100L);
        this.active = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.released = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.byTouch = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
        this.aim = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CapsuleVoice.Drop.Send, null, 2, null);
        this.title = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.engine = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.cancelAt = Rect.INSTANCE.getZero();
        this.editAt = Rect.INSTANCE.getZero();
        this.watchdog = new VoiceWait(scope, new Function0() { // from class: com.wangzan101.mika.capsule.CapsuleTalk$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CapsuleTalk.watchdog$lambda$0(this.f$0);
            }
        });
        this.waitMs = 35000L;
    }

    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin;", "", "Started", "NoPermission", "Unavailable", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$NoPermission;", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$Started;", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$Unavailable;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Begin {

        /* JADX INFO: compiled from: CapsuleVoice.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$Started;", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Started implements Begin {
            public static final int $stable = 0;
            public static final Started INSTANCE = new Started();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Started)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 774162493;
            }

            public String toString() {
                return "Started";
            }

            private Started() {
            }
        }

        /* JADX INFO: compiled from: CapsuleVoice.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$NoPermission;", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoPermission implements Begin {
            public static final int $stable = 0;
            public static final NoPermission INSTANCE = new NoPermission();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoPermission)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -790093772;
            }

            public String toString() {
                return "NoPermission";
            }

            private NoPermission() {
            }
        }

        /* JADX INFO: compiled from: CapsuleVoice.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin$Unavailable;", "Lcom/wangzan101/mika/capsule/CapsuleTalk$Begin;", "why", "Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;)V", "getWhy", "()Lcom/wangzan101/mika/voice/SpeechEngineSpec$Why;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unavailable implements Begin {
            public static final int $stable = 0;
            private final SpeechEngineSpec.Why why;

            public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, SpeechEngineSpec.Why why, int i, Object obj) {
                if ((i & 1) != 0) {
                    why = unavailable.why;
                }
                return unavailable.copy(why);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SpeechEngineSpec.Why getWhy() {
                return this.why;
            }

            public final Unavailable copy(SpeechEngineSpec.Why why) {
                Intrinsics.checkNotNullParameter(why, "why");
                return new Unavailable(why);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unavailable) && this.why == ((Unavailable) other).why;
            }

            public int hashCode() {
                return this.why.hashCode();
            }

            public String toString() {
                return "Unavailable(why=" + this.why + ")";
            }

            public Unavailable(SpeechEngineSpec.Why why) {
                Intrinsics.checkNotNullParameter(why, "why");
                this.why = why;
            }

            public final SpeechEngineSpec.Why getWhy() {
                return this.why;
            }
        }
    }

    public final HoldToTalk getHold() {
        return this.hold;
    }

    private final void setActive(boolean z) {
        this.active.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getActive() {
        return ((Boolean) this.active.getValue()).booleanValue();
    }

    private final void setReleased(boolean z) {
        this.released.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getReleased() {
        return ((Boolean) this.released.getValue()).booleanValue();
    }

    private final void setByTouch(boolean z) {
        this.byTouch.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getByTouch() {
        return ((Boolean) this.byTouch.getValue()).booleanValue();
    }

    private final void setAim(CapsuleVoice.Drop drop) {
        this.aim.setValue(drop);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CapsuleVoice.Drop getAim() {
        return (CapsuleVoice.Drop) this.aim.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getTitle() {
        return (String) this.title.getValue();
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title.setValue(str);
    }

    private final void setEngine(String str) {
        this.engine.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getEngine() {
        return (String) this.engine.getValue();
    }

    public final Rect getCancelAt() {
        return this.cancelAt;
    }

    public final void setCancelAt(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.cancelAt = rect;
    }

    public final Rect getEditAt() {
        return this.editAt;
    }

    public final void setEditAt(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.editAt = rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit watchdog$lambda$0(CapsuleTalk capsuleTalk) {
        if (!capsuleTalk.getActive() || !capsuleTalk.getReleased()) {
            return Unit.INSTANCE;
        }
        CapsuleVoice.Drop aim = capsuleTalk.drop;
        if (aim == null) {
            aim = capsuleTalk.getAim();
        }
        capsuleTalk.abort();
        capsuleTalk.onResult.invoke(aim, new HoldToTalk.State.Problem(null));
        return Unit.INSTANCE;
    }

    public final Begin begin(String title, boolean byTouch) {
        long j;
        Intrinsics.checkNotNullParameter(title, "title");
        if (getActive() && !getReleased()) {
            return Begin.Started.INSTANCE;
        }
        VoiceSource voiceSourceInvoke = this.voice.invoke();
        SpeechEngineSpec speechEngineSpecSpec = voiceSourceInvoke.spec();
        if (speechEngineSpecSpec instanceof SpeechEngineSpec.Unavailable) {
            return new Begin.Unavailable(((SpeechEngineSpec.Unavailable) speechEngineSpecSpec).getWhy());
        }
        if (this.context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            return Begin.NoPermission.INSTANCE;
        }
        if (getActive()) {
            stop();
        }
        this.hold.reset();
        SpeechSession speechSessionStart$default = VoiceSource.DefaultImpls.start$default(voiceSourceInvoke, null, 1, null);
        setTitle(title);
        setByTouch(byTouch);
        setEngine(VoiceCopy.INSTANCE.engine(speechEngineSpecSpec));
        if (speechEngineSpecSpec instanceof SpeechEngineSpec.System) {
            j = 8000;
        } else {
            j = speechEngineSpecSpec instanceof SpeechEngineSpec.Provider ? 35000L : WAIT_STREAM_MS;
        }
        this.waitMs = j;
        setAim(CapsuleVoice.Drop.Send);
        this.drop = null;
        setReleased(false);
        this.cancelAt = Rect.INSTANCE.getZero();
        this.editAt = Rect.INSTANCE.getZero();
        this.startedAt = SystemClock.elapsedRealtime();
        this.hold.press(speechSessionStart$default);
        setActive(true);
        this.collector = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(speechSessionStart$default, this, null), 3, null);
        this.watcher = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3, null);
        this.ticker = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(null), 3, null);
        return Begin.Started.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTalk$begin$1, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalk$begin$1", f = "CapsuleVoice.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SpeechSession $session;
        int label;
        final /* synthetic */ CapsuleTalk this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SpeechSession speechSession, CapsuleTalk capsuleTalk, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$session = speechSession;
            this.this$0 = capsuleTalk;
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
                final CapsuleTalk capsuleTalk = this.this$0;
                this.label = 1;
                if (events.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleTalk.begin.1.1
                    public final Object emit(SpeechEvent speechEvent, Continuation<? super Unit> continuation) {
                        capsuleTalk.getHold().onEvent(speechEvent);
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

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTalk$begin$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalk$begin$2", f = "CapsuleVoice.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleTalk.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<HoldToTalk.State> state = CapsuleTalk.this.getHold().getState();
                final CapsuleTalk capsuleTalk = CapsuleTalk.this;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: com.wangzan101.mika.capsule.CapsuleTalk.begin.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HoldToTalk.State) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HoldToTalk.State state2, Continuation<? super Unit> continuation) {
                        if ((state2 instanceof HoldToTalk.State.Listening) && ((HoldToTalk.State.Listening) state2).getEnded() && !capsuleTalk.getByTouch()) {
                            capsuleTalk.finish(CapsuleVoice.Drop.Send);
                        }
                        if ((state2 instanceof HoldToTalk.State.Done) || (state2 instanceof HoldToTalk.State.Problem)) {
                            CapsuleVoice.Drop aim = capsuleTalk.drop;
                            if (aim == null) {
                                aim = capsuleTalk.getAim();
                            }
                            capsuleTalk.stop();
                            capsuleTalk.getHold().reset();
                            capsuleTalk.onResult.invoke(aim, state2);
                        }
                        return Unit.INSTANCE;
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
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleTalk$begin$3, reason: invalid class name */
    /* JADX INFO: compiled from: CapsuleVoice.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleTalk$begin$3", f = "CapsuleVoice.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CapsuleTalk.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0035 -> B:16:0x0038). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CapsuleTalk.this.getActive() && !CapsuleTalk.this.getReleased()) {
                    this.label = 1;
                    if (DelayKt.delay(100L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HoldToTalk.State value = CapsuleTalk.this.getHold().getState().getValue();
            HoldToTalk.State.Listening listening = value instanceof HoldToTalk.State.Listening ? (HoldToTalk.State.Listening) value : null;
            if ((listening == null || !listening.getUnlimited()) && SystemClock.elapsedRealtime() - CapsuleTalk.this.startedAt >= 60000) {
                CapsuleTalk capsuleTalk = CapsuleTalk.this;
                capsuleTalk.finish(capsuleTalk.getAim());
            } else {
                CapsuleTalk.this.getHold().tick();
            }
            if (!CapsuleTalk.this.getActive()) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void move(float x, float y, int slopPx) {
        if (getActive() && !getReleased() && getByTouch()) {
            setAim(CapsuleVoice.INSTANCE.drop(x, y, this.cancelAt, this.editAt, slopPx));
            this.hold.armCancel(getAim() == CapsuleVoice.Drop.Cancel);
        }
    }

    public final void finish(CapsuleVoice.Drop at) {
        Intrinsics.checkNotNullParameter(at, "at");
        if (!getActive() || getReleased()) {
            return;
        }
        if (at == CapsuleVoice.Drop.Cancel) {
            abort();
            return;
        }
        setAim(at);
        this.drop = at;
        setReleased(true);
        this.hold.armCancel(false);
        this.hold.release();
        armWatchdog();
    }

    private final void armWatchdog() {
        if (getActive() && getReleased()) {
            this.watchdog.arm(this.waitMs);
        }
    }

    public final void abort() {
        stop();
        this.hold.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stop() {
        setActive(false);
        setReleased(false);
        this.drop = null;
        Job job = this.ticker;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.ticker = null;
        Job job2 = this.watcher;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.watcher = null;
        Job job3 = this.collector;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.collector = null;
        this.watchdog.cancel();
    }
}
