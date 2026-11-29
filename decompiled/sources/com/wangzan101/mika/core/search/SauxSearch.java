package com.wangzan101.mika.core.search;
import kotlin.coroutines.Continuation;
public final class SauxSearch implements WebSearch {
    @Override
    public Object search(String query, int count, Continuation<? super WebSearchResult> continuation) {
        return FallbackWebSearch.search(query, count);
    }
}
