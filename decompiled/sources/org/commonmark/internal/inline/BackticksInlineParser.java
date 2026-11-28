package org.commonmark.internal.inline;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.node.Code;
import org.commonmark.node.Text;
import org.commonmark.parser.beta.InlineContentParser;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.InlineParserState;
import org.commonmark.parser.beta.ParsedInline;
import org.commonmark.parser.beta.Position;
import org.commonmark.parser.beta.Scanner;
import org.commonmark.text.Characters;

/* JADX INFO: loaded from: classes5.dex */
public class BackticksInlineParser implements InlineContentParser {
    private final Map<Integer, Position> backtickPositions = new HashMap();
    private boolean scannedToEnd = false;

    @Override // org.commonmark.parser.beta.InlineContentParser
    public ParsedInline tryParse(InlineParserState inlineParserState) {
        Position position;
        Scanner scanner = inlineParserState.scanner();
        Position position2 = scanner.position();
        int iMatchMultiple = scanner.matchMultiple('`');
        Position position3 = scanner.position();
        if (this.scannedToEnd && ((position = this.backtickPositions.get(Integer.valueOf(iMatchMultiple))) == null || position.compareTo(position2) <= 0)) {
            return ParsedInline.of(new Text(scanner.getSource(position2, position3).getContent()), position3);
        }
        while (scanner.find('`') > 0) {
            Position position4 = scanner.position();
            int iMatchMultiple2 = scanner.matchMultiple('`');
            if (!this.scannedToEnd) {
                this.backtickPositions.put(Integer.valueOf(iMatchMultiple2), position4);
            }
            if (iMatchMultiple2 == iMatchMultiple) {
                Code code = new Code();
                String strReplace = scanner.getSource(position3, position4).getContent().replace('\n', ' ');
                if (strReplace.length() >= 3 && strReplace.charAt(0) == ' ' && strReplace.charAt(strReplace.length() - 1) == ' ' && Characters.hasNonSpace(strReplace)) {
                    strReplace = strReplace.substring(1, strReplace.length() - 1);
                }
                code.setLiteral(strReplace);
                return ParsedInline.of(code, scanner.position());
            }
        }
        this.scannedToEnd = true;
        return ParsedInline.of(new Text(scanner.getSource(position2, position3).getContent()), position3);
    }

    public static class Factory implements InlineContentParserFactory {
        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public Set<Character> getTriggerCharacters() {
            return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{'`'});
        }

        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public InlineContentParser create() {
            return new BackticksInlineParser();
        }
    }
}
