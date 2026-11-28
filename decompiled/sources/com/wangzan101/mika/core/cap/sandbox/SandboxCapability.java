package com.wangzan101.mika.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SandboxCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 52\u00020\u0001:\u00015B£\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010 \u001a\u00020\bJ\b\u0010$\u001a\u00020%H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0006H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u000204H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010,\u001a\u00020-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u00066"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "port", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", VoiceVendors.F_WORKSPACE, "Lkotlin/Function0;", "", "visionEnabled", "", "onCommand", "Lkotlin/Function1;", "", "onProgress", "onPreparing", "onScript", "folderAccess", "budgetMs", "", "folderFileImporter", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;", "folderTools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "<init>", "(Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZJLcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;Ljava/util/List;)V", "id", "getId", "()Ljava/lang/String;", "runner", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools;", "getRunner", "()Lcom/wangzan101/mika/core/cap/sandbox/SandboxTools;", "available", "folds", "getFolds", "()Z", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "tools", "preload", "task", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", "scripts", "Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "getScripts", "()Lcom/wangzan101/mika/core/learn/knowledge/BundledScripts;", "onTaskStart", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "guard", "Lcom/wangzan101/mika/core/safety/guard/OffScreenGuard;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<SandboxCapability> KEY = new CapabilityKey<>(SandboxGroupKt.SANDBOX);
    public static final String NETWORK_OFF = "off. Commands cannot reach the internet (no pip/npm/apk installs, no downloads). If the task really needs the network, tell the user they can turn on \"Allow scripts to go online\" (允许脚本联网) in Mika's settings.";
    public static final String NETWORK_ON = "on. The user allowed the sandbox to use the network; anything you send out leaves the phone, so only fetch what the task needs.";
    public static final String PREPARING = "The environment is still being set up in the background. The first tool call waits for it (up to about two minutes); if it is still not ready, the tool says so.";
    private static final String PROJECT_WORKSPACE_PREFIX = "p:";
    public static final String SHARED_WORKSPACE = "This conversation belongs to a project: all conversations in the same project share /workspace, so files created or updated by other conversations in this project may already be present.";
    private final long budgetMs;
    private final List<AgentTool> folderTools;
    private final boolean folds;
    private final String id;
    private final SandboxPort port;
    private final SandboxTools runner;
    private final BundledScripts scripts;
    private final Function0<String> workspace;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxCapability(SandboxPort sandboxPort, Function0<String> workspace, boolean z, Function1<? super String, Unit> onCommand, Function1<? super String, Unit> onProgress, Function0<Unit> onPreparing, Function1<? super String, Unit> function1, boolean z2, long j, FolderFileImporter folderFileImporter, List<? extends AgentTool> folderTools) {
        SandboxTools sandboxTools;
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(onCommand, "onCommand");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onPreparing, "onPreparing");
        Intrinsics.checkNotNullParameter(folderTools, "folderTools");
        this.port = sandboxPort;
        this.workspace = workspace;
        this.budgetMs = j;
        this.folderTools = folderTools;
        this.id = SandboxGroupKt.SANDBOX;
        if (sandboxPort != null) {
            sandboxTools = new SandboxTools(sandboxPort, workspace, z, null, onCommand, onProgress, onPreparing, function1, 0L, z2, folderFileImporter, 264, null);
        } else {
            sandboxTools = null;
        }
        this.runner = sandboxTools;
        this.folds = true;
        this.scripts = new SandboxCapability$scripts$1(this);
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
    public Surface getSurface() {
        return Capability.DefaultImpls.getSurface(this);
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
    public void onUserAnswered(ToolContext toolContext) {
        Capability.DefaultImpls.onUserAnswered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String str) {
        return Capability.DefaultImpls.userWords(this, str);
    }

    public /* synthetic */ SandboxCapability(SandboxPort sandboxPort, Function0 function0, boolean z, Function1 function1, Function1 function2, Function0 function3, Function1 function4, boolean z2, long j, FolderFileImporter folderFileImporter, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxPort, function0, z, function1, function2, function3, function4, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? 1800000L : j, (i & 512) != 0 ? null : folderFileImporter, (i & 1024) != 0 ? CollectionsKt.emptyList() : list);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    public final SandboxTools getRunner() {
        return this.runner;
    }

    public final boolean available() {
        SandboxTools sandboxTools = this.runner;
        return sandboxTools != null && sandboxTools.available();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus status() {
        SandboxPort sandboxPort = this.port;
        SandboxStatus sandboxStatusStatus = sandboxPort != null ? sandboxPort.status() : null;
        if (sandboxStatusStatus == null) {
            return new CapabilityStatus.Unavailable("no sandbox");
        }
        if (sandboxStatusStatus instanceof SandboxStatus.Ready) {
            return CapabilityStatus.Available.INSTANCE;
        }
        if (sandboxStatusStatus instanceof SandboxStatus.NotInstalled) {
            return new CapabilityStatus.Degraded("not installed");
        }
        if (sandboxStatusStatus instanceof SandboxStatus.Installing) {
            return new CapabilityStatus.Degraded(((SandboxStatus.Installing) sandboxStatusStatus).getStep());
        }
        if (sandboxStatusStatus instanceof SandboxStatus.Unsupported) {
            return new CapabilityStatus.Unavailable(((SandboxStatus.Unsupported) sandboxStatusStatus).getReason());
        }
        if (sandboxStatusStatus instanceof SandboxStatus.Broken) {
            return new CapabilityStatus.Unavailable(((SandboxStatus.Broken) sandboxStatusStatus).getReason());
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        SandboxTools sandboxTools = this.runner;
        return (sandboxTools == null || !sandboxTools.getFoldersAvailable()) ? SandboxGroup.INSTANCE.getTools() : CollectionsKt.plus((Collection) SandboxGroup.INSTANCE.getTools(), (Iterable) this.folderTools);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return available() && StringsKt.contains$default((CharSequence) task, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null);
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        SandboxStatus.NotInstalled notInstalledStatus;
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            List<AgentTool> tools = SandboxGroup.INSTANCE.getTools();
            if (!(tools instanceof Collection) || !tools.isEmpty()) {
                Iterator<T> it = tools.iterator();
                while (it.hasNext()) {
                    if (env.getOffered().contains(((AgentTool) it.next()).getName())) {
                        SandboxPort sandboxPort = this.port;
                        if (sandboxPort == null || !available()) {
                            sandboxPort = null;
                        }
                        boolean z = false;
                        boolean zStartsWith$default = StringsKt.startsWith$default(this.workspace.invoke(), PROJECT_WORKSPACE_PREFIX, false, 2, (Object) null);
                        Companion companion = INSTANCE;
                        if (sandboxPort == null || (notInstalledStatus = sandboxPort.status()) == null) {
                            notInstalledStatus = SandboxStatus.NotInstalled.INSTANCE;
                        }
                        if (sandboxPort != null && sandboxPort.networkAllowed()) {
                            z = true;
                        }
                        return CollectionsKt.listOf(env.gate(companion.section(notInstalledStatus, z, zStartsWith$default)));
                    }
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public BundledScripts getScripts() {
        return this.scripts;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onTaskStart(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public OffScreenGuard guard() {
        return new SandboxGuard(this.budgetMs);
    }

    /* JADX INFO: compiled from: SandboxCapability.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0010\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/core/cap/sandbox/SandboxCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxCapability;", "getKEY", "()Lcom/wangzan101/mika/core/capability/CapabilityKey;", "section", "", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;", "network", "", "sharedWorkspace", "PROJECT_WORKSPACE_PREFIX", "SHARED_WORKSPACE", "PREPARING", "NETWORK_ON", "NETWORK_OFF", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<SandboxCapability> getKEY() {
            return SandboxCapability.KEY;
        }

        public static /* synthetic */ String section$default(Companion companion, SandboxStatus sandboxStatus, boolean z, boolean z2, int i, Object obj) {
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.section(sandboxStatus, z, z2);
        }

        public final String section(SandboxStatus status, boolean network, boolean sharedWorkspace) {
            Intrinsics.checkNotNullParameter(status, "status");
            StringBuilder sb = new StringBuilder();
            sb.append(StringsKt.replace$default(Prompts.INSTANCE.capability(SandboxGroupKt.SANDBOX), "{{network}}", network ? SandboxCapability.NETWORK_ON : SandboxCapability.NETWORK_OFF, false, 4, (Object) null));
            if (sharedWorkspace) {
                sb.append("\n- This conversation belongs to a project: all conversations in the same project share /workspace, so files created or updated by other conversations in this project may already be present.");
            }
            if (!(status instanceof SandboxStatus.Ready)) {
                sb.append("\n- The environment is still being set up in the background. The first tool call waits for it (up to about two minutes); if it is still not ready, the tool says so.");
            }
            return sb.toString();
        }
    }
}
