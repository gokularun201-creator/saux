package com.wangzan101.mika.core.assembly;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.Verb;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: McpClientProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/assembly/McpFailedCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "id", "", "serverId", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus$Unavailable;", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class McpFailedCapability implements Capability {
    private final String id;
    private final String reason;
    private final String serverId;

    public McpFailedCapability(String id, String serverId, String reason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(serverId, "serverId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.id = id;
        this.serverId = serverId;
        this.reason = reason;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void afterWrite(ToolContext toolContext, Verb verb, JsonObject jsonObject) {
        Capability.DefaultImpls.afterWrite(this, toolContext, verb, jsonObject);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation) {
        return Capability.DefaultImpls.beforeWrite(this, toolContext, verb, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation) {
        return Capability.DefaultImpls.freshLook(this, toolContext, z, continuation);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getDynamicAvailability() {
        return Capability.DefaultImpls.getDynamicAvailability(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public ScreenFamily getFamily() {
        return Capability.DefaultImpls.getFamily(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return Capability.DefaultImpls.getFolds(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardEnd(ToolContext toolContext, String str, boolean z) {
        Capability.DefaultImpls.onOutwardEnd(this, toolContext, str, z);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardStart(ToolContext toolContext, String str) {
        Capability.DefaultImpls.onOutwardStart(this, toolContext, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onTaskStart(ToolContext toolContext) {
        Capability.DefaultImpls.onTaskStart(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onUserAnswered(ToolContext toolContext) {
        Capability.DefaultImpls.onUserAnswered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String str) {
        return Capability.DefaultImpls.preload(this, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String str) {
        return Capability.DefaultImpls.userWords(this, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus.Unavailable status() {
        return new CapabilityStatus.Unavailable("MCP server '" + this.serverId + "' could not be assembled: " + this.reason);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return CollectionsKt.emptyList();
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        return CollectionsKt.listOf("MCP server '" + this.serverId + "' could not be assembled: " + this.reason + ". Its tools are unavailable; other capabilities remain available.");
    }
}
