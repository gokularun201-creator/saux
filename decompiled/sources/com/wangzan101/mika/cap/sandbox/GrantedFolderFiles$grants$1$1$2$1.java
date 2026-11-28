package com.wangzan101.mika.cap.sandbox;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GrantedFolderFiles.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GrantedFolderFiles$grants$1$1$2$1 extends FunctionReferenceImpl implements Function1<String, String> {
    GrantedFolderFiles$grants$1$1$2$1(Object obj) {
        super(1, obj, GrantedFolderFiles.class, "volumeRoot", "volumeRoot(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((GrantedFolderFiles) this.receiver).volumeRoot(p0);
    }
}
