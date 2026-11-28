package org.commonmark.renderer.markdown;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.commonmark.Extension;
import org.commonmark.internal.renderer.NodeRendererMap;
import org.commonmark.node.Node;
import org.commonmark.renderer.NodeRenderer;
import org.commonmark.renderer.Renderer;

/* JADX INFO: loaded from: classes5.dex */
public class MarkdownRenderer implements Renderer {
    private final String lineSeparator;
    private final List<MarkdownNodeRendererFactory> nodeRendererFactories;

    public interface MarkdownRendererExtension extends Extension {
        void extend(Builder builder);
    }

    private MarkdownRenderer(Builder builder) {
        this.lineSeparator = builder.lineSeparator;
        ArrayList arrayList = new ArrayList(builder.nodeRendererFactories.size() + 1);
        this.nodeRendererFactories = arrayList;
        arrayList.addAll(builder.nodeRendererFactories);
        arrayList.add(new MarkdownNodeRendererFactory() { // from class: org.commonmark.renderer.markdown.MarkdownRenderer.1
            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public NodeRenderer create(MarkdownNodeRendererContext markdownNodeRendererContext) {
                return new CoreMarkdownNodeRenderer(markdownNodeRendererContext);
            }

            @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererFactory
            public Set<Character> getSpecialCharacters() {
                return Collections.emptySet();
            }
        });
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // org.commonmark.renderer.Renderer
    public void render(Node node, Appendable appendable) {
        new RendererContext(new MarkdownWriter(appendable, this.lineSeparator)).render(node);
    }

    @Override // org.commonmark.renderer.Renderer
    public String render(Node node) {
        StringBuilder sb = new StringBuilder();
        render(node, sb);
        return sb.toString();
    }

    public static class Builder {
        private String lineSeparator = StringUtils.LF;
        private final List<MarkdownNodeRendererFactory> nodeRendererFactories = new ArrayList();

        public MarkdownRenderer build() {
            return new MarkdownRenderer(this);
        }

        public Builder lineSeparator(String str) {
            this.lineSeparator = str;
            return this;
        }

        public Builder nodeRendererFactory(MarkdownNodeRendererFactory markdownNodeRendererFactory) {
            this.nodeRendererFactories.add(markdownNodeRendererFactory);
            return this;
        }

        public Builder extensions(Iterable<? extends Extension> iterable) {
            for (Extension extension : iterable) {
                if (extension instanceof MarkdownRendererExtension) {
                    ((MarkdownRendererExtension) extension).extend(this);
                }
            }
            return this;
        }
    }

    private class RendererContext implements MarkdownNodeRendererContext {
        private final Set<Character> additionalTextEscapes;
        private final NodeRendererMap nodeRendererMap;
        private final MarkdownWriter writer;

        private RendererContext(MarkdownWriter markdownWriter) {
            this.nodeRendererMap = new NodeRendererMap();
            this.writer = markdownWriter;
            HashSet hashSet = new HashSet();
            Iterator it = MarkdownRenderer.this.nodeRendererFactories.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((MarkdownNodeRendererFactory) it.next()).getSpecialCharacters());
            }
            this.additionalTextEscapes = Collections.unmodifiableSet(hashSet);
            Iterator it2 = MarkdownRenderer.this.nodeRendererFactories.iterator();
            while (it2.hasNext()) {
                this.nodeRendererMap.add(((MarkdownNodeRendererFactory) it2.next()).create(this));
            }
        }

        @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererContext
        public MarkdownWriter getWriter() {
            return this.writer;
        }

        @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererContext
        public void render(Node node) {
            this.nodeRendererMap.render(node);
        }

        @Override // org.commonmark.renderer.markdown.MarkdownNodeRendererContext
        public Set<Character> getSpecialCharacters() {
            return this.additionalTextEscapes;
        }
    }
}
