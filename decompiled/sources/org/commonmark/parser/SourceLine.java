package org.commonmark.parser;

import java.util.Objects;
import org.commonmark.node.SourceSpan;

/* JADX INFO: loaded from: classes5.dex */
public class SourceLine {
    private final CharSequence content;
    private final SourceSpan sourceSpan;

    public static SourceLine of(CharSequence charSequence, SourceSpan sourceSpan) {
        return new SourceLine(charSequence, sourceSpan);
    }

    private SourceLine(CharSequence charSequence, SourceSpan sourceSpan) {
        this.content = (CharSequence) Objects.requireNonNull(charSequence, "content must not be null");
        this.sourceSpan = sourceSpan;
    }

    public CharSequence getContent() {
        return this.content;
    }

    public SourceSpan getSourceSpan() {
        return this.sourceSpan;
    }

    public SourceLine substring(int i, int i2) {
        int i3;
        CharSequence charSequenceSubSequence = this.content.subSequence(i, i2);
        SourceSpan sourceSpan = this.sourceSpan;
        return of(charSequenceSubSequence, (sourceSpan == null || (i3 = i2 - i) == 0) ? null : SourceSpan.of(this.sourceSpan.getLineIndex(), sourceSpan.getColumnIndex() + i, this.sourceSpan.getInputIndex() + i, i3));
    }
}
