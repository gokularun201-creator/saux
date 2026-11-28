package com.wangzan101.mika.calls;

import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRealtimeProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0016J0\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "", "validate", "", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "systemPrompt", "", "enablePhoneDtmf", "", "connect", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CallRealtimeProvider {
    Object connect(CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, boolean z, Continuation<? super CallRealtimeSession> continuation);

    void validate(CallVoiceProfile profile, String systemPrompt, boolean enablePhoneDtmf);

    /* JADX INFO: compiled from: CallRealtimeProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void validate(CallRealtimeProvider callRealtimeProvider, CallVoiceProfile profile, String systemPrompt, boolean z) {
            Intrinsics.checkNotNullParameter(profile, "profile");
            Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        }

        public static /* synthetic */ void validate$default(CallRealtimeProvider callRealtimeProvider, CallVoiceProfile callVoiceProfile, String str, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: validate");
            }
            if ((i & 4) != 0) {
                z = false;
            }
            callRealtimeProvider.validate(callVoiceProfile, str, z);
        }

        public static /* synthetic */ Object connect$default(CallRealtimeProvider callRealtimeProvider, CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: connect");
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return callRealtimeProvider.connect(callVoiceProfile, volcRealtimeCredentials, str, z, continuation);
        }
    }
}
