package com.wangzan101.mika.chat.ui;

import com.wangzan101.mika.core.agent.DeskTurn;
import com.wangzan101.mika.core.frontdesk.DeskBrain;
import com.wangzan101.mika.core.frontdesk.DeskToolExecutor;
import com.wangzan101.mika.core.frontdesk.DeskWords;
import com.wangzan101.mika.core.frontdesk.FrontDesk;
import com.wangzan101.mika.ui.terminal.TerminalActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BÑ\u0001\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\n\u0012#\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003\u0012H\b\u0002\u0010\u0010\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016R,\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018RA\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR.\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018RS\u0010\u0010\u001aB\b\u0001\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/wangzan101/mika/chat/ui/DeskChatDeps;", "", DeskTurn.STATUS, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", TerminalActivity.EXTRA_CONVERSATION, "Lcom/wangzan101/mika/core/frontdesk/FrontDesk;", "executor", "Lkotlin/Function2;", "Lcom/wangzan101/mika/core/frontdesk/DeskWords;", "words", "Lcom/wangzan101/mika/core/frontdesk/DeskToolExecutor;", "brain", "Lcom/wangzan101/mika/core/frontdesk/DeskBrain;", TerminalActivity.EXTRA_TITLE, "Lkotlin/Function3;", "first", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "getDesk", "()Lkotlin/jvm/functions/Function1;", "getExecutor", "()Lkotlin/jvm/functions/Function2;", "getBrain", "getTitle", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function3;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeskChatDeps {
    public static final int $stable = 8;
    private final Function1<String, DeskBrain> brain;
    private final Function1<String, FrontDesk> desk;
    private final Function2<String, DeskWords, DeskToolExecutor> executor;
    private final Function3<String, String, Continuation<? super Unit>, Object> title;

    /* JADX WARN: Multi-variable type inference failed */
    public DeskChatDeps(Function1<? super String, FrontDesk> desk, Function2<? super String, ? super DeskWords, DeskToolExecutor> executor, Function1<? super String, ? extends DeskBrain> brain, Function3<? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> title) {
        Intrinsics.checkNotNullParameter(desk, "desk");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(brain, "brain");
        Intrinsics.checkNotNullParameter(title, "title");
        this.desk = desk;
        this.executor = executor;
        this.brain = brain;
        this.title = title;
    }

    public final Function1<String, FrontDesk> getDesk() {
        return this.desk;
    }

    public final Function2<String, DeskWords, DeskToolExecutor> getExecutor() {
        return this.executor;
    }

    public final Function1<String, DeskBrain> getBrain() {
        return this.brain;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.chat.ui.DeskChatDeps$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskChatOps.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "<unused var>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatDeps$1", f = "DeskChatOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ DeskChatDeps(Function1 function1, Function2 function2, Function1 function3, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, function3, (i & 8) != 0 ? new AnonymousClass1(null) : anonymousClass1);
    }

    public final Function3<String, String, Continuation<? super Unit>, Object> getTitle() {
        return this.title;
    }
}
