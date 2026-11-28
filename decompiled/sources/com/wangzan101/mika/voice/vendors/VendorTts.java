package com.wangzan101.mika.voice.vendors;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.mcp.ui.McpCategory;
import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.Pcm16;
import com.wangzan101.mika.voice.model.VoicePresets;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: VendorTts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u001e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0007J\u001e\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u001e\u0010!\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007J&\u0010\"\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010#\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010(\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0007J\u001e\u0010)\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007J\u001e\u0010,\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007J&\u00100\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u00101\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/wangzan101/mika/voice/vendors/VendorTts;", "", "<init>", "()V", "JSON", "Lokhttp3/MediaType;", "BREAKS", "", "pieces", "", "text", "limit", "", "pcmOf", "Lcom/wangzan101/mika/voice/vendors/PcmAudio;", "bytes", "", "assumedRate", "volcBody", "voice", "speed", "", VoicePresets.VOLC_SERVICE, "Lcom/wangzan101/mika/voice/vendors/PieceSynthesizer;", "endpoint", "resourceId", VoiceVendors.F_API_KEY, VoiceVendors.F_APP_ID, "accessKey", "parseVolc", "body", "qwenBody", ProviderStore.USE_MODEL, "qwen", "miniMaxBody", "miniMax", "parseMiniMax", "root", "Lkotlinx/serialization/json/JsonObject;", "elevenLabs", "deepgram", "azureSsml", "azure", VoiceVendors.F_REGION, "tencentPayload", "tencent", VoiceVendors.F_SECRET_ID, VoiceVendors.F_SECRET_KEY, "xfyunFrame", "xfyun", VoiceVendors.F_API_SECRET, "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendorTts {
    private static final String BREAKS = "。！？；!?;\n，,、：:";
    public static final VendorTts INSTANCE = new VendorTts();
    private static final MediaType JSON = MediaType.INSTANCE.get("application/json; charset=utf-8");
    public static final int $stable = 8;

    private VendorTts() {
    }

    public final List<String> pieces(String text, int limit) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() <= limit) {
            return CollectionsKt.listOf(text);
        }
        ArrayList arrayList = new ArrayList();
        while (text.length() > limit) {
            String strSubstring = text.substring(0, limit);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str = strSubstring;
            int i = -1;
            int length = str.length() - 1;
            if (length < 0) {
                length = -1;
                break;
            }
            while (true) {
                int i2 = length - 1;
                if (StringsKt.contains$default((CharSequence) "。！？；!?;\n", str.charAt(length), false, 2, (Object) null)) {
                    break;
                }
                if (i2 < 0) {
                    length = -1;
                    break;
                }
                length = i2;
            }
            Integer numValueOf = Integer.valueOf(length);
            int i3 = limit / 3;
            if (numValueOf.intValue() < i3) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                int length2 = str.length() - 1;
                if (length2 >= 0) {
                    while (true) {
                        int i4 = length2 - 1;
                        char cCharAt = str.charAt(length2);
                        if (StringsKt.contains$default((CharSequence) BREAKS, cCharAt, false, 2, (Object) null) || cCharAt == ' ') {
                            i = length2;
                            break;
                        }
                        if (i4 < 0) {
                            break;
                        }
                        length2 = i4;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i);
                Integer num = numValueOf2.intValue() >= i3 ? numValueOf2 : null;
                iIntValue = num != null ? num.intValue() : limit - 1;
            }
            int i5 = iIntValue + 1;
            String strSubstring2 = text.substring(0, i5);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            arrayList.add(StringsKt.trim((CharSequence) strSubstring2).toString());
            text = text.substring(i5);
            Intrinsics.checkNotNullExpressionValue(text, "substring(...)");
        }
        String str2 = text;
        if (!StringsKt.isBlank(str2)) {
            arrayList.add(StringsKt.trim((CharSequence) str2).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final PcmAudio pcmOf(byte[] bytes, int assumedRate) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Pcm16.Decoded wav = Pcm16.INSTANCE.parseWav(bytes);
        return wav != null ? new PcmAudio(Pcm16.toBytes$default(Pcm16.INSTANCE, wav.getSamples(), 0, 2, null), wav.getSampleRate()) : new PcmAudio(bytes, assumedRate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit volcBody$lambda$9$lambda$6(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, HelperHandoff.KEY_UID, "mika");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit volcBody$lambda$9$lambda$8(String str, String str2, final float f, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "text", str);
        JsonElementBuildersKt.put(putJsonObject, "speaker", str2);
        JsonElementBuildersKt.putJsonObject(putJsonObject, "audio_params", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.volcBody$lambda$9$lambda$8$lambda$7(f, (JsonObjectBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit volcBody$lambda$9$lambda$8$lambda$7(float f, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "format", "pcm");
        JsonElementBuildersKt.put(putJsonObject, "sample_rate", (Number) 24000);
        JsonElementBuildersKt.put(putJsonObject, "speech_rate", Integer.valueOf(RangesKt.coerceIn((int) ((f - 1.0f) * 100), -50, 100)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$volc$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18571 implements PieceSynthesizer {
        final /* synthetic */ String $accessKey;
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $appId;
        final /* synthetic */ String $endpoint;
        final /* synthetic */ String $resourceId;

        C18571(String str, String str2, String str3, String str4, String str5) {
            this.$endpoint = str;
            this.$resourceId = str2;
            this.$apiKey = str3;
            this.$appId = str4;
            this.$accessKey = str5;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) {
            VendorTts$volc$1$synthesize$1 vendorTts$volc$1$synthesize$1;
            VendorTts vendorTts;
            if (continuation instanceof VendorTts$volc$1$synthesize$1) {
                vendorTts$volc$1$synthesize$1 = (VendorTts$volc$1$synthesize$1) continuation;
                if ((vendorTts$volc$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$volc$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$volc$1$synthesize$1 = new VendorTts$volc$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$volc$1$synthesize$1 = new VendorTts$volc$1$synthesize$1(this, continuation);
            }
            VendorTts$volc$1$synthesize$1 vendorTts$volc$1$synthesize$2 = vendorTts$volc$1$synthesize$1;
            Object objText$default = vendorTts$volc$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$volc$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objText$default);
                Request.Builder builderUrl = new Request.Builder().url(this.$endpoint);
                String str3 = this.$apiKey;
                String str4 = this.$appId;
                String str5 = this.$accessKey;
                if (StringsKt.isBlank(str3)) {
                    builderUrl.header("X-Api-App-Id", str4);
                    builderUrl.header("X-Api-Access-Key", str5);
                } else {
                    builderUrl.header("X-Api-Key", str3);
                }
                Request.Builder builderHeader = builderUrl.header("X-Api-Resource-Id", this.$resourceId);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Request requestBuild = builderHeader.header("X-Api-Request-Id", string).post(RequestBody.INSTANCE.create(VendorTts.INSTANCE.volcBody(str, str2, f), VendorTts.JSON)).build();
                VendorTts vendorTts2 = VendorTts.INSTANCE;
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$volc$1$synthesize$2.L$0 = vendorTts2;
                vendorTts$volc$1$synthesize$2.label = 1;
                objText$default = VendorHttp.text$default(vendorHttp, requestBuild, null, vendorTts$volc$1$synthesize$2, 2, null);
                if (objText$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorTts = vendorTts2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorTts = (VendorTts) vendorTts$volc$1$synthesize$2.L$0;
                ResultKt.throwOnFailure(objText$default);
            }
            return new PcmAudio(vendorTts.parseVolc((String) objText$default), 24000);
        }
    }

    public final PieceSynthesizer volc(String endpoint, String resourceId, String apiKey, String appId, String accessKey) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        return new C18571(endpoint, resourceId, apiKey, appId, accessKey);
    }

    public final byte[] parseVolc(String body) throws ModelError.Auth, ModelError.Server {
        Intrinsics.checkNotNullParameter(body, "body");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (JsonObject jsonObject : VendorHttp.INSTANCE.jsonObjects(body)) {
            Long lM9418long = VendorHttp.INSTANCE.m9418long(VendorHttp.INSTANCE.path(jsonObject, "code"));
            long jLongValue = lM9418long != null ? lM9418long.longValue() : 0L;
            if (jLongValue != 0 && jLongValue != 20000000) {
                String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "message"));
                if (strString == null) {
                    strString = "";
                }
                if ((45000000 > jLongValue || jLongValue >= 45000100) && !StringsKt.contains((CharSequence) strString, (CharSequence) "auth", true)) {
                    throw new ModelError.Server(400, StringsKt.trim((CharSequence) ("volc " + jLongValue + StringUtils.SPACE + strString)).toString());
                }
                throw new ModelError.Auth();
            }
            String strString2 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, McpCategory.DATA));
            if (strString2 != null) {
                if (strString2.length() <= 0) {
                    strString2 = null;
                }
                if (strString2 != null) {
                    byteArrayOutputStream.write(Base64.getDecoder().decode(strString2));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit qwenBody$lambda$13$lambda$12(String str, String str2, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "text", str);
        JsonElementBuildersKt.put(putJsonObject, "voice", str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$qwen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18551 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $endpoint;
        final /* synthetic */ String $model;

        C18551(String str, String str2, String str3) {
            this.$endpoint = str;
            this.$apiKey = str2;
            this.$model = str3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) throws ModelError.Auth, ModelError.Server, ModelError.BadResponse {
            VendorTts$qwen$1$synthesize$1 vendorTts$qwen$1$synthesize$1;
            byte[] bArrDecode;
            if (continuation instanceof VendorTts$qwen$1$synthesize$1) {
                vendorTts$qwen$1$synthesize$1 = (VendorTts$qwen$1$synthesize$1) continuation;
                if ((vendorTts$qwen$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$qwen$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$qwen$1$synthesize$1 = new VendorTts$qwen$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$qwen$1$synthesize$1 = new VendorTts$qwen$1$synthesize$1(this, continuation);
            }
            Object objJsonObject$default = vendorTts$qwen$1$synthesize$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$qwen$1$synthesize$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objJsonObject$default);
                Request requestBuild = new Request.Builder().url(this.$endpoint).header("Authorization", "Bearer " + this.$apiKey).post(RequestBody.INSTANCE.create(VendorTts.INSTANCE.qwenBody(this.$model, str, str2), VendorTts.JSON)).build();
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$qwen$1$synthesize$1.label = 1;
                objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp, requestBuild, null, vendorTts$qwen$1$synthesize$1, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(objJsonObject$default);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objJsonObject$default);
                }
                bArrDecode = (byte[]) objJsonObject$default;
                VendorTts vendorTts = VendorTts.INSTANCE;
                Intrinsics.checkNotNull(bArrDecode);
                return vendorTts.pcmOf(bArrDecode, 24000);
            }
            JsonObject jsonObject = (JsonObject) objJsonObject$default;
            String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "code"));
            if (strString != null) {
                if (strString.length() <= 0) {
                    strString = null;
                }
                if (strString != null) {
                    String str3 = strString;
                    if (StringsKt.contains((CharSequence) str3, (CharSequence) "Auth", true) || StringsKt.contains((CharSequence) str3, (CharSequence) "ApiKey", true)) {
                        throw new ModelError.Auth();
                    }
                    String strString2 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "message"));
                    if (strString2 == null) {
                        strString2 = "";
                    }
                    throw new ModelError.Server(400, StringsKt.trim((CharSequence) (strString + StringUtils.SPACE + strString2)).toString());
                }
            }
            String strString3 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "output", AudioCapabilityKt.AUDIO, McpCategory.DATA));
            if (strString3 == null || strString3.length() <= 0) {
                strString3 = null;
            }
            if (strString3 != null) {
                bArrDecode = Base64.getDecoder().decode(strString3);
            } else {
                String strString4 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "output", AudioCapabilityKt.AUDIO, ImagesContract.URL));
                if (strString4 == null) {
                    throw new ModelError.BadResponse("no audio in response", null, 2, null);
                }
                VendorHttp vendorHttp2 = VendorHttp.INSTANCE;
                Request requestBuild2 = new Request.Builder().url(strString4).build();
                vendorTts$qwen$1$synthesize$1.label = 2;
                objJsonObject$default = VendorHttp.bytes$default(vendorHttp2, requestBuild2, null, vendorTts$qwen$1$synthesize$1, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bArrDecode = (byte[]) objJsonObject$default;
            }
            VendorTts vendorTts2 = VendorTts.INSTANCE;
            Intrinsics.checkNotNull(bArrDecode);
            return vendorTts2.pcmOf(bArrDecode, 24000);
        }
    }

    public final PieceSynthesizer qwen(String endpoint, String model, String apiKey) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new C18551(endpoint, apiKey, model);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit miniMaxBody$lambda$16$lambda$14(String str, float f, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "voice_id", str);
        JsonElementBuildersKt.put(putJsonObject, "speed", Float.valueOf(f));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit miniMaxBody$lambda$16$lambda$15(JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "sample_rate", (Number) 24000);
        JsonElementBuildersKt.put(putJsonObject, "format", "pcm");
        JsonElementBuildersKt.put(putJsonObject, "channel", (Number) 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$miniMax$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18541 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $endpoint;
        final /* synthetic */ String $model;

        C18541(String str, String str2, String str3) {
            this.$endpoint = str;
            this.$apiKey = str2;
            this.$model = str3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) {
            VendorTts$miniMax$1$synthesize$1 vendorTts$miniMax$1$synthesize$1;
            VendorTts vendorTts;
            if (continuation instanceof VendorTts$miniMax$1$synthesize$1) {
                vendorTts$miniMax$1$synthesize$1 = (VendorTts$miniMax$1$synthesize$1) continuation;
                if ((vendorTts$miniMax$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$miniMax$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$miniMax$1$synthesize$1 = new VendorTts$miniMax$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$miniMax$1$synthesize$1 = new VendorTts$miniMax$1$synthesize$1(this, continuation);
            }
            VendorTts$miniMax$1$synthesize$1 vendorTts$miniMax$1$synthesize$2 = vendorTts$miniMax$1$synthesize$1;
            Object objJsonObject$default = vendorTts$miniMax$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$miniMax$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objJsonObject$default);
                Request requestBuild = new Request.Builder().url(this.$endpoint).header("Authorization", "Bearer " + this.$apiKey).post(RequestBody.INSTANCE.create(VendorTts.INSTANCE.miniMaxBody(this.$model, str, str2, f), VendorTts.JSON)).build();
                VendorTts vendorTts2 = VendorTts.INSTANCE;
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$miniMax$1$synthesize$2.L$0 = vendorTts2;
                vendorTts$miniMax$1$synthesize$2.label = 1;
                objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp, requestBuild, null, vendorTts$miniMax$1$synthesize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vendorTts = vendorTts2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorTts = (VendorTts) vendorTts$miniMax$1$synthesize$2.L$0;
                ResultKt.throwOnFailure(objJsonObject$default);
            }
            return vendorTts.parseMiniMax((JsonObject) objJsonObject$default);
        }
    }

    public final PieceSynthesizer miniMax(String endpoint, String model, String apiKey) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new C18541(endpoint, apiKey, model);
    }

    public final PcmAudio parseMiniMax(JsonObject root) throws ModelError.Auth, ModelError.RateLimited, ModelError.Server, ModelError.BadResponse {
        Intrinsics.checkNotNullParameter(root, "root");
        JsonObject jsonObject = root;
        Long lM9418long = VendorHttp.INSTANCE.m9418long(VendorHttp.INSTANCE.path(jsonObject, "base_resp", "status_code"));
        long jLongValue = lM9418long != null ? lM9418long.longValue() : 0L;
        if (jLongValue != 0) {
            String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, "base_resp", "status_msg"));
            if (strString == null) {
                strString = "";
            }
            if (jLongValue == 1004 || jLongValue == 2049) {
                throw new ModelError.Auth();
            }
            if (jLongValue == 1002 || jLongValue == 1039) {
                throw new ModelError.RateLimited(null);
            }
            throw new ModelError.Server(400, StringsKt.trim((CharSequence) ("minimax " + jLongValue + StringUtils.SPACE + strString)).toString());
        }
        String strString2 = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(jsonObject, McpCategory.DATA, AudioCapabilityKt.AUDIO));
        if (strString2 == null) {
            throw new ModelError.BadResponse("no audio in response", null, 2, null);
        }
        Long lM9418long2 = VendorHttp.INSTANCE.m9418long(VendorHttp.INSTANCE.path(jsonObject, "extra_info", "audio_sample_rate"));
        return pcmOf(VendorHttp.INSTANCE.hexToBytes(strString2), lM9418long2 != null ? (int) lM9418long2.longValue() : 24000);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$elevenLabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18531 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $model;

        C18531(String str, String str2) {
            this.$apiKey = str;
            this.$model = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, final float f, Continuation<? super PcmAudio> continuation) {
            VendorTts$elevenLabs$1$synthesize$1 vendorTts$elevenLabs$1$synthesize$1;
            if (continuation instanceof VendorTts$elevenLabs$1$synthesize$1) {
                vendorTts$elevenLabs$1$synthesize$1 = (VendorTts$elevenLabs$1$synthesize$1) continuation;
                if ((vendorTts$elevenLabs$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$elevenLabs$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$elevenLabs$1$synthesize$1 = new VendorTts$elevenLabs$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$elevenLabs$1$synthesize$1 = new VendorTts$elevenLabs$1$synthesize$1(this, continuation);
            }
            VendorTts$elevenLabs$1$synthesize$1 vendorTts$elevenLabs$1$synthesize$2 = vendorTts$elevenLabs$1$synthesize$1;
            Object objBytes$default = vendorTts$elevenLabs$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$elevenLabs$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objBytes$default);
                String str3 = this.$model;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
                JsonElementBuildersKt.put(jsonObjectBuilder, "model_id", str3);
                JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "voice_settings", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$elevenLabs$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VendorTts.C18531.synthesize$lambda$1$lambda$0(f, (JsonObjectBuilder) obj);
                    }
                });
                Request requestBuild = new Request.Builder().url("https://api.elevenlabs.io/v1/text-to-speech/" + str2 + "?output_format=pcm_24000").header("xi-api-key", this.$apiKey).post(RequestBody.INSTANCE.create(jsonObjectBuilder.build().toString(), VendorTts.JSON)).build();
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$elevenLabs$1$synthesize$2.label = 1;
                objBytes$default = VendorHttp.bytes$default(vendorHttp, requestBuild, null, vendorTts$elevenLabs$1$synthesize$2, 2, null);
                if (objBytes$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBytes$default);
            }
            return new PcmAudio((byte[]) objBytes$default, 24000);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit synthesize$lambda$1$lambda$0(float f, JsonObjectBuilder putJsonObject) {
            Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
            JsonElementBuildersKt.put(putJsonObject, "speed", Float.valueOf(RangesKt.coerceIn(f, 0.7f, 1.2f)));
            return Unit.INSTANCE;
        }
    }

    public final PieceSynthesizer elevenLabs(String model, String apiKey) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new C18531(apiKey, model);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$deepgram$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18521 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;

        C18521(String str) {
            this.$apiKey = str;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) {
            VendorTts$deepgram$1$synthesize$1 vendorTts$deepgram$1$synthesize$1;
            if (continuation instanceof VendorTts$deepgram$1$synthesize$1) {
                vendorTts$deepgram$1$synthesize$1 = (VendorTts$deepgram$1$synthesize$1) continuation;
                if ((vendorTts$deepgram$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$deepgram$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$deepgram$1$synthesize$1 = new VendorTts$deepgram$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$deepgram$1$synthesize$1 = new VendorTts$deepgram$1$synthesize$1(this, continuation);
            }
            VendorTts$deepgram$1$synthesize$1 vendorTts$deepgram$1$synthesize$2 = vendorTts$deepgram$1$synthesize$1;
            Object objBytes$default = vendorTts$deepgram$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$deepgram$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objBytes$default);
                Request.Builder builderHeader = new Request.Builder().url("https://api.deepgram.com/v1/speak?model=" + str2 + "&encoding=linear16&sample_rate=24000&container=none").header("Authorization", "Token " + this.$apiKey);
                RequestBody.Companion companion = RequestBody.INSTANCE;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "text", str);
                Unit unit = Unit.INSTANCE;
                Request requestBuild = builderHeader.post(companion.create(jsonObjectBuilder.build().toString(), VendorTts.JSON)).build();
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$deepgram$1$synthesize$2.label = 1;
                objBytes$default = VendorHttp.bytes$default(vendorHttp, requestBuild, null, vendorTts$deepgram$1$synthesize$2, 2, null);
                if (objBytes$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBytes$default);
            }
            return new PcmAudio((byte[]) objBytes$default, 24000);
        }
    }

    public final PieceSynthesizer deepgram(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new C18521(apiKey);
    }

    public final String azureSsml(String text, String voice, float speed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(StringsKt.split$default((CharSequence) voice, new char[]{Soundex.SILENT_MARKER}, false, 0, 6, (Object) null), 2), "-", null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = "zh-CN";
        }
        int i = (int) ((speed - 1.0f) * 100);
        return "<speak version='1.0' xml:lang='" + strJoinToString$default + "'><voice name='" + voice + "'><prosody rate='" + (i >= 0 ? "+" : "") + i + "%'>" + StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), LearnRunner.MERGE_INTO, "&gt;", false, 4, (Object) null) + "</prosody></voice></speak>";
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$azure$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $region;

        AnonymousClass1(String str, String str2) {
            this.$region = str;
            this.$apiKey = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) {
            VendorTts$azure$1$synthesize$1 vendorTts$azure$1$synthesize$1;
            if (continuation instanceof VendorTts$azure$1$synthesize$1) {
                vendorTts$azure$1$synthesize$1 = (VendorTts$azure$1$synthesize$1) continuation;
                if ((vendorTts$azure$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$azure$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$azure$1$synthesize$1 = new VendorTts$azure$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$azure$1$synthesize$1 = new VendorTts$azure$1$synthesize$1(this, continuation);
            }
            VendorTts$azure$1$synthesize$1 vendorTts$azure$1$synthesize$2 = vendorTts$azure$1$synthesize$1;
            Object objBytes$default = vendorTts$azure$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$azure$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objBytes$default);
                Request requestBuild = new Request.Builder().url("https://" + this.$region + ".tts.speech.microsoft.com/cognitiveservices/v1").header("Ocp-Apim-Subscription-Key", this.$apiKey).header("X-Microsoft-OutputFormat", "raw-24khz-16bit-mono-pcm").header("User-Agent", "mika").post(RequestBody.INSTANCE.create(VendorTts.INSTANCE.azureSsml(str, str2, f), MediaType.INSTANCE.get("application/ssml+xml"))).build();
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$azure$1$synthesize$2.label = 1;
                objBytes$default = VendorHttp.bytes$default(vendorHttp, requestBuild, null, vendorTts$azure$1$synthesize$2, 2, null);
                if (objBytes$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBytes$default);
            }
            return new PcmAudio((byte[]) objBytes$default, 24000);
        }
    }

    public final PieceSynthesizer azure(String region, String apiKey) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return new AnonymousClass1(region, apiKey);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$tencent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18561 implements PieceSynthesizer {
        final /* synthetic */ String $secretId;
        final /* synthetic */ String $secretKey;

        C18561(String str, String str2) {
            this.$secretId = str;
            this.$secretKey = str2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) throws ModelError.Auth, ModelError.RateLimited, ModelError.Server, ModelError.BadResponse {
            VendorTts$tencent$1$synthesize$1 vendorTts$tencent$1$synthesize$1;
            VendorStt vendorStt;
            if (continuation instanceof VendorTts$tencent$1$synthesize$1) {
                vendorTts$tencent$1$synthesize$1 = (VendorTts$tencent$1$synthesize$1) continuation;
                if ((vendorTts$tencent$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$tencent$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$tencent$1$synthesize$1 = new VendorTts$tencent$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$tencent$1$synthesize$1 = new VendorTts$tencent$1$synthesize$1(this, continuation);
            }
            VendorTts$tencent$1$synthesize$1 vendorTts$tencent$1$synthesize$2 = vendorTts$tencent$1$synthesize$1;
            Object obj = vendorTts$tencent$1$synthesize$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$tencent$1$synthesize$2.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strTencentPayload = VendorTts.INSTANCE.tencentPayload(str, str2, f);
                Map mapHeaders = TencentAuth.INSTANCE.headers("tts", "TextToVoice", "2019-08-23", strTencentPayload, this.$secretId, this.$secretKey, (192 & 64) != 0 ? null : "ap-guangzhou", (192 & 128) != 0 ? System.currentTimeMillis() / ((long) 1000) : 0L);
                Request.Builder builderUrl = new Request.Builder().url("https://tts.tencentcloudapi.com");
                for (Map.Entry entry : mapHeaders.entrySet()) {
                    builderUrl.header((String) entry.getKey(), (String) entry.getValue());
                }
                Request requestBuild = builderUrl.post(RequestBody.INSTANCE.create(strTencentPayload, VendorTts.JSON)).build();
                VendorStt vendorStt2 = VendorStt.INSTANCE;
                VendorHttp vendorHttp = VendorHttp.INSTANCE;
                vendorTts$tencent$1$synthesize$2.L$0 = vendorStt2;
                vendorTts$tencent$1$synthesize$2.label = 1;
                Object objJsonObject$default = VendorHttp.jsonObject$default(vendorHttp, requestBuild, null, vendorTts$tencent$1$synthesize$2, 2, null);
                if (objJsonObject$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objJsonObject$default;
                vendorStt = vendorStt2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vendorStt = (VendorStt) vendorTts$tencent$1$synthesize$2.L$0;
                ResultKt.throwOnFailure(obj);
            }
            String strString = VendorHttp.INSTANCE.string(VendorHttp.INSTANCE.path(vendorStt.parseTencent((JsonObject) obj), "Audio"));
            if (strString == null) {
                throw new ModelError.BadResponse("no audio in response", null, 2, null);
            }
            byte[] bArrDecode = Base64.getDecoder().decode(strString);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return new PcmAudio(bArrDecode, 16000);
        }
    }

    public final PieceSynthesizer tencent(String secretId, String secretKey) {
        Intrinsics.checkNotNullParameter(secretId, "secretId");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        return new C18561(secretId, secretKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunFrame$lambda$22$lambda$19(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "app_id", str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunFrame$lambda$22$lambda$20(String str, float f, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "aue", "raw");
        JsonElementBuildersKt.put(putJsonObject, "auf", "audio/L16;rate=16000");
        JsonElementBuildersKt.put(putJsonObject, "vcn", str);
        JsonElementBuildersKt.put(putJsonObject, "speed", Integer.valueOf(RangesKt.coerceIn((int) (f * 50), 0, 100)));
        JsonElementBuildersKt.put(putJsonObject, "tte", "UTF8");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xfyunFrame$lambda$22$lambda$21(String str, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, NotificationCompat.CATEGORY_STATUS, (Number) 2);
        Base64.Encoder encoder = Base64.getEncoder();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        JsonElementBuildersKt.put(putJsonObject, "text", encoder.encodeToString(bytes));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$xfyun$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VendorTts.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18581 implements PieceSynthesizer {
        final /* synthetic */ String $apiKey;
        final /* synthetic */ String $apiSecret;
        final /* synthetic */ String $appId;

        C18581(String str, String str2, String str3) {
            this.$apiKey = str;
            this.$apiSecret = str2;
            this.$appId = str3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        @Override // com.wangzan101.mika.voice.vendors.PieceSynthesizer
        public final Object synthesize(String str, String str2, float f, Continuation<? super PcmAudio> continuation) throws Throwable {
            VendorTts$xfyun$1$synthesize$1 vendorTts$xfyun$1$synthesize$1;
            String str3;
            String str4;
            float f2;
            VendorHttp.Socket socket;
            VendorHttp.Socket socket2;
            ByteArrayOutputStream byteArrayOutputStream;
            if (continuation instanceof VendorTts$xfyun$1$synthesize$1) {
                vendorTts$xfyun$1$synthesize$1 = (VendorTts$xfyun$1$synthesize$1) continuation;
                if ((vendorTts$xfyun$1$synthesize$1.label & Integer.MIN_VALUE) != 0) {
                    vendorTts$xfyun$1$synthesize$1.label -= Integer.MIN_VALUE;
                } else {
                    vendorTts$xfyun$1$synthesize$1 = new VendorTts$xfyun$1$synthesize$1(this, continuation);
                }
            } else {
                vendorTts$xfyun$1$synthesize$1 = new VendorTts$xfyun$1$synthesize$1(this, continuation);
            }
            Object objOpenSocket$default = vendorTts$xfyun$1$synthesize$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = vendorTts$xfyun$1$synthesize$1.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objOpenSocket$default);
                    VendorHttp vendorHttp = VendorHttp.INSTANCE;
                    String strUrl$default = XfyunAuth.url$default(XfyunAuth.INSTANCE, "tts-api.xfyun.cn", "/v2/tts", this.$apiKey, this.$apiSecret, 0L, 16, null);
                    str3 = str;
                    vendorTts$xfyun$1$synthesize$1.L$0 = str3;
                    vendorTts$xfyun$1$synthesize$1.L$1 = str2;
                    vendorTts$xfyun$1$synthesize$1.F$0 = f;
                    vendorTts$xfyun$1$synthesize$1.label = 1;
                    objOpenSocket$default = VendorHttp.openSocket$default(vendorHttp, strUrl$default, null, 0L, vendorTts$xfyun$1$synthesize$1, 6, null);
                    if (objOpenSocket$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str2;
                    f2 = f;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        byteArrayOutputStream = (ByteArrayOutputStream) vendorTts$xfyun$1$synthesize$1.L$1;
                        socket2 = (VendorHttp.Socket) vendorTts$xfyun$1$synthesize$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objOpenSocket$default);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                            PcmAudio pcmAudio = new PcmAudio(byteArray, 16000);
                            socket2.getWs().close(1000, null);
                            return pcmAudio;
                        } catch (Throwable th) {
                            th = th;
                            socket2.getWs().close(1000, null);
                            throw th;
                        }
                    }
                    f2 = vendorTts$xfyun$1$synthesize$1.F$0;
                    str4 = (String) vendorTts$xfyun$1$synthesize$1.L$1;
                    String str5 = (String) vendorTts$xfyun$1$synthesize$1.L$0;
                    ResultKt.throwOnFailure(objOpenSocket$default);
                    str3 = str5;
                }
                socket.getWs().send(VendorTts.INSTANCE.xfyunFrame(this.$appId, str3, str4, f2));
                byteArrayOutputStream = new ByteArrayOutputStream();
                C03171 c03171 = new C03171(socket, byteArrayOutputStream, null);
                vendorTts$xfyun$1$synthesize$1.L$0 = socket;
                vendorTts$xfyun$1$synthesize$1.L$1 = byteArrayOutputStream;
                vendorTts$xfyun$1$synthesize$1.label = 2;
                if (TimeoutKt.withTimeout(30000L, c03171, vendorTts$xfyun$1$synthesize$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                socket2 = socket;
                byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray2, "toByteArray(...)");
                PcmAudio pcmAudio2 = new PcmAudio(byteArray2, 16000);
                socket2.getWs().close(1000, null);
                return pcmAudio2;
            } catch (Throwable th2) {
                th = th2;
                socket2 = socket;
                socket2.getWs().close(1000, null);
                throw th;
            }
            socket = (VendorHttp.Socket) objOpenSocket$default;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.voice.vendors.VendorTts$xfyun$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: VendorTts.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.voice.vendors.VendorTts$xfyun$1$1", f = "VendorTts.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
        static final class C03171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ByteArrayOutputStream $out;
            final /* synthetic */ VendorHttp.Socket $socket;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03171(VendorHttp.Socket socket, ByteArrayOutputStream byteArrayOutputStream, Continuation<? super C03171> continuation) {
                super(2, continuation);
                this.$socket = socket;
                this.$out = byteArrayOutputStream;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03171(this.$socket, this.$out, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0036 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x003f  */
            /* JADX WARN: Code duplicated, block: B:16:0x006b  */
            /* JADX WARN: Code duplicated, block: B:17:0x0070  */
            /* JADX WARN: Code duplicated, block: B:20:0x0075  */
            /* JADX WARN: Code duplicated, block: B:22:0x008b  */
            /* JADX WARN: Code duplicated, block: B:25:0x0095  */
            /* JADX WARN: Code duplicated, block: B:27:0x0098  */
            /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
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
                    Method dump skipped, instruction units count: 208
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.voice.vendors.VendorTts.C18581.C03171.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }
    }

    public final PieceSynthesizer xfyun(String appId, String apiKey, String apiSecret) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(apiSecret, "apiSecret");
        return new C18581(apiKey, apiSecret, appId);
    }

    public final String volcBody(final String text, final String voice, final float speed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "user", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.volcBody$lambda$9$lambda$6((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "req_params", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.volcBody$lambda$9$lambda$8(text, voice, speed, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public final String qwenBody(String model, final String text, final String voice) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, model);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "input", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.qwenBody$lambda$13$lambda$12(text, voice, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }

    public final String miniMaxBody(String model, String text, final String voice, final float speed) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, model);
        JsonElementBuildersKt.put(jsonObjectBuilder, "text", text);
        JsonElementBuildersKt.put(jsonObjectBuilder, "stream", (Boolean) false);
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "voice_setting", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.miniMaxBody$lambda$16$lambda$14(voice, speed, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "audio_setting", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.miniMaxBody$lambda$16$lambda$15((JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.put(jsonObjectBuilder, "output_format", "hex");
        return jsonObjectBuilder.build().toString();
    }

    public final String tencentPayload(String text, String voice, float speed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "Text", text);
        JsonElementBuildersKt.put(jsonObjectBuilder, "SessionId", UUID.randomUUID().toString());
        Long longOrNull = StringsKt.toLongOrNull(voice);
        JsonElementBuildersKt.put(jsonObjectBuilder, "VoiceType", Long.valueOf(longOrNull != null ? longOrNull.longValue() : 101001L));
        JsonElementBuildersKt.put(jsonObjectBuilder, "Codec", "pcm");
        JsonElementBuildersKt.put(jsonObjectBuilder, "SampleRate", (Number) 16000);
        JsonElementBuildersKt.put(jsonObjectBuilder, "Speed", Float.valueOf(RangesKt.coerceIn((speed - 1.0f) * 2.0f, -2.0f, 6.0f)));
        return jsonObjectBuilder.build().toString();
    }

    public final String xfyunFrame(final String appId, final String text, final String voice, final float speed) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(voice, "voice");
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "common", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.xfyunFrame$lambda$22$lambda$19(appId, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, "business", new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.xfyunFrame$lambda$22$lambda$20(voice, speed, (JsonObjectBuilder) obj);
            }
        });
        JsonElementBuildersKt.putJsonObject(jsonObjectBuilder, McpCategory.DATA, new Function1() { // from class: com.wangzan101.mika.voice.vendors.VendorTts$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VendorTts.xfyunFrame$lambda$22$lambda$21(text, (JsonObjectBuilder) obj);
            }
        });
        return jsonObjectBuilder.build().toString();
    }
}
