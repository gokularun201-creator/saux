package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.vision.Locator;
import com.wangzan101.mika.core.screen.vision.ScreenUnavailable;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: VisionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/Describe;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Describe extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final Risk risk;
    private final Verb verb;
    private final boolean yieldsToSteer;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Describe$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Describe", f = "VisionTools.kt", i = {0}, l = {48}, m = "execute", n = {"ctx"}, s = {"L$0"})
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
            return Describe.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Describe(ScreenFamily f) {
        super(f, "describe");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Describe;
        this.risk = Risk.Read;
        this.yieldsToSteer = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Describe$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Describe.def_delegate$lambda$0(this.f$0);
            }
        });
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return this.verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return this.risk;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return this.yieldsToSteer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolDef def_delegate$lambda$0(Describe describe) {
        return new ToolDef(describe.getName(), describe.describe(new Pair[0]), MapsKt.mapOf(TuplesKt.to("task", ToolDefKt.str$default("What you want to do on this screen right now, 1-1000 characters.", null, 2, null)), TuplesKt.to(HelperHandoff.KEY_REASON, ToolDefKt.str$default("Why the element list is not enough, 1-300 characters.", null, 2, null))), CollectionsKt.listOf((Object[]) new String[]{"task", HelperHandoff.KEY_REASON}));
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool
    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getVision() != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        ToolContext toolContext2;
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
        Object objDescribe = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objDescribe);
                String strStr$default = Args.str$default(args, "task", 0, 1000, 2, null);
                Intrinsics.checkNotNull(strStr$default);
                Args.str$default(args, HelperHandoff.KEY_REASON, 0, 300, 2, null);
                Locator locator = ScreenContextKt.getLocator(toolContext);
                Intrinsics.checkNotNull(locator);
                anonymousClass1.L$0 = toolContext;
                anonymousClass1.label = 1;
                objDescribe = locator.describe(strStr$default, anonymousClass1);
                if (objDescribe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext2 = toolContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objDescribe);
            }
            final String str = (String) objDescribe;
            ScreenContextKt.setDescribed(toolContext2, true);
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Describe$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Describe.execute$lambda$2(str, (JsonObjectBuilder) obj);
                }
            });
        } catch (ScreenUnavailable e) {
            String reason = e.getReason();
            int iHashCode = reason.hashCode();
            if (iHashCode != -1477855000) {
                if (iHashCode != -290130470) {
                    if (iHashCode == 823893606 && reason.equals("no_app_open")) {
                        return ToolResultsKt.failCode("no_app_open");
                    }
                } else if (reason.equals(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                    String reason2 = e.getReason();
                    String message = e.getMessage();
                    if (message == null) {
                        message = Feedback.INSTANCE.get(ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE);
                    }
                    return ToolResultsKt.fail(reason2, message, false);
                }
            } else if (reason.equals("protected_content")) {
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                JsonElementBuildersKt.put(jsonObjectBuilder, "error", "protected_content");
                JsonElementBuildersKt.put(jsonObjectBuilder, "protected", Boxing.boxBoolean(true));
                JsonElementBuildersKt.put(jsonObjectBuilder, "message", ToolResultsKt.getHINT_PROTECTED());
                JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            }
            String reason3 = e.getReason();
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = Feedback.INSTANCE.get("screen_unavailable");
            }
            return ToolResultsKt.fail$default(reason3, message2, false, 4, null);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            Feedback feedback = Feedback.INSTANCE;
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            String message3 = e3.getMessage();
            if (message3 == null) {
                message3 = Reflection.getOrCreateKotlinClass(e3.getClass()).getSimpleName();
            }
            pairArr[0] = TuplesKt.to("error", message3);
            return ToolResultsKt.fail$default("vision_unavailable", feedback.format("vision_unavailable", pairArr), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(String str, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "description", str);
        return Unit.INSTANCE;
    }
}
