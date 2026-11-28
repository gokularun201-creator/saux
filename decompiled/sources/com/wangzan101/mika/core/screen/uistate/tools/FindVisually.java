package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.Located;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.vision.LocateResult;
import com.wangzan101.mika.core.screen.vision.Locator;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.task.TaskService;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: VisionTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/FindVisually;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "yieldsToSteer", "", "getYieldsToSteer", "()Z", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FindVisually extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final Risk risk;
    private final Verb verb;
    private final boolean yieldsToSteer;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.FindVisually$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: VisionTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.FindVisually", f = "VisionTools.kt", i = {0, 0, 0}, l = {86}, m = "execute", n = {"ctx", "target", "text"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FindVisually.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindVisually(ScreenFamily f) {
        super(f, "find_visually");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.FindVisually;
        this.risk = Risk.Read;
        this.yieldsToSteer = true;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.FindVisually$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FindVisually.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(FindVisually findVisually) {
        return new ToolDef(findVisually.getName(), findVisually.describe(new Pair[0]), MapsKt.mapOf(TuplesKt.to("target", ToolDefKt.str$default("What the element is, e.g. the search icon at the top right. 1-120 characters.", null, 2, null)), TuplesKt.to("text", ToolDefKt.str$default("The element's exact on-screen label, if it has one. 1-60 characters.", null, 2, null))), CollectionsKt.listOf("target"));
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        String strStr$default;
        String str;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strStr$default2 = Args.str$default(args, "target", 0, 120, 2, null);
            Intrinsics.checkNotNull(strStr$default2);
            strStr$default = Args.str$default(args, "text", 0, 60, 2, null);
            Locator locator = ScreenContextKt.getLocator(toolContext);
            Intrinsics.checkNotNull(locator);
            String string = strStr$default != null ? StringsKt.trim((CharSequence) strStr$default).toString() : null;
            anonymousClass1.L$0 = toolContext;
            anonymousClass1.L$1 = strStr$default2;
            anonymousClass1.L$2 = strStr$default;
            anonymousClass1.label = 1;
            Object objLocate = locator.locate(strStr$default2, string, anonymousClass1);
            if (objLocate == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = strStr$default2;
            obj = objLocate;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strStr$default = (String) anonymousClass1.L$2;
            String str2 = (String) anonymousClass1.L$1;
            ToolContext toolContext2 = (ToolContext) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            str = str2;
            toolContext = toolContext2;
        }
        final LocateResult locateResult = (LocateResult) obj;
        if (locateResult instanceof LocateResult.NotFound) {
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.FindVisually$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FindVisually.execute$lambda$1(locateResult, (JsonObjectBuilder) obj2);
                }
            });
        }
        if (!(locateResult instanceof LocateResult.Found)) {
            throw new NoWhenBranchMatchedException();
        }
        LocateResult.Found found = (LocateResult.Found) locateResult;
        ScreenContextKt.getLocatedInfo(toolContext).put(found.getRef(), new Located(str, strStr$default != null ? StringsKt.trim((CharSequence) strStr$default).toString() : null, found.getSeen(), found.getUnverified()));
        return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.FindVisually$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return FindVisually.execute$lambda$5(locateResult, (JsonObjectBuilder) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$1(LocateResult locateResult, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "found", (Boolean) false);
        LocateResult.NotFound notFound = (LocateResult.NotFound) locateResult;
        JsonElementBuildersKt.put(ok, HelperHandoff.KEY_REASON, notFound.getReason());
        JsonElementBuildersKt.put(ok, "message", notFound.getMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$5(LocateResult locateResult, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, "found", (Boolean) true);
        LocateResult.Found found = (LocateResult.Found) locateResult;
        JsonElementBuildersKt.put(ok, "ref", found.getRef());
        JsonElementBuildersKt.put(ok, "snapshotId", found.getSnapshotId());
        JsonElementBuildersKt.put(ok, "x", Integer.valueOf(found.getX()));
        JsonElementBuildersKt.put(ok, "y", Integer.valueOf(found.getY()));
        int[] box = found.getBox();
        if (box != null) {
            ArrayList arrayList = new ArrayList(box.length);
            for (int i : box) {
                arrayList.add(JsonElementKt.JsonPrimitive(Integer.valueOf(i)));
            }
            ok.put("box", new JsonArray(arrayList));
        }
        String seen = found.getSeen();
        if (seen != null) {
            JsonElementBuildersKt.put(ok, "seen", seen);
        }
        JsonElementBuildersKt.put(ok, TaskService.EXTRA_SOURCE, found.getSource());
        if (found.getUnverified()) {
            JsonElementBuildersKt.put(ok, "unverified", (Boolean) true);
        }
        String note = found.getNote();
        if (note != null) {
            JsonElementBuildersKt.put(ok, AppsAfterTask.KEY_NOTE, note);
        }
        return Unit.INSTANCE;
    }
}
