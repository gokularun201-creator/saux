package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.voice.SpeechFailure;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceModelProbe.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toError", "Lcom/wangzan101/mika/voice/model/VoiceModelError;", "Lcom/wangzan101/mika/voice/SpeechFailure;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceModelProbeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModelError toError(SpeechFailure speechFailure) {
        if (speechFailure instanceof SpeechFailure.Provider) {
            return VoiceModelError.INSTANCE.from(((SpeechFailure.Provider) speechFailure).getError());
        }
        if (Intrinsics.areEqual(speechFailure, SpeechFailure.NoPermission.INSTANCE)) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Microphone permission is missing", null, 4, null);
        }
        if (Intrinsics.areEqual(speechFailure, SpeechFailure.Busy.INSTANCE)) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Microphone is busy", null, 4, null);
        }
        if (Intrinsics.areEqual(speechFailure, SpeechFailure.Network.INSTANCE)) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.NETWORK, "Network is unavailable", null, 4, null);
        }
        if (Intrinsics.areEqual(speechFailure, SpeechFailure.MicUnavailable.INSTANCE)) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Microphone is unavailable", null, 4, null);
        }
        if (Intrinsics.areEqual(speechFailure, SpeechFailure.AudioError.INSTANCE)) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Microphone audio failed", null, 4, null);
        }
        if (speechFailure instanceof SpeechFailure.ServiceNoPermission) {
            return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Recognition service lacks microphone permission", null, 4, null);
        }
        if (!(speechFailure instanceof SpeechFailure.Unavailable)) {
            throw new NoWhenBranchMatchedException();
        }
        return new VoiceModelError.Protocol(VoiceErrorCategory.SYSTEM_UNAVAILABLE, "Speech recognition is unavailable", null, 4, null);
    }
}
