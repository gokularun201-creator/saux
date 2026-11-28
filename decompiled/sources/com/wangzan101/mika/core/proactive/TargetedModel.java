package com.wangzan101.mika.core.proactive;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriageConsent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/proactive/TargetedModel;", "", "target", "Lcom/wangzan101/mika/core/proactive/TriageTarget;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "<init>", "(Lcom/wangzan101/mika/core/proactive/TriageTarget;Lcom/wangzan101/mika/core/model/ChatModel;)V", "getTarget", "()Lcom/wangzan101/mika/core/proactive/TriageTarget;", "getModel", "()Lcom/wangzan101/mika/core/model/ChatModel;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TargetedModel {
    private final ChatModel model;
    private final TriageTarget target;

    public TargetedModel(TriageTarget target, ChatModel model) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(model, "model");
        this.target = target;
        this.model = model;
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final TriageTarget getTarget() {
        return this.target;
    }
}
