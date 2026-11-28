package com.wangzan101.mika.about;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/about/ReleaseInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker$fetchLatest$2$1$1$found$1", f = "UpdateChecker.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
final class UpdateChecker$fetchLatest$2$1$1$found$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReleaseInfo>, Object> {
    final /* synthetic */ String $source;
    int label;
    final /* synthetic */ UpdateChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateChecker$fetchLatest$2$1$1$found$1(UpdateChecker updateChecker, String str, Continuation<? super UpdateChecker$fetchLatest$2$1$1$found$1> continuation) {
        super(2, continuation);
        this.this$0 = updateChecker;
        this.$source = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateChecker$fetchLatest$2$1$1$found$1(this.this$0, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReleaseInfo> continuation) {
        return ((UpdateChecker$fetchLatest$2$1$1$found$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UpdateProbe updateProbe = UpdateProbe.INSTANCE;
                OkHttpClient okHttpClient = this.this$0.client;
                String str = this.$source;
                String str2 = this.this$0.releaseApi;
                String str3 = this.this$0.releasesUrl;
                List<String> list = this.this$0.deviceAbis;
                String str4 = this.this$0.currentVersion;
                this.label = 1;
                obj = updateProbe.fetch(okHttpClient, str, str2, str3, list, "Mika/" + str4, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (ReleaseInfo) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }
}
