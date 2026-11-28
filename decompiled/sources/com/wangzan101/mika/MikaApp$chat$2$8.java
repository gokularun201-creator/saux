package com.wangzan101.mika;

import com.wangzan101.mika.chat.ProjectDeleteImpact;
import com.wangzan101.mika.chat.ProjectDeleter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$chat$2$8 extends FunctionReferenceImpl implements Function1<String, ProjectDeleteImpact> {
    MikaApp$chat$2$8(Object obj) {
        super(1, obj, ProjectDeleter.class, "impact", "impact(Ljava/lang/String;)Lcom/wangzan101/mika/chat/ProjectDeleteImpact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ProjectDeleteImpact invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ProjectDeleter) this.receiver).impact(p0);
    }
}
