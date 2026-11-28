package org.commonmark.renderer;

import java.util.Set;
import org.commonmark.node.Node;

/* JADX INFO: loaded from: classes5.dex */
public interface NodeRenderer {
    default void afterRoot(Node node) {
    }

    default void beforeRoot(Node node) {
    }

    Set<Class<? extends Node>> getNodeTypes();

    void render(Node node);
}
