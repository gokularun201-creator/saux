package com.wangzan101.mika.core.model;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ContextKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Http2Stream;
import okio.BufferedSource;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: OpenAiSpeechModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0001;BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001f\u001a\u00020\u0018*\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002J@\u0010\"\u001a\u0002H#\"\u0004\b\u0000\u0010#2\u0006\u0010$\u001a\u00020%2\"\u0010&\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u0002H#0(\u0012\u0006\u0012\u0004\u0018\u00010)0'H\u0082@¢\u0006\u0002\u0010*J\"\u0010+\u001a\u00020%2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020-H\u0002J6\u0010.\u001a\u00020-*\u00020 2\"\u0010/\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000(\u0012\u0006\u0012\u0004\u0018\u00010)0'H\u0082@¢\u0006\u0002\u00101JF\u00102\u001a\u000200*\u00020 2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\"\u0010/\u001a\u001e\b\u0001\u0012\u0004\u0012\u000206\u0012\n\u0012\b\u0012\u0004\u0012\u0002000(\u0012\u0006\u0012\u0004\u0018\u00010)0'H\u0082@¢\u0006\u0002\u00107J\u0018\u00108\u001a\u00020-2\u0006\u00109\u001a\u0002042\u0006\u0010:\u001a\u00020\u0003H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiSpeechModel;", "Lcom/wangzan101/mika/core/model/StreamingTtsModel;", "baseUrl", "", VoiceVendors.F_API_KEY, ProviderStore.USE_MODEL, "capabilities", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/model/TtsCapabilities;Lokhttp3/OkHttpClient;Ljava/util/Map;)V", "getCapabilities", "()Lcom/wangzan101/mika/core/model/TtsCapabilities;", "name", "getName", "()Ljava/lang/String;", "endpoint", "Lokhttp3/HttpUrl;", "json", "Lokhttp3/MediaType;", "synthesize", "Lcom/wangzan101/mika/core/model/TtsResponse;", "request", "Lcom/wangzan101/mika/core/model/TtsRequest;", "(Lcom/wangzan101/mika/core/model/TtsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamAudio", "Lkotlinx/coroutines/flow/Flow;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;", "readBufferedAudio", "Lokhttp3/Response;", "format", "executeCancellable", ExifInterface.GPS_DIRECTION_TRUE, "req", "Lokhttp3/Request;", "read", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lokhttp3/Request;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speechRequest", "streaming", "", "readPlayback", "emit", "", "(Lokhttp3/Response;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readPcm", "sampleRate", "", "channels", "Lcom/wangzan101/mika/core/model/TtsAudioPart$Pcm;", "(Lokhttp3/Response;IILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streamRejected", NotificationCompat.CATEGORY_STATUS, "body", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenAiSpeechModel implements StreamingTtsModel {
    private final String apiKey;
    private final TtsCapabilities capabilities;
    private final HttpUrl endpoint;
    private final Map<String, String> headers;
    private final OkHttpClient http;
    private final MediaType json;
    private final String model;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> BUFFERED_AUDIO_TYPES = SetsKt.setOf((Object[]) new String[]{"audio/wav", "audio/x-wav", "audio/mpeg", "audio/mp3", "audio/ogg", "audio/opus", "audio/aac", "audio/flac"});
    private static final List<String> STREAMING_DENIALS = CollectionsKt.listOf((Object[]) new String[]{"not supported", "does not support", "unsupported", "not available", "unavailable"});
    private static final Regex PLAYBACK_FORMAT_PARAM = new Regex("\"param\"\\s*:\\s*\"(?:stream_format|response_format)\"");
    private static final Regex PCM_WORD = new Regex("\\bpcm\\b");

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$readPcm$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel", f = "OpenAiSpeechModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {177}, m = "readPcm", n = {"emit", TaskService.EXTRA_SOURCE, "buffer", "sampleRate", "channels", "frameSize", "total", "available", "aligned"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "J$0", "I$3", "I$4"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiSpeechModel.this.readPcm(null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$readPlayback$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel", f = "OpenAiSpeechModel.kt", i = {}, l = {137, 150}, m = "readPlayback", n = {}, s = {})
    static final class C13911 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13911(Continuation<? super C13911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OpenAiSpeechModel.this.readPlayback(null, null, this);
        }
    }

    public OpenAiSpeechModel(String baseUrl, String str, String model, TtsCapabilities capabilities, OkHttpClient http, Map<String, String> headers) {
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
        this.endpoint = INSTANCE.endpointOf(baseUrl);
        this.json = MediaType.INSTANCE.get("application/json");
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public TtsCapabilities getCapabilities() {
        return this.capabilities;
    }

    public /* synthetic */ OpenAiSpeechModel(String str, String str2, String str3, TtsCapabilities ttsCapabilities, OkHttpClient okHttpClient, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, ttsCapabilities, okHttpClient, (i & 32) != 0 ? MapsKt.emptyMap() : map);
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    /* JADX INFO: renamed from: getName, reason: from getter */
    public String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$synthesize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/TtsResponse;", "response", "Lokhttp3/Response;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$synthesize$2", f = "OpenAiSpeechModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13932 extends SuspendLambda implements Function2<Response, Continuation<? super TtsResponse>, Object> {
        final /* synthetic */ String $format;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13932(String str, Continuation<? super C13932> continuation) {
            super(2, continuation);
            this.$format = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13932 c13932 = OpenAiSpeechModel.this.new C13932(this.$format, continuation);
            c13932.L$0 = obj;
            return c13932;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Response response, Continuation<? super TtsResponse> continuation) {
            return ((C13932) create(response, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ModelError {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Response response = (Response) this.L$0;
            if (response.isSuccessful()) {
                return OpenAiSpeechModel.this.readBufferedAudio(response, this.$format);
            }
            ModelHttp modelHttp = ModelHttp.INSTANCE;
            int iCode = response.code();
            String strHeader$default = Response.header$default(response, "retry-after", null, 2, null);
            ResponseBody responseBodyBody = response.body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null) {
                strString = "";
            }
            throw modelHttp.openAiError(iCode, strHeader$default, strString, OpenAiSpeechModel.this.model);
        }
    }

    @Override // com.wangzan101.mika.core.model.TtsModel
    public Object synthesize(TtsRequest ttsRequest, Continuation<? super TtsResponse> continuation) {
        String lowerCase = ttsRequest.getFormat().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return executeCancellable(speechRequest$default(this, ttsRequest, lowerCase, false, 4, null), new C13932(lowerCase, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$streamAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/wangzan101/mika/core/model/TtsAudioPart;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$streamAudio$1", f = "OpenAiSpeechModel.kt", i = {0}, l = {51, CapsuleController.PILL_DP, CapsuleController.PILL_DP}, m = "invokeSuspend", n = {"$this$channelFlow"}, s = {"L$0"})
    static final class C13921 extends SuspendLambda implements Function2<ProducerScope<? super TtsAudioPart>, Continuation<? super Unit>, Object> {
        final /* synthetic */ TtsRequest $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13921(TtsRequest ttsRequest, Continuation<? super C13921> continuation) {
            super(2, continuation);
            this.$request = ttsRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13921 c13921 = OpenAiSpeechModel.this.new C13921(this.$request, continuation);
            c13921.L$0 = obj;
            return c13921;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super TtsAudioPart> producerScope, Continuation<? super Unit> continuation) {
            return ((C13921) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x00af A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope = (ProducerScope) this.L$0;
                if (OpenAiSpeechModel.this.getCapabilities().getFormats().contains("pcm") && (this.$request.getSpeed() == null || Intrinsics.areEqual(this.$request.getSpeed(), 1.0f))) {
                    OpenAiSpeechModel openAiSpeechModel = OpenAiSpeechModel.this;
                    this.L$0 = producerScope;
                    this.label = 1;
                    obj = openAiSpeechModel.executeCancellable(openAiSpeechModel.speechRequest(this.$request, "pcm", true), new OpenAiSpeechModel$streamAudio$1$emittedAudio$1(OpenAiSpeechModel.this, producerScope, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.L$0 = producerScope;
                this.label = 2;
                obj = OpenAiSpeechModel.this.synthesize(this.$request, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 3;
                if (producerScope.send(new TtsAudioPart.Complete((TtsResponse) obj), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
                if (producerScope.send(new TtsAudioPart.Complete((TtsResponse) obj), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            this.L$0 = producerScope;
            this.label = 2;
            obj = OpenAiSpeechModel.this.synthesize(this.$request, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.L$0 = null;
            this.label = 3;
            if (producerScope.send(new TtsAudioPart.Complete((TtsResponse) obj), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.wangzan101.mika.core.model.StreamingTtsModel
    public Flow<TtsAudioPart> streamAudio(TtsRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return FlowKt__ContextKt.buffer$default(FlowKt.channelFlow(new C13921(request, null)), 0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TtsResponse readBufferedAudio(Response response, String str) throws TtsError.TooLarge, IOException, TtsError.BadAudio {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new TtsError.BadAudio("empty response");
        }
        long contentLength = responseBodyBody.getContentLength();
        if (contentLength > 20971520) {
            throw new TtsError.TooLarge(contentLength);
        }
        BufferedSource source = responseBodyBody.getSource();
        if (source.request(20971521L)) {
            throw new TtsError.TooLarge(source.getBuffer().size());
        }
        byte[] byteArray = source.readByteArray();
        if (Intrinsics.areEqual(str, "pcm")) {
            return new TtsResponse(TtsModelKt.wrapPcm16Wav$default(byteArray, 24000, 0, 4, null), "audio/wav", 24000, null, 8, null);
        }
        String strAudioMimeOrBad = TtsModelKt.audioMimeOrBad(byteArray, Response.header$default(response, "Content-Type", null, 2, null));
        if (Intrinsics.areEqual(strAudioMimeOrBad, "audio/wav")) {
            TtsModelKt.finalizeStreamingWavHeader(byteArray);
        }
        return new TtsResponse(byteArray, strAudioMimeOrBad, null, null, 12, null);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiSpeechModel$executeCancellable$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$executeCancellable$2", f = "OpenAiSpeechModel.kt", i = {0, 0}, l = {86}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_CALL, "reader"}, s = {"L$0", "L$1"})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<Response, Continuation<? super T>, Object> $read;
        final /* synthetic */ Request $req;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Request request, Function2<? super Response, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$req = request;
            this.$read = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = OpenAiSpeechModel.this.new AnonymousClass2(this.$req, this.$read, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x006e  */
        /* JADX WARN: Code duplicated, block: B:25:0x007d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Deferred deferred;
            Throwable th;
            Call call;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deferred = (Deferred) this.L$1;
                call = (Call) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (!deferred.isCompleted()) {
                        call.cancel();
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    if (!deferred.isCompleted()) {
                        call.cancel();
                    }
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Call callNewCall = OpenAiSpeechModel.this.http.newCall(this.$req);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new OpenAiSpeechModel$executeCancellable$2$reader$1(callNewCall, OpenAiSpeechModel.this, this.$req, this.$read, null), 2, null);
            try {
                this.L$0 = callNewCall;
                this.L$1 = deferredAsync$default;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred = deferredAsync$default;
                obj = objAwait;
                call = callNewCall;
                if (!deferred.isCompleted()) {
                    call.cancel();
                }
                return obj;
            } catch (Throwable th3) {
                deferred = deferredAsync$default;
                th = th3;
                call = callNewCall;
                if (!deferred.isCompleted()) {
                    call.cancel();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object executeCancellable(Request request, Function2<? super Response, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(request, function2, null), continuation);
    }

    static /* synthetic */ Request speechRequest$default(OpenAiSpeechModel openAiSpeechModel, TtsRequest ttsRequest, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return openAiSpeechModel.speechRequest(ttsRequest, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request speechRequest(TtsRequest request, String format, boolean streaming) throws ModelError.IllegalHeader, TtsError.Unsupported {
        String string;
        String string2 = StringsKt.trim((CharSequence) request.getText()).toString();
        if (string2.length() == 0) {
            throw new TtsError.Unsupported("text is empty");
        }
        if (string2.length() > getCapabilities().getMaxChars()) {
            throw new TtsError.Unsupported("text is longer than " + getCapabilities().getMaxChars() + " characters");
        }
        if (!getCapabilities().getFormats().contains(format)) {
            throw new TtsError.Unsupported("format " + format + " is not supported");
        }
        HttpUrl httpUrl = this.endpoint;
        if (httpUrl == null) {
            throw new TtsError.Unsupported("invalid base URL");
        }
        String voice = request.getVoice();
        if (voice == null || (string = StringsKt.trim((CharSequence) voice).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (httpUrl.getIsHttps() && Intrinsics.areEqual(httpUrl.host(), "api.openai.com") && httpUrl.port() == 443 && (string == null || Intrinsics.areEqual(string, "default"))) {
            string = "alloy";
        } else if (string == null) {
            Set<String> voices = getCapabilities().getVoices();
            String str = voices != null ? (String) CollectionsKt.firstOrNull(voices) : null;
            if (str == null) {
                throw new TtsError.Unsupported("voice is required");
            }
            string = str;
        }
        Set<String> voices2 = getCapabilities().getVoices();
        if (voices2 != null && !voices2.contains(string)) {
            throw new TtsError.Unsupported("voice " + string + " is not supported");
        }
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, this.model);
        JsonElementBuildersKt.put(jsonObjectBuilder, "input", string2);
        JsonElementBuildersKt.put(jsonObjectBuilder, "voice", string);
        JsonElementBuildersKt.put(jsonObjectBuilder, "response_format", format);
        if (streaming) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "stream_format", AudioCapabilityKt.AUDIO);
        }
        Float speed = request.getSpeed();
        if (speed != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "speed", Float.valueOf(speed.floatValue()));
        }
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Request.Builder builderWithHeaders = ClientHeadersKt.withHeaders(new Request.Builder().url(httpUrl), this.headers);
        String str2 = this.apiKey;
        if (str2 != null && str2.length() != 0) {
            ApiKeyTextKt.headerOrReject(builderWithHeaders, "Authorization", "Bearer " + this.apiKey);
        }
        return builderWithHeaders.post(RequestBody.INSTANCE.create(jsonObjectBuild.toString(), this.json)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object readPlayback(Response response, Function2<? super TtsAudioPart, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Boolean> continuation) throws ModelError, IOException, TtsError.BadAudio {
        C13911 c13911;
        Integer intOrNull;
        if (continuation instanceof C13911) {
            c13911 = (C13911) continuation;
            if ((c13911.label & Integer.MIN_VALUE) != 0) {
                c13911.label -= Integer.MIN_VALUE;
            } else {
                c13911 = new C13911(continuation);
            }
        } else {
            c13911 = new C13911(continuation);
        }
        C13911 c13912 = c13911;
        Object obj = c13912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13912.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(true);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(true);
        }
        ResultKt.throwOnFailure(obj);
        String str = null;
        Integer intOrNull2 = null;
        if (!response.isSuccessful()) {
            String strString = response.body() != null ? response.peekBody(Http2Stream.EMIT_BUFFER_SIZE).string() : null;
            if (strString == null) {
                strString = "";
            }
            if (streamRejected(response.code(), strString)) {
                return Boxing.boxBoolean(false);
            }
            throw ModelHttp.INSTANCE.openAiError(response.code(), Response.header$default(response, "retry-after", null, 2, null), strString, this.model);
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new TtsError.BadAudio("empty response");
        }
        MediaType mediaType = responseBodyBody.get$contentType();
        if (!Intrinsics.areEqual(mediaType != null ? mediaType.type() : null, AudioCapabilityKt.AUDIO) || !Intrinsics.areEqual(mediaType.subtype(), "pcm")) {
            BufferedSource source = responseBodyBody.getSource();
            source.request(12L);
            byte[] byteArray = source.peek().readByteArray(Math.min(12L, source.getBuffer().size()));
            if (mediaType != null) {
                str = mediaType.type() + "/" + mediaType.subtype();
            }
            if (TtsModelKt.sniffAudioMime(byteArray) == null && !CollectionsKt.contains(BUFFERED_AUDIO_TYPES, str)) {
                return Boxing.boxBoolean(false);
            }
            TtsAudioPart.Complete complete = new TtsAudioPart.Complete(readBufferedAudio(response, "wav"));
            c13912.label = 1;
            if (function2.invoke(complete, c13912) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Boxing.boxBoolean(true);
        }
        String strHeader$default = Response.header$default(response, "x-audio-sample-rate", null, 2, null);
        String strHeader$default2 = Response.header$default(response, "x-audio-channels", null, 2, null);
        HttpUrl httpUrlUrl = response.request().url();
        Object[] objArr = strHeader$default == null && strHeader$default2 == null && httpUrlUrl.getIsHttps() && Intrinsics.areEqual(httpUrlUrl.host(), "api.openai.com") && httpUrlUrl.port() == 443;
        if (objArr == true) {
            intOrNull = Boxing.boxInt(24000);
        } else {
            intOrNull = strHeader$default != null ? StringsKt.toIntOrNull(strHeader$default) : null;
        }
        if (objArr == true) {
            intOrNull2 = Boxing.boxInt(1);
        } else if (strHeader$default2 != null) {
            intOrNull2 = StringsKt.toIntOrNull(strHeader$default2);
        }
        if (intOrNull == null || !new IntRange(4000, 192000).contains(intOrNull.intValue()) || intOrNull2 == null || !new IntRange(1, 2).contains(intOrNull2.intValue())) {
            return Boxing.boxBoolean(false);
        }
        int iIntValue = intOrNull.intValue();
        int iIntValue2 = intOrNull2.intValue();
        c13912.label = 2;
        if (readPcm(response, iIntValue, iIntValue2, function2, c13912) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00be  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00be -> B:29:0x00c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ce -> B:31:0x00d0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readPcm(okhttp3.Response r17, int r18, int r19, kotlin.jvm.functions.Function2<? super com.wangzan101.mika.core.model.TtsAudioPart.Pcm, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.model.OpenAiSpeechModel.readPcm(okhttp3.Response, int, int, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean streamRejected(int status, String body) {
        boolean z;
        if (status == 501) {
            return true;
        }
        if (status != 400 && status != 422) {
            return false;
        }
        String lowerCase = ModelAccessErrors.INSTANCE.detail$core(body).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<String> list = STREAMING_DENIALS;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (PLAYBACK_FORMAT_PARAM.containsMatchIn(body)) {
            return true;
        }
        String str = lowerCase;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "stream_format", false, 2, (Object) null)) {
            return true;
        }
        if (z && (StringsKt.contains$default((CharSequence) str, (CharSequence) "streaming", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "stream format", false, 2, (Object) null))) {
            return true;
        }
        if (PCM_WORD.containsMatchIn(str)) {
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "response_format", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "response format", false, 2, (Object) null)) {
                return true;
            }
            if (z && StringsKt.contains$default((CharSequence) str, (CharSequence) "format", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: OpenAiSpeechModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/core/model/OpenAiSpeechModel$Companion;", "", "<init>", "()V", "endpointOf", "Lokhttp3/HttpUrl;", "baseUrl", "", "BUFFERED_AUDIO_TYPES", "", "STREAMING_DENIALS", "", "PLAYBACK_FORMAT_PARAM", "Lkotlin/text/Regex;", "PCM_WORD", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HttpUrl endpointOf(String baseUrl) {
            Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
            return HttpUrl.INSTANCE.parse(StringsKt.trimEnd(StringsKt.trim((CharSequence) baseUrl).toString(), IOUtils.DIR_SEPARATOR_UNIX) + "/audio/speech");
        }
    }
}
