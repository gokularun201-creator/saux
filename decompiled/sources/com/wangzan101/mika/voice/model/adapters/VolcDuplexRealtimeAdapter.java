package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.calls.CallRealtimeProvider;
import com.wangzan101.mika.calls.ProfileRealtimeProvider;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/voice/model/adapters/VolcDuplexRealtimeAdapter;", "Lcom/wangzan101/mika/voice/model/adapters/RealtimeAdapter;", "delegate", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "<init>", "(Lcom/wangzan101/mika/calls/CallRealtimeProvider;)V", "protocol", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "getProtocol", "()Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "create", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VolcDuplexRealtimeAdapter implements RealtimeAdapter {
    public static final int $stable = 8;
    private final CallRealtimeProvider delegate;
    private final RealtimeProtocol protocol;

    /* JADX WARN: Multi-variable type inference failed */
    public VolcDuplexRealtimeAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public VolcDuplexRealtimeAdapter(CallRealtimeProvider delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
        this.protocol = RealtimeProtocol.VolcDuplex;
    }

    public /* synthetic */ VolcDuplexRealtimeAdapter(ProfileRealtimeProvider profileRealtimeProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ProfileRealtimeProvider() : profileRealtimeProvider);
    }

    @Override // com.wangzan101.mika.voice.model.adapters.RealtimeAdapter
    public RealtimeProtocol getProtocol() {
        return this.protocol;
    }

    @Override // com.wangzan101.mika.voice.model.adapters.RealtimeAdapter
    public CallRealtimeProvider create(ResolvedVoiceModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new ConfiguredRealtimeProvider(model, RealtimeAdaptersKt.realtimeBinding(model, getProtocol()), this.delegate);
    }
}
