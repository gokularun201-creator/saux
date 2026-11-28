package org.commonmark.parser.beta;

import java.util.Objects;
import org.commonmark.internal.inline.ParsedInlineImpl;
import org.commonmark.node.Node;

/* JADX INFO: loaded from: classes5.dex */
public interface ParsedInline {
    static ParsedInline none() {
        return null;
    }

    static ParsedInline of(Node node, Position position) {
        Objects.requireNonNull(node, "node must not be null");
        Objects.requireNonNull(position, "position must not be null");
        return new ParsedInlineImpl(node, position);
    }
}
