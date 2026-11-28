package com.wangzan101.mika;

import com.wangzan101.mika.chat.ui.AttachFiles;
import com.wangzan101.mika.chat.ui.PendingAttachment;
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
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/wangzan101/mika/chat/ui/PendingAttachment;", "uris", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.MikaApp$chat$2$20", f = "MikaApp.kt", i = {}, l = {571}, m = "invokeSuspend", n = {}, s = {})
final class MikaApp$chat$2$20 extends SuspendLambda implements Function2<List<? extends String>, Continuation<? super List<? extends PendingAttachment>>, Object> {
    final /* synthetic */ MikaApp $app;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MikaApp$chat$2$20(MikaApp mikaApp, Continuation<? super MikaApp$chat$2$20> continuation) {
        super(2, continuation);
        this.$app = mikaApp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MikaApp$chat$2$20 mikaApp$chat$2$20 = new MikaApp$chat$2$20(this.$app, continuation);
        mikaApp$chat$2$20.L$0 = obj;
        return mikaApp$chat$2$20;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends String> list, Continuation<? super List<? extends PendingAttachment>> continuation) {
        return invoke2((List<String>) list, (Continuation<? super List<PendingAttachment>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<String> list, Continuation<? super List<PendingAttachment>> continuation) {
        return ((MikaApp$chat$2$20) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<String> list = (List) this.L$0;
            this.label = 1;
            obj = AttachFiles.INSTANCE.describe(this.$app, list, this);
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
