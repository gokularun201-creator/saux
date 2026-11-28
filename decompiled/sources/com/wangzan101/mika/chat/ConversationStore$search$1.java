package com.wangzan101.mika.chat;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ConversationStore$search$1 extends FunctionReferenceImpl implements Function1<String, File> {
    ConversationStore$search$1(Object obj) {
        super(1, obj, ConversationStore.class, "file", "file(Ljava/lang/String;)Ljava/io/File;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final File invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ConversationStore) this.receiver).file(p0);
    }
}
