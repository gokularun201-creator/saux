package com.wangzan101.mika.proactive;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveScreenKt$ProactiveScreen$9$8$1 extends FunctionReferenceImpl implements Function1<String, String> {
    final /* synthetic */ Map<String, String> $labels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveScreenKt$ProactiveScreen$9$8$1(Map<String, String> map) {
        super(1, Intrinsics.Kotlin.class, "label", "ProactiveScreen$label(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.$labels = map;
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ProactiveScreenKt.ProactiveScreen$label(this.$labels, p0);
    }
}
