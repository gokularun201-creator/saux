package com.wangzan101.mika.memory.ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MemoryScreenKt$MemoryScreen$4$1 extends FunctionReferenceImpl implements Function1<String, String> {
    MemoryScreenKt$MemoryScreen$4$1(Object obj) {
        super(1, obj, MemoryViewModel.class, "importSkill", "importSkill(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((MemoryViewModel) this.receiver).importSkill(p0);
    }
}
