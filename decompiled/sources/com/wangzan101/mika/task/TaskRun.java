package com.wangzan101.mika.task;

import android.app.Application;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.R;
import com.wangzan101.mika.browser.PageLoans;
import com.wangzan101.mika.browser.UserBrowser;
import com.wangzan101.mika.cap.phone.PhoneServices;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.cap.phone.display.PhoneViewport;
import com.wangzan101.mika.cap.phone.display.PhoneViewportKt;
import com.wangzan101.mika.cap.phone.display.PipInput;
import com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin;
import com.wangzan101.mika.cap.sandbox.AndroidSandbox;
import com.wangzan101.mika.cap.sandbox.SandboxState;
import com.wangzan101.mika.cap.sandbox.WorkspaceKey;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.chat.WorkspaceResolver;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.agent.AgentLoop;
import com.wangzan101.mika.core.agent.FailKind;
import com.wangzan101.mika.core.agent.JudgedOutcome;
import com.wangzan101.mika.core.agent.NoticeTurn;
import com.wangzan101.mika.core.agent.RunOutcome;
import com.wangzan101.mika.core.agent.TaskStages;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.image.SavedImage;
import com.wangzan101.mika.core.cap.mcp.McpConnection;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.cap.transcribe.TranscribePort;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.model.ImageCapabilities;
import com.wangzan101.mika.core.model.ImageModel;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.SavedAudio;
import com.wangzan101.mika.core.model.TtsCapabilities;
import com.wangzan101.mika.core.model.TtsModel;
import com.wangzan101.mika.core.model.TtsResponse;
import com.wangzan101.mika.core.model.usage.DeepSeekCost;
import com.wangzan101.mika.core.model.usage.DeepSeekPriceTable;
import com.wangzan101.mika.core.model.usage.DeepSeekRunCost;
import com.wangzan101.mika.core.model.usage.RunUsageTally;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.ChildAgentRunner;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.knowledge.FileRouteStore;
import com.wangzan101.mika.media.AndroidAudioPort;
import com.wangzan101.mika.media.AndroidImagePort;
import com.wangzan101.mika.media.AndroidTranscribePort;
import com.wangzan101.mika.media.ShareableFile;
import com.wangzan101.mika.memory.MemoryRuntime;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.record.RunHandle;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.ImageChoice;
import com.wangzan101.mika.settings.ImageModelSettings;
import com.wangzan101.mika.settings.ImageSettingsState;
import com.wangzan101.mika.settings.McpConnections;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderServicesKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.settings.RunApproval;
import com.wangzan101.mika.settings.VoiceChoice;
import com.wangzan101.mika.settings.VoiceSettings;
import com.wangzan101.mika.settings.VoiceSettingsState;
import com.wangzan101.mika.takeover.Takeover;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import com.wangzan101.mika.voice.SpeechChoice;
import com.wangzan101.mika.voice.SpeechSettings;
import com.wangzan101.mika.voice.model.TtsBinding;
import com.wangzan101.mika.voice.model.TtsProtocol;
import com.wangzan101.mika.voice.model.TtsSelectionControllerKt;
import com.wangzan101.mika.voice.model.VoiceModelEnvironment;
import com.wangzan101.mika.voice.model.VoiceModelError;
import com.wangzan101.mika.voice.model.VoiceModelRef;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: TaskRun.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ô\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00ad\u00032\u00020\u0001:\u0004¬\u0003\u00ad\u0003B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010'\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020*H\u0082@¢\u0006\u0002\u0010(J\u000e\u0010+\u001a\u00020*H\u0096@¢\u0006\u0002\u0010(JB\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\"\u0010/\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u0002010 \u0012\u0006\u0012\u0004\u0018\u00010!00H\u0082@¢\u0006\u0002\u00102J\u001e\u0010<\u001a\u00020\f2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010=JN\u0010>\u001a\u00020\f2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010@\u001a\u00020\n2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010FJ\u001e\u0010G\u001a\u00020\f2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010=J&\u0010H\u001a\u00020\f2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010JJ\u0017\u0010\u0086\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u0001H\u0000¢\u0006\u0003\b\u0089\u0001J\u0007\u0010ã\u0001\u001a\u00020*J\u0007\u0010\u0099\u0002\u001a\u00020*J\u0007\u0010\u009a\u0002\u001a\u00020*J5\u0010\u009b\u0002\u001a\u00020*2$\u0010\u009c\u0002\u001a\u001f\b\u0001\u0012\u0005\u0012\u00030\u0080\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0 \u0012\u0006\u0012\u0004\u0018\u00010!00H\u0002¢\u0006\u0003\u0010\u009d\u0002J\u0018\u0010\u009e\u0002\u001a\u00020*2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010 \u0002J\u0018\u0010¡\u0002\u001a\u00020*2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010 \u0002J\u0018\u0010¢\u0002\u001a\u00020*2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010 \u0002J\u0018\u0010£\u0002\u001a\u00020*2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010 \u0002J\u0018\u0010¤\u0002\u001a\u00020*2\t\u0010\u009f\u0002\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010 \u0002J\u0007\u0010¥\u0002\u001a\u00020*J\u001f\u0010¦\u0002\u001a\u00020*2\u0006\u0010I\u001a\u00020\u00032\u000e\u0010§\u0002\u001a\t\u0012\u0004\u0012\u00020*0¨\u0002J!\u0010©\u0002\u001a\u00020\f2\u0006\u0010I\u001a\u00020\u00032\u0007\u0010ª\u0002\u001a\u00020\u0003H\u0086@¢\u0006\u0003\u0010«\u0002J\u0010\u0010¬\u0002\u001a\u00020\f2\u0007\u0010ª\u0002\u001a\u00020\u0003J\u001a\u0010\u00ad\u0002\u001a\u00020*2\u0006\u0010I\u001a\u00020\u00032\t\b\u0002\u0010®\u0002\u001a\u00020\u0003J\u0011\u0010¯\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010I\u001a\u00020\u0003J\u0010\u0010°\u0002\u001a\u00020\f2\u0007\u0010®\u0002\u001a\u00020\u0003J\u0012\u0010±\u0002\u001a\u00020*2\t\b\u0002\u0010²\u0002\u001a\u00020\fJ\u000e\u0010¶\u0002\u001a\t\u0012\u0004\u0012\u00020\u00030\u0087\u0001J\u000e\u0010·\u0002\u001a\t\u0012\u0004\u0012\u00020\u00030\u0087\u0001J\u000e\u0010¸\u0002\u001a\t\u0012\u0004\u0012\u00020\u00030\u0087\u0001J\"\u0010½\u0002\u001a\u00020*2\b\u0010¾\u0002\u001a\u00030¿\u00022\t\u0010¬\u0001\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010À\u0002J\u0011\u0010Á\u0002\u001a\u00020*2\b\u0010Á\u0002\u001a\u00030¾\u0001J\u0010\u0010Â\u0002\u001a\u00020*2\u0007\u0010Ã\u0002\u001a\u00020\nJ\u0007\u0010Ä\u0002\u001a\u00020*J\u001f\u0010â\u0002\u001a\u0005\u0018\u00010ã\u00022\u0007\u0010ä\u0002\u001a\u00020\u0003H\u0080@¢\u0006\u0006\bå\u0002\u0010æ\u0002J\u0016\u0010ì\u0002\u001a\u0005\u0018\u00010è\u00022\b\u0010¼\u0001\u001a\u00030í\u0002H\u0002J \u0010î\u0002\u001a\u0005\u0018\u00010è\u00022\b\u0010ï\u0002\u001a\u00030ð\u00022\b\u0010¼\u0001\u001a\u00030í\u0002H\u0002J1\u0010ñ\u0002\u001a\u00030è\u00022\b\u0010ò\u0002\u001a\u00030ó\u00022\b\u0010ô\u0002\u001a\u00030õ\u00022\u0007\u0010ö\u0002\u001a\u00020\u00032\b\u0010÷\u0002\u001a\u00030ø\u0002H\u0002J\u0011\u0010ù\u0002\u001a\u00020*2\b\u0010ú\u0002\u001a\u00030Ä\u0001J\u0011\u0010û\u0002\u001a\u00020*2\b\u0010ü\u0002\u001a\u00030Ç\u0001J\u0011\u0010ý\u0002\u001a\u00020*2\b\u0010þ\u0002\u001a\u00030ÿ\u0002J\u0011\u0010\u0080\u0003\u001a\u00020*2\b\u0010þ\u0002\u001a\u00030\u0081\u0003J\u0007\u0010\u0082\u0003\u001a\u00020*J\n\u0010\u0083\u0003\u001a\u0005\u0018\u00010¾\u0001J\u0014\u0010\u0084\u0003\u001a\u00030¾\u00012\b\u0010Á\u0002\u001a\u00030¾\u0001H\u0002J\u001a\u0010\u0085\u0003\u001a\u00020*2\b\u0010\u0086\u0003\u001a\u00030\u0087\u0003H\u0082@¢\u0006\u0003\u0010\u0088\u0003J\"\u0010\u0089\u0003\u001a\u00030¾\u00012\u000f\u0010\u008a\u0003\u001a\n\u0012\u0005\u0012\u00030\u008b\u00030\u0087\u0001H\u0086@¢\u0006\u0003\u0010\u008c\u0003J\t\u0010\u0097\u0003\u001a\u0004\u0018\u00010\u0003J\u0012\u0010\u0098\u0003\u001a\u00020\f2\t\u0010\u0099\u0003\u001a\u0004\u0018\u00010\u0003J\u0011\u0010\u009a\u0003\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0002\u0010(J\u001d\u0010\u009b\u0003\u001a\u0004\u0018\u00010\u00032\t\u0010\u0099\u0003\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0003\u0010æ\u0002J'\u0010\u009c\u0003\u001a\u0005\u0018\u00010\u009d\u00032\b\u0010Á\u0002\u001a\u00030¾\u00012\b\u0010\u009e\u0003\u001a\u00030\u009f\u0003H\u0086@¢\u0006\u0003\u0010 \u0003J0\u0010¤\u0003\u001a\u00020*2\b\u0010Á\u0002\u001a\u00030¾\u00012\n\u0010¥\u0003\u001a\u0005\u0018\u00010¦\u00032\b\u0010\u009e\u0003\u001a\u00030\u009f\u0003H\u0086@¢\u0006\u0003\u0010§\u0003J\u0019\u0010¨\u0003\u001a\u00020*2\b\u0010¼\u0001\u001a\u00030¾\u0001H\u0000¢\u0006\u0003\b©\u0003J\u001b\u0010ª\u0003\u001a\u0004\u0018\u00010\u00032\b\u0010¼\u0001\u001a\u00030¾\u0001H\u0000¢\u0006\u0003\b«\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\u001e\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0 \u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\u001fX\u0080\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u00103\u001a\u0004\u0018\u000104X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u00109\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020;\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\u00020LX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020PX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001c\u0010U\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0010\"\u0004\bW\u0010XR\u001c\u0010Y\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0010\"\u0004\b[\u0010XR\u001c\u0010\\\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u0010\"\u0004\b^\u0010XR\u001c\u0010_\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0010\"\u0004\ba\u0010XR\u001c\u0010b\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u0010\"\u0004\bd\u0010XR\u001c\u0010e\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0010\"\u0004\bg\u0010XR\u001c\u0010h\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0010\"\u0004\bj\u0010XR\u001c\u0010k\u001a\u0004\u0018\u00010lX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001c\u0010q\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u0010\"\u0004\bs\u0010XR\u001e\u0010u\u001a\u00020D2\u0006\u0010t\u001a\u00020D@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0014\u0010x\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\by\u0010\u0017R\u001c\u0010z\u001a\u0004\u0018\u00010{X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\"\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R!\u0010\u008a\u0001\u001a\u00030\u008b\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u0091\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0095\u0001X\u0080\u0004¢\u0006\f\n\u0003\u0010\u0097\u0001\u001a\u0005\b\u0096\u0001\u0010\u0010R\u0018\u0010\u0098\u0001\u001a\u00030\u0099\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009d\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0018\u0010 \u0001\u001a\u00030¡\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¤\u0001\u001a\u00030¥\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¨\u0001\u001a\u00030©\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bª\u0001\u0010«\u0001R\u0016\u0010¬\u0001\u001a\u00020\u0003X\u0096\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u0010R\u0018\u0010®\u0001\u001a\u00030¯\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b°\u0001\u0010±\u0001R\u0010\u0010²\u0001\u001a\u00030³\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010´\u0001\u001a\u00030µ\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010¶\u0001\u001a\u00030·\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010¸\u0001\u001a\u00030¹\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bº\u0001\u0010»\u0001R\u001c\u0010¼\u0001\u001a\n\u0012\u0005\u0012\u00030¾\u00010½\u00018F¢\u0006\b\u001a\u0006\b¿\u0001\u0010À\u0001R\u001d\u0010Á\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030½\u00018F¢\u0006\b\u001a\u0006\bÂ\u0001\u0010À\u0001R#\u0010Ã\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ä\u00010\u0087\u00010½\u00018F¢\u0006\b\u001a\u0006\bÅ\u0001\u0010À\u0001R#\u0010Æ\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ç\u00010\u0087\u00010½\u00018F¢\u0006\b\u001a\u0006\bÈ\u0001\u0010À\u0001R#\u0010É\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Ê\u00010\u0087\u00010½\u00018F¢\u0006\b\u001a\u0006\bË\u0001\u0010À\u0001R\u001c\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010½\u00018F¢\u0006\b\u001a\u0006\bÎ\u0001\u0010À\u0001R\u001e\u0010Ï\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010½\u00018F¢\u0006\b\u001a\u0006\bÑ\u0001\u0010À\u0001R\u001e\u0010Ò\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ð\u00010½\u00018F¢\u0006\b\u001a\u0006\bÓ\u0001\u0010À\u0001R#\u0010Ô\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Õ\u00010\u0087\u00010½\u00018F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010À\u0001R\u001b\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020\n0½\u00018F¢\u0006\b\u001a\u0006\bØ\u0001\u0010À\u0001R\u001e\u0010Ù\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ú\u00010½\u00018F¢\u0006\b\u001a\u0006\bÛ\u0001\u0010À\u0001R\u001b\u0010Ü\u0001\u001a\t\u0012\u0004\u0012\u00020\f0½\u00018F¢\u0006\b\u001a\u0006\bÝ\u0001\u0010À\u0001R\u001b\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020\f0½\u00018F¢\u0006\b\u001a\u0006\bß\u0001\u0010À\u0001R#\u0010à\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030á\u00010\u0087\u00010½\u00018F¢\u0006\b\u001a\u0006\bâ\u0001\u0010À\u0001R0\u0010æ\u0001\u001a\u0005\u0018\u00010å\u00012\n\u0010ä\u0001\u001a\u0005\u0018\u00010å\u0001@@X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R\u000f\u0010ë\u0001\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010ì\u0001\u001a\u00020\fX\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bí\u0001\u0010\u0017\"\u0006\bî\u0001\u0010ï\u0001R\"\u0010ð\u0001\u001a\u0005\u0018\u00010ñ\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u0017\u0010ö\u0001\u001a\u0005\u0018\u00010÷\u00018F¢\u0006\b\u001a\u0006\bø\u0001\u0010ù\u0001R\"\u0010ú\u0001\u001a\u0005\u0018\u00010û\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R/\u0010\u0081\u0002\u001a\u0005\u0018\u00010\u0080\u00022\t\u0010t\u001a\u0005\u0018\u00010\u0080\u0002@@X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0082\u0002\u0010\u0083\u0002\"\u0006\b\u0084\u0002\u0010\u0085\u0002R$\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010t\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0002\u0010\u0010R\u0012\u0010\u0088\u0002\u001a\u0005\u0018\u00010\u0089\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u008a\u0002\u001a\u0005\u0018\u00010\u008b\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008c\u0002\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R(\u0010\u0090\u0002\u001a\u00020\f2\u0006\u0010t\u001a\u00020\f@@X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0091\u0002\u0010\u0017\"\u0006\b\u0092\u0002\u0010ï\u0001R\"\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0094\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0095\u0002\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R/\u0010³\u0002\u001a\t\u0012\u0004\u0012\u00020\u00030\u0087\u00012\r\u0010t\u001a\t\u0012\u0004\u0012\u00020\u00030\u0087\u0001@BX\u0086\u000e¢\u0006\n\n\u0000\u001a\u0006\b´\u0002\u0010µ\u0002R\u0018\u0010¹\u0002\u001a\u00030º\u0002X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b»\u0002\u0010¼\u0002R!\u0010Å\u0002\u001a\u00030Æ\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bÉ\u0002\u0010\u008f\u0001\u001a\u0006\bÇ\u0002\u0010È\u0002R!\u0010Ê\u0002\u001a\u00030Ë\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0002\u0010\u008f\u0001\u001a\u0006\bÌ\u0002\u0010Í\u0002R#\u0010Ï\u0002\u001a\u0005\u0018\u00010Ð\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0002\u0010\u008f\u0001\u001a\u0006\bÑ\u0002\u0010Ò\u0002R\u001a\u0010Ô\u0002\u001a\u0005\u0018\u00010Õ\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÖ\u0002\u0010×\u0002R!\u0010Ø\u0002\u001a\u00030Ù\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bÜ\u0002\u0010\u008f\u0001\u001a\u0006\bÚ\u0002\u0010Û\u0002R#\u0010Ý\u0002\u001a\u0005\u0018\u00010Þ\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0002\u0010\u008f\u0001\u001a\u0006\bß\u0002\u0010à\u0002R#\u0010ç\u0002\u001a\u0005\u0018\u00010è\u00028@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\bë\u0002\u0010\u008f\u0001\u001a\u0006\bé\u0002\u0010ê\u0002R\"\u0010\u008d\u0003\u001a\u0005\u0018\u00010\u0080\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0003\u0010\u0083\u0002\"\u0006\b\u008f\u0003\u0010\u0085\u0002R\u0011\u0010\u0090\u0003\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0091\u0003\u001a\u0005\u0018\u00010\u0092\u0003X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0093\u0003\u0010\u0094\u0003\"\u0006\b\u0095\u0003\u0010\u0096\u0003R\u001e\u0010¡\u0003\u001a\u00020\fX\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b¢\u0003\u0010\u0017\"\u0006\b£\u0003\u0010ï\u0001¨\u0006®\u0003"}, d2 = {"Lcom/wangzan101/mika/task/TaskRun;", "Lcom/wangzan101/mika/task/ScreenControl;", TerminalActivity.EXTRA_CONVERSATION, "", TaskService.EXTRA_GOAL, NotificationCompat.CATEGORY_SERVICE, "Lcom/wangzan101/mika/task/TaskService;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "slot", "", "parallel", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/task/TaskService;Lkotlinx/coroutines/CoroutineScope;IZ)V", "getConversationId", "()Ljava/lang/String;", "getGoal", "getService$app_release", "()Lcom/wangzan101/mika/task/TaskService;", "getSlot", "()I", "getParallel", "()Z", "manualControl", "Lcom/wangzan101/mika/core/run/ManualControl;", "getManualControl", "()Lcom/wangzan101/mika/core/run/ManualControl;", "manualTarget", "Lcom/wangzan101/mika/task/TaskRun$ManualTarget;", "manualTargetNow", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getManualTargetNow$app_release", "()Lkotlin/jvm/functions/Function1;", "setManualTargetNow$app_release", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "beginScreenControl", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endScreenControl", "", "continueAfterScreenControl", "manualInput", "width", "height", "act", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "(IILkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activePhoneDisplay", "Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "getActivePhoneDisplay$app_release", "()Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;", "setActivePhoneDisplay$app_release", "(Lcom/wangzan101/mika/cap/phone/display/AgentDisplay;)V", "appliedViewport", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/display/PhoneViewport;", "resizeScreen", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchScreen", "x1", "y1", "x2", "y2", "durationMs", "", "swipe", "(IIIIIIJZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "screenBack", "screenText", "text", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chipStages", "Lcom/wangzan101/mika/core/agent/TaskStages;", "getChipStages$app_release", "()Lcom/wangzan101/mika/core/agent/TaskStages;", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "getProvenance$app_release", "()Lcom/wangzan101/mika/core/run/RunProvenance;", "setProvenance$app_release", "(Lcom/wangzan101/mika/core/run/RunProvenance;)V", "triggerWindowKey", "getTriggerWindowKey$app_release", "setTriggerWindowKey$app_release", "(Ljava/lang/String;)V", "triggerActionGoal", "getTriggerActionGoal$app_release", "setTriggerActionGoal$app_release", "triggerCondition", "getTriggerCondition$app_release", "setTriggerCondition$app_release", "triggerThreadId", "getTriggerThreadId$app_release", "setTriggerThreadId$app_release", "mcpExternalId", "getMcpExternalId$app_release", "setMcpExternalId$app_release", "workflowAttemptId", "getWorkflowAttemptId$app_release", "setWorkflowAttemptId$app_release", TaskService.EXTRA_BRIEF, "getBrief$app_release", "setBrief$app_release", "channelPeer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "getChannelPeer$app_release", "()Lcom/wangzan101/mika/core/run/ChannelPeer;", "setChannelPeer$app_release", "(Lcom/wangzan101/mika/core/run/ChannelPeer;)V", "channelMessageId", "getChannelMessageId$app_release", "setChannelMessageId$app_release", "value", "resultReadyAtMs", "getResultReadyAtMs$app_release", "()J", "conditionCheck", "getConditionCheck$app_release", "children", "Lcom/wangzan101/mika/core/run/ChildAgentRunner;", "getChildren$app_release", "()Lcom/wangzan101/mika/core/run/ChildAgentRunner;", "setChildren$app_release", "(Lcom/wangzan101/mika/core/run/ChildAgentRunner;)V", "mcpConnections", "Lcom/wangzan101/mika/settings/McpConnections;", "getMcpConnections$app_release", "()Lcom/wangzan101/mika/settings/McpConnections;", "setMcpConnections$app_release", "(Lcom/wangzan101/mika/settings/McpConnections;)V", "mcpEndpoints", "", "Lcom/wangzan101/mika/core/cap/mcp/McpConnection;", "mcpEndpoints$app_release", TerminalActivity.EXTRA_WORKSPACE, "Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "getWorkspaceKey$app_release", "()Lcom/wangzan101/mika/cap/sandbox/WorkspaceKey;", "workspaceKey$delegate", "Lkotlin/Lazy;", "env", "Lcom/wangzan101/mika/task/TaskEnvironment;", "getEnv$app_release", "()Lcom/wangzan101/mika/task/TaskEnvironment;", "session", "Lcom/wangzan101/mika/core/model/ModelSession;", "getSession-ONFMWcQ$app_release", "Ljava/lang/String;", "phoneServices", "Lcom/wangzan101/mika/cap/phone/PhoneServices;", "getPhoneServices$app_release", "()Lcom/wangzan101/mika/cap/phone/PhoneServices;", "memoryRuntime", "Lcom/wangzan101/mika/memory/MemoryRuntime;", "getMemoryRuntime$app_release", "()Lcom/wangzan101/mika/memory/MemoryRuntime;", "routeStore", "Lcom/wangzan101/mika/knowledge/FileRouteStore;", "getRouteStore$app_release", "()Lcom/wangzan101/mika/knowledge/FileRouteStore;", "recovery", "Lcom/wangzan101/mika/task/TaskRecovery;", "getRecovery$app_release", "()Lcom/wangzan101/mika/task/TaskRecovery;", "runState", "Lcom/wangzan101/mika/task/TaskRunState;", "getRunState$app_release", "()Lcom/wangzan101/mika/task/TaskRunState;", "key", "getKey", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "getInbox$app_release", "()Lcom/wangzan101/mika/core/run/RunInbox;", "steerCoordinator", "Lcom/wangzan101/mika/task/SteerCoordinator;", "runControl", "Lcom/wangzan101/mika/task/TaskRunControl;", "runTeardown", "Lcom/wangzan101/mika/task/RunTeardown;", "phoneRuntime", "Lcom/wangzan101/mika/task/PhoneRuntime;", "getPhoneRuntime$app_release", "()Lcom/wangzan101/mika/task/PhoneRuntime;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/wangzan101/mika/core/agent/TaskState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "runId", "getRunId", "sharedFiles", "Lcom/wangzan101/mika/chat/SharedFile;", "getSharedFiles", "audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "getAudios", "photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "getPhotos", "takeoverStage", "Lcom/wangzan101/mika/takeover/Takeover$Stage;", "getTakeoverStage", "frames", "Landroid/graphics/Bitmap;", "getFrames", "phoneFrames", "getPhoneFrames", "activities", "Lcom/wangzan101/mika/core/run/record/RunEvent$Activity;", "getActivities", "displayId", "getDisplayId", "pipInput", "Lcom/wangzan101/mika/cap/phone/display/PipInput;", "getPipInput", "pipSoundOn", "getPipSoundOn", "webOpen", "getWebOpen", "steers", "Lcom/wangzan101/mika/task/SteerNote;", "getSteers", "show", "v", "Lkotlinx/coroutines/Job;", "job", "getJob", "()Lkotlinx/coroutines/Job;", "setJob$app_release", "(Lkotlinx/coroutines/Job;)V", "cancelRequested", "stopPressed", "getStopPressed$app_release", "setStopPressed$app_release", "(Z)V", "loop", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "getLoop$app_release", "()Lcom/wangzan101/mika/core/agent/AgentLoop;", "setLoop$app_release", "(Lcom/wangzan101/mika/core/agent/AgentLoop;)V", "activeAsk", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "getActiveAsk", "()Lcom/wangzan101/mika/core/run/Delivery$Ask;", "gate", "Lcom/wangzan101/mika/task/TaskGate;", "getGate$app_release", "()Lcom/wangzan101/mika/task/TaskGate;", "setGate$app_release", "(Lcom/wangzan101/mika/task/TaskGate;)V", "Lcom/wangzan101/mika/takeover/Takeover;", "takeover", "getTakeover", "()Lcom/wangzan101/mika/takeover/Takeover;", "setTakeover$app_release", "(Lcom/wangzan101/mika/takeover/Takeover;)V", "muteFailedFor", "getMuteFailedFor", "awake", "Lcom/wangzan101/mika/task/KeepAwake;", "wakeHandoff", "Lcom/wangzan101/mika/task/WakeLockPort;", "getWakeHandoff$app_release", "()Lcom/wangzan101/mika/task/WakeLockPort;", "setWakeHandoff$app_release", "(Lcom/wangzan101/mika/task/WakeLockPort;)V", "shellDied", "getShellDied", "setShellDied$app_release", "phone", "Lcom/wangzan101/mika/task/PhoneSide;", "getPhone$app_release", "()Lcom/wangzan101/mika/task/PhoneSide;", "setPhone$app_release", "(Lcom/wangzan101/mika/task/PhoneSide;)V", "cancel", "resume", "takeoverAction", "action", "(Lkotlin/jvm/functions/Function2;)V", "takeOver", "waitKey", "(Ljava/lang/Integer;)V", "handBack", "finishedMyself", "skip", "putAside", "togglePipSound", TaskService.EXTRA_ANSWER, "tooLate", "Lkotlin/Function0;", "answerFromChannel", "askId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAsk", "steer", "messageId", "steerRemote", "withdrawSteer", "handoffUnconsumed", RemoteStatus.CANCELLED, "usedGroups", "getUsedGroups", "()Ljava/util/List;", "joinedSteers", "joinedInterrupted", "joinedFinished", "liveEvents", "Lcom/wangzan101/mika/core/run/record/RunSink;", "getLiveEvents$app_release", "()Lcom/wangzan101/mika/core/run/record/RunSink;", PageDialog.CONFIRM, "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Lcom/wangzan101/mika/core/action/ConfirmChoice;Ljava/lang/Integer;)V", "end", "queue", "position", "dequeue", SandboxGroupKt.SANDBOX, "Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "getSandbox$app_release", "()Lcom/wangzan101/mika/cap/sandbox/AndroidSandbox;", "sandbox$delegate", "audioSettings", "Lcom/wangzan101/mika/settings/VoiceSettings;", "getAudioSettings$app_release", "()Lcom/wangzan101/mika/settings/VoiceSettings;", "audioSettings$delegate", "legacyTranscribePort", "Lcom/wangzan101/mika/media/AndroidTranscribePort;", "getLegacyTranscribePort", "()Lcom/wangzan101/mika/media/AndroidTranscribePort;", "legacyTranscribePort$delegate", "transcribePort", "Lcom/wangzan101/mika/core/cap/transcribe/TranscribePort;", "getTranscribePort$app_release", "()Lcom/wangzan101/mika/core/cap/transcribe/TranscribePort;", "imageSettings", "Lcom/wangzan101/mika/settings/ImageModelSettings;", "getImageSettings$app_release", "()Lcom/wangzan101/mika/settings/ImageModelSettings;", "imageSettings$delegate", "imagePort", "Lcom/wangzan101/mika/media/AndroidImagePort;", "getImagePort$app_release", "()Lcom/wangzan101/mika/media/AndroidImagePort;", "imagePort$delegate", "shareWorkspaceImage", "Lcom/wangzan101/mika/media/ShareableFile;", "path", "shareWorkspaceImage$app_release", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "audioPort", "Lcom/wangzan101/mika/media/AndroidAudioPort;", "getAudioPort$app_release", "()Lcom/wangzan101/mika/media/AndroidAudioPort;", "audioPort$delegate", "legacyAudioPort", "Lcom/wangzan101/mika/settings/VoiceSettingsState;", "migratedAudioPort", "voiceModels", "Lcom/wangzan101/mika/voice/model/VoiceModelEnvironment;", "buildAudioPort", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/TtsModel;", "caps", "Lcom/wangzan101/mika/core/model/TtsCapabilities;", "defaultVoice", "defaultSpeed", "", "addShared", "f", "addAudio", "a", "addSavedAudio", "s", "Lcom/wangzan101/mika/core/model/SavedAudio;", "addSaved", "Lcom/wangzan101/mika/core/cap/image/SavedImage;", "clearTakeoverStage", "shownState", "withRetestHint", "cleanup", "c", "Lcom/wangzan101/mika/task/RunAssembly;", "(Lcom/wangzan101/mika/task/RunAssembly;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "priorTurns", "Lcom/wangzan101/mika/core/agent/Turn;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handoverRef", "getHandoverRef$app_release", "setHandoverRef$app_release", "sideScope", "kit", "Lcom/wangzan101/mika/task/LearnKit;", "getKit$app_release", "()Lcom/wangzan101/mika/task/LearnKit;", "setKit$app_release", "(Lcom/wangzan101/mika/task/LearnKit;)V", "draftText", "hasStopMaterial", "draft", "checkpointSummary", "stopSummary", "settleOutcome", "Lcom/wangzan101/mika/core/agent/JudgedOutcome;", "conversations", "Lcom/wangzan101/mika/chat/ConversationStore;", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noticeTainted", "getNoticeTainted$app_release", "setNoticeTainted$app_release", "learnAfter", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "(Lcom/wangzan101/mika/core/agent/TaskState;Lcom/wangzan101/mika/core/agent/RunOutcome;Lcom/wangzan101/mika/chat/ConversationStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "publish", "publish$app_release", "takeoverMessage", "takeoverMessage$app_release", "ManualTarget", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskRun implements ScreenControl {
    public static final long A11Y_WAIT_MS = 5000;
    public static final long DISPLAY_RETRY_MS = 1000;
    public static final long SHELL_WAIT_MS = 15000;
    public static final String TAG = "MikaTask";
    public static final long WEB_FRAME_MS = 500;
    private volatile AgentDisplay activePhoneDisplay;
    private Pair<Integer, PhoneViewport> appliedViewport;

    /* JADX INFO: renamed from: audioPort$delegate, reason: from kotlin metadata */
    private final Lazy audioPort;

    /* JADX INFO: renamed from: audioSettings$delegate, reason: from kotlin metadata */
    private final Lazy audioSettings;
    private volatile KeepAwake awake;
    private String brief;
    private volatile boolean cancelRequested;
    private String channelMessageId;
    private ChannelPeer channelPeer;
    private volatile ChildAgentRunner children;
    private final TaskStages chipStages;
    private final String conversationId;
    private final TaskEnvironment env;
    private volatile TaskGate gate;
    private final String goal;
    private volatile Takeover handoverRef;

    /* JADX INFO: renamed from: imagePort$delegate, reason: from kotlin metadata */
    private final Lazy imagePort;

    /* JADX INFO: renamed from: imageSettings$delegate, reason: from kotlin metadata */
    private final Lazy imageSettings;
    private final RunInbox inbox;
    private volatile Job job;
    private final String key;
    private volatile LearnKit kit;

    /* JADX INFO: renamed from: legacyTranscribePort$delegate, reason: from kotlin metadata */
    private final Lazy legacyTranscribePort;
    private final RunSink liveEvents;
    private volatile AgentLoop loop;
    private final ManualControl manualControl;
    private ManualTarget manualTarget;
    private Function1<? super Continuation<? super ManualTarget>, ? extends Object> manualTargetNow;
    private volatile McpConnections mcpConnections;
    private String mcpExternalId;
    private final MemoryRuntime memoryRuntime;
    private volatile String muteFailedFor;
    private volatile boolean noticeTainted;
    private final boolean parallel;
    private volatile PhoneSide phone;
    private final PhoneRuntime phoneRuntime;
    private final PhoneServices phoneServices;
    private RunProvenance provenance;
    private final TaskRecovery recovery;
    private volatile long resultReadyAtMs;
    private final FileRouteStore routeStore;
    private final TaskRunControl runControl;
    private final TaskRunState runState;
    private final RunTeardown runTeardown;

    /* JADX INFO: renamed from: sandbox$delegate, reason: from kotlin metadata */
    private final Lazy sandbox;
    private final CoroutineScope scope;
    private final TaskService service;
    private final String session;
    private volatile boolean shellDied;
    private volatile CoroutineScope sideScope;
    private final int slot;
    private final SteerCoordinator steerCoordinator;
    private volatile boolean stopPressed;
    private volatile Takeover takeover;
    private String triggerActionGoal;
    private String triggerCondition;
    private String triggerThreadId;
    private String triggerWindowKey;
    private volatile List<String> usedGroups;
    private volatile WakeLockPort wakeHandoff;
    private String workflowAttemptId;

    /* JADX INFO: renamed from: workspaceKey$delegate, reason: from kotlin metadata */
    private final Lazy workspaceKey;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$beginScreenControl$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {3}, l = {130, 132, 133, 135, 136}, m = "beginScreenControl", n = {"e"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.beginScreenControl(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cleanup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {0, 1, 2}, l = {576, 604, 605, 641}, m = "cleanup", n = {"c", "c", "c"}, s = {"L$0", "L$0", "L$0"})
    static final class C17341 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C17341(Continuation<? super C17341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.cleanup(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$continueAfterScreenControl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {0}, l = {147, TarConstants.CHKSUM_OFFSET}, m = "continueAfterScreenControl", n = {"waitingTakeover"}, s = {"I$0"})
    static final class C17361 extends ContinuationImpl {
        int I$0;
        int label;
        /* synthetic */ Object result;

        C17361(Continuation<? super C17361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.continueAfterScreenControl(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$endScreenControl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {}, l = {141}, m = "endScreenControl", n = {}, s = {})
    static final class C17371 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C17371(Continuation<? super C17371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.endScreenControl(this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {0, 0, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 12, 12, 12, 13, 13, 14, 14}, l = {667, 684, 668, 669, 670, 671, 673, 684, 675, 676, 677, 678, 679, 680, 682, 684, 684}, m = "execute", n = {"priorTurns", "a", "priorTurns", "a", "m", "priorTurns", "a", "m", "ph", "priorTurns", "a", "m", "ph", "taskGate", "priorTurns", "a", "m", "ph", "taskGate", "rec", "priorTurns", "a", "m", "ph", "taskGate", "rec", "mem", "priorTurns", "a", "m", "ph", "taskGate", "rec", "mem", "web", "priorTurns", "a", "m", "ph", "taskGate", "rec", "mem", "web", "priorTurns", "a", "m", "ph", "taskGate", "rec", "mem", "web", "pr", "a", "pr", "t", "a", "pr", "agent", "a", "agent", "a", "agent"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1"})
    static final class C17381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        C17381(Continuation<? super C17381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$manualInput$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun", f = "TaskRun.kt", i = {}, l = {153}, m = "manualInput", n = {}, s = {})
    static final class C17411 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C17411(Continuation<? super C17411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TaskRun.this.manualInput(0, 0, null, this);
        }
    }

    public TaskRun(String conversationId, String goal, TaskService service, CoroutineScope scope, int i, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.conversationId = conversationId;
        this.goal = goal;
        this.service = service;
        this.scope = scope;
        this.slot = i;
        this.parallel = z;
        this.manualControl = new ManualControl();
        this.chipStages = new TaskStages(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.chipStages$lambda$1(this.f$0);
            }
        });
        this.provenance = new RunProvenance(null, null, 3, null);
        this.workspaceKey = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.workspaceKey_delegate$lambda$4(this.f$0);
            }
        });
        TaskEnvironment taskEnvironmentOf = TaskEnvironment.INSTANCE.of(service);
        this.env = taskEnvironmentOf;
        String strM7757ofL69QZhE = ModelSession.INSTANCE.m7757ofL69QZhE(conversationId);
        this.session = strM7757ofL69QZhE;
        this.phoneServices = PhoneServices.INSTANCE.of(service);
        MemoryRuntime memoryRuntimeOf = MemoryRuntime.INSTANCE.of(service);
        this.memoryRuntime = memoryRuntimeOf;
        FileRouteStore fileRouteStoreShared = FileRouteStore.INSTANCE.shared(service);
        this.routeStore = fileRouteStoreShared;
        this.recovery = TaskRecovery.INSTANCE.of(service);
        TaskRunState taskRunState = new TaskRunState(service, conversationId, taskEnvironmentOf, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TaskRun.runState$lambda$5(this.f$0));
            }
        });
        this.runState = taskRunState;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.key = string;
        RunInbox runInbox = new RunInbox();
        this.inbox = runInbox;
        this.steerCoordinator = new SteerCoordinator(service, conversationId, taskRunState, runInbox, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.loop;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.stopPressed);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.mcpExternalId;
            }
        });
        this.runControl = new TaskRunControl(service, conversationId, scope, taskRunState, runInbox, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.loop;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.gate;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.takeover;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.children;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.job;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.cancelRequested);
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.runControl$lambda$15(this.f$0, ((Boolean) obj).booleanValue());
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(TaskRun.runControl$lambda$16(this.f$0));
            }
        }, new TaskRun$runControl$9(this), getKey(), new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.runControl$lambda$17(this.f$0, ((Boolean) obj).booleanValue());
            }
        });
        this.runTeardown = new RunTeardown(service, conversationId, goal, taskRunState, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.kit;
            }
        }, taskEnvironmentOf, strM7757ofL69QZhE, memoryRuntimeOf, fileRouteStoreShared, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.workflowAttemptId;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.noticeTainted);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.provenance;
            }
        }, null);
        this.phoneRuntime = new PhoneRuntime(service, conversationId, scope, taskRunState, new TaskRun$phoneRuntime$1(this), new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.phone;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.takeover;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.gate;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.handoverRef;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.sideScope;
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getSandbox$app_release();
            }
        }, new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.phoneRuntime$lambda$28(this.f$0, (String) obj);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getWorkspaceKey$app_release();
            }
        });
        this.usedGroups = CollectionsKt.emptyList();
        this.liveEvents = new RunSink() { // from class: com.wangzan101.mika.task.TaskRun$liveEvents$1
            @Override // com.wangzan101.mika.core.run.record.RunSink
            public void media(int i2, byte[] bArr) {
                RunSink.DefaultImpls.media(this, i2, bArr);
            }

            @Override // com.wangzan101.mika.core.run.record.RunSink
            public void event(RunEvent e) {
                int size;
                Intrinsics.checkNotNullParameter(e, "e");
                if (e instanceof RunEvent.Activity) {
                    Object shownLock = this.this$0.getService().getTaskState$app_release().getShownLock();
                    TaskRun taskRun = this.this$0;
                    synchronized (shownLock) {
                        synchronized (taskRun.getRunState().getActivityLog$app_release()) {
                            taskRun.getRunState().getActivityLog$app_release().add(e);
                            size = taskRun.getRunState().getActivityLog$app_release().size();
                        }
                        taskRun.getRunState().get_activities$app_release().setValue(taskRun.getRunState().logView$app_release(size));
                        Unit unit = Unit.INSTANCE;
                    }
                    return;
                }
                boolean z2 = e instanceof RunEvent.State;
                if (z2) {
                    RunEvent.State state = (RunEvent.State) e;
                    if (Intrinsics.areEqual(state.getName(), "reply_interrupted")) {
                        this.this$0.steerCoordinator.onInterrupted(state.getDetail());
                        return;
                    }
                }
                if (z2) {
                    RunEvent.State state2 = (RunEvent.State) e;
                    if (Intrinsics.areEqual(state2.getName(), "reply_finished_before_steer")) {
                        this.this$0.steerCoordinator.onFinished(state2.getDetail());
                        return;
                    }
                }
                if (z2) {
                    RunEvent.State state3 = (RunEvent.State) e;
                    if (Intrinsics.areEqual(state3.getName(), "steer_received")) {
                        this.this$0.steerCoordinator.onSteerReceived(state3.getDetail());
                    }
                }
            }
        };
        this.sandbox = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.sandbox_delegate$lambda$31(this.f$0);
            }
        });
        this.audioSettings = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.audioSettings_delegate$lambda$32(this.f$0);
            }
        });
        this.legacyTranscribePort = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.legacyTranscribePort_delegate$lambda$34(this.f$0);
            }
        });
        this.imageSettings = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.imageSettings_delegate$lambda$38(this.f$0);
            }
        });
        this.imagePort = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.imagePort_delegate$lambda$41(this.f$0);
            }
        });
        this.audioPort = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun.audioPort_delegate$lambda$42(this.f$0);
            }
        });
    }

    public /* synthetic */ TaskRun(String str, String str2, TaskService taskService, CoroutineScope coroutineScope, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, taskService, coroutineScope, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? false : z);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: getService$app_release, reason: from getter */
    public final TaskService getService() {
        return this.service;
    }

    public final int getSlot() {
        return this.slot;
    }

    public final boolean getParallel() {
        return this.parallel;
    }

    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/task/TaskRun$ManualTarget;", "", "port", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "identity", "", "width", "", "height", "inputWidth", "inputHeight", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;Ljava/lang/String;IIII)V", "getPort", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "getIdentity", "()Ljava/lang/String;", "getWidth", "()I", "getHeight", "getInputWidth", "getInputHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ManualTarget {
        public static final int $stable = 8;
        private final int height;
        private final String identity;
        private final int inputHeight;
        private final int inputWidth;
        private final ScreenPort port;
        private final int width;

        public static /* synthetic */ ManualTarget copy$default(ManualTarget manualTarget, ScreenPort screenPort, String str, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                screenPort = manualTarget.port;
            }
            if ((i5 & 2) != 0) {
                str = manualTarget.identity;
            }
            String str2 = str;
            if ((i5 & 4) != 0) {
                i = manualTarget.width;
            }
            int i6 = i;
            if ((i5 & 8) != 0) {
                i2 = manualTarget.height;
            }
            int i7 = i2;
            if ((i5 & 16) != 0) {
                i3 = manualTarget.inputWidth;
            }
            int i8 = i3;
            if ((i5 & 32) != 0) {
                i4 = manualTarget.inputHeight;
            }
            return manualTarget.copy(screenPort, str2, i6, i7, i8, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ScreenPort getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIdentity() {
            return this.identity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getInputWidth() {
            return this.inputWidth;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getInputHeight() {
            return this.inputHeight;
        }

        public final ManualTarget copy(ScreenPort port, String identity, int width, int height, int inputWidth, int inputHeight) {
            Intrinsics.checkNotNullParameter(port, "port");
            Intrinsics.checkNotNullParameter(identity, "identity");
            return new ManualTarget(port, identity, width, height, inputWidth, inputHeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManualTarget)) {
                return false;
            }
            ManualTarget manualTarget = (ManualTarget) other;
            return Intrinsics.areEqual(this.port, manualTarget.port) && Intrinsics.areEqual(this.identity, manualTarget.identity) && this.width == manualTarget.width && this.height == manualTarget.height && this.inputWidth == manualTarget.inputWidth && this.inputHeight == manualTarget.inputHeight;
        }

        public int hashCode() {
            return (((((((((this.port.hashCode() * 31) + this.identity.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.inputWidth)) * 31) + Integer.hashCode(this.inputHeight);
        }

        public String toString() {
            return "ManualTarget(port=" + this.port + ", identity=" + this.identity + ", width=" + this.width + ", height=" + this.height + ", inputWidth=" + this.inputWidth + ", inputHeight=" + this.inputHeight + ")";
        }

        public ManualTarget(ScreenPort port, String identity, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(port, "port");
            Intrinsics.checkNotNullParameter(identity, "identity");
            this.port = port;
            this.identity = identity;
            this.width = i;
            this.height = i2;
            this.inputWidth = i3;
            this.inputHeight = i4;
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getIdentity() {
            return this.identity;
        }

        public final int getInputHeight() {
            return this.inputHeight;
        }

        public final int getInputWidth() {
            return this.inputWidth;
        }

        public final ScreenPort getPort() {
            return this.port;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public ManualControl getManualControl() {
        return this.manualControl;
    }

    public final Function1<Continuation<? super ManualTarget>, Object> getManualTargetNow$app_release() {
        return this.manualTargetNow;
    }

    public final void setManualTargetNow$app_release(Function1<? super Continuation<? super ManualTarget>, ? extends Object> function1) {
        this.manualTargetNow = function1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[Catch: CancellationException -> 0x005a, Exception -> 0x00c8, TryCatch #0 {Exception -> 0x00c8, blocks: (B:43:0x009d, B:46:0x00a3, B:49:0x00b0, B:51:0x00b6, B:53:0x00bc, B:55:0x00c4, B:38:0x0090, B:40:0x0094), top: B:71:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0 A[Catch: CancellationException -> 0x005a, Exception -> 0x00c8, TryCatch #0 {Exception -> 0x00c8, blocks: (B:43:0x009d, B:46:0x00a3, B:49:0x00b0, B:51:0x00b6, B:53:0x00bc, B:55:0x00c4, B:38:0x0090, B:40:0x0094), top: B:71:0x0090 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00d4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.task.ScreenControl
    public Object beginScreenControl(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Job job;
        int i;
        ManualControl manualControl;
        ManualTarget manualTarget;
        AgentLoop agentLoop;
        StateFlow<TaskState> state;
        TaskState value;
        ManualControl manualControl2;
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
        Object objBegin$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        z = true;
        boolean z = true;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objBegin$default);
                if (!this.stopPressed && (job = this.job) != null && job.isActive()) {
                    ManualControl manualControl3 = getManualControl();
                    anonymousClass1.label = 1;
                    objBegin$default = ManualControl.begin$default(manualControl3, 0L, anonymousClass1, 1, null);
                    if (objBegin$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(false);
            }
            if (i2 != 1) {
                try {
                    if (i2 == 2) {
                        ResultKt.throwOnFailure(objBegin$default);
                        z = true;
                        manualTarget = (ManualTarget) objBegin$default;
                        if (manualTarget == null) {
                            manualControl2 = getManualControl();
                            anonymousClass1.label = 3;
                            if (ManualControl.end$default(manualControl2, null, anonymousClass1, z ? 1 : 0, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            this.manualTarget = manualTarget;
                            agentLoop = this.loop;
                            if (agentLoop != null && (state = agentLoop.getState()) != null && (value = state.getValue()) != null) {
                                publish$app_release(value);
                            }
                        }
                        return Boxing.boxBoolean(z);
                    }
                    if (i2 == 3) {
                        ResultKt.throwOnFailure(objBegin$default);
                    } else {
                        if (i2 == 4) {
                            CancellationException cancellationException = (CancellationException) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objBegin$default);
                            throw cancellationException;
                        }
                        if (i2 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objBegin$default);
                    }
                } catch (Exception unused) {
                    i = 1;
                    manualControl = getManualControl();
                    anonymousClass1.label = 5;
                    if (ManualControl.end$default(manualControl, null, anonymousClass1, i, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                ResultKt.throwOnFailure(objBegin$default);
            }
            z = false;
            return Boxing.boxBoolean(z);
            if (((Boolean) objBegin$default).booleanValue()) {
                try {
                    Function1<? super Continuation<? super ManualTarget>, ? extends Object> function1 = this.manualTargetNow;
                    if (function1 != null) {
                        anonymousClass1.label = 2;
                        objBegin$default = function1.invoke(anonymousClass1);
                        if (objBegin$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        manualTarget = (ManualTarget) objBegin$default;
                    } else {
                        manualTarget = null;
                    }
                    if (manualTarget == null) {
                        manualControl2 = getManualControl();
                        anonymousClass1.label = 3;
                        if (ManualControl.end$default(manualControl2, null, anonymousClass1, z ? 1 : 0, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        z = false;
                    } else {
                        this.manualTarget = manualTarget;
                        agentLoop = this.loop;
                        if (agentLoop != null) {
                            publish$app_release(value);
                        }
                    }
                } catch (Exception unused2) {
                    manualControl = getManualControl();
                    anonymousClass1.label = 5;
                    if (ManualControl.end$default(manualControl, null, anonymousClass1, i, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(z);
            }
            return Boxing.boxBoolean(false);
        } catch (CancellationException e) {
            NonCancellable nonCancellable = NonCancellable.INSTANCE;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(null);
            anonymousClass1.L$0 = e;
            anonymousClass1.label = 4;
            if (BuildersKt.withContext(nonCancellable, anonymousClass3, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$beginScreenControl$3, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$beginScreenControl$3", f = "TaskRun.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (ManualControl.end$default(TaskRun.this.getManualControl(), null, this, 1, null) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object endScreenControl(Continuation<? super Unit> continuation) {
        C17371 c17371;
        StateFlow<TaskState> state;
        TaskState value;
        if (continuation instanceof C17371) {
            c17371 = (C17371) continuation;
            if ((c17371.label & Integer.MIN_VALUE) != 0) {
                c17371.label -= Integer.MIN_VALUE;
            } else {
                c17371 = new C17371(continuation);
            }
        } else {
            c17371 = new C17371(continuation);
        }
        Object obj = c17371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.manualTarget = null;
            ManualControl manualControl = getManualControl();
            c17371.label = 1;
            if (ManualControl.end$default(manualControl, null, c17371, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AgentLoop agentLoop = this.loop;
        if (agentLoop != null && (state = agentLoop.getState()) != null && (value = state.getValue()) != null) {
            publish$app_release(value);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.task.ScreenControl
    public Object continueAfterScreenControl(Continuation<? super Unit> continuation) {
        C17361 c17361;
        int i;
        StateFlow<Takeover.Stage> stage;
        Takeover takeover;
        if (continuation instanceof C17361) {
            c17361 = (C17361) continuation;
            if ((c17361.label & Integer.MIN_VALUE) != 0) {
                c17361.label -= Integer.MIN_VALUE;
            } else {
                c17361 = new C17361(continuation);
            }
        } else {
            c17361 = new C17361(continuation);
        }
        Object obj = c17361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c17361.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Takeover takeover2 = this.takeover;
            i = ((takeover2 == null || (stage = takeover2.getStage()) == null) ? null : stage.getValue()) == Takeover.Stage.Waiting ? 1 : 0;
            c17361.I$0 = i;
            c17361.label = 1;
            if (endScreenControl(c17361) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                i = c17361.I$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        if (i == 0 || (takeover = this.takeover) == null) {
            return Unit.INSTANCE;
        }
        c17361.label = 2;
        if (Takeover.handBack$default(takeover, null, c17361, 1, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object manualInput(int i, int i2, Function2<? super ManualTarget, ? super Continuation<? super ActionResult>, ? extends Object> function2, Continuation<? super Boolean> continuation) throws Throwable {
        C17411 c17411;
        if (continuation instanceof C17411) {
            c17411 = (C17411) continuation;
            if ((c17411.label & Integer.MIN_VALUE) != 0) {
                c17411.label -= Integer.MIN_VALUE;
            } else {
                c17411 = new C17411(continuation);
            }
        } else {
            c17411 = new C17411(continuation);
        }
        Object objUserInput = c17411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c17411.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objUserInput);
            long version = getManualControl().getVersion();
            ManualControl manualControl = getManualControl();
            C17422 c17422 = new C17422(version, i, i2, function2, null);
            c17411.label = 1;
            objUserInput = manualControl.userInput(c17422, c17411);
            if (objUserInput == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objUserInput);
        }
        Boolean bool = (Boolean) objUserInput;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$manualInput$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$manualInput$2", f = "TaskRun.kt", i = {1}, l = {TarConstants.PREFIXLEN, 159, 159}, m = "invokeSuspend", n = {"target"}, s = {"L$0"})
    static final class C17422 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ Function2<ManualTarget, Continuation<? super ActionResult>, Object> $act;
        final /* synthetic */ int $height;
        final /* synthetic */ long $version;
        final /* synthetic */ int $width;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17422(long j, int i, int i2, Function2<? super ManualTarget, ? super Continuation<? super ActionResult>, ? extends Object> function2, Continuation<? super C17422> continuation) {
            super(1, continuation);
            this.$version = j;
            this.$width = i;
            this.$height = i2;
            this.$act = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TaskRun.this.new C17422(this.$version, this.$width, this.$height, this.$act, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C17422) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00cd A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ManualTarget manualTarget;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = false;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (TaskRun.this.getManualControl().getVersion() != this.$version) {
                        return Boxing.boxBoolean(false);
                    }
                    Function1<Continuation<? super ManualTarget>, Object> manualTargetNow$app_release = TaskRun.this.getManualTargetNow$app_release();
                    if (manualTargetNow$app_release != null) {
                        this.label = 1;
                        obj = manualTargetNow$app_release.invoke(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Boxing.boxBoolean(false);
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    manualTarget = (ManualTarget) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Function2<ManualTarget, Continuation<? super ActionResult>, Object> function2 = this.$act;
                    this.L$0 = null;
                    this.label = 3;
                    obj = function2.invoke(manualTarget, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                z = obj instanceof ActionResult.Ok;
                return Boxing.boxBoolean(z);
                ManualTarget manualTarget2 = (ManualTarget) obj;
                if (manualTarget2 != null) {
                    manualTarget = TaskRun.this.manualTarget;
                    if (manualTarget == null) {
                        return Boxing.boxBoolean(false);
                    }
                    if (!Intrinsics.areEqual(manualTarget.getIdentity(), manualTarget2.getIdentity()) || this.$width != manualTarget2.getWidth() || this.$height != manualTarget2.getHeight() || manualTarget.getWidth() != this.$width || manualTarget.getHeight() != this.$height || manualTarget.getInputWidth() != manualTarget2.getInputWidth() || manualTarget.getInputHeight() != manualTarget2.getInputHeight()) {
                        return Boxing.boxBoolean(false);
                    }
                    this.L$0 = manualTarget;
                    this.label = 2;
                    if (manualTarget.getPort().checkAppAccess(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Function2<ManualTarget, Continuation<? super ActionResult>, Object> function3 = this.$act;
                    this.L$0 = null;
                    this.label = 3;
                    obj = function3.invoke(manualTarget, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    z = obj instanceof ActionResult.Ok;
                    return Boxing.boxBoolean(z);
                }
                return Boxing.boxBoolean(false);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: getActivePhoneDisplay$app_release, reason: from getter */
    public final AgentDisplay getActivePhoneDisplay() {
        return this.activePhoneDisplay;
    }

    public final void setActivePhoneDisplay$app_release(AgentDisplay agentDisplay) {
        this.activePhoneDisplay = agentDisplay;
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public Object resizeScreen(int i, int i2, Continuation<? super Boolean> continuation) {
        Job job;
        AgentDisplay agentDisplay;
        if (i < 64 || i2 < 64 || (job = this.job) == null || !job.isActive()) {
            return Boxing.boxBoolean(false);
        }
        if (!this.runState.get_webOpen$app_release().getValue().booleanValue() && (agentDisplay = this.activePhoneDisplay) != null) {
            PhoneViewport phoneViewport = PhoneViewportKt.phoneViewport(i, i2, this.service.getResources().getDisplayMetrics().densityDpi);
            return Intrinsics.areEqual(this.appliedViewport, TuplesKt.to(Boxing.boxInt(agentDisplay.getDisplayId()), phoneViewport)) ? Boxing.boxBoolean(true) : getManualControl().reconfigure(new C17442(agentDisplay, phoneViewport, null), continuation);
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$resizeScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$resizeScreen$2", f = "TaskRun.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class C17442 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ AgentDisplay $display;
        final /* synthetic */ PhoneViewport $viewport;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17442(AgentDisplay agentDisplay, PhoneViewport phoneViewport, Continuation<? super C17442> continuation) {
            super(1, continuation);
            this.$display = agentDisplay;
            this.$viewport = phoneViewport;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return TaskRun.this.new C17442(this.$display, this.$viewport, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C17442) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$resizeScreen$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TaskRun.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$resizeScreen$2$1", f = "TaskRun.kt", i = {}, l = {178, 183}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ AgentDisplay $display;
            final /* synthetic */ PhoneViewport $viewport;
            int label;
            final /* synthetic */ TaskRun this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(TaskRun taskRun, AgentDisplay agentDisplay, PhoneViewport phoneViewport, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = taskRun;
                this.$display = agentDisplay;
                this.$viewport = phoneViewport;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$display, this.$viewport, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Job job;
                Takeover takeover;
                Object objResize;
                ManualTarget manualTargetCopy$default;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.getRunState().get_webOpen$app_release().getValue().booleanValue() || (job = this.this$0.getJob()) == null || !job.isActive() || this.this$0.getActivePhoneDisplay() != this.$display || ((takeover = this.this$0.getTakeover()) != null && takeover.getHandedOver())) {
                        return Boxing.boxBoolean(false);
                    }
                    this.label = 1;
                    objResize = this.$display.resize(this.$viewport.getWidth(), this.$viewport.getHeight(), this.$viewport.getDpi(), this);
                    if (objResize == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        objResize = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Boxing.boxBoolean(true);
                }
                if (!((Boolean) objResize).booleanValue()) {
                    return Boxing.boxBoolean(false);
                }
                this.this$0.appliedViewport = TuplesKt.to(Boxing.boxInt(this.$display.getDisplayId()), this.$viewport);
                TaskRun taskRun = this.this$0;
                ManualTarget manualTarget = taskRun.manualTarget;
                if (manualTarget != null) {
                    ManualTarget manualTarget2 = Intrinsics.areEqual(manualTarget.getIdentity(), new StringBuilder("phone:").append(this.$display.getDisplayId()).toString()) ? manualTarget : null;
                    if (manualTarget2 != null) {
                        manualTargetCopy$default = ManualTarget.copy$default(manualTarget2, null, null, this.$display.getPreviewWidth$app_release(), this.$display.getPreviewHeight$app_release(), this.$display.getWidth(), this.$display.getHeight(), 3, null);
                    } else {
                        manualTargetCopy$default = null;
                    }
                } else {
                    manualTargetCopy$default = null;
                }
                taskRun.manualTarget = manualTargetCopy$default;
                this.label = 2;
                if (TimeoutKt.withTimeoutOrNull(2000L, new C02722(this.$display, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Boxing.boxBoolean(true);
            }

            /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$resizeScreen$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TaskRun.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$resizeScreen$2$1$2", f = "TaskRun.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
            static final class C02722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
                final /* synthetic */ AgentDisplay $display;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C02722(AgentDisplay agentDisplay, Continuation<? super C02722> continuation) {
                    super(2, continuation);
                    this.$display = agentDisplay;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C02722(this.$display, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
                    return ((C02722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        obj = FlowKt.first(FlowKt.filterNotNull(this.$display.getFrames()), this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return obj;
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(TaskRun.this, this.$display, this.$viewport, null), this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$touchScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "target", "Lcom/wangzan101/mika/task/TaskRun$ManualTarget;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$touchScreen$2", f = "TaskRun.kt", i = {}, l = {194, 195}, m = "invokeSuspend", n = {}, s = {})
    static final class C17512 extends SuspendLambda implements Function2<ManualTarget, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ int $height;
        final /* synthetic */ boolean $swipe;
        final /* synthetic */ int $width;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17512(int i, int i2, int i3, int i4, int i5, int i6, boolean z, long j, Continuation<? super C17512> continuation) {
            super(2, continuation);
            this.$x1 = i;
            this.$y1 = i2;
            this.$width = i3;
            this.$height = i4;
            this.$x2 = i5;
            this.$y2 = i6;
            this.$swipe = z;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17512 c17512 = new C17512(this.$x1, this.$y1, this.$width, this.$height, this.$x2, this.$y2, this.$swipe, this.$durationMs, continuation);
            c17512.L$0 = obj;
            return c17512;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ManualTarget manualTarget, Continuation<? super ActionResult> continuation) {
            return ((C17512) create(manualTarget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objTapXY;
            Object objSwipe;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objSwipe = obj;
                    return (ActionResult) objSwipe;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objTapXY = obj;
                return (ActionResult) objTapXY;
            }
            ResultKt.throwOnFailure(obj);
            ManualTarget manualTarget = (ManualTarget) this.L$0;
            Pair<Integer, Integer> pairControlPoint = ScreenControlKt.controlPoint(this.$x1, this.$y1, this.$width, this.$height, manualTarget.getInputWidth(), manualTarget.getInputHeight());
            Pair<Integer, Integer> pairControlPoint2 = ScreenControlKt.controlPoint(this.$x2, this.$y2, this.$width, this.$height, manualTarget.getInputWidth(), manualTarget.getInputHeight());
            if (this.$swipe) {
                this.label = 1;
                objSwipe = manualTarget.getPort().swipe(pairControlPoint.getFirst().intValue(), pairControlPoint.getSecond().intValue(), pairControlPoint2.getFirst().intValue(), pairControlPoint2.getSecond().intValue(), RangesKt.coerceIn(this.$durationMs, 50L, 2000L), this);
                if (objSwipe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) objSwipe;
            }
            this.label = 2;
            objTapXY = manualTarget.getPort().tapXY(pairControlPoint.getFirst().intValue(), pairControlPoint.getSecond().intValue(), this);
            if (objTapXY == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (ActionResult) objTapXY;
        }
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public Object touchScreen(int i, int i2, int i3, int i4, int i5, int i6, long j, boolean z, Continuation<? super Boolean> continuation) {
        if (i <= 0 || i2 <= 0 || i3 < 0 || i3 >= i || i5 < 0 || i5 >= i || i4 < 0 || i4 >= i2 || i6 < 0 || i6 >= i2) {
            return Boxing.boxBoolean(false);
        }
        return manualInput(i, i2, new C17512(i3, i4, i, i2, i5, i6, z, j, null), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$screenBack$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "it", "Lcom/wangzan101/mika/task/TaskRun$ManualTarget;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$screenBack$2", f = "TaskRun.kt", i = {}, l = {199}, m = "invokeSuspend", n = {}, s = {})
    static final class C17462 extends SuspendLambda implements Function2<ManualTarget, Continuation<? super ActionResult>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C17462(Continuation<? super C17462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17462 c17462 = new C17462(continuation);
            c17462.L$0 = obj;
            return c17462;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ManualTarget manualTarget, Continuation<? super ActionResult> continuation) {
            return ((C17462) create(manualTarget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((ManualTarget) this.L$0).getPort().back(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$screenText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "it", "Lcom/wangzan101/mika/task/TaskRun$ManualTarget;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$screenText$2", f = "TaskRun.kt", i = {}, l = {200}, m = "invokeSuspend", n = {}, s = {})
    static final class C17472 extends SuspendLambda implements Function2<ManualTarget, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $text;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17472(String str, Continuation<? super C17472> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17472 c17472 = new C17472(this.$text, continuation);
            c17472.L$0 = obj;
            return c17472;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ManualTarget manualTarget, Continuation<? super ActionResult> continuation) {
            return ((C17472) create(manualTarget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((ManualTarget) this.L$0).getPort().typeText(null, null, this.$text, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public Object screenBack(int i, int i2, Continuation<? super Boolean> continuation) {
        return manualInput(i, i2, new C17462(null), continuation);
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public Object screenText(int i, int i2, String str, Continuation<? super Boolean> continuation) {
        return manualInput(i, i2, new C17472(str, null), continuation);
    }

    /* JADX INFO: renamed from: getChipStages$app_release, reason: from getter */
    public final TaskStages getChipStages() {
        return this.chipStages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit chipStages$lambda$1(TaskRun taskRun) {
        try {
            taskRun.service.refreshNotifications$app_release(taskRun);
        } catch (RuntimeException e) {
            Log.w("MikaTask", "could not refresh stage notification", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getProvenance$app_release, reason: from getter */
    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    public final void setProvenance$app_release(RunProvenance runProvenance) {
        Intrinsics.checkNotNullParameter(runProvenance, "<set-?>");
        this.provenance = runProvenance;
    }

    /* JADX INFO: renamed from: getTriggerWindowKey$app_release, reason: from getter */
    public final String getTriggerWindowKey() {
        return this.triggerWindowKey;
    }

    public final void setTriggerWindowKey$app_release(String str) {
        this.triggerWindowKey = str;
    }

    /* JADX INFO: renamed from: getTriggerActionGoal$app_release, reason: from getter */
    public final String getTriggerActionGoal() {
        return this.triggerActionGoal;
    }

    public final void setTriggerActionGoal$app_release(String str) {
        this.triggerActionGoal = str;
    }

    /* JADX INFO: renamed from: getTriggerCondition$app_release, reason: from getter */
    public final String getTriggerCondition() {
        return this.triggerCondition;
    }

    public final void setTriggerCondition$app_release(String str) {
        this.triggerCondition = str;
    }

    /* JADX INFO: renamed from: getTriggerThreadId$app_release, reason: from getter */
    public final String getTriggerThreadId() {
        return this.triggerThreadId;
    }

    public final void setTriggerThreadId$app_release(String str) {
        this.triggerThreadId = str;
    }

    /* JADX INFO: renamed from: getMcpExternalId$app_release, reason: from getter */
    public final String getMcpExternalId() {
        return this.mcpExternalId;
    }

    public final void setMcpExternalId$app_release(String str) {
        this.mcpExternalId = str;
    }

    /* JADX INFO: renamed from: getWorkflowAttemptId$app_release, reason: from getter */
    public final String getWorkflowAttemptId() {
        return this.workflowAttemptId;
    }

    public final void setWorkflowAttemptId$app_release(String str) {
        this.workflowAttemptId = str;
    }

    /* JADX INFO: renamed from: getBrief$app_release, reason: from getter */
    public final String getBrief() {
        return this.brief;
    }

    public final void setBrief$app_release(String str) {
        this.brief = str;
    }

    /* JADX INFO: renamed from: getChannelPeer$app_release, reason: from getter */
    public final ChannelPeer getChannelPeer() {
        return this.channelPeer;
    }

    public final void setChannelPeer$app_release(ChannelPeer channelPeer) {
        this.channelPeer = channelPeer;
    }

    /* JADX INFO: renamed from: getChannelMessageId$app_release, reason: from getter */
    public final String getChannelMessageId() {
        return this.channelMessageId;
    }

    public final void setChannelMessageId$app_release(String str) {
        this.channelMessageId = str;
    }

    /* JADX INFO: renamed from: getResultReadyAtMs$app_release, reason: from getter */
    public final long getResultReadyAtMs() {
        return this.resultReadyAtMs;
    }

    public final boolean getConditionCheck$app_release() {
        return this.triggerActionGoal != null;
    }

    /* JADX INFO: renamed from: getChildren$app_release, reason: from getter */
    public final ChildAgentRunner getChildren() {
        return this.children;
    }

    public final void setChildren$app_release(ChildAgentRunner childAgentRunner) {
        this.children = childAgentRunner;
    }

    /* JADX INFO: renamed from: getMcpConnections$app_release, reason: from getter */
    public final McpConnections getMcpConnections() {
        return this.mcpConnections;
    }

    public final void setMcpConnections$app_release(McpConnections mcpConnections) {
        this.mcpConnections = mcpConnections;
    }

    public final List<McpConnection> mcpEndpoints$app_release() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        McpConnections mcpConnections = this.mcpConnections;
        if (mcpConnections != null) {
            listCreateListBuilder.addAll(mcpConnections.getConnections());
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey workspaceKey_delegate$lambda$4(TaskRun taskRun) {
        return WorkspaceResolver.INSTANCE.resolveFor(taskRun.service, taskRun.conversationId);
    }

    public final WorkspaceKey getWorkspaceKey$app_release() {
        return (WorkspaceKey) this.workspaceKey.getValue();
    }

    /* JADX INFO: renamed from: getEnv$app_release, reason: from getter */
    public final TaskEnvironment getEnv() {
        return this.env;
    }

    /* JADX INFO: renamed from: getSession-ONFMWcQ$app_release, reason: not valid java name and from getter */
    public final String getSession() {
        return this.session;
    }

    /* JADX INFO: renamed from: getPhoneServices$app_release, reason: from getter */
    public final PhoneServices getPhoneServices() {
        return this.phoneServices;
    }

    /* JADX INFO: renamed from: getMemoryRuntime$app_release, reason: from getter */
    public final MemoryRuntime getMemoryRuntime() {
        return this.memoryRuntime;
    }

    /* JADX INFO: renamed from: getRouteStore$app_release, reason: from getter */
    public final FileRouteStore getRouteStore() {
        return this.routeStore;
    }

    /* JADX INFO: renamed from: getRecovery$app_release, reason: from getter */
    public final TaskRecovery getRecovery() {
        return this.recovery;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runState$lambda$5(TaskRun taskRun) {
        return taskRun.service.getTaskState$app_release().getShownRun() == taskRun;
    }

    /* JADX INFO: renamed from: getRunState$app_release, reason: from getter */
    public final TaskRunState getRunState() {
        return this.runState;
    }

    @Override // com.wangzan101.mika.task.ScreenControl
    public String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: getInbox$app_release, reason: from getter */
    public final RunInbox getInbox() {
        return this.inbox;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runControl$lambda$15(TaskRun taskRun, boolean z) {
        taskRun.cancelRequested = z;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runControl$lambda$16(TaskRun taskRun) {
        return taskRun.service.getTaskState$app_release().getShownRun() == taskRun;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runControl$lambda$17(TaskRun taskRun, boolean z) {
        taskRun.stopPressed = z;
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getPhoneRuntime$app_release, reason: from getter */
    public final PhoneRuntime getPhoneRuntime() {
        return this.phoneRuntime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit phoneRuntime$lambda$28(TaskRun taskRun, String str) {
        taskRun.muteFailedFor = str;
        return Unit.INSTANCE;
    }

    public final StateFlow<TaskState> getState() {
        return this.runState.getState();
    }

    public final StateFlow<String> getRunId() {
        return this.runState.getRunId();
    }

    public final StateFlow<List<SharedFile>> getSharedFiles() {
        return this.runState.getSharedFiles();
    }

    public final StateFlow<List<GeneratedAudio>> getAudios() {
        return this.runState.getAudios();
    }

    public final StateFlow<List<GeneratedPhoto>> getPhotos() {
        return this.runState.getPhotos();
    }

    public final StateFlow<Takeover.Stage> getTakeoverStage() {
        return this.runState.getTakeoverStage();
    }

    public final StateFlow<Bitmap> getFrames() {
        return this.runState.getFrames();
    }

    public final StateFlow<Bitmap> getPhoneFrames() {
        return this.runState.getPhoneFrames();
    }

    public final StateFlow<List<RunEvent.Activity>> getActivities() {
        return this.runState.getActivities();
    }

    public final StateFlow<Integer> getDisplayId() {
        return this.runState.getDisplayId();
    }

    public final StateFlow<PipInput> getPipInput() {
        return this.runState.getPipInput();
    }

    public final StateFlow<Boolean> getPipSoundOn() {
        return this.runState.getPipSoundOn();
    }

    public final StateFlow<Boolean> getWebOpen() {
        return this.runState.getWebOpen();
    }

    public final StateFlow<List<SteerNote>> getSteers() {
        return this.runState.getSteers();
    }

    public final void show() {
        synchronized (this.service.getTaskState$app_release().getShownLock()) {
            this.service.getTaskState$app_release().setShownRun(this);
            this.runState.copyOut$app_release();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Job getJob() {
        return this.job;
    }

    public final void setJob$app_release(Job job) {
        this.job = job;
        if (!this.cancelRequested || job == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: renamed from: getStopPressed$app_release, reason: from getter */
    public final boolean getStopPressed() {
        return this.stopPressed;
    }

    public final void setStopPressed$app_release(boolean z) {
        this.stopPressed = z;
    }

    /* JADX INFO: renamed from: getLoop$app_release, reason: from getter */
    public final AgentLoop getLoop() {
        return this.loop;
    }

    public final void setLoop$app_release(AgentLoop agentLoop) {
        this.loop = agentLoop;
    }

    public final Delivery.Ask getActiveAsk() {
        return this.runControl.getActiveAsk();
    }

    /* JADX INFO: renamed from: getGate$app_release, reason: from getter */
    public final TaskGate getGate() {
        return this.gate;
    }

    public final void setGate$app_release(TaskGate taskGate) {
        this.gate = taskGate;
    }

    public final Takeover getTakeover() {
        return this.takeover;
    }

    public final void setTakeover$app_release(Takeover takeover) {
        this.takeover = takeover;
    }

    public final String getMuteFailedFor() {
        return this.muteFailedFor;
    }

    /* JADX INFO: renamed from: getWakeHandoff$app_release, reason: from getter */
    public final WakeLockPort getWakeHandoff() {
        return this.wakeHandoff;
    }

    public final void setWakeHandoff$app_release(WakeLockPort wakeLockPort) {
        this.wakeHandoff = wakeLockPort;
    }

    public final boolean getShellDied() {
        return this.shellDied;
    }

    public final void setShellDied$app_release(boolean z) {
        this.shellDied = z;
    }

    /* JADX INFO: renamed from: getPhone$app_release, reason: from getter */
    public final PhoneSide getPhone() {
        return this.phone;
    }

    public final void setPhone$app_release(PhoneSide phoneSide) {
        this.phone = phoneSide;
    }

    public final void cancel() {
        this.runControl.cancel();
        if (getManualControl().getState().getValue() != ManualControl.State.Automatic) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17331(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$cancel$1", f = "TaskRun.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
    static final class C17331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17331(Continuation<? super C17331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new C17331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRun.this.getManualControl().close(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$resume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$resume$1", f = "TaskRun.kt", i = {}, l = {355}, m = "invokeSuspend", n = {}, s = {})
    static final class C17451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17451(Continuation<? super C17451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new C17451(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRun.this.continueAfterScreenControl(this) == coroutine_suspended) {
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

    public final void resume() {
        if (getManualControl().getState().getValue() == ManualControl.State.Manual) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17451(null), 3, null);
        } else {
            this.runControl.resume();
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$takeoverAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$takeoverAction$1", f = "TaskRun.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {})
    static final class C17501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Takeover, Continuation<? super Boolean>, Object> $action;
        final /* synthetic */ Takeover $current;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C17501(Function2<? super Takeover, ? super Continuation<? super Boolean>, ? extends Object> function2, Takeover takeover, Continuation<? super C17501> continuation) {
            super(2, continuation);
            this.$action = function2;
            this.$current = takeover;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new C17501(this.$action, this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17501) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$takeoverAction$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TaskRun.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$takeoverAction$1$1", f = "TaskRun.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
        static final class C02731 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Function2<Takeover, Continuation<? super Boolean>, Object> $action;
            final /* synthetic */ Takeover $current;
            int label;
            final /* synthetic */ TaskRun this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C02731(Function2<? super Takeover, ? super Continuation<? super Boolean>, ? extends Object> function2, Takeover takeover, TaskRun taskRun, Continuation<? super C02731> continuation) {
                super(1, continuation);
                this.$action = function2;
                this.$current = takeover;
                this.this$0 = taskRun;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C02731(this.$action, this.$current, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C02731) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function2<Takeover, Continuation<? super Boolean>, Object> function2 = this.$action;
                    Takeover takeover = this.$current;
                    this.label = 1;
                    obj = function2.invoke(takeover, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                TaskRun taskRun = this.this$0;
                if (((Boolean) obj).booleanValue()) {
                    taskRun.manualTarget = null;
                }
                return obj;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRun.this.getManualControl().end(new C02731(this.$action, this.$current, TaskRun.this, null), this) == coroutine_suspended) {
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

    private final void takeoverAction(Function2<? super Takeover, ? super Continuation<? super Boolean>, ? extends Object> action) {
        Takeover takeover = this.takeover;
        if (takeover == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C17501(action, takeover, null), 3, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$takeOver$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/takeover/Takeover;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$takeOver$1", f = "TaskRun.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
    static final class C17491 extends SuspendLambda implements Function2<Takeover, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $waitKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17491(Integer num, Continuation<? super C17491> continuation) {
            super(2, continuation);
            this.$waitKey = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17491 c17491 = new C17491(this.$waitKey, continuation);
            c17491.L$0 = obj;
            return c17491;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Takeover takeover, Continuation<? super Boolean> continuation) {
            return ((C17491) create(takeover, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((Takeover) this.L$0).handOver(this.$waitKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$handBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/takeover/Takeover;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$handBack$1", f = "TaskRun.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    static final class C17401 extends SuspendLambda implements Function2<Takeover, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $waitKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17401(Integer num, Continuation<? super C17401> continuation) {
            super(2, continuation);
            this.$waitKey = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17401 c17401 = new C17401(this.$waitKey, continuation);
            c17401.L$0 = obj;
            return c17401;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Takeover takeover, Continuation<? super Boolean> continuation) {
            return ((C17401) create(takeover, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((Takeover) this.L$0).handBack(this.$waitKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final void takeOver(Integer waitKey) {
        takeoverAction(new C17491(waitKey, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$finishedMyself$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/takeover/Takeover;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$finishedMyself$1", f = "TaskRun.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
    static final class C17391 extends SuspendLambda implements Function2<Takeover, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $waitKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17391(Integer num, Continuation<? super C17391> continuation) {
            super(2, continuation);
            this.$waitKey = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17391 c17391 = new C17391(this.$waitKey, continuation);
            c17391.L$0 = obj;
            return c17391;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Takeover takeover, Continuation<? super Boolean> continuation) {
            return ((C17391) create(takeover, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((Takeover) this.L$0).finishedMyself(this.$waitKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final void handBack(Integer waitKey) {
        takeoverAction(new C17401(waitKey, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$skip$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/takeover/Takeover;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$skip$1", f = "TaskRun.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {})
    static final class C17481 extends SuspendLambda implements Function2<Takeover, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $waitKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17481(Integer num, Continuation<? super C17481> continuation) {
            super(2, continuation);
            this.$waitKey = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17481 c17481 = new C17481(this.$waitKey, continuation);
            c17481.L$0 = obj;
            return c17481;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Takeover takeover, Continuation<? super Boolean> continuation) {
            return ((C17481) create(takeover, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((Takeover) this.L$0).skip(this.$waitKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final void finishedMyself(Integer waitKey) {
        takeoverAction(new C17391(waitKey, null));
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$putAside$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/wangzan101/mika/takeover/Takeover;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$putAside$1", f = "TaskRun.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
    static final class C17431 extends SuspendLambda implements Function2<Takeover, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Integer $waitKey;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17431(Integer num, Continuation<? super C17431> continuation) {
            super(2, continuation);
            this.$waitKey = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17431 c17431 = new C17431(this.$waitKey, continuation);
            c17431.L$0 = obj;
            return c17431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Takeover takeover, Continuation<? super Boolean> continuation) {
            return ((C17431) create(takeover, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ((Takeover) this.L$0).putAside(this.$waitKey, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    public final void skip(Integer waitKey) {
        takeoverAction(new C17481(waitKey, null));
    }

    public final void putAside(Integer waitKey) {
        takeoverAction(new C17431(waitKey, null));
    }

    public final void togglePipSound() {
        this.phoneRuntime.togglePipSound();
    }

    public final void answer(String text, Function0<Unit> tooLate) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tooLate, "tooLate");
        this.runControl.answer(text, tooLate);
    }

    public final Object answerFromChannel(String str, String str2, Continuation<? super Boolean> continuation) {
        return this.runControl.answerFromChannel(str, str2, continuation);
    }

    public final boolean cancelAsk(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
        return this.runControl.cancelAsk(askId);
    }

    public static /* synthetic */ void steer$default(TaskRun taskRun, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = UUID.randomUUID().toString();
        }
        taskRun.steer(str, str2);
    }

    public final void steer(String text, String messageId) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.steerCoordinator.steer(text, messageId);
    }

    public final String steerRemote(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.steerCoordinator.steerRemote(text);
    }

    public final boolean withdrawSteer(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        return this.steerCoordinator.withdrawSteer(messageId);
    }

    public static /* synthetic */ void handoffUnconsumed$default(TaskRun taskRun, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = taskRun.stopPressed;
        }
        taskRun.handoffUnconsumed(z);
    }

    public final void handoffUnconsumed(boolean cancelled) {
        this.steerCoordinator.handoffUnconsumed(cancelled);
    }

    public final List<String> getUsedGroups() {
        return this.usedGroups;
    }

    public final List<String> joinedSteers() {
        return this.steerCoordinator.joinedSteers();
    }

    public final List<String> joinedInterrupted() {
        return this.steerCoordinator.joinedInterrupted();
    }

    public final List<String> joinedFinished() {
        return this.steerCoordinator.joinedFinished();
    }

    /* JADX INFO: renamed from: getLiveEvents$app_release, reason: from getter */
    public final RunSink getLiveEvents() {
        return this.liveEvents;
    }

    public final void confirm(ConfirmChoice choice, Integer key) {
        Intrinsics.checkNotNullParameter(choice, "choice");
        this.runControl.confirm(choice, key);
    }

    public final void end(TaskState end) {
        Intrinsics.checkNotNullParameter(end, "end");
        this.runControl.end(end);
    }

    public final void queue(int position) {
        this.runControl.queue(position);
    }

    public final void dequeue() {
        this.runControl.dequeue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidSandbox sandbox_delegate$lambda$31(TaskRun taskRun) {
        return new AndroidSandbox(taskRun.service, SandboxState.INSTANCE.get(taskRun.service), new TaskRun$sandbox$2$1(taskRun));
    }

    public final AndroidSandbox getSandbox$app_release() {
        return (AndroidSandbox) this.sandbox.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VoiceSettings audioSettings_delegate$lambda$32(TaskRun taskRun) {
        return VoiceSettings.INSTANCE.get(taskRun.service);
    }

    public final VoiceSettings getAudioSettings$app_release() {
        return (VoiceSettings) this.audioSettings.getValue();
    }

    private final AndroidTranscribePort getLegacyTranscribePort() {
        return (AndroidTranscribePort) this.legacyTranscribePort.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidTranscribePort legacyTranscribePort_delegate$lambda$34(final TaskRun taskRun) {
        VoiceModelEnvironment voiceModelEnvironment = VoiceModelEnvironment.INSTANCE.get(taskRun.service);
        SpeechChoice value = SpeechSettings.INSTANCE.get(taskRun.service).getChoice().getValue();
        SpeechChoice.Provider provider = value instanceof SpeechChoice.Provider ? (SpeechChoice.Provider) value : null;
        if (provider == null || ProviderStore.INSTANCE.get(taskRun.service).provider(provider.getProviderId()) == null) {
            return null;
        }
        return new AndroidTranscribePort(taskRun.service, taskRun.conversationId, provider, voiceModelEnvironment.getStt(), null, new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.legacyTranscribePort_delegate$lambda$34$lambda$33(this.f$0, (String) obj);
            }
        }, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey legacyTranscribePort_delegate$lambda$34$lambda$33(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskRun.getWorkspaceKey$app_release();
    }

    public final TranscribePort getTranscribePort$app_release() {
        if (this.provenance.getOrigin() != RunOrigin.Ui) {
            return null;
        }
        final VoiceModelEnvironment voiceModelEnvironment = VoiceModelEnvironment.INSTANCE.get(this.service);
        return TaskRunKt.taskTranscribePort(this.provenance.getOrigin(), voiceModelEnvironment.getStt(), new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun._get_transcribePort_$lambda$35(this.f$0);
            }
        }, new Function0() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaskRun._get_transcribePort_$lambda$37(this.f$0, voiceModelEnvironment);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranscribePort _get_transcribePort_$lambda$35(TaskRun taskRun) {
        return taskRun.getLegacyTranscribePort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TranscribePort _get_transcribePort_$lambda$37(final TaskRun taskRun, VoiceModelEnvironment voiceModelEnvironment) {
        return new AndroidTranscribePort(taskRun.service, taskRun.conversationId, null, voiceModelEnvironment.getStt(), null, new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun._get_transcribePort_$lambda$37$lambda$36(this.f$0, (String) obj);
            }
        }, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey _get_transcribePort_$lambda$37$lambda$36(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskRun.getWorkspaceKey$app_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageModelSettings imageSettings_delegate$lambda$38(TaskRun taskRun) {
        return ImageModelSettings.INSTANCE.get(taskRun.service);
    }

    public final ImageModelSettings getImageSettings$app_release() {
        return (ImageModelSettings) this.imageSettings.getValue();
    }

    public final AndroidImagePort getImagePort$app_release() {
        return (AndroidImagePort) this.imagePort.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidImagePort imagePort_delegate$lambda$41(TaskRun taskRun) {
        ImageCapabilities imageCapabilitiesCapabilities;
        ImageModel imageModel;
        ImageSettingsState value = taskRun.getImageSettings$app_release().getState().getValue();
        ImageChoice choice = value.getChoice();
        if (!value.getEnabled() || choice == null || taskRun.provenance.getOrigin() != RunOrigin.Ui || (imageCapabilitiesCapabilities = taskRun.getImageSettings$app_release().capabilities()) == null || (imageModel = ProviderServicesKt.imageModel(ProviderStore.INSTANCE.get(taskRun.service), choice, imageCapabilitiesCapabilities)) == null) {
            return null;
        }
        return new AndroidImagePort(taskRun.service, taskRun.conversationId, imageModel, imageCapabilitiesCapabilities, new TaskRun$imagePort$2$1$1$1(taskRun.runState), new TaskRun$imagePort$2$1$1$2(taskRun.runState));
    }

    public final Object shareWorkspaceImage$app_release(String str, Continuation<? super ShareableFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TaskRun$shareWorkspaceImage$2(str, this, null), continuation);
    }

    public final AndroidAudioPort getAudioPort$app_release() {
        return (AndroidAudioPort) this.audioPort.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidAudioPort audioPort_delegate$lambda$42(TaskRun taskRun) {
        VoiceSettingsState value = taskRun.getAudioSettings$app_release().getState().getValue();
        if (!value.getEnabled() || taskRun.provenance.getOrigin() != RunOrigin.Ui) {
            return null;
        }
        VoiceModelEnvironment voiceModelEnvironment = VoiceModelEnvironment.INSTANCE.get(taskRun.service);
        return voiceModelEnvironment.getTts().getMigrated() ? taskRun.migratedAudioPort(voiceModelEnvironment, value) : taskRun.legacyAudioPort(value);
    }

    private final AndroidAudioPort legacyAudioPort(VoiceSettingsState state) {
        TtsCapabilities ttsCapabilitiesCapabilities;
        TtsModel ttsModel;
        VoiceChoice choice = state.getChoice();
        if (choice == null || (ttsCapabilitiesCapabilities = getAudioSettings$app_release().capabilities()) == null || (ttsModel = ProviderServicesKt.ttsModel(ProviderStore.INSTANCE.get(this.service), choice, ttsCapabilitiesCapabilities)) == null) {
            return null;
        }
        return buildAudioPort(ttsModel, ttsCapabilitiesCapabilities, choice.getVoice(), choice.getSpeed());
    }

    private final AndroidAudioPort migratedAudioPort(VoiceModelEnvironment voiceModels, VoiceSettingsState state) {
        TtsProtocol protocol;
        com.wangzan101.mika.settings.TtsProtocol ttsProtocol;
        VoiceModelRef voiceModelRefCurrent = voiceModels.getTts().current();
        if (voiceModelRefCurrent == null) {
            return null;
        }
        try {
            TtsBinding tts = voiceModels.getTts().requireModel(voiceModelRefCurrent).getModel().getTts();
            if (tts == null || (protocol = tts.getProtocol()) == null || (ttsProtocol = TtsSelectionControllerKt.settingsProtocol(protocol)) == null) {
                return null;
            }
            TtsCapabilities ttsCapabilitiesCapabilities = getAudioSettings$app_release().capabilities(ttsProtocol);
            return buildAudioPort(voiceModels.getTts().createTts(this.service, voiceModelRefCurrent, ttsCapabilitiesCapabilities), ttsCapabilitiesCapabilities, state.getVoice(), state.getSpeed());
        } catch (VoiceModelError unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$buildAudioPort$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class C17321 extends FunctionReferenceImpl implements Function1<SavedAudio, Unit> {
        C17321(Object obj) {
            super(1, obj, TaskRun.class, "addSavedAudio", "addSavedAudio(Lcom/wangzan101/mika/core/model/SavedAudio;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SavedAudio savedAudio) {
            invoke2(savedAudio);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(SavedAudio p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TaskRun) this.receiver).addSavedAudio(p0);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$buildAudioPort$2, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<GeneratedAudio, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, TaskRun.class, "addAudio", "addAudio(Lcom/wangzan101/mika/core/chat/GeneratedAudio;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GeneratedAudio generatedAudio) {
            invoke2(generatedAudio);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(GeneratedAudio p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((TaskRun) this.receiver).addAudio(p0);
        }
    }

    private final AndroidAudioPort buildAudioPort(TtsModel model, TtsCapabilities caps, String defaultVoice, float defaultSpeed) {
        TaskService taskService = this.service;
        String str = this.conversationId;
        C17321 c17321 = new C17321(this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        String str2 = defaultVoice;
        if (StringsKt.isBlank(str2)) {
            str2 = null;
        }
        return new AndroidAudioPort(taskService, str, model, caps, c17321, anonymousClass2, new AnonymousClass4(null), str2, Float.valueOf(defaultSpeed), new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.buildAudioPort$lambda$47(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$buildAudioPort$4, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lcom/wangzan101/mika/core/model/TtsResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$buildAudioPort$4", f = "TaskRun.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<TtsResponse, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = TaskRun.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TtsResponse ttsResponse, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(ttsResponse, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TtsResponse ttsResponse = (TtsResponse) this.L$0;
                Application application = TaskRun.this.getService().getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                this.label = 1;
                if (((MikaApp) application).getVoicePlayer().play(ttsResponse.getBytes(), ttsResponse.getMime(), this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final WorkspaceKey buildAudioPort$lambda$47(TaskRun taskRun, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return taskRun.getWorkspaceKey$app_release();
    }

    public final void addShared(SharedFile f) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.runState.addShared(f);
    }

    public final void addAudio(GeneratedAudio a) {
        Intrinsics.checkNotNullParameter(a, "a");
        this.runState.addAudio(a);
    }

    public final void addSavedAudio(SavedAudio s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.runState.addSavedAudio(s);
    }

    public final void addSaved(SavedImage s) {
        Intrinsics.checkNotNullParameter(s, "s");
        this.runState.addSaved(s);
    }

    public final void clearTakeoverStage() {
        this.runState.clearTakeoverStage();
    }

    public final TaskState shownState() {
        return this.runState.shownState$app_release();
    }

    private final TaskState withRetestHint(TaskState end) {
        return ((end instanceof TaskState.Failed) && this.env.getModelFactory() == TaskEnvironment.INSTANCE.getDefaultModelFactory()) ? RetestHint.INSTANCE.apply(end, ProviderModelFactoryKt.untestedMainProvider(ProviderStore.INSTANCE.get(this.service)), new Function1() { // from class: com.wangzan101.mika.task.TaskRun$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskRun.withRetestHint$lambda$48((String) obj);
            }
        }) : end;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String withRetestHint$lambda$48(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return UiTextKt.tr(R.string.fail_model_untested, it);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cleanup$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$cleanup$2", f = "TaskRun.kt", i = {}, l = {576}, m = "invokeSuspend", n = {}, s = {})
    static final class C17352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C17352(Continuation<? super C17352> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new C17352(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRun.this.getManualControl().close(this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x0182 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cleanup(RunAssembly runAssembly, Continuation<? super Unit> continuation) throws Exception {
        C17341 c17341;
        Object objM9749constructorimpl;
        CoroutineContext coroutineContextPlus;
        AnonymousClass8 anonymousClass8;
        CoroutineContext coroutineContextPlus2;
        AnonymousClass9 anonymousClass9;
        if (continuation instanceof C17341) {
            c17341 = (C17341) continuation;
            if ((c17341.label & Integer.MIN_VALUE) != 0) {
                c17341.label -= Integer.MIN_VALUE;
            } else {
                c17341 = new C17341(continuation);
            }
        } else {
            c17341 = new C17341(continuation);
        }
        Object obj = c17341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17341.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NonCancellable nonCancellable = NonCancellable.INSTANCE;
            C17352 c17352 = new C17352(null);
            c17341.L$0 = runAssembly;
            c17341.label = 1;
            if (BuildersKt.withContext(nonCancellable, c17352, c17341) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i == 1) {
                runAssembly = (RunAssembly) c17341.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                runAssembly = (RunAssembly) c17341.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineContextPlus = Dispatchers.getIO().plus(NonCancellable.INSTANCE);
                anonymousClass8 = new AnonymousClass8(runAssembly, null);
                c17341.L$0 = runAssembly;
                c17341.label = 3;
                if (BuildersKt.withContext(coroutineContextPlus, anonymousClass8, c17341) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.phone = null;
                this.runState.get_displayId$app_release().setValue(Boxing.boxInt(-1));
                this.runState.get_pipInput$app_release().setValue(null);
                this.runState.get_pipSoundOn$app_release().setValue(Boxing.boxBoolean(false));
                this.runState.get_appShown$app_release().setValue(Boxing.boxBoolean(false));
                if (runAssembly.getConnection() != null) {
                    this.phoneServices.getSharedShell().release();
                }
                coroutineContextPlus2 = Dispatchers.getMain().plus(NonCancellable.INSTANCE);
                anonymousClass9 = new AnonymousClass9(null);
                c17341.L$0 = null;
                c17341.label = 4;
                if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass9, c17341) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 3) {
                runAssembly = (RunAssembly) c17341.L$0;
                ResultKt.throwOnFailure(obj);
                this.phone = null;
                this.runState.get_displayId$app_release().setValue(Boxing.boxInt(-1));
                this.runState.get_pipInput$app_release().setValue(null);
                this.runState.get_pipSoundOn$app_release().setValue(Boxing.boxBoolean(false));
                this.runState.get_appShown$app_release().setValue(Boxing.boxBoolean(false));
                if (runAssembly.getConnection() != null) {
                    this.phoneServices.getSharedShell().release();
                }
                coroutineContextPlus2 = Dispatchers.getMain().plus(NonCancellable.INSTANCE);
                anonymousClass9 = new AnonymousClass9(null);
                c17341.L$0 = null;
                c17341.label = 4;
                if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass9, c17341) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        this.manualTarget = null;
        this.manualTargetNow = null;
        this.activePhoneDisplay = null;
        if (this.resultReadyAtMs == 0) {
            this.resultReadyAtMs = SystemClock.elapsedRealtime();
        }
        handoffUnconsumed$default(this, false, 1, null);
        CoroutineScopeKt.cancel$default(runAssembly.getSide(), null, 1, null);
        this.runState.get_frames$app_release().setValue(null);
        this.runState.get_phoneFrames$app_release().setValue(null);
        this.runState.get_webOpen$app_release().setValue(Boxing.boxBoolean(false));
        synchronized (this.runState.getPublishLock()) {
            this.runState.setEnded$app_release(true);
            Unit unit = Unit.INSTANCE;
        }
        if (this.awake != null && this.service.hasQueuedRuns$app_release()) {
            WakeLockPort wakeLockPortLease = this.service.getWakeLock$app_release().lease();
            wakeLockPortLease.acquire();
            this.wakeHandoff = wakeLockPortLease;
        }
        KeepAwake keepAwake = this.awake;
        if (keepAwake != null) {
            keepAwake.close();
        }
        this.awake = null;
        IBinder.DeathRecipient shellDeath = runAssembly.getShellDeath();
        if (shellDeath != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                TaskRun taskRun = this;
                IBinder shellBinder = runAssembly.getShellBinder();
                objM9749constructorimpl = Result.m9749constructorimpl(shellBinder != null ? Boxing.boxBoolean(shellBinder.unlinkToDeath(shellDeath, 0)) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9748boximpl(objM9749constructorimpl);
        }
        this.loop = null;
        this.children = null;
        McpConnections mcpConnections = this.mcpConnections;
        if (mcpConnections != null) {
            mcpConnections.getClose().invoke();
        }
        this.mcpConnections = null;
        AutoCloseable mcpEvents = runAssembly.getMcpEvents();
        if (mcpEvents != null) {
            mcpEvents.close();
        }
        AutoCloseable liveFeed = runAssembly.getLiveFeed();
        if (liveFeed != null) {
            liveFeed.close();
        }
        RunApproval approval = runAssembly.getApproval();
        if (approval != null) {
            runAssembly.getApprovalControl().end(approval);
        }
        this.gate = null;
        this.takeover = null;
        this.handoverRef = null;
        this.sideScope = null;
        CoroutineContext coroutineContextPlus3 = Dispatchers.getMain().plus(NonCancellable.INSTANCE);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(null);
        c17341.L$0 = runAssembly;
        c17341.label = 2;
        if (BuildersKt.withContext(coroutineContextPlus3, anonymousClass7, c17341) == coroutine_suspended) {
            return coroutine_suspended;
        }
        coroutineContextPlus = Dispatchers.getIO().plus(NonCancellable.INSTANCE);
        anonymousClass8 = new AnonymousClass8(runAssembly, null);
        c17341.L$0 = runAssembly;
        c17341.label = 3;
        if (BuildersKt.withContext(coroutineContextPlus, anonymousClass8, c17341) == coroutine_suspended) {
            return coroutine_suspended;
        }
        this.phone = null;
        this.runState.get_displayId$app_release().setValue(Boxing.boxInt(-1));
        this.runState.get_pipInput$app_release().setValue(null);
        this.runState.get_pipSoundOn$app_release().setValue(Boxing.boxBoolean(false));
        this.runState.get_appShown$app_release().setValue(Boxing.boxBoolean(false));
        if (runAssembly.getConnection() != null) {
            this.phoneServices.getSharedShell().release();
        }
        coroutineContextPlus2 = Dispatchers.getMain().plus(NonCancellable.INSTANCE);
        anonymousClass9 = new AnonymousClass9(null);
        c17341.L$0 = null;
        c17341.label = 4;
        if (BuildersKt.withContext(coroutineContextPlus2, anonymousClass9, c17341) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cleanup$7, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$cleanup$7", f = "TaskRun.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = TaskRun.this.new AnonymousClass7(continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM9749constructorimpl;
            Unit unit;
            PageLoans<WebTab> loans;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TaskRun taskRun = TaskRun.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                UserBrowser userBrowserExisting = UserBrowser.INSTANCE.existing();
                if (userBrowserExisting == null || (loans = userBrowserExisting.getLoans()) == null) {
                    unit = null;
                } else {
                    loans.end(taskRun.getKey());
                    unit = Unit.INSTANCE;
                }
                objM9749constructorimpl = Result.m9749constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            return Result.m9748boximpl(objM9749constructorimpl);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cleanup$8, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$cleanup$8", f = "TaskRun.kt", i = {0, 0}, l = {616, 630, 630}, m = "invokeSuspend", n = {"r", "usage"}, s = {"L$1", "L$2"})
    static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RunAssembly $c;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(RunAssembly runAssembly, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$c = runAssembly;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new AnonymousClass8(this.$c, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x007b  */
        /* JADX WARN: Code duplicated, block: B:56:0x00f6 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #1 {all -> 0x014c, blocks: (B:54:0x00ee, B:56:0x00f6), top: B:91:0x00ee, outer: #2 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0114 A[Catch: all -> 0x015d, TRY_LEAVE, TryCatch #2 {all -> 0x015d, blocks: (B:20:0x003e, B:46:0x00c4, B:48:0x00c9, B:49:0x00d0, B:51:0x00d4, B:53:0x00da, B:57:0x00fd, B:59:0x0114, B:75:0x014d, B:76:0x015c, B:23:0x0046, B:25:0x004e, B:30:0x005a, B:32:0x0068, B:34:0x007c, B:36:0x0084, B:38:0x0088, B:39:0x009c, B:41:0x00a6, B:43:0x00ac, B:54:0x00ee, B:56:0x00f6), top: B:90:0x000a, outer: #0, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x011a  */
        /* JADX WARN: Code duplicated, block: B:64:0x0132 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:65:0x0133  */
        /* JADX WARN: Code duplicated, block: B:68:0x013c  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v9, types: [com.wangzan101.mika.cap.phone.sms.AndroidSmsLogin] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            AppsAfterTaskEnd.Outcome outcomeFinish;
            RunHandle record;
            RunAssembly runAssembly;
            DeepSeekRunCost deepSeekCost;
            DeepSeekCost deepSeekCostEstimate;
            DeepSeekPriceTable deepSeekPriceTable;
            AudioMute mute;
            DeviceStateWatcher watcher;
            Unit unit;
            Unit unit2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    try {
                        try {
                            if (i != 0) {
                                if (i == 1) {
                                    deepSeekCost = (DeepSeekRunCost) this.L$2;
                                    record = (RunHandle) this.L$1;
                                    runAssembly = (RunAssembly) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                } else {
                                    if (i != 2) {
                                        if (i != 3) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        th = (Throwable) this.L$0;
                                        ResultKt.throwOnFailure(obj);
                                        AndroidSmsLogin smsLogin = this.$c.getSmsLogin();
                                        if (smsLogin == null) {
                                            throw th;
                                        }
                                        smsLogin.close();
                                        throw th;
                                    }
                                    unit2 = (Unit) this.L$0;
                                    ResultKt.throwOnFailure(obj);
                                }
                                this = this.$c.getSmsLogin();
                                if (this != 0) {
                                    this.close();
                                }
                                return unit2;
                            }
                            ResultKt.throwOnFailure(obj);
                            PhoneSide phone = TaskRun.this.getPhone();
                            if (phone == null) {
                                outcomeFinish = null;
                            } else {
                                if (TaskRun.this.getShellDied()) {
                                    phone = null;
                                }
                                if (phone != null) {
                                    RunAssembly runAssembly2 = this.$c;
                                    AgentDisplay current = phone.getDisplay().getCurrent();
                                    if (current != null) {
                                        outcomeFinish = AppsAfterTaskEnd.INSTANCE.finish(phone.getShell(), current.getDisplayId(), runAssembly2.getAfterTask());
                                    } else {
                                        outcomeFinish = null;
                                    }
                                } else {
                                    outcomeFinish = null;
                                }
                            }
                            record = this.$c.getRecord();
                            if (record != null) {
                                runAssembly = this.$c;
                                if (outcomeFinish != null) {
                                    record.event(new RunEvent.State(System.currentTimeMillis(), "apps_after_task", outcomeFinish.getDetail()));
                                }
                                deepSeekCost = runAssembly.getTally().getDeepSeekCost();
                                if (deepSeekCost != null) {
                                    if (deepSeekCost.hasUsage()) {
                                        TaskRun$cleanup$8$1$cost$1$table$1 taskRun$cleanup$8$1$cost$1$table$1 = new TaskRun$cleanup$8$1$cost$1$table$1(null);
                                        this.L$0 = runAssembly;
                                        this.L$1 = record;
                                        this.L$2 = deepSeekCost;
                                        this.label = 1;
                                        obj = TimeoutKt.withTimeoutOrNull(2000L, taskRun$cleanup$8$1$cost$1$table$1, this);
                                        if (obj == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        deepSeekPriceTable = null;
                                    }
                                    deepSeekCostEstimate = deepSeekCost.estimate(deepSeekPriceTable);
                                } else {
                                    deepSeekCostEstimate = null;
                                }
                                record.event(runAssembly.getTally().event(System.currentTimeMillis(), deepSeekCostEstimate));
                                record.close();
                            }
                            mute = this.$c.getMute();
                            if (mute != null) {
                                Boxing.boxBoolean(AudioMute.restoreAll$default(mute, null, 1, null));
                            }
                            TaskRun.this.getRecovery().endRun(TaskRun.this.getKey());
                            watcher = this.$c.getWatcher();
                            if (watcher != null) {
                                watcher.close();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            this.L$0 = unit;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            if (this.$c.getResources().close(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            unit2 = unit;
                            this = this.$c.getSmsLogin();
                            if (this != 0) {
                                this.close();
                            }
                            return unit2;
                            mute = this.$c.getMute();
                            if (mute != null) {
                                Boxing.boxBoolean(AudioMute.restoreAll$default(mute, null, 1, null));
                            }
                            TaskRun.this.getRecovery().endRun(TaskRun.this.getKey());
                            watcher = this.$c.getWatcher();
                            if (watcher != null) {
                                watcher.close();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            this.L$0 = unit;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 2;
                            if (this.$c.getResources().close(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            unit2 = unit;
                            this = this.$c.getSmsLogin();
                            if (this != 0) {
                                this.close();
                            }
                            return unit2;
                        } catch (Throwable th2) {
                            TaskRun.this.getRecovery().endRun(TaskRun.this.getKey());
                            throw th2;
                        }
                        if (((DeepSeekPriceTable) obj) == null) {
                            Log.d("MikaTask", "DeepSeek 价目表暂不可用");
                        }
                        deepSeekPriceTable = (DeepSeekPriceTable) obj;
                        deepSeekCostEstimate = deepSeekCost.estimate(deepSeekPriceTable);
                        record.event(runAssembly.getTally().event(System.currentTimeMillis(), deepSeekCostEstimate));
                        record.close();
                    } catch (Throwable th3) {
                        AndroidSmsLogin smsLogin2 = this.$c.getSmsLogin();
                        if (smsLogin2 != null) {
                            smsLogin2.close();
                        }
                        throw th3;
                    }
                } catch (Throwable th4) {
                    this.L$0 = th4;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 3;
                    if (this.$c.getResources().close(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    th = th4;
                }
            } catch (Throwable th5) {
                AndroidSmsLogin smsLogin3 = this.$c.getSmsLogin();
                if (smsLogin3 != null) {
                    smsLogin3.close();
                }
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRun$cleanup$9, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRun$cleanup$9", f = "TaskRun.kt", i = {}, l = {641}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass9(Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TaskRun.this.new AnonymousClass9(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (TaskRelockOpsKt.finishTaskRelock(TaskRun.this.getService(), TaskRun.this, this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:100:0x0305  */
    /* JADX WARN: Code duplicated, block: B:103:0x031e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x031f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0338 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x0339  */
    /* JADX WARN: Code duplicated, block: B:111:0x0356 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0357  */
    /* JADX WARN: Code duplicated, block: B:115:0x0375 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0376  */
    /* JADX WARN: Code duplicated, block: B:119:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x03de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x03df  */
    /* JADX WARN: Code duplicated, block: B:131:0x0402 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:132:0x0403  */
    /* JADX WARN: Code duplicated, block: B:135:0x043e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x043f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0475 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x0476  */
    /* JADX WARN: Code duplicated, block: B:145:0x048d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x048e  */
    /* JADX WARN: Code duplicated, block: B:151:0x04ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:155:0x04cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x04f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0531 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x02d3 A[Catch: all -> 0x01e3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x01e3, blocks: (B:62:0x01c7, B:66:0x01de, B:92:0x02d3), top: B:186:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:95:0x02f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x02f5 A[Catch: all -> 0x050e, TRY_ENTER, TryCatch #8 {all -> 0x050e, blocks: (B:101:0x030b, B:90:0x02cf, B:97:0x02f5), top: B:193:0x02cf }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0304 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x014c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:45:0x014c */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00c3: MOVE (r3 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:32:0x00c3 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.wangzan101.mika.task.TaskRun] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v32, types: [com.wangzan101.mika.task.RunAssembly, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [com.wangzan101.mika.task.RunAssembly, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43, types: [com.wangzan101.mika.task.RunAssembly] */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.wangzan101.mika.task.RunAssembly] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final Object execute(List<Turn> list, Continuation<? super TaskState> continuation) throws Throwable {
        C17381 c17381;
        Object obj;
        Object obj2;
        Object obj3;
        KeepAwake keepAwake;
        RunAssembly runAssembly;
        RunModels runModels;
        Object objAssemblePhone;
        List<Turn> list2;
        RunModels runModels2;
        TaskState.Failed failed;
        RunPhone runPhone;
        Object objAssembleGate;
        List<Turn> list3;
        RunAssembly runAssembly2;
        RunPhone runPhone2;
        TaskGate taskGate;
        Object objAssembleRecord;
        RunModels runModels3;
        TaskGate taskGate2;
        RunRecord runRecord;
        Object objAssembleMemory;
        List<Turn> list4;
        RunModels runModels4;
        RunPhone runPhone3;
        RunRecord runRecord2;
        RunMemory runMemory;
        Object objAssembleWeb;
        TaskGate taskGate3;
        RunMemory runMemory2;
        RunPhone runPhone4;
        RunModels runModels5;
        List<Turn> list5;
        RunRecord runRecord3;
        RunAssembly runAssembly3;
        LazyWebPort lazyWebPort;
        List<Turn> list6;
        RunMemory runMemory3;
        RunAssembly runAssembly4;
        TaskGate taskGate4;
        RunPhone runPhone5;
        RunModels runModels6;
        LazyWebPort lazyWebPort2;
        List<Turn> list7;
        RunMemory runMemory4;
        RunAssembly runAssembly5;
        RunRecord runRecord4;
        RunPhone runPhone6;
        TaskGate taskGate5;
        RunPrompt runPrompt;
        List<Turn> list8;
        RunModels runModels7;
        RunRecord runRecord5;
        LazyWebPort lazyWebPort3;
        RunMemory runMemory5;
        RunPrompt runPrompt2;
        RunModels runModels8;
        RunPhone runPhone7;
        TaskGate taskGate6;
        RunRecord runRecord6;
        RunAssembly runAssembly6;
        RunTools runTools;
        RunPrompt runPrompt3;
        RunTools runTools2;
        AgentLoop agentLoop;
        AgentLoop agentLoop2;
        AgentLoop agentLoop3;
        ?? r3;
        TaskState taskState;
        ManualControl manualControl;
        TaskState taskStateWithRetestHint;
        List<Turn> list9 = list;
        if (continuation instanceof C17381) {
            c17381 = (C17381) continuation;
            if ((c17381.label & Integer.MIN_VALUE) != 0) {
                c17381.label -= Integer.MIN_VALUE;
            } else {
                c17381 = new C17381(continuation);
            }
        } else {
            c17381 = new C17381(continuation);
        }
        C17381 c17382 = c17381;
        Object objAssemblePrompt = c17382.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = c17382.label;
        ?? r4 = 0;
        try {
            try {
                try {
                    try {
                        switch (r2) {
                            case 0:
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                this.noticeTainted = NoticeTurn.INSTANCE.tainted(list9);
                                this.phone = null;
                                Application application = this.service.getApplication();
                                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                DetailedTraces detailedTraces = ((MikaApp) application).getDetailedTraces();
                                Long lTaskTokenBudget = getConditionCheck$app_release() ? null : FeatureFlags.INSTANCE.get(this.service).taskTokenBudget();
                                boolean zShowTaskCost = FeatureFlags.INSTANCE.get(this.service).showTaskCost();
                                Application application2 = this.service.getApplication();
                                Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                                RunAssembly runAssembly7 = new RunAssembly(detailedTraces, lTaskTokenBudget, zShowTaskCost, ((MikaApp) application2).getApprovalControl(), CoroutineScopeKt.CoroutineScope(this.scope.getCoroutineContext().plus(SupervisorKt.SupervisorJob((Job) this.scope.getCoroutineContext().get(Job.INSTANCE))).plus(new TaskRun$execute$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE))));
                                this.sideScope = runAssembly7.getSide();
                                try {
                                    if (FeatureFlags.INSTANCE.get(this.service).keepScreenOn()) {
                                        try {
                                            keepAwake = new KeepAwake(this.service.getWakeLock$app_release().lease(), runAssembly7.getSide());
                                            keepAwake.onState(this.runState.get_state$app_release().getValue());
                                        } catch (Throwable th) {
                                            th = th;
                                            r4 = runAssembly7;
                                            obj3 = null;
                                        }
                                    } else {
                                        keepAwake = null;
                                    }
                                    this.awake = keepAwake;
                                    WakeLockPort wakeLockPort = this.wakeHandoff;
                                    if (wakeLockPort != null) {
                                        wakeLockPort.release();
                                    }
                                    this.wakeHandoff = null;
                                    c17382.L$0 = list9;
                                    c17382.L$1 = runAssembly7;
                                    c17382.label = 1;
                                    Object objAssembleModels = RunPrepStagesKt.assembleModels(this, c17382);
                                    if (objAssembleModels == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runAssembly = runAssembly7;
                                    objAssemblePrompt = objAssembleModels;
                                    try {
                                        runModels = (RunModels) objAssemblePrompt;
                                        if (runModels == null) {
                                            failed = new TaskState.Failed(UiTextKt.tr(R.string.fail_no_main_model, new Object[0]), FailKind.Environment, null, 4, null);
                                            c17382.L$0 = failed;
                                            c17382.L$1 = null;
                                            c17382.label = 2;
                                            if (cleanup(runAssembly, c17382) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            return failed;
                                        }
                                        c17382.L$0 = list9;
                                        c17382.L$1 = runAssembly;
                                        c17382.L$2 = runModels;
                                        c17382.label = 3;
                                        objAssemblePhone = RunPhoneStageKt.assemblePhone(this, runAssembly, c17382);
                                        if (objAssemblePhone == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        list2 = list9;
                                        runModels2 = runModels;
                                        objAssemblePrompt = objAssemblePhone;
                                        runPhone = (RunPhone) objAssemblePrompt;
                                        c17382.L$0 = list2;
                                        c17382.L$1 = runAssembly;
                                        c17382.L$2 = runModels2;
                                        c17382.L$3 = runPhone;
                                        c17382.label = 4;
                                        objAssembleGate = RunPhoneStageKt.assembleGate(this, runPhone, c17382);
                                        if (objAssembleGate == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        list3 = list2;
                                        runAssembly2 = runAssembly;
                                        runPhone2 = runPhone;
                                        objAssemblePrompt = objAssembleGate;
                                        try {
                                            taskGate = (TaskGate) objAssemblePrompt;
                                            c17382.L$0 = list3;
                                            c17382.L$1 = runAssembly2;
                                            c17382.L$2 = runModels2;
                                            c17382.L$3 = runPhone2;
                                            c17382.L$4 = taskGate;
                                            c17382.label = 5;
                                            objAssembleRecord = RunPrepStagesKt.assembleRecord(this, runAssembly2, c17382);
                                            if (objAssembleRecord == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            runModels3 = runModels2;
                                            taskGate2 = taskGate;
                                            objAssemblePrompt = objAssembleRecord;
                                            runRecord = (RunRecord) objAssemblePrompt;
                                            c17382.L$0 = list3;
                                            c17382.L$1 = runAssembly2;
                                            c17382.L$2 = runModels3;
                                            c17382.L$3 = runPhone2;
                                            c17382.L$4 = taskGate2;
                                            c17382.L$5 = runRecord;
                                            c17382.label = 6;
                                            objAssembleMemory = RunPrepStagesKt.assembleMemory(this, runModels3, runPhone2, c17382);
                                            if (objAssembleMemory == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            list4 = list3;
                                            runModels4 = runModels3;
                                            runPhone3 = runPhone2;
                                            runRecord2 = runRecord;
                                            objAssemblePrompt = objAssembleMemory;
                                            runMemory = (RunMemory) objAssemblePrompt;
                                            c17382.L$0 = list4;
                                            c17382.L$1 = runAssembly2;
                                            c17382.L$2 = runModels4;
                                            c17382.L$3 = runPhone3;
                                            c17382.L$4 = taskGate2;
                                            c17382.L$5 = runRecord2;
                                            c17382.L$6 = runMemory;
                                            c17382.label = 7;
                                            objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                            if (objAssembleWeb == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            taskGate3 = taskGate2;
                                            runMemory2 = runMemory;
                                            runPhone4 = runPhone3;
                                            runModels5 = runModels4;
                                            objAssemblePrompt = objAssembleWeb;
                                            list5 = list4;
                                            runRecord3 = runRecord2;
                                            runAssembly3 = runAssembly2;
                                            try {
                                                lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                                if (!getConditionCheck$app_release() && lazyWebPort == null) {
                                                    TaskState.Failed failed2 = new TaskState.Failed(UiTextKt.tr(R.string.fail_no_web, new Object[0]), FailKind.Environment, null, 4, null);
                                                    c17382.L$0 = failed2;
                                                    c17382.L$1 = null;
                                                    c17382.L$2 = null;
                                                    c17382.L$3 = null;
                                                    c17382.L$4 = null;
                                                    c17382.L$5 = null;
                                                    c17382.L$6 = null;
                                                    c17382.label = 8;
                                                    return cleanup(runAssembly3, c17382) == coroutine_suspended ? coroutine_suspended : failed2;
                                                }
                                                c17382.L$0 = list5;
                                                c17382.L$1 = runAssembly3;
                                                c17382.L$2 = runModels5;
                                                c17382.L$3 = runPhone4;
                                                c17382.L$4 = taskGate3;
                                                c17382.L$5 = runRecord3;
                                                c17382.L$6 = runMemory2;
                                                c17382.L$7 = lazyWebPort;
                                                c17382.label = 9;
                                                list6 = list5;
                                                if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                runMemory3 = runMemory2;
                                                runAssembly4 = runAssembly3;
                                                taskGate4 = taskGate3;
                                                runPhone5 = runPhone4;
                                                runModels6 = runModels5;
                                                lazyWebPort2 = lazyWebPort;
                                                list7 = list6;
                                                c17382.L$0 = list7;
                                                c17382.L$1 = runAssembly4;
                                                c17382.L$2 = runModels6;
                                                c17382.L$3 = runPhone5;
                                                c17382.L$4 = taskGate4;
                                                c17382.L$5 = runRecord3;
                                                c17382.L$6 = runMemory3;
                                                c17382.L$7 = lazyWebPort2;
                                                c17382.label = 10;
                                                objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                                if (objAssemblePrompt == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                runMemory4 = runMemory3;
                                                runAssembly5 = runAssembly4;
                                                runRecord4 = runRecord3;
                                                runPhone6 = runPhone5;
                                                List<Turn> list10 = list7;
                                                taskGate5 = taskGate4;
                                                try {
                                                    runPrompt = (RunPrompt) objAssemblePrompt;
                                                    c17382.L$0 = list10;
                                                    c17382.L$1 = runAssembly5;
                                                    c17382.L$2 = runModels6;
                                                    c17382.L$3 = runPhone6;
                                                    c17382.L$4 = taskGate5;
                                                    c17382.L$5 = runRecord4;
                                                    c17382.L$6 = runMemory4;
                                                    c17382.L$7 = lazyWebPort2;
                                                    c17382.L$8 = runPrompt;
                                                    c17382.label = 11;
                                                    list8 = list10;
                                                    runModels7 = runModels6;
                                                    runRecord5 = runRecord4;
                                                    objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                                    if (objAssemblePrompt == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    lazyWebPort3 = lazyWebPort2;
                                                    runMemory5 = runMemory4;
                                                    runPrompt2 = runPrompt;
                                                    runModels8 = runModels7;
                                                    runPhone7 = runPhone6;
                                                    taskGate6 = taskGate5;
                                                    runRecord6 = runRecord5;
                                                    try {
                                                        runTools = (RunTools) objAssemblePrompt;
                                                        c17382.L$0 = runAssembly5;
                                                        c17382.L$1 = runPrompt2;
                                                        c17382.L$2 = runTools;
                                                        c17382.L$3 = null;
                                                        c17382.L$4 = null;
                                                        c17382.L$5 = null;
                                                        c17382.L$6 = null;
                                                        c17382.L$7 = null;
                                                        c17382.L$8 = null;
                                                        c17382.label = 12;
                                                        runAssembly6 = runAssembly5;
                                                        try {
                                                            objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                                            if (objAssemblePrompt == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            runPrompt3 = runPrompt2;
                                                            runTools2 = runTools;
                                                            r4 = runAssembly6;
                                                            try {
                                                                agentLoop = (AgentLoop) objAssemblePrompt;
                                                                c17382.L$0 = r4;
                                                                c17382.L$1 = runPrompt3;
                                                                c17382.L$2 = agentLoop;
                                                                c17382.label = 13;
                                                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                agentLoop2 = agentLoop;
                                                                r4 = r4;
                                                                RunUsageTally tally = r4.getTally();
                                                                obj3 = null;
                                                                try {
                                                                    TaskRun$execute$end$1 taskRun$execute$end$1 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                                                    c17382.L$0 = r4;
                                                                    c17382.L$1 = agentLoop2;
                                                                    c17382.L$2 = null;
                                                                    c17382.label = 14;
                                                                    objAssemblePrompt = BuildersKt.withContext(tally, taskRun$execute$end$1, c17382);
                                                                    if (objAssemblePrompt == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    agentLoop3 = agentLoop2;
                                                                    r3 = r4;
                                                                    taskState = (TaskState) objAssemblePrompt;
                                                                    this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                                                    manualControl = getManualControl();
                                                                    c17382.L$0 = r3;
                                                                    c17382.L$1 = agentLoop3;
                                                                    c17382.L$2 = taskState;
                                                                    c17382.label = 15;
                                                                    r4 = r3;
                                                                    if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                                                    taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                                                    c17382.L$0 = taskStateWithRetestHint;
                                                                    c17382.L$1 = obj3;
                                                                    c17382.L$2 = obj3;
                                                                    c17382.label = 16;
                                                                    if (cleanup(r4, c17382) == coroutine_suspended) {
                                                                        return coroutine_suspended;
                                                                    }
                                                                    return taskStateWithRetestHint;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                obj3 = null;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            obj3 = null;
                                                            r4 = runAssembly6;
                                                            c17382.L$0 = th;
                                                            c17382.L$1 = obj3;
                                                            c17382.L$2 = obj3;
                                                            c17382.L$3 = obj3;
                                                            c17382.L$4 = obj3;
                                                            c17382.L$5 = obj3;
                                                            c17382.L$6 = obj3;
                                                            c17382.L$7 = obj3;
                                                            c17382.L$8 = obj3;
                                                            c17382.label = 17;
                                                            if (cleanup(r4, c17382) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        runAssembly6 = runAssembly5;
                                                        obj3 = null;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    obj3 = null;
                                                    r4 = runAssembly5;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                obj3 = null;
                                                r4 = runAssembly3;
                                            }
                                            c17382.L$0 = th;
                                            c17382.L$1 = obj3;
                                            c17382.L$2 = obj3;
                                            c17382.L$3 = obj3;
                                            c17382.L$4 = obj3;
                                            c17382.L$5 = obj3;
                                            c17382.L$6 = obj3;
                                            c17382.L$7 = obj3;
                                            c17382.L$8 = obj3;
                                            c17382.label = 17;
                                            if (cleanup(r4, c17382) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            throw th;
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj3 = null;
                                            r4 = runAssembly2;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj3 = null;
                                        r4 = runAssembly;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    obj3 = null;
                                    r4 = runAssembly7;
                                }
                                break;
                            case 1:
                                runAssembly = (RunAssembly) c17382.L$1;
                                list9 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                runModels = (RunModels) objAssemblePrompt;
                                if (runModels == null) {
                                    failed = new TaskState.Failed(UiTextKt.tr(R.string.fail_no_main_model, new Object[0]), FailKind.Environment, null, 4, null);
                                    c17382.L$0 = failed;
                                    c17382.L$1 = null;
                                    c17382.label = 2;
                                    if (cleanup(runAssembly, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return failed;
                                }
                                c17382.L$0 = list9;
                                c17382.L$1 = runAssembly;
                                c17382.L$2 = runModels;
                                c17382.label = 3;
                                objAssemblePhone = RunPhoneStageKt.assemblePhone(this, runAssembly, c17382);
                                if (objAssemblePhone == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list2 = list9;
                                runModels2 = runModels;
                                objAssemblePrompt = objAssemblePhone;
                                runPhone = (RunPhone) objAssemblePrompt;
                                c17382.L$0 = list2;
                                c17382.L$1 = runAssembly;
                                c17382.L$2 = runModels2;
                                c17382.L$3 = runPhone;
                                c17382.label = 4;
                                objAssembleGate = RunPhoneStageKt.assembleGate(this, runPhone, c17382);
                                if (objAssembleGate == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list3 = list2;
                                runAssembly2 = runAssembly;
                                runPhone2 = runPhone;
                                objAssemblePrompt = objAssembleGate;
                                taskGate = (TaskGate) objAssemblePrompt;
                                c17382.L$0 = list3;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels2;
                                c17382.L$3 = runPhone2;
                                c17382.L$4 = taskGate;
                                c17382.label = 5;
                                objAssembleRecord = RunPrepStagesKt.assembleRecord(this, runAssembly2, c17382);
                                if (objAssembleRecord == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runModels3 = runModels2;
                                taskGate2 = taskGate;
                                objAssemblePrompt = objAssembleRecord;
                                runRecord = (RunRecord) objAssemblePrompt;
                                c17382.L$0 = list3;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels3;
                                c17382.L$3 = runPhone2;
                                c17382.L$4 = taskGate2;
                                c17382.L$5 = runRecord;
                                c17382.label = 6;
                                objAssembleMemory = RunPrepStagesKt.assembleMemory(this, runModels3, runPhone2, c17382);
                                if (objAssembleMemory == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list4 = list3;
                                runModels4 = runModels3;
                                runPhone3 = runPhone2;
                                runRecord2 = runRecord;
                                objAssemblePrompt = objAssembleMemory;
                                runMemory = (RunMemory) objAssemblePrompt;
                                c17382.L$0 = list4;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels4;
                                c17382.L$3 = runPhone3;
                                c17382.L$4 = taskGate2;
                                c17382.L$5 = runRecord2;
                                c17382.L$6 = runMemory;
                                c17382.label = 7;
                                objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                if (objAssembleWeb == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                taskGate3 = taskGate2;
                                runMemory2 = runMemory;
                                runPhone4 = runPhone3;
                                runModels5 = runModels4;
                                objAssemblePrompt = objAssembleWeb;
                                list5 = list4;
                                runRecord3 = runRecord2;
                                runAssembly3 = runAssembly2;
                                lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                if (!getConditionCheck$app_release()) {
                                }
                                c17382.L$0 = list5;
                                c17382.L$1 = runAssembly3;
                                c17382.L$2 = runModels5;
                                c17382.L$3 = runPhone4;
                                c17382.L$4 = taskGate3;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory2;
                                c17382.L$7 = lazyWebPort;
                                c17382.label = 9;
                                list6 = list5;
                                if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory3 = runMemory2;
                                runAssembly4 = runAssembly3;
                                taskGate4 = taskGate3;
                                runPhone5 = runPhone4;
                                runModels6 = runModels5;
                                lazyWebPort2 = lazyWebPort;
                                list7 = list6;
                                c17382.L$0 = list7;
                                c17382.L$1 = runAssembly4;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone5;
                                c17382.L$4 = taskGate4;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory3;
                                c17382.L$7 = lazyWebPort2;
                                c17382.label = 10;
                                objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory4 = runMemory3;
                                runAssembly5 = runAssembly4;
                                runRecord4 = runRecord3;
                                runPhone6 = runPhone5;
                                List<Turn> list11 = list7;
                                taskGate5 = taskGate4;
                                runPrompt = (RunPrompt) objAssemblePrompt;
                                c17382.L$0 = list11;
                                c17382.L$1 = runAssembly5;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone6;
                                c17382.L$4 = taskGate5;
                                c17382.L$5 = runRecord4;
                                c17382.L$6 = runMemory4;
                                c17382.L$7 = lazyWebPort2;
                                c17382.L$8 = runPrompt;
                                c17382.label = 11;
                                list8 = list11;
                                runModels7 = runModels6;
                                runRecord5 = runRecord4;
                                objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                runMemory5 = runMemory4;
                                runPrompt2 = runPrompt;
                                runModels8 = runModels7;
                                runPhone7 = runPhone6;
                                taskGate6 = taskGate5;
                                runRecord6 = runRecord5;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally2 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$2 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally2, taskRun$execute$end$2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 2:
                                TaskState.Failed failed3 = (TaskState.Failed) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                return failed3;
                            case 3:
                                runModels2 = (RunModels) c17382.L$2;
                                runAssembly = (RunAssembly) c17382.L$1;
                                list2 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                runPhone = (RunPhone) objAssemblePrompt;
                                c17382.L$0 = list2;
                                c17382.L$1 = runAssembly;
                                c17382.L$2 = runModels2;
                                c17382.L$3 = runPhone;
                                c17382.label = 4;
                                objAssembleGate = RunPhoneStageKt.assembleGate(this, runPhone, c17382);
                                if (objAssembleGate == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list3 = list2;
                                runAssembly2 = runAssembly;
                                runPhone2 = runPhone;
                                objAssemblePrompt = objAssembleGate;
                                taskGate = (TaskGate) objAssemblePrompt;
                                c17382.L$0 = list3;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels2;
                                c17382.L$3 = runPhone2;
                                c17382.L$4 = taskGate;
                                c17382.label = 5;
                                objAssembleRecord = RunPrepStagesKt.assembleRecord(this, runAssembly2, c17382);
                                if (objAssembleRecord == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runModels3 = runModels2;
                                taskGate2 = taskGate;
                                objAssemblePrompt = objAssembleRecord;
                                runRecord = (RunRecord) objAssemblePrompt;
                                c17382.L$0 = list3;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels3;
                                c17382.L$3 = runPhone2;
                                c17382.L$4 = taskGate2;
                                c17382.L$5 = runRecord;
                                c17382.label = 6;
                                objAssembleMemory = RunPrepStagesKt.assembleMemory(this, runModels3, runPhone2, c17382);
                                if (objAssembleMemory == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                list4 = list3;
                                runModels4 = runModels3;
                                runPhone3 = runPhone2;
                                runRecord2 = runRecord;
                                objAssemblePrompt = objAssembleMemory;
                                runMemory = (RunMemory) objAssemblePrompt;
                                c17382.L$0 = list4;
                                c17382.L$1 = runAssembly2;
                                c17382.L$2 = runModels4;
                                c17382.L$3 = runPhone3;
                                c17382.L$4 = taskGate2;
                                c17382.L$5 = runRecord2;
                                c17382.L$6 = runMemory;
                                c17382.label = 7;
                                objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                if (objAssembleWeb == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                taskGate3 = taskGate2;
                                runMemory2 = runMemory;
                                runPhone4 = runPhone3;
                                runModels5 = runModels4;
                                objAssemblePrompt = objAssembleWeb;
                                list5 = list4;
                                runRecord3 = runRecord2;
                                runAssembly3 = runAssembly2;
                                lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                if (!getConditionCheck$app_release()) {
                                }
                                c17382.L$0 = list5;
                                c17382.L$1 = runAssembly3;
                                c17382.L$2 = runModels5;
                                c17382.L$3 = runPhone4;
                                c17382.L$4 = taskGate3;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory2;
                                c17382.L$7 = lazyWebPort;
                                c17382.label = 9;
                                list6 = list5;
                                if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory3 = runMemory2;
                                runAssembly4 = runAssembly3;
                                taskGate4 = taskGate3;
                                runPhone5 = runPhone4;
                                runModels6 = runModels5;
                                lazyWebPort2 = lazyWebPort;
                                list7 = list6;
                                c17382.L$0 = list7;
                                c17382.L$1 = runAssembly4;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone5;
                                c17382.L$4 = taskGate4;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory3;
                                c17382.L$7 = lazyWebPort2;
                                c17382.label = 10;
                                objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory4 = runMemory3;
                                runAssembly5 = runAssembly4;
                                runRecord4 = runRecord3;
                                runPhone6 = runPhone5;
                                List<Turn> list12 = list7;
                                taskGate5 = taskGate4;
                                runPrompt = (RunPrompt) objAssemblePrompt;
                                c17382.L$0 = list12;
                                c17382.L$1 = runAssembly5;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone6;
                                c17382.L$4 = taskGate5;
                                c17382.L$5 = runRecord4;
                                c17382.L$6 = runMemory4;
                                c17382.L$7 = lazyWebPort2;
                                c17382.L$8 = runPrompt;
                                c17382.label = 11;
                                list8 = list12;
                                runModels7 = runModels6;
                                runRecord5 = runRecord4;
                                objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                runMemory5 = runMemory4;
                                runPrompt2 = runPrompt;
                                runModels8 = runModels7;
                                runPhone7 = runPhone6;
                                taskGate6 = taskGate5;
                                runRecord6 = runRecord5;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally3 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$3 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally3, taskRun$execute$end$3, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 4:
                                RunPhone runPhone8 = (RunPhone) c17382.L$3;
                                RunModels runModels9 = (RunModels) c17382.L$2;
                                runAssembly2 = (RunAssembly) c17382.L$1;
                                List<Turn> list13 = (List) c17382.L$0;
                                try {
                                    ResultKt.throwOnFailure(objAssemblePrompt);
                                    list3 = list13;
                                    runPhone2 = runPhone8;
                                    runModels2 = runModels9;
                                    taskGate = (TaskGate) objAssemblePrompt;
                                    c17382.L$0 = list3;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels2;
                                    c17382.L$3 = runPhone2;
                                    c17382.L$4 = taskGate;
                                    c17382.label = 5;
                                    objAssembleRecord = RunPrepStagesKt.assembleRecord(this, runAssembly2, c17382);
                                    if (objAssembleRecord == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runModels3 = runModels2;
                                    taskGate2 = taskGate;
                                    objAssemblePrompt = objAssembleRecord;
                                    runRecord = (RunRecord) objAssemblePrompt;
                                    c17382.L$0 = list3;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels3;
                                    c17382.L$3 = runPhone2;
                                    c17382.L$4 = taskGate2;
                                    c17382.L$5 = runRecord;
                                    c17382.label = 6;
                                    objAssembleMemory = RunPrepStagesKt.assembleMemory(this, runModels3, runPhone2, c17382);
                                    if (objAssembleMemory == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list4 = list3;
                                    runModels4 = runModels3;
                                    runPhone3 = runPhone2;
                                    runRecord2 = runRecord;
                                    objAssemblePrompt = objAssembleMemory;
                                    runMemory = (RunMemory) objAssemblePrompt;
                                    c17382.L$0 = list4;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels4;
                                    c17382.L$3 = runPhone3;
                                    c17382.L$4 = taskGate2;
                                    c17382.L$5 = runRecord2;
                                    c17382.L$6 = runMemory;
                                    c17382.label = 7;
                                    objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                    if (objAssembleWeb == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    taskGate3 = taskGate2;
                                    runMemory2 = runMemory;
                                    runPhone4 = runPhone3;
                                    runModels5 = runModels4;
                                    objAssemblePrompt = objAssembleWeb;
                                    list5 = list4;
                                    runRecord3 = runRecord2;
                                    runAssembly3 = runAssembly2;
                                    lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                    if (!getConditionCheck$app_release()) {
                                    }
                                    c17382.L$0 = list5;
                                    c17382.L$1 = runAssembly3;
                                    c17382.L$2 = runModels5;
                                    c17382.L$3 = runPhone4;
                                    c17382.L$4 = taskGate3;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory2;
                                    c17382.L$7 = lazyWebPort;
                                    c17382.label = 9;
                                    list6 = list5;
                                    if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory3 = runMemory2;
                                    runAssembly4 = runAssembly3;
                                    taskGate4 = taskGate3;
                                    runPhone5 = runPhone4;
                                    runModels6 = runModels5;
                                    lazyWebPort2 = lazyWebPort;
                                    list7 = list6;
                                    c17382.L$0 = list7;
                                    c17382.L$1 = runAssembly4;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone5;
                                    c17382.L$4 = taskGate4;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory3;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.label = 10;
                                    objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory4 = runMemory3;
                                    runAssembly5 = runAssembly4;
                                    runRecord4 = runRecord3;
                                    runPhone6 = runPhone5;
                                    List<Turn> list14 = list7;
                                    taskGate5 = taskGate4;
                                    runPrompt = (RunPrompt) objAssemblePrompt;
                                    c17382.L$0 = list14;
                                    c17382.L$1 = runAssembly5;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone6;
                                    c17382.L$4 = taskGate5;
                                    c17382.L$5 = runRecord4;
                                    c17382.L$6 = runMemory4;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.L$8 = runPrompt;
                                    c17382.label = 11;
                                    list8 = list14;
                                    runModels7 = runModels6;
                                    runRecord5 = runRecord4;
                                    objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    lazyWebPort3 = lazyWebPort2;
                                    runMemory5 = runMemory4;
                                    runPrompt2 = runPrompt;
                                    runModels8 = runModels7;
                                    runPhone7 = runPhone6;
                                    taskGate6 = taskGate5;
                                    runRecord6 = runRecord5;
                                    runTools = (RunTools) objAssemblePrompt;
                                    c17382.L$0 = runAssembly5;
                                    c17382.L$1 = runPrompt2;
                                    c17382.L$2 = runTools;
                                    c17382.L$3 = null;
                                    c17382.L$4 = null;
                                    c17382.L$5 = null;
                                    c17382.L$6 = null;
                                    c17382.L$7 = null;
                                    c17382.L$8 = null;
                                    c17382.label = 12;
                                    runAssembly6 = runAssembly5;
                                    objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runPrompt3 = runPrompt2;
                                    runTools2 = runTools;
                                    r4 = runAssembly6;
                                    agentLoop = (AgentLoop) objAssemblePrompt;
                                    c17382.L$0 = r4;
                                    c17382.L$1 = runPrompt3;
                                    c17382.L$2 = agentLoop;
                                    c17382.label = 13;
                                    if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop2 = agentLoop;
                                    r4 = r4;
                                    RunUsageTally tally4 = r4.getTally();
                                    obj3 = null;
                                    TaskRun$execute$end$1 taskRun$execute$end$4 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                    c17382.L$0 = r4;
                                    c17382.L$1 = agentLoop2;
                                    c17382.L$2 = null;
                                    c17382.label = 14;
                                    objAssemblePrompt = BuildersKt.withContext(tally4, taskRun$execute$end$4, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop3 = agentLoop2;
                                    r3 = r4;
                                    taskState = (TaskState) objAssemblePrompt;
                                    this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                    manualControl = getManualControl();
                                    c17382.L$0 = r3;
                                    c17382.L$1 = agentLoop3;
                                    c17382.L$2 = taskState;
                                    c17382.label = 15;
                                    r4 = r3;
                                    if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                    taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                    c17382.L$0 = taskStateWithRetestHint;
                                    c17382.L$1 = obj3;
                                    c17382.L$2 = obj3;
                                    c17382.label = 16;
                                    if (cleanup(r4, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return taskStateWithRetestHint;
                                } catch (Throwable th11) {
                                    th = th11;
                                    r4 = runAssembly2;
                                    obj3 = null;
                                }
                                break;
                            case 5:
                                taskGate2 = (TaskGate) c17382.L$4;
                                runPhone2 = (RunPhone) c17382.L$3;
                                RunModels runModels10 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly8 = (RunAssembly) c17382.L$1;
                                list3 = (List) c17382.L$0;
                                try {
                                    ResultKt.throwOnFailure(objAssemblePrompt);
                                    runModels3 = runModels10;
                                    runAssembly2 = runAssembly8;
                                    runRecord = (RunRecord) objAssemblePrompt;
                                    c17382.L$0 = list3;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels3;
                                    c17382.L$3 = runPhone2;
                                    c17382.L$4 = taskGate2;
                                    c17382.L$5 = runRecord;
                                    c17382.label = 6;
                                    objAssembleMemory = RunPrepStagesKt.assembleMemory(this, runModels3, runPhone2, c17382);
                                    if (objAssembleMemory == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    list4 = list3;
                                    runModels4 = runModels3;
                                    runPhone3 = runPhone2;
                                    runRecord2 = runRecord;
                                    objAssemblePrompt = objAssembleMemory;
                                    runMemory = (RunMemory) objAssemblePrompt;
                                    c17382.L$0 = list4;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels4;
                                    c17382.L$3 = runPhone3;
                                    c17382.L$4 = taskGate2;
                                    c17382.L$5 = runRecord2;
                                    c17382.L$6 = runMemory;
                                    c17382.label = 7;
                                    objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                    if (objAssembleWeb == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    taskGate3 = taskGate2;
                                    runMemory2 = runMemory;
                                    runPhone4 = runPhone3;
                                    runModels5 = runModels4;
                                    objAssemblePrompt = objAssembleWeb;
                                    list5 = list4;
                                    runRecord3 = runRecord2;
                                    runAssembly3 = runAssembly2;
                                    lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                    if (!getConditionCheck$app_release()) {
                                    }
                                    c17382.L$0 = list5;
                                    c17382.L$1 = runAssembly3;
                                    c17382.L$2 = runModels5;
                                    c17382.L$3 = runPhone4;
                                    c17382.L$4 = taskGate3;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory2;
                                    c17382.L$7 = lazyWebPort;
                                    c17382.label = 9;
                                    list6 = list5;
                                    if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory3 = runMemory2;
                                    runAssembly4 = runAssembly3;
                                    taskGate4 = taskGate3;
                                    runPhone5 = runPhone4;
                                    runModels6 = runModels5;
                                    lazyWebPort2 = lazyWebPort;
                                    list7 = list6;
                                    c17382.L$0 = list7;
                                    c17382.L$1 = runAssembly4;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone5;
                                    c17382.L$4 = taskGate4;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory3;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.label = 10;
                                    objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory4 = runMemory3;
                                    runAssembly5 = runAssembly4;
                                    runRecord4 = runRecord3;
                                    runPhone6 = runPhone5;
                                    List<Turn> list15 = list7;
                                    taskGate5 = taskGate4;
                                    runPrompt = (RunPrompt) objAssemblePrompt;
                                    c17382.L$0 = list15;
                                    c17382.L$1 = runAssembly5;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone6;
                                    c17382.L$4 = taskGate5;
                                    c17382.L$5 = runRecord4;
                                    c17382.L$6 = runMemory4;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.L$8 = runPrompt;
                                    c17382.label = 11;
                                    list8 = list15;
                                    runModels7 = runModels6;
                                    runRecord5 = runRecord4;
                                    objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    lazyWebPort3 = lazyWebPort2;
                                    runMemory5 = runMemory4;
                                    runPrompt2 = runPrompt;
                                    runModels8 = runModels7;
                                    runPhone7 = runPhone6;
                                    taskGate6 = taskGate5;
                                    runRecord6 = runRecord5;
                                    runTools = (RunTools) objAssemblePrompt;
                                    c17382.L$0 = runAssembly5;
                                    c17382.L$1 = runPrompt2;
                                    c17382.L$2 = runTools;
                                    c17382.L$3 = null;
                                    c17382.L$4 = null;
                                    c17382.L$5 = null;
                                    c17382.L$6 = null;
                                    c17382.L$7 = null;
                                    c17382.L$8 = null;
                                    c17382.label = 12;
                                    runAssembly6 = runAssembly5;
                                    objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runPrompt3 = runPrompt2;
                                    runTools2 = runTools;
                                    r4 = runAssembly6;
                                    agentLoop = (AgentLoop) objAssemblePrompt;
                                    c17382.L$0 = r4;
                                    c17382.L$1 = runPrompt3;
                                    c17382.L$2 = agentLoop;
                                    c17382.label = 13;
                                    if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop2 = agentLoop;
                                    r4 = r4;
                                    RunUsageTally tally5 = r4.getTally();
                                    obj3 = null;
                                    TaskRun$execute$end$1 taskRun$execute$end$5 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                    c17382.L$0 = r4;
                                    c17382.L$1 = agentLoop2;
                                    c17382.L$2 = null;
                                    c17382.label = 14;
                                    objAssemblePrompt = BuildersKt.withContext(tally5, taskRun$execute$end$5, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop3 = agentLoop2;
                                    r3 = r4;
                                    taskState = (TaskState) objAssemblePrompt;
                                    this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                    manualControl = getManualControl();
                                    c17382.L$0 = r3;
                                    c17382.L$1 = agentLoop3;
                                    c17382.L$2 = taskState;
                                    c17382.label = 15;
                                    r4 = r3;
                                    if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                    taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                    c17382.L$0 = taskStateWithRetestHint;
                                    c17382.L$1 = obj3;
                                    c17382.L$2 = obj3;
                                    c17382.label = 16;
                                    if (cleanup(r4, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return taskStateWithRetestHint;
                                } catch (Throwable th12) {
                                    th = th12;
                                    r4 = runAssembly8;
                                    obj3 = null;
                                }
                                break;
                            case 6:
                                RunRecord runRecord7 = (RunRecord) c17382.L$5;
                                TaskGate taskGate7 = (TaskGate) c17382.L$4;
                                RunPhone runPhone9 = (RunPhone) c17382.L$3;
                                RunModels runModels11 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly9 = (RunAssembly) c17382.L$1;
                                List<Turn> list16 = (List) c17382.L$0;
                                try {
                                    ResultKt.throwOnFailure(objAssemblePrompt);
                                    list4 = list16;
                                    runRecord2 = runRecord7;
                                    taskGate2 = taskGate7;
                                    runPhone3 = runPhone9;
                                    runAssembly2 = runAssembly9;
                                    runModels4 = runModels11;
                                    runMemory = (RunMemory) objAssemblePrompt;
                                    c17382.L$0 = list4;
                                    c17382.L$1 = runAssembly2;
                                    c17382.L$2 = runModels4;
                                    c17382.L$3 = runPhone3;
                                    c17382.L$4 = taskGate2;
                                    c17382.L$5 = runRecord2;
                                    c17382.L$6 = runMemory;
                                    c17382.label = 7;
                                    objAssembleWeb = RunPrepStagesKt.assembleWeb(this, runAssembly2, runPhone3, c17382);
                                    if (objAssembleWeb == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    taskGate3 = taskGate2;
                                    runMemory2 = runMemory;
                                    runPhone4 = runPhone3;
                                    runModels5 = runModels4;
                                    objAssemblePrompt = objAssembleWeb;
                                    list5 = list4;
                                    runRecord3 = runRecord2;
                                    runAssembly3 = runAssembly2;
                                    lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                    if (!getConditionCheck$app_release()) {
                                    }
                                    c17382.L$0 = list5;
                                    c17382.L$1 = runAssembly3;
                                    c17382.L$2 = runModels5;
                                    c17382.L$3 = runPhone4;
                                    c17382.L$4 = taskGate3;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory2;
                                    c17382.L$7 = lazyWebPort;
                                    c17382.label = 9;
                                    list6 = list5;
                                    if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory3 = runMemory2;
                                    runAssembly4 = runAssembly3;
                                    taskGate4 = taskGate3;
                                    runPhone5 = runPhone4;
                                    runModels6 = runModels5;
                                    lazyWebPort2 = lazyWebPort;
                                    list7 = list6;
                                    c17382.L$0 = list7;
                                    c17382.L$1 = runAssembly4;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone5;
                                    c17382.L$4 = taskGate4;
                                    c17382.L$5 = runRecord3;
                                    c17382.L$6 = runMemory3;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.label = 10;
                                    objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runMemory4 = runMemory3;
                                    runAssembly5 = runAssembly4;
                                    runRecord4 = runRecord3;
                                    runPhone6 = runPhone5;
                                    List<Turn> list17 = list7;
                                    taskGate5 = taskGate4;
                                    runPrompt = (RunPrompt) objAssemblePrompt;
                                    c17382.L$0 = list17;
                                    c17382.L$1 = runAssembly5;
                                    c17382.L$2 = runModels6;
                                    c17382.L$3 = runPhone6;
                                    c17382.L$4 = taskGate5;
                                    c17382.L$5 = runRecord4;
                                    c17382.L$6 = runMemory4;
                                    c17382.L$7 = lazyWebPort2;
                                    c17382.L$8 = runPrompt;
                                    c17382.label = 11;
                                    list8 = list17;
                                    runModels7 = runModels6;
                                    runRecord5 = runRecord4;
                                    objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    lazyWebPort3 = lazyWebPort2;
                                    runMemory5 = runMemory4;
                                    runPrompt2 = runPrompt;
                                    runModels8 = runModels7;
                                    runPhone7 = runPhone6;
                                    taskGate6 = taskGate5;
                                    runRecord6 = runRecord5;
                                    runTools = (RunTools) objAssemblePrompt;
                                    c17382.L$0 = runAssembly5;
                                    c17382.L$1 = runPrompt2;
                                    c17382.L$2 = runTools;
                                    c17382.L$3 = null;
                                    c17382.L$4 = null;
                                    c17382.L$5 = null;
                                    c17382.L$6 = null;
                                    c17382.L$7 = null;
                                    c17382.L$8 = null;
                                    c17382.label = 12;
                                    runAssembly6 = runAssembly5;
                                    objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    runPrompt3 = runPrompt2;
                                    runTools2 = runTools;
                                    r4 = runAssembly6;
                                    agentLoop = (AgentLoop) objAssemblePrompt;
                                    c17382.L$0 = r4;
                                    c17382.L$1 = runPrompt3;
                                    c17382.L$2 = agentLoop;
                                    c17382.label = 13;
                                    if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop2 = agentLoop;
                                    r4 = r4;
                                    RunUsageTally tally6 = r4.getTally();
                                    obj3 = null;
                                    TaskRun$execute$end$1 taskRun$execute$end$6 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                    c17382.L$0 = r4;
                                    c17382.L$1 = agentLoop2;
                                    c17382.L$2 = null;
                                    c17382.label = 14;
                                    objAssemblePrompt = BuildersKt.withContext(tally6, taskRun$execute$end$6, c17382);
                                    if (objAssemblePrompt == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    agentLoop3 = agentLoop2;
                                    r3 = r4;
                                    taskState = (TaskState) objAssemblePrompt;
                                    this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                    manualControl = getManualControl();
                                    c17382.L$0 = r3;
                                    c17382.L$1 = agentLoop3;
                                    c17382.L$2 = taskState;
                                    c17382.label = 15;
                                    r4 = r3;
                                    if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                    taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                    c17382.L$0 = taskStateWithRetestHint;
                                    c17382.L$1 = obj3;
                                    c17382.L$2 = obj3;
                                    c17382.label = 16;
                                    if (cleanup(r4, c17382) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return taskStateWithRetestHint;
                                } catch (Throwable th13) {
                                    th = th13;
                                    r4 = runAssembly9;
                                    obj3 = null;
                                }
                                break;
                            case 7:
                                runMemory2 = (RunMemory) c17382.L$6;
                                RunRecord runRecord8 = (RunRecord) c17382.L$5;
                                TaskGate taskGate8 = (TaskGate) c17382.L$4;
                                RunPhone runPhone10 = (RunPhone) c17382.L$3;
                                RunModels runModels12 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly10 = (RunAssembly) c17382.L$1;
                                List<Turn> list18 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                taskGate3 = taskGate8;
                                runPhone4 = runPhone10;
                                runModels5 = runModels12;
                                list5 = list18;
                                runAssembly3 = runAssembly10;
                                runRecord3 = runRecord8;
                                lazyWebPort = (LazyWebPort) objAssemblePrompt;
                                if (!getConditionCheck$app_release()) {
                                }
                                c17382.L$0 = list5;
                                c17382.L$1 = runAssembly3;
                                c17382.L$2 = runModels5;
                                c17382.L$3 = runPhone4;
                                c17382.L$4 = taskGate3;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory2;
                                c17382.L$7 = lazyWebPort;
                                c17382.label = 9;
                                list6 = list5;
                                if (RunPrepStagesKt.lendPage(this, runAssembly3, runModels5, runPhone4, lazyWebPort, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory3 = runMemory2;
                                runAssembly4 = runAssembly3;
                                taskGate4 = taskGate3;
                                runPhone5 = runPhone4;
                                runModels6 = runModels5;
                                lazyWebPort2 = lazyWebPort;
                                list7 = list6;
                                c17382.L$0 = list7;
                                c17382.L$1 = runAssembly4;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone5;
                                c17382.L$4 = taskGate4;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory3;
                                c17382.L$7 = lazyWebPort2;
                                c17382.label = 10;
                                objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory4 = runMemory3;
                                runAssembly5 = runAssembly4;
                                runRecord4 = runRecord3;
                                runPhone6 = runPhone5;
                                List<Turn> list19 = list7;
                                taskGate5 = taskGate4;
                                runPrompt = (RunPrompt) objAssemblePrompt;
                                c17382.L$0 = list19;
                                c17382.L$1 = runAssembly5;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone6;
                                c17382.L$4 = taskGate5;
                                c17382.L$5 = runRecord4;
                                c17382.L$6 = runMemory4;
                                c17382.L$7 = lazyWebPort2;
                                c17382.L$8 = runPrompt;
                                c17382.label = 11;
                                list8 = list19;
                                runModels7 = runModels6;
                                runRecord5 = runRecord4;
                                objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                runMemory5 = runMemory4;
                                runPrompt2 = runPrompt;
                                runModels8 = runModels7;
                                runPhone7 = runPhone6;
                                taskGate6 = taskGate5;
                                runRecord6 = runRecord5;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally7 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$7 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally7, taskRun$execute$end$7, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 8:
                                TaskState.Failed failed4 = (TaskState.Failed) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                return failed4;
                            case 9:
                                lazyWebPort2 = (LazyWebPort) c17382.L$7;
                                runMemory3 = (RunMemory) c17382.L$6;
                                RunRecord runRecord9 = (RunRecord) c17382.L$5;
                                taskGate4 = (TaskGate) c17382.L$4;
                                runPhone5 = (RunPhone) c17382.L$3;
                                runModels6 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly11 = (RunAssembly) c17382.L$1;
                                list7 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                runRecord3 = runRecord9;
                                runAssembly4 = runAssembly11;
                                c17382.L$0 = list7;
                                c17382.L$1 = runAssembly4;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone5;
                                c17382.L$4 = taskGate4;
                                c17382.L$5 = runRecord3;
                                c17382.L$6 = runMemory3;
                                c17382.L$7 = lazyWebPort2;
                                c17382.label = 10;
                                objAssemblePrompt = RunPrepStagesKt.assemblePrompt(this, runAssembly4, list7, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runMemory4 = runMemory3;
                                runAssembly5 = runAssembly4;
                                runRecord4 = runRecord3;
                                runPhone6 = runPhone5;
                                List<Turn> list110 = list7;
                                taskGate5 = taskGate4;
                                runPrompt = (RunPrompt) objAssemblePrompt;
                                c17382.L$0 = list110;
                                c17382.L$1 = runAssembly5;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone6;
                                c17382.L$4 = taskGate5;
                                c17382.L$5 = runRecord4;
                                c17382.L$6 = runMemory4;
                                c17382.L$7 = lazyWebPort2;
                                c17382.L$8 = runPrompt;
                                c17382.label = 11;
                                list8 = list110;
                                runModels7 = runModels6;
                                runRecord5 = runRecord4;
                                objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                runMemory5 = runMemory4;
                                runPrompt2 = runPrompt;
                                runModels8 = runModels7;
                                runPhone7 = runPhone6;
                                taskGate6 = taskGate5;
                                runRecord6 = runRecord5;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally8 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$8 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally8, taskRun$execute$end$8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 10:
                                lazyWebPort2 = (LazyWebPort) c17382.L$7;
                                RunMemory runMemory6 = (RunMemory) c17382.L$6;
                                RunRecord runRecord10 = (RunRecord) c17382.L$5;
                                taskGate4 = (TaskGate) c17382.L$4;
                                runPhone5 = (RunPhone) c17382.L$3;
                                runModels6 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly12 = (RunAssembly) c17382.L$1;
                                list7 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                runMemory4 = runMemory6;
                                runRecord4 = runRecord10;
                                runAssembly5 = runAssembly12;
                                runPhone6 = runPhone5;
                                List<Turn> list111 = list7;
                                taskGate5 = taskGate4;
                                runPrompt = (RunPrompt) objAssemblePrompt;
                                c17382.L$0 = list111;
                                c17382.L$1 = runAssembly5;
                                c17382.L$2 = runModels6;
                                c17382.L$3 = runPhone6;
                                c17382.L$4 = taskGate5;
                                c17382.L$5 = runRecord4;
                                c17382.L$6 = runMemory4;
                                c17382.L$7 = lazyWebPort2;
                                c17382.L$8 = runPrompt;
                                c17382.label = 11;
                                list8 = list111;
                                runModels7 = runModels6;
                                runRecord5 = runRecord4;
                                objAssemblePrompt = RunToolStageKt.assembleTools(this, runAssembly5, runModels6, runPhone6, runMemory4, runRecord4, runPrompt, lazyWebPort2, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                lazyWebPort3 = lazyWebPort2;
                                runMemory5 = runMemory4;
                                runPrompt2 = runPrompt;
                                runModels8 = runModels7;
                                runPhone7 = runPhone6;
                                taskGate6 = taskGate5;
                                runRecord6 = runRecord5;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally9 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$9 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally9, taskRun$execute$end$9, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 11:
                                runPrompt2 = (RunPrompt) c17382.L$8;
                                LazyWebPort lazyWebPort4 = (LazyWebPort) c17382.L$7;
                                RunMemory runMemory7 = (RunMemory) c17382.L$6;
                                RunRecord runRecord11 = (RunRecord) c17382.L$5;
                                taskGate6 = (TaskGate) c17382.L$4;
                                RunPhone runPhone11 = (RunPhone) c17382.L$3;
                                RunModels runModels13 = (RunModels) c17382.L$2;
                                RunAssembly runAssembly13 = (RunAssembly) c17382.L$1;
                                List<Turn> list20 = (List) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                runAssembly5 = runAssembly13;
                                list8 = list20;
                                lazyWebPort3 = lazyWebPort4;
                                runMemory5 = runMemory7;
                                runModels8 = runModels13;
                                runRecord6 = runRecord11;
                                runPhone7 = runPhone11;
                                runTools = (RunTools) objAssemblePrompt;
                                c17382.L$0 = runAssembly5;
                                c17382.L$1 = runPrompt2;
                                c17382.L$2 = runTools;
                                c17382.L$3 = null;
                                c17382.L$4 = null;
                                c17382.L$5 = null;
                                c17382.L$6 = null;
                                c17382.L$7 = null;
                                c17382.L$8 = null;
                                c17382.label = 12;
                                runAssembly6 = runAssembly5;
                                objAssemblePrompt = RunAgentStageKt.assembleAgent(this, runAssembly5, runModels8, runPhone7, taskGate6, runMemory5, runRecord6, runPrompt2, lazyWebPort3, runTools, list8, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                runPrompt3 = runPrompt2;
                                runTools2 = runTools;
                                r4 = runAssembly6;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally10 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$10 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally10, taskRun$execute$end$10, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 12:
                                runTools2 = (RunTools) c17382.L$2;
                                runPrompt3 = (RunPrompt) c17382.L$1;
                                RunAssembly runAssembly14 = (RunAssembly) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                r4 = runAssembly14;
                                agentLoop = (AgentLoop) objAssemblePrompt;
                                c17382.L$0 = r4;
                                c17382.L$1 = runPrompt3;
                                c17382.L$2 = agentLoop;
                                c17382.label = 13;
                                if (RunAgentStageKt.assembleTakeover(this, r4, agentLoop, runTools2, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop2 = agentLoop;
                                r4 = r4;
                                RunUsageTally tally11 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$11 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally11, taskRun$execute$end$11, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 13:
                                agentLoop2 = (AgentLoop) c17382.L$2;
                                runPrompt3 = (RunPrompt) c17382.L$1;
                                RunAssembly runAssembly15 = (RunAssembly) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                r4 = runAssembly15;
                                RunUsageTally tally12 = r4.getTally();
                                obj3 = null;
                                TaskRun$execute$end$1 taskRun$execute$end$12 = new TaskRun$execute$end$1(agentLoop2, runPrompt3, this, null);
                                c17382.L$0 = r4;
                                c17382.L$1 = agentLoop2;
                                c17382.L$2 = null;
                                c17382.label = 14;
                                objAssemblePrompt = BuildersKt.withContext(tally12, taskRun$execute$end$12, c17382);
                                if (objAssemblePrompt == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                agentLoop3 = agentLoop2;
                                r3 = r4;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 14:
                                AgentLoop agentLoop4 = (AgentLoop) c17382.L$1;
                                RunAssembly runAssembly16 = (RunAssembly) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                agentLoop3 = agentLoop4;
                                obj3 = null;
                                r3 = runAssembly16;
                                taskState = (TaskState) objAssemblePrompt;
                                this.resultReadyAtMs = SystemClock.elapsedRealtime();
                                manualControl = getManualControl();
                                c17382.L$0 = r3;
                                c17382.L$1 = agentLoop3;
                                c17382.L$2 = taskState;
                                c17382.label = 15;
                                r4 = r3;
                                if (manualControl.awaitAutomatic(c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 15:
                                taskState = (TaskState) c17382.L$2;
                                agentLoop3 = (AgentLoop) c17382.L$1;
                                RunAssembly runAssembly17 = (RunAssembly) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                obj3 = null;
                                r4 = runAssembly17;
                                this.usedGroups = CollectionsKt.toList(agentLoop3.getUsedGroups());
                                taskStateWithRetestHint = withRetestHint(TaskFailureCopyKt.localizeTaskFailure(taskState));
                                c17382.L$0 = taskStateWithRetestHint;
                                c17382.L$1 = obj3;
                                c17382.L$2 = obj3;
                                c17382.label = 16;
                                if (cleanup(r4, c17382) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return taskStateWithRetestHint;
                            case 16:
                                TaskState taskState2 = (TaskState) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                return taskState2;
                            case 17:
                                Throwable th14 = (Throwable) c17382.L$0;
                                ResultKt.throwOnFailure(objAssemblePrompt);
                                throw th14;
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        r4 = obj2;
                    }
                } catch (Throwable th16) {
                    th = th16;
                    r4 = r2;
                }
            } catch (Throwable th17) {
                th = th17;
                r4 = obj;
            }
        } catch (Throwable th18) {
            th = th18;
        }
    }

    /* JADX INFO: renamed from: getHandoverRef$app_release, reason: from getter */
    public final Takeover getHandoverRef() {
        return this.handoverRef;
    }

    public final void setHandoverRef$app_release(Takeover takeover) {
        this.handoverRef = takeover;
    }

    /* JADX INFO: renamed from: getKit$app_release, reason: from getter */
    public final LearnKit getKit() {
        return this.kit;
    }

    public final void setKit$app_release(LearnKit learnKit) {
        this.kit = learnKit;
    }

    public final String draftText() {
        return this.runState.draftText();
    }

    public final boolean hasStopMaterial(String draft) {
        return this.runState.hasStopMaterial(draft);
    }

    public final Object checkpointSummary(Continuation<? super String> continuation) {
        return this.runTeardown.checkpointSummary(continuation);
    }

    public final Object stopSummary(String str, Continuation<? super String> continuation) {
        return this.runTeardown.stopSummary(str, continuation);
    }

    public final Object settleOutcome(TaskState taskState, ConversationStore conversationStore, Continuation<? super JudgedOutcome> continuation) {
        return this.runTeardown.settleOutcome(taskState, conversationStore, continuation);
    }

    /* JADX INFO: renamed from: getNoticeTainted$app_release, reason: from getter */
    public final boolean getNoticeTainted() {
        return this.noticeTainted;
    }

    public final void setNoticeTainted$app_release(boolean z) {
        this.noticeTainted = z;
    }

    public final Object learnAfter(TaskState taskState, RunOutcome runOutcome, ConversationStore conversationStore, Continuation<? super Unit> continuation) {
        Object objLearnAfter = this.runTeardown.learnAfter(taskState, runOutcome, conversationStore, continuation);
        return objLearnAfter == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLearnAfter : Unit.INSTANCE;
    }

    public final void publish$app_release(TaskState state) {
        TaskState.Held held;
        TaskGate taskGate;
        TaskGate taskGate2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (TaskService.INSTANCE.loopMayPublish$app_release(state)) {
            boolean z = state instanceof TaskState.Running;
            if (z && SetsKt.setOf((Object[]) new ManualControl.State[]{ManualControl.State.Requesting, ManualControl.State.Manual}).contains(getManualControl().getState().getValue())) {
                held = new TaskState.Held(TaskGate.INSTANCE.paused(UiTextKt.tr(R.string.gate_user_on_page, new Object[0])));
            } else if (z && (taskGate2 = this.gate) != null && taskGate2.getMovedAwayPending()) {
                held = new TaskState.Held(TaskGate.INSTANCE.paused(TaskGate.INSTANCE.getMOVED_AWAY()));
            } else {
                held = (z && (taskGate = this.gate) != null && taskGate.getUserOnPagePending()) ? new TaskState.Held(TaskGate.INSTANCE.paused(TaskGate.INSTANCE.getUSER_ON_PAGE())) : state;
            }
            synchronized (this.runState.getPublishLock()) {
                if (this.runState.getEnded()) {
                    return;
                }
                this.runState.setState$app_release(held);
                KeepAwake keepAwake = this.awake;
                if (keepAwake != null) {
                    keepAwake.onState(state);
                    Unit unit = Unit.INSTANCE;
                }
                this.service.refreshNotifications$app_release(this);
            }
        }
    }

    public final String takeoverMessage$app_release(TaskState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return this.runControl.takeoverMessage(state);
    }

    /* JADX INFO: compiled from: TaskRun.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000bR\u000e\u0010\u0013\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/wangzan101/mika/task/TaskRun$Companion;", "", "<init>", "()V", "WEB_FRAME_MS", "", "SHELL_WAIT_MS", "DISPLAY_RETRY_MS", "WAITING_DISPLAY", "", "getWAITING_DISPLAY", "()Ljava/lang/String;", "A11Y_WAIT_MS", "NO_PHONE_HELPER", "getNO_PHONE_HELPER", "NO_PHONE_HELPER_USB", "getNO_PHONE_HELPER_USB", "NO_PHONE_HELPER_SHIZUKU", "getNO_PHONE_HELPER_SHIZUKU", "TAG", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getWAITING_DISPLAY() {
            return UiTextKt.tr(R.string.task_waiting_display, new Object[0]);
        }

        public final String getNO_PHONE_HELPER() {
            return UiTextKt.tr(R.string.task_no_phone_helper, new Object[0]);
        }

        public final String getNO_PHONE_HELPER_USB() {
            return UiTextKt.tr(R.string.task_no_phone_helper_usb, new Object[0]);
        }

        public final String getNO_PHONE_HELPER_SHIZUKU() {
            return UiTextKt.tr(R.string.task_no_phone_helper_shizuku, new Object[0]);
        }
    }
}
