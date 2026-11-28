package com.wangzan101.mika.about;

import com.wangzan101.mika.core.agent.StopSummary;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.about.UpdateChecker$fetchLatest$2$1$1", f = "UpdateChecker.kt", i = {}, l = {163, 172}, m = "invokeSuspend", n = {}, s = {})
final class UpdateChecker$fetchLatest$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel<Pair<ReleaseInfo, Boolean>> $results;
    final /* synthetic */ String $source;
    int label;
    final /* synthetic */ UpdateChecker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateChecker$fetchLatest$2$1$1(Channel<Pair<ReleaseInfo, Boolean>> channel, String str, UpdateChecker updateChecker, Continuation<? super UpdateChecker$fetchLatest$2$1$1> continuation) {
        super(2, continuation);
        this.$results = channel;
        this.$source = str;
        this.this$0 = updateChecker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpdateChecker$fetchLatest$2$1$1(this.$results, this.$source, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UpdateChecker$fetchLatest$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(StopSummary.DEFAULT_TIMEOUT_MS, new UpdateChecker$fetchLatest$2$1$1$found$1(this.this$0, this.$source, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ReleaseInfo releaseInfo = (ReleaseInfo) obj;
        Channel<Pair<ReleaseInfo, Boolean>> channel = this.$results;
        boolean z = this.$source.length() == 0;
        this.label = 2;
        if (channel.send(TuplesKt.to(releaseInfo, Boxing.boxBoolean(z)), this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
