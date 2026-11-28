package com.wangzan101.mika.browser;

import com.wangzan101.mika.core.screen.uistate.UiStates;
import com.wangzan101.mika.mcp.ui.McpCategory;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchEngineStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngineChoices;", "", UiStates.SELECTED, "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "custom", "", "Lcom/wangzan101/mika/browser/CustomSearchEngine;", "<init>", "(Lcom/wangzan101/mika/browser/SearchEngineSpec;Ljava/util/List;)V", "getSelected", "()Lcom/wangzan101/mika/browser/SearchEngineSpec;", "getCustom", "()Ljava/util/List;", McpCategory.ALL, "getAll", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchEngineChoices {
    public static final int $stable = 8;
    private final List<CustomSearchEngine> custom;
    private final SearchEngineSpec selected;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchEngineChoices copy$default(SearchEngineChoices searchEngineChoices, SearchEngineSpec searchEngineSpec, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            searchEngineSpec = searchEngineChoices.selected;
        }
        if ((i & 2) != 0) {
            list = searchEngineChoices.custom;
        }
        return searchEngineChoices.copy(searchEngineSpec, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SearchEngineSpec getSelected() {
        return this.selected;
    }

    public final List<CustomSearchEngine> component2() {
        return this.custom;
    }

    public final SearchEngineChoices copy(SearchEngineSpec selected, List<CustomSearchEngine> custom) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(custom, "custom");
        return new SearchEngineChoices(selected, custom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchEngineChoices)) {
            return false;
        }
        SearchEngineChoices searchEngineChoices = (SearchEngineChoices) other;
        return Intrinsics.areEqual(this.selected, searchEngineChoices.selected) && Intrinsics.areEqual(this.custom, searchEngineChoices.custom);
    }

    public int hashCode() {
        return (this.selected.hashCode() * 31) + this.custom.hashCode();
    }

    public String toString() {
        return "SearchEngineChoices(selected=" + this.selected + ", custom=" + this.custom + ")";
    }

    public SearchEngineChoices(SearchEngineSpec selected, List<CustomSearchEngine> custom) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(custom, "custom");
        this.selected = selected;
        this.custom = custom;
    }

    public final List<CustomSearchEngine> getCustom() {
        return this.custom;
    }

    public final SearchEngineSpec getSelected() {
        return this.selected;
    }

    public final List<SearchEngineSpec> getAll() {
        return CollectionsKt.plus((Collection) SearchEngine.getEntries(), (Iterable) this.custom);
    }
}
