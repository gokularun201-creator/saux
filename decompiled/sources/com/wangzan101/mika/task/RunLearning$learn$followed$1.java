package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.SkillPlaces;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class RunLearning$learn$followed$1 extends FunctionReferenceImpl implements Function1<String, SkillPlaces> {
    RunLearning$learn$followed$1(Object obj) {
        super(1, obj, GuideCatalog.class, "skillPlaces", "skillPlaces(Ljava/lang/String;)Lcom/wangzan101/mika/core/learn/knowledge/SkillPlaces;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final SkillPlaces invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((GuideCatalog) this.receiver).skillPlaces(p0);
    }
}
