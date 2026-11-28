package com.wangzan101.mika.calls.briefing;

import com.wangzan101.mika.calls.CallPlaybackTruncation;
import com.wangzan101.mika.calls.VolcRealtimeEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: VoiceBriefingController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\fH&J\u000e\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/briefing/VoiceBriefingConnection;", "", "playbackTruncation", "Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "getPlaybackTruncation", "()Lcom/wangzan101/mika/calls/CallPlaybackTruncation;", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/calls/VolcRealtimeEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "send", "", "bytes", "", "greet", "closeAndAwait", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceBriefingConnection {

    /* JADX INFO: compiled from: VoiceBriefingController.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static CallPlaybackTruncation getPlaybackTruncation(VoiceBriefingConnection voiceBriefingConnection) {
            return null;
        }
    }

    Object closeAndAwait(Continuation<? super Unit> continuation);

    Flow<VolcRealtimeEvent> getEvents();

    CallPlaybackTruncation getPlaybackTruncation();

    boolean greet();

    boolean send(byte[] bytes);
}
