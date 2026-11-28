package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenCheck;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSession;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.ScreenState;
import com.wangzan101.mika.core.screen.uistate.UiElement;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: Diagnose.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/Diagnose;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Diagnose extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    /* JADX INFO: compiled from: Diagnose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenState.values().length];
            try {
                iArr[ScreenState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenState.BLANK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ScreenState.PROTECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ScreenState.CAPTURE_UNAVAILABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ScreenState.NEEDS_HUMAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Diagnose$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: Diagnose.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Diagnose", f = "Diagnose.kt", i = {0, 0, 1}, l = {30, 55}, m = "execute", n = {"ctx", "place", "place"}, s = {"L$0", "L$1", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Diagnose.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Diagnose(ScreenFamily f) {
        super(f, "diagnose");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Diagnose;
        this.label = "检查屏幕";
        this.risk = Risk.Write;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Diagnose$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Diagnose.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return this.label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(Diagnose diagnose) {
        return new ToolDef(diagnose.getName(), diagnose.describe(new Pair[0]), null, null, 12, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:? A[LOOP:0: B:34:0x00a1->B:43:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
        final String str;
        final String str2;
        List<UiElement> elements;
        Iterator<T> it;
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
        Object objSnapshot$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        final boolean z = false;
        if (i != 0) {
            if (i == 1) {
                str = (String) anonymousClass1.L$1;
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSnapshot$default);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objSnapshot$default);
            }
            final ScreenSnapshot screenSnapshot = (ScreenSnapshot) objSnapshot$default;
            elements = screenSnapshot.getElements();
            if ((elements instanceof Collection) || !elements.isEmpty()) {
                it = elements.iterator();
                while (it.hasNext()) {
                    if (((UiElement) it.next()).getMeaningful()) {
                        z = true;
                        break;
                    }
                }
            }
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Diagnose$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Diagnose.execute$lambda$7(str2, screenSnapshot, z, (JsonObjectBuilder) obj);
                }
            });
        }
        ResultKt.throwOnFailure(objSnapshot$default);
        String placeKey = getFamily().getPlaceKey();
        ScreenPort screen = ScreenContextKt.getScreen(toolContext);
        anonymousClass1.L$0 = toolContext;
        anonymousClass1.L$1 = placeKey;
        anonymousClass1.label = 1;
        Object objCheckScreen = screen.checkScreen(anonymousClass1);
        if (objCheckScreen == coroutine_suspended) {
            return coroutine_suspended;
        }
        toolContext2 = toolContext;
        str = placeKey;
        objSnapshot$default = objCheckScreen;
        final ScreenCheck screenCheck = (ScreenCheck) objSnapshot$default;
        if (screenCheck != null) {
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Diagnose$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Diagnose.execute$lambda$4$lambda$3(str, screenCheck, this, (JsonObjectBuilder) obj);
                }
            });
        }
        ScreenSession session = ScreenContextKt.getSession(toolContext2);
        anonymousClass1.L$0 = str;
        anonymousClass1.L$1 = null;
        anonymousClass1.label = 2;
        objSnapshot$default = ScreenSession.snapshot$default(session, false, anonymousClass1, 1, null);
        if (objSnapshot$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        final ScreenSnapshot screenSnapshot2 = (ScreenSnapshot) objSnapshot$default;
        elements = screenSnapshot2.getElements();
        if (elements instanceof Collection) {
            it = elements.iterator();
            while (it.hasNext()) {
                if (((UiElement) it.next()).getMeaningful()) {
                    z = true;
                    break;
                }
            }
        } else {
            it = elements.iterator();
            while (it.hasNext()) {
                if (((UiElement) it.next()).getMeaningful()) {
                    z = true;
                    break;
                }
            }
        }
        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Diagnose$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Diagnose.execute$lambda$7(str2, screenSnapshot2, z, (JsonObjectBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4$lambda$3(String str, ScreenCheck screenCheck, Diagnose diagnose, JsonObjectBuilder ok) {
        String str2;
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, str, screenCheck.getCurrentApp());
        JsonElementBuildersKt.put(ok, "state", screenCheck.getState().getWire());
        JsonElementBuildersKt.put(ok, "usable", Boolean.valueOf(screenCheck.getState() == ScreenState.NORMAL));
        JsonElementBuildersKt.put(ok, "needsHuman", Boolean.valueOf(screenCheck.getNeedsHuman()));
        String takeoverReason = screenCheck.getTakeoverReason();
        if (takeoverReason != null) {
            JsonElementBuildersKt.put(ok, "takeoverReason", takeoverReason);
        }
        String cause = screenCheck.getCause();
        if (cause != null) {
            JsonElementBuildersKt.put(ok, "cause", cause);
        }
        switch (WhenMappings.$EnumSwitchMapping$0[screenCheck.getState().ordinal()]) {
            case 1:
                if (Intrinsics.areEqual(screenCheck.getTakeoverReason(), ScreenDiagnosis.UNSUPPORTED_BROWSER)) {
                    JsonElementBuildersKt.put(ok, "hint", ToolResultsKt.getHINT_UNSUPPORTED_BROWSER());
                }
                Unit unit = Unit.INSTANCE;
                break;
            case 2:
                if (screenCheck.getCurrentApp() == null && Intrinsics.areEqual(screenCheck.getCause(), ScreenDiagnosis.NO_WINDOW)) {
                    str2 = Feedback.INSTANCE.get(diagnose.getFamily().getEmptyHint());
                } else {
                    str2 = (screenCheck.getCurrentApp() == null || !Intrinsics.areEqual(screenCheck.getCause(), ScreenDiagnosis.UNREADABLE_WINDOW)) ? Feedback.INSTANCE.get("screen.blank") : Feedback.INSTANCE.format("unreadable_window", TuplesKt.to(KnowledgeIndex.APP, screenCheck.getCurrentApp()));
                }
                JsonElementBuildersKt.put(ok, "hint", str2);
                break;
            case 3:
                JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.get("screen.loading"));
                break;
            case 4:
                JsonElementBuildersKt.put(ok, "hint", ToolResultsKt.getHINT_PROTECTED());
                break;
            case 5:
                JsonElementBuildersKt.put(ok, "hint", ToolResultsKt.getHINT_DISPLAY_CAPTURE());
                break;
            case 6:
                JsonElementBuildersKt.put(ok, "hint", Intrinsics.areEqual(screenCheck.getTakeoverReason(), "access_blocked") ? Feedback.INSTANCE.get("barrier.access_blocked") : Feedback.INSTANCE.format("screen.needs_human", TuplesKt.to(HelperHandoff.KEY_REASON, screenCheck.getTakeoverReason())));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$7(String str, ScreenSnapshot screenSnapshot, boolean z, JsonObjectBuilder ok) {
        String str2;
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        String packageName = screenSnapshot.getPackageName();
        if (packageName == null) {
            packageName = screenSnapshot.getUnreadableApp();
        }
        JsonElementBuildersKt.put(ok, str, packageName);
        JsonElementBuildersKt.put(ok, "usable", Boolean.valueOf(z));
        JsonElementBuildersKt.put(ok, "needsHuman", (Boolean) false);
        if (!z) {
            String unreadableApp = screenSnapshot.getUnreadableApp();
            if (unreadableApp == null || (str2 = Feedback.INSTANCE.format("unreadable_window", TuplesKt.to(KnowledgeIndex.APP, unreadableApp))) == null) {
                str2 = Feedback.INSTANCE.get("screen.no_elements");
            }
            JsonElementBuildersKt.put(ok, "hint", str2);
        }
        return Unit.INSTANCE;
    }
}
