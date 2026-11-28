package org.commonmark.renderer.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.commonmark.Extension;
import org.commonmark.internal.renderer.NodeRendererMap;
import org.commonmark.node.Node;
import org.commonmark.renderer.NodeRenderer;
import org.commonmark.renderer.Renderer;

/* JADX INFO: loaded from: classes5.dex */
public class TextContentRenderer implements Renderer {
    private final LineBreakRendering lineBreakRendering;
    private final List<TextContentNodeRendererFactory> nodeRendererFactories;

    public interface TextContentRendererExtension extends Extension {
        void extend(Builder builder);
    }

    private TextContentRenderer(Builder builder) {
        this.lineBreakRendering = builder.lineBreakRendering;
        ArrayList arrayList = new ArrayList(builder.nodeRendererFactories.size() + 1);
        this.nodeRendererFactories = arrayList;
        arrayList.addAll(builder.nodeRendererFactories);
        arrayList.add(new TextContentNodeRendererFactory() { // from class: org.commonmark.renderer.text.TextContentRenderer$$ExternalSyntheticLambda0
            @Override // org.commonmark.renderer.text.TextContentNodeRendererFactory
            public final NodeRenderer create(TextContentNodeRendererContext textContentNodeRendererContext) {
                return new CoreTextContentNodeRenderer(textContentNodeRendererContext);
            }
        });
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // org.commonmark.renderer.Renderer
    public void render(Node node, Appendable appendable) {
        new RendererContext(new TextContentWriter(appendable, this.lineBreakRendering)).render(node);
    }

    @Override // org.commonmark.renderer.Renderer
    public String render(Node node) {
        StringBuilder sb = new StringBuilder();
        render(node, sb);
        return sb.toString();
    }

    public static class Builder {
        private List<TextContentNodeRendererFactory> nodeRendererFactories = new ArrayList();
        private LineBreakRendering lineBreakRendering = LineBreakRendering.COMPACT;

        public TextContentRenderer build() {
            return new TextContentRenderer(this);
        }

        public Builder lineBreakRendering(LineBreakRendering lineBreakRendering) {
            this.lineBreakRendering = lineBreakRendering;
            return this;
        }

        @Deprecated
        public Builder stripNewlines(boolean z) {
            this.lineBreakRendering = z ? LineBreakRendering.STRIP : LineBreakRendering.COMPACT;
            return this;
        }

        public Builder nodeRendererFactory(TextContentNodeRendererFactory textContentNodeRendererFactory) {
            this.nodeRendererFactories.add(textContentNodeRendererFactory);
            return this;
        }

        public Builder extensions(Iterable<? extends Extension> iterable) {
            for (Extension extension : iterable) {
                if (extension instanceof TextContentRendererExtension) {
                    ((TextContentRendererExtension) extension).extend(this);
                }
            }
            return this;
        }
    }

    private class RendererContext implements TextContentNodeRendererContext {
        private final NodeRendererMap nodeRendererMap;
        private final TextContentWriter textContentWriter;

        private RendererContext(TextContentWriter textContentWriter) {
            this.nodeRendererMap = new NodeRendererMap();
            this.textContentWriter = textContentWriter;
            Iterator it = TextContentRenderer.this.nodeRendererFactories.iterator();
            while (it.hasNext()) {
                this.nodeRendererMap.add(((TextContentNodeRendererFactory) it.next()).create(this));
            }
        }

        @Override // org.commonmark.renderer.text.TextContentNodeRendererContext
        public LineBreakRendering lineBreakRendering() {
            return TextContentRenderer.this.lineBreakRendering;
        }

        @Override // org.commonmark.renderer.text.TextContentNodeRendererContext
        public boolean stripNewlines() {
            return TextContentRenderer.this.lineBreakRendering == LineBreakRendering.STRIP;
        }

        @Override // org.commonmark.renderer.text.TextContentNodeRendererContext
        public TextContentWriter getWriter() {
            return this.textContentWriter;
        }

        @Override // org.commonmark.renderer.text.TextContentNodeRendererContext
        public void render(Node node) {
            this.nodeRendererMap.render(node);
        }
    }
}
