package com.wangzan101.mika.proactive;

import androidx.compose.runtime.MutableState;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProactiveLearnScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveLearnScreenKt$ProactiveLearnScreen$ui$1$1 extends FunctionReferenceImpl implements Function1<String, String> {
    final /* synthetic */ MutableState<Map<String, String>> $labels$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProactiveLearnScreenKt$ProactiveLearnScreen$ui$1$1(MutableState<Map<String, String>> mutableState) {
        super(1, Intrinsics.Kotlin.class, "label", "ProactiveLearnScreen$label(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.$labels$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ProactiveLearnScreenKt.ProactiveLearnScreen$label(this.$labels$delegate, p0);
    }
}
