package com.wangzan101.mika.proactive;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ProactiveRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class ProactiveRuntime$triage$4 extends FunctionReferenceImpl implements Function0<String> {
    ProactiveRuntime$triage$4(Object obj) {
        super(0, obj, ProactiveRuntime.class, "triageLanguage", "triageLanguage()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return ((ProactiveRuntime) this.receiver).triageLanguage();
    }
}
