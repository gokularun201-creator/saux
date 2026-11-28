package com.wangzan101.mika.voice.model.adapters;

import android.content.Context;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.SpeechEngineSpec;
import com.wangzan101.mika.voice.SpeechSession;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.SttProtocol;
import kotlin.Metadata;

/* JADX INFO: compiled from: SttAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J,\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/SttAdapter;", "", "protocol", "Lcom/wangzan101/mika/voice/model/SttProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/SttProtocol;", "spec", "Lcom/wangzan101/mika/voice/SpeechEngineSpec;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", RootControl.KEY_START, "Lcom/wangzan101/mika/voice/SpeechSession;", "context", "Landroid/content/Context;", "language", "", "hooks", "Lcom/wangzan101/mika/voice/model/adapters/SttHooks;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SttAdapter {
    SttProtocol getProtocol();

    SpeechEngineSpec spec(ResolvedVoiceModel model);

    SpeechSession start(Context context, ResolvedVoiceModel model, String language, SttHooks hooks);

    /* JADX INFO: compiled from: SttAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ SpeechSession start$default(SttAdapter sttAdapter, Context context, ResolvedVoiceModel resolvedVoiceModel, String str, SttHooks sttHooks, int i, Object obj) {
            if (obj == null) {
                return sttAdapter.start(context, resolvedVoiceModel, str, (i & 8) != 0 ? new SttHooks(null, null, null, null, null, false, null, null, 255, null) : sttHooks);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
    }
}
