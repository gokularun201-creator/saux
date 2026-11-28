package com.wangzan101.mika.calls;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRealtimeProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J.\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/calls/ProfileRealtimeProvider;", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "<init>", "()V", "config", "Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "systemPrompt", "", "enablePhoneDtmf", "", "validate", "", "connect", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileRealtimeProvider implements CallRealtimeProvider {
    public static final int $stable = 0;

    private final VolcRealtimeConfig config(CallVoiceProfile profile, String systemPrompt, boolean enablePhoneDtmf) {
        if (profile.getProtocol() != CallVoiceProtocol.OPENAI_REALTIME || Intrinsics.areEqual(profile.getEndpoint(), OpenAiCallProtocol.ENDPOINT)) {
            return new VolcRealtimeConfig(systemPrompt, profile.getSpeaker(), profile.getModel(), enablePhoneDtmf, false, profile.getProtocol(), null, 80, null);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public void validate(CallVoiceProfile profile, String systemPrompt, boolean enablePhoneDtmf) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        config(profile, systemPrompt, enablePhoneDtmf);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public Object connect(CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, boolean z, Continuation<? super CallRealtimeSession> continuation) {
        return new VolcRealtimeClient(callVoiceProfile.getEndpoint()).connect(volcRealtimeCredentials, config(callVoiceProfile, str, z), continuation);
    }
}
