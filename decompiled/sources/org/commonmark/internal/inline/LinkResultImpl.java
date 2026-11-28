package org.commonmark.internal.inline;

import org.commonmark.node.Node;
import org.commonmark.parser.beta.LinkResult;
import org.commonmark.parser.beta.Position;

/* JADX INFO: loaded from: classes5.dex */
public class LinkResultImpl implements LinkResult {
    private boolean includeMarker = false;
    private final Node node;
    private final Position position;
    private final Type type;

    public enum Type {
        WRAP,
        REPLACE
    }

    @Override // org.commonmark.parser.beta.LinkResult
    public LinkResult includeMarker() {
        this.includeMarker = true;
        return this;
    }

    public LinkResultImpl(Type type, Node node, Position position) {
        this.type = type;
        this.node = node;
        this.position = position;
    }

    public Type getType() {
        return this.type;
    }

    public Node getNode() {
        return this.node;
    }

    public Position getPosition() {
        return this.position;
    }

    public boolean isIncludeMarker() {
        return this.includeMarker;
    }
}
