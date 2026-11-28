package com.wangzan101.mika.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ResponsesModel$completeStreaming$stream$1 extends FunctionReferenceImpl implements Function3<String, String, String, ModelError> {
    ResponsesModel$completeStreaming$stream$1(Object obj) {
        super(3, obj, ResponsesModel.class, "errorOf", "errorOf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/wangzan101/mika/core/model/ModelError;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public final ModelError invoke(String str, String p1, String str2) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ((ResponsesModel) this.receiver).errorOf(str, p1, str2);
    }
}
