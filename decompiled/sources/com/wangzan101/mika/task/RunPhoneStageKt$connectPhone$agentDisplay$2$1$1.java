package com.wangzan101.mika.task;

import android.graphics.Bitmap;
import com.wangzan101.mika.cap.phone.display.AgentDisplay;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: RunPhoneStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$1", f = "RunPhoneStage.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
final class RunPhoneStageKt$connectPhone$agentDisplay$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RunAssembly $a;
    final /* synthetic */ AgentDisplay $d;
    final /* synthetic */ RunAssembly $dispatcher$delegate;
    final /* synthetic */ TaskRun $this_connectPhone;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunPhoneStageKt$connectPhone$agentDisplay$2$1$1(AgentDisplay agentDisplay, TaskRun taskRun, RunAssembly runAssembly, RunAssembly runAssembly2, Continuation<? super RunPhoneStageKt$connectPhone$agentDisplay$2$1$1> continuation) {
        super(2, continuation);
        this.$d = agentDisplay;
        this.$this_connectPhone = taskRun;
        this.$dispatcher$delegate = runAssembly;
        this.$a = runAssembly2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RunPhoneStageKt$connectPhone$agentDisplay$2$1$1(this.$d, this.$this_connectPhone, this.$dispatcher$delegate, this.$a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RunPhoneStageKt$connectPhone$agentDisplay$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "", "frame", "shown"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$1", f = "RunPhoneStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<Bitmap, Boolean, Continuation<? super Pair<? extends Bitmap, ? extends Boolean>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(Bitmap bitmap, boolean z, Continuation<? super Pair<Bitmap, Boolean>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = bitmap;
            anonymousClass1.Z$0 = z;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Bitmap bitmap, Boolean bool, Continuation<? super Pair<? extends Bitmap, ? extends Boolean>> continuation) {
            return invoke(bitmap, bool.booleanValue(), (Continuation<? super Pair<Bitmap, Boolean>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return TuplesKt.to((Bitmap) this.L$0, Boxing.boxBoolean(this.Z$0));
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunPhoneStage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2<T> implements FlowCollector {
        final /* synthetic */ RunAssembly $a;
        final /* synthetic */ RunAssembly $dispatcher$delegate;
        final /* synthetic */ TaskRun $this_connectPhone;

        AnonymousClass2(TaskRun taskRun, RunAssembly runAssembly, RunAssembly runAssembly2) {
            this.$this_connectPhone = taskRun;
            this.$dispatcher$delegate = runAssembly;
            this.$a = runAssembly2;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((Pair<Bitmap, Boolean>) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object emit(Pair<Bitmap, Boolean> pair, Continuation<? super Unit> continuation) {
            RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1 runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1;
            boolean zBooleanValue;
            Bitmap bitmap;
            if (continuation instanceof RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1) {
                runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1 = (RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1) continuation;
                if ((runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.label & Integer.MIN_VALUE) != 0) {
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.label -= Integer.MIN_VALUE;
                } else {
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1 = new RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1(this, continuation);
                }
            } else {
                runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1 = new RunPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1(this, continuation);
            }
            Object obj = runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapComponent1 = pair.component1();
                zBooleanValue = pair.component2().booleanValue();
                ToolDispatcher dispatcher = this.$dispatcher$delegate.getDispatcher();
                if (!Intrinsics.areEqual(dispatcher != null ? dispatcher.getSurface() : null, "web")) {
                    RunAssembly runAssembly = this.$a;
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.L$0 = bitmapComponent1;
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.Z$0 = zBooleanValue;
                    runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.label = 1;
                    Object objPreviewAllowed = runAssembly.previewAllowed(runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1);
                    if (objPreviewAllowed == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bitmap = bitmapComponent1;
                    obj = objPreviewAllowed;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zBooleanValue = runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.Z$0;
            bitmap = (Bitmap) runPhoneStageKt$connectPhone$agentDisplay$2$1$1$2$emit$1.L$0;
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                bitmap = null;
            }
            ToolDispatcher dispatcher2 = this.$dispatcher$delegate.getDispatcher();
            if (!Intrinsics.areEqual(dispatcher2 != null ? dispatcher2.getSurface() : null, "web")) {
                this.$this_connectPhone.getRunState().get_frames$app_release().setValue(bitmap);
                this.$this_connectPhone.getRunState().get_phoneFrames$app_release().setValue(zBooleanValue ? bitmap : null);
            }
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
            if (FlowKt.combine(this.$d.getFrames(), this.$this_connectPhone.getRunState().get_appShown$app_release().getFlow(), new AnonymousClass1(null)).collect(new AnonymousClass2(this.$this_connectPhone, this.$dispatcher$delegate, this.$a), this) == coroutine_suspended) {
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
}
