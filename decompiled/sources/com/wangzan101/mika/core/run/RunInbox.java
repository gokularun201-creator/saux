package com.wangzan101.mika.core.run;

import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.core.action.ConfirmChoice;
import com.wangzan101.mika.core.cap.phone.AppAfterTask;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.screen.uistate.PageDialog;
import com.wangzan101.mika.core.tool.HandBack;
import com.wangzan101.mika.task.TaskService;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: RunInbox.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001cJ\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0016\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020$J\u0010\u0010,\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0007H\u0002J\u000e\u0010-\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020$J\u0006\u0010.\u001a\u00020\u000bJ\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0000¢\u0006\u0002\b0J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u00020\u000bH\u0000¢\u0006\u0002\b4J\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eJ\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u00069"}, d2 = {"Lcom/wangzan101/mika/core/run/RunInbox;", "", "<init>", "()V", "lock", "steers", "Lkotlin/collections/ArrayDeque;", "Lcom/wangzan101/mika/core/run/RunInbox$UserSteer;", "handler", "Lcom/wangzan101/mika/core/run/RunInbox$Handler;", AppsAfterTask.KEY_CLOSED, "", "stopRequested", "remaining", "", "redirects", "Lkotlinx/coroutines/channels/Channel;", "", "getRedirects$core", "()Lkotlinx/coroutines/channels/Channel;", "pending", "Lkotlinx/coroutines/flow/MutableStateFlow;", "signal", "Lcom/wangzan101/mika/core/run/SteerSignal;", "getSignal", "()Lcom/wangzan101/mika/core/run/SteerSignal;", "bind", "to", "bind$core", "wasCancelled", "getWasCancelled", "()Z", "cancel", "Lcom/wangzan101/mika/core/run/InputReceipt;", "steerCurrent", "messageId", "", "text", "send", "input", "Lcom/wangzan101/mika/core/run/RunInput;", "(Lcom/wangzan101/mika/core/run/RunInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "steer", "id", "enqueue", "withdrawSteer", "hasSteers", "takeSteers", "takeSteers$core", AppAfterTask.CLOSE, "close$core", "closeUnlessSteered", "closeUnlessSteered$core", "nextTaskMessages", "handoffUnconsumed", "UserSteer", "Handler", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RunInbox {
    private volatile boolean closed;
    private volatile Handler handler;
    private final MutableStateFlow<Boolean> pending;
    private final SteerSignal signal;
    private volatile boolean stopRequested;
    private final Object lock = new Object();
    private final ArrayDeque<UserSteer> steers = new ArrayDeque<>();
    private List<UserSteer> remaining = CollectionsKt.emptyList();
    private final kotlinx.coroutines.channels.Channel<Unit> redirects = ChannelKt.Channel$default(-1, null, null, 6, null);

    /* JADX INFO: compiled from: RunInbox.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u000bJ \u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0012"}, d2 = {"Lcom/wangzan101/mika/core/run/RunInbox$Handler;", "", TaskService.EXTRA_ANSWER, "", "text", "", "askId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PageDialog.CONFIRM, "choice", "Lcom/wangzan101/mika/core/action/ConfirmChoice;", "(Lcom/wangzan101/mika/core/action/ConfirmChoice;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handBack", "result", "Lcom/wangzan101/mika/core/tool/HandBack;", "(Lcom/wangzan101/mika/core/tool/HandBack;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Handler {
        Object answer(String str, String str2, Continuation<? super Boolean> continuation);

        void cancel();

        Object confirm(ConfirmChoice confirmChoice, String str, Continuation<? super Boolean> continuation);

        Object handBack(HandBack handBack, String str, Continuation<? super Boolean> continuation);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.run.RunInbox$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunInbox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.run.RunInbox", f = "RunInbox.kt", i = {}, l = {59, LockFreeTaskQueueCore.CLOSED_SHIFT, 63}, m = "send", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunInbox.this.send(null, this);
        }
    }

    /* JADX INFO: compiled from: RunInbox.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/wangzan101/mika/core/run/RunInbox$UserSteer;", "", "messageId", "", "text", "currentTaskOnly", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getMessageId", "()Ljava/lang/String;", "getText", "getCurrentTaskOnly", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UserSteer {
        private final boolean currentTaskOnly;
        private final String messageId;
        private final String text;

        public static /* synthetic */ UserSteer copy$default(UserSteer userSteer, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = userSteer.messageId;
            }
            if ((i & 2) != 0) {
                str2 = userSteer.text;
            }
            if ((i & 4) != 0) {
                z = userSteer.currentTaskOnly;
            }
            return userSteer.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getCurrentTaskOnly() {
            return this.currentTaskOnly;
        }

        public final UserSteer copy(String messageId, String text, boolean currentTaskOnly) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new UserSteer(messageId, text, currentTaskOnly);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserSteer)) {
                return false;
            }
            UserSteer userSteer = (UserSteer) other;
            return Intrinsics.areEqual(this.messageId, userSteer.messageId) && Intrinsics.areEqual(this.text, userSteer.text) && this.currentTaskOnly == userSteer.currentTaskOnly;
        }

        public int hashCode() {
            return (((this.messageId.hashCode() * 31) + this.text.hashCode()) * 31) + Boolean.hashCode(this.currentTaskOnly);
        }

        public String toString() {
            return "UserSteer(messageId=" + this.messageId + ", text=" + this.text + ", currentTaskOnly=" + this.currentTaskOnly + ")";
        }

        public UserSteer(String messageId, String text, boolean z) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.text = text;
            this.currentTaskOnly = z;
        }

        public /* synthetic */ UserSteer(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? false : z);
        }

        public final boolean getCurrentTaskOnly() {
            return this.currentTaskOnly;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getText() {
            return this.text;
        }
    }

    public RunInbox() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this.pending = MutableStateFlow;
        this.signal = new SteerSignal(MutableStateFlow);
    }

    public final kotlinx.coroutines.channels.Channel<Unit> getRedirects$core() {
        return this.redirects;
    }

    public final SteerSignal getSignal() {
        return this.signal;
    }

    public final void bind$core(Handler to) {
        Intrinsics.checkNotNullParameter(to, "to");
        this.handler = to;
        if (this.stopRequested) {
            to.cancel();
        }
    }

    /* JADX INFO: renamed from: getWasCancelled, reason: from getter */
    public final boolean getStopRequested() {
        return this.stopRequested;
    }

    public final InputReceipt cancel() {
        synchronized (this.lock) {
            if (this.closed) {
                return InputReceipt.Closed;
            }
            this.stopRequested = true;
            Handler handler = this.handler;
            if (handler != null) {
                handler.cancel();
            }
            return InputReceipt.Accepted;
        }
    }

    public final InputReceipt steerCurrent(String messageId, String text) {
        InputReceipt inputReceiptEnqueue;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.lock) {
            if (this.closed || this.stopRequested) {
                inputReceiptEnqueue = InputReceipt.Closed;
            } else {
                inputReceiptEnqueue = enqueue(new UserSteer(messageId, text, true));
            }
        }
        return inputReceiptEnqueue;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object send(RunInput runInput, Continuation<? super InputReceipt> continuation) {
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
        Object objHandBack = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objHandBack);
                if (((Boolean) objHandBack).booleanValue()) {
                    return InputReceipt.Accepted;
                }
                return InputReceipt.NoPendingInteraction;
            }
            if (i == 2) {
                ResultKt.throwOnFailure(objHandBack);
                if (((Boolean) objHandBack).booleanValue()) {
                    return InputReceipt.Accepted;
                }
                return InputReceipt.NoPendingInteraction;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objHandBack);
            if (((Boolean) objHandBack).booleanValue()) {
                return InputReceipt.Accepted;
            }
            return InputReceipt.NoPendingInteraction;
        }
        ResultKt.throwOnFailure(objHandBack);
        if (runInput instanceof RunInput.Steer) {
            RunInput.Steer steer = (RunInput.Steer) runInput;
            return steer(steer.getMessageId(), steer.getText());
        }
        if (runInput instanceof RunInput.Redirect) {
            RunInput.Redirect redirect = (RunInput.Redirect) runInput;
            return steer(redirect.getMessageId(), redirect.getText());
        }
        if (Intrinsics.areEqual(runInput, RunInput.Cancel.INSTANCE)) {
            return cancel();
        }
        if (runInput instanceof RunInput.Answer) {
            if (this.closed) {
                return InputReceipt.Closed;
            }
            Handler handler = this.handler;
            if (handler != null) {
                RunInput.Answer answer = (RunInput.Answer) runInput;
                String text = answer.getText();
                String askId = answer.getAskId();
                anonymousClass1.label = 1;
                objHandBack = handler.answer(text, askId, anonymousClass1);
                if (objHandBack == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objHandBack).booleanValue()) {
                    return InputReceipt.Accepted;
                }
            }
            return InputReceipt.NoPendingInteraction;
        }
        if (runInput instanceof RunInput.Confirm) {
            if (this.closed) {
                return InputReceipt.Closed;
            }
            Handler handler2 = this.handler;
            if (handler2 != null) {
                RunInput.Confirm confirm = (RunInput.Confirm) runInput;
                ConfirmChoice choice = confirm.getChoice();
                String askId2 = confirm.getAskId();
                anonymousClass1.label = 2;
                objHandBack = handler2.confirm(choice, askId2, anonymousClass1);
                if (objHandBack == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((Boolean) objHandBack).booleanValue()) {
                    return InputReceipt.Accepted;
                }
            }
            return InputReceipt.NoPendingInteraction;
        }
        if (!(runInput instanceof RunInput.HandBack)) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.closed) {
            return InputReceipt.Closed;
        }
        Handler handler3 = this.handler;
        if (handler3 != null) {
            RunInput.HandBack handBack = (RunInput.HandBack) runInput;
            HandBack result = handBack.getResult();
            String askId3 = handBack.getAskId();
            anonymousClass1.label = 3;
            objHandBack = handler3.handBack(result, askId3, anonymousClass1);
            if (objHandBack == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) objHandBack).booleanValue()) {
                return InputReceipt.Accepted;
            }
        }
        return InputReceipt.NoPendingInteraction;
    }

    public final InputReceipt steer(String id, String text) {
        InputReceipt inputReceiptEnqueue;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        synchronized (this.lock) {
            if (this.closed) {
                inputReceiptEnqueue = InputReceipt.NextTask;
            } else {
                inputReceiptEnqueue = enqueue(new UserSteer(id, text, false, 4, null));
            }
        }
        return inputReceiptEnqueue;
    }

    private final InputReceipt enqueue(UserSteer steer) {
        this.steers.add(steer);
        this.pending.setValue(true);
        this.redirects.mo11252trySendJP2dKIU(Unit.INSTANCE);
        return InputReceipt.Accepted;
    }

    public final boolean withdrawSteer(String id) {
        boolean z;
        Intrinsics.checkNotNullParameter(id, "id");
        synchronized (this.lock) {
            Iterator<UserSteer> it = this.steers.iterator();
            z = false;
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (Intrinsics.areEqual(it.next().getMessageId(), id)) {
                    break;
                }
                i++;
            }
            if (!this.closed && i >= 0 && !this.steers.get(i).getCurrentTaskOnly()) {
                this.steers.remove(i);
                z = true;
                this.pending.setValue(Boolean.valueOf(!this.steers.isEmpty()));
                if (this.steers.isEmpty()) {
                    do {
                    } while (ChannelResult.m11277isSuccessimpl(this.redirects.mo11260tryReceivePtdJZtk()));
                }
            }
        }
        return z;
    }

    public final boolean hasSteers() {
        boolean z;
        synchronized (this.lock) {
            z = !this.steers.isEmpty();
        }
        return z;
    }

    public final List<UserSteer> takeSteers$core() {
        List<UserSteer> list;
        synchronized (this.lock) {
            list = CollectionsKt.toList(this.steers);
            this.steers.clear();
            this.pending.setValue(false);
            do {
            } while (ChannelResult.m11277isSuccessimpl(this.redirects.mo11260tryReceivePtdJZtk()));
        }
        return list;
    }

    public final List<UserSteer> close$core() {
        List<UserSteer> list;
        synchronized (this.lock) {
            if (this.closed) {
                list = this.remaining;
            } else {
                this.closed = true;
                this.handler = null;
                SendChannel.DefaultImpls.close$default(this.redirects, null, 1, null);
                this.pending.setValue(false);
                List<UserSteer> list2 = CollectionsKt.toList(this.steers);
                this.steers.clear();
                this.remaining = list2;
                list = list2;
            }
        }
        return list;
    }

    public final boolean closeUnlessSteered$core() {
        boolean z;
        synchronized (this.lock) {
            if (this.steers.isEmpty()) {
                close$core();
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final List<UserSteer> nextTaskMessages() {
        List<UserSteer> list;
        synchronized (this.lock) {
            list = CollectionsKt.toList(this.remaining);
        }
        return list;
    }

    public final List<UserSteer> handoffUnconsumed() {
        List<UserSteer> list;
        synchronized (this.lock) {
            close$core();
            list = this.remaining;
            this.remaining = CollectionsKt.emptyList();
        }
        return list;
    }
}
