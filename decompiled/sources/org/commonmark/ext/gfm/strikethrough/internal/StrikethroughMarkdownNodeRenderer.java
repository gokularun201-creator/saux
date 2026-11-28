package org.commonmark.ext.gfm.strikethrough.internal;

import java.util.Set;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.node.Node;
import org.commonmark.renderer.markdown.MarkdownNodeRendererContext;
import org.commonmark.renderer.markdown.MarkdownWriter;

/* JADX INFO: loaded from: classes5.dex */
public class StrikethroughMarkdownNodeRenderer extends StrikethroughNodeRenderer {
    private final MarkdownNodeRendererContext context;
    private final MarkdownWriter writer;

    @Override // org.commonmark.ext.gfm.strikethrough.internal.StrikethroughNodeRenderer, org.commonmark.renderer.NodeRenderer
    public /* bridge */ /* synthetic */ Set getNodeTypes() {
        return super.getNodeTypes();
    }

    public StrikethroughMarkdownNodeRenderer(MarkdownNodeRendererContext markdownNodeRendererContext) {
        this.context = markdownNodeRendererContext;
        this.writer = markdownNodeRendererContext.getWriter();
    }

    @Override // org.commonmark.renderer.NodeRenderer
    public void render(Node node) {
        Strikethrough strikethrough = (Strikethrough) node;
        this.writer.raw(strikethrough.getOpeningDelimiter());
        renderChildren(node);
        this.writer.raw(strikethrough.getClosingDelimiter());
    }

    private void renderChildren(Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node next = firstChild.getNext();
            this.context.render(firstChild);
            firstChild = next;
        }
    }
}
