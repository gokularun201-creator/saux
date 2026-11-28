package com.wangzan101.mika.voice;

import com.wangzan101.mika.core.eval.RunFacts;
import com.wangzan101.mika.core.remote.RemoteStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: SpeechSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/voice/SessionEvents;", "", "<init>", "()V", "channel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/wangzan101/mika/voice/SpeechEvent;", "value", "", RemoteStatus.CANCELLED, "getCancelled", "()Z", "finished", "getFinished", "flow", "Lkotlinx/coroutines/flow/Flow;", "getFlow", "()Lkotlinx/coroutines/flow/Flow;", "send", "", "e", RunFacts.LEGACY_FINISH, "cancel", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionEvents {
    public static final int $stable = 8;
    private volatile boolean cancelled;
    private final Channel<SpeechEvent> channel;
    private volatile boolean finished;
    private final Flow<SpeechEvent> flow;

    public SessionEvents() {
        Channel<SpeechEvent> channelChannel$default = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.channel = channelChannel$default;
        final Flow flowReceiveAsFlow = FlowKt.receiveAsFlow(channelChannel$default);
        this.flow = new Flow<SpeechEvent>() { // from class: com.wangzan101.mika.voice.SessionEvents$special$$inlined$filter$1

            /* JADX INFO: renamed from: com.wangzan101.mika.voice.SessionEvents$special$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ SessionEvents this$0;

                /* JADX INFO: renamed from: com.wangzan101.mika.voice.SessionEvents$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.wangzan101.mika.voice.SessionEvents$special$$inlined$filter$1$2", f = "SpeechSession.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, SessionEvents sessionEvents) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = sessionEvents;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = anonymousClass1.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (!this.this$0.getCancelled()) {
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SpeechEvent> flowCollector, Continuation continuation) {
                Object objCollect = flowReceiveAsFlow.collect(new AnonymousClass2(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final boolean getCancelled() {
        return this.cancelled;
    }

    public final boolean getFinished() {
        return this.finished;
    }

    public final Flow<SpeechEvent> getFlow() {
        return this.flow;
    }

    public final void send(SpeechEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.finished || this.cancelled) {
            return;
        }
        this.channel.mo11252trySendJP2dKIU(e);
    }

    public final synchronized boolean finish(SpeechEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!this.finished && !this.cancelled) {
            this.finished = true;
            this.channel.mo11252trySendJP2dKIU(e);
            SendChannel.DefaultImpls.close$default(this.channel, null, 1, null);
            return true;
        }
        return false;
    }

    public final synchronized boolean cancel() {
        if (this.cancelled) {
            return false;
        }
        this.cancelled = true;
        SendChannel.DefaultImpls.close$default(this.channel, null, 1, null);
        return true;
    }
}
