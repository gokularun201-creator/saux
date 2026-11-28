package com.wangzan101.mika.voice.vendors;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ui.DrawerStylesKt;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.Pcm16;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Base64;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;

/* JADX INFO: compiled from: VendorStt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bJ\u0016\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010!\u001a\u00020\bJ(\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001dJ\u000e\u0010&\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorStt;", "", "<init>", "()V", "WAV", "Lokhttp3/MediaType;", "JSON", "iso", "", "language", "elevenLabs", "Lcom/wangzan101/mika/voice/vendors/UtteranceRecognizer;", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "deepgramUrl", "deepgram", "parseDeepgram", "root", "Lkotlinx/serialization/json/JsonObject;", "azureLocale", "azure", VoiceVendors.F_REGION, "parseAzure", "tencent", VoiceVendors.F_SECRET_ID, VoiceVendors.F_SECRET_KEY, "engine", "tencentSentencePayload", "wav", "", "parseTencent", "xfyun", VoiceVendors.F_APP_ID, VoiceVendors.F_API_SECRET, "xfyunAudioFrame", NotificationCompat.CATEGORY_STATUS, "", "pcm", "xfyunWords", "xfyunError", "Lcom/wangzan101/mika/core/model/ModelError;", "code", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorStt {
    public static final VendorStt INSTANCE = new VendorStt();
    private static final MediaType WAV = MediaType.INSTANCE.get("audio/wav");
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json; charset=utf-8");
    public static final int $stable = 8;

    private VendorStt() {
    }

    public final String iso(String language) {
        String strSubstringBefore$default;
        int length;
        if (language == null || (strSubstringBefore$default = StringsKt.substringBefore$default(language, Soundex.SILENT_MARKER, (String) null, 2, (Object) null)) == null) {
            return null;
        }
        String lowerCase = strSubstringBefore$default.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase == null || 2 > (length = lowerCase.length()) || length >= 4) {
            return null;
        }
        return lowerCase;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$elevenLabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorStt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18491 implements UtteranceRecognizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $model;

        C18491(String str, String str2) {
            this.$model = str;
            this.$apiKey = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.wangzan101.mika.voice.vendors.UtteranceRecognizer
        public final Object recognize(byte[] bArr, String str, Continuation<? super String> continuation) {
            VendorStt$elevenLabs$1$recognize$1 vendorStt$elevenLabs$1$recognize$1;
            VendorHttp vendorHttp;
            VendorHttp vendorHttp2;
            if (continuation instanceof VendorStt$elevenLabs$1$recognize$1) {
                vendorStt$elevenLabs$1$recognize$1 = (VendorStt$elevenLabs$1$recognize$1) continuation;
                if ((vendorStt$elevenLabs$1$recognize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorStt$elevenLabs$1$recognize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorStt$elevenLabs$1$recognize$1 = new VendorStt$elevenLabs$1$recognize$1(this, continuation);
                }
            } else {
                vendorStt$elevenLabs$1$recognize$1 = new VendorStt$elevenLabs$1$recognize$1(this, continuation);
            }
            VendorStt$elevenLabs$1$recognize$1 vendorStt$elevenLabs$1$recognize$2 = vendorStt$elevenLabs$1$recognize$1;
            Object objJsonObject$default = vendorStt$elevenLabs$1$recognize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorStt$elevenLabs$1$recognize$2.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(objJsonObject$default);
                MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder(null, i2, 0 == true ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart("model_id", this.$model).addFormDataPart("file", "audio.wav", RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, VendorStt.WAV, 0, 0, 6, (Object) null));
                String strIso = VendorStt.INSTANCE.iso(str);
                if (strIso != null) {
                    builderAddFormDataPart.addFormDataPart("language_code", strIso);
                }
                Request requestBuild = new Request.Builder().url("https://api.elevenlabs.io/v1/speech-to-text").header("xi-api-key", this.$apiKey).post(builderAddFormDataPart.build()).build();
                vendorHttp = VendorHttp.INSTANCE;
                VendorHttp vendorHttp3 = VendorHttp.INSTANCE;
                VendorHttp vendorHttp4 = VendorHttp.INSTANCE;
                vendorStt$elevenLabs$1$recognize$2.L$0 = vendorHttp;
                vendorStt$elevenLabs$1$recognize$2.L$1 = vendorHttp3;
                vendorStt$elevenLabs$1$recognize$2.label = 1;
                objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp4, requestBuild, null, vendorStt$elevenLabs$1$recognize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorHttp2 = vendorHttp3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorHttp2 = (VendorHttp) vendorStt$elevenLabs$1$recognize$2.L$1;
                vendorHttp = (VendorHttp) vendorStt$elevenLabs$1$recognize$2.L$0;
                ResultKt.throwOnFailure(objJsonObject$default);
            }
            String strString = vendorHttp.string(vendorHttp2.path((JsonElement) objJsonObject$default, "text"));
            if (strString == null) {
                strString = "";
            }
            return StringsKt.trim((CharSequence) strString).toString();
        }
    }

    public final UtteranceRecognizer elevenLabs(String apiKey, String model) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        return new C18491(model, apiKey);
    }

    public final String deepgramUrl(String model, String language) {
        Intrinsics.checkNotNullParameter(model, "model");
        String strIso = iso(language);
        return "https://api.deepgram.com/v1/listen?model=" + model + "&smart_format=true" + (strIso != null ? "&language=" + strIso : "&detect_language=true");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$deepgram$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorStt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18481 implements UtteranceRecognizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $model;

        C18481(String str, String str2) {
            this.$model = str;
            this.$apiKey = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.UtteranceRecognizer
        public final Object recognize(byte[] bArr, String str, Continuation<? super String> continuation) {
            VendorStt$deepgram$1$recognize$1 vendorStt$deepgram$1$recognize$1;
            VendorStt vendorStt;
            if (continuation instanceof VendorStt$deepgram$1$recognize$1) {
                vendorStt$deepgram$1$recognize$1 = (VendorStt$deepgram$1$recognize$1) continuation;
                if ((vendorStt$deepgram$1$recognize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorStt$deepgram$1$recognize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorStt$deepgram$1$recognize$1 = new VendorStt$deepgram$1$recognize$1(this, continuation);
                }
            } else {
                vendorStt$deepgram$1$recognize$1 = new VendorStt$deepgram$1$recognize$1(this, continuation);
            }
            VendorStt$deepgram$1$recognize$1 vendorStt$deepgram$1$recognize$2 = vendorStt$deepgram$1$recognize$1;
            Object objJsonObject$default = vendorStt$deepgram$1$recognize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorStt$deepgram$1$recognize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objJsonObject$default);
                Request requestBuild = new Request.Builder().url(VendorStt.INSTANCE.deepgramUrl(this.$model, str)).header("Authorization", "Token " + this.$apiKey).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, VendorStt.WAV, 0, 0, 6, (Object) null)).build();
                VendorStt vendorStt2 = VendorStt.INSTANCE;
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorStt$deepgram$1$recognize$2.L$0 = vendorStt2;
                vendorStt$deepgram$1$recognize$2.label = 1;
                objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp, requestBuild, null, vendorStt$deepgram$1$recognize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorStt = vendorStt2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorStt = (VendorStt) vendorStt$deepgram$1$recognize$2.L$0;
                ResultKt.throwOnFailure(objJsonObject$default);
            }
            return vendorStt.parseDeepgram((JsonObject) objJsonObject$default);
        }
    }

    public final UtteranceRecognizer deepgram(String apiKey, String model) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(model, "model");
        return new C18481(model, apiKey);
    }

    public final String parseDeepgram(JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(root, "results", "channels", 0, "alternatives", 0, "transcript"));
        if (strString == null) {
            strString = "";
        }
        return StringsKt.trim((CharSequence) strString).toString();
    }

    public final String azureLocale(String language) {
        if (language != null) {
            if (StringsKt.contains$default((CharSequence) language, Soundex.SILENT_MARKER, false, 2, (Object) null)) {
                return language;
            }
            if (Intrinsics.areEqual(language, "en")) {
                return "en-US";
            }
            if (!Intrinsics.areEqual(language, "zh")) {
                String upperCase = language.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                return language + "-" + upperCase;
            }
        }
        return "zh-CN";
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$azure$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorStt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements UtteranceRecognizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $region;

        AnonymousClass1(String str, String str2) {
            this.$region = str;
            this.$apiKey = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.UtteranceRecognizer
        public final Object recognize(byte[] bArr, String str, Continuation<? super String> continuation) {
            VendorStt$azure$1$recognize$1 vendorStt$azure$1$recognize$1;
            VendorStt vendorStt;
            if (continuation instanceof VendorStt$azure$1$recognize$1) {
                vendorStt$azure$1$recognize$1 = (VendorStt$azure$1$recognize$1) continuation;
                if ((vendorStt$azure$1$recognize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorStt$azure$1$recognize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorStt$azure$1$recognize$1 = new VendorStt$azure$1$recognize$1(this, continuation);
                }
            } else {
                vendorStt$azure$1$recognize$1 = new VendorStt$azure$1$recognize$1(this, continuation);
            }
            VendorStt$azure$1$recognize$1 vendorStt$azure$1$recognize$2 = vendorStt$azure$1$recognize$1;
            Object objJsonObject$default = vendorStt$azure$1$recognize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorStt$azure$1$recognize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objJsonObject$default);
                Request requestBuild = new Request.Builder().url("https://" + this.$region + ".stt.speech.microsoft.com/speech/recognition/conversation/cognitiveservices/v1?language=" + VendorStt.INSTANCE.azureLocale(str) + "&format=simple").header("Ocp-Apim-Subscription-Key", this.$apiKey).post(RequestBody.Companion.create$default(RequestBody.INSTANCE, bArr, MediaType.INSTANCE.get("audio/wav; codecs=audio/pcm; samplerate=16000"), 0, 0, 6, (Object) null)).build();
                VendorStt vendorStt2 = VendorStt.INSTANCE;
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorStt$azure$1$recognize$2.L$0 = vendorStt2;
                vendorStt$azure$1$recognize$2.label = 1;
                objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp, requestBuild, null, vendorStt$azure$1$recognize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorStt = vendorStt2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorStt = (VendorStt) vendorStt$azure$1$recognize$2.L$0;
                ResultKt.throwOnFailure(objJsonObject$default);
            }
            return vendorStt.parseAzure((JsonObject) objJsonObject$default);
        }
    }

    public final UtteranceRecognizer azure(String apiKey, String region) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(region, "region");
        return new AnonymousClass1(region, apiKey);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String parseAzure(JsonObject root) throws ModelError.BadResponse {
        Intrinsics.checkNotNullParameter(root, "root");
        JsonObject jsonObject = root;
        String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "RecognitionStatus"));
        if (strString != null) {
            switch (strString.hashCode()) {
                case -1990295639:
                    if (strString.equals("BabbleTimeout")) {
                        return "";
                    }
                    break;
                case -537205660:
                    if (strString.equals("NoMatch")) {
                        return "";
                    }
                    break;
                case -202516509:
                    if (strString.equals("Success")) {
                        String strString2 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "DisplayText"));
                        return StringsKt.trim((CharSequence) (strString2 != null ? strString2 : "")).toString();
                    }
                    break;
                case 1832719812:
                    if (strString.equals("InitialSilenceTimeout")) {
                        return "";
                    }
                    break;
            }
        }
        throw new ModelError.BadResponse("recognition failed: " + VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "RecognitionStatus")), null, 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$tencent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorStt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18501 implements UtteranceRecognizer {
        final /* synthetic */ String $engine;
        final /* synthetic */ String $secretId;
        final /* synthetic */ String $secretKey;

        C18501(String str, String str2, String str3) {
            this.$engine = str;
            this.$secretId = str2;
            this.$secretKey = str3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @Override // com.wangzan101.mika.voice.vendors.UtteranceRecognizer
        public final Object recognize(byte[] bArr, String str, Continuation<? super String> continuation) throws ModelError.BadResponse {
            VendorStt$tencent$1$recognize$1 vendorStt$tencent$1$recognize$1;
            byte[] bArrWav$default;
            VendorHttp vendorHttp;
            VendorHttp vendorHttp2;
            VendorStt vendorStt;
            if (continuation instanceof VendorStt$tencent$1$recognize$1) {
                vendorStt$tencent$1$recognize$1 = (VendorStt$tencent$1$recognize$1) continuation;
                if ((vendorStt$tencent$1$recognize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorStt$tencent$1$recognize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorStt$tencent$1$recognize$1 = new VendorStt$tencent$1$recognize$1(this, continuation);
                }
            } else {
                vendorStt$tencent$1$recognize$1 = new VendorStt$tencent$1$recognize$1(this, continuation);
            }
            VendorStt$tencent$1$recognize$1 vendorStt$tencent$1$recognize$2 = vendorStt$tencent$1$recognize$1;
            Object obj = vendorStt$tencent$1$recognize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorStt$tencent$1$recognize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (StringsKt.startsWith$default(this.$engine, "8k", false, 2, (Object) null)) {
                    Pcm16.Decoded wav = Pcm16.INSTANCE.parseWav(bArr);
                    if (wav == null) {
                        throw new ModelError.BadResponse("audio is not WAV", null, 2, null);
                    }
                    bArrWav$default = Pcm16.wav$default(Pcm16.INSTANCE, Pcm16.toBytes$default(Pcm16.INSTANCE, Pcm16.INSTANCE.resample(wav.getSamples(), wav.getSampleRate(), 8000), 0, 2, null), 8000, 0, 4, null);
                } else {
                    bArrWav$default = bArr;
                }
                String strTencentSentencePayload = VendorStt.INSTANCE.tencentSentencePayload(this.$engine, bArrWav$default);
                Map mapHeaders = TencentAuth.INSTANCE.headers("asr", "SentenceRecognition", "2019-06-14", strTencentSentencePayload, this.$secretId, this.$secretKey, (192 & 64) != 0 ? null : null, (192 & 128) != 0 ? System.currentTimeMillis() / ((long) 1000) : 0L);
                Request.Builder builderUrl = new Request.Builder().url("https://asr.tencentcloudapi.com");
                for (Map.Entry entry : mapHeaders.entrySet()) {
                    builderUrl.header((String) entry.getKey(), (String) entry.getValue());
                }
                Request requestBuild = builderUrl.post(RequestBody.INSTANCE.create(strTencentSentencePayload, VendorStt.JSON)).build();
                VendorHttp vendorHttp3 = VendorHttp.INSTANCE;
                VendorHttp vendorHttp4 = VendorHttp.INSTANCE;
                VendorStt vendorStt2 = VendorStt.INSTANCE;
                VendorHttp vendorHttp5 = VendorHttp.INSTANCE;
                vendorStt$tencent$1$recognize$2.L$0 = vendorHttp3;
                vendorStt$tencent$1$recognize$2.L$1 = vendorHttp4;
                vendorStt$tencent$1$recognize$2.L$2 = vendorStt2;
                vendorStt$tencent$1$recognize$2.label = 1;
                Object objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp5, requestBuild, null, vendorStt$tencent$1$recognize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorHttp = vendorHttp3;
                vendorHttp2 = vendorHttp4;
                obj = objJsonObject$default;
                vendorStt = vendorStt2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorStt = (VendorStt) vendorStt$tencent$1$recognize$2.L$2;
                vendorHttp2 = (VendorHttp) vendorStt$tencent$1$recognize$2.L$1;
                vendorHttp = (VendorHttp) vendorStt$tencent$1$recognize$2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String strString = vendorHttp.string(vendorHttp2.path(vendorStt.parseTencent((JsonObject) obj), "Result"));
            if (strString == null) {
                strString = "";
            }
            return StringsKt.trim((CharSequence) strString).toString();
        }
    }

    public final UtteranceRecognizer tencent(String secretId, String secretKey, String engine) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(engine, "engine");
        return new C18501(engine, secretId, secretKey);
    }

    public final JsonObject parseTencent(JsonObject root) throws ModelError.Auth, ModelError.RateLimited, ModelError.Server, ModelError.BadResponse {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(root, "root");
        JsonElement jsonElement = (JsonElement) root.get("Response");
        if (jsonElement == null || (jsonObject = JsonElementKt.getJsonObject(jsonElement)) == null) {
            throw new ModelError.BadResponse("missing Response", null, 2, null);
        }
        Object obj = jsonObject.get((Object) "Error");
        JsonObject jsonObject2 = obj instanceof JsonObject ? (JsonObject) obj : null;
        if (jsonObject2 == null) {
            return jsonObject;
        }
        String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject2, AttributeLayout.ATTRIBUTE_CODE));
        if (strString == null) {
            strString = "";
        }
        if (!StringsKt.startsWith$default(strString, "AuthFailure", false, 2, (Object) null)) {
            if (StringsKt.startsWith$default(strString, "RequestLimitExceeded", false, 2, (Object) null)) {
                throw new ModelError.RateLimited(null);
            }
            throw new ModelError.Server(400, strString);
        }
        throw new ModelError.Auth();
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorStt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18511 implements UtteranceRecognizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $apiSecret;
        final /* synthetic */ String $appId;

        C18511(String str, String str2, String str3) {
            this.$apiKey = str;
            this.$apiSecret = str2;
            this.$appId = str3;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00ef A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:41:0x0125 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:47:0x015b  */
        /* JADX WARN: Code duplicated, block: B:48:0x015d  */
        /* JADX WARN: Code duplicated, block: B:51:0x017f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x0180  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1$recognize$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v17, types: [okhttp3.WebSocket] */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v23 */
        /* JADX WARN: Type inference failed for: r25v1 */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1$recognize$1] */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.wangzan101.mika.voice.vendors.VendorHttp$Socket] */
        /* JADX WARN: Type inference failed for: r2v9, types: [com.wangzan101.mika.voice.vendors.VendorHttp$Socket] */
        /* JADX WARN: Type inference failed for: r8v1, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0180 -> B:53:0x0182). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // com.wangzan101.mika.voice.vendors.UtteranceRecognizer
        public final java.lang.Object recognize(byte[] r27, java.lang.String r28, kotlin.coroutines.Continuation<? super java.lang.String> r29) {
            /*
                Method dump skipped, instruction units count: 411
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorStt.C18511.recognize(byte[], java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VendorStt.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorStt$xfyun$1$1", f = "VendorStt.kt", i = {}, l = {DrawerStylesKt.MENU_OUT_MS}, m = "invokeSuspend", n = {}, s = {})
        static final class C03161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ VendorHttp.Socket $socket;
            final /* synthetic */ StringBuilder $text;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03161(VendorHttp.Socket socket, StringBuilder sb, Continuation<? super C03161> continuation) {
                super(2, continuation);
                this.$socket = socket;
                this.$text = sb;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03161(this.$socket, this.$text, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0036 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x003f  */
            /* JADX WARN: Code duplicated, block: B:16:0x006c  */
            /* JADX WARN: Code duplicated, block: B:17:0x0071  */
            /* JADX WARN: Code duplicated, block: B:20:0x0076  */
            /* JADX WARN: Code duplicated, block: B:23:0x0098  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0034 -> B:12:0x0037). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r8.label
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r8.L$0
                    kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L37
                L13:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L1b:
                    kotlin.ResultKt.throwOnFailure(r9)
                    com.wangzan101.mika.voice.vendors.VendorHttp$Socket r9 = r8.$socket
                    kotlinx.coroutines.channels.Channel r9 = r9.getFrames()
                    kotlinx.coroutines.channels.ChannelIterator r9 = r9.iterator()
                    r1 = r9
                L29:
                    r9 = r8
                    kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                    r8.L$0 = r1
                    r8.label = r2
                    java.lang.Object r9 = r1.hasNext(r9)
                    if (r9 != r0) goto L37
                    return r0
                L37:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 == 0) goto Laa
                    java.lang.Object r9 = r1.next()
                    java.lang.String r9 = (java.lang.String) r9
                    com.wangzan101.mika.voice.vendors.VendorHttp r3 = com.wangzan101.mika.voice.vendors.VendorHttp.INSTANCE
                    kotlinx.serialization.json.Json r3 = r3.getJson()
                    kotlinx.serialization.json.JsonElement r9 = r3.parseToJsonElement(r9)
                    kotlinx.serialization.json.JsonObject r9 = kotlinx.serialization.json.JsonElementKt.getJsonObject(r9)
                    com.wangzan101.mika.voice.vendors.VendorHttp r3 = com.wangzan101.mika.voice.vendors.VendorHttp.INSTANCE
                    com.wangzan101.mika.voice.vendors.VendorHttp r4 = com.wangzan101.mika.voice.vendors.VendorHttp.INSTANCE
                    r5 = r9
                    kotlinx.serialization.json.JsonElement r5 = (kotlinx.serialization.json.JsonElement) r5
                    java.lang.String r6 = "code"
                    java.lang.Object[] r6 = new java.lang.Object[]{r6}
                    kotlinx.serialization.json.JsonElement r4 = r4.path(r5, r6)
                    java.lang.Long r3 = r3.m9418long(r4)
                    r6 = 0
                    if (r3 == 0) goto L71
                    long r3 = r3.longValue()
                    goto L72
                L71:
                    r3 = r6
                L72:
                    int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                    if (r6 != 0) goto La3
                    java.lang.StringBuilder r3 = r8.$text
                    com.wangzan101.mika.voice.vendors.VendorStt r4 = com.wangzan101.mika.voice.vendors.VendorStt.INSTANCE
                    java.lang.String r9 = r4.xfyunWords(r9)
                    r3.append(r9)
                    com.wangzan101.mika.voice.vendors.VendorHttp r9 = com.wangzan101.mika.voice.vendors.VendorHttp.INSTANCE
                    com.wangzan101.mika.voice.vendors.VendorHttp r3 = com.wangzan101.mika.voice.vendors.VendorHttp.INSTANCE
                    java.lang.String r4 = "data"
                    java.lang.String r6 = "status"
                    java.lang.Object[] r4 = new java.lang.Object[]{r4, r6}
                    kotlinx.serialization.json.JsonElement r3 = r3.path(r5, r4)
                    java.lang.Long r9 = r9.m9418long(r3)
                    if (r9 != 0) goto L98
                    goto L29
                L98:
                    long r3 = r9.longValue()
                    r5 = 2
                    int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r9 != 0) goto L29
                    goto Laa
                La3:
                    com.wangzan101.mika.voice.vendors.VendorStt r8 = com.wangzan101.mika.voice.vendors.VendorStt.INSTANCE
                    com.wangzan101.mika.core.model.ModelError r8 = r8.xfyunError(r3)
                    throw r8
                Laa:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorStt.C18511.C03161.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public final UtteranceRecognizer xfyun(String appId, String apiKey, String apiSecret) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(apiSecret, "apiSecret");
        return new C18511(apiKey, apiSecret, appId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunAudioFrame$lambda$5$lambda$2(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "app_id", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunAudioFrame$lambda$5$lambda$3(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "language", Intrinsics.areEqual(str, "en") ? "en_us" : "zh_cn");
        JsonElementBuildersKt.put(putJsonObject, "domain", "iat");
        if (!Intrinsics.areEqual(str, "en")) {
            JsonElementBuildersKt.put(putJsonObject, "accent", "mandarin");
        }
        JsonElementBuildersKt.put(putJsonObject, "vad_eos", (Number) 10000);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunAudioFrame$lambda$5$lambda$4(int i, byte[] bArr, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, NotificationCompat.CATEGORY_STATUS, Integer.valueOf(i));
        JsonElementBuildersKt.put(putJsonObject, "format", "audio/L16;rate=16000");
        JsonElementBuildersKt.put(putJsonObject, "encoding", "raw");
        JsonElementBuildersKt.put(putJsonObject, AudioCapabilityKt.AUDIO, Base64.getEncoder().encodeToString(bArr));
        return Unit.INSTANCE;
    }

    public final String xfyunWords(JsonObject root) {
        Intrinsics.checkNotNullParameter(root, "root");
        JsonElement jsonElementPath = VendorHttp.INSTANCE.path(root, McpCategory.DATA, "result", "ws");
        JsonArray jsonArray = jsonElementPath instanceof JsonArray ? (JsonArray) jsonElementPath : null;
        return jsonArray == null ? "" : CollectionsKt.joinToString$default(jsonArray, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorStt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorStt.xfyunWords$lambda$6((JsonElement) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence xfyunWords$lambda$6(JsonElement item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(item, "cw", 0, "w"));
        if (strString == null) {
            strString = "";
        }
        return strString;
    }

    public final ModelError xfyunError(long code) {
        if (code == 10105 || code == 10106 || code == 10107 || code == 11200 || code == 11201) {
            return new ModelError.Auth();
        }
        if (code == 10139) {
            return new ModelError.RateLimited(null);
        }
        return new ModelError.Server(400, "xfyun " + code);
    }

    public final String tencentSentencePayload(String engine, byte[] wav) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(wav, "wav");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "EngSerViceType", engine);
        JsonElementBuildersKt.put(jsonObjectBuilder, "SourceType", (Number) 1);
        JsonElementBuildersKt.put(jsonObjectBuilder, "VoiceFormat", "wav");
        JsonElementBuildersKt.put(jsonObjectBuilder, "Data", Base64.getEncoder().encodeToString(wav));
        JsonElementBuildersKt.put(jsonObjectBuilder, "DataLen", Integer.valueOf(wav.length));
        return jsonObjectBuilder.build().toString();
    }

    public final String xfyunAudioFrame(final String appId, final String iso, final int status, final byte[] pcm) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        if (status == 0) {
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "common", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorStt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VendorStt.xfyunAudioFrame$lambda$5$lambda$2(appId, (JsonObjectBuilder) obj);
                }
            });
            JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "business", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorStt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VendorStt.xfyunAudioFrame$lambda$5$lambda$3(iso, (JsonObjectBuilder) obj);
                }
            });
        }
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, McpCategory.DATA, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorStt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorStt.xfyunAudioFrame$lambda$5$lambda$4(status, pcm, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }
}
