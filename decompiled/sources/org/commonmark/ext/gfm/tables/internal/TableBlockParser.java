package org.commonmark.ext.gfm.tables.internal;

import java.util.ArrayList;
import java.util.List;
import org.commonmark.ext.gfm.tables.TableBlock;
import org.commonmark.ext.gfm.tables.TableBody;
import org.commonmark.ext.gfm.tables.TableCell;
import org.commonmark.ext.gfm.tables.TableHead;
import org.commonmark.ext.gfm.tables.TableRow;
import org.commonmark.node.Block;
import org.commonmark.node.SourceSpan;
import org.commonmark.parser.InlineParser;
import org.commonmark.parser.SourceLine;
import org.commonmark.parser.SourceLines;
import org.commonmark.parser.block.AbstractBlockParser;
import org.commonmark.parser.block.AbstractBlockParserFactory;
import org.commonmark.parser.block.BlockContinue;
import org.commonmark.parser.block.BlockStart;
import org.commonmark.parser.block.MatchedBlockParser;
import org.commonmark.parser.block.ParserState;
import org.commonmark.text.Characters;

/* JADX INFO: loaded from: classes5.dex */
public class TableBlockParser extends AbstractBlockParser {
    private final TableBlock block;
    private boolean canHaveLazyContinuationLines;
    private int cells;
    private final List<TableCellInfo> columns;
    private final Integer maxCells;
    private final List<SourceLine> rowLines;

    private TableBlockParser(List<TableCellInfo> list, SourceLine sourceLine, Integer num) {
        this.block = new TableBlock();
        ArrayList arrayList = new ArrayList();
        this.rowLines = arrayList;
        this.cells = 0;
        this.canHaveLazyContinuationLines = true;
        this.columns = list;
        arrayList.add(sourceLine);
        this.maxCells = num;
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public boolean canHaveLazyContinuationLines() {
        return this.canHaveLazyContinuationLines;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public Block getBlock() {
        return this.block;
    }

    @Override // org.commonmark.parser.block.BlockParser
    public BlockContinue tryContinue(ParserState parserState) {
        CharSequence content = parserState.getLine().getContent();
        int iFind = Characters.find('|', content, parserState.getNextNonSpaceIndex());
        if (iFind != -1) {
            if (iFind == parserState.getNextNonSpaceIndex() && Characters.skipSpaceTab(content, iFind + 1, content.length()) == content.length()) {
                this.canHaveLazyContinuationLines = false;
                return BlockContinue.none();
            }
            return BlockContinue.atIndex(parserState.getIndex());
        }
        return BlockContinue.none();
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void addLine(SourceLine sourceLine) {
        this.rowLines.add(sourceLine);
    }

    @Override // org.commonmark.parser.block.AbstractBlockParser, org.commonmark.parser.block.BlockParser
    public void parseInlines(InlineParser inlineParser) {
        List<SourceSpan> sourceSpans = this.block.getSourceSpans();
        SourceSpan sourceSpan = !sourceSpans.isEmpty() ? sourceSpans.get(0) : null;
        TableHead tableHead = new TableHead();
        if (sourceSpan != null) {
            tableHead.addSourceSpan(sourceSpan);
        }
        this.block.appendChild(tableHead);
        TableRow tableRow = new TableRow();
        tableRow.setSourceSpans(tableHead.getSourceSpans());
        tableHead.appendChild(tableRow);
        List<SourceLine> listSplit = split(this.rowLines.get(0));
        int size = listSplit.size();
        for (int i = 0; i < size; i++) {
            TableCell cell = parseCell(listSplit.get(i), i, inlineParser);
            cell.setHeader(true);
            tableRow.appendChild(cell);
        }
        int i2 = 2;
        TableBody tableBody = null;
        while (i2 < this.rowLines.size()) {
            SourceLine sourceLine = this.rowLines.get(i2);
            SourceSpan sourceSpan2 = i2 < sourceSpans.size() ? sourceSpans.get(i2) : null;
            List<SourceLine> listSplit2 = split(sourceLine);
            TableRow tableRow2 = new TableRow();
            if (sourceSpan2 != null) {
                tableRow2.addSourceSpan(sourceSpan2);
            }
            int i3 = 0;
            while (i3 < size) {
                tableRow2.appendChild(parseCell(i3 < listSplit2.size() ? listSplit2.get(i3) : SourceLine.of("", null), i3, inlineParser));
                i3++;
            }
            if (tableBody == null) {
                tableBody = new TableBody();
                this.block.appendChild(tableBody);
            }
            tableBody.appendChild(tableRow2);
            tableBody.addSourceSpan(sourceSpan2);
            i2++;
        }
    }

    private TableCell parseCell(SourceLine sourceLine, int i, InlineParser inlineParser) {
        Integer num = this.maxCells;
        if (num != null) {
            if (this.cells >= num.intValue()) {
                throw new IllegalArgumentException("Aborting parsing because maximum number of cells reached (maxCells = " + this.maxCells + ")");
            }
            this.cells++;
        }
        TableCell tableCell = new TableCell();
        SourceSpan sourceSpan = sourceLine.getSourceSpan();
        if (sourceSpan != null) {
            tableCell.addSourceSpan(sourceSpan);
        }
        if (i < this.columns.size()) {
            TableCellInfo tableCellInfo = this.columns.get(i);
            tableCell.setAlignment(tableCellInfo.getAlignment());
            tableCell.setWidth(tableCellInfo.getWidth());
        }
        CharSequence content = sourceLine.getContent();
        int iSkipSpaceTab = Characters.skipSpaceTab(content, 0, content.length());
        inlineParser.parse(SourceLines.of(sourceLine.substring(iSkipSpaceTab, Characters.skipSpaceTabBackwards(content, content.length() - 1, iSkipSpaceTab) + 1)), tableCell);
        return tableCell;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<SourceLine> split(SourceLine sourceLine) {
        CharSequence content = sourceLine.getContent();
        int iSkipSpaceTab = Characters.skipSpaceTab(content, 0, content.length());
        int length = content.length();
        if (content.charAt(iSkipSpaceTab) == '|') {
            iSkipSpaceTab++;
            length = Characters.skipSpaceTabBackwards(content, content.length() - 1, iSkipSpaceTab) + 1;
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = iSkipSpaceTab;
        while (iSkipSpaceTab < length) {
            char cCharAt = content.charAt(iSkipSpaceTab);
            if (cCharAt == '\\') {
                int i2 = iSkipSpaceTab + 1;
                if (i2 < length && content.charAt(i2) == '|') {
                    sb.append('|');
                    iSkipSpaceTab = i2;
                } else {
                    sb.append('\\');
                }
            } else if (cCharAt == '|') {
                arrayList.add(SourceLine.of(sb.toString(), sourceLine.substring(i, iSkipSpaceTab).getSourceSpan()));
                sb.setLength(0);
                i = iSkipSpaceTab + 1;
            } else {
                sb.append(cCharAt);
            }
            iSkipSpaceTab++;
        }
        if (sb.length() > 0) {
            arrayList.add(SourceLine.of(sb.toString(), sourceLine.substring(i, sourceLine.getContent().length()).getSourceSpan()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static List<TableCellInfo> parseSeparator(CharSequence charSequence) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (i2 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i2);
            if (cCharAt == '\t' || cCharAt == ' ') {
                i2++;
            } else {
                boolean z2 = true;
                if (cCharAt == '-' || cCharAt == ':') {
                    if (i3 == 0 && !arrayList.isEmpty()) {
                        return null;
                    }
                    if (cCharAt == ':') {
                        i2++;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    boolean z3 = i;
                    boolean z4 = false;
                    while (i2 < charSequence.length() && charSequence.charAt(i2) == '-') {
                        i2++;
                        i++;
                        z4 = true;
                    }
                    if (!z4) {
                        return null;
                    }
                    if (i2 >= charSequence.length() || charSequence.charAt(i2) != ':') {
                        z2 = false;
                    } else {
                        i2++;
                        i++;
                    }
                    arrayList.add(new TableCellInfo(getAlignment(z3, z2), i));
                    i3 = 0;
                } else {
                    if (cCharAt != '|') {
                        return null;
                    }
                    i2++;
                    i3++;
                    if (i3 > 1) {
                        return null;
                    }
                    z = true;
                }
            }
        }
        if (z) {
            return arrayList;
        }
        return null;
    }

    private static TableCell.Alignment getAlignment(boolean z, boolean z2) {
        if (z && z2) {
            return TableCell.Alignment.CENTER;
        }
        if (z) {
            return TableCell.Alignment.LEFT;
        }
        if (z2) {
            return TableCell.Alignment.RIGHT;
        }
        return null;
    }

    public static class Factory extends AbstractBlockParserFactory {
        private final Integer maxCells;

        public Factory(Integer num) {
            this.maxCells = num;
        }

        @Override // org.commonmark.parser.block.BlockParserFactory
        public BlockStart tryStart(ParserState parserState, MatchedBlockParser matchedBlockParser) {
            List<SourceLine> lines = matchedBlockParser.getParagraphLines().getLines();
            if (lines.isEmpty()) {
                return BlockStart.none();
            }
            if (Characters.find('|', lines.get(lines.size() - 1).getContent(), 0) != -1) {
                SourceLine line = parserState.getLine();
                List separator = TableBlockParser.parseSeparator(line.substring(parserState.getIndex(), line.getContent().length()).getContent());
                if (separator != null && !separator.isEmpty()) {
                    SourceLine sourceLine = lines.get(lines.size() - 1);
                    if (separator.size() >= TableBlockParser.split(sourceLine).size()) {
                        return BlockStart.of(new TableBlockParser(separator, sourceLine, this.maxCells)).atIndex(parserState.getIndex()).replaceParagraphLines(1);
                    }
                }
            }
            return BlockStart.none();
        }
    }

    private static class TableCellInfo {
        private final TableCell.Alignment alignment;
        private final int width;

        public TableCell.Alignment getAlignment() {
            return this.alignment;
        }

        public int getWidth() {
            return this.width;
        }

        public TableCellInfo(TableCell.Alignment alignment, int i) {
            this.alignment = alignment;
            this.width = i;
        }
    }
}
