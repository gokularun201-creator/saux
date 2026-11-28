package com.wangzan101.mika.ui.viewer;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewerFind.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/wangzan101/mika/ui/viewer/BlockHit;", "", "block", "", "text", "", "occurrence", "<init>", "(ILjava/lang/CharSequence;I)V", "getBlock", "()I", "getText", "()Ljava/lang/CharSequence;", "getOccurrence", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockHit {
    public static final int $stable = 8;
    private final int block;
    private final int occurrence;
    private final CharSequence text;

    public static /* synthetic */ BlockHit copy$default(BlockHit blockHit, int i, CharSequence charSequence, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = blockHit.block;
        }
        if ((i3 & 2) != 0) {
            charSequence = blockHit.text;
        }
        if ((i3 & 4) != 0) {
            i2 = blockHit.occurrence;
        }
        return blockHit.copy(i, charSequence, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOccurrence() {
        return this.occurrence;
    }

    public final BlockHit copy(int block, CharSequence text, int occurrence) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BlockHit(block, text, occurrence);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockHit)) {
            return false;
        }
        BlockHit blockHit = (BlockHit) other;
        return this.block == blockHit.block && Intrinsics.areEqual(this.text, blockHit.text) && this.occurrence == blockHit.occurrence;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.block) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.occurrence);
    }

    public String toString() {
        return "BlockHit(block=" + this.block + ", text=" + ((Object) this.text) + ", occurrence=" + this.occurrence + ")";
    }

    public BlockHit(int i, CharSequence text, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.block = i;
        this.text = text;
        this.occurrence = i2;
    }

    public final int getBlock() {
        return this.block;
    }

    public final int getOccurrence() {
        return this.occurrence;
    }

    public final CharSequence getText() {
        return this.text;
    }
}
