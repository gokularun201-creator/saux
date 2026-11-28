package com.wangzan101.mika.core.tool;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.skills.PluginSkillsKt;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PluginTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/core/tool/PluginCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "(Ljava/util/List;)V", "id", "", "getId", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus$Available;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginCapability implements Capability {
    private final String id;
    private final List<AgentTool> tools;

    /* JADX WARN: Multi-variable type inference failed */
    public PluginCapability(List<? extends AgentTool> tools) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        this.tools = tools;
        this.id = PluginSkillsKt.PLUGIN_KIND;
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
    public CapabilityStatus.Available status() {
        return CapabilityStatus.Available.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return this.tools;
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        return CollectionsKt.emptyList();
    }
}
