package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SpeechSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/voice/FailedSession;", "Lcom/wangzan101/mika/voice/SpeechSession;", "why", "Lcom/wangzan101/mika/voice/SpeechFailure;", "<init>", "(Lcom/wangzan101/mika/voice/SpeechFailure;)V", "out", "Lcom/wangzan101/mika/voice/SessionEvents;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "release", "", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FailedSession implements SpeechSession {
    public static final int $stable = 8;
    private final Flow<SpeechEvent> events;
    private final boolean live;
    private final SessionEvents out;

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void release() {
    }

    public FailedSession(SpeechFailure why) {
        Intrinsics.checkNotNullParameter(why, "why");
        SessionEvents sessionEvents = new SessionEvents();
        sessionEvents.finish(new SpeechEvent.Failed(why));
        this.out = sessionEvents;
        this.events = sessionEvents.getFlow();
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getUnlimited() {
        return SpeechSession.DefaultImpls.getUnlimited(this);
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public Flow<SpeechEvent> getEvents() {
        return this.events;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public boolean getLive() {
        return this.live;
    }

    @Override // com.wangzan101.mika.voice.SpeechSession
    public void cancel() {
        this.out.cancel();
    }
}
