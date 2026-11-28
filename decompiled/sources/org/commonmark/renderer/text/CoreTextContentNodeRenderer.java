package org.commonmark.renderer.text;

import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.commonmark.internal.DocumentParser$$ExternalSyntheticBackport0;
import org.commonmark.node.AbstractVisitor;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Document;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.HardLineBreak;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.IndentedCodeBlock;
import org.commonmark.node.Link;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;
import org.commonmark.renderer.NodeRenderer;

/* JADX INFO: loaded from: classes5.dex */
public class CoreTextContentNodeRenderer extends AbstractVisitor implements NodeRenderer {
    protected final TextContentNodeRendererContext context;
    private ListHolder listHolder;
    private final TextContentWriter textContent;

    public CoreTextContentNodeRenderer(TextContentNodeRendererContext textContentNodeRendererContext) {
        this.context = textContentNodeRendererContext;
        this.textContent = textContentNodeRendererContext.getWriter();
    }

    @Override // org.commonmark.renderer.NodeRenderer
    public Set<Class<? extends Node>> getNodeTypes() {
        return DocumentParser$$ExternalSyntheticBackport0.m11707m((Object[]) new Class[]{Document.class, Heading.class, Paragraph.class, BlockQuote.class, BulletList.class, FencedCodeBlock.class, HtmlBlock.class, ThematicBreak.class, IndentedCodeBlock.class, Link.class, ListItem.class, OrderedList.class, Image.class, Emphasis.class, StrongEmphasis.class, Text.class, Code.class, HtmlInline.class, SoftLineBreak.class, HardLineBreak.class});
    }

    @Override // org.commonmark.renderer.NodeRenderer
    public void render(Node node) {
        node.accept(this);
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Document document) {
        visitChildren(document);
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(BlockQuote blockQuote) {
        this.textContent.write((char) 171);
        visitChildren(blockQuote);
        this.textContent.resetBlock();
        this.textContent.write((char) 187);
        this.textContent.block();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(BulletList bulletList) {
        this.textContent.pushTight(bulletList.isTight());
        this.listHolder = new BulletListHolder(this.listHolder, bulletList);
        visitChildren(bulletList);
        this.textContent.popTight();
        this.textContent.block();
        this.listHolder = this.listHolder.getParent();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Code code) {
        this.textContent.write('\"');
        this.textContent.write(code.getLiteral());
        this.textContent.write('\"');
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(FencedCodeBlock fencedCodeBlock) {
        String strStripTrailingNewline = stripTrailingNewline(fencedCodeBlock.getLiteral());
        if (stripNewlines()) {
            this.textContent.writeStripped(strStripTrailingNewline);
        } else {
            this.textContent.write(strStripTrailingNewline);
        }
        this.textContent.block();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(HardLineBreak hardLineBreak) {
        if (stripNewlines()) {
            this.textContent.whitespace();
        } else {
            this.textContent.line();
        }
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Heading heading) {
        visitChildren(heading);
        if (stripNewlines()) {
            this.textContent.write(": ");
        } else {
            this.textContent.block();
        }
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(ThematicBreak thematicBreak) {
        if (!stripNewlines()) {
            this.textContent.write("***");
        }
        this.textContent.block();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(HtmlInline htmlInline) {
        writeText(htmlInline.getLiteral());
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(HtmlBlock htmlBlock) {
        writeText(htmlBlock.getLiteral());
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Image image) {
        writeLink(image, image.getTitle(), image.getDestination());
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(IndentedCodeBlock indentedCodeBlock) {
        String strStripTrailingNewline = stripTrailingNewline(indentedCodeBlock.getLiteral());
        if (stripNewlines()) {
            this.textContent.writeStripped(strStripTrailingNewline);
        } else {
            this.textContent.write(strStripTrailingNewline);
        }
        this.textContent.block();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Link link) {
        writeLink(link, link.getTitle(), link.getDestination());
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(ListItem listItem) {
        ListHolder listHolder = this.listHolder;
        if (listHolder != null && (listHolder instanceof OrderedListHolder)) {
            OrderedListHolder orderedListHolder = (OrderedListHolder) listHolder;
            String str = orderedListHolder.getCounter() + orderedListHolder.getDelimiter();
            this.textContent.write(str);
            this.textContent.write(StringUtils.SPACE);
            this.textContent.pushPrefix(repeat(StringUtils.SPACE, str.length() + StringUtils.SPACE.length()));
            visitChildren(listItem);
            this.textContent.block();
            this.textContent.popPrefix();
            orderedListHolder.increaseCounter();
            return;
        }
        if (listHolder == null || !(listHolder instanceof BulletListHolder)) {
            return;
        }
        BulletListHolder bulletListHolder = (BulletListHolder) listHolder;
        if (!stripNewlines()) {
            String marker = bulletListHolder.getMarker();
            this.textContent.write(marker);
            this.textContent.write(StringUtils.SPACE);
            this.textContent.pushPrefix(repeat(StringUtils.SPACE, marker.length() + StringUtils.SPACE.length()));
        }
        visitChildren(listItem);
        this.textContent.block();
        if (stripNewlines()) {
            return;
        }
        this.textContent.popPrefix();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(OrderedList orderedList) {
        this.textContent.pushTight(orderedList.isTight());
        this.listHolder = new OrderedListHolder(this.listHolder, orderedList);
        visitChildren(orderedList);
        this.textContent.popTight();
        this.textContent.block();
        this.listHolder = this.listHolder.getParent();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Paragraph paragraph) {
        visitChildren(paragraph);
        this.textContent.block();
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(SoftLineBreak softLineBreak) {
        if (stripNewlines()) {
            this.textContent.whitespace();
        } else {
            this.textContent.line();
        }
    }

    @Override // org.commonmark.node.AbstractVisitor, org.commonmark.node.Visitor
    public void visit(Text text) {
        writeText(text.getLiteral());
    }

    @Override // org.commonmark.node.AbstractVisitor
    protected void visitChildren(Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node next = firstChild.getNext();
            this.context.render(firstChild);
            firstChild = next;
        }
    }

    private void writeText(String str) {
        if (stripNewlines()) {
            this.textContent.writeStripped(str);
        } else {
            this.textContent.write(str);
        }
    }

    private void writeLink(Node node, String str, String str2) {
        boolean z = node.getFirstChild() != null;
        boolean z2 = (str == null || str.equals(str2)) ? false : true;
        boolean z3 = (str2 == null || str2.isEmpty()) ? false : true;
        if (z) {
            this.textContent.write('\"');
            visitChildren(node);
            this.textContent.write('\"');
            if (z2 || z3) {
                this.textContent.whitespace();
                this.textContent.write('(');
            }
        }
        if (z2) {
            this.textContent.write(str);
            if (z3) {
                this.textContent.colon();
                this.textContent.whitespace();
            }
        }
        if (z3) {
            this.textContent.write(str2);
        }
        if (z) {
            if (z2 || z3) {
                this.textContent.write(')');
            }
        }
    }

    private boolean stripNewlines() {
        return this.context.lineBreakRendering() == LineBreakRendering.STRIP;
    }

    private static String stripTrailingNewline(String str) {
        return str.endsWith(StringUtils.LF) ? str.substring(0, str.length() - 1) : str;
    }

    private static String repeat(String str, int i) {
        StringBuilder sb = new StringBuilder(str.length() * i);
        for (int i2 = 0; i2 < i; i2++) {
            sb.append(str);
        }
        return sb.toString();
    }

    private static class BulletListHolder extends ListHolder {
        private final String marker;

        public BulletListHolder(ListHolder listHolder, BulletList bulletList) {
            super(listHolder);
            this.marker = bulletList.getMarker();
        }

        public String getMarker() {
            return this.marker;
        }
    }

    private static abstract class ListHolder {
        private final ListHolder parent;

        ListHolder(ListHolder listHolder) {
            this.parent = listHolder;
        }

        public ListHolder getParent() {
            return this.parent;
        }
    }

    private static class OrderedListHolder extends ListHolder {
        private int counter;
        private final String delimiter;

        public OrderedListHolder(ListHolder listHolder, OrderedList orderedList) {
            super(listHolder);
            this.delimiter = orderedList.getMarkerDelimiter() != null ? orderedList.getMarkerDelimiter() : ".";
            this.counter = orderedList.getMarkerStartNumber() != null ? orderedList.getMarkerStartNumber().intValue() : 1;
        }

        public String getDelimiter() {
            return this.delimiter;
        }

        public int getCounter() {
            return this.counter;
        }

        public void increaseCounter() {
            this.counter++;
        }
    }
}
