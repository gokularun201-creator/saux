package com.wangzan101.mika.voice.cascade;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallRealtimeProvider;
import com.wangzan101.mika.calls.CallRealtimeSession;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.core.frontdesk.DeskBackground;
import com.wangzan101.mika.core.frontdesk.LlmBrain;
import com.wangzan101.mika.voice.model.VoiceModelError;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: CascadeCallProvider.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/voice/cascade/CascadeCallProvider;", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "engine", "Lcom/wangzan101/mika/voice/cascade/CascadeEngine;", "use", "Lcom/wangzan101/mika/voice/cascade/CallUse;", "language", "", "background", "Lcom/wangzan101/mika/core/frontdesk/DeskBackground;", "<init>", "(Lcom/wangzan101/mika/voice/cascade/CascadeEngine;Lcom/wangzan101/mika/voice/cascade/CallUse;Ljava/lang/String;Lcom/wangzan101/mika/core/frontdesk/DeskBackground;)V", "validate", "", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "systemPrompt", "enablePhoneDtmf", "", "connect", "Lcom/wangzan101/mika/calls/CallRealtimeSession;", "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "(Lcom/wangzan101/mika/calls/CallVoiceProfile;Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CascadeCallProvider implements CallRealtimeProvider {
    public static final int $stable = 8;
    private final DeskBackground background;
    private final CascadeEngine engine;
    private final String language;
    private final CallUse use;

    public CascadeCallProvider(CascadeEngine engine, CallUse use, String str, DeskBackground deskBackground) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(use, "use");
        this.engine = engine;
        this.use = use;
        this.language = str;
        this.background = deskBackground;
    }

    public /* synthetic */ CascadeCallProvider(CascadeEngine cascadeEngine, CallUse callUse, String str, DeskBackground deskBackground, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cascadeEngine, callUse, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : deskBackground);
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public void validate(CallVoiceProfile profile, String systemPrompt, boolean enablePhoneDtmf) throws VoiceModelError.IncompleteConfig {
        Intrinsics.checkNotNullParameter(profile, "profile");
        Intrinsics.checkNotNullParameter(systemPrompt, "systemPrompt");
        StandardBlocker standardBlockerBlocker = this.engine.blocker(this.use);
        if (standardBlockerBlocker != null) {
            throw new VoiceModelError.IncompleteConfig("Standard call is not ready: " + standardBlockerBlocker);
        }
    }

    @Override // com.wangzan101.mika.calls.CallRealtimeProvider
    public Object connect(CallVoiceProfile callVoiceProfile, VolcRealtimeCredentials volcRealtimeCredentials, String str, boolean z, Continuation<? super CallRealtimeSession> continuation) {
        ArrayList arrayListEmptyList;
        if (z) {
            JsonArray jsonArrayPhoneCallTools = VolcRealtimeProtocol.INSTANCE.phoneCallTools();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArrayPhoneCallTools, 10));
            for (JsonElement jsonElement : jsonArrayPhoneCallTools) {
                LlmBrain.Companion companion = LlmBrain.INSTANCE;
                Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type kotlinx.serialization.json.JsonObject");
                arrayList.add(companion.toolSpec((JsonObject) jsonElement));
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        return CascadeEngine.open$default(this.engine, this.use, str, arrayListEmptyList, this.language, null, this.background, 16, null);
    }
}
