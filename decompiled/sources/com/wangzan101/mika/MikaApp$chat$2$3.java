package com.wangzan101.mika;

import com.wangzan101.mika.chat.ConversationDeleter;
import com.wangzan101.mika.chat.DeleteImpact;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class MikaApp$chat$2$3 extends FunctionReferenceImpl implements Function1<String, DeleteImpact> {
    MikaApp$chat$2$3(Object obj) {
        super(1, obj, ConversationDeleter.class, "impact", "impact(Ljava/lang/String;)Lcom/wangzan101/mika/chat/DeleteImpact;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final DeleteImpact invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ConversationDeleter) this.receiver).impact(p0);
    }
}
