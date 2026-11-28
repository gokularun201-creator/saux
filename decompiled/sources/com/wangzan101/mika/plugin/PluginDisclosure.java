package com.wangzan101.mika.plugin;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginDisclosure.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R#\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/plugin/PluginDisclosure;", "", "tools", "", "Lkotlin/Pair;", "", "rewritesPrompt", "", "<init>", "(Ljava/util/List;Z)V", "getTools", "()Ljava/util/List;", "getRewritesPrompt", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PluginDisclosure {
    public static final int $stable = 8;
    private final boolean rewritesPrompt;
    private final List<Pair<String, String>> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PluginDisclosure copy$default(PluginDisclosure pluginDisclosure, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pluginDisclosure.tools;
        }
        if ((i & 2) != 0) {
            z = pluginDisclosure.rewritesPrompt;
        }
        return pluginDisclosure.copy(list, z);
    }

    public final List<Pair<String, String>> component1() {
        return this.tools;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getRewritesPrompt() {
        return this.rewritesPrompt;
    }

    public final PluginDisclosure copy(List<Pair<String, String>> tools, boolean rewritesPrompt) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        return new PluginDisclosure(tools, rewritesPrompt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PluginDisclosure)) {
            return false;
        }
        PluginDisclosure pluginDisclosure = (PluginDisclosure) other;
        return Intrinsics.areEqual(this.tools, pluginDisclosure.tools) && this.rewritesPrompt == pluginDisclosure.rewritesPrompt;
    }

    public int hashCode() {
        return (this.tools.hashCode() * 31) + Boolean.hashCode(this.rewritesPrompt);
    }

    public String toString() {
        return "PluginDisclosure(tools=" + this.tools + ", rewritesPrompt=" + this.rewritesPrompt + ")";
    }

    public PluginDisclosure(List<Pair<String, String>> tools, boolean z) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.tools = tools;
        this.rewritesPrompt = z;
    }

    public final boolean getRewritesPrompt() {
        return this.rewritesPrompt;
    }

    public final List<Pair<String, String>> getTools() {
        return this.tools;
    }
}
