package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.settings.MemorySwitches;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunTeardown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0001\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/wangzan101/mika/task/LearnKit;", "", "switches", "Lcom/wangzan101/mika/settings/MemorySwitches;", "memory", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "dispatcher", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "agent", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "catalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", ModelCaller.ROLE_LIGHT, "runStore", "Lcom/wangzan101/mika/record/RunStore;", "routesOn", "", "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "<init>", "(Lcom/wangzan101/mika/settings/MemorySwitches;Lcom/wangzan101/mika/core/learn/memory/MemoryStore;Lcom/wangzan101/mika/core/learn/memory/UserUtterances;Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/record/RunStore;ZLjava/util/List;)V", "getSwitches", "()Lcom/wangzan101/mika/settings/MemorySwitches;", "getMemory", "()Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "getUtterances", "()Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "getDispatcher", "()Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "getAgent", "()Lcom/wangzan101/mika/core/agent/AgentLoop;", "getCatalog", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "getKnowledge", "()Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "getModel", "()Lcom/wangzan101/mika/core/model/ChatModel;", "getLight", "getRunStore", "()Lcom/wangzan101/mika/record/RunStore;", "getRoutesOn", "()Z", "getPriorTurns", "()Ljava/util/List;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LearnKit {
    public static final int $stable = 8;
    private final AgentLoop agent;
    private final GuideCatalog catalog;
    private final ToolDispatcher dispatcher;
    private final KnowledgeStore knowledge;
    private final ChatModel light;
    private final MemoryStore memory;
    private final ChatModel model;
    private final List<Turn> priorTurns;
    private final boolean routesOn;
    private final RunStore runStore;
    private final MemorySwitches switches;
    private final UserUtterances utterances;

    public LearnKit(MemorySwitches switches, MemoryStore memoryStore, UserUtterances userUtterances, ToolDispatcher dispatcher, AgentLoop agent, GuideCatalog catalog, KnowledgeStore knowledge, ChatModel model, ChatModel chatModel, RunStore runStore, boolean z, List<Turn> priorTurns) {
        Intrinsics.checkNotNullParameter(switches, "switches");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Intrinsics.checkNotNullParameter(knowledge, "knowledge");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(priorTurns, "priorTurns");
        this.switches = switches;
        this.memory = memoryStore;
        this.utterances = userUtterances;
        this.dispatcher = dispatcher;
        this.agent = agent;
        this.catalog = catalog;
        this.knowledge = knowledge;
        this.model = model;
        this.light = chatModel;
        this.runStore = runStore;
        this.routesOn = z;
        this.priorTurns = priorTurns;
    }

    public final ToolDispatcher getDispatcher() {
        return this.dispatcher;
    }

    public final MemoryStore getMemory() {
        return this.memory;
    }

    public final MemorySwitches getSwitches() {
        return this.switches;
    }

    public final UserUtterances getUtterances() {
        return this.utterances;
    }

    public final AgentLoop getAgent() {
        return this.agent;
    }

    public final GuideCatalog getCatalog() {
        return this.catalog;
    }

    public final KnowledgeStore getKnowledge() {
        return this.knowledge;
    }

    public final ChatModel getLight() {
        return this.light;
    }

    public final ChatModel getModel() {
        return this.model;
    }

    public final RunStore getRunStore() {
        return this.runStore;
    }

    public final List<Turn> getPriorTurns() {
        return this.priorTurns;
    }

    public final boolean getRoutesOn() {
        return this.routesOn;
    }
}
