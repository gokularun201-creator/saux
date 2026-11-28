package com.wangzan101.mika.chat.ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DeskChatOps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "child"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.chat.ui.DeskChatOps$sendFiles$2$result$1", f = "DeskChatOps.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
final class DeskChatOps$sendFiles$2$result$1 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {
    final /* synthetic */ List<Pair<String, Long>> $files;
    final /* synthetic */ String $text;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DeskChatOps this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DeskChatOps$sendFiles$2$result$1(DeskChatOps deskChatOps, List<Pair<String, Long>> list, String str, Continuation<? super DeskChatOps$sendFiles$2$result$1> continuation) {
        super(2, continuation);
        this.this$0 = deskChatOps;
        this.$files = list;
        this.$text = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DeskChatOps$sendFiles$2$result$1 deskChatOps$sendFiles$2$result$1 = new DeskChatOps$sendFiles$2$result$1(this.this$0, this.$files, this.$text, continuation);
        deskChatOps$sendFiles$2$result$1.L$0 = obj;
        return deskChatOps$sendFiles$2$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super String> continuation) {
        return ((DeskChatOps$sendFiles$2$result$1) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str = (String) this.L$0;
            this.label = 1;
            obj = this.this$0.copyFiles(str, this.$files, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<Pair<String, Long>> list = (List) obj;
        if (list == null) {
            return null;
        }
        return ChatReduce.INSTANCE.withAttachments$app_release(this.$text, list);
    }
}
