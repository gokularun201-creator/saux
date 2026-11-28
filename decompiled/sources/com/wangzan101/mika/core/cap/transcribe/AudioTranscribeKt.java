package com.wangzan101.mika.core.cap.transcribe;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AudioTranscribe.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\u0004"}, d2 = {"failure", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "e", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AudioTranscribeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolExecution failure(Throwable th) {
        String strTake;
        if (th instanceof TranscribeError.Unsupported) {
            String message = th.getMessage();
            if (message == null) {
                message = "No file transcription model is configured.";
            }
            return ToolResultsKt.fail$default("transcribe_unsupported", message, false, 4, null);
        }
        if (th instanceof TranscribeError.TooLarge) {
            return ToolResultsKt.fail$default("transcribe_too_large", "The audio is larger than 25 MB; split it into parts first.", false, 4, null);
        }
        if (th instanceof TranscribeError.BadAudio) {
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "The file is not an audio file Mika can read.";
            }
            return ToolResultsKt.fail$default("transcribe_bad_audio", message2, false, 4, null);
        }
        if (th instanceof ModelError.Auth) {
            return ToolResultsKt.fail("transcribe_auth_failed", "The transcription service rejected the API key. Check Settings › Speech to text.", false);
        }
        if (th instanceof ModelError.QuotaExceeded) {
            return ToolResultsKt.fail("transcribe_quota_exceeded", "The transcription service's quota is used up. Tell the user; do not retry.", false);
        }
        if (th instanceof ModelError.RateLimited) {
            return ToolResultsKt.fail$default("transcribe_rate_limited", "The transcription service is rate limiting. Wait a little, then try once more.", false, 4, null);
        }
        if (th instanceof ModelError.ContentRefused) {
            return ToolResultsKt.fail$default("transcribe_refused", "The transcription service refused this audio.", false, 4, null);
        }
        if (th instanceof ModelError.ModelNotFound) {
            return ToolResultsKt.fail("transcribe_model_missing", "The transcription service does not have this model.", false);
        }
        if (th instanceof ModelError.ModelNotAvailable) {
            return ToolResultsKt.fail("transcribe_model_unavailable", "This account cannot use this transcription model.", false);
        }
        if ((th instanceof ModelError.Network) || (th instanceof ModelError.Proxy)) {
            return ToolResultsKt.fail$default("transcribe_network_failed", "Could not reach the transcription service. Check the network or proxy.", false, 4, null);
        }
        if (th instanceof ModelError.Server) {
            return ToolResultsKt.fail$default("transcribe_server_error", "The transcription service had a server error. Try again later.", false, 4, null);
        }
        if (th instanceof ModelError.BadResponse) {
            return ToolResultsKt.fail$default("transcribe_bad_response", "The transcription service returned something unreadable.", false, 4, null);
        }
        String message3 = th.getMessage();
        if (message3 == null || (strTake = StringsKt.take(message3, 300)) == null) {
            strTake = "Transcription failed.";
        }
        return ToolResultsKt.fail$default("transcribe_failed", strTake, false, 4, null);
    }
}
