package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.calls.CallRealtimeProvider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/RealtimeAdapter;", "", "protocol", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "create", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RealtimeAdapter {
    CallRealtimeProvider create(ResolvedVoiceModel model);

    RealtimeProtocol getProtocol();
}
