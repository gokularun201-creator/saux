package com.wangzan101.mika.core.cap.audio;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.model.TtsError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AudioTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"MUSIC_CONFIRM_APP", "", "failure", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "e", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AudioToolsKt {
    private static final String MUSIC_CONFIRM_APP = "mika:music";

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution failure(Throwable th) {
        String strTake;
        if (th instanceof TtsError.Unsupported) {
            String message = th.getMessage();
            if (message == null) {
                message = "This voice model does not support that request.";
            }
            return ToolResultsKt.fail$default("audio_unsupported", message, false, 4, null);
        }
        if (th instanceof ModelError.IllegalHeader) {
            return ToolResultsKt.fail("audio_key_invalid", "The voice model API key contains invalid characters. Check Settings › Voice model.", false);
        }
        if (th instanceof TtsError.BadAudio) {
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "The voice service returned something that is not audio.";
            }
            return ToolResultsKt.fail$default("audio_bad_response", message2, false, 4, null);
        }
        if (th instanceof TtsError.TooLarge) {
            return ToolResultsKt.fail$default("audio_too_large", "The audio is larger than 20 MB.", false, 4, null);
        }
        if (th instanceof ModelError.Auth) {
            return ToolResultsKt.fail("audio_auth_failed", "The voice service rejected the API key. Check Settings › Voice model.", false);
        }
        if (th instanceof ModelError.QuotaExceeded) {
            return ToolResultsKt.fail("audio_quota_exceeded", "The voice service's quota is used up. Tell the user; do not retry.", false);
        }
        if (th instanceof ModelError.RateLimited) {
            return ToolResultsKt.fail$default("audio_rate_limited", "The voice service is rate limiting. Wait a little, then try once more.", false, 4, null);
        }
        if (th instanceof ModelError.ContentRefused) {
            return ToolResultsKt.fail$default("audio_content_filtered", "The voice service refused this text. Rephrase it or ask the user.", false, 4, null);
        }
        if (th instanceof ModelError.ModelNotFound) {
            return ToolResultsKt.fail("audio_model_missing", "The voice service does not have this model. Check Settings › Voice model.", false);
        }
        if (th instanceof ModelError.ModelNotAvailable) {
            return ToolResultsKt.fail("audio_model_unavailable", "This account cannot use this voice model.", false);
        }
        if ((th instanceof ModelError.Network) || (th instanceof ModelError.Proxy)) {
            return ToolResultsKt.fail$default("audio_network_failed", "Could not reach the voice service. Check the network or proxy.", false, 4, null);
        }
        if (th instanceof ModelError.Server) {
            return ToolResultsKt.fail$default("audio_server_error", "The voice service had a server error. Try again later.", false, 4, null);
        }
        if (th instanceof ModelError.BadResponse) {
            return ToolResultsKt.fail$default("audio_bad_response", "The voice service returned something unreadable.", false, 4, null);
        }
        String message3 = th.getMessage();
        if (message3 == null || (strTake = StringsKt.take(message3, 300)) == null) {
            strTake = "Speech generation failed.";
        }
        return ToolResultsKt.fail$default("audio_failed", strTake, false, 4, null);
    }
}
