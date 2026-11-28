package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelReply;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$LoopSession$runStep$8 extends FunctionReferenceImpl implements Function1<String, Unit> {
    final /* synthetic */ long $latencyMs;
    final /* synthetic */ long $repliedAtMs;
    final /* synthetic */ Ref.ObjectRef<ModelReply> $reply;
    final /* synthetic */ long $retryWaitMs;
    final /* synthetic */ int $step;
    final /* synthetic */ String $text;
    final /* synthetic */ String $tool;
    final /* synthetic */ Ref.ObjectRef<ChatModel> $used;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$LoopSession$runStep$8(AgentLoop agentLoop, String str, Ref.ObjectRef<ModelReply> objectRef, Ref.ObjectRef<ChatModel> objectRef2, int i, String str2, long j, long j2, long j3) {
        super(1, Intrinsics.Kotlin.class, "recordReply", "runStep$recordReply(Lcom/wangzan101/mika/core/agent/AgentLoop;Ljava/lang/String;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;ILjava/lang/String;JJJLjava/lang/String;)V", 0);
        this.this$0 = agentLoop;
        this.$text = str;
        this.$reply = objectRef;
        this.$used = objectRef2;
        this.$step = i;
        this.$tool = str2;
        this.$latencyMs = j;
        this.$retryWaitMs = j2;
        this.$repliedAtMs = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        AgentLoop.LoopSession.runStep$recordReply(this.this$0, this.$text, this.$reply, this.$used, this.$step, this.$tool, this.$latencyMs, this.$retryWaitMs, this.$repliedAtMs, str);
    }
}
