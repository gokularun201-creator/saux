package com.wangzan101.mika.ui;

import androidx.compose.ui.text.AnnotatedString;
import com.wangzan101.mika.cap.phone.setup.RootControl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.harmony.unpack200.AttributeLayout;

/* JADX INFO: compiled from: MarkdownModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock;", "", "Para", "Heading", AttributeLayout.ATTRIBUTE_CODE, "Quote", "ListBlock", "Table", "Rule", "Lcom/wangzan101/mika/ui/MdBlock$Code;", "Lcom/wangzan101/mika/ui/MdBlock$Heading;", "Lcom/wangzan101/mika/ui/MdBlock$ListBlock;", "Lcom/wangzan101/mika/ui/MdBlock$Para;", "Lcom/wangzan101/mika/ui/MdBlock$Quote;", "Lcom/wangzan101/mika/ui/MdBlock$Rule;", "Lcom/wangzan101/mika/ui/MdBlock$Table;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MdBlock {

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Para;", "Lcom/wangzan101/mika/ui/MdBlock;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;)V", "getText", "()Landroidx/compose/ui/text/AnnotatedString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Para implements MdBlock {
        public static final int $stable = 0;
        private final AnnotatedString text;

        public static /* synthetic */ Para copy$default(Para para, AnnotatedString annotatedString, int i, Object obj) {
            if ((i & 1) != 0) {
                annotatedString = para.text;
            }
            return para.copy(annotatedString);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final AnnotatedString getText() {
            return this.text;
        }

        public final Para copy(AnnotatedString text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Para(text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Para) && Intrinsics.areEqual(this.text, ((Para) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        public String toString() {
            return "Para(text=" + ((Object) this.text) + ")";
        }

        public Para(AnnotatedString text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        public final AnnotatedString getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Heading;", "Lcom/wangzan101/mika/ui/MdBlock;", "level", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "<init>", "(ILandroidx/compose/ui/text/AnnotatedString;)V", "getLevel", "()I", "getText", "()Landroidx/compose/ui/text/AnnotatedString;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Heading implements MdBlock {
        public static final int $stable = 0;
        private final int level;
        private final AnnotatedString text;

        public static /* synthetic */ Heading copy$default(Heading heading, int i, AnnotatedString annotatedString, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = heading.level;
            }
            if ((i2 & 2) != 0) {
                annotatedString = heading.text;
            }
            return heading.copy(i, annotatedString);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getLevel() {
            return this.level;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AnnotatedString getText() {
            return this.text;
        }

        public final Heading copy(int level, AnnotatedString text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Heading(level, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return this.level == heading.level && Intrinsics.areEqual(this.text, heading.text);
        }

        public int hashCode() {
            return (Integer.hashCode(this.level) * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Heading(level=" + this.level + ", text=" + ((Object) this.text) + ")";
        }

        public Heading(int i, AnnotatedString text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.level = i;
            this.text = text;
        }

        public final int getLevel() {
            return this.level;
        }

        public final AnnotatedString getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Code;", "Lcom/wangzan101/mika/ui/MdBlock;", "info", "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getInfo", "()Ljava/lang/String;", "getCode", "language", "getLanguage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Code implements MdBlock {
        public static final int $stable = 0;
        private final String code;
        private final String info;

        public static /* synthetic */ Code copy$default(Code code, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = code.info;
            }
            if ((i & 2) != 0) {
                str2 = code.code;
            }
            return code.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public final Code copy(String info, String code) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(code, "code");
            return new Code(info, code);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Code)) {
                return false;
            }
            Code code = (Code) other;
            return Intrinsics.areEqual(this.info, code.info) && Intrinsics.areEqual(this.code, code.code);
        }

        public int hashCode() {
            return (this.info.hashCode() * 31) + this.code.hashCode();
        }

        public String toString() {
            return "Code(info=" + this.info + ", code=" + this.code + ")";
        }

        public Code(String info, String code) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(code, "code");
            this.info = info;
            this.code = code;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getInfo() {
            return this.info;
        }

        public final String getLanguage() {
            String string = StringsKt.trim((CharSequence) this.info).toString();
            int length = string.length();
            for (int i = 0; i < length; i++) {
                if (CharsKt.isWhitespace(string.charAt(i))) {
                    String strSubstring = string.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return strSubstring;
                }
            }
            return string;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Quote;", "Lcom/wangzan101/mika/ui/MdBlock;", "blocks", "", "<init>", "(Ljava/util/List;)V", "getBlocks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Quote implements MdBlock {
        public static final int $stable = 8;
        private final List<MdBlock> blocks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Quote copy$default(Quote quote, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = quote.blocks;
            }
            return quote.copy(list);
        }

        public final List<MdBlock> component1() {
            return this.blocks;
        }

        public final Quote copy(List<? extends MdBlock> blocks) {
            Intrinsics.checkNotNullParameter(blocks, "blocks");
            return new Quote(blocks);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Quote) && Intrinsics.areEqual(this.blocks, ((Quote) other).blocks);
        }

        public int hashCode() {
            return this.blocks.hashCode();
        }

        public String toString() {
            return "Quote(blocks=" + this.blocks + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Quote(List<? extends MdBlock> blocks) {
            Intrinsics.checkNotNullParameter(blocks, "blocks");
            this.blocks = blocks;
        }

        public final List<MdBlock> getBlocks() {
            return this.blocks;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0007HÆ\u0003J:\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00070\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$ListBlock;", "Lcom/wangzan101/mika/ui/MdBlock;", RootControl.KEY_START, "", "tight", "", "items", "", "<init>", "(Ljava/lang/Integer;ZLjava/util/List;)V", "getStart", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTight", "()Z", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;ZLjava/util/List;)Lcom/wangzan101/mika/ui/MdBlock$ListBlock;", "equals", "other", "", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ListBlock implements MdBlock {
        public static final int $stable = 8;
        private final List<List<MdBlock>> items;
        private final Integer start;
        private final boolean tight;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListBlock copy$default(ListBlock listBlock, Integer num, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                num = listBlock.start;
            }
            if ((i & 2) != 0) {
                z = listBlock.tight;
            }
            if ((i & 4) != 0) {
                list = listBlock.items;
            }
            return listBlock.copy(num, z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTight() {
            return this.tight;
        }

        public final List<List<MdBlock>> component3() {
            return this.items;
        }

        public final ListBlock copy(Integer start, boolean tight, List<? extends List<? extends MdBlock>> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            return new ListBlock(start, tight, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ListBlock)) {
                return false;
            }
            ListBlock listBlock = (ListBlock) other;
            return Intrinsics.areEqual(this.start, listBlock.start) && this.tight == listBlock.tight && Intrinsics.areEqual(this.items, listBlock.items);
        }

        public int hashCode() {
            Integer num = this.start;
            return ((((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.tight)) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "ListBlock(start=" + this.start + ", tight=" + this.tight + ", items=" + this.items + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ListBlock(Integer num, boolean z, List<? extends List<? extends MdBlock>> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.start = num;
            this.tight = z;
            this.items = items;
        }

        public final List<List<MdBlock>> getItems() {
            return this.items;
        }

        public final Integer getStart() {
            return this.start;
        }

        public final boolean getTight() {
            return this.tight;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J/\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Table;", "Lcom/wangzan101/mika/ui/MdBlock;", "header", "", "Landroidx/compose/ui/text/AnnotatedString;", "rows", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getHeader", "()Ljava/util/List;", "getRows", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Table implements MdBlock {
        public static final int $stable = 8;
        private final List<AnnotatedString> header;
        private final List<List<AnnotatedString>> rows;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Table copy$default(Table table, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = table.header;
            }
            if ((i & 2) != 0) {
                list2 = table.rows;
            }
            return table.copy(list, list2);
        }

        public final List<AnnotatedString> component1() {
            return this.header;
        }

        public final List<List<AnnotatedString>> component2() {
            return this.rows;
        }

        public final Table copy(List<AnnotatedString> header, List<? extends List<AnnotatedString>> rows) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new Table(header, rows);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Table)) {
                return false;
            }
            Table table = (Table) other;
            return Intrinsics.areEqual(this.header, table.header) && Intrinsics.areEqual(this.rows, table.rows);
        }

        public int hashCode() {
            return (this.header.hashCode() * 31) + this.rows.hashCode();
        }

        public String toString() {
            return "Table(header=" + this.header + ", rows=" + this.rows + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Table(List<AnnotatedString> header, List<? extends List<AnnotatedString>> rows) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(rows, "rows");
            this.header = header;
            this.rows = rows;
        }

        public final List<AnnotatedString> getHeader() {
            return this.header;
        }

        public final List<List<AnnotatedString>> getRows() {
            return this.rows;
        }
    }

    /* JADX INFO: compiled from: MarkdownModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/ui/MdBlock$Rule;", "Lcom/wangzan101/mika/ui/MdBlock;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rule implements MdBlock {
        public static final int $stable = 0;
        public static final Rule INSTANCE = new Rule();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -214073499;
        }

        public String toString() {
            return "Rule";
        }

        private Rule() {
        }
    }
}
