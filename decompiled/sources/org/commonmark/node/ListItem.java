package org.commonmark.node;

/* JADX INFO: loaded from: classes5.dex */
public class ListItem extends Block {
    private Integer contentIndent;
    private Integer markerIndent;

    @Override // org.commonmark.node.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public Integer getMarkerIndent() {
        return this.markerIndent;
    }

    public void setMarkerIndent(Integer num) {
        this.markerIndent = num;
    }

    public Integer getContentIndent() {
        return this.contentIndent;
    }

    public void setContentIndent(Integer num) {
        this.contentIndent = num;
    }

    @Override // org.commonmark.node.Node
    @Deprecated
    public void appendChild(Node node) {
        super.appendChild(node);
    }

    public void appendChild(Block block) {
        super.appendChild((Node) block);
    }
}
