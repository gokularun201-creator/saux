package com.wangzan101.mika.capsule;

import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: CapsulePreview.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*\b\u0012\u0004\u0012\u0002H\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\n0\t\u001a\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"PREVIEW_FPS", "", "previewFrames", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "", "intervalMs", "", "same", "Lkotlin/Function2;", "", "sameFrame", "a", "Landroid/graphics/Bitmap;", "b", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapsulePreviewKt {
    public static final int PREVIEW_FPS = 5;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean previewFrames$lambda$0(Object a, Object b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return a == b;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsulePreviewKt$previewFrames$2, reason: invalid class name */
    /* JADX INFO: compiled from: CapsulePreview.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsulePreviewKt$previewFrames$2", f = "CapsulePreview.kt", i = {}, l = {18}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $intervalMs;
        final /* synthetic */ Function2<T, T, Boolean> $same;
        final /* synthetic */ Flow<T> $this_previewFrames;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Flow<? extends T> flow, Function2<? super T, ? super T, Boolean> function2, long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_previewFrames = flow;
            this.$same = function2;
            this.$intervalMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_previewFrames, this.$same, this.$intervalMs, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super T> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                this.label = 1;
                if (FlowKt.conflate(this.$this_previewFrames).collect(new AnonymousClass1(objectRef, this.$same, flowCollector, this.$intervalMs), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsulePreviewKt$previewFrames$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CapsulePreview.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass1<T> implements FlowCollector {
            final /* synthetic */ FlowCollector<T> $$this$flow;
            final /* synthetic */ long $intervalMs;
            final /* synthetic */ Ref.ObjectRef<T> $last;
            final /* synthetic */ Function2<T, T, Boolean> $same;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Ref.ObjectRef<T> objectRef, Function2<? super T, ? super T, Boolean> function2, FlowCollector<? super T> flowCollector, long j) {
                this.$last = objectRef;
                this.$same = function2;
                this.$$this$flow = flowCollector;
                this.$intervalMs = j;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                CapsulePreviewKt$previewFrames$2$1$emit$1 capsulePreviewKt$previewFrames$2$1$emit$1;
                if (continuation instanceof CapsulePreviewKt$previewFrames$2$1$emit$1) {
                    capsulePreviewKt$previewFrames$2$1$emit$1 = (CapsulePreviewKt$previewFrames$2$1$emit$1) continuation;
                    if ((capsulePreviewKt$previewFrames$2$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                        capsulePreviewKt$previewFrames$2$1$emit$1.label -= Integer.MIN_VALUE;
                    } else {
                        capsulePreviewKt$previewFrames$2$1$emit$1 = new CapsulePreviewKt$previewFrames$2$1$emit$1(this, continuation);
                    }
                } else {
                    capsulePreviewKt$previewFrames$2$1$emit$1 = new CapsulePreviewKt$previewFrames$2$1$emit$1(this, continuation);
                }
                Object obj = capsulePreviewKt$previewFrames$2$1$emit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = capsulePreviewKt$previewFrames$2$1$emit$1.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    T t2 = this.$last.element;
                    if (t2 != null && (t2 == t || this.$same.invoke(t2, t).booleanValue())) {
                        return Unit.INSTANCE;
                    }
                    this.$last.element = t;
                    FlowCollector<T> flowCollector = this.$$this$flow;
                    capsulePreviewKt$previewFrames$2$1$emit$1.label = 1;
                    if (flowCollector.emit(t, capsulePreviewKt$previewFrames$2$1$emit$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                long j = this.$intervalMs;
                capsulePreviewKt$previewFrames$2$1$emit$1.label = 2;
                if (DelayKt.delay(j, capsulePreviewKt$previewFrames$2$1$emit$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
    }

    public static final <T> Flow<T> previewFrames(Flow<? extends T> flow, long j, Function2<? super T, ? super T, Boolean> same) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(same, "same");
        return FlowKt.flow(new AnonymousClass2(flow, same, j, null));
    }

    public static /* synthetic */ Flow previewFrames$default(Flow flow, long j, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 200;
        }
        if ((i & 2) != 0) {
            function2 = new Function2() { // from class: com.wangzan101.mika.capsule.CapsulePreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Boolean.valueOf(CapsulePreviewKt.previewFrames$lambda$0(obj2, obj3));
                }
            };
        }
        return previewFrames(flow, j, function2);
    }

    public static final boolean sameFrame(Bitmap a, Bitmap b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return a == b || (!a.isRecycled() && !b.isRecycled() && a.getWidth() == b.getWidth() && a.getHeight() == b.getHeight() && a.sameAs(b));
    }
}
