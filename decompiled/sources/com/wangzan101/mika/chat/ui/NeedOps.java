package com.wangzan101.mika.chat.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatCards.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0083\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/NeedOps;", "", "cancel", "Lkotlin/Function0;", "", "resume", "takeOver", "handBack", "finishedMyself", "skip", "approve", "Lkotlin/Function1;", "", "decline", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getCancel", "()Lkotlin/jvm/functions/Function0;", "getResume", "getTakeOver", "getHandBack", "getFinishedMyself", "getSkip", "getApprove", "()Lkotlin/jvm/functions/Function1;", "getDecline", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NeedOps {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<Integer, Unit> approve;
    private final Function0<Unit> cancel;
    private final Function1<Integer, Unit> decline;
    private final Function0<Unit> finishedMyself;
    private final Function0<Unit> handBack;
    private final Function0<Unit> resume;
    private final Function0<Unit> skip;
    private final Function0<Unit> takeOver;

    /* JADX WARN: Multi-variable type inference failed */
    public NeedOps(Function0<Unit> cancel, Function0<Unit> resume, Function0<Unit> takeOver, Function0<Unit> handBack, Function0<Unit> finishedMyself, Function0<Unit> skip, Function1<? super Integer, Unit> approve, Function1<? super Integer, Unit> decline) {
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(resume, "resume");
        Intrinsics.checkNotNullParameter(takeOver, "takeOver");
        Intrinsics.checkNotNullParameter(handBack, "handBack");
        Intrinsics.checkNotNullParameter(finishedMyself, "finishedMyself");
        Intrinsics.checkNotNullParameter(skip, "skip");
        Intrinsics.checkNotNullParameter(approve, "approve");
        Intrinsics.checkNotNullParameter(decline, "decline");
        this.cancel = cancel;
        this.resume = resume;
        this.takeOver = takeOver;
        this.handBack = handBack;
        this.finishedMyself = finishedMyself;
        this.skip = skip;
        this.approve = approve;
        this.decline = decline;
    }

    public final Function0<Unit> getCancel() {
        return this.cancel;
    }

    public final Function0<Unit> getHandBack() {
        return this.handBack;
    }

    public final Function0<Unit> getResume() {
        return this.resume;
    }

    public final Function0<Unit> getTakeOver() {
        return this.takeOver;
    }

    public final Function1<Integer, Unit> getApprove() {
        return this.approve;
    }

    public final Function1<Integer, Unit> getDecline() {
        return this.decline;
    }

    public final Function0<Unit> getFinishedMyself() {
        return this.finishedMyself;
    }

    public final Function0<Unit> getSkip() {
        return this.skip;
    }

    /* JADX INFO: compiled from: ChatCards.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/chat/ui/NeedOps$Companion;", "", "<init>", "()V", "of", "Lcom/wangzan101/mika/chat/ui/NeedOps;", "vm", "Lcom/wangzan101/mika/chat/ui/ChatViewModel;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NeedOps of(ChatViewModel vm) {
            Intrinsics.checkNotNullParameter(vm, "vm");
            return new NeedOps(new NeedOps$Companion$of$1(vm), new NeedOps$Companion$of$2(vm), new NeedOps$Companion$of$3(vm), new NeedOps$Companion$of$4(vm), new NeedOps$Companion$of$5(vm), new NeedOps$Companion$of$6(vm), new NeedOps$Companion$of$7(vm), new NeedOps$Companion$of$8(vm));
        }
    }
}
