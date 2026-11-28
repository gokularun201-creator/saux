package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.net.ProxyFailure;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelError.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/model/ModelErrors;", "", "<init>", "()V", "transient", "", "e", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelErrors {
    public static final ModelErrors INSTANCE = new ModelErrors();

    private ModelErrors() {
    }

    /* JADX INFO: renamed from: transient, reason: not valid java name */
    public final boolean m7748transient(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if ((e instanceof ModelError.RateLimited) || (e instanceof ModelError.Network) || (e instanceof ModelError.StreamCut)) {
            return true;
        }
        if (e instanceof ModelError.Server) {
            int status = ((ModelError.Server) e).getStatus();
            if (500 <= status && status < 600) {
                return true;
            }
        } else if ((e instanceof ModelError.Proxy) && ((ModelError.Proxy) e).getFailure() == ProxyFailure.Unreachable) {
            return true;
        }
        return false;
    }
}
