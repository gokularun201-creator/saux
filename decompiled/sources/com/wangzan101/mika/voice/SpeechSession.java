package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SpeechSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/voice/SpeechSession;", "", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "live", "", "getLive", "()Z", "unlimited", "getUnlimited", "release", "", "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechSession {

    /* JADX INFO: compiled from: SpeechSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getUnlimited(SpeechSession speechSession) {
            return false;
        }
    }

    void cancel();

    Flow<SpeechEvent> getEvents();

    boolean getLive();

    boolean getUnlimited();

    void release();
}
