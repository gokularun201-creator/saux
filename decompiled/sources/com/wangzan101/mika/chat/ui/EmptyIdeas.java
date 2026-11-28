package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmptyIdeas.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0003J/\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/wangzan101/mika/chat/ui/EmptyIdeas;", "", "featured", "", "Lcom/wangzan101/mika/chat/ui/Idea;", "rows", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getFeatured", "()Ljava/util/List;", "getRows", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmptyIdeas {
    public static final int $stable = 8;
    private final List<Idea> featured;
    private final List<List<Idea>> rows;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EmptyIdeas copy$default(EmptyIdeas emptyIdeas, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = emptyIdeas.featured;
        }
        if ((i & 2) != 0) {
            list2 = emptyIdeas.rows;
        }
        return emptyIdeas.copy(list, list2);
    }

    public final List<Idea> component1() {
        return this.featured;
    }

    public final List<List<Idea>> component2() {
        return this.rows;
    }

    public final EmptyIdeas copy(List<Idea> featured, List<? extends List<Idea>> rows) {
        Intrinsics.checkNotNullParameter(featured, "featured");
        Intrinsics.checkNotNullParameter(rows, "rows");
        return new EmptyIdeas(featured, rows);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyIdeas)) {
            return false;
        }
        EmptyIdeas emptyIdeas = (EmptyIdeas) other;
        return Intrinsics.areEqual(this.featured, emptyIdeas.featured) && Intrinsics.areEqual(this.rows, emptyIdeas.rows);
    }

    public int hashCode() {
        return (this.featured.hashCode() * 31) + this.rows.hashCode();
    }

    public String toString() {
        return "EmptyIdeas(featured=" + this.featured + ", rows=" + this.rows + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EmptyIdeas(List<Idea> featured, List<? extends List<Idea>> rows) {
        Intrinsics.checkNotNullParameter(featured, "featured");
        Intrinsics.checkNotNullParameter(rows, "rows");
        this.featured = featured;
        this.rows = rows;
    }

    public final List<Idea> getFeatured() {
        return this.featured;
    }

    public final List<List<Idea>> getRows() {
        return this.rows;
    }
}
