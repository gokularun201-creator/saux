package com.wangzan101.mika.core.export.markdown;

import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.export.AnswerOutcome;
import com.wangzan101.mika.core.export.AssetKind;
import com.wangzan101.mika.core.export.ExportAsset;
import com.wangzan101.mika.core.export.ExportAssetReader;
import com.wangzan101.mika.core.export.ExportBackend;
import com.wangzan101.mika.core.export.ExportBlock;
import com.wangzan101.mika.core.export.ExportCapability;
import com.wangzan101.mika.core.export.ExportDescriptor;
import com.wangzan101.mika.core.export.ExportDocument;
import com.wangzan101.mika.core.export.ExportKind;
import com.wangzan101.mika.core.export.ExportLabels;
import com.wangzan101.mika.core.export.ExportPhase;
import com.wangzan101.mika.core.export.ExportPresentation;
import com.wangzan101.mika.core.export.ExportProgress;
import com.wangzan101.mika.core.export.ExportSink;
import com.wangzan101.mika.core.export.ExportWarning;
import com.wangzan101.mika.core.export.PageRef;
import com.wangzan101.mika.core.export.QuotedText;
import com.wangzan101.mika.core.export.ToolStep;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.task.TaskService;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.CharUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: MarkdownExportBackend.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 12\u00020\u0001:\u00011B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b0\u0015H\u0096@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u0018\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010\u001e\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001c\u001a\u00020\u001fH\u0002J\u001c\u0010 \u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\u001c\u001a\u00020!H\u0002J\u001c\u0010\"\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010\"\u001a\u00020#H\u0002J$\u0010$\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002J\u001c\u0010(\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010)\u001a\u00020*H\u0002J\u001c\u0010+\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u001aj\u0002`\u001b2\u0006\u0010)\u001a\u00020*H\u0002J\u0018\u0010,\u001a\n -*\u0004\u0018\u00010&0&2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u00062"}, d2 = {"Lcom/wangzan101/mika/core/export/markdown/MarkdownExportBackend;", "Lcom/wangzan101/mika/core/export/ExportBackend;", "labels", "Lcom/wangzan101/mika/core/export/ExportLabels;", "<init>", "(Lcom/wangzan101/mika/core/export/ExportLabels;)V", "descriptor", "Lcom/wangzan101/mika/core/export/ExportDescriptor;", "getDescriptor", "()Lcom/wangzan101/mika/core/export/ExportDescriptor;", "render", "", "document", "Lcom/wangzan101/mika/core/export/ExportDocument;", "presentation", "Lcom/wangzan101/mika/core/export/ExportPresentation;", "assets", "Lcom/wangzan101/mika/core/export/ExportAssetReader;", "sink", "Lcom/wangzan101/mika/core/export/ExportSink;", NotificationCompat.CATEGORY_PROGRESS, "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/export/ExportProgress;", "(Lcom/wangzan101/mika/core/export/ExportDocument;Lcom/wangzan101/mika/core/export/ExportPresentation;Lcom/wangzan101/mika/core/export/ExportAssetReader;Lcom/wangzan101/mika/core/export/ExportSink;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "user", "out", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "block", "Lcom/wangzan101/mika/core/export/ExportBlock$UserMessage;", "steer", "Lcom/wangzan101/mika/core/export/ExportBlock$SteerMessage;", TaskService.EXTRA_ANSWER, "Lcom/wangzan101/mika/core/export/ExportBlock$Answer;", "step", "Lcom/wangzan101/mika/core/export/ToolStep;", "code", "language", "", "text", "image", "asset", "Lcom/wangzan101/mika/core/export/ExportAsset;", "file", "time", "kotlin.jvm.PlatformType", "ms", "", "oneLine", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownExportBackend implements ExportBackend {
    private static final Companion Companion = new Companion(null);
    private static final DateTimeFormatter FORMAT;
    private final ExportDescriptor descriptor;
    private final ExportLabels labels;

    /* JADX WARN: Multi-variable type inference failed */
    public MarkdownExportBackend() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MarkdownExportBackend(ExportLabels labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        this.labels = labels;
        this.descriptor = new ExportDescriptor("core-markdown", "markdown", "md", "text/markdown", ExportKind.SingleFile, SetsKt.setOf((Object[]) new ExportCapability[]{ExportCapability.ToolSteps, ExportCapability.Attachments, ExportCapability.Screens, ExportCapability.Timestamps, ExportCapability.ModelName, ExportCapability.Streaming, ExportCapability.Background}), null, null, 192, null);
    }

    public /* synthetic */ MarkdownExportBackend(ExportLabels exportLabels, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ExportLabels.INSTANCE.getEnglish() : exportLabels);
    }

    @Override // com.wangzan101.mika.core.export.ExportBackend
    public ExportDescriptor getDescriptor() {
        return this.descriptor;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x01ad A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:7:0x0047, B:8:0x00c5, B:10:0x00cb, B:12:0x00d3, B:13:0x00d6, B:15:0x00dc, B:22:0x00fe, B:16:0x00e5, B:18:0x00e9, B:19:0x00f2, B:21:0x00f6, B:23:0x0123, B:24:0x0128, B:25:0x0129, B:27:0x0136, B:28:0x016b, B:30:0x0171, B:34:0x0187, B:37:0x0191, B:57:0x0220, B:38:0x0199, B:44:0x01ad, B:41:0x01a3, B:45:0x01c7, B:55:0x0202, B:48:0x01d0, B:51:0x01d9, B:52:0x01f9, B:56:0x021c, B:58:0x0247), top: B:67:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0202 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:7:0x0047, B:8:0x00c5, B:10:0x00cb, B:12:0x00d3, B:13:0x00d6, B:15:0x00dc, B:22:0x00fe, B:16:0x00e5, B:18:0x00e9, B:19:0x00f2, B:21:0x00f6, B:23:0x0123, B:24:0x0128, B:25:0x0129, B:27:0x0136, B:28:0x016b, B:30:0x0171, B:34:0x0187, B:37:0x0191, B:57:0x0220, B:38:0x0199, B:44:0x01ad, B:41:0x01a3, B:45:0x01c7, B:55:0x0202, B:48:0x01d0, B:51:0x01d9, B:52:0x01f9, B:56:0x021c, B:58:0x0247), top: B:67:0x0047 }] */
    @Override // com.wangzan101.mika.core.export.ExportBackend
    public Object render(ExportDocument exportDocument, ExportPresentation exportPresentation, ExportAssetReader exportAssetReader, ExportSink exportSink, Function1<? super ExportProgress, Unit> function1, Continuation<? super Unit> continuation) throws IOException {
        String detail;
        int size = exportDocument.getBlocks().size();
        function1.invoke(new ExportProgress(ExportPhase.Rendering, 0, size, 0L, 8, null));
        Writer outputStreamWriter = new OutputStreamWriter(exportSink.open("document.md"), Charsets.UTF_8);
        BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
        try {
            BufferedWriter bufferedWriter2 = bufferedWriter;
            char c = '\n';
            bufferedWriter2.append((CharSequence) ("# " + MarkdownText.INSTANCE.plain(oneLine(exportDocument.getMeta().getTitle())))).append('\n');
            bufferedWriter2.append('\n');
            bufferedWriter2.append((CharSequence) (ProxyConfig.MATCH_ALL_SCHEMES + this.labels.getExportedAt() + ": " + time(exportDocument.getMeta().getExportedAtMs()) + ProxyConfig.MATCH_ALL_SCHEMES)).append('\n');
            bufferedWriter2.append('\n');
            int i = 0;
            for (Iterator it = exportDocument.getBlocks().iterator(); it.hasNext(); it = it) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ExportBlock exportBlock = (ExportBlock) next;
                if (exportBlock instanceof ExportBlock.UserMessage) {
                    user(bufferedWriter2, (ExportBlock.UserMessage) exportBlock);
                } else if (exportBlock instanceof ExportBlock.SteerMessage) {
                    steer(bufferedWriter2, (ExportBlock.SteerMessage) exportBlock);
                } else {
                    if (!(exportBlock instanceof ExportBlock.Answer)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    answer(bufferedWriter2, (ExportBlock.Answer) exportBlock);
                }
                bufferedWriter2.append(c);
                function1.invoke(new ExportProgress(ExportPhase.Rendering, i2, size, 0L, 8, null));
                c = c;
                i = i2;
            }
            char c2 = c;
            if (!exportDocument.getWarnings().isEmpty()) {
                bufferedWriter2.append((CharSequence) ("> " + this.labels.getWarnings() + ":")).append(c2);
                for (ExportWarning exportWarning : exportDocument.getWarnings()) {
                    switch (exportWarning.getCode()) {
                        case "asset_too_large":
                            detail = String.format(this.labels.getTooLarge(), Arrays.copyOf(new Object[]{exportWarning.getDetail()}, 1));
                            Intrinsics.checkNotNullExpressionValue(detail, "format(...)");
                            break;
                        case "timestamp_unknown":
                            detail = this.labels.getUnknown() + ": " + exportWarning.getDetail();
                            break;
                        case "asset_total_too_large":
                            detail = String.format(this.labels.getTooLarge(), Arrays.copyOf(new Object[]{exportWarning.getDetail()}, 1));
                            Intrinsics.checkNotNullExpressionValue(detail, "format(...)");
                            break;
                        case "asset_missing":
                        case "asset_unreadable":
                            detail = String.format(this.labels.getMissingAsset(), Arrays.copyOf(new Object[]{exportWarning.getDetail()}, 1));
                            Intrinsics.checkNotNullExpressionValue(detail, "format(...)");
                            break;
                        case "run_record_missing":
                            detail = this.labels.getRunRecordMissing();
                            break;
                        default:
                            detail = exportWarning.getDetail();
                            break;
                    }
                    bufferedWriter2.append((CharSequence) ("> - " + MarkdownText.INSTANCE.plain(detail))).append(c2);
                }
            }
            Unit unit = Unit.INSTANCE;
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

    private final void user(Appendable out, ExportBlock.UserMessage block) throws IOException {
        StringBuilder sbAppend;
        List<String> listLines;
        String user = this.labels.getUser();
        Long atMs = block.getAtMs();
        String str = atMs != null ? " · " + time(atMs.longValue()) : null;
        if (str == null) {
            str = "";
        }
        out.append("## " + user + str).append('\n');
        QuotedText quote = block.getQuote();
        if (quote != null) {
            out.append("> **" + this.labels.getQuote() + ":**").append('\n');
            Iterator<T> it = StringsKt.lines(quote.getText()).iterator();
            while (it.hasNext()) {
                out.append("> " + MarkdownText.INSTANCE.plain((String) it.next())).append('\n');
            }
            out.append('\n');
        }
        PageRef page = block.getPage();
        if (page != null) {
            MarkdownText markdownText = MarkdownText.INSTANCE;
            String title = page.getTitle();
            if (StringsKt.isBlank(title)) {
                title = page.getUrl();
            }
            String strPlain = markdownText.plain(oneLine(title));
            String strDestination = MarkdownText.INSTANCE.destination(page.getUrl());
            if (strDestination != null) {
                sbAppend = new StringBuilder("> ").append(this.labels.getPage()).append(": [").append(strPlain).append("](").append(strDestination);
                strPlain = ")";
            } else {
                sbAppend = new StringBuilder("> ").append(this.labels.getPage()).append(": ");
            }
            out.append(sbAppend.append(strPlain).toString()).append('\n');
            String selection = page.getSelection();
            if (selection != null) {
                if (StringsKt.isBlank(selection)) {
                    selection = null;
                }
                if (selection != null && (listLines = StringsKt.lines(selection)) != null) {
                    Iterator<T> it2 = listLines.iterator();
                    while (it2.hasNext()) {
                        out.append("> | " + MarkdownText.INSTANCE.plain((String) it2.next())).append('\n');
                    }
                }
            }
            out.append('\n');
        }
        String text = block.getText();
        String str2 = StringsKt.isBlank(text) ? null : text;
        if (str2 != null) {
            out.append(MarkdownText.INSTANCE.plain(str2)).append('\n');
            out.append('\n');
        }
        Iterator<ExportAsset> it3 = block.getScreens().iterator();
        while (it3.hasNext()) {
            image(out, it3.next());
        }
        if (block.getAttachments().isEmpty()) {
            return;
        }
        out.append("### " + this.labels.getAttachments()).append('\n');
        for (ExportAsset exportAsset : block.getAttachments()) {
            if (exportAsset.getKind() == AssetKind.Image) {
                image(out, exportAsset);
            } else {
                file(out, exportAsset);
            }
        }
        out.append('\n');
    }

    private final void steer(Appendable out, ExportBlock.SteerMessage block) throws IOException {
        out.append("### " + this.labels.getSteer()).append('\n');
        String interruptedText = block.getInterruptedText();
        if (interruptedText != null) {
            if (StringsKt.isBlank(interruptedText)) {
                interruptedText = null;
            }
            if (interruptedText != null) {
                out.append("> " + MarkdownText.INSTANCE.plain(interruptedText)).append('\n');
                out.append('\n');
            }
        }
        String finishedText = block.getFinishedText();
        if (finishedText != null) {
            if (StringsKt.isBlank(finishedText)) {
                finishedText = null;
            }
            if (finishedText != null) {
                out.append("> " + MarkdownText.INSTANCE.plain(finishedText)).append('\n');
                out.append('\n');
            }
        }
        String text = block.getText();
        String str = StringsKt.isBlank(text) ? null : text;
        if (str != null) {
            out.append(MarkdownText.INSTANCE.plain(str)).append('\n');
            out.append('\n');
        }
        for (ExportAsset exportAsset : block.getAssets()) {
            if (exportAsset.getKind() == AssetKind.UserScreen || exportAsset.getKind() == AssetKind.Image) {
                image(out, exportAsset);
            } else {
                file(out, exportAsset);
            }
        }
    }

    private final void answer(Appendable out, ExportBlock.Answer block) throws IOException {
        String str;
        String mika = this.labels.getMika();
        Long atMs = block.getAtMs();
        if (atMs != null) {
            str = " · " + time(atMs.longValue());
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        out.append("## " + mika + str).append('\n');
        String model = block.getModel();
        if (model != null) {
            if (StringsKt.isBlank(model)) {
                model = null;
            }
            if (model != null) {
                out.append(ProxyConfig.MATCH_ALL_SCHEMES + this.labels.getModel() + ": " + MarkdownText.INSTANCE.plain(oneLine(model)) + ProxyConfig.MATCH_ALL_SCHEMES).append('\n');
                out.append('\n');
            }
        }
        AnswerOutcome outcome = block.getOutcome();
        if (Intrinsics.areEqual(outcome, AnswerOutcome.Succeeded.INSTANCE)) {
            Unit unit = Unit.INSTANCE;
        } else if (outcome instanceof AnswerOutcome.Unverified) {
            String unverified = this.labels.getUnverified();
            MarkdownText markdownText = MarkdownText.INSTANCE;
            AnswerOutcome.Unverified unverified2 = (AnswerOutcome.Unverified) outcome;
            String note = unverified2.getNote();
            String str2 = String.format(unverified, Arrays.copyOf(new Object[]{markdownText.plain(note != null ? note : "")}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            out.append("> " + str2).append('\n');
            Iterator<T> it = unverified2.getUnconfirmed().iterator();
            while (it.hasNext()) {
                out.append("> - " + MarkdownText.INSTANCE.plain((String) it.next())).append('\n');
            }
            out.append('\n');
        } else if (outcome instanceof AnswerOutcome.Failed) {
            String str3 = String.format(this.labels.getNotDone(), Arrays.copyOf(new Object[]{MarkdownText.INSTANCE.plain(((AnswerOutcome.Failed) outcome).getReason())}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            out.append("> " + str3).append('\n');
            out.append('\n');
        } else {
            if (!(outcome instanceof AnswerOutcome.Cancelled)) {
                throw new NoWhenBranchMatchedException();
            }
            out.append("> " + this.labels.getCancelled()).append('\n');
            String summary = ((AnswerOutcome.Cancelled) outcome).getSummary();
            if (summary != null) {
                out.append("> " + MarkdownText.INSTANCE.plain(summary)).append('\n');
            }
            out.append('\n');
        }
        String markdown = block.getMarkdown();
        String str4 = StringsKt.isBlank(markdown) ? null : markdown;
        if (str4 != null) {
            out.append(MarkdownText.INSTANCE.safeHtml(str4)).append('\n');
            out.append('\n');
        }
        if (!block.getToolSteps().isEmpty()) {
            out.append("### " + this.labels.getToolSteps()).append('\n');
            Iterator<T> it2 = block.getToolSteps().iterator();
            while (it2.hasNext()) {
                step(out, (ToolStep) it2.next());
            }
            out.append('\n');
        }
        if (block.getFiles().isEmpty()) {
            return;
        }
        out.append("### " + this.labels.getFiles()).append('\n');
        Iterator<T> it3 = block.getFiles().iterator();
        while (it3.hasNext()) {
            file(out, (ExportAsset) it3.next());
        }
        out.append('\n');
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    private final void step(Appendable out, ToolStep step) throws IOException {
        String str;
        String str2;
        String tool = step.getTool();
        if (tool == null) {
            str = null;
        } else {
            if (StringsKt.isBlank(tool)) {
                tool = null;
            }
            if (tool != null) {
                str = StringUtils.SPACE + MarkdownText.INSTANCE.codeSpan(tool);
            } else {
                str = null;
            }
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        if (step.getDurationMs() > 0) {
            str2 = " (" + step.getDurationMs() + " ms)";
        } else {
            str2 = "";
        }
        if (step.isError()) {
            str3 = " · " + this.labels.getToolError();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format(Locale.ROOT, this.labels.getStep(), Arrays.copyOf(new Object[]{Integer.valueOf(step.getStep())}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        out.append("**" + str4 + "**" + str + str2 + str3).append('\n');
        String note = step.getNote();
        if (note != null) {
            if (StringsKt.isBlank(note)) {
                note = null;
            }
            if (note != null) {
                out.append(MarkdownText.INSTANCE.plain(note)).append('\n');
                out.append('\n');
            }
        }
        String argsJson = step.getArgsJson();
        if (argsJson != null) {
            if (StringsKt.isBlank(argsJson)) {
                argsJson = null;
            }
            if (argsJson != null) {
                code(out, "json", argsJson);
            }
        }
        String result = step.getResult();
        if (result != null) {
            String str5 = StringsKt.isBlank(result) ? null : result;
            if (str5 != null) {
                code(out, "text", str5);
            }
        }
    }

    private final void code(Appendable out, String language, String text) throws IOException {
        String strCodeFence = MarkdownText.INSTANCE.codeFence(text);
        out.append(strCodeFence + language).append('\n');
        out.append(text).append('\n');
        out.append(strCodeFence).append('\n');
        out.append('\n');
    }

    private final void image(Appendable out, ExportAsset asset) throws IOException {
        out.append("![" + MarkdownText.INSTANCE.plain(oneLine(asset.getFileName())) + "](" + MarkdownText.INSTANCE.assetPath(asset.getFileName()) + ")").append('\n');
        out.append('\n');
    }

    private final void file(Appendable out, ExportAsset asset) throws IOException {
        out.append("- [" + MarkdownText.INSTANCE.plain(oneLine(asset.getFileName())) + "](" + MarkdownText.INSTANCE.assetPath(asset.getFileName()) + ")").append('\n');
    }

    private final String time(long ms) {
        return FORMAT.format(Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()));
    }

    private final String oneLine(String text) {
        return StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(text, '\n', ' ', false, 4, (Object) null), CharUtils.CR, ' ', false, 4, (Object) null)).toString();
    }

    /* JADX INFO: compiled from: MarkdownExportBackend.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/export/markdown/MarkdownExportBackend$Companion;", "", "<init>", "()V", "FORMAT", "Ljava/time/format/DateTimeFormatter;", "getFORMAT", "()Ljava/time/format/DateTimeFormatter;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DateTimeFormatter getFORMAT() {
            return MarkdownExportBackend.FORMAT;
        }
    }

    static {
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(dateTimeFormatterOfPattern, "ofPattern(...)");
        FORMAT = dateTimeFormatterOfPattern;
    }
}
