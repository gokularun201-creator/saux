package com.wangzan101.mika.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.webkit.ProxyConfig;
import com.wangzan101.mika.core.workspace.SandboxPaths;
import com.wangzan101.mika.ui.theme.ColorsKt;
import com.wangzan101.mika.ui.theme.MikaColors;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;
import org.commonmark.Extension;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.ext.gfm.strikethrough.StrikethroughExtension;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.ext.gfm.tables.TablesExtension;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.Code;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.Link;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.node.ListBlock;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;
import org.commonmark.parser.Parser;

/* JADX INFO: compiled from: MarkdownModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u00010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u000e\u001a\u00020\bJ\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002J \u0010\u0016\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0018\u001a\u00020\bH\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\"\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J\u001c\u0010(\u001a\u00020)*\u00020*2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u0010H\u0002J8\u0010+\u001a\u00020)*\u00020*2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u00102\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020)0-¢\u0006\u0002\b.H\u0082\bJ\u0010\u0010/\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/wangzan101/mika/ui/MarkdownModel;", "", "<init>", "()V", "MAX_DEPTH", "", "LINK_SCHEMES", "", "", "parser", "Lorg/commonmark/parser/Parser;", "parse", "", "Lcom/wangzan101/mika/ui/MdBlock;", "markdown", "styles", "Lcom/wangzan101/mika/ui/MarkdownModel$Styles;", "parseStreaming", "toPlainText", "workspaceRefs", "percentDecoded", "dest", "blocksText", "blocks", "sep", "plain", "s", "children", "Lkotlin/sequences/Sequence;", "Lorg/commonmark/node/Node;", "n", "parent", "depth", "block", "table", "Lcom/wangzan101/mika/ui/MdBlock$Table;", "t", "Lorg/commonmark/ext/gfm/tables/TableBlock;", "inlines", "Landroidx/compose/ui/text/AnnotatedString;", "appendInlines", "", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "link", "content", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "plainText", "Styles", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownModel {
    public static final int $stable;
    public static final MarkdownModel INSTANCE = new MarkdownModel();
    private static final Set<String> LINK_SCHEMES = SetsKt.setOf((Object[]) new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, "mailto", "tel"});
    private static final int MAX_DEPTH = 12;
    private static final Parser parser;

    private MarkdownModel() {
    }

    static {
        Parser parserBuild = Parser.builder().extensions(CollectionsKt.listOf((Object[]) new Extension[]{TablesExtension.create(), StrikethroughExtension.create()})).build();
        Intrinsics.checkNotNullExpressionValue(parserBuild, "build(...)");
        parser = parserBuild;
        $stable = 8;
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/ui/MarkdownModel$Styles;", "", "code", "Landroidx/compose/ui/text/SpanStyle;", "link", "Landroidx/compose/ui/text/TextLinkStyles;", "strong", "Landroidx/compose/ui/text/font/FontWeight;", "strongColor", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/TextLinkStyles;Landroidx/compose/ui/text/font/FontWeight;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCode", "()Landroidx/compose/ui/text/SpanStyle;", "getLink", "()Landroidx/compose/ui/text/TextLinkStyles;", "getStrong", "()Landroidx/compose/ui/text/font/FontWeight;", "getStrongColor-0d7_KjU", "()J", "J", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Styles {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        private static final Styles Light;
        private final SpanStyle code;
        private final TextLinkStyles link;
        private final FontWeight strong;
        private final long strongColor;

        public /* synthetic */ Styles(SpanStyle spanStyle, TextLinkStyles textLinkStyles, FontWeight fontWeight, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(spanStyle, textLinkStyles, fontWeight, j);
        }

        private Styles(SpanStyle code, TextLinkStyles link, FontWeight strong, long j) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(link, "link");
            Intrinsics.checkNotNullParameter(strong, "strong");
            this.code = code;
            this.link = link;
            this.strong = strong;
            this.strongColor = j;
        }

        public /* synthetic */ Styles(SpanStyle spanStyle, TextLinkStyles textLinkStyles, FontWeight fontWeight, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(spanStyle, textLinkStyles, (i & 4) != 0 ? FontWeight.INSTANCE.getSemiBold() : fontWeight, (i & 8) != 0 ? Color.INSTANCE.m3878getUnspecified0d7_KjU() : j, null);
        }

        public final SpanStyle getCode() {
            return this.code;
        }

        public final TextLinkStyles getLink() {
            return this.link;
        }

        public final FontWeight getStrong() {
            return this.strong;
        }

        /* JADX INFO: renamed from: getStrongColor-0d7_KjU, reason: not valid java name and from getter */
        public final long getStrongColor() {
            return this.strongColor;
        }

        /* JADX INFO: compiled from: MarkdownModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/ui/MarkdownModel$Styles$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/ui/MarkdownModel$Styles;", "c", "Lcom/wangzan101/mika/ui/theme/MikaColors;", "strong", "Landroidx/compose/ui/text/font/FontWeight;", "strongColor", "Landroidx/compose/ui/graphics/Color;", "codeFill", "of-0YGnOg8", "(Lcom/wangzan101/mika/ui/theme/MikaColors;Landroidx/compose/ui/text/font/FontWeight;JJ)Lcom/wangzan101/mika/ui/MarkdownModel$Styles;", "Light", "getLight", "()Lcom/wangzan101/mika/ui/MarkdownModel$Styles;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX INFO: renamed from: of-0YGnOg8$default, reason: not valid java name */
            public static /* synthetic */ Styles m9114of0YGnOg8$default(Companion companion, MikaColors mikaColors, FontWeight fontWeight, long j, long j2, int i, Object obj) {
                if ((i & 2) != 0) {
                    fontWeight = FontWeight.INSTANCE.getSemiBold();
                }
                FontWeight fontWeight2 = fontWeight;
                if ((i & 4) != 0) {
                    j = Color.INSTANCE.m3878getUnspecified0d7_KjU();
                }
                long j3 = j;
                if ((i & 8) != 0) {
                    j2 = mikaColors.getFill();
                }
                return companion.m9115of0YGnOg8(mikaColors, fontWeight2, j3, j2);
            }

            /* JADX INFO: renamed from: of-0YGnOg8, reason: not valid java name */
            public final Styles m9115of0YGnOg8(MikaColors c, FontWeight strong, long strongColor, long codeFill) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(strong, "strong");
                return new Styles(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, FontFamily.INSTANCE.getMonospace(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, codeFill, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 63455, (DefaultConstructorMarker) null), new TextLinkStyles(new SpanStyle(c.getAccent(), 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65534, (DefaultConstructorMarker) null), null, null, null, 14, null), strong, strongColor, null);
            }

            public final Styles getLight() {
                return Styles.Light;
            }
        }

        static {
            Companion companion = new Companion(null);
            INSTANCE = companion;
            Light = Companion.m9114of0YGnOg8$default(companion, ColorsKt.getLightColors(), null, 0L, 0L, 14, null);
        }
    }

    public static /* synthetic */ List parse$default(MarkdownModel markdownModel, String str, Styles styles, int i, Object obj) {
        if ((i & 2) != 0) {
            styles = Styles.INSTANCE.getLight();
        }
        return markdownModel.parse(str, styles);
    }

    public final List<MdBlock> parse(String markdown, Styles styles) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(styles, "styles");
        try {
            Node node = parser.parse(markdown);
            Intrinsics.checkNotNullExpressionValue(node, "parse(...)");
            return blocks(node, 0, styles);
        } catch (Exception unused) {
            return plain(markdown);
        } catch (StackOverflowError unused2) {
            return plain(markdown);
        }
    }

    public static /* synthetic */ List parseStreaming$default(MarkdownModel markdownModel, String str, Styles styles, int i, Object obj) {
        if ((i & 2) != 0) {
            styles = Styles.INSTANCE.getLight();
        }
        return markdownModel.parseStreaming(str, styles);
    }

    public final List<MdBlock> parseStreaming(String markdown, Styles styles) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(styles, "styles");
        return parse(StreamingMarkdown.INSTANCE.preview(markdown), styles);
    }

    public final String toPlainText(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        return StringsKt.trim((CharSequence) blocksText$default(this, parse$default(this, markdown, null, 2, null), null, 2, null)).toString();
    }

    public final List<String> workspaceRefs(String markdown) {
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Node node = parser.parse(markdown);
            Intrinsics.checkNotNullExpressionValue(node, "parse(...)");
            workspaceRefs$visit(linkedHashSet, node);
            return CollectionsKt.toList(linkedHashSet);
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        } catch (StackOverflowError unused2) {
            return CollectionsKt.emptyList();
        }
    }

    private static final void workspaceRefs$visit(LinkedHashSet<String> linkedHashSet, Node node) {
        String destination;
        if (node instanceof Image) {
            destination = ((Image) node).getDestination();
        } else {
            destination = node instanceof Link ? ((Link) node).getDestination() : null;
        }
        if (destination != null && StringsKt.startsWith$default(destination, SandboxPaths.WORKSPACE, false, 2, (Object) null)) {
            linkedHashSet.add(INSTANCE.percentDecoded(destination));
        }
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            workspaceRefs$visit(linkedHashSet, firstChild);
        }
    }

    private final String percentDecoded(String dest) {
        Object objM9749constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            MarkdownModel markdownModel = this;
            objM9749constructorimpl = Result.m9749constructorimpl(URLDecoder.decode(StringsKt.replace$default(dest, "+", "%2B", false, 4, (Object) null), "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Object obj = dest;
        if (!Result.m9755isFailureimpl(objM9749constructorimpl)) {
            obj = objM9749constructorimpl;
        }
        return (String) obj;
    }

    private final String blocksText(List<? extends MdBlock> blocks, String sep) {
        String strJoinToString$default;
        ArrayList arrayList = new ArrayList();
        for (MdBlock mdBlock : blocks) {
            String str = null;
            if (mdBlock instanceof MdBlock.Para) {
                strJoinToString$default = ((MdBlock.Para) mdBlock).getText().getText();
            } else if (mdBlock instanceof MdBlock.Heading) {
                strJoinToString$default = ((MdBlock.Heading) mdBlock).getText().getText();
            } else if (mdBlock instanceof MdBlock.Code) {
                strJoinToString$default = ((MdBlock.Code) mdBlock).getCode();
            } else if (mdBlock instanceof MdBlock.Quote) {
                strJoinToString$default = CollectionsKt.joinToString$default(StringsKt.lines(blocksText$default(INSTANCE, ((MdBlock.Quote) mdBlock).getBlocks(), null, 2, null)), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownModel.blocksText$lambda$6$lambda$1((String) obj);
                    }
                }, 30, null);
            } else if (!(mdBlock instanceof MdBlock.ListBlock)) {
                if (mdBlock instanceof MdBlock.Table) {
                    MdBlock.Table table = (MdBlock.Table) mdBlock;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(table.getHeader()), (Iterable) table.getRows()), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MarkdownModel.blocksText$lambda$6$lambda$4((List) obj);
                        }
                    }, 30, null);
                } else {
                    if (!Intrinsics.areEqual(mdBlock, MdBlock.Rule.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    strJoinToString$default = null;
                }
            } else {
                MdBlock.ListBlock listBlock = (MdBlock.ListBlock) mdBlock;
                List<List<MdBlock>> items = listBlock.getItems();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
                int i = 0;
                for (Object obj : items) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List<? extends MdBlock> list = (List) obj;
                    String str2 = listBlock.getStart() == null ? "• " : (listBlock.getStart().intValue() + i) + ". ";
                    arrayList2.add(str2 + CollectionsKt.joinToString$default(StringsKt.lines(INSTANCE.blocksText(list, StringUtils.LF)), StringUtils.LF + StringsKt.repeat(StringUtils.SPACE, str2.length()), null, null, 0, null, null, 62, null));
                    i = i2;
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList2, StringUtils.LF, null, null, 0, null, null, 62, null);
            }
            if (strJoinToString$default != null && !StringsKt.isBlank(strJoinToString$default)) {
                str = strJoinToString$default;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, sep, null, null, 0, null, null, 62, null);
    }

    static /* synthetic */ String blocksText$default(MarkdownModel markdownModel, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "\n\n";
        }
        return markdownModel.blocksText(list, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksText$lambda$6$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trimEnd((CharSequence) ("> " + it)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksText$lambda$6$lambda$4(List r) {
        Intrinsics.checkNotNullParameter(r, "r");
        return CollectionsKt.joinToString$default(r, "\t", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownModel.blocksText$lambda$6$lambda$4$lambda$3((AnnotatedString) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence blocksText$lambda$6$lambda$4$lambda$3(AnnotatedString it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    private final List<MdBlock> plain(String s) {
        String str = s;
        return StringsKt.isBlank(str) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new MdBlock.Para(new AnnotatedString(StringsKt.trim((CharSequence) str).toString(), null, null, 6, null)));
    }

    private final Sequence<Node> children(Node n) {
        return SequencesKt.generateSequence(n.getFirstChild(), (Function1<? super Node, ? extends Node>) new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownModel.children$lambda$7((Node) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Node children$lambda$7(Node it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getNext();
    }

    private final List<MdBlock> blocks(Node parent, final int depth, final Styles s) {
        return SequencesKt.toList(SequencesKt.mapNotNull(children(parent), new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MarkdownModel.blocks$lambda$8(depth, s, (Node) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MdBlock blocks$lambda$8(int i, Styles styles, Node it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.block(it, i, styles);
    }

    private final MdBlock block(Node n, final int depth, final Styles s) {
        if (depth > 12) {
            return new MdBlock.Para(new AnnotatedString(plainText(n), null, null, 6, null));
        }
        if (n instanceof Paragraph) {
            return new MdBlock.Para(inlines(n, s));
        }
        if (n instanceof Heading) {
            return new MdBlock.Heading(((Heading) n).getLevel(), inlines(n, s));
        }
        if (n instanceof FencedCodeBlock) {
            FencedCodeBlock fencedCodeBlock = (FencedCodeBlock) n;
            String info = fencedCodeBlock.getInfo();
            if (info == null) {
                info = "";
            }
            String string = StringsKt.trim((CharSequence) info).toString();
            String literal = fencedCodeBlock.getLiteral();
            return new MdBlock.Code(string, StringsKt.trimEnd(literal != null ? literal : "", '\n'));
        }
        if (n instanceof IndentedCodeBlock) {
            String literal2 = ((IndentedCodeBlock) n).getLiteral();
            if (literal2 == null) {
                literal2 = "";
            }
            return new MdBlock.Code("", StringsKt.trimEnd(literal2, '\n'));
        }
        if (n instanceof HtmlBlock) {
            String literal3 = ((HtmlBlock) n).getLiteral();
            return new MdBlock.Para(new AnnotatedString(StringsKt.trimEnd(literal3 != null ? literal3 : "", '\n'), null, null, 6, null));
        }
        if (n instanceof BlockQuote) {
            return new MdBlock.Quote(blocks(n, depth + 1, s));
        }
        Integer numValueOf = null;
        if (n instanceof ListBlock) {
            OrderedList orderedList = n instanceof OrderedList ? (OrderedList) n : null;
            if (orderedList != null) {
                Integer markerStartNumber = orderedList.getMarkerStartNumber();
                numValueOf = Integer.valueOf(markerStartNumber != null ? markerStartNumber.intValue() : 1);
            }
            boolean zIsTight = ((ListBlock) n).isTight();
            Sequence sequenceFilter = SequencesKt.filter(children(n), new Function1<Object, Boolean>() { // from class: com.wangzan101.mika.ui.MarkdownModel$block$$inlined$filterIsInstance$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof ListItem);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            return new MdBlock.ListBlock(numValueOf, zIsTight, SequencesKt.toList(SequencesKt.map(sequenceFilter, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MarkdownModel.block$lambda$10(depth, s, (ListItem) obj);
                }
            })));
        }
        if (n instanceof TableBlock) {
            return table((TableBlock) n, s);
        }
        if (n instanceof ThematicBreak) {
            return MdBlock.Rule.INSTANCE;
        }
        if (n instanceof LinkReferenceDefinition) {
            return null;
        }
        String strPlainText = plainText(n);
        String str = !StringsKt.isBlank(strPlainText) ? strPlainText : null;
        return str != null ? new MdBlock.Para(new AnnotatedString(str, null, null, 6, null)) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List block$lambda$10(int i, Styles styles, ListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.blocks(it, i + 1, styles);
    }

    private final MdBlock.Table table(TableBlock t, final Styles s) {
        Integer num;
        ArrayList arrayList = new ArrayList();
        List listEmptyList = CollectionsKt.emptyList();
        for (Node node : children(t)) {
            Sequence sequenceFilter = SequencesKt.filter(children(node), new Function1<Object, Boolean>() { // from class: com.wangzan101.mika.ui.MarkdownModel$table$$inlined$filterIsInstance$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj) {
                    return Boolean.valueOf(obj instanceof TableRow);
                }
            });
            Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
            Iterator it = sequenceFilter.iterator();
            while (it.hasNext()) {
                Sequence sequenceFilter2 = SequencesKt.filter(children((TableRow) it.next()), new Function1<Object, Boolean>() { // from class: com.wangzan101.mika.ui.MarkdownModel$table$$inlined$filterIsInstance$2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object obj) {
                        return Boolean.valueOf(obj instanceof TableCell);
                    }
                });
                Intrinsics.checkNotNull(sequenceFilter2, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                List list = SequencesKt.toList(SequencesKt.map(sequenceFilter2, new Function1() { // from class: com.wangzan101.mika.ui.MarkdownModel$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MarkdownModel.table$lambda$13(s, (TableCell) obj);
                    }
                }));
                if ((node instanceof TableHead) && listEmptyList.isEmpty()) {
                    listEmptyList = list;
                } else {
                    arrayList.add(list);
                }
            }
        }
        int size = listEmptyList.size();
        ArrayList arrayList2 = arrayList;
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((List) it2.next()).size());
            while (it2.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it2.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        int iMax = Math.max(size, num2 != null ? num2.intValue() : 0);
        List<AnnotatedString> listTable$pad = table$pad(iMax, listEmptyList);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(table$pad(iMax, (List) it3.next()));
        }
        return new MdBlock.Table(listTable$pad, arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotatedString table$lambda$13(Styles styles, TableCell it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return INSTANCE.inlines(it, styles);
    }

    private static final List<AnnotatedString> table$pad(int i, List<AnnotatedString> list) {
        List<AnnotatedString> list2 = list;
        int size = i - list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new AnnotatedString("", null, null, 6, null));
        }
        return CollectionsKt.plus((Collection) list2, (Iterable) arrayList);
    }

    private final void appendInlines(AnnotatedString.Builder builder, Node node, Styles styles) {
        String string;
        for (Node node2 : children(node)) {
            if (node2 instanceof Text) {
                String literal = ((Text) node2).getLiteral();
                Intrinsics.checkNotNullExpressionValue(literal, "getLiteral(...)");
                builder.append(literal);
            } else if ((node2 instanceof SoftLineBreak) || (node2 instanceof HardLineBreak)) {
                builder.append('\n');
            } else if (!(node2 instanceof Code)) {
                if (!(node2 instanceof Emphasis)) {
                    if (!(node2 instanceof StrongEmphasis)) {
                        if (!(node2 instanceof Strikethrough)) {
                            String str = "";
                            if (!(node2 instanceof Link)) {
                                if (!(node2 instanceof Image)) {
                                    if (node2 instanceof HtmlInline) {
                                        String literal2 = ((HtmlInline) node2).getLiteral();
                                        Intrinsics.checkNotNullExpressionValue(literal2, "getLiteral(...)");
                                        builder.append(literal2);
                                    } else {
                                        appendInlines(builder, node2, styles);
                                    }
                                } else {
                                    Image image = (Image) node2;
                                    String destination = image.getDestination();
                                    string = destination != null ? StringsKt.trim((CharSequence) destination).toString() : null;
                                    String str2 = string == null ? "" : string;
                                    Set<String> set = LINK_SCHEMES;
                                    String lowerCase = StringsKt.substringBefore(str2, AbstractJsonLexerKt.COLON, "").toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    if (!set.contains(lowerCase)) {
                                        if (image.getFirstChild() != null) {
                                            INSTANCE.appendInlines(builder, node2, styles);
                                        } else {
                                            String destination2 = image.getDestination();
                                            builder.append(destination2 != null ? destination2 : "");
                                        }
                                    } else {
                                        int iPushLink = builder.pushLink(new LinkAnnotation.Url(str2, styles.getLink(), null, 4, null));
                                        try {
                                            if (((Image) node2).getFirstChild() != null) {
                                                INSTANCE.appendInlines(builder, node2, styles);
                                            } else {
                                                String destination3 = ((Image) node2).getDestination();
                                                if (destination3 != null) {
                                                    str = destination3;
                                                }
                                                builder.append(str);
                                            }
                                            Unit unit = Unit.INSTANCE;
                                            builder.pop(iPushLink);
                                        } catch (Throwable th) {
                                            builder.pop(iPushLink);
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                String destination4 = ((Link) node2).getDestination();
                                string = destination4 != null ? StringsKt.trim((CharSequence) destination4).toString() : null;
                                String str3 = string == null ? "" : string;
                                Set<String> set2 = LINK_SCHEMES;
                                String lowerCase2 = StringsKt.substringBefore(str3, AbstractJsonLexerKt.COLON, "").toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                if (!set2.contains(lowerCase2)) {
                                    INSTANCE.appendInlines(builder, node2, styles);
                                } else {
                                    int iPushLink2 = builder.pushLink(new LinkAnnotation.Url(str3, styles.getLink(), null, 4, null));
                                    try {
                                        INSTANCE.appendInlines(builder, node2, styles);
                                        Unit unit2 = Unit.INSTANCE;
                                        builder.pop(iPushLink2);
                                    } catch (Throwable th2) {
                                        builder.pop(iPushLink2);
                                        throw th2;
                                    }
                                }
                            }
                        } else {
                            int iPushStyle = builder.pushStyle(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getLineThrough(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61439, (DefaultConstructorMarker) null));
                            try {
                                INSTANCE.appendInlines(builder, node2, styles);
                                Unit unit3 = Unit.INSTANCE;
                                builder.pop(iPushStyle);
                            } catch (Throwable th3) {
                                builder.pop(iPushStyle);
                                throw th3;
                            }
                        }
                    } else {
                        int iPushStyle2 = builder.pushStyle(new SpanStyle(styles.getStrongColor(), 0L, styles.getStrong(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65530, (DefaultConstructorMarker) null));
                        try {
                            INSTANCE.appendInlines(builder, node2, styles);
                            Unit unit4 = Unit.INSTANCE;
                            builder.pop(iPushStyle2);
                        } catch (Throwable th4) {
                            builder.pop(iPushStyle2);
                            throw th4;
                        }
                    }
                } else {
                    int iPushStyle3 = builder.pushStyle(new SpanStyle(0L, 0L, (FontWeight) null, FontStyle.m5894boximpl(FontStyle.INSTANCE.m5903getItalic_LCdwA()), (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65527, (DefaultConstructorMarker) null));
                    try {
                        INSTANCE.appendInlines(builder, node2, styles);
                        Unit unit5 = Unit.INSTANCE;
                        builder.pop(iPushStyle3);
                    } catch (Throwable th5) {
                        builder.pop(iPushStyle3);
                        throw th5;
                    }
                }
            } else {
                int iPushStyle4 = builder.pushStyle(styles.getCode());
                try {
                    String literal3 = ((Code) node2).getLiteral();
                    Intrinsics.checkNotNullExpressionValue(literal3, "getLiteral(...)");
                    builder.append(literal3);
                    Unit unit6 = Unit.INSTANCE;
                    builder.pop(iPushStyle4);
                } catch (Throwable th6) {
                    builder.pop(iPushStyle4);
                    throw th6;
                }
            }
        }
    }

    private final void link(AnnotatedString.Builder builder, String str, Styles styles, Function1<? super AnnotatedString.Builder, Unit> function1) {
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        String str2 = string == null ? "" : string;
        Set<String> set = LINK_SCHEMES;
        String lowerCase = StringsKt.substringBefore(str2, AbstractJsonLexerKt.COLON, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!set.contains(lowerCase)) {
            function1.invoke(builder);
            return;
        }
        int iPushLink = builder.pushLink(new LinkAnnotation.Url(str2, styles.getLink(), null, 4, null));
        try {
            function1.invoke(builder);
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            builder.pop(iPushLink);
            InlineMarker.finallyEnd(1);
        }
    }

    private final String plainText(Node n) {
        StringBuilder sb = new StringBuilder();
        plainText$lambda$25$walk(sb, n);
        return StringsKt.trim((CharSequence) sb.toString()).toString();
    }

    private static final void plainText$lambda$25$walk(StringBuilder sb, Node node) {
        if (node instanceof Text) {
            sb.append(((Text) node).getLiteral());
            return;
        }
        if (node instanceof Code) {
            sb.append(((Code) node).getLiteral());
            return;
        }
        if (node instanceof FencedCodeBlock) {
            sb.append(((FencedCodeBlock) node).getLiteral());
            return;
        }
        if (node instanceof IndentedCodeBlock) {
            sb.append(((IndentedCodeBlock) node).getLiteral());
            return;
        }
        if (node instanceof HtmlBlock) {
            sb.append(((HtmlBlock) node).getLiteral());
            return;
        }
        if (node instanceof HtmlInline) {
            sb.append(((HtmlInline) node).getLiteral());
            return;
        }
        if ((node instanceof SoftLineBreak) || (node instanceof HardLineBreak)) {
            sb.append('\n');
            return;
        }
        Iterator<Node> it = INSTANCE.children(node).iterator();
        while (it.hasNext()) {
            plainText$lambda$25$walk(sb, it.next());
        }
        if ((node instanceof Paragraph) || (node instanceof Heading)) {
            sb.append('\n');
        }
        Unit unit = Unit.INSTANCE;
    }

    private final AnnotatedString inlines(Node parent, Styles s) {
        AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
        INSTANCE.appendInlines(builder, parent, s);
        return builder.toAnnotatedString();
    }
}
