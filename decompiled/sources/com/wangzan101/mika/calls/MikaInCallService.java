package com.wangzan101.mika.calls;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.telecom.Call;
import android.telecom.CallAudioState;
import android.telecom.InCallService;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaInCallService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001dJ\u001d\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0011H\u0000¢\u0006\u0002\b J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u0011H\u0016J\u0018\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J\u0018\u0010*\u001a\u00020\"2\u0006\u0010(\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u0011H\u0002J\u0010\u0010,\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\rH\u0016J\u0010\u0010-\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\rH\u0016J\u0012\u0010.\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\"H\u0016J\b\u00102\u001a\u00020\"H\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/wangzan101/mika/calls/MikaInCallService;", "Landroid/telecom/InCallService;", "<init>", "()V", "runtime", "Lcom/wangzan101/mika/calls/CallRuntime;", "getRuntime", "()Lcom/wangzan101/mika/calls/CallRuntime;", "callback", "com/wangzan101/mika/calls/MikaInCallService$callback$1", "Lcom/wangzan101/mika/calls/MikaInCallService$callback$1;", "attached", "", "Landroid/telecom/Call;", "muteState", "Lcom/wangzan101/mika/calls/TelecomMuteState;", "telecomMuted", "", "getTelecomMuted$app_release", "()Ljava/lang/Boolean;", "value", "", "muteObservationRevision", "getMuteObservationRevision$app_release", "()J", "muteDebugEvents", "", "tracks", NotificationCompat.CATEGORY_CALL, "tracks$app_release", "requestMute", "muted", "requestMute$app_release", "onCallAudioStateChanged", "", "audioState", "Landroid/telecom/CallAudioState;", "onMuteStateChanged", "isMuted", "reportMute", TaskService.EXTRA_SOURCE, "Lcom/wangzan101/mika/calls/TelecomMuteState$Source;", "debugMute", "", "onCallAdded", "onCallRemoved", "onUnbind", "intent", "Landroid/content/Intent;", "onDestroy", "clearCalls", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaInCallService extends InCallService {
    public static final int $stable = 8;
    private int muteDebugEvents;
    private long muteObservationRevision;
    private final TelecomMuteState muteState;
    private final MikaInCallService$callback$1 callback = new Call.Callback() { // from class: com.wangzan101.mika.calls.MikaInCallService$callback$1
        @Override // android.telecom.Call.Callback
        public void onStateChanged(Call call, int state) {
            Intrinsics.checkNotNullParameter(call, "call");
            CallTelecomEventsKt.onCallChanged(this.this$0.getRuntime(), this.this$0, call);
        }

        @Override // android.telecom.Call.Callback
        public void onDetailsChanged(Call call, Call.Details details) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(details, "details");
            CallTelecomEventsKt.onCallChanged(this.this$0.getRuntime(), this.this$0, call);
        }
    };
    private final Set<Call> attached = new LinkedHashSet();

    private final void debugMute(String source, boolean muted) {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.wangzan101.mika.calls.MikaInCallService$callback$1] */
    public MikaInCallService() {
        this.muteState = new TelecomMuteState(Build.VERSION.SDK_INT >= 34);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CallRuntime getRuntime() {
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        return ((MikaApp) application).getCalls();
    }

    public final Boolean getTelecomMuted$app_release() {
        return this.muteState.getValue();
    }

    /* JADX INFO: renamed from: getMuteObservationRevision$app_release, reason: from getter */
    public final long getMuteObservationRevision() {
        return this.muteObservationRevision;
    }

    public final boolean tracks$app_release(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.attached.contains(call)) {
            List<Call> calls = getCalls();
            Intrinsics.checkNotNullExpressionValue(calls, "getCalls(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : calls) {
                if (((Call) obj).getState() != 7) {
                    arrayList.add(obj);
                }
            }
            if (CollectionsKt.singleOrNull((List) arrayList) == call) {
                return true;
            }
        }
        return false;
    }

    public final boolean requestMute$app_release(Call call, boolean muted) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(call, "call");
        if ((call.getState() == 4 || (!muted && call.getState() == 3)) && tracks$app_release(call)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                MikaInCallService mikaInCallService = this;
                debugMute("request", muted);
                setMuted(muted);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m9756isSuccessimpl(objM9749constructorimpl)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.telecom.InCallService
    public void onCallAudioStateChanged(CallAudioState audioState) {
        Intrinsics.checkNotNullParameter(audioState, "audioState");
        reportMute(TelecomMuteState.Source.LEGACY_AUDIO, audioState.isMuted());
    }

    @Override // android.telecom.InCallService
    public void onMuteStateChanged(boolean isMuted) {
        reportMute(TelecomMuteState.Source.MUTE_CALLBACK, isMuted);
    }

    private final void reportMute(TelecomMuteState.Source source, boolean muted) {
        String str;
        TelecomMuteState.Update update = this.muteState.update(source, muted);
        if (update != TelecomMuteState.Update.IGNORED_LEGACY) {
            this.muteObservationRevision++;
        }
        if (update == TelecomMuteState.Update.IGNORED_LEGACY) {
            str = "legacy_ignored";
        } else {
            str = source == TelecomMuteState.Source.LEGACY_AUDIO ? "legacy_audio" : "mute_callback";
        }
        debugMute(str, muted);
        if (update == TelecomMuteState.Update.CHANGED) {
            CallTelecomEventsKt.onTelecomMuteChanged(getRuntime(), this, muted);
        }
    }

    @Override // android.telecom.InCallService
    public void onCallAdded(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        super.onCallAdded(call);
        this.attached.add(call);
        call.registerCallback(this.callback);
        CallTelecomEventsKt.onCallAdded(getRuntime(), this, call);
    }

    @Override // android.telecom.InCallService
    public void onCallRemoved(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        call.unregisterCallback(this.callback);
        this.attached.remove(call);
        CallTelecomEventsKt.onCallRemoved(getRuntime(), this, call);
        super.onCallRemoved(call);
    }

    @Override // android.telecom.InCallService, android.app.Service
    public boolean onUnbind(Intent intent) {
        clearCalls();
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        clearCalls();
        super.onDestroy();
    }

    private final void clearCalls() {
        List<Call> list = CollectionsKt.toList(this.attached);
        this.attached.clear();
        this.muteState.reset();
        this.muteObservationRevision++;
        this.muteDebugEvents = 0;
        for (Call call : list) {
            call.unregisterCallback(this.callback);
            CallTelecomEventsKt.onCallRemoved(getRuntime(), this, call);
        }
    }
}
