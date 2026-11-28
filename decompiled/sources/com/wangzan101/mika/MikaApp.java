package com.wangzan101.mika;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import androidx.core.view.InputDeviceCompat;
import com.wangzan101.mika.about.ApkUpdater;
import com.wangzan101.mika.about.AutomaticUpdates;
import com.wangzan101.mika.about.UpdateChecker;
import com.wangzan101.mika.about.UpdateMirrorStore;
import com.wangzan101.mika.calls.AndroidPhoneCallPort;
import com.wangzan101.mika.calls.CallRuntime;
import com.wangzan101.mika.calls.CallSettings;
import com.wangzan101.mika.calls.CallVoiceProfileStore;
import com.wangzan101.mika.calls.OwnerQuestions;
import com.wangzan101.mika.cap.audio.AudioExporter;
import com.wangzan101.mika.cap.image.ImageExporter;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.setup.RestoreWishSync;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.RuntimePreparer;
import com.wangzan101.mika.cap.sandbox.SandboxDirs;
import com.wangzan101.mika.cap.sandbox.SandboxOwner;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.ShareExporter;
import com.wangzan101.mika.cap.sandbox.SkillsSync;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.cap.web.PageKeeper;
import com.wangzan101.mika.cap.web.SiteRegistry;
import com.wangzan101.mika.cap.web.TabBudget;
import com.wangzan101.mika.cap.web.WebFiles;
import com.wangzan101.mika.cap.web.WebOwner;
import com.wangzan101.mika.cap.web.WebProxy;
import com.wangzan101.mika.cap.web.cdp.WebDevtools;
import com.wangzan101.mika.capsule.AppForeground;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.chat.AndroidBranchWorkspace;
import com.wangzan101.mika.chat.AttachFilesProvider;
import com.wangzan101.mika.chat.AutoArchive;
import com.wangzan101.mika.chat.ConversationDeleter;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.CurrentChat;
import com.wangzan101.mika.chat.ProjectDeleter;
import com.wangzan101.mika.chat.ProjectStore;
import com.wangzan101.mika.chat.RemoteConversationReader;
import com.wangzan101.mika.chat.SavedChecklistStore;
import com.wangzan101.mika.chat.SharedDraftAttachment;
import com.wangzan101.mika.chat.SharedDraftStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.UserScreenFiles;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.chat.ui.ChatCopy;
import com.wangzan101.mika.chat.ui.ChatViewModel;
import com.wangzan101.mika.chat.ui.DeskChatDeps;
import com.wangzan101.mika.chat.ui.TaskActions;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxStatus;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.cap.web.WebLimitsKt;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.device.shell.ShellCommandRunner;
import com.wangzan101.mika.core.frontdesk.DeskBrain;
import com.wangzan101.mika.core.frontdesk.DeskPrompt;
import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskToolSet;
import com.wangzan101.mika.core.frontdesk.DeskTools;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import com.wangzan101.mika.core.frontdesk.LlmBrain;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.memory.MemoryItem;
import com.wangzan101.mika.core.mcp.McpUsb;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.usage.UsageLedger;
import com.wangzan101.mika.core.net.NetProxy;
import com.wangzan101.mika.core.proactive.ProactiveCall;
import com.wangzan101.mika.core.proactive.TargetedModel;
import com.wangzan101.mika.core.proactive.TriageTarget;
import com.wangzan101.mika.core.remote.RemoteTaskService;
import com.wangzan101.mika.core.run.Channel;
import com.wangzan101.mika.core.run.Outbox;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.trigger.TriggerDefinition;
import com.wangzan101.mika.core.workspace.SandboxTree;
import com.wangzan101.mika.device.AndroidDeviceAccess;
import com.wangzan101.mika.frontdesk.DeskModelKt;
import com.wangzan101.mika.frontdesk.DeskPersonasKt;
import com.wangzan101.mika.frontdesk.DeskRegistry;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.i18n.ResourceTexts;
import com.wangzan101.mika.i18n.UiText;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.knowledge.FileRouteStore;
import com.wangzan101.mika.mcp.McpPackageManager;
import com.wangzan101.mika.mcp.McpRuntime;
import com.wangzan101.mika.media.AudioShareExporter;
import com.wangzan101.mika.media.ShareFileExporter;
import com.wangzan101.mika.memory.AppLearningActions;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.memory.RunNotes;
import com.wangzan101.mika.personal.PersonalRuntime;
import com.wangzan101.mika.plugin.PluginRegistry;
import com.wangzan101.mika.proactive.AppGate;
import com.wangzan101.mika.proactive.ProactivePrefs;
import com.wangzan101.mika.proactive.ProactiveRuntime;
import com.wangzan101.mika.proactive.TriageHooks;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.record.RunStore;
import com.wangzan101.mika.self.SelfUi;
import com.wangzan101.mika.settings.AppAccessStore;
import com.wangzan101.mika.settings.ApprovalControl;
import com.wangzan101.mika.settings.ApprovalStore;
import com.wangzan101.mika.settings.ChatGptSignInService;
import com.wangzan101.mika.settings.ChatGptSignIns;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.KeyCipherKt;
import com.wangzan101.mika.settings.McpCatalogAssets;
import com.wangzan101.mika.settings.McpServerStore;
import com.wangzan101.mika.settings.McpSettings;
import com.wangzan101.mika.settings.McpUsbSettings;
import com.wangzan101.mika.settings.NetProxyStore;
import com.wangzan101.mika.settings.PersonaStore;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RecommendedTaskStore;
import com.wangzan101.mika.settings.RelaySettings;
import com.wangzan101.mika.settings.SelfConfigImpl;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.shell.IMikaShell;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.task.AndroidDeviceFiles;
import com.wangzan101.mika.task.ConfirmationNotifier;
import com.wangzan101.mika.task.FileChildRunStore;
import com.wangzan101.mika.task.FileFollowUpQueueStore;
import com.wangzan101.mika.task.FileOutboxStore;
import com.wangzan101.mika.task.FileRunStateStore;
import com.wangzan101.mika.task.FollowUpQueue;
import com.wangzan101.mika.task.LocalChannel;
import com.wangzan101.mika.task.PhoneHistory;
import com.wangzan101.mika.task.QueuedFollowUp;
import com.wangzan101.mika.task.RemoteTaskHub;
import com.wangzan101.mika.task.ResourceScheduler;
import com.wangzan101.mika.task.RunRecovery;
import com.wangzan101.mika.task.SteerNote;
import com.wangzan101.mika.task.TaskCenterState;
import com.wangzan101.mika.task.TaskEnvironment;
import com.wangzan101.mika.task.TaskRecovery;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.task.TriggerOutcomes;
import com.wangzan101.mika.task.TriggerRuntime;
import com.wangzan101.mika.teach.TeachRuntime;
import com.wangzan101.mika.terminal.TerminalHub;
import com.wangzan101.mika.ui.ToolLabels;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.ui.theme.MikaMotion;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.VoiceInput;
import com.wangzan101.mika.voice.VoicePlayer;
import com.wangzan101.mika.voice.model.LegacyVoiceSnapshot;
import com.wangzan101.mika.voice.model.LegacyVoiceSnapshotSource;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.wechat.WechatChannel;
import com.wangzan101.mika.wechat.WechatRuntime;
import com.wangzan101.mika.wechat.WechatStore;
import com.wangzan101.mika.workflow.WorkflowDispatch;
import com.wangzan101.mika.workflow.WorkflowRuntime;
import com.wangzan101.mika.workflow.WorkflowStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000è\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0000¢\u0006\u0002\b/J\"\u0010Ò\u0002\u001a\u00020,2\u0007\u0010Ó\u0002\u001a\u00020.2\u0007\u0010Ô\u0002\u001a\u00020.H\u0082@¢\u0006\u0003\u0010Õ\u0002JF\u0010Ö\u0002\u001a\u00020,2\u0007\u0010×\u0002\u001a\u00020.2(\b\u0002\u0010Ø\u0002\u001a!\b\u0001\u0012\u0004\u0012\u00020.\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020,0Ù\u0002\u0012\u0007\u0012\u0005\u0018\u00010Ú\u00020í\u0001H\u0080@¢\u0006\u0006\bÛ\u0002\u0010Ü\u0002J\t\u0010ê\u0002\u001a\u00020,H\u0016J\u0007\u0010ë\u0002\u001a\u00020,J\t\u0010ì\u0002\u001a\u00020,H\u0002J\u0007\u0010í\u0002\u001a\u00020,R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001b\u0010!\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b#\u0010$R\u001b\u0010&\u001a\u00020'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0017\u001a\u0004\b(\u0010)R\u001b\u00100\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\u0017\u001a\u0004\b2\u00103R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00108\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\u001a\u0004\b;\u0010<*\u0004\b9\u0010:R\u0016\u0010=\u001a\u0004\u0018\u0001078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010<R\u001b\u0010?\u001a\u00020@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u0017\u001a\u0004\bA\u0010BR\u001b\u0010D\u001a\u00020E8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u0017\u001a\u0004\bF\u0010GR\u001b\u0010I\u001a\u00020J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\u0017\u001a\u0004\bK\u0010LR\u001b\u0010N\u001a\u00020O8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u0017\u001a\u0004\bP\u0010QR\u001b\u0010S\u001a\u00020T8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bW\u0010\u0017\u001a\u0004\bU\u0010VR\u001b\u0010X\u001a\u00020Y8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010\u0017\u001a\u0004\bZ\u0010[R\u001b\u0010]\u001a\u00020^8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\u0017\u001a\u0004\b_\u0010`R\u001b\u0010b\u001a\u00020c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bf\u0010\u0017\u001a\u0004\bd\u0010eR\u001b\u0010g\u001a\u00020h8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010\u0017\u001a\u0004\bi\u0010jR\u0014\u0010l\u001a\u00020m8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u001b\u0010p\u001a\u00020q8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bt\u0010\u0017\u001a\u0004\br\u0010sR\u001b\u0010u\u001a\u00020v8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\by\u0010\u0017\u001a\u0004\bw\u0010xR\u001b\u0010z\u001a\u00020{8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b~\u0010\u0017\u001a\u0004\b|\u0010}R\u001f\u0010\u007f\u001a\u00030\u0080\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010\u0017\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0084\u0001\u001a\u00030\u0085\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0088\u0001\u0010\u0017\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R \u0010\u0089\u0001\u001a\u00030\u008a\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u0010\u0017\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R \u0010\u008e\u0001\u001a\u00030\u008f\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0001\u0010\u0017\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0093\u0001\u001a\u00030\u0094\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0097\u0001\u0010\u0017\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u0098\u0001\u001a\u00030\u0099\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u009c\u0001\u0010\u0017\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R \u0010\u009d\u0001\u001a\u00030\u009e\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¡\u0001\u0010\u0017\u001a\u0006\b\u009f\u0001\u0010 \u0001R \u0010¢\u0001\u001a\u00030£\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0001\u0010\u0017\u001a\u0006\b¤\u0001\u0010¥\u0001R \u0010§\u0001\u001a\u00030¨\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b«\u0001\u0010\u0017\u001a\u0006\b©\u0001\u0010ª\u0001R \u0010¬\u0001\u001a\u00030\u00ad\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b°\u0001\u0010\u0017\u001a\u0006\b®\u0001\u0010¯\u0001R \u0010±\u0001\u001a\u00030²\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010\u0017\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010¶\u0001\u001a\u00030·\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010º\u0001\u001a\u00030»\u0001X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001R \u0010¾\u0001\u001a\u00030¿\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÂ\u0001\u0010\u0017\u001a\u0006\bÀ\u0001\u0010Á\u0001R \u0010Ã\u0001\u001a\u00030Ä\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÇ\u0001\u0010\u0017\u001a\u0006\bÅ\u0001\u0010Æ\u0001R \u0010È\u0001\u001a\u00030É\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÌ\u0001\u0010\u0017\u001a\u0006\bÊ\u0001\u0010Ë\u0001R \u0010Í\u0001\u001a\u00030Î\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÑ\u0001\u0010\u0017\u001a\u0006\bÏ\u0001\u0010Ð\u0001R \u0010Ò\u0001\u001a\u00030Ó\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÖ\u0001\u0010\u0017\u001a\u0006\bÔ\u0001\u0010Õ\u0001R \u0010×\u0001\u001a\u00030Ø\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÛ\u0001\u0010\u0017\u001a\u0006\bÙ\u0001\u0010Ú\u0001R \u0010Ü\u0001\u001a\u00030Ý\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bà\u0001\u0010\u0017\u001a\u0006\bÞ\u0001\u0010ß\u0001R \u0010á\u0001\u001a\u00030â\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bå\u0001\u0010\u0017\u001a\u0006\bã\u0001\u0010ä\u0001R\u0016\u0010æ\u0001\u001a\t\u0012\u0005\u0012\u00030ç\u000106X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010è\u0001\u001a\u00030ç\u00018FX\u0086\u0084\u0002¢\u0006\u000f\u001a\u0006\bê\u0001\u0010ë\u0001*\u0005\bé\u0001\u0010:RM\u0010ì\u0001\u001a;\u0012\u0016\u0012\u00140.¢\u0006\u000f\bî\u0001\u0012\n\bï\u0001\u0012\u0005\b\b(ð\u0001\u0012\u0017\u0012\u00150ñ\u0001¢\u0006\u000f\bî\u0001\u0012\n\bï\u0001\u0012\u0005\b\b(ò\u0001\u0012\u0005\u0012\u00030ó\u00010í\u0001¢\u0006\n\n\u0000\u001a\u0006\bô\u0001\u0010õ\u0001R \u0010ö\u0001\u001a\u00030÷\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bú\u0001\u0010\u0017\u001a\u0006\bø\u0001\u0010ù\u0001R \u0010û\u0001\u001a\u00030ü\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÿ\u0001\u0010\u0017\u001a\u0006\bý\u0001\u0010þ\u0001R \u0010\u0080\u0002\u001a\u00030\u0081\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0002\u0010\u0017\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002R \u0010\u0085\u0002\u001a\u00030\u0086\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0002\u0010\u0017\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002R \u0010\u008a\u0002\u001a\u00030\u008b\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u008e\u0002\u0010\u0017\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002R \u0010\u008f\u0002\u001a\u00030\u0090\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0093\u0002\u0010\u0017\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R \u0010\u0094\u0002\u001a\u00030\u0095\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0098\u0002\u0010\u0017\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R \u0010\u0099\u0002\u001a\u00030\u009a\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0002\u0010\u0017\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R\u0015\u0010\u009e\u0002\u001a\u00030\u009f\u0002¢\u0006\n\n\u0000\u001a\u0006\b \u0002\u0010¡\u0002R \u0010¢\u0002\u001a\u00030£\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0002\u0010\u0017\u001a\u0006\b¤\u0002\u0010¥\u0002R\u0015\u0010§\u0002\u001a\u00030¨\u0002¢\u0006\n\n\u0000\u001a\u0006\b©\u0002\u0010ª\u0002R\u0015\u0010«\u0002\u001a\u00030¬\u0002¢\u0006\n\n\u0000\u001a\u0006\b\u00ad\u0002\u0010®\u0002R \u0010¯\u0002\u001a\u00030°\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b³\u0002\u0010\u0017\u001a\u0006\b±\u0002\u0010²\u0002R \u0010´\u0002\u001a\u00030µ\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b¸\u0002\u0010\u0017\u001a\u0006\b¶\u0002\u0010·\u0002R \u0010¹\u0002\u001a\u00030º\u00028@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\b½\u0002\u0010\u0017\u001a\u0006\b»\u0002\u0010¼\u0002R \u0010¾\u0002\u001a\u00030¿\u00028@X\u0080\u0084\u0002¢\u0006\u000f\n\u0005\bÂ\u0002\u0010\u0017\u001a\u0006\bÀ\u0002\u0010Á\u0002R \u0010Ã\u0002\u001a\u00030Ä\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÇ\u0002\u0010\u0017\u001a\u0006\bÅ\u0002\u0010Æ\u0002R \u0010È\u0002\u001a\u00030É\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bÌ\u0002\u0010\u0017\u001a\u0006\bÊ\u0002\u0010Ë\u0002R \u0010Í\u0002\u001a\u00030Î\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÑ\u0002\u0010\u0017\u001a\u0006\bÏ\u0002\u0010Ð\u0002R$\u0010ß\u0002\u001a\u00030Þ\u00022\b\u0010Ý\u0002\u001a\u00030Þ\u0002@BX\u0086.¢\u0006\n\n\u0000\u001a\u0006\bà\u0002\u0010á\u0002R\u0015\u0010â\u0002\u001a\u00030ó\u00018F¢\u0006\b\u001a\u0006\bã\u0002\u0010ä\u0002R \u0010å\u0002\u001a\u00030æ\u00028FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bé\u0002\u0010\u0017\u001a\u0006\bç\u0002\u0010è\u0002¨\u0006î\u0002"}, d2 = {"Lcom/wangzan101/mika/MikaApp;", "Landroid/app/Application;", "Lcom/wangzan101/mika/cap/web/WebOwner;", "Lcom/wangzan101/mika/cap/sandbox/SandboxOwner;", "Lcom/wangzan101/mika/task/TaskEnvironment$Owner;", "Lcom/wangzan101/mika/cap/phone/PhoneServices$Owner;", "Lcom/wangzan101/mika/memory/MemoryRuntime$Owner;", "Lcom/wangzan101/mika/settings/ProviderStore$Owner;", "Lcom/wangzan101/mika/knowledge/FileRouteStore$Owner;", "Lcom/wangzan101/mika/task/TaskRecovery$Owner;", "Lcom/wangzan101/mika/settings/VoiceSettings$Owner;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "appScope", "getAppScope", "()Lkotlinx/coroutines/CoroutineScope;", "phone", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "getPhone", "()Lcom/wangzan101/mika/cap/phone/PhoneServices;", "phone$delegate", "Lkotlin/Lazy;", "webDevtools", "Lcom/wangzan101/mika/cap/web/cdp/WebDevtools;", "getWebDevtools", "()Lcom/wangzan101/mika/cap/web/cdp/WebDevtools;", "webDevtools$delegate", "resources", "Lcom/wangzan101/mika/task/ResourceScheduler;", "getResources", "()Lcom/wangzan101/mika/task/ResourceScheduler;", "detailedTraces", "Lcom/wangzan101/mika/record/DetailedTraces;", "getDetailedTraces", "()Lcom/wangzan101/mika/record/DetailedTraces;", "detailedTraces$delegate", "remoteTasks", "Lcom/wangzan101/mika/task/RemoteTaskHub;", "getRemoteTasks", "()Lcom/wangzan101/mika/task/RemoteTaskHub;", "remoteTasks$delegate", "workflowInterrupted", "", "attemptId", "", "workflowInterrupted$app_release", "workflows", "Lcom/wangzan101/mika/workflow/WorkflowRuntime;", "getWorkflows", "()Lcom/wangzan101/mika/workflow/WorkflowRuntime;", "workflows$delegate", "callRuntime", "Lkotlin/Lazy;", "Lcom/wangzan101/mika/calls/CallRuntime;", "calls", "getCalls$delegate", "(Lcom/wangzan101/mika/MikaApp;)Ljava/lang/Object;", "getCalls", "()Lcom/wangzan101/mika/calls/CallRuntime;", "runningCalls", "getRunningCalls$app_release", "callPort", "Lcom/wangzan101/mika/calls/AndroidPhoneCallPort;", "getCallPort", "()Lcom/wangzan101/mika/calls/AndroidPhoneCallPort;", "callPort$delegate", "remoteCompanion", "Lcom/wangzan101/mika/chat/RemoteConversationReader;", "getRemoteCompanion", "()Lcom/wangzan101/mika/chat/RemoteConversationReader;", "remoteCompanion$delegate", WechatChannel.ID, "Lcom/wangzan101/mika/wechat/WechatRuntime;", "getWechat", "()Lcom/wangzan101/mika/wechat/WechatRuntime;", "wechat$delegate", "deviceAccess", "Lcom/wangzan101/mika/device/AndroidDeviceAccess;", "getDeviceAccess", "()Lcom/wangzan101/mika/device/AndroidDeviceAccess;", "deviceAccess$delegate", "mcp", "Lcom/wangzan101/mika/mcp/McpRuntime;", "getMcp", "()Lcom/wangzan101/mika/mcp/McpRuntime;", "mcp$delegate", "childRuns", "Lcom/wangzan101/mika/task/FileChildRunStore;", "getChildRuns", "()Lcom/wangzan101/mika/task/FileChildRunStore;", "childRuns$delegate", "mcpServers", "Lcom/wangzan101/mika/settings/McpServerStore;", "getMcpServers", "()Lcom/wangzan101/mika/settings/McpServerStore;", "mcpServers$delegate", "plugins", "Lcom/wangzan101/mika/plugin/PluginRegistry;", "getPlugins", "()Lcom/wangzan101/mika/plugin/PluginRegistry;", "plugins$delegate", "personas", "Lcom/wangzan101/mika/settings/PersonaStore;", "getPersonas", "()Lcom/wangzan101/mika/settings/PersonaStore;", "personas$delegate", "tabBudget", "Lcom/wangzan101/mika/cap/web/TabBudget;", "getTabBudget", "()Lcom/wangzan101/mika/cap/web/TabBudget;", "pageKeeper", "Lcom/wangzan101/mika/cap/web/PageKeeper;", "getPageKeeper", "()Lcom/wangzan101/mika/cap/web/PageKeeper;", "pageKeeper$delegate", "memory", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "getMemory", "()Lcom/wangzan101/mika/memory/MemoryRuntime;", "memory$delegate", "usage", "Lcom/wangzan101/mika/core/model/usage/UsageLedger;", "getUsage", "()Lcom/wangzan101/mika/core/model/usage/UsageLedger;", "usage$delegate", "providers", "Lcom/wangzan101/mika/settings/ProviderStore;", "getProviders", "()Lcom/wangzan101/mika/settings/ProviderStore;", "providers$delegate", "speech", "Lcom/wangzan101/mika/voice/SpeechSettings;", "getSpeech", "()Lcom/wangzan101/mika/voice/SpeechSettings;", "speech$delegate", "voice", "Lcom/wangzan101/mika/voice/VoiceInput;", "getVoice", "()Lcom/wangzan101/mika/voice/VoiceInput;", "voice$delegate", "chatGptSignIn", "Lcom/wangzan101/mika/settings/ChatGptSignIns;", "getChatGptSignIn", "()Lcom/wangzan101/mika/settings/ChatGptSignIns;", "chatGptSignIn$delegate", FileRouteStore.DIR, "Lcom/wangzan101/mika/knowledge/FileRouteStore;", "getRoutes", "()Lcom/wangzan101/mika/knowledge/FileRouteStore;", "routes$delegate", "taskRecovery", "Lcom/wangzan101/mika/task/TaskRecovery;", "getTaskRecovery", "()Lcom/wangzan101/mika/task/TaskRecovery;", "taskRecovery$delegate", "runStore", "Lcom/wangzan101/mika/core/run/RunStore;", "getRunStore", "()Lcom/wangzan101/mika/core/run/RunStore;", "runStore$delegate", "outbox", "Lcom/wangzan101/mika/core/run/Outbox;", "getOutbox", "()Lcom/wangzan101/mika/core/run/Outbox;", "outbox$delegate", "followUpQueue", "Lcom/wangzan101/mika/task/FollowUpQueue;", "getFollowUpQueue", "()Lcom/wangzan101/mika/task/FollowUpQueue;", "followUpQueue$delegate", "runRecovery", "Lcom/wangzan101/mika/task/RunRecovery;", "getRunRecovery", "()Lcom/wangzan101/mika/task/RunRecovery;", "runRecovery$delegate", "webSites", "Lcom/wangzan101/mika/cap/web/SiteRegistry;", "getWebSites", "()Lcom/wangzan101/mika/cap/web/SiteRegistry;", "webSites$delegate", "sandboxTree", "Lcom/wangzan101/mika/core/workspace/SandboxTree;", "getSandboxTree", "()Lcom/wangzan101/mika/core/workspace/SandboxTree;", "tasks", "Lcom/wangzan101/mika/task/TaskEnvironment;", "getTasks", "()Lcom/wangzan101/mika/task/TaskEnvironment;", "sandboxState", "Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "getSandboxState", "()Lcom/wangzan101/mika/cap/sandbox/SandboxState;", "sandboxState$delegate", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "getConversations", "()Lcom/wangzan101/mika/chat/ConversationStore;", "conversations$delegate", "ownerQuestions", "Lcom/wangzan101/mika/calls/OwnerQuestions;", "getOwnerQuestions", "()Lcom/wangzan101/mika/calls/OwnerQuestions;", "ownerQuestions$delegate", "projects", "Lcom/wangzan101/mika/chat/ProjectStore;", "getProjects", "()Lcom/wangzan101/mika/chat/ProjectStore;", "projects$delegate", "workspaceResolver", "Lcom/wangzan101/mika/chat/WorkspaceResolver;", "getWorkspaceResolver", "()Lcom/wangzan101/mika/chat/WorkspaceResolver;", "workspaceResolver$delegate", "sharedDrafts", "Lcom/wangzan101/mika/chat/SharedDraftStore;", "getSharedDrafts", "()Lcom/wangzan101/mika/chat/SharedDraftStore;", "sharedDrafts$delegate", "terminals", "Lcom/wangzan101/mika/terminal/TerminalHub;", "getTerminals", "()Lcom/wangzan101/mika/terminal/TerminalHub;", "terminals$delegate", "projectDeleter", "Lcom/wangzan101/mika/chat/ProjectDeleter;", "getProjectDeleter", "()Lcom/wangzan101/mika/chat/ProjectDeleter;", "projectDeleter$delegate", "deskRegistry", "Lcom/wangzan101/mika/frontdesk/DeskRegistry;", "desks", "getDesks$delegate", "getDesks", "()Lcom/wangzan101/mika/frontdesk/DeskRegistry;", "deskReportsEnding", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "runKey", "Lcom/wangzan101/mika/core/agent/TaskState;", "end", "", "getDeskReportsEnding", "()Lkotlin/jvm/functions/Function2;", "conversationDeleter", "Lcom/wangzan101/mika/chat/ConversationDeleter;", "getConversationDeleter", "()Lcom/wangzan101/mika/chat/ConversationDeleter;", "conversationDeleter$delegate", "userScreens", "Lcom/wangzan101/mika/chat/UserScreenFiles;", "getUserScreens", "()Lcom/wangzan101/mika/chat/UserScreenFiles;", "userScreens$delegate", "approvals", "Lcom/wangzan101/mika/settings/ApprovalStore;", "getApprovals", "()Lcom/wangzan101/mika/settings/ApprovalStore;", "approvals$delegate", "appAccess", "Lcom/wangzan101/mika/settings/AppAccessStore;", "getAppAccess", "()Lcom/wangzan101/mika/settings/AppAccessStore;", "appAccess$delegate", ProactivePrefs.FILE, "Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "getProactive", "()Lcom/wangzan101/mika/proactive/ProactiveRuntime;", "proactive$delegate", "recommendedTasks", "Lcom/wangzan101/mika/settings/RecommendedTaskStore;", "getRecommendedTasks", "()Lcom/wangzan101/mika/settings/RecommendedTaskStore;", "recommendedTasks$delegate", "savedChecklists", "Lcom/wangzan101/mika/chat/SavedChecklistStore;", "getSavedChecklists", "()Lcom/wangzan101/mika/chat/SavedChecklistStore;", "savedChecklists$delegate", "approvalControl", "Lcom/wangzan101/mika/settings/ApprovalControl;", "getApprovalControl", "()Lcom/wangzan101/mika/settings/ApprovalControl;", "approvalControl$delegate", "taskState", "Lcom/wangzan101/mika/task/TaskCenterState;", "getTaskState", "()Lcom/wangzan101/mika/task/TaskCenterState;", GuideCatalogKt.PERSONAL_KIND, "Lcom/wangzan101/mika/personal/PersonalRuntime;", "getPersonal", "()Lcom/wangzan101/mika/personal/PersonalRuntime;", "personal$delegate", "foreground", "Lcom/wangzan101/mika/capsule/AppForeground;", "getForeground", "()Lcom/wangzan101/mika/capsule/AppForeground;", "selfUi", "Lcom/wangzan101/mika/self/SelfUi;", "getSelfUi", "()Lcom/wangzan101/mika/self/SelfUi;", "updateMirrors", "Lcom/wangzan101/mika/about/UpdateMirrorStore;", "getUpdateMirrors", "()Lcom/wangzan101/mika/about/UpdateMirrorStore;", "updateMirrors$delegate", "updates", "Lcom/wangzan101/mika/about/UpdateChecker;", "getUpdates", "()Lcom/wangzan101/mika/about/UpdateChecker;", "updates$delegate", "apkUpdater", "Lcom/wangzan101/mika/about/ApkUpdater;", "getApkUpdater$app_release", "()Lcom/wangzan101/mika/about/ApkUpdater;", "apkUpdater$delegate", "automaticUpdates", "Lcom/wangzan101/mika/about/AutomaticUpdates;", "getAutomaticUpdates$app_release", "()Lcom/wangzan101/mika/about/AutomaticUpdates;", "automaticUpdates$delegate", SelfConfigImpl.KEY_CAPSULE, "Lcom/wangzan101/mika/capsule/CapsuleController;", "getCapsule", "()Lcom/wangzan101/mika/capsule/CapsuleController;", "capsule$delegate", "voicePlayer", "Lcom/wangzan101/mika/voice/VoicePlayer;", "getVoicePlayer", "()Lcom/wangzan101/mika/voice/VoicePlayer;", "voicePlayer$delegate", "voiceSettings", "Lcom/wangzan101/mika/settings/VoiceSettings;", "getVoiceSettings", "()Lcom/wangzan101/mika/settings/VoiceSettings;", "voiceSettings$delegate", "playWorkspaceAudio", TerminalActivity.EXTRA_CONVERSATION, "path", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speak", "text", "synthesize", "Lkotlin/coroutines/Continuation;", "", "speak$app_release", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "Lcom/wangzan101/mika/teach/TeachRuntime;", "teach", "getTeach", "()Lcom/wangzan101/mika/teach/TeachRuntime;", "teachReady", "getTeachReady", "()Z", "chat", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "getChat", "()Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "chat$delegate", "onCreate", "autoArchiveNow", "migrateLegacyVoice", "resumeAfterQuit", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikaApp extends Application implements WebOwner, SandboxOwner, TaskEnvironment.Owner, PhoneServices.Owner, MemoryRuntime.Owner, ProviderStore.Owner, FileRouteStore.Owner, TaskRecovery.Owner, VoiceSettings.Owner {
    public static final int $stable = 8;
    private TeachRuntime teach;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));

    /* JADX INFO: renamed from: phone$delegate, reason: from kotlin metadata */
    private final Lazy phone = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.phone_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: webDevtools$delegate, reason: from kotlin metadata */
    private final Lazy webDevtools = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda22
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.webDevtools_delegate$lambda$1(this.f$0);
        }
    });
    private final ResourceScheduler resources = new ResourceScheduler(null, null, null, 7, null);

    /* JADX INFO: renamed from: detailedTraces$delegate, reason: from kotlin metadata */
    private final Lazy detailedTraces = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda34
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.detailedTraces_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: remoteTasks$delegate, reason: from kotlin metadata */
    private final Lazy remoteTasks = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda46
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.remoteTasks_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: renamed from: workflows$delegate, reason: from kotlin metadata */
    private final Lazy workflows = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda58
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.workflows_delegate$lambda$5(this.f$0);
        }
    });
    private final Lazy<CallRuntime> callRuntime = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda66
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.callRuntime$lambda$6(this.f$0);
        }
    });

    /* JADX INFO: renamed from: callPort$delegate, reason: from kotlin metadata */
    private final Lazy callPort = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda67
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.callPort_delegate$lambda$7(this.f$0);
        }
    });

    /* JADX INFO: renamed from: remoteCompanion$delegate, reason: from kotlin metadata */
    private final Lazy remoteCompanion = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda68
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.remoteCompanion_delegate$lambda$9(this.f$0);
        }
    });

    /* JADX INFO: renamed from: wechat$delegate, reason: from kotlin metadata */
    private final Lazy wechat = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda69
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.wechat_delegate$lambda$10(this.f$0);
        }
    });

    /* JADX INFO: renamed from: deviceAccess$delegate, reason: from kotlin metadata */
    private final Lazy deviceAccess = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda70
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.deviceAccess_delegate$lambda$12(this.f$0);
        }
    });

    /* JADX INFO: renamed from: mcp$delegate, reason: from kotlin metadata */
    private final Lazy mcp = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda11
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.mcp_delegate$lambda$18(this.f$0);
        }
    });

    /* JADX INFO: renamed from: childRuns$delegate, reason: from kotlin metadata */
    private final Lazy childRuns = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda12
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.childRuns_delegate$lambda$19(this.f$0);
        }
    });

    /* JADX INFO: renamed from: mcpServers$delegate, reason: from kotlin metadata */
    private final Lazy mcpServers = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda13
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.mcpServers_delegate$lambda$20(this.f$0);
        }
    });

    /* JADX INFO: renamed from: plugins$delegate, reason: from kotlin metadata */
    private final Lazy plugins = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda14
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.plugins_delegate$lambda$22(this.f$0);
        }
    });

    /* JADX INFO: renamed from: personas$delegate, reason: from kotlin metadata */
    private final Lazy personas = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda15
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.personas_delegate$lambda$23(this.f$0);
        }
    });

    /* JADX INFO: renamed from: pageKeeper$delegate, reason: from kotlin metadata */
    private final Lazy pageKeeper = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda16
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.pageKeeper_delegate$lambda$27(this.f$0);
        }
    });

    /* JADX INFO: renamed from: memory$delegate, reason: from kotlin metadata */
    private final Lazy memory = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda17
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.memory_delegate$lambda$28(this.f$0);
        }
    });

    /* JADX INFO: renamed from: usage$delegate, reason: from kotlin metadata */
    private final Lazy usage = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda18
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.usage_delegate$lambda$29(this.f$0);
        }
    });

    /* JADX INFO: renamed from: providers$delegate, reason: from kotlin metadata */
    private final Lazy providers = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda20
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.providers_delegate$lambda$32(this.f$0);
        }
    });

    /* JADX INFO: renamed from: speech$delegate, reason: from kotlin metadata */
    private final Lazy speech = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda21
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.speech_delegate$lambda$33(this.f$0);
        }
    });

    /* JADX INFO: renamed from: voice$delegate, reason: from kotlin metadata */
    private final Lazy voice = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda23
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.voice_delegate$lambda$34(this.f$0);
        }
    });

    /* JADX INFO: renamed from: chatGptSignIn$delegate, reason: from kotlin metadata */
    private final Lazy chatGptSignIn = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda24
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.chatGptSignIn_delegate$lambda$37(this.f$0);
        }
    });

    /* JADX INFO: renamed from: routes$delegate, reason: from kotlin metadata */
    private final Lazy routes = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda25
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.routes_delegate$lambda$38(this.f$0);
        }
    });

    /* JADX INFO: renamed from: taskRecovery$delegate, reason: from kotlin metadata */
    private final Lazy taskRecovery = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda26
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.taskRecovery_delegate$lambda$39(this.f$0);
        }
    });

    /* JADX INFO: renamed from: runStore$delegate, reason: from kotlin metadata */
    private final Lazy runStore = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda27
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.runStore_delegate$lambda$40(this.f$0);
        }
    });

    /* JADX INFO: renamed from: outbox$delegate, reason: from kotlin metadata */
    private final Lazy outbox = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda28
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.outbox_delegate$lambda$41(this.f$0);
        }
    });

    /* JADX INFO: renamed from: followUpQueue$delegate, reason: from kotlin metadata */
    private final Lazy followUpQueue = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda29
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.followUpQueue_delegate$lambda$42(this.f$0);
        }
    });

    /* JADX INFO: renamed from: runRecovery$delegate, reason: from kotlin metadata */
    private final Lazy runRecovery = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda31
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.runRecovery_delegate$lambda$46(this.f$0);
        }
    });

    /* JADX INFO: renamed from: webSites$delegate, reason: from kotlin metadata */
    private final Lazy webSites = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda32
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.webSites_delegate$lambda$47(this.f$0);
        }
    });
    private final SandboxTree sandboxTree = new SandboxTree();
    private final TaskEnvironment tasks = new TaskEnvironment();

    /* JADX INFO: renamed from: sandboxState$delegate, reason: from kotlin metadata */
    private final Lazy sandboxState = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda33
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.sandboxState_delegate$lambda$48(this.f$0);
        }
    });

    /* JADX INFO: renamed from: conversations$delegate, reason: from kotlin metadata */
    private final Lazy conversations = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda35
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.conversations_delegate$lambda$49(this.f$0);
        }
    });

    /* JADX INFO: renamed from: ownerQuestions$delegate, reason: from kotlin metadata */
    private final Lazy ownerQuestions = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda36
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.ownerQuestions_delegate$lambda$54(this.f$0);
        }
    });

    /* JADX INFO: renamed from: projects$delegate, reason: from kotlin metadata */
    private final Lazy projects = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda37
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.projects_delegate$lambda$55(this.f$0);
        }
    });

    /* JADX INFO: renamed from: workspaceResolver$delegate, reason: from kotlin metadata */
    private final Lazy workspaceResolver = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda38
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.workspaceResolver_delegate$lambda$56(this.f$0);
        }
    });

    /* JADX INFO: renamed from: sharedDrafts$delegate, reason: from kotlin metadata */
    private final Lazy sharedDrafts = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda39
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.sharedDrafts_delegate$lambda$57(this.f$0);
        }
    });

    /* JADX INFO: renamed from: terminals$delegate, reason: from kotlin metadata */
    private final Lazy terminals = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda40
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.terminals_delegate$lambda$58(this.f$0);
        }
    });

    /* JADX INFO: renamed from: projectDeleter$delegate, reason: from kotlin metadata */
    private final Lazy projectDeleter = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda42
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.projectDeleter_delegate$lambda$66(this.f$0);
        }
    });
    private final Lazy<DeskRegistry> deskRegistry = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda43
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.deskRegistry$lambda$67(this.f$0);
        }
    });
    private final Function2<String, TaskState, Boolean> deskReportsEnding = new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda44
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(MikaApp.deskReportsEnding$lambda$68(this.f$0, (String) obj, (TaskState) obj2));
        }
    };

    /* JADX INFO: renamed from: conversationDeleter$delegate, reason: from kotlin metadata */
    private final Lazy conversationDeleter = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda45
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.conversationDeleter_delegate$lambda$77(this.f$0);
        }
    });

    /* JADX INFO: renamed from: userScreens$delegate, reason: from kotlin metadata */
    private final Lazy userScreens = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda47
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.userScreens_delegate$lambda$78(this.f$0);
        }
    });

    /* JADX INFO: renamed from: approvals$delegate, reason: from kotlin metadata */
    private final Lazy approvals = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda48
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.approvals_delegate$lambda$79(this.f$0);
        }
    });

    /* JADX INFO: renamed from: appAccess$delegate, reason: from kotlin metadata */
    private final Lazy appAccess = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda49
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.appAccess_delegate$lambda$80(this.f$0);
        }
    });

    /* JADX INFO: renamed from: proactive$delegate, reason: from kotlin metadata */
    private final Lazy proactive = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda50
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.proactive_delegate$lambda$89(this.f$0);
        }
    });

    /* JADX INFO: renamed from: recommendedTasks$delegate, reason: from kotlin metadata */
    private final Lazy recommendedTasks = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda51
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.recommendedTasks_delegate$lambda$90(this.f$0);
        }
    });

    /* JADX INFO: renamed from: savedChecklists$delegate, reason: from kotlin metadata */
    private final Lazy savedChecklists = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda53
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.savedChecklists_delegate$lambda$91(this.f$0);
        }
    });

    /* JADX INFO: renamed from: approvalControl$delegate, reason: from kotlin metadata */
    private final Lazy approvalControl = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda54
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.approvalControl_delegate$lambda$92(this.f$0);
        }
    });
    private final TaskCenterState taskState = new TaskCenterState();

    /* JADX INFO: renamed from: personal$delegate, reason: from kotlin metadata */
    private final Lazy personal = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda55
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.personal_delegate$lambda$93(this.f$0);
        }
    });
    private final AppForeground foreground = new AppForeground();
    private final SelfUi selfUi = new SelfUi();

    /* JADX INFO: renamed from: updateMirrors$delegate, reason: from kotlin metadata */
    private final Lazy updateMirrors = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda56
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.updateMirrors_delegate$lambda$94(this.f$0);
        }
    });

    /* JADX INFO: renamed from: updates$delegate, reason: from kotlin metadata */
    private final Lazy updates = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda57
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.updates_delegate$lambda$95(this.f$0);
        }
    });

    /* JADX INFO: renamed from: apkUpdater$delegate, reason: from kotlin metadata */
    private final Lazy apkUpdater = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda59
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.apkUpdater_delegate$lambda$96(this.f$0);
        }
    });

    /* JADX INFO: renamed from: automaticUpdates$delegate, reason: from kotlin metadata */
    private final Lazy automaticUpdates = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda60
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.automaticUpdates_delegate$lambda$97(this.f$0);
        }
    });

    /* JADX INFO: renamed from: capsule$delegate, reason: from kotlin metadata */
    private final Lazy capsule = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda61
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.capsule_delegate$lambda$98(this.f$0);
        }
    });

    /* JADX INFO: renamed from: voicePlayer$delegate, reason: from kotlin metadata */
    private final Lazy voicePlayer = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda62
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.voicePlayer_delegate$lambda$99(this.f$0);
        }
    });

    /* JADX INFO: renamed from: voiceSettings$delegate, reason: from kotlin metadata */
    private final Lazy voiceSettings = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda64
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.voiceSettings_delegate$lambda$100(this.f$0);
        }
    });

    /* JADX INFO: renamed from: chat$delegate, reason: from kotlin metadata */
    private final Lazy chat = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda65
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MikaApp.chat_delegate$lambda$126(this.f$0);
        }
    });

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$playWorkspaceAudio$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp", f = "MikaApp.kt", i = {0}, l = {450, 458}, m = "playWorkspaceAudio", n = {"path"}, s = {"L$0"})
    static final class C07901 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C07901(Continuation<? super C07901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MikaApp.this.playWorkspaceAudio(null, null, this);
        }
    }

    /* JADX INFO: renamed from: getAppScope, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PhoneServices phone_delegate$lambda$0(MikaApp mikaApp) {
        return new PhoneServices(mikaApp);
    }

    @Override // com.wangzan101.mika.cap.phone.PhoneServices.Owner
    public PhoneServices getPhone() {
        return (PhoneServices) this.phone.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebDevtools webDevtools_delegate$lambda$1(MikaApp mikaApp) {
        return new WebDevtools(new MikaApp$webDevtools$2$1(mikaApp.getPhone().getHub()));
    }

    @Override // com.wangzan101.mika.cap.web.WebOwner
    public WebDevtools getWebDevtools() {
        return (WebDevtools) this.webDevtools.getValue();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ResourceScheduler getResources() {
        return this.resources;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailedTraces detailedTraces_delegate$lambda$2(MikaApp mikaApp) {
        return new DetailedTraces(mikaApp);
    }

    public final DetailedTraces getDetailedTraces() {
        return (DetailedTraces) this.detailedTraces.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteTaskHub remoteTasks_delegate$lambda$3(MikaApp mikaApp) {
        return new RemoteTaskHub(mikaApp, null, null, 6, null);
    }

    public final RemoteTaskHub getRemoteTasks() {
        return (RemoteTaskHub) this.remoteTasks.getValue();
    }

    public final void workflowInterrupted$app_release(String attemptId) {
        Intrinsics.checkNotNullParameter(attemptId, "attemptId");
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new MikaApp$workflowInterrupted$1(this, attemptId, null), 2, null);
    }

    public final WorkflowRuntime getWorkflows() {
        return (WorkflowRuntime) this.workflows.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkflowRuntime workflows_delegate$lambda$5(final MikaApp mikaApp) {
        return new WorkflowRuntime(new WorkflowStore(new File(mikaApp.getFilesDir(), WorkflowStore.FILE), KeyCipherKt.KeystoreKeyCipher("mika-workflows"), null, 4, null), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda95
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.workflows_delegate$lambda$5$lambda$4(this.f$0, (WorkflowDispatch) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit workflows_delegate$lambda$5$lambda$4(MikaApp mikaApp, WorkflowDispatch dispatch) {
        Intrinsics.checkNotNullParameter(dispatch, "dispatch");
        TaskService.INSTANCE.startWorkflow(mikaApp, dispatch.getAttemptId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CallRuntime callRuntime$lambda$6(MikaApp mikaApp) {
        return new CallRuntime(mikaApp);
    }

    public final CallRuntime getCalls() {
        return this.callRuntime.getValue();
    }

    public final CallRuntime getRunningCalls$app_release() {
        if (this.callRuntime.isInitialized()) {
            return getCalls();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidPhoneCallPort callPort_delegate$lambda$7(MikaApp mikaApp) {
        return new AndroidPhoneCallPort(mikaApp.getCalls());
    }

    public final AndroidPhoneCallPort getCallPort() {
        return (AndroidPhoneCallPort) this.callPort.getValue();
    }

    public final RemoteConversationReader getRemoteCompanion() {
        return (RemoteConversationReader) this.remoteCompanion.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RemoteConversationReader remoteCompanion_delegate$lambda$9(final MikaApp mikaApp) {
        return new RemoteConversationReader(mikaApp.getConversations(), new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda52
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.remoteCompanion_delegate$lambda$9$lambda$8(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List remoteCompanion_delegate$lambda$9$lambda$8(MikaApp mikaApp) {
        return mikaApp.taskState.getRuns().getValue();
    }

    public final WechatRuntime getWechat() {
        return (WechatRuntime) this.wechat.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WechatRuntime wechat_delegate$lambda$10(MikaApp mikaApp) {
        return new WechatRuntime(mikaApp, new WechatStore(new File(mikaApp.getFilesDir(), WechatChannel.ID), KeyCipherKt.KeystoreKeyCipher("mika-wechat-account"), null, 4, null), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidDeviceAccess deviceAccess_delegate$lambda$12(final MikaApp mikaApp) {
        return new AndroidDeviceAccess(mikaApp, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.deviceAccess_delegate$lambda$12$lambda$11(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IMikaShell deviceAccess_delegate$lambda$12$lambda$11(MikaApp mikaApp) {
        return mikaApp.getPhone().getHub().getShell().getValue();
    }

    public final AndroidDeviceAccess getDeviceAccess() {
        return (AndroidDeviceAccess) this.deviceAccess.getValue();
    }

    public final McpRuntime getMcp() {
        return (McpRuntime) this.mcp.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final McpRuntime mcp_delegate$lambda$18(final MikaApp mikaApp) {
        File file = new File(mikaApp.getFilesDir(), "settings");
        final McpSettings mcpSettings = new McpSettings(file, KeyCipherKt.KeystoreKeyCipher("mika-mcp-token"), null, 4, null);
        MikaApp mikaApp2 = mikaApp;
        return new McpRuntime(mikaApp2, mcpSettings, new McpUsbSettings(file, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.mcp_delegate$lambda$18$lambda$15(this.f$0);
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda41
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.mcp_delegate$lambda$18$lambda$17(this.f$0);
            }
        }, null, new MikaApp$mcp$2$3(mikaApp.getRemoteTasks()), 8, null), mikaApp.getRemoteTasks(), mikaApp.getDeviceAccess(), new RelaySettings(file, KeyCipherKt.KeystoreKeyCipher("mika-remote-relay")), new PhoneHistory(mikaApp.getConversations(), new RunStore(mikaApp2, 0, 2, null), mikaApp.getDetailedTraces().getStore(), new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MikaApp.mcp_delegate$lambda$18$lambda$13(mcpSettings));
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.mcp_delegate$lambda$18$lambda$14(this.f$0);
            }
        }), mikaApp.getCallPort(), mikaApp.getRemoteCompanion());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mcp_delegate$lambda$18$lambda$13(McpSettings mcpSettings) {
        return mcpSettings.getHistoryEnabled().getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List mcp_delegate$lambda$18$lambda$14(MikaApp mikaApp) {
        return mikaApp.getRemoteTasks().list(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mcp_delegate$lambda$18$lambda$15(MikaApp mikaApp) {
        String string = Settings.Global.getString(mikaApp.getContentResolver(), "boot_count");
        return string == null ? AbstractJsonLexerKt.NULL : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File mcp_delegate$lambda$18$lambda$17(MikaApp mikaApp) {
        File externalFilesDir = mikaApp.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return new File(externalFilesDir, McpUsb.INFO_FILE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileChildRunStore childRuns_delegate$lambda$19(MikaApp mikaApp) {
        return new FileChildRunStore(new File(mikaApp.getFilesDir(), "children-v3.json"));
    }

    public final FileChildRunStore getChildRuns() {
        return (FileChildRunStore) this.childRuns.getValue();
    }

    public final McpServerStore getMcpServers() {
        return (McpServerStore) this.mcpServers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final McpServerStore mcpServers_delegate$lambda$20(MikaApp mikaApp) {
        MikaApp mikaApp2 = mikaApp;
        return new McpServerStore(new File(mikaApp.getFilesDir(), "settings"), KeyCipherKt.KeystoreKeyCipher("mika-mcp-servers"), null, new MikaApp$mcpServers$2$1(mikaApp), McpCatalogAssets.INSTANCE.load(mikaApp2), new McpPackageManager(new AndroidSandbox(mikaApp2, SandboxState.INSTANCE.get(mikaApp2), null, 4, null), null, 2, 0 == true ? 1 : 0), null, 68, null);
    }

    public final PluginRegistry getPlugins() {
        return (PluginRegistry) this.plugins.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PluginRegistry plugins_delegate$lambda$22(MikaApp mikaApp) {
        File filesDir = mikaApp.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        return new PluginRegistry(filesDir, mikaApp.scope, null, new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda63
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.plugins_delegate$lambda$22$lambda$21((String) obj, (Throwable) obj2);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit plugins_delegate$lambda$22$lambda$21(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.w("MikaPlugin", msg, th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonaStore personas_delegate$lambda$23(MikaApp mikaApp) {
        return new PersonaStore(new File(mikaApp.getFilesDir(), "settings"));
    }

    public final PersonaStore getPersonas() {
        return (PersonaStore) this.personas.getValue();
    }

    @Override // com.wangzan101.mika.cap.web.WebOwner
    public TabBudget getTabBudget() {
        return this.resources.getTabBudget();
    }

    @Override // com.wangzan101.mika.cap.web.WebOwner
    public PageKeeper getPageKeeper() {
        return (PageKeeper) this.pageKeeper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PageKeeper pageKeeper_delegate$lambda$27(final MikaApp mikaApp) {
        PageKeeper pageKeeper = new PageKeeper(mikaApp, mikaApp.getTabBudget(), null, 4, null);
        pageKeeper.setOnClosed(new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.pageKeeper_delegate$lambda$27$lambda$26$lambda$25(this.f$0, (KeptPage) obj, (KeptPageClose) obj2);
            }
        });
        return pageKeeper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pageKeeper_delegate$lambda$27$lambda$26$lambda$25(MikaApp mikaApp, KeptPage p, KeptPageClose reason) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String runId = p.getRunId();
        if (runId != null) {
            BuildersKt__Builders_commonKt.launch$default(mikaApp.scope, Dispatchers.getIO(), null, new MikaApp$pageKeeper$2$1$1$1$1(mikaApp, p, runId, reason, null), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemoryRuntime memory_delegate$lambda$28(MikaApp mikaApp) {
        return new MemoryRuntime(mikaApp);
    }

    @Override // com.wangzan101.mika.memory.MemoryRuntime.Owner
    public MemoryRuntime getMemory() {
        return (MemoryRuntime) this.memory.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageLedger usage_delegate$lambda$29(MikaApp mikaApp) {
        return new UsageLedger(new File(mikaApp.getFilesDir(), "usage-v1.json"), null, 0L, 0, null, 30, null);
    }

    public final UsageLedger getUsage() {
        return (UsageLedger) this.usage.getValue();
    }

    @Override // com.wangzan101.mika.settings.ProviderStore.Owner
    public ProviderStore getProviders() {
        return (ProviderStore) this.providers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderStore providers_delegate$lambda$32(final MikaApp mikaApp) {
        ProviderStore providerStoreCreate = ProviderStore.INSTANCE.create(mikaApp, mikaApp.getUsage(), "Mika/0.1.51", new MikaApp$providers$2$1(mikaApp.getUsage()), new MikaApp$providers$2$2(mikaApp.getUsage()), new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(MikaApp.providers_delegate$lambda$32$lambda$30(this.f$0));
            }
        }, new MikaApp$providers$2$4(mikaApp.getUsage()));
        mikaApp.getVoiceSettings().reconcileTtsChoice$app_release(providerStoreCreate);
        BuildersKt__Builders_commonKt.launch$default(mikaApp.scope, Dispatchers.getMain().getImmediate(), null, new MikaApp$providers$2$5$1(providerStoreCreate, mikaApp, null), 2, null);
        return providerStoreCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long providers_delegate$lambda$32$lambda$30(MikaApp mikaApp) {
        return FeatureFlags.INSTANCE.get(mikaApp).proactiveDailyTokenBudget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeechSettings speech_delegate$lambda$33(MikaApp mikaApp) {
        return SpeechSettings.INSTANCE.get(mikaApp);
    }

    public final SpeechSettings getSpeech() {
        return (SpeechSettings) this.speech.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceInput voice_delegate$lambda$34(MikaApp mikaApp) {
        return new VoiceInput(mikaApp, mikaApp.getSpeech(), mikaApp.getProviders(), null, null, null, null, 120, null);
    }

    public final VoiceInput getVoice() {
        return (VoiceInput) this.voice.getValue();
    }

    public final ChatGptSignIns getChatGptSignIn() {
        return (ChatGptSignIns) this.chatGptSignIn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatGptSignIns chatGptSignIn_delegate$lambda$37(final MikaApp mikaApp) {
        return new ChatGptSignIns(mikaApp.scope, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda71
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.chatGptSignIn_delegate$lambda$37$lambda$35(this.f$0);
            }
        }, new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda72
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.chatGptSignIn_delegate$lambda$37$lambda$36((String) obj, (Throwable) obj2);
            }
        }, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chatGptSignIn_delegate$lambda$37$lambda$35(MikaApp mikaApp) {
        ChatGptSignInService.INSTANCE.start(mikaApp);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chatGptSignIn_delegate$lambda$37$lambda$36(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        Log.w("MikaChatGpt", msg, e);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileRouteStore routes_delegate$lambda$38(MikaApp mikaApp) {
        return FileRouteStore.INSTANCE.create(mikaApp);
    }

    @Override // com.wangzan101.mika.knowledge.FileRouteStore.Owner
    public FileRouteStore getRoutes() {
        return (FileRouteStore) this.routes.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TaskRecovery taskRecovery_delegate$lambda$39(MikaApp mikaApp) {
        return new TaskRecovery(mikaApp, mikaApp.getPhone().getSharedShell());
    }

    @Override // com.wangzan101.mika.task.TaskRecovery.Owner
    public TaskRecovery getTaskRecovery() {
        return (TaskRecovery) this.taskRecovery.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileRunStateStore runStore_delegate$lambda$40(MikaApp mikaApp) {
        return new FileRunStateStore(new File(mikaApp.getFilesDir(), "runs-v3.json"));
    }

    public final com.wangzan101.mika.core.run.RunStore getRunStore() {
        return (com.wangzan101.mika.core.run.RunStore) this.runStore.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Outbox outbox_delegate$lambda$41(MikaApp mikaApp) {
        return new Outbox(new FileOutboxStore(new File(mikaApp.getFilesDir(), "outbox-v3.json")));
    }

    public final Outbox getOutbox() {
        return (Outbox) this.outbox.getValue();
    }

    public final FollowUpQueue getFollowUpQueue() {
        return (FollowUpQueue) this.followUpQueue.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FollowUpQueue followUpQueue_delegate$lambda$42(MikaApp mikaApp) {
        return new FollowUpQueue(new FileFollowUpQueueStore(new File(mikaApp.getFilesDir(), "followups-v1.json")));
    }

    public final RunRecovery getRunRecovery() {
        return (RunRecovery) this.runRecovery.getValue();
    }

    private static final LocalChannel runRecovery_delegate$lambda$46$localChannel(MikaApp mikaApp, boolean z) {
        return new LocalChannel(new MikaApp$runRecovery$2$localChannel$1(mikaApp, z, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final RunRecovery runRecovery_delegate$lambda$46(final MikaApp mikaApp) {
        final LocalChannel localChannelRunRecovery_delegate$lambda$46$localChannel = runRecovery_delegate$lambda$46$localChannel(mikaApp, false);
        int i = 2;
        return new RunRecovery(mikaApp.getRunStore(), mikaApp.getOutbox(), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.runRecovery_delegate$lambda$46$lambda$43(localChannelRunRecovery_delegate$lambda$46$localChannel, mikaApp, (String) obj);
            }
        }, new TriggerOutcomes() { // from class: com.wangzan101.mika.MikaApp$runRecovery$2$2
            @Override // com.wangzan101.mika.task.TriggerOutcomes
            public void interrupted(String key, String reason) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(reason, "reason");
                TriggerRuntime.INSTANCE.interrupted(this.$app, key, reason);
            }

            @Override // com.wangzan101.mika.task.TriggerOutcomes
            public void delivered(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                TriggerRuntime.INSTANCE.delivered(this.$app, key);
            }

            @Override // com.wangzan101.mika.task.TriggerOutcomes
            public void actionFailed(String key, String reason) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(reason, "reason");
                TriggerRuntime.INSTANCE.actionFailed(this.$app, key, reason);
            }
        }, mikaApp.getConversations(), mikaApp.scope, new RunStore(mikaApp, 0, i, 0 == true ? 1 : 0).reader(), new MikaApp$runRecovery$2$3(new ToolLabels(TaskToolsKt.knownTools(), null, i, 0 == true ? 1 : 0)), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.runRecovery_delegate$lambda$46$lambda$44(this.f$0, (String) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.runRecovery_delegate$lambda$46$lambda$45(this.f$0);
            }
        }, runRecovery_delegate$lambda$46$localChannel(mikaApp, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Channel runRecovery_delegate$lambda$46$lambda$43(LocalChannel localChannel, MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Channel channelChannelFor = localChannel;
        if (!Intrinsics.areEqual(id, "local")) {
            channelChannelFor = mikaApp.getWechat().channelFor(id);
        }
        return channelChannelFor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String runRecovery_delegate$lambda$46$lambda$44(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(mikaApp, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String runRecovery_delegate$lambda$46$lambda$45(MikaApp mikaApp) {
        return AppLanguage.INSTANCE.resolved(mikaApp).getTag();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final SiteRegistry webSites_delegate$lambda$47(MikaApp mikaApp) {
        return new SiteRegistry(new File(mikaApp.getFilesDir(), "web"), null, 2, 0 == true ? 1 : 0);
    }

    @Override // com.wangzan101.mika.cap.web.WebOwner
    public SiteRegistry getWebSites() {
        return (SiteRegistry) this.webSites.getValue();
    }

    @Override // com.wangzan101.mika.cap.sandbox.SandboxOwner
    public SandboxTree getSandboxTree() {
        return this.sandboxTree;
    }

    @Override // com.wangzan101.mika.task.TaskEnvironment.Owner
    public TaskEnvironment getTasks() {
        return this.tasks;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SandboxState sandboxState_delegate$lambda$48(MikaApp mikaApp) {
        return new SandboxState(mikaApp);
    }

    @Override // com.wangzan101.mika.cap.sandbox.SandboxOwner
    public SandboxState getSandboxState() {
        return (SandboxState) this.sandboxState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationStore conversations_delegate$lambda$49(MikaApp mikaApp) {
        return new ConversationStore(mikaApp);
    }

    public final ConversationStore getConversations() {
        return (ConversationStore) this.conversations.getValue();
    }

    public final OwnerQuestions getOwnerQuestions() {
        return (OwnerQuestions) this.ownerQuestions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OwnerQuestions ownerQuestions_delegate$lambda$54(final MikaApp mikaApp) {
        final CoroutineDispatcher coroutineDispatcherLimitedParallelism$default = CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, null, 2, null);
        return new OwnerQuestions(new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda97
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.ownerQuestions_delegate$lambda$54$lambda$50(this.f$0, coroutineDispatcherLimitedParallelism$default, (String) obj, (Turn) obj2);
            }
        }, new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda98
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.ownerQuestions_delegate$lambda$54$lambda$51((String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda99
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.ownerQuestions_delegate$lambda$54$lambda$52();
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda100
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.ownerQuestions_delegate$lambda$54$lambda$53();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ownerQuestions_delegate$lambda$54$lambda$50(MikaApp mikaApp, CoroutineDispatcher coroutineDispatcher, String id, Turn turn) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(turn, "turn");
        BuildersKt__Builders_commonKt.launch$default(mikaApp.scope, coroutineDispatcher, null, new MikaApp$ownerQuestions$2$1$1(mikaApp, id, turn, null), 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ownerQuestions_delegate$lambda$54$lambda$51(String question, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(question, "question");
        String strTr = UiTextKt.tr(R.string.calls_owner_ask_line, question);
        if (z) {
            str = "";
        } else {
            str = StringUtils.LF + UiTextKt.tr(R.string.calls_owner_ask_notify_off, new Object[0]);
        }
        return strTr + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ownerQuestions_delegate$lambda$54$lambda$52() {
        return UiTextKt.tr(R.string.calls_owner_ask_answered, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ownerQuestions_delegate$lambda$54$lambda$53() {
        return UiTextKt.tr(R.string.calls_owner_ask_withdrawn, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProjectStore projects_delegate$lambda$55(MikaApp mikaApp) {
        return new ProjectStore(mikaApp);
    }

    public final ProjectStore getProjects() {
        return (ProjectStore) this.projects.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceResolver workspaceResolver_delegate$lambda$56(MikaApp mikaApp) {
        return new WorkspaceResolver(mikaApp.getConversations(), mikaApp.getProjects(), null, 4, null);
    }

    public final WorkspaceResolver getWorkspaceResolver() {
        return (WorkspaceResolver) this.workspaceResolver.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedDraftStore sharedDrafts_delegate$lambda$57(MikaApp mikaApp) {
        return new SharedDraftStore(new File(mikaApp.getFilesDir(), "shared-drafts"));
    }

    public final SharedDraftStore getSharedDrafts() {
        return (SharedDraftStore) this.sharedDrafts.getValue();
    }

    public final TerminalHub getTerminals() {
        return (TerminalHub) this.terminals.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TerminalHub terminals_delegate$lambda$58(MikaApp mikaApp) {
        return new TerminalHub(mikaApp, mikaApp.getConversations(), mikaApp.getProjects());
    }

    public final ProjectDeleter getProjectDeleter() {
        return (ProjectDeleter) this.projectDeleter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProjectDeleter projectDeleter_delegate$lambda$66(final MikaApp mikaApp) {
        return new ProjectDeleter(mikaApp.getProjects(), mikaApp.getConversations(), mikaApp.taskState.getActiveConversations(), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda92
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.projectDeleter_delegate$lambda$66$lambda$61(this.f$0, mikaApp, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda93
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.projectDeleter_delegate$lambda$66$lambda$64(this.f$0, (String) obj);
            }
        }, new MikaApp$projectDeleter$2$3(mikaApp, null), 0L, null, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda94
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.projectDeleter_delegate$lambda$66$lambda$65(this.f$0, (String) obj);
            }
        }, new MikaApp$projectDeleter$2$5(mikaApp, null), 192, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit projectDeleter_delegate$lambda$66$lambda$61(MikaApp mikaApp, MikaApp mikaApp2, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TaskRun> value = mikaApp.taskState.getRuns().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (Intrinsics.areEqual(((TaskRun) obj).getConversationId(), id)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TaskService.INSTANCE.cancel(mikaApp2, ((TaskRun) it.next()).getKey());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List projectDeleter_delegate$lambda$66$lambda$64(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TriggerDefinition> list = TriggerRuntime.INSTANCE.list(mikaApp);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((TriggerDefinition) obj).getThreadId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((TriggerDefinition) it.next()).getId());
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit projectDeleter_delegate$lambda$66$lambda$65(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (RemoteTaskService.INSTANCE.isConversation(id)) {
            mikaApp.getRemoteTasks().forget(id);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeskRegistry deskRegistry$lambda$67(MikaApp mikaApp) {
        return new DeskRegistry(mikaApp);
    }

    public final DeskRegistry getDesks() {
        return this.deskRegistry.getValue();
    }

    public final Function2<String, TaskState, Boolean> getDeskReportsEnding() {
        return this.deskReportsEnding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deskReportsEnding$lambda$68(MikaApp mikaApp, String runKey, TaskState end) {
        Intrinsics.checkNotNullParameter(runKey, "runKey");
        Intrinsics.checkNotNullParameter(end, "end");
        return mikaApp.deskRegistry.isInitialized() && mikaApp.getDesks().reportsEnding(runKey, end);
    }

    public final ConversationDeleter getConversationDeleter() {
        return (ConversationDeleter) this.conversationDeleter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationDeleter conversationDeleter_delegate$lambda$77(final MikaApp mikaApp) {
        return new ConversationDeleter(mikaApp.getConversations(), mikaApp.taskState.getActiveConversations(), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.conversationDeleter_delegate$lambda$77$lambda$71(this.f$0, mikaApp, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda96
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.conversationDeleter_delegate$lambda$77$lambda$74(this.f$0, (String) obj);
            }
        }, new MikaApp$conversationDeleter$2$3(mikaApp, null), 0L, null, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda107
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.conversationDeleter_delegate$lambda$77$lambda$75(this.f$0, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MikaApp.conversationDeleter_delegate$lambda$77$lambda$76(this.f$0, (String) obj));
            }
        }, new MikaApp$conversationDeleter$2$6(mikaApp, null), 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conversationDeleter_delegate$lambda$77$lambda$75(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (RemoteTaskService.INSTANCE.isConversation(id)) {
            mikaApp.getRemoteTasks().forget(id);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit conversationDeleter_delegate$lambda$77$lambda$71(MikaApp mikaApp, MikaApp mikaApp2, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TaskRun> value = mikaApp.taskState.getRuns().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (Intrinsics.areEqual(((TaskRun) obj).getConversationId(), id)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TaskService.INSTANCE.cancel(mikaApp2, ((TaskRun) it.next()).getKey());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List conversationDeleter_delegate$lambda$77$lambda$74(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<TriggerDefinition> list = TriggerRuntime.INSTANCE.list(mikaApp);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((TriggerDefinition) obj).getThreadId(), id)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((TriggerDefinition) it.next()).getId());
        }
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean conversationDeleter_delegate$lambda$77$lambda$76(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return mikaApp.getWorkspaceResolver().isShared(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserScreenFiles userScreens_delegate$lambda$78(MikaApp mikaApp) {
        return new UserScreenFiles(mikaApp);
    }

    public final UserScreenFiles getUserScreens() {
        return (UserScreenFiles) this.userScreens.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApprovalStore approvals_delegate$lambda$79(MikaApp mikaApp) {
        return new ApprovalStore(new File(mikaApp.getFilesDir(), "approvals.json"));
    }

    public final ApprovalStore getApprovals() {
        return (ApprovalStore) this.approvals.getValue();
    }

    public final AppAccessStore getAppAccess() {
        return (AppAccessStore) this.appAccess.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppAccessStore appAccess_delegate$lambda$80(MikaApp mikaApp) {
        return new AppAccessStore(new File(mikaApp.getFilesDir(), "app-access.json"));
    }

    public final ProactiveRuntime getProactive() {
        return (ProactiveRuntime) this.proactive.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProactiveRuntime proactive_delegate$lambda$89(final MikaApp mikaApp) {
        Function0<AppGate> function0 = new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda102
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.proactive_delegate$lambda$89$lambda$81(this.f$0);
            }
        };
        final StateFlow<AppAccessState> state = mikaApp.getAppAccess().getState();
        return ProactiveRuntime.INSTANCE.create(mikaApp, function0, FlowKt.distinctUntilChanged(new Flow<AppGate>() { // from class: com.wangzan101.mika.MikaApp$proactive_delegate$lambda$89$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super AppGate> flowCollector, Continuation continuation) {
                Object objCollect = state.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$proactive_delegate$lambda$89$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$proactive_delegate$lambda$89$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.MikaApp$proactive_delegate$lambda$89$$inlined$map$1$2", f = "MikaApp.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        AppGate appGateOf = AppGate.INSTANCE.of((AppAccessState) obj);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(appGateOf, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }), new TriageHooks(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda103
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.proactive_delegate$lambda$89$lambda$83(this.f$0);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda104
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.proactive_delegate$lambda$89$lambda$84(this.f$0, (ProactiveCall) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda105
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(MikaApp.proactive_delegate$lambda$89$lambda$85(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda106
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(MikaApp.proactive_delegate$lambda$89$lambda$86(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.proactive_delegate$lambda$89$lambda$87(this.f$0);
            }
        }, mikaApp.taskState.getBusy()), new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.proactive_delegate$lambda$89$lambda$88(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppGate proactive_delegate$lambda$89$lambda$81(MikaApp mikaApp) {
        return AppGate.INSTANCE.of(mikaApp.getAppAccess().current());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TriageTarget proactive_delegate$lambda$89$lambda$83(MikaApp mikaApp) {
        return ProviderServicesKt.proactiveTarget(mikaApp.getProviders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TargetedModel proactive_delegate$lambda$89$lambda$84(MikaApp mikaApp, ProactiveCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return ProviderServicesKt.m8393proactiveTargetedp1OjvMs$default(mikaApp.getProviders(), call, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long proactive_delegate$lambda$89$lambda$85(MikaApp mikaApp) {
        return mikaApp.getUsage().proactiveTokensToday();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long proactive_delegate$lambda$89$lambda$86(MikaApp mikaApp) {
        return mikaApp.getUsage().proactiveCallsToday();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow proactive_delegate$lambda$89$lambda$87(MikaApp mikaApp) {
        return mikaApp.getUsage().getVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShellCommandRunner proactive_delegate$lambda$89$lambda$88(MikaApp mikaApp) {
        return mikaApp.getPhone().getShellManager().getCommandRunner();
    }

    public final RecommendedTaskStore getRecommendedTasks() {
        return (RecommendedTaskStore) this.recommendedTasks.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final RecommendedTaskStore recommendedTasks_delegate$lambda$90(MikaApp mikaApp) {
        return new RecommendedTaskStore(new File(mikaApp.getFilesDir(), RecommendedTaskStore.FILE), null, 2, 0 == true ? 1 : 0);
    }

    public final SavedChecklistStore getSavedChecklists() {
        return (SavedChecklistStore) this.savedChecklists.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SavedChecklistStore savedChecklists_delegate$lambda$91(MikaApp mikaApp) {
        return new SavedChecklistStore(new File(mikaApp.getFilesDir(), SavedChecklistStore.FILE), KeyCipherKt.KeystoreKeyCipher("mika-saved-checklists"), null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApprovalControl approvalControl_delegate$lambda$92(MikaApp mikaApp) {
        return new ApprovalControl(mikaApp.getApprovals());
    }

    public final ApprovalControl getApprovalControl() {
        return (ApprovalControl) this.approvalControl.getValue();
    }

    public final TaskCenterState getTaskState() {
        return this.taskState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalRuntime personal_delegate$lambda$93(MikaApp mikaApp) {
        return new PersonalRuntime(mikaApp);
    }

    public final PersonalRuntime getPersonal() {
        return (PersonalRuntime) this.personal.getValue();
    }

    public final AppForeground getForeground() {
        return this.foreground;
    }

    public final SelfUi getSelfUi() {
        return this.selfUi;
    }

    public final UpdateMirrorStore getUpdateMirrors() {
        return (UpdateMirrorStore) this.updateMirrors.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final UpdateMirrorStore updateMirrors_delegate$lambda$94(MikaApp mikaApp) {
        return new UpdateMirrorStore(new File(mikaApp.getFilesDir(), UpdateMirrorStore.FILE), null, 2, 0 == true ? 1 : 0);
    }

    public final UpdateChecker getUpdates() {
        return (UpdateChecker) this.updates.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UpdateChecker updates_delegate$lambda$95(MikaApp mikaApp) {
        File file = new File(mikaApp.getFilesDir(), "update-v1.json");
        MikaApp$updates$2$1 mikaApp$updates$2$1 = new MikaApp$updates$2$1(mikaApp.getUpdateMirrors());
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        return new UpdateChecker(file, BuildConfig.VERSION_NAME, null, null, null, mikaApp$updates$2$1, null, null, ArraysKt.toList(SUPPORTED_ABIS), MikaMotion.PAGE_MS, null);
    }

    public final ApkUpdater getApkUpdater$app_release() {
        return (ApkUpdater) this.apkUpdater.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApkUpdater apkUpdater_delegate$lambda$96(MikaApp mikaApp) {
        return new ApkUpdater(mikaApp, null, new MikaApp$apkUpdater$2$1(mikaApp.getUpdateMirrors()), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AutomaticUpdates automaticUpdates_delegate$lambda$97(MikaApp mikaApp) {
        return new AutomaticUpdates(mikaApp, mikaApp.getApkUpdater$app_release());
    }

    public final AutomaticUpdates getAutomaticUpdates$app_release() {
        return (AutomaticUpdates) this.automaticUpdates.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CapsuleController capsule_delegate$lambda$98(MikaApp mikaApp) {
        return new CapsuleController(mikaApp, mikaApp.taskState, mikaApp.foreground, mikaApp.resources.getTakeoverQueue());
    }

    public final CapsuleController getCapsule() {
        return (CapsuleController) this.capsule.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoicePlayer voicePlayer_delegate$lambda$99(MikaApp mikaApp) {
        return new VoicePlayer(mikaApp);
    }

    public final VoicePlayer getVoicePlayer() {
        return (VoicePlayer) this.voicePlayer.getValue();
    }

    @Override // com.wangzan101.mika.settings.VoiceSettings.Owner
    public VoiceSettings getVoiceSettings() {
        return (VoiceSettings) this.voiceSettings.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettings voiceSettings_delegate$lambda$100(MikaApp mikaApp) {
        SharedPreferences sharedPreferences = mikaApp.getSharedPreferences(FeatureFlags.PREFS, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return new VoiceSettings(sharedPreferences);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object playWorkspaceAudio(String str, String str2, Continuation<? super Unit> continuation) {
        C07901 c07901;
        String str3 = str2;
        if (continuation instanceof C07901) {
            c07901 = (C07901) continuation;
            if ((c07901.label & Integer.MIN_VALUE) != 0) {
                c07901.label -= Integer.MIN_VALUE;
            } else {
                c07901 = new C07901(continuation);
            }
        } else {
            c07901 = new C07901(continuation);
        }
        Object objShared = c07901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c07901.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objShared);
            if (!StringsKt.startsWith$default(str3, WebLimitsKt.WORKSPACE_PREFIX, false, 2, (Object) null)) {
                return Unit.INSTANCE;
            }
            String strRemovePrefix = StringsKt.removePrefix(str3, (CharSequence) WebLimitsKt.WORKSPACE_PREFIX);
            String str4 = strRemovePrefix;
            if (str4.length() != 0) {
                List<String> listSplit$default = StringsKt.split$default((CharSequence) str4, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
                if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                    for (String str5 : listSplit$default) {
                        if (str5.length() != 0 && !Intrinsics.areEqual(str5, ".") && !Intrinsics.areEqual(str5, "..")) {
                        }
                    }
                }
                SandboxDirs sandboxDirs = new SandboxDirs(this);
                WorkspaceKey workspaceKeyResolve = getWorkspaceResolver().resolve(str);
                SandboxTree tree = sandboxDirs.getTree();
                MikaApp$playWorkspaceAudio$bytes$1 mikaApp$playWorkspaceAudio$bytes$1 = new MikaApp$playWorkspaceAudio$bytes$1(sandboxDirs, workspaceKeyResolve, strRemovePrefix, null);
                c07901.L$0 = str3;
                c07901.label = 1;
                objShared = tree.shared(mikaApp$playWorkspaceAudio$bytes$1, c07901);
                if (objShared == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i == 1) {
            str3 = (String) c07901.L$0;
            ResultKt.throwOnFailure(objShared);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objShared);
        }
        return Unit.INSTANCE;
        byte[] bArr = (byte[]) objShared;
        if (bArr == null) {
            return Unit.INSTANCE;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = StringsKt.substringAfterLast(str3, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "audio/wav";
        } else {
            if (!StringsKt.startsWith$default(mimeTypeFromExtension, "audio/", false, 2, (Object) null)) {
                mimeTypeFromExtension = null;
            }
            if (mimeTypeFromExtension == null) {
                mimeTypeFromExtension = "audio/wav";
            }
        }
        VoicePlayer voicePlayer = getVoicePlayer();
        c07901.L$0 = null;
        c07901.label = 2;
        if (voicePlayer.play(bArr, mimeTypeFromExtension, c07901) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object speak$app_release$default(MikaApp mikaApp, String str, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = new MikaApp$speak$2(mikaApp, null);
        }
        return mikaApp.speak$app_release(str, function2, continuation);
    }

    public final Object speak$app_release(String str, Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objInvoke = function2.invoke(str, continuation);
        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public final TeachRuntime getTeach() {
        TeachRuntime teachRuntime = this.teach;
        if (teachRuntime != null) {
            return teachRuntime;
        }
        Intrinsics.throwUninitializedPropertyAccessException("teach");
        return null;
    }

    public final boolean getTeachReady() {
        return this.teach != null;
    }

    public final ChatViewModel getChat() {
        return (ChatViewModel) this.chat.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatViewModel chat_delegate$lambda$126(final MikaApp mikaApp) {
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        StateFlow<TaskState> state = mikaApp.taskState.getState();
        StateFlow<Takeover.Stage> takeoverStage = mikaApp.taskState.getTakeoverStage();
        TaskActions taskActions = new TaskActions() { // from class: com.wangzan101.mika.MikaApp$chat$2$1
            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void start(String goal, String conversationId) {
                Intrinsics.checkNotNullParameter(goal, "goal");
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                TaskService.INSTANCE.start(this.$app, goal, (16 & 4) != 0 ? null : conversationId, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void steer(String conversationId, String messageId, String text) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                Intrinsics.checkNotNullParameter(text, "text");
                TaskService.INSTANCE.start(this.$app, text, (16 & 4) != 0 ? null : conversationId, (16 & 8) != 0 ? null : messageId, (16 & 16) != 0 ? null : null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public boolean enqueueFollowUp(String conversationId, String messageId, String text, boolean startIfIdle) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                Intrinsics.checkNotNullParameter(text, "text");
                return TaskService.Companion.enqueueFollowUp$default(TaskService.INSTANCE, this.$app, conversationId, messageId, text, null, startIfIdle, 16, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public boolean cancelFollowUp(String conversationId, String messageId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                return this.$app.getFollowUpQueue().cancel(messageId) != null;
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void drainFollowUps(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                TaskService.INSTANCE.drainFollowUps(this.$app, conversationId);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public boolean withdrawSteer(String conversationId, String messageId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                TaskRun taskRunRun = mikaApp.getTaskState().run(conversationId);
                if (taskRunRun != null) {
                    return taskRunRun.withdrawSteer(messageId);
                }
                return false;
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void cancel() {
                TaskService.Companion.cancel$default(TaskService.INSTANCE, this.$app, null, 2, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void resume() {
                TaskService.Companion.resume$default(TaskService.INSTANCE, this.$app, null, 2, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void takeOver() {
                TaskService.Companion.takeOver$default(TaskService.INSTANCE, this.$app, null, null, 6, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void handBack() {
                TaskService.Companion.handBack$default(TaskService.INSTANCE, this.$app, null, null, 6, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void finishedMyself() {
                TaskService.Companion.finishedMyself$default(TaskService.INSTANCE, this.$app, null, null, 6, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void skip() {
                TaskService.Companion.skip$default(TaskService.INSTANCE, this.$app, null, null, 6, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void answer(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                TaskService.Companion.answer$default(TaskService.INSTANCE, this.$app, text, null, 4, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void approve(int key) {
                TaskService.Companion.approve$default(TaskService.INSTANCE, this.$app, key, null, 4, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void decline(int key) {
                TaskService.Companion.decline$default(TaskService.INSTANCE, this.$app, key, null, 4, null);
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void show(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                mikaApp.getTaskState().show(conversationId);
            }

            private final String key(String conversationId) {
                TaskRun taskRunRun = mikaApp.getTaskState().run(conversationId);
                if (taskRunRun != null) {
                    return taskRunRun.getKey();
                }
                return null;
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void cancelIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.INSTANCE.cancel(this.$app, strKey);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void resumeIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.INSTANCE.resume(this.$app, strKey);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void takeOverIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.Companion.takeOver$default(TaskService.INSTANCE, this.$app, null, strKey, 2, null);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void handBackIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.Companion.handBack$default(TaskService.INSTANCE, this.$app, null, strKey, 2, null);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void finishedMyselfIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.Companion.finishedMyself$default(TaskService.INSTANCE, this.$app, null, strKey, 2, null);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void skipIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.Companion.skip$default(TaskService.INSTANCE, this.$app, null, strKey, 2, null);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void answerIn(String conversationId, String text) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                Intrinsics.checkNotNullParameter(text, "text");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.INSTANCE.answer(this.$app, text, strKey);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void approveIn(String conversationId, int key) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.INSTANCE.approve(this.$app, key, strKey);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void declineIn(String conversationId, int key) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                String strKey = key(conversationId);
                if (strKey != null) {
                    TaskService.INSTANCE.decline(this.$app, key, strKey);
                }
            }

            @Override // com.wangzan101.mika.chat.ui.TaskActions
            public void togglePipSoundIn(String conversationId) {
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                TaskRun taskRunRun = mikaApp.getTaskState().run(conversationId);
                if (taskRunRun != null) {
                    taskRunRun.togglePipSound();
                }
            }
        };
        ConversationStore conversations = mikaApp.getConversations();
        StateFlow<List<QueuedFollowUp>> changes = mikaApp.getFollowUpQueue().getChanges();
        StateFlow<Boolean> busy = mikaApp.taskState.getBusy();
        StateFlow stateFlowStateIn = FlowKt.stateIn(mikaApp.getTasks().getPreviewOpen(), mikaApp.scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(mikaApp.getTasks().getAgentAppShown().getValue().booleanValue() || mikaApp.getTasks().getWebScreenOpen().getValue().booleanValue()));
        StateFlow<String> endedRunId = mikaApp.taskState.getEndedRunId();
        StateFlow<Map<String, String>> endedRunIds = mikaApp.taskState.getEndedRunIds();
        StateFlow<Pair<String, TaskState>> shownTask = mikaApp.taskState.getShownTask();
        StateFlow<List<String>> activeConversations = mikaApp.taskState.getActiveConversations();
        StateFlow<Map<String, RunNotes>> notes = mikaApp.getMemory().getNotes();
        MikaApp mikaApp2 = mikaApp;
        AppLearningActions appLearningActions = new AppLearningActions(mikaApp2, mikaApp.getMemory());
        StateFlow<List<MemoryItem>> stateFlowItems = mikaApp.getMemory().items();
        final StateFlow<SandboxStatus> status = SandboxState.INSTANCE.get(mikaApp2).getStatus();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(new Flow<Boolean>() { // from class: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = status.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$1$2", f = "MikaApp.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(!(((SandboxStatus) obj) instanceof SandboxStatus.Unsupported));
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, mikaApp.scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(!(SandboxState.INSTANCE.get(mikaApp2).getStatus().getValue() instanceof SandboxStatus.Unsupported)));
        StateFlow<List<SharedFile>> sharedFiles = mikaApp.taskState.getSharedFiles();
        StateFlow<List<GeneratedAudio>> audios = mikaApp.taskState.getAudios();
        StateFlow<List<GeneratedPhoto>> photos = mikaApp.taskState.getPhotos();
        StateFlow<List<RunEvent.Activity>> activities = mikaApp.taskState.getActivities();
        StateFlow<List<SteerNote>> steers = mikaApp.taskState.getSteers();
        StateFlow<Set<String>> summarizing = mikaApp.taskState.getSummarizing();
        MikaApp$chat$2$3 mikaApp$chat$2$3 = new MikaApp$chat$2$3(mikaApp.getConversationDeleter());
        StateFlow<KeptPage> page = mikaApp.getPageKeeper().getPage();
        AndroidBranchWorkspace androidBranchWorkspace = new AndroidBranchWorkspace(mikaApp2);
        SharedDraftStore sharedDrafts = mikaApp.getSharedDrafts();
        final StateFlow<VoiceSettingsState> state2 = mikaApp.getVoiceSettings().getState();
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(new Flow<Boolean>() { // from class: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = state2.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$2$2", f = "MikaApp.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        VoiceSettingsState voiceSettingsState = (VoiceSettingsState) obj;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(voiceSettingsState.getEnabled() && voiceSettingsState.getChoice() != null);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, mikaApp.scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(mikaApp.getVoiceSettings().getState().getValue().getEnabled() && mikaApp.getVoiceSettings().getState().getValue().getChoice() != null));
        final StateFlow<VoiceSettingsState> state3 = mikaApp.getVoiceSettings().getState();
        Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$3
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object objCollect = state3.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat_delegate$lambda$126$$inlined$map$3$2", f = "MikaApp.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        VoiceSettingsState voiceSettingsState = (VoiceSettingsState) obj;
                        Boolean boolBoxBoolean = Boxing.boxBoolean(voiceSettingsState.getEnabled() && voiceSettingsState.getAutoRead());
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
        CoroutineScope coroutineScope = mikaApp.scope;
        SharingStarted eagerly = SharingStarted.INSTANCE.getEagerly();
        VoiceSettingsState value = mikaApp.getVoiceSettings().getState().getValue();
        return new ChatViewModel(CoroutineScope, state, takeoverStage, taskActions, conversations, busy, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$112(this.f$0, (String) obj);
            }
        }, stateFlowStateIn, endedRunId, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$113(this.f$0, (String) obj);
            }
        }, endedRunIds, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MikaApp.chat_delegate$lambda$126$lambda$114(this.f$0));
            }
        }, shownTask, activeConversations, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda88
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$115(this.f$0, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda89
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$116(this.f$0, (String) obj);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda90
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$117(this.f$0, (String) obj);
            }
        }, notes, appLearningActions, stateFlowItems, stateFlowStateIn2, sharedFiles, audios, photos, new MikaApp$chat$2$19(mikaApp, mikaApp, null), new MikaApp$chat$2$20(mikaApp, null), null, activities, steers, new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda91
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(MikaApp.chat_delegate$lambda$126$lambda$118(this.f$0, (String) obj, (String) obj2));
            }
        }, changes, summarizing, null, mikaApp$chat$2$3, new MikaApp$chat$2$22(mikaApp, null), page, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.chat_delegate$lambda$126$lambda$119(this.f$0);
            }
        }, androidBranchWorkspace, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$120((String) obj);
            }
        }, sharedDrafts, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda78
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$122(this.f$0, mikaApp, (SharedDraftAttachment) obj);
            }
        }, null, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda79
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(MikaApp.chat_delegate$lambda$126$lambda$123(this.f$0));
            }
        }, new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.chat_delegate$lambda$126$lambda$124(this.f$0);
            }
        }, new MikaApp$chat$2$28(mikaApp, null), new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.chat_delegate$lambda$126$lambda$125(this.f$0);
            }
        }, mikaApp.getVoicePlayer().getState(), stateFlowStateIn3, FlowKt.stateIn(flow, coroutineScope, eagerly, Boolean.valueOf(value.getEnabled() && value.getAutoRead())), new MikaApp$chat$2$30(mikaApp, null), new MikaApp$chat$2$7(mikaApp.getVoicePlayer()), mikaApp.getProjects(), new MikaApp$chat$2$8(mikaApp.getProjectDeleter()), new MikaApp$chat$2$31(mikaApp, null), mikaApp.getWorkspaceResolver(), new DeskChatDeps(new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$107(this.f$0, (String) obj);
            }
        }, new Function2() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda82
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MikaApp.chat_delegate$lambda$126$lambda$108(this.f$0, (String) obj, (DeskWords) obj2);
            }
        }, new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda83
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MikaApp.chat_delegate$lambda$126$lambda$111(this.f$0, mikaApp, (String) obj);
            }
        }, new MikaApp$chat$2$12(mikaApp, null)), 67108864, InputDeviceCompat.SOURCE_DPAD, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean chat_delegate$lambda$126$lambda$118(MikaApp mikaApp, String id, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return mikaApp.getOwnerQuestions().answerIn(id, text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chat_delegate$lambda$126$lambda$112(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConfirmationNotifier.INSTANCE.appLabel(mikaApp, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chat_delegate$lambda$126$lambda$113(MikaApp mikaApp, String it) {
        StateFlow<String> runId;
        Intrinsics.checkNotNullParameter(it, "it");
        TaskRun taskRunRun = mikaApp.taskState.run(it);
        if (taskRunRun == null || (runId = taskRunRun.getRunId()) == null) {
            return null;
        }
        return runId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean chat_delegate$lambda$126$lambda$114(MikaApp mikaApp) {
        return FeatureFlags.INSTANCE.get(mikaApp).speedFlags().getParallelTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chat_delegate$lambda$126$lambda$115(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TaskRun taskRunRun = mikaApp.taskState.run(it);
        if (taskRunRun != null) {
            return taskRunRun.getGoal();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow chat_delegate$lambda$126$lambda$116(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TaskRun taskRunRun = mikaApp.taskState.run(it);
        if (taskRunRun != null) {
            return taskRunRun.getState();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow chat_delegate$lambda$126$lambda$117(MikaApp mikaApp, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TaskRun taskRunRun = mikaApp.taskState.run(it);
        if (taskRunRun != null) {
            return taskRunRun.getTakeoverStage();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chat_delegate$lambda$126$lambda$119(MikaApp mikaApp) {
        mikaApp.getPageKeeper().close(KeptPageClose.User);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chat_delegate$lambda$126$lambda$120(String base) {
        Intrinsics.checkNotNullParameter(base, "base");
        return ChatCopy.branchTitle$default(ChatCopy.INSTANCE, base, UiTextKt.tr(R.string.chat_branch_title_suffix, new Object[0]), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chat_delegate$lambda$126$lambda$122(MikaApp mikaApp, MikaApp mikaApp2, SharedDraftAttachment attachment) {
        String string;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        File fileAttachmentFile = mikaApp.getSharedDrafts().attachmentFile(attachment.getFileName());
        if (fileAttachmentFile != null) {
            MikaApp mikaApp3 = mikaApp2;
            AttachFilesProvider.Companion companion = AttachFilesProvider.INSTANCE;
            String packageName = mikaApp2.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            string = FileProvider.getUriForFile(mikaApp3, companion.authority(packageName), fileAttachmentFile, attachment.getName()).toString();
        } else {
            string = null;
        }
        return string == null ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean chat_delegate$lambda$126$lambda$123(MikaApp mikaApp) {
        return mikaApp.getTeach().blocksTasks();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chat_delegate$lambda$126$lambda$124(MikaApp mikaApp) {
        Toast.makeText(mikaApp, UiTextKt.tr(R.string.teach_blocked_task, new Object[0]), 1).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chat_delegate$lambda$126$lambda$125(MikaApp mikaApp) {
        mikaApp.getVoicePlayer().stop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrontDesk chat_delegate$lambda$126$lambda$107(MikaApp mikaApp, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return mikaApp.getDesks().desk(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeskToolExecutor chat_delegate$lambda$126$lambda$108(MikaApp mikaApp, String id, DeskWords words) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(words, "words");
        return mikaApp.getDesks().executor(id, words);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeskBrain chat_delegate$lambda$126$lambda$111(MikaApp mikaApp, MikaApp mikaApp2, String id) {
        LlmBrain llmBrain;
        Intrinsics.checkNotNullParameter(id, "id");
        ChatModel chatModelDeskModel = DeskModelKt.deskModel(mikaApp);
        if (chatModelDeskModel != null) {
            String strUser = DeskPrompt.INSTANCE.user(false, DeskPersonasKt.deskPersona(mikaApp));
            List<JsonObject> listSpecs = DeskTools.INSTANCE.specs(DeskToolSet.User);
            LlmBrain.Companion companion = LlmBrain.INSTANCE;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSpecs, 10));
            Iterator<T> it = listSpecs.iterator();
            while (it.hasNext()) {
                arrayList.add(companion.toolSpec((JsonObject) it.next()));
            }
            llmBrain = new LlmBrain(chatModelDeskModel, strUser, arrayList, 0, 0, mikaApp2.getDesks().background(id), new Function1() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MikaApp.chat_delegate$lambda$126$lambda$111$lambda$110$lambda$109((String) obj);
                }
            }, 24, null);
        } else {
            llmBrain = null;
        }
        return llmBrain;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chat_delegate$lambda$126$lambda$111$lambda$110$lambda$109(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.w("MikaDesk", it);
        return Unit.INSTANCE;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        try {
            Result.Companion companion = Result.INSTANCE;
            MikaApp mikaApp = this;
            migrateLegacyVoice();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            MikaApp mikaApp2 = this;
            getSharedDrafts().cleanup();
            Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass3(null), 2, null);
        MikaApp mikaApp3 = this;
        AppLanguage.INSTANCE.applyDefaultLocale(mikaApp3);
        UiText.INSTANCE.setSource(new ResourceTexts(new Function0() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MikaApp.onCreate$lambda$129(this.f$0);
            }
        }));
        this.teach = new TeachRuntime(mikaApp3, this.taskState);
        getTeach().recover();
        registerActivityLifecycleCallbacks(this.foreground);
        FeatureFlags featureFlags = FeatureFlags.INSTANCE.get(mikaApp3);
        boolean zQuitRequested = featureFlags.quitRequested();
        NetProxyStore.INSTANCE.get(mikaApp3);
        NetProxy.INSTANCE.getShared().installSocksAuth();
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass5(null), 2, null);
        getCapsule().start();
        getPhone().getShellManager().start();
        getPhone().getRecovery().start();
        new RestoreWishSync(getPhone().getHub(), featureFlags.capsuleModeChanges(), this.taskState.getBusy(), getPhone().getRecoverySettings().getConsent(), getPhone().getRecovery().getAccessibility(), featureFlags.quitChanges()).start();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass6(null), 3, null);
        if (!zQuitRequested) {
            List listRecover$default = RunRecovery.recover$default(getRunRecovery(), null, 1, null);
            if (!listRecover$default.isEmpty()) {
                Log.w("MikaTask", listRecover$default.size() + " runs interrupted by process restart");
            }
        }
        getWechat().ensureRunning();
        if (featureFlags.proactive()) {
            getProactive().start(zQuitRequested);
        }
        if (!zQuitRequested) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass8(null), 2, null);
        }
        if (!zQuitRequested) {
            autoArchiveNow();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass9(null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass10(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass11(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass12(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass13(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass14(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass15(null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass16(null), 2, null);
        if (!zQuitRequested) {
            RuntimePreparer.ensure$default(RuntimePreparer.INSTANCE, mikaApp3, false, 2, null);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass17(null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$3", f = "MikaApp.kt", i = {}, l = {648}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = MikaApp.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MikaApp mikaApp = MikaApp.this;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        mikaApp.getUpdateMirrors().ensureLoaded();
                        Result.m9749constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    MikaApp mikaApp2 = MikaApp.this;
                    Result.Companion companion3 = Result.INSTANCE;
                    AndroidDeviceFiles.Companion companion4 = AndroidDeviceFiles.INSTANCE;
                    SandboxDirs sandboxDirs = new SandboxDirs(mikaApp2);
                    this.label = 1;
                    obj = companion4.cleanupStaging(sandboxDirs, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM9749constructorimpl = Result.m9749constructorimpl((Boolean) obj);
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaImport", "Could not clean device import staging", thM9752exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Resources onCreate$lambda$129(MikaApp mikaApp) {
        return AppLanguage.INSTANCE.resources(mikaApp);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$5, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$5", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = MikaApp.this.new AnonymousClass5(continuation);
            anonymousClass5.L$0 = obj;
            return anonymousClass5;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                WebProxy.INSTANCE.apply(mikaApp);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$6, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$6", f = "MikaApp.kt", i = {}, l = {677}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MikaApp.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (MikaApp.this.getTaskRecovery().recover(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$8, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$8", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass8 anonymousClass8 = MikaApp.this.new AnonymousClass8(continuation);
            anonymousClass8.L$0 = obj;
            return anonymousClass8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                TriggerRuntime.INSTANCE.syncTimeZone(mikaApp);
                TriggerRuntime.INSTANCE.rearm(mikaApp);
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$9, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$9", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass9 anonymousClass9 = MikaApp.this.new AnonymousClass9(continuation);
            anonymousClass9.L$0 = obj;
            return anonymousClass9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                mikaApp.getMcp().writeUsbScript();
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w(RemoteTaskHub.TAG, "cannot write USB script", thM9752exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$10, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$10", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass10 anonymousClass10 = MikaApp.this.new AnonymousClass10(continuation);
            anonymousClass10.L$0 = obj;
            return anonymousClass10;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass10) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                new ShareExporter(mikaApp).cleanPending();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$11, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$11", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass11(Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass11 anonymousClass11 = MikaApp.this.new AnonymousClass11(continuation);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                new AudioExporter(mikaApp).cleanPending();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$12, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$12", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass12 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass12(Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass12 anonymousClass12 = MikaApp.this.new AnonymousClass12(continuation);
            anonymousClass12.L$0 = obj;
            return anonymousClass12;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass12) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                new AudioShareExporter(mikaApp).cleanPending();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$13, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$13", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass13(Continuation<? super AnonymousClass13> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass13 anonymousClass13 = MikaApp.this.new AnonymousClass13(continuation);
            anonymousClass13.L$0 = obj;
            return anonymousClass13;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass13) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                new ImageExporter(mikaApp).cleanPending();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$14, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$14", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass14 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass14(Continuation<? super AnonymousClass14> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass14 anonymousClass14 = MikaApp.this.new AnonymousClass14(continuation);
            anonymousClass14.L$0 = obj;
            return anonymousClass14;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass14) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                new ShareFileExporter(mikaApp).cleanPending();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$15, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$15", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass15 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass15(Continuation<? super AnonymousClass15> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass15 anonymousClass15 = MikaApp.this.new AnonymousClass15(continuation);
            anonymousClass15.L$0 = obj;
            return anonymousClass15;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass15) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                WebFiles.INSTANCE.clearStale(mikaApp, new SandboxDirs(mikaApp).getGate());
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$16, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$16", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass16 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass16(Continuation<? super AnonymousClass16> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass16 anonymousClass16 = MikaApp.this.new AnonymousClass16(continuation);
            anonymousClass16.L$0 = obj;
            return anonymousClass16;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass16) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                mikaApp.getApkUpdater$app_release().dropInstalled();
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$17, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$17", f = "MikaApp.kt", i = {0}, l = {706, 708}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class AnonymousClass17 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass17(Continuation<? super AnonymousClass17> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass17 anonymousClass17 = MikaApp.this.new AnonymousClass17(continuation);
            anonymousClass17.L$0 = obj;
            return anonymousClass17;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass17) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$onCreate$17$1, reason: invalid class name */
        /* JADX INFO: compiled from: MikaApp.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/core/cap/sandbox/SandboxStatus;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.MikaApp$onCreate$17$1", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<SandboxStatus, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(SandboxStatus sandboxStatus, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(sandboxStatus, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((SandboxStatus) this.L$0) instanceof SandboxStatus.Ready);
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = (CoroutineScope) this.L$0;
                    this.label = 1;
                    if (FlowKt.first(SandboxState.INSTANCE.get(MikaApp.this).getStatus(), new AnonymousClass1(null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Result.m9749constructorimpl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                }
                final SandboxState sandboxState = SandboxState.INSTANCE.get(MikaApp.this);
                MikaApp mikaApp = MikaApp.this;
                Result.Companion companion = Result.INSTANCE;
                SkillsSync skillsSync = SkillsSync.INSTANCE;
                SandboxDirs sandboxDirs = new SandboxDirs(mikaApp);
                Function0 function0 = new Function0() { // from class: com.wangzan101.mika.MikaApp$onCreate$17$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(MikaApp.AnonymousClass17.invokeSuspend$lambda$1$lambda$0(sandboxState));
                    }
                };
                this.L$0 = null;
                this.label = 2;
                if (SkillsSync.sync$default(skillsSync, sandboxDirs, null, function0, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1$lambda$0(SandboxState sandboxState) {
            return sandboxState.getStatus().getValue() instanceof SandboxStatus.Ready;
        }
    }

    public final void autoArchiveNow() {
        int iAutoArchiveDays = FeatureFlags.INSTANCE.get(this).autoArchiveDays();
        if (iAutoArchiveDays <= 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(iAutoArchiveDays, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$autoArchiveNow$1, reason: invalid class name */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$autoArchiveNow$1", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $days;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$days = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MikaApp.this.new AnonymousClass1(this.$days, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final MikaApp mikaApp = MikaApp.this;
            int i = this.$days;
            try {
                Result.Companion companion = Result.INSTANCE;
                AutoArchive autoArchive = AutoArchive.INSTANCE;
                ConversationStore conversations = mikaApp.getConversations();
                List<String> value = mikaApp.getTaskState().getActiveConversations().getValue();
                CurrentChat currentChat = mikaApp.getConversations().currentChat();
                CurrentChat.Open open = currentChat instanceof CurrentChat.Open ? (CurrentChat.Open) currentChat : null;
                objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxInt(autoArchive.run(conversations, i, (16 & 4) != 0 ? CollectionsKt.emptyList() : value, (16 & 8) != 0 ? null : open != null ? open.getId() : null, (16 & 16) != 0 ? System.currentTimeMillis() : 0L, (16 & 32) != 0 ? new Function1() { // from class: com.wangzan101.mika.chat.AutoArchive$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(AutoArchive.run$lambda$5((String) obj2));
                    }
                } : new Function1() { // from class: com.wangzan101.mika.MikaApp$autoArchiveNow$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(MikaApp.AnonymousClass1.invokeSuspend$lambda$1$lambda$0(mikaApp, (String) obj2));
                    }
                })));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaChat", "could not auto archive conversations", thM9752exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$1$lambda$0(MikaApp mikaApp, String str) {
            return mikaApp.getTaskState().getActiveConversations().getValue().contains(str);
        }
    }

    private final void migrateLegacyVoice() {
        VoiceModelEnvironment.INSTANCE.get(this).migrateLegacy(new LegacyVoiceSnapshotSource() { // from class: com.wangzan101.mika.MikaApp$$ExternalSyntheticLambda101
            @Override // com.wangzan101.mika.voice.model.LegacyVoiceSnapshotSource
            public final LegacyVoiceSnapshot readSnapshot() {
                return MikaApp.migrateLegacyVoice$lambda$131(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LegacyVoiceSnapshot migrateLegacyVoice$lambda$131(MikaApp mikaApp) {
        MikaApp mikaApp2 = mikaApp;
        return new LegacyVoiceSnapshot(mikaApp.getSpeech().legacySnapshot$app_release(), mikaApp.getVoiceSettings().legacySnapshot$app_release(), CallVoiceProfileStore.INSTANCE.create(mikaApp2).legacySnapshot$app_release(CallSettings.INSTANCE.create(mikaApp2).getState().getValue().getActiveVoiceProfileId()));
    }

    public final void resumeAfterQuit() {
        RunRecovery.recover$default(getRunRecovery(), null, 1, null);
        MikaApp mikaApp = this;
        RuntimePreparer.ensure$default(RuntimePreparer.INSTANCE, mikaApp, false, 2, null);
        autoArchiveNow();
        getMcp().ensureRunning();
        getWechat().ensureRunning();
        if (FeatureFlags.INSTANCE.get(mikaApp).proactive()) {
            getProactive().start(false);
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C07911(null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.MikaApp$resumeAfterQuit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MikaApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.MikaApp$resumeAfterQuit$1", f = "MikaApp.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C07911(Continuation<? super C07911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C07911 c07911 = MikaApp.this.new C07911(continuation);
            c07911.L$0 = obj;
            return c07911;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MikaApp mikaApp = MikaApp.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                TriggerRuntime.INSTANCE.syncTimeZone(mikaApp);
                TriggerRuntime.INSTANCE.rearm(mikaApp);
                objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                Log.w("MikaTrigger", "could not restore schedules after quit", thM9752exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }
}
