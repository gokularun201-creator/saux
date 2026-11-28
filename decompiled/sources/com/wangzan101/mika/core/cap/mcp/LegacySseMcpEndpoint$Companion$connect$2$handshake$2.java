package com.wangzan101.mika.core.cap.mcp;

import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: LegacySseMcpClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "method", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.cap.mcp.LegacySseMcpEndpoint$Companion$connect$2$handshake$2", f = "LegacySseMcpClient.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {})
final class LegacySseMcpEndpoint$Companion$connect$2$handshake$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ OkHttpClient $client;
    final /* synthetic */ Map<String, String> $headers;
    final /* synthetic */ HttpUrl $postUrl;
    final /* synthetic */ int $timeoutSec;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LegacySseMcpEndpoint$Companion$connect$2$handshake$2(HttpUrl httpUrl, Map<String, String> map, OkHttpClient okHttpClient, int i, Continuation<? super LegacySseMcpEndpoint$Companion$connect$2$handshake$2> continuation) {
        super(2, continuation);
        this.$postUrl = httpUrl;
        this.$headers = map;
        this.$client = okHttpClient;
        this.$timeoutSec = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LegacySseMcpEndpoint$Companion$connect$2$handshake$2 legacySseMcpEndpoint$Companion$connect$2$handshake$2 = new LegacySseMcpEndpoint$Companion$connect$2$handshake$2(this.$postUrl, this.$headers, this.$client, this.$timeoutSec, continuation);
        legacySseMcpEndpoint$Companion$connect$2$handshake$2.L$0 = obj;
        return legacySseMcpEndpoint$Companion$connect$2$handshake$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((LegacySseMcpEndpoint$Companion$connect$2$handshake$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            if (LegacySseMcpEndpoint.Companion.connect_tZkwj4A$lambda$11$notify(this.$postUrl, this.$headers, this.$client, this.$timeoutSec, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
