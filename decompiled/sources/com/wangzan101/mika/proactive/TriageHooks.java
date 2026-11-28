package com.wangzan101.mika.proactive;

import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TriageRunner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/proactive/TriageHooks;", "", "target", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", ProviderStore.USE_MODEL, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/proactive/ProactiveCall;", "Lcom/wangzan101/mika/core/proactive/TargetedModel;", "tokensToday", "", "callsToday", "usageVersion", "Lkotlinx/coroutines/flow/StateFlow;", "busy", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/StateFlow;)V", "getTarget", "()Lkotlin/jvm/functions/Function0;", "getModel", "()Lkotlin/jvm/functions/Function1;", "getTokensToday", "getCallsToday", "getUsageVersion", "getBusy", "()Lkotlinx/coroutines/flow/StateFlow;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TriageHooks {
    public static final int $stable = 8;
    private final StateFlow<Boolean> busy;
    private final Function0<Long> callsToday;
    private final Function1<ProactiveCall, TargetedModel> model;
    private final Function0<TriageTarget> target;
    private final Function0<Long> tokensToday;
    private final Function0<StateFlow<Long>> usageVersion;

    /* JADX WARN: Multi-variable type inference failed */
    public TriageHooks(Function0<TriageTarget> target, Function1<? super ProactiveCall, TargetedModel> model, Function0<Long> tokensToday, Function0<Long> callsToday, Function0<? extends StateFlow<Long>> usageVersion, StateFlow<Boolean> busy) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tokensToday, "tokensToday");
        Intrinsics.checkNotNullParameter(callsToday, "callsToday");
        Intrinsics.checkNotNullParameter(usageVersion, "usageVersion");
        Intrinsics.checkNotNullParameter(busy, "busy");
        this.target = target;
        this.model = model;
        this.tokensToday = tokensToday;
        this.callsToday = callsToday;
        this.usageVersion = usageVersion;
        this.busy = busy;
    }

    public final Function0<TriageTarget> getTarget() {
        return this.target;
    }

    public final Function1<ProactiveCall, TargetedModel> getModel() {
        return this.model;
    }

    public final Function0<Long> getTokensToday() {
        return this.tokensToday;
    }

    public final Function0<Long> getCallsToday() {
        return this.callsToday;
    }

    public final Function0<StateFlow<Long>> getUsageVersion() {
        return this.usageVersion;
    }

    public final StateFlow<Boolean> getBusy() {
        return this.busy;
    }
}
