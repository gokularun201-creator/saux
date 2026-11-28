package com.wangzan101.mika.core.agent;

import com.wangzan101.mika.core.model.Author;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.Message;
import com.wangzan101.mika.core.model.ModelReply;
import com.wangzan101.mika.core.model.Part;
import com.wangzan101.mika.core.model.Role;
import com.wangzan101.mika.core.prompt.Prompts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TaskStages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.agent.TaskStages$planIfNeeded$raw$1", f = "TaskStages.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
final class TaskStages$planIfNeeded$raw$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ ChatModel $model;
    final /* synthetic */ String $words;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TaskStages$planIfNeeded$raw$1(String str, ChatModel chatModel, Continuation<? super TaskStages$planIfNeeded$raw$1> continuation) {
        super(2, continuation);
        this.$words = str;
        this.$model = chatModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskStages$planIfNeeded$raw$1(this.$words, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((TaskStages$planIfNeeded$raw$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Message message = new Message(Role.User, CollectionsKt.listOf(new Part.Text(this.$words)), Author.User, false, 8, null);
            this.label = 1;
            obj = this.$model.complete(Prompts.INSTANCE.role("task_stages"), CollectionsKt.listOf(message), CollectionsKt.emptyList(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<Part> parts = ((ModelReply) obj).getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : parts) {
            if (obj2 instanceof Part.Text) {
                arrayList.add(obj2);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, new Function1() { // from class: com.wangzan101.mika.core.agent.TaskStages$planIfNeeded$raw$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj3) {
                return TaskStages$planIfNeeded$raw$1.invokeSuspend$lambda$0((Part.Text) obj3);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(Part.Text text) {
        return text.getText();
    }
}
