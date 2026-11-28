package com.wangzan101.mika.voice;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H&R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/LiveAsrProtocol;", "", "opening", "", "", "closing", "packetGapMs", "", "getPacketGapMs", "()J", "read", "Lcom/wangzan101/mika/voice/LiveAsrUpdate;", "message", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LiveAsrProtocol {

    /* JADX INFO: compiled from: LiveAsr.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static long getPacketGapMs(LiveAsrProtocol liveAsrProtocol) {
            return 0L;
        }
    }

    List<String> closing();

    long getPacketGapMs();

    List<String> opening();

    LiveAsrUpdate read(String message);
}
