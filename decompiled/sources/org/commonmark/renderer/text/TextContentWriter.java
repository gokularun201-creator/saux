package org.commonmark.renderer.text;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class TextContentWriter {
    private String blockSeparator;
    private final Appendable buffer;
    private char lastChar;
    private final LineBreakRendering lineBreakRendering;
    private final LinkedList<String> prefixes;
    private final LinkedList<Boolean> tight;

    public TextContentWriter(Appendable appendable) {
        this(appendable, LineBreakRendering.COMPACT);
    }

    public TextContentWriter(Appendable appendable, LineBreakRendering lineBreakRendering) {
        this.prefixes = new LinkedList<>();
        this.tight = new LinkedList<>();
        this.blockSeparator = null;
        this.buffer = appendable;
        this.lineBreakRendering = lineBreakRendering;
    }

    public void whitespace() {
        char c = this.lastChar;
        if (c == 0 || c == ' ') {
            return;
        }
        write(' ');
    }

    public void colon() {
        char c = this.lastChar;
        if (c == 0 || c == ':') {
            return;
        }
        write(AbstractJsonLexerKt.COLON);
    }

    public void line() {
        append('\n');
        writePrefixes();
    }

    public void block() {
        String str;
        if (this.lineBreakRendering == LineBreakRendering.STRIP) {
            str = StringUtils.SPACE;
        } else if (this.lineBreakRendering == LineBreakRendering.COMPACT || isTight()) {
            str = StringUtils.LF;
        } else {
            str = "\n\n";
        }
        this.blockSeparator = str;
    }

    public void resetBlock() {
        this.blockSeparator = null;
    }

    public void writeStripped(String str) {
        write(str.replaceAll("[\\r\\n\\s]+", StringUtils.SPACE));
    }

    public void write(String str) {
        flushBlockSeparator();
        append(str);
    }

    public void write(char c) {
        flushBlockSeparator();
        append(c);
    }

    public void pushPrefix(String str) {
        this.prefixes.addLast(str);
    }

    public void writePrefix(String str) {
        write(str);
    }

    public void popPrefix() {
        this.prefixes.removeLast();
    }

    public void pushTight(boolean z) {
        this.tight.addLast(Boolean.valueOf(z));
    }

    public void popTight() {
        this.tight.removeLast();
    }

    private boolean isTight() {
        return !this.tight.isEmpty() && this.tight.getLast().booleanValue();
    }

    private void writePrefixes() {
        Iterator<String> it = this.prefixes.iterator();
        while (it.hasNext()) {
            append(it.next());
        }
    }

    private void flushBlockSeparator() {
        String str = this.blockSeparator;
        if (str != null) {
            if (str.equals(StringUtils.LF) || this.blockSeparator.equals("\n\n")) {
                for (int i = 0; i < this.blockSeparator.length(); i++) {
                    append(this.blockSeparator.charAt(i));
                    writePrefixes();
                }
            } else {
                append(this.blockSeparator);
            }
            this.blockSeparator = null;
        }
    }

    private void append(String str) {
        try {
            this.buffer.append(str);
            int length = str.length();
            if (length != 0) {
                this.lastChar = str.charAt(length - 1);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void append(char c) {
        try {
            this.buffer.append(c);
            this.lastChar = c;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
