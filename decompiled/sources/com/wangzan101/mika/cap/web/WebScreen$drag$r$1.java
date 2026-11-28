package com.wangzan101.mika.cap.web;

import com.wangzan101.mika.core.cap.web.cdp.CdpInputKt;
import com.wangzan101.mika.core.cap.web.cdp.InputTrack;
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
@DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$drag$r$1", f = "WebScreen.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
final class WebScreen$drag$r$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ WebScreen.Spot.At $a;
    final /* synthetic */ WebScreen.Spot.At $b;
    final /* synthetic */ Ref.BooleanRef $native;
    final /* synthetic */ int $steps;
    final /* synthetic */ WebTab $tab;
    int label;
    final /* synthetic */ WebScreen this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebScreen$drag$r$1(WebScreen webScreen, WebTab webTab, Ref.BooleanRef booleanRef, WebScreen.Spot.At at, WebScreen.Spot.At at2, int i, Continuation<? super WebScreen$drag$r$1> continuation) {
        super(1, continuation);
        this.this$0 = webScreen;
        this.$tab = webTab;
        this.$native = booleanRef;
        this.$a = at;
        this.$b = at2;
        this.$steps = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WebScreen$drag$r$1(this.this$0, this.$tab, this.$native, this.$a, this.$b, this.$steps, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((WebScreen$drag$r$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.web.WebScreen$drag$r$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/core/cap/web/cdp/InputTrack;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.web.WebScreen$drag$r$1$1", f = "WebScreen.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<InputTrack, Continuation<? super Unit>, Object> {
        final /* synthetic */ WebScreen.Spot.At $a;
        final /* synthetic */ WebScreen.Spot.At $b;
        final /* synthetic */ Ref.BooleanRef $native;
        final /* synthetic */ int $steps;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.BooleanRef booleanRef, WebScreen.Spot.At at, WebScreen.Spot.At at2, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$native = booleanRef;
            this.$a = at;
            this.$b = at2;
            this.$steps = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$native, this.$a, this.$b, this.$steps, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InputTrack inputTrack, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(inputTrack, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object objMouseDrag;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InputTrack inputTrack = (InputTrack) this.L$0;
                booleanRef = this.$native;
                this.L$0 = booleanRef;
                this.label = 1;
                objMouseDrag = CdpInputKt.mouseDrag(inputTrack, this.$a.getX(), this.$a.getY(), this.$b.getX(), this.$b.getY(), this.$steps, (32 & 32) != 0 ? 16L : 0L, this);
                if (objMouseDrag == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                booleanRef = booleanRef2;
                objMouseDrag = obj;
            }
            booleanRef.element = ((Boolean) objMouseDrag).booleanValue();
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
            obj = WebDevtoolsOpsKt.cdp(this.this$0, this.$tab, "drag", new AnonymousClass1(this.$native, this.$a, this.$b, this.$steps, null), this);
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
