package org.commonmark.renderer.markdown;

import java.util.Set;
import org.commonmark.renderer.NodeRenderer;

/* JADX INFO: loaded from: classes5.dex */
public interface MarkdownNodeRendererFactory {
    NodeRenderer create(MarkdownNodeRendererContext markdownNodeRendererContext);

    Set<Character> getSpecialCharacters();
}
