package com.wangzan101.mika.core.export.json;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.cap.phone.shell.ShellService;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.export.AnswerOutcome;
import com.wangzan101.mika.core.export.ExportAsset;
import com.wangzan101.mika.core.export.ExportAssetReader;
import com.wangzan101.mika.core.export.ExportBackend;
import com.wangzan101.mika.core.export.ExportBlock;
import com.wangzan101.mika.core.export.ExportCapability;
import com.wangzan101.mika.core.export.ExportDescriptor;
import com.wangzan101.mika.core.export.ExportDocument;
import com.wangzan101.mika.core.export.ExportKind;
import com.wangzan101.mika.core.export.ExportPhase;
import com.wangzan101.mika.core.export.ExportPresentation;
import com.wangzan101.mika.core.export.ExportProgress;
import com.wangzan101.mika.core.export.ExportSink;
import com.wangzan101.mika.core.export.ExportWarning;
import com.wangzan101.mika.core.export.PageRef;
import com.wangzan101.mika.core.export.QuotedText;
import com.wangzan101.mika.core.export.ToolStep;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: JsonExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0013H\u0096@¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/wangzan101/mika/core/export/json/JsonExportBackend;", "Lcom/wangzan101/mika/core/export/ExportBackend;", "<init>", "()V", "descriptor", "Lcom/wangzan101/mika/core/export/ExportDescriptor;", "getDescriptor", "()Lcom/wangzan101/mika/core/export/ExportDescriptor;", "render", "", "document", "Lcom/wangzan101/mika/core/export/ExportDocument;", "presentation", "Lcom/wangzan101/mika/core/export/ExportPresentation;", "assets", "Lcom/wangzan101/mika/core/export/ExportAssetReader;", "sink", "Lcom/wangzan101/mika/core/export/ExportSink;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/export/ExportProgress;", "(Lcom/wangzan101/mika/core/export/ExportDocument;Lcom/wangzan101/mika/core/export/ExportPresentation;Lcom/wangzan101/mika/core/export/ExportAssetReader;Lcom/wangzan101/mika/core/export/ExportSink;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "blockJson", "Lkotlinx/serialization/json/JsonObject;", "block", "Lcom/wangzan101/mika/core/export/ExportBlock;", "outcome", "Lcom/wangzan101/mika/core/export/AnswerOutcome;", "asset", "Lcom/wangzan101/mika/core/export/ExportAsset;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JsonExportBackend implements ExportBackend {
    private final ExportDescriptor descriptor = new ExportDescriptor("core-json", "json", "json", "application/json", ExportKind.SingleFile, SetsKt.setOf((Object[]) new ExportCapability[]{ExportCapability.ToolSteps, ExportCapability.Attachments, ExportCapability.Screens, ExportCapability.Timestamps, ExportCapability.ModelName, ExportCapability.Streaming, ExportCapability.Background}), null, null, 192, null);

    @Override // com.wangzan101.mika.core.export.ExportBackend
    public ExportDescriptor getDescriptor() {
        return this.descriptor;
    }

    @Override // com.wangzan101.mika.core.export.ExportBackend
    public Object render(ExportDocument exportDocument, ExportPresentation exportPresentation, ExportAssetReader exportAssetReader, ExportSink exportSink, Function1<? super ExportProgress, Unit> function1, Continuation<? super Unit> continuation) throws IOException {
        int size = exportDocument.getBlocks().size();
        function1.invoke(new ExportProgress(ExportPhase.Rendering, 0, size, 0L, 8, null));
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "format", "mika.conversation-export");
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", Boxing.boxInt(1));
        JsonElementBuildersKt.put(jsonObjectBuilder, "appVersion", exportDocument.getMeta().getAppVersion());
        JsonElementBuildersKt.put(jsonObjectBuilder, "exportedAt", Boxing.boxLong(exportDocument.getMeta().getExportedAtMs()));
        JsonElementBuildersKt.put(jsonObjectBuilder, "language", exportDocument.getMeta().getLanguage());
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "id", exportDocument.getMeta().getConversationId());
        JsonElementBuildersKt.put(jsonObjectBuilder2, TerminalActivity.EXTRA_TITLE, exportDocument.getMeta().getTitle());
        Unit unit = Unit.INSTANCE;
        jsonObjectBuilder.put(TaskService.EXTRA_CONVERSATION, jsonObjectBuilder2.build());
        JsonArrayBuilder jsonArrayBuilder = new JsonArrayBuilder();
        for (ExportAsset exportAsset : exportDocument.getAssets()) {
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, "id", exportAsset.getId());
            String lowerCase = exportAsset.getKind().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder3, "kind", lowerCase);
            JsonElementBuildersKt.put(jsonObjectBuilder3, "path", "assets/" + exportAsset.getFileName());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "mime", exportAsset.getMime());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "bytes", Boxing.boxLong(exportAsset.getSizeBytes()));
            jsonArrayBuilder.add(jsonObjectBuilder3.build());
        }
        Unit unit2 = Unit.INSTANCE;
        jsonObjectBuilder.put("assets", jsonArrayBuilder.build());
        JsonArrayBuilder jsonArrayBuilder2 = new JsonArrayBuilder();
        int i = 0;
        for (Object obj : exportDocument.getBlocks()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            jsonArrayBuilder2.add(blockJson((ExportBlock) obj));
            function1.invoke(new ExportProgress(ExportPhase.Rendering, i2, size, 0L, 8, null));
            i = i2;
        }
        Unit unit3 = Unit.INSTANCE;
        jsonObjectBuilder.put("blocks", jsonArrayBuilder2.build());
        JsonArrayBuilder jsonArrayBuilder3 = new JsonArrayBuilder();
        for (ExportWarning exportWarning : exportDocument.getWarnings()) {
            JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder4, "code", exportWarning.getCode());
            JsonElementBuildersKt.put(jsonObjectBuilder4, "detail", exportWarning.getDetail());
            jsonArrayBuilder3.add(jsonObjectBuilder4.build());
        }
        Unit unit4 = Unit.INSTANCE;
        jsonObjectBuilder.put("warnings", jsonArrayBuilder3.build());
        JsonObject jsonObjectBuild = jsonObjectBuilder.build();
        Writer outputStreamWriter = new OutputStreamWriter(exportSink.open("document.json"), Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        try {
            bufferedWriter.write(JsonKt.Json$default(null, new Function1() { // from class: com.wangzan101.mika.core.export.json.JsonExportBackend$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return JsonExportBackend.render$lambda$11$lambda$10((JsonBuilder) obj2);
                }
            }, 1, null).encodeToString(JsonElement.INSTANCE.serializer(), jsonObjectBuild));
            Unit unit5 = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedWriter, null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedWriter, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit render$lambda$11$lambda$10(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setPrettyPrint(true);
        return Unit.INSTANCE;
    }

    private final JsonObject blockJson(ExportBlock block) {
        if (!(block instanceof ExportBlock.UserMessage)) {
            if (!(block instanceof ExportBlock.SteerMessage)) {
                if (!(block instanceof ExportBlock.Answer)) {
                    throw new NoWhenBranchMatchedException();
                }
                JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                ExportBlock.Answer answer = (ExportBlock.Answer) block;
                JsonElementBuildersKt.put(jsonObjectBuilder, "id", answer.mo7615getIdEqi0ijg());
                JsonElementBuildersKt.put(jsonObjectBuilder, "type", TaskService.EXTRA_ANSWER);
                JsonElementBuildersKt.put(jsonObjectBuilder, "atMs", answer.getAtMs());
                JsonElementBuildersKt.put(jsonObjectBuilder, ProviderStore.USE_MODEL, answer.getModel());
                JsonElementBuildersKt.put(jsonObjectBuilder, "markdown", answer.getMarkdown());
                jsonObjectBuilder.put("outcome", outcome(answer.getOutcome()));
                List<ToolStep> toolSteps = answer.getToolSteps();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(toolSteps, 10));
                for (ToolStep toolStep : toolSteps) {
                    JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "step", Integer.valueOf(toolStep.getStep()));
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "tool", toolStep.getTool());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "argsJson", toolStep.getArgsJson());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "result", toolStep.getResult());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "error", Boolean.valueOf(toolStep.isError()));
                    JsonElementBuildersKt.put(jsonObjectBuilder2, "durationMs", Long.valueOf(toolStep.getDurationMs()));
                    JsonElementBuildersKt.put(jsonObjectBuilder2, ProviderStore.USE_MODEL, toolStep.getModel());
                    JsonElementBuildersKt.put(jsonObjectBuilder2, AppsAfterTask.KEY_NOTE, toolStep.getNote());
                    arrayList.add(jsonObjectBuilder2.build());
                }
                jsonObjectBuilder.put("toolSteps", new JsonArray(arrayList));
                List<ExportAsset> files = answer.getFiles();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(files, 10));
                Iterator<T> it = files.iterator();
                while (it.hasNext()) {
                    arrayList2.add(asset((ExportAsset) it.next()));
                }
                jsonObjectBuilder.put("files", new JsonArray(arrayList2));
                return jsonObjectBuilder.build();
            }
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            ExportBlock.SteerMessage steerMessage = (ExportBlock.SteerMessage) block;
            JsonElementBuildersKt.put(jsonObjectBuilder3, "id", steerMessage.mo7615getIdEqi0ijg());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "type", "steer");
            JsonElementBuildersKt.put(jsonObjectBuilder3, "text", steerMessage.getText());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "interrupted", steerMessage.getInterruptedText());
            JsonElementBuildersKt.put(jsonObjectBuilder3, "finished", steerMessage.getFinishedText());
            List<ExportAsset> assets = steerMessage.getAssets();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(assets, 10));
            Iterator<T> it2 = assets.iterator();
            while (it2.hasNext()) {
                arrayList3.add(asset((ExportAsset) it2.next()));
            }
            jsonObjectBuilder3.put("assets", new JsonArray(arrayList3));
            return jsonObjectBuilder3.build();
        }
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        ExportBlock.UserMessage userMessage = (ExportBlock.UserMessage) block;
        JsonElementBuildersKt.put(jsonObjectBuilder4, "id", userMessage.mo7615getIdEqi0ijg());
        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "user");
        JsonElementBuildersKt.put(jsonObjectBuilder4, "atMs", userMessage.getAtMs());
        JsonElementBuildersKt.put(jsonObjectBuilder4, "text", userMessage.getText());
        QuotedText quote = userMessage.getQuote();
        if (quote != null) {
            JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
            String lowerCase = quote.getFrom().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(jsonObjectBuilder5, MainScreenWatch.KEY_FROM, lowerCase);
            JsonElementBuildersKt.put(jsonObjectBuilder5, "text", quote.getText());
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder4.put("quote", jsonObjectBuilder5.build());
        }
        PageRef page = userMessage.getPage();
        if (page != null) {
            JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder6, ImagesContract.URL, page.getUrl());
            JsonElementBuildersKt.put(jsonObjectBuilder6, TerminalActivity.EXTRA_TITLE, page.getTitle());
            JsonElementBuildersKt.put(jsonObjectBuilder6, "selection", page.getSelection());
            Unit unit2 = Unit.INSTANCE;
            jsonObjectBuilder4.put("page", jsonObjectBuilder6.build());
        }
        List<ExportAsset> attachments = userMessage.getAttachments();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(attachments, 10));
        Iterator<T> it3 = attachments.iterator();
        while (it3.hasNext()) {
            arrayList4.add(asset((ExportAsset) it3.next()));
        }
        jsonObjectBuilder4.put("attachments", new JsonArray(arrayList4));
        List<ExportAsset> screens = userMessage.getScreens();
        ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(screens, 10));
        Iterator<T> it4 = screens.iterator();
        while (it4.hasNext()) {
            arrayList5.add(asset((ExportAsset) it4.next()));
        }
        jsonObjectBuilder4.put("screens", new JsonArray(arrayList5));
        return jsonObjectBuilder4.build();
    }

    private final JsonObject outcome(AnswerOutcome outcome) {
        if (!Intrinsics.areEqual(outcome, AnswerOutcome.Succeeded.INSTANCE)) {
            if (!(outcome instanceof AnswerOutcome.Unverified)) {
                if (!(outcome instanceof AnswerOutcome.Failed)) {
                    if (!(outcome instanceof AnswerOutcome.Cancelled)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, RemoteStatus.CANCELLED);
                    JsonElementBuildersKt.put(jsonObjectBuilder, ShellService.KEY_COPY_SUMMARY, ((AnswerOutcome.Cancelled) outcome).getSummary());
                    return jsonObjectBuilder.build();
                }
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.put(jsonObjectBuilder2, NotificationCompat.CATEGORY_STATUS, "failed");
                JsonElementBuildersKt.put(jsonObjectBuilder2, HelperHandoff.KEY_REASON, ((AnswerOutcome.Failed) outcome).getReason());
                return jsonObjectBuilder2.build();
            }
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder3, NotificationCompat.CATEGORY_STATUS, "unverified");
            AnswerOutcome.Unverified unverified = (AnswerOutcome.Unverified) outcome;
            JsonElementBuildersKt.put(jsonObjectBuilder3, AppsAfterTask.KEY_NOTE, unverified.getNote());
            List<String> unconfirmed = unverified.getUnconfirmed();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(unconfirmed, 10));
            Iterator<T> it = unconfirmed.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder3.put("unconfirmed", new JsonArray(arrayList));
            return jsonObjectBuilder3.build();
        }
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder4, NotificationCompat.CATEGORY_STATUS, "succeeded");
        return jsonObjectBuilder4.build();
    }

    private final JsonObject asset(ExportAsset asset) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "id", asset.getId());
        String lowerCase = asset.getKind().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JsonElementBuildersKt.put(jsonObjectBuilder, "kind", lowerCase);
        JsonElementBuildersKt.put(jsonObjectBuilder, "path", "assets/" + asset.getFileName());
        JsonElementBuildersKt.put(jsonObjectBuilder, "mime", asset.getMime());
        JsonElementBuildersKt.put(jsonObjectBuilder, "bytes", Long.valueOf(asset.getSizeBytes()));
        return jsonObjectBuilder.build();
    }
}
