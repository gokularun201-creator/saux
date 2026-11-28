package org.commonmark.internal.inline;

import androidx.core.net.MailTo;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.text.Typography;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.node.Link;
import org.commonmark.node.Text;
import org.commonmark.parser.SourceLines;
import org.commonmark.parser.beta.InlineContentParser;
import org.commonmark.parser.beta.InlineContentParserFactory;
import org.commonmark.parser.beta.InlineParserState;
import org.commonmark.parser.beta.ParsedInline;
import org.commonmark.parser.beta.Position;
import org.commonmark.parser.beta.Scanner;
import org.commonmark.text.AsciiMatcher;
import org.commonmark.text.CharMatcher;

/* JADX INFO: loaded from: classes5.dex */
public class AutolinkInlineParser implements InlineContentParser {
    private static final CharMatcher ANGLE_BRACKETS = AsciiMatcher.builder().c(Typography.less).c(Typography.greater).build();
    private static final Pattern URI = Pattern.compile("^[a-zA-Z][a-zA-Z0-9.+-]{1,31}:[^<>\u0000- ]*$");
    private static final Pattern EMAIL = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*+$");

    @Override // org.commonmark.parser.beta.InlineContentParser
    public ParsedInline tryParse(InlineParserState inlineParserState) {
        String str;
        Scanner scanner = inlineParserState.scanner();
        scanner.next();
        Position position = scanner.position();
        if (scanner.find(ANGLE_BRACKETS) > 0) {
            if (scanner.peek() != '>') {
                return ParsedInline.none();
            }
            SourceLines source = scanner.getSource(position, scanner.position());
            String content = source.getContent();
            scanner.next();
            if (URI.matcher(content).matches()) {
                str = content;
            } else {
                str = EMAIL.matcher(content).matches() ? MailTo.MAILTO_SCHEME + content : null;
            }
            if (str != null) {
                Link link = new Link(str, null);
                Text text = new Text(content);
                text.setSourceSpans(source.getSourceSpans());
                link.appendChild(text);
                return ParsedInline.of(link, scanner.position());
            }
        }
        return ParsedInline.none();
    }

    public static class Factory implements InlineContentParserFactory {
        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public Set<Character> getTriggerCharacters() {
            return DocumentParser$$ExternalSyntheticBackport0.m11707m(new Object[]{Character.valueOf(Typography.less)});
        }

        @Override // org.commonmark.parser.beta.InlineContentParserFactory
        public InlineContentParser create() {
            return new AutolinkInlineParser();
        }
    }
}
