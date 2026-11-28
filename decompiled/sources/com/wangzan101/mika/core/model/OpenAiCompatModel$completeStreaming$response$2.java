package com.wangzan101.mika.core.model;

import com.wangzan101.mika.cap.web.cdp.DesktopProfile;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonElement;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;", "key", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2", f = "OpenAiCompatModel.kt", i = {0, 1}, l = {81, 81, DesktopProfile.WINDOW_CHROME_PX, DesktopProfile.WINDOW_CHROME_PX}, m = "invokeSuspend", n = {"key", "key"}, s = {"L$0", "L$0"})
final class OpenAiCompatModel$completeStreaming$response$2 extends SuspendLambda implements Function2<String, Continuation<? super RawResponse>, Object> {
    final /* synthetic */ List<Message> $messages;
    final /* synthetic */ Function1<String, Unit> $onText;
    final /* synthetic */ Ref.ObjectRef<OpenAiStream> $stream;
    final /* synthetic */ String $system;
    final /* synthetic */ List<ToolSpec> $tools;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ OpenAiCompatModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OpenAiCompatModel$completeStreaming$response$2(Ref.ObjectRef<OpenAiStream> objectRef, Function1<? super String, Unit> function1, OpenAiCompatModel openAiCompatModel, String str, List<Message> list, List<ToolSpec> list2, Continuation<? super OpenAiCompatModel$completeStreaming$response$2> continuation) {
        super(2, continuation);
        this.$stream = objectRef;
        this.$onText = function1;
        this.this$0 = openAiCompatModel;
        this.$system = str;
        this.$messages = list;
        this.$tools = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenAiCompatModel$completeStreaming$response$2 openAiCompatModel$completeStreaming$response$2 = new OpenAiCompatModel$completeStreaming$response$2(this.$stream, this.$onText, this.this$0, this.$system, this.$messages, this.$tools, continuation);
        openAiCompatModel$completeStreaming$response$2.L$0 = obj;
        return openAiCompatModel$completeStreaming$response$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super RawResponse> continuation) {
        return ((OpenAiCompatModel$completeStreaming$response$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
        AnonymousClass1(Object obj) {
            super(1, obj, OpenAiCompatModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/wangzan101/mika/core/model/Usage;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Usage invoke(JsonElement jsonElement) {
            return ((OpenAiCompatModel) this.receiver).parseUsage(jsonElement);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<String, ReasoningVia, Part.Thinking> {
        AnonymousClass2(Object obj) {
            super(2, obj, OpenAiCompatModel.class, "thinking", "thinking(Ljava/lang/String;Lcom/wangzan101/mika/core/model/ReasoningVia;)Lcom/wangzan101/mika/core/model/Part$Thinking;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Part.Thinking invoke(String p0, ReasoningVia p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return ((OpenAiCompatModel) this.receiver).thinking(p0, p1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x014b A[RETURN] */
    /* JADX WARN: Type inference failed for: r5v9, types: [T, com.wangzan101.mika.core.model.OpenAiStream] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, com.wangzan101.mika.core.model.OpenAiStream] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError.IllegalHeader, ModelError.Proxy {
        Object objRequest;
        String str;
        OkHttpClient okHttpClient;
        HttpSupport httpSupport;
        Object objStream;
        String str2;
        RawResponse rawResponse;
        Object objRequest2;
        HttpSupport httpSupport2;
        OkHttpClient okHttpClient2;
        Object objStream2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                okHttpClient = (OkHttpClient) this.L$2;
                HttpSupport httpSupport3 = (HttpSupport) this.L$1;
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                httpSupport = httpSupport3;
                objRequest = obj;
            } else if (i == 2) {
                String str3 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                str2 = str3;
                objStream = obj;
                rawResponse = (RawResponse) objStream;
                if (rawResponse.getStatus() != 400 && StringsKt.contains$default((CharSequence) rawResponse.getBody(), (CharSequence) "stream_options", false, 2, (Object) null)) {
                    this.$stream.element = new OpenAiStream(this.$onText, new AnonymousClass3(this.this$0), new AnonymousClass4(this.this$0));
                    HttpSupport httpSupport4 = HttpSupport.INSTANCE;
                    OkHttpClient okHttpClient3 = this.this$0.http;
                    this.L$0 = httpSupport4;
                    this.L$1 = okHttpClient3;
                    this.label = 3;
                    objRequest2 = this.this$0.request(this.$system, this.$messages, this.$tools, true, false, str2, this);
                    if (objRequest2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpSupport2 = httpSupport4;
                    okHttpClient2 = okHttpClient3;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 4;
                    objStream2 = httpSupport2.stream(okHttpClient2, (Request) objRequest2, new AnonymousClass5(this.$stream.element), this);
                    if (objStream2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 3) {
                okHttpClient2 = (OkHttpClient) this.L$1;
                HttpSupport httpSupport5 = (HttpSupport) this.L$0;
                ResultKt.throwOnFailure(obj);
                httpSupport2 = httpSupport5;
                objRequest2 = obj;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 4;
                objStream2 = httpSupport2.stream(okHttpClient2, (Request) objRequest2, new AnonymousClass5(this.$stream.element), this);
                if (objStream2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objStream2 = obj;
            }
            return (RawResponse) objStream2;
        }
        ResultKt.throwOnFailure(obj);
        String str4 = (String) this.L$0;
        this.$stream.element = new OpenAiStream(this.$onText, new AnonymousClass1(this.this$0), new AnonymousClass2(this.this$0));
        HttpSupport httpSupport6 = HttpSupport.INSTANCE;
        OkHttpClient okHttpClient4 = this.this$0.http;
        OpenAiCompatModel openAiCompatModel = this.this$0;
        this.L$0 = str4;
        this.L$1 = httpSupport6;
        this.L$2 = okHttpClient4;
        this.label = 1;
        objRequest = openAiCompatModel.request(this.$system, this.$messages, this.$tools, true, (16 & 16) != 0, (16 & 32) != 0 ? openAiCompatModel.resolveKey() : str4, this);
        if (objRequest == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = str4;
        okHttpClient = okHttpClient4;
        httpSupport = httpSupport6;
        this.L$0 = str;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 2;
        objStream = httpSupport.stream(okHttpClient, (Request) objRequest, new OpenAiCompatModel$completeStreaming$response$2$raw$1(this.$stream.element), this);
        if (objStream == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        rawResponse = (RawResponse) objStream;
        return rawResponse.getStatus() != 400 ? rawResponse : rawResponse;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<JsonElement, Usage> {
        AnonymousClass3(Object obj) {
            super(1, obj, OpenAiCompatModel.class, "parseUsage", "parseUsage(Lkotlinx/serialization/json/JsonElement;)Lcom/wangzan101/mika/core/model/Usage;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Usage invoke(JsonElement jsonElement) {
            return ((OpenAiCompatModel) this.receiver).parseUsage(jsonElement);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<String, ReasoningVia, Part.Thinking> {
        AnonymousClass4(Object obj) {
            super(2, obj, OpenAiCompatModel.class, "thinking", "thinking(Ljava/lang/String;Lcom/wangzan101/mika/core/model/ReasoningVia;)Lcom/wangzan101/mika/core/model/Part$Thinking;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Part.Thinking invoke(String p0, ReasoningVia p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            return ((OpenAiCompatModel) this.receiver).thinking(p0, p1);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.model.OpenAiCompatModel$completeStreaming$response$2$5, reason: invalid class name */
    /* JADX INFO: compiled from: OpenAiCompatModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass5(Object obj) {
            super(1, obj, OpenAiStream.class, "accept", "accept(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((OpenAiStream) this.receiver).accept(p0));
        }
    }
}
