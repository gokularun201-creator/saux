package com.wangzan101.mika.capsule;

import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.task.TaskRun;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$runs$$inlined$flatMapLatest$1", f = "CapsuleController.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class CapsuleController$runs$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CapsuleRun>>, List<? extends TaskRun>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef $previous$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CapsuleController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleController$runs$$inlined$flatMapLatest$1(Continuation continuation, Ref.ObjectRef objectRef, CapsuleController capsuleController) {
        super(3, continuation);
        this.$previous$inlined = objectRef;
        this.this$0 = capsuleController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super List<? extends CapsuleRun>> flowCollector, List<? extends TaskRun> list, Continuation<? super Unit> continuation) {
        CapsuleController$runs$$inlined$flatMapLatest$1 capsuleController$runs$$inlined$flatMapLatest$1 = new CapsuleController$runs$$inlined$flatMapLatest$1(continuation, this.$previous$inlined, this.this$0);
        capsuleController$runs$$inlined$flatMapLatest$1.L$0 = flowCollector;
        capsuleController$runs$$inlined$flatMapLatest$1.L$1 = list;
        return capsuleController$runs$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowCombine;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            CapsuleController$runs$$inlined$flatMapLatest$1 capsuleController$runs$$inlined$flatMapLatest$1 = this;
            ?? r4 = (List) this.L$1;
            Iterable iterable = (Iterable) this.$previous$inlined.element;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                TaskRun taskRun = (TaskRun) obj2;
                Iterable iterable2 = (Iterable) r4;
                if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                    Iterator it = iterable2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((TaskRun) it.next()) == taskRun) {
                            }
                        }
                    }
                }
                if (!TaskService.INSTANCE.isActive$app_release(taskRun.getState().getValue())) {
                    arrayList.add(obj2);
                }
            }
            this.$previous$inlined.element = r4;
            List listPlus = CollectionsKt.plus((Collection) r4, (Iterable) arrayList);
            Set<String> setKeySet = this.this$0.getExchanges$app_release().keySet();
            List<TaskRun> list = listPlus;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TaskRun) it2.next()).getKey());
            }
            setKeySet.retainAll(CollectionsKt.toSet(arrayList2));
            if (listPlus.isEmpty()) {
                flowFlowCombine = FlowKt.flowOf(CollectionsKt.emptyList());
            } else {
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (TaskRun taskRun2 : list) {
                    arrayList3.add(FlowKt.flowCombine(FlowKt.combine(taskRun2.getState(), taskRun2.getTakeoverStage(), taskRun2.getActivities(), taskRun2.getDisplayId(), taskRun2.getWebOpen(), new CapsuleController$runs$1$2$1(taskRun2, this.this$0, null)), taskRun2.getSteers(), new CapsuleController$runs$1$2$2(null)));
                }
                final Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList3).toArray(new Flow[0]);
                flowFlowCombine = FlowKt.flowCombine(new Flow<List<? extends CapsuleRun>>() { // from class: com.wangzan101.mika.capsule.CapsuleController$runs$lambda$10$$inlined$combine$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super List<? extends CapsuleRun>> flowCollector2, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        final Flow[] flowArr3 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector2, flowArr2, new Function0<CapsuleRun[]>() { // from class: com.wangzan101.mika.capsule.CapsuleController$runs$lambda$10$$inlined$combine$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final CapsuleRun[] invoke() {
                                return new CapsuleRun[flowArr3.length];
                            }
                        }, new AnonymousClass3(null), continuation);
                        return objCombineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: com.wangzan101.mika.capsule.CapsuleController$runs$lambda$10$$inlined$combine$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: Zip.kt */
                    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.capsule.CapsuleController$runs$lambda$10$$inlined$combine$1$3", f = "CapsuleController.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CapsuleRun>>, CapsuleRun[], Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        public AnonymousClass3(Continuation continuation) {
                            super(3, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super List<? extends CapsuleRun>> flowCollector, CapsuleRun[] capsuleRunArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = capsuleRunArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                FlowCollector flowCollector = (FlowCollector) this.L$0;
                                List list = ArraysKt.toList((CapsuleRun[]) ((Object[]) this.L$1));
                                this.label = 1;
                                if (flowCollector.emit(list, this) == coroutine_suspended) {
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
                }, this.this$0.getTakeoverQueue().getChanges(), new CapsuleController$runs$1$4(listPlus, this.this$0, null));
                i2 = 1;
            }
            this.label = i2;
            if (FlowKt.emitAll(flowCollector, flowFlowCombine, capsuleController$runs$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
