package org.commonmark.parser.beta;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface InlineContentParserFactory {
    InlineContentParser create();

    Set<Character> getTriggerCharacters();
}
