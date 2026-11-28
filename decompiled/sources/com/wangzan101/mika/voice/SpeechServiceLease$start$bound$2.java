package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SpeechServiceLease.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class SpeechServiceLease$start$bound$2 extends FunctionReferenceImpl implements Function0<Unit> {
    SpeechServiceLease$start$bound$2(Object obj) {
        super(0, obj, SpeechServiceLease.class, "unavailable", "unavailable()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((SpeechServiceLease) this.receiver).unavailable();
    }
}
