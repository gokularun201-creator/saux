package com.wangzan101.mika.core.run;

import com.wangzan101.mika.cap.phone.setup.RootControl;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.task.TaskService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChannelGateway.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/run/ChannelGateway;", "", "owners", "Lcom/wangzan101/mika/core/run/OwnerIdentity;", "activeAsk", "Lkotlin/Function1;", "", "Lcom/wangzan101/mika/core/run/Delivery$Ask;", "route", "Lcom/wangzan101/mika/core/run/ChannelGateway$Route;", "<init>", "(Lcom/wangzan101/mika/core/run/OwnerIdentity;Lkotlin/jvm/functions/Function1;Lcom/wangzan101/mika/core/run/ChannelGateway$Route;)V", RootControl.KEY_START, "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "channel", "Lcom/wangzan101/mika/core/run/Channel;", "Route", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelGateway {
    private final Function1<String, Delivery.Ask> activeAsk;
    private final OwnerIdentity owners;
    private final Route route;

    /* JADX INFO: compiled from: ChannelGateway.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\tJ&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H¦@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H¦@¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/wangzan101/mika/core/run/ChannelGateway$Route;", "", "newTask", "", "peer", "Lcom/wangzan101/mika/core/run/ChannelPeer;", "messageId", "", "text", "(Lcom/wangzan101/mika/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TaskService.EXTRA_ANSWER, "", "threadId", "askId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PageDialog.CONFIRM, "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Ljava/lang/String;Ljava/lang/String;Lcom/wangzan101/mika/core/action/ConfirmChoice;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stop", "runId", "Lcom/wangzan101/mika/core/run/RunId;", "stop-r__fJcg", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAsk", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Route {
        Object answer(String str, String str2, String str3, Continuation<? super Boolean> continuation);

        Object cancelAsk(String str, Continuation<? super Unit> continuation);

        Object confirm(String str, String str2, ConfirmChoice confirmChoice, Continuation<? super Boolean> continuation);

        Object newTask(ChannelPeer channelPeer, String str, String str2, Continuation<? super Unit> continuation);

        /* JADX INFO: renamed from: stop-r__fJcg, reason: not valid java name */
        Object mo7838stopr__fJcg(String str, Continuation<? super Unit> continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelGateway(OwnerIdentity owners, Function1<? super String, Delivery.Ask> activeAsk, Route route) {
        Intrinsics.checkNotNullParameter(owners, "owners");
        Intrinsics.checkNotNullParameter(activeAsk, "activeAsk");
        Intrinsics.checkNotNullParameter(route, "route");
        this.owners = owners;
        this.activeAsk = activeAsk;
        this.route = route;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.ChannelGateway$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChannelGateway.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements ChannelInputSink {
        final /* synthetic */ Channel $channel;
        final /* synthetic */ ChannelGateway this$0;

        AnonymousClass1(Channel channel, ChannelGateway channelGateway) {
            this.$channel = channel;
            this.this$0 = channelGateway;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x0104  */
        /* JADX WARN: Code duplicated, block: B:62:0x0161 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.wangzan101.mika.core.run.ChannelInputSink
        public final Object receive(ChannelInput channelInput, Continuation<? super Unit> continuation) {
            ChannelGateway$start$1$receive$1 channelGateway$start$1$receive$1;
            Route route;
            ChannelPeer peer;
            String messageId;
            String text;
            if (continuation instanceof ChannelGateway$start$1$receive$1) {
                channelGateway$start$1$receive$1 = (ChannelGateway$start$1$receive$1) continuation;
                if ((channelGateway$start$1$receive$1.label & Integer.MIN_VALUE) != 0) {
                    channelGateway$start$1$receive$1.label -= Integer.MIN_VALUE;
                } else {
                    channelGateway$start$1$receive$1 = new ChannelGateway$start$1$receive$1(this, continuation);
                }
            } else {
                channelGateway$start$1$receive$1 = new ChannelGateway$start$1$receive$1(this, continuation);
            }
            Object objAnswer = channelGateway$start$1$receive$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = channelGateway$start$1$receive$1.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objAnswer);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    channelInput = (ChannelInput) channelGateway$start$1$receive$1.L$0;
                    ResultKt.throwOnFailure(objAnswer);
                    if (((Boolean) objAnswer).booleanValue()) {
                        this.$channel.acknowledge(((ChannelInput.Text) channelInput).getMessageId());
                    }
                    return Unit.INSTANCE;
                }
                if (i == 3) {
                    channelInput = (ChannelInput) channelGateway$start$1$receive$1.L$0;
                    ResultKt.throwOnFailure(objAnswer);
                    route = this.this$0.route;
                    ChannelInput.Text text2 = (ChannelInput.Text) channelInput;
                    peer = text2.getPeer();
                    messageId = text2.getMessageId();
                    text = text2.getText();
                    channelGateway$start$1$receive$1.L$0 = null;
                    channelGateway$start$1$receive$1.label = 4;
                    if (route.newTask(peer, messageId, text, channelGateway$start$1$receive$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objAnswer);
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(objAnswer);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objAnswer);
            if (!Intrinsics.areEqual(channelInput.getPeer().getChannelId(), this.$channel.getId()) || !this.this$0.owners.isOwner(channelInput.getPeer())) {
                return Unit.INSTANCE;
            }
            if (channelInput instanceof ChannelInput.Stop) {
                Route route2 = this.this$0.route;
                String strM7842getRunIda2qh2mg = ((ChannelInput.Stop) channelInput).m7842getRunIda2qh2mg();
                channelGateway$start$1$receive$1.label = 1;
                if (route2.mo7838stopr__fJcg(strM7842getRunIda2qh2mg, channelGateway$start$1$receive$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (channelInput instanceof ChannelInput.Text) {
                ChannelInput.Text text3 = (ChannelInput.Text) channelInput;
                Delivery.Ask ask = (Delivery.Ask) this.this$0.activeAsk.invoke(text3.getPeer().getThreadId());
                if (text3.getReplyToAskId() != null) {
                    if (Intrinsics.areEqual(ask != null ? ask.getAskId() : null, text3.getReplyToAskId()) && ask.getKind() == Delivery.Ask.Kind.Input) {
                        Route route3 = this.this$0.route;
                        String threadId = text3.getPeer().getThreadId();
                        String askId = ask.getAskId();
                        String text4 = text3.getText();
                        channelGateway$start$1$receive$1.L$0 = channelInput;
                        channelGateway$start$1$receive$1.label = 2;
                        objAnswer = route3.answer(threadId, askId, text4, channelGateway$start$1$receive$1);
                        if (objAnswer == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (((Boolean) objAnswer).booleanValue()) {
                            this.$channel.acknowledge(((ChannelInput.Text) channelInput).getMessageId());
                        }
                    }
                }
                if (text3.getReplyToAskId() == null || !text3.getRequireMatchingAsk()) {
                    if (ask != null) {
                        Route route4 = this.this$0.route;
                        String threadId2 = text3.getPeer().getThreadId();
                        channelGateway$start$1$receive$1.L$0 = channelInput;
                        channelGateway$start$1$receive$1.label = 3;
                        if (route4.cancelAsk(threadId2, channelGateway$start$1$receive$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    route = this.this$0.route;
                    ChannelInput.Text text5 = (ChannelInput.Text) channelInput;
                    peer = text5.getPeer();
                    messageId = text5.getMessageId();
                    text = text5.getText();
                    channelGateway$start$1$receive$1.L$0 = null;
                    channelGateway$start$1$receive$1.label = 4;
                    if (route.newTask(peer, messageId, text, channelGateway$start$1$receive$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                this.$channel.acknowledge(text3.getMessageId());
            } else if (channelInput instanceof ChannelInput.Confirm) {
                ChannelInput.Confirm confirm = (ChannelInput.Confirm) channelInput;
                Delivery.Ask ask2 = (Delivery.Ask) this.this$0.activeAsk.invoke(confirm.getPeer().getThreadId());
                if (Intrinsics.areEqual(ask2 != null ? ask2.getAskId() : null, confirm.getAskId()) && ask2.getKind() == Delivery.Ask.Kind.Confirm && this.$channel.getConfirms()) {
                    Route route5 = this.this$0.route;
                    String threadId3 = confirm.getPeer().getThreadId();
                    String askId2 = ask2.getAskId();
                    ConfirmChoice choice = confirm.getChoice();
                    channelGateway$start$1$receive$1.label = 5;
                    if (route5.confirm(threadId3, askId2, choice, channelGateway$start$1$receive$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
    }

    public final AutoCloseable start(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return channel.start(new AnonymousClass1(channel, this));
    }
}
