package com.wangzan101.mika.core.model;

import androidx.core.view.MotionEventCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.core.model.usage.ModelHttpAttempts;
import com.wangzan101.mika.core.run.trace.TraceCall;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: OpenAiImagesModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u00032\u0006\u0010!\u001a\u00020\"H\u0002J\u0016\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010%J \u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0003H\u0082@¢\u0006\u0002\u0010*J\u0014\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiImagesModel;", "Lcom/wangzan101/mika/core/model/ImageModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/ImageCapabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/ImageCapabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/ImageCapabilities;", "name", "getName", "()Ljava/lang/String;", "root", "json", "Lkotlinx/serialization/json/Json;", "generate", "Lcom/wangzan101/mika/core/model/ImageResponse;", "request", "Lcom/wangzan101/mika/core/model/ImageRequest;", "(Lcom/wangzan101/mika/core/model/ImageRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkRequest", "", "generationRequest", "Lokhttp3/Request;", "editRequest", "openAiSize", "aspect", "Lcom/wangzan101/mika/core/model/ImageAspect;", "parse", "body", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadImage", "Lcom/wangzan101/mika/core/model/GeneratedImage;", ImagesContract.URL, "revisedPrompt", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "usageOf", "Lcom/wangzan101/mika/core/model/Usage;", "el", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAiImagesModel implements ImageModel {
    private final String apiKey;
    private final ImageCapabilities capabilities;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final Json json;
    private final String model;
    private final String root;

    /* JADX INFO: compiled from: OpenAiImagesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageAspect.values().length];
            try {
                iArr[ImageAspect.Square.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageAspect.Portrait.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageAspect.Landscape.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageAspect.Tall.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageAspect.Wide.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiImagesModel$downloadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiImagesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiImagesModel", f = "OpenAiImagesModel.kt", i = {0}, l = {136}, m = "downloadImage", n = {"req"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiImagesModel.this.downloadImage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiImagesModel$generate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiImagesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiImagesModel", f = "OpenAiImagesModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_15, MotionEventCompat.AXIS_GENERIC_16, 51}, m = "generate", n = {}, s = {})
    static final class C13891 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13891(Continuation<? super C13891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiImagesModel.this.generate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiImagesModel$parse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiImagesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiImagesModel", f = "OpenAiImagesModel.kt", i = {0, 0}, l = {122}, m = "parse", n = {"rootJson", "destination$iv$iv"}, s = {"L$0", "L$1"})
    static final class C13901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C13901(Continuation<? super C13901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiImagesModel.this.parse(null, this);
        }
    }

    public OpenAiImagesModel(String baseUrl, String str, String model, ImageCapabilities capabilities, OkHttpClient http, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.apiKey = str;
        this.model = model;
        this.capabilities = capabilities;
        this.http = http;
        this.headers = headers;
        this.root = StringsKt.trimEnd(baseUrl, IOUtils.DIR_SEPARATOR_UNIX);
        this.json = JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.model.OpenAiImagesModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OpenAiImagesModel.json$lambda$0((JsonBuilder) obj);
            }
        }, 1, null);
    }

    @Override // com.wangzan101.mika.core.model.ImageModel
    public ImageCapabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ OpenAiImagesModel(String str, String str2, String str3, ImageCapabilities imageCapabilities, OkHttpClient okHttpClient, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, imageCapabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    @Override // com.wangzan101.mika.core.model.ImageModel
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getModel() {
        return this.model;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.model.ImageModel
    public Object generate(ImageRequest imageRequest, Continuation<? super ImageResponse> continuation) throws ModelError, ImageError.BadImage, ImageError.Unsupported {
        C13891 c13891;
        Request requestEditRequest;
        RawResponse rawResponse;
        int status;
        if (continuation instanceof C13891) {
            c13891 = (C13891) continuation;
            if ((c13891.label & Integer.MIN_VALUE) != 0) {
                c13891.label -= Integer.MIN_VALUE;
            } else {
                c13891 = new C13891(continuation);
            }
        } else {
            c13891 = new C13891(continuation);
        }
        Object objGenerationRequest = c13891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13891.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objGenerationRequest);
            } else if (i == 2) {
                ResultKt.throwOnFailure(objGenerationRequest);
                rawResponse = (RawResponse) objGenerationRequest;
                status = rawResponse.getStatus();
                if (200 <= status || status >= 300) {
                    throw ModelHttp.INSTANCE.openAiError(rawResponse.getStatus(), rawResponse.getRetryAfter(), rawResponse.getBody(), this.model);
                }
                String body = rawResponse.getBody();
                c13891.label = 3;
                objGenerationRequest = parse(body, c13891);
                if (objGenerationRequest == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objGenerationRequest);
            }
            return objGenerationRequest;
        }
        ResultKt.throwOnFailure(objGenerationRequest);
        checkRequest(imageRequest);
        if (imageRequest.getReferences().isEmpty()) {
            c13891.label = 1;
            objGenerationRequest = generationRequest(imageRequest, c13891);
            if (objGenerationRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            requestEditRequest = editRequest(imageRequest);
        }
        HttpSupport httpSupport = HttpSupport.INSTANCE;
        OkHttpClient okHttpClient = this.http;
        c13891.label = 2;
        objGenerationRequest = httpSupport.execute(okHttpClient, requestEditRequest, c13891);
        if (objGenerationRequest == coroutine_suspended) {
            return coroutine_suspended;
        }
        rawResponse = (RawResponse) objGenerationRequest;
        status = rawResponse.getStatus();
        if (200 <= status) {
        }
        throw ModelHttp.INSTANCE.openAiError(rawResponse.getStatus(), rawResponse.getRetryAfter(), rawResponse.getBody(), this.model);
        requestEditRequest = (Request) objGenerationRequest;
        HttpSupport httpSupport2 = HttpSupport.INSTANCE;
        OkHttpClient okHttpClient2 = this.http;
        c13891.label = 2;
        objGenerationRequest = httpSupport2.execute(okHttpClient2, requestEditRequest, c13891);
        if (objGenerationRequest == coroutine_suspended) {
            return coroutine_suspended;
        }
        rawResponse = (RawResponse) objGenerationRequest;
        status = rawResponse.getStatus();
        if (200 <= status) {
        }
        throw ModelHttp.INSTANCE.openAiError(rawResponse.getStatus(), rawResponse.getRetryAfter(), rawResponse.getBody(), this.model);
    }

    private final void checkRequest(ImageRequest request) throws ImageError.Unsupported {
        if (StringsKt.isBlank(request.getPrompt())) {
            throw new ImageError.Unsupported("prompt is empty");
        }
        int maxCount = getCapabilities().getMaxCount();
        int count = request.getCount();
        if (1 > count || count > maxCount) {
            throw new ImageError.Unsupported("count must be 1-" + getCapabilities().getMaxCount());
        }
        if (!getCapabilities().getAspects().contains(request.getAspect())) {
            throw new ImageError.Unsupported("aspect " + request.getAspect().getWire() + " is not supported by this model");
        }
        if (request.getReferences().size() > getCapabilities().getMaxReferences()) {
            throw new ImageError.Unsupported("at most " + getCapabilities().getMaxReferences() + " reference image(s)");
        }
        if (!request.getReferences().isEmpty() && !getCapabilities().getSupportsEdit()) {
            throw new ImageError.Unsupported("this model cannot edit from reference images");
        }
    }

    private final Request editRequest(ImageRequest request) throws ModelError.IllegalHeader {
        MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart(ProviderStore.USE_MODEL, this.model).addFormDataPart(PageDialog.PROMPT, request.getPrompt()).addFormDataPart("n", String.valueOf(request.getCount()));
        String strOpenAiSize = openAiSize(request.getAspect());
        if (strOpenAiSize != null) {
            builderAddFormDataPart.addFormDataPart("size", strOpenAiSize);
        }
        String str = request.getReferences().size() == 1 ? "image" : "image[]";
        int i = 0;
        for (Object obj : request.getReferences()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ImageReference imageReference = (ImageReference) obj;
            MediaType mediaType = MediaType.INSTANCE.parse(imageReference.getMime());
            if (mediaType == null) {
                mediaType = MediaType.INSTANCE.parse("image/png");
            }
            builderAddFormDataPart.addFormDataPart(str, "reference-" + i2 + "." + ImageModelKt.extensionOf(imageReference.getMime()), RequestBody.Companion.create$default(RequestBody.INSTANCE, imageReference.getBytes(), mediaType, 0, 0, 6, (Object) null));
            i = i2;
        }
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(this.root + "/images/edits"), this.headers);
        String str2 = this.apiKey;
        if (str2 != null && str2.length() != 0) {
            builderWithHeaders.header("Authorization", "Bearer " + this.apiKey);
        }
        return builderWithHeaders.post(builderAddFormDataPart.build()).build();
    }

    private final String openAiSize(ImageAspect aspect) {
        int i = WhenMappings.$EnumSwitchMapping$0[aspect.ordinal()];
        if (i == 1) {
            return "1024x1024";
        }
        if (i == 2) {
            return "1024x1536";
        }
        if (i == 3) {
            return "1536x1024";
        }
        if (i == 4 || i == 5) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00cb -> B:60:0x00ef). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00e8 -> B:58:0x00eb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:46:0x00c4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object parse(java.lang.String r11, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.model.ImageResponse> r12) throws com.wangzan101.mika.core.model.ModelError, com.wangzan101.mika.core.model.ImageError.BadImage {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.OpenAiImagesModel.parse(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object downloadImage(String str, String str2, Continuation<? super GeneratedImage> continuation) throws ModelError, ImageError.BadImage {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objWithContext);
                HttpUrl httpUrl = HttpUrl.INSTANCE.parse(str);
                if (httpUrl == null) {
                    throw new ImageError.BadImage("image url is not http(s)");
                }
                if (!Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(httpUrl.scheme(), ProxyConfig.MATCH_HTTPS)) {
                    throw new ImageError.BadImage("image url is not http(s)");
                }
                Request requestBuild = new Request.Builder().url(httpUrl).get().build();
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(requestBuild, str2, null);
                anonymousClass1.L$0 = requestBuild;
                anonymousClass1.label = 1;
                objWithContext = BuildersKt.withContext(io2, anonymousClass2, anonymousClass1);
                str = requestBuild;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Request request = (Request) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str = request;
            }
            return (GeneratedImage) objWithContext;
        } catch (IOException e) {
            throw HttpSupport.INSTANCE.networkError(this.http, str, e);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiImagesModel$downloadImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiImagesModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/GeneratedImage;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiImagesModel$downloadImage$2", f = "OpenAiImagesModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GeneratedImage>, Object> {
        final /* synthetic */ Request $req;
        final /* synthetic */ String $revisedPrompt;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Request request, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$req = request;
            this.$revisedPrompt = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OpenAiImagesModel.this.new AnonymousClass2(this.$req, this.$revisedPrompt, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GeneratedImage> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Response responseExecute = OpenAiImagesModel.this.http.newCall(this.$req).execute();
                String str = this.$revisedPrompt;
                try {
                    Response response = responseExecute;
                    if (!response.isSuccessful()) {
                        throw new ModelError.Server(response.code(), null, 2, null);
                    }
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null) {
                        throw new ImageError.BadImage("empty image response");
                    }
                    long contentLength = responseBodyBody.getContentLength();
                    if (contentLength > 20971520) {
                        throw new ImageError.TooLarge(contentLength);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    InputStream inputStreamByteStream = responseBodyBody.byteStream();
                    try {
                        InputStream inputStream = inputStreamByteStream;
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            JobKt.ensureActive(get$context());
                            int i = inputStream.read(bArr);
                            if (i < 0) {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(inputStreamByteStream, null);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                                GeneratedImage generatedImageDecodeImage = ImageModelKt.decodeImage(byteArray, str);
                                CloseableKt.closeFinally(responseExecute, null);
                                return generatedImageDecodeImage;
                            }
                            j += (long) i;
                            if (j > 20971520) {
                                throw new ImageError.TooLarge(j);
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStreamByteStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(responseExecute, th3);
                        throw th4;
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private static final Integer usageOf$n(JsonObject jsonObject, String... strArr) {
        Integer intOrNull;
        int length = strArr.length;
        int i = 0;
        while (true) {
            intOrNull = null;
            if (i >= length) {
                break;
            }
            Object obj = jsonObject.get((Object) strArr[i]);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            intOrNull = jsonPrimitive != null ? JsonElementKt.getIntOrNull(jsonPrimitive) : null;
            if (intOrNull != null) {
                break;
            }
            i++;
        }
        return intOrNull;
    }

    private final Usage usageOf(JsonObject el) {
        Integer intOrNull;
        if (el == null) {
            return null;
        }
        int iIntValue = 0;
        Integer numUsageOf$n = usageOf$n(el, "input_tokens", "prompt_tokens");
        if (numUsageOf$n == null) {
            return null;
        }
        int iIntValue2 = numUsageOf$n.intValue();
        Integer numUsageOf$n2 = usageOf$n(el, "output_tokens", "completion_tokens");
        if (numUsageOf$n2 == null) {
            return null;
        }
        int iIntValue3 = numUsageOf$n2.intValue();
        Object obj = el.get("input_tokens_details");
        JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "cached_tokens") : null;
        JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
        if (jsonPrimitive != null && (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new Usage(iIntValue2, iIntValue3, iIntValue, 0, false, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generationRequest(ImageRequest imageRequest, Continuation<? super Request> continuation) throws ModelError.IllegalHeader {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
        JsonElementBuildersKt.put(jsonObjectBuilder, PageDialog.PROMPT, imageRequest.getPrompt());
        JsonElementBuildersKt.put(jsonObjectBuilder, "n", Boxing.boxInt(imageRequest.getCount()));
        String strOpenAiSize = openAiSize(imageRequest.getAspect());
        if (strOpenAiSize != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "size", strOpenAiSize);
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(this.root + "/images/generations"), this.headers);
        String str = this.apiKey;
        if (str != null && str.length() != 0) {
            builderWithHeaders.header("Authorization", "Bearer " + this.apiKey);
        }
        InferenceProtocol inferenceProtocol = InferenceProtocol.Chat;
        CoroutineContext coroutineContext = continuation.get$context();
        if (coroutineContext.get(TraceCall.INSTANCE) != null || coroutineContext.get(ModelHttpAttempts.INSTANCE) != null) {
            builderWithHeaders.tag(InferenceRequest.class, new InferenceRequest(inferenceProtocol, jsonObjectBuild, inferenceProtocol.getProvider()));
        }
        return builderWithHeaders.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), MediaType.INSTANCE.get("application/json"))).build();
    }
}
