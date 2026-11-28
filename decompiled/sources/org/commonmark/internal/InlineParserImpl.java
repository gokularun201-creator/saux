package org.commonmark.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Deque;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.commonmark.internal.inline.AsteriskDelimiterProcessor;
import org.commonmark.internal.inline.AutolinkInlineParser;
import org.commonmark.internal.inline.BackslashInlineParser;
import org.commonmark.internal.inline.BackticksInlineParser;
import org.commonmark.internal.inline.CoreLinkProcessor;
import org.commonmark.internal.inline.EntityInlineParser;
import org.commonmark.internal.inline.HtmlInlineParser;
import org.commonmark.internal.inline.LinkResultImpl;
import org.commonmark.internal.inline.ParsedInlineImpl;
import org.commonmark.internal.inline.UnderscoreDelimiterProcessor;
import org.commonmark.internal.util.Escaping;
import org.commonmark.internal.util.LinkScanner;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Node;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.SourceSpans;
import org.commonmark.node.Text;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.InlineParserContext;
import org.commonmark.parser.SourceLines;
import org.commonmark.parser.beta.InlineContentParser;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.InlineParserState;
import org.commonmark.parser.beta.LinkInfo;
import org.commonmark.parser.beta.LinkProcessor;
import org.commonmark.parser.beta.LinkResult;
import org.commonmark.parser.beta.ParsedInline;
import org.commonmark.parser.beta.Position;
import org.commonmark.parser.beta.Scanner;
import org.commonmark.parser.delimiter.DelimiterProcessor;
import org.commonmark.text.Characters;

/* JADX INFO: loaded from: classes5.dex */
public class InlineParserImpl implements InlineParser, InlineParserState {
    private final InlineParserContext context;
    private final Map<Character, DelimiterProcessor> delimiterProcessors;
    private boolean includeSourceSpans;
    private final List<InlineContentParserFactory> inlineContentParserFactories;
    private Map<Character, List<InlineContentParser>> inlineParsers;
    private Bracket lastBracket;
    private Delimiter lastDelimiter;
    private final boolean limitInlineNesting;
    private final BitSet linkMarkers;
    private final List<LinkProcessor> linkProcessors;
    private final int maxInlineNesting;
    private final Map<Node, Integer> nestingDepths = new IdentityHashMap();
    private Scanner scanner;
    private final BitSet specialCharacters;
    private int trailingSpaces;

    public InlineParserImpl(InlineParserContext inlineParserContext) {
        this.context = inlineParserContext;
        List<InlineContentParserFactory> listCalculateInlineContentParserFactories = calculateInlineContentParserFactories(inlineParserContext.getCustomInlineContentParserFactories());
        this.inlineContentParserFactories = listCalculateInlineContentParserFactories;
        Map<Character, DelimiterProcessor> mapCalculateDelimiterProcessors = calculateDelimiterProcessors(inlineParserContext.getCustomDelimiterProcessors());
        this.delimiterProcessors = mapCalculateDelimiterProcessors;
        this.linkProcessors = calculateLinkProcessors(inlineParserContext.getCustomLinkProcessors());
        BitSet bitSetCalculateLinkMarkers = calculateLinkMarkers(inlineParserContext.getCustomLinkMarkers());
        this.linkMarkers = bitSetCalculateLinkMarkers;
        int maxInlineNesting = inlineParserContext.getMaxInlineNesting();
        this.maxInlineNesting = maxInlineNesting;
        this.limitInlineNesting = maxInlineNesting != Integer.MAX_VALUE;
        this.specialCharacters = calculateSpecialCharacters(bitSetCalculateLinkMarkers, mapCalculateDelimiterProcessors.keySet(), listCalculateInlineContentParserFactories);
    }

    private List<InlineContentParserFactory> calculateInlineContentParserFactories(List<InlineContentParserFactory> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(new BackslashInlineParser.Factory());
        arrayList.add(new BackticksInlineParser.Factory());
        arrayList.add(new EntityInlineParser.Factory());
        arrayList.add(new AutolinkInlineParser.Factory());
        arrayList.add(new HtmlInlineParser.Factory());
        return arrayList;
    }

    private List<LinkProcessor> calculateLinkProcessors(List<LinkProcessor> list) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(new CoreLinkProcessor());
        return arrayList;
    }

    private static Map<Character, DelimiterProcessor> calculateDelimiterProcessors(List<DelimiterProcessor> list) {
        HashMap map = new HashMap();
        addDelimiterProcessors(DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{new AsteriskDelimiterProcessor(), new UnderscoreDelimiterProcessor()}), map);
        addDelimiterProcessors(list, map);
        return map;
    }

    private static void addDelimiterProcessors(Iterable<DelimiterProcessor> iterable, Map<Character, DelimiterProcessor> map) {
        StaggeredDelimiterProcessor staggeredDelimiterProcessor;
        for (DelimiterProcessor delimiterProcessor : iterable) {
            char openingCharacter = delimiterProcessor.getOpeningCharacter();
            char closingCharacter = delimiterProcessor.getClosingCharacter();
            if (openingCharacter == closingCharacter) {
                DelimiterProcessor delimiterProcessor2 = map.get(Character.valueOf(openingCharacter));
                if (delimiterProcessor2 != null && delimiterProcessor2.getOpeningCharacter() == delimiterProcessor2.getClosingCharacter()) {
                    if (delimiterProcessor2 instanceof StaggeredDelimiterProcessor) {
                        staggeredDelimiterProcessor = (StaggeredDelimiterProcessor) delimiterProcessor2;
                    } else {
                        StaggeredDelimiterProcessor staggeredDelimiterProcessor2 = new StaggeredDelimiterProcessor(openingCharacter);
                        staggeredDelimiterProcessor2.add(delimiterProcessor2);
                        staggeredDelimiterProcessor = staggeredDelimiterProcessor2;
                    }
                    staggeredDelimiterProcessor.add(delimiterProcessor);
                    map.put(Character.valueOf(openingCharacter), staggeredDelimiterProcessor);
                } else {
                    addDelimiterProcessorForChar(openingCharacter, delimiterProcessor, map);
                }
            } else {
                addDelimiterProcessorForChar(openingCharacter, delimiterProcessor, map);
                addDelimiterProcessorForChar(closingCharacter, delimiterProcessor, map);
            }
        }
    }

    private static void addDelimiterProcessorForChar(char c, DelimiterProcessor delimiterProcessor, Map<Character, DelimiterProcessor> map) {
        if (map.put(Character.valueOf(c), delimiterProcessor) != null) {
            throw new IllegalArgumentException("Delimiter processor conflict with delimiter char '" + c + "'");
        }
    }

    private static BitSet calculateLinkMarkers(Set<Character> set) {
        BitSet bitSet = new BitSet();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet.set(it.next().charValue());
        }
        bitSet.set(33);
        return bitSet;
    }

    private static BitSet calculateSpecialCharacters(BitSet bitSet, Set<Character> set, List<InlineContentParserFactory> list) {
        BitSet bitSet2 = (BitSet) bitSet.clone();
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            bitSet2.set(it.next().charValue());
        }
        Iterator<InlineContentParserFactory> it2 = list.iterator();
        while (it2.hasNext()) {
            Iterator<Character> it3 = it2.next().getTriggerCharacters().iterator();
            while (it3.hasNext()) {
                bitSet2.set(it3.next().charValue());
            }
        }
        bitSet2.set(91);
        bitSet2.set(93);
        bitSet2.set(33);
        bitSet2.set(10);
        return bitSet2;
    }

    private Map<Character, List<InlineContentParser>> createInlineContentParsers() {
        HashMap map = new HashMap();
        for (InlineContentParserFactory inlineContentParserFactory : this.inlineContentParserFactories) {
            InlineContentParser inlineContentParserCreate = inlineContentParserFactory.create();
            Iterator<Character> it = inlineContentParserFactory.getTriggerCharacters().iterator();
            while (it.hasNext()) {
                ((List) map.computeIfAbsent(it.next(), new Function() { // from class: org.commonmark.internal.InlineParserImpl$$ExternalSyntheticLambda2
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return InlineParserImpl.lambda$createInlineContentParsers$0((Character) obj);
                    }
                })).add(inlineContentParserCreate);
            }
        }
        return map;
    }

    static /* synthetic */ List lambda$createInlineContentParsers$0(Character ch) {
        return new ArrayList();
    }

    @Override // org.commonmark.parser.beta.InlineParserState
    public Scanner scanner() {
        return this.scanner;
    }

    @Override // org.commonmark.parser.InlineParser
    public void parse(SourceLines sourceLines, Node node) {
        reset(sourceLines);
        while (true) {
            List<? extends Node> inline = parseInline();
            if (inline != null) {
                Iterator<? extends Node> it = inline.iterator();
                while (it.hasNext()) {
                    node.appendChild(it.next());
                }
            } else {
                processDelimiters(null);
                mergeChildTextNodes(node);
                return;
            }
        }
    }

    void reset(SourceLines sourceLines) {
        this.scanner = Scanner.of(sourceLines);
        this.includeSourceSpans = !sourceLines.getSourceSpans().isEmpty();
        this.trailingSpaces = 0;
        this.lastDelimiter = null;
        this.lastBracket = null;
        this.nestingDepths.clear();
        this.inlineParsers = createInlineContentParsers();
    }

    private Text text(SourceLines sourceLines) {
        Text text = new Text(sourceLines.getContent());
        text.setSourceSpans(sourceLines.getSourceSpans());
        return text;
    }

    private List<? extends Node> parseInline() {
        List<? extends Node> delimiters;
        char cPeek = this.scanner.peek();
        if (cPeek == 0) {
            return null;
        }
        if (cPeek == '\n') {
            return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{parseLineBreak()});
        }
        if (cPeek == '[') {
            return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{parseOpenBracket()});
        }
        if (cPeek == ']') {
            return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{parseCloseBracket()});
        }
        if (this.linkMarkers.get(cPeek)) {
            Position position = this.scanner.position();
            List<? extends Node> linkMarker = parseLinkMarker();
            if (linkMarker != null) {
                return linkMarker;
            }
            this.scanner.setPosition(position);
        }
        if (!this.specialCharacters.get(cPeek)) {
            return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{parseText()});
        }
        List<InlineContentParser> list = this.inlineParsers.get(Character.valueOf(cPeek));
        if (list != null) {
            Position position2 = this.scanner.position();
            Iterator<InlineContentParser> it = list.iterator();
            while (it.hasNext()) {
                ParsedInline parsedInlineTryParse = it.next().tryParse(this);
                if (parsedInlineTryParse instanceof ParsedInlineImpl) {
                    ParsedInlineImpl parsedInlineImpl = (ParsedInlineImpl) parsedInlineTryParse;
                    Node node = parsedInlineImpl.getNode();
                    this.scanner.setPosition(parsedInlineImpl.getPosition());
                    if (this.includeSourceSpans && node.getSourceSpans().isEmpty()) {
                        Scanner scanner = this.scanner;
                        node.setSourceSpans(scanner.getSource(position2, scanner.position()).getSourceSpans());
                    }
                    return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{node});
                }
                this.scanner.setPosition(position2);
            }
        }
        DelimiterProcessor delimiterProcessor = this.delimiterProcessors.get(Character.valueOf(cPeek));
        return (delimiterProcessor == null || (delimiters = parseDelimiters(delimiterProcessor, cPeek)) == null) ? DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{parseText()}) : delimiters;
    }

    private List<? extends Node> parseDelimiters(DelimiterProcessor delimiterProcessor, char c) {
        DelimiterData delimiterDataScanDelimiters = scanDelimiters(delimiterProcessor, c);
        if (delimiterDataScanDelimiters == null) {
            return null;
        }
        List<Text> list = delimiterDataScanDelimiters.characters;
        Delimiter delimiter = new Delimiter(list, c, delimiterDataScanDelimiters.canOpen, delimiterDataScanDelimiters.canClose, this.lastDelimiter);
        this.lastDelimiter = delimiter;
        if (delimiter.previous != null) {
            this.lastDelimiter.previous.next = this.lastDelimiter;
        }
        return list;
    }

    private Node parseOpenBracket() {
        Position position = this.scanner.position();
        this.scanner.next();
        Position position2 = this.scanner.position();
        Text text = text(this.scanner.getSource(position, position2));
        addBracket(Bracket.link(text, position, position2, this.lastBracket, this.lastDelimiter));
        return text;
    }

    private List<? extends Node> parseLinkMarker() {
        Position position = this.scanner.position();
        this.scanner.next();
        Position position2 = this.scanner.position();
        if (!this.scanner.next(AbstractJsonLexerKt.BEGIN_LIST)) {
            return null;
        }
        Position position3 = this.scanner.position();
        Text text = text(this.scanner.getSource(position, position2));
        Text text2 = text(this.scanner.getSource(position2, position3));
        addBracket(Bracket.withMarker(text, position, text2, position2, position3, this.lastBracket, this.lastDelimiter));
        return DocumentParser$$ExternalSyntheticBackport0.m(new Object[]{text, text2});
    }

    private Node parseCloseBracket() {
        Position position = this.scanner.position();
        this.scanner.next();
        Position position2 = this.scanner.position();
        Bracket bracket = this.lastBracket;
        if (bracket == null) {
            return text(this.scanner.getSource(position, position2));
        }
        if (!bracket.allowed) {
            removeLastBracket();
            return text(this.scanner.getSource(position, position2));
        }
        Node linkOrImage = parseLinkOrImage(bracket, position);
        if (linkOrImage != null) {
            return linkOrImage;
        }
        this.scanner.setPosition(position2);
        removeLastBracket();
        return text(this.scanner.getSource(position, position2));
    }

    private Node parseLinkOrImage(Bracket bracket, Position position) {
        LinkInfo linkInfo = parseLinkInfo(bracket, position);
        if (linkInfo == null) {
            return null;
        }
        Position position2 = this.scanner.position();
        Iterator<LinkProcessor> it = this.linkProcessors.iterator();
        while (it.hasNext()) {
            LinkResult linkResultProcess = it.next().process(linkInfo, this.scanner, this.context);
            if (!(linkResultProcess instanceof LinkResultImpl)) {
                this.scanner.setPosition(position2);
            } else {
                LinkResultImpl linkResultImpl = (LinkResultImpl) linkResultProcess;
                Node node = linkResultImpl.getNode();
                Position position3 = linkResultImpl.getPosition();
                boolean zIsIncludeMarker = linkResultImpl.isIncludeMarker();
                int i = AnonymousClass1.$SwitchMap$org$commonmark$internal$inline$LinkResultImpl$Type[linkResultImpl.getType().ordinal()];
                if (i == 1) {
                    this.scanner.setPosition(position3);
                    return wrapBracket(bracket, node, zIsIncludeMarker);
                }
                if (i == 2) {
                    this.scanner.setPosition(position3);
                    return replaceBracket(bracket, node, zIsIncludeMarker);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: org.commonmark.internal.InlineParserImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$commonmark$internal$inline$LinkResultImpl$Type;

        static {
            int[] iArr = new int[LinkResultImpl.Type.values().length];
            $SwitchMap$org$commonmark$internal$inline$LinkResultImpl$Type = iArr;
            try {
                iArr[LinkResultImpl.Type.WRAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$commonmark$internal$inline$LinkResultImpl$Type[LinkResultImpl.Type.REPLACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private LinkInfo parseLinkInfo(Bracket bracket, Position position) {
        Position position2 = this.scanner.position();
        DestinationTitle inlineDestinationTitle = parseInlineDestinationTitle(this.scanner);
        if (inlineDestinationTitle != null) {
            return new LinkInfoImpl(bracket.markerNode, bracket.bracketNode, this.scanner.getSource(bracket.contentPosition, position).getContent(), null, inlineDestinationTitle.destination, inlineDestinationTitle.title, position2);
        }
        this.scanner.setPosition(position2);
        String linkLabel = parseLinkLabel(this.scanner);
        if (linkLabel == null) {
            this.scanner.setPosition(position2);
        }
        boolean z = linkLabel == null || linkLabel.isEmpty();
        if (bracket.bracketAfter && z && bracket.markerNode == null) {
            return null;
        }
        return new LinkInfoImpl(bracket.markerNode, bracket.bracketNode, this.scanner.getSource(bracket.contentPosition, position).getContent(), linkLabel, null, null, position2);
    }

    private Node wrapBracket(Bracket bracket, Node node, boolean z) {
        Position position;
        if (this.limitInlineNesting && bracket.contentNestingDepth >= this.maxInlineNesting) {
            return null;
        }
        Node next = bracket.bracketNode.getNext();
        while (next != null) {
            Node next2 = next.getNext();
            node.appendChild(next);
            next = next2;
        }
        if (this.includeSourceSpans) {
            if (z && bracket.markerPosition != null) {
                position = bracket.markerPosition;
            } else {
                position = bracket.bracketPosition;
            }
            Scanner scanner = this.scanner;
            node.setSourceSpans(scanner.getSource(position, scanner.position()).getSourceSpans());
        }
        processDelimiters(bracket.previousDelimiter);
        mergeChildTextNodes(node);
        if (z && bracket.markerNode != null) {
            bracket.markerNode.unlink();
        }
        bracket.bracketNode.unlink();
        removeLastBracket();
        recordNestingDepth(node, bracket.contentNestingDepth + 1);
        if (bracket.markerNode == null) {
            disallowPreviousLinks();
        }
        return node;
    }

    private Node replaceBracket(Bracket bracket, Node node, boolean z) {
        Position position;
        while (true) {
            Delimiter delimiter = this.lastDelimiter;
            if (delimiter == null || delimiter == bracket.previousDelimiter) {
                break;
            }
            removeDelimiterKeepNode(this.lastDelimiter);
        }
        if (this.includeSourceSpans) {
            if (z && bracket.markerPosition != null) {
                position = bracket.markerPosition;
            } else {
                position = bracket.bracketPosition;
            }
            Scanner scanner = this.scanner;
            node.setSourceSpans(scanner.getSource(position, scanner.position()).getSourceSpans());
        }
        removeLastBracket();
        Node node2 = (!z || bracket.markerNode == null) ? bracket.bracketNode : bracket.markerNode;
        while (node2 != null) {
            Node next = node2.getNext();
            node2.unlink();
            node2 = next;
        }
        recordNestingDepth(node, nestingDepthOfSiblings(node.getFirstChild(), null) + 1);
        if (bracket.markerNode == null || !z) {
            disallowPreviousLinks();
        }
        return node;
    }

    private void addBracket(Bracket bracket) {
        Bracket bracket2 = this.lastBracket;
        if (bracket2 != null) {
            bracket2.bracketAfter = true;
        }
        this.lastBracket = bracket;
    }

    private void removeLastBracket() {
        Bracket bracket = this.lastBracket;
        Bracket bracket2 = bracket.previous;
        this.lastBracket = bracket2;
        if (bracket2 == null || bracket.contentNestingDepth <= this.lastBracket.contentNestingDepth) {
            return;
        }
        this.lastBracket.contentNestingDepth = bracket.contentNestingDepth;
    }

    private void disallowPreviousLinks() {
        for (Bracket bracket = this.lastBracket; bracket != null; bracket = bracket.previous) {
            if (bracket.markerNode == null) {
                bracket.allowed = false;
            }
        }
    }

    private static DestinationTitle parseInlineDestinationTitle(Scanner scanner) {
        String linkTitle;
        if (!scanner.next('(')) {
            return null;
        }
        scanner.whitespace();
        String linkDestination = parseLinkDestination(scanner);
        if (linkDestination == null) {
            return null;
        }
        if (scanner.whitespace() >= 1) {
            linkTitle = parseLinkTitle(scanner);
            scanner.whitespace();
        } else {
            linkTitle = null;
        }
        if (scanner.next(')')) {
            return new DestinationTitle(linkDestination, linkTitle);
        }
        return null;
    }

    private static String parseLinkDestination(Scanner scanner) {
        String content;
        char cPeek = scanner.peek();
        Position position = scanner.position();
        if (!LinkScanner.scanLinkDestination(scanner)) {
            return null;
        }
        if (cPeek == '<') {
            String content2 = scanner.getSource(position, scanner.position()).getContent();
            content = content2.substring(1, content2.length() - 1);
        } else {
            content = scanner.getSource(position, scanner.position()).getContent();
        }
        return Escaping.unescapeString(content);
    }

    private static String parseLinkTitle(Scanner scanner) {
        Position position = scanner.position();
        if (!LinkScanner.scanLinkTitle(scanner)) {
            return null;
        }
        String content = scanner.getSource(position, scanner.position()).getContent();
        return Escaping.unescapeString(content.substring(1, content.length() - 1));
    }

    static String parseLinkLabel(Scanner scanner) {
        if (!scanner.next(AbstractJsonLexerKt.BEGIN_LIST)) {
            return null;
        }
        Position position = scanner.position();
        if (!LinkScanner.scanLinkLabelContent(scanner)) {
            return null;
        }
        Position position2 = scanner.position();
        if (!scanner.next(AbstractJsonLexerKt.END_LIST)) {
            return null;
        }
        String content = scanner.getSource(position, position2).getContent();
        if (content.length() > 999) {
            return null;
        }
        return content;
    }

    private Node parseLineBreak() {
        this.scanner.next();
        boolean z = this.trailingSpaces >= 2;
        this.trailingSpaces = 0;
        if (z) {
            return new HardLineBreak();
        }
        return new SoftLineBreak();
    }

    private Node parseText() {
        char cPeek;
        Position position = this.scanner.position();
        this.scanner.next();
        while (true) {
            cPeek = this.scanner.peek();
            if (cPeek == 0 || this.specialCharacters.get(cPeek)) {
                break;
            }
            this.scanner.next();
        }
        Scanner scanner = this.scanner;
        SourceLines source = scanner.getSource(position, scanner.position());
        String content = source.getContent();
        if (cPeek == '\n') {
            int iSkipBackwards = Characters.skipBackwards(' ', content, content.length() - 1, 0) + 1;
            this.trailingSpaces = content.length() - iSkipBackwards;
            content = content.substring(0, iSkipBackwards);
        } else if (cPeek == 0) {
            content = content.substring(0, Characters.skipSpaceTabBackwards(content, content.length() - 1, 0) + 1);
        }
        Text text = new Text(content);
        text.setSourceSpans(source.getSourceSpans());
        return text;
    }

    private DelimiterData scanDelimiters(DelimiterProcessor delimiterProcessor, char c) {
        boolean z;
        int iPeekPreviousCodePoint = this.scanner.peekPreviousCodePoint();
        Position position = this.scanner.position();
        if (this.scanner.matchMultiple(c) < delimiterProcessor.getMinLength()) {
            this.scanner.setPosition(position);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        this.scanner.setPosition(position);
        while (this.scanner.next(c)) {
            Scanner scanner = this.scanner;
            arrayList.add(text(scanner.getSource(position, scanner.position())));
            position = this.scanner.position();
        }
        int iPeekCodePoint = this.scanner.peekCodePoint();
        boolean z2 = false;
        boolean z3 = iPeekPreviousCodePoint == 0 || Characters.isPunctuationCodePoint(iPeekPreviousCodePoint);
        boolean z4 = iPeekPreviousCodePoint == 0 || Characters.isWhitespaceCodePoint(iPeekPreviousCodePoint);
        boolean z5 = iPeekCodePoint == 0 || Characters.isPunctuationCodePoint(iPeekCodePoint);
        boolean z6 = iPeekCodePoint == 0 || Characters.isWhitespaceCodePoint(iPeekCodePoint);
        boolean z7 = !z6 && (!z5 || z4 || z3);
        boolean z8 = !z4 && (!z3 || z6 || z5);
        if (c == '_') {
            z = z7 && (!z8 || z3);
            if (z8 && (!z7 || z5)) {
                z2 = true;
            }
        } else {
            boolean z9 = z7 && c == delimiterProcessor.getOpeningCharacter();
            if (z8 && c == delimiterProcessor.getClosingCharacter()) {
                z2 = true;
            }
            z = z9;
        }
        return new DelimiterData(arrayList, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void processDelimiters(Delimiter delimiter) {
        int i;
        Object[] objArr;
        HashMap map = new HashMap();
        Delimiter delimiter2 = this.lastDelimiter;
        while (delimiter2 != null && delimiter2.previous != delimiter) {
            delimiter2 = delimiter2.previous;
        }
        while (delimiter2 != null) {
            DelimiterProcessor delimiterProcessor = this.delimiterProcessors.get(Character.valueOf(delimiter2.delimiterChar));
            if (!delimiter2.canClose() || delimiterProcessor == null) {
                delimiter2 = delimiter2.next;
            } else {
                Node next = null;
                DelimiterSearchKey delimiterSearchKey = new DelimiterSearchKey(delimiter2.delimiterChar, (delimiter2.originalLength() % 3) + (delimiter2.canOpen() ? 3 : 0));
                Delimiter delimiter3 = (Delimiter) map.get(delimiterSearchKey);
                char openingCharacter = delimiterProcessor.getOpeningCharacter();
                Delimiter delimiter4 = delimiter2.previous;
                Text closer = delimiter2.getCloser();
                int iMax = 0;
                int iProcess = 0;
                while (true) {
                    if (delimiter4 != null && delimiter4 != delimiter && delimiter4 != delimiter3) {
                        if (this.limitInlineNesting) {
                            iMax = Math.max(iMax, nestingDepthOfSiblings(delimiter4.getOpener().getNext(), closer));
                            closer = delimiter4.getOpener();
                            if (iMax >= this.maxInlineNesting) {
                            }
                        }
                        if (delimiter4.canOpen() && delimiter4.delimiterChar == openingCharacter && (iProcess = delimiterProcessor.process(delimiter4, delimiter2)) > 0) {
                            i = iMax + 1;
                            next = delimiter4.getOpener().getNext();
                            objArr = true;
                            break;
                        }
                        delimiter4 = delimiter4.previous;
                    }
                    objArr = false;
                    i = 0;
                    break;
                }
                if (objArr == false) {
                    map.put(delimiterSearchKey, delimiter2.previous);
                    if (!delimiter2.canOpen()) {
                        removeDelimiterKeepNode(delimiter2);
                    }
                    delimiter2 = delimiter2.next;
                } else {
                    for (int i2 = 0; i2 < iProcess; i2++) {
                        delimiter4.characters.remove(delimiter4.characters.size() - 1).unlink();
                    }
                    for (int i3 = 0; i3 < iProcess; i3++) {
                        delimiter2.characters.remove(0).unlink();
                    }
                    removeDelimitersBetween(delimiter4, delimiter2);
                    if (next != null) {
                        recordNestingDepth(next, i);
                    }
                    if (delimiter4.length() == 0) {
                        removeDelimiterAndNodes(delimiter4);
                    }
                    if (delimiter2.length() == 0) {
                        Delimiter delimiter5 = delimiter2.next;
                        removeDelimiterAndNodes(delimiter2);
                        delimiter2 = delimiter5;
                    }
                }
            }
        }
        while (true) {
            Delimiter delimiter6 = this.lastDelimiter;
            if (delimiter6 == null || delimiter6 == delimiter) {
                return;
            } else {
                removeDelimiterKeepNode(delimiter6);
            }
        }
    }

    private void recordNestingDepth(Node node, int i) {
        if (this.limitInlineNesting) {
            this.nestingDepths.put(node, Integer.valueOf(i));
            Bracket bracket = this.lastBracket;
            if (bracket == null || i <= bracket.contentNestingDepth) {
                return;
            }
            this.lastBracket.contentNestingDepth = i;
        }
    }

    private int nestingDepthOfSiblings(Node node, Node node2) {
        int iIntValue = 0;
        while (node != null && node != node2) {
            Integer num = this.nestingDepths.get(node);
            if (num != null && num.intValue() > iIntValue) {
                iIntValue = num.intValue();
            }
            node = node.getNext();
        }
        return iIntValue;
    }

    private void removeDelimitersBetween(Delimiter delimiter, Delimiter delimiter2) {
        Delimiter delimiter3 = delimiter2.previous;
        while (delimiter3 != null && delimiter3 != delimiter) {
            Delimiter delimiter4 = delimiter3.previous;
            removeDelimiterKeepNode(delimiter3);
            delimiter3 = delimiter4;
        }
    }

    private void removeDelimiterAndNodes(Delimiter delimiter) {
        removeDelimiter(delimiter);
    }

    private void removeDelimiterKeepNode(Delimiter delimiter) {
        removeDelimiter(delimiter);
    }

    private void removeDelimiter(Delimiter delimiter) {
        if (delimiter.previous != null) {
            delimiter.previous.next = delimiter.next;
        }
        if (delimiter.next == null) {
            this.lastDelimiter = delimiter.previous;
        } else {
            delimiter.next.previous = delimiter.previous;
        }
    }

    private void mergeChildTextNodes(Node node) {
        if (node.getFirstChild() == null) {
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.addLast(node);
        while (!arrayDeque.isEmpty()) {
            mergeTextNodesInclusive(arrayDeque.removeLast(), arrayDeque);
        }
    }

    private void mergeTextNodesInclusive(Node node, Deque<Node> deque) {
        Node lastChild = node.getLastChild();
        Text text = null;
        Text text2 = null;
        int length = 0;
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            if (firstChild instanceof Text) {
                text2 = (Text) firstChild;
                if (text == null) {
                    text = text2;
                }
                length += text2.getLiteral().length();
            } else {
                mergeIfNeeded(text, text2, length);
                if (firstChild.getFirstChild() != null) {
                    deque.addLast(firstChild);
                }
                text = null;
                text2 = null;
                length = 0;
            }
            if (firstChild == lastChild) {
                break;
            }
        }
        mergeIfNeeded(text, text2, length);
    }

    private void mergeIfNeeded(Text text, Text text2, int i) {
        SourceSpans sourceSpans;
        if (text == null || text2 == null || text == text2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(text.getLiteral());
        if (this.includeSourceSpans) {
            sourceSpans = new SourceSpans();
            sourceSpans.addAll(text.getSourceSpans());
        } else {
            sourceSpans = null;
        }
        Node next = text.getNext();
        Node next2 = text2.getNext();
        while (next != next2) {
            sb.append(((Text) next).getLiteral());
            if (sourceSpans != null) {
                sourceSpans.addAll(next.getSourceSpans());
            }
            Node next3 = next.getNext();
            next.unlink();
            next = next3;
        }
        text.setLiteral(sb.toString());
        if (sourceSpans != null) {
            text.setSourceSpans(sourceSpans.getSourceSpans());
        }
    }

    private static class DelimiterSearchKey {
        private int caseNumber;
        private char delimiterChar;

        private DelimiterSearchKey(char c, int i) {
            this.delimiterChar = c;
            this.caseNumber = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof DelimiterSearchKey)) {
                return false;
            }
            DelimiterSearchKey delimiterSearchKey = (DelimiterSearchKey) obj;
            return this.delimiterChar == delimiterSearchKey.delimiterChar && this.caseNumber == delimiterSearchKey.caseNumber;
        }

        public int hashCode() {
            return Objects.hash(Character.valueOf(this.delimiterChar), Integer.valueOf(this.caseNumber));
        }
    }

    private static class DelimiterData {
        final boolean canClose;
        final boolean canOpen;
        final List<Text> characters;

        DelimiterData(List<Text> list, boolean z, boolean z2) {
            this.characters = list;
            this.canOpen = z;
            this.canClose = z2;
        }
    }

    private static class DestinationTitle {
        final String destination;
        final String title;

        public DestinationTitle(String str, String str2) {
            this.destination = str;
            this.title = str2;
        }
    }

    private static class LinkInfoImpl implements LinkInfo {
        private final Position afterTextBracket;
        private final String destination;
        private final String label;
        private final Text marker;
        private final Text openingBracket;
        private final String text;
        private final String title;

        private LinkInfoImpl(Text text, Text text2, String str, String str2, String str3, String str4, Position position) {
            this.marker = text;
            this.openingBracket = text2;
            this.text = str;
            this.label = str2;
            this.destination = str3;
            this.title = str4;
            this.afterTextBracket = position;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public Text marker() {
            return this.marker;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public Text openingBracket() {
            return this.openingBracket;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public String text() {
            return this.text;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public String label() {
            return this.label;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public String destination() {
            return this.destination;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public String title() {
            return this.title;
        }

        @Override // org.commonmark.parser.beta.LinkInfo
        public Position afterTextBracket() {
            return this.afterTextBracket;
        }
    }
}
