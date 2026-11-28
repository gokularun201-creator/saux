package com.wangzan101.mika.voice.model;

import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.calls.OpenAiCallProtocol;
import com.wangzan101.mika.calls.VolcRealtimeConfig;
import com.wangzan101.mika.calls.VolcRealtimeProtocol;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.voice.BailianProtocol;
import com.wangzan101.mika.voice.FunAsrProtocol;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: VoicePresets.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0018H\u0002J\u0015\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoicePresets;", "", "<init>", "()V", "VOLC_SERVICE", "", "VOLC_STT_MODEL", "plan", "Lcom/wangzan101/mika/voice/model/VoicePresetPlan;", "preset", "Lcom/wangzan101/mika/voice/model/VoicePreset;", "apply", "", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "manager", "Lcom/wangzan101/mika/voice/model/VoiceAccountManager;", "catalog", "Lcom/wangzan101/mika/voice/model/VoiceCatalogStore;", VoicePresets.VOLC_SERVICE, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/wangzan101/mika/voice/model/VoicePreset$Volc;", "bailian", "Lcom/wangzan101/mika/voice/model/VoicePreset$Bailian;", "openAiCompatible", "Lcom/wangzan101/mika/voice/model/VoicePreset$OpenAiCompatible;", "realtimeEndpoint", "base", "Ljava/net/URI;", "realtimeEndpoint$app_release", "selfHosted", "Lcom/wangzan101/mika/voice/model/VoicePreset$SelfHostedStt;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoicePresets {
    public static final int $stable = 0;
    public static final VoicePresets INSTANCE = new VoicePresets();
    public static final String VOLC_SERVICE = "volc";
    public static final String VOLC_STT_MODEL = "doubao-streaming";

    private VoicePresets() {
    }

    public final VoicePresetPlan plan(VoicePreset preset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        if (preset instanceof VoicePreset.Volc) {
            return volc((VoicePreset.Volc) preset);
        }
        if (preset instanceof VoicePreset.Bailian) {
            return bailian((VoicePreset.Bailian) preset);
        }
        if (preset instanceof VoicePreset.OpenAiCompatible) {
            return openAiCompatible((VoicePreset.OpenAiCompatible) preset);
        }
        if (preset instanceof VoicePreset.SelfHostedStt) {
            return selfHosted((VoicePreset.SelfHostedStt) preset);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final List<VoiceModelRef> apply(VoiceAccountManager manager, VoiceCatalogStore catalog, VoicePresetPlan plan) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(plan, "plan");
        manager.saveVoiceAccount(plan.getService(), plan.getCredentials());
        List<VoiceModel> models = plan.getModels();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(models, 10));
        Iterator<T> it = models.iterator();
        while (it.hasNext()) {
            arrayList.add(((VoiceModel) it.next()).getId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        List<VoiceModel> models2 = catalog.getState().getValue().getModels();
        ArrayList<VoiceModel> arrayList2 = new ArrayList();
        for (Object obj : models2) {
            VoiceModel voiceModel = (VoiceModel) obj;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), plan.getService().getId()) && !set.contains(voiceModel.getId()) && voiceModel.getOrigin() == VoiceModelOrigin.Builtin) {
                arrayList2.add(obj);
            }
        }
        for (VoiceModel voiceModel2 : arrayList2) {
            Iterator<T> it2 = voiceModel2.getCapabilities().iterator();
            while (it2.hasNext()) {
                catalog.deleteModel(new VoiceModelRef(voiceModel2.getServiceId(), voiceModel2.getId(), (VoiceCapability) it2.next()));
            }
        }
        Iterator<T> it3 = plan.getModels().iterator();
        while (it3.hasNext()) {
            catalog.upsertModel((VoiceModel) it3.next());
        }
        return plan.getRefs();
    }

    private final VoicePresetPlan volc(VoicePreset.Volc p) throws VoiceModelError.IncompleteConfig {
        VoiceCredentials voiceCredentials;
        String string = StringsKt.trim((CharSequence) p.getApiKey()).toString();
        String string2 = StringsKt.trim((CharSequence) p.getAppId()).toString();
        String string3 = StringsKt.trim((CharSequence) p.getAccessToken()).toString();
        if (string.length() > 0) {
            voiceCredentials = new VoiceCredentials(string, null, null, 6, null);
        } else {
            if (string2.length() <= 0 || string3.length() <= 0) {
                throw new VoiceModelError.IncompleteConfig("Enter an API key, or both App ID and access token");
            }
            voiceCredentials = new VoiceCredentials(null, string2, string3, 1, null);
        }
        if (!p.getStt() && !p.getRealtime()) {
            throw new VoiceModelError.IncompleteConfig("Choose at least one capability");
        }
        VoiceService voiceService = new VoiceService(VOLC_SERVICE, "Volcano Engine", new VoiceAccount.VoiceOwned("preset:volc"));
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (p.getStt()) {
            listCreateListBuilder.add(new VoiceModel(VOLC_SERVICE, VOLC_STT_MODEL, "Doubao Streaming", new SttBinding(SttProtocol.DoubaoStreaming, (String) null, (String) null, p.getSttPlan().getResourceId(), (String) null, (ChatInputAudioData) null, false, (String) null, 246, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null));
        }
        if (p.getRealtime()) {
            listCreateListBuilder.add(new VoiceModel(VOLC_SERVICE, VolcRealtimeConfig.MODEL, "Doubao Realtime", (SttBinding) null, (TtsBinding) null, new RealtimeBinding(RealtimeProtocol.VolcDuplex, VolcRealtimeProtocol.ENDPOINT, VolcRealtimeConfig.DEFAULT_SPEAKER), (VoiceModelOrigin) null, false, 216, (DefaultConstructorMarker) null));
        }
        return new VoicePresetPlan(voiceService, voiceCredentials, CollectionsKt.build(listCreateListBuilder));
    }

    private final VoicePresetPlan bailian(VoicePreset.Bailian p) throws VoiceModelError.IncompleteConfig {
        String string = StringsKt.trim((CharSequence) p.getApiKey()).toString();
        if (string.length() == 0) {
            throw new VoiceModelError.IncompleteConfig("Enter the API key");
        }
        String str = string;
        String strWorkspace = BailianProtocol.INSTANCE.workspace(p.getWorkspace());
        if (strWorkspace == null) {
            throw new VoiceModelError.IncompleteConfig("Business space ID is not valid");
        }
        String string2 = StringsKt.trim((CharSequence) p.getModel()).toString();
        if (string2.length() == 0) {
            string2 = BailianProtocol.DEFAULT_MODEL;
        }
        String str2 = string2;
        String lowerCase = p.getRegion().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str3 = "bailian:" + lowerCase;
        return new VoicePresetPlan(new VoiceService(str3, "Bailian " + p.getRegion().name(), new VoiceAccount.VoiceOwned("preset:" + str3)), new VoiceCredentials(str, null, null, 6, null), CollectionsKt.listOf(new VoiceModel(str3, str2, str2, new SttBinding(SttProtocol.BailianStreaming, p.getRegion().endpoint(strWorkspace), p.getRegion().name(), (String) null, strWorkspace, (ChatInputAudioData) null, false, (String) null, 232, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null)));
    }

    private final VoicePresetPlan openAiCompatible(VoicePreset.OpenAiCompatible p) throws VoiceModelError.IncompleteConfig {
        Object objM9749constructorimpl;
        String host;
        final String strTrimEnd = StringsKt.trimEnd(StringsKt.trim((CharSequence) p.getBaseUrl()).toString(), IOUtils.DIR_SEPARATOR_UNIX);
        try {
            Result.Companion companion = Result.INSTANCE;
            VoicePresets voicePresets = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(strTrimEnd));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        final URI uri = (URI) objM9749constructorimpl;
        if (!Intrinsics.areEqual(uri != null ? uri.getScheme() : null, ProxyConfig.MATCH_HTTPS) || (host = uri.getHost()) == null || StringsKt.isBlank(host)) {
            throw new VoiceModelError.IncompleteConfig("Address must start with https://");
        }
        String string = StringsKt.trim((CharSequence) p.getApiKey()).toString();
        if (string.length() == 0) {
            throw new VoiceModelError.IncompleteConfig("Enter the API key");
        }
        String str = string;
        String host2 = uri.getHost();
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        String str2 = "compat:" + host2 + StringsKt.trimEnd(path, IOUtils.DIR_SEPARATOR_UNIX);
        String string2 = StringsKt.trim((CharSequence) p.getName()).toString();
        if (string2.length() == 0) {
            string2 = uri.getHost();
        }
        String str3 = string2;
        Intrinsics.checkNotNull(str3);
        VoiceService voiceService = new VoiceService(str2, str3, new VoiceAccount.VoiceOwned("preset:" + str2));
        String string3 = StringsKt.trim((CharSequence) p.getSttModel()).toString();
        String string4 = StringsKt.trim((CharSequence) p.getTtsModel()).toString();
        String string5 = StringsKt.trim((CharSequence) p.getRealtimeModel()).toString();
        String str4 = string3;
        if (str4.length() == 0 && string4.length() == 0 && string5.length() == 0) {
            throw new VoiceModelError.IncompleteConfig("Enter at least one model");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str4.length() > 0) {
            openAiCompatible$put(linkedHashMap, str2, string3, new Function1() { // from class: com.wangzan101.mika.voice.model.VoicePresets$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoicePresets.openAiCompatible$lambda$10(strTrimEnd, (VoiceModel) obj);
                }
            });
        }
        if (string4.length() > 0) {
            openAiCompatible$put(linkedHashMap, str2, string4, new Function1() { // from class: com.wangzan101.mika.voice.model.VoicePresets$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoicePresets.openAiCompatible$lambda$11(strTrimEnd, (VoiceModel) obj);
                }
            });
        }
        if (string5.length() > 0) {
            openAiCompatible$put(linkedHashMap, str2, string5, new Function1() { // from class: com.wangzan101.mika.voice.model.VoicePresets$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoicePresets.openAiCompatible$lambda$12(uri, (VoiceModel) obj);
                }
            });
        }
        VoiceCredentials voiceCredentials = new VoiceCredentials(str, null, null, 6, null);
        Collection collectionValues = linkedHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return new VoicePresetPlan(voiceService, voiceCredentials, CollectionsKt.toList(collectionValues));
    }

    private static final void openAiCompatible$put(LinkedHashMap<String, VoiceModel> linkedHashMap, String str, String str2, Function1<? super VoiceModel, VoiceModel> function1) {
        LinkedHashMap<String, VoiceModel> linkedHashMap2 = linkedHashMap;
        VoiceModel voiceModel = linkedHashMap.get(str2);
        if (voiceModel == null) {
            voiceModel = new VoiceModel(str, str2, str2, (SttBinding) null, (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 248, (DefaultConstructorMarker) null);
        }
        linkedHashMap2.put(str2, function1.invoke(voiceModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel openAiCompatible$lambda$10(String str, VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.serviceId : null, (254 & 2) != 0 ? it.id : null, (254 & 4) != 0 ? it.displayName : null, (254 & 8) != 0 ? it.stt : new SttBinding(SttProtocol.AudioTranscriptions, str, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null), (254 & 16) != 0 ? it.tts : null, (254 & 32) != 0 ? it.realtime : null, (254 & 64) != 0 ? it.origin : null, (254 & 128) != 0 ? it.guessed : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel openAiCompatible$lambda$11(String str, VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.serviceId : null, (254 & 2) != 0 ? it.id : null, (254 & 4) != 0 ? it.displayName : null, (254 & 8) != 0 ? it.stt : null, (254 & 16) != 0 ? it.tts : new TtsBinding(TtsProtocol.OpenAiSpeech, str, (String) null, (String) null, (List) null, (Map) null, 60, (DefaultConstructorMarker) null), (254 & 32) != 0 ? it.realtime : null, (254 & 64) != 0 ? it.origin : null, (254 & 128) != 0 ? it.guessed : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModel openAiCompatible$lambda$12(URI uri, VoiceModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((254 & 1) != 0 ? it.serviceId : null, (254 & 2) != 0 ? it.id : null, (254 & 4) != 0 ? it.displayName : null, (254 & 8) != 0 ? it.stt : null, (254 & 16) != 0 ? it.tts : null, (254 & 32) != 0 ? it.realtime : new RealtimeBinding(RealtimeProtocol.OpenAiRealtime, INSTANCE.realtimeEndpoint$app_release(uri), OpenAiCallProtocol.VOICE), (254 & 64) != 0 ? it.origin : null, (254 & 128) != 0 ? it.guessed : false);
    }

    public final String realtimeEndpoint$app_release(URI base) {
        Intrinsics.checkNotNullParameter(base, "base");
        String authority = base.getAuthority();
        String path = base.getPath();
        if (path == null) {
            path = "";
        }
        return "wss://" + authority + StringsKt.trimEnd(path, IOUtils.DIR_SEPARATOR_UNIX) + "/realtime";
    }

    private final VoicePresetPlan selfHosted(VoicePreset.SelfHostedStt p) throws VoiceModelError.IncompleteConfig {
        Object objM9749constructorimpl;
        String strNormalize = FunAsrProtocol.INSTANCE.normalize(p.getUrl());
        if (strNormalize == null) {
            throw new VoiceModelError.IncompleteConfig("Address is not valid");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            VoicePresets voicePresets = this;
            objM9749constructorimpl = Result.m9749constructorimpl(new URI(strNormalize).getAuthority());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = null;
        }
        String str = (String) objM9749constructorimpl;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (str2.length() == 0) {
            str2 = strNormalize;
        }
        String str3 = str2;
        String str4 = "selfhosted:" + str3;
        return new VoicePresetPlan(new VoiceService(str4, str3, VoiceAccount.None.INSTANCE), null, CollectionsKt.listOf(new VoiceModel(str4, "funasr", "Fun-ASR Streaming", new SttBinding(SttProtocol.FunAsrStreaming, strNormalize, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 252, (DefaultConstructorMarker) null), (TtsBinding) null, (RealtimeBinding) null, (VoiceModelOrigin) null, false, 240, (DefaultConstructorMarker) null)));
    }
}
