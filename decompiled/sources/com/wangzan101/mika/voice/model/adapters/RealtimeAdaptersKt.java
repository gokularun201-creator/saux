package com.wangzan101.mika.voice.model.adapters;

import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.CallVoiceProtocol;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.voice.model.RealtimeBinding;
import com.wangzan101.mika.voice.model.RealtimeProtocol;
import com.wangzan101.mika.voice.model.ResolvedVoiceModel;
import com.wangzan101.mika.voice.model.VoiceCapability;
import com.wangzan101.mika.voice.model.VoiceModel;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RealtimeAdapters.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0002H\u0000\u001a\u001e\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000\u001a\u0014\u0010\f\u001a\u00020\u0002*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"callProtocol", "Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "Lcom/wangzan101/mika/voice/model/RealtimeBinding;", "defaultEndpoint", "", "defaultSpeaker", "realtimeProfile", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "credentialsConfigured", "", "connectionTested", "realtimeBinding", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "protocol", "Lcom/wangzan101/mika/voice/model/RealtimeProtocol;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RealtimeAdaptersKt {

    /* JADX INFO: compiled from: RealtimeAdapters.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RealtimeProtocol.values().length];
            try {
                iArr[RealtimeProtocol.VolcDuplex.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimeProtocol.OpenAiRealtime.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final CallVoiceProtocol callProtocol(RealtimeBinding realtimeBinding) {
        Intrinsics.checkNotNullParameter(realtimeBinding, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[realtimeBinding.getProtocol().ordinal()];
        if (i == 1) {
            return CallVoiceProtocol.VOLC_DUPLEX;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CallVoiceProtocol.OPENAI_REALTIME;
    }

    public static final String defaultEndpoint(RealtimeBinding realtimeBinding) {
        Intrinsics.checkNotNullParameter(realtimeBinding, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[realtimeBinding.getProtocol().ordinal()];
        if (i == 1) {
            return VolcRealtimeProtocol.ENDPOINT;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return OpenAiCallProtocol.ENDPOINT;
    }

    public static final String defaultSpeaker(RealtimeBinding realtimeBinding) {
        Intrinsics.checkNotNullParameter(realtimeBinding, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[realtimeBinding.getProtocol().ordinal()];
        if (i == 1) {
            return VolcRealtimeConfig.DEFAULT_SPEAKER;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return OpenAiCallProtocol.VOICE;
    }

    public static /* synthetic */ CallVoiceProfile realtimeProfile$default(VoiceModel voiceModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return realtimeProfile(voiceModel, z, z2);
    }

    public static final CallVoiceProfile realtimeProfile(VoiceModel voiceModel, boolean z, boolean z2) throws VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(voiceModel, "<this>");
        RealtimeBinding realtime = voiceModel.getRealtime();
        if (realtime == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, null, 2, null);
        }
        String id = voiceModel.getId();
        String displayName = voiceModel.getDisplayName();
        CallVoiceProtocol callVoiceProtocolCallProtocol = callProtocol(realtime);
        String endpoint = realtime.getEndpoint();
        if (StringsKt.isBlank(endpoint)) {
            endpoint = defaultEndpoint(realtime);
        }
        String str = endpoint;
        String id2 = voiceModel.getId();
        String speaker = realtime.getSpeaker();
        if (StringsKt.isBlank(speaker)) {
            speaker = defaultSpeaker(realtime);
        }
        return new CallVoiceProfile(id, displayName, callVoiceProtocolCallProtocol, str, id2, speaker, z, z2, (Set) null, 256, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RealtimeBinding realtimeBinding(ResolvedVoiceModel resolvedVoiceModel, RealtimeProtocol realtimeProtocol) throws VoiceModelError.Unsupported {
        RealtimeBinding realtime = resolvedVoiceModel.getModel().getRealtime();
        if (realtime == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, null, 2, null);
        }
        if (realtime.getProtocol() == realtimeProtocol) {
            return realtime;
        }
        throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, realtime.getProtocol().name());
    }
}
