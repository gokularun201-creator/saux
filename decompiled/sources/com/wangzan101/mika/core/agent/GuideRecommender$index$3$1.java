package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.learn.knowledge.GuideInfo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuideRecommender.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class GuideRecommender$index$3$1 extends FunctionReferenceImpl implements Function1<GuideInfo, String> {
    GuideRecommender$index$3$1(Object obj) {
        super(1, obj, GuideRecommender.class, "line", "line(Lcom/wangzan101/mika/core/learn/knowledge/GuideInfo;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(GuideInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((GuideRecommender) this.receiver).line(p0);
    }
}
