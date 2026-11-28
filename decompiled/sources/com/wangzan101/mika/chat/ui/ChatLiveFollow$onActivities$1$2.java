package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.ui.ToolLabels;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatLiveFollow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ChatLiveFollow$onActivities$1$2 extends FunctionReferenceImpl implements Function1<String, String> {
    ChatLiveFollow$onActivities$1$2(Object obj) {
        super(1, obj, ToolLabels.class, "label", "label(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((ToolLabels) this.receiver).label(p0);
    }
}
