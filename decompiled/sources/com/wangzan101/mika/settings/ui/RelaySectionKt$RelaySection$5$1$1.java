package com.wangzan101.mika.settings.ui;

import com.wangzan101.mika.core.mcp.McpRpc;
import com.wangzan101.mika.core.remote.RelayGateway;
import com.wangzan101.mika.core.remote.RelayPairing;
import com.wangzan101.mika.mcp.McpRuntime;
import com.wangzan101.mika.voicecall.VoiceCallTone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: RelaySection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.settings.ui.RelaySectionKt$RelaySection$5$1$1", f = "RelaySection.kt", i = {}, l = {VoiceCallTone.TONE_MS}, m = "invokeSuspend", n = {}, s = {})
final class RelaySectionKt$RelaySection$5$1$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $mcp;
    final /* synthetic */ Function1<String, Unit> $onCopy;
    final /* synthetic */ McpRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RelaySectionKt$RelaySection$5$1$1(McpRuntime mcpRuntime, boolean z, Function1<? super String, Unit> function1, Continuation<? super RelaySectionKt$RelaySection$5$1$1> continuation) {
        super(1, continuation);
        this.$runtime = mcpRuntime;
        this.$mcp = z;
        this.$onCopy = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RelaySectionKt$RelaySection$5$1$1(this.$runtime, this.$mcp, this.$onCopy, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((RelaySectionKt$RelaySection$5$1$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strClientConfig;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RelayPairing relayPairingPairing = this.$runtime.getRelaySettings().pairing();
            if (relayPairingPairing != null) {
                boolean z = this.$mcp;
                McpRuntime mcpRuntime = this.$runtime;
                Function1<String, Unit> function1 = this.$onCopy;
                if (z) {
                    strClientConfig = McpRuntime.INSTANCE.clientConfig(RelayGateway.Companion.parse$default(RelayGateway.INSTANCE, relayPairingPairing.getGateway(), false, 2, null).newBuilder().encodedPath(McpRpc.PATH).build().getUrl(), mcpRuntime.getSettings().token());
                } else {
                    strClientConfig = "mika connect --url " + StringsKt.removeSuffix(relayPairingPairing.getGateway(), (CharSequence) "/") + " --token-file /path/to/token";
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                RelaySectionKt$RelaySection$5$1$1$1$1 relaySectionKt$RelaySection$5$1$1$1$1 = new RelaySectionKt$RelaySection$5$1$1$1$1(function1, strClientConfig, null);
                this.label = 1;
                if (BuildersKt.withContext(main, relaySectionKt$RelaySection$5$1$1$1$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
