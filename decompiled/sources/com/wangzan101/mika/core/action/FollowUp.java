package com.wangzan101.mika.core.action;

import com.wangzan101.mika.core.learn.knowledge.AppKnowledgeDrafter;
import com.wangzan101.mika.core.safety.gate.ConfirmationRequest;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: FollowUp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u0005J$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/action/FollowUp;", "", "resolve", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "exec", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "Lcom/wangzan101/mika/core/action/Presented;", "verdicts", "", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "(Lcom/wangzan101/mika/core/tool/ToolExecution;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refused", "", "content", "Lkotlinx/serialization/json/JsonObject;", "approve", "request", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;", "(Lcom/wangzan101/mika/core/safety/gate/ConfirmationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FollowUp {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    Object approve(ConfirmationRequest confirmationRequest, Continuation<? super ToolExecution> continuation);

    Object present(ToolExecution toolExecution, List<GuardVerdict> list, Continuation<? super Presented> continuation);

    void refused(JsonObject content);

    Object resolve(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation);

    /* JADX INFO: compiled from: FollowUp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static Object approve(FollowUp followUp, ConfirmationRequest confirmationRequest, Continuation<? super ToolExecution> continuation) {
            return null;
        }

        public static void refused(FollowUp followUp, JsonObject content) {
            Intrinsics.checkNotNullParameter(content, "content");
        }

        public static Object resolve(FollowUp followUp, ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) {
            return toolExecution;
        }

        public static Object present(FollowUp followUp, ToolExecution toolExecution, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
            return new Presented(toolExecution, toolExecution.getContent());
        }
    }

    /* JADX INFO: compiled from: FollowUp.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/action/FollowUp$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/wangzan101/mika/core/action/FollowUp;", "getNONE", "()Lcom/wangzan101/mika/core/action/FollowUp;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final FollowUp NONE = new FollowUp() { // from class: com.wangzan101.mika.core.action.FollowUp$Companion$NONE$1
            @Override // com.wangzan101.mika.core.action.FollowUp
            public Object approve(ConfirmationRequest confirmationRequest, Continuation<? super ToolExecution> continuation) {
                return FollowUp.DefaultImpls.approve(this, confirmationRequest, continuation);
            }

            @Override // com.wangzan101.mika.core.action.FollowUp
            public Object present(ToolExecution toolExecution, List<GuardVerdict> list, Continuation<? super Presented> continuation) {
                return FollowUp.DefaultImpls.present(this, toolExecution, list, continuation);
            }

            @Override // com.wangzan101.mika.core.action.FollowUp
            public void refused(JsonObject jsonObject) {
                FollowUp.DefaultImpls.refused(this, jsonObject);
            }

            @Override // com.wangzan101.mika.core.action.FollowUp
            public Object resolve(ToolExecution toolExecution, Continuation<? super ToolExecution> continuation) {
                return FollowUp.DefaultImpls.resolve(this, toolExecution, continuation);
            }
        };

        private Companion() {
        }

        public final FollowUp getNONE() {
            return NONE;
        }
    }
}
