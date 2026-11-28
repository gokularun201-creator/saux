package com.wangzan101.mika.files.ui;

import androidx.compose.runtime.MutableIntState;
import com.wangzan101.mika.task.DeviceImportRecord;
import com.wangzan101.mika.task.DeviceImportStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FileLibraryScreen.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$5$1", f = "FileLibraryScreen.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
final class FileLibraryScreenKt$FileLibraryScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DeviceImportStore $imports;
    final /* synthetic */ MutableIntState $revision$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLibraryScreenKt$FileLibraryScreen$5$1(DeviceImportStore deviceImportStore, MutableIntState mutableIntState, Continuation<? super FileLibraryScreenKt$FileLibraryScreen$5$1> continuation) {
        super(2, continuation);
        this.$imports = deviceImportStore;
        this.$revision$delegate = mutableIntState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileLibraryScreenKt$FileLibraryScreen$5$1(this.$imports, this.$revision$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileLibraryScreenKt$FileLibraryScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$5$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileLibraryScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/wangzan101/mika/task/DeviceImportRecord;", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$5$1$1", f = "FileLibraryScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends DeviceImportRecord>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableIntState $revision$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MutableIntState mutableIntState, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$revision$delegate = mutableIntState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends DeviceImportRecord>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<DeviceImportRecord>>) flowCollector, th, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<DeviceImportRecord>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass1(this.$revision$delegate, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FileLibraryScreenKt.FileLibraryScreen$lambda$20(this.$revision$delegate, FileLibraryScreenKt.FileLibraryScreen$lambda$19(this.$revision$delegate) + 1);
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowM11289catch = FlowKt.m11289catch(this.$imports.recordsFlow(), new AnonymousClass1(this.$revision$delegate, null));
            final MutableIntState mutableIntState = this.$revision$delegate;
            this.label = 1;
            if (flowM11289catch.collect(new FlowCollector() { // from class: com.wangzan101.mika.files.ui.FileLibraryScreenKt$FileLibraryScreen$5$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((List<DeviceImportRecord>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(List<DeviceImportRecord> list, Continuation<? super Unit> continuation) {
                    FileLibraryScreenKt.FileLibraryScreen$lambda$20(mutableIntState, FileLibraryScreenKt.FileLibraryScreen$lambda$19(mutableIntState) + 1);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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
