package com.wangzan101.mika;

import com.wangzan101.mika.ui.ToolLabels;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$runRecovery$2$3 extends FunctionReferenceImpl implements Function1<String, String> {
    MikaApp$runRecovery$2$3(Object obj) {
        super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ToolLabels) this.receiver).label(p0);
    }
}
