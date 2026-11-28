package com.wangzan101.mika.skills.ui;

import com.wangzan101.mika.ui.MdBlock;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SkillReadingView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/skills/ui/ReadingSection;", "", TerminalActivity.EXTRA_TITLE, "Lcom/wangzan101/mika/ui/MdBlock$Heading;", "blocks", "", "Lcom/wangzan101/mika/ui/MdBlock;", "<init>", "(Lcom/wangzan101/mika/ui/MdBlock$Heading;Ljava/util/List;)V", "getTitle", "()Lcom/wangzan101/mika/ui/MdBlock$Heading;", "getBlocks", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReadingSection {
    public static final int $stable = 8;
    private final List<MdBlock> blocks;
    private final MdBlock.Heading title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReadingSection copy$default(ReadingSection readingSection, MdBlock.Heading heading, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            heading = readingSection.title;
        }
        if ((i & 2) != 0) {
            list = readingSection.blocks;
        }
        return readingSection.copy(heading, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MdBlock.Heading getTitle() {
        return this.title;
    }

    public final List<MdBlock> component2() {
        return this.blocks;
    }

    public final ReadingSection copy(MdBlock.Heading title, List<? extends MdBlock> blocks) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        return new ReadingSection(title, blocks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadingSection)) {
            return false;
        }
        ReadingSection readingSection = (ReadingSection) other;
        return Intrinsics.areEqual(this.title, readingSection.title) && Intrinsics.areEqual(this.blocks, readingSection.blocks);
    }

    public int hashCode() {
        MdBlock.Heading heading = this.title;
        return ((heading == null ? 0 : heading.hashCode()) * 31) + this.blocks.hashCode();
    }

    public String toString() {
        return "ReadingSection(title=" + this.title + ", blocks=" + this.blocks + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadingSection(MdBlock.Heading heading, List<? extends MdBlock> blocks) {
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.title = heading;
        this.blocks = blocks;
    }

    public final List<MdBlock> getBlocks() {
        return this.blocks;
    }

    public final MdBlock.Heading getTitle() {
        return this.title;
    }
}
