package org.commonmark.internal.util;

/* JADX INFO: loaded from: classes5.dex */
public class Parsing {
    public static int CODE_BLOCK_INDENT = 4;

    public static int columnsToNextTabStop(int i) {
        return 4 - (i % 4);
    }
}
