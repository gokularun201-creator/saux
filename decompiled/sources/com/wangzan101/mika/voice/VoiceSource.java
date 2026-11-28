package com.wangzan101.mika.voice;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import kotlin.Metadata;

/* JADX INFO: compiled from: VoiceInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/voice/VoiceSource;", "", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", RootControl.KEY_START, "Lcom/wangzan101/mika/voice/SpeechSession;", "language", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface VoiceSource {
    SpeechEngineSpec spec();

    SpeechSession start(String language);

    /* JADX INFO: compiled from: VoiceInput.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ SpeechSession start$default(VoiceSource voiceSource, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return voiceSource.start(str);
        }
    }
}
