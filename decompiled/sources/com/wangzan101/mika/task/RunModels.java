package com.wangzan101.mika.task;

import com.wangzan101.mika.browser.PageLoans;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/task/RunModels;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "pageLoan", "Lcom/wangzan101/mika/browser/PageLoans$Loan;", "Lcom/wangzan101/mika/cap/web/WebTab;", ModelCaller.ROLE_LIGHT, "decision", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "routedLight", "vision", "visionFallbacks", "", "lightFallbacks", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "skills", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/browser/PageLoans$Loan;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/decision/DecisionModel;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;)V", "getModel", "()Lcom/wangzan101/mika/core/model/ChatModel;", "getPageLoan", "()Lcom/wangzan101/mika/browser/PageLoans$Loan;", "getLight", "getDecision", "()Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "getRoutedLight", "getVision", "getVisionFallbacks", "()Ljava/util/List;", "getLightFallbacks", "getKnowledge", "()Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "getSkills", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunModels {
    public static final int $stable = 8;
    private final DecisionModel decision;
    private final KnowledgeStore knowledge;
    private final ChatModel light;
    private final List<ChatModel> lightFallbacks;
    private final ChatModel model;
    private final PageLoans.Loan<WebTab> pageLoan;
    private final ChatModel routedLight;
    private final GuideCatalog skills;
    private final ChatModel vision;
    private final List<ChatModel> visionFallbacks;

    /* JADX WARN: Multi-variable type inference failed */
    public RunModels(ChatModel model, PageLoans.Loan<WebTab> loan, ChatModel chatModel, DecisionModel decisionModel, ChatModel chatModel2, ChatModel chatModel3, List<? extends ChatModel> visionFallbacks, List<? extends ChatModel> lightFallbacks, KnowledgeStore knowledge, GuideCatalog skills) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(visionFallbacks, "visionFallbacks");
        Intrinsics.checkNotNullParameter(lightFallbacks, "lightFallbacks");
        Intrinsics.checkNotNullParameter(knowledge, "knowledge");
        Intrinsics.checkNotNullParameter(skills, "skills");
        this.model = model;
        this.pageLoan = loan;
        this.light = chatModel;
        this.decision = decisionModel;
        this.routedLight = chatModel2;
        this.vision = chatModel3;
        this.visionFallbacks = visionFallbacks;
        this.lightFallbacks = lightFallbacks;
        this.knowledge = knowledge;
        this.skills = skills;
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final PageLoans.Loan<WebTab> getPageLoan() {
        return this.pageLoan;
    }

    public final ChatModel getLight() {
        return this.light;
    }

    public final DecisionModel getDecision() {
        return this.decision;
    }

    public final ChatModel getRoutedLight() {
        return this.routedLight;
    }

    public final ChatModel getVision() {
        return this.vision;
    }

    public final List<ChatModel> getVisionFallbacks() {
        return this.visionFallbacks;
    }

    public final List<ChatModel> getLightFallbacks() {
        return this.lightFallbacks;
    }

    public final KnowledgeStore getKnowledge() {
        return this.knowledge;
    }

    public final GuideCatalog getSkills() {
        return this.skills;
    }
}
