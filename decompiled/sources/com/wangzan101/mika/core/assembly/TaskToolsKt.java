package com.wangzan101.mika.core.assembly;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.agent.BatchRunnerKt;
import com.wangzan101.mika.core.calls.PhoneCallPort;
import com.wangzan101.mika.core.calls.PhoneCallsCapability;
import com.wangzan101.mika.core.calls.PhoneCallsCapabilityKt;
import com.wangzan101.mika.core.cap.audio.AudioCapability;
import com.wangzan101.mika.core.cap.audio.AudioCapabilityKt;
import com.wangzan101.mika.core.cap.audio.AudioGroup;
import com.wangzan101.mika.core.cap.audio.AudioPort;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesCapability;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesCapabilityKt;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesGroup;
import com.wangzan101.mika.core.cap.devicefiles.DeviceFilesPort;
import com.wangzan101.mika.core.cap.image.ImageCapability;
import com.wangzan101.mika.core.cap.image.ImageGroup;
import com.wangzan101.mika.core.cap.image.ImagePort;
import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.phone.AppPacing;
import com.wangzan101.mika.core.cap.phone.AppTempo;
import com.wangzan101.mika.core.cap.phone.PhoneCapability;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginPort;
import com.wangzan101.mika.core.cap.root.RootCapability;
import com.wangzan101.mika.core.cap.root.RootGroup;
import com.wangzan101.mika.core.cap.root.RootPort;
import com.wangzan101.mika.core.cap.sandbox.FolderFileImporter;
import com.wangzan101.mika.core.cap.sandbox.SandboxCapability;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroup;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxPort;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.cap.sandbox.WorkspaceScreenshots;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapability;
import com.wangzan101.mika.core.cap.transcribe.TranscribeCapabilityKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribeGroup;
import com.wangzan101.mika.core.cap.transcribe.TranscribePort;
import com.wangzan101.mika.core.cap.web.PagePacing;
import com.wangzan101.mika.core.cap.web.WebCapability;
import com.wangzan101.mika.core.cap.web.WebGroup;
import com.wangzan101.mika.core.cap.web.WebPort;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerCapability;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerCapabilityKt;
import com.wangzan101.mika.core.cap.wechat.WechatOwnerPort;
import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.general.GeneralGroup;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileStore;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.PluginSkillsKt;
import com.wangzan101.mika.core.proactive.NoticeSource;
import com.wangzan101.mika.core.run.Attendance;
import com.wangzan101.mika.core.run.ChildRunHost;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.screen.vision.ImageOps;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.search.WebSearch;
import com.wangzan101.mika.core.self.SelfConfig;
import com.wangzan101.mika.core.self.SelfPort;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.LegacyNames;
import com.wangzan101.mika.core.tool.PluginCapability;
import com.wangzan101.mika.core.tool.PluginScriptTool;
import com.wangzan101.mika.core.tool.PluginToolSpec;
import com.wangzan101.mika.core.tool.ScriptRunner;
import com.wangzan101.mika.core.tool.ToolConfig;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolIndex;
import com.wangzan101.mika.core.trigger.ScheduleAdmin;
import com.wangzan101.mika.core.trigger.Scheduled;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ø\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\u001aÚ\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00180\u00112\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00152\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00152\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001e0\u00112\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\b0\u00112\u0010\b\u0002\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00152\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\u0014\b\u0002\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002000\u00112\u0014\b\u0002\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u0002000\u00112\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00152\u0016\b\u0002\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u000200\u0018\u00010\u00112\b\b\u0002\u00104\u001a\u0002052\n\b\u0002\u00106\u001a\u0004\u0018\u0001072\b\b\u0002\u00108\u001a\u0002092\u000e\b\u0002\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\u00012\u0016\b\u0002\u0010<\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>\u0018\u00010\u00112\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010L2\b\b\u0002\u0010M\u001a\u00020\b2\b\b\u0002\u0010N\u001a\u00020\b2\b\b\u0002\u0010O\u001a\u00020\b2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010Q2\u0012\b\u0002\u0010R\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010Q\u0018\u00010\u00152\n\b\u0002\u0010S\u001a\u0004\u0018\u00010T2\b\b\u0002\u0010U\u001a\u00020\b2\b\b\u0002\u0010V\u001a\u00020\b2\b\b\u0002\u0010W\u001a\u00020X2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\\2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010^2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010^2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010c2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010e2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010g2\n\b\u0002\u0010h\u001a\u0004\u0018\u00010i2\n\b\u0002\u0010j\u001a\u0004\u0018\u00010k2\u000e\b\u0002\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u00012\n\b\u0002\u0010n\u001a\u0004\u0018\u00010o2\b\b\u0002\u0010p\u001a\u00020q2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010s\u001a\u0006\u0010z\u001a\u00020{\u001a\u0006\u0010|\u001a\u00020}\u001a\u000e\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a\u0006\u0010\u007f\u001a\u00020}\u001a\u000e\u0010\u0080\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0081\u0001\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120uX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120uX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120uX\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010x\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00010uX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120uX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"helperFileTools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "toolDispatcher", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "visionEnabled", "", "skills", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "recordFrames", "vision", "Lcom/wangzan101/mika/core/screen/vision/VisionService;", "web", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "workspacePath", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/workspace/WorkspacePathCheck;", "webPacing", "Lkotlin/Function0;", "Lcom/wangzan101/mika/core/cap/web/PagePacing;", "webPlacePace", "Lcom/wangzan101/mika/core/screen/uistate/PlacePace;", "webIdleScroll", "Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;", "appPacing", "Lcom/wangzan101/mika/core/cap/phone/AppPacing;", "appTempo", "Lcom/wangzan101/mika/core/cap/phone/AppTempo;", "appCapped", "appIdleScroll", "stableRefs", "inlineScreen", "adaptiveVision", "deepLinks", "memory", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", Scopes.PROFILE, "Lcom/wangzan101/mika/core/learn/memory/ProfileStore;", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", TerminalActivity.EXTRA_CONVERSATION, SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/core/cap/sandbox/SandboxPort;", VoiceVendors.F_WORKSPACE, "onSandboxCommand", "", "onSandboxProgress", "onSandboxPreparing", "onSandboxScript", "sandboxBudgetMs", "", "imageOps", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "runSpec", "Lcom/wangzan101/mika/core/run/RunSpec;", "mcpServers", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", "scheduleTrigger", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "Lcom/wangzan101/mika/core/trigger/Scheduled;", "scheduleAdmin", "Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;", "childHost", "Lcom/wangzan101/mika/core/run/ChildRunHost;", "userScreens", "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "personalSkills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "selfConfig", "Lcom/wangzan101/mika/core/self/SelfConfig;", "runRecords", "Lcom/wangzan101/mika/core/run/record/RunRecords;", AudioCapabilityKt.AUDIO, "Lcom/wangzan101/mika/core/cap/audio/AudioPort;", "audioSaveEnabled", "audioAskBeforeSave", "audioSpeakTool", TranscribeCapabilityKt.TRANSCRIBE, "Lcom/wangzan101/mika/core/cap/transcribe/TranscribePort;", "transcribeProvider", "image", "Lcom/wangzan101/mika/core/cap/image/ImagePort;", "imageSaveEnabled", "imageAskBeforeSave", "imageMaxPerTask", "", "root", "Lcom/wangzan101/mika/core/cap/root/RootPort;", "webSearch", "Lcom/wangzan101/mika/core/search/WebSearch;", "self", "Lcom/wangzan101/mika/core/self/SelfPort;", "selfOperate", "phoneCalls", "Lcom/wangzan101/mika/core/calls/PhoneCallPort;", "smsLogin", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginPort;", "taskMemory", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "notices", "Lcom/wangzan101/mika/core/proactive/NoticeSource;", "deviceFiles", "Lcom/wangzan101/mika/core/cap/devicefiles/DeviceFilesPort;", "wechatOwner", "Lcom/wangzan101/mika/core/cap/wechat/WechatOwnerPort;", "pluginTools", "Lcom/wangzan101/mika/core/tool/PluginToolSpec;", "pluginScriptRunner", "Lcom/wangzan101/mika/core/tool/ScriptRunner;", "pluginArgsDir", "Ljava/io/File;", "folderFileImporter", "Lcom/wangzan101/mika/core/cap/sandbox/FolderFileImporter;", "FORMER_PREFIX", "", "SCREEN_VERBS_MOVED", "RENAMED", "MOVED", "RETIRED", "legacyNames", "Lcom/wangzan101/mika/core/tool/LegacyNames;", "recordedTools", "Lcom/wangzan101/mika/core/tool/ToolIndex;", "allTools", "knownTools", "knownToolNames", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskToolsKt {
    private static final Map<String, List<String>> MOVED;
    private static final Map<String, String> RENAMED;
    private static final Map<String, String> RETIRED;
    private static final Map<String, String> SCREEN_VERBS_MOVED;
    private static final List<AgentTool> helperFileTools = DeviceFilesGroup.INSTANCE.withSearchAndCopy(DeviceFileToolsKt.searchAndCopyTools(DeviceFilesCapabilityKt.DEVICE_FILES));
    private static final Map<String, String> FORMER_PREFIX = MapsKt.mapOf(TuplesKt.to("phone", ""), TuplesKt.to("web", "browser_"));

    static {
        int i;
        Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("dump_elements", "list_elements"), TuplesKt.to("locate_on_screen", "find_visually"), TuplesKt.to("screen_description", "describe"), TuplesKt.to("check_screen", "diagnose"));
        SCREEN_VERBS_MOVED = mapMapOf;
        Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("web_wait_for", "browser_wait"));
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = mapMapOf.entrySet().iterator();
        while (true) {
            i = 10;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"phone", "web"});
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                arrayList2.add(TuplesKt.to(((String) it2.next()) + "_" + value, key));
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        RENAMED = MapsKt.plus(mapMapOf2, arrayList);
        Map mapMapOf3 = MapsKt.mapOf(TuplesKt.to("find_skills", CollectionsKt.listOf((Object[]) new String[]{"knowledge_search", "skill_search"})), TuplesKt.to("skill_view", CollectionsKt.listOf((Object[]) new String[]{"knowledge_read", "skill_read"})), TuplesKt.to("run_script", CollectionsKt.listOf("run_bundled_script")), TuplesKt.to("report_barrier", CollectionsKt.listOf("handle_obstacle")), TuplesKt.to("report_failure", CollectionsKt.listOf("end_not_done")), TuplesKt.to("request_input", CollectionsKt.listOf("ask_user")), TuplesKt.to("user_takeover", CollectionsKt.listOf("hand_to_user")), TuplesKt.to("recall_screenshot", CollectionsKt.listOf("view_past_screens")));
        Map<String, String> map = SCREEN_VERBS_MOVED;
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key2 = entry.getKey();
            String value2 = entry.getValue();
            List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"phone", "web"});
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf2, i));
            for (String str : listListOf2) {
                arrayList4.add(TuplesKt.to(str + "_" + key2, CollectionsKt.listOf(str + "_" + value2)));
            }
            CollectionsKt.addAll(arrayList3, arrayList4);
            i = 10;
        }
        MOVED = MapsKt.plus(mapMapOf3, arrayList3);
        RETIRED = MapsKt.mapOf(TuplesKt.to(RunFacts.LEGACY_FINISH, "reply to the user with your answer as text, without calling any tool"), TuplesKt.to("phone_ask_app_ai", "read the app's own screens yourself (asking an app's built-in AI assistant is no longer available)"));
    }

    public static /* synthetic */ ToolDispatcher toolDispatcher$default(ScreenPort screenPort, boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, WebPort webPort, Function1 function1, Function0 function0, Function1 function2, Function0 function3, Function0 function4, Function1 function5, Function1 function6, Function0 function7, boolean z3, boolean z4, boolean z5, boolean z6, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, SandboxPort sandboxPort, Function0 function8, Function1 function9, Function1 function10, Function0 function11, Function1 function12, long j, ImageOps imageOps, RunSpec runSpec, List list, Function1 function13, ScheduleAdmin scheduleAdmin, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, AudioPort audioPort, boolean z7, boolean z8, boolean z9, TranscribePort transcribePort, Function0 function14, ImagePort imagePort, boolean z10, boolean z11, int i, RootPort rootPort, WebSearch webSearch, SelfPort selfPort, SelfPort selfPort2, PhoneCallPort phoneCallPort, SmsLoginPort smsLoginPort, TaskMemoryStore taskMemoryStore, NoticeSource noticeSource, DeviceFilesPort deviceFilesPort, WechatOwnerPort wechatOwnerPort, List list2, ScriptRunner scriptRunner, File file, FolderFileImporter folderFileImporter, int i2, int i3, Object obj) {
        ImageOps ops;
        boolean z12 = (i2 & 2) != 0 ? false : z;
        final GuideCatalog guideCatalog2 = (i2 & 4) != 0 ? null : guideCatalog;
        boolean z13 = (i2 & 8) != 0 ? false : z2;
        VisionService visionService2 = (i2 & 16) != 0 ? null : visionService;
        WebPort webPort2 = (i2 & 32) != 0 ? null : webPort;
        Function1 function15 = (i2 & 64) != 0 ? null : function1;
        Function0 function16 = (i2 & 128) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$0();
            }
        } : function0;
        Function1 function17 = (i2 & 256) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$1(guideCatalog2, (String) obj2);
            }
        } : function2;
        AnonymousClass3 anonymousClass3 = (i2 & 512) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt.toolDispatcher.3
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function3;
        Function0 function18 = (i2 & 1024) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$2();
            }
        } : function4;
        Function1 function19 = (i2 & 2048) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$3(guideCatalog2, (String) obj2);
            }
        } : function5;
        Function1 function20 = (i2 & 4096) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(TaskToolsKt.toolDispatcher$lambda$4(guideCatalog2, (String) obj2));
            }
        } : function6;
        AnonymousClass7 anonymousClass7 = (i2 & 8192) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt.toolDispatcher.7
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function7;
        boolean z14 = (i2 & 16384) != 0 ? false : z3;
        boolean z15 = (i2 & 32768) != 0 ? false : z4;
        boolean z16 = (i2 & 65536) != 0 ? false : z5;
        boolean z17 = (i2 & 131072) != 0 ? false : z6;
        MemoryStore memoryStore2 = (i2 & 262144) != 0 ? null : memoryStore;
        ProfileStore profileStore2 = (i2 & 524288) != 0 ? null : profileStore;
        UserUtterances userUtterances2 = (i2 & 1048576) != 0 ? null : userUtterances;
        String str2 = (i2 & 2097152) != 0 ? null : str;
        SandboxPort sandboxPort2 = (i2 & 4194304) != 0 ? null : sandboxPort;
        Function0 function21 = (i2 & 8388608) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$5();
            }
        } : function8;
        Function1 function22 = (i2 & 16777216) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$6((String) obj2);
            }
        } : function9;
        Function1 function23 = (i2 & 33554432) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$7((String) obj2);
            }
        } : function10;
        Function0 function24 = (i2 & 67108864) != 0 ? new Function0() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function11;
        Function1 function25 = (i2 & 134217728) != 0 ? null : function12;
        long j2 = (i2 & 268435456) != 0 ? 1800000L : j;
        if ((i2 & 536870912) != 0) {
            ops = visionService2 != null ? visionService2.getOps() : null;
        } else {
            ops = imageOps;
        }
        RunSpec runSpec2 = (i2 & 1073741824) != 0 ? new RunSpec(RunId.m7854constructorimpl("legacy"), "legacy", "legacy", null, null, null, false, null, null, null, false, 2040, null) : runSpec;
        List listEmptyList = (i2 & Integer.MIN_VALUE) != 0 ? CollectionsKt.emptyList() : list;
        return toolDispatcher(screenPort, z12, guideCatalog2, z13, visionService2, webPort2, function15, function16, function17, anonymousClass3, function18, function19, function20, anonymousClass7, z14, z15, z16, z17, memoryStore2, profileStore2, userUtterances2, str2, sandboxPort2, function21, function22, function23, function24, function25, j2, ops, runSpec2, listEmptyList, (i3 & 1) != 0 ? null : function13, (i3 & 2) != 0 ? null : scheduleAdmin, (i3 & 4) != 0 ? null : childRunHost, (i3 & 8) != 0 ? null : userScreenSource, (i3 & 16) != 0 ? null : personalSkills, (i3 & 32) != 0 ? null : selfConfig, (i3 & 64) != 0 ? null : runRecords, (i3 & 128) != 0 ? null : audioPort, (i3 & 256) != 0 ? false : z7, (i3 & 512) != 0 ? true : z8, (i3 & 1024) != 0 ? false : z9, (i3 & 2048) != 0 ? null : transcribePort, (i3 & 4096) != 0 ? null : function14, (i3 & 8192) != 0 ? null : imagePort, (i3 & 16384) != 0 ? false : z10, (i3 & 32768) == 0 ? z11 : true, (i3 & 65536) != 0 ? 8 : i, (i3 & 131072) != 0 ? null : rootPort, (i3 & 262144) != 0 ? null : webSearch, (i3 & 524288) != 0 ? null : selfPort, (i3 & 1048576) != 0 ? null : selfPort2, (i3 & 2097152) != 0 ? null : phoneCallPort, (i3 & 4194304) != 0 ? null : smsLoginPort, (i3 & 8388608) != 0 ? null : taskMemoryStore, (i3 & 16777216) != 0 ? null : noticeSource, (i3 & 33554432) != 0 ? null : deviceFilesPort, (i3 & 67108864) != 0 ? null : wechatOwnerPort, (i3 & 134217728) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 268435456) != 0 ? null : scriptRunner, (i3 & 536870912) != 0 ? new File(System.getProperty("java.io.tmpdir"), "mika-plugin-args") : file, (i3 & 1073741824) != 0 ? null : folderFileImporter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagePacing toolDispatcher$lambda$0() {
        return PagePacing.INSTANCE.getOff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace toolDispatcher$lambda$1(GuideCatalog guideCatalog, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return PlacePace.INSTANCE.of(guideCatalog != null ? guideCatalog.sitePace(host) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppPacing toolDispatcher$lambda$2() {
        return AppPacing.INSTANCE.getOff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppTempo toolDispatcher$lambda$3(GuideCatalog guideCatalog, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return AppTempo.INSTANCE.of(guideCatalog != null ? guideCatalog.appPace(pkg) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean toolDispatcher$lambda$4(GuideCatalog guideCatalog, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return PlacePace.INSTANCE.of(guideCatalog != null ? guideCatalog.appPace(pkg) : null) == PlacePace.CAREFUL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toolDispatcher$lambda$5() {
        return "default";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolDispatcher$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolDispatcher$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x01df  */
    /* JADX WARN: Code duplicated, block: B:50:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:53:0x0200  */
    /* JADX WARN: Code duplicated, block: B:54:0x0206  */
    /* JADX WARN: Code duplicated, block: B:57:0x020e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0214  */
    /* JADX WARN: Code duplicated, block: B:61:0x021c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0224  */
    /* JADX WARN: Code duplicated, block: B:65:0x022a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0235  */
    /* JADX WARN: Code duplicated, block: B:68:0x0238  */
    /* JADX WARN: Code duplicated, block: B:70:0x023c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0245  */
    /* JADX WARN: Code duplicated, block: B:75:0x0270 A[LOOP:0: B:73:0x026a->B:75:0x0270, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ToolDispatcher toolDispatcher(final ScreenPort screen, final boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, final WebPort webPort, final Function1<? super String, ? extends WorkspacePathCheck> function1, final Function0<PagePacing> webPacing, final Function1<? super String, ? extends PlacePace> webPlacePace, final Function0<IdleScroll> webIdleScroll, final Function0<AppPacing> appPacing, final Function1<? super String, ? extends AppTempo> appTempo, final Function1<? super String, Boolean> appCapped, final Function0<IdleScroll> appIdleScroll, boolean z3, boolean z4, boolean z5, final boolean z6, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, final SandboxPort sandboxPort, final Function0<String> workspace, final Function1<? super String, Unit> onSandboxCommand, final Function1<? super String, Unit> onSandboxProgress, final Function0<Unit> onSandboxPreparing, final Function1<? super String, Unit> function2, final long j, ImageOps imageOps, RunSpec runSpec, List<McpConnection> mcpServers, Function1<? super TriggerDefinition, Scheduled> function3, ScheduleAdmin scheduleAdmin, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, final AudioPort audioPort, final boolean z7, final boolean z8, final boolean z9, final TranscribePort transcribePort, final Function0<? extends TranscribePort> function0, final ImagePort imagePort, final boolean z10, final boolean z11, final int i, final RootPort rootPort, WebSearch webSearch, SelfPort selfPort, SelfPort selfPort2, final PhoneCallPort phoneCallPort, final SmsLoginPort smsLoginPort, TaskMemoryStore taskMemoryStore, NoticeSource noticeSource, DeviceFilesPort deviceFilesPort, final WechatOwnerPort wechatOwnerPort, final List<PluginToolSpec> pluginTools, ScriptRunner scriptRunner, final File pluginArgsDir, final FolderFileImporter folderFileImporter) {
        DeviceFilesPort deviceFilesPort2;
        WorkspaceScreenshots workspaceScreenshots;
        ScriptRunner scriptRunner2;
        TaskToolsKt$toolDispatcher$config$1$1 taskToolsKt$toolDispatcher$config$1$1;
        final DeviceFilesPort deviceFilesPort3;
        ScriptRunner scriptRunner3;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        ArrayList arrayList;
        Iterator<T> it;
        final ScriptRunner scriptRunner4;
        SandboxPort sandboxPort2;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(webPacing, "webPacing");
        Intrinsics.checkNotNullParameter(webPlacePace, "webPlacePace");
        Intrinsics.checkNotNullParameter(webIdleScroll, "webIdleScroll");
        Intrinsics.checkNotNullParameter(appPacing, "appPacing");
        Intrinsics.checkNotNullParameter(appTempo, "appTempo");
        Intrinsics.checkNotNullParameter(appCapped, "appCapped");
        Intrinsics.checkNotNullParameter(appIdleScroll, "appIdleScroll");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(onSandboxCommand, "onSandboxCommand");
        Intrinsics.checkNotNullParameter(onSandboxProgress, "onSandboxProgress");
        Intrinsics.checkNotNullParameter(onSandboxPreparing, "onSandboxPreparing");
        Intrinsics.checkNotNullParameter(runSpec, "runSpec");
        Intrinsics.checkNotNullParameter(mcpServers, "mcpServers");
        Intrinsics.checkNotNullParameter(pluginTools, "pluginTools");
        Intrinsics.checkNotNullParameter(pluginArgsDir, "pluginArgsDir");
        final boolean z12 = runSpec.getProvenance().getOrigin() == RunOrigin.Ui && runSpec.getProvenance().getAttendance() != Attendance.Unattended;
        DeviceFilesPort deviceFilesPort4 = (deviceFilesPort != null && z12 && (runSpec.getCapabilities() == null || runSpec.getCapabilities().contains(DeviceFilesCapabilityKt.DEVICE_FILES))) ? deviceFilesPort : null;
        if (sandboxPort != null) {
            if (!(sandboxPort.status() instanceof SandboxStatus.Unsupported) && !runSpec.getReadOnly()) {
                deviceFilesPort2 = deviceFilesPort4;
                if (runSpec.getProvenance().getOrigin() != RunOrigin.Child && (runSpec.getCapabilities() == null || runSpec.getCapabilities().contains(SandboxGroupKt.SANDBOX))) {
                    sandboxPort2 = sandboxPort;
                }
                workspaceScreenshots = sandboxPort2 != null ? new WorkspaceScreenshots(sandboxPort2, workspace) : null;
                if (workspaceScreenshots != null) {
                    scriptRunner2 = null;
                    taskToolsKt$toolDispatcher$config$1$1 = new TaskToolsKt$toolDispatcher$config$1$1(workspaceScreenshots, null);
                } else {
                    scriptRunner2 = null;
                    taskToolsKt$toolDispatcher$config$1$1 = null;
                }
                ToolConfig toolConfig = new ToolConfig(z, guideCatalog, z2, visionService, z4, z5, memoryStore, profileStore, userUtterances, str, imageOps, function3, scheduleAdmin, runSpec, childRunHost, userScreenSource, personalSkills, selfConfig, runRecords, webSearch, selfPort, selfPort2, taskToolsKt$toolDispatcher$config$1$1, taskMemoryStore, noticeSource);
                deviceFilesPort3 = deviceFilesPort2;
                scriptRunner3 = scriptRunner2;
                List listListOf = CollectionsKt.listOf((Object[]) new CapabilityProvider[]{new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$1
                    private final String id = "phone";

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public PhoneCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new PhoneCapability(screen, z6, appPacing.invoke(), appTempo, appCapped, appIdleScroll.invoke(), smsLoginPort);
                    }
                }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$2
                    private final String id = "web";

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public WebCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new WebCapability(webPort, function1, webPacing.invoke(), webPlacePace, webIdleScroll.invoke());
                    }
                }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$3
                    private final String id = SandboxGroupKt.SANDBOX;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public SandboxCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new SandboxCapability(sandboxPort, workspace, z, onSandboxCommand, onSandboxProgress, onSandboxPreparing, function2, z12 && !spec.getReadOnly(), j, folderFileImporter, deviceFilesPort3 == null ? DeviceFileToolsKt.searchAndCopyTools(SandboxGroupKt.SANDBOX) : CollectionsKt.emptyList());
                    }
                }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$4
                    private final String id = WechatOwnerCapability.WECHAT_OWNER;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public WechatOwnerCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        WechatOwnerPort wechatOwnerPort2 = wechatOwnerPort;
                        if (wechatOwnerPort2 != null) {
                            return new WechatOwnerCapability(wechatOwnerPort2);
                        }
                        return null;
                    }
                }});
                if (transcribePort == null || function0 != null) {
                    obj = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$5
                        private final String id = TranscribeCapabilityKt.TRANSCRIBE;

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public TranscribeCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new TranscribeCapability(transcribePort, function0);
                        }
                    };
                } else {
                    obj = scriptRunner3;
                }
                List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.listOfNotNull(obj));
                if (audioPort != null) {
                    obj2 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$6$1
                        private final String id = AudioCapabilityKt.AUDIO;

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public AudioCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new AudioCapability(audioPort, z7, z8, z9);
                        }
                    };
                } else {
                    obj2 = scriptRunner3;
                }
                List listPlus2 = CollectionsKt.plus((Collection) listPlus, (Iterable) CollectionsKt.listOfNotNull(obj2));
                if (imagePort != null) {
                    obj3 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$7$1
                        private final String id = "image";

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public ImageCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new ImageCapability(imagePort, z10, z11, i);
                        }
                    };
                } else {
                    obj3 = scriptRunner3;
                }
                List listPlus3 = CollectionsKt.plus((Collection) listPlus2, (Iterable) CollectionsKt.listOfNotNull(obj3));
                CapabilityProvider[] capabilityProviderArr = new CapabilityProvider[4];
                if (rootPort != null) {
                    obj4 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$8$1
                        private final String id = RootCapability.INSTANCE.getKEY().getName();

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public RootCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new RootCapability(rootPort);
                        }
                    };
                } else {
                    obj4 = scriptRunner3;
                }
                capabilityProviderArr[0] = obj4;
                if (phoneCallPort != null) {
                    obj5 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$9$1
                        private final String id = "calls";

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public PhoneCallsCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new PhoneCallsCapability(phoneCallPort, spec.getThreadId());
                        }
                    };
                } else {
                    obj5 = scriptRunner3;
                }
                capabilityProviderArr[1] = obj5;
                if (deviceFilesPort3 != null) {
                    obj6 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$10$1
                        private final String id = DeviceFilesCapabilityKt.DEVICE_FILES;

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public DeviceFilesCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            return new DeviceFilesCapability(deviceFilesPort3, workspace, TaskToolsKt.helperFileTools);
                        }
                    };
                } else {
                    obj6 = scriptRunner3;
                }
                capabilityProviderArr[2] = obj6;
                if (scriptRunner == null) {
                    obj7 = scriptRunner3;
                } else {
                    if (pluginTools.isEmpty()) {
                        scriptRunner4 = scriptRunner3;
                    } else {
                        scriptRunner4 = scriptRunner;
                    }
                    if (scriptRunner4 != null) {
                        obj7 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$12$1
                            private final String id = PluginSkillsKt.PLUGIN_KIND;

                            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                            public String getId() {
                                return this.id;
                            }

                            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                            public PluginCapability open(RunSpec spec) {
                                Intrinsics.checkNotNullParameter(spec, "spec");
                                List<PluginToolSpec> list = pluginTools;
                                ScriptRunner scriptRunner5 = scriptRunner4;
                                File file = pluginArgsDir;
                                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                                Iterator<T> it2 = list.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(new PluginScriptTool((PluginToolSpec) it2.next(), scriptRunner5, file));
                                }
                                return new PluginCapability(arrayList2);
                            }
                        };
                    } else {
                        obj7 = scriptRunner3;
                    }
                }
                capabilityProviderArr[3] = obj7;
                List listPlus4 = CollectionsKt.plus((Collection) listPlus3, (Iterable) CollectionsKt.listOfNotNull((Object[]) capabilityProviderArr));
                List<McpConnection> list = mcpServers;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new McpClientProvider((McpConnection) it.next()));
                }
                return new RunAssembler(CollectionsKt.plus((Collection) listPlus4, (Iterable) arrayList)).assemble(runSpec, toolConfig, z3, FORMER_PREFIX, RENAMED, RETIRED, MOVED);
            }
            deviceFilesPort2 = deviceFilesPort4;
            sandboxPort2 = null;
            if (sandboxPort2 != null) {
            }
            if (workspaceScreenshots != null) {
                scriptRunner2 = null;
                taskToolsKt$toolDispatcher$config$1$1 = new TaskToolsKt$toolDispatcher$config$1$1(workspaceScreenshots, null);
            } else {
                scriptRunner2 = null;
                taskToolsKt$toolDispatcher$config$1$1 = null;
            }
            ToolConfig toolConfig2 = new ToolConfig(z, guideCatalog, z2, visionService, z4, z5, memoryStore, profileStore, userUtterances, str, imageOps, function3, scheduleAdmin, runSpec, childRunHost, userScreenSource, personalSkills, selfConfig, runRecords, webSearch, selfPort, selfPort2, taskToolsKt$toolDispatcher$config$1$1, taskMemoryStore, noticeSource);
            deviceFilesPort3 = deviceFilesPort2;
            scriptRunner3 = scriptRunner2;
            List listListOf2 = CollectionsKt.listOf((Object[]) new CapabilityProvider[]{new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$1
                private final String id = "phone";

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public PhoneCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new PhoneCapability(screen, z6, appPacing.invoke(), appTempo, appCapped, appIdleScroll.invoke(), smsLoginPort);
                }
            }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$2
                private final String id = "web";

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public WebCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new WebCapability(webPort, function1, webPacing.invoke(), webPlacePace, webIdleScroll.invoke());
                }
            }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$3
                private final String id = SandboxGroupKt.SANDBOX;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public SandboxCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new SandboxCapability(sandboxPort, workspace, z, onSandboxCommand, onSandboxProgress, onSandboxPreparing, function2, z12 && !spec.getReadOnly(), j, folderFileImporter, deviceFilesPort3 == null ? DeviceFileToolsKt.searchAndCopyTools(SandboxGroupKt.SANDBOX) : CollectionsKt.emptyList());
                }
            }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$4
                private final String id = WechatOwnerCapability.WECHAT_OWNER;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public WechatOwnerCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    WechatOwnerPort wechatOwnerPort2 = wechatOwnerPort;
                    if (wechatOwnerPort2 != null) {
                        return new WechatOwnerCapability(wechatOwnerPort2);
                    }
                    return null;
                }
            }});
            if (transcribePort == null) {
                obj = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$5
                    private final String id = TranscribeCapabilityKt.TRANSCRIBE;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public TranscribeCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new TranscribeCapability(transcribePort, function0);
                    }
                };
            } else {
                obj = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$5
                    private final String id = TranscribeCapabilityKt.TRANSCRIBE;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public TranscribeCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new TranscribeCapability(transcribePort, function0);
                    }
                };
            }
            List listPlus5 = CollectionsKt.plus((Collection) listListOf2, (Iterable) CollectionsKt.listOfNotNull(obj));
            if (audioPort != null) {
                obj2 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$6$1
                    private final String id = AudioCapabilityKt.AUDIO;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public AudioCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new AudioCapability(audioPort, z7, z8, z9);
                    }
                };
            } else {
                obj2 = scriptRunner3;
            }
            List listPlus6 = CollectionsKt.plus((Collection) listPlus5, (Iterable) CollectionsKt.listOfNotNull(obj2));
            if (imagePort != null) {
                obj3 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$7$1
                    private final String id = "image";

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public ImageCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new ImageCapability(imagePort, z10, z11, i);
                    }
                };
            } else {
                obj3 = scriptRunner3;
            }
            List listPlus7 = CollectionsKt.plus((Collection) listPlus6, (Iterable) CollectionsKt.listOfNotNull(obj3));
            CapabilityProvider[] capabilityProviderArr2 = new CapabilityProvider[4];
            if (rootPort != null) {
                obj4 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$8$1
                    private final String id = RootCapability.INSTANCE.getKEY().getName();

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public RootCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new RootCapability(rootPort);
                    }
                };
            } else {
                obj4 = scriptRunner3;
            }
            capabilityProviderArr2[0] = obj4;
            if (phoneCallPort != null) {
                obj5 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$9$1
                    private final String id = "calls";

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public PhoneCallsCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new PhoneCallsCapability(phoneCallPort, spec.getThreadId());
                    }
                };
            } else {
                obj5 = scriptRunner3;
            }
            capabilityProviderArr2[1] = obj5;
            if (deviceFilesPort3 != null) {
                obj6 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$10$1
                    private final String id = DeviceFilesCapabilityKt.DEVICE_FILES;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public DeviceFilesCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        return new DeviceFilesCapability(deviceFilesPort3, workspace, TaskToolsKt.helperFileTools);
                    }
                };
            } else {
                obj6 = scriptRunner3;
            }
            capabilityProviderArr2[2] = obj6;
            if (scriptRunner == null) {
                obj7 = scriptRunner3;
            } else {
                if (pluginTools.isEmpty()) {
                    scriptRunner4 = scriptRunner;
                } else {
                    scriptRunner4 = scriptRunner3;
                }
                if (scriptRunner4 != null) {
                    obj7 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$12$1
                        private final String id = PluginSkillsKt.PLUGIN_KIND;

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public String getId() {
                            return this.id;
                        }

                        @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                        public PluginCapability open(RunSpec spec) {
                            Intrinsics.checkNotNullParameter(spec, "spec");
                            List<PluginToolSpec> list2 = pluginTools;
                            ScriptRunner scriptRunner5 = scriptRunner4;
                            File file = pluginArgsDir;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            Iterator<T> it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(new PluginScriptTool((PluginToolSpec) it2.next(), scriptRunner5, file));
                            }
                            return new PluginCapability(arrayList2);
                        }
                    };
                } else {
                    obj7 = scriptRunner3;
                }
            }
            capabilityProviderArr2[3] = obj7;
            List listPlus8 = CollectionsKt.plus((Collection) listPlus7, (Iterable) CollectionsKt.listOfNotNull((Object[]) capabilityProviderArr2));
            List<McpConnection> list2 = mcpServers;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new McpClientProvider((McpConnection) it.next()));
            }
            return new RunAssembler(CollectionsKt.plus((Collection) listPlus8, (Iterable) arrayList)).assemble(runSpec, toolConfig2, z3, FORMER_PREFIX, RENAMED, RETIRED, MOVED);
        }
        deviceFilesPort2 = deviceFilesPort4;
        if (workspaceScreenshots != null) {
            scriptRunner2 = null;
            taskToolsKt$toolDispatcher$config$1$1 = new TaskToolsKt$toolDispatcher$config$1$1(workspaceScreenshots, null);
        } else {
            scriptRunner2 = null;
            taskToolsKt$toolDispatcher$config$1$1 = null;
        }
        ToolConfig toolConfig3 = new ToolConfig(z, guideCatalog, z2, visionService, z4, z5, memoryStore, profileStore, userUtterances, str, imageOps, function3, scheduleAdmin, runSpec, childRunHost, userScreenSource, personalSkills, selfConfig, runRecords, webSearch, selfPort, selfPort2, taskToolsKt$toolDispatcher$config$1$1, taskMemoryStore, noticeSource);
        deviceFilesPort3 = deviceFilesPort2;
        scriptRunner3 = scriptRunner2;
        List listListOf3 = CollectionsKt.listOf((Object[]) new CapabilityProvider[]{new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$1
            private final String id = "phone";

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public PhoneCapability open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new PhoneCapability(screen, z6, appPacing.invoke(), appTempo, appCapped, appIdleScroll.invoke(), smsLoginPort);
            }
        }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$2
            private final String id = "web";

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public WebCapability open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new WebCapability(webPort, function1, webPacing.invoke(), webPlacePace, webIdleScroll.invoke());
            }
        }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$3
            private final String id = SandboxGroupKt.SANDBOX;

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public SandboxCapability open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new SandboxCapability(sandboxPort, workspace, z, onSandboxCommand, onSandboxProgress, onSandboxPreparing, function2, z12 && !spec.getReadOnly(), j, folderFileImporter, deviceFilesPort3 == null ? DeviceFileToolsKt.searchAndCopyTools(SandboxGroupKt.SANDBOX) : CollectionsKt.emptyList());
            }
        }, new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$4
            private final String id = WechatOwnerCapability.WECHAT_OWNER;

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
            public WechatOwnerCapability open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                WechatOwnerPort wechatOwnerPort2 = wechatOwnerPort;
                if (wechatOwnerPort2 != null) {
                    return new WechatOwnerCapability(wechatOwnerPort2);
                }
                return null;
            }
        }});
        if (transcribePort == null) {
            obj = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$5
                private final String id = TranscribeCapabilityKt.TRANSCRIBE;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public TranscribeCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new TranscribeCapability(transcribePort, function0);
                }
            };
        } else {
            obj = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$5
                private final String id = TranscribeCapabilityKt.TRANSCRIBE;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public TranscribeCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new TranscribeCapability(transcribePort, function0);
                }
            };
        }
        List listPlus9 = CollectionsKt.plus((Collection) listListOf3, (Iterable) CollectionsKt.listOfNotNull(obj));
        if (audioPort != null) {
            obj2 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$6$1
                private final String id = AudioCapabilityKt.AUDIO;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public AudioCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new AudioCapability(audioPort, z7, z8, z9);
                }
            };
        } else {
            obj2 = scriptRunner3;
        }
        List listPlus10 = CollectionsKt.plus((Collection) listPlus9, (Iterable) CollectionsKt.listOfNotNull(obj2));
        if (imagePort != null) {
            obj3 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$7$1
                private final String id = "image";

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public ImageCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new ImageCapability(imagePort, z10, z11, i);
                }
            };
        } else {
            obj3 = scriptRunner3;
        }
        List listPlus11 = CollectionsKt.plus((Collection) listPlus10, (Iterable) CollectionsKt.listOfNotNull(obj3));
        CapabilityProvider[] capabilityProviderArr3 = new CapabilityProvider[4];
        if (rootPort != null) {
            obj4 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$8$1
                private final String id = RootCapability.INSTANCE.getKEY().getName();

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public RootCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new RootCapability(rootPort);
                }
            };
        } else {
            obj4 = scriptRunner3;
        }
        capabilityProviderArr3[0] = obj4;
        if (phoneCallPort != null) {
            obj5 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$9$1
                private final String id = "calls";

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public PhoneCallsCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new PhoneCallsCapability(phoneCallPort, spec.getThreadId());
                }
            };
        } else {
            obj5 = scriptRunner3;
        }
        capabilityProviderArr3[1] = obj5;
        if (deviceFilesPort3 != null) {
            obj6 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$10$1
                private final String id = DeviceFilesCapabilityKt.DEVICE_FILES;

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public String getId() {
                    return this.id;
                }

                @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                public DeviceFilesCapability open(RunSpec spec) {
                    Intrinsics.checkNotNullParameter(spec, "spec");
                    return new DeviceFilesCapability(deviceFilesPort3, workspace, TaskToolsKt.helperFileTools);
                }
            };
        } else {
            obj6 = scriptRunner3;
        }
        capabilityProviderArr3[2] = obj6;
        if (scriptRunner == null) {
            obj7 = scriptRunner3;
        } else {
            if (pluginTools.isEmpty()) {
                scriptRunner4 = scriptRunner;
            } else {
                scriptRunner4 = scriptRunner3;
            }
            if (scriptRunner4 != null) {
                obj7 = new CapabilityProvider() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$toolDispatcher$providers$12$1
                    private final String id = PluginSkillsKt.PLUGIN_KIND;

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public String getId() {
                        return this.id;
                    }

                    @Override // com.wangzan101.mika.core.assembly.CapabilityProvider
                    public PluginCapability open(RunSpec spec) {
                        Intrinsics.checkNotNullParameter(spec, "spec");
                        List<PluginToolSpec> list3 = pluginTools;
                        ScriptRunner scriptRunner5 = scriptRunner4;
                        File file = pluginArgsDir;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(new PluginScriptTool((PluginToolSpec) it2.next(), scriptRunner5, file));
                        }
                        return new PluginCapability(arrayList2);
                    }
                };
            } else {
                obj7 = scriptRunner3;
            }
        }
        capabilityProviderArr3[3] = obj7;
        List listPlus12 = CollectionsKt.plus((Collection) listPlus11, (Iterable) CollectionsKt.listOfNotNull((Object[]) capabilityProviderArr3));
        List<McpConnection> list3 = mcpServers;
        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new McpClientProvider((McpConnection) it.next()));
        }
        return new RunAssembler(CollectionsKt.plus((Collection) listPlus12, (Iterable) arrayList)).assemble(runSpec, toolConfig3, z3, FORMER_PREFIX, RENAMED, RETIRED, MOVED);
    }

    public static final LegacyNames legacyNames() {
        return new LegacyNames(knownTools(), FORMER_PREFIX, RENAMED, RETIRED, MOVED);
    }

    public static final ToolIndex recordedTools() {
        final LegacyNames legacyNames = legacyNames();
        return new ToolIndex(allTools(), new Function1() { // from class: com.wangzan101.mika.core.assembly.TaskToolsKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskToolsKt.recordedTools$lambda$25$lambda$24(legacyNames, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recordedTools$lambda$25$lambda$24(LegacyNames legacyNames, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LegacyNames.resolve$default(legacyNames, it, null, 2, null);
    }

    public static final List<AgentTool> allTools() {
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) GeneralGroup.INSTANCE.getTools(), (Iterable) PhoneCapability.INSTANCE.tools()), (Iterable) WebGroup.INSTANCE.getTools()), (Iterable) SandboxGroup.INSTANCE.getTools()), (Iterable) AudioGroup.INSTANCE.getTools()), (Iterable) TranscribeGroup.INSTANCE.getTools()), (Iterable) ImageGroup.INSTANCE.getTools()), (Iterable) RootGroup.INSTANCE.getTools()), (Iterable) PhoneCallsCapabilityKt.getCallAgentTools()), (Iterable) helperFileTools), (Iterable) WechatOwnerCapabilityKt.getWechatOwnerAgentTools());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ToolIndex knownTools() {
        return new ToolIndex(allTools(), null, 2, 0 == true ? 1 : 0);
    }

    public static final Set<String> knownToolNames() {
        return SetsKt.plus(knownTools().getNames(), BatchRunnerKt.DO_STEPS_TOOL);
    }
}
