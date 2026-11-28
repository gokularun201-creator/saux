package com.wangzan101.mika.capsule;

import com.wangzan101.mika.voice.HoldToTalk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleController$talk$2 extends FunctionReferenceImpl implements Function2<CapsuleVoice.Drop, HoldToTalk.State, Unit> {
    CapsuleController$talk$2(Object obj) {
        super(2, obj, CapsuleTalkOpsKt.class, "spoken", "spoken(Lcom/wangzan101/mika/capsule/CapsuleController;Lcom/wangzan101/mika/capsule/CapsuleVoice$Drop;Lcom/wangzan101/mika/voice/HoldToTalk$State;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(CapsuleVoice.Drop drop, HoldToTalk.State state) {
        invoke2(drop, state);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CapsuleVoice.Drop p0, HoldToTalk.State p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        CapsuleTalkOpsKt.spoken((CapsuleController) this.receiver, p0, p1);
    }
}
