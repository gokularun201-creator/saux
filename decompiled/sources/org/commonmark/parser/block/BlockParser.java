package org.commonmark.parser.block;

import java.util.List;
import org.commonmark.node.Block;
import org.commonmark.node.DefinitionMap;
import org.commonmark.node.SourceSpan;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.SourceLine;

/* JADX INFO: loaded from: classes5.dex */
public interface BlockParser {
    void addLine(SourceLine sourceLine);

    void addSourceSpan(SourceSpan sourceSpan);

    boolean canContain(Block block);

    boolean canHaveLazyContinuationLines();

    void closeBlock();

    Block getBlock();

    List<DefinitionMap<?>> getDefinitions();

    boolean isContainer();

    void parseInlines(InlineParser inlineParser);

    BlockContinue tryContinue(ParserState parserState);
}
