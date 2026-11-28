package com.wangzan101.mika.personal;

import android.graphics.Bitmap;
import androidx.exifinterface.media.ExifInterface;
import com.wangzan101.mika.task.TaskRun;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n¨\u0006\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$phonePreview$$inlined$flatMapLatest$1", f = "PersonalRuntime.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
public final class PersonalRuntime$phonePreview$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<FlowCollector<? super PersonalPhonePreview>, List<? extends TaskRun>, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $conversationIds$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersonalRuntime$phonePreview$$inlined$flatMapLatest$1(Continuation continuation, List list) {
        super(3, continuation);
        this.$conversationIds$inlined = list;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super PersonalPhonePreview> flowCollector, List<? extends TaskRun> list, Continuation<? super Unit> continuation) {
        PersonalRuntime$phonePreview$$inlined$flatMapLatest$1 personalRuntime$phonePreview$$inlined$flatMapLatest$1 = new PersonalRuntime$phonePreview$$inlined$flatMapLatest$1(continuation, this.$conversationIds$inlined);
        personalRuntime$phonePreview$$inlined$flatMapLatest$1.L$0 = flowCollector;
        personalRuntime$phonePreview$$inlined$flatMapLatest$1.L$1 = list;
        return personalRuntime$phonePreview$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow<PersonalPhonePreview> flowFlowOf;
        Object next;
        StateFlow<Bitmap> phoneFrames;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            PersonalRuntime$phonePreview$$inlined$flatMapLatest$1 personalRuntime$phonePreview$$inlined$flatMapLatest$1 = this;
            List list = (List) this.L$1;
            List list2 = this.$conversationIds$inlined;
            ArrayList arrayList = new ArrayList();
            Iterator it = list2.iterator();
            while (true) {
                Flow<PersonalPhonePreview> flow = null;
                if (!it.hasNext()) {
                    break;
                }
                final String str = (String) it.next();
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), str));
                TaskRun taskRun = (TaskRun) next;
                if (taskRun != null && (phoneFrames = taskRun.getPhoneFrames()) != null) {
                    final StateFlow<Bitmap> stateFlow = phoneFrames;
                    flow = new Flow<PersonalPhonePreview>() { // from class: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$lambda$5$$inlined$map$1

                        /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$lambda$5$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ String $id$inlined;
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$lambda$5$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$lambda$5$$inlined$map$1$2", f = "PersonalRuntime.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector, String str) {
                                this.$this_unsafeFlow = flowCollector;
                                this.$id$inlined = str;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label -= Integer.MIN_VALUE;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = anonymousClass1.label;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    Bitmap bitmap = (Bitmap) obj;
                                    PersonalPhonePreview personalPhonePreview = bitmap != null ? new PersonalPhonePreview(this.$id$inlined, bitmap) : null;
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(personalPhonePreview, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj2);
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super PersonalPhonePreview> flowCollector2, Continuation continuation) {
                            Object objCollect = stateFlow.collect(new AnonymousClass2(flowCollector2, str), continuation);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                }
                if (flow != null) {
                    arrayList.add(flow);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                flowFlowOf = FlowKt.flowOf((Object) null);
            } else {
                final Flow[] flowArr = (Flow[]) CollectionsKt.toList(arrayList2).toArray(new Flow[0]);
                flowFlowOf = new Flow<PersonalPhonePreview>() { // from class: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$$inlined$combine$1

                    /* JADX INFO: renamed from: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$$inlined$combine$1$3, reason: invalid class name */
                    /* JADX INFO: compiled from: Zip.kt */
                    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$$inlined$combine$1$3", f = "PersonalRuntime.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
                    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super PersonalPhonePreview>, PersonalPhonePreview[], Continuation<? super Unit>, Object> {
                        private /* synthetic */ Object L$0;
                        /* synthetic */ Object L$1;
                        int label;

                        public AnonymousClass3(Continuation continuation) {
                            super(3, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(FlowCollector<? super PersonalPhonePreview> flowCollector, PersonalPhonePreview[] personalPhonePreviewArr, Continuation<? super Unit> continuation) {
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                            anonymousClass3.L$0 = flowCollector;
                            anonymousClass3.L$1 = personalPhonePreviewArr;
                            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            PersonalPhonePreview personalPhonePreview;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                FlowCollector flowCollector = (FlowCollector) this.L$0;
                                AnonymousClass3 anonymousClass3 = this;
                                PersonalPhonePreview[] personalPhonePreviewArr = (PersonalPhonePreview[]) ((Object[]) this.L$1);
                                int length = personalPhonePreviewArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        personalPhonePreview = null;
                                        break;
                                    }
                                    personalPhonePreview = personalPhonePreviewArr[i2];
                                    if (personalPhonePreview != null) {
                                        break;
                                    }
                                    i2++;
                                }
                                this.label = 1;
                                if (flowCollector.emit(personalPhonePreview, anonymousClass3) == coroutine_suspended) {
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

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super PersonalPhonePreview> flowCollector2, Continuation continuation) {
                        Flow[] flowArr2 = flowArr;
                        final Flow[] flowArr3 = flowArr;
                        Object objCombineInternal = CombineKt.combineInternal(flowCollector2, flowArr2, new Function0<PersonalPhonePreview[]>() { // from class: com.wangzan101.mika.personal.PersonalRuntime$phonePreview$lambda$8$$inlined$combine$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final PersonalPhonePreview[] invoke() {
                                return new PersonalPhonePreview[flowArr3.length];
                            }
                        }, new AnonymousClass3(null), continuation);
                        return objCombineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCombineInternal : Unit.INSTANCE;
                    }
                };
            }
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, personalRuntime$phonePreview$$inlined$flatMapLatest$1) == coroutine_suspended) {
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
