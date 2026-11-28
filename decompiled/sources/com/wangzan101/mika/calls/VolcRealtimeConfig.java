package com.wangzan101.mika.calls;

import com.wangzan101.mika.core.frontdesk.DeskPersona;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VolcRealtimeProtocol.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/wangzan101/mika/calls/VolcRealtimeConfig;", "", "systemPrompt", "", "speaker", ProviderStore.USE_MODEL, "enablePhoneDtmf", "", "agentTools", "protocol", "Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "deskPersona", "Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/wangzan101/mika/calls/CallVoiceProtocol;Lcom/wangzan101/mika/core/frontdesk/DeskPersona;)V", "getSystemPrompt", "()Ljava/lang/String;", "getSpeaker", "getModel", "getEnablePhoneDtmf", "()Z", "getAgentTools", "getProtocol", "()Lcom/wangzan101/mika/calls/CallVoiceProtocol;", "getDeskPersona", "()Lcom/wangzan101/mika/core/frontdesk/DeskPersona;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VolcRealtimeConfig {
    public static final String DEFAULT_SPEAKER = "zh_female_vv_jupiter_bigtts";
    private static final int MAX_PROMPT_CHARS = 16384;
    public static final String MODEL = "1.2.6.1";
    private final boolean agentTools;
    private final DeskPersona deskPersona;
    private final boolean enablePhoneDtmf;
    private final String model;
    private final CallVoiceProtocol protocol;
    private final String speaker;
    private final String systemPrompt;
    public static final int $stable = 8;

    public VolcRealtimeConfig() {
        this(null, null, null, false, false, null, null, 127, null);
    }

    public static /* synthetic */ VolcRealtimeConfig copy$default(VolcRealtimeConfig volcRealtimeConfig, String str, String str2, String str3, boolean z, boolean z2, CallVoiceProtocol callVoiceProtocol, DeskPersona deskPersona, int i, Object obj) {
        if ((i & 1) != 0) {
            str = volcRealtimeConfig.systemPrompt;
        }
        if ((i & 2) != 0) {
            str2 = volcRealtimeConfig.speaker;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = volcRealtimeConfig.model;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = volcRealtimeConfig.enablePhoneDtmf;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = volcRealtimeConfig.agentTools;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            callVoiceProtocol = volcRealtimeConfig.protocol;
        }
        CallVoiceProtocol callVoiceProtocol2 = callVoiceProtocol;
        if ((i & 64) != 0) {
            deskPersona = volcRealtimeConfig.deskPersona;
        }
        return volcRealtimeConfig.copy(str, str4, str5, z3, z4, callVoiceProtocol2, deskPersona);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpeaker() {
        return this.speaker;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnablePhoneDtmf() {
        return this.enablePhoneDtmf;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAgentTools() {
        return this.agentTools;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CallVoiceProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DeskPersona getDeskPersona() {
        return this.deskPersona;
    }

    public final VolcRealtimeConfig copy(String systemPrompt, String speaker, String model, boolean enablePhoneDtmf, boolean agentTools, CallVoiceProtocol protocol, DeskPersona deskPersona) {
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(deskPersona, "deskPersona");
        return new VolcRealtimeConfig(systemPrompt, speaker, model, enablePhoneDtmf, agentTools, protocol, deskPersona);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VolcRealtimeConfig)) {
            return false;
        }
        VolcRealtimeConfig volcRealtimeConfig = (VolcRealtimeConfig) other;
        return Intrinsics.areEqual(this.systemPrompt, volcRealtimeConfig.systemPrompt) && Intrinsics.areEqual(this.speaker, volcRealtimeConfig.speaker) && Intrinsics.areEqual(this.model, volcRealtimeConfig.model) && this.enablePhoneDtmf == volcRealtimeConfig.enablePhoneDtmf && this.agentTools == volcRealtimeConfig.agentTools && this.protocol == volcRealtimeConfig.protocol && Intrinsics.areEqual(this.deskPersona, volcRealtimeConfig.deskPersona);
    }

    public int hashCode() {
        return (((((((((((this.systemPrompt.hashCode() * 31) + this.speaker.hashCode()) * 31) + this.model.hashCode()) * 31) + Boolean.hashCode(this.enablePhoneDtmf)) * 31) + Boolean.hashCode(this.agentTools)) * 31) + this.protocol.hashCode()) * 31) + this.deskPersona.hashCode();
    }

    public String toString() {
        return "VolcRealtimeConfig(systemPrompt=" + this.systemPrompt + ", speaker=" + this.speaker + ", model=" + this.model + ", enablePhoneDtmf=" + this.enablePhoneDtmf + ", agentTools=" + this.agentTools + ", protocol=" + this.protocol + ", deskPersona=" + this.deskPersona + ")";
    }

    public VolcRealtimeConfig(String systemPrompt, String speaker, String model, boolean z, boolean z2, CallVoiceProtocol protocol, DeskPersona deskPersona) {
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(deskPersona, "deskPersona");
        this.systemPrompt = systemPrompt;
        this.speaker = speaker;
        this.model = model;
        this.enablePhoneDtmf = z;
        this.agentTools = z2;
        this.protocol = protocol;
        this.deskPersona = deskPersona;
        if (systemPrompt.length() > 16384) {
            throw new IllegalArgumentException("Realtime system prompt is too long".toString());
        }
        if (StringsKt.isBlank(speaker) || speaker.length() > 128) {
            throw new IllegalArgumentException("Invalid realtime speaker".toString());
        }
        if (!StringsKt.isBlank(model) && model.length() <= 128) {
            String str = model;
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if ('!' <= cCharAt && cCharAt < 127) {
                }
            }
            if (this.agentTools && this.protocol == CallVoiceProtocol.OPENAI_REALTIME) {
                throw new IllegalArgumentException("agentTools requires the VOLC_DUPLEX realtime protocol".toString());
            }
            return;
        }
        throw new IllegalArgumentException("Invalid realtime model".toString());
    }

    public /* synthetic */ VolcRealtimeConfig(String str, String str2, String str3, boolean z, boolean z2, CallVoiceProtocol callVoiceProtocol, DeskPersona deskPersona, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? DEFAULT_SPEAKER : str2, (i & 4) != 0 ? MODEL : str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? CallVoiceProtocol.VOLC_DUPLEX : callVoiceProtocol, (i & 64) != 0 ? new DeskPersona(null, null, 3, null) : deskPersona);
    }

    public final String getSystemPrompt() {
        return this.systemPrompt;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final String getModel() {
        return this.model;
    }

    public final boolean getEnablePhoneDtmf() {
        return this.enablePhoneDtmf;
    }

    public final boolean getAgentTools() {
        return this.agentTools;
    }

    public final CallVoiceProtocol getProtocol() {
        return this.protocol;
    }

    public final DeskPersona getDeskPersona() {
        return this.deskPersona;
    }
}
