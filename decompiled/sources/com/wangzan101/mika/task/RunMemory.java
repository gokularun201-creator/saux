package com.wangzan101.mika.task;

import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.settings.MemorySwitches;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunAssembly.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001Bc\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/wangzan101/mika/task/RunMemory;", "", "apps", "", "Lkotlin/Pair;", "", "speed", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "switches", "Lcom/wangzan101/mika/settings/MemorySwitches;", "memory", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "taskMemory", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "profileSnapshot", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "catalog", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "<init>", "(Ljava/util/List;Lcom/wangzan101/mika/core/agent/SpeedFlags;Lcom/wangzan101/mika/settings/MemorySwitches;Lcom/wangzan101/mika/core/learn/memory/MemoryStore;Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;Ljava/util/List;Lcom/wangzan101/mika/core/learn/memory/UserUtterances;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;)V", "getApps", "()Ljava/util/List;", "getSpeed", "()Lcom/wangzan101/mika/core/agent/SpeedFlags;", "getSwitches", "()Lcom/wangzan101/mika/settings/MemorySwitches;", "getMemory", "()Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "getTaskMemory", "()Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "getProfileSnapshot", "getUtterances", "()Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "getCatalog", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunMemory {
    public static final int $stable = 8;
    private final List<Pair<String, String>> apps;
    private final GuideCatalog catalog;
    private final MemoryStore memory;
    private final List<ProfileEntry> profileSnapshot;
    private final SpeedFlags speed;
    private final MemorySwitches switches;
    private final TaskMemoryStore taskMemory;
    private final UserUtterances utterances;

    public RunMemory(List<Pair<String, String>> apps, SpeedFlags speed, MemorySwitches switches, MemoryStore memoryStore, TaskMemoryStore taskMemoryStore, List<ProfileEntry> profileSnapshot, UserUtterances utterances, GuideCatalog catalog) {
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(switches, "switches");
        Intrinsics.checkNotNullParameter(profileSnapshot, "profileSnapshot");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        this.apps = apps;
        this.speed = speed;
        this.switches = switches;
        this.memory = memoryStore;
        this.taskMemory = taskMemoryStore;
        this.profileSnapshot = profileSnapshot;
        this.utterances = utterances;
        this.catalog = catalog;
    }

    public final List<Pair<String, String>> getApps() {
        return this.apps;
    }

    public final SpeedFlags getSpeed() {
        return this.speed;
    }

    public final MemorySwitches getSwitches() {
        return this.switches;
    }

    public final MemoryStore getMemory() {
        return this.memory;
    }

    public final TaskMemoryStore getTaskMemory() {
        return this.taskMemory;
    }

    public final List<ProfileEntry> getProfileSnapshot() {
        return this.profileSnapshot;
    }

    public final UserUtterances getUtterances() {
        return this.utterances;
    }

    public final GuideCatalog getCatalog() {
        return this.catalog;
    }
}
