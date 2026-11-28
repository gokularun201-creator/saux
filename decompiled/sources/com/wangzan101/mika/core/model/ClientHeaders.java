package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ClientHeaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/wangzan101/mika/core/model/ClientHeaders;", "", "<init>", "()V", "of", "", "", "userAgent", "sessionHeader", "session", "Lcom/wangzan101/mika/core/model/ModelSession;", "of-p1OjvMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientHeaders {
    public static final ClientHeaders INSTANCE = new ClientHeaders();

    private ClientHeaders() {
    }

    /* JADX INFO: renamed from: of-p1OjvMs, reason: not valid java name */
    public final Map<String, String> m7734ofp1OjvMs(String userAgent, String sessionHeader, String session) {
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        Intrinsics.checkNotNullParameter(session, "session");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("User-Agent", userAgent);
        String str = sessionHeader;
        if (str != null && !StringsKt.isBlank(str)) {
            mapCreateMapBuilder.put(StringsKt.trim((CharSequence) str).toString(), session);
        }
        return MapsKt.build(mapCreateMapBuilder);
    }
}
