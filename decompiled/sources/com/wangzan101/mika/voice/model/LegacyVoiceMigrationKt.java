package com.wangzan101.mika.voice.model;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.calls.CallVoiceProfile;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.voice.AsrLanguage;
import com.wangzan101.mika.voice.BailianRegion;
import com.wangzan101.mika.voice.FunAsrProtocol;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.TranscribeMethod;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: LegacyVoiceMigration.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002\u001a\f\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002\u001a\f\u0010\f\u001a\u00020\u0002*\u00020\u0001H\u0002\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002\u001a\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\b\u0010\u0013\u001a\u00020\u0014H\u0002\u001a\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0002\u001a\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¨\u0006\u001f"}, d2 = {"toLegacySelection", "Lcom/wangzan101/mika/voice/SpeechChoice;", "Lcom/wangzan101/mika/voice/model/SttSelection;", "snapshot", "Lcom/wangzan101/mika/voice/model/VoiceCatalogSnapshot;", "providerId", "", "serviceId", "toTranscribeMethod", "Lcom/wangzan101/mika/voice/TranscribeMethod;", "Lcom/wangzan101/mika/voice/model/SttBinding;", "binding", "toSttSelection", "ref", "Lcom/wangzan101/mika/voice/model/VoiceModelRef;", "Lcom/wangzan101/mika/settings/VoiceChoice;", "realtimeRef", Scopes.PROFILE, "Lcom/wangzan101/mika/calls/CallVoiceProfile;", "doubaoService", "Lcom/wangzan101/mika/voice/model/VoiceService;", "providerService", "providerServiceId", "bailianServiceId", VoiceVendors.F_REGION, "Lcom/wangzan101/mika/voice/BailianRegion;", "realtimeServiceId", "profileId", "migrationSecretId", "funAsrServiceId", "normalizedUrl", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LegacyVoiceMigrationKt {

    /* JADX INFO: compiled from: LegacyVoiceMigration.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SttProtocol.values().length];
            try {
                iArr[SttProtocol.AndroidSystem.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SttProtocol.AudioTranscriptions.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SttProtocol.ChatInputAudio.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SttProtocol.GeminiInline.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SttProtocol.DoubaoStreaming.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SttProtocol.FunAsrStreaming.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SttProtocol.BailianStreaming.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TranscribeMethod.values().length];
            try {
                iArr2[TranscribeMethod.AudioTranscriptions.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TranscribeMethod.ChatInputAudio.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TranscribeMethod.GeminiInline.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TranscribeMethod.ChatInputAudioUri.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TranscribeMethod.ChatInputAudioOnly.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00eb  */
    public static final SpeechChoice toLegacySelection(SttSelection sttSelection, VoiceCatalogSnapshot snapshot) throws VoiceModelError.IncompleteConfig {
        BailianRegion bailianRegion;
        Object next;
        BailianRegion bailianRegion2;
        Intrinsics.checkNotNullParameter(sttSelection, "<this>");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        if (Intrinsics.areEqual(sttSelection, SttSelection.Auto.INSTANCE)) {
            return SpeechChoice.Auto.INSTANCE;
        }
        if (Intrinsics.areEqual(sttSelection, SttSelection.Off.INSTANCE)) {
            return SpeechChoice.Off.INSTANCE;
        }
        if (!(sttSelection instanceof SttSelection.Model)) {
            throw new NoWhenBranchMatchedException();
        }
        SttSelection.Model model = (SttSelection.Model) sttSelection;
        if (Intrinsics.areEqual(model.getRef(), new VoiceModelRef("android-system", "system-stt", VoiceCapability.STT))) {
            return SpeechChoice.System.INSTANCE;
        }
        Iterator<T> it = snapshot.getModels().iterator();
        while (true) {
            bailianRegion = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            VoiceModel voiceModel = (VoiceModel) next;
            if (Intrinsics.areEqual(voiceModel.getServiceId(), model.getRef().getServiceId()) && Intrinsics.areEqual(voiceModel.getId(), model.getRef().getModelId())) {
                break;
            }
        }
        VoiceModel voiceModel2 = (VoiceModel) next;
        if (voiceModel2 == null) {
            throw new VoiceModelError.IncompleteConfig("Migrated STT selection is missing its model");
        }
        SttBinding stt = voiceModel2.getStt();
        if (stt == null) {
            throw new VoiceModelError.IncompleteConfig("Migrated STT selection is missing its binding");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[stt.getProtocol().ordinal()]) {
            case 1:
                return SpeechChoice.System.INSTANCE;
            case 2:
            case 3:
            case 4:
                return new SpeechChoice.Provider(providerId(snapshot, voiceModel2.getServiceId()), voiceModel2.getId(), toTranscribeMethod(stt));
            case 5:
                return new SpeechChoice.Doubao(stt.getResourceId());
            case 6:
                return new SpeechChoice.FunAsr(stt.getEndpoint(), AsrLanguage.INSTANCE.of(stt.getLanguage()));
            case 7:
                String id = voiceModel2.getId();
                for (BailianRegion bailianRegion3 : BailianRegion.getEntries()) {
                    if (Intrinsics.areEqual(bailianRegion3.name(), stt.getRegion())) {
                        bailianRegion = bailianRegion3;
                        bailianRegion2 = bailianRegion;
                        if (bailianRegion2 != null) {
                            return new SpeechChoice.Bailian(id, bailianRegion2, stt.getBusinessSpace(), AsrLanguage.INSTANCE.of(stt.getLanguage()));
                        }
                        throw new VoiceModelError.IncompleteConfig("Migrated Bailian region is invalid");
                    }
                }
                bailianRegion2 = bailianRegion;
                if (bailianRegion2 != null) {
                    return new SpeechChoice.Bailian(id, bailianRegion2, stt.getBusinessSpace(), AsrLanguage.INSTANCE.of(stt.getLanguage()));
                }
                throw new VoiceModelError.IncompleteConfig("Migrated Bailian region is invalid");
            default:
                throw new VoiceModelError.IncompleteConfig("Vendor STT has no legacy form");
        }
    }

    private static final String providerId(VoiceCatalogSnapshot voiceCatalogSnapshot, String str) throws VoiceModelError.IncompleteConfig {
        Object next;
        Iterator<T> it = voiceCatalogSnapshot.getServices().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((VoiceService) next).getId(), str));
        VoiceService voiceService = (VoiceService) next;
        VoiceAccount account = voiceService != null ? voiceService.getAccount() : null;
        VoiceAccount.ExistingProvider existingProvider = account instanceof VoiceAccount.ExistingProvider ? (VoiceAccount.ExistingProvider) account : null;
        if (existingProvider == null) {
            throw new VoiceModelError.IncompleteConfig("Migrated provider service is missing");
        }
        return existingProvider.getProviderId();
    }

    private static final TranscribeMethod toTranscribeMethod(SttBinding sttBinding) throws VoiceModelError.IncompleteConfig {
        int i = WhenMappings.$EnumSwitchMapping$0[sttBinding.getProtocol().ordinal()];
        if (i == 2) {
            return TranscribeMethod.AudioTranscriptions;
        }
        if (i != 3) {
            if (i == 4) {
                return TranscribeMethod.GeminiInline;
            }
            throw new VoiceModelError.IncompleteConfig("Migrated model is not provider STT");
        }
        if (sttBinding.getChatInputData() == ChatInputAudioData.Base64 && sttBinding.getIncludeTranscriptionInstruction()) {
            return TranscribeMethod.ChatInputAudio;
        }
        if (sttBinding.getChatInputData() == ChatInputAudioData.DataUri && sttBinding.getIncludeTranscriptionInstruction()) {
            return TranscribeMethod.ChatInputAudioUri;
        }
        if (sttBinding.getChatInputData() != ChatInputAudioData.DataUri || sttBinding.getIncludeTranscriptionInstruction()) {
            throw new VoiceModelError.IncompleteConfig("Migrated chat audio binding is invalid");
        }
        return TranscribeMethod.ChatInputAudioOnly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SttBinding binding(TranscribeMethod transcribeMethod) {
        int i = WhenMappings.$EnumSwitchMapping$1[transcribeMethod.ordinal()];
        if (i == 1) {
            return new SttBinding(SttProtocol.AudioTranscriptions, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null);
        }
        if (i == 2) {
            return new SttBinding(SttProtocol.ChatInputAudio, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null);
        }
        if (i == 3) {
            return new SttBinding(SttProtocol.GeminiInline, (String) null, (String) null, (String) null, (String) null, (ChatInputAudioData) null, false, (String) null, 254, (DefaultConstructorMarker) null);
        }
        if (i == 4) {
            return new SttBinding(SttProtocol.ChatInputAudio, (String) null, (String) null, (String) null, (String) null, ChatInputAudioData.DataUri, false, (String) null, 222, (DefaultConstructorMarker) null);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return new SttBinding(SttProtocol.ChatInputAudio, (String) null, (String) null, (String) null, (String) null, ChatInputAudioData.DataUri, false, (String) null, 158, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SttSelection toSttSelection(SpeechChoice speechChoice) throws VoiceModelError.IncompleteConfig {
        if (Intrinsics.areEqual(speechChoice, SpeechChoice.Auto.INSTANCE)) {
            return SttSelection.Auto.INSTANCE;
        }
        if (Intrinsics.areEqual(speechChoice, SpeechChoice.Off.INSTANCE)) {
            return SttSelection.Off.INSTANCE;
        }
        if (Intrinsics.areEqual(speechChoice, SpeechChoice.System.INSTANCE)) {
            return new SttSelection.Model(new VoiceModelRef("android-system", "system-stt", VoiceCapability.STT));
        }
        if (speechChoice instanceof SpeechChoice.Provider) {
            SpeechChoice.Provider provider = (SpeechChoice.Provider) speechChoice;
            return new SttSelection.Model(new VoiceModelRef(providerServiceId(provider.getProviderId()), provider.getModel(), VoiceCapability.STT));
        }
        if (speechChoice instanceof SpeechChoice.Doubao) {
            return new SttSelection.Model(new VoiceModelRef("stt-doubao", "doubao", VoiceCapability.STT));
        }
        if (speechChoice instanceof SpeechChoice.FunAsr) {
            String strNormalize = FunAsrProtocol.INSTANCE.normalize(((SpeechChoice.FunAsr) speechChoice).getUrl());
            if (strNormalize == null) {
                throw new VoiceModelError.IncompleteConfig("Legacy Fun-ASR endpoint is invalid");
            }
            return new SttSelection.Model(new VoiceModelRef(funAsrServiceId(strNormalize), "funasr", VoiceCapability.STT));
        }
        if (!(speechChoice instanceof SpeechChoice.Bailian)) {
            throw new NoWhenBranchMatchedException();
        }
        SpeechChoice.Bailian bailian = (SpeechChoice.Bailian) speechChoice;
        return new SttSelection.Model(new VoiceModelRef(bailianServiceId(bailian.getRegion()), bailian.getModel(), VoiceCapability.STT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModelRef ref(VoiceChoice voiceChoice) {
        return new VoiceModelRef(providerServiceId(voiceChoice.getProviderId()), voiceChoice.getModel(), VoiceCapability.TTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceModelRef realtimeRef(CallVoiceProfile callVoiceProfile) {
        return new VoiceModelRef(realtimeServiceId(callVoiceProfile.getId()), callVoiceProfile.getModel(), VoiceCapability.REALTIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceService doubaoService() {
        return new VoiceService("stt-doubao", "Doubao", new VoiceAccount.VoiceOwned(migrationSecretId("stt-doubao")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceService providerService(String str) {
        return new VoiceService(providerServiceId(str), str, new VoiceAccount.ExistingProvider(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String providerServiceId(String str) {
        return "provider:" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bailianServiceId(BailianRegion bailianRegion) {
        String lowerCase = bailianRegion.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return "stt-bailian:" + lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String realtimeServiceId(String str) {
        return "realtime:" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String migrationSecretId(String str) {
        return "legacy-migration:" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String funAsrServiceId(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return "stt-funasr:" + ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.voice.model.LegacyVoiceMigrationKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LegacyVoiceMigrationKt.funAsrServiceId$lambda$3(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence funAsrServiceId$lambda$3(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
