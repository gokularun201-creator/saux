package org.commonmark.ext.gfm.tables;

import java.util.Set;
import org.commonmark.Extension;
import org.commonmark.ext.gfm.tables.internal.TableBlockParser;
import org.commonmark.ext.gfm.tables.internal.TableHtmlNodeRenderer;
import org.commonmark.ext.gfm.tables.internal.TableMarkdownNodeRenderer;
import org.commonmark.ext.gfm.tables.internal.TableTextContentNodeRenderer;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.NodeRenderer;
import org.commonmark.renderer.html.HtmlNodeRendererContext;
import org.commonmark.renderer.html.HtmlNodeRendererFactory;
import org.commonmark.renderer.html.HtmlRenderer;
import org.commonmark.renderer.markdown.MarkdownNodeRendererContext;
import org.commonmark.renderer.markdown.MarkdownNodeRendererFactory;
import org.commonmark.renderer.markdown.MarkdownRenderer;
import org.commonmark.renderer.text.TextContentNodeRendererContext;
import org.commonmark.renderer.text.TextContentNodeRendererFactory;
import org.commonmark.renderer.text.TextContentRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class TablesExtension implements Parser.ParserExtension, HtmlRenderer.HtmlRendererExtension, TextContentRenderer.TextContentRendererExtension, MarkdownRenderer.MarkdownRendererExtension {
    public static final int DEFAULT_MAX_CELLS = 1000000;
    private final Integer maxCells;

    private TablesExtension(Builder builder) {
        this.maxCells = builder.maxCells;
    }

    public static Extension create() {
        return builder().build();
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // org.commonmark.parser.Parser.ParserExtension
    public void extend(Parser.Builder builder) {
        builder.customBlockParserFactory(new TableBlockParser.Factory(this.maxCells));
    }

    @Override // org.commonmark.renderer.html.HtmlRenderer.HtmlRendererExtension
    public void extend(HtmlRenderer.Builder builder) {
        builder.nodeRendererFactory(new HtmlNodeRendererFactory() { // from class: org.commonmark.ext.gfm.tables.TablesExtension$$ExternalSyntheticLambda1
            @Override // org.commonmark.renderer.html.HtmlNodeRendererFactory
            public final NodeRenderer create(HtmlNodeRendererContext htmlNodeRendererContext) {
                return new TableHtmlNodeRenderer(htmlNodeRendererContext);
            }
        });
    }

    @Override // org.commonmark.renderer.text.TextContentRenderer.TextContentRendererExtension
    public void extend(TextContentRenderer.Builder builder) {
        builder.nodeRendererFactory(new TextContentNodeRendererFactory() { // from class: org.commonmark.ext.gfm.tables.TablesExtension$$ExternalSyntheticLambda0
            @Override // org.commonmark.renderer.text.TextContentNodeRendererFactory
            public final NodeRenderer create(TextContentNodeRendererContext textContentNodeRendererContext) {
                return new TableTextContentNodeRenderer(textContentNodeRendererContext);
            }
        });
    }

    @Override // org.commonmark.renderer.markdown.MarkdownRenderer.MarkdownRendererExtension
    public void extend(MarkdownRenderer.Builder builder) {
        builder.nodeRendererFactory(new MarkdownNodeRendererFactory() { // from class: org.commonmark.ext.gfm.tables.TablesExtension.1
            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public NodeRenderer create(MarkdownNodeRendererContext markdownNodeRendererContext) {
                return new TableMarkdownNodeRenderer(markdownNodeRendererContext);
            }

            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public Set<Character> getSpecialCharacters() {
                return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{'|'});
            }
        });
    }

    public static class Builder {
        private Integer maxCells = 1000000;

        public Builder maxCells(Integer num) {
            this.maxCells = num;
            return this;
        }

        public Extension build() {
            return new TablesExtension(this);
        }
    }
}
