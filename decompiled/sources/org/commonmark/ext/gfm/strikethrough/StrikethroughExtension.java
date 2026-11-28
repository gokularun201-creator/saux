package org.commonmark.ext.gfm.strikethrough;

import java.util.Set;
import org.commonmark.Extension;
import org.commonmark.ext.gfm.strikethrough.internal.StrikethroughDelimiterProcessor;
import org.commonmark.ext.gfm.strikethrough.internal.StrikethroughHtmlNodeRenderer;
import org.commonmark.ext.gfm.strikethrough.internal.StrikethroughMarkdownNodeRenderer;
import org.commonmark.ext.gfm.strikethrough.internal.StrikethroughTextContentNodeRenderer;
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
public class StrikethroughExtension implements Parser.ParserExtension, HtmlRenderer.HtmlRendererExtension, TextContentRenderer.TextContentRendererExtension, MarkdownRenderer.MarkdownRendererExtension {
    private final boolean requireTwoTildes;

    private StrikethroughExtension(Builder builder) {
        this.requireTwoTildes = builder.requireTwoTildes;
    }

    public static Extension create() {
        return builder().build();
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // org.commonmark.parser.Parser.ParserExtension
    public void extend(Parser.Builder builder) {
        builder.customDelimiterProcessor(new StrikethroughDelimiterProcessor(this.requireTwoTildes));
    }

    @Override // org.commonmark.renderer.html.HtmlRenderer.HtmlRendererExtension
    public void extend(HtmlRenderer.Builder builder) {
        builder.nodeRendererFactory(new HtmlNodeRendererFactory() { // from class: org.commonmark.ext.gfm.strikethrough.StrikethroughExtension$$ExternalSyntheticLambda1
            @Override // org.commonmark.renderer.html.HtmlNodeRendererFactory
            public final NodeRenderer create(HtmlNodeRendererContext htmlNodeRendererContext) {
                return new StrikethroughHtmlNodeRenderer(htmlNodeRendererContext);
            }
        });
    }

    @Override // org.commonmark.renderer.text.TextContentRenderer.TextContentRendererExtension
    public void extend(TextContentRenderer.Builder builder) {
        builder.nodeRendererFactory(new TextContentNodeRendererFactory() { // from class: org.commonmark.ext.gfm.strikethrough.StrikethroughExtension$$ExternalSyntheticLambda0
            @Override // org.commonmark.renderer.text.TextContentNodeRendererFactory
            public final NodeRenderer create(TextContentNodeRendererContext textContentNodeRendererContext) {
                return new StrikethroughTextContentNodeRenderer(textContentNodeRendererContext);
            }
        });
    }

    @Override // org.commonmark.renderer.markdown.MarkdownRenderer.MarkdownRendererExtension
    public void extend(MarkdownRenderer.Builder builder) {
        builder.nodeRendererFactory(new MarkdownNodeRendererFactory() { // from class: org.commonmark.ext.gfm.strikethrough.StrikethroughExtension.1
            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public NodeRenderer create(MarkdownNodeRendererContext markdownNodeRendererContext) {
                return new StrikethroughMarkdownNodeRenderer(markdownNodeRendererContext);
            }

            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public Set<Character> getSpecialCharacters() {
                return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{'~'});
            }
        });
    }

    public static class Builder {
        private boolean requireTwoTildes = false;

        public Builder requireTwoTildes(boolean z) {
            this.requireTwoTildes = z;
            return this;
        }

        public Extension build() {
            return new StrikethroughExtension(this);
        }
    }
}
