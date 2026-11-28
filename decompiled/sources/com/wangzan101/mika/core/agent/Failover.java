package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ModelError;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Failover.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/wangzan101/mika/core/agent/Failover;", "", "<init>", "()V", "nextIndex", "", "e", "Lcom/wangzan101/mika/core/model/ModelError;", "fromIndex", "providerIds", "", "", "chainSize", "(Lcom/wangzan101/mika/core/model/ModelError;ILjava/util/List;I)Ljava/lang/Integer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Failover {
    public static final Failover INSTANCE = new Failover();

    private Failover() {
    }

    public final Integer nextIndex(ModelError e, int fromIndex, List<String> providerIds, int chainSize) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(providerIds, "providerIds");
        Integer num = null;
        if (e instanceof ModelError.TaskBudgetExceeded) {
            return null;
        }
        if (e instanceof ModelError.DailyBudgetExceeded) {
            String providerId = ((ModelError.DailyBudgetExceeded) e).getProviderId();
            if (providerId == null) {
                return null;
            }
            for (Integer num2 : RangesKt.until(fromIndex + 1, chainSize)) {
                String str = (String) CollectionsKt.getOrNull(providerIds, num2.intValue());
                if (str != null && !Intrinsics.areEqual(str, providerId)) {
                    num = num2;
                    break;
                }
            }
            return num;
        }
        if (!(e instanceof ModelError.QuotaExceeded) && !(e instanceof ModelError.Auth) && !(e instanceof ModelError.IllegalHeader) && !(e instanceof ModelError.ModelNotFound) && !(e instanceof ModelError.ModelNotAvailable) && !(e instanceof ModelError.ToolsUnsupported) && !(e instanceof ModelError.SignInExpired) && !(e instanceof ModelError.AccountPlanNotAllowed) && !(e instanceof ModelError.ChatGptLimitReached) && !(e instanceof ModelError.ChatGptNotEligible) && !(e instanceof ModelError.RateLimited) && !(e instanceof ModelError.Network) && !(e instanceof ModelError.StreamCut) && !(e instanceof ModelError.GroupUnavailable) && !(e instanceof ModelError.GroupExhausted) && !(e instanceof ModelError.Server) && !(e instanceof ModelError.Proxy)) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(fromIndex + 1);
        if (numValueOf.intValue() < chainSize) {
            return numValueOf;
        }
        return null;
    }
}
