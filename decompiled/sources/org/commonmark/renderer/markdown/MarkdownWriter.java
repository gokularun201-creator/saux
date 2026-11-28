package org.commonmark.renderer.markdown;

import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import org.apache.commons.lang3.StringUtils;
import org.commonmark.text.CharMatcher;

/* JADX INFO: loaded from: classes5.dex */
public class MarkdownWriter {
    private boolean atLineStart;
    private int blockSeparator;
    private final Appendable buffer;
    private char lastChar;
    private final String lineSeparator;
    private final LinkedList<String> prefixes;
    private final LinkedList<CharMatcher> rawEscapes;
    private final LinkedList<Boolean> tight;

    public MarkdownWriter(Appendable appendable) {
        this(appendable, StringUtils.LF);
    }

    public MarkdownWriter(Appendable appendable, String str) {
        this.blockSeparator = 0;
        this.atLineStart = true;
        this.prefixes = new LinkedList<>();
        this.tight = new LinkedList<>();
        this.rawEscapes = new LinkedList<>();
        this.buffer = appendable;
        this.lineSeparator = str;
    }

    public void raw(String str) {
        flushBlockSeparator();
        write(str, null);
    }

    public void raw(char c) {
        flushBlockSeparator();
        write(c);
    }

    public void text(String str, CharMatcher charMatcher) {
        if (str.isEmpty()) {
            return;
        }
        flushBlockSeparator();
        write(str, charMatcher);
        this.lastChar = str.charAt(str.length() - 1);
        this.atLineStart = false;
    }

    public void line() {
        write(this.lineSeparator);
        writePrefixes();
        this.atLineStart = true;
    }

    public void block() {
        this.blockSeparator = isTight() ? 1 : 2;
        this.atLineStart = true;
    }

    public void pushPrefix(String str) {
        this.prefixes.addLast(str);
    }

    public void writePrefix(String str) {
        boolean z = this.atLineStart;
        raw(str);
        this.atLineStart = z;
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

    public void pushRawEscape(CharMatcher charMatcher) {
        this.rawEscapes.add(charMatcher);
    }

    public void popRawEscape() {
        this.rawEscapes.removeLast();
    }

    public char getLastChar() {
        return this.lastChar;
    }

    public boolean isAtLineStart() {
        return this.atLineStart;
    }

    private void write(String str, CharMatcher charMatcher) {
        try {
            if (this.rawEscapes.isEmpty() && charMatcher == null) {
                this.buffer.append(str);
            } else {
                append(str, charMatcher);
            }
            int length = str.length();
            if (length != 0) {
                this.lastChar = str.charAt(length - 1);
            }
            this.atLineStart = false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void write(String str) {
        try {
            this.buffer.append(str);
            this.lastChar = str.charAt(str.length() - 1);
            this.atLineStart = false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void write(char c) {
        try {
            append(c, (CharMatcher) null);
            this.lastChar = c;
            this.atLineStart = false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void writePrefixes() {
        if (this.prefixes.isEmpty()) {
            return;
        }
        Iterator<String> it = this.prefixes.iterator();
        while (it.hasNext()) {
            write(it.next(), null);
        }
    }

    private void flushBlockSeparator() {
        if (this.blockSeparator != 0) {
            write(this.lineSeparator);
            writePrefixes();
            if (this.blockSeparator > 1) {
                write(this.lineSeparator);
                writePrefixes();
            }
            this.blockSeparator = 0;
        }
    }

    private void append(String str, CharMatcher charMatcher) throws IOException {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (needsEscaping(cCharAt, charMatcher)) {
                if (i < i2) {
                    this.buffer.append(str, i, i2);
                }
                appendEscaped(cCharAt);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.buffer.append(str, i, length);
        }
    }

    private void append(char c, CharMatcher charMatcher) throws IOException {
        if (needsEscaping(c, charMatcher)) {
            appendEscaped(c);
        } else {
            this.buffer.append(c);
        }
    }

    private void appendEscaped(char c) throws IOException {
        if (c == '\n') {
            this.buffer.append("&#10;");
        } else {
            this.buffer.append('\\');
            this.buffer.append(c);
        }
    }

    private boolean isTight() {
        return !this.tight.isEmpty() && this.tight.getLast().booleanValue();
    }

    private boolean needsEscaping(char c, CharMatcher charMatcher) {
        return (charMatcher != null && charMatcher.matches(c)) || rawNeedsEscaping(c);
    }

    private boolean rawNeedsEscaping(char c) {
        Iterator<CharMatcher> it = this.rawEscapes.iterator();
        while (it.hasNext()) {
            if (it.next().matches(c)) {
                return true;
            }
        }
        return false;
    }
}
