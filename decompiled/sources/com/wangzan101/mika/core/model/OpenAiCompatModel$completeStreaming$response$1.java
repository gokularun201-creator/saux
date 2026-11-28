package com.wangzan101.mika.core.model;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: OpenAiCompatModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class OpenAiCompatModel$completeStreaming$response$1 extends FunctionReferenceImpl implements Function0<String> {
    OpenAiCompatModel$completeStreaming$response$1(Object obj) {
        super(0, obj, OpenAiCompatModel.class, "resolveKey", "resolveKey()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((OpenAiCompatModel) this.receiver).resolveKey();
    }
}
