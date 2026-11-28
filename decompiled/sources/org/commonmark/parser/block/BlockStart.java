package org.commonmark.parser.block;

import org.commonmark.internal.BlockStartImpl;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BlockStart {
    public static BlockStart none() {
        return null;
    }

    public abstract BlockStart atColumn(int i);

    public abstract BlockStart atIndex(int i);

    @Deprecated
    public abstract BlockStart replaceActiveBlockParser();

    public abstract BlockStart replaceParagraphLines(int i);

    protected BlockStart() {
    }

    public static BlockStart of(BlockParser... blockParserArr) {
        return new BlockStartImpl(blockParserArr);
    }
}
