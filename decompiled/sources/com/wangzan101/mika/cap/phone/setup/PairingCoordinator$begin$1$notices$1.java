package com.wangzan101.mika.cap.phone.setup;

import android.util.Log;
import com.wangzan101.mika.core.device.shell.BuiltinShellStatus;
import com.wangzan101.mika.core.device.shell.PairingDiscovery;
import com.wangzan101.mika.core.general.HistoryRead;
import com.wangzan101.mika.settings.ProviderStore;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: PairingCoordinator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1", f = "PairingCoordinator.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
final class PairingCoordinator$begin$1$notices$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PairingCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PairingCoordinator$begin$1$notices$1(PairingCoordinator pairingCoordinator, Continuation<? super PairingCoordinator$begin$1$notices$1> continuation) {
        super(2, continuation);
        this.this$0 = pairingCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PairingCoordinator$begin$1$notices$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PairingCoordinator$begin$1$notices$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (FlowKt.collectLatest(FlowKt.transformWhile(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(this.this$0.control.getStatus(), this.this$0.control.getPairingDiscovery(), this.this$0._repairing, new AnonymousClass1(this.this$0, null))), new AnonymousClass2(this.this$0, null)), new AnonymousClass3(null)), new AnonymousClass4(this.this$0, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;", "", "<unused var>", "Lcom/wangzan101/mika/core/device/shell/BuiltinShellStatus;", "Lcom/wangzan101/mika/core/device/shell/PairingDiscovery;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$1", f = "PairingCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function4<BuiltinShellStatus, PairingDiscovery, Boolean, Continuation<? super Pair<? extends PairingNotice, ? extends Boolean>>, Object> {
        int label;
        final /* synthetic */ PairingCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(PairingCoordinator pairingCoordinator, Continuation<? super AnonymousClass1> continuation) {
            super(4, continuation);
            this.this$0 = pairingCoordinator;
        }

        public final Object invoke(BuiltinShellStatus builtinShellStatus, PairingDiscovery pairingDiscovery, boolean z, Continuation<? super Pair<? extends PairingNotice, Boolean>> continuation) {
            return new AnonymousClass1(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(BuiltinShellStatus builtinShellStatus, PairingDiscovery pairingDiscovery, Boolean bool, Continuation<? super Pair<? extends PairingNotice, ? extends Boolean>> continuation) {
            return invoke(builtinShellStatus, pairingDiscovery, bool.booleanValue(), (Continuation<? super Pair<? extends PairingNotice, Boolean>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PairingDiscovery value = this.this$0.control.getPairingDiscovery().getValue();
                boolean z = this.this$0.submitted;
                return PairingNotice.INSTANCE.follow(this.this$0.control.getStatus().getValue(), value, ((Boolean) this.this$0._repairing.getValue()).booleanValue(), z);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$2", f = "PairingCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends PairingNotice, ? extends Boolean>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PairingCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(PairingCoordinator pairingCoordinator, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = pairingCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends PairingNotice, ? extends Boolean> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<? extends PairingNotice, Boolean>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<? extends PairingNotice, Boolean> pair, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String simpleName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) this.L$0;
            PairingNotice pairingNotice = (PairingNotice) pair.component1();
            boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
            if (pairingNotice == null || (simpleName = Reflection.getOrCreateKotlinClass(pairingNotice.getClass()).getSimpleName()) == null) {
                simpleName = ProviderStore.USE_NONE;
            }
            Log.i(PairingCoordinator.TAG, "notice " + simpleName + " (discovery " + this.this$0.control.getPairingDiscovery().getValue() + ", status " + this.this$0.control.getStatus().getValue() + ")" + (zBooleanValue ? "; done" : ""));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;", "it", "Lkotlin/Pair;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$3", f = "PairingCoordinator.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super PairingNotice>, Pair<? extends PairingNotice, ? extends Boolean>, Continuation<? super Boolean>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super PairingNotice> flowCollector, Pair<? extends PairingNotice, ? extends Boolean> pair, Continuation<? super Boolean> continuation) {
            return invoke2(flowCollector, (Pair<? extends PairingNotice, Boolean>) pair, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super PairingNotice> flowCollector, Pair<? extends PairingNotice, Boolean> pair, Continuation<? super Boolean> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = pair;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Pair pair2 = (Pair) this.L$1;
                this.L$0 = pair2;
                this.label = 1;
                if (flowCollector.emit(pair2.getFirst(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = pair2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pair = (Pair) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(!((Boolean) pair.getSecond()).booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: PairingCoordinator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", HistoryRead.NOTICE, "Lcom/wangzan101/mika/cap/phone/setup/PairingNotice;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.cap.phone.setup.PairingCoordinator$begin$1$notices$1$4", f = "PairingCoordinator.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<PairingNotice, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PairingCoordinator this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(PairingCoordinator pairingCoordinator, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.this$0 = pairingCoordinator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PairingNotice pairingNotice, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(pairingNotice, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PairingNotice pairingNotice = (PairingNotice) this.L$0;
                if (pairingNotice != null) {
                    PairingCoordinator pairingCoordinator = this.this$0;
                    this.label = 1;
                    if (pairingCoordinator.post(pairingNotice, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
