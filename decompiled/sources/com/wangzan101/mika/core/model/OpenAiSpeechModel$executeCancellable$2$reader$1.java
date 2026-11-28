package com.wangzan101.mika.core.model;

import androidx.exifinterface.media.ExifInterface;
import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.Call;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: OpenAiSpeechModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.model.OpenAiSpeechModel$executeCancellable$2$reader$1", f = "OpenAiSpeechModel.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"$this$async"}, s = {"L$0"})
final class OpenAiSpeechModel$executeCancellable$2$reader$1<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    final /* synthetic */ Call $call;
    final /* synthetic */ Function2<Response, Continuation<? super T>, Object> $read;
    final /* synthetic */ Request $req;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ OpenAiSpeechModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OpenAiSpeechModel$executeCancellable$2$reader$1(Call call, OpenAiSpeechModel openAiSpeechModel, Request request, Function2<? super Response, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super OpenAiSpeechModel$executeCancellable$2$reader$1> continuation) {
        super(2, continuation);
        this.$call = call;
        this.this$0 = openAiSpeechModel;
        this.$req = request;
        this.$read = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenAiSpeechModel$executeCancellable$2$reader$1 openAiSpeechModel$executeCancellable$2$reader$1 = new OpenAiSpeechModel$executeCancellable$2$reader$1(this.$call, this.this$0, this.$req, this.$read, continuation);
        openAiSpeechModel$executeCancellable$2$reader$1.L$0 = obj;
        return openAiSpeechModel$executeCancellable$2$reader$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
        return ((OpenAiSpeechModel$executeCancellable$2$reader$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, kotlinx.coroutines.CoroutineScope] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.CoroutineScope] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ModelError {
        Closeable closeable;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = this.label;
        try {
            if (r1 != 0) {
                if (r1 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$1;
                r1 = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    CloseableKt.closeFinally(closeable, null);
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(closeable, th);
                        throw th3;
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            r1 = (CoroutineScope) this.L$0;
            Response responseExecute = this.$call.execute();
            Function2<Response, Continuation<? super T>, Object> function2 = this.$read;
            try {
                this.L$0 = r1;
                this.L$1 = responseExecute;
                this.label = 1;
                Object objInvoke = function2.invoke(responseExecute, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                closeable = responseExecute;
                obj = objInvoke;
                CloseableKt.closeFinally(closeable, null);
                return obj;
            } catch (Throwable th4) {
                closeable = responseExecute;
                th = th4;
                throw th;
            }
        } catch (IOException e) {
            CoroutineScopeKt.ensureActive(r1);
            throw HttpSupport.INSTANCE.networkError(this.this$0.http, this.$req, e);
        }
    }
}
