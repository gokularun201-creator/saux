package org.commonmark.internal.inline;

import java.util.Set;
import kotlin.text.Typography;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.internal.util.Html5Entities;
import org.commonmark.node.Text;
import org.commonmark.parser.beta.InlineContentParser;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.InlineParserState;
import org.commonmark.parser.beta.ParsedInline;
import org.commonmark.parser.beta.Position;
import org.commonmark.parser.beta.Scanner;
import org.commonmark.text.AsciiMatcher;

/* JADX INFO: loaded from: classes5.dex */
public class EntityInlineParser implements InlineContentParser {
    private static final AsciiMatcher entityContinue;
    private static final AsciiMatcher entityStart;
    private static final AsciiMatcher hex = AsciiMatcher.builder().range('0', '9').range('A', 'F').range('a', 'f').build();
    private static final AsciiMatcher dec = AsciiMatcher.builder().range('0', '9').build();

    static {
        AsciiMatcher asciiMatcherBuild = AsciiMatcher.builder().range('A', 'Z').range('a', 'z').build();
        entityStart = asciiMatcherBuild;
        entityContinue = asciiMatcherBuild.newBuilder().range('0', '9').build();
    }

    @Override // org.commonmark.parser.beta.InlineContentParser
    public ParsedInline tryParse(InlineParserState inlineParserState) {
        Scanner scanner = inlineParserState.scanner();
        Position position = scanner.position();
        scanner.next();
        char cPeek = scanner.peek();
        if (cPeek == '#') {
            scanner.next();
            if (scanner.next('x') || scanner.next('X')) {
                int iMatch = scanner.match(hex);
                if (1 <= iMatch && iMatch <= 6 && scanner.next(';')) {
                    return entity(scanner, position);
                }
            } else {
                int iMatch2 = scanner.match(dec);
                if (1 <= iMatch2 && iMatch2 <= 7 && scanner.next(';')) {
                    return entity(scanner, position);
                }
            }
        } else if (entityStart.matches(cPeek)) {
            scanner.match(entityContinue);
            if (scanner.next(';')) {
                return entity(scanner, position);
            }
        }
        return ParsedInline.none();
    }

    private ParsedInline entity(Scanner scanner, Position position) {
        return ParsedInline.of(new Text(Html5Entities.entityToString(scanner.getSource(position, scanner.position()).getContent())), scanner.position());
    }

    public static class Factory implements InlineContentParserFactory {
        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public Set<Character> getTriggerCharacters() {
            return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{Character.valueOf(Typography.amp)});
        }

        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public InlineContentParser create() {
            return new EntityInlineParser();
        }
    }
}
