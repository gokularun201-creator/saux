package com.wangzan101.mika.core.action;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.access.AppAccessDenied;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.replay.Anchors;
import com.wangzan101.mika.core.learn.replay.RouteKt;
import com.wangzan101.mika.core.learn.replay.Selector;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.run.ManualControl;
import com.wangzan101.mika.core.run.RunProvenance;
import com.wangzan101.mika.core.run.record.PlaybackCapture;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.gate.ConfirmationGate;
import com.wangzan101.mika.core.safety.gate.Irreversible;
import com.wangzan101.mika.core.safety.guard.FingerprintsKt;
import com.wangzan101.mika.core.safety.guard.GuardScope;
import com.wangzan101.mika.core.safety.guard.GuardVerdict;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.safety.guard.OperationGuards;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Interfaces;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.tool.ActionPass;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.CallJsonKt;
import com.wangzan101.mika.core.tool.SubActions;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolInfo;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ActionExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001[B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012$\b\u0002\u0010\u001a\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 J(\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u000206H\u0086@¢\u0006\u0002\u00107J0\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000109H\u0082@¢\u0006\u0002\u0010:J0\u0010;\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000109H\u0082@¢\u0006\u0002\u0010:JJ\u0010<\u001a\u0002002\u0006\u0010=\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u00172\b\u0010?\u001a\u0004\u0018\u00010\u001cH\u0082@¢\u0006\u0002\u0010@J\u0016\u0010A\u001a\u0002002\u0006\u0010B\u001a\u00020CH\u0082@¢\u0006\u0002\u0010DJ \u0010E\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020C2\b\u0010F\u001a\u0004\u0018\u00010GH\u0082@¢\u0006\u0002\u0010HJ2\u0010I\u001a\u0004\u0018\u00010J2\u0006\u00101\u001a\u0002022\b\u0010?\u001a\u0004\u0018\u00010\u001c2\u0006\u00103\u001a\u0002042\u0006\u0010K\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010LJ6\u0010M\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010N\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\f\u0010O\u001a\b\u0012\u0004\u0012\u00020,0P2\u0006\u00105\u001a\u000206H\u0002J&\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00152\u0006\u00103\u001a\u0002042\f\u0010O\u001a\b\u0012\u0004\u0012\u00020,0PH\u0002J>\u0010T\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010N\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\f\u0010O\u001a\b\u0012\u0004\u0012\u00020,0P2\u0006\u0010U\u001a\u00020V2\u0006\u00105\u001a\u000206H\u0002JN\u0010W\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010N\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\f\u0010O\u001a\b\u0012\u0004\u0012\u00020,0P2\u0006\u0010U\u001a\u00020V2\u0006\u0010X\u001a\u00020\u001e2\u0006\u00105\u001a\u0002062\u0006\u0010S\u001a\u00020\u0015H\u0002JH\u0010Y\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010N\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\f\u0010O\u001a\b\u0012\u0004\u0012\u00020,0P2\u0006\u0010U\u001a\u00020V2\b\u0010Z\u001a\u0004\u0018\u00010\u00152\u0006\u00105\u001a\u000206H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001a\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010(\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010+\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u0006\\"}, d2 = {"Lcom/wangzan101/mika/core/action/ActionExecutor;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "guards", "Lcom/wangzan101/mika/core/safety/guard/OperationGuards;", "confirmations", "Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "recorder", "Lcom/wangzan101/mika/core/action/ActionRecorder;", "offScreen", "Lcom/wangzan101/mika/core/safety/guard/OffScreenGuard;", "approvals", "Lcom/wangzan101/mika/core/action/ApprovalSettings;", "provenance", "Lcom/wangzan101/mika/core/run/RunProvenance;", "selfPackage", "", "autonomous", "", "pacing", "Lcom/wangzan101/mika/core/action/OutwardPacing;", "onScreenAction", "Lkotlin/Function3;", "Lcom/wangzan101/mika/core/tool/Verb;", "Lkotlinx/serialization/json/JsonObject;", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/safety/guard/OperationGuards;Lcom/wangzan101/mika/core/safety/gate/ConfirmationGate;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/action/ActionRecorder;Lcom/wangzan101/mika/core/safety/guard/OffScreenGuard;Lcom/wangzan101/mika/core/action/ApprovalSettings;Lcom/wangzan101/mika/core/run/RunProvenance;Ljava/lang/String;ZLcom/wangzan101/mika/core/action/OutwardPacing;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/jvm/functions/Function1;", "getRecorder", "()Lcom/wangzan101/mika/core/action/ActionRecorder;", "decision", "Lcom/wangzan101/mika/core/action/ConfirmDecision;", "pass", "Lcom/wangzan101/mika/core/tool/ActionPass;", "confirms", "getConfirms", "()Z", "offScreenStop", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "getOffScreenStop", "()Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "run", "Lcom/wangzan101/mika/core/action/ActionOutcome;", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "origin", "Lcom/wangzan101/mika/core/action/Origin;", "followUp", "Lcom/wangzan101/mika/core/action/FollowUp;", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/action/Origin;Lcom/wangzan101/mika/core/action/FollowUp;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reads", "Lcom/wangzan101/mika/core/safety/guard/GuardScope;", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/action/Origin;Lcom/wangzan101/mika/core/action/FollowUp;Lcom/wangzan101/mika/core/safety/guard/GuardScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runAutomatic", "aimed", "given", "givenArgs", "verb", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/action/Origin;Lcom/wangzan101/mika/core/action/FollowUp;Lcom/wangzan101/mika/core/safety/guard/GuardScope;Lkotlinx/serialization/json/JsonObject;ZLcom/wangzan101/mika/core/tool/Verb;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ran", "s", "Lcom/wangzan101/mika/core/action/ActionExecutor$Step;", "(Lcom/wangzan101/mika/core/action/ActionExecutor$Step;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "execute", "sub", "Lcom/wangzan101/mika/core/tool/SubActions;", "(Lcom/wangzan101/mika/core/action/ActionExecutor$Step;Lcom/wangzan101/mika/core/tool/SubActions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "routeTarget", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "exec", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lcom/wangzan101/mika/core/tool/Verb;Lcom/wangzan101/mika/core/action/Origin;Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownApp", "args", "before", "", "refuse", "Lcom/wangzan101/mika/core/action/ActionOutcome$Refused;", "code", "approvalUnavailable", "hit", "Lcom/wangzan101/mika/core/safety/gate/Irreversible;", "declined", TaskService.EXTRA_ANSWER, "blocked", HelperHandoff.KEY_REASON, "Step", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionExecutor {
    private final boolean confirms;
    private final ConfirmDecision decision;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private final OperationGuards guards;
    private final OffScreenGuard offScreen;
    private final Function3<Verb, JsonObject, ToolExecution, Unit> onScreenAction;
    private final OutwardPacing pacing;
    private final ActionPass pass;
    private final ActionRecorder recorder;
    private final ToolDispatcher tools;

    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Frames.values().length];
            try {
                iArr[Frames.Caller.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Frames.WhenChanged.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Frames.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$aimed$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 13, 13, 13, 13}, l = {127, 128, 129, 144, 151, 154, 160, 163, 177, 178, 183, 185, 198, 201}, m = "aimed", n = {"origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", "offScreen", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", "offScreen", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "hit", "offScreen", "writing", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "offScreen", "writing", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "d", KnowledgeIndex.SITE, "offScreen", "writing", "paced", "origin", "followUp", "reads", "verb", NotificationCompat.CATEGORY_CALL, "args", AppsAfterTask.KEY_NOTE, "policy", "before", "d", KnowledgeIndex.SITE, "offScreen", "writing", "paced", "screenPaced", NotificationCompat.CATEGORY_CALL, KnowledgeIndex.SITE, "done", "screenPaced", NotificationCompat.CATEGORY_CALL, KnowledgeIndex.SITE, "done", "screenPaced"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "Z$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "Z$1", "J$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.aimed(null, null, null, null, null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {1}, l = {312, 314}, m = "execute", n = {"cap"}, s = {"J$0"})
    static final class C12301 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C12301(Continuation<? super C12301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.execute(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$ran$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4}, l = {251, 259, 260, 285, 305}, m = "ran", n = {"s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "n", "started", "changes", "mark", "s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "n", "durationMs", "s", NotificationCompat.CATEGORY_CALL, "policy", "subVerdicts", "resolved", "n", "durationMs", "s", NotificationCompat.CATEGORY_CALL, "policy", "after", "n", "durationMs", "s", NotificationCompat.CATEGORY_CALL, "after", "exec", "content", "picture", "shotId", "durationMs"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0"})
    static final class C12311 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C12311(Continuation<? super C12311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.ran(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$routeTarget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {338}, m = "routeTarget", n = {NotificationCompat.CATEGORY_CALL, "origin", "args", TaskService.EXTRA_SOURCE, ProviderStore.USE_NONE, "ui", "captured", "effective"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
    static final class C12321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12321(Continuation<? super C12321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.routeTarget(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$run$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {1, 1, 1}, l = {79, 80}, m = "run", n = {NotificationCompat.CATEGORY_CALL, "origin", "followUp"}, s = {"L$0", "L$1", "L$2"})
    static final class C12332 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12332(Continuation<? super C12332> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.run(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$runAutomatic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor", f = "ActionExecutor.kt", i = {1, 1, 1, 1}, l = {TaskService.REQUEST_CLOSE_KEPT, LocationRequestCompat.QUALITY_LOW_POWER}, m = "runAutomatic", n = {NotificationCompat.CATEGORY_CALL, "origin", "followUp", "verb"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C12351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12351(Continuation<? super C12351> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ActionExecutor.this.runAutomatic(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActionExecutor(ToolDispatcher tools, OperationGuards guards, ConfirmationGate confirmationGate, Function1<? super Continuation<? super Unit>, ? extends Object> gate, ActionRecorder recorder, OffScreenGuard offScreenGuard, ApprovalSettings approvals, RunProvenance provenance, String str, boolean z, OutwardPacing pacing, Function3<? super Verb, ? super JsonObject, ? super ToolExecution, Unit> function3) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(guards, "guards");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(approvals, "approvals");
        Intrinsics.checkNotNullParameter(provenance, "provenance");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        this.tools = tools;
        this.guards = guards;
        this.gate = gate;
        this.recorder = recorder;
        this.offScreen = offScreenGuard;
        this.pacing = pacing;
        this.onScreenAction = function3;
        this.decision = new ConfirmDecision(tools, confirmationGate, approvals, null, recorder, provenance, z, str, 8, null);
        this.pass = new ActionPass();
        this.confirms = confirmationGate != null;
    }

    public final ActionRecorder getRecorder() {
        return this.recorder;
    }

    public /* synthetic */ ActionExecutor(ToolDispatcher toolDispatcher, OperationGuards operationGuards, ConfirmationGate confirmationGate, Function1 function1, ActionRecorder actionRecorder, OffScreenGuard offScreenGuard, ApprovalSettings approvalSettings, RunProvenance runProvenance, String str, boolean z, OutwardPacing outwardPacing, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolDispatcher, operationGuards, confirmationGate, function1, actionRecorder, (i & 32) != 0 ? null : offScreenGuard, (i & 64) != 0 ? ApprovalSettings.INSTANCE.getASK() : approvalSettings, (i & 128) != 0 ? new RunProvenance(null, null, 3, null) : runProvenance, (i & 256) != 0 ? null : str, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? OutwardPacing.INSTANCE.getOff() : outwardPacing, (i & 2048) != 0 ? null : function3);
    }

    public final boolean getConfirms() {
        return this.confirms;
    }

    public final GuardVerdict getOffScreenStop() {
        OffScreenGuard offScreenGuard = this.offScreen;
        if (offScreenGuard != null) {
            return offScreenGuard.getStop();
        }
        return null;
    }

    public static /* synthetic */ Object run$default(ActionExecutor actionExecutor, Part.ToolCall toolCall, Origin origin, FollowUp followUp, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            followUp = FollowUp.INSTANCE.getNONE();
        }
        return actionExecutor.run(toolCall, origin, followUp, continuation);
    }

    public final Object run(Part.ToolCall toolCall, Origin origin, FollowUp followUp, Continuation<? super ActionOutcome> continuation) {
        return run(toolCall, origin, followUp, null, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(Part.ToolCall toolCall, Origin origin, FollowUp followUp, GuardScope guardScope, Continuation<? super ActionOutcome> continuation) {
        C12332 c12332;
        Part.ToolCall toolCall2;
        Origin origin2;
        FollowUp followUp2;
        Object objPlan;
        JsonObject jsonObjectBuild;
        if (continuation instanceof C12332) {
            c12332 = (C12332) continuation;
            if ((c12332.label & Integer.MIN_VALUE) != 0) {
                c12332.label -= Integer.MIN_VALUE;
            } else {
                c12332 = new C12332(continuation);
            }
        } else {
            c12332 = new C12332(continuation);
        }
        C12332 c12333 = c12332;
        Object objRunAutomatic = c12333.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12333.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objRunAutomatic);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            FollowUp followUp3 = (FollowUp) c12333.L$2;
            Origin origin3 = (Origin) c12333.L$1;
            Part.ToolCall toolCall3 = (Part.ToolCall) c12333.L$0;
            try {
                ResultKt.throwOnFailure(objRunAutomatic);
                objPlan = objRunAutomatic;
                toolCall2 = toolCall3;
                followUp2 = followUp3;
                origin2 = origin3;
                return (ActionOutcome) objPlan;
            } catch (ManualControl.Interrupted e) {
                e = e;
                toolCall2 = toolCall3;
                followUp2 = followUp3;
                origin2 = origin3;
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", ManualControl.CHANGED);
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", e.getMessage());
                JsonElementBuildersKt.put(jsonObjectBuilder, "executed", Boxing.boxBoolean(false));
                jsonObjectBuild = jsonObjectBuilder.build();
                if (origin2.getPolicy().getRecordsRefusal()) {
                    followUp2.refused(jsonObjectBuild);
                }
                this.recorder.result(origin2.getStep(), toolCall2.getName(), this.tools.verb(toolCall2.getName()), jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                return new ActionOutcome.Refused(ManualControl.CHANGED, jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
            }
        }
        ResultKt.throwOnFailure(objRunAutomatic);
        ManualControl manualControl = this.tools.getManualControl();
        if (manualControl == null) {
            c12333.label = 1;
            objRunAutomatic = runAutomatic(toolCall, origin, followUp, guardScope, c12333);
            return objRunAutomatic == coroutine_suspended ? coroutine_suspended : objRunAutomatic;
        }
        try {
            ToolDispatcher toolDispatcher = this.tools;
            C12343 c12343 = new C12343(toolCall, origin, followUp, guardScope, null);
            toolCall2 = toolCall;
            try {
                c12333.L$0 = toolCall2;
                origin2 = origin;
                try {
                    c12333.L$1 = origin2;
                    followUp2 = followUp;
                    try {
                        c12333.L$2 = followUp2;
                        c12333.label = 2;
                        objPlan = manualControl.plan(toolDispatcher, c12343, c12333);
                        if (objPlan == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (ActionOutcome) objPlan;
                    } catch (ManualControl.Interrupted e2) {
                        e = e2;
                        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "error", ManualControl.CHANGED);
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "message", e.getMessage());
                        JsonElementBuildersKt.put(jsonObjectBuilder2, "executed", Boxing.boxBoolean(false));
                        jsonObjectBuild = jsonObjectBuilder2.build();
                        if (origin2.getPolicy().getRecordsRefusal()) {
                            followUp2.refused(jsonObjectBuild);
                        }
                        this.recorder.result(origin2.getStep(), toolCall2.getName(), this.tools.verb(toolCall2.getName()), jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                        return new ActionOutcome.Refused(ManualControl.CHANGED, jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
                    }
                } catch (ManualControl.Interrupted e3) {
                    e = e3;
                    followUp2 = followUp;
                    JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "error", ManualControl.CHANGED);
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "message", e.getMessage());
                    JsonElementBuildersKt.put(jsonObjectBuilder3, "executed", Boxing.boxBoolean(false));
                    jsonObjectBuild = jsonObjectBuilder3.build();
                    if (origin2.getPolicy().getRecordsRefusal()) {
                        followUp2.refused(jsonObjectBuild);
                    }
                    this.recorder.result(origin2.getStep(), toolCall2.getName(), this.tools.verb(toolCall2.getName()), jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                    return new ActionOutcome.Refused(ManualControl.CHANGED, jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
                }
            } catch (ManualControl.Interrupted e4) {
                e = e4;
                origin2 = origin;
                followUp2 = followUp;
                JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder4, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder4, "error", ManualControl.CHANGED);
                JsonElementBuildersKt.put(jsonObjectBuilder4, "message", e.getMessage());
                JsonElementBuildersKt.put(jsonObjectBuilder4, "executed", Boxing.boxBoolean(false));
                jsonObjectBuild = jsonObjectBuilder4.build();
                if (origin2.getPolicy().getRecordsRefusal()) {
                    followUp2.refused(jsonObjectBuild);
                }
                this.recorder.result(origin2.getStep(), toolCall2.getName(), this.tools.verb(toolCall2.getName()), jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                return new ActionOutcome.Refused(ManualControl.CHANGED, jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
            }
        } catch (ManualControl.Interrupted e5) {
            e = e5;
            toolCall2 = toolCall;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$run$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/action/ActionOutcome;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor$run$3", f = "ActionExecutor.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
    static final class C12343 extends SuspendLambda implements Function1<Continuation<? super ActionOutcome>, Object> {
        final /* synthetic */ Part.ToolCall $call;
        final /* synthetic */ FollowUp $followUp;
        final /* synthetic */ Origin $origin;
        final /* synthetic */ GuardScope $reads;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12343(Part.ToolCall toolCall, Origin origin, FollowUp followUp, GuardScope guardScope, Continuation<? super C12343> continuation) {
            super(1, continuation);
            this.$call = toolCall;
            this.$origin = origin;
            this.$followUp = followUp;
            this.$reads = guardScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ActionExecutor.this.new C12343(this.$call, this.$origin, this.$followUp, this.$reads, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ActionOutcome> continuation) {
            return ((C12343) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ActionExecutor.this.runAutomatic(this.$call, this.$origin, this.$followUp, this.$reads, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x0124 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:46:0x00f5, B:48:0x0124, B:49:0x0129, B:51:0x0137, B:52:0x013a, B:29:0x00c0, B:31:0x00c4, B:33:0x00dc), top: B:57:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0137 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:13:0x003f, B:46:0x00f5, B:48:0x0124, B:49:0x0129, B:51:0x0137, B:52:0x013a, B:29:0x00c0, B:31:0x00c4, B:33:0x00dc), top: B:57:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object runAutomatic(Part.ToolCall toolCall, Origin origin, FollowUp followUp, GuardScope guardScope, Continuation<? super ActionOutcome> continuation) {
        C12351 c12351;
        Part.ToolCall toolCall2;
        Origin origin2;
        FollowUp followUp2;
        Verb verb;
        JsonObjectBuilder jsonObjectBuilder;
        String packageName;
        JsonObject jsonObjectBuild;
        if (continuation instanceof C12351) {
            c12351 = (C12351) continuation;
            if ((c12351.label & Integer.MIN_VALUE) != 0) {
                c12351.label -= Integer.MIN_VALUE;
            } else {
                c12351 = new C12351(continuation);
            }
        } else {
            c12351 = new C12351(continuation);
        }
        C12351 c12352 = c12351;
        Object objAimed = c12352.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12352.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objAimed);
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Verb verb2 = (Verb) c12352.L$3;
                followUp2 = (FollowUp) c12352.L$2;
                Origin origin3 = (Origin) c12352.L$1;
                Part.ToolCall toolCall3 = (Part.ToolCall) c12352.L$0;
                try {
                    ResultKt.throwOnFailure(objAimed);
                    this.tools.release(false);
                    return objAimed;
                } catch (AppAccessDenied e) {
                    e = e;
                    verb = verb2;
                    origin2 = origin3;
                    toolCall2 = toolCall3;
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", e.getCode());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", e.getMessage());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "retryable", Boxing.boxBoolean(false));
                    packageName = e.getPackageName();
                    if (packageName != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, packageName);
                    }
                    jsonObjectBuild = jsonObjectBuilder.build();
                    if (origin2.getPolicy().getRecordsRefusal()) {
                        followUp2.refused(jsonObjectBuild);
                    }
                    this.recorder.result(origin2.getStep(), toolCall2.getName(), verb, jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                    ActionOutcome.Refused refused = new ActionOutcome.Refused(e.getCode(), jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
                    this.tools.release(false);
                    return refused;
                }
            }
            ResultKt.throwOnFailure(objAimed);
            JsonObject args = CallJsonKt.parseArgs(toolCall.getArgsJson());
            boolean zOffScreen = this.tools.offScreen(toolCall.getName());
            Verb verb3 = this.tools.verb(toolCall.getName());
            if (this.tools.misaimed(toolCall.getName(), args) != null) {
                Step step = new Step(toolCall, args, origin, CollectionsKt.emptyList(), false, zOffScreen, verb3, null, followUp, guardScope, null, null, 0L, 0, false, 31744, null);
                c12352.label = 1;
                objAimed = ran(step, c12352);
                return objAimed == coroutine_suspended ? coroutine_suspended : objAimed;
            }
            this.tools.aim(toolCall.getName(), args);
            toolCall2 = toolCall;
            try {
                c12352.L$0 = toolCall2;
                origin2 = origin;
                try {
                    c12352.L$1 = origin2;
                    c12352.L$2 = followUp;
                    c12352.L$3 = verb3;
                    c12352.label = 2;
                    try {
                        objAimed = aimed(toolCall, origin, followUp, guardScope, args, zOffScreen, verb3, c12352);
                        if (objAimed == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        this.tools.release(false);
                        return objAimed;
                    } catch (AppAccessDenied e2) {
                        e = e2;
                        followUp2 = followUp;
                        verb = verb3;
                        jsonObjectBuilder = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(jsonObjectBuilder, "error", e.getCode());
                        JsonElementBuildersKt.put(jsonObjectBuilder, "message", e.getMessage());
                        JsonElementBuildersKt.put(jsonObjectBuilder, "retryable", Boxing.boxBoolean(false));
                        packageName = e.getPackageName();
                        if (packageName != null) {
                            JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, packageName);
                        }
                        jsonObjectBuild = jsonObjectBuilder.build();
                        if (origin2.getPolicy().getRecordsRefusal()) {
                            followUp2.refused(jsonObjectBuild);
                        }
                        this.recorder.result(origin2.getStep(), toolCall2.getName(), verb, jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                        ActionOutcome.Refused refused2 = new ActionOutcome.Refused(e.getCode(), jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
                        this.tools.release(false);
                        return refused2;
                    }
                } catch (AppAccessDenied e3) {
                    e = e3;
                    followUp2 = followUp;
                    verb = verb3;
                    jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                    JsonElementBuildersKt.put(jsonObjectBuilder, "error", e.getCode());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "message", e.getMessage());
                    JsonElementBuildersKt.put(jsonObjectBuilder, "retryable", Boxing.boxBoolean(false));
                    packageName = e.getPackageName();
                    if (packageName != null) {
                        JsonElementBuildersKt.put(jsonObjectBuilder, MainScreenWatch.KEY_PACKAGE, packageName);
                    }
                    jsonObjectBuild = jsonObjectBuilder.build();
                    if (origin2.getPolicy().getRecordsRefusal()) {
                        followUp2.refused(jsonObjectBuild);
                    }
                    this.recorder.result(origin2.getStep(), toolCall2.getName(), verb, jsonObjectBuild, jsonObjectBuild, null, null, 0L, origin2.getPolicy().getSource(), toolCall2.getId(), (1024 & 1024) != 0 ? 0L : 0L);
                    ActionOutcome.Refused refused3 = new ActionOutcome.Refused(e.getCode(), jsonObjectBuild, CollectionsKt.emptyList(), null, 8, null);
                    this.tools.release(false);
                    return refused3;
                }
            } catch (AppAccessDenied e4) {
                e = e4;
                origin2 = origin;
            }
        } catch (Throwable th) {
            this.tools.release(false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 27281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object aimed(com.wangzan101.mika.core.model.Part.ToolCall r52, com.wangzan101.mika.core.action.Origin r53, com.wangzan101.mika.core.action.FollowUp r54, com.wangzan101.mika.core.safety.guard.GuardScope r55, kotlinx.serialization.json.JsonObject r56, boolean r57, com.wangzan101.mika.core.tool.Verb r58, kotlin.coroutines.Continuation<? super com.wangzan101.mika.core.action.ActionOutcome> r59) {
        /*
            Method dump skipped, instruction units count: 2728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wangzan101.mika.core.action.ActionExecutor.aimed(com.wangzan101.mika.core.model.Part$ToolCall, com.wangzan101.mika.core.action.Origin, com.wangzan101.mika.core.action.FollowUp, com.wangzan101.mika.core.safety.guard.GuardScope, kotlinx.serialization.json.JsonObject, boolean, com.wangzan101.mika.core.tool.Verb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$aimed$3, reason: invalid class name */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor$aimed$3", f = "ActionExecutor.kt", i = {}, l = {177}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ long $paced;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(long j, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$paced = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$paced, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(this.$paced, this) == coroutine_suspended) {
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
    public static final Object aimed$finishAction(ActionExecutor actionExecutor, Step step, Continuation<? super ActionOutcome> continuation) {
        return BuildersKt.withContext(NonCancellable.INSTANCE, new ActionExecutor$aimed$outcome$finishAction$2(actionExecutor, step, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean aimed$lambda$8(ActionOutcome it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it instanceof ActionOutcome.Ran) && !Intrinsics.areEqual(((ActionOutcome.Ran) it).getExec().getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive((Boolean) false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001d\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)¨\u0006;"}, d2 = {"Lcom/wangzan101/mika/core/action/ActionExecutor$Step;", "", NotificationCompat.CATEGORY_CALL, "Lcom/wangzan101/mika/core/model/Part$ToolCall;", "args", "Lkotlinx/serialization/json/JsonObject;", "origin", "Lcom/wangzan101/mika/core/action/Origin;", "before", "", "Lcom/wangzan101/mika/core/safety/guard/GuardVerdict;", "writing", "", "offScreen", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "traced", "", "followUp", "Lcom/wangzan101/mika/core/action/FollowUp;", "reads", "Lcom/wangzan101/mika/core/safety/guard/GuardScope;", "preset", "Lcom/wangzan101/mika/core/tool/ToolExecution;", AppsAfterTask.KEY_NOTE, "pacedMs", "", "idleScrolls", "", "outward", "<init>", "(Lcom/wangzan101/mika/core/model/Part$ToolCall;Lkotlinx/serialization/json/JsonObject;Lcom/wangzan101/mika/core/action/Origin;Ljava/util/List;ZZLcom/wangzan101/mika/core/tool/Verb;Ljava/lang/String;Lcom/wangzan101/mika/core/action/FollowUp;Lcom/wangzan101/mika/core/safety/guard/GuardScope;Lcom/wangzan101/mika/core/tool/ToolExecution;Lkotlinx/serialization/json/JsonObject;JIZ)V", "getCall", "()Lcom/wangzan101/mika/core/model/Part$ToolCall;", "getArgs", "()Lkotlinx/serialization/json/JsonObject;", "getOrigin", "()Lcom/wangzan101/mika/core/action/Origin;", "getBefore", "()Ljava/util/List;", "getWriting", "()Z", "getOffScreen", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "getTraced", "()Ljava/lang/String;", "getFollowUp", "()Lcom/wangzan101/mika/core/action/FollowUp;", "getReads", "()Lcom/wangzan101/mika/core/safety/guard/GuardScope;", "getPreset", "()Lcom/wangzan101/mika/core/tool/ToolExecution;", "getNote", "getPacedMs", "()J", "getIdleScrolls", "()I", "getOutward", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Step {
        private final JsonObject args;
        private final List<GuardVerdict> before;
        private final Part.ToolCall call;
        private final FollowUp followUp;
        private final int idleScrolls;
        private final JsonObject note;
        private final boolean offScreen;
        private final Origin origin;
        private final boolean outward;
        private final long pacedMs;
        private final ToolExecution preset;
        private final GuardScope reads;
        private final String traced;
        private final Verb verb;
        private final boolean writing;

        public Step(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, boolean z, boolean z2, Verb verb, String str, FollowUp followUp, GuardScope guardScope, ToolExecution toolExecution, JsonObject jsonObject, long j, int i, boolean z3) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(before, "before");
            Intrinsics.checkNotNullParameter(followUp, "followUp");
            this.call = call;
            this.args = args;
            this.origin = origin;
            this.before = before;
            this.writing = z;
            this.offScreen = z2;
            this.verb = verb;
            this.traced = str;
            this.followUp = followUp;
            this.reads = guardScope;
            this.preset = toolExecution;
            this.note = jsonObject;
            this.pacedMs = j;
            this.idleScrolls = i;
            this.outward = z3;
        }

        public /* synthetic */ Step(Part.ToolCall toolCall, JsonObject jsonObject, Origin origin, List list, boolean z, boolean z2, Verb verb, String str, FollowUp followUp, GuardScope guardScope, ToolExecution toolExecution, JsonObject jsonObject2, long j, int i, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(toolCall, jsonObject, origin, list, z, z2, verb, str, followUp, guardScope, (i2 & 1024) != 0 ? null : toolExecution, (i2 & 2048) != 0 ? null : jsonObject2, (i2 & 4096) != 0 ? 0L : j, (i2 & 8192) != 0 ? 0 : i, (i2 & 16384) != 0 ? false : z3);
        }

        public final JsonObject getArgs() {
            return this.args;
        }

        public final List<GuardVerdict> getBefore() {
            return this.before;
        }

        public final Part.ToolCall getCall() {
            return this.call;
        }

        public final Origin getOrigin() {
            return this.origin;
        }

        public final boolean getWriting() {
            return this.writing;
        }

        public final FollowUp getFollowUp() {
            return this.followUp;
        }

        public final boolean getOffScreen() {
            return this.offScreen;
        }

        public final GuardScope getReads() {
            return this.reads;
        }

        public final String getTraced() {
            return this.traced;
        }

        public final Verb getVerb() {
            return this.verb;
        }

        public final ToolExecution getPreset() {
            return this.preset;
        }

        public final JsonObject getNote() {
            return this.note;
        }

        public final long getPacedMs() {
            return this.pacedMs;
        }

        public final int getIdleScrolls() {
            return this.idleScrolls;
        }

        public final boolean getOutward() {
            return this.outward;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0388  */
    /* JADX WARN: Code duplicated, block: B:101:0x038b  */
    /* JADX WARN: Code duplicated, block: B:103:0x038e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0395  */
    /* JADX WARN: Code duplicated, block: B:108:0x0398  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:113:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:124:0x03de  */
    /* JADX WARN: Code duplicated, block: B:126:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:129:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:131:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:132:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0409  */
    /* JADX WARN: Code duplicated, block: B:136:0x043f  */
    /* JADX WARN: Code duplicated, block: B:139:0x044f  */
    /* JADX WARN: Code duplicated, block: B:142:0x045d  */
    /* JADX WARN: Code duplicated, block: B:144:0x046d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0473  */
    /* JADX WARN: Code duplicated, block: B:147:0x0478  */
    /* JADX WARN: Code duplicated, block: B:150:0x048c  */
    /* JADX WARN: Code duplicated, block: B:151:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:154:0x04de  */
    /* JADX WARN: Code duplicated, block: B:155:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:164:0x054b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:0x054c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0566  */
    /* JADX WARN: Code duplicated, block: B:173:0x057f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0599  */
    /* JADX WARN: Code duplicated, block: B:184:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:186:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:188:0x05af  */
    /* JADX WARN: Code duplicated, block: B:189:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:191:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:193:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:195:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:197:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:198:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:200:0x05db  */
    /* JADX WARN: Code duplicated, block: B:201:0x05e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:206:0x0622  */
    /* JADX WARN: Code duplicated, block: B:217:0x068c  */
    /* JADX WARN: Code duplicated, block: B:220:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:223:0x06cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:229:0x0725 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:230:0x0726  */
    /* JADX WARN: Code duplicated, block: B:232:0x073e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0755  */
    /* JADX WARN: Code duplicated, block: B:238:0x078c  */
    /* JADX WARN: Code duplicated, block: B:239:0x078f  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:57:0x0206  */
    /* JADX WARN: Code duplicated, block: B:58:0x0209  */
    /* JADX WARN: Code duplicated, block: B:61:0x0215  */
    /* JADX WARN: Code duplicated, block: B:64:0x0245  */
    /* JADX WARN: Code duplicated, block: B:65:0x028b  */
    /* JADX WARN: Code duplicated, block: B:71:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:87:0x0327 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0328  */
    /* JADX WARN: Code duplicated, block: B:91:0x033c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0340  */
    /* JADX WARN: Code duplicated, block: B:94:0x0353  */
    /* JADX WARN: Code duplicated, block: B:96:0x0358  */
    /* JADX WARN: Code duplicated, block: B:97:0x035d  */
    public final Object ran(Step step, Continuation<? super ActionOutcome> continuation) {
        C12311 c12311;
        Part.ToolCall call;
        OriginPolicy policy;
        int step2;
        ArrayList arrayList;
        SubActions actionExecutor$ran$sub$1;
        long jNow;
        int i;
        int iLedgerMark;
        ToolExecution preset;
        int i2;
        long j;
        JsonObject jsonObjectExhausted;
        JsonObject note;
        ToolExecution toolExecutionWith$default;
        ToolExecution toolExecutionWith$default2;
        ToolExecution toolExecution;
        boolean z;
        long jNow2;
        long j2;
        Part.ToolCall toolCall;
        Step step3;
        int i3;
        ToolExecution toolExecutionWith$default3;
        ToolExecution toolExecution2;
        Interfaces interfaces;
        AgentTool agentToolDeclared$core;
        ToolExecution toolExecution3;
        List list;
        List mutableList;
        List list2;
        List<GuardVerdict> listResult$default;
        Object obj;
        JsonObject jsonObject;
        JsonArray screenElements;
        long progressVersion;
        Long lElementsHash;
        OriginPolicy originPolicy;
        OriginPolicy originPolicy2;
        int i4;
        long j3;
        Object objPresent;
        Object obj2;
        Step step4;
        List list3;
        int i5;
        Part.ToolCall toolCall2;
        OriginPolicy originPolicy3;
        long j4;
        Long lElementsHash2;
        long jResultFingerprint;
        long progressVersion2;
        List<GuardVerdict> list4;
        Object obj3;
        Object obj4;
        JsonPrimitive jsonPrimitive;
        String content;
        OffScreenGuard offScreenGuard;
        ToolExecution exec;
        JsonObject content2;
        byte[] bArr;
        int i6;
        Integer numBoxInt;
        Integer num;
        RunEvent.Activity activityOf;
        byte[] bArr2;
        List list5;
        ToolExecution toolExecution4;
        long j5;
        JsonObject jsonObject2;
        ScreenSnapshot screenSnapshot;
        long j6;
        Integer num2;
        Object obj5;
        byte[] bArr3;
        ToolExecution toolExecution5;
        Integer num3;
        Step step5;
        long j7;
        JsonObject jsonObject3;
        PlaybackCapture playback;
        byte[] image;
        byte[] bArr4;
        byte[] bArr5;
        Function3<Verb, JsonObject, ToolExecution, Unit> function3;
        String traced;
        Integer num4;
        Step step6 = step;
        if (continuation instanceof C12311) {
            c12311 = (C12311) continuation;
            if ((c12311.label & Integer.MIN_VALUE) != 0) {
                c12311.label -= Integer.MIN_VALUE;
            } else {
                c12311 = new C12311(continuation);
            }
        } else {
            c12311 = new C12311(continuation);
        }
        C12311 c12312 = c12311;
        Object objResolve = c12312.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = c12312.label;
        if (i7 == 0) {
            ResultKt.throwOnFailure(objResolve);
            call = step.getCall();
            policy = step.getOrigin().getPolicy();
            step2 = step.getOrigin().getStep();
            arrayList = new ArrayList();
            if (this.tools.composite(call.getName())) {
                Origin.Script script = new Origin.Script(step2);
                actionExecutor$ran$sub$1 = new ActionExecutor$ran$sub$1(this, script, script.getPolicy().getIsolatedReads() ? new GuardScope(false) : null, arrayList);
            } else {
                actionExecutor$ran$sub$1 = null;
            }
            jNow = this.recorder.now();
            i = (this.tools.declaredRisk(call.getName()) == com.wangzan101.mika.core.tool.Risk.Read || !(step.getOffScreen() || ClassifiedRisk.INSTANCE.changesState(step.getVerb()))) ? 0 : 1;
            iLedgerMark = this.tools.ledgerMark();
            preset = step.getPreset();
            if (preset == null) {
                OffScreenGuard offScreenGuard2 = this.offScreen;
                preset = (offScreenGuard2 == null || (jsonObjectExhausted = offScreenGuard2.exhausted(call.getName())) == null) ? null : new ToolExecution(jsonObjectExhausted, null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
                if (preset == null) {
                    c12312.L$0 = step6;
                    c12312.L$1 = call;
                    c12312.L$2 = policy;
                    c12312.L$3 = arrayList;
                    c12312.I$0 = step2;
                    c12312.J$0 = jNow;
                    c12312.I$1 = i;
                    c12312.I$2 = iLedgerMark;
                    c12312.label = 1;
                    Object objExecute = execute(step6, actionExecutor$ran$sub$1, c12312);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objResolve = objExecute;
                    i2 = i;
                    j = jNow;
                }
            }
            note = step6.getNote();
            if (note != null) {
                toolExecutionWith$default3 = ToolExecution.with$default(preset, new JsonObject(MapsKt.plus(preset.getContent(), note)), null, null, null, null, null, null, null, null, 0L, null, null, 4094, null);
                if (toolExecutionWith$default3 == null) {
                    toolExecutionWith$default = preset;
                } else {
                    toolExecutionWith$default = toolExecutionWith$default3;
                }
            } else {
                toolExecutionWith$default = preset;
            }
            if (step6.getPacedMs() > 0) {
                toolExecutionWith$default = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, null, null, null, null, null, toolExecutionWith$default.getWaitMs() + step6.getPacedMs(), null, null, 3583, null);
            }
            toolExecutionWith$default2 = toolExecutionWith$default;
            if (step6.getIdleScrolls() > 0) {
                toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default2, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default2.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step6.getIdleScrolls()))))), null, null, null, null, 0L, null, null, 4079, null);
            }
            toolExecution = toolExecutionWith$default2;
            if (Intrinsics.areEqual(toolExecution.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false))) || Intrinsics.areEqual(toolExecution.getChanged(), Boxing.boxBoolean(true))) {
                z = false;
            } else {
                z = true;
            }
            if (i != 0 && step6.getPreset() == null && !z) {
                this.recorder.noteChange(iLedgerMark);
            }
            jNow2 = this.recorder.now() - jNow;
            FollowUp followUp = step6.getFollowUp();
            c12312.L$0 = step6;
            c12312.L$1 = call;
            c12312.L$2 = policy;
            c12312.L$3 = arrayList;
            c12312.I$0 = step2;
            c12312.J$0 = jNow2;
            c12312.label = 2;
            objResolve = followUp.resolve(toolExecution, c12312);
            coroutine_suspended = coroutine_suspended;
            if (objResolve == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = jNow2;
            toolCall = call;
            int i8 = step2;
            step3 = step6;
            i3 = i8;
            toolExecution2 = (ToolExecution) objResolve;
            if (toolExecution2 == null) {
                return new ActionOutcome.Cancelled(step3.getBefore());
            }
            interfaces = ScreenContextKt.getInterfaces(this.tools);
            agentToolDeclared$core = this.tools.declared$core(toolCall.getName());
            c12312.L$0 = step3;
            c12312.L$1 = toolCall;
            c12312.L$2 = policy;
            c12312.L$3 = arrayList;
            c12312.L$4 = toolExecution2;
            c12312.I$0 = i3;
            c12312.J$0 = j2;
            c12312.label = 3;
            if (interfaces.checkAppAccess(agentToolDeclared$core, true, c12312) == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list6 = arrayList;
            toolExecution3 = toolExecution2;
            list = list6;
            mutableList = CollectionsKt.toMutableList((Collection) list);
            list2 = mutableList;
            if (step3.getOffScreen()) {
                offScreenGuard = this.offScreen;
                if (offScreenGuard != null) {
                    listResult$default = offScreenGuard.result(toolCall.getName(), step3.getArgs(), toolExecution3.getContent());
                } else {
                    listResult$default = null;
                }
                if (listResult$default == null) {
                    listResult$default = CollectionsKt.emptyList();
                }
            } else {
                coroutine_suspended = coroutine_suspended;
                listResult$default = OperationGuards.result$default(this.guards, toolCall.getName(), toolExecution3.getContent(), false, 4, null);
            }
            CollectionsKt.addAll(list2, listResult$default);
            obj = toolExecution3.getContent().get("effect");
            if (obj instanceof JsonObject) {
                jsonObject = (JsonObject) obj;
            } else {
                jsonObject = null;
            }
            if (jsonObject == null) {
                j2 = j2;
            } else {
                if (step3.getOffScreen()) {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    obj4 = jsonObject.get((Object) "kind");
                    if (obj4 instanceof JsonPrimitive) {
                        jsonPrimitive = (JsonPrimitive) obj4;
                    } else {
                        jsonPrimitive = null;
                    }
                    if (jsonPrimitive != null) {
                        j2 = j2;
                    } else {
                        j2 = j2;
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    j2 = j2;
                }
            }
            screenElements = toolExecution3.getScreenElements();
            if (screenElements == null) {
                obj3 = toolExecution3.getContent().get("elements");
                if (obj3 instanceof JsonArray) {
                    screenElements = (JsonArray) obj3;
                } else {
                    screenElements = null;
                }
            }
            progressVersion = this.guards.getProgressVersion();
            lElementsHash = FingerprintsKt.elementsHash(screenElements);
            if (lElementsHash != null) {
                originPolicy = policy;
                CollectionsKt.addAll(list2, this.guards.frame(i3 + ":" + toolCall.getId(), lElementsHash.longValue()));
                Unit unit2 = Unit.INSTANCE;
            } else {
                originPolicy = policy;
            }
            if (this.guards.getProgressVersion() != progressVersion) {
                CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        return Boolean.valueOf(ActionExecutor.ran$lambda$18((GuardVerdict) obj6));
                    }
                });
            }
            if (!step3.getOffScreen()) {
                if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step3.getVerb())) {
                    lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                    if (lElementsHash2 != null) {
                        jResultFingerprint = lElementsHash2.longValue();
                    } else {
                        jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                    }
                    progressVersion2 = this.guards.getProgressVersion();
                    if (step3.getReads() != null) {
                        list4 = this.guards.read(toolCall.getName(), this.guards.firstSeen(jResultFingerprint, step3.getReads()), step3.getReads(), Boxing.boxLong(jResultFingerprint));
                    } else {
                        list4 = OperationGuards.read$default(this.guards, toolCall.getName(), OperationGuards.firstSeen$default(this.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                    }
                    CollectionsKt.addAll(list2, list4);
                    if (this.guards.getProgressVersion() != progressVersion2) {
                        CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                return Boolean.valueOf(ActionExecutor.ran$lambda$19((GuardVerdict) obj6));
                            }
                        });
                    }
                } else if (step3.getWriting()) {
                    this.guards.pageChanged();
                }
            }
            FollowUp followUp2 = step3.getFollowUp();
            List<GuardVerdict> listPlus = CollectionsKt.plus((Collection) step3.getBefore(), (Iterable) mutableList);
            c12312 = c12312;
            c12312.L$0 = step3;
            c12312.L$1 = toolCall;
            originPolicy2 = originPolicy;
            c12312.L$2 = originPolicy2;
            c12312.L$3 = mutableList;
            c12312.L$4 = null;
            i4 = i3;
            c12312.I$0 = i4;
            j3 = j2;
            c12312.J$0 = j3;
            c12312.label = 4;
            objPresent = followUp2.present(toolExecution3, listPlus, c12312);
            obj2 = coroutine_suspended;
            if (objPresent == obj2) {
                return obj2;
            }
            step4 = step3;
            list3 = mutableList;
            objResolve = objPresent;
            i5 = i4;
            toolCall2 = toolCall;
            originPolicy3 = originPolicy2;
            j4 = j3;
            Presented presented = (Presented) objResolve;
            exec = presented.getExec();
            content2 = presented.getContent();
            if (!step4.getOffScreen()) {
                function3.invoke(step4.getVerb(), step4.getArgs(), exec);
                Unit unit3 = Unit.INSTANCE;
            }
            if (originPolicy3.getFrames() == Frames.Caller) {
                bArr = null;
            } else {
                bArr = null;
            }
            i6 = WhenMappings.$EnumSwitchMapping$0[originPolicy3.getFrames().ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    image = exec.getImage();
                    if (image == null) {
                        image = exec.getFrame();
                    }
                    if (image != null) {
                        bArr4 = image;
                        if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                            bArr5 = null;
                        } else {
                            bArr5 = bArr4;
                        }
                        if (bArr5 != null) {
                            numBoxInt = this.recorder.saveFrame(bArr5);
                            num = numBoxInt;
                        }
                    }
                } else if (i6 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                num = null;
            } else if (bArr != null) {
                numBoxInt = Boxing.boxInt(this.recorder.nextShot());
                num = numBoxInt;
            } else {
                num = null;
            }
            this.recorder.result(i5, toolCall2.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), num, j4, originPolicy3.getSource(), toolCall2.getId(), exec.getWaitMs());
            if (!this.recorder.getSavesScreens()) {
            }
            activityOf = ActivityRecord.INSTANCE.of(this.tools, toolCall2.getName(), step4.getArgs(), exec, i5, originPolicy3.getSource(), toolCall2.getId(), this.recorder.now(), step4.getOutward());
            if (activityOf != null) {
                this.recorder.event(activityOf);
                Unit unit4 = Unit.INSTANCE;
            }
            if (originPolicy3.getFrames() == Frames.WhenChanged) {
                this.recorder.event(new RunEvent.Media(this.recorder.now(), num.intValue(), i5, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
            }
            if (originPolicy3.getRouteTargets()) {
                Verb verb = step4.getVerb();
                Origin origin = step4.getOrigin();
                c12312.L$0 = step4;
                c12312.L$1 = toolCall2;
                c12312.L$2 = list3;
                c12312.L$3 = exec;
                c12312.L$4 = content2;
                c12312.L$5 = bArr;
                c12312.L$6 = num;
                j6 = j4;
                c12312.J$0 = j6;
                c12312.label = 5;
                num2 = num;
                objResolve = routeTarget(toolCall2, verb, origin, exec, c12312);
                obj5 = obj2;
                if (objResolve == obj5) {
                    return obj5;
                }
                bArr3 = bArr;
                toolExecution5 = exec;
                num3 = num2;
                step5 = step4;
                j7 = j6;
                jsonObject3 = content2;
                screenSnapshot = (ScreenSnapshot) objResolve;
                j5 = j7;
                bArr2 = bArr3;
                step4 = step5;
                jsonObject2 = jsonObject3;
                toolExecution4 = toolExecution5;
                list5 = list3;
                num = num3;
            } else {
                bArr2 = bArr;
                list5 = list3;
                toolExecution4 = exec;
                j5 = j4;
                jsonObject2 = content2;
                screenSnapshot = null;
            }
            traced = step4.getTraced();
            if (traced != null) {
                this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                Unit unit5 = Unit.INSTANCE;
            }
            List<GuardVerdict> before = step4.getBefore();
            if (bArr2 != null) {
                num4 = num;
            } else {
                num4 = null;
            }
            return new ActionOutcome.Ran(toolExecution4, before, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
        }
        if (i7 == 1) {
            int i9 = c12312.I$2;
            i2 = c12312.I$1;
            j = c12312.J$0;
            step2 = c12312.I$0;
            arrayList = (List) c12312.L$3;
            policy = (OriginPolicy) c12312.L$2;
            call = (Part.ToolCall) c12312.L$1;
            Step step7 = (Step) c12312.L$0;
            ResultKt.throwOnFailure(objResolve);
            iLedgerMark = i9;
            step6 = step7;
        } else {
            if (i7 == 2) {
                j2 = c12312.J$0;
                i3 = c12312.I$0;
                List list7 = (List) c12312.L$3;
                OriginPolicy originPolicy4 = (OriginPolicy) c12312.L$2;
                Part.ToolCall toolCall3 = (Part.ToolCall) c12312.L$1;
                Step step8 = (Step) c12312.L$0;
                ResultKt.throwOnFailure(objResolve);
                arrayList = list7;
                toolCall = toolCall3;
                policy = originPolicy4;
                step3 = step8;
                toolExecution2 = (ToolExecution) objResolve;
                if (toolExecution2 == null) {
                    return new ActionOutcome.Cancelled(step3.getBefore());
                }
                interfaces = ScreenContextKt.getInterfaces(this.tools);
                agentToolDeclared$core = this.tools.declared$core(toolCall.getName());
                c12312.L$0 = step3;
                c12312.L$1 = toolCall;
                c12312.L$2 = policy;
                c12312.L$3 = arrayList;
                c12312.L$4 = toolExecution2;
                c12312.I$0 = i3;
                c12312.J$0 = j2;
                c12312.label = 3;
                if (interfaces.checkAppAccess(agentToolDeclared$core, true, c12312) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List list8 = arrayList;
                toolExecution3 = toolExecution2;
                list = list8;
                mutableList = CollectionsKt.toMutableList((Collection) list);
                list2 = mutableList;
                if (step3.getOffScreen()) {
                    offScreenGuard = this.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(toolCall.getName(), step3.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    coroutine_suspended = coroutine_suspended;
                    listResult$default = OperationGuards.result$default(this.guards, toolCall.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list2, listResult$default);
                obj = toolExecution3.getContent().get("effect");
                if (obj instanceof JsonObject) {
                    jsonObject = (JsonObject) obj;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step3.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj4 = jsonObject.get((Object) "kind");
                        if (obj4 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj4;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null) {
                            j2 = j2;
                        } else {
                            j2 = j2;
                        }
                        Unit unit6 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj3 = toolExecution3.getContent().get("elements");
                    if (obj3 instanceof JsonArray) {
                        screenElements = (JsonArray) obj3;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = this.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    originPolicy = policy;
                    CollectionsKt.addAll(list2, this.guards.frame(i3 + ":" + toolCall.getId(), lElementsHash.longValue()));
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    originPolicy = policy;
                }
                if (this.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$18((GuardVerdict) obj6));
                        }
                    });
                }
                if (!step3.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step3.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = this.guards.getProgressVersion();
                        if (step3.getReads() != null) {
                            list4 = this.guards.read(toolCall.getName(), this.guards.firstSeen(jResultFingerprint, step3.getReads()), step3.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(this.guards, toolCall.getName(), OperationGuards.firstSeen$default(this.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list2, list4);
                        if (this.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj6) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$19((GuardVerdict) obj6));
                                }
                            });
                        }
                    } else if (step3.getWriting()) {
                        this.guards.pageChanged();
                    }
                }
                FollowUp followUp3 = step3.getFollowUp();
                List<GuardVerdict> listPlus2 = CollectionsKt.plus((Collection) step3.getBefore(), (Iterable) mutableList);
                c12312 = c12312;
                c12312.L$0 = step3;
                c12312.L$1 = toolCall;
                originPolicy2 = originPolicy;
                c12312.L$2 = originPolicy2;
                c12312.L$3 = mutableList;
                c12312.L$4 = null;
                i4 = i3;
                c12312.I$0 = i4;
                j3 = j2;
                c12312.J$0 = j3;
                c12312.label = 4;
                objPresent = followUp3.present(toolExecution3, listPlus2, c12312);
                obj2 = coroutine_suspended;
                if (objPresent == obj2) {
                    return obj2;
                }
                step4 = step3;
                list3 = mutableList;
                objResolve = objPresent;
                i5 = i4;
                toolCall2 = toolCall;
                originPolicy3 = originPolicy2;
                j4 = j3;
                Presented presented2 = (Presented) objResolve;
                exec = presented2.getExec();
                content2 = presented2.getContent();
                if (!step4.getOffScreen()) {
                    function3.invoke(step4.getVerb(), step4.getArgs(), exec);
                    Unit unit8 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.Caller) {
                    bArr = null;
                } else {
                    bArr = null;
                }
                i6 = WhenMappings.$EnumSwitchMapping$0[originPolicy3.getFrames().ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        image = exec.getImage();
                        if (image == null) {
                            image = exec.getFrame();
                        }
                        if (image != null) {
                            bArr4 = image;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                bArr5 = bArr4;
                            } else {
                                bArr5 = null;
                            }
                            if (bArr5 != null) {
                                numBoxInt = this.recorder.saveFrame(bArr5);
                                num = numBoxInt;
                            }
                        }
                    } else if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    num = null;
                } else if (bArr != null) {
                    numBoxInt = Boxing.boxInt(this.recorder.nextShot());
                    num = numBoxInt;
                } else {
                    num = null;
                }
                this.recorder.result(i5, toolCall2.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), num, j4, originPolicy3.getSource(), toolCall2.getId(), exec.getWaitMs());
                if (!this.recorder.getSavesScreens()) {
                }
                activityOf = ActivityRecord.INSTANCE.of(this.tools, toolCall2.getName(), step4.getArgs(), exec, i5, originPolicy3.getSource(), toolCall2.getId(), this.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    this.recorder.event(activityOf);
                    Unit unit9 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.WhenChanged) {
                    this.recorder.event(new RunEvent.Media(this.recorder.now(), num.intValue(), i5, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
                }
                if (originPolicy3.getRouteTargets()) {
                    Verb verb2 = step4.getVerb();
                    Origin origin2 = step4.getOrigin();
                    c12312.L$0 = step4;
                    c12312.L$1 = toolCall2;
                    c12312.L$2 = list3;
                    c12312.L$3 = exec;
                    c12312.L$4 = content2;
                    c12312.L$5 = bArr;
                    c12312.L$6 = num;
                    j6 = j4;
                    c12312.J$0 = j6;
                    c12312.label = 5;
                    num2 = num;
                    objResolve = routeTarget(toolCall2, verb2, origin2, exec, c12312);
                    obj5 = obj2;
                    if (objResolve == obj5) {
                        return obj5;
                    }
                    bArr3 = bArr;
                    toolExecution5 = exec;
                    num3 = num2;
                    step5 = step4;
                    j7 = j6;
                    jsonObject3 = content2;
                } else {
                    bArr2 = bArr;
                    list5 = list3;
                    toolExecution4 = exec;
                    j5 = j4;
                    jsonObject2 = content2;
                    screenSnapshot = null;
                }
                traced = step4.getTraced();
                if (traced != null) {
                    this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit10 = Unit.INSTANCE;
                }
                List<GuardVerdict> before2 = step4.getBefore();
                if (bArr2 != null) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                return new ActionOutcome.Ran(toolExecution4, before2, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
            }
            if (i7 == 3) {
                j2 = c12312.J$0;
                i3 = c12312.I$0;
                toolExecution3 = (ToolExecution) c12312.L$4;
                List list9 = (List) c12312.L$3;
                OriginPolicy originPolicy5 = (OriginPolicy) c12312.L$2;
                toolCall = (Part.ToolCall) c12312.L$1;
                step3 = (Step) c12312.L$0;
                ResultKt.throwOnFailure(objResolve);
                list = list9;
                policy = originPolicy5;
                mutableList = CollectionsKt.toMutableList((Collection) list);
                list2 = mutableList;
                if (step3.getOffScreen()) {
                    offScreenGuard = this.offScreen;
                    if (offScreenGuard != null) {
                        listResult$default = offScreenGuard.result(toolCall.getName(), step3.getArgs(), toolExecution3.getContent());
                    } else {
                        listResult$default = null;
                    }
                    if (listResult$default == null) {
                        listResult$default = CollectionsKt.emptyList();
                    }
                } else {
                    coroutine_suspended = coroutine_suspended;
                    listResult$default = OperationGuards.result$default(this.guards, toolCall.getName(), toolExecution3.getContent(), false, 4, null);
                }
                CollectionsKt.addAll(list2, listResult$default);
                obj = toolExecution3.getContent().get("effect");
                if (obj instanceof JsonObject) {
                    jsonObject = (JsonObject) obj;
                } else {
                    jsonObject = null;
                }
                if (jsonObject == null) {
                    j2 = j2;
                } else {
                    if (step3.getOffScreen()) {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        obj4 = jsonObject.get((Object) "kind");
                        if (obj4 instanceof JsonPrimitive) {
                            jsonPrimitive = (JsonPrimitive) obj4;
                        } else {
                            jsonPrimitive = null;
                        }
                        if (jsonPrimitive != null || (content = jsonPrimitive.getContent()) == null) {
                            j2 = j2;
                        } else {
                            OperationGuards operationGuards = this.guards;
                            Object obj6 = jsonObject.get((Object) "treeBlind");
                            JsonPrimitive jsonPrimitive2 = obj6 instanceof JsonPrimitive ? (JsonPrimitive) obj6 : null;
                            CollectionsKt.addAll(list2, operationGuards.effect(content, jsonPrimitive2 != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive2), Boxing.boxBoolean(true)) : false));
                        }
                        Unit unit11 = Unit.INSTANCE;
                    } else {
                        j2 = j2;
                    }
                }
                screenElements = toolExecution3.getScreenElements();
                if (screenElements == null) {
                    obj3 = toolExecution3.getContent().get("elements");
                    if (obj3 instanceof JsonArray) {
                        screenElements = (JsonArray) obj3;
                    } else {
                        screenElements = null;
                    }
                }
                progressVersion = this.guards.getProgressVersion();
                lElementsHash = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash != null) {
                    originPolicy = policy;
                    CollectionsKt.addAll(list2, this.guards.frame(i3 + ":" + toolCall.getId(), lElementsHash.longValue()));
                    Unit unit12 = Unit.INSTANCE;
                } else {
                    originPolicy = policy;
                }
                if (this.guards.getProgressVersion() != progressVersion) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$18((GuardVerdict) obj7));
                        }
                    });
                }
                if (!step3.getOffScreen()) {
                    if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step3.getVerb())) {
                        lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                        if (lElementsHash2 != null) {
                            jResultFingerprint = lElementsHash2.longValue();
                        } else {
                            jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                        }
                        progressVersion2 = this.guards.getProgressVersion();
                        if (step3.getReads() != null) {
                            list4 = this.guards.read(toolCall.getName(), this.guards.firstSeen(jResultFingerprint, step3.getReads()), step3.getReads(), Boxing.boxLong(jResultFingerprint));
                        } else {
                            list4 = OperationGuards.read$default(this.guards, toolCall.getName(), OperationGuards.firstSeen$default(this.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                        }
                        CollectionsKt.addAll(list2, list4);
                        if (this.guards.getProgressVersion() != progressVersion2) {
                            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    return Boolean.valueOf(ActionExecutor.ran$lambda$19((GuardVerdict) obj7));
                                }
                            });
                        }
                    } else if (step3.getWriting() && !Intrinsics.areEqual(toolExecution3.getChanged(), Boxing.boxBoolean(false)) && Intrinsics.areEqual(toolExecution3.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                        this.guards.pageChanged();
                    }
                }
                FollowUp followUp4 = step3.getFollowUp();
                List<GuardVerdict> listPlus3 = CollectionsKt.plus((Collection) step3.getBefore(), (Iterable) mutableList);
                c12312 = c12312;
                c12312.L$0 = step3;
                c12312.L$1 = toolCall;
                originPolicy2 = originPolicy;
                c12312.L$2 = originPolicy2;
                c12312.L$3 = mutableList;
                c12312.L$4 = null;
                i4 = i3;
                c12312.I$0 = i4;
                j3 = j2;
                c12312.J$0 = j3;
                c12312.label = 4;
                objPresent = followUp4.present(toolExecution3, listPlus3, c12312);
                obj2 = coroutine_suspended;
                if (objPresent == obj2) {
                    return obj2;
                }
                step4 = step3;
                list3 = mutableList;
                objResolve = objPresent;
                i5 = i4;
                toolCall2 = toolCall;
                originPolicy3 = originPolicy2;
                j4 = j3;
                Presented presented3 = (Presented) objResolve;
                exec = presented3.getExec();
                content2 = presented3.getContent();
                if (!step4.getOffScreen()) {
                    function3.invoke(step4.getVerb(), step4.getArgs(), exec);
                    Unit unit13 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.Caller) {
                    bArr = null;
                } else {
                    bArr = null;
                }
                i6 = WhenMappings.$EnumSwitchMapping$0[originPolicy3.getFrames().ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        image = exec.getImage();
                        if (image == null) {
                            image = exec.getFrame();
                        }
                        if (image != null) {
                            bArr4 = image;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                bArr5 = bArr4;
                            } else {
                                bArr5 = null;
                            }
                            if (bArr5 != null) {
                                numBoxInt = this.recorder.saveFrame(bArr5);
                                num = numBoxInt;
                            }
                        }
                    } else if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    num = null;
                } else if (bArr != null) {
                    numBoxInt = Boxing.boxInt(this.recorder.nextShot());
                    num = numBoxInt;
                } else {
                    num = null;
                }
                this.recorder.result(i5, toolCall2.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), num, j4, originPolicy3.getSource(), toolCall2.getId(), exec.getWaitMs());
                if (!this.recorder.getSavesScreens()) {
                }
                activityOf = ActivityRecord.INSTANCE.of(this.tools, toolCall2.getName(), step4.getArgs(), exec, i5, originPolicy3.getSource(), toolCall2.getId(), this.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    this.recorder.event(activityOf);
                    Unit unit14 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.WhenChanged) {
                    this.recorder.event(new RunEvent.Media(this.recorder.now(), num.intValue(), i5, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
                }
                if (originPolicy3.getRouteTargets()) {
                    Verb verb3 = step4.getVerb();
                    Origin origin3 = step4.getOrigin();
                    c12312.L$0 = step4;
                    c12312.L$1 = toolCall2;
                    c12312.L$2 = list3;
                    c12312.L$3 = exec;
                    c12312.L$4 = content2;
                    c12312.L$5 = bArr;
                    c12312.L$6 = num;
                    j6 = j4;
                    c12312.J$0 = j6;
                    c12312.label = 5;
                    num2 = num;
                    objResolve = routeTarget(toolCall2, verb3, origin3, exec, c12312);
                    obj5 = obj2;
                    if (objResolve == obj5) {
                        return obj5;
                    }
                    bArr3 = bArr;
                    toolExecution5 = exec;
                    num3 = num2;
                    step5 = step4;
                    j7 = j6;
                    jsonObject3 = content2;
                } else {
                    bArr2 = bArr;
                    list5 = list3;
                    toolExecution4 = exec;
                    j5 = j4;
                    jsonObject2 = content2;
                    screenSnapshot = null;
                }
                traced = step4.getTraced();
                if (traced != null) {
                    this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit15 = Unit.INSTANCE;
                }
                List<GuardVerdict> before3 = step4.getBefore();
                if (bArr2 != null) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                return new ActionOutcome.Ran(toolExecution4, before3, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
            }
            if (i7 == 4) {
                j4 = c12312.J$0;
                i5 = c12312.I$0;
                List list10 = (List) c12312.L$3;
                originPolicy3 = (OriginPolicy) c12312.L$2;
                Part.ToolCall toolCall4 = (Part.ToolCall) c12312.L$1;
                step4 = (Step) c12312.L$0;
                ResultKt.throwOnFailure(objResolve);
                list3 = list10;
                toolCall2 = toolCall4;
                obj2 = coroutine_suspended;
                Presented presented4 = (Presented) objResolve;
                exec = presented4.getExec();
                content2 = presented4.getContent();
                if (!step4.getOffScreen() && (function3 = this.onScreenAction) != null) {
                    function3.invoke(step4.getVerb(), step4.getArgs(), exec);
                    Unit unit16 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.Caller || step4.getVerb() == Verb.ViewPastScreens || step4.getOffScreen()) {
                    bArr = null;
                } else {
                    byte[] image2 = exec.getImage();
                    if (image2 == null) {
                        image2 = exec.getFrame();
                    }
                    bArr = image2;
                }
                i6 = WhenMappings.$EnumSwitchMapping$0[originPolicy3.getFrames().ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        image = exec.getImage();
                        if (image == null) {
                            image = exec.getFrame();
                        }
                        if (image != null) {
                            bArr4 = image;
                            if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                                bArr5 = bArr4;
                            } else {
                                bArr5 = null;
                            }
                            if (bArr5 != null) {
                                numBoxInt = this.recorder.saveFrame(bArr5);
                                num = numBoxInt;
                            }
                        }
                    } else if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    num = null;
                } else if (bArr != null) {
                    numBoxInt = Boxing.boxInt(this.recorder.nextShot());
                    num = numBoxInt;
                } else {
                    num = null;
                }
                this.recorder.result(i5, toolCall2.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), num, j4, originPolicy3.getSource(), toolCall2.getId(), exec.getWaitMs());
                if (!this.recorder.getSavesScreens() && (playback = exec.getPlayback()) != null) {
                    byte[] before4 = playback.getBefore();
                    Integer numSaveFrame = before4 != null ? this.recorder.saveFrame(before4) : null;
                    byte[] after = playback.getAfter();
                    this.recorder.event(new RunEvent.TaskPlayback(this.recorder.now(), i5, toolCall2.getName(), toolCall2.getId(), numSaveFrame, after != null ? this.recorder.saveFrame(after) : null, playback.getMark(), Intrinsics.areEqual(exec.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true))), originPolicy3.getSource()));
                    Unit unit17 = Unit.INSTANCE;
                }
                activityOf = ActivityRecord.INSTANCE.of(this.tools, toolCall2.getName(), step4.getArgs(), exec, i5, originPolicy3.getSource(), toolCall2.getId(), this.recorder.now(), step4.getOutward());
                if (activityOf != null) {
                    this.recorder.event(activityOf);
                    Unit unit18 = Unit.INSTANCE;
                }
                if (originPolicy3.getFrames() == Frames.WhenChanged && num != null) {
                    this.recorder.event(new RunEvent.Media(this.recorder.now(), num.intValue(), i5, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
                }
                if (originPolicy3.getRouteTargets()) {
                    Verb verb4 = step4.getVerb();
                    Origin origin4 = step4.getOrigin();
                    c12312.L$0 = step4;
                    c12312.L$1 = toolCall2;
                    c12312.L$2 = list3;
                    c12312.L$3 = exec;
                    c12312.L$4 = content2;
                    c12312.L$5 = bArr;
                    c12312.L$6 = num;
                    j6 = j4;
                    c12312.J$0 = j6;
                    c12312.label = 5;
                    num2 = num;
                    objResolve = routeTarget(toolCall2, verb4, origin4, exec, c12312);
                    obj5 = obj2;
                    if (objResolve == obj5) {
                        return obj5;
                    }
                    bArr3 = bArr;
                    toolExecution5 = exec;
                    num3 = num2;
                    step5 = step4;
                    j7 = j6;
                    jsonObject3 = content2;
                } else {
                    bArr2 = bArr;
                    list5 = list3;
                    toolExecution4 = exec;
                    j5 = j4;
                    jsonObject2 = content2;
                    screenSnapshot = null;
                }
                traced = step4.getTraced();
                if (traced != null) {
                    this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
                    Unit unit19 = Unit.INSTANCE;
                }
                List<GuardVerdict> before5 = step4.getBefore();
                if (bArr2 != null) {
                    num4 = num;
                } else {
                    num4 = null;
                }
                return new ActionOutcome.Ran(toolExecution4, before5, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
            }
            if (i7 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j7 = c12312.J$0;
            num3 = (Integer) c12312.L$6;
            bArr3 = (byte[]) c12312.L$5;
            jsonObject3 = (JsonObject) c12312.L$4;
            toolExecution5 = (ToolExecution) c12312.L$3;
            list3 = (List) c12312.L$2;
            toolCall2 = (Part.ToolCall) c12312.L$1;
            step5 = (Step) c12312.L$0;
            ResultKt.throwOnFailure(objResolve);
        }
        screenSnapshot = (ScreenSnapshot) objResolve;
        j5 = j7;
        bArr2 = bArr3;
        step4 = step5;
        jsonObject2 = jsonObject3;
        toolExecution4 = toolExecution5;
        list5 = list3;
        num = num3;
        traced = step4.getTraced();
        if (traced != null) {
            this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
            Unit unit110 = Unit.INSTANCE;
        }
        List<GuardVerdict> before6 = step4.getBefore();
        if (bArr2 != null) {
            num4 = num;
        } else {
            num4 = null;
        }
        return new ActionOutcome.Ran(toolExecution4, before6, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
        preset = (ToolExecution) objResolve;
        i = i2;
        jNow = j;
        note = step6.getNote();
        if (note != null) {
            toolExecutionWith$default3 = ToolExecution.with$default(preset, new JsonObject(MapsKt.plus(preset.getContent(), note)), null, null, null, null, null, null, null, null, 0L, null, null, 4094, null);
            if (toolExecutionWith$default3 == null) {
                toolExecutionWith$default = preset;
            } else {
                toolExecutionWith$default = toolExecutionWith$default3;
            }
        } else {
            toolExecutionWith$default = preset;
        }
        if (step6.getPacedMs() > 0) {
            toolExecutionWith$default = ToolExecution.with$default(toolExecutionWith$default, null, null, null, null, null, null, null, null, null, toolExecutionWith$default.getWaitMs() + step6.getPacedMs(), null, null, 3583, null);
        }
        toolExecutionWith$default2 = toolExecutionWith$default;
        if (step6.getIdleScrolls() > 0) {
            toolExecutionWith$default2 = ToolExecution.with$default(toolExecutionWith$default2, null, null, null, null, new JsonObject(MapsKt.plus(toolExecutionWith$default2.getRecord(), TuplesKt.to("idleScrolls", JsonElementKt.JsonPrimitive(Boxing.boxInt(step6.getIdleScrolls()))))), null, null, null, null, 0L, null, null, 4079, null);
        }
        toolExecution = toolExecutionWith$default2;
        if (Intrinsics.areEqual(toolExecution.getContent().get("ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(false)))) {
            z = false;
        } else {
            z = false;
        }
        if (i != 0) {
            this.recorder.noteChange(iLedgerMark);
        }
        jNow2 = this.recorder.now() - jNow;
        FollowUp followUp5 = step6.getFollowUp();
        c12312.L$0 = step6;
        c12312.L$1 = call;
        c12312.L$2 = policy;
        c12312.L$3 = arrayList;
        c12312.I$0 = step2;
        c12312.J$0 = jNow2;
        c12312.label = 2;
        objResolve = followUp5.resolve(toolExecution, c12312);
        coroutine_suspended = coroutine_suspended;
        if (objResolve == coroutine_suspended) {
            return coroutine_suspended;
        }
        j2 = jNow2;
        toolCall = call;
        int i10 = step2;
        step3 = step6;
        i3 = i10;
        toolExecution2 = (ToolExecution) objResolve;
        if (toolExecution2 == null) {
            return new ActionOutcome.Cancelled(step3.getBefore());
        }
        interfaces = ScreenContextKt.getInterfaces(this.tools);
        agentToolDeclared$core = this.tools.declared$core(toolCall.getName());
        c12312.L$0 = step3;
        c12312.L$1 = toolCall;
        c12312.L$2 = policy;
        c12312.L$3 = arrayList;
        c12312.L$4 = toolExecution2;
        c12312.I$0 = i3;
        c12312.J$0 = j2;
        c12312.label = 3;
        if (interfaces.checkAppAccess(agentToolDeclared$core, true, c12312) == coroutine_suspended) {
            return coroutine_suspended;
        }
        List list11 = arrayList;
        toolExecution3 = toolExecution2;
        list = list11;
        mutableList = CollectionsKt.toMutableList((Collection) list);
        list2 = mutableList;
        if (step3.getOffScreen()) {
            offScreenGuard = this.offScreen;
            if (offScreenGuard != null) {
                listResult$default = offScreenGuard.result(toolCall.getName(), step3.getArgs(), toolExecution3.getContent());
            } else {
                listResult$default = null;
            }
            if (listResult$default == null) {
                listResult$default = CollectionsKt.emptyList();
            }
        } else {
            coroutine_suspended = coroutine_suspended;
            listResult$default = OperationGuards.result$default(this.guards, toolCall.getName(), toolExecution3.getContent(), false, 4, null);
        }
        CollectionsKt.addAll(list2, listResult$default);
        obj = toolExecution3.getContent().get("effect");
        if (obj instanceof JsonObject) {
            jsonObject = (JsonObject) obj;
        } else {
            jsonObject = null;
        }
        if (jsonObject == null) {
            j2 = j2;
        } else {
            if (step3.getOffScreen()) {
                jsonObject = null;
            }
            if (jsonObject != null) {
                obj4 = jsonObject.get((Object) "kind");
                if (obj4 instanceof JsonPrimitive) {
                    jsonPrimitive = (JsonPrimitive) obj4;
                } else {
                    jsonPrimitive = null;
                }
                if (jsonPrimitive != null) {
                    j2 = j2;
                } else {
                    j2 = j2;
                }
                Unit unit111 = Unit.INSTANCE;
            } else {
                j2 = j2;
            }
        }
        screenElements = toolExecution3.getScreenElements();
        if (screenElements == null) {
            obj3 = toolExecution3.getContent().get("elements");
            if (obj3 instanceof JsonArray) {
                screenElements = (JsonArray) obj3;
            } else {
                screenElements = null;
            }
        }
        progressVersion = this.guards.getProgressVersion();
        lElementsHash = FingerprintsKt.elementsHash(screenElements);
        if (lElementsHash != null) {
            originPolicy = policy;
            CollectionsKt.addAll(list2, this.guards.frame(i3 + ":" + toolCall.getId(), lElementsHash.longValue()));
            Unit unit112 = Unit.INSTANCE;
        } else {
            originPolicy = policy;
        }
        if (this.guards.getProgressVersion() != progressVersion) {
            CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj7) {
                    return Boolean.valueOf(ActionExecutor.ran$lambda$18((GuardVerdict) obj7));
                }
            });
        }
        if (!step3.getOffScreen()) {
            if (CollectionsKt.contains(FingerprintsKt.getPAGE_READ_VERBS(), step3.getVerb())) {
                lElementsHash2 = FingerprintsKt.elementsHash(screenElements);
                if (lElementsHash2 != null) {
                    jResultFingerprint = lElementsHash2.longValue();
                } else {
                    jResultFingerprint = FingerprintsKt.resultFingerprint(toolExecution3.getContent());
                }
                progressVersion2 = this.guards.getProgressVersion();
                if (step3.getReads() != null) {
                    list4 = this.guards.read(toolCall.getName(), this.guards.firstSeen(jResultFingerprint, step3.getReads()), step3.getReads(), Boxing.boxLong(jResultFingerprint));
                } else {
                    list4 = OperationGuards.read$default(this.guards, toolCall.getName(), OperationGuards.firstSeen$default(this.guards, jResultFingerprint, null, 2, null), null, Boxing.boxLong(jResultFingerprint), 4, null);
                }
                CollectionsKt.addAll(list2, list4);
                if (this.guards.getProgressVersion() != progressVersion2) {
                    CollectionsKt.removeAll(mutableList, new Function1() { // from class: com.wangzan101.mika.core.action.ActionExecutor$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            return Boolean.valueOf(ActionExecutor.ran$lambda$19((GuardVerdict) obj7));
                        }
                    });
                }
            } else if (step3.getWriting()) {
                this.guards.pageChanged();
            }
        }
        FollowUp followUp6 = step3.getFollowUp();
        List<GuardVerdict> listPlus4 = CollectionsKt.plus((Collection) step3.getBefore(), (Iterable) mutableList);
        c12312 = c12312;
        c12312.L$0 = step3;
        c12312.L$1 = toolCall;
        originPolicy2 = originPolicy;
        c12312.L$2 = originPolicy2;
        c12312.L$3 = mutableList;
        c12312.L$4 = null;
        i4 = i3;
        c12312.I$0 = i4;
        j3 = j2;
        c12312.J$0 = j3;
        c12312.label = 4;
        objPresent = followUp6.present(toolExecution3, listPlus4, c12312);
        obj2 = coroutine_suspended;
        if (objPresent == obj2) {
            return obj2;
        }
        step4 = step3;
        list3 = mutableList;
        objResolve = objPresent;
        i5 = i4;
        toolCall2 = toolCall;
        originPolicy3 = originPolicy2;
        j4 = j3;
        Presented presented5 = (Presented) objResolve;
        exec = presented5.getExec();
        content2 = presented5.getContent();
        if (!step4.getOffScreen()) {
            function3.invoke(step4.getVerb(), step4.getArgs(), exec);
            Unit unit113 = Unit.INSTANCE;
        }
        if (originPolicy3.getFrames() == Frames.Caller) {
            bArr = null;
        } else {
            bArr = null;
        }
        i6 = WhenMappings.$EnumSwitchMapping$0[originPolicy3.getFrames().ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                image = exec.getImage();
                if (image == null) {
                    image = exec.getFrame();
                }
                if (image != null) {
                    bArr4 = image;
                    if (Intrinsics.areEqual(exec.getChanged(), Boxing.boxBoolean(false))) {
                        bArr5 = bArr4;
                    } else {
                        bArr5 = null;
                    }
                    if (bArr5 != null) {
                        numBoxInt = this.recorder.saveFrame(bArr5);
                        num = numBoxInt;
                    }
                }
            } else if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            num = null;
        } else if (bArr != null) {
            numBoxInt = Boxing.boxInt(this.recorder.nextShot());
            num = numBoxInt;
        } else {
            num = null;
        }
        this.recorder.result(i5, toolCall2.getName(), step4.getVerb(), content2, exec.getRecord(), exec.getChanged(), num, j4, originPolicy3.getSource(), toolCall2.getId(), exec.getWaitMs());
        if (!this.recorder.getSavesScreens()) {
        }
        activityOf = ActivityRecord.INSTANCE.of(this.tools, toolCall2.getName(), step4.getArgs(), exec, i5, originPolicy3.getSource(), toolCall2.getId(), this.recorder.now(), step4.getOutward());
        if (activityOf != null) {
            this.recorder.event(activityOf);
            Unit unit114 = Unit.INSTANCE;
        }
        if (originPolicy3.getFrames() == Frames.WhenChanged) {
            this.recorder.event(new RunEvent.Media(this.recorder.now(), num.intValue(), i5, RunEvent.INSTANCE.placeLabel(exec.getPlace())));
        }
        if (originPolicy3.getRouteTargets()) {
            Verb verb5 = step4.getVerb();
            Origin origin5 = step4.getOrigin();
            c12312.L$0 = step4;
            c12312.L$1 = toolCall2;
            c12312.L$2 = list3;
            c12312.L$3 = exec;
            c12312.L$4 = content2;
            c12312.L$5 = bArr;
            c12312.L$6 = num;
            j6 = j4;
            c12312.J$0 = j6;
            c12312.label = 5;
            num2 = num;
            objResolve = routeTarget(toolCall2, verb5, origin5, exec, c12312);
            obj5 = obj2;
            if (objResolve == obj5) {
                return obj5;
            }
            bArr3 = bArr;
            toolExecution5 = exec;
            num3 = num2;
            step5 = step4;
            j7 = j6;
            jsonObject3 = content2;
            screenSnapshot = (ScreenSnapshot) objResolve;
            j5 = j7;
            bArr2 = bArr3;
            step4 = step5;
            jsonObject2 = jsonObject3;
            toolExecution4 = toolExecution5;
            list5 = list3;
            num = num3;
        } else {
            bArr2 = bArr;
            list5 = list3;
            toolExecution4 = exec;
            j5 = j4;
            jsonObject2 = content2;
            screenSnapshot = null;
        }
        traced = step4.getTraced();
        if (traced != null) {
            this.recorder.event(new RunEvent.State(this.recorder.now(), "gate_unresolved", toolCall2.getName() + StringUtils.SPACE + traced));
            Unit unit115 = Unit.INSTANCE;
        }
        List<GuardVerdict> before7 = step4.getBefore();
        if (bArr2 != null) {
            num4 = num;
        } else {
            num4 = null;
        }
        return new ActionOutcome.Ran(toolExecution4, before7, list5, jsonObject2, j5, num4, bArr2, screenSnapshot);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ran$lambda$18(GuardVerdict it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCode(), "no_progress");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ran$lambda$19(GuardVerdict it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getCode(), "no_progress");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0092  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(Step step, SubActions subActions, Continuation<? super ToolExecution> continuation) {
        C12301 c12301;
        long j;
        OffScreenGuard offScreenGuard;
        ToolExecution toolExecution;
        if (continuation instanceof C12301) {
            c12301 = (C12301) continuation;
            if ((c12301.label & Integer.MIN_VALUE) != 0) {
                c12301.label -= Integer.MIN_VALUE;
            } else {
                c12301 = new C12301(continuation);
            }
        } else {
            c12301 = new C12301(continuation);
        }
        C12301 c12302 = c12301;
        Object objExecute = c12302.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12302.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objExecute);
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = c12302.J$0;
            ResultKt.throwOnFailure(objExecute);
            toolExecution = (ToolExecution) objExecute;
            if (toolExecution == null) {
                return toolExecution;
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "action_timeout");
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", "the action did not finish within " + (j / ((long) 1000)) + " s; read the screen before going on");
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        }
        ResultKt.throwOnFailure(objExecute);
        Part.ToolCall call = (!step.getOffScreen() || (offScreenGuard = this.offScreen) == null) ? step.getCall() : offScreenGuard.capTimeout(step.getCall(), step.getArgs());
        Long actionCapMs = step.getOrigin().getPolicy().getActionCapMs();
        if (actionCapMs == null) {
            ToolDispatcher toolDispatcher = this.tools;
            ActionPass actionPass = this.pass;
            Integer numBoxInt = Boxing.boxInt(step.getOrigin().getStep());
            c12302.label = 1;
            objExecute = toolDispatcher.execute(call, actionPass, numBoxInt, subActions, c12302);
            return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
        }
        long jLongValue = actionCapMs.longValue();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(call, step, subActions, null);
        c12302.J$0 = jLongValue;
        c12302.label = 2;
        objExecute = TimeoutKt.withTimeoutOrNull(jLongValue, anonymousClass2, c12302);
        if (objExecute == coroutine_suspended) {
            return coroutine_suspended;
        }
        j = jLongValue;
        toolExecution = (ToolExecution) objExecute;
        if (toolExecution == null) {
            return toolExecution;
        }
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(false));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "error", "action_timeout");
        JsonElementBuildersKt.put(jsonObjectBuilder2, "message", "the action did not finish within " + (j / ((long) 1000)) + " s; read the screen before going on");
        return new ToolExecution(jsonObjectBuilder2.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.action.ActionExecutor$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: ActionExecutor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.action.ActionExecutor$execute$2", f = "ActionExecutor.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecution>, Object> {
        final /* synthetic */ Part.ToolCall $call;
        final /* synthetic */ Step $s;
        final /* synthetic */ SubActions $sub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Part.ToolCall toolCall, Step step, SubActions subActions, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$call = toolCall;
            this.$s = step;
            this.$sub = subActions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ActionExecutor.this.new AnonymousClass2(this.$call, this.$s, this.$sub, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecution> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = ActionExecutor.this.tools.execute(this.$call, ActionExecutor.this.pass, Boxing.boxInt(this.$s.getOrigin().getStep()), this.$sub, this);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x0146  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object routeTarget(Part.ToolCall toolCall, Verb verb, Origin origin, ToolExecution toolExecution, Continuation<? super ScreenSnapshot> continuation) {
        C12321 c12321;
        ScreenSnapshot screenSnapshot;
        ToolInfo toolInfo;
        boolean zEffectiveWrite;
        Anchors anchors;
        Interfaces interfaces;
        Pair<Selector, Anchors> pairLastActionTarget;
        Part.ToolCall toolCall2;
        Origin origin2;
        boolean z;
        String str;
        String str2;
        Anchors anchors2;
        Interfaces interfaces2;
        Pair<Selector, Anchors> pair;
        String str3;
        String str4;
        Anchors anchors3;
        Anchors anchorsAnchorsAfter;
        if (continuation instanceof C12321) {
            c12321 = (C12321) continuation;
            if ((c12321.label & Integer.MIN_VALUE) != 0) {
                c12321.label -= Integer.MIN_VALUE;
            } else {
                c12321 = new C12321(continuation);
            }
        } else {
            c12321 = new C12321(continuation);
        }
        Object obj = c12321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12321.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            screenSnapshot = null;
            if (this.tools.getCaptureTargets() && (toolInfo = this.tools.getIndex().get(toolCall.getName())) != null && toolInfo.getRoutable()) {
                Object obj2 = toolExecution.getContent().get("secret");
                JsonPrimitive jsonPrimitive = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
                String strArgs = Redactor.INSTANCE.args(verb, toolCall.getArgsJson(), !(jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(false)) : false));
                zEffectiveWrite = RouteKt.effectiveWrite(verb, toolExecution.getContent());
                String source = origin.getPolicy().getSource();
                anchors = new Anchors(null, CollectionsKt.emptyList());
                interfaces = ScreenContextKt.getInterfaces(this.tools);
                pairLastActionTarget = interfaces.lastActionTarget();
                if (pairLastActionTarget == null) {
                    if (zEffectiveWrite) {
                        this.recorder.event(new RunEvent.ActionTarget(this.recorder.now(), origin.getStep(), toolCall.getName(), strArgs, (Selector) null, anchors, anchors, true, toolCall.getId(), false, source, true, 512, (DefaultConstructorMarker) null));
                    }
                    return null;
                }
                toolCall2 = toolCall;
                if (zEffectiveWrite) {
                    c12321.L$0 = toolCall2;
                    origin2 = origin;
                    c12321.L$1 = origin2;
                    c12321.L$2 = strArgs;
                    c12321.L$3 = source;
                    c12321.L$4 = anchors;
                    c12321.L$5 = interfaces;
                    c12321.L$6 = pairLastActionTarget;
                    c12321.Z$0 = zEffectiveWrite;
                    c12321.label = 1;
                    Object objPeek = interfaces.peek(c12321);
                    if (objPeek == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    anchors2 = anchors;
                    interfaces2 = interfaces;
                    pair = pairLastActionTarget;
                    str3 = strArgs;
                    str4 = source;
                    obj = objPeek;
                } else {
                    origin2 = origin;
                    z = zEffectiveWrite;
                    str = source;
                    str2 = strArgs;
                }
                if (screenSnapshot != null || (anchorsAnchorsAfter = interfaces.anchorsAfter(screenSnapshot)) == null) {
                    anchors3 = anchors;
                } else {
                    anchors3 = anchorsAnchorsAfter;
                }
                this.recorder.event(new RunEvent.ActionTarget(this.recorder.now(), origin2.getStep(), toolCall2.getName(), str2, pairLastActionTarget.getFirst(), pairLastActionTarget.getSecond(), anchors3, z, toolCall2.getId(), interfaces.lastActionProtected(), str, false, 2048, (DefaultConstructorMarker) null));
            }
            return screenSnapshot;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        zEffectiveWrite = c12321.Z$0;
        pair = (Pair) c12321.L$6;
        interfaces2 = (Interfaces) c12321.L$5;
        anchors2 = (Anchors) c12321.L$4;
        str4 = (String) c12321.L$3;
        str3 = (String) c12321.L$2;
        Origin origin3 = (Origin) c12321.L$1;
        Part.ToolCall toolCall3 = (Part.ToolCall) c12321.L$0;
        ResultKt.throwOnFailure(obj);
        toolCall2 = toolCall3;
        origin2 = origin3;
        z = zEffectiveWrite;
        pairLastActionTarget = pair;
        str = str4;
        str2 = str3;
        interfaces = interfaces2;
        anchors = anchors2;
        screenSnapshot = (ScreenSnapshot) obj;
        if (screenSnapshot != null) {
            anchors3 = anchors;
        } else {
            anchors3 = anchors;
        }
        this.recorder.event(new RunEvent.ActionTarget(this.recorder.now(), origin2.getStep(), toolCall2.getName(), str2, pairLastActionTarget.getFirst(), pairLastActionTarget.getSecond(), anchors3, z, toolCall2.getId(), interfaces.lastActionProtected(), str, false, 2048, (DefaultConstructorMarker) null));
        return screenSnapshot;
    }

    private final ActionOutcome ownApp(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, FollowUp followUp) {
        JsonObject jsonObjectContent = Refusals.INSTANCE.content(Refusals.OWN_APP, origin.getPolicy().getRefusals(), before, null, null);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(jsonObjectContent);
            this.recorder.result(origin.getStep(), call.getName(), this.tools.verb(call.getName()), jsonObjectContent, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), (1024 & 1024) != 0 ? 0L : 0L);
        }
        return new ActionOutcome.Refused(Refusals.OWN_APP, jsonObjectContent, before, null, 8, null);
    }

    private final ActionOutcome.Refused refuse(String code, Origin origin, List<GuardVerdict> before) {
        return new ActionOutcome.Refused(code, Refusals.INSTANCE.content(code, origin.getPolicy().getRefusals(), before, null, null), before, null, 8, null);
    }

    private final ActionOutcome approvalUnavailable(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, FollowUp followUp) {
        JsonObject jsonObjectContent = Refusals.INSTANCE.content("approval_unavailable", origin.getPolicy().getRefusals(), before, hit, null);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(jsonObjectContent);
            this.recorder.result(origin.getStep(), call.getName(), this.tools.verb(call.getName()), jsonObjectContent, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), (1024 & 1024) != 0 ? 0L : 0L);
        }
        return new ActionOutcome.Refused("approval_unavailable", jsonObjectContent, before, hit);
    }

    private final ActionOutcome declined(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, ToolExecution answer, FollowUp followUp, String code) {
        this.recorder.confirmation(hit, Intrinsics.areEqual(code, "confirmation_declined") ? "declined" : "denied");
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(answer.getContent());
            this.recorder.result(origin.getStep(), call.getName(), this.tools.verb(call.getName()), answer.getContent(), this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), (1024 & 1024) != 0 ? 0L : 0L);
        }
        return new ActionOutcome.Refused(code, answer.getContent(), before, hit);
    }

    private final ActionOutcome blocked(Part.ToolCall call, JsonObject args, Origin origin, List<GuardVerdict> before, Irreversible hit, String reason, FollowUp followUp) {
        this.recorder.confirmation(hit, reason != null ? "mismatch" : "required");
        String str = reason != null ? "confirmation_mismatch" : "confirmation_required";
        JsonObject jsonObjectContent = Refusals.INSTANCE.content(str, origin.getPolicy().getRefusals(), before, hit, reason);
        if (origin.getPolicy().getRecordsRefusal()) {
            followUp.refused(jsonObjectContent);
            this.recorder.result(origin.getStep(), call.getName(), this.tools.verb(call.getName()), jsonObjectContent, this.tools.portRecord(call.getName(), args), null, null, 0L, origin.getPolicy().getSource(), call.getId(), (1024 & 1024) != 0 ? 0L : 0L);
        }
        return new ActionOutcome.Refused(str, jsonObjectContent, before, hit);
    }
}
