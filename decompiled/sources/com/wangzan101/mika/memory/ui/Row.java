package com.wangzan101.mika.memory.ui;

import com.wangzan101.mika.core.learn.memory.MemoryKind;
import com.wangzan101.mika.task.TaskService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ja\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lcom/wangzan101/mika/memory/ui/Row;", "", "id", "", "kind", "Lcom/wangzan101/mika/core/learn/memory/MemoryKind;", "content", "keywords", "", TaskService.EXTRA_SOURCE, "pinned", "", "pending", "replaces", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/learn/memory/MemoryKind;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKind", "()Lcom/wangzan101/mika/core/learn/memory/MemoryKind;", "getContent", "getKeywords", "()Ljava/util/List;", "getSource", "getPinned", "()Z", "getPending", "getReplaces", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Row {
    public static final int $stable = 8;
    private final String content;
    private final String id;
    private final List<String> keywords;
    private final MemoryKind kind;
    private final boolean pending;
    private final boolean pinned;
    private final String replaces;
    private final String source;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MemoryKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    public final List<String> component4() {
        return this.keywords;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getPinned() {
        return this.pinned;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPending() {
        return this.pending;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReplaces() {
        return this.replaces;
    }

    public final Row copy(String id, MemoryKind kind, String content, List<String> keywords, String source, boolean pinned, boolean pending, String replaces) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        return new Row(id, kind, content, keywords, source, pinned, pending, replaces);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Row)) {
            return false;
        }
        Row row = (Row) other;
        return Intrinsics.areEqual(this.id, row.id) && this.kind == row.kind && Intrinsics.areEqual(this.content, row.content) && Intrinsics.areEqual(this.keywords, row.keywords) && Intrinsics.areEqual(this.source, row.source) && this.pinned == row.pinned && this.pending == row.pending && Intrinsics.areEqual(this.replaces, row.replaces);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.id.hashCode() * 31) + this.kind.hashCode()) * 31) + this.content.hashCode()) * 31) + this.keywords.hashCode()) * 31) + this.source.hashCode()) * 31) + Boolean.hashCode(this.pinned)) * 31) + Boolean.hashCode(this.pending)) * 31;
        String str = this.replaces;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "Row(id=" + this.id + ", kind=" + this.kind + ", content=" + this.content + ", keywords=" + this.keywords + ", source=" + this.source + ", pinned=" + this.pinned + ", pending=" + this.pending + ", replaces=" + this.replaces + ")";
    }

    public Row(String id, MemoryKind kind, String content, List<String> keywords, String source, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(source, "source");
        this.id = id;
        this.kind = kind;
        this.content = content;
        this.keywords = keywords;
        this.source = source;
        this.pinned = z;
        this.pending = z2;
        this.replaces = str;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getId() {
        return this.id;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final MemoryKind getKind() {
        return this.kind;
    }

    public final String getSource() {
        return this.source;
    }

    public final boolean getPending() {
        return this.pending;
    }

    public final boolean getPinned() {
        return this.pinned;
    }

    public final String getReplaces() {
        return this.replaces;
    }
}
