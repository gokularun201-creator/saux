package com.wangzan101.mika.browser;

import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchEngine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005\u0082\u0001\u0002\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngineSpec;", "", "id", "", "getId", "()Ljava/lang/String;", "displayName", "getDisplayName", "searchUrl", SearchIntents.EXTRA_QUERY, "queryOf", ImagesContract.URL, "Companion", "Lcom/wangzan101/mika/browser/CustomSearchEngine;", "Lcom/wangzan101/mika/browser/SearchEngine;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SearchEngineSpec {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    String getDisplayName();

    String getId();

    String queryOf(String url);

    String searchUrl(String query);

    /* JADX INFO: compiled from: SearchEngine.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/browser/SearchEngineSpec$Companion;", "", "<init>", "()V", "match", "Lkotlin/Pair;", "Lcom/wangzan101/mika/browser/SearchEngineSpec;", "", ImagesContract.URL, "engines", "", "of", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final Pair<SearchEngineSpec, String> match(String url, List<? extends SearchEngineSpec> engines) {
            Pair<SearchEngineSpec, String> pair;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(engines, "engines");
            Iterator<T> it = engines.iterator();
            do {
                pair = null;
                if (!it.hasNext()) {
                    break;
                }
                SearchEngineSpec searchEngineSpec = (SearchEngineSpec) it.next();
                String strQueryOf = searchEngineSpec.queryOf(url);
                if (strQueryOf != null) {
                    pair = TuplesKt.to(searchEngineSpec, strQueryOf);
                }
            } while (pair == null);
            return pair;
        }

        public final SearchEngineSpec of(String url, List<? extends SearchEngineSpec> engines) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(engines, "engines");
            Pair<SearchEngineSpec, String> pairMatch = match(url, engines);
            if (pairMatch != null) {
                return pairMatch.getFirst();
            }
            return null;
        }
    }
}
