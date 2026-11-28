package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
import com.wangzan101.mika.core.cap.web.cdp.SelectOutcome;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: WebScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$selectOption$r$1", f = "WebScreen.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$selectOption$r$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $option;
    final /* synthetic */ Ref.ObjectRef<SelectOutcome> $outcome;
    final /* synthetic */ WebScreen.Spot.At $p;
    final /* synthetic */ WebTab $tab;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$selectOption$r$1(WebScreen webScreen, WebTab webTab, Ref.ObjectRef<SelectOutcome> objectRef, WebScreen.Spot.At at, String str, Continuation<? super WebScreen$selectOption$r$1> continuation) {
        super(1, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
        this.$outcome = objectRef;
        this.$p = at;
        this.$option = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebScreen$selectOption$r$1(this.this$0, this.$tab, this.$outcome, this.$p, this.$option, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((WebScreen$selectOption$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$selectOption$r$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$selectOption$r$1$1", f = "WebScreen.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $option;
        final /* synthetic */ Ref.ObjectRef<SelectOutcome> $outcome;
        final /* synthetic */ WebScreen.Spot.At $p;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.ObjectRef<SelectOutcome> objectRef, WebScreen.Spot.At at, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$outcome = objectRef;
            this.$p = at;
            this.$option = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$outcome, this.$p, this.$option, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            T t;
            Ref.ObjectRef<SelectOutcome> objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InputTrack inputTrack = (InputTrack) this.L$0;
                Ref.ObjectRef<SelectOutcome> objectRef2 = this.$outcome;
                this.L$0 = objectRef2;
                this.label = 1;
                Object objSelectOptionAt = CdpInputKt.selectOptionAt(inputTrack, this.$p.getX(), this.$p.getY(), this.$option, this);
                if (objSelectOptionAt == coroutine_suspended) {
                    return coroutine_suspended;
                }
                t = objSelectOptionAt;
                objectRef = objectRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                t = obj;
            }
            objectRef.element = t;
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = WebDevtoolsOpsKt.cdp(this.this$0, this.$tab, "select", new AnonymousClass1(this.$outcome, this.$p, this.$option, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
