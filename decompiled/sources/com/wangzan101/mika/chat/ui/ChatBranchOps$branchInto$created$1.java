package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.chat.BranchOrigin;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatBranchOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.ChatBranchOps$branchInto$created$1", f = "ChatBranchOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatBranchOps$branchInto$created$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $afterTurn;
    final /* synthetic */ String $base;
    final /* synthetic */ BranchOrigin $origin;
    final /* synthetic */ String $sourceId;
    final /* synthetic */ String $targetId;
    final /* synthetic */ int $turn;
    int label;
    final /* synthetic */ ChatBranchOps this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatBranchOps$branchInto$created$1(boolean z, ChatBranchOps chatBranchOps, String str, String str2, int i, String str3, BranchOrigin branchOrigin, Continuation<? super ChatBranchOps$branchInto$created$1> continuation) {
        super(2, continuation);
        this.$afterTurn = z;
        this.this$0 = chatBranchOps;
        this.$sourceId = str;
        this.$targetId = str2;
        this.$turn = i;
        this.$base = str3;
        this.$origin = branchOrigin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatBranchOps$branchInto$created$1(this.$afterTurn, this.this$0, this.$sourceId, this.$targetId, this.$turn, this.$base, this.$origin, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((ChatBranchOps$branchInto$created$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(this.$afterTurn ? this.this$0.store.branch(this.$sourceId, this.$targetId, this.$turn, (String) this.this$0.branchTitle.invoke(this.$base), this.$origin) : this.this$0.store.branchBefore(this.$sourceId, this.$targetId, this.$turn, (String) this.this$0.branchTitle.invoke(this.$base), this.$origin));
    }
}
