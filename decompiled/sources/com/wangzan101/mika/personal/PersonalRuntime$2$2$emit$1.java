package com.wangzan101.mika.personal;

import com.wangzan101.mika.task.TaskRun;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: PersonalRuntime.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.PersonalRuntime$2$2", f = "PersonalRuntime.kt", i = {0}, l = {135}, m = "emit", n = {"runs"}, s = {"L$0"})
final class PersonalRuntime$2$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PersonalRuntime.AnonymousClass2.C02112<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PersonalRuntime$2$2$emit$1(PersonalRuntime.AnonymousClass2.C02112<? super T> c02112, Continuation<? super PersonalRuntime$2$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = c02112;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((List<TaskRun>) null, (Continuation<? super Unit>) this);
    }
}
