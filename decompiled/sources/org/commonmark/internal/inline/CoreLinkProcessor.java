package org.commonmark.internal.inline;

import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.LinkReferenceDefinition;
import org.commonmark.parser.InlineParserContext;
import org.commonmark.parser.beta.LinkInfo;
import org.commonmark.parser.beta.LinkProcessor;
import org.commonmark.parser.beta.LinkResult;
import org.commonmark.parser.beta.Scanner;

/* JADX INFO: loaded from: classes5.dex */
public class CoreLinkProcessor implements LinkProcessor {
    @Override // org.commonmark.parser.beta.LinkProcessor
    public LinkResult process(LinkInfo linkInfo, Scanner scanner, InlineParserContext inlineParserContext) {
        if (linkInfo.destination() != null) {
            return process(linkInfo, scanner, linkInfo.destination(), linkInfo.title());
        }
        String strLabel = linkInfo.label();
        if (strLabel == null || strLabel.isEmpty()) {
            strLabel = linkInfo.text();
        }
        LinkReferenceDefinition linkReferenceDefinition = (LinkReferenceDefinition) inlineParserContext.getDefinition(LinkReferenceDefinition.class, strLabel);
        if (linkReferenceDefinition != null) {
            return process(linkInfo, scanner, linkReferenceDefinition.getDestination(), linkReferenceDefinition.getTitle());
        }
        return LinkResult.none();
    }

    private static LinkResult process(LinkInfo linkInfo, Scanner scanner, String str, String str2) {
        if (linkInfo.marker() != null && linkInfo.marker().getLiteral().equals("!")) {
            return LinkResult.wrapTextIn(new Image(str, str2), scanner.position()).includeMarker();
        }
        return LinkResult.wrapTextIn(new Link(str, str2), scanner.position());
    }
}
