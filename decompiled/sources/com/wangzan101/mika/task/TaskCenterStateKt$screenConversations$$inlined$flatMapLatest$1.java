package com.wangzan101.mika.task;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1", f = "TaskCenterState.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super Set<? extends String>>, List<? extends TaskRun>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super Set<? extends String>> flowCollector, List<? extends TaskRun> list, Continuation<? super Unit> continuation) {
        TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1 taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1 = new TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1(continuation);
        taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1.L$0 = flowCollector;
        taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1.L$1 = list;
        return taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow<Set<? extends String>> flowFlowOf;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            TaskCenterStateKt$screenConversations$$inlined$flatMapLatest$1 taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1 = this;
            List list = (List) this.L$1;
            if (list.isEmpty()) {
                flowFlowOf = FlowKt.flowOf(SetsKt.emptySet());
            } else {
                List<TaskRun> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (TaskRun taskRun : list2) {
                    arrayList.add(FlowKt.combine(taskRun.getDisplayId(), taskRun.getWebOpen(), new TaskCenterStateKt$screenConversations$1$1$1(taskRun, null)));
                }
                final Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList).toArray(new Flow[0]);
                flowFlowOf = new Flow<Set<? extends String>>() { // from class: com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$lambda$4$$inlined$combine$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Set<? extends String>> flowCollector2, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        final Flow[] flowArr3 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector2, flowArr2, new Function0<String[]>() { // from class: com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$lambda$4$$inlined$combine$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final String[] invoke() {
                                return new String[flowArr3.length];
                            }
                        }, new AnonymousClass3(null), continuation);
                        return objCombineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$lambda$4$$inlined$combine$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: Zip.kt */
                    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.task.TaskCenterStateKt$screenConversations$lambda$4$$inlined$combine$1$3", f = "TaskCenterState.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Set<? extends String>>, String[], Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        public AnonymousClass3(Continuation continuation) {
                            super(3, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super Set<? extends String>> flowCollector, String[] strArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = strArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                FlowCollector flowCollector = (FlowCollector) this.L$0;
                                Set set = CollectionsKt.toSet(ArraysKt.filterNotNull((String[]) ((Object[]) this.L$1)));
                                this.label = 1;
                                if (flowCollector.emit(set, this) == coroutine_suspended) {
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
                };
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, taskCenterStateKt$screenConversations$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
