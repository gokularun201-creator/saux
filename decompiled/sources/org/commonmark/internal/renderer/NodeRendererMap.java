package org.commonmark.internal.renderer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import org.commonmark.node.Node;
import org.commonmark.renderer.NodeRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class NodeRendererMap {
    private final List<NodeRenderer> nodeRenderers = new ArrayList();
    private final Map<Class<? extends Node>, NodeRenderer> renderers = new HashMap(32);

    public void add(NodeRenderer nodeRenderer) {
        this.nodeRenderers.add(nodeRenderer);
        Iterator<Class<? extends Node>> it = nodeRenderer.getNodeTypes().iterator();
        while (it.hasNext()) {
            this.renderers.putIfAbsent(it.next(), nodeRenderer);
        }
    }

    public void render(Node node) {
        NodeRenderer nodeRenderer = this.renderers.get(node.getClass());
        if (nodeRenderer != null) {
            nodeRenderer.render(node);
        }
    }

    public void beforeRoot(final Node node) {
        this.nodeRenderers.forEach(new Consumer() { // from class: org.commonmark.internal.renderer.NodeRendererMap$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((NodeRenderer) obj).beforeRoot(node);
            }
        });
    }

    public void afterRoot(final Node node) {
        this.nodeRenderers.forEach(new Consumer() { // from class: org.commonmark.internal.renderer.NodeRendererMap$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((NodeRenderer) obj).afterRoot(node);
            }
        });
    }
}
