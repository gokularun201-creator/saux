package com.wangzan101.mika.voice.model;

import com.wangzan101.mika.settings.ProviderStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: VoiceAccountResolver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J \u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/voice/model/VoiceFingerprints;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json$Default;", "account", "", "value", ProviderStore.USE_MODEL, "accountFingerprint", "providerBaseUrl", "Lcom/wangzan101/mika/voice/model/VoiceModel;", "sha256", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class VoiceFingerprints {
    public static final VoiceFingerprints INSTANCE = new VoiceFingerprints();
    private static final Json.Companion json = Json.INSTANCE;

    private VoiceFingerprints() {
    }

    public final String account(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return sha256(value);
    }

    public final String model(String accountFingerprint, String providerBaseUrl, VoiceModel model) {
        Intrinsics.checkNotNullParameter(accountFingerprint, "accountFingerprint");
        Intrinsics.checkNotNullParameter(model, "model");
        if (providerBaseUrl == null) {
            String[] strArr = new String[3];
            SttBinding stt = model.getStt();
            strArr[0] = stt != null ? stt.getEndpoint() : null;
            TtsBinding tts = model.getTts();
            strArr[1] = tts != null ? tts.getEndpoint() : null;
            RealtimeBinding realtime = model.getRealtime();
            strArr[2] = realtime != null ? realtime.getEndpoint() : null;
            providerBaseUrl = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), "|", null, null, 0, null, null, 62, null);
        }
        Json.Companion companion = json;
        companion.getSerializersModule();
        return sha256(accountFingerprint + "|" + providerBaseUrl + "|" + companion.encodeToString(VoiceModel.INSTANCE.serializer(), model));
    }

    private final String sha256(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.wangzan101.mika.voice.model.VoiceFingerprints$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceFingerprints.sha256$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$0(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
