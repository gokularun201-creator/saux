package com.wangzan101.mika.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/model/RawResponse;", "key", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiCompatModel$complete$response$2", f = "OpenAiCompatModel.kt", i = {}, l = {64, 64}, m = "invokeSuspend", n = {}, s = {})
final class OpenAiCompatModel$complete$response$2 extends SuspendLambda implements Function2<String, Continuation<? super RawResponse>, Object> {
    final /* synthetic */ List<Message> $messages;
    final /* synthetic */ String $system;
    final /* synthetic */ List<ToolSpec> $tools;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OpenAiCompatModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OpenAiCompatModel$complete$response$2(OpenAiCompatModel openAiCompatModel, String str, List<Message> list, List<ToolSpec> list2, Continuation<? super OpenAiCompatModel$complete$response$2> continuation) {
        super(2, continuation);
        this.this$0 = openAiCompatModel;
        this.$system = str;
        this.$messages = list;
        this.$tools = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenAiCompatModel$complete$response$2 openAiCompatModel$complete$response$2 = new OpenAiCompatModel$complete$response$2(this.this$0, this.$system, this.$messages, this.$tools, continuation);
        openAiCompatModel$complete$response$2.L$0 = obj;
        return openAiCompatModel$complete$response$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super RawResponse> continuation) {
        return ((OpenAiCompatModel$complete$response$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError.IllegalHeader {
        Object objRequest;
        HttpSupport httpSupport;
        OkHttpClient okHttpClient;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            HttpSupport httpSupport2 = HttpSupport.INSTANCE;
            OkHttpClient okHttpClient2 = this.this$0.http;
            OpenAiCompatModel openAiCompatModel = this.this$0;
            this.L$0 = httpSupport2;
            this.L$1 = okHttpClient2;
            this.label = 1;
            objRequest = openAiCompatModel.request(this.$system, this.$messages, this.$tools, false, (16 & 16) != 0, (16 & 32) != 0 ? openAiCompatModel.resolveKey() : str, this);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
            httpSupport = httpSupport2;
            okHttpClient = okHttpClient2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            okHttpClient = (OkHttpClient) this.L$1;
            HttpSupport httpSupport3 = (HttpSupport) this.L$0;
            ResultKt.throwOnFailure(obj);
            httpSupport = httpSupport3;
            objRequest = obj;
        }
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        Object objExecute = httpSupport.execute(okHttpClient, (Request) objRequest, this);
        return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
    }
}
