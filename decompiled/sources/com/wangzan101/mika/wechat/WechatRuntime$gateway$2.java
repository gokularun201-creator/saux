package com.wangzan101.mika.wechat;

import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.run.ChannelGateway;
import com.wangzan101.mika.core.run.ChannelPeer;
import com.wangzan101.mika.core.run.Delivery;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: WechatRuntime.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0017¨\u0006\u0019"}, d2 = {"com/wangzan101/mika/wechat/WechatRuntime$gateway$2", "Lcom/wangzan101/mika/core/run/ChannelGateway$Route;", "newTask", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "messageId", "", "text", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "", "threadId", "askId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PageDialog.CONFIRM, "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/action/ConfirmChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "runId", "Lcom/wangzan101/mika/core/run/RunId;", "stop-r__fJcg", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAsk", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatRuntime$gateway$2 implements ChannelGateway.Route {
    final /* synthetic */ WechatRuntime this$0;

    WechatRuntime$gateway$2(WechatRuntime wechatRuntime) {
        this.this$0 = wechatRuntime;
    }

    @Override // com.wangzan101.mika.core.run.ChannelGateway.Route
    public Object newTask(ChannelPeer channelPeer, String str, String str2, Continuation<? super Unit> continuation) {
        TaskService.INSTANCE.startChannel(this.this$0.context, channelPeer, str, str2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.wangzan101.mika.core.run.ChannelGateway.Route
    public Object answer(String str, String str2, String str3, Continuation<? super Boolean> continuation) {
        WechatRuntime$gateway$2$answer$1 wechatRuntime$gateway$2$answer$1;
        if (continuation instanceof WechatRuntime$gateway$2$answer$1) {
            wechatRuntime$gateway$2$answer$1 = (WechatRuntime$gateway$2$answer$1) continuation;
            if ((wechatRuntime$gateway$2$answer$1.label & Integer.MIN_VALUE) != 0) {
                wechatRuntime$gateway$2$answer$1.label -= Integer.MIN_VALUE;
            } else {
                wechatRuntime$gateway$2$answer$1 = new WechatRuntime$gateway$2$answer$1(this, continuation);
            }
        } else {
            wechatRuntime$gateway$2$answer$1 = new WechatRuntime$gateway$2$answer$1(this, continuation);
        }
        Object objAnswerFromChannel = wechatRuntime$gateway$2$answer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = wechatRuntime$gateway$2$answer$1.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(objAnswerFromChannel);
            TaskRun taskRunRun = this.this$0.getApp().getTaskState().run(str);
            if (taskRunRun != null) {
                wechatRuntime$gateway$2$answer$1.label = 1;
                objAnswerFromChannel = taskRunRun.answerFromChannel(str3, str2, wechatRuntime$gateway$2$answer$1);
                if (objAnswerFromChannel == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objAnswerFromChannel);
        if (((Boolean) objAnswerFromChannel).booleanValue()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // com.wangzan101.mika.core.run.ChannelGateway.Route
    public Object confirm(String str, String str2, ConfirmChoice confirmChoice, Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.wangzan101.mika.core.run.ChannelGateway.Route
    /* JADX INFO: renamed from: stop-r__fJcg */
    public Object mo7838stopr__fJcg(String str, Continuation<? super Unit> continuation) {
        TaskService.INSTANCE.cancel(this.this$0.context, str);
        return Unit.INSTANCE;
    }

    @Override // com.wangzan101.mika.core.run.ChannelGateway.Route
    public Object cancelAsk(String str, Continuation<? super Unit> continuation) {
        String askId;
        TaskRun taskRunRun = this.this$0.getApp().getTaskState().run(str);
        if (taskRunRun == null) {
            return Unit.INSTANCE;
        }
        Delivery.Ask activeAsk = taskRunRun.getActiveAsk();
        if (activeAsk != null && (askId = activeAsk.getAskId()) != null) {
            Boxing.boxBoolean(taskRunRun.cancelAsk(askId));
        }
        return Unit.INSTANCE;
    }
}
