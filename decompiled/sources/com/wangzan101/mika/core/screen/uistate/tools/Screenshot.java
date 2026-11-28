package com.wangzan101.mika.core.screen.uistate.tools;

import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.ScreenContextKt;
import com.wangzan101.mika.core.screen.uistate.ScreenDiagnosis;
import com.wangzan101.mika.core.screen.uistate.ScreenFamily;
import com.wangzan101.mika.core.screen.uistate.ScreenPort;
import com.wangzan101.mika.core.screen.uistate.ScreenSessionKt;
import com.wangzan101.mika.core.screen.uistate.ScreenSnapshot;
import com.wangzan101.mika.core.screen.visual.Recall;
import com.wangzan101.mika.core.screen.visual.Shots;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.core.workspace.SandboxError;
import com.wangzan101.mika.settings.SkinSpec;
import java.util.List;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: ReadTools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u0010\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010#R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/wangzan101/mika/core/screen/uistate/tools/Screenshot;", "Lcom/wangzan101/mika/core/screen/uistate/tools/ScreenTool;", "f", "Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;", "<init>", "(Lcom/wangzan101/mika/core/screen/uistate/ScreenFamily;)V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "def$delegate", "Lkotlin/Lazy;", "usable", "", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "readOnly", "args", "Lkotlinx/serialization/json/JsonObject;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Screenshot extends ScreenTool {

    /* JADX INFO: renamed from: def$delegate, reason: from kotlin metadata */
    private final Lazy def;
    private final String label;
    private final Risk risk;
    private final Verb verb;

    /* JADX INFO: renamed from: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: ReadTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.screen.uistate.tools.Screenshot", f = "ReadTools.kt", i = {0, 0, 0, 1, 1, 1, 3, 3, 3, 4, 4}, l = {68, 72, 74, 81, SkinSpec.DEFAULT_SCRIM}, m = "execute", n = {"ctx", "savePath", "screen", "ctx", "savePath", "screen", "ctx", "savePath", "png", "ctx", "png"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1"})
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
            return Screenshot.this.execute(null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Screenshot(ScreenFamily f) {
        super(f, "screenshot");
        Intrinsics.checkNotNullParameter(f, "f");
        this.verb = Verb.Screenshot;
        this.label = "截图";
        this.risk = Risk.Read;
        this.def = LazyKt.lazy(new Function0() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Screenshot.def_delegate$lambda$0(this.f$0);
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
    public static final ToolDef def_delegate$lambda$0(Screenshot screenshot) {
        return new ToolDef(screenshot.getName(), screenshot.describe(new Pair[0]), MapsKt.mapOf(TuplesKt.to("savePath", ToolDefKt.str$default("Optional new PNG path under /workspace. Save the screenshot there, then use share_file to give it to the user.", null, 2, null))), null, 8, null);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return (ToolDef) this.def.getValue();
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool
    protected boolean usable(ToolContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return ctx.getConfig().getVisionEnabled() || ctx.getConfig().getSaveScreenshot() != null;
    }

    @Override // com.wangzan101.mika.core.screen.uistate.tools.ScreenTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return !args.containsKey((Object) "savePath");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    /* JADX WARN: Code duplicated, block: B:53:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0169  */
    /* JADX WARN: Code duplicated, block: B:58:0x0172  */
    /* JADX WARN: Code duplicated, block: B:60:0x017f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:63:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0190  */
    /* JADX WARN: Code duplicated, block: B:67:0x019e  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a9 A[DONT_INVERT, PHI: r0 r7 r12
  0x01a9: PHI (r0v32 byte[]) = (r0v22 byte[]), (r0v38 byte[]) binds: [B:60:0x017f, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r7v4 com.wangzan101.mika.core.tool.ToolContext) = (r7v3 com.wangzan101.mika.core.tool.ToolContext), (r7v6 com.wangzan101.mika.core.tool.ToolContext) binds: [B:60:0x017f, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v5 java.lang.String) binds: [B:60:0x017f, B:69:0x01a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:72:0x01af A[Catch: SandboxError -> 0x0047, TRY_ENTER, TryCatch #0 {SandboxError -> 0x0047, blocks: (B:16:0x0042, B:76:0x01cc, B:72:0x01af), top: B:106:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x0214  */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:93:0x0221  */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0232  */
    /* JADX WARN: Code duplicated, block: B:98:0x0237  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        String strStr$default;
        ScreenPort screenPort;
        ToolContext toolContext2;
        ToolContext toolContext3;
        byte[] bArr;
        Object objIsProtected;
        String str;
        byte[] bArr2;
        String captureError;
        Object objInvoke;
        byte[] bArr3;
        ToolContext toolContext4;
        ToolContext toolContext5;
        final byte[] bArr4;
        final String str2;
        final ScreenSnapshot lastSnapshot;
        final int next;
        String packageName;
        String strScreenText;
        byte[] bArr5;
        List listEmptyList;
        List listListOf;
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
        Object objScreenshotPng = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objScreenshotPng);
                strStr$default = Args.str$default(args, "savePath", 0, 4096, 2, null);
                if (strStr$default == null && !toolContext.getConfig().getVisionEnabled()) {
                    return ToolResultsKt.fail$default("save_path_required", "This model cannot view images. Set savePath to a new .png path under /workspace to capture a screenshot for the user.", false, 4, null);
                }
                if (strStr$default != null && toolContext.getConfig().getSaveScreenshot() == null) {
                    return ToolResultsKt.fail$default("screenshot_save_unavailable", "Saving screenshots is not available for this task.", false, 4, null);
                }
                ScreenPort screen = ScreenContextKt.getScreen(toolContext);
                anonymousClass1.L$0 = toolContext;
                anonymousClass1.L$1 = strStr$default;
                anonymousClass1.L$2 = screen;
                anonymousClass1.label = 1;
                Object objIsProtected2 = screen.isProtected(anonymousClass1);
                if (objIsProtected2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                screenPort = screen;
                objScreenshotPng = objIsProtected2;
                toolContext2 = toolContext;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ResultKt.throwOnFailure(objScreenshotPng);
                            captureError = ((ScreenSnapshot) objScreenshotPng).getCaptureError();
                            if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                                return ToolResultsKt.fail(captureError, ToolResultsKt.getHINT_DISPLAY_CAPTURE(), false);
                            }
                            return ToolResultsKt.fail$default("screenshot_unavailable", Feedback.INSTANCE.get("screenshot_unavailable"), false, 4, null);
                        }
                        if (i == 4) {
                            bArr2 = (byte[]) anonymousClass1.L$2;
                            str = (String) anonymousClass1.L$1;
                            toolContext3 = (ToolContext) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objScreenshotPng);
                            if (((Boolean) objScreenshotPng).booleanValue()) {
                                return ToolResultsKt.fail$default("protected_content", ToolResultsKt.getHINT_PROTECTED(), false, 4, null);
                            }
                            bArr = bArr2;
                            strStr$default = str;
                            if (strStr$default == null) {
                                toolContext5 = toolContext3;
                                bArr4 = bArr;
                                str2 = null;
                            } else {
                                Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot = toolContext3.getConfig().getSaveScreenshot();
                                Intrinsics.checkNotNull(saveScreenshot);
                                anonymousClass1.L$0 = toolContext3;
                                anonymousClass1.L$1 = bArr;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.label = 5;
                                objInvoke = saveScreenshot.invoke(strStr$default, bArr, anonymousClass1);
                                if (objInvoke == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                bArr3 = bArr;
                                objScreenshotPng = objInvoke;
                                toolContext4 = toolContext3;
                            }
                            lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext5);
                            Shots shots = toolContext5.getShots();
                            next = shots.next();
                            int currentStep = toolContext5.getCurrentStep();
                            if (lastSnapshot != null) {
                                packageName = lastSnapshot.getPackageName();
                            } else {
                                packageName = null;
                            }
                            if (lastSnapshot != null) {
                                strScreenText = ScreenSessionKt.screenText(lastSnapshot);
                            } else {
                                strScreenText = null;
                            }
                            if (strScreenText == null) {
                                strScreenText = "";
                            }
                            shots.remember(new Recall(next, currentStep, packageName, bArr4, strScreenText));
                            JsonObject jsonObjectOkObj = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Screenshot.execute$lambda$4(lastSnapshot, next, str2, bArr4, (JsonObjectBuilder) obj);
                                }
                            });
                            if (toolContext5.getConfig().getVisionEnabled()) {
                                bArr5 = bArr4;
                            } else {
                                bArr5 = null;
                            }
                            if (toolContext5.getConfig().getVisionEnabled()) {
                                listEmptyList = CollectionsKt.listOf(Boxing.boxInt(next));
                            } else {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            List list = listEmptyList;
                            if (str2 == null) {
                                listListOf = CollectionsKt.emptyList();
                            } else {
                                listListOf = CollectionsKt.listOf(Verb.ShareFile);
                            }
                            return new ToolExecution(jsonObjectOkObj, bArr5, null, null, null, null, null, null, list, null, null, 0L, listListOf, null, 12028, null);
                        }
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bArr3 = (byte[]) anonymousClass1.L$1;
                        toolContext4 = (ToolContext) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objScreenshotPng);
                        str2 = (String) objScreenshotPng;
                        toolContext5 = toolContext4;
                        bArr4 = bArr3;
                        lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext5);
                        Shots shots2 = toolContext5.getShots();
                        next = shots2.next();
                        int currentStep2 = toolContext5.getCurrentStep();
                        if (lastSnapshot != null) {
                            packageName = lastSnapshot.getPackageName();
                        } else {
                            packageName = null;
                        }
                        if (lastSnapshot != null) {
                            strScreenText = ScreenSessionKt.screenText(lastSnapshot);
                        } else {
                            strScreenText = null;
                        }
                        if (strScreenText == null) {
                            strScreenText = "";
                        }
                        shots2.remember(new Recall(next, currentStep2, packageName, bArr4, strScreenText));
                        JsonObject jsonObjectOkObj2 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Screenshot.execute$lambda$4(lastSnapshot, next, str2, bArr4, (JsonObjectBuilder) obj);
                            }
                        });
                        if (toolContext5.getConfig().getVisionEnabled()) {
                            bArr5 = bArr4;
                        } else {
                            bArr5 = null;
                        }
                        if (toolContext5.getConfig().getVisionEnabled()) {
                            listEmptyList = CollectionsKt.listOf(Boxing.boxInt(next));
                        } else {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        List list2 = listEmptyList;
                        if (str2 == null) {
                            listListOf = CollectionsKt.emptyList();
                        } else {
                            listListOf = CollectionsKt.listOf(Verb.ShareFile);
                        }
                        return new ToolExecution(jsonObjectOkObj2, bArr5, null, null, null, null, null, null, list2, null, null, 0L, listListOf, null, 12028, null);
                    }
                    screenPort = (ScreenPort) anonymousClass1.L$2;
                    String str3 = (String) anonymousClass1.L$1;
                    ToolContext toolContext6 = (ToolContext) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objScreenshotPng);
                    strStr$default = str3;
                    toolContext3 = toolContext6;
                    bArr = (byte[]) objScreenshotPng;
                    if (bArr == null) {
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 3;
                        objScreenshotPng = screenPort.peek(anonymousClass1);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        captureError = ((ScreenSnapshot) objScreenshotPng).getCaptureError();
                        if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                            return ToolResultsKt.fail(captureError, ToolResultsKt.getHINT_DISPLAY_CAPTURE(), false);
                        }
                        return ToolResultsKt.fail$default("screenshot_unavailable", Feedback.INSTANCE.get("screenshot_unavailable"), false, 4, null);
                    }
                    if (strStr$default != null) {
                        anonymousClass1.L$0 = toolContext3;
                        anonymousClass1.L$1 = strStr$default;
                        anonymousClass1.L$2 = bArr;
                        anonymousClass1.label = 4;
                        objIsProtected = screenPort.isProtected(anonymousClass1);
                        if (objIsProtected == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = strStr$default;
                        bArr2 = bArr;
                        objScreenshotPng = objIsProtected;
                        if (((Boolean) objScreenshotPng).booleanValue()) {
                            return ToolResultsKt.fail$default("protected_content", ToolResultsKt.getHINT_PROTECTED(), false, 4, null);
                        }
                        bArr = bArr2;
                        strStr$default = str;
                        if (strStr$default == null) {
                            toolContext5 = toolContext3;
                            bArr4 = bArr;
                            str2 = null;
                        } else {
                            Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot2 = toolContext3.getConfig().getSaveScreenshot();
                            Intrinsics.checkNotNull(saveScreenshot2);
                            anonymousClass1.L$0 = toolContext3;
                            anonymousClass1.L$1 = bArr;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.label = 5;
                            objInvoke = saveScreenshot2.invoke(strStr$default, bArr, anonymousClass1);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bArr3 = bArr;
                            objScreenshotPng = objInvoke;
                            toolContext4 = toolContext3;
                            str2 = (String) objScreenshotPng;
                            toolContext5 = toolContext4;
                            bArr4 = bArr3;
                        }
                    } else if (strStr$default == null) {
                        toolContext5 = toolContext3;
                        bArr4 = bArr;
                        str2 = null;
                    } else {
                        Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot3 = toolContext3.getConfig().getSaveScreenshot();
                        Intrinsics.checkNotNull(saveScreenshot3);
                        anonymousClass1.L$0 = toolContext3;
                        anonymousClass1.L$1 = bArr;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 5;
                        objInvoke = saveScreenshot3.invoke(strStr$default, bArr, anonymousClass1);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bArr3 = bArr;
                        objScreenshotPng = objInvoke;
                        toolContext4 = toolContext3;
                        str2 = (String) objScreenshotPng;
                        toolContext5 = toolContext4;
                        bArr4 = bArr3;
                    }
                    lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext5);
                    Shots shots3 = toolContext5.getShots();
                    next = shots3.next();
                    int currentStep3 = toolContext5.getCurrentStep();
                    if (lastSnapshot != null) {
                        packageName = lastSnapshot.getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (lastSnapshot != null) {
                        strScreenText = ScreenSessionKt.screenText(lastSnapshot);
                    } else {
                        strScreenText = null;
                    }
                    if (strScreenText == null) {
                        strScreenText = "";
                    }
                    shots3.remember(new Recall(next, currentStep3, packageName, bArr4, strScreenText));
                    JsonObject jsonObjectOkObj3 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Screenshot.execute$lambda$4(lastSnapshot, next, str2, bArr4, (JsonObjectBuilder) obj);
                        }
                    });
                    if (toolContext5.getConfig().getVisionEnabled()) {
                        bArr5 = bArr4;
                    } else {
                        bArr5 = null;
                    }
                    if (toolContext5.getConfig().getVisionEnabled()) {
                        listEmptyList = CollectionsKt.listOf(Boxing.boxInt(next));
                    } else {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List list3 = listEmptyList;
                    if (str2 == null) {
                        listListOf = CollectionsKt.emptyList();
                    } else {
                        listListOf = CollectionsKt.listOf(Verb.ShareFile);
                    }
                    return new ToolExecution(jsonObjectOkObj3, bArr5, null, null, null, null, null, null, list3, null, null, 0L, listListOf, null, 12028, null);
                }
                screenPort = (ScreenPort) anonymousClass1.L$2;
                strStr$default = (String) anonymousClass1.L$1;
                toolContext2 = (ToolContext) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objScreenshotPng);
            }
            if (!((Boolean) objScreenshotPng).booleanValue()) {
                anonymousClass1.L$0 = toolContext2;
                anonymousClass1.L$1 = strStr$default;
                anonymousClass1.L$2 = screenPort;
                anonymousClass1.label = 2;
                objScreenshotPng = screenPort.screenshotPng(anonymousClass1);
                if (objScreenshotPng == coroutine_suspended) {
                    return coroutine_suspended;
                }
                toolContext3 = toolContext2;
                bArr = (byte[]) objScreenshotPng;
                if (bArr == null) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 3;
                    objScreenshotPng = screenPort.peek(anonymousClass1);
                    if (objScreenshotPng == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    captureError = ((ScreenSnapshot) objScreenshotPng).getCaptureError();
                    if (Intrinsics.areEqual(captureError, ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE)) {
                        return ToolResultsKt.fail(captureError, ToolResultsKt.getHINT_DISPLAY_CAPTURE(), false);
                    }
                    return ToolResultsKt.fail$default("screenshot_unavailable", Feedback.INSTANCE.get("screenshot_unavailable"), false, 4, null);
                }
                if (strStr$default != null) {
                    anonymousClass1.L$0 = toolContext3;
                    anonymousClass1.L$1 = strStr$default;
                    anonymousClass1.L$2 = bArr;
                    anonymousClass1.label = 4;
                    objIsProtected = screenPort.isProtected(anonymousClass1);
                    if (objIsProtected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = strStr$default;
                    bArr2 = bArr;
                    objScreenshotPng = objIsProtected;
                    if (((Boolean) objScreenshotPng).booleanValue()) {
                        return ToolResultsKt.fail$default("protected_content", ToolResultsKt.getHINT_PROTECTED(), false, 4, null);
                    }
                    bArr = bArr2;
                    strStr$default = str;
                    if (strStr$default == null) {
                        toolContext5 = toolContext3;
                        bArr4 = bArr;
                        str2 = null;
                    } else {
                        Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot4 = toolContext3.getConfig().getSaveScreenshot();
                        Intrinsics.checkNotNull(saveScreenshot4);
                        anonymousClass1.L$0 = toolContext3;
                        anonymousClass1.L$1 = bArr;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 5;
                        objInvoke = saveScreenshot4.invoke(strStr$default, bArr, anonymousClass1);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bArr3 = bArr;
                        objScreenshotPng = objInvoke;
                        toolContext4 = toolContext3;
                        str2 = (String) objScreenshotPng;
                        toolContext5 = toolContext4;
                        bArr4 = bArr3;
                    }
                } else if (strStr$default == null) {
                    toolContext5 = toolContext3;
                    bArr4 = bArr;
                    str2 = null;
                } else {
                    Function3<String, byte[], Continuation<? super String>, Object> saveScreenshot5 = toolContext3.getConfig().getSaveScreenshot();
                    Intrinsics.checkNotNull(saveScreenshot5);
                    anonymousClass1.L$0 = toolContext3;
                    anonymousClass1.L$1 = bArr;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 5;
                    objInvoke = saveScreenshot5.invoke(strStr$default, bArr, anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bArr3 = bArr;
                    objScreenshotPng = objInvoke;
                    toolContext4 = toolContext3;
                    str2 = (String) objScreenshotPng;
                    toolContext5 = toolContext4;
                    bArr4 = bArr3;
                }
                lastSnapshot = ScreenContextKt.getLastSnapshot(toolContext5);
                Shots shots4 = toolContext5.getShots();
                next = shots4.next();
                int currentStep4 = toolContext5.getCurrentStep();
                if (lastSnapshot != null) {
                    packageName = lastSnapshot.getPackageName();
                } else {
                    packageName = null;
                }
                if (lastSnapshot != null) {
                    strScreenText = ScreenSessionKt.screenText(lastSnapshot);
                } else {
                    strScreenText = null;
                }
                if (strScreenText == null) {
                    strScreenText = "";
                }
                shots4.remember(new Recall(next, currentStep4, packageName, bArr4, strScreenText));
                JsonObject jsonObjectOkObj4 = ToolResultsKt.okObj(new Function1() { // from class: com.wangzan101.mika.core.screen.uistate.tools.Screenshot$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Screenshot.execute$lambda$4(lastSnapshot, next, str2, bArr4, (JsonObjectBuilder) obj);
                    }
                });
                if (toolContext5.getConfig().getVisionEnabled()) {
                    bArr5 = bArr4;
                } else {
                    bArr5 = null;
                }
                if (toolContext5.getConfig().getVisionEnabled()) {
                    listEmptyList = CollectionsKt.listOf(Boxing.boxInt(next));
                } else {
                    listEmptyList = CollectionsKt.emptyList();
                }
                List list4 = listEmptyList;
                if (str2 == null) {
                    listListOf = CollectionsKt.emptyList();
                } else {
                    listListOf = CollectionsKt.listOf(Verb.ShareFile);
                }
                return new ToolExecution(jsonObjectOkObj4, bArr5, null, null, null, null, null, null, list4, null, null, 0L, listListOf, null, 12028, null);
            }
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "protected_content");
            JsonElementBuildersKt.put(jsonObjectBuilder, "protected", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(jsonObjectBuilder, "message", ToolResultsKt.getHINT_PROTECTED());
            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
            return new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
        } catch (SandboxError e) {
            String code = e.getCode();
            String message = e.getMessage();
            if (message == null) {
                message = e.getCode();
            }
            return ToolResultsKt.fail(code, message, e.getRecoverable());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$4(ScreenSnapshot screenSnapshot, int i, String str, byte[] bArr, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        if (screenSnapshot != null) {
            JsonElementBuildersKt.put(okObj, "width", Integer.valueOf(screenSnapshot.getWidth()));
            JsonElementBuildersKt.put(okObj, "height", Integer.valueOf(screenSnapshot.getHeight()));
        }
        JsonElementBuildersKt.put(okObj, "screenshotId", Integer.valueOf(i));
        if (str != null) {
            JsonElementBuildersKt.put(okObj, "path", str);
            JsonElementBuildersKt.put(okObj, "size", Integer.valueOf(bArr.length));
            JsonElementBuildersKt.put(okObj, "hint", "Use share_file with this path to deliver the screenshot to the user.");
        }
        return Unit.INSTANCE;
    }
}
