package com.wangzan101.mika.core.tool;

import com.google.android.gms.common.Scopes;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileStore;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.proactive.NoticeSource;
import com.wangzan101.mika.core.run.ChildRunHost;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.RunRecords;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.screen.vision.ImageOps;
import com.wangzan101.mika.core.screen.vision.VisionService;
import com.wangzan101.mika.core.search.WebSearch;
import com.wangzan101.mika.core.self.SelfConfig;
import com.wangzan101.mika.core.self.SelfPort;
import com.wangzan101.mika.core.trigger.ScheduleAdmin;
import com.wangzan101.mika.core.trigger.Scheduled;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0000\u0018\u00002\u00020\u0001BÃ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012,\b\u0002\u0010,\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120/\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00107R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00107R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00107R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bO\u0010PR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010RR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bS\u0010TR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u0010+\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\\R7\u0010,\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120/\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010-¢\u0006\n\n\u0002\u0010`\u001a\u0004\b^\u0010_R\u0013\u00100\u001a\u0004\u0018\u000101¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\bc\u0010d¨\u0006e"}, d2 = {"Lcom/wangzan101/mika/core/tool/ToolConfig;", "", "visionEnabled", "", "skills", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "recordFrames", "vision", "Lcom/wangzan101/mika/core/screen/vision/VisionService;", "inlineScreen", "adaptiveVision", "memory", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", Scopes.PROFILE, "Lcom/wangzan101/mika/core/learn/memory/ProfileStore;", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", TerminalActivity.EXTRA_CONVERSATION, "", "imageOps", "Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "scheduleTrigger", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/trigger/TriggerDefinition;", "Lcom/wangzan101/mika/core/trigger/Scheduled;", "scheduleAdmin", "Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;", "runSpec", "Lcom/wangzan101/mika/core/run/RunSpec;", "childHost", "Lcom/wangzan101/mika/core/run/ChildRunHost;", "userScreens", "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "personalSkills", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "selfConfig", "Lcom/wangzan101/mika/core/self/SelfConfig;", "runRecords", "Lcom/wangzan101/mika/core/run/record/RunRecords;", "webSearch", "Lcom/wangzan101/mika/core/search/WebSearch;", "self", "Lcom/wangzan101/mika/core/self/SelfPort;", "selfOperate", "saveScreenshot", "Lkotlin/Function3;", "", "Lkotlin/coroutines/Continuation;", "taskMemory", "Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "notices", "Lcom/wangzan101/mika/core/proactive/NoticeSource;", "<init>", "(ZLcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;ZLcom/wangzan101/mika/core/screen/vision/VisionService;ZZLcom/wangzan101/mika/core/learn/memory/MemoryStore;Lcom/wangzan101/mika/core/learn/memory/ProfileStore;Lcom/wangzan101/mika/core/learn/memory/UserUtterances;Ljava/lang/String;Lcom/wangzan101/mika/core/screen/vision/ImageOps;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;Lcom/wangzan101/mika/core/run/RunSpec;Lcom/wangzan101/mika/core/run/ChildRunHost;Lcom/wangzan101/mika/core/screen/user/UserScreenSource;Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;Lcom/wangzan101/mika/core/self/SelfConfig;Lcom/wangzan101/mika/core/run/record/RunRecords;Lcom/wangzan101/mika/core/search/WebSearch;Lcom/wangzan101/mika/core/self/SelfPort;Lcom/wangzan101/mika/core/self/SelfPort;Lkotlin/jvm/functions/Function3;Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;Lcom/wangzan101/mika/core/proactive/NoticeSource;)V", "getVisionEnabled", "()Z", "getSkills", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "getRecordFrames", "getVision", "()Lcom/wangzan101/mika/core/screen/vision/VisionService;", "getInlineScreen", "getAdaptiveVision", "getMemory", "()Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "getProfile", "()Lcom/wangzan101/mika/core/learn/memory/ProfileStore;", "getUtterances", "()Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "getConversationId", "()Ljava/lang/String;", "getImageOps", "()Lcom/wangzan101/mika/core/screen/vision/ImageOps;", "getScheduleTrigger", "()Lkotlin/jvm/functions/Function1;", "getScheduleAdmin", "()Lcom/wangzan101/mika/core/trigger/ScheduleAdmin;", "getRunSpec", "()Lcom/wangzan101/mika/core/run/RunSpec;", "getChildHost", "()Lcom/wangzan101/mika/core/run/ChildRunHost;", "getUserScreens", "()Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "getPersonalSkills", "()Lcom/wangzan101/mika/core/learn/skills/PersonalSkills;", "getSelfConfig", "()Lcom/wangzan101/mika/core/self/SelfConfig;", "getRunRecords", "()Lcom/wangzan101/mika/core/run/record/RunRecords;", "getWebSearch", "()Lcom/wangzan101/mika/core/search/WebSearch;", "getSelf", "()Lcom/wangzan101/mika/core/self/SelfPort;", "getSelfOperate", "getSaveScreenshot", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "getTaskMemory", "()Lcom/wangzan101/mika/core/learn/memory/TaskMemoryStore;", "getNotices", "()Lcom/wangzan101/mika/core/proactive/NoticeSource;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolConfig {
    private final boolean adaptiveVision;
    private final ChildRunHost childHost;
    private final String conversationId;
    private final ImageOps imageOps;
    private final boolean inlineScreen;
    private final MemoryStore memory;
    private final NoticeSource notices;
    private final PersonalSkills personalSkills;
    private final ProfileStore profile;
    private final boolean recordFrames;
    private final RunRecords runRecords;
    private final RunSpec runSpec;
    private final Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot;
    private final ScheduleAdmin scheduleAdmin;
    private final Function1<TriggerDefinition, Scheduled> scheduleTrigger;
    private final SelfPort self;
    private final SelfConfig selfConfig;
    private final SelfPort selfOperate;
    private final GuideCatalog skills;
    private final TaskMemoryStore taskMemory;
    private final UserScreenSource userScreens;
    private final UserUtterances utterances;
    private final VisionService vision;
    private final boolean visionEnabled;
    private final WebSearch webSearch;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolConfig(boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, boolean z3, boolean z4, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, ImageOps imageOps, Function1<? super TriggerDefinition, Scheduled> function1, ScheduleAdmin scheduleAdmin, RunSpec runSpec, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, WebSearch webSearch, SelfPort selfPort, SelfPort selfPort2, Function3<? super String, ? super byte[], ? super Continuation<? super String>, ? extends Object> function3, TaskMemoryStore taskMemoryStore, NoticeSource noticeSource) {
        this.visionEnabled = z;
        this.skills = guideCatalog;
        this.recordFrames = z2;
        this.vision = visionService;
        this.inlineScreen = z3;
        this.adaptiveVision = z4;
        this.memory = memoryStore;
        this.profile = profileStore;
        this.utterances = userUtterances;
        this.conversationId = str;
        this.imageOps = imageOps;
        this.scheduleTrigger = function1;
        this.scheduleAdmin = scheduleAdmin;
        this.runSpec = runSpec;
        this.childHost = childRunHost;
        this.userScreens = userScreenSource;
        this.personalSkills = personalSkills;
        this.selfConfig = selfConfig;
        this.runRecords = runRecords;
        this.webSearch = webSearch;
        this.self = selfPort;
        this.selfOperate = selfPort2;
        this.saveScreenshot = function3;
        this.taskMemory = taskMemoryStore;
        this.notices = noticeSource;
    }

    public /* synthetic */ ToolConfig(boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, boolean z3, boolean z4, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, ImageOps imageOps, Function1 function1, ScheduleAdmin scheduleAdmin, RunSpec runSpec, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, WebSearch webSearch, SelfPort selfPort, SelfPort selfPort2, Function3 function3, TaskMemoryStore taskMemoryStore, NoticeSource noticeSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, guideCatalog, z2, visionService, z3, z4, memoryStore, profileStore, userUtterances, str, imageOps, (i & 2048) != 0 ? null : function1, (i & 4096) != 0 ? null : scheduleAdmin, (i & 8192) != 0 ? null : runSpec, (i & 16384) != 0 ? null : childRunHost, (32768 & i) != 0 ? null : userScreenSource, (65536 & i) != 0 ? null : personalSkills, (131072 & i) != 0 ? null : selfConfig, (262144 & i) != 0 ? null : runRecords, (524288 & i) != 0 ? null : webSearch, (1048576 & i) != 0 ? null : selfPort, (2097152 & i) != 0 ? null : selfPort2, (4194304 & i) != 0 ? null : function3, (8388608 & i) != 0 ? null : taskMemoryStore, (i & 16777216) != 0 ? null : noticeSource);
    }

    public final boolean getVisionEnabled() {
        return this.visionEnabled;
    }

    public final GuideCatalog getSkills() {
        return this.skills;
    }

    public final boolean getRecordFrames() {
        return this.recordFrames;
    }

    public final VisionService getVision() {
        return this.vision;
    }

    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    public final boolean getAdaptiveVision() {
        return this.adaptiveVision;
    }

    public final MemoryStore getMemory() {
        return this.memory;
    }

    public final ProfileStore getProfile() {
        return this.profile;
    }

    public final UserUtterances getUtterances() {
        return this.utterances;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final ImageOps getImageOps() {
        return this.imageOps;
    }

    public final Function1<TriggerDefinition, Scheduled> getScheduleTrigger() {
        return this.scheduleTrigger;
    }

    public final ScheduleAdmin getScheduleAdmin() {
        return this.scheduleAdmin;
    }

    public final RunSpec getRunSpec() {
        return this.runSpec;
    }

    public final ChildRunHost getChildHost() {
        return this.childHost;
    }

    public final UserScreenSource getUserScreens() {
        return this.userScreens;
    }

    public final PersonalSkills getPersonalSkills() {
        return this.personalSkills;
    }

    public final SelfConfig getSelfConfig() {
        return this.selfConfig;
    }

    public final RunRecords getRunRecords() {
        return this.runRecords;
    }

    public final WebSearch getWebSearch() {
        return this.webSearch;
    }

    public final SelfPort getSelf() {
        return this.self;
    }

    public final SelfPort getSelfOperate() {
        return this.selfOperate;
    }

    public final Function3<String, byte[], Continuation<? super String>, Object> getSaveScreenshot() {
        return this.saveScreenshot;
    }

    public final TaskMemoryStore getTaskMemory() {
        return this.taskMemory;
    }

    public final NoticeSource getNotices() {
        return this.notices;
    }
}
