package com.wangzan101.mika;

import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.task.FollowUpQueue;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MikaApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", HelperHandoff.KEY_PID, ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat$2$31", f = "MikaApp.kt", i = {}, l = {603}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$chat$2$31 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MikaApp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$chat$2$31(MikaApp mikaApp, Continuation<? super MikaApp$chat$2$31> continuation) {
        super(2, continuation);
        this.this$0 = mikaApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MikaApp$chat$2$31 mikaApp$chat$2$31 = new MikaApp$chat$2$31(this.this$0, continuation);
        mikaApp$chat$2$31.L$0 = obj;
        return mikaApp$chat$2$31;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((MikaApp$chat$2$31) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            List<String> listMemberConversationIds = this.this$0.getProjectDeleter().memberConversationIds(str);
            FollowUpQueue followUpQueue = this.this$0.getFollowUpQueue();
            Iterator<T> it = listMemberConversationIds.iterator();
            while (it.hasNext()) {
                followUpQueue.dropConversation((String) it.next());
            }
            this.label = 1;
            if (this.this$0.getProjectDeleter().delete(str, this) == coroutine_suspended) {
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
