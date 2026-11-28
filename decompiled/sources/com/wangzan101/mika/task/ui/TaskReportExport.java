package com.wangzan101.mika.task.ui;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import com.wangzan101.mika.proactive.LearnRunner;
import com.wangzan101.mika.task.TaskService;
import com.wangzan101.mika.ui.MarkdownModel;
import com.wangzan101.mika.ui.MdBlock;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskReportExport.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001e\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0016\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0002J:\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002¨\u0006\""}, d2 = {"Lcom/wangzan101/mika/task/ui/TaskReportExport;", "", "<init>", "()V", "displayMarkdown", "", TaskService.EXTRA_ANSWER, TaskService.EXTRA_GOAL, "markdown", "report", "Lcom/wangzan101/mika/task/ui/TaskReport;", "text", "write", "", "format", "Lcom/wangzan101/mika/task/ui/TaskReportExport$Format;", "output", "Ljava/io/OutputStream;", "writeDocx", "blocks", "", "Lcom/wangzan101/mika/ui/MdBlock;", "blocksXml", "depth", "", "paragraph", "Landroidx/compose/ui/text/AnnotatedString;", "style", "bold", "", "code", "xml", "value", "Format", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskReportExport {
    public static final int $stable = 0;
    public static final TaskReportExport INSTANCE = new TaskReportExport();

    /* JADX INFO: compiled from: TaskReportExport.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Format.values().length];
            try {
                iArr[Format.Markdown.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Format.Text.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Format.Word.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: TaskReportExport.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/task/ui/TaskReportExport$Format;", "", "extension", "", "mime", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getExtension", "()Ljava/lang/String;", "getMime", "Markdown", "Word", "Text", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Format {
        Markdown("md", "text/markdown"),
        Word("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"),
        Text("txt", "text/plain");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String extension;
        private final String mime;

        public static EnumEntries<Format> getEntries() {
            return $ENTRIES;
        }

        Format(String str, String str2) {
            this.extension = str;
            this.mime = str2;
        }

        public final String getExtension() {
            return this.extension;
        }

        public final String getMime() {
            return this.mime;
        }
    }

    private TaskReportExport() {
    }

    public static /* synthetic */ String displayMarkdown$default(TaskReportExport taskReportExport, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return taskReportExport.displayMarkdown(str, str2);
    }

    public final String displayMarkdown(String answer, String goal) {
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(goal, "goal");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        String str = goal;
        if (new Regex("票|价|预算|费用|酒店|price|cost|budget|fare|hotel", RegexOption.IGNORE_CASE).containsMatchIn(str)) {
            listCreateListBuilder.add("[¥￥$€]\\s?\\d[\\d,.]*(?:元)?|\\d[\\d,.]*\\s?(?:元|人民币)");
        }
        if (new Regex("时间|日期|车|票|酒店|行程|出发|到达|预订|几点|周末|旅行|攻略|time|date|train|hotel|schedule", RegexOption.IGNORE_CASE).containsMatchIn(str)) {
            listCreateListBuilder.add("(?:\\d{4}年)?\\d{1,2}月(?:\\d{1,2}日)?|\\d{1,2}[:：]\\d{2}|[GDKTZC]\\d{2,5}");
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        if (listBuild.isEmpty()) {
            listBuild = null;
        }
        final Regex regex = listBuild != null ? new Regex(CollectionsKt.joinToString$default(listBuild, "|", null, null, 0, null, null, 62, null)) : null;
        return CollectionsKt.joinToString$default(StringsKt.lines(answer), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReportExport.displayMarkdown$lambda$12(objectRef, regex, (String) obj);
            }
        }, 30, null);
    }

    private static final String displayMarkdown$normalize(Regex regex, final String str) {
        String strReplace = new Regex("\\*\\*([^*\\n]+)\\*\\*").replace(str, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReportExport.displayMarkdown$normalize$lambda$5(str, (MatchResult) obj);
            }
        });
        if (regex == null) {
            return strReplace;
        }
        StringBuilder sb = new StringBuilder();
        int last = 0;
        for (MatchResult matchResult : Regex.findAll$default(new Regex("\\*\\*[^*]+\\*\\*|\\]\\([^)]*\\)"), strReplace, 0, 2, null)) {
            String strSubstring = strReplace.substring(last, matchResult.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(regex.replace(strSubstring, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskReportExport.displayMarkdown$normalize$lambda$9$lambda$7$lambda$6((MatchResult) obj);
                }
            }));
            sb.append(matchResult.getValue());
            last = matchResult.getRange().getLast() + 1;
        }
        String strSubstring2 = strReplace.substring(last);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(regex.replace(strSubstring2, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReportExport.displayMarkdown$normalize$lambda$9$lambda$8((MatchResult) obj);
            }
        }));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0069  */
    public static final CharSequence displayMarkdown$normalize$lambda$5(String str, MatchResult match) {
        String str2;
        Intrinsics.checkNotNullParameter(match, "match");
        String str3 = match.getGroupValues().get(1);
        String string = StringsKt.trimEnd((CharSequence) str3).toString();
        Character orNull = StringsKt.getOrNull(str, match.getRange().getLast() + 1);
        String strTakeLast = StringsKt.takeLast(str3, str3.length() - string.length());
        if (strTakeLast.length() == 0) {
            Character chLastOrNull = StringsKt.lastOrNull(string);
            if (chLastOrNull != null) {
                if (!StringsKt.contains$default((CharSequence) "：:，,。！？!?；;", chLastOrNull.charValue(), false, 2, (Object) null) || orNull == null || CharsKt.isWhitespace(orNull.charValue())) {
                    str2 = "";
                } else {
                    str2 = StringUtils.SPACE;
                }
            } else {
                str2 = "";
            }
            strTakeLast = str2;
        }
        return "**" + string + "**" + strTakeLast;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence displayMarkdown$normalize$lambda$9$lambda$7$lambda$6(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "**" + m.getValue() + "**";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence displayMarkdown$normalize$lambda$9$lambda$8(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return "**" + m.getValue() + "**";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public static final CharSequence displayMarkdown$lambda$12(Ref.ObjectRef objectRef, Regex regex, String line) {
        List<String> groupValues;
        Intrinsics.checkNotNullParameter(line, "line");
        String str = line;
        int last = 0;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("^ {0,3}(`{3,}|~{3,})"), str, 0, 2, null);
        ?? r0 = (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null) ? 0 : groupValues.get(1);
        if (r0 != 0) {
            String str2 = (String) objectRef.element;
            if (str2 == null) {
                objectRef.element = r0;
                return str;
            }
            if (StringsKt.first((CharSequence) r0) != StringsKt.first(str2) || r0.length() < str2.length()) {
                return str;
            }
            objectRef.element = null;
            return str;
        }
        if (objectRef.element != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        for (MatchResult matchResult : Regex.findAll$default(new Regex("(`+).*?\\1"), str, 0, 2, null)) {
            String strSubstring = line.substring(last, matchResult.getRange().getFirst());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(displayMarkdown$normalize(regex, strSubstring));
            sb.append(matchResult.getValue());
            last = matchResult.getRange().getLast() + 1;
        }
        String strSubstring2 = line.substring(last);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(displayMarkdown$normalize(regex, strSubstring2));
        return sb.toString();
    }

    public final String markdown(TaskReport report) {
        Intrinsics.checkNotNullParameter(report, "report");
        StringBuilder sb = new StringBuilder("# ");
        sb.append(StringsKt.replace$default(report.getHeader().getGoal(), '\n', ' ', false, 4, (Object) null)).append("\n\n");
        sb.append(report.getHeader().getOutcome());
        String duration = report.getHeader().getDuration();
        if (duration != null) {
            sb.append(" · ").append(duration);
        }
        sb.append("\n\n");
        if (!report.getHeader().getCriteria().isEmpty()) {
            Iterator<T> it = report.getHeader().getCriteria().iterator();
            while (it.hasNext()) {
                sb.append("- ").append((String) it.next()).append('\n');
            }
            sb.append('\n');
        }
        sb.append(INSTANCE.displayMarkdown(report.getAnswer(), report.getHeader().getGoal())).append('\n');
        return sb.toString();
    }

    public final String text(TaskReport report) {
        Intrinsics.checkNotNullParameter(report, "report");
        return MarkdownModel.INSTANCE.toPlainText(markdown(report));
    }

    public final void write(TaskReport report, Format format, OutputStream output) throws IOException {
        Intrinsics.checkNotNullParameter(report, "report");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(output, "output");
        String strMarkdown = markdown(report);
        int i = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
        if (i == 1) {
            byte[] bytes = strMarkdown.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            output.write(bytes);
        } else if (i != 2) {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            writeDocx(MarkdownModel.parse$default(MarkdownModel.INSTANCE, strMarkdown, null, 2, null), output);
        } else {
            byte[] bytes2 = text(report).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            output.write(bytes2);
        }
    }

    private final void writeDocx(List<? extends MdBlock> blocks, OutputStream output) throws IOException {
        String str = "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?>\n<w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"><w:body>" + blocksXml$default(this, blocks, 0, 2, null) + "<w:sectPr><w:pgSz w:w=\"11906\" w:h=\"16838\"/><w:pgMar w:top=\"1134\" w:right=\"1134\" w:bottom=\"1134\" w:left=\"1134\" w:header=\"567\" w:footer=\"567\" w:gutter=\"0\"/></w:sectPr></w:body></w:document>";
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FilterOutputStream(output) { // from class: com.wangzan101.mika.task.ui.TaskReportExport.writeDocx.1
            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                flush();
            }
        });
        try {
            ZipOutputStream zipOutputStream2 = zipOutputStream;
            writeDocx$lambda$17$part(zipOutputStream2, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/><Override PartName=\"/word/styles.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.styles+xml\"/></Types>");
            writeDocx$lambda$17$part(zipOutputStream2, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/></Relationships>");
            writeDocx$lambda$17$part(zipOutputStream2, "word/document.xml", str);
            writeDocx$lambda$17$part(zipOutputStream2, "word/_rels/document.xml.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"styles\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles\" Target=\"styles.xml\"/></Relationships>");
            writeDocx$lambda$17$part(zipOutputStream2, "word/styles.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><w:styles xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"><w:docDefaults><w:rPrDefault><w:rPr><w:rFonts w:ascii=\"Calibri\" w:hAnsi=\"Calibri\" w:eastAsia=\"Microsoft YaHei\"/><w:color w:val=\"242936\"/><w:sz w:val=\"22\"/></w:rPr></w:rPrDefault><w:pPrDefault><w:pPr><w:spacing w:after=\"160\" w:line=\"300\" w:lineRule=\"auto\"/></w:pPr></w:pPrDefault></w:docDefaults>" + CollectionsKt.joinToString$default(new IntRange(1, 6), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TaskReportExport.writeDocx$lambda$17$lambda$16(((Integer) obj).intValue());
                }
            }, 30, null) + "</w:styles>");
            zipOutputStream2.finish();
            zipOutputStream2.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    private static final void writeDocx$lambda$17$part(ZipOutputStream zipOutputStream, String str, String str2) throws IOException {
        zipOutputStream.putNextEntry(new ZipEntry(str));
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        zipOutputStream.write(bytes);
        zipOutputStream.closeEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence writeDocx$lambda$17$lambda$16(int i) {
        return "<w:style w:type=\"paragraph\" w:styleId=\"Heading" + i + "\"><w:name w:val=\"heading " + i + "\"/><w:pPr><w:keepNext/><w:spacing w:before=\"240\" w:after=\"160\"/><w:outlineLvl w:val=\"" + (i - 1) + "\"/></w:pPr><w:rPr><w:b/><w:color w:val=\"243653\"/><w:sz w:val=\"" + (i == 1 ? 36 : 28) + "\"/></w:rPr></w:style>";
    }

    private final String blocksXml(List<? extends MdBlock> blocks, final int depth) {
        return CollectionsKt.joinToString$default(blocks, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReportExport.blocksXml$lambda$22(depth, (MdBlock) obj);
            }
        }, 30, null);
    }

    static /* synthetic */ String blocksXml$default(TaskReportExport taskReportExport, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return taskReportExport.blocksXml(list, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksXml$lambda$22(int i, MdBlock b) {
        String str;
        Intrinsics.checkNotNullParameter(b, "b");
        if (b instanceof MdBlock.Para) {
            return paragraph$default(INSTANCE, ((MdBlock.Para) b).getText(), null, i, false, false, 26, null);
        }
        if (b instanceof MdBlock.Heading) {
            MdBlock.Heading heading = (MdBlock.Heading) b;
            return paragraph$default(INSTANCE, heading.getText(), "Heading" + heading.getLevel(), i, false, false, 24, null);
        }
        if (b instanceof MdBlock.Code) {
            return paragraph$default(INSTANCE, new AnnotatedString(((MdBlock.Code) b).getCode(), null, null, 6, null), null, i, false, true, 10, null);
        }
        int i2 = 1;
        if (b instanceof MdBlock.Quote) {
            return INSTANCE.blocksXml(((MdBlock.Quote) b).getBlocks(), i + 1);
        }
        final int i3 = 0;
        if (!(b instanceof MdBlock.ListBlock)) {
            if (b instanceof MdBlock.Table) {
                MdBlock.Table table = (MdBlock.Table) b;
                final int iCoerceAtLeast = RangesKt.coerceAtLeast(table.getHeader().size(), 1);
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{"top", "left", "bottom", "right", "insideH", "insideV"}), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TaskReportExport.blocksXml$lambda$22$lambda$19((String) obj);
                    }
                }, 30, null);
                String strRepeat = StringsKt.repeat("<w:gridCol w:w=\"" + (9600 / iCoerceAtLeast) + "\"/>", iCoerceAtLeast);
                List listPlus = CollectionsKt.plus((Collection) CollectionsKt.listOf(table.getHeader()), (Iterable) table.getRows());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
                for (Object obj : listPlus) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    arrayList.add("<w:tr>" + (i3 == 0 ? "<w:trPr><w:tblHeader/></w:trPr>" : "") + CollectionsKt.joinToString$default((List) obj, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TaskReportExport.blocksXml$lambda$22$lambda$21$lambda$20(iCoerceAtLeast, i3, (AnnotatedString) obj2);
                        }
                    }, 30, null) + "</w:tr>");
                    i3 = i4;
                }
                return "<w:tbl><w:tblPr><w:tblW w:w=\"0\" w:type=\"auto\"/><w:tblBorders>" + strJoinToString$default + "</w:tblBorders></w:tblPr><w:tblGrid>" + strRepeat + "</w:tblGrid>" + CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null) + "</w:tbl><w:p/>";
            }
            if (Intrinsics.areEqual(b, MdBlock.Rule.INSTANCE)) {
                return "<w:p><w:pPr><w:pBdr><w:bottom w:val=\"single\" w:sz=\"4\" w:color=\"DCE2EB\"/></w:pBdr></w:pPr></w:p>";
            }
            throw new NoWhenBranchMatchedException();
        }
        MdBlock.ListBlock listBlock = (MdBlock.ListBlock) b;
        List<List<MdBlock>> items = listBlock.getItems();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (Object obj2 : items) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<? extends MdBlock> list = (List) obj2;
            String str2 = listBlock.getStart() == null ? "• " : (listBlock.getStart().intValue() + i3) + ". ";
            MdBlock mdBlock = (MdBlock) CollectionsKt.firstOrNull((List) list);
            if (mdBlock instanceof MdBlock.Para) {
                TaskReportExport taskReportExport = INSTANCE;
                AnnotatedString annotatedStringPlus = new AnnotatedString(str2, null, null, 6, null).plus(((MdBlock.Para) mdBlock).getText());
                int i6 = i + 1;
                str = paragraph$default(taskReportExport, annotatedStringPlus, null, i6, false, false, 26, null) + taskReportExport.blocksXml(CollectionsKt.drop(list, i2), i6);
            } else {
                TaskReportExport taskReportExport2 = INSTANCE;
                int i7 = i + 1;
                str = paragraph$default(taskReportExport2, new AnnotatedString(str2, null, null, 6, null), null, i7, false, false, 26, null) + taskReportExport2.blocksXml(list, i7);
            }
            arrayList2.add(str);
            i3 = i5;
            i2 = 1;
        }
        return CollectionsKt.joinToString$default(arrayList2, "", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksXml$lambda$22$lambda$19(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "<w:" + it + " w:val=\"single\" w:sz=\"4\" w:color=\"DCE2EB\"/>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksXml$lambda$22$lambda$21$lambda$20(int i, int i2, AnnotatedString it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "<w:tc><w:tcPr><w:tcW w:w=\"" + (9600 / i) + "\" w:type=\"dxa\"/>" + (i2 == 0 ? "<w:shd w:fill=\"F2F5FA\"/>" : "") + "</w:tcPr>" + paragraph$default(INSTANCE, it, null, 0, i2 == 0, false, 22, null) + "</w:tc>";
    }

    static /* synthetic */ String paragraph$default(TaskReportExport taskReportExport, AnnotatedString annotatedString, String str, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return taskReportExport.paragraph(annotatedString, str, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2);
    }

    private final String paragraph(final AnnotatedString text, String style, int depth, final boolean bold, final boolean code) {
        String str;
        List listListOf = CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(text.length())});
        List<AnnotatedString.Range<SpanStyle>> spanStyles = text.getSpanStyles();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = spanStyles.iterator();
        while (it.hasNext()) {
            AnnotatedString.Range range = (AnnotatedString.Range) it.next();
            CollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(range.getStart()), Integer.valueOf(range.getEnd())}));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.zipWithNext(CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList)))), "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TaskReportExport.paragraph$lambda$29(text, bold, code, (Pair) obj);
            }
        }, 30, null);
        List<AnnotatedString.Range<LinkAnnotation>> linkAnnotations = text.getLinkAnnotations(0, text.length());
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = linkAnnotations.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object item = ((AnnotatedString.Range) it2.next()).getItem();
            LinkAnnotation.Url url = item instanceof LinkAnnotation.Url ? (LinkAnnotation.Url) item : null;
            String url2 = url != null ? url.getUrl() : null;
            if (url2 != null) {
                arrayList2.add(url2);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listDistinct) {
            if (!StringsKt.contains$default((CharSequence) text.getText(), (CharSequence) obj, false, 2, (Object) null)) {
                arrayList3.add(obj);
            }
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList3, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskReportExport.paragraph$lambda$32((String) obj2);
            }
        }, 30, null);
        if (style == null || (str = "<w:pStyle w:val=\"" + style + "\"/>") == null) {
            str = "";
        }
        return "<w:p><w:pPr>" + str + (depth > 0 ? "<w:ind w:left=\"" + (depth * 300) + "\"/>" : "") + "</w:pPr>" + strJoinToString$default + strJoinToString$default2 + "</w:p>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence paragraph$lambda$29(AnnotatedString annotatedString, boolean z, boolean z2, Pair pair) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        List<AnnotatedString.Range<SpanStyle>> spanStyles = annotatedString.getSpanStyles();
        ArrayList arrayList = new ArrayList();
        for (Object obj : spanStyles) {
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (range.getStart() <= iIntValue && range.getEnd() >= iIntValue2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((SpanStyle) ((AnnotatedString.Range) it.next()).getItem());
        }
        ArrayList arrayList4 = arrayList3;
        String str3 = "";
        if (z) {
            str = "<w:b/>";
        } else {
            ArrayList arrayList5 = arrayList4;
            if (!(arrayList5 instanceof Collection) || !arrayList5.isEmpty()) {
                Iterator it2 = arrayList5.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        FontWeight fontWeight = ((SpanStyle) it2.next()).getFontWeight();
                        if ((fontWeight != null ? fontWeight.getWeight() : 0) >= FontWeight.INSTANCE.getSemiBold().getWeight()) {
                            str = "<w:b/>";
                        }
                    }
                }
            }
            str = "";
        }
        ArrayList arrayList6 = arrayList4;
        if ((arrayList6 instanceof Collection) && arrayList6.isEmpty()) {
            str2 = "";
            break;
        }
        Iterator it3 = arrayList6.iterator();
        while (true) {
            if (!it3.hasNext()) {
                str2 = "";
                break;
            }
            FontStyle fontStyle = ((SpanStyle) it3.next()).getFontStyle();
            if (fontStyle == null ? false : FontStyle.m5897equalsimpl0(fontStyle.m5900unboximpl(), FontStyle.INSTANCE.m5903getItalic_LCdwA())) {
                str2 = "<w:i/>";
                break;
            }
        }
        if (z2) {
            str3 = "<w:rFonts w:ascii=\"Consolas\" w:hAnsi=\"Consolas\"/>";
        }
        String str4 = str + str2 + str3;
        String strSubstring = annotatedString.getText().substring(iIntValue, iIntValue2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "<w:r><w:rPr>" + str4 + "</w:rPr>" + CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) strSubstring, new char[]{'\n'}, false, 0, 6, (Object) null), "<w:br/>", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.task.ui.TaskReportExport$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return TaskReportExport.paragraph$lambda$29$lambda$28((String) obj2);
            }
        }, 30, null) + "</w:r>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence paragraph$lambda$29$lambda$28(String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        return "<w:t xml:space=\"preserve\">" + INSTANCE.xml(it) + "</w:t>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence paragraph$lambda$32(String it) throws IOException {
        Intrinsics.checkNotNullParameter(it, "it");
        return "<w:r><w:t xml:space=\"preserve\"> (" + INSTANCE.xml(it) + ")</w:t></w:r>";
    }

    private final String xml(String value) throws IOException {
        String str = value;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Intrinsics.compare((int) cCharAt, 32) >= 0 || cCharAt == '\n' || cCharAt == '\t') {
                sb.append(cCharAt);
            }
        }
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(sb.toString(), "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), LearnRunner.MERGE_INTO, "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), "'", "&apos;", false, 4, (Object) null);
    }
}
