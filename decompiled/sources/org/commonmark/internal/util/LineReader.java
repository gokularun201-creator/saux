package org.commonmark.internal.util;

import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes5.dex */
public class LineReader implements Closeable {
    static final int CHAR_BUFFER_SIZE = 8192;
    static final int EXPECTED_LINE_LENGTH = 80;
    private Reader reader;
    private int position = 0;
    private int limit = 0;
    private String lineTerminator = null;
    private char[] cbuf = new char[8192];

    public LineReader(Reader reader) {
        this.reader = reader;
    }

    public String readLine() throws IOException {
        boolean z = false;
        StringBuilder sb = null;
        while (true) {
            if (this.position >= this.limit) {
                fill();
            }
            if (z) {
                int i = this.position;
                if (i < this.limit && this.cbuf[i] == '\n') {
                    this.position = i + 1;
                    return line(sb.toString(), "\r\n");
                }
                return line(sb.toString(), StringUtils.CR);
            }
            int i2 = this.position;
            if (i2 >= this.limit) {
                return line(sb != null ? sb.toString() : null, null);
            }
            int i3 = i2;
            while (true) {
                int i4 = this.limit;
                if (i3 >= i4) {
                    break;
                }
                char[] cArr = this.cbuf;
                char c = cArr[i3];
                if (c == '\n') {
                    this.position = i3 + 1;
                    return line(finish(sb, i2, i3), StringUtils.LF);
                }
                if (c == '\r') {
                    int i5 = i3 + 1;
                    if (i5 < i4) {
                        if (cArr[i5] == '\n') {
                            this.position = i3 + 2;
                            return line(finish(sb, i2, i3), "\r\n");
                        }
                        this.position = i5;
                        return line(finish(sb, i2, i3), StringUtils.CR);
                    }
                    this.position = i5;
                    z = true;
                    break;
                }
                i3++;
            }
            if (this.position < i3) {
                this.position = i3;
            }
            if (sb == null) {
                sb = new StringBuilder(80);
            }
            sb.append(this.cbuf, i2, i3 - i2);
        }
    }

    public String getLineTerminator() {
        return this.lineTerminator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.reader;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } finally {
            this.reader = null;
            this.cbuf = null;
        }
    }

    private void fill() throws IOException {
        int i;
        do {
            Reader reader = this.reader;
            char[] cArr = this.cbuf;
            i = reader.read(cArr, 0, cArr.length);
        } while (i == 0);
        if (i > 0) {
            this.limit = i;
            this.position = 0;
        }
    }

    private String line(String str, String str2) {
        this.lineTerminator = str2;
        return str;
    }

    private String finish(StringBuilder sb, int i, int i2) {
        int i3 = i2 - i;
        if (sb == null) {
            return new String(this.cbuf, i, i3);
        }
        return sb.append(this.cbuf, i, i3).toString();
    }
}
