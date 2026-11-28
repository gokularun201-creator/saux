package com.wangzan101.mika.core.cap.web;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.agent.AttachedPage;
import com.wangzan101.mika.core.cap.phone.PhoneGroupKt;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.device.access.AppAccessPolicy;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.net.UrlHost;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ActionResult;
import com.wangzan101.mika.core.screen.uistate.AfterTaskMarks;
import com.wangzan101.mika.core.screen.uistate.AppCopy;
import com.wangzan101.mika.core.screen.uistate.AppWait;
import com.wangzan101.mika.core.screen.uistate.DwellStop;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.PlacePace;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenEvent;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.screen.uistate.SystemAction;
import com.wangzan101.mika.core.screen.uistate.SystemActionResult;
import com.wangzan101.mika.core.screen.uistate.SystemCommandResult;
import com.wangzan101.mika.core.screen.uistate.VisibleTextLine;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import com.wangzan101.mika.core.screen.uistate.WheelOutcome;
import com.wangzan101.mika.core.screen.visual.FrameGrid;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.core.workspace.WorkspacePathCheck;
import com.wangzan101.mika.task.TaskService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: WebCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 G2\u00020\u0001:\u0002FGBS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001f\u001a\u00020 H\u0016J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0006H\u0016J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0016J\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\"2\u0006\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u0002042\u0006\u00105\u001a\u000206H\u0016J\u0018\u00108\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00109\u001a\u00020\u0006H\u0016J \u0010:\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00109\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u001cH\u0016J \u0010<\u001a\u0004\u0018\u00010=2\u0006\u00105\u001a\u0002062\u0006\u0010>\u001a\u00020\u001cH\u0096@¢\u0006\u0002\u0010?J\u0010\u0010@\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u0006H\u0002J\u0018\u0010B\u001a\u0004\u0018\u00010\u00062\u0006\u0010C\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010DJ\u0018\u0010E\u001a\u0004\u0018\u00010\u00062\u0006\u0010C\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010DR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010(\u001a\u00020)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010,\u001a\u0004\u0018\u00010-X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u0006H"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "port", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "workspacePath", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/workspace/WorkspacePathCheck;", "pacing", "Lcom/wangzan101/mika/core/cap/web/PagePacing;", "sitePace", "Lcom/wangzan101/mika/core/screen/uistate/PlacePace;", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;", "<init>", "(Lcom/wangzan101/mika/core/cap/web/WebPort;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/cap/web/PagePacing;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;)V", "getPort", "()Lcom/wangzan101/mika/core/cap/web/WebPort;", "getWorkspacePath", "()Lkotlin/jvm/functions/Function1;", "id", "getId", "()Ljava/lang/String;", "dwell", "Lcom/wangzan101/mika/core/cap/web/PageDwell;", "getDwell", "()Lcom/wangzan101/mika/core/cap/web/PageDwell;", "folds", "", "getFolds", "()Z", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "preload", "task", "userWords", "text", "family", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "getFamily", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "surface", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "getSurface", "()Lcom/wangzan101/mika/core/screen/uistate/Surface;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "onUserAnswered", "onOutwardStart", KnowledgeIndex.SITE, "onOutwardEnd", "done", "freshLook", "Lcom/wangzan101/mika/core/screen/observation/Look;", "withImage", "(Lcom/wangzan101/mika/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "declaredHost", KnowledgeIndex.APP, "pageStart", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "(Lcom/wangzan101/mika/core/cap/web/WebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "siteMode", "WebScreen", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebCapability implements Capability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<WebCapability> KEY = new CapabilityKey<>("web");
    private final PageDwell dwell;
    private final ScreenFamily family;
    private final boolean folds;
    private final String id;
    private final WebPort port;
    private final Surface surface;
    private final Function1<String, WorkspacePathCheck> workspacePath;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebCapability$pageStart$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebCapability", f = "WebCapability.kt", i = {}, l = {TaskService.REQUEST_CLOSE_KEPT}, m = "pageStart", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebCapability.this.pageStart(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebCapability$siteMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebCapability", f = "WebCapability.kt", i = {}, l = {LocationRequestCompat.QUALITY_LOW_POWER}, m = "siteMode", n = {}, s = {})
    static final class C13171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C13171(Continuation<? super C13171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebCapability.this.siteMode(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebCapability(WebPort webPort, Function1<? super String, ? extends WorkspacePathCheck> function1, PagePacing pacing, Function1<? super String, ? extends PlacePace> sitePace, IdleScroll idleScroll) {
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(sitePace, "sitePace");
        this.port = webPort;
        this.workspacePath = function1;
        this.id = "web";
        PageDwell pageDwell = new PageDwell(pacing, sitePace, idleScroll, null, null, 24, null);
        this.dwell = pageDwell;
        this.folds = true;
        this.family = WebToolKt.getWEB_FAMILY();
        this.surface = webPort != null ? new Surface(WebToolKt.getWEB_FAMILY(), new WebScreen(webPort, pageDwell), new WebCapability$surface$1$1(this), "the site host shown as currentSite (e.g. shop.example.com)", new WebCapability$surface$1$2(this, webPort, null)) : null;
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
    public boolean getDynamicAvailability() {
        return Capability.DefaultImpls.getDynamicAvailability(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public BundledScripts getScripts() {
        return Capability.DefaultImpls.getScripts(this);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public OffScreenGuard guard() {
        return Capability.DefaultImpls.guard(this);
    }

    public final WebPort getPort() {
        return this.port;
    }

    public final Function1<String, WorkspacePathCheck> getWorkspacePath() {
        return this.workspacePath;
    }

    public /* synthetic */ WebCapability(WebPort webPort, Function1 function1, PagePacing pagePacing, Function1 function2, IdleScroll idleScroll, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webPort, function1, (i & 4) != 0 ? PagePacing.INSTANCE.getOff() : pagePacing, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.web.WebCapability$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability._init_$lambda$0((String) obj);
            }
        } : function2, (i & 16) != 0 ? null : idleScroll);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PlacePace.NORMAL;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    public final PageDwell getDwell() {
        return this.dwell;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus status() {
        return this.port != null ? CapabilityStatus.Available.INSTANCE : new CapabilityStatus.Unavailable("no browser");
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return WebGroup.INSTANCE.getTools();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return this.port != null && AttachedPage.INSTANCE.has(task);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return AttachedPage.INSTANCE.words(text);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public ScreenFamily getFamily() {
        return this.family;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Surface getSurface() {
        return this.surface;
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            List<AgentTool> tools = WebGroup.INSTANCE.getTools();
            if (!(tools instanceof Collection) || !tools.isEmpty()) {
                Iterator<T> it = tools.iterator();
                while (it.hasNext()) {
                    if (env.getOffered().contains(((AgentTool) it.next()).getName())) {
                        return CollectionsKt.listOf(env.gate(Prompts.INSTANCE.capability("web")));
                    }
                }
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onTaskStart(final ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ctx.set(KEY, this);
        this.dwell.setOnWait(new Function1() { // from class: com.wangzan101.mika.core.cap.web.WebCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability.onTaskStart$lambda$3(ctx, ((Long) obj).longValue());
            }
        });
        this.dwell.setOnIdleScroll(new Function1() { // from class: com.wangzan101.mika.core.cap.web.WebCapability$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebCapability.onTaskStart$lambda$4(ctx, ((Integer) obj).intValue());
            }
        });
        this.dwell.setAfterIdle(new AnonymousClass3(ctx, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskStart$lambda$3(ToolContext toolContext, long j) {
        toolContext.setPacedWaitMs(toolContext.getPacedWaitMs() + j);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebCapability$onTaskStart$3, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebCapability$onTaskStart$3", f = "WebCapability.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ToolContext $ctx;
        int label;
        final /* synthetic */ WebCapability this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(ToolContext toolContext, WebCapability webCapability, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$ctx = toolContext;
            this.this$0 = webCapability;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$ctx, this.this$0, continuation);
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
                ScreenSession screenSession = ScreenContextKt.getSessions(this.$ctx).get(this.this$0.getId());
                if (screenSession != null) {
                    this.label = 1;
                    if (screenSession.reprobe(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    public static final Unit onTaskStart$lambda$4(ToolContext toolContext, int i) {
        toolContext.setIdleScrolls(toolContext.getIdleScrolls() + i);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.dwell.userAnswered();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardStart(ToolContext ctx, String site) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardStart(site);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardEnd(site, done);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.WebCapability$freshLook$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/screen/observation/Observation;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.WebCapability$freshLook$2", f = "WebCapability.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Observation>, Object> {
        final /* synthetic */ WebPort $p;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WebPort webPort, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$p = webPort;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebCapability.this.new AnonymousClass2(this.$p, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Observation> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = WebCapability.this.pageStart(this.$p, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str != null) {
                return PageReadsKt.webRead$default(str, null, null, 4, null);
            }
            return null;
        }
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation) throws Exception {
        ScreenSession screenSession;
        WebPort webPort = this.port;
        if (webPort == null || (screenSession = ScreenContextKt.getSessions(toolContext).get(getId())) == null) {
            return null;
        }
        Object objFreshLook = screenSession.freshLook(z, new AnonymousClass2(webPort, null), continuation);
        return objFreshLook == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFreshLook : (Look) objFreshLook;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String declaredHost(String app) throws ArgError {
        String str = app;
        if (str.length() <= 0) {
            app = null;
            break;
        }
        for (int i = 0; i < str.length(); i++) {
            if (StringsKt.contains$default((CharSequence) "/:?#@\\ ", str.charAt(i), false, 2, (Object) null)) {
                app = null;
                break;
            }
        }
        String strOf = app != null ? UrlHost.INSTANCE.of("https://" + app) : null;
        if (strOf == null || !WebCapabilityKt.HOST_RE.matches(strOf)) {
            throw new ArgError(KnowledgeIndex.APP, "on the web surface, must be the site host shown as currentSite, e.g. shop.example.com");
        }
        return strOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object pageStart(WebPort webPort, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        String text;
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
        Object page = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(page);
                anonymousClass1.label = 1;
                page = webPort.readPage(3000, 0, false, anonymousClass1);
                if (page == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(page);
            }
            text = ((PageText) page).getText();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            text = null;
        }
        if (text == null) {
            return null;
        }
        if (StringsKt.isBlank(text)) {
            text = null;
        }
        if (text != null) {
            return "网页正文(开头):\n" + text;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object siteMode(WebPort webPort, Continuation<? super String> continuation) {
        C13171 c13171;
        if (continuation instanceof C13171) {
            c13171 = (C13171) continuation;
            if ((c13171.label & Integer.MIN_VALUE) != 0) {
                c13171.label -= Integer.MIN_VALUE;
            } else {
                c13171 = new C13171(continuation);
            }
        } else {
            c13171 = new C13171(continuation);
        }
        Object objSiteMode = c13171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c13171.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objSiteMode);
                c13171.label = 1;
                objSiteMode = webPort.siteMode(c13171);
                if (objSiteMode == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSiteMode);
            }
            return (String) objSiteMode;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\nJ\u000e\u0010\r\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\nJ\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0015H\u0096@¢\u0006\u0002\u0010\u001cJ6\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J*\u0010%\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010&\u001a\u00020'H\u0096@¢\u0006\u0002\u0010(J4\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020'2\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0-\u0012\u0006\u0012\u0004\u0018\u00010.0,H\u0082@¢\u0006\u0002\u0010/J\f\u00100\u001a\u00020\f*\u00020\fH\u0002J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302H\u0096A¢\u0006\u0002\u0010\nJ(\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u00152\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u00109J\u0016\u0010:\u001a\u00020'2\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010;J\u001c\u0010<\u001a\u00020=2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?02H\u0096A¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020BH\u0096A¢\u0006\u0002\u0010\nJ\u0010\u0010C\u001a\u0004\u0018\u00010DH\u0096A¢\u0006\u0002\u0010\nJ\u001e\u0010E\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0096A¢\u0006\u0002\u0010\u0017J\"\u0010F\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010\u0012J\u0010\u0010G\u001a\u0004\u0018\u00010HH\u0096A¢\u0006\u0002\u0010\nJ6\u0010I\u001a\u00020\t2\u001e\u0010J\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150K02022\u0006\u0010\"\u001a\u00020#H\u0096A¢\u0006\u0002\u0010LJ\u0016\u0010M\u001a\u00020'2\u0006\u0010N\u001a\u00020OH\u0096A¢\u0006\u0002\u0010PJ\u000e\u0010Q\u001a\u00020'H\u0096A¢\u0006\u0002\u0010\nJ \u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100K02H\u0096A¢\u0006\u0002\u0010\nJ*\u0010S\u001a\u0004\u0018\u00010T2\u0006\u0010U\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010VJ\u001e\u0010W\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010X\u001a\u00020'H\u0096A¢\u0006\u0002\u0010YJ&\u0010Z\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u00152\u0006\u0010X\u001a\u00020'H\u0096A¢\u0006\u0002\u0010[J,\u0010\\\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010]\u001a\u0004\u0018\u00010\u00102\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010^J \u0010_\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0010020`H\u0096A¢\u0006\u0002\u0010\nJ\u0016\u0010a\u001a\n\u0012\u0004\u0012\u00020b\u0018\u000102H\u0096A¢\u0006\u0002\u0010\nJ\u0010\u0010c\u001a\u0004\u0018\u00010dH\u0096A¢\u0006\u0002\u0010\nJ&\u0010e\u001a\u00020f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010g\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010^J(\u0010h\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\u00102\b\u0010j\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010^J(\u0010k\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\u00102\b\u0010j\u001a\u0004\u0018\u00010\u0010H\u0096A¢\u0006\u0002\u0010^J\u001e\u0010l\u001a\u00020\t2\u0006\u00106\u001a\u00020\u00102\u0006\u0010j\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010\u0012J\u0016\u0010m\u001a\u00020=2\u0006\u0010+\u001a\u00020nH\u0096A¢\u0006\u0002\u0010oJ\u0018\u0010p\u001a\u0004\u0018\u00010q2\u0006\u0010r\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010sJ&\u0010t\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010uJ*\u0010v\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010j\u001a\u00020\u0010H\u0096A¢\u0006\u0002\u0010^J(\u0010w\u001a\u00020'2\u0006\u0010x\u001a\u00020\u00102\b\u0010g\u001a\u0004\u0018\u00010\u00102\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010VJ\u0016\u0010y\u001a\u00020'2\u0006\u00108\u001a\u00020#H\u0096A¢\u0006\u0002\u0010;J6\u0010z\u001a\b\u0012\u0004\u0012\u00020T022\u0006\u0010U\u001a\u00020\u00102\b\u00106\u001a\u0004\u0018\u00010\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010{\u001a\u00020\u0015H\u0096A¢\u0006\u0002\u0010|R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010}\u001a\u0004\u0018\u00010~8VX\u0096\u0005¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00030\u0082\u00018VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0085\u0001\u001a\u00020'8VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u0088\u0001\u001a\u00020'8VX\u0096\u0005¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u0087\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebCapability$WebScreen;", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "port", "Lcom/wangzan101/mika/core/cap/web/WebPort;", "dwell", "Lcom/wangzan101/mika/core/cap/web/PageDwell;", "<init>", "(Lcom/wangzan101/mika/core/cap/web/WebPort;Lcom/wangzan101/mika/core/cap/web/PageDwell;)V", "back", "Lcom/wangzan101/mika/core/screen/uistate/ActionResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapshot", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "peek", "tapRef", "ref", "", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "durationMs", "", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paced", ConversationCall.END_IDLE, "action", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withSite", "appCopies", "", "Lcom/wangzan101/mika/core/screen/uistate/AppCopy;", "awaitAppFree", "Lcom/wangzan101/mika/core/screen/uistate/AppWait;", "packageName", "userId", "timeoutMs", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitChange", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "Lcom/wangzan101/mika/core/screen/uistate/SystemActionResult;", "events", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkAppAccess", "", "checkScreen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenCheck;", "clearAt", "clearText", "frameGrid", "Lcom/wangzan101/mika/core/screen/visual/FrameGrid;", "gesture", "paths", "Lkotlin/Pair;", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isProtected", "listApps", "nextEvent", "Lcom/wangzan101/mika/core/screen/uistate/ScreenEvent;", "kind", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openApp", "cold", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openAppCopy", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openLink", "uri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "otherProfiles", "", "readVisibleText", "Lcom/wangzan101/mika/core/screen/uistate/VisibleTextLine;", "screenshotPng", "", "setWheel", "Lcom/wangzan101/mika/core/screen/uistate/WheelOutcome;", "value", "shareAudio", "path", "text", "shareImage", "shareText", "systemAction", "Lcom/wangzan101/mika/core/screen/uistate/SystemAction;", "(Lcom/wangzan101/mika/core/screen/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/wangzan101/mika/core/screen/uistate/SystemCommandResult;", "command", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "waitFor", "condition", "waitStable", "watchEvents", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterTask", "Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "getAfterTask", "()Lcom/wangzan101/mika/core/screen/uistate/AfterTaskMarks;", "appAccess", "Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "getAppAccess", "()Lcom/wangzan101/mika/core/device/access/AppAccessPolicy;", "canShareAudio", "getCanShareAudio", "()Z", "canShareImage", "getCanShareImage", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class WebScreen implements ScreenPort {
        private final PageDwell dwell;
        private final WebPort port;

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
            return this.port.appCopies(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object awaitAppFree(String str, Integer num, long j, Continuation<? super AppWait> continuation) {
            return this.port.awaitAppFree(str, num, j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object awaitChange(long j, Continuation<? super Boolean> continuation) {
            return this.port.awaitChange(j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
            return this.port.bulkCalendarInsert(list, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object checkAppAccess(Continuation<? super Unit> continuation) {
            return this.port.checkAppAccess(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
            return this.port.checkScreen(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object clearAt(int i, int i2, Continuation<? super ActionResult> continuation) {
            return this.port.clearAt(i, i2, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object clearText(String str, String str2, Continuation<? super ActionResult> continuation) {
            return this.port.clearText(str, str2, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object frameGrid(Continuation<? super FrameGrid> continuation) {
            return this.port.frameGrid(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super ActionResult> continuation) {
            return this.port.gesture(list, j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public AfterTaskMarks getAfterTask() {
            return this.port.getAfterTask();
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public AppAccessPolicy getAppAccess() {
            return this.port.getAppAccess();
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public boolean getCanShareAudio() {
            return this.port.getCanShareAudio();
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public boolean getCanShareImage() {
            return this.port.getCanShareImage();
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object idleScroll(double d, Continuation<? super Boolean> continuation) {
            return this.port.idleScroll(d, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object isProtected(Continuation<? super Boolean> continuation) {
            return this.port.isProtected(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
            return this.port.listApps(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object nextEvent(String str, String str2, long j, Continuation<? super ScreenEvent> continuation) {
            return this.port.nextEvent(str, str2, j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object openApp(String str, boolean z, Continuation<? super ActionResult> continuation) {
            return this.port.openApp(str, z, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object openAppCopy(String str, int i, boolean z, Continuation<? super ActionResult> continuation) {
            return this.port.openAppCopy(str, i, z, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object openLink(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.openLink(str, str2, str3, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return this.port.otherProfiles(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
            return this.port.readVisibleText(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object screenshotPng(Continuation<? super byte[]> continuation) {
            return this.port.screenshotPng(continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object setWheel(String str, String str2, String str3, Continuation<? super WheelOutcome> continuation) {
            return this.port.setWheel(str, str2, str3, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object shareAudio(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.shareAudio(str, str2, str3, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object shareImage(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.shareImage(str, str2, str3, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object shareText(String str, String str2, Continuation<? super ActionResult> continuation) {
            return this.port.shareText(str, str2, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object systemAction(SystemAction systemAction, Continuation<? super SystemActionResult> continuation) {
            return this.port.systemAction(systemAction, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object systemCommand(String str, Continuation<? super SystemCommandResult> continuation) {
            return this.port.systemCommand(str, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object typeAt(int i, int i2, String str, Continuation<? super ActionResult> continuation) {
            return this.port.typeAt(i, i2, str, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object typeText(String str, String str2, String str3, Continuation<? super ActionResult> continuation) {
            return this.port.typeText(str, str2, str3, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object waitFor(String str, String str2, long j, Continuation<? super Boolean> continuation) {
            return this.port.waitFor(str, str2, j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object waitStable(long j, Continuation<? super Boolean> continuation) {
            return this.port.waitStable(j, continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object watchEvents(String str, String str2, long j, int i, Continuation<? super List<ScreenEvent>> continuation) {
            return this.port.watchEvents(str, str2, j, i, continuation);
        }

        public WebScreen(WebPort port, PageDwell dwell) {
            Intrinsics.checkNotNullParameter(port, "port");
            Intrinsics.checkNotNullParameter(dwell, "dwell");
            this.port = port;
            this.dwell = dwell;
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object back(Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$back$2(this, null), continuation);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
            WebCapability$WebScreen$snapshot$1 webCapability$WebScreen$snapshot$1;
            if (continuation instanceof WebCapability$WebScreen$snapshot$1) {
                webCapability$WebScreen$snapshot$1 = (WebCapability$WebScreen$snapshot$1) continuation;
                if ((webCapability$WebScreen$snapshot$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$snapshot$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$snapshot$1 = new WebCapability$WebScreen$snapshot$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$snapshot$1 = new WebCapability$WebScreen$snapshot$1(this, continuation);
            }
            Object objSnapshot = webCapability$WebScreen$snapshot$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = webCapability$WebScreen$snapshot$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objSnapshot);
                WebPort webPort = this.port;
                webCapability$WebScreen$snapshot$1.L$0 = this;
                webCapability$WebScreen$snapshot$1.label = 1;
                objSnapshot = webPort.snapshot(webCapability$WebScreen$snapshot$1);
                if (objSnapshot == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (WebScreen) webCapability$WebScreen$snapshot$1.L$0;
                ResultKt.throwOnFailure(objSnapshot);
            }
            return this.withSite((ScreenSnapshot) objSnapshot);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object peek(Continuation<? super ScreenSnapshot> continuation) {
            WebCapability$WebScreen$peek$1 webCapability$WebScreen$peek$1;
            if (continuation instanceof WebCapability$WebScreen$peek$1) {
                webCapability$WebScreen$peek$1 = (WebCapability$WebScreen$peek$1) continuation;
                if ((webCapability$WebScreen$peek$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$peek$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$peek$1 = new WebCapability$WebScreen$peek$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$peek$1 = new WebCapability$WebScreen$peek$1(this, continuation);
            }
            Object objPeek = webCapability$WebScreen$peek$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = webCapability$WebScreen$peek$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(objPeek);
                WebPort webPort = this.port;
                webCapability$WebScreen$peek$1.L$0 = this;
                webCapability$WebScreen$peek$1.label = 1;
                objPeek = webPort.peek(webCapability$WebScreen$peek$1);
                if (objPeek == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (WebScreen) webCapability$WebScreen$peek$1.L$0;
                ResultKt.throwOnFailure(objPeek);
            }
            return this.withSite((ScreenSnapshot) objPeek);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object tapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$tapRef$2(this, str, str2, null), continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object tapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$tapXY$2(this, i, i2, null), continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object doubleTapRef(String str, String str2, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$doubleTapRef$2(this, str, str2, null), continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object doubleTapXY(int i, int i2, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$doubleTapXY$2(this, i, i2, null), continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object pressKey(int i, Continuation<? super ActionResult> continuation) {
            return paced(true, new WebCapability$WebScreen$pressKey$2(this, i, null), continuation);
        }

        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object swipe(int i, int i2, int i3, int i4, long j, Continuation<? super ActionResult> continuation) {
            return paced(false, new WebCapability$WebScreen$swipe$2(this, i, i2, i3, i4, j, null), continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:7:0x001c  */
        @Override // com.wangzan101.mika.core.screen.uistate.ScreenPort
        public Object scroll(String str, String str2, boolean z, Continuation<? super ActionResult> continuation) {
            WebCapability$WebScreen$scroll$1 webCapability$WebScreen$scroll$1;
            String str3;
            String str4;
            Set<String> set;
            PageDwell pageDwell;
            WebPort webPort;
            String str5 = str;
            String str6 = str2;
            if (continuation instanceof WebCapability$WebScreen$scroll$1) {
                webCapability$WebScreen$scroll$1 = (WebCapability$WebScreen$scroll$1) continuation;
                if ((webCapability$WebScreen$scroll$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$scroll$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$scroll$1 = new WebCapability$WebScreen$scroll$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$scroll$1 = new WebCapability$WebScreen$scroll$1(this, continuation);
            }
            Object objBefore$default = webCapability$WebScreen$scroll$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = webCapability$WebScreen$scroll$1.label;
            boolean z2 = true;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(objBefore$default);
                    }
                    if (i == 2) {
                        String str7 = (String) webCapability$WebScreen$scroll$1.L$1;
                        String str8 = (String) webCapability$WebScreen$scroll$1.L$0;
                        ResultKt.throwOnFailure(objBefore$default);
                        str6 = str7;
                        str5 = str8;
                        ((Number) objBefore$default).longValue();
                        PageDwell pageDwell2 = this.dwell;
                        WebPort webPort2 = this.port;
                        webCapability$WebScreen$scroll$1.L$0 = str5;
                        webCapability$WebScreen$scroll$1.L$1 = str6;
                        webCapability$WebScreen$scroll$1.label = 3;
                        objBefore$default = pageDwell2.scrollMark(webPort2, webCapability$WebScreen$scroll$1);
                        if (objBefore$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str9 = str6;
                        str3 = str5;
                        str4 = str9;
                    } else if (i == 3) {
                        str4 = (String) webCapability$WebScreen$scroll$1.L$1;
                        str3 = (String) webCapability$WebScreen$scroll$1.L$0;
                        ResultKt.throwOnFailure(objBefore$default);
                        z2 = true;
                    } else {
                        if (i != 4) {
                            if (i != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj = webCapability$WebScreen$scroll$1.L$0;
                            ResultKt.throwOnFailure(objBefore$default);
                            return obj;
                        }
                        set = (Set) webCapability$WebScreen$scroll$1.L$0;
                        ResultKt.throwOnFailure(objBefore$default);
                    }
                    pageDwell = this.dwell;
                    webPort = this.port;
                    webCapability$WebScreen$scroll$1.L$0 = objBefore$default;
                    webCapability$WebScreen$scroll$1.label = 5;
                    if (pageDwell.afterScroll(webPort, set, webCapability$WebScreen$scroll$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objBefore$default;
                }
                ResultKt.throwOnFailure(objBefore$default);
                if (!z) {
                    WebPort webPort3 = this.port;
                    webCapability$WebScreen$scroll$1.label = 1;
                    objBefore$default = webPort3.scroll(str5, str6, false, webCapability$WebScreen$scroll$1);
                    return objBefore$default == coroutine_suspended ? coroutine_suspended : objBefore$default;
                }
                PageDwell pageDwell3 = this.dwell;
                WebPort webPort4 = this.port;
                webCapability$WebScreen$scroll$1.L$0 = str5;
                webCapability$WebScreen$scroll$1.L$1 = str6;
                webCapability$WebScreen$scroll$1.label = 2;
                objBefore$default = PageDwell.before$default(pageDwell3, null, webPort4, false, webCapability$WebScreen$scroll$1, 1, null);
                if (objBefore$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ((Number) objBefore$default).longValue();
                PageDwell pageDwell4 = this.dwell;
                WebPort webPort5 = this.port;
                webCapability$WebScreen$scroll$1.L$0 = str5;
                webCapability$WebScreen$scroll$1.L$1 = str6;
                webCapability$WebScreen$scroll$1.label = 3;
                objBefore$default = pageDwell4.scrollMark(webPort5, webCapability$WebScreen$scroll$1);
                if (objBefore$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String str10 = str6;
                str3 = str5;
                str4 = str10;
                Set<String> set2 = (Set) objBefore$default;
                WebPort webPort6 = this.port;
                webCapability$WebScreen$scroll$1.L$0 = set2;
                webCapability$WebScreen$scroll$1.L$1 = null;
                webCapability$WebScreen$scroll$1.label = 4;
                Object objScroll = webPort6.scroll(str3, str4, z2, webCapability$WebScreen$scroll$1);
                if (objScroll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objBefore$default = objScroll;
                set = set2;
                pageDwell = this.dwell;
                webPort = this.port;
                webCapability$WebScreen$scroll$1.L$0 = objBefore$default;
                webCapability$WebScreen$scroll$1.label = 5;
                if (pageDwell.afterScroll(webPort, set, webCapability$WebScreen$scroll$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objBefore$default;
            } catch (DwellStop e) {
                return new ActionResult.Failed(e.getCode(), e.getDetail());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object paced(boolean z, Function1<? super Continuation<? super ActionResult>, ? extends Object> function1, Continuation<? super ActionResult> continuation) {
            WebCapability$WebScreen$paced$1 webCapability$WebScreen$paced$1;
            if (continuation instanceof WebCapability$WebScreen$paced$1) {
                webCapability$WebScreen$paced$1 = (WebCapability$WebScreen$paced$1) continuation;
                if ((webCapability$WebScreen$paced$1.label & Integer.MIN_VALUE) != 0) {
                    webCapability$WebScreen$paced$1.label -= Integer.MIN_VALUE;
                } else {
                    webCapability$WebScreen$paced$1 = new WebCapability$WebScreen$paced$1(this, continuation);
                }
            } else {
                webCapability$WebScreen$paced$1 = new WebCapability$WebScreen$paced$1(this, continuation);
            }
            Object objBefore$default = webCapability$WebScreen$paced$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = webCapability$WebScreen$paced$1.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        function1 = (Function1) webCapability$WebScreen$paced$1.L$0;
                        ResultKt.throwOnFailure(objBefore$default);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objBefore$default);
                    }
                }
                ResultKt.throwOnFailure(objBefore$default);
                PageDwell pageDwell = this.dwell;
                WebPort webPort = z ? this.port : null;
                webCapability$WebScreen$paced$1.L$0 = function1;
                webCapability$WebScreen$paced$1.label = 1;
                objBefore$default = PageDwell.before$default(pageDwell, null, webPort, false, webCapability$WebScreen$paced$1, 5, null);
                if (objBefore$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ((Number) objBefore$default).longValue();
                webCapability$WebScreen$paced$1.L$0 = null;
                webCapability$WebScreen$paced$1.label = 2;
                objBefore$default = function1.invoke(webCapability$WebScreen$paced$1);
                return objBefore$default == coroutine_suspended ? coroutine_suspended : objBefore$default;
            } catch (DwellStop e) {
                return new ActionResult.Failed(e.getCode(), e.getDetail());
            }
        }

        private final ScreenSnapshot withSite(ScreenSnapshot screenSnapshot) {
            WebInfo web = screenSnapshot.getWeb();
            if (web != null) {
                this.dwell.seen(web.getUrl());
                String strOf = UrlHost.INSTANCE.of(web.getUrl());
                if (strOf == null) {
                    strOf = screenSnapshot.getPackageName();
                }
                ScreenSnapshot screenSnapshotCopy = screenSnapshot.copy((7161 & 1) != 0 ? screenSnapshot.snapshotId : null, (7161 & 2) != 0 ? screenSnapshot.packageName : strOf, (7161 & 4) != 0 ? screenSnapshot.elements : null, (7161 & 8) != 0 ? screenSnapshot.width : 0, (7161 & 16) != 0 ? screenSnapshot.height : 0, (7161 & 32) != 0 ? screenSnapshot.changedDuringRead : false, (7161 & 64) != 0 ? screenSnapshot.protected : false, (7161 & 128) != 0 ? screenSnapshot.hasWindow : false, (7161 & 256) != 0 ? screenSnapshot.web : null, (7161 & 512) != 0 ? screenSnapshot.unreadableApp : null, (7161 & 1024) != 0 ? screenSnapshot.windows : null, (7161 & 2048) != 0 ? screenSnapshot.opened : null, (7161 & 4096) != 0 ? screenSnapshot.captureError : null);
                if (screenSnapshotCopy != null) {
                    return screenSnapshotCopy;
                }
            }
            return screenSnapshot;
        }
    }

    /* JADX INFO: compiled from: WebCapability.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/WebCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lcom/wangzan101/mika/core/cap/web/WebCapability;", "getKEY", "()Lcom/wangzan101/mika/core/capability/CapabilityKey;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<WebCapability> getKEY() {
            return WebCapability.KEY;
        }
    }
}
