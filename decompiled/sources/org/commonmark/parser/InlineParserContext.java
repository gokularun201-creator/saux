package org.commonmark.parser;

import java.util.List;
import java.util.Set;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.LinkProcessor;
import org.commonmark.parser.delimiter.DelimiterProcessor;

/* JADX INFO: loaded from: classes5.dex */
public interface InlineParserContext {
    List<DelimiterProcessor> getCustomDelimiterProcessors();

    List<InlineContentParserFactory> getCustomInlineContentParserFactories();

    Set<Character> getCustomLinkMarkers();

    List<LinkProcessor> getCustomLinkProcessors();

    <D> D getDefinition(Class<D> cls, String str);

    @Deprecated
    LinkReferenceDefinition getLinkReferenceDefinition(String str);

    int getMaxInlineNesting();
}
