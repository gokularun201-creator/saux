package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.action.ActionExecutor;
import com.wangzan101.mika.core.action.ActionOutcome;
import com.wangzan101.mika.core.action.ActionRecorder;
import com.wangzan101.mika.core.action.ApprovalSettings;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.action.Origin;
import com.wangzan101.mika.core.action.OutwardPacing;
import com.wangzan101.mika.core.action.Refusals;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.ChannelFacts;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeEntry;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.ProfileEntry;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.learn.replay.RouteMatcher;
import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.model.StopReason;
import com.wangzan101.mika.core.model.ToolSpec;
import com.wangzan101.mika.core.model.Usage;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.model.usage.RunUsageTally;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.PromptVersion;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.run.Interaction;
import com.wangzan101.mika.core.run.LocalInteraction;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.run.RunEventBus;
import com.wangzan101.mika.core.run.RunInbox;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.safety.guard.OperationGuards;
import com.wangzan101.mika.core.safety.verify.Verifier;
import com.wangzan101.mika.core.screen.map.ScreenMapStore;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Place;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.tool.AskPort;
import com.wangzan101.mika.core.tool.CallJsonKt;
import com.wangzan101.mika.core.tool.HandBack;
import com.wangzan101.mika.core.tool.HandBackOutcome;
import com.wangzan101.mika.core.tool.Outcome;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.knowledge.FileRouteStore;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Ó\u00022\u00020\u0001:\nÏ\u0002Ð\u0002Ñ\u0002Ò\u0002Ó\u0002B¯\u0005\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012A\b\u0002\u0010\n\u001a;\b\u0001\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u00120\b\u0002\u0010\u0019\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001b0\u001a0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010 \u001a\u00020!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010%\u001a\u00020#\u0012 \b\u0002\u0010&\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020#0+\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00105\u001a\u000206\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u000108\u0012\b\b\u0002\u00109\u001a\u00020:\u0012\b\b\u0002\u0010;\u001a\u00020<\u00123\b\u0002\u0010=\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b\u0012\b\b\u0002\u0010@\u001a\u00020A\u0012\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u001a\u0012\b\b\u0002\u0010D\u001a\u000206\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010G\u001a\u000206\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010I\u0012\b\b\u0002\u0010J\u001a\u000206\u0012\b\b\u0002\u0010K\u001a\u00020L\u0012\u000e\b\u0002\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a\u0012\u0010\b\u0002\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001a\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P\u0012&\b\u0002\u0010Q\u001a \b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010T¢\u0006\u0004\bU\u0010VJ$\u0010\u008d\u0002\u001a\u00020\r2\b\u0010\u008e\u0002\u001a\u00030\u008f\u00022\b\u0010\u0090\u0002\u001a\u00030\u0091\u0002H\u0086@¢\u0006\u0003\u0010\u0092\u0002J+\u0010\u008d\u0002\u001a\u00020\r2\u0007\u0010\u0093\u0002\u001a\u00020\u00072\u0010\b\u0002\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\u001aH\u0086@¢\u0006\u0003\u0010\u0096\u0002JX\u0010\u0097\u0002\u001a\u00020\r2\u0007\u0010\u0093\u0002\u001a\u00020\u00072\u000e\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\u001a2\n\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0091\u00022\b\u0010\u0098\u0002\u001a\u00030\u0084\u00022\u0007\u0010\u0099\u0002\u001a\u00020\u00072\u000b\b\u0002\u0010\u009a\u0002\u001a\u0004\u0018\u00010#H\u0080@¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J8\u0010\u009d\u0002\u001a\u00020\r2\u0007\u0010\u0093\u0002\u001a\u00020\u00072\u000e\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\u001a2\n\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0091\u0002H\u0080@¢\u0006\u0006\b\u009e\u0002\u0010\u009f\u0002J\u0013\u0010 \u0002\u001a\u00020\u000eH\u0080@¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u001a\u0010£\u0002\u001a\u00020\u000e2\b\u0010¤\u0002\u001a\u00030¥\u0002H\u0086@¢\u0006\u0003\u0010¦\u0002J\u001a\u0010§\u0002\u001a\u0002062\b\u0010¨\u0002\u001a\u00030©\u0002H\u0086@¢\u0006\u0003\u0010ª\u0002J\u0019\u0010§\u0002\u001a\u0002062\u0007\u0010«\u0002\u001a\u00020\u0007H\u0086@¢\u0006\u0003\u0010¬\u0002J\u0019\u0010\u00ad\u0002\u001a\u0002062\u0007\u0010®\u0002\u001a\u00020\u0007H\u0086@¢\u0006\u0003\u0010¬\u0002J\u0010\u0010¯\u0002\u001a\u0002062\u0007\u0010°\u0002\u001a\u00020\u0007J\u0019\u0010±\u0002\u001a\u0002062\u0007\u0010²\u0002\u001a\u000206H\u0086@¢\u0006\u0003\u0010³\u0002J\u001a\u0010±\u0002\u001a\u0002062\b\u0010´\u0002\u001a\u00030µ\u0002H\u0086@¢\u0006\u0003\u0010¶\u0002J\u0007\u0010·\u0002\u001a\u00020\u000eJ8\u0010¸\u0002\u001a\u00020\r2\u0007\u0010¹\u0002\u001a\u00020\u00072\u000e\u0010º\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\u001a2\n\u0010\u0090\u0002\u001a\u0005\u0018\u00010\u0091\u0002H\u0080@¢\u0006\u0006\b»\u0002\u0010\u009f\u0002J\u000f\u0010¼\u0002\u001a\u00020#H\u0000¢\u0006\u0003\b½\u0002J\u0018\u0010¾\u0002\u001a\u00020\u00072\u0007\u0010¿\u0002\u001a\u00020\u0007H\u0000¢\u0006\u0003\bÀ\u0002J\"\u0010Á\u0002\u001a\u00020\u000e2\r\u0010Â\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0+H\u0080\bø\u0001\u0000¢\u0006\u0003\bÃ\u0002J\u0019\u0010Ä\u0002\u001a\u00020\u000e2\b\u0010Å\u0002\u001a\u00030Æ\u0002H\u0000¢\u0006\u0003\bÇ\u0002J\u001b\u0010È\u0002\u001a\u00030É\u00022\t\u0010Ê\u0002\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0003\bË\u0002J\u0019\u0010Ì\u0002\u001a\u00030Í\u00022\u0007\u0010¿\u0002\u001a\u00020\rH\u0000¢\u0006\u0003\bÎ\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010ZR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^RO\u0010\n\u001a;\b\u0001\u0012!\u0012\u001f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bX\u0080\u0004¢\u0006\n\n\u0002\u0010a\u001a\u0004\b_\u0010`R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bd\u0010eR>\u0010\u0019\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001b0\u001a0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fX\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bf\u0010gR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bi\u0010jR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bk\u0010lR\u0014\u0010 \u001a\u00020!X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0016\u0010$\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010\\R.\u0010&\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fX\u0080\u0004¢\u0006\n\n\u0002\u0010h\u001a\u0004\bp\u0010gR\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020#0+X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010tR\u0016\u0010.\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010XR\u0016\u00103\u001a\u0004\u0018\u000104X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0014\u00105\u001a\u000206X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR\u0016\u00107\u001a\u0004\u0018\u000108X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bz\u0010{R\u0014\u00109\u001a\u00020:X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b|\u0010}RA\u0010=\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(>\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bX\u0080\u0004¢\u0006\n\n\u0002\u0010a\u001a\u0004\b~\u0010`R\u0015\u0010@\u001a\u00020AX\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u001aX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0015\u0010D\u001a\u000206X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010yR\u0017\u0010E\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\\R\u0017\u0010F\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\\R\u0015\u0010G\u001a\u000206X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010yR\u0018\u0010H\u001a\u0004\u0018\u00010IX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0015\u0010J\u001a\u000206X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010yR\u0016\u0010K\u001a\u00020LX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u0082\u0001R\u001e\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001aX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u0082\u0001R\u0018\u0010O\u001a\u0004\u0018\u00010PX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R5\u0010Q\u001a \b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0080\u0004¢\u0006\u000b\n\u0002\u0010a\u001a\u0005\b\u0090\u0001\u0010`R\u0017\u0010R\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\\R\u0018\u0010S\u001a\u0004\u0018\u00010TX\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0015\u0010\u0094\u0001\u001a\u00030\u0095\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u0017\u001a\u00030\u0098\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u009c\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u0004\u0018\u000102X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010¥\u0001R \u0010¦\u0001\u001a\u00030§\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R\"\u0010¬\u0001\u001a\u0005\u0018\u00010\u00ad\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R-\u0010³\u0001\u001a\u0004\u0018\u00010\u00072\t\u0010²\u0001\u001a\u0004\u0018\u00010\u0007@@X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b´\u0001\u0010\\\"\u0006\bµ\u0001\u0010¶\u0001R\u001e\u0010·\u0001\u001a\u00020\u0007X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b¸\u0001\u0010\\\"\u0006\b¹\u0001\u0010¶\u0001R\u001e\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020\r0»\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001R\u001b\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00020\r0¿\u0001¢\u0006\n\n\u0000\u001a\u0006\bÀ\u0001\u0010Á\u0001R%\u0010Â\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÃ\u0001\u0010\u0082\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u001a8F¢\u0006\b\u001a\u0006\bÇ\u0001\u0010\u0082\u0001R\u0013\u0010È\u0001\u001a\u0002068F¢\u0006\u0007\u001a\u0005\bÉ\u0001\u0010yR\u001b\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070Ë\u00018F¢\u0006\b\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u001a\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ò\u0001\u001a\u00030Ó\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÔ\u0001\u0010Õ\u0001R\u0018\u0010Ö\u0001\u001a\u00030×\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bØ\u0001\u0010Ù\u0001R\u001a\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bÜ\u0001\u0010Ý\u0001R\"\u0010Þ\u0001\u001a\u0005\u0018\u00010ß\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R\u001f\u0010ä\u0001\u001a\u00020\rX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R\u001e\u0010é\u0001\u001a\u000206X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bê\u0001\u0010y\"\u0006\bë\u0001\u0010ì\u0001R\u001e\u0010í\u0001\u001a\u00020\tX\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\bî\u0001\u0010^\"\u0006\bï\u0001\u0010ð\u0001R%\u0010ñ\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u001aX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bò\u0001\u0010\u0082\u0001\"\u0006\bó\u0001\u0010Å\u0001R!\u0010ô\u0001\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bõ\u0001\u0010æ\u0001\"\u0006\bö\u0001\u0010è\u0001R\u0018\u0010÷\u0001\u001a\u00030ø\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bù\u0001\u0010ú\u0001R+\u0010û\u0001\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0ý\u00010ü\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001e\u0010\u0080\u0002\u001a\u000206X\u0080\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b\u0081\u0002\u0010y\"\u0006\b\u0082\u0002\u0010ì\u0001R \u0010\u0083\u0002\u001a\u00030\u0084\u0002X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R\u0017\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u008a\u00028F¢\u0006\b\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Ô\u0002"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop;", "", ProviderStore.USE_MODEL, "Lcom/wangzan101/mika/core/model/ChatModel;", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "basePrompt", "", "maxSteps", "", "gate", "Lkotlin/Function2;", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/TaskState;", "", "Lkotlin/ParameterName;", "name", "setWaiting", "Lkotlin/coroutines/Continuation;", "knowledge", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "screenMaps", "Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "sink", "Lcom/wangzan101/mika/core/run/record/RunSink;", "installedApps", "", "Lkotlin/Pair;", "verifier", "Lcom/wangzan101/mika/core/safety/verify/Verifier;", "confirmations", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "approvals", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "confirmTimeoutMs", "", "selfPackage", "inputTimeoutMs", "channelFacts", "Lcom/wangzan101/mika/core/learn/knowledge/ChannelFacts;", "flags", "Lcom/wangzan101/mika/core/agent/SpeedFlags;", "clock", "Lkotlin/Function0;", "router", "Lcom/wangzan101/mika/core/agent/ModelRouter;", "intentJudge", "intentDecision", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", FileRouteStore.DIR, "Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;", "skills", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "recommendSkills", "", "memory", "Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "zone", "Ljava/time/ZoneId;", "retry", "Lcom/wangzan101/mika/core/agent/RetryPolicy;", "beforeAccept", TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/agent/BeforeAccept;", "interaction", "Lcom/wangzan101/mika/core/run/Interaction;", "profileSnapshot", "Lcom/wangzan101/mika/core/learn/memory/ProfileEntry;", "autonomous", "observed", "deskNote", "streamReplies", "userScreens", "Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "reviewFinalAnswer", "outwardPacing", "Lcom/wangzan101/mika/core/action/OutwardPacing;", "modelFallbacks", "modelChainProviderIds", "trace", "Lcom/wangzan101/mika/core/run/trace/RunTrace;", "promptTransform", "personaLabel", "stages", "Lcom/wangzan101/mika/core/agent/TaskStages;", "<init>", "(Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/tool/ToolDispatcher;Ljava/lang/String;ILkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;Lcom/wangzan101/mika/core/run/record/RunSink;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/safety/verify/Verifier;Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;Lcom/wangzan101/mika/core/action/ApprovalSettings;Ljava/lang/Long;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/agent/SpeedFlags;Lkotlin/jvm/functions/Function0;Lcom/wangzan101/mika/core/agent/ModelRouter;Lcom/wangzan101/mika/core/model/ChatModel;Lcom/wangzan101/mika/core/model/decision/DecisionModel;Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;ZLcom/wangzan101/mika/core/learn/memory/MemoryStore;Ljava/time/ZoneId;Lcom/wangzan101/mika/core/agent/RetryPolicy;Lkotlin/jvm/functions/Function2;Lcom/wangzan101/mika/core/run/Interaction;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;ZLcom/wangzan101/mika/core/screen/user/UserScreenSource;ZLcom/wangzan101/mika/core/action/OutwardPacing;Ljava/util/List;Ljava/util/List;Lcom/wangzan101/mika/core/run/trace/RunTrace;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lcom/wangzan101/mika/core/agent/TaskStages;)V", "getModel$core", "()Lcom/wangzan101/mika/core/model/ChatModel;", "getTools$core", "()Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "getBasePrompt$core", "()Ljava/lang/String;", "getMaxSteps$core", "()I", "getGate$core", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getKnowledge$core", "()Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "getScreenMaps$core", "()Lcom/wangzan101/mika/core/screen/map/ScreenMapStore;", "getInstalledApps$core", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getVerifier$core", "()Lcom/wangzan101/mika/core/safety/verify/Verifier;", "getConfirmations$core", "()Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "getApprovals$core", "()Lcom/wangzan101/mika/core/action/ApprovalSettings;", "getSelfPackage$core", "getChannelFacts$core", "getFlags", "()Lcom/wangzan101/mika/core/agent/SpeedFlags;", "getClock$core", "()Lkotlin/jvm/functions/Function0;", "getIntentJudge$core", "getSkills$core", "()Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "getRecommendSkills$core", "()Z", "getMemory$core", "()Lcom/wangzan101/mika/core/learn/memory/MemoryStore;", "getZone$core", "()Ljava/time/ZoneId;", "getBeforeAccept$core", "getInteraction$core", "()Lcom/wangzan101/mika/core/run/Interaction;", "getProfileSnapshot$core", "()Ljava/util/List;", "getAutonomous$core", "getObserved$core", "getDeskNote$core", "getStreamReplies$core", "getUserScreens$core", "()Lcom/wangzan101/mika/core/screen/user/UserScreenSource;", "getReviewFinalAnswer$core", "getOutwardPacing$core", "()Lcom/wangzan101/mika/core/action/OutwardPacing;", "getModelFallbacks$core", "getModelChainProviderIds$core", "getTrace$core", "()Lcom/wangzan101/mika/core/run/trace/RunTrace;", "getPromptTransform$core", "getPersonaLabel$core", "getStages$core", "()Lcom/wangzan101/mika/core/agent/TaskStages;", "events", "Lcom/wangzan101/mika/core/run/RunEventBus;", "getEvents", "()Lcom/wangzan101/mika/core/run/RunEventBus;", "Lcom/wangzan101/mika/core/agent/RecordOrder;", "getSink$core", "()Lcom/wangzan101/mika/core/agent/RecordOrder;", "caller", "Lcom/wangzan101/mika/core/agent/ModelCaller;", "getCaller$core", "()Lcom/wangzan101/mika/core/agent/ModelCaller;", "intentGate", "Lcom/wangzan101/mika/core/agent/IntentGate;", "getIntentGate$core", "()Lcom/wangzan101/mika/core/agent/IntentGate;", "routeMatcher", "getRouteMatcher$core", "()Lcom/wangzan101/mika/core/learn/replay/RouteMatcher;", "ctx", "Lcom/wangzan101/mika/core/agent/ContextBuilder;", "getCtx$core", "()Lcom/wangzan101/mika/core/agent/ContextBuilder;", "setCtx$core", "(Lcom/wangzan101/mika/core/agent/ContextBuilder;)V", "screens", "Lcom/wangzan101/mika/core/agent/UserScreenTurns;", "getScreens$core", "()Lcom/wangzan101/mika/core/agent/UserScreenTurns;", "setScreens$core", "(Lcom/wangzan101/mika/core/agent/UserScreenTurns;)V", "value", "taskText", "getTaskText", "setTaskText$core", "(Ljava/lang/String;)V", "latestWords", "getLatestWords$core", "setLatestWords$core", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "get_state$core", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "usedMemory", "getUsedMemory$core", "setUsedMemory$core", "(Ljava/util/List;)V", "usedMemoryIds", "getUsedMemoryIds", "carriedObserved", "getCarriedObserved", "usedGroups", "", "getUsedGroups", "()Ljava/util/Set;", "utterances", "Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "getUtterances$core", "()Lcom/wangzan101/mika/core/learn/memory/UserUtterances;", "user", "Lcom/wangzan101/mika/core/agent/UserExchange;", "getUser$core", "()Lcom/wangzan101/mika/core/agent/UserExchange;", "askPort", "Lcom/wangzan101/mika/core/tool/AskPort;", "getAskPort$core", "()Lcom/wangzan101/mika/core/tool/AskPort;", "replay", "Lcom/wangzan101/mika/core/agent/RouteReplay;", "getReplay$core", "()Lcom/wangzan101/mika/core/agent/RouteReplay;", "job", "Lkotlinx/coroutines/Job;", "getJob$core", "()Lkotlinx/coroutines/Job;", "setJob$core", "(Lkotlinx/coroutines/Job;)V", "gateState", "getGateState$core", "()Lcom/wangzan101/mika/core/agent/TaskState;", "setGateState$core", "(Lcom/wangzan101/mika/core/agent/TaskState;)V", "cancelRequested", "getCancelRequested$core", "setCancelRequested$core", "(Z)V", "interruptedStep", "getInterruptedStep$core", "setInterruptedStep$core", "(I)V", "earlierGoals", "getEarlierGoals$core", "setEarlierGoals$core", "lastEnd", "getLastEnd$core", "setLastEnd$core", "review", "Lcom/wangzan101/mika/core/agent/AnswerReview;", "getReview$core", "()Lcom/wangzan101/mika/core/agent/AnswerReview;", "media", "", "", "getMedia$core", "()Ljava/util/Map;", "gapsNudged", "getGapsNudged$core", "setGapsNudged$core", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "getProvenance$core", "()Lcom/wangzan101/mika/core/run/RunProvenance;", "setProvenance$core", "(Lcom/wangzan101/mika/core/run/RunProvenance;)V", "activeAsk", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "getActiveAsk", "()Lcom/wangzan101/mika/core/run/Delivery$Ask;", "run", "spec", "Lcom/wangzan101/mika/core/run/RunSpec;", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "(Lcom/wangzan101/mika/core/run/RunSpec;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "task", "priorTurns", "Lcom/wangzan101/mika/core/agent/Turn;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runInternal", "runProvenance", "threadId", "tokenBudget", "runInternal$core", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/run/RunInbox;Lcom/wangzan101/mika/core/run/RunProvenance;Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runLoop", "runLoop$core", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/run/RunInbox;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitGate", "awaitGate$core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteOutcome", "outcome", "Lcom/wangzan101/mika/core/agent/RunOutcome;", "(Lcom/wangzan101/mika/core/agent/RunOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAfterTakeover", "result", "Lcom/wangzan101/mika/core/tool/HandBack;", "(Lcom/wangzan101/mika/core/tool/HandBack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppsAfterTask.KEY_NOTE, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerInput", "text", "cancelInput", "askId", "answerConfirmation", "approved", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Lcom/wangzan101/mika/core/action/ConfirmChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "loop", "raw", "rawPrior", "loop$core", MainScreenWatch.KEY_NOW, "now$core", "detail", "s", "detail$core", "record", "block", "record$core", "emit", "e", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "emit$core", "ended", "Lcom/wangzan101/mika/core/run/record/RunEvent$TaskEnded;", "end", "ended$core", "waitingEvent", "Lcom/wangzan101/mika/core/run/record/RunEvent$State;", "waitingEvent$core", "LoopOpening", "LoopHistory", "ToolOffer", "LoopSession", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentLoop {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFAULT_INPUT_TIMEOUT_MS = 900000;
    public static final int DEFAULT_MAX_STEPS = 60;
    public static final String EACH_LOOP_SOURCE = "each loop";
    public static final String PAYMENT = "payment";
    public static final String STEER_MARKER = "<user_interjection>";
    public static final String UNCONFIRMED_NOTE = "未确认:";
    public static final int UNLIMITED_STEPS = Integer.MAX_VALUE;
    public static final String VERIFYING_NOTE = "正在核实结果";
    private final MutableStateFlow<TaskState> _state;
    private final ApprovalSettings approvals;
    private final AskPort askPort;
    private final boolean autonomous;
    private final String basePrompt;
    private final Function2<String, Continuation<? super BeforeAccept>, Object> beforeAccept;
    private final ModelCaller caller;
    private volatile boolean cancelRequested;
    private final Function1<Continuation<? super ChannelFacts>, Object> channelFacts;
    private final Function0<Long> clock;
    private final ConfirmationGate confirmations;
    private ContextBuilder ctx;
    private final String deskNote;
    private List<String> earlierGoals;
    private final RunEventBus events;
    private final SpeedFlags flags;
    private boolean gapsNudged;
    private final Function2<Function1<? super TaskState, Unit>, Continuation<? super Unit>, Object> gate;
    private volatile TaskState gateState;
    private final Function1<Continuation<? super List<Pair<String, String>>>, Object> installedApps;
    private final IntentGate intentGate;
    private final ChatModel intentJudge;
    private final Interaction interaction;
    private volatile int interruptedStep;
    private volatile Job job;
    private final KnowledgeStore knowledge;
    private volatile TaskState lastEnd;
    private String latestWords;
    private final int maxSteps;
    private final Map<Integer, List<Integer>> media;
    private final MemoryStore memory;
    private final ChatModel model;
    private final List<String> modelChainProviderIds;
    private final List<ChatModel> modelFallbacks;
    private final String observed;
    private final OutwardPacing outwardPacing;
    private final String personaLabel;
    private final List<ProfileEntry> profileSnapshot;
    private final Function2<String, Continuation<? super String>, Object> promptTransform;
    private RunProvenance provenance;
    private final boolean recommendSkills;
    private final RouteReplay replay;
    private final AnswerReview review;
    private final boolean reviewFinalAnswer;
    private final RouteMatcher routeMatcher;
    private final ScreenMapStore screenMaps;
    private UserScreenTurns screens;
    private final String selfPackage;
    private final RecordOrder sink;
    private final GuideCatalog skills;
    private final TaskStages stages;
    private final StateFlow<TaskState> state;
    private final boolean streamReplies;
    private volatile String taskText;
    private final ToolDispatcher tools;
    private final RunTrace trace;
    private volatile List<String> usedMemory;
    private final UserExchange user;
    private final UserScreenSource userScreens;
    private final Verifier verifier;
    private final ZoneId zone;

    /* JADX WARN: Multi-variable type inference failed */
    public AgentLoop(ChatModel chatModel, ToolDispatcher tools, String basePrompt, int i, Function2<? super Function1<? super TaskState, Unit>, ? super Continuation<? super Unit>, ? extends Object> gate, KnowledgeStore knowledgeStore, ScreenMapStore screenMapStore, RunSink sink, Function1<? super Continuation<? super List<Pair<String, String>>>, ? extends Object> installedApps, Verifier verifier, ConfirmationGate confirmationGate, ApprovalSettings approvals, Long l, String str, long j, Function1<? super Continuation<? super ChannelFacts>, ? extends Object> function1, SpeedFlags flags, Function0<Long> clock, ModelRouter modelRouter, ChatModel chatModel2, DecisionModel decisionModel, RouteMatcher routeMatcher, GuideCatalog guideCatalog, boolean z, MemoryStore memoryStore, ZoneId zone, RetryPolicy retry, Function2<? super String, ? super Continuation<? super BeforeAccept>, ? extends Object> beforeAccept, Interaction interaction, List<ProfileEntry> profileSnapshot, boolean z2, String str2, String str3, boolean z3, UserScreenSource userScreenSource, boolean z4, OutwardPacing outwardPacing, List<? extends ChatModel> modelFallbacks, List<String> modelChainProviderIds, RunTrace runTrace, Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2, String str4, TaskStages taskStages) {
        IntentGate intentGate;
        ChatModel model = chatModel;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(basePrompt, "basePrompt");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(installedApps, "installedApps");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(zone, "zone");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(beforeAccept, "beforeAccept");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(profileSnapshot, "profileSnapshot");
        Intrinsics.checkNotNullParameter(outwardPacing, "outwardPacing");
        Intrinsics.checkNotNullParameter(modelFallbacks, "modelFallbacks");
        Intrinsics.checkNotNullParameter(modelChainProviderIds, "modelChainProviderIds");
        this.model = model;
        this.tools = tools;
        this.basePrompt = basePrompt;
        this.maxSteps = i;
        this.gate = gate;
        this.knowledge = knowledgeStore;
        this.screenMaps = screenMapStore;
        this.installedApps = installedApps;
        this.verifier = verifier;
        this.confirmations = confirmationGate;
        this.approvals = approvals;
        this.selfPackage = str;
        this.channelFacts = function1;
        this.flags = flags;
        this.clock = clock;
        this.intentJudge = chatModel2;
        this.skills = guideCatalog;
        this.recommendSkills = z;
        this.memory = memoryStore;
        this.zone = zone;
        this.beforeAccept = beforeAccept;
        this.interaction = interaction;
        this.profileSnapshot = profileSnapshot;
        this.autonomous = z2;
        this.observed = str2;
        this.deskNote = str3;
        this.streamReplies = z3;
        this.userScreens = userScreenSource;
        this.reviewFinalAnswer = z4;
        this.outwardPacing = outwardPacing;
        this.modelFallbacks = modelFallbacks;
        this.modelChainProviderIds = modelChainProviderIds;
        this.trace = runTrace;
        this.promptTransform = function2;
        this.personaLabel = str4;
        this.stages = taskStages;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSteps must be positive".toString());
        }
        tools.setCaptureTargets(flags.getReplay());
        tools.observeMcpCalls(new AnonymousClass6(this));
        RunEventBus runEventBus = new RunEventBus();
        runEventBus.subscribe(sink);
        if (runTrace != null) {
            runEventBus.subscribe(runTrace);
        }
        this.events = runEventBus;
        final RecordOrder recordOrder = new RecordOrder(runEventBus);
        tools.setObserver(new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.sink$lambda$5$lambda$4(this.f$0, recordOrder, (Observation) obj);
            }
        });
        this.sink = recordOrder;
        this.caller = new ModelCaller(chatModel, tools, modelRouter, flags, retry, new AgentLoop$caller$1(this), new AgentLoop$caller$2(this), z2, runTrace, modelFallbacks, modelChainProviderIds);
        ContextBudget contextBudget = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (chatModel2 != null) {
            intentGate = new IntentGate(chatModel2, model == chatModel2 ? null : model, decisionModel, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AgentLoop.intentGate$lambda$8$lambda$7(this.f$0, (String) obj);
                }
            });
        } else {
            intentGate = null;
        }
        this.intentGate = intentGate;
        this.routeMatcher = routeMatcher;
        this.ctx = new ContextBuilder(contextBudget, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        this.latestWords = "";
        MutableStateFlow<TaskState> MutableStateFlow = StateFlowKt.MutableStateFlow(TaskState.Idle.INSTANCE);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        this.usedMemory = CollectionsKt.emptyList();
        this.user = new UserExchange(tools, confirmationGate, l, j, new Function0() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.getUtterances$core();
            }
        }, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.user$lambda$10(this.f$0, (TaskState) obj);
            }
        }, new AgentLoop$user$3(this), new AgentLoop$user$4(this));
        AskPort askPort = new AskPort() { // from class: com.wangzan101.mika.core.agent.AgentLoop$askPort$1
            @Override // com.wangzan101.mika.core.tool.AskPort
            public Object awaitAnswer(String str5, List<String> list, Continuation<? super String> continuation) {
                return this.this$0.getUser().awaitAnswer(str5, list, continuation);
            }
        };
        this.askPort = askPort;
        tools.getCtx().setAsk(askPort);
        this.replay = routeMatcher != null ? new RouteReplay(routeMatcher, tools, new AgentLoop$replay$1$1(this), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentLoop.replay$lambda$12$lambda$11(this.f$0, (TaskState.Running) obj);
            }
        }, new AgentLoop$replay$1$3(this), clock, null, 64, null) : null;
        this.gateState = TaskState.Idle.INSTANCE;
        this.earlierGoals = CollectionsKt.emptyList();
        this.review = new AnswerReview(tools, verifier, new AgentLoop$review$1(this), new AgentLoop$review$2(this));
        this.media = new LinkedHashMap();
        this.provenance = new RunProvenance(null, null, 3, null);
    }

    /* JADX INFO: renamed from: getModel$core, reason: from getter */
    public final ChatModel getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: getTools$core, reason: from getter */
    public final ToolDispatcher getTools() {
        return this.tools;
    }

    /* JADX INFO: renamed from: getBasePrompt$core, reason: from getter */
    public final String getBasePrompt() {
        return this.basePrompt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/agent/TaskState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$1", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Function1<? super TaskState, ? extends Unit>, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Function1<? super TaskState, ? extends Unit> function1, Continuation<? super Unit> continuation) {
            return invoke2((Function1<? super TaskState, Unit>) function1, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Function1<? super TaskState, Unit> function1, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: getMaxSteps$core, reason: from getter */
    public final int getMaxSteps() {
        return this.maxSteps;
    }

    public /* synthetic */ AgentLoop(ChatModel chatModel, ToolDispatcher toolDispatcher, String str, int i, Function2 function2, KnowledgeStore knowledgeStore, ScreenMapStore screenMapStore, RunSink runSink, Function1 function1, Verifier verifier, ConfirmationGate confirmationGate, ApprovalSettings approvalSettings, Long l, String str2, long j, Function1 function3, SpeedFlags speedFlags, Function0 function0, ModelRouter modelRouter, ChatModel chatModel2, DecisionModel decisionModel, RouteMatcher routeMatcher, GuideCatalog guideCatalog, boolean z, MemoryStore memoryStore, ZoneId zoneId, RetryPolicy retryPolicy, Function2 function4, Interaction interaction, List list, boolean z2, String str3, String str4, boolean z3, UserScreenSource userScreenSource, boolean z4, OutwardPacing outwardPacing, List list2, List list3, RunTrace runTrace, Function2 function5, String str5, TaskStages taskStages, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatModel, toolDispatcher, str, (i2 & 8) != 0 ? 60 : i, (i2 & 16) != 0 ? new AnonymousClass1(null) : function2, (i2 & 32) != 0 ? null : knowledgeStore, (i2 & 64) != 0 ? null : screenMapStore, (i2 & 128) != 0 ? RunSink.INSTANCE.getNONE() : runSink, (i2 & 256) != 0 ? new AnonymousClass2(null) : function1, (i2 & 512) != 0 ? null : verifier, (i2 & 1024) != 0 ? new ConfirmationGate() : confirmationGate, (i2 & 2048) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i2 & 4096) != 0 ? null : l, (i2 & 8192) != 0 ? null : str2, (i2 & 16384) != 0 ? 900000L : j, (32768 & i2) != 0 ? null : function3, (65536 & i2) != 0 ? SpeedFlags.INSTANCE.getOFF() : speedFlags, (131072 & i2) != 0 ? AnonymousClass3.INSTANCE : function0, (262144 & i2) != 0 ? null : modelRouter, (524288 & i2) != 0 ? null : chatModel2, (1048576 & i2) != 0 ? null : decisionModel, (2097152 & i2) != 0 ? null : routeMatcher, (4194304 & i2) != 0 ? null : guideCatalog, (8388608 & i2) != 0 ? true : z, (16777216 & i2) != 0 ? null : memoryStore, (33554432 & i2) != 0 ? ZoneId.systemDefault() : zoneId, (67108864 & i2) != 0 ? new RetryPolicy(0, 0L, 0L, 0L, 0L, null, 63, null) : retryPolicy, (134217728 & i2) != 0 ? new AnonymousClass4(null) : function4, (268435456 & i2) != 0 ? LocalInteraction.INSTANCE : interaction, (536870912 & i2) != 0 ? CollectionsKt.emptyList() : list, (1073741824 & i2) != 0 ? false : z2, (i2 & Integer.MIN_VALUE) != 0 ? null : str3, (i3 & 1) != 0 ? null : str4, (i3 & 2) != 0 ? false : z3, (i3 & 4) != 0 ? null : userScreenSource, (i3 & 8) != 0 ? true : z4, (i3 & 16) != 0 ? OutwardPacing.INSTANCE.getOff() : outwardPacing, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 128) != 0 ? null : runTrace, (i3 & 256) != 0 ? null : function5, (i3 & 512) != 0 ? null : str5, (i3 & 1024) != 0 ? null : taskStages);
    }

    public final Function2<Function1<? super TaskState, Unit>, Continuation<? super Unit>, Object> getGate$core() {
        return this.gate;
    }

    /* JADX INFO: renamed from: getKnowledge$core, reason: from getter */
    public final KnowledgeStore getKnowledge() {
        return this.knowledge;
    }

    /* JADX INFO: renamed from: getScreenMaps$core, reason: from getter */
    public final ScreenMapStore getScreenMaps() {
        return this.screenMaps;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$2", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends Pair<? extends String, ? extends String>>> continuation) {
            return invoke2((Continuation<? super List<Pair<String, String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super List<Pair<String, String>>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return CollectionsKt.emptyList();
        }
    }

    public final Function1<Continuation<? super List<Pair<String, String>>>, Object> getInstalledApps$core() {
        return this.installedApps;
    }

    /* JADX INFO: renamed from: getVerifier$core, reason: from getter */
    public final Verifier getVerifier() {
        return this.verifier;
    }

    /* JADX INFO: renamed from: getConfirmations$core, reason: from getter */
    public final ConfirmationGate getConfirmations() {
        return this.confirmations;
    }

    /* JADX INFO: renamed from: getApprovals$core, reason: from getter */
    public final ApprovalSettings getApprovals() {
        return this.approvals;
    }

    /* JADX INFO: renamed from: getSelfPackage$core, reason: from getter */
    public final String getSelfPackage() {
        return this.selfPackage;
    }

    public final Function1<Continuation<? super ChannelFacts>, Object> getChannelFacts$core() {
        return this.channelFacts;
    }

    public final SpeedFlags getFlags() {
        return this.flags;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$3, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public final Function0<Long> getClock$core() {
        return this.clock;
    }

    /* JADX INFO: renamed from: getIntentJudge$core, reason: from getter */
    public final ChatModel getIntentJudge() {
        return this.intentJudge;
    }

    /* JADX INFO: renamed from: getSkills$core, reason: from getter */
    public final GuideCatalog getSkills() {
        return this.skills;
    }

    /* JADX INFO: renamed from: getRecommendSkills$core, reason: from getter */
    public final boolean getRecommendSkills() {
        return this.recommendSkills;
    }

    /* JADX INFO: renamed from: getMemory$core, reason: from getter */
    public final MemoryStore getMemory() {
        return this.memory;
    }

    /* JADX INFO: renamed from: getZone$core, reason: from getter */
    public final ZoneId getZone() {
        return this.zone;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$4, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/agent/BeforeAccept$Accept;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$4", f = "AgentLoop.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<String, Continuation<? super BeforeAccept.Accept>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, Continuation<? super BeforeAccept.Accept> continuation) {
            return ((AnonymousClass4) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BeforeAccept.Accept.INSTANCE;
        }
    }

    public final Function2<String, Continuation<? super BeforeAccept>, Object> getBeforeAccept$core() {
        return this.beforeAccept;
    }

    /* JADX INFO: renamed from: getInteraction$core, reason: from getter */
    public final Interaction getInteraction() {
        return this.interaction;
    }

    public final List<ProfileEntry> getProfileSnapshot$core() {
        return this.profileSnapshot;
    }

    /* JADX INFO: renamed from: getAutonomous$core, reason: from getter */
    public final boolean getAutonomous() {
        return this.autonomous;
    }

    /* JADX INFO: renamed from: getObserved$core, reason: from getter */
    public final String getObserved() {
        return this.observed;
    }

    /* JADX INFO: renamed from: getDeskNote$core, reason: from getter */
    public final String getDeskNote() {
        return this.deskNote;
    }

    /* JADX INFO: renamed from: getStreamReplies$core, reason: from getter */
    public final boolean getStreamReplies() {
        return this.streamReplies;
    }

    /* JADX INFO: renamed from: getUserScreens$core, reason: from getter */
    public final UserScreenSource getUserScreens() {
        return this.userScreens;
    }

    /* JADX INFO: renamed from: getReviewFinalAnswer$core, reason: from getter */
    public final boolean getReviewFinalAnswer() {
        return this.reviewFinalAnswer;
    }

    /* JADX INFO: renamed from: getOutwardPacing$core, reason: from getter */
    public final OutwardPacing getOutwardPacing() {
        return this.outwardPacing;
    }

    public final List<ChatModel> getModelFallbacks$core() {
        return this.modelFallbacks;
    }

    public final List<String> getModelChainProviderIds$core() {
        return this.modelChainProviderIds;
    }

    /* JADX INFO: renamed from: getTrace$core, reason: from getter */
    public final RunTrace getTrace() {
        return this.trace;
    }

    public final Function2<String, Continuation<? super String>, Object> getPromptTransform$core() {
        return this.promptTransform;
    }

    /* JADX INFO: renamed from: getPersonaLabel$core, reason: from getter */
    public final String getPersonaLabel() {
        return this.personaLabel;
    }

    /* JADX INFO: renamed from: getStages$core, reason: from getter */
    public final TaskStages getStages() {
        return this.stages;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$6, reason: invalid class name */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<String, Function0<? extends Unit>> {
        AnonymousClass6(Object obj) {
            super(1, obj, AgentLoopBatchKt.class, "showMcpCall", "showMcpCall(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/lang/String;)Lkotlin/jvm/functions/Function0;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Function0<Unit> invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return AgentLoopBatchKt.showMcpCall((AgentLoop) this.receiver, p0);
        }
    }

    public final RunEventBus getEvents() {
        return this.events;
    }

    /* JADX INFO: renamed from: getSink$core, reason: from getter */
    public final RecordOrder getSink() {
        return this.sink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sink$lambda$5$lambda$4(AgentLoop agentLoop, RecordOrder recordOrder, Observation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            recordOrder.observed(RunEvent.Observed.INSTANCE.of(it));
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getCaller$core, reason: from getter */
    public final ModelCaller getCaller() {
        return this.caller;
    }

    /* JADX INFO: renamed from: getIntentGate$core, reason: from getter */
    public final IntentGate getIntentGate() {
        return this.intentGate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit intentGate$lambda$8$lambda$7(AgentLoop agentLoop, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        agentLoop.emit$core(new RunEvent.State(agentLoop.now$core(), "jev_intent", detail));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getRouteMatcher$core, reason: from getter */
    public final RouteMatcher getRouteMatcher() {
        return this.routeMatcher;
    }

    /* JADX INFO: renamed from: getCtx$core, reason: from getter */
    public final ContextBuilder getCtx() {
        return this.ctx;
    }

    public final void setCtx$core(ContextBuilder contextBuilder) {
        Intrinsics.checkNotNullParameter(contextBuilder, "<set-?>");
        this.ctx = contextBuilder;
    }

    /* JADX INFO: renamed from: getScreens$core, reason: from getter */
    public final UserScreenTurns getScreens() {
        return this.screens;
    }

    public final void setScreens$core(UserScreenTurns userScreenTurns) {
        this.screens = userScreenTurns;
    }

    public final String getTaskText() {
        return this.taskText;
    }

    public final void setTaskText$core(String str) {
        this.taskText = str;
    }

    /* JADX INFO: renamed from: getLatestWords$core, reason: from getter */
    public final String getLatestWords() {
        return this.latestWords;
    }

    public final void setLatestWords$core(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.latestWords = str;
    }

    public final MutableStateFlow<TaskState> get_state$core() {
        return this._state;
    }

    public final StateFlow<TaskState> getState() {
        return this.state;
    }

    public final List<String> getUsedMemory$core() {
        return this.usedMemory;
    }

    public final void setUsedMemory$core(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.usedMemory = list;
    }

    public final List<String> getUsedMemoryIds() {
        return this.usedMemory;
    }

    public final boolean getCarriedObserved() {
        return this.observed != null;
    }

    public final Set<String> getUsedGroups() {
        return this.tools.getUsed();
    }

    public final UserUtterances getUtterances$core() {
        return this.tools.getUtterances();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit user$lambda$10(AgentLoop agentLoop, TaskState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        agentLoop._state.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getUser$core, reason: from getter */
    public final UserExchange getUser() {
        return this.user;
    }

    /* JADX INFO: renamed from: getAskPort$core, reason: from getter */
    public final AskPort getAskPort() {
        return this.askPort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit replay$lambda$12$lambda$11(AgentLoop agentLoop, TaskState.Running r) {
        Intrinsics.checkNotNullParameter(r, "r");
        agentLoop.gateState = r;
        agentLoop._state.setValue(r);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getReplay$core, reason: from getter */
    public final RouteReplay getReplay() {
        return this.replay;
    }

    /* JADX INFO: renamed from: getJob$core, reason: from getter */
    public final Job getJob() {
        return this.job;
    }

    public final void setJob$core(Job job) {
        this.job = job;
    }

    /* JADX INFO: renamed from: getGateState$core, reason: from getter */
    public final TaskState getGateState() {
        return this.gateState;
    }

    public final void setGateState$core(TaskState taskState) {
        Intrinsics.checkNotNullParameter(taskState, "<set-?>");
        this.gateState = taskState;
    }

    /* JADX INFO: renamed from: getCancelRequested$core, reason: from getter */
    public final boolean getCancelRequested() {
        return this.cancelRequested;
    }

    public final void setCancelRequested$core(boolean z) {
        this.cancelRequested = z;
    }

    /* JADX INFO: renamed from: getInterruptedStep$core, reason: from getter */
    public final int getInterruptedStep() {
        return this.interruptedStep;
    }

    public final void setInterruptedStep$core(int i) {
        this.interruptedStep = i;
    }

    public final List<String> getEarlierGoals$core() {
        return this.earlierGoals;
    }

    public final void setEarlierGoals$core(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.earlierGoals = list;
    }

    /* JADX INFO: renamed from: getLastEnd$core, reason: from getter */
    public final TaskState getLastEnd() {
        return this.lastEnd;
    }

    public final void setLastEnd$core(TaskState taskState) {
        this.lastEnd = taskState;
    }

    /* JADX INFO: renamed from: getReview$core, reason: from getter */
    public final AnswerReview getReview() {
        return this.review;
    }

    public final Map<Integer, List<Integer>> getMedia$core() {
        return this.media;
    }

    /* JADX INFO: renamed from: getGapsNudged$core, reason: from getter */
    public final boolean getGapsNudged() {
        return this.gapsNudged;
    }

    public final void setGapsNudged$core(boolean z) {
        this.gapsNudged = z;
    }

    /* JADX INFO: renamed from: getProvenance$core, reason: from getter */
    public final RunProvenance getProvenance() {
        return this.provenance;
    }

    public final void setProvenance$core(RunProvenance runProvenance) {
        Intrinsics.checkNotNullParameter(runProvenance, "<set-?>");
        this.provenance = runProvenance;
    }

    public final Delivery.Ask getActiveAsk() {
        return this.user.getActiveAsk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object run$start(AgentLoop agentLoop, RunSpec runSpec, RunInbox runInbox, Continuation<? super TaskState> continuation) {
        return agentLoop.runInternal$core(runSpec.getGoal(), runSpec.getPriorTurns(), runInbox, runSpec.getProvenance(), runSpec.getThreadId(), runSpec.getTokenBudget(), continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AgentLoop$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/agent/TaskState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AgentLoop$run$2", f = "AgentLoop.kt", i = {}, l = {275}, m = "invokeSuspend", n = {}, s = {})
    static final class C12362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TaskState>, Object> {
        final /* synthetic */ RunInbox $inbox;
        final /* synthetic */ RunSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12362(RunSpec runSpec, RunInbox runInbox, Continuation<? super C12362> continuation) {
            super(2, continuation);
            this.$spec = runSpec;
            this.$inbox = runInbox;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AgentLoop.this.new C12362(this.$spec, this.$inbox, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TaskState> continuation) {
            return ((C12362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = AgentLoop.run$start(AgentLoop.this, this.$spec, this.$inbox, this);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final Object run(RunSpec runSpec, RunInbox runInbox, Continuation<? super TaskState> continuation) {
        if (runSpec.getTokenBudget() == null || continuation.get$context().get(RunUsageTally.INSTANCE) != null) {
            return run$start(this, runSpec, runInbox, continuation);
        }
        return BuildersKt.withContext(new RunUsageTally(runSpec.getTokenBudget(), null, 2, 0 == true ? 1 : 0), new C12362(runSpec, runInbox, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object run$default(AgentLoop agentLoop, String str, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        return agentLoop.run(str, (List<Turn>) list, (Continuation<? super TaskState>) continuation);
    }

    public final Object run(String str, List<Turn> list, Continuation<? super TaskState> continuation) {
        return runInternal$core$default(this, str, list, null, new RunProvenance(null, null, 3, null), "local", null, continuation, 32, null);
    }

    public static /* synthetic */ Object runInternal$core$default(AgentLoop agentLoop, String str, List list, RunInbox runInbox, RunProvenance runProvenance, String str2, Long l, Continuation continuation, int i, Object obj) {
        return agentLoop.runInternal$core(str, list, runInbox, runProvenance, str2, (i & 32) != 0 ? null : l, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:68:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Object runInternal$core(String str, List<Turn> list, RunInbox runInbox, RunProvenance runProvenance, String str2, Long l, Continuation<? super TaskState> continuation) throws Throwable {
        AgentLoop$runInternal$1 agentLoop$runInternal$1;
        String str3;
        String strName;
        RunInbox runInbox2 = runInbox;
        if (continuation instanceof AgentLoop$runInternal$1) {
            agentLoop$runInternal$1 = (AgentLoop$runInternal$1) continuation;
            if ((agentLoop$runInternal$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$runInternal$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$runInternal$1 = new AgentLoop$runInternal$1(this, continuation);
            }
        } else {
            agentLoop$runInternal$1 = new AgentLoop$runInternal$1(this, continuation);
        }
        Object objRunLoop$core = agentLoop$runInternal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = agentLoop$runInternal$1.label;
        TaskState taskState = null;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objRunLoop$core);
                    this.cancelRequested = false;
                    this.provenance = runProvenance;
                    this.user.begin(str2, runProvenance, this.interaction);
                    if (runInbox2 != null) {
                        runInbox2.bind$core(new RunInbox.Handler() { // from class: com.wangzan101.mika.core.agent.AgentLoop$runInternal$2
                            @Override // com.wangzan101.mika.core.run.RunInbox.Handler
                            public Object answer(String str4, String str5, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(this.this$0.getUser().answerInput(str4, str5));
                            }

                            @Override // com.wangzan101.mika.core.run.RunInbox.Handler
                            public Object confirm(ConfirmChoice confirmChoice, String str4, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(this.this$0.getUser().answerConfirmation(confirmChoice, str4));
                            }

                            @Override // com.wangzan101.mika.core.run.RunInbox.Handler
                            public Object handBack(HandBack handBack, String str4, Continuation<? super Boolean> continuation2) {
                                return Boxing.boxBoolean(this.this$0.getUser().resumeAfterTakeover(handBack, str4));
                            }

                            @Override // com.wangzan101.mika.core.run.RunInbox.Handler
                            public void cancel() {
                                this.this$0.cancel();
                            }
                        });
                    }
                    this.caller.reset(this.basePrompt);
                    this.caller.setPromptTransform(this.promptTransform);
                    ConfirmationGate confirmationGate = this.confirmations;
                    if (confirmationGate != null) {
                        confirmationGate.reset();
                    }
                    UserUtterances utterances$core = getUtterances$core();
                    if (utterances$core != null) {
                        utterances$core.clear();
                    }
                    long jNow$core = now$core();
                    String strText = Redactor.INSTANCE.text(str);
                    String name = this.model.getModel();
                    RunOrigin origin = runProvenance.getOrigin();
                    if (origin == RunOrigin.Ui) {
                        origin = null;
                    }
                    if (origin == null || (strName = origin.name()) == null) {
                        str3 = null;
                    } else {
                        String lowerCase = strName.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        str3 = lowerCase;
                    }
                    Integer numBoxInt = Boxing.boxInt(this.maxSteps);
                    emit$core(new RunEvent.TaskStarted(jNow$core, strText, name, str3, numBoxInt.intValue() != Integer.MAX_VALUE ? numBoxInt : null, l));
                    String str4 = this.personaLabel;
                    if (str4 != null) {
                        emit$core(new RunEvent.State(now$core(), "persona", str4));
                    }
                    RouteReplay routeReplay = this.replay;
                    if (routeReplay != null) {
                        routeReplay.reset();
                    }
                    this.lastEnd = null;
                    agentLoop$runInternal$1.L$0 = runInbox2;
                    agentLoop$runInternal$1.label = 1;
                    objRunLoop$core = runLoop$core(str, list, runInbox2, agentLoop$runInternal$1);
                    if (objRunLoop$core == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    runInbox2 = (RunInbox) agentLoop$runInternal$1.L$0;
                    ResultKt.throwOnFailure(objRunLoop$core);
                }
                TaskState taskState2 = (TaskState) objRunLoop$core;
                try {
                    this.lastEnd = taskState2;
                    emit$core(ended$core(taskState2));
                    if (runInbox2 != null) {
                        runInbox2.close$core();
                    }
                    return taskState2;
                } catch (CancellationException e) {
                    e = e;
                    taskState = taskState2;
                    TaskState taskState3 = TaskState.Cancelled.INSTANCE;
                    try {
                        throw e;
                    } catch (Throwable th) {
                        th = th;
                        taskState = taskState3;
                        emit$core(ended$core(taskState));
                        if (runInbox2 != null) {
                            runInbox2.close$core();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    taskState = taskState2;
                    emit$core(ended$core(taskState));
                    if (runInbox2 != null) {
                        runInbox2.close$core();
                    }
                    throw th;
                }
            } catch (CancellationException e2) {
                e = e2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object runLoop$core(String str, List<Turn> list, RunInbox runInbox, Continuation<? super TaskState> continuation) {
        AgentLoop$runLoop$1 agentLoop$runLoop$1;
        TaskState.Cancelled cancelled;
        ConfirmationGate confirmationGate;
        if (continuation instanceof AgentLoop$runLoop$1) {
            agentLoop$runLoop$1 = (AgentLoop$runLoop$1) continuation;
            if ((agentLoop$runLoop$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$runLoop$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$runLoop$1 = new AgentLoop$runLoop$1(this, continuation);
            }
        } else {
            agentLoop$runLoop$1 = new AgentLoop$runLoop$1(this, continuation);
        }
        Object objCoroutineScope = agentLoop$runLoop$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = agentLoop$runLoop$1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objCoroutineScope);
                    AgentLoop$runLoop$end$1 agentLoop$runLoop$end$1 = new AgentLoop$runLoop$end$1(runInbox, this, str, list, null);
                    agentLoop$runLoop$1.label = 1;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(agentLoop$runLoop$end$1, agentLoop$runLoop$1);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objCoroutineScope);
                }
                cancelled = (TaskState) objCoroutineScope;
                this.job = null;
                this.user.clear();
                confirmationGate = this.confirmations;
                if (confirmationGate != null) {
                    confirmationGate.reset();
                }
            } catch (CancellationException e) {
                if (!this.cancelRequested) {
                    throw e;
                }
                cancelled = TaskState.Cancelled.INSTANCE;
                this.job = null;
                this.user.clear();
                confirmationGate = this.confirmations;
                if (confirmationGate != null) {
                }
            }
            this._state.setValue(cancelled);
            return cancelled;
        } catch (Throwable th) {
            this.job = null;
            this.user.clear();
            ConfirmationGate confirmationGate2 = this.confirmations;
            if (confirmationGate2 != null) {
                confirmationGate2.reset();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, kotlin.Unit] */
    public final Object awaitGate$core(Continuation<? super Unit> continuation) {
        AgentLoop$awaitGate$1 agentLoop$awaitGate$1;
        if (continuation instanceof AgentLoop$awaitGate$1) {
            agentLoop$awaitGate$1 = (AgentLoop$awaitGate$1) continuation;
            if ((agentLoop$awaitGate$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$awaitGate$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$awaitGate$1 = new AgentLoop$awaitGate$1(this, continuation);
            }
        } else {
            agentLoop$awaitGate$1 = new AgentLoop$awaitGate$1(this, continuation);
        }
        Object obj = agentLoop$awaitGate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = agentLoop$awaitGate$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<Function1<? super TaskState, Unit>, Continuation<? super Unit>, Object> function2 = this.gate;
                Function1<? super TaskState, Unit> function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AgentLoop.awaitGate$lambda$16(this.f$0, (TaskState) obj2);
                    }
                };
                agentLoop$awaitGate$1.label = 1;
                if (function2.invoke(function1, agentLoop$awaitGate$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this._state.setValue(this.gateState);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this._state.setValue(this.gateState);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit awaitGate$lambda$16(AgentLoop agentLoop, TaskState taskState) {
        agentLoop._state.setValue(taskState == null ? agentLoop.gateState : taskState);
        if (taskState != null) {
            agentLoop.emit$core(agentLoop.waitingEvent$core(taskState));
        }
        return Unit.INSTANCE;
    }

    public final Object noteOutcome(RunOutcome runOutcome, Continuation<? super Unit> continuation) {
        TaskState taskState = this.lastEnd;
        if (taskState == null) {
            return Unit.INSTANCE;
        }
        RouteReplay routeReplay = this.replay;
        if (routeReplay == null) {
            return Unit.INSTANCE;
        }
        Object objNoteResult = routeReplay.noteResult(taskState, runOutcome, continuation);
        return objNoteResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNoteResult : Unit.INSTANCE;
    }

    public final Object resumeAfterTakeover(HandBack handBack, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.resumeAfterTakeover$default(this.user, handBack, null, 2, null));
    }

    public final Object resumeAfterTakeover(String str, Continuation<? super Boolean> continuation) {
        return resumeAfterTakeover(new HandBack(HandBackOutcome.complete, Intrinsics.areEqual(str, INSTANCE.getUSER_FINISHED_NOTE()), null, null, null, null, null, 124, null), continuation);
    }

    public final Object answerInput(String str, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.answerInput$default(this.user, str, null, 2, null));
    }

    public final boolean cancelInput(String askId) {
        Intrinsics.checkNotNullParameter(askId, "askId");
        return this.user.cancelInput(askId);
    }

    public final Object answerConfirmation(boolean z, Continuation<? super Boolean> continuation) {
        return answerConfirmation(z ? ConfirmChoice.Once : ConfirmChoice.Deny, continuation);
    }

    public final Object answerConfirmation(ConfirmChoice confirmChoice, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(UserExchange.answerConfirmation$default(this.user, confirmChoice, null, 2, null));
    }

    public final void cancel() {
        this.cancelRequested = true;
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000f¨\u0006#"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop$LoopOpening;", "", "task", "", "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "screen", "Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;", "context", "Lcom/wangzan101/mika/core/model/Message;", "memoryMessage", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;Lcom/wangzan101/mika/core/model/Message;Ljava/lang/String;)V", "getTask", "()Ljava/lang/String;", "getPriorTurns", "()Ljava/util/List;", "getScreen", "()Lcom/wangzan101/mika/core/agent/UserScreenTurns$Rendered;", "getContext", "()Lcom/wangzan101/mika/core/model/Message;", "getMemoryMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoopOpening {
        private final Message context;
        private final String memoryMessage;
        private final List<Turn> priorTurns;
        private final UserScreenTurns.Rendered screen;
        private final String task;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoopOpening copy$default(LoopOpening loopOpening, String str, List list, UserScreenTurns.Rendered rendered, Message message, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = loopOpening.task;
            }
            if ((i & 2) != 0) {
                list = loopOpening.priorTurns;
            }
            List list2 = list;
            if ((i & 4) != 0) {
                rendered = loopOpening.screen;
            }
            UserScreenTurns.Rendered rendered2 = rendered;
            if ((i & 8) != 0) {
                message = loopOpening.context;
            }
            Message message2 = message;
            if ((i & 16) != 0) {
                str2 = loopOpening.memoryMessage;
            }
            return loopOpening.copy(str, list2, rendered2, message2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTask() {
            return this.task;
        }

        public final List<Turn> component2() {
            return this.priorTurns;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UserScreenTurns.Rendered getScreen() {
            return this.screen;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Message getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMemoryMessage() {
            return this.memoryMessage;
        }

        public final LoopOpening copy(String task, List<Turn> priorTurns, UserScreenTurns.Rendered screen, Message context, String memoryMessage) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(priorTurns, "priorTurns");
            return new LoopOpening(task, priorTurns, screen, context, memoryMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoopOpening)) {
                return false;
            }
            LoopOpening loopOpening = (LoopOpening) other;
            return Intrinsics.areEqual(this.task, loopOpening.task) && Intrinsics.areEqual(this.priorTurns, loopOpening.priorTurns) && Intrinsics.areEqual(this.screen, loopOpening.screen) && Intrinsics.areEqual(this.context, loopOpening.context) && Intrinsics.areEqual(this.memoryMessage, loopOpening.memoryMessage);
        }

        public int hashCode() {
            int iHashCode = ((this.task.hashCode() * 31) + this.priorTurns.hashCode()) * 31;
            UserScreenTurns.Rendered rendered = this.screen;
            int iHashCode2 = (iHashCode + (rendered == null ? 0 : rendered.hashCode())) * 31;
            Message message = this.context;
            int iHashCode3 = (iHashCode2 + (message == null ? 0 : message.hashCode())) * 31;
            String str = this.memoryMessage;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "LoopOpening(task=" + this.task + ", priorTurns=" + this.priorTurns + ", screen=" + this.screen + ", context=" + this.context + ", memoryMessage=" + this.memoryMessage + ")";
        }

        public LoopOpening(String task, List<Turn> priorTurns, UserScreenTurns.Rendered rendered, Message message, String str) {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(priorTurns, "priorTurns");
            this.task = task;
            this.priorTurns = priorTurns;
            this.screen = rendered;
            this.context = message;
            this.memoryMessage = str;
        }

        public final String getTask() {
            return this.task;
        }

        public final List<Turn> getPriorTurns() {
            return this.priorTurns;
        }

        public final UserScreenTurns.Rendered getScreen() {
            return this.screen;
        }

        public final Message getContext() {
            return this.context;
        }

        public final String getMemoryMessage() {
            return this.memoryMessage;
        }
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J/\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop$LoopHistory;", "", "messages", "", "Lcom/wangzan101/mika/core/model/Message;", "labels", "", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getMessages", "()Ljava/util/List;", "getLabels", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LoopHistory {
        private final Map<String, String> labels;
        private final List<Message> messages;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LoopHistory copy$default(LoopHistory loopHistory, List list, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                list = loopHistory.messages;
            }
            if ((i & 2) != 0) {
                map = loopHistory.labels;
            }
            return loopHistory.copy(list, map);
        }

        public final List<Message> component1() {
            return this.messages;
        }

        public final Map<String, String> component2() {
            return this.labels;
        }

        public final LoopHistory copy(List<Message> messages, Map<String, String> labels) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(labels, "labels");
            return new LoopHistory(messages, labels);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoopHistory)) {
                return false;
            }
            LoopHistory loopHistory = (LoopHistory) other;
            return Intrinsics.areEqual(this.messages, loopHistory.messages) && Intrinsics.areEqual(this.labels, loopHistory.labels);
        }

        public int hashCode() {
            return (this.messages.hashCode() * 31) + this.labels.hashCode();
        }

        public String toString() {
            return "LoopHistory(messages=" + this.messages + ", labels=" + this.labels + ")";
        }

        public LoopHistory(List<Message> messages, Map<String, String> labels) {
            Intrinsics.checkNotNullParameter(messages, "messages");
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.messages = messages;
            this.labels = labels;
        }

        public final Map<String, String> getLabels() {
            return this.labels;
        }

        public final List<Message> getMessages() {
            return this.messages;
        }
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0002J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop$ToolOffer;", "", "<init>", "(Lcom/wangzan101/mika/core/agent/AgentLoop;)V", "openGroups", "", "", "extra", "", "Lcom/wangzan101/mika/core/model/ToolSpec;", "value", "current", "getCurrent", "()Ljava/util/List;", "setCurrent$core", "(Ljava/util/List;)V", "keep", "", "spec", "recordPromptVersion", "refresh", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ToolOffer {
        private List<ToolSpec> current;
        private final List<ToolSpec> extra;
        private Set<String> openGroups;

        public ToolOffer() {
            this.openGroups = AgentLoop.this.getTools().getExpanded();
            this.extra = CollectionsKt.listOfNotNull(AgentLoop.this.getFlags().getBatchSteps() ? BatchRunner.INSTANCE.spec(AgentLoop.this.getTools().batchable()) : null);
            this.current = CollectionsKt.emptyList();
        }

        public final List<ToolSpec> getCurrent() {
            return this.current;
        }

        public final void setCurrent$core(List<ToolSpec> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.current = list;
        }

        private final boolean keep(ToolSpec spec) {
            Verb verb = AgentLoop.this.getTools().verb(spec.getName());
            return ((AgentLoop.this.getConfirmations() == null && verb == Verb.RequestConfirmation) || (AgentLoop.this.getMemory() == null && CollectionsKt.contains(AgentLoopKt.MEMORY_VERBS, verb))) ? false : true;
        }

        public final List<String> recordPromptVersion() {
            List<ToolSpec> listOfferedNow = AgentLoop.this.getTools().offeredNow(this.extra, true);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listOfferedNow) {
                if (keep((ToolSpec) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            AgentLoop.this.emit$core(new RunEvent.PromptVersion(AgentLoop.this.now$core(), PromptVersion.INSTANCE.of(SystemPrompt.INSTANCE.assemble(AgentLoop.this.getBasePrompt(), AgentLoop.this.getTools().promptSections(arrayList2, true)), arrayList2)));
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((ToolSpec) it.next()).getName());
            }
            return arrayList4;
        }

        public final void refresh() {
            List listOfferedNow$default = ToolDispatcher.offeredNow$default(AgentLoop.this.getTools(), this.extra, false, 2, null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listOfferedNow$default) {
                if (keep((ToolSpec) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (Intrinsics.areEqual(arrayList2, this.current)) {
                return;
            }
            this.current = arrayList2;
            AgentLoop.this.getCaller().setSystemPrompt(SystemPrompt.INSTANCE.assemble(AgentLoop.this.getBasePrompt(), ToolDispatcher.promptSections$default(AgentLoop.this.getTools(), this.current, false, 2, null)));
            Set setMinus = SetsKt.minus((Set) AgentLoop.this.getTools().getExpanded(), (Iterable) this.openGroups);
            AgentLoop agentLoop = AgentLoop.this;
            Iterator it = setMinus.iterator();
            while (it.hasNext()) {
                agentLoop.emit$core(new RunEvent.State(agentLoop.now$core(), "tools_opened", (String) it.next()));
            }
            this.openGroups = AgentLoop.this.getTools().getExpanded();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object loop$core(String str, List<Turn> list, RunInbox runInbox, Continuation<? super TaskState> continuation) {
        AgentLoop$loop$1 agentLoop$loop$1;
        RunInbox runInbox2;
        Object objPrepareOpening;
        LoopOpening loopOpening;
        Object obj;
        RunInbox runInbox3;
        ToolOffer toolOffer;
        List<String> list2;
        OperationGuards operationGuards;
        ActionRecorder actionRecorder;
        ActionExecutor actionExecutor;
        if (continuation instanceof AgentLoop$loop$1) {
            agentLoop$loop$1 = (AgentLoop$loop$1) continuation;
            if ((agentLoop$loop$1.label & Integer.MIN_VALUE) != 0) {
                agentLoop$loop$1.label -= Integer.MIN_VALUE;
            } else {
                agentLoop$loop$1 = new AgentLoop$loop$1(this, continuation);
            }
        } else {
            agentLoop$loop$1 = new AgentLoop$loop$1(this, continuation);
        }
        AgentLoop$loop$1 agentLoop$loop$2 = agentLoop$loop$1;
        Object objRun = agentLoop$loop$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = agentLoop$loop$2.label;
        if (i != 0) {
            if (i == 1) {
                RunInbox runInbox4 = (RunInbox) agentLoop$loop$2.L$0;
                ResultKt.throwOnFailure(objRun);
                objPrepareOpening = objRun;
                runInbox2 = runInbox4;
            } else if (i == 2) {
                ActionExecutor actionExecutor2 = (ActionExecutor) agentLoop$loop$2.L$6;
                ActionRecorder actionRecorder2 = (ActionRecorder) agentLoop$loop$2.L$5;
                OperationGuards operationGuards2 = (OperationGuards) agentLoop$loop$2.L$4;
                List<String> list3 = (List) agentLoop$loop$2.L$3;
                ToolOffer toolOffer2 = (ToolOffer) agentLoop$loop$2.L$2;
                LoopOpening loopOpening2 = (LoopOpening) agentLoop$loop$2.L$1;
                RunInbox runInbox5 = (RunInbox) agentLoop$loop$2.L$0;
                ResultKt.throwOnFailure(objRun);
                runInbox3 = runInbox5;
                obj = coroutine_suspended;
                actionExecutor = actionExecutor2;
                loopOpening = loopOpening2;
                actionRecorder = actionRecorder2;
                toolOffer = toolOffer2;
                operationGuards = operationGuards2;
                list2 = list3;
                LoopHistory loopHistory = (LoopHistory) objRun;
                LoopSession loopSession = new LoopSession(this, loopOpening, toolOffer, list2, operationGuards, actionRecorder, actionExecutor, loopHistory.component1(), loopHistory.component2(), runInbox3);
                agentLoop$loop$2.L$0 = null;
                agentLoop$loop$2.L$1 = null;
                agentLoop$loop$2.L$2 = null;
                agentLoop$loop$2.L$3 = null;
                agentLoop$loop$2.L$4 = null;
                agentLoop$loop$2.L$5 = null;
                agentLoop$loop$2.L$6 = null;
                agentLoop$loop$2.label = 3;
                objRun = loopSession.run(agentLoop$loop$2);
                if (objRun == obj) {
                    return obj;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objRun);
            }
            return objRun;
        }
        ResultKt.throwOnFailure(objRun);
        runInbox2 = runInbox;
        agentLoop$loop$2.L$0 = runInbox2;
        agentLoop$loop$2.label = 1;
        objPrepareOpening = AgentLoopPrepKt.prepareOpening(this, str, list, agentLoop$loop$2);
        if (objPrepareOpening == coroutine_suspended) {
            return coroutine_suspended;
        }
        loopOpening = (LoopOpening) objPrepareOpening;
        String task = loopOpening.getTask();
        ToolDispatcher toolDispatcher = this.tools;
        Turn turn = (Turn) CollectionsKt.lastOrNull((List) loopOpening.getPriorTurns());
        List<String> groups = turn != null ? turn.getGroups() : null;
        if (groups == null) {
            groups = CollectionsKt.emptyList();
        }
        Iterator<T> it = toolDispatcher.preload(task, groups).iterator();
        while (it.hasNext()) {
            emit$core(new RunEvent.State(now$core(), "tools_preloaded", (String) it.next()));
        }
        ToolOffer toolOffer3 = new ToolOffer();
        List<String> listRecordPromptVersion = toolOffer3.recordPromptVersion();
        toolOffer3.refresh();
        OperationGuards operationGuards3 = new OperationGuards(Boxing.boxInt(this.maxSteps));
        ActionRecorder actionRecorder3 = new ActionRecorder(this.sink, this.clock, new Function2() { // from class: com.wangzan101.mika.core.agent.AgentLoop$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return AgentLoop.loop$lambda$18(this.f$0, ((Integer) obj2).intValue(), (byte[]) obj3);
            }
        });
        ToolDispatcher toolDispatcher2 = this.tools;
        ConfirmationGate confirmationGate = this.confirmations;
        AgentLoop$loop$executor$1 agentLoop$loop$executor$1 = new AgentLoop$loop$executor$1(this);
        OffScreenGuard offScreenGuard = this.tools.offScreenGuard();
        ApprovalSettings approvalSettings = this.approvals;
        RunProvenance runProvenance = this.provenance;
        String str2 = this.selfPackage;
        boolean z = this.autonomous;
        OutwardPacing outwardPacing = this.outwardPacing;
        TaskStages taskStages = this.stages;
        ActionExecutor actionExecutor3 = new ActionExecutor(toolDispatcher2, operationGuards3, confirmationGate, agentLoop$loop$executor$1, actionRecorder3, offScreenGuard, approvalSettings, runProvenance, str2, z, outwardPacing, taskStages != null ? new AgentLoop$loop$executor$2$1(taskStages) : null);
        this.media.clear();
        this.gapsNudged = false;
        this.interruptedStep = 0;
        this.ctx = new ContextBuilder(null, this.zone, 1, 0 == true ? 1 : 0);
        agentLoop$loop$2.L$0 = runInbox2;
        agentLoop$loop$2.L$1 = loopOpening;
        agentLoop$loop$2.L$2 = toolOffer3;
        agentLoop$loop$2.L$3 = listRecordPromptVersion;
        agentLoop$loop$2.L$4 = operationGuards3;
        agentLoop$loop$2.L$5 = actionRecorder3;
        agentLoop$loop$2.L$6 = actionExecutor3;
        agentLoop$loop$2.label = 2;
        Object objPrepareHistory = AgentLoopPrepKt.prepareHistory(this, loopOpening, agentLoop$loop$2);
        obj = coroutine_suspended;
        if (objPrepareHistory == obj) {
            return obj;
        }
        runInbox3 = runInbox2;
        objRun = objPrepareHistory;
        toolOffer = toolOffer3;
        list2 = listRecordPromptVersion;
        operationGuards = operationGuards3;
        actionRecorder = actionRecorder3;
        actionExecutor = actionExecutor3;
        LoopHistory loopHistory2 = (LoopHistory) objRun;
        LoopSession loopSession2 = new LoopSession(this, loopOpening, toolOffer, list2, operationGuards, actionRecorder, actionExecutor, loopHistory2.component1(), loopHistory2.component2(), runInbox3);
        agentLoop$loop$2.L$0 = null;
        agentLoop$loop$2.L$1 = null;
        agentLoop$loop$2.L$2 = null;
        agentLoop$loop$2.L$3 = null;
        agentLoop$loop$2.L$4 = null;
        agentLoop$loop$2.L$5 = null;
        agentLoop$loop$2.L$6 = null;
        agentLoop$loop$2.label = 3;
        objRun = loopSession2.run(agentLoop$loop$2);
        if (objRun == obj) {
            return obj;
        }
        return objRun;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loop$lambda$18(AgentLoop agentLoop, int i, byte[] png) {
        Intrinsics.checkNotNullParameter(png, "png");
        agentLoop.sink.media(i, png);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005R\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010&\u001a\u00020'H\u0002J\"\u00100\u001a\u0004\u0018\u00010\t2\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\b2\b\u00103\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010A\u001a\u0004\u0018\u00010?H\u0082@¢\u0006\u0002\u0010BJ\u0018\u0010C\u001a\u00020\u001c2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u001eH\u0002J\u000e\u0010G\u001a\u00020HH\u0086@¢\u0006\u0002\u0010BJ\u000e\u0010I\u001a\u00020JH\u0082@¢\u0006\u0002\u0010BJ\u0018\u0010K\u001a\u0004\u0018\u00010H2\u0006\u0010F\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010LJF\u0010M\u001a\u0004\u0018\u00010H2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020R2\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020J0TH\u0082@¢\u0006\u0002\u0010UJR\u0010V\u001a\u0004\u0018\u00010H2\u0006\u0010F\u001a\u00020\u001e2\u0006\u0010N\u001a\u00020O2\u0006\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\t2\b\u0010Z\u001a\u0004\u0018\u00010\t2\u0014\u0010S\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020J0TH\u0082@¢\u0006\u0002\u0010[R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00060\u0005R\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010:\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010;R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop$LoopSession;", "", "opening", "Lcom/wangzan101/mika/core/agent/AgentLoop$LoopOpening;", "offer", "Lcom/wangzan101/mika/core/agent/AgentLoop$ToolOffer;", "Lcom/wangzan101/mika/core/agent/AgentLoop;", "allToolNames", "", "", "guards", "Lcom/wangzan101/mika/core/safety/guard/OperationGuards;", "recorder", "Lcom/wangzan101/mika/core/action/ActionRecorder;", "executor", "Lcom/wangzan101/mika/core/action/ActionExecutor;", "history", "", "Lcom/wangzan101/mika/core/model/Message;", "labels", "", "inbox", "Lcom/wangzan101/mika/core/run/RunInbox;", "<init>", "(Lcom/wangzan101/mika/core/agent/AgentLoop;Lcom/wangzan101/mika/core/agent/AgentLoop$LoopOpening;Lcom/wangzan101/mika/core/agent/AgentLoop$ToolOffer;Ljava/util/List;Lcom/wangzan101/mika/core/safety/guard/OperationGuards;Lcom/wangzan101/mika/core/action/ActionRecorder;Lcom/wangzan101/mika/core/action/ActionExecutor;Ljava/util/List;Ljava/util/Map;Lcom/wangzan101/mika/core/run/RunInbox;)V", "task", AppsAfterTask.KEY_NOTE, "emptyNudged", "", "progressOnlyTurns", "", "acted", "paymentHandedOver", "answered", "followUpNudged", "resultReadNudged", "languageNudged", "leakNudged", "facts", "Lcom/wangzan101/mika/core/agent/ReviewFacts;", "visitedSites", "", "place", "Lcom/wangzan101/mika/core/screen/observation/Place;", "stuck", "Lcom/wangzan101/mika/core/agent/StuckState;", "lastProgressVersion", "", "stuckAdvice", "verdicts", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "typed", "track", "Lcom/wangzan101/mika/core/agent/StepTrack;", "eachLoop", "Lcom/wangzan101/mika/core/agent/EachLoopDetector;", NotificationCompat.CATEGORY_PROGRESS, "Lcom/wangzan101/mika/core/agent/TaskProgressTracker;", "firstToolStep", "Ljava/lang/Integer;", "newData", "Lcom/wangzan101/mika/core/agent/NewDataTracker;", "intent", "Lcom/wangzan101/mika/core/agent/IntentGate$Intent;", "intentAssessed", "assessIntent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptProgress", "parsed", "Lcom/wangzan101/mika/core/agent/CompletionPlanBlock$Extracted;", "step", "run", "Lcom/wangzan101/mika/core/agent/TaskState;", "replayOpening", "", "runStep", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAnswer", "calls", "Lcom/wangzan101/mika/core/agent/ReplyCalls;", "text", "stopReason", "Lcom/wangzan101/mika/core/model/StopReason;", "recordReply", "Lkotlin/Function1;", "(ILcom/wangzan101/mika/core/agent/ReplyCalls;Ljava/lang/String;Lcom/wangzan101/mika/core/model/StopReason;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleTool", "first", "Lcom/wangzan101/mika/core/model/Part$ToolCall;", HelperHandoff.KEY_REASON, "narration", "(ILcom/wangzan101/mika/core/agent/ReplyCalls;Lcom/wangzan101/mika/core/model/Part$ToolCall;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class LoopSession {
        private boolean acted;
        private final List<String> allToolNames;
        private String answered;
        private final EachLoopDetector eachLoop;
        private boolean emptyNudged;
        private final ActionExecutor executor;
        private Integer firstToolStep;
        private boolean followUpNudged;
        private final OperationGuards guards;
        private final List<Message> history;
        private final RunInbox inbox;
        private IntentGate.Intent intent;
        private boolean intentAssessed;
        private final Map<String, String> labels;
        private boolean languageNudged;
        private long lastProgressVersion;
        private boolean leakNudged;
        private final NewDataTracker newData;
        private String note;
        private final ToolOffer offer;
        private final LoopOpening opening;
        private boolean paymentHandedOver;
        private Place place;
        private final TaskProgressTracker progress;
        private int progressOnlyTurns;
        private final ActionRecorder recorder;
        private boolean resultReadNudged;
        private StuckState stuck;
        private final String task;
        final /* synthetic */ AgentLoop this$0;
        private final StepTrack track;
        private final Set<String> visitedSites;

        public LoopSession(AgentLoop agentLoop, LoopOpening opening, ToolOffer offer, List<String> allToolNames, OperationGuards guards, ActionRecorder recorder, ActionExecutor executor, List<Message> history, Map<String, String> labels, RunInbox runInbox) {
            Intrinsics.checkNotNullParameter(opening, "opening");
            Intrinsics.checkNotNullParameter(offer, "offer");
            Intrinsics.checkNotNullParameter(allToolNames, "allToolNames");
            Intrinsics.checkNotNullParameter(guards, "guards");
            Intrinsics.checkNotNullParameter(recorder, "recorder");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.this$0 = agentLoop;
            this.opening = opening;
            this.offer = offer;
            this.allToolNames = allToolNames;
            this.guards = guards;
            this.recorder = recorder;
            this.executor = executor;
            this.history = history;
            this.labels = labels;
            this.inbox = runInbox;
            this.task = opening.getTask();
            this.note = "";
            this.visitedSites = new LinkedHashSet();
            this.stuck = new StuckState(0, null, 3, null);
            this.lastProgressVersion = guards.getProgressVersion();
            this.track = new StepTrack();
            this.eachLoop = new EachLoopDetector();
            this.progress = new TaskProgressTracker(new AgentLoop$LoopSession$progress$1(agentLoop), new AgentLoop$LoopSession$progress$2(agentLoop));
            this.newData = new NewDataTracker();
        }

        private final ReviewFacts facts() {
            boolean z = this.acted;
            boolean z2 = false;
            boolean z3 = this.paymentHandedOver || this.recorder.getOutwardActs() > 0;
            Integer lastChangeMark = this.recorder.getLastChangeMark();
            if (lastChangeMark != null) {
                if (!this.this$0.getTools().readSince(lastChangeMark.intValue())) {
                    z2 = true;
                }
            }
            return new ReviewFacts(z, z3, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String stuckAdvice(List<GuardVerdict> verdicts, String typed) {
            long progressVersion = this.guards.getProgressVersion();
            StuckAdvice stuckAdvice = StuckAdvice.INSTANCE;
            StuckState stuckState = this.stuck;
            Place place = this.place;
            Pair<StuckState, String> next = stuckAdvice.next(stuckState, new StuckInput(verdicts, typed, place != null ? place.getName() : null, progressVersion != this.lastProgressVersion));
            StuckState stuckStateComponent1 = next.component1();
            String strComponent2 = next.component2();
            this.lastProgressVersion = progressVersion;
            this.stuck = stuckStateComponent1;
            return strComponent2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object assessIntent(Continuation<? super IntentGate.Intent> continuation) {
            AgentLoop$LoopSession$assessIntent$1 agentLoop$LoopSession$assessIntent$1;
            IntentGate.Intent intent;
            IntentGate intentGate;
            String strName;
            if (continuation instanceof AgentLoop$LoopSession$assessIntent$1) {
                agentLoop$LoopSession$assessIntent$1 = (AgentLoop$LoopSession$assessIntent$1) continuation;
                if ((agentLoop$LoopSession$assessIntent$1.label & Integer.MIN_VALUE) != 0) {
                    agentLoop$LoopSession$assessIntent$1.label -= Integer.MIN_VALUE;
                } else {
                    agentLoop$LoopSession$assessIntent$1 = new AgentLoop$LoopSession$assessIntent$1(this, continuation);
                }
            } else {
                agentLoop$LoopSession$assessIntent$1 = new AgentLoop$LoopSession$assessIntent$1(this, continuation);
            }
            Object objAssess = agentLoop$LoopSession$assessIntent$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = agentLoop$LoopSession$assessIntent$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objAssess);
                this.intentAssessed = true;
                intent = null;
                if ((this.opening.getScreen() == null || this.opening.getScreen().getWords().length() != 0) && (intentGate = this.this$0.getIntentGate()) != null) {
                    String str = this.task;
                    List<Turn> priorTurns = this.opening.getPriorTurns();
                    agentLoop$LoopSession$assessIntent$1.label = 1;
                    objAssess = intentGate.assess(str, priorTurns, agentLoop$LoopSession$assessIntent$1);
                    if (objAssess == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                AgentLoop agentLoop = this.this$0;
                long jNow$core = this.this$0.now$core();
                if (intent != null || (strName = intent.name()) == null) {
                    strName = "unavailable";
                }
                agentLoop.emit$core(new RunEvent.State(jNow$core, "intent_gate", strName));
                return intent;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAssess);
            intent = (IntentGate.Intent) objAssess;
            AgentLoop agentLoop2 = this.this$0;
            long jNow$core2 = this.this$0.now$core();
            if (intent != null) {
                strName = "unavailable";
            } else {
                strName = "unavailable";
            }
            agentLoop2.emit$core(new RunEvent.State(jNow$core2, "intent_gate", strName));
            return intent;
        }

        private final boolean acceptProgress(CompletionPlanBlock.Extracted parsed, int step) {
            return this.progress.acceptParsed(parsed, step);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0072 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x0078 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:33:0x007a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0070 -> B:29:0x0073). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object run(kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.agent.TaskState> r25) {
            /*
                Method dump skipped, instruction units count: 203
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.agent.AgentLoop.LoopSession.run(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:50:0x00eb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object replayOpening(Continuation<? super Unit> continuation) {
            AgentLoop$LoopSession$replayOpening$1 agentLoop$LoopSession$replayOpening$1;
            int i;
            LoopSession loopSession;
            List listCandidates$default;
            Place place;
            if (continuation instanceof AgentLoop$LoopSession$replayOpening$1) {
                agentLoop$LoopSession$replayOpening$1 = (AgentLoop$LoopSession$replayOpening$1) continuation;
                if ((agentLoop$LoopSession$replayOpening$1.label & Integer.MIN_VALUE) != 0) {
                    agentLoop$LoopSession$replayOpening$1.label -= Integer.MIN_VALUE;
                } else {
                    agentLoop$LoopSession$replayOpening$1 = new AgentLoop$LoopSession$replayOpening$1(this, continuation);
                }
            } else {
                agentLoop$LoopSession$replayOpening$1 = new AgentLoop$LoopSession$replayOpening$1(this, continuation);
            }
            AgentLoop$LoopSession$replayOpening$1 agentLoop$LoopSession$replayOpening$2 = agentLoop$LoopSession$replayOpening$1;
            Object objAssessIntent = agentLoop$LoopSession$replayOpening$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = agentLoop$LoopSession$replayOpening$2.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAssessIntent);
                if (this.this$0.getFlags().getReplay() && this.this$0.getReplay() != null && !StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) this.task).toString(), "用网页", false, 2, (Object) null)) {
                    if (this.this$0.getProvenance().getOrigin() != RunOrigin.Ui || this.this$0.getIntentGate() == null) {
                        i = 0;
                    } else {
                        RouteMatcher routeMatcher = this.this$0.getRouteMatcher();
                        if ((routeMatcher == null || (listCandidates$default = RouteMatcher.candidates$default(routeMatcher, this.task, 0, 2, null)) == null || !(listCandidates$default.isEmpty() ^ true)) ? false : true) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    }
                    if (i != 0) {
                        agentLoop$LoopSession$replayOpening$2.L$0 = this;
                        agentLoop$LoopSession$replayOpening$2.I$0 = i;
                        agentLoop$LoopSession$replayOpening$2.label = 1;
                        objAssessIntent = assessIntent(agentLoop$LoopSession$replayOpening$2);
                        if (objAssessIntent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loopSession = this;
                    } else if (i != 0 || this.intent == IntentGate.Intent.Read || this.intent == IntentGate.Intent.Act) {
                        RouteReplay replay = this.this$0.getReplay();
                        String str = this.task;
                        List<Message> list = this.history;
                        ActionExecutor actionExecutor = this.executor;
                        ContextBuilder ctx = this.this$0.getCtx();
                        StepTrack stepTrack = this.track;
                        agentLoop$LoopSession$replayOpening$2.L$0 = null;
                        agentLoop$LoopSession$replayOpening$2.label = 2;
                        objAssessIntent = replay.run(str, list, actionExecutor, ctx, stepTrack, agentLoop$LoopSession$replayOpening$2);
                        if (objAssessIntent == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        place = (Place) objAssessIntent;
                        if (place != null) {
                            this.place = place;
                            this.acted = true;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i2 == 1) {
                i = agentLoop$LoopSession$replayOpening$2.I$0;
                loopSession = (LoopSession) agentLoop$LoopSession$replayOpening$2.L$0;
                ResultKt.throwOnFailure(objAssessIntent);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAssessIntent);
            }
            place = (Place) objAssessIntent;
            if (place != null) {
                this.place = place;
                this.acted = true;
            }
            return Unit.INSTANCE;
            loopSession.intent = (IntentGate.Intent) objAssessIntent;
            if (i != 0) {
            }
            RouteReplay replay2 = this.this$0.getReplay();
            String str2 = this.task;
            List<Message> list2 = this.history;
            ActionExecutor actionExecutor2 = this.executor;
            ContextBuilder ctx2 = this.this$0.getCtx();
            StepTrack stepTrack2 = this.track;
            agentLoop$LoopSession$replayOpening$2.L$0 = null;
            agentLoop$LoopSession$replayOpening$2.label = 2;
            objAssessIntent = replay2.run(str2, list2, actionExecutor2, ctx2, stepTrack2, agentLoop$LoopSession$replayOpening$2);
            if (objAssessIntent == coroutine_suspended) {
                return coroutine_suspended;
            }
            place = (Place) objAssessIntent;
            if (place != null) {
                this.place = place;
                this.acted = true;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:105:0x02c4  */
        /* JADX WARN: Code duplicated, block: B:108:0x0309 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:109:0x030a  */
        /* JADX WARN: Code duplicated, block: B:115:0x032f  */
        /* JADX WARN: Code duplicated, block: B:120:0x0355  */
        /* JADX WARN: Code duplicated, block: B:125:0x0398  */
        /* JADX WARN: Code duplicated, block: B:127:0x03a6  */
        /* JADX WARN: Code duplicated, block: B:130:0x0406  */
        /* JADX WARN: Code duplicated, block: B:132:0x040c  */
        /* JADX WARN: Code duplicated, block: B:134:0x0412  */
        /* JADX WARN: Code duplicated, block: B:135:0x0415  */
        /* JADX WARN: Code duplicated, block: B:138:0x0420  */
        /* JADX WARN: Code duplicated, block: B:139:0x0427  */
        /* JADX WARN: Code duplicated, block: B:142:0x042f  */
        /* JADX WARN: Code duplicated, block: B:143:0x0448  */
        /* JADX WARN: Code duplicated, block: B:146:0x0466  */
        /* JADX WARN: Code duplicated, block: B:149:0x046f  */
        /* JADX WARN: Code duplicated, block: B:152:0x048a  */
        /* JADX WARN: Code duplicated, block: B:157:0x0499  */
        /* JADX WARN: Code duplicated, block: B:160:0x04cd  */
        /* JADX WARN: Code duplicated, block: B:162:0x0508 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:163:0x0509 A[PHI: r1
  0x0509: PHI (r1v97 java.lang.Object) = (r1v92 java.lang.Object), (r1v1 java.lang.Object) binds: [B:161:0x0506, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Code duplicated, block: B:164:0x050a  */
        /* JADX WARN: Code duplicated, block: B:166:0x053f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:167:0x0540 A[PHI: r1
  0x0540: PHI (r1v98 java.lang.Object) = (r1v85 java.lang.Object), (r1v1 java.lang.Object) binds: [B:165:0x053d, B:12:0x0033] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Code duplicated, block: B:175:0x035d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:177:0x034f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x011c  */
        /* JADX WARN: Code duplicated, block: B:52:0x012f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:55:0x017b  */
        /* JADX WARN: Code duplicated, block: B:57:0x0188 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x0198  */
        /* JADX WARN: Code duplicated, block: B:62:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:65:0x01cd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:69:0x01d6  */
        /* JADX WARN: Code duplicated, block: B:71:0x01e9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:72:0x01ea A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:73:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:75:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:77:0x0208 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:79:0x020b A[PHI: r2 r3 r4 r5
  0x020b: PHI (r2v15 int) = (r2v13 int), (r2v17 int) binds: [B:74:0x01f5, B:78:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x020b: PHI (r3v23 kotlin.Pair) = (r3v19 kotlin.Pair), (r3v38 kotlin.Pair) binds: [B:74:0x01f5, B:78:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x020b: PHI (r4v16 java.lang.Long) = (r4v11 java.lang.Long), (r4v18 java.lang.Long) binds: [B:74:0x01f5, B:78:0x0209] A[DONT_GENERATE, DONT_INLINE]
  0x020b: PHI (r5v12 kotlin.jvm.internal.Ref$LongRef) = (r5v10 kotlin.jvm.internal.Ref$LongRef), (r5v14 kotlin.jvm.internal.Ref$LongRef) binds: [B:74:0x01f5, B:78:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:81:0x0218  */
        /* JADX WARN: Code duplicated, block: B:82:0x0221  */
        /* JADX WARN: Code duplicated, block: B:85:0x0228  */
        /* JADX WARN: Code duplicated, block: B:87:0x023e  */
        /* JADX WARN: Code duplicated, block: B:89:0x026e  */
        /* JADX WARN: Code duplicated, block: B:94:0x0292  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v38, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v39, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v96, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v21, types: [T, java.lang.Object] */
        public final Object runStep(int i, Continuation<? super TaskState> continuation) {
            AgentLoop$LoopSession$runStep$1 agentLoop$LoopSession$runStep$1;
            int i2;
            AgentLoop agentLoop;
            List<Message> list;
            Place place;
            Map<String, String> map;
            String strPending;
            Notice noticeBeforeStep;
            Ref.LongRef longRef;
            ManualControl manualControl;
            final Ref.LongRef longRef2;
            ManualControl manualControl2;
            Long lBoxLong;
            Object objRoutedOrRedirect;
            Ref.LongRef longRef3;
            Long l;
            Pair pair;
            ManualControl manualControl3;
            AgentLoop agentLoop2;
            List<Message> list2;
            RunInbox runInbox;
            Ref.LongRef longRef4;
            ManualControl manualControl4;
            Long lBoxLong2;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Part.ToolCall toolCallFirstActionCall;
            final int i3;
            Ref.ObjectRef objectRef3;
            Ref.ObjectRef objectRef4;
            Verb verb;
            LoopSession loopSession;
            Ref.ObjectRef objectRef5;
            Ref.ObjectRef objectRef6;
            Ref.LongRef longRef5;
            Object objAskRouted$default;
            Ref.ObjectRef objectRef7;
            Ref.LongRef longRef6;
            Ref.ObjectRef objectRef8;
            ArrayList arrayList;
            Integer stage;
            String text;
            ReplyCalls replyCalls;
            String str;
            String name;
            Part.ToolCall action;
            String name2;
            Part.ToolCall action2;
            String strCallReason;
            long lastRetryWaitMs;
            long jNow$core;
            long j;
            String str2;
            String str3;
            Ref.ObjectRef objectRef9;
            Ref.ObjectRef objectRef10;
            Part.ToolCall action3;
            Part.ToolCall action4;
            int iIntValue;
            TaskStages stages;
            if (continuation instanceof AgentLoop$LoopSession$runStep$1) {
                agentLoop$LoopSession$runStep$1 = (AgentLoop$LoopSession$runStep$1) continuation;
                if ((agentLoop$LoopSession$runStep$1.label & Integer.MIN_VALUE) != 0) {
                    agentLoop$LoopSession$runStep$1.label -= Integer.MIN_VALUE;
                } else {
                    agentLoop$LoopSession$runStep$1 = new AgentLoop$LoopSession$runStep$1(this, continuation);
                }
            } else {
                agentLoop$LoopSession$runStep$1 = new AgentLoop$LoopSession$runStep$1(this, continuation);
            }
            AgentLoop$LoopSession$runStep$1 agentLoop$LoopSession$runStep$2 = agentLoop$LoopSession$runStep$1;
            Object objAssessIntent = agentLoop$LoopSession$runStep$2.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (agentLoop$LoopSession$runStep$2.label) {
                        case 0:
                            ResultKt.throwOnFailure(objAssessIntent);
                            AgentLoop agentLoop3 = this.this$0;
                            List<Message> list3 = this.history;
                            RunInbox runInbox2 = this.inbox;
                            agentLoop$LoopSession$runStep$2.I$0 = i;
                            agentLoop$LoopSession$runStep$2.label = 1;
                            if (AgentLoopPrepKt.appendSteers(agentLoop3, list3, runInbox2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            i2 = i;
                            if (this.this$0.getMaxSteps() != Integer.MAX_VALUE && (noticeBeforeStep = TurnPolicy.INSTANCE.beforeStep(new TurnSnapshot(i2, this.this$0.getMaxSteps()))) != null) {
                                this.history.add(this.this$0.getCtx().notice(noticeBeforeStep.getSource(), noticeBeforeStep.getText()));
                                Unit unit = Unit.INSTANCE;
                            }
                            agentLoop = this.this$0;
                            list = this.history;
                            place = this.place;
                            map = this.labels;
                            TaskProgressTracker taskProgressTracker = this.progress;
                            Integer num = this.firstToolStep;
                            strPending = taskProgressTracker.pending(i2, num == null && num.intValue() == i2 + (-1));
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 2;
                            if (AgentLoopPrepKt.appendRuntimeState(agentLoop, list, place, map, i2, strPending, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.this$0.get_state$core().setValue(new TaskState.Running(i2, this.note, null, this.progress.state(i2), null, null, null, null, 244, null));
                            this.offer.refresh();
                            longRef = new Ref.LongRef();
                            longRef.element = this.this$0.now$core();
                            manualControl = this.this$0.getTools().getManualControl();
                            if (manualControl != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 3;
                                if (manualControl.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                            longRef2 = longRef;
                            manualControl2 = this.this$0.getTools().getManualControl();
                            if (manualControl2 != null) {
                                lBoxLong = Boxing.boxLong(manualControl2.getVersion());
                            } else {
                                lBoxLong = null;
                            }
                            AgentLoop agentLoop4 = this.this$0;
                            RunInbox runInbox3 = this.inbox;
                            List<Message> list4 = this.history;
                            List<ToolSpec> current = this.offer.getCurrent();
                            StepTrack stepTrack = this.track;
                            Function1 function1 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AgentLoop.LoopSession.runStep$lambda$3(longRef2, ((Long) obj).longValue());
                                }
                            };
                            Function1<String, Unit> function1PreviewFor = AgentLoopBatchKt.previewFor(this.this$0, i2);
                            agentLoop$LoopSession$runStep$2.L$0 = longRef2;
                            agentLoop$LoopSession$runStep$2.L$1 = lBoxLong;
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 4;
                            objRoutedOrRedirect = AgentLoopFinishKt.routedOrRedirect(agentLoop4, runInbox3, list4, current, stepTrack, i2, function1, function1PreviewFor, agentLoop$LoopSession$runStep$2);
                            if (objRoutedOrRedirect == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            longRef3 = longRef2;
                            objAssessIntent = objRoutedOrRedirect;
                            l = lBoxLong;
                            pair = (Pair) objAssessIntent;
                            if (pair == null) {
                                agentLoop2 = this.this$0;
                                list2 = this.history;
                                runInbox = this.inbox;
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.label = 5;
                                if (AgentLoopFinishKt.keepInterrupted(agentLoop2, list2, runInbox, i2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return null;
                            }
                            manualControl3 = this.this$0.getTools().getManualControl();
                            if (manualControl3 != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef3;
                                agentLoop$LoopSession$runStep$2.L$1 = l;
                                agentLoop$LoopSession$runStep$2.L$2 = pair;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 6;
                                if (manualControl3.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit3 = Unit.INSTANCE;
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui && this.this$0.getIntentGate() != null && toolCallFirstActionCall != null) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb) && !CollectionsKt.contains(AgentLoopKt.MEMORY_WRITE_VERBS, verb)) {
                                        if (!this.intentAssessed) {
                                            agentLoop$LoopSession$runStep$2.L$0 = longRef4;
                                            agentLoop$LoopSession$runStep$2.L$1 = objectRef;
                                            agentLoop$LoopSession$runStep$2.L$2 = objectRef2;
                                            agentLoop$LoopSession$runStep$2.L$3 = this;
                                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                                            agentLoop$LoopSession$runStep$2.label = 7;
                                            objAssessIntent = assessIntent(agentLoop$LoopSession$runStep$2);
                                            if (objAssessIntent == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            loopSession = this;
                                            loopSession.intent = (IntentGate.Intent) objAssessIntent;
                                            objectRef5 = objectRef2;
                                            objectRef6 = objectRef;
                                            longRef5 = longRef4;
                                            if (this.intent == IntentGate.Intent.Discuss) {
                                                List listPlus = CollectionsKt.plus((Collection<? extends Message>) this.history, this.this$0.getCtx().notice("conversation_intent", "The user is discussing or reviewing this time. Answer this question directly, without reading or operating apps, websites or other outside content."));
                                                ModelCaller caller = this.this$0.getCaller();
                                                List listEmptyList = CollectionsKt.emptyList();
                                                Function1<String, Unit> function1PreviewFor2 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                                                agentLoop$LoopSession$runStep$2.L$0 = longRef5;
                                                agentLoop$LoopSession$runStep$2.L$1 = objectRef6;
                                                agentLoop$LoopSession$runStep$2.L$2 = objectRef5;
                                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                                agentLoop$LoopSession$runStep$2.label = 8;
                                                objAskRouted$default = ModelCaller.askRouted$default(caller, listPlus, listEmptyList, i2, null, function1PreviewFor2, agentLoop$LoopSession$runStep$2, 8, null);
                                                if (objAskRouted$default == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                objectRef7 = objectRef6;
                                                longRef6 = longRef5;
                                                objectRef8 = objectRef5;
                                                objAssessIntent = objAskRouted$default;
                                                Pair pair2 = (Pair) objAssessIntent;
                                                objectRef7.element = pair2.getFirst();
                                                objectRef8.element = pair2.getSecond();
                                                i3 = i2;
                                                objectRef3 = objectRef8;
                                                objectRef4 = objectRef7;
                                                longRef4 = longRef6;
                                            } else {
                                                objectRef3 = objectRef5;
                                                objectRef4 = objectRef6;
                                                longRef4 = longRef5;
                                                i3 = i2;
                                            }
                                        } else {
                                            objectRef5 = objectRef2;
                                            objectRef6 = objectRef;
                                            longRef5 = longRef4;
                                            if (this.intent == IntentGate.Intent.Discuss) {
                                                List listPlus2 = CollectionsKt.plus((Collection<? extends Message>) this.history, this.this$0.getCtx().notice("conversation_intent", "The user is discussing or reviewing this time. Answer this question directly, without reading or operating apps, websites or other outside content."));
                                                ModelCaller caller2 = this.this$0.getCaller();
                                                List listEmptyList2 = CollectionsKt.emptyList();
                                                Function1<String, Unit> function1PreviewFor3 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                                                agentLoop$LoopSession$runStep$2.L$0 = longRef5;
                                                agentLoop$LoopSession$runStep$2.L$1 = objectRef6;
                                                agentLoop$LoopSession$runStep$2.L$2 = objectRef5;
                                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                                agentLoop$LoopSession$runStep$2.label = 8;
                                                objAskRouted$default = ModelCaller.askRouted$default(caller2, listPlus2, listEmptyList2, i2, null, function1PreviewFor3, agentLoop$LoopSession$runStep$2, 8, null);
                                                if (objAskRouted$default == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                                objectRef7 = objectRef6;
                                                longRef6 = longRef5;
                                                objectRef8 = objectRef5;
                                                objAssessIntent = objAskRouted$default;
                                                Pair pair3 = (Pair) objAssessIntent;
                                                objectRef7.element = pair3.getFirst();
                                                objectRef8.element = pair3.getSecond();
                                                i3 = i2;
                                                objectRef3 = objectRef8;
                                                objectRef4 = objectRef7;
                                                longRef4 = longRef6;
                                            } else {
                                                objectRef3 = objectRef5;
                                                objectRef4 = objectRef6;
                                                longRef4 = longRef5;
                                                i3 = i2;
                                            }
                                        }
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                            } else {
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                            }
                            List<Part> parts = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            for (Object obj : parts) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop5 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop5.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit4 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract, i3);
                            text = extractedExtract.getText();
                            List<Part> listCleanReplyParts = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list5 = this.history;
                            Message message = new Message(Role.Assistant, listCleanReplyParts, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list5.add(message);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null || (name = action4.getName()) == null) {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (!replyCalls.getIsEmpty() || str.length() <= 0) {
                                str2 = null;
                            } else {
                                str2 = text;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow = this.this$0.get_state$core();
                            String str4 = this.note;
                            RunProgress.Task taskState = this.progress.state(i3);
                            if (this.this$0.getStreamReplies() || !replyCalls.getIsEmpty() || str.length() <= 0) {
                                str3 = null;
                            } else {
                                str3 = text;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow.setValue(new TaskState.Running(i3, str4, name2, taskState, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason = ((ModelReply) objectRef10.element).getStopReason();
                                int i4 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$8 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i4, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i4, replyCalls, text, stopReason, agentLoop$LoopSession$runStep$8, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i5 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$9 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i5, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i5, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$9, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 1:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            if (this.this$0.getMaxSteps() != Integer.MAX_VALUE) {
                                this.history.add(this.this$0.getCtx().notice(noticeBeforeStep.getSource(), noticeBeforeStep.getText()));
                                Unit unit5 = Unit.INSTANCE;
                            }
                            agentLoop = this.this$0;
                            list = this.history;
                            place = this.place;
                            map = this.labels;
                            TaskProgressTracker taskProgressTracker2 = this.progress;
                            Integer num2 = this.firstToolStep;
                            strPending = taskProgressTracker2.pending(i2, num2 == null && num2.intValue() == i2 + (-1));
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 2;
                            if (AgentLoopPrepKt.appendRuntimeState(agentLoop, list, place, map, i2, strPending, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.this$0.get_state$core().setValue(new TaskState.Running(i2, this.note, null, this.progress.state(i2), null, null, null, null, 244, null));
                            this.offer.refresh();
                            longRef = new Ref.LongRef();
                            longRef.element = this.this$0.now$core();
                            manualControl = this.this$0.getTools().getManualControl();
                            if (manualControl != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 3;
                                if (manualControl.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit6 = Unit.INSTANCE;
                            }
                            longRef2 = longRef;
                            manualControl2 = this.this$0.getTools().getManualControl();
                            if (manualControl2 != null) {
                                lBoxLong = Boxing.boxLong(manualControl2.getVersion());
                            } else {
                                lBoxLong = null;
                            }
                            AgentLoop agentLoop6 = this.this$0;
                            RunInbox runInbox4 = this.inbox;
                            List<Message> list6 = this.history;
                            List<ToolSpec> current2 = this.offer.getCurrent();
                            StepTrack stepTrack2 = this.track;
                            Function1 function2 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$3(longRef2, ((Long) obj2).longValue());
                                }
                            };
                            Function1<String, Unit> function1PreviewFor4 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                            agentLoop$LoopSession$runStep$2.L$0 = longRef2;
                            agentLoop$LoopSession$runStep$2.L$1 = lBoxLong;
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 4;
                            objRoutedOrRedirect = AgentLoopFinishKt.routedOrRedirect(agentLoop6, runInbox4, list6, current2, stepTrack2, i2, function2, function1PreviewFor4, agentLoop$LoopSession$runStep$2);
                            if (objRoutedOrRedirect == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            longRef3 = longRef2;
                            objAssessIntent = objRoutedOrRedirect;
                            l = lBoxLong;
                            pair = (Pair) objAssessIntent;
                            if (pair == null) {
                                agentLoop2 = this.this$0;
                                list2 = this.history;
                                runInbox = this.inbox;
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.label = 5;
                                if (AgentLoopFinishKt.keepInterrupted(agentLoop2, list2, runInbox, i2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return null;
                            }
                            manualControl3 = this.this$0.getTools().getManualControl();
                            if (manualControl3 != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef3;
                                agentLoop$LoopSession$runStep$2.L$1 = l;
                                agentLoop$LoopSession$runStep$2.L$2 = pair;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 6;
                                if (manualControl3.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit7 = Unit.INSTANCE;
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            } else {
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            }
                            List<Part> parts2 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract2 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract2.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop7 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop7.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit8 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract2, i3);
                            text = extractedExtract2.getText();
                            List<Part> listCleanReplyParts2 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list7 = this.history;
                            Message message2 = new Message(Role.Assistant, listCleanReplyParts2, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message2, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list7.add(message2);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow2 = this.this$0.get_state$core();
                            String str5 = this.note;
                            RunProgress.Task taskState2 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow2.setValue(new TaskState.Running(i3, str5, name2, taskState2, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason2 = ((ModelReply) objectRef10.element).getStopReason();
                                int i6 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$10 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i6, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i6, replyCalls, text, stopReason2, agentLoop$LoopSession$runStep$10, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i7 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$11 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i7, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i7, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$11, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 2:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            this.this$0.get_state$core().setValue(new TaskState.Running(i2, this.note, null, this.progress.state(i2), null, null, null, null, 244, null));
                            this.offer.refresh();
                            longRef = new Ref.LongRef();
                            longRef.element = this.this$0.now$core();
                            manualControl = this.this$0.getTools().getManualControl();
                            if (manualControl != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 3;
                                if (manualControl.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit9 = Unit.INSTANCE;
                            }
                            longRef2 = longRef;
                            manualControl2 = this.this$0.getTools().getManualControl();
                            if (manualControl2 != null) {
                                lBoxLong = Boxing.boxLong(manualControl2.getVersion());
                            } else {
                                lBoxLong = null;
                            }
                            AgentLoop agentLoop8 = this.this$0;
                            RunInbox runInbox5 = this.inbox;
                            List<Message> list8 = this.history;
                            List<ToolSpec> current3 = this.offer.getCurrent();
                            StepTrack stepTrack3 = this.track;
                            Function1 function3 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$3(longRef2, ((Long) obj2).longValue());
                                }
                            };
                            Function1<String, Unit> function1PreviewFor5 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                            agentLoop$LoopSession$runStep$2.L$0 = longRef2;
                            agentLoop$LoopSession$runStep$2.L$1 = lBoxLong;
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 4;
                            objRoutedOrRedirect = AgentLoopFinishKt.routedOrRedirect(agentLoop8, runInbox5, list8, current3, stepTrack3, i2, function3, function1PreviewFor5, agentLoop$LoopSession$runStep$2);
                            if (objRoutedOrRedirect == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            longRef3 = longRef2;
                            objAssessIntent = objRoutedOrRedirect;
                            l = lBoxLong;
                            pair = (Pair) objAssessIntent;
                            if (pair == null) {
                                agentLoop2 = this.this$0;
                                list2 = this.history;
                                runInbox = this.inbox;
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.label = 5;
                                if (AgentLoopFinishKt.keepInterrupted(agentLoop2, list2, runInbox, i2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return null;
                            }
                            manualControl3 = this.this$0.getTools().getManualControl();
                            if (manualControl3 != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef3;
                                agentLoop$LoopSession$runStep$2.L$1 = l;
                                agentLoop$LoopSession$runStep$2.L$2 = pair;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 6;
                                if (manualControl3.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit10 = Unit.INSTANCE;
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            } else {
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            }
                            List<Part> parts3 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract3 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract3.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop9 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop9.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit11 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract3, i3);
                            text = extractedExtract3.getText();
                            List<Part> listCleanReplyParts3 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list9 = this.history;
                            Message message3 = new Message(Role.Assistant, listCleanReplyParts3, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message3, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list9.add(message3);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow3 = this.this$0.get_state$core();
                            String str6 = this.note;
                            RunProgress.Task taskState3 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow3.setValue(new TaskState.Running(i3, str6, name2, taskState3, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason3 = ((ModelReply) objectRef10.element).getStopReason();
                                int i8 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$12 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i8, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i8, replyCalls, text, stopReason3, agentLoop$LoopSession$runStep$12, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i9 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$13 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i9, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i9, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$13, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 3:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            longRef = (Ref.LongRef) agentLoop$LoopSession$runStep$2.L$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            Unit unit12 = Unit.INSTANCE;
                            longRef2 = longRef;
                            manualControl2 = this.this$0.getTools().getManualControl();
                            if (manualControl2 != null) {
                                lBoxLong = Boxing.boxLong(manualControl2.getVersion());
                            } else {
                                lBoxLong = null;
                            }
                            AgentLoop agentLoop10 = this.this$0;
                            RunInbox runInbox6 = this.inbox;
                            List<Message> list10 = this.history;
                            List<ToolSpec> current4 = this.offer.getCurrent();
                            StepTrack stepTrack4 = this.track;
                            Function1 function4 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$3(longRef2, ((Long) obj2).longValue());
                                }
                            };
                            Function1<String, Unit> function1PreviewFor6 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                            agentLoop$LoopSession$runStep$2.L$0 = longRef2;
                            agentLoop$LoopSession$runStep$2.L$1 = lBoxLong;
                            agentLoop$LoopSession$runStep$2.I$0 = i2;
                            agentLoop$LoopSession$runStep$2.label = 4;
                            objRoutedOrRedirect = AgentLoopFinishKt.routedOrRedirect(agentLoop10, runInbox6, list10, current4, stepTrack4, i2, function4, function1PreviewFor6, agentLoop$LoopSession$runStep$2);
                            if (objRoutedOrRedirect == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            longRef3 = longRef2;
                            objAssessIntent = objRoutedOrRedirect;
                            l = lBoxLong;
                            pair = (Pair) objAssessIntent;
                            if (pair == null) {
                                agentLoop2 = this.this$0;
                                list2 = this.history;
                                runInbox = this.inbox;
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.label = 5;
                                if (AgentLoopFinishKt.keepInterrupted(agentLoop2, list2, runInbox, i2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return null;
                            }
                            manualControl3 = this.this$0.getTools().getManualControl();
                            if (manualControl3 != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef3;
                                agentLoop$LoopSession$runStep$2.L$1 = l;
                                agentLoop$LoopSession$runStep$2.L$2 = pair;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 6;
                                if (manualControl3.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit13 = Unit.INSTANCE;
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            } else {
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            }
                            List<Part> parts4 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract4 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract4.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop11 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop11.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit14 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract4, i3);
                            text = extractedExtract4.getText();
                            List<Part> listCleanReplyParts4 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list11 = this.history;
                            Message message4 = new Message(Role.Assistant, listCleanReplyParts4, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message4, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list11.add(message4);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow4 = this.this$0.get_state$core();
                            String str7 = this.note;
                            RunProgress.Task taskState4 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow4.setValue(new TaskState.Running(i3, str7, name2, taskState4, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason4 = ((ModelReply) objectRef10.element).getStopReason();
                                int i10 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$14 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i10, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i10, replyCalls, text, stopReason4, agentLoop$LoopSession$runStep$14, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i11 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$15 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i11, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i11, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$15, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 4:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            Long l2 = (Long) agentLoop$LoopSession$runStep$2.L$1;
                            Ref.LongRef longRef7 = (Ref.LongRef) agentLoop$LoopSession$runStep$2.L$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            longRef3 = longRef7;
                            l = l2;
                            pair = (Pair) objAssessIntent;
                            if (pair == null) {
                                agentLoop2 = this.this$0;
                                list2 = this.history;
                                runInbox = this.inbox;
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.label = 5;
                                if (AgentLoopFinishKt.keepInterrupted(agentLoop2, list2, runInbox, i2, agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return null;
                            }
                            manualControl3 = this.this$0.getTools().getManualControl();
                            if (manualControl3 != null) {
                                agentLoop$LoopSession$runStep$2.L$0 = longRef3;
                                agentLoop$LoopSession$runStep$2.L$1 = l;
                                agentLoop$LoopSession$runStep$2.L$2 = pair;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 6;
                                if (manualControl3.awaitAutomatic(agentLoop$LoopSession$runStep$2) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Unit unit15 = Unit.INSTANCE;
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            } else {
                                longRef4 = longRef3;
                                manualControl4 = this.this$0.getTools().getManualControl();
                                if (manualControl4 != null) {
                                    lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                                } else {
                                    lBoxLong2 = null;
                                }
                                if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                    this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                    return null;
                                }
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = pair.component1();
                                objectRef2 = new Ref.ObjectRef();
                                objectRef2.element = pair.component2();
                                toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                                if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                    verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                    if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                    }
                                }
                                i3 = i2;
                                objectRef3 = objectRef2;
                                objectRef4 = objectRef;
                                break;
                            }
                            List<Part> parts5 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract5 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract5.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop12 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop12.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit16 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract5, i3);
                            text = extractedExtract5.getText();
                            List<Part> listCleanReplyParts5 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list12 = this.history;
                            Message message5 = new Message(Role.Assistant, listCleanReplyParts5, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message5, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list12.add(message5);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow5 = this.this$0.get_state$core();
                            String str8 = this.note;
                            RunProgress.Task taskState5 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow5.setValue(new TaskState.Running(i3, str8, name2, taskState5, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason5 = ((ModelReply) objectRef10.element).getStopReason();
                                int i12 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$16 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i12, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i12, replyCalls, text, stopReason5, agentLoop$LoopSession$runStep$16, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i13 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$17 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i13, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i13, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$17, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 5:
                            ResultKt.throwOnFailure(objAssessIntent);
                            return null;
                        case 6:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            pair = (Pair) agentLoop$LoopSession$runStep$2.L$2;
                            l = (Long) agentLoop$LoopSession$runStep$2.L$1;
                            longRef3 = (Ref.LongRef) agentLoop$LoopSession$runStep$2.L$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            Unit unit17 = Unit.INSTANCE;
                            longRef4 = longRef3;
                            manualControl4 = this.this$0.getTools().getManualControl();
                            if (manualControl4 != null) {
                                lBoxLong2 = Boxing.boxLong(manualControl4.getVersion());
                            } else {
                                lBoxLong2 = null;
                            }
                            if (!Intrinsics.areEqual(l, lBoxLong2)) {
                                this.history.add(this.this$0.getCtx().notice("manual_control", "The screen changed. Read the current screen and reconsider the next step; the earlier proposed action was not executed."));
                                return null;
                            }
                            objectRef = new Ref.ObjectRef();
                            objectRef.element = pair.component1();
                            objectRef2 = new Ref.ObjectRef();
                            objectRef2.element = pair.component2();
                            toolCallFirstActionCall = ReplyCallsKt.firstActionCall(((ModelReply) objectRef.element).getParts());
                            if (this.this$0.getProvenance().getOrigin() == RunOrigin.Ui) {
                                verb = this.this$0.getTools().verb(toolCallFirstActionCall.getName());
                                if (CollectionsKt.contains(AgentLoopKt.DISCUSSION_LOOKUP_VERBS, verb)) {
                                }
                                break;
                            }
                            i3 = i2;
                            objectRef3 = objectRef2;
                            objectRef4 = objectRef;
                            List<Part> parts6 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract6 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract6.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop13 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop13.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit18 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract6, i3);
                            text = extractedExtract6.getText();
                            List<Part> listCleanReplyParts6 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list13 = this.history;
                            Message message6 = new Message(Role.Assistant, listCleanReplyParts6, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message6, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list13.add(message6);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow6 = this.this$0.get_state$core();
                            String str9 = this.note;
                            RunProgress.Task taskState6 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow6.setValue(new TaskState.Running(i3, str9, name2, taskState6, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason6 = ((ModelReply) objectRef10.element).getStopReason();
                                int i14 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$18 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i14, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i14, replyCalls, text, stopReason6, agentLoop$LoopSession$runStep$18, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i15 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$19 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i15, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i15, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$19, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 7:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            loopSession = (LoopSession) agentLoop$LoopSession$runStep$2.L$3;
                            objectRef2 = (Ref.ObjectRef) agentLoop$LoopSession$runStep$2.L$2;
                            objectRef = (Ref.ObjectRef) agentLoop$LoopSession$runStep$2.L$1;
                            longRef4 = (Ref.LongRef) agentLoop$LoopSession$runStep$2.L$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            loopSession.intent = (IntentGate.Intent) objAssessIntent;
                            objectRef5 = objectRef2;
                            objectRef6 = objectRef;
                            longRef5 = longRef4;
                            if (this.intent == IntentGate.Intent.Discuss) {
                                List listPlus3 = CollectionsKt.plus((Collection<? extends Message>) this.history, this.this$0.getCtx().notice("conversation_intent", "The user is discussing or reviewing this time. Answer this question directly, without reading or operating apps, websites or other outside content."));
                                ModelCaller caller3 = this.this$0.getCaller();
                                List listEmptyList3 = CollectionsKt.emptyList();
                                Function1<String, Unit> function1PreviewFor7 = AgentLoopBatchKt.previewFor(this.this$0, i2);
                                agentLoop$LoopSession$runStep$2.L$0 = longRef5;
                                agentLoop$LoopSession$runStep$2.L$1 = objectRef6;
                                agentLoop$LoopSession$runStep$2.L$2 = objectRef5;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.I$0 = i2;
                                agentLoop$LoopSession$runStep$2.label = 8;
                                objAskRouted$default = ModelCaller.askRouted$default(caller3, listPlus3, listEmptyList3, i2, null, function1PreviewFor7, agentLoop$LoopSession$runStep$2, 8, null);
                                if (objAskRouted$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                objectRef7 = objectRef6;
                                longRef6 = longRef5;
                                objectRef8 = objectRef5;
                                objAssessIntent = objAskRouted$default;
                                Pair pair4 = (Pair) objAssessIntent;
                                objectRef7.element = pair4.getFirst();
                                objectRef8.element = pair4.getSecond();
                                i3 = i2;
                                objectRef3 = objectRef8;
                                objectRef4 = objectRef7;
                                longRef4 = longRef6;
                            } else {
                                objectRef3 = objectRef5;
                                objectRef4 = objectRef6;
                                longRef4 = longRef5;
                                i3 = i2;
                            }
                            List<Part> parts7 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract7 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract7.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop14 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop14.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit19 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract7, i3);
                            text = extractedExtract7.getText();
                            List<Part> listCleanReplyParts7 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list14 = this.history;
                            Message message7 = new Message(Role.Assistant, listCleanReplyParts7, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message7, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list14.add(message7);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow7 = this.this$0.get_state$core();
                            String str10 = this.note;
                            RunProgress.Task taskState7 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow7.setValue(new TaskState.Running(i3, str10, name2, taskState7, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason7 = ((ModelReply) objectRef10.element).getStopReason();
                                int i16 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$110 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i16, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i16, replyCalls, text, stopReason7, agentLoop$LoopSession$runStep$110, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i17 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$111 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i17, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i17, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$111, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 8:
                            i2 = agentLoop$LoopSession$runStep$2.I$0;
                            objectRef8 = (Ref.ObjectRef) agentLoop$LoopSession$runStep$2.L$2;
                            objectRef7 = (Ref.ObjectRef) agentLoop$LoopSession$runStep$2.L$1;
                            longRef6 = (Ref.LongRef) agentLoop$LoopSession$runStep$2.L$0;
                            ResultKt.throwOnFailure(objAssessIntent);
                            Pair pair5 = (Pair) objAssessIntent;
                            objectRef7.element = pair5.getFirst();
                            objectRef8.element = pair5.getSecond();
                            i3 = i2;
                            objectRef3 = objectRef8;
                            objectRef4 = objectRef7;
                            longRef4 = longRef6;
                            List<Part> parts8 = ((ModelReply) objectRef4.element).getParts();
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (obj instanceof Part.Text) {
                                    arrayList.add(obj);
                                }
                            }
                            CompletionPlanBlock.Extracted extractedExtract8 = CompletionPlanBlock.INSTANCE.extract(StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return AgentLoop.LoopSession.runStep$lambda$5((Part.Text) obj2);
                                }
                            }, 30, null)).toString());
                            stage = extractedExtract8.getStage();
                            if (stage != null) {
                                AgentLoop agentLoop15 = this.this$0;
                                iIntValue = stage.intValue();
                                stages = agentLoop15.getStages();
                                if (stages != null) {
                                    stages.reported$core(iIntValue);
                                    Unit unit110 = Unit.INSTANCE;
                                }
                            }
                            acceptProgress(extractedExtract8, i3);
                            text = extractedExtract8.getText();
                            List<Part> listCleanReplyParts8 = AgentLoopKt.cleanReplyParts(((ModelReply) objectRef4.element).getParts(), text);
                            List<Message> list15 = this.history;
                            Message message8 = new Message(Role.Assistant, listCleanReplyParts8, Author.Mika, false, 8, null);
                            this.this$0.getCaller().noteReply(message8, (ChatModel) objectRef3.element, ((ModelReply) objectRef4.element).getUsage());
                            list15.add(message8);
                            replyCalls = new ReplyCalls(((ModelReply) objectRef4.element).getParts(), new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Boolean.valueOf(AgentLoop.LoopSession.runStep$lambda$8(this.f$0, i3, (CompletionPlanBlock.Extracted) obj2));
                                }
                            });
                            str = text;
                            if (str.length() == 0) {
                                action4 = replyCalls.getAction();
                                if (action4 != null) {
                                    name = this.note;
                                } else {
                                    name = this.note;
                                }
                            } else {
                                name = str;
                            }
                            this.note = name;
                            action = replyCalls.getAction();
                            if (action != null) {
                                name2 = action.getName();
                            } else {
                                name2 = null;
                            }
                            action2 = replyCalls.getAction();
                            if (action2 != null) {
                                strCallReason = this.this$0.getTools().callReason(action2.getName(), CallJsonKt.parseArgs(action2.getArgsJson()));
                            } else {
                                strCallReason = null;
                            }
                            lastRetryWaitMs = this.this$0.getCaller().getLastRetryWaitMs();
                            jNow$core = this.this$0.now$core();
                            j = (jNow$core - longRef4.element) - lastRetryWaitMs;
                            if (replyCalls.getIsEmpty()) {
                                str2 = null;
                            } else {
                                str2 = null;
                            }
                            MutableStateFlow<TaskState> mutableStateFlow8 = this.this$0.get_state$core();
                            String str11 = this.note;
                            RunProgress.Task taskState8 = this.progress.state(i3);
                            if (this.this$0.getStreamReplies()) {
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            objectRef9 = objectRef3;
                            objectRef10 = objectRef4;
                            mutableStateFlow8.setValue(new TaskState.Running(i3, str11, name2, taskState8, strCallReason, str2, str3, null, 128, null));
                            action3 = replyCalls.getAction();
                            if (action3 == null) {
                                StopReason stopReason8 = ((ModelReply) objectRef10.element).getStopReason();
                                int i18 = i3;
                                AgentLoop$LoopSession$runStep$8 agentLoop$LoopSession$runStep$112 = new AgentLoop$LoopSession$runStep$8(this.this$0, text, objectRef10, objectRef9, i18, name2, j, lastRetryWaitMs, jNow$core);
                                agentLoop$LoopSession$runStep$2.L$0 = null;
                                agentLoop$LoopSession$runStep$2.L$1 = null;
                                agentLoop$LoopSession$runStep$2.L$2 = null;
                                agentLoop$LoopSession$runStep$2.L$3 = null;
                                agentLoop$LoopSession$runStep$2.label = 9;
                                objAssessIntent = handleAnswer(i18, replyCalls, text, stopReason8, agentLoop$LoopSession$runStep$112, agentLoop$LoopSession$runStep$2);
                                if (objAssessIntent == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAssessIntent;
                            }
                            int i19 = i3;
                            AgentLoop$LoopSession$runStep$9 agentLoop$LoopSession$runStep$113 = new AgentLoop$LoopSession$runStep$9(this.this$0, text, objectRef10, objectRef9, i19, name2, j, lastRetryWaitMs, jNow$core);
                            agentLoop$LoopSession$runStep$2.L$0 = null;
                            agentLoop$LoopSession$runStep$2.L$1 = null;
                            agentLoop$LoopSession$runStep$2.L$2 = null;
                            agentLoop$LoopSession$runStep$2.L$3 = null;
                            agentLoop$LoopSession$runStep$2.label = 10;
                            objAssessIntent = handleTool(i19, replyCalls, action3, strCallReason, str2, agentLoop$LoopSession$runStep$113, agentLoop$LoopSession$runStep$2);
                            if (objAssessIntent == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAssessIntent;
                        case 9:
                            ResultKt.throwOnFailure(objAssessIntent);
                            return objAssessIntent;
                        case 10:
                            ResultKt.throwOnFailure(objAssessIntent);
                            return objAssessIntent;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    return StopRules.INSTANCE.modelFailed(e2);
                }
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
                return StopRules.INSTANCE.modelFailed(e4);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit runStep$lambda$3(Ref.LongRef longRef, long j) {
            longRef.element = j;
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence runStep$lambda$5(Part.Text it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getText();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean runStep$lambda$8(LoopSession loopSession, int i, CompletionPlanBlock.Extracted it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return loopSession.acceptProgress(it, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void runStep$recordReply(AgentLoop agentLoop, String str, Ref.ObjectRef<ModelReply> objectRef, Ref.ObjectRef<ChatModel> objectRef2, int i, String str2, long j, long j2, long j3, String str3) {
            long jNow$core = agentLoop.now$core();
            String strClip = RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(str));
            Usage usage = objectRef.element.getUsage();
            Integer numValueOf = usage != null ? Integer.valueOf(usage.getInputTokens()) : null;
            Usage usage2 = objectRef.element.getUsage();
            Integer numValueOf2 = usage2 != null ? Integer.valueOf(usage2.getOutputTokens()) : null;
            Usage usage3 = objectRef.element.getUsage();
            agentLoop.emit$core(new RunEvent.ModelReply(jNow$core, i, strClip, str2, str3, numValueOf, numValueOf2, usage3 != null ? Integer.valueOf(usage3.getCachedInputTokens()) : null, j, agentLoop.getCaller().getRecordRoles() ? objectRef2.element.getModel() : null, agentLoop.getCaller().getRecordRoles() ? agentLoop.getCaller().roleOf(objectRef2.element) : null, agentLoop.getCaller().groupOf(objectRef2.element), j2, Long.valueOf(j3)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:67:0x01a9  */
        /* JADX WARN: Code duplicated, block: B:69:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:7:0x001a  */
        /* JADX WARN: Code duplicated, block: B:85:0x023f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:88:0x0244  */
        /* JADX WARN: Code duplicated, block: B:90:0x0248  */
        /* JADX WARN: Code duplicated, block: B:97:0x025f A[RETURN] */
        public final Object handleAnswer(int i, ReplyCalls replyCalls, String str, StopReason stopReason, Function1<? super String, Unit> function1, Continuation<? super TaskState> continuation) {
            AgentLoop$LoopSession$handleAnswer$1 agentLoop$LoopSession$handleAnswer$1;
            String str2;
            StopReason stopReason2;
            int i2;
            BeforeAccept beforeAccept;
            ReviewFacts reviewFactsFacts;
            ReplyLanguage.Mismatch mismatch;
            TaskState taskState;
            RunInbox runInbox;
            if (continuation instanceof AgentLoop$LoopSession$handleAnswer$1) {
                agentLoop$LoopSession$handleAnswer$1 = (AgentLoop$LoopSession$handleAnswer$1) continuation;
                if ((agentLoop$LoopSession$handleAnswer$1.label & Integer.MIN_VALUE) != 0) {
                    agentLoop$LoopSession$handleAnswer$1.label -= Integer.MIN_VALUE;
                } else {
                    agentLoop$LoopSession$handleAnswer$1 = new AgentLoop$LoopSession$handleAnswer$1(this, continuation);
                }
            } else {
                agentLoop$LoopSession$handleAnswer$1 = new AgentLoop$LoopSession$handleAnswer$1(this, continuation);
            }
            Object objKeepFinished = agentLoop$LoopSession$handleAnswer$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = agentLoop$LoopSession$handleAnswer$1.label;
            if (i3 != 0) {
                if (i3 == 1) {
                    int i4 = agentLoop$LoopSession$handleAnswer$1.I$0;
                    StopReason stopReason3 = (StopReason) agentLoop$LoopSession$handleAnswer$1.L$1;
                    str2 = (String) agentLoop$LoopSession$handleAnswer$1.L$0;
                    ResultKt.throwOnFailure(objKeepFinished);
                    i2 = i4;
                    stopReason2 = stopReason3;
                } else {
                    if (i3 == 2) {
                        int i5 = agentLoop$LoopSession$handleAnswer$1.I$0;
                        String str3 = (String) agentLoop$LoopSession$handleAnswer$1.L$0;
                        ResultKt.throwOnFailure(objKeepFinished);
                        i2 = i5;
                        str2 = str3;
                        beforeAccept = (BeforeAccept) objKeepFinished;
                        if (beforeAccept instanceof BeforeAccept.Continue) {
                            this.history.add(this.this$0.getCtx().notice(Feedback.INSTANCE.get("before_accept_source"), ((BeforeAccept.Continue) beforeAccept).getNote()));
                            return null;
                        }
                        reviewFactsFacts = facts();
                        if (this.this$0.getReviewFinalAnswer() && reviewFactsFacts.getUnreadChange() && !this.resultReadNudged) {
                            this.resultReadNudged = true;
                            this.history.add(this.this$0.getCtx().notice("operation_result", "The result of the last action has not been read yet. Look at the current screen first to confirm the actual state, then answer; if it cannot be read, say so plainly."));
                            return null;
                        }
                        if (this.languageNudged && (mismatch = ReplyLanguage.INSTANCE.mismatch(this.this$0.getLatestWords(), str2)) != null) {
                            this.languageNudged = true;
                            Notice noticeLanguage = TurnPolicy.INSTANCE.language(mismatch);
                            this.history.add(this.this$0.getCtx().notice(noticeLanguage.getSource(), noticeLanguage.getText()));
                            return null;
                        }
                        AgentLoop agentLoop = this.this$0;
                        String str4 = this.task;
                        List<Message> list = this.history;
                        agentLoop$LoopSession$handleAnswer$1.L$0 = null;
                        agentLoop$LoopSession$handleAnswer$1.label = 3;
                        objKeepFinished = AgentLoopFinishKt.conclude(agentLoop, str4, str2, i2, reviewFactsFacts, list, agentLoop$LoopSession$handleAnswer$1);
                        if (objKeepFinished == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        taskState = (TaskState) objKeepFinished;
                        if (taskState == null) {
                            return null;
                        }
                        runInbox = this.inbox;
                        if (runInbox != null) {
                        }
                        return taskState;
                    }
                    if (i3 == 3) {
                        ResultKt.throwOnFailure(objKeepFinished);
                        taskState = (TaskState) objKeepFinished;
                        if (taskState == null) {
                            return null;
                        }
                        runInbox = this.inbox;
                        if (runInbox != null || runInbox.closeUnlessSteered$core()) {
                            return taskState;
                        }
                        AgentLoop agentLoop2 = this.this$0;
                        List<Message> list2 = this.history;
                        RunInbox runInbox2 = this.inbox;
                        agentLoop$LoopSession$handleAnswer$1.label = 4;
                        if (AgentLoopFinishKt.keepFinished(agentLoop2, list2, runInbox2, agentLoop$LoopSession$handleAnswer$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i3 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objKeepFinished);
                    }
                }
                return null;
            }
            ResultKt.throwOnFailure(objKeepFinished);
            if (!replyCalls.getIsEmpty()) {
                function1.invoke(null);
                this.history.add(ReplyCalls.results$default(replyCalls, null, 1, null));
                int i6 = this.progressOnlyTurns + 1;
                this.progressOnlyTurns = i6;
                if (i6 >= 3) {
                    return StopRules.INSTANCE.noAnswer();
                }
                return null;
            }
            this.track.after(null, false, false, null, false, null);
            function1.invoke(null);
            AgentLoop agentLoop3 = this.this$0;
            List<Message> list3 = this.history;
            RunInbox runInbox3 = this.inbox;
            str2 = str;
            agentLoop$LoopSession$handleAnswer$1.L$0 = str2;
            stopReason2 = stopReason;
            agentLoop$LoopSession$handleAnswer$1.L$1 = stopReason2;
            i2 = i;
            agentLoop$LoopSession$handleAnswer$1.I$0 = i2;
            agentLoop$LoopSession$handleAnswer$1.label = 1;
            objKeepFinished = AgentLoopFinishKt.keepFinished(agentLoop3, list3, runInbox3, agentLoop$LoopSession$handleAnswer$1);
            if (objKeepFinished == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objKeepFinished).booleanValue()) {
                return null;
            }
            String str5 = str2;
            if (str5.length() == 0 || stopReason2 == StopReason.MaxTokens) {
                Notice noticeAfterEmpty = TurnPolicy.INSTANCE.afterEmpty(this.emptyNudged, str5.length() > 0);
                if (noticeAfterEmpty == null) {
                    return StopRules.INSTANCE.noAnswer();
                }
                this.emptyNudged = true;
                this.history.add(this.this$0.getCtx().notice(noticeAfterEmpty.getSource(), noticeAfterEmpty.getText()));
                return null;
            }
            this.emptyNudged = false;
            String strFind = LeakedToolCall.INSTANCE.find(str2, this.allToolNames);
            if (strFind != null) {
                if (this.leakNudged) {
                    return StopRules.INSTANCE.toolCallAsText();
                }
                this.leakNudged = true;
                this.this$0.emit$core(new RunEvent.State(this.this$0.now$core(), "tool_call_as_text", RunEvent.INSTANCE.clip(strFind)));
                Notice noticeLeakedToolCall = TurnPolicy.INSTANCE.leakedToolCall(strFind);
                this.history.add(this.this$0.getCtx().notice(noticeLeakedToolCall.getSource(), noticeLeakedToolCall.getText()));
                return null;
            }
            String strOwedFollowUp = AgentLoopFinishKt.owedFollowUp(this.this$0, this.answered);
            if (this.followUpNudged) {
                strOwedFollowUp = null;
            }
            if (strOwedFollowUp != null) {
                this.followUpNudged = true;
                Notice noticeFollowUp = TurnPolicy.INSTANCE.followUp(strOwedFollowUp);
                this.history.add(this.this$0.getCtx().notice(noticeFollowUp.getSource(), noticeFollowUp.getText()));
                return null;
            }
            Function2<String, Continuation<? super BeforeAccept>, Object> beforeAccept$core = this.this$0.getBeforeAccept$core();
            agentLoop$LoopSession$handleAnswer$1.L$0 = str2;
            agentLoop$LoopSession$handleAnswer$1.L$1 = null;
            agentLoop$LoopSession$handleAnswer$1.I$0 = i2;
            agentLoop$LoopSession$handleAnswer$1.label = 2;
            objKeepFinished = beforeAccept$core.invoke(str2, agentLoop$LoopSession$handleAnswer$1);
            if (objKeepFinished == coroutine_suspended) {
                return coroutine_suspended;
            }
            beforeAccept = (BeforeAccept) objKeepFinished;
            if (beforeAccept instanceof BeforeAccept.Continue) {
                this.history.add(this.this$0.getCtx().notice(Feedback.INSTANCE.get("before_accept_source"), ((BeforeAccept.Continue) beforeAccept).getNote()));
                return null;
            }
            reviewFactsFacts = facts();
            if (this.this$0.getReviewFinalAnswer()) {
            }
            if (this.languageNudged) {
            }
            AgentLoop agentLoop4 = this.this$0;
            String str6 = this.task;
            List<Message> list4 = this.history;
            agentLoop$LoopSession$handleAnswer$1.L$0 = null;
            agentLoop$LoopSession$handleAnswer$1.label = 3;
            objKeepFinished = AgentLoopFinishKt.conclude(agentLoop4, str6, str2, i2, reviewFactsFacts, list4, agentLoop$LoopSession$handleAnswer$1);
            if (objKeepFinished == coroutine_suspended) {
                return coroutine_suspended;
            }
            taskState = (TaskState) objKeepFinished;
            if (taskState == null) {
                return null;
            }
            runInbox = this.inbox;
            if (runInbox != null) {
            }
            return taskState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:105:0x050a  */
        /* JADX WARN: Code duplicated, block: B:107:0x0511  */
        /* JADX WARN: Code duplicated, block: B:109:0x051f  */
        /* JADX WARN: Code duplicated, block: B:110:0x053a  */
        /* JADX WARN: Code duplicated, block: B:113:0x0542  */
        /* JADX WARN: Code duplicated, block: B:115:0x054c  */
        /* JADX WARN: Code duplicated, block: B:116:0x0550  */
        /* JADX WARN: Code duplicated, block: B:118:0x0553  */
        /* JADX WARN: Code duplicated, block: B:119:0x0558  */
        /* JADX WARN: Code duplicated, block: B:122:0x0561  */
        /* JADX WARN: Code duplicated, block: B:125:0x0572  */
        /* JADX WARN: Code duplicated, block: B:126:0x0576  */
        /* JADX WARN: Code duplicated, block: B:128:0x0579  */
        /* JADX WARN: Code duplicated, block: B:129:0x0587  */
        /* JADX WARN: Code duplicated, block: B:132:0x0597  */
        /* JADX WARN: Code duplicated, block: B:135:0x05b9  */
        /* JADX WARN: Code duplicated, block: B:139:0x05c1  */
        /* JADX WARN: Code duplicated, block: B:142:0x05cd  */
        /* JADX WARN: Code duplicated, block: B:143:0x05d4  */
        /* JADX WARN: Code duplicated, block: B:146:0x05e7  */
        /* JADX WARN: Code duplicated, block: B:147:0x0618  */
        /* JADX WARN: Code duplicated, block: B:150:0x0623 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:155:0x0642  */
        /* JADX WARN: Code duplicated, block: B:161:0x0684  */
        /* JADX WARN: Code duplicated, block: B:164:0x0696  */
        /* JADX WARN: Code duplicated, block: B:165:0x0698  */
        /* JADX WARN: Code duplicated, block: B:176:0x06c7  */
        /* JADX WARN: Code duplicated, block: B:178:0x06d3  */
        /* JADX WARN: Code duplicated, block: B:181:0x070c  */
        /* JADX WARN: Code duplicated, block: B:183:0x0714  */
        /* JADX WARN: Code duplicated, block: B:186:0x0723  */
        /* JADX WARN: Code duplicated, block: B:187:0x0725  */
        /* JADX WARN: Code duplicated, block: B:190:0x0764  */
        /* JADX WARN: Code duplicated, block: B:194:0x0781  */
        /* JADX WARN: Code duplicated, block: B:198:0x0795  */
        /* JADX WARN: Code duplicated, block: B:199:0x07a1  */
        /* JADX WARN: Code duplicated, block: B:205:0x07c5  */
        /* JADX WARN: Code duplicated, block: B:209:0x07dd  */
        /* JADX WARN: Code duplicated, block: B:210:0x07e6  */
        /* JADX WARN: Code duplicated, block: B:218:0x0812  */
        /* JADX WARN: Code duplicated, block: B:220:0x0858 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:221:0x0859 A[PHI: r1
  0x0859: PHI (r1v74 java.lang.Object) = (r1v65 java.lang.Object), (r1v1 java.lang.Object) binds: [B:219:0x0856, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Code duplicated, block: B:222:0x085a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:223:0x085c  */
        /* JADX WARN: Code duplicated, block: B:225:0x08a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:226:0x08a3 A[PHI: r1
  0x08a3: PHI (r1v75 java.lang.Object) = (r1v63 java.lang.Object), (r1v1 java.lang.Object) binds: [B:224:0x08a0, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE], RETURN] */
        /* JADX WARN: Code duplicated, block: B:227:0x08a4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:229:0x08a6  */
        /* JADX WARN: Code duplicated, block: B:235:0x07c1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:236:0x07c0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:237:0x078b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:238:0x0800 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:239:0x07d3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:240:0x07ff A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:242:0x077b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:243:0x077b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:244:0x077b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x0154  */
        /* JADX WARN: Code duplicated, block: B:65:0x0314 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x0315  */
        /* JADX WARN: Code duplicated, block: B:68:0x0321  */
        /* JADX WARN: Code duplicated, block: B:70:0x0354 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x0355  */
        /* JADX WARN: Code duplicated, block: B:73:0x0357 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:77:0x0415 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:78:0x0416  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Code duplicated, block: B:81:0x0422  */
        /* JADX WARN: Code duplicated, block: B:83:0x0425  */
        /* JADX WARN: Code duplicated, block: B:85:0x0429  */
        /* JADX WARN: Code duplicated, block: B:87:0x0433  */
        /* JADX WARN: Code duplicated, block: B:89:0x0456  */
        /* JADX WARN: Code duplicated, block: B:91:0x0464  */
        public final Object handleTool(int i, ReplyCalls replyCalls, Part.ToolCall toolCall, String str, String str2, Function1<? super String, Unit> function1, Continuation<? super TaskState> continuation) {
            AgentLoop$LoopSession$handleTool$1 agentLoop$LoopSession$handleTool$1;
            Part.ToolCall toolCall2;
            Function1<? super String, Unit> function2;
            int i2;
            ReplyCalls replyCalls2;
            String str3;
            String str4;
            String str5;
            int i3;
            ReplyCalls replyCalls3;
            String str6;
            Function1<? super String, Unit> function3;
            Part.ToolCall toolCall3;
            RunTrace trace;
            JsonObject args;
            Verb verb;
            boolean zOffScreen;
            Ref.ObjectRef objectRef;
            AgentLoop$LoopSession$handleTool$1 agentLoop$LoopSession$handleTool$2;
            int i4;
            int i5;
            Object obj;
            JsonObject jsonObject;
            Ref.ObjectRef objectRef2;
            Function1<? super String, Unit> function4;
            Verb verb2;
            Part.ToolCall toolCall4;
            boolean z;
            Object obj2;
            Object objBatch;
            int i6;
            ConfirmationGate confirmations;
            TaskState taskState;
            Object objFinalTurn;
            ActionOutcome actionOutcome;
            ActionOutcome.Ran ran;
            ToolExecution exec;
            boolean zAfter;
            Object obj3;
            JsonPrimitive jsonPrimitive;
            boolean zAreEqual;
            Place place;
            boolean z2;
            Place place2;
            String name;
            int i7;
            byte[] picture;
            Integer shotId;
            GuardVerdict stop;
            TaskState taskStateAfterAction;
            int i8;
            Iterator<KnowledgeLookup> it;
            boolean z3;
            int i9;
            boolean z4;
            AgentLoop agentLoop;
            ArrayList arrayList;
            Iterator it2;
            int i10;
            Integer num;
            RunInbox runInbox;
            Map<Integer, List<Integer>> media$core;
            Integer numBoxInt;
            ArrayList arrayList2;
            Object obj4;
            JsonPrimitive jsonPrimitive2;
            String contentOrNull;
            GuardVerdict stop2;
            ActionOutcome.Refused refused;
            KnowledgeLookup next;
            AgentLoop agentLoop2;
            List<Message> list;
            KnowledgeStore knowledge;
            KnowledgeEntry knowledgeEntryByPackage;
            String pkg;
            KnowledgeLookup.Site site;
            AgentLoop agentLoop3;
            List<Message> list2;
            KnowledgeStore knowledge2;
            KnowledgeEntry knowledgeEntryByDomain;
            final LoopSession loopSession = this;
            if (continuation instanceof AgentLoop$LoopSession$handleTool$1) {
                agentLoop$LoopSession$handleTool$1 = (AgentLoop$LoopSession$handleTool$1) continuation;
                if ((agentLoop$LoopSession$handleTool$1.label & Integer.MIN_VALUE) != 0) {
                    agentLoop$LoopSession$handleTool$1.label -= Integer.MIN_VALUE;
                } else {
                    agentLoop$LoopSession$handleTool$1 = new AgentLoop$LoopSession$handleTool$1(loopSession, continuation);
                }
            } else {
                agentLoop$LoopSession$handleTool$1 = new AgentLoop$LoopSession$handleTool$1(loopSession, continuation);
            }
            Object objRun = agentLoop$LoopSession$handleTool$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (agentLoop$LoopSession$handleTool$1.label) {
                case 0:
                    ResultKt.throwOnFailure(objRun);
                    loopSession.emptyNudged = false;
                    loopSession.leakNudged = false;
                    loopSession.progressOnlyTurns = 0;
                    loopSession.acted = true;
                    if (loopSession.firstToolStep == null) {
                        loopSession.firstToolStep = Boxing.boxInt(i);
                    }
                    loopSession.answered = null;
                    if (loopSession.this$0.getStages() == null || CollectionsKt.contains(SetsKt.setOf((Object[]) new Verb[]{Verb.AskUser, Verb.RequestConfirmation, Verb.HandToUser}), loopSession.this$0.getTools().verb(toolCall.getName()))) {
                        toolCall2 = toolCall;
                        function2 = function1;
                        i2 = i;
                        replyCalls2 = replyCalls;
                        str3 = str;
                        str4 = str2;
                    } else {
                        TaskStages stages = loopSession.this$0.getStages();
                        String latestWords = loopSession.this$0.getLatestWords();
                        ChatModel intentJudge = loopSession.this$0.getIntentJudge();
                        if (intentJudge == null) {
                            intentJudge = loopSession.this$0.getModel();
                        }
                        agentLoop$LoopSession$handleTool$1.L$0 = replyCalls;
                        toolCall2 = toolCall;
                        agentLoop$LoopSession$handleTool$1.L$1 = toolCall2;
                        str5 = str;
                        agentLoop$LoopSession$handleTool$1.L$2 = str5;
                        agentLoop$LoopSession$handleTool$1.L$3 = str2;
                        function2 = function1;
                        agentLoop$LoopSession$handleTool$1.L$4 = function2;
                        agentLoop$LoopSession$handleTool$1.I$0 = i;
                        agentLoop$LoopSession$handleTool$1.label = 1;
                        if (stages.planIfNeeded$core(latestWords, intentJudge, agentLoop$LoopSession$handleTool$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i3 = i;
                        replyCalls3 = replyCalls;
                        str6 = str2;
                        i2 = i3;
                        str4 = str6;
                        str3 = str5;
                        replyCalls2 = replyCalls3;
                    }
                    function3 = function2;
                    toolCall3 = toolCall2;
                    trace = loopSession.this$0.getTrace();
                    if (trace != null) {
                        trace.toolStarted$core(i2, toolCall3.getName(), toolCall3.getId(), loopSession.this$0.now$core());
                        Unit unit = Unit.INSTANCE;
                    }
                    args = CallJsonKt.parseArgs(toolCall3.getArgsJson());
                    if (((!loopSession.this$0.getFlags().getBatchSteps() || !Intrinsics.areEqual(toolCall3.getName(), BatchRunnerKt.DO_STEPS_TOOL)) && !loopSession.this$0.getTools().composite(toolCall3.getName())) || (confirmations = loopSession.this$0.getConfirmations()) == null || !confirmations.getHasGrant()) {
                        if (!loopSession.this$0.getFlags().getBatchSteps() && Intrinsics.areEqual(toolCall3.getName(), BatchRunnerKt.DO_STEPS_TOOL)) {
                            AgentLoop agentLoop4 = loopSession.this$0;
                            List<Message> list3 = loopSession.history;
                            List<ToolSpec> current = loopSession.offer.getCurrent();
                            OperationGuards operationGuards = loopSession.guards;
                            ActionExecutor actionExecutor = loopSession.executor;
                            StepTrack stepTrack = loopSession.track;
                            EachLoopDetector eachLoopDetector = loopSession.eachLoop;
                            String str7 = loopSession.note;
                            String name2 = toolCall3.getName();
                            Function1 function5 = new Function1() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return AgentLoop.LoopSession.handleTool$lambda$18(this.f$0, (Place) obj5);
                                }
                            };
                            Function0 function0 = new Function0() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(AgentLoop.LoopSession.handleTool$lambda$19(this.f$0));
                                }
                            };
                            final AgentLoop agentLoop5 = loopSession.this$0;
                            Function3 function6 = new Function3() { // from class: com.wangzan101.mika.core.agent.AgentLoop$LoopSession$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function3
                                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                                    return AgentLoop.LoopSession.handleTool$lambda$20(agentLoop5, loopSession, (BatchStep) obj5, (ToolExecution) obj6, (List) obj7);
                                }
                            };
                            agentLoop$LoopSession$handleTool$1.L$0 = null;
                            agentLoop$LoopSession$handleTool$1.L$1 = null;
                            agentLoop$LoopSession$handleTool$1.L$2 = null;
                            agentLoop$LoopSession$handleTool$1.L$3 = null;
                            agentLoop$LoopSession$handleTool$1.L$4 = null;
                            agentLoop$LoopSession$handleTool$1.I$0 = i2;
                            agentLoop$LoopSession$handleTool$1.label = 2;
                            int i11 = i2;
                            int i12 = i2;
                            obj2 = coroutine_suspended;
                            objBatch = AgentLoopBatchKt.batch(agentLoop4, toolCall3, replyCalls2, list3, current, operationGuards, actionExecutor, stepTrack, eachLoopDetector, i11, str7, name2, str3, str4, function3, function5, function0, function6, agentLoop$LoopSession$handleTool$1);
                            if (objBatch == obj2) {
                                return obj2;
                            }
                            i6 = i12;
                            taskState = (TaskState) objBatch;
                            if (taskState != null) {
                                return taskState;
                            }
                            if (loopSession.progress.getPlan().getComplete()) {
                                return null;
                            }
                            Map<String, String> map = loopSession.labels;
                            Place place3 = loopSession.place;
                            ActionRecorder actionRecorder = loopSession.recorder;
                            ReviewFacts reviewFactsFacts = facts();
                            RunInbox runInbox2 = loopSession.inbox;
                            TaskProgressTracker taskProgressTracker = loopSession.progress;
                            Closeout closeout = Closeout.Completed;
                            agentLoop$LoopSession$handleTool$1.label = 3;
                            objFinalTurn = AgentLoopFinishKt.finalTurn(loopSession.this$0, loopSession.task, loopSession.history, loopSession.offer.getCurrent(), i6 + 1, map, place3, actionRecorder, reviewFactsFacts, runInbox2, taskProgressTracker, closeout, agentLoop$LoopSession$handleTool$1);
                            if (objFinalTurn == obj2) {
                                return obj2;
                            }
                            return objFinalTurn;
                        }
                        int i13 = i2;
                        ReplyCalls replyCalls4 = replyCalls2;
                        verb = loopSession.this$0.getTools().verb(toolCall3.getName());
                        zOffScreen = loopSession.this$0.getTools().offScreen(toolCall3.getName());
                        TaskState.Running running = new TaskState.Running(i13, loopSession.note, toolCall3.getName(), loopSession.progress.state(i13), str3, str4, null, null, 192, null);
                        loopSession.this$0.setGateState$core(running);
                        objectRef = new Ref.ObjectRef();
                        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        ActionExecutor actionExecutor2 = loopSession.executor;
                        Origin.Model model = new Origin.Model(i13);
                        agentLoop$LoopSession$handleTool$2 = agentLoop$LoopSession$handleTool$1;
                        i4 = 3;
                        AgentLoop$LoopSession$handleTool$action$1 agentLoop$LoopSession$handleTool$action$1 = new AgentLoop$LoopSession$handleTool$action$1(booleanRef, function3, loopSession.this$0, toolCall3, i13, running, this, verb, args, objectRef, replyCalls4);
                        agentLoop$LoopSession$handleTool$2.L$0 = toolCall3;
                        agentLoop$LoopSession$handleTool$2.L$1 = function3;
                        agentLoop$LoopSession$handleTool$2.L$2 = args;
                        agentLoop$LoopSession$handleTool$2.L$3 = verb;
                        agentLoop$LoopSession$handleTool$2.L$4 = objectRef;
                        i5 = i13;
                        agentLoop$LoopSession$handleTool$2.I$0 = i5;
                        agentLoop$LoopSession$handleTool$2.Z$0 = zOffScreen;
                        agentLoop$LoopSession$handleTool$2.label = 4;
                        objRun = actionExecutor2.run(toolCall3, model, agentLoop$LoopSession$handleTool$action$1, agentLoop$LoopSession$handleTool$2);
                        obj = coroutine_suspended;
                        if (objRun == obj) {
                            return obj;
                        }
                        jsonObject = args;
                        objectRef2 = objectRef;
                        function4 = function3;
                        verb2 = verb;
                        toolCall4 = toolCall3;
                        z = zOffScreen;
                        actionOutcome = (ActionOutcome) objRun;
                        if (actionOutcome instanceof ActionOutcome.Cancelled) {
                            return TaskState.Cancelled.INSTANCE;
                        }
                        if (actionOutcome instanceof ActionOutcome.Refused) {
                            stop2 = this.guards.getStop();
                            if (stop2 != null) {
                                function4.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(toolCall4.getName()), toolCall4.getArgsJson(), true));
                                return StopRules.INSTANCE.guard(stop2);
                            }
                            refused = (ActionOutcome.Refused) actionOutcome;
                            if (!AppAccessDenied.INSTANCE.isAppAccessCode(refused.getCode()) || Intrinsics.areEqual(refused.getCode(), ManualControl.CHANGED)) {
                                this.track.after(this.this$0.getTools().verb(toolCall4.getName()), false, false, null, false, null);
                                return null;
                            }
                            if (refused.getHit() == null && !Intrinsics.areEqual(refused.getCode(), Refusals.OWN_APP)) {
                                throw new IllegalStateException(("unexpected refusal " + refused.getCode() + " for " + toolCall4.getName()).toString());
                            }
                            this.track.after(this.this$0.getTools().verb(toolCall4.getName()), false, !refused.getBefore().isEmpty(), null, false, null);
                            return null;
                        }
                        loopSession = this;
                        if (!(actionOutcome instanceof ActionOutcome.Ran)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ran = (ActionOutcome.Ran) actionOutcome;
                        exec = ran.getExec();
                        zAfter = loopSession.newData.after(verb2, exec);
                        if (zAfter) {
                            loopSession.this$0.emit$core(new RunEvent.State(loopSession.this$0.now$core(), "no_new_data", ExifInterface.GPS_MEASUREMENT_3D));
                        }
                        if (verb2 == Verb.HandToUser) {
                            obj4 = jsonObject.get((Object) HelperHandoff.KEY_REASON);
                            if (obj4 instanceof JsonPrimitive) {
                                jsonPrimitive2 = (JsonPrimitive) obj4;
                            } else {
                                jsonPrimitive2 = null;
                            }
                            if (jsonPrimitive2 != null) {
                                contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                            } else {
                                contentOrNull = null;
                            }
                            if (Intrinsics.areEqual(contentOrNull, AgentLoop.PAYMENT)) {
                                loopSession.paymentHandedOver = true;
                            }
                        }
                        obj3 = exec.getContent().get((Object) "ok");
                        if (obj3 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj3;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false));
                        } else {
                            zAreEqual = false;
                        }
                        AgentLoopBatchKt.noteResultEvents(loopSession.this$0, verb2, exec.getContent());
                        place = exec.getPlace();
                        if (place != null) {
                            loopSession.place = place;
                            Unit unit2 = Unit.INSTANCE;
                        }
                        StepTrack stepTrack2 = loopSession.track;
                        Verb verb3 = loopSession.this$0.getTools().verb(toolCall4.getName());
                        boolean z5 = !zAreEqual;
                        if (ran.getVerdicts().isEmpty() || objectRef2.element != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        Boolean changed = exec.getChanged();
                        place2 = exec.getPlace();
                        if (place2 != null) {
                            name = place2.getName();
                        } else {
                            name = null;
                        }
                        stepTrack2.after(verb3, z5, z2, changed, false, name);
                        if (loopSession.eachLoop.feed(verb2, !zAreEqual)) {
                            i7 = 0;
                            loopSession.history.add(loopSession.this$0.getCtx().notice(AgentLoop.EACH_LOOP_SOURCE, Feedback.INSTANCE.format("loop.repeating_items", TuplesKt.to("count", Boxing.boxInt(i4)))));
                            loopSession.track.markRecovery();
                        } else {
                            i7 = 0;
                        }
                        picture = ran.getPicture();
                        shotId = ran.getShotId();
                        if (picture != null && shotId != null) {
                            try {
                                loopSession.this$0.getSink().media(shotId.intValue(), picture);
                                break;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Throwable unused) {
                            }
                            media$core = loopSession.this$0.getMedia$core();
                            numBoxInt = Boxing.boxInt(i5);
                            arrayList2 = media$core.get(numBoxInt);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                media$core.put(numBoxInt, arrayList2);
                            }
                            arrayList2.add(shotId);
                            loopSession.this$0.emit$core(new RunEvent.Media(loopSession.this$0.now$core(), shotId.intValue(), i5, RunEvent.INSTANCE.placeLabel(loopSession.place)));
                        }
                        stop = loopSession.guards.getStop();
                        if (stop == null) {
                            stop = loopSession.executor.getOffScreenStop();
                        }
                        taskStateAfterAction = StopRules.INSTANCE.afterAction(exec.getOutcome(), stop);
                        if (taskStateAfterAction != null) {
                            if (stop == null || !(exec.getOutcome() instanceof Outcome.Failure) || (runInbox = loopSession.inbox) == null || runInbox.closeUnlessSteered$core()) {
                                return taskStateAfterAction;
                            }
                            AgentLoop agentLoop6 = loopSession.this$0;
                            List<Message> list4 = loopSession.history;
                            RunInbox runInbox3 = loopSession.inbox;
                            agentLoop$LoopSession$handleTool$2.L$0 = null;
                            agentLoop$LoopSession$handleTool$2.L$1 = null;
                            agentLoop$LoopSession$handleTool$2.L$2 = null;
                            agentLoop$LoopSession$handleTool$2.L$3 = null;
                            agentLoop$LoopSession$handleTool$2.L$4 = null;
                            agentLoop$LoopSession$handleTool$2.label = 5;
                            if (AgentLoopPrepKt.appendSteers(agentLoop6, list4, runInbox3, agentLoop$LoopSession$handleTool$2) == obj) {
                                return obj;
                            }
                            return null;
                        }
                        if (exec.getImages().isEmpty()) {
                            i8 = i5;
                        } else {
                            List<Message> list5 = loopSession.history;
                            Role role = Role.User;
                            z4 = z;
                            List listListOf = CollectionsKt.listOf(new Part.Text(NoticePolicy.INSTANCE.imageNote(verb2, z4)));
                            List<byte[]> images = exec.getImages();
                            agentLoop = loopSession.this$0;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(images, 10));
                            it2 = images.iterator();
                            i10 = i7;
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                int i14 = i10 + 1;
                                if (i10 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                byte[] bArr = (byte[]) next2;
                                int i15 = i5;
                                ToolDispatcher tools = agentLoop.getTools();
                                Iterator it3 = it2;
                                if (z4) {
                                    num = null;
                                } else {
                                    num = (Integer) CollectionsKt.getOrNull(exec.getImageIds(), i10);
                                }
                                arrayList.add(tools.modelImage(bArr, num));
                                it2 = it3;
                                i10 = i14;
                                i5 = i15;
                            }
                            i8 = i5;
                            list5.add(new Message(role, CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Author.Mika, false, 8, null));
                        }
                        it = NoticePolicy.INSTANCE.knowledgeAfter(verb2, exec.getPlace(), !zAreEqual).iterator();
                        z3 = zAfter;
                        i9 = i8;
                        while (it.hasNext()) {
                            next = it.next();
                            if (next instanceof KnowledgeLookup.App) {
                                agentLoop2 = loopSession.this$0;
                                list = loopSession.history;
                                knowledge = agentLoop2.getKnowledge();
                                if (knowledge != null) {
                                    knowledgeEntryByPackage = knowledge.byPackage(((KnowledgeLookup.App) next).getPkg());
                                } else {
                                    knowledgeEntryByPackage = null;
                                }
                                pkg = ((KnowledgeLookup.App) next).getPkg();
                                agentLoop$LoopSession$handleTool$2.L$0 = it;
                                agentLoop$LoopSession$handleTool$2.L$1 = null;
                                agentLoop$LoopSession$handleTool$2.L$2 = null;
                                agentLoop$LoopSession$handleTool$2.L$3 = null;
                                agentLoop$LoopSession$handleTool$2.L$4 = null;
                                agentLoop$LoopSession$handleTool$2.I$0 = i9;
                                agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                                agentLoop$LoopSession$handleTool$2.label = 6;
                                if (AgentLoopPrepKt.injectKnowledge(agentLoop2, list, knowledgeEntryByPackage, pkg, agentLoop$LoopSession$handleTool$2) == obj) {
                                    return obj;
                                }
                            } else {
                                if (next instanceof KnowledgeLookup.Site) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                site = (KnowledgeLookup.Site) next;
                                if (loopSession.visitedSites.add(site.getHost())) {
                                    agentLoop3 = loopSession.this$0;
                                    list2 = loopSession.history;
                                    knowledge2 = agentLoop3.getKnowledge();
                                    if (knowledge2 != null) {
                                        knowledgeEntryByDomain = knowledge2.byDomain(site.getHost());
                                    } else {
                                        knowledgeEntryByDomain = null;
                                    }
                                    agentLoop$LoopSession$handleTool$2.L$0 = it;
                                    agentLoop$LoopSession$handleTool$2.L$1 = null;
                                    agentLoop$LoopSession$handleTool$2.L$2 = null;
                                    agentLoop$LoopSession$handleTool$2.L$3 = null;
                                    agentLoop$LoopSession$handleTool$2.L$4 = null;
                                    agentLoop$LoopSession$handleTool$2.I$0 = i9;
                                    agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                                    agentLoop$LoopSession$handleTool$2.label = 7;
                                    if (AgentLoopPrepKt.injectKnowledge(agentLoop3, list2, knowledgeEntryByDomain, null, agentLoop$LoopSession$handleTool$2) == obj) {
                                        return obj;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        if (loopSession.progress.getPlan().getComplete()) {
                            AgentLoop agentLoop7 = loopSession.this$0;
                            String str8 = loopSession.task;
                            List<Message> list6 = loopSession.history;
                            List<ToolSpec> current2 = loopSession.offer.getCurrent();
                            int i16 = i9 + 1;
                            Map<String, String> map2 = loopSession.labels;
                            Place place4 = loopSession.place;
                            ActionRecorder actionRecorder2 = loopSession.recorder;
                            ReviewFacts reviewFactsFacts2 = facts();
                            RunInbox runInbox4 = loopSession.inbox;
                            TaskProgressTracker taskProgressTracker2 = loopSession.progress;
                            Closeout closeout2 = Closeout.Completed;
                            agentLoop$LoopSession$handleTool$2.L$0 = null;
                            agentLoop$LoopSession$handleTool$2.L$1 = null;
                            agentLoop$LoopSession$handleTool$2.L$2 = null;
                            agentLoop$LoopSession$handleTool$2.L$3 = null;
                            agentLoop$LoopSession$handleTool$2.L$4 = null;
                            agentLoop$LoopSession$handleTool$2.label = 8;
                            objRun = AgentLoopFinishKt.finalTurn(agentLoop7, str8, list6, current2, i16, map2, place4, actionRecorder2, reviewFactsFacts2, runInbox4, taskProgressTracker2, closeout2, agentLoop$LoopSession$handleTool$2);
                            if (objRun == obj) {
                                return obj;
                            }
                            return objRun;
                        }
                        if (z3) {
                            return null;
                        }
                        AgentLoop agentLoop8 = loopSession.this$0;
                        String str9 = loopSession.task;
                        List<Message> list7 = loopSession.history;
                        List<ToolSpec> current3 = loopSession.offer.getCurrent();
                        int i17 = i9 + 1;
                        Map<String, String> map3 = loopSession.labels;
                        Place place5 = loopSession.place;
                        ActionRecorder actionRecorder3 = loopSession.recorder;
                        ReviewFacts reviewFactsFacts3 = facts();
                        RunInbox runInbox5 = loopSession.inbox;
                        TaskProgressTracker taskProgressTracker3 = loopSession.progress;
                        Closeout closeout3 = Closeout.NoNewData;
                        agentLoop$LoopSession$handleTool$2.L$0 = null;
                        agentLoop$LoopSession$handleTool$2.L$1 = null;
                        agentLoop$LoopSession$handleTool$2.L$2 = null;
                        agentLoop$LoopSession$handleTool$2.L$3 = null;
                        agentLoop$LoopSession$handleTool$2.L$4 = null;
                        agentLoop$LoopSession$handleTool$2.label = 9;
                        objRun = AgentLoopFinishKt.finalTurn(agentLoop8, str9, list7, current3, i17, map3, place5, actionRecorder3, reviewFactsFacts3, runInbox5, taskProgressTracker3, closeout3, agentLoop$LoopSession$handleTool$2);
                        if (objRun == obj) {
                            return obj;
                        }
                        return objRun;
                    }
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", "approved_step_first");
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", AgentLoop.INSTANCE.getAPPROVED_STEP_FIRST());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                    JsonObject jsonObjectBuild = jsonObjectBuilder.build();
                    loopSession.history.add(replyCalls2.results(new Part.ToolResult(toolCall3.getId(), jsonObjectBuild.toString(), true, (List) null, 8, (DefaultConstructorMarker) null)));
                    function3.invoke(Intrinsics.areEqual(toolCall3.getName(), BatchRunnerKt.DO_STEPS_TOOL) ? BatchRunner.INSTANCE.redactArgs(toolCall3.getArgsJson()) : Redactor.INSTANCE.args(loopSession.this$0.getTools().verb(toolCall3.getName()), toolCall3.getArgsJson(), true));
                    loopSession.recorder.result(i2, toolCall3.getName(), loopSession.this$0.getTools().verb(toolCall3.getName()), jsonObjectBuild, new JsonObject(MapsKt.emptyMap()), null, null, 0L, ProviderStore.USE_MODEL, toolCall3.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                    loopSession.track.after(loopSession.this$0.getTools().verb(toolCall3.getName()), false, false, null, false, null);
                    return null;
                case 1:
                    i3 = agentLoop$LoopSession$handleTool$1.I$0;
                    Function1<? super String, Unit> function7 = (Function1) agentLoop$LoopSession$handleTool$1.L$4;
                    str6 = (String) agentLoop$LoopSession$handleTool$1.L$3;
                    String str10 = (String) agentLoop$LoopSession$handleTool$1.L$2;
                    Part.ToolCall toolCall5 = (Part.ToolCall) agentLoop$LoopSession$handleTool$1.L$1;
                    replyCalls3 = (ReplyCalls) agentLoop$LoopSession$handleTool$1.L$0;
                    ResultKt.throwOnFailure(objRun);
                    function2 = function7;
                    str5 = str10;
                    toolCall2 = toolCall5;
                    i2 = i3;
                    str4 = str6;
                    str3 = str5;
                    replyCalls2 = replyCalls3;
                    function3 = function2;
                    toolCall3 = toolCall2;
                    trace = loopSession.this$0.getTrace();
                    if (trace != null) {
                        trace.toolStarted$core(i2, toolCall3.getName(), toolCall3.getId(), loopSession.this$0.now$core());
                        Unit unit3 = Unit.INSTANCE;
                    }
                    args = CallJsonKt.parseArgs(toolCall3.getArgsJson());
                    if (!loopSession.this$0.getFlags().getBatchSteps()) {
                        break;
                    } else {
                        break;
                    }
                    if (!loopSession.this$0.getFlags().getBatchSteps()) {
                        break;
                    }
                    int i18 = i2;
                    ReplyCalls replyCalls5 = replyCalls2;
                    verb = loopSession.this$0.getTools().verb(toolCall3.getName());
                    zOffScreen = loopSession.this$0.getTools().offScreen(toolCall3.getName());
                    TaskState.Running running2 = new TaskState.Running(i18, loopSession.note, toolCall3.getName(), loopSession.progress.state(i18), str3, str4, null, null, 192, null);
                    loopSession.this$0.setGateState$core(running2);
                    objectRef = new Ref.ObjectRef();
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    ActionExecutor actionExecutor3 = loopSession.executor;
                    Origin.Model model2 = new Origin.Model(i18);
                    agentLoop$LoopSession$handleTool$2 = agentLoop$LoopSession$handleTool$1;
                    i4 = 3;
                    AgentLoop$LoopSession$handleTool$action$1 agentLoop$LoopSession$handleTool$action$2 = new AgentLoop$LoopSession$handleTool$action$1(booleanRef2, function3, loopSession.this$0, toolCall3, i18, running2, this, verb, args, objectRef, replyCalls5);
                    agentLoop$LoopSession$handleTool$2.L$0 = toolCall3;
                    agentLoop$LoopSession$handleTool$2.L$1 = function3;
                    agentLoop$LoopSession$handleTool$2.L$2 = args;
                    agentLoop$LoopSession$handleTool$2.L$3 = verb;
                    agentLoop$LoopSession$handleTool$2.L$4 = objectRef;
                    i5 = i18;
                    agentLoop$LoopSession$handleTool$2.I$0 = i5;
                    agentLoop$LoopSession$handleTool$2.Z$0 = zOffScreen;
                    agentLoop$LoopSession$handleTool$2.label = 4;
                    objRun = actionExecutor3.run(toolCall3, model2, agentLoop$LoopSession$handleTool$action$2, agentLoop$LoopSession$handleTool$2);
                    obj = coroutine_suspended;
                    if (objRun == obj) {
                        return obj;
                    }
                    jsonObject = args;
                    objectRef2 = objectRef;
                    function4 = function3;
                    verb2 = verb;
                    toolCall4 = toolCall3;
                    z = zOffScreen;
                    actionOutcome = (ActionOutcome) objRun;
                    if (actionOutcome instanceof ActionOutcome.Cancelled) {
                        return TaskState.Cancelled.INSTANCE;
                    }
                    if (actionOutcome instanceof ActionOutcome.Refused) {
                        stop2 = this.guards.getStop();
                        if (stop2 != null) {
                            function4.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(toolCall4.getName()), toolCall4.getArgsJson(), true));
                            return StopRules.INSTANCE.guard(stop2);
                        }
                        refused = (ActionOutcome.Refused) actionOutcome;
                        if (!AppAccessDenied.INSTANCE.isAppAccessCode(refused.getCode())) {
                            break;
                        }
                        this.track.after(this.this$0.getTools().verb(toolCall4.getName()), false, false, null, false, null);
                        return null;
                    }
                    loopSession = this;
                    if (!(actionOutcome instanceof ActionOutcome.Ran)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ran = (ActionOutcome.Ran) actionOutcome;
                    exec = ran.getExec();
                    zAfter = loopSession.newData.after(verb2, exec);
                    if (zAfter) {
                        loopSession.this$0.emit$core(new RunEvent.State(loopSession.this$0.now$core(), "no_new_data", ExifInterface.GPS_MEASUREMENT_3D));
                    }
                    if (verb2 == Verb.HandToUser) {
                        obj4 = jsonObject.get((Object) HelperHandoff.KEY_REASON);
                        if (obj4 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) obj4;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                        } else {
                            contentOrNull = null;
                        }
                        if (Intrinsics.areEqual(contentOrNull, AgentLoop.PAYMENT)) {
                            loopSession.paymentHandedOver = true;
                        }
                    }
                    obj3 = exec.getContent().get((Object) "ok");
                    if (obj3 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj3;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false));
                    } else {
                        zAreEqual = false;
                    }
                    AgentLoopBatchKt.noteResultEvents(loopSession.this$0, verb2, exec.getContent());
                    place = exec.getPlace();
                    if (place != null) {
                        loopSession.place = place;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    StepTrack stepTrack3 = loopSession.track;
                    Verb verb4 = loopSession.this$0.getTools().verb(toolCall4.getName());
                    boolean z6 = !zAreEqual;
                    if (ran.getVerdicts().isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    Boolean changed2 = exec.getChanged();
                    place2 = exec.getPlace();
                    if (place2 != null) {
                        name = place2.getName();
                    } else {
                        name = null;
                    }
                    stepTrack3.after(verb4, z6, z2, changed2, false, name);
                    if (loopSession.eachLoop.feed(verb2, !zAreEqual)) {
                        i7 = 0;
                        loopSession.history.add(loopSession.this$0.getCtx().notice(AgentLoop.EACH_LOOP_SOURCE, Feedback.INSTANCE.format("loop.repeating_items", TuplesKt.to("count", Boxing.boxInt(i4)))));
                        loopSession.track.markRecovery();
                    } else {
                        i7 = 0;
                    }
                    picture = ran.getPicture();
                    shotId = ran.getShotId();
                    if (picture != null) {
                        loopSession.this$0.getSink().media(shotId.intValue(), picture);
                        media$core = loopSession.this$0.getMedia$core();
                        numBoxInt = Boxing.boxInt(i5);
                        arrayList2 = media$core.get(numBoxInt);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            media$core.put(numBoxInt, arrayList2);
                        }
                        arrayList2.add(shotId);
                        loopSession.this$0.emit$core(new RunEvent.Media(loopSession.this$0.now$core(), shotId.intValue(), i5, RunEvent.INSTANCE.placeLabel(loopSession.place)));
                    }
                    stop = loopSession.guards.getStop();
                    if (stop == null) {
                        stop = loopSession.executor.getOffScreenStop();
                    }
                    taskStateAfterAction = StopRules.INSTANCE.afterAction(exec.getOutcome(), stop);
                    if (taskStateAfterAction != null) {
                        if (stop == null) {
                            break;
                        }
                        return taskStateAfterAction;
                    }
                    if (exec.getImages().isEmpty()) {
                        List<Message> list8 = loopSession.history;
                        Role role2 = Role.User;
                        z4 = z;
                        List listListOf2 = CollectionsKt.listOf(new Part.Text(NoticePolicy.INSTANCE.imageNote(verb2, z4)));
                        List<byte[]> images2 = exec.getImages();
                        agentLoop = loopSession.this$0;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(images2, 10));
                        it2 = images2.iterator();
                        i10 = i7;
                        while (it2.hasNext()) {
                            Object next3 = it2.next();
                            int i19 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            byte[] bArr2 = (byte[]) next3;
                            int i110 = i5;
                            ToolDispatcher tools2 = agentLoop.getTools();
                            Iterator it4 = it2;
                            if (z4) {
                                num = null;
                            } else {
                                num = (Integer) CollectionsKt.getOrNull(exec.getImageIds(), i10);
                            }
                            arrayList.add(tools2.modelImage(bArr2, num));
                            it2 = it4;
                            i10 = i19;
                            i5 = i110;
                        }
                        i8 = i5;
                        list8.add(new Message(role2, CollectionsKt.plus((Collection) listListOf2, (Iterable) arrayList), Author.Mika, false, 8, null));
                    } else {
                        i8 = i5;
                    }
                    it = NoticePolicy.INSTANCE.knowledgeAfter(verb2, exec.getPlace(), !zAreEqual).iterator();
                    z3 = zAfter;
                    i9 = i8;
                    while (it.hasNext()) {
                        next = it.next();
                        if (next instanceof KnowledgeLookup.App) {
                            agentLoop2 = loopSession.this$0;
                            list = loopSession.history;
                            knowledge = agentLoop2.getKnowledge();
                            if (knowledge != null) {
                                knowledgeEntryByPackage = knowledge.byPackage(((KnowledgeLookup.App) next).getPkg());
                            } else {
                                knowledgeEntryByPackage = null;
                            }
                            pkg = ((KnowledgeLookup.App) next).getPkg();
                            agentLoop$LoopSession$handleTool$2.L$0 = it;
                            agentLoop$LoopSession$handleTool$2.L$1 = null;
                            agentLoop$LoopSession$handleTool$2.L$2 = null;
                            agentLoop$LoopSession$handleTool$2.L$3 = null;
                            agentLoop$LoopSession$handleTool$2.L$4 = null;
                            agentLoop$LoopSession$handleTool$2.I$0 = i9;
                            agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                            agentLoop$LoopSession$handleTool$2.label = 6;
                            if (AgentLoopPrepKt.injectKnowledge(agentLoop2, list, knowledgeEntryByPackage, pkg, agentLoop$LoopSession$handleTool$2) == obj) {
                                return obj;
                            }
                        } else {
                            if (next instanceof KnowledgeLookup.Site) {
                                throw new NoWhenBranchMatchedException();
                            }
                            site = (KnowledgeLookup.Site) next;
                            if (loopSession.visitedSites.add(site.getHost())) {
                                agentLoop3 = loopSession.this$0;
                                list2 = loopSession.history;
                                knowledge2 = agentLoop3.getKnowledge();
                                if (knowledge2 != null) {
                                    knowledgeEntryByDomain = knowledge2.byDomain(site.getHost());
                                } else {
                                    knowledgeEntryByDomain = null;
                                }
                                agentLoop$LoopSession$handleTool$2.L$0 = it;
                                agentLoop$LoopSession$handleTool$2.L$1 = null;
                                agentLoop$LoopSession$handleTool$2.L$2 = null;
                                agentLoop$LoopSession$handleTool$2.L$3 = null;
                                agentLoop$LoopSession$handleTool$2.L$4 = null;
                                agentLoop$LoopSession$handleTool$2.I$0 = i9;
                                agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                                agentLoop$LoopSession$handleTool$2.label = 7;
                                if (AgentLoopPrepKt.injectKnowledge(agentLoop3, list2, knowledgeEntryByDomain, null, agentLoop$LoopSession$handleTool$2) == obj) {
                                    return obj;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (loopSession.progress.getPlan().getComplete()) {
                        AgentLoop agentLoop9 = loopSession.this$0;
                        String str11 = loopSession.task;
                        List<Message> list9 = loopSession.history;
                        List<ToolSpec> current4 = loopSession.offer.getCurrent();
                        int i111 = i9 + 1;
                        Map<String, String> map4 = loopSession.labels;
                        Place place6 = loopSession.place;
                        ActionRecorder actionRecorder4 = loopSession.recorder;
                        ReviewFacts reviewFactsFacts4 = facts();
                        RunInbox runInbox6 = loopSession.inbox;
                        TaskProgressTracker taskProgressTracker4 = loopSession.progress;
                        Closeout closeout4 = Closeout.Completed;
                        agentLoop$LoopSession$handleTool$2.L$0 = null;
                        agentLoop$LoopSession$handleTool$2.L$1 = null;
                        agentLoop$LoopSession$handleTool$2.L$2 = null;
                        agentLoop$LoopSession$handleTool$2.L$3 = null;
                        agentLoop$LoopSession$handleTool$2.L$4 = null;
                        agentLoop$LoopSession$handleTool$2.label = 8;
                        objRun = AgentLoopFinishKt.finalTurn(agentLoop9, str11, list9, current4, i111, map4, place6, actionRecorder4, reviewFactsFacts4, runInbox6, taskProgressTracker4, closeout4, agentLoop$LoopSession$handleTool$2);
                        if (objRun == obj) {
                            return obj;
                        }
                        return objRun;
                    }
                    if (z3) {
                        return null;
                    }
                    AgentLoop agentLoop10 = loopSession.this$0;
                    String str12 = loopSession.task;
                    List<Message> list10 = loopSession.history;
                    List<ToolSpec> current5 = loopSession.offer.getCurrent();
                    int i112 = i9 + 1;
                    Map<String, String> map5 = loopSession.labels;
                    Place place7 = loopSession.place;
                    ActionRecorder actionRecorder5 = loopSession.recorder;
                    ReviewFacts reviewFactsFacts5 = facts();
                    RunInbox runInbox7 = loopSession.inbox;
                    TaskProgressTracker taskProgressTracker5 = loopSession.progress;
                    Closeout closeout5 = Closeout.NoNewData;
                    agentLoop$LoopSession$handleTool$2.L$0 = null;
                    agentLoop$LoopSession$handleTool$2.L$1 = null;
                    agentLoop$LoopSession$handleTool$2.L$2 = null;
                    agentLoop$LoopSession$handleTool$2.L$3 = null;
                    agentLoop$LoopSession$handleTool$2.L$4 = null;
                    agentLoop$LoopSession$handleTool$2.label = 9;
                    objRun = AgentLoopFinishKt.finalTurn(agentLoop10, str12, list10, current5, i112, map5, place7, actionRecorder5, reviewFactsFacts5, runInbox7, taskProgressTracker5, closeout5, agentLoop$LoopSession$handleTool$2);
                    if (objRun == obj) {
                        return obj;
                    }
                    return objRun;
                case 2:
                    int i20 = agentLoop$LoopSession$handleTool$1.I$0;
                    ResultKt.throwOnFailure(objRun);
                    i6 = i20;
                    objBatch = objRun;
                    obj2 = coroutine_suspended;
                    taskState = (TaskState) objBatch;
                    if (taskState != null) {
                        return taskState;
                    }
                    if (loopSession.progress.getPlan().getComplete()) {
                        return null;
                    }
                    Map<String, String> map6 = loopSession.labels;
                    Place place8 = loopSession.place;
                    ActionRecorder actionRecorder6 = loopSession.recorder;
                    ReviewFacts reviewFactsFacts6 = facts();
                    RunInbox runInbox8 = loopSession.inbox;
                    TaskProgressTracker taskProgressTracker6 = loopSession.progress;
                    Closeout closeout6 = Closeout.Completed;
                    agentLoop$LoopSession$handleTool$1.label = 3;
                    objFinalTurn = AgentLoopFinishKt.finalTurn(loopSession.this$0, loopSession.task, loopSession.history, loopSession.offer.getCurrent(), i6 + 1, map6, place8, actionRecorder6, reviewFactsFacts6, runInbox8, taskProgressTracker6, closeout6, agentLoop$LoopSession$handleTool$1);
                    if (objFinalTurn == obj2) {
                        return obj2;
                    }
                    return objFinalTurn;
                case 3:
                    ResultKt.throwOnFailure(objRun);
                    return objRun;
                case 4:
                    z = agentLoop$LoopSession$handleTool$1.Z$0;
                    i5 = agentLoop$LoopSession$handleTool$1.I$0;
                    objectRef2 = (Ref.ObjectRef) agentLoop$LoopSession$handleTool$1.L$4;
                    verb2 = (Verb) agentLoop$LoopSession$handleTool$1.L$3;
                    jsonObject = (JsonObject) agentLoop$LoopSession$handleTool$1.L$2;
                    function4 = (Function1) agentLoop$LoopSession$handleTool$1.L$1;
                    toolCall4 = (Part.ToolCall) agentLoop$LoopSession$handleTool$1.L$0;
                    ResultKt.throwOnFailure(objRun);
                    i4 = 3;
                    obj = coroutine_suspended;
                    agentLoop$LoopSession$handleTool$2 = agentLoop$LoopSession$handleTool$1;
                    actionOutcome = (ActionOutcome) objRun;
                    if (actionOutcome instanceof ActionOutcome.Cancelled) {
                        return TaskState.Cancelled.INSTANCE;
                    }
                    if (actionOutcome instanceof ActionOutcome.Refused) {
                        stop2 = this.guards.getStop();
                        if (stop2 != null) {
                            function4.invoke(Redactor.INSTANCE.args(this.this$0.getTools().verb(toolCall4.getName()), toolCall4.getArgsJson(), true));
                            return StopRules.INSTANCE.guard(stop2);
                        }
                        refused = (ActionOutcome.Refused) actionOutcome;
                        if (!AppAccessDenied.INSTANCE.isAppAccessCode(refused.getCode())) {
                            break;
                        }
                        this.track.after(this.this$0.getTools().verb(toolCall4.getName()), false, false, null, false, null);
                        return null;
                    }
                    loopSession = this;
                    if (!(actionOutcome instanceof ActionOutcome.Ran)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ran = (ActionOutcome.Ran) actionOutcome;
                    exec = ran.getExec();
                    zAfter = loopSession.newData.after(verb2, exec);
                    if (zAfter) {
                        loopSession.this$0.emit$core(new RunEvent.State(loopSession.this$0.now$core(), "no_new_data", ExifInterface.GPS_MEASUREMENT_3D));
                    }
                    if (verb2 == Verb.HandToUser) {
                        obj4 = jsonObject.get((Object) HelperHandoff.KEY_REASON);
                        if (obj4 instanceof JsonPrimitive) {
                            jsonPrimitive2 = (JsonPrimitive) obj4;
                        } else {
                            jsonPrimitive2 = null;
                        }
                        if (jsonPrimitive2 != null) {
                            contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2);
                        } else {
                            contentOrNull = null;
                        }
                        if (Intrinsics.areEqual(contentOrNull, AgentLoop.PAYMENT)) {
                            loopSession.paymentHandedOver = true;
                        }
                    }
                    obj3 = exec.getContent().get((Object) "ok");
                    if (obj3 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj3;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        zAreEqual = Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false));
                    } else {
                        zAreEqual = false;
                    }
                    AgentLoopBatchKt.noteResultEvents(loopSession.this$0, verb2, exec.getContent());
                    place = exec.getPlace();
                    if (place != null) {
                        loopSession.place = place;
                        Unit unit5 = Unit.INSTANCE;
                    }
                    StepTrack stepTrack4 = loopSession.track;
                    Verb verb5 = loopSession.this$0.getTools().verb(toolCall4.getName());
                    boolean z7 = !zAreEqual;
                    if (ran.getVerdicts().isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    Boolean changed3 = exec.getChanged();
                    place2 = exec.getPlace();
                    if (place2 != null) {
                        name = place2.getName();
                    } else {
                        name = null;
                    }
                    stepTrack4.after(verb5, z7, z2, changed3, false, name);
                    if (loopSession.eachLoop.feed(verb2, !zAreEqual)) {
                        i7 = 0;
                        loopSession.history.add(loopSession.this$0.getCtx().notice(AgentLoop.EACH_LOOP_SOURCE, Feedback.INSTANCE.format("loop.repeating_items", TuplesKt.to("count", Boxing.boxInt(i4)))));
                        loopSession.track.markRecovery();
                    } else {
                        i7 = 0;
                    }
                    picture = ran.getPicture();
                    shotId = ran.getShotId();
                    if (picture != null) {
                        loopSession.this$0.getSink().media(shotId.intValue(), picture);
                        media$core = loopSession.this$0.getMedia$core();
                        numBoxInt = Boxing.boxInt(i5);
                        arrayList2 = media$core.get(numBoxInt);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            media$core.put(numBoxInt, arrayList2);
                        }
                        arrayList2.add(shotId);
                        loopSession.this$0.emit$core(new RunEvent.Media(loopSession.this$0.now$core(), shotId.intValue(), i5, RunEvent.INSTANCE.placeLabel(loopSession.place)));
                    }
                    stop = loopSession.guards.getStop();
                    if (stop == null) {
                        stop = loopSession.executor.getOffScreenStop();
                    }
                    taskStateAfterAction = StopRules.INSTANCE.afterAction(exec.getOutcome(), stop);
                    if (taskStateAfterAction != null) {
                        if (stop == null) {
                            break;
                        }
                        return taskStateAfterAction;
                    }
                    if (exec.getImages().isEmpty()) {
                        List<Message> list11 = loopSession.history;
                        Role role3 = Role.User;
                        z4 = z;
                        List listListOf3 = CollectionsKt.listOf(new Part.Text(NoticePolicy.INSTANCE.imageNote(verb2, z4)));
                        List<byte[]> images3 = exec.getImages();
                        agentLoop = loopSession.this$0;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(images3, 10));
                        it2 = images3.iterator();
                        i10 = i7;
                        while (it2.hasNext()) {
                            Object next4 = it2.next();
                            int i113 = i10 + 1;
                            if (i10 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            byte[] bArr3 = (byte[]) next4;
                            int i114 = i5;
                            ToolDispatcher tools3 = agentLoop.getTools();
                            Iterator it5 = it2;
                            if (z4) {
                                num = null;
                            } else {
                                num = (Integer) CollectionsKt.getOrNull(exec.getImageIds(), i10);
                            }
                            arrayList.add(tools3.modelImage(bArr3, num));
                            it2 = it5;
                            i10 = i113;
                            i5 = i114;
                        }
                        i8 = i5;
                        list11.add(new Message(role3, CollectionsKt.plus((Collection) listListOf3, (Iterable) arrayList), Author.Mika, false, 8, null));
                    } else {
                        i8 = i5;
                    }
                    it = NoticePolicy.INSTANCE.knowledgeAfter(verb2, exec.getPlace(), !zAreEqual).iterator();
                    z3 = zAfter;
                    i9 = i8;
                    while (it.hasNext()) {
                        next = it.next();
                        if (next instanceof KnowledgeLookup.App) {
                            agentLoop2 = loopSession.this$0;
                            list = loopSession.history;
                            knowledge = agentLoop2.getKnowledge();
                            if (knowledge != null) {
                                knowledgeEntryByPackage = knowledge.byPackage(((KnowledgeLookup.App) next).getPkg());
                            } else {
                                knowledgeEntryByPackage = null;
                            }
                            pkg = ((KnowledgeLookup.App) next).getPkg();
                            agentLoop$LoopSession$handleTool$2.L$0 = it;
                            agentLoop$LoopSession$handleTool$2.L$1 = null;
                            agentLoop$LoopSession$handleTool$2.L$2 = null;
                            agentLoop$LoopSession$handleTool$2.L$3 = null;
                            agentLoop$LoopSession$handleTool$2.L$4 = null;
                            agentLoop$LoopSession$handleTool$2.I$0 = i9;
                            agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                            agentLoop$LoopSession$handleTool$2.label = 6;
                            if (AgentLoopPrepKt.injectKnowledge(agentLoop2, list, knowledgeEntryByPackage, pkg, agentLoop$LoopSession$handleTool$2) == obj) {
                                return obj;
                            }
                        } else {
                            if (next instanceof KnowledgeLookup.Site) {
                                throw new NoWhenBranchMatchedException();
                            }
                            site = (KnowledgeLookup.Site) next;
                            if (loopSession.visitedSites.add(site.getHost())) {
                                agentLoop3 = loopSession.this$0;
                                list2 = loopSession.history;
                                knowledge2 = agentLoop3.getKnowledge();
                                if (knowledge2 != null) {
                                    knowledgeEntryByDomain = knowledge2.byDomain(site.getHost());
                                } else {
                                    knowledgeEntryByDomain = null;
                                }
                                agentLoop$LoopSession$handleTool$2.L$0 = it;
                                agentLoop$LoopSession$handleTool$2.L$1 = null;
                                agentLoop$LoopSession$handleTool$2.L$2 = null;
                                agentLoop$LoopSession$handleTool$2.L$3 = null;
                                agentLoop$LoopSession$handleTool$2.L$4 = null;
                                agentLoop$LoopSession$handleTool$2.I$0 = i9;
                                agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                                agentLoop$LoopSession$handleTool$2.label = 7;
                                if (AgentLoopPrepKt.injectKnowledge(agentLoop3, list2, knowledgeEntryByDomain, null, agentLoop$LoopSession$handleTool$2) == obj) {
                                    return obj;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (loopSession.progress.getPlan().getComplete()) {
                        AgentLoop agentLoop11 = loopSession.this$0;
                        String str13 = loopSession.task;
                        List<Message> list12 = loopSession.history;
                        List<ToolSpec> current6 = loopSession.offer.getCurrent();
                        int i115 = i9 + 1;
                        Map<String, String> map7 = loopSession.labels;
                        Place place9 = loopSession.place;
                        ActionRecorder actionRecorder7 = loopSession.recorder;
                        ReviewFacts reviewFactsFacts7 = facts();
                        RunInbox runInbox9 = loopSession.inbox;
                        TaskProgressTracker taskProgressTracker7 = loopSession.progress;
                        Closeout closeout7 = Closeout.Completed;
                        agentLoop$LoopSession$handleTool$2.L$0 = null;
                        agentLoop$LoopSession$handleTool$2.L$1 = null;
                        agentLoop$LoopSession$handleTool$2.L$2 = null;
                        agentLoop$LoopSession$handleTool$2.L$3 = null;
                        agentLoop$LoopSession$handleTool$2.L$4 = null;
                        agentLoop$LoopSession$handleTool$2.label = 8;
                        objRun = AgentLoopFinishKt.finalTurn(agentLoop11, str13, list12, current6, i115, map7, place9, actionRecorder7, reviewFactsFacts7, runInbox9, taskProgressTracker7, closeout7, agentLoop$LoopSession$handleTool$2);
                        if (objRun == obj) {
                            return obj;
                        }
                        return objRun;
                    }
                    if (z3) {
                        return null;
                    }
                    AgentLoop agentLoop12 = loopSession.this$0;
                    String str14 = loopSession.task;
                    List<Message> list13 = loopSession.history;
                    List<ToolSpec> current7 = loopSession.offer.getCurrent();
                    int i116 = i9 + 1;
                    Map<String, String> map8 = loopSession.labels;
                    Place place10 = loopSession.place;
                    ActionRecorder actionRecorder8 = loopSession.recorder;
                    ReviewFacts reviewFactsFacts8 = facts();
                    RunInbox runInbox10 = loopSession.inbox;
                    TaskProgressTracker taskProgressTracker8 = loopSession.progress;
                    Closeout closeout8 = Closeout.NoNewData;
                    agentLoop$LoopSession$handleTool$2.L$0 = null;
                    agentLoop$LoopSession$handleTool$2.L$1 = null;
                    agentLoop$LoopSession$handleTool$2.L$2 = null;
                    agentLoop$LoopSession$handleTool$2.L$3 = null;
                    agentLoop$LoopSession$handleTool$2.L$4 = null;
                    agentLoop$LoopSession$handleTool$2.label = 9;
                    objRun = AgentLoopFinishKt.finalTurn(agentLoop12, str14, list13, current7, i116, map8, place10, actionRecorder8, reviewFactsFacts8, runInbox10, taskProgressTracker8, closeout8, agentLoop$LoopSession$handleTool$2);
                    if (objRun == obj) {
                        return obj;
                    }
                    return objRun;
                case 5:
                    ResultKt.throwOnFailure(objRun);
                    return null;
                case 6:
                case 7:
                    z3 = agentLoop$LoopSession$handleTool$1.Z$0;
                    i9 = agentLoop$LoopSession$handleTool$1.I$0;
                    it = (Iterator) agentLoop$LoopSession$handleTool$1.L$0;
                    ResultKt.throwOnFailure(objRun);
                    obj = coroutine_suspended;
                    agentLoop$LoopSession$handleTool$2 = agentLoop$LoopSession$handleTool$1;
                    while (it.hasNext()) {
                        next = it.next();
                        if (next instanceof KnowledgeLookup.App) {
                            agentLoop2 = loopSession.this$0;
                            list = loopSession.history;
                            knowledge = agentLoop2.getKnowledge();
                            if (knowledge != null) {
                                knowledgeEntryByPackage = knowledge.byPackage(((KnowledgeLookup.App) next).getPkg());
                            } else {
                                knowledgeEntryByPackage = null;
                            }
                            pkg = ((KnowledgeLookup.App) next).getPkg();
                            agentLoop$LoopSession$handleTool$2.L$0 = it;
                            agentLoop$LoopSession$handleTool$2.L$1 = null;
                            agentLoop$LoopSession$handleTool$2.L$2 = null;
                            agentLoop$LoopSession$handleTool$2.L$3 = null;
                            agentLoop$LoopSession$handleTool$2.L$4 = null;
                            agentLoop$LoopSession$handleTool$2.I$0 = i9;
                            agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                            agentLoop$LoopSession$handleTool$2.label = 6;
                            if (AgentLoopPrepKt.injectKnowledge(agentLoop2, list, knowledgeEntryByPackage, pkg, agentLoop$LoopSession$handleTool$2) == obj) {
                                return obj;
                            }
                        } else {
                            if (next instanceof KnowledgeLookup.Site) {
                                throw new NoWhenBranchMatchedException();
                            }
                            site = (KnowledgeLookup.Site) next;
                            if (loopSession.visitedSites.add(site.getHost())) {
                                agentLoop3 = loopSession.this$0;
                                list2 = loopSession.history;
                                knowledge2 = agentLoop3.getKnowledge();
                                if (knowledge2 != null) {
                                    knowledgeEntryByDomain = knowledge2.byDomain(site.getHost());
                                } else {
                                    knowledgeEntryByDomain = null;
                                }
                                agentLoop$LoopSession$handleTool$2.L$0 = it;
                                agentLoop$LoopSession$handleTool$2.L$1 = null;
                                agentLoop$LoopSession$handleTool$2.L$2 = null;
                                agentLoop$LoopSession$handleTool$2.L$3 = null;
                                agentLoop$LoopSession$handleTool$2.L$4 = null;
                                agentLoop$LoopSession$handleTool$2.I$0 = i9;
                                agentLoop$LoopSession$handleTool$2.Z$0 = z3;
                                agentLoop$LoopSession$handleTool$2.label = 7;
                                if (AgentLoopPrepKt.injectKnowledge(agentLoop3, list2, knowledgeEntryByDomain, null, agentLoop$LoopSession$handleTool$2) == obj) {
                                    return obj;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    if (loopSession.progress.getPlan().getComplete()) {
                        AgentLoop agentLoop13 = loopSession.this$0;
                        String str15 = loopSession.task;
                        List<Message> list14 = loopSession.history;
                        List<ToolSpec> current8 = loopSession.offer.getCurrent();
                        int i117 = i9 + 1;
                        Map<String, String> map9 = loopSession.labels;
                        Place place11 = loopSession.place;
                        ActionRecorder actionRecorder9 = loopSession.recorder;
                        ReviewFacts reviewFactsFacts9 = facts();
                        RunInbox runInbox11 = loopSession.inbox;
                        TaskProgressTracker taskProgressTracker9 = loopSession.progress;
                        Closeout closeout9 = Closeout.Completed;
                        agentLoop$LoopSession$handleTool$2.L$0 = null;
                        agentLoop$LoopSession$handleTool$2.L$1 = null;
                        agentLoop$LoopSession$handleTool$2.L$2 = null;
                        agentLoop$LoopSession$handleTool$2.L$3 = null;
                        agentLoop$LoopSession$handleTool$2.L$4 = null;
                        agentLoop$LoopSession$handleTool$2.label = 8;
                        objRun = AgentLoopFinishKt.finalTurn(agentLoop13, str15, list14, current8, i117, map9, place11, actionRecorder9, reviewFactsFacts9, runInbox11, taskProgressTracker9, closeout9, agentLoop$LoopSession$handleTool$2);
                        if (objRun == obj) {
                            return obj;
                        }
                        return objRun;
                    }
                    if (z3) {
                        return null;
                    }
                    AgentLoop agentLoop14 = loopSession.this$0;
                    String str16 = loopSession.task;
                    List<Message> list15 = loopSession.history;
                    List<ToolSpec> current9 = loopSession.offer.getCurrent();
                    int i118 = i9 + 1;
                    Map<String, String> map10 = loopSession.labels;
                    Place place12 = loopSession.place;
                    ActionRecorder actionRecorder10 = loopSession.recorder;
                    ReviewFacts reviewFactsFacts10 = facts();
                    RunInbox runInbox12 = loopSession.inbox;
                    TaskProgressTracker taskProgressTracker10 = loopSession.progress;
                    Closeout closeout10 = Closeout.NoNewData;
                    agentLoop$LoopSession$handleTool$2.L$0 = null;
                    agentLoop$LoopSession$handleTool$2.L$1 = null;
                    agentLoop$LoopSession$handleTool$2.L$2 = null;
                    agentLoop$LoopSession$handleTool$2.L$3 = null;
                    agentLoop$LoopSession$handleTool$2.L$4 = null;
                    agentLoop$LoopSession$handleTool$2.label = 9;
                    objRun = AgentLoopFinishKt.finalTurn(agentLoop14, str16, list15, current9, i118, map10, place12, actionRecorder10, reviewFactsFacts10, runInbox12, taskProgressTracker10, closeout10, agentLoop$LoopSession$handleTool$2);
                    if (objRun == obj) {
                        return obj;
                    }
                    return objRun;
                case 8:
                    ResultKt.throwOnFailure(objRun);
                    return objRun;
                case 9:
                    ResultKt.throwOnFailure(objRun);
                    return objRun;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleTool$lambda$18(LoopSession loopSession, Place it) {
            Intrinsics.checkNotNullParameter(it, "it");
            loopSession.place = it;
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean handleTool$lambda$19(LoopSession loopSession) {
            RunInbox runInbox = loopSession.inbox;
            return runInbox != null && runInbox.hasSteers();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String handleTool$lambda$20(AgentLoop agentLoop, LoopSession loopSession, BatchStep s, ToolExecution toolExecution, List v) {
            Intrinsics.checkNotNullParameter(s, "s");
            Intrinsics.checkNotNullParameter(v, "v");
            return loopSession.stuckAdvice(v, StuckAdvice.INSTANCE.typedText(agentLoop.getTools().verb(s.getTool()), CallJsonKt.parseArgs(s.getArgsJson()), toolExecution != null ? toolExecution.getContent() : null));
        }
    }

    /* JADX INFO: compiled from: AgentLoop.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/core/agent/AgentLoop$Companion;", "", "<init>", "()V", "STEER_MARKER", "", "DEFAULT_MAX_STEPS", "", "UNLIMITED_STEPS", "VERIFYING_NOTE", "APPROVED_STEP_FIRST", "getAPPROVED_STEP_FIRST", "()Ljava/lang/String;", "UNCONFIRMED_NOTE", "PAYMENT", "EACH_LOOP_SOURCE", "DEFAULT_INPUT_TIMEOUT_MS", "", "HANDBACK_NOTE", "getHANDBACK_NOTE", "USER_FINISHED_NOTE", "getUSER_FINISHED_NOTE", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getAPPROVED_STEP_FIRST() {
            return Feedback.INSTANCE.get("approved_step_first");
        }

        public final String getHANDBACK_NOTE() {
            return UserExchange.INSTANCE.getHANDBACK_NOTE();
        }

        public final String getUSER_FINISHED_NOTE() {
            return Feedback.INSTANCE.get("user_finished_note");
        }
    }

    public final long now$core() {
        return this.clock.invoke().longValue();
    }

    public final String detail$core(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(s));
    }

    public final void record$core(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable unused) {
        }
    }

    public final void emit$core(RunEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            this.sink.event(e);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable unused) {
        }
    }

    public final RunEvent.TaskEnded ended$core(TaskState end) {
        if (end instanceof TaskState.Succeeded) {
            TaskState.Succeeded succeeded = (TaskState.Succeeded) end;
            return new RunEvent.TaskEnded(now$core(), succeeded.getDoubtful() ? "unverified" : "succeeded", Redactor.INSTANCE.text(succeeded.getAnswer()), (String) null, 8, (DefaultConstructorMarker) null);
        }
        if (!(end instanceof TaskState.Failed)) {
            if (Intrinsics.areEqual(end, TaskState.Cancelled.INSTANCE)) {
                return new RunEvent.TaskEnded(now$core(), RemoteStatus.CANCELLED, Conversation.CANCELLED_OUTCOME, (String) null, 8, (DefaultConstructorMarker) null);
            }
            return new RunEvent.TaskEnded(now$core(), "error", "任务异常中断", (String) null, 8, (DefaultConstructorMarker) null);
        }
        long jNow$core = now$core();
        TaskState.Failed failed = (TaskState.Failed) end;
        String strText = Redactor.INSTANCE.text(failed.getReason());
        String lowerCase = failed.getKind().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new RunEvent.TaskEnded(jNow$core, "failed", strText, lowerCase);
    }

    public final RunEvent.State waitingEvent$core(TaskState s) {
        Intrinsics.checkNotNullParameter(s, "s");
        if (s instanceof TaskState.Held) {
            TaskState.Held held = (TaskState.Held) s;
            return new RunEvent.State(now$core(), held.getReason().getCode(), detail$core(held.getReason().getWhy()));
        }
        long jNow$core = now$core();
        String simpleName = Reflection.getOrCreateKotlinClass(s.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        return new RunEvent.State(jNow$core, simpleName, "");
    }
}
