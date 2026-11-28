package com.wangzan101.mika.voice.model;

import android.os.Build;
import androidx.core.os.EnvironmentCompat;
import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallAudioMode;
import com.wangzan101.mika.calls.CallRealtimeProvider;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.calls.VolcRealtimeCredentials;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.adapters.RealtimeAdaptersKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RealtimeSelectionController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001a0!2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010%\u001a\u00020\u001dJ\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010&\u001a\u00020\u001fJ\u000e\u0010'\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0016\u0010+\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000bJ \u0010-\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u0018J(\u00101\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/2\u0006\u00102\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0013\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\r¨\u00064"}, d2 = {"Lcom/wangzan101/mika/voice/model/RealtimeSelectionController;", "", "environment", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "<init>", "(Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;)V", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "getCatalog$app_release", "()Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", "migrated", "", "getMigrated", "()Z", "current", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "select", "", "ref", "callFollows", "getCallFollows", "callCurrent", "selectForCalls", "speaker", "", "forCalls", "Lcom/wangzan101/mika/voice/model/VoiceModel;", ProviderStore.USE_MODEL, "callProvider", "Lcom/wangzan101/mika/calls/CallRealtimeProvider;", "callProfile", "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "requireBinding", "Lkotlin/Pair;", "Lcom/wangzan101/mika/voice/model/VoiceService;", "requireModel", "Lcom/wangzan101/mika/voice/model/ResolvedVoiceModel;", "provider", Scopes.PROFILE, "credentials", "Lcom/wangzan101/mika/calls/VolcRealtimeCredentials;", "credentialsConfigured", "connectionTested", "markConnectionTested", "tested", "isAudioVerified", "mode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "fingerprint", "markAudioVerified", "verified", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RealtimeSelectionController {
    private final VoiceModelEnvironment environment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public RealtimeSelectionController(VoiceModelEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.environment = environment;
    }

    public final VoiceCatalogStore getCatalog$app_release() {
        return this.environment.getCatalog();
    }

    public final boolean getMigrated() {
        return this.environment.getCatalog().getState().getValue().getLegacyMigrationComplete();
    }

    public final VoiceModelRef current() {
        return this.environment.getCatalog().getState().getValue().getSelections().getRealtime();
    }

    public final void select(VoiceModelRef ref) {
        this.environment.getCatalog().setRealtimeSelection(ref);
    }

    public final boolean getCallFollows() {
        return this.environment.getCatalog().getState().getValue().getSelections().getCallRealtime() == null;
    }

    public final VoiceModelRef callCurrent() {
        VoiceSelections selections = this.environment.getCatalog().getState().getValue().getSelections();
        VoiceModelRef callRealtime = selections.getCallRealtime();
        return callRealtime == null ? selections.getRealtime() : callRealtime;
    }

    public static /* synthetic */ void selectForCalls$default(RealtimeSelectionController realtimeSelectionController, VoiceModelRef voiceModelRef, String str, int i, Object obj) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        if ((i & 2) != 0) {
            str = "";
        }
        realtimeSelectionController.selectForCalls(voiceModelRef, str);
    }

    public final void selectForCalls(VoiceModelRef ref, String speaker) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(speaker, "speaker");
        if (ref != null) {
            requireBinding(ref);
        }
        this.environment.getCatalog().setCallRealtimeSelection(ref, speaker);
    }

    private final VoiceModel forCalls(VoiceModel model) {
        RealtimeBinding realtime;
        VoiceSelections selections = this.environment.getCatalog().getState().getValue().getSelections();
        String callSpeaker = selections.getCallSpeaker();
        if (selections.getCallRealtime() == null || StringsKt.isBlank(callSpeaker)) {
            callSpeaker = null;
        }
        String str = callSpeaker;
        return (str == null || (realtime = model.getRealtime()) == null) ? model : model.copy((254 & 1) != 0 ? model.serviceId : null, (254 & 2) != 0 ? model.id : null, (254 & 4) != 0 ? model.displayName : null, (254 & 8) != 0 ? model.stt : null, (254 & 16) != 0 ? model.tts : null, (254 & 32) != 0 ? model.realtime : RealtimeBinding.copy$default(realtime, null, null, str, 3, null), (254 & 64) != 0 ? model.origin : null, (254 & 128) != 0 ? model.guessed : false);
    }

    public final CallRealtimeProvider callProvider() throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        VoiceModelRef voiceModelRefCallCurrent = callCurrent();
        if (voiceModelRefCallCurrent == null) {
            throw new VoiceModelError.IncompleteConfig("No Realtime model is selected");
        }
        ResolvedVoiceModel resolvedVoiceModelRequireModel = requireModel(voiceModelRefCallCurrent);
        ResolvedVoiceModel resolvedVoiceModelCopy$default = ResolvedVoiceModel.copy$default(resolvedVoiceModelRequireModel, null, forCalls(resolvedVoiceModelRequireModel.getModel()), null, null, 13, null);
        return this.environment.getRegistry().realtime(resolvedVoiceModelCopy$default).create(resolvedVoiceModelCopy$default);
    }

    public final CallVoiceProfile callProfile() throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        VoiceModelRef voiceModelRefCallCurrent = callCurrent();
        if (voiceModelRefCallCurrent == null) {
            throw new VoiceModelError.IncompleteConfig("No Realtime model is selected");
        }
        Pair<VoiceService, VoiceModel> pairRequireBinding = requireBinding(voiceModelRefCallCurrent);
        return RealtimeAdaptersKt.realtimeProfile(forCalls(pairRequireBinding.component2()), this.environment.getAccountResolver().credentialsConfigured(pairRequireBinding.component1()), connectionTested(voiceModelRefCallCurrent));
    }

    private final Pair<VoiceService, VoiceModel> requireBinding(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Object next;
        VoiceCatalogSnapshot value = this.environment.getCatalog().getState().getValue();
        if (value.getError() != null) {
            throw new VoiceModelError.IncompleteConfig("Voice catalog is not readable");
        }
        Object obj = null;
        if (ref.getCapability() != VoiceCapability.REALTIME) {
            throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, null, 2, null);
        }
        Iterator<T> it = value.getModels().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VoiceModel voiceModel = (VoiceModel) next;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), ref.getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), ref.getModelId())) {
                break;
            }
        }
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 == null) {
            throw new VoiceModelError.IncompleteConfig("Selected Realtime model is not registered");
        }
        if (voiceModel2.getRealtime() == null) {
            throw new VoiceModelError.Unsupported(VoiceCapability.REALTIME, null, 2, null);
        }
        for (Object obj2 : value.getServices()) {
            if (Intrinsics.areEqual(((VoiceService) obj2).getId(), voiceModel2.getServiceId())) {
                obj = obj2;
                break;
            }
        }
        VoiceService voiceService = (VoiceService) obj;
        if (voiceService == null) {
            throw new VoiceModelError.IncompleteConfig("Selected Realtime service is not registered");
        }
        return TuplesKt.to(voiceService, voiceModel2);
    }

    public final ResolvedVoiceModel requireModel(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Pair<VoiceService, VoiceModel> pairRequireBinding = requireBinding(ref);
        return this.environment.getAccountResolver().resolve(pairRequireBinding.component1(), pairRequireBinding.component2());
    }

    public final VoiceModel model(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return requireBinding(ref).getSecond();
    }

    public final CallRealtimeProvider provider(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(ref, "ref");
        ResolvedVoiceModel resolvedVoiceModelRequireModel = requireModel(ref);
        return this.environment.getRegistry().realtime(resolvedVoiceModelRequireModel).create(resolvedVoiceModelRequireModel);
    }

    public final CallRealtimeProvider provider() throws VoiceModelError.IncompleteConfig {
        VoiceModelRef voiceModelRefCurrent = current();
        if (voiceModelRefCurrent == null) {
            throw new VoiceModelError.IncompleteConfig("No Realtime model is selected");
        }
        return provider(voiceModelRefCurrent);
    }

    public final CallVoiceProfile profile(VoiceModelRef ref) throws VoiceModelError.IncompleteConfig, VoiceModelError.Unsupported {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Pair<VoiceService, VoiceModel> pairRequireBinding = requireBinding(ref);
        return RealtimeAdaptersKt.realtimeProfile(pairRequireBinding.component2(), this.environment.getAccountResolver().credentialsConfigured(pairRequireBinding.component1()), connectionTested(ref));
    }

    public final CallVoiceProfile profile() throws VoiceModelError.IncompleteConfig {
        VoiceModelRef voiceModelRefCurrent = current();
        if (voiceModelRefCurrent == null) {
            throw new VoiceModelError.IncompleteConfig("No Realtime model is selected");
        }
        return profile(voiceModelRefCurrent);
    }

    public final VolcRealtimeCredentials credentials(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        VoiceCredentials credentials = requireModel(ref).getAccount().getCredentials();
        return new VolcRealtimeCredentials(credentials.getApiKey(), credentials.getAppId(), credentials.getAccessKey());
    }

    public final VolcRealtimeCredentials credentials() throws VoiceModelError.IncompleteConfig {
        VoiceModelRef voiceModelRefCurrent = current();
        if (voiceModelRefCurrent == null) {
            throw new VoiceModelError.IncompleteConfig("No Realtime model is selected");
        }
        return credentials(voiceModelRefCurrent);
    }

    public final boolean credentialsConfigured(VoiceModelRef ref) {
        Object objM9749constructorimpl;
        Intrinsics.checkNotNullParameter(ref, "ref");
        try {
            Result.Companion companion = Result.INSTANCE;
            RealtimeSelectionController realtimeSelectionController = this;
            objM9749constructorimpl = Result.m9749constructorimpl(Boolean.valueOf(this.environment.getAccountResolver().credentialsConfigured(requireBinding(ref).getFirst())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = false;
        }
        return ((Boolean) objM9749constructorimpl).booleanValue();
    }

    public final boolean connectionTested(VoiceModelRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        return VoiceCatalogStore.verification$default(getCatalog$app_release(), ref, null, 2, null) == VoiceVerification.Verified;
    }

    public final void markConnectionTested(VoiceModelRef ref, boolean tested) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        VoiceCatalogStore.markVerification$default(getCatalog$app_release(), ref, tested ? VoiceVerification.Verified : VoiceVerification.Unverified, null, 4, null);
    }

    public static /* synthetic */ boolean isAudioVerified$default(RealtimeSelectionController realtimeSelectionController, VoiceModelRef voiceModelRef, CallAudioMode callAudioMode, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = INSTANCE.deviceFingerprint();
        }
        return realtimeSelectionController.isAudioVerified(voiceModelRef, callAudioMode, str);
    }

    public final boolean isAudioVerified(VoiceModelRef ref, CallAudioMode mode, String fingerprint) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        return getCatalog$app_release().verification(ref, INSTANCE.verificationKey(mode, fingerprint)) == VoiceVerification.Verified;
    }

    public static /* synthetic */ void markAudioVerified$default(RealtimeSelectionController realtimeSelectionController, VoiceModelRef voiceModelRef, CallAudioMode callAudioMode, boolean z, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = INSTANCE.deviceFingerprint();
        }
        realtimeSelectionController.markAudioVerified(voiceModelRef, callAudioMode, z, str);
    }

    public final void markAudioVerified(VoiceModelRef ref, CallAudioMode mode, boolean verified, String fingerprint) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        getCatalog$app_release().markVerification(ref, verified ? VoiceVerification.Verified : VoiceVerification.Unverified, INSTANCE.verificationKey(mode, fingerprint));
    }

    /* JADX INFO: compiled from: RealtimeSelectionController.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007J\b\u0010\r\u001a\u00020\u0007H\u0002¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/model/RealtimeSelectionController$Companion;", "", "<init>", "()V", "legacyProfileRef", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "profileId", "", ProviderStore.USE_MODEL, "verificationKey", "mode", "Lcom/wangzan101/mika/calls/CallAudioMode;", "fingerprint", "deviceFingerprint", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VoiceModelRef legacyProfileRef(String profileId, String model) {
            Intrinsics.checkNotNullParameter(profileId, "profileId");
            Intrinsics.checkNotNullParameter(model, "model");
            return new VoiceModelRef("realtime:" + profileId, model, VoiceCapability.REALTIME);
        }

        public final String verificationKey(CallAudioMode mode, String fingerprint) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
            return mode.name() + ":" + fingerprint;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String deviceFingerprint() {
            String str = Build.FINGERPRINT;
            return str == null ? EnvironmentCompat.MEDIA_UNKNOWN : str;
        }
    }
}
