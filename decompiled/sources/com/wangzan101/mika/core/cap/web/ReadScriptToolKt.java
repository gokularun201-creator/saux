package com.wangzan101.mika.core.cap.web;

import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.uistate.WebInfo;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadScriptTool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002\u001a8\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"timeoutProp", "Lkotlinx/serialization/json/JsonObject;", "readScript", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "code", "", "args", "timeoutMs", "", "what", "(Lcom/wangzan101/mika/core/tool/ToolContext;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadScriptToolKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ReadScriptToolKt$readScript$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadScriptTool.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ReadScriptToolKt", f = "ReadScriptTool.kt", i = {0, 0}, l = {31}, m = "readScript", n = {"ctx", "what"}, s = {"L$0", "L$1"})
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
            return ReadScriptToolKt.readScript(null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JsonObject timeoutProp() {
        return ToolDefKt.m7936int("Time limit, 1000-30000 ms (default 10000).", 1000, 30000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object readScript(ToolContext toolContext, String str, JsonObject jsonObject, int i, String str2, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        WebInfo web;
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
        Object objEvaluate = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objEvaluate);
                WebPort web2 = WebCapabilityKt.getWeb(toolContext);
                Intrinsics.checkNotNull(web2);
                anonymousClass2.L$0 = toolContext;
                anonymousClass2.L$1 = str2;
                anonymousClass2.label = 1;
                objEvaluate = web2.evaluate(str, i, jsonObject, anonymousClass2);
                if (objEvaluate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) anonymousClass2.L$1;
                toolContext = (ToolContext) anonymousClass2.L$0;
                ResultKt.throwOnFailure(objEvaluate);
            }
            final EvalJs evalJs = (EvalJs) objEvaluate;
            ScreenSnapshot lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext);
            String url = (lastSnapshot == null || (web = lastSnapshot.getWeb()) == null) ? null : web.getUrl();
            if (evalJs instanceof EvalJs.Failed) {
                EvalJs.Failed failed = (EvalJs.Failed) evalJs;
                return ToolResultsKt.fail$default(failed.getError(), failed.getMessage(), false, 4, null);
            }
            if (!(evalJs instanceof EvalJs.Ok)) {
                throw new NoWhenBranchMatchedException();
            }
            ToolExecution toolExecutionOk = ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.ReadScriptToolKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadScriptToolKt.readScript$lambda$0(evalJs, (JsonObjectBuilder) obj);
                }
            });
            Observation[] observationArr = new Observation[1];
            observationArr[0] = PageReadsKt.webRead$default(str2 + "(" + (url == null ? "当前网页" : url) + ")\n" + ((EvalJs.Ok) evalJs).getJson(), url, null, 4, null);
            return toolExecutionOk.observing(observationArr);
        } catch (WebDialogOpen unused) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed unused2) {
            return ToolResultsKt.failCode(WebScreen.TAB_CRASHED);
        } catch (WebTabHandedOver unused3) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readScript$lambda$0(EvalJs evalJs, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        EvalJs.Ok ok2 = (EvalJs.Ok) evalJs;
        JsonElementBuildersKt.put(ok, "result", Untrusted.INSTANCE.wrap(ok2.getJson()));
        JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(ok2.getTruncated()));
        if (ok2.getFresh()) {
            JsonElementBuildersKt.put(ok, "state", "new");
        }
        return Unit.INSTANCE;
    }
}
