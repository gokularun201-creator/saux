package com.wangzan101.mika.browser;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: BrowserFileRequests.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\u0006H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"takeFileRequest", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/MutableStateFlow;", "id", "", "requestId", "Lkotlin/Function1;", "(Lkotlinx/coroutines/flow/MutableStateFlow;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BrowserFileRequestsKt {
    public static final <T> T takeFileRequest(MutableStateFlow<T> mutableStateFlow, String id, Function1<? super T, String> requestId) {
        Intrinsics.checkNotNullParameter(mutableStateFlow, "<this>");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        T value = mutableStateFlow.getValue();
        if (value == null) {
            return null;
        }
        if (!Intrinsics.areEqual(requestId.invoke(value), id)) {
            value = null;
        }
        if (value != null && mutableStateFlow.compareAndSet(value, null)) {
            return value;
        }
        return null;
    }
}
