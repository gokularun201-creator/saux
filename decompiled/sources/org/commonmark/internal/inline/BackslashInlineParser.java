package org.commonmark.internal.inline;

import java.util.Set;
import java.util.regex.Pattern;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Text;
import org.commonmark.parser.beta.InlineContentParser;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.InlineParserState;
import org.commonmark.parser.beta.ParsedInline;
import org.commonmark.parser.beta.Scanner;

/* JADX INFO: loaded from: classes5.dex */
public class BackslashInlineParser implements InlineContentParser {
    private static final Pattern ESCAPABLE = Pattern.compile("^[!\"#$%&'()*+,./:;<=>?@\\[\\\\\\]^_`{|}~-]");

    @Override // org.commonmark.parser.beta.InlineContentParser
    public ParsedInline tryParse(InlineParserState inlineParserState) {
        Scanner scanner = inlineParserState.scanner();
        scanner.next();
        char cPeek = scanner.peek();
        if (cPeek == '\n') {
            scanner.next();
            return ParsedInline.of(new HardLineBreak(), scanner.position());
        }
        if (ESCAPABLE.matcher(String.valueOf(cPeek)).matches()) {
            scanner.next();
            return ParsedInline.of(new Text(String.valueOf(cPeek)), scanner.position());
        }
        return ParsedInline.of(new Text("\\"), scanner.position());
    }

    public static class Factory implements InlineContentParserFactory {
        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public Set<Character> getTriggerCharacters() {
            return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{'\\'});
        }

        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public InlineContentParser create() {
            return new BackslashInlineParser();
        }
    }
}
