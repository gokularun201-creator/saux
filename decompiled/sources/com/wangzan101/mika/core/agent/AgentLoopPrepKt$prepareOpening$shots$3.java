package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.screen.user.UserScreen;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AgentLoopPrep.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoopPrepKt$prepareOpening$shots$3 extends FunctionReferenceImpl implements Function1<UserScreen, Unit> {
    AgentLoopPrepKt$prepareOpening$shots$3(Object obj) {
        super(1, obj, ToolDispatcher.class, "noteUserScreen", "noteUserScreen(Lcom/wangzan101/mika/core/screen/user/UserScreen;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UserScreen userScreen) {
        invoke2(userScreen);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UserScreen p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((ToolDispatcher) this.receiver).noteUserScreen(p0);
    }
}
