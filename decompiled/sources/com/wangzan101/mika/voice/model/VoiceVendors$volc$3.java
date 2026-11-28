package com.wangzan101.mika.voice.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceVendors.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class VoiceVendors$volc$3 extends FunctionReferenceImpl implements Function1<String, List<? extends VoiceModel>> {
    VoiceVendors$volc$3(Object obj) {
        super(1, obj, VoiceVendors.class, "volcModels", "volcModels(Ljava/lang/String;)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final List<VoiceModel> invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((VoiceVendors) this.receiver).volcModels(p0);
    }
}
