package com.wangzan101.mika.voicecall;

import com.wangzan101.mika.calls.VolcRealtimeException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: VoiceCallSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toVoiceCallError", "Lcom/wangzan101/mika/voicecall/VoiceCallError;", "Lcom/wangzan101/mika/calls/VolcRealtimeException$Kind;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceCallSessionKt {

    /* JADX INFO: compiled from: VoiceCallSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VolcRealtimeException.Kind.values().length];
            try {
                iArr[VolcRealtimeException.Kind.AUTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VolcRealtimeException.Kind.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VolcRealtimeException.Kind.RATE_LIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VolcRealtimeException.Kind.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VolcRealtimeException.Kind.PROTOCOL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VolcRealtimeException.Kind.PROVIDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VolcRealtimeException.Kind.BACKPRESSURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceCallError toVoiceCallError(VolcRealtimeException.Kind kind) {
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                return VoiceCallError.Auth;
            case 2:
                return VoiceCallError.ConnectTimeout;
            case 3:
                return VoiceCallError.RateLimited;
            case 4:
                return VoiceCallError.Disconnected;
            case 5:
            case 6:
            case 7:
                return VoiceCallError.Provider;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
