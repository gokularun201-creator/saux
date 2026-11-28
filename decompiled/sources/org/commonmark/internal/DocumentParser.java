package org.commonmark.internal;

import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okio.Utf8;
import org.commonmark.internal.util.LineReader;
import org.commonmark.internal.util.Parsing;
import org.commonmark.node.Block;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.DefinitionMap;
import org.commonmark.node.Document;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.ListBlock;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SourceSpan;
import org.commonmark.node.ThematicBreak;
import org.commonmark.parser.IncludeSourceSpans;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.InlineParserFactory;
import org.commonmark.parser.SourceLine;
import org.commonmark.parser.SourceLines;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.LinkProcessor;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockParser;
import org.commonmark.parser.block.BlockParserFactory;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;
import org.commonmark.parser.delimiter.DelimiterProcessor;
import org.commonmark.text.Characters;

/* JADX INFO: loaded from: classes5.dex */
public class DocumentParser implements ParserState {
    private static final Set<Class<? extends Block>> CORE_FACTORY_TYPES = new LinkedHashSet(DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{BlockQuote.class, Heading.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, ListBlock.class, IndentedCodeBlock.class}));
    private static final Map<Class<? extends Block>, BlockParserFactory> NODES_TO_CORE_FACTORIES;
    private boolean blank;
    private final List<BlockParserFactory> blockParserFactories;
    private boolean columnIsInTab;
    private final List<DelimiterProcessor> delimiterProcessors;
    private final DocumentBlockParser documentBlockParser;
    private final IncludeSourceSpans includeSourceSpans;
    private final List<InlineContentParserFactory> inlineContentParserFactories;
    private final InlineParserFactory inlineParserFactory;
    private SourceLine line;
    private final Set<Character> linkMarkers;
    private final List<LinkProcessor> linkProcessors;
    private final int maxInlineNesting;
    private final int maxOpenBlockParsers;
    private int lineIndex = -1;
    private int index = 0;
    private int column = 0;
    private int nextNonSpace = 0;
    private int nextNonSpaceColumn = 0;
    private int indent = 0;
    private final Definitions definitions = new Definitions();
    private final List<OpenBlockParser> openBlockParsers = new ArrayList();
    private final List<BlockParser> allBlockParsers = new ArrayList();

    static {
        HashMap map = new HashMap();
        map.put(BlockQuote.class, new BlockQuoteParser.Factory());
        map.put(Heading.class, new HeadingParser.Factory());
        map.put(FencedCodeBlock.class, new FencedCodeBlockParser.Factory());
        map.put(HtmlBlock.class, new HtmlBlockParser.Factory());
        map.put(ThematicBreak.class, new ThematicBreakParser.Factory());
        map.put(ListBlock.class, new ListBlockParser.Factory());
        map.put(IndentedCodeBlock.class, new IndentedCodeBlockParser.Factory());
        NODES_TO_CORE_FACTORIES = Collections.unmodifiableMap(map);
    }

    public DocumentParser(List<BlockParserFactory> list, InlineParserFactory inlineParserFactory, List<InlineContentParserFactory> list2, List<DelimiterProcessor> list3, List<LinkProcessor> list4, Set<Character> set, IncludeSourceSpans includeSourceSpans, int i, int i2) {
        this.blockParserFactories = list;
        this.inlineParserFactory = inlineParserFactory;
        this.inlineContentParserFactories = list2;
        this.delimiterProcessors = list3;
        this.linkProcessors = list4;
        this.linkMarkers = set;
        this.includeSourceSpans = includeSourceSpans;
        this.maxOpenBlockParsers = i;
        this.maxInlineNesting = i2;
        DocumentBlockParser documentBlockParser = new DocumentBlockParser();
        this.documentBlockParser = documentBlockParser;
        activateBlockParser(new OpenBlockParser(documentBlockParser, 0));
    }

    public static Set<Class<? extends Block>> getDefaultBlockParserTypes() {
        return CORE_FACTORY_TYPES;
    }

    public static List<BlockParserFactory> calculateBlockParserFactories(List<BlockParserFactory> list, Set<Class<? extends Block>> set) {
        ArrayList arrayList = new ArrayList(list);
        Iterator<Class<? extends Block>> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(NODES_TO_CORE_FACTORIES.get(it.next()));
        }
        return arrayList;
    }

    public static void checkEnabledBlockTypes(Set<Class<? extends Block>> set) {
        for (Class<? extends Block> cls : set) {
            Map<Class<? extends Block>, BlockParserFactory> map = NODES_TO_CORE_FACTORIES;
            if (!map.containsKey(cls)) {
                throw new IllegalArgumentException("Can't enable block type " + String.valueOf(cls) + ", possible options are: " + String.valueOf(map.keySet()));
            }
        }
    }

    public Document parse(String str) {
        int i = 0;
        while (true) {
            int iFindLineBreak = Characters.findLineBreak(str, i);
            if (iFindLineBreak == -1) {
                break;
            }
            parseLine(str.substring(i, iFindLineBreak), i);
            i = iFindLineBreak + 1;
            if (i < str.length() && str.charAt(iFindLineBreak) == '\r' && str.charAt(i) == '\n') {
                i = iFindLineBreak + 2;
            }
        }
        if (!str.isEmpty() && (i == 0 || i < str.length())) {
            parseLine(str.substring(i), i);
        }
        return finalizeAndProcess();
    }

    public Document parse(Reader reader) throws IOException {
        LineReader lineReader = new LineReader(reader);
        int length = 0;
        while (true) {
            String line = lineReader.readLine();
            if (line != null) {
                parseLine(line, length);
                length += line.length();
                String lineTerminator = lineReader.getLineTerminator();
                if (lineTerminator != null) {
                    length += lineTerminator.length();
                }
            } else {
                return finalizeAndProcess();
            }
        }
    }

    @Override // org.commonmark.parser.block.ParserState
    public SourceLine getLine() {
        return this.line;
    }

    @Override // org.commonmark.parser.block.ParserState
    public int getIndex() {
        return this.index;
    }

    @Override // org.commonmark.parser.block.ParserState
    public int getNextNonSpaceIndex() {
        return this.nextNonSpace;
    }

    @Override // org.commonmark.parser.block.ParserState
    public int getColumn() {
        return this.column;
    }

    @Override // org.commonmark.parser.block.ParserState
    public int getIndent() {
        return this.indent;
    }

    @Override // org.commonmark.parser.block.ParserState
    public boolean isBlank() {
        return this.blank;
    }

    @Override // org.commonmark.parser.block.ParserState
    public BlockParser getActiveBlockParser() {
        List<OpenBlockParser> list = this.openBlockParsers;
        return list.get(list.size() - 1).blockParser;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    private void parseLine(String str, int i) {
        List<SourceSpan> listPrepareActiveBlockParserForReplacement;
        setLine(str, i);
        int i2 = 1;
        for (int i3 = 1; i3 < this.openBlockParsers.size(); i3++) {
            OpenBlockParser openBlockParser = this.openBlockParsers.get(i3);
            BlockParser blockParser = openBlockParser.blockParser;
            findNextNonSpace();
            BlockContinue blockContinueTryContinue = blockParser.tryContinue(this);
            if (!(blockContinueTryContinue instanceof BlockContinueImpl)) {
                break;
            }
            BlockContinueImpl blockContinueImpl = (BlockContinueImpl) blockContinueTryContinue;
            openBlockParser.sourceIndex = getIndex();
            if (blockContinueImpl.isFinalize()) {
                addSourceSpans();
                closeBlockParsers(this.openBlockParsers.size() - i3);
                return;
            }
            if (blockContinueImpl.getNewIndex() != -1) {
                setNewIndex(blockContinueImpl.getNewIndex());
            } else if (blockContinueImpl.getNewColumn() != -1) {
                setNewColumn(blockContinueImpl.getNewColumn());
            }
            i2++;
        }
        int size = this.openBlockParsers.size() - i2;
        blockParser = this.openBlockParsers.get(i2 - 1).blockParser;
        int i4 = this.index;
        boolean zIsContainer = (blockParser.getBlock() instanceof Paragraph) || blockParser.isContainer();
        boolean z = false;
        while (zIsContainer) {
            i4 = this.index;
            findNextNonSpace();
            if (isBlank() || (this.indent < Parsing.CODE_BLOCK_INDENT && Characters.isLetter(this.line.getContent(), this.nextNonSpace))) {
                setNewIndex(this.nextNonSpace);
                break;
            }
            BlockStartImpl blockStartImplFindBlockStart = findBlockStart(blockParser);
            if (blockStartImplFindBlockStart == null) {
                setNewIndex(this.nextNonSpace);
                break;
            }
            int index = getIndex();
            if (size > 0) {
                closeBlockParsers(size);
                size = 0;
            }
            if (blockStartImplFindBlockStart.getNewIndex() != -1) {
                setNewIndex(blockStartImplFindBlockStart.getNewIndex());
            } else if (blockStartImplFindBlockStart.getNewColumn() != -1) {
                setNewColumn(blockStartImplFindBlockStart.getNewColumn());
            }
            if (blockStartImplFindBlockStart.getReplaceParagraphLines() >= 1 || blockStartImplFindBlockStart.isReplaceActiveBlockParser()) {
                BlockParser activeBlockParser = getActiveBlockParser();
                if (activeBlockParser instanceof ParagraphParser) {
                    listPrepareActiveBlockParserForReplacement = replaceParagraphLines(blockStartImplFindBlockStart.isReplaceActiveBlockParser() ? Integer.MAX_VALUE : blockStartImplFindBlockStart.getReplaceParagraphLines(), (ParagraphParser) activeBlockParser);
                } else if (blockStartImplFindBlockStart.isReplaceActiveBlockParser()) {
                    listPrepareActiveBlockParserForReplacement = prepareActiveBlockParserForReplacement(activeBlockParser);
                } else {
                    listPrepareActiveBlockParserForReplacement = null;
                }
            } else {
                listPrepareActiveBlockParserForReplacement = null;
            }
            for (BlockParser blockParser2 : blockStartImplFindBlockStart.getBlockParsers()) {
                addChild(new OpenBlockParser(blockParser2, index));
                if (listPrepareActiveBlockParserForReplacement != null) {
                    blockParser2.getBlock().setSourceSpans(listPrepareActiveBlockParserForReplacement);
                }
                zIsContainer = blockParser2.isContainer();
            }
            z = true;
        }
        if (!z && !isBlank() && getActiveBlockParser().canHaveLazyContinuationLines()) {
            List<OpenBlockParser> list = this.openBlockParsers;
            list.get(list.size() - 1).sourceIndex = i4;
            addLine();
            return;
        }
        if (size > 0) {
            closeBlockParsers(size);
        }
        if (!blockParser2.isContainer()) {
            addLine();
        } else if (!isBlank()) {
            addChild(new OpenBlockParser(new ParagraphParser(), i4));
            addLine();
        } else {
            addSourceSpans();
        }
    }

    private void setLine(String str, int i) {
        this.lineIndex++;
        this.index = 0;
        this.column = 0;
        this.columnIsInTab = false;
        String strPrepareLine = prepareLine(str);
        this.line = SourceLine.of(strPrepareLine, this.includeSourceSpans != IncludeSourceSpans.NONE ? SourceSpan.of(this.lineIndex, 0, i, strPrepareLine.length()) : null);
    }

    private void findNextNonSpace() {
        int i = this.index;
        int i2 = this.column;
        this.blank = true;
        int length = this.line.getContent().length();
        while (i < length) {
            char cCharAt = this.line.getContent().charAt(i);
            if (cCharAt == '\t') {
                i++;
                i2 += 4 - (i2 % 4);
            } else if (cCharAt != ' ') {
                this.blank = false;
                break;
            } else {
                i++;
                i2++;
            }
        }
        this.nextNonSpace = i;
        this.nextNonSpaceColumn = i2;
        this.indent = i2 - this.column;
    }

    private void setNewIndex(int i) {
        int i2 = this.nextNonSpace;
        if (i >= i2) {
            this.index = i2;
            this.column = this.nextNonSpaceColumn;
        }
        int length = this.line.getContent().length();
        while (true) {
            int i3 = this.index;
            if (i3 >= i || i3 == length) {
                break;
            } else {
                advance();
            }
        }
        this.columnIsInTab = false;
    }

    private void setNewColumn(int i) {
        int i2;
        int i3 = this.nextNonSpaceColumn;
        if (i >= i3) {
            this.index = this.nextNonSpace;
            this.column = i3;
        }
        int length = this.line.getContent().length();
        while (true) {
            i2 = this.column;
            if (i2 >= i || this.index == length) {
                break;
            } else {
                advance();
            }
        }
        if (i2 > i) {
            this.index--;
            this.column = i;
            this.columnIsInTab = true;
            return;
        }
        this.columnIsInTab = false;
    }

    private void advance() {
        char cCharAt = this.line.getContent().charAt(this.index);
        this.index++;
        if (cCharAt == '\t') {
            int i = this.column;
            this.column = i + Parsing.columnsToNextTabStop(i);
        } else {
            this.column++;
        }
    }

    private void addLine() {
        CharSequence charSequenceSubSequence;
        if (this.columnIsInTab) {
            CharSequence charSequenceSubSequence2 = this.line.getContent().subSequence(this.index + 1, this.line.getContent().length());
            int iColumnsToNextTabStop = Parsing.columnsToNextTabStop(this.column);
            StringBuilder sb = new StringBuilder(charSequenceSubSequence2.length() + iColumnsToNextTabStop);
            for (int i = 0; i < iColumnsToNextTabStop; i++) {
                sb.append(' ');
            }
            sb.append(charSequenceSubSequence2);
            charSequenceSubSequence = sb.toString();
        } else if (this.index == 0) {
            charSequenceSubSequence = this.line.getContent();
        } else {
            charSequenceSubSequence = this.line.getContent().subSequence(this.index, this.line.getContent().length());
        }
        getActiveBlockParser().addLine(SourceLine.of(charSequenceSubSequence, (this.includeSourceSpans != IncludeSourceSpans.BLOCKS_AND_INLINES || this.index >= this.line.getSourceSpan().getLength()) ? null : this.line.getSourceSpan().subSpan(this.index)));
        addSourceSpans();
    }

    private void addSourceSpans() {
        if (this.includeSourceSpans != IncludeSourceSpans.NONE) {
            for (int i = 1; i < this.openBlockParsers.size(); i++) {
                OpenBlockParser openBlockParser = this.openBlockParsers.get(i);
                int iMin = Math.min(openBlockParser.sourceIndex, this.index);
                if (this.line.getContent().length() - iMin != 0) {
                    openBlockParser.blockParser.addSourceSpan(this.line.getSourceSpan().subSpan(iMin));
                }
            }
        }
    }

    private BlockStartImpl findBlockStart(BlockParser blockParser) {
        if (this.openBlockParsers.size() > this.maxOpenBlockParsers) {
            return null;
        }
        MatchedBlockParserImpl matchedBlockParserImpl = new MatchedBlockParserImpl(blockParser);
        Iterator<BlockParserFactory> it = this.blockParserFactories.iterator();
        while (it.hasNext()) {
            BlockStart blockStartTryStart = it.next().tryStart(this, matchedBlockParserImpl);
            if (blockStartTryStart instanceof BlockStartImpl) {
                return (BlockStartImpl) blockStartTryStart;
            }
        }
        return null;
    }

    private void processInlines() {
        InlineParser inlineParserCreate = this.inlineParserFactory.create(new InlineParserContextImpl(this.inlineContentParserFactories, this.delimiterProcessors, this.linkProcessors, this.linkMarkers, this.maxInlineNesting, this.definitions));
        Iterator<BlockParser> it = this.allBlockParsers.iterator();
        while (it.hasNext()) {
            it.next().parseInlines(inlineParserCreate);
        }
    }

    private void addChild(OpenBlockParser openBlockParser) {
        while (!getActiveBlockParser().canContain(openBlockParser.blockParser.getBlock())) {
            closeBlockParsers(1);
        }
        getActiveBlockParser().getBlock().appendChild(openBlockParser.blockParser.getBlock());
        activateBlockParser(openBlockParser);
    }

    private void activateBlockParser(OpenBlockParser openBlockParser) {
        this.openBlockParsers.add(openBlockParser);
    }

    private OpenBlockParser deactivateBlockParser() {
        List<OpenBlockParser> list = this.openBlockParsers;
        return list.remove(list.size() - 1);
    }

    private List<SourceSpan> replaceParagraphLines(int i, ParagraphParser paragraphParser) {
        List<SourceSpan> listRemoveLines = paragraphParser.removeLines(i);
        closeBlockParsers(1);
        return listRemoveLines;
    }

    private List<SourceSpan> prepareActiveBlockParserForReplacement(BlockParser blockParser) {
        deactivateBlockParser();
        blockParser.closeBlock();
        blockParser.getBlock().unlink();
        return blockParser.getBlock().getSourceSpans();
    }

    private Document finalizeAndProcess() {
        closeBlockParsers(this.openBlockParsers.size());
        processInlines();
        return this.documentBlockParser.getBlock();
    }

    private void closeBlockParsers(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            BlockParser blockParser = deactivateBlockParser().blockParser;
            finalize(blockParser);
            this.allBlockParsers.add(blockParser);
        }
    }

    private void finalize(BlockParser blockParser) {
        addDefinitionsFrom(blockParser);
        blockParser.closeBlock();
    }

    private void addDefinitionsFrom(BlockParser blockParser) {
        Iterator<DefinitionMap<?>> it = blockParser.getDefinitions().iterator();
        while (it.hasNext()) {
            this.definitions.addDefinitions(it.next());
        }
    }

    private static String prepareLine(String str) {
        return str.indexOf(0) == -1 ? str : str.replace((char) 0, Utf8.REPLACEMENT_CHARACTER);
    }

    private static class MatchedBlockParserImpl implements MatchedBlockParser {
        private final BlockParser matchedBlockParser;

        public MatchedBlockParserImpl(BlockParser blockParser) {
            this.matchedBlockParser = blockParser;
        }

        @Override // org.commonmark.parser.block.MatchedBlockParser
        public BlockParser getMatchedBlockParser() {
            return this.matchedBlockParser;
        }

        @Override // org.commonmark.parser.block.MatchedBlockParser
        public SourceLines getParagraphLines() {
            BlockParser blockParser = this.matchedBlockParser;
            if (blockParser instanceof ParagraphParser) {
                return ((ParagraphParser) blockParser).getParagraphLines();
            }
            return SourceLines.empty();
        }
    }

    private static class OpenBlockParser {
        private final BlockParser blockParser;
        private int sourceIndex;

        OpenBlockParser(BlockParser blockParser, int i) {
            this.blockParser = blockParser;
            this.sourceIndex = i;
        }
    }
}
