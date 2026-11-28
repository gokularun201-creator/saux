package com.wangzan101.mika.calls.briefing;

import com.wangzan101.mika.calls.CallPlaybackTruncation;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import com.wangzan101.mika.calls.VolcRealtimeSession;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u000e\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/ProviderConnection;", "Lcom/wangzan101/mika/calls/briefing/VoiceBriefingConnection;", "session", "Lcom/wangzan101/mika/calls/VolcRealtimeSession;", "<init>", "(Lcom/wangzan101/mika/calls/VolcRealtimeSession;)V", "playbackTruncation", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "getPlaybackTruncation", "()Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "send", "", "bytes", "", "greet", "closeAndAwait", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ProviderConnection implements VoiceBriefingConnection {
    private final VolcRealtimeSession session;

    public ProviderConnection(VolcRealtimeSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingConnection
    public CallPlaybackTruncation getPlaybackTruncation() {
        return this.session.getPlaybackTruncation();
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingConnection
    public Flow<VolcRealtimeEvent> getEvents() {
        return this.session.getEvents();
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingConnection
    public boolean send(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return CallRealtimeSession.DefaultImpls.sendPcm16$default(this.session, bytes, 0, 2, null);
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingConnection
    public boolean greet() {
        return this.session.sendGreeting(VoiceBriefingConversation.GREETING);
    }

    @Override // com.wangzan101.mika.calls.briefing.VoiceBriefingConnection
    public Object closeAndAwait(Continuation<? super Unit> continuation) {
        this.session.close();
        Object objAwaitClosed = this.session.awaitClosed(continuation);
        return objAwaitClosed == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitClosed : Unit.INSTANCE;
    }
}
