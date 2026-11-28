package com.wangzan101.mika.core.cap.phone;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.chat.ConversationCall;
import com.wangzan101.mika.core.cap.phone.sms.SmsLoginPort;
import com.wangzan101.mika.core.capability.Capability;
import com.wangzan101.mika.core.capability.CapabilityKey;
import com.wangzan101.mika.core.capability.CapabilityStatus;
import com.wangzan101.mika.core.capability.Paced;
import com.wangzan101.mika.core.capability.PromptEnv;
import com.wangzan101.mika.core.device.access.AppAccessState;
import com.wangzan101.mika.core.learn.knowledge.BundledScripts;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.guard.OffScreenGuard;
import com.wangzan101.mika.core.screen.observation.Look;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.DwellStop;
import com.wangzan101.mika.core.screen.uistate.DwellStopKt;
import com.wangzan101.mika.core.screen.uistate.EffectKind;
import com.wangzan101.mika.core.screen.uistate.IdleScroll;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.Surface;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.AgentTool;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PhoneCapability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 Q2\u00020\u0001:\u0001QBe\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010%\u001a\u00020&H\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0!2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J\u0010\u00106\u001a\u0002032\u0006\u00104\u001a\u000205H\u0016J \u00107\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0005H\u0016J(\u0010:\u001a\u00020;2\u0006\u00104\u001a\u0002052\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010?J\"\u0010@\u001a\u0002032\u0006\u00104\u001a\u0002052\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010A\u001a\u00020BH\u0016J \u0010C\u001a\u0004\u0018\u00010D2\u0006\u00104\u001a\u0002052\u0006\u0010E\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010FR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010G\u001a\u00020HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0016\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneCapability;", "Lcom/wangzan101/mika/core/capability/Capability;", "screen", "Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "deepLinks", "", "pacing", "Lcom/wangzan101/mika/core/cap/phone/AppPacing;", "appTempo", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/cap/phone/AppTempo;", "appCapped", ConversationCall.END_IDLE, "Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;", "smsLogin", "Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginPort;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;ZLcom/wangzan101/mika/core/cap/phone/AppPacing;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/screen/uistate/IdleScroll;Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginPort;)V", "getScreen", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenPort;", "getDeepLinks", "()Z", "getSmsLogin", "()Lcom/wangzan101/mika/core/cap/phone/sms/SmsLoginPort;", "dwell", "Lcom/wangzan101/mika/core/cap/phone/AppDwell;", "getDwell", "()Lcom/wangzan101/mika/core/cap/phone/AppDwell;", "id", "getId", "()Ljava/lang/String;", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", "folds", "getFolds", NotificationCompat.CATEGORY_STATUS, "Lcom/wangzan101/mika/core/capability/CapabilityStatus;", "family", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "getFamily", "()Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "surface", "Lcom/wangzan101/mika/core/screen/uistate/Surface;", "getSurface", "()Lcom/wangzan101/mika/core/screen/uistate/Surface;", "sections", "env", "Lcom/wangzan101/mika/core/capability/PromptEnv;", "onTaskStart", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "onUserAnswered", "onOutwardEnd", KnowledgeIndex.SITE, "done", "beforeWrite", "Lcom/wangzan101/mika/core/capability/Paced;", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "outward", "(Lcom/wangzan101/mika/core/tool/ToolContext;Lcom/wangzan101/mika/core/tool/Verb;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "Lkotlinx/serialization/json/JsonObject;", "freshLook", "Lcom/wangzan101/mika/core/screen/observation/Look;", "withImage", "(Lcom/wangzan101/mika/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "commandFailures", "", "getCommandFailures", "()I", "setCommandFailures", "(I)V", "commandSteered", "getCommandSteered", "setCommandSteered", "(Z)V", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneCapability implements Capability {
    private static final String APP_ACCESS = "app-access";
    private int commandFailures;
    private boolean commandSteered;
    private final boolean deepLinks;
    private final AppDwell dwell;
    private final ScreenFamily family;
    private final boolean folds;
    private final String id;
    private final ScreenPort screen;
    private final SmsLoginPort smsLogin;
    private final Surface surface;
    private final List<AgentTool> tools;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapabilityKey<PhoneCapability> KEY = new CapabilityKey<>("phone");
    private static final Set<Verb> SECTION_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.ListApps});
    private static final Set<Verb> BROWSES = SetsKt.setOf((Object[]) new Verb[]{Verb.Tap, Verb.Swipe, Verb.Back, Verb.PressKey, Verb.PhoneGesture});
    private static final Set<Verb> IDLE_BEFORE = SetsKt.setOf((Object[]) new Verb[]{Verb.Back, Verb.PressKey, Verb.Scroll});

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.phone.PhoneCapability$beforeWrite$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneCapability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.phone.PhoneCapability", f = "PhoneCapability.kt", i = {}, l = {95}, m = "beforeWrite", n = {}, s = {})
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
            return PhoneCapability.this.beforeWrite(null, null, false, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    public PhoneCapability(ScreenPort screen, boolean z, AppPacing pacing, Function1<? super String, ? extends AppTempo> appTempo, Function1<? super String, Boolean> appCapped, IdleScroll idleScroll, SmsLoginPort smsLoginPort) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(appTempo, "appTempo");
        Intrinsics.checkNotNullParameter(appCapped, "appCapped");
        this.screen = screen;
        this.deepLinks = z;
        this.smsLogin = smsLoginPort;
        this.dwell = new AppDwell(pacing, appTempo, appCapped, idleScroll, null, null, 48, null);
        this.id = "phone";
        this.tools = PhoneGroup.INSTANCE.getTools();
        this.folds = true;
        this.family = PhoneGroupKt.getPHONE_FAMILY();
        this.surface = new Surface(PhoneGroupKt.getPHONE_FAMILY(), screen, new Function1() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCapability.surface$lambda$2((String) obj);
            }
        }, "the exact package name of the app", null, 16, null);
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

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardStart(ToolContext toolContext, String str) {
        Capability.DefaultImpls.onOutwardStart(this, toolContext, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean preload(String str) {
        return Capability.DefaultImpls.preload(this, str);
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String userWords(String str) {
        return Capability.DefaultImpls.userWords(this, str);
    }

    public final ScreenPort getScreen() {
        return this.screen;
    }

    public final boolean getDeepLinks() {
        return this.deepLinks;
    }

    public /* synthetic */ PhoneCapability(ScreenPort screenPort, boolean z, AppPacing appPacing, Function1 function1, Function1 function2, IdleScroll idleScroll, SmsLoginPort smsLoginPort, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenPort, z, (i & 4) != 0 ? AppPacing.INSTANCE.getOff() : appPacing, (i & 8) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoneCapability._init_$lambda$0((String) obj);
            }
        } : function1, (i & 16) != 0 ? new Function1() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhoneCapability._init_$lambda$1((String) obj));
            }
        } : function2, (i & 32) != 0 ? null : idleScroll, (i & 64) != 0 ? null : smsLoginPort);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppTempo _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AppTempo.NORMAL;
    }

    public final SmsLoginPort getSmsLogin() {
        return this.smsLogin;
    }

    public final AppDwell getDwell() {
        return this.dwell;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public String getId() {
        return this.id;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public boolean getFolds() {
        return this.folds;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public CapabilityStatus status() {
        return CapabilityStatus.Available.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public List<AgentTool> tools() {
        return this.tools;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public ScreenFamily getFamily() {
        return this.family;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Surface getSurface() {
        return this.surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String surface$lambda$2(String app) throws ArgError {
        Intrinsics.checkNotNullParameter(app, "app");
        if (ToolsKt.getPACKAGE_NAME_RE().matches(app)) {
            return app;
        }
        throw new ArgError(KnowledgeIndex.APP, "must be an Android package name");
    }

    @Override // com.wangzan101.mika.core.capability.PromptSections
    public List<String> sections(PromptEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.isOpen(getId())) {
            List<AgentTool> list = this.tools;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (AgentTool agentTool : list) {
                    if (SECTION_VERBS.contains(agentTool.getVerb()) && env.getOffered().contains(agentTool.getName())) {
                        AppAccessState appAccessStateCurrent = this.screen.getAppAccess().current();
                        String[] strArr = new String[2];
                        strArr[0] = env.gate(Prompts.INSTANCE.capability("phone"));
                        String strCapability = Prompts.INSTANCE.capability(APP_ACCESS);
                        if (appAccessStateCurrent.getAvailable() && appAccessStateCurrent.getBlocked().isEmpty()) {
                            strCapability = null;
                        }
                        strArr[1] = strCapability;
                        return CollectionsKt.listOfNotNull((Object[]) strArr);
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
        this.dwell.setOnIdleScroll(new Function0() { // from class: com.wangzan101.mika.core.cap.phone.PhoneCapability$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneCapability.onTaskStart$lambda$5(ctx, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onTaskStart$lambda$5(ToolContext toolContext, PhoneCapability phoneCapability) {
        ScreenSession screenSession = ScreenContextKt.getSessions(toolContext).get(phoneCapability.getId());
        if (screenSession != null) {
            screenSession.movedByMika();
        }
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onUserAnswered(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.dwell.userAnswered();
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void onOutwardEnd(ToolContext ctx, String site, boolean done) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(site, "site");
        this.dwell.outwardEnd(site, done);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.capability.Capability
    public Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objBefore = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objBefore);
                if (!this.dwell.getPaced()) {
                    return Paced.INSTANCE.getNONE();
                }
                ScreenSession screenSession = ScreenContextKt.getSessions(toolContext).get(getId());
                ScreenSnapshot lastSnapshot = screenSession != null ? screenSession.getLastSnapshot() : null;
                AppDwell appDwell = this.dwell;
                String packageName = lastSnapshot != null ? lastSnapshot.getPackageName() : null;
                boolean z2 = false;
                int iTextChars$core = lastSnapshot != null ? INSTANCE.textChars$core(lastSnapshot) : 0;
                if (!z && CollectionsKt.contains(BROWSES, verb)) {
                    z2 = true;
                }
                ScreenPort screenPort = CollectionsKt.contains(IDLE_BEFORE, verb) ? this.screen : null;
                anonymousClass2.label = 1;
                objBefore = appDwell.before(packageName, iTextChars$core, z2, screenPort, anonymousClass2);
                if (objBefore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBefore);
            }
            AppDwell.Dwelt dwelt = (AppDwell.Dwelt) objBefore;
            return new Paced(dwelt.getWaitMs(), dwelt.getIdleScrolls(), null, 4, null);
        } catch (DwellStop e) {
            return new Paced(0L, 0, DwellStopKt.dwellStopped(e), 3, null);
        }
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public void afterWrite(ToolContext ctx, Verb verb, JsonObject result) {
        ScreenSnapshot lastSnapshot;
        String contentOrNull;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.dwell.getPaced()) {
            Object obj = result.get("effect");
            String packageName = null;
            JsonObject jsonObject = obj instanceof JsonObject ? (JsonObject) obj : null;
            EffectKind.Companion companion = EffectKind.INSTANCE;
            JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get((Object) "kind") : null;
            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
            EffectKind effectKindOf = companion.of(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
            boolean z = effectKindOf == EffectKind.Done || effectKindOf == EffectKind.PlaceChanged;
            JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get((Object) "to") : null;
            JsonPrimitive jsonPrimitive2 = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
            if (jsonPrimitive2 == null || (contentOrNull = JsonElementKt.getContentOrNull(jsonPrimitive2)) == null) {
                ScreenSession screenSession = ScreenContextKt.getSessions(ctx).get(getId());
                if (screenSession != null && (lastSnapshot = screenSession.getLastSnapshot()) != null) {
                    packageName = lastSnapshot.getPackageName();
                }
            } else {
                packageName = contentOrNull;
            }
            this.dwell.after(packageName, z, verb != Verb.Scroll);
        }
    }

    @Override // com.wangzan101.mika.core.capability.Capability
    public Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation) {
        ScreenSession screenSession = ScreenContextKt.getSessions(toolContext).get(getId());
        if (screenSession == null) {
            return null;
        }
        Object objFreshLook$default = ScreenSession.freshLook$default(screenSession, z, null, continuation, 2, null);
        return objFreshLook$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFreshLook$default : (Look) objFreshLook$default;
    }

    public final int getCommandFailures() {
        return this.commandFailures;
    }

    public final void setCommandFailures(int i) {
        this.commandFailures = i;
    }

    public final boolean getCommandSteered() {
        return this.commandSteered;
    }

    public final void setCommandSteered(boolean z) {
        this.commandSteered = z;
    }

    /* JADX INFO: compiled from: PhoneCapability.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/core/cap/phone/PhoneCapability$Companion;", "", "<init>", "()V", "KEY", "Lcom/wangzan101/mika/core/capability/CapabilityKey;", "Lcom/wangzan101/mika/core/cap/phone/PhoneCapability;", "getKEY", "()Lcom/wangzan101/mika/core/capability/CapabilityKey;", "SECTION_VERBS", "", "Lcom/wangzan101/mika/core/tool/Verb;", "APP_ACCESS", "", "BROWSES", "IDLE_BEFORE", "textChars", "", "s", "Lcom/wangzan101/mika/core/screen/uistate/ScreenSnapshot;", "textChars$core", "tools", "", "Lcom/wangzan101/mika/core/tool/AgentTool;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapabilityKey<PhoneCapability> getKEY() {
            return PhoneCapability.KEY;
        }

        public final int textChars$core(ScreenSnapshot s) {
            Intrinsics.checkNotNullParameter(s, "s");
            List<UiElement> elements = s.getElements();
            ArrayList<UiElement> arrayList = new ArrayList();
            for (Object obj : elements) {
                UiElement uiElement = (UiElement) obj;
                if (!uiElement.getEditable() && !uiElement.getHint()) {
                    arrayList.add(obj);
                }
            }
            int iCodePointCount = 0;
            for (UiElement uiElement2 : arrayList) {
                iCodePointCount += uiElement2.getName().codePointCount(0, uiElement2.getName().length());
            }
            return iCodePointCount;
        }

        public final List<AgentTool> tools() {
            return PhoneGroup.INSTANCE.getTools();
        }
    }
}
