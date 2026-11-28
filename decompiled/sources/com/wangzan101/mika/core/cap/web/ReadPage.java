package com.wangzan101.mika.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.web.WebScreen;
import com.wangzan101.mika.core.prompt.Feedback;
import com.wangzan101.mika.core.prompt.Prompts;
import com.wangzan101.mika.core.safety.gate.GateTarget;
import com.wangzan101.mika.core.screen.observation.Observation;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.ArgError;
import com.wangzan101.mika.core.tool.Args;
import com.wangzan101.mika.core.tool.Concurrency;
import com.wangzan101.mika.core.tool.Entry;
import com.wangzan101.mika.core.tool.EvidenceLog;
import com.wangzan101.mika.core.tool.Risk;
import com.wangzan101.mika.core.tool.ToolContext;
import com.wangzan101.mika.core.tool.ToolDef;
import com.wangzan101.mika.core.tool.ToolDefKt;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.core.tool.ToolResultsKt;
import com.wangzan101.mika.core.tool.Verb;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PageReads.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0015X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Lcom/wangzan101/mika/core/cap/web/ReadPage;", "Lcom/wangzan101/mika/core/cap/web/WebTool;", "<init>", "()V", "verb", "Lcom/wangzan101/mika/core/tool/Verb;", "getVerb", "()Lcom/wangzan101/mika/core/tool/Verb;", "label", "", "getLabel", "()Ljava/lang/String;", "risk", "Lcom/wangzan101/mika/core/tool/Risk;", "getRisk", "()Lcom/wangzan101/mika/core/tool/Risk;", "entry", "Lcom/wangzan101/mika/core/tool/Entry;", "getEntry", "()Lcom/wangzan101/mika/core/tool/Entry;", "def", "Lcom/wangzan101/mika/core/tool/ToolDef;", "getDef", "()Lcom/wangzan101/mika/core/tool/ToolDef;", "execute", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "a", "Lcom/wangzan101/mika/core/tool/Args;", "ctx", "Lcom/wangzan101/mika/core/tool/ToolContext;", "(Lcom/wangzan101/mika/core/tool/Args;Lcom/wangzan101/mika/core/tool/ToolContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observations", "", "Lcom/wangzan101/mika/core/screen/observation/Observation;", "o", "Lkotlinx/serialization/json/JsonObject;", "r", "log", "Lcom/wangzan101/mika/core/tool/EvidenceLog;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadPage implements WebTool {
    public static final ReadPage INSTANCE = new ReadPage();
    private static final Verb verb = Verb.ReadPage;
    private static final String label = "读网页";
    private static final Risk risk = Risk.Read;
    private static final Entry entry = Entry.Alone;
    private static final ToolDef def = new ToolDef("web_read_page", Prompts.INSTANCE.tool("web_read_page", new Pair[0]), MapsKt.mapOf(TuplesKt.to(ImagesContract.URL, ToolDefKt.str$default("Read this http(s) address in a temporary background tab instead of the current tab; the current tab is not touched.", null, 2, null)), TuplesKt.to("maxChars", ToolDefKt.m7936int("Characters to return, 1-30000 (default 12000).", 1, 30000)), TuplesKt.to("offset", ToolDefKt.m7936int("Where to start, from nextOffset of the previous call (default 0).", 0, Integer.MAX_VALUE)), TuplesKt.to("unfold", ToolDefKt.bool("Give collapsed blocks (navigation, footer, link lists) in full (default false). offset/nextOffset count in the same mode, so keep it the same while paging."))), null, 8, null);

    /* JADX INFO: renamed from: com.wangzan101.mika.core.cap.web.ReadPage$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageReads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.cap.web.ReadPage", f = "PageReads.kt", i = {0, 0, 0, 0}, l = {69}, m = "execute", n = {ImagesContract.URL, "max", "offset", "unfold"}, s = {"L$0", "I$0", "I$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ReadPage.this.execute(null, null, this);
        }
    }

    private ReadPage() {
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String aimAt(JsonObject jsonObject) {
        return WebTool.DefaultImpls.aimAt(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk approvalRisk(JsonObject jsonObject) {
        return WebTool.DefaultImpls.approvalRisk(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool
    public boolean available(ToolContext toolContext) {
        return WebTool.DefaultImpls.available(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef def(ToolContext toolContext) {
        return WebTool.DefaultImpls.def(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public com.wangzan101.mika.core.action.Risk getApprovalRisk() {
        return WebTool.DefaultImpls.getApprovalRisk(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getBatchable() {
        return WebTool.DefaultImpls.getBatchable(this);
    }

    @Override // com.wangzan101.mika.core.cap.web.WebTool, com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getCapability() {
        return WebTool.DefaultImpls.getCapability(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getComposite() {
        return WebTool.DefaultImpls.getComposite(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Concurrency getConcurrency() {
        return WebTool.DefaultImpls.getConcurrency(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getDescription() {
        return WebTool.DefaultImpls.getDescription(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public GateTarget getGateTarget() {
        return WebTool.DefaultImpls.getGateTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getLogged() {
        return WebTool.DefaultImpls.getLogged(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getName() {
        return WebTool.DefaultImpls.getName(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getOffScreen() {
        return WebTool.DefaultImpls.getOffScreen(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getParams() {
        return WebTool.DefaultImpls.getParams(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String getPromptFile() {
        return WebTool.DefaultImpls.getPromptFile(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getReportsEffect() {
        return WebTool.DefaultImpls.getReportsEffect(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public boolean getRoutable() {
        return WebTool.DefaultImpls.getRoutable(this);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public boolean getSandboxCallable() {
        return WebTool.DefaultImpls.getSandboxCallable(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getShowsScreenAfter() {
        return WebTool.DefaultImpls.getShowsScreenAfter(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWideTarget() {
        return WebTool.DefaultImpls.getWideTarget(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getWithScreens() {
        return WebTool.DefaultImpls.getWithScreens(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean getYieldsToSteer() {
        return WebTool.DefaultImpls.getYieldsToSteer(this);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTarget(JsonObject jsonObject, ToolExecution toolExecution, ToolContext toolContext) {
        return WebTool.DefaultImpls.logTarget(this, jsonObject, toolExecution, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public String logTyped(JsonObject jsonObject, ToolExecution toolExecution) {
        return WebTool.DefaultImpls.logTyped(this, jsonObject, toolExecution);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean offered(ToolContext toolContext) {
        return WebTool.DefaultImpls.offered(this, toolContext);
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public boolean readOnly(JsonObject jsonObject) {
        return WebTool.DefaultImpls.readOnly(this, jsonObject);
    }

    @Override // com.wangzan101.mika.core.tool.ToolInfo
    public Verb getVerb() {
        return verb;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool, com.wangzan101.mika.core.tool.ToolInfo
    public String getLabel() {
        return label;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Risk getRisk() {
        return risk;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Entry getEntry() {
        return entry;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public ToolDef getDef() {
        return def;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.wangzan101.mika.core.tool.AgentTool
    public Object execute(Args args, ToolContext toolContext, Continuation<? super ToolExecution> continuation) throws ArgError {
        AnonymousClass1 anonymousClass1;
        final boolean z;
        int i;
        final String str;
        int i2;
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
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                Integer numM7932int = args.m7932int("maxChars", 1, 30000);
                int iIntValue = numM7932int != null ? numM7932int.intValue() : 12000;
                Integer numM7932int2 = args.m7932int("offset", 0, Integer.MAX_VALUE);
                int iIntValue2 = numM7932int2 != null ? numM7932int2.intValue() : 0;
                boolean zBool = args.bool("unfold", false);
                String strStr$default = Args.str$default(args, ImagesContract.URL, 0, 4000, 2, null);
                String string = strStr$default != null ? StringsKt.trim((CharSequence) strStr$default).toString() : null;
                if (string != null) {
                    if (WebUrlPolicy.INSTANCE.external(string) != null) {
                        throw new ArgError(ImagesContract.URL, "is an app link, not a web page");
                    }
                    String strCheckNavigable = WebUrlPolicy.INSTANCE.checkNavigable(string);
                    if (strCheckNavigable != null) {
                        throw new ArgError(ImagesContract.URL, strCheckNavigable);
                    }
                }
                WebPort web = WebCapabilityKt.getWeb(toolContext);
                Intrinsics.checkNotNull(web);
                int i4 = iIntValue2;
                PageRead pageRead = new PageRead(iIntValue, i4, zBool, string, false, 16, null);
                anonymousClass2.L$0 = string;
                anonymousClass2.I$0 = iIntValue;
                anonymousClass2.I$1 = i4;
                anonymousClass2.Z$0 = zBool;
                anonymousClass2.label = 1;
                obj = web.read(pageRead, anonymousClass2);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBool;
                i = i4;
                str = string;
                i2 = iIntValue;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = anonymousClass2.Z$0;
                i = anonymousClass2.I$1;
                i2 = anonymousClass2.I$0;
                String str2 = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj);
                z = z2;
                str = str2;
            }
            final PageText pageText = (PageText) obj;
            String netError = pageText.getNetError();
            if (netError != null) {
                Feedback feedback = Feedback.INSTANCE;
                Pair<String, ? extends Object>[] pairArr = new Pair[2];
                if (str == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to(ImagesContract.URL, str);
                pairArr[1] = TuplesKt.to("error", netError);
                return ToolResultsKt.fail$default("page_not_loaded", feedback.format("read_url_not_loaded", pairArr), false, 4, null);
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(pageText.getLinks(), 50), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.ReadPage$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ReadPage.execute$lambda$3((Pair) obj2);
                }
            }, 30, null);
            List listTake = CollectionsKt.take(pageText.getImages(), 20);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listTake) {
                if (!StringsKt.isBlank((CharSequence) ((Pair) obj2).getFirst())) {
                    arrayList.add(obj2);
                }
            }
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringsKt.take(pageText.getText(), i2), strJoinToString$default, CollectionsKt.joinToString$default(arrayList, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.cap.web.ReadPage$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj3) {
                    return ReadPage.execute$lambda$5((Pair) obj3);
                }
            }, 30, null)});
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : listListOf) {
                if (!StringsKt.isBlank((String) obj3)) {
                    arrayList2.add(obj3);
                }
            }
            String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null);
            Observation observationWebRead = StringsKt.isBlank(strJoinToString$default2) ? null : PageReadsKt.webRead("网页正文(" + pageText.getUrl() + ",从第 " + i + " 字起)\n" + strJoinToString$default2, pageText.getUrl(), pageText.getTitle());
            final ReadQuality quality = pageText.getQuality();
            final int i5 = i2;
            return ToolResultsKt.ok(new Function1() { // from class: com.wangzan101.mika.core.cap.web.ReadPage$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return ReadPage.execute$lambda$15(pageText, str, z, quality, i5, (JsonObjectBuilder) obj4);
                }
            }).observing(observationWebRead);
        } catch (WebDialogOpen unused) {
            return ToolResultsKt.failCode(WebPortKt.DIALOG_OPEN);
        } catch (WebTabCrashed unused2) {
            return ToolResultsKt.failCode(WebScreen.TAB_CRASHED);
        } catch (WebTabHandedOver unused3) {
            return ToolResultsKt.failCode(WebScreen.HANDED_OVER);
        } catch (UnsupportedOperationException unused4) {
            return ToolResultsKt.fail$default("background_read_unavailable", Feedback.INSTANCE.get("background_read_unavailable"), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$3(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return "链接「" + ((String) pair.component1()) + "」" + ((String) pair.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence execute$lambda$5(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return "图片「" + ((String) pair.component1()) + "」" + ((String) pair.component2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$15(PageText pageText, String str, boolean z, ReadQuality readQuality, int i, JsonObjectBuilder ok) {
        Intrinsics.checkNotNullParameter(ok, "$this$ok");
        JsonElementBuildersKt.put(ok, ImagesContract.URL, pageText.getUrl());
        JsonElementBuildersKt.put(ok, TerminalActivity.EXTRA_TITLE, pageText.getTitle());
        boolean z2 = true;
        if (str != null) {
            JsonElementBuildersKt.put(ok, "background", (Boolean) true);
        }
        JsonElementBuildersKt.put(ok, "unfold", Boolean.valueOf(z));
        if (readQuality != null) {
            JsonElementBuildersKt.put(ok, "verdict", readQuality.getVerdict().getWire());
            String cause = readQuality.getCause();
            if (cause != null) {
                JsonElementBuildersKt.put(ok, "verdictCause", cause);
            }
            JsonElementBuildersKt.put(ok, "chars", Integer.valueOf(readQuality.getChars()));
            JsonElementBuildersKt.put(ok, "textDensity", Double.valueOf(readQuality.getTextDensity()));
            String published = readQuality.getPublished();
            if (published != null) {
                JsonElementBuildersKt.put(ok, "published", published);
            }
            String updated = readQuality.getUpdated();
            if (updated != null) {
                JsonElementBuildersKt.put(ok, "updated", updated);
            }
            if (readQuality.getDialogs() > 0) {
                JsonElementBuildersKt.put(ok, "openDialogs", Integer.valueOf(readQuality.getDialogs()));
            }
            if (readQuality.getFolded() > 0) {
                JsonElementBuildersKt.put(ok, "folded", Integer.valueOf(readQuality.getFolded()));
            }
            if (str != null && (readQuality.getVerdict() == ReadVerdict.THIN || readQuality.getVerdict() == ReadVerdict.IMAGE_TEXT)) {
                JsonElementBuildersKt.put(ok, "hint", Feedback.INSTANCE.get("read_url_thin"));
            }
        }
        JsonElementBuildersKt.put(ok, "text", Untrusted.INSTANCE.wrap(StringsKt.take(pageText.getText(), i)));
        List<Pair> listTake = CollectionsKt.take(pageText.getLinks(), 50);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        for (Pair pair : listTake) {
            String str2 = (String) pair.component1();
            String str3 = (String) pair.component2();
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "text", str2);
            JsonElementBuildersKt.put(jsonObjectBuilder, ImagesContract.URL, str3);
            arrayList.add(jsonObjectBuilder.build());
        }
        ok.put("links", new JsonArray(arrayList));
        List<Pair> listTake2 = CollectionsKt.take(pageText.getImages(), 20);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
        for (Pair pair2 : listTake2) {
            String str4 = (String) pair2.component1();
            String str5 = (String) pair2.component2();
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "alt", str4);
            JsonElementBuildersKt.put(jsonObjectBuilder2, ImagesContract.URL, str5);
            arrayList2.add(jsonObjectBuilder2.build());
        }
        ok.put("images", new JsonArray(arrayList2));
        if (!pageText.getTruncated() && pageText.getText().length() <= i) {
            z2 = false;
        }
        JsonElementBuildersKt.put(ok, "truncated", Boolean.valueOf(z2));
        JsonElementBuildersKt.put(ok, "nextOffset", pageText.getNextOffset());
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.tool.AgentTool
    public List<Observation> observations(JsonObject o, ToolExecution r, EvidenceLog log) {
        Intrinsics.checkNotNullParameter(o, "o");
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(log, "log");
        return CollectionsKt.listOfNotNull(NavigationKt.pageFact(getName(), r));
    }
}
