package com.wangzan101.mika.capsule;

import com.wangzan101.mika.chat.ui.FollowUpMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleInputRow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class CapsuleInputRowKt$InputRow$2$1$1 extends FunctionReferenceImpl implements Function1<FollowUpMode, Unit> {
    CapsuleInputRowKt$InputRow$2$1$1(Object obj) {
        super(1, obj, CardActions.class, "setFollowUpMode", "setFollowUpMode(Lcom/wangzan101/mika/chat/ui/FollowUpMode;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(FollowUpMode followUpMode) {
        invoke2(followUpMode);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(FollowUpMode p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CardActions) this.receiver).setFollowUpMode(p0);
    }
}
