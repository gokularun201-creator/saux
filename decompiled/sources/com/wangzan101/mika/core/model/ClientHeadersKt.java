package com.wangzan101.mika.core.model;

import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* JADX INFO: compiled from: ClientHeaders.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0005"}, d2 = {"withHeaders", "Lokhttp3/Request$Builder;", "headers", "", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ClientHeadersKt {
    public static final Request.Builder withHeaders(Request.Builder builder, Map<String, String> headers) throws ModelError.IllegalHeader {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(headers, "headers");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            ApiKeyTextKt.headerOrReject(builder, entry.getKey(), entry.getValue());
        }
        return builder;
    }
}
