package com.wangzan101.mika.core.search;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.voice.model.VoiceVendors;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebSearchProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u001b\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/search/WebSearchProvider;", "", "wire", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "Google", "You", "Jina", "Exa", "DeepSeek", "SearXNG", "needsEndpoint", "", "getNeedsEndpoint", "()Z", "takesKey", "getTakesKey", "keyRequired", "getKeyRequired", "problem", "Lcom/wangzan101/mika/core/search/WebSearchProvider$Problem;", "endpoint", VoiceVendors.F_API_KEY, "groundingAvailable", "Problem", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WebSearchProvider {
    Google("google"),
    Saux("saux"),
    You("you"),
    Jina("jina"),
    Exa("exa"),
    DeepSeek("deepseek"),
    SearXNG("searxng");

    private final String wire;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: WebSearchProvider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/wangzan101/mika/core/search/WebSearchProvider$Problem;", "", "<init>", "(Ljava/lang/String;I)V", "Endpoint", "Key", "UnsupportedProvider", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Problem {
        Endpoint,
        Key,
        UnsupportedProvider;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<Problem> getEntries() {
            return $ENTRIES;
        }
    }

    public static EnumEntries<WebSearchProvider> getEntries() {
        return $ENTRIES;
    }

    WebSearchProvider(String str) {
        this.wire = str;
    }

    public final String getWire() {
        return this.wire;
    }

    public final boolean getNeedsEndpoint() {
        return this == SearXNG;
    }

    public final boolean getTakesKey() {
        return (this == SearXNG || this == Google || this == Saux) ? false : true;
    }

    public final boolean getKeyRequired() {
        return this == Jina || this == Exa || this == DeepSeek;
    }

    public static /* synthetic */ Problem problem$default(WebSearchProvider webSearchProvider, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: problem");
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return webSearchProvider.problem(str, str2, z);
    }

    public final Problem problem(String endpoint, String apiKey, boolean groundingAvailable) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        if (this == Google && !groundingAvailable) {
            return Problem.UnsupportedProvider;
        }
        if (getNeedsEndpoint() && WebSearch.INSTANCE.parseEndpoint(endpoint) == null) {
            return Problem.Endpoint;
        }
        if (getKeyRequired() && StringsKt.isBlank(apiKey)) {
            return Problem.Key;
        }
        return null;
    }

    /* JADX INFO: compiled from: WebSearchProvider.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/search/WebSearchProvider$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/core/search/WebSearchProvider;", "wire", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WebSearchProvider of(String wire) {
            WebSearchProvider next;
            Iterator<WebSearchProvider> it = WebSearchProvider.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getWire(), wire)) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }
}
