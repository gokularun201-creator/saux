package com.wangzan101.mika.core.personal;

import com.wangzan101.mika.core.model.ChatModel;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PersonalAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.personal.PersonalAgent$compact$summary$1", f = "PersonalAgent.kt", i = {}, l = {249, 250}, m = "invokeSuspend", n = {}, s = {})
final class PersonalAgent$compact$summary$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ ChatModel $client;
    final /* synthetic */ Ref.IntRef $covered;
    final /* synthetic */ StringBuilder $input;
    final /* synthetic */ PersonalState $s;
    int label;
    final /* synthetic */ PersonalAgent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgent$compact$summary$1(Ref.IntRef intRef, PersonalState personalState, PersonalAgent personalAgent, ChatModel chatModel, StringBuilder sb, Continuation<? super PersonalAgent$compact$summary$1> continuation) {
        super(2, continuation);
        this.$covered = intRef;
        this.$s = personalState;
        this.this$0 = personalAgent;
        this.$client = chatModel;
        this.$input = sb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PersonalAgent$compact$summary$1(this.$covered, this.$s, this.this$0, this.$client, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((PersonalAgent$compact$summary$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083 A[ORIG_RETURN, RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (String) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            str = (String) obj;
            if (str != null) {
                return null;
            }
            this.$covered.element++;
            return str;
        }
        ResultKt.throwOnFailure(obj);
        if (this.$covered.element > this.$s.getCovered()) {
            PersonalAgent personalAgent = this.this$0;
            ChatModel chatModel = this.$client;
            String string = this.$input.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.label = 1;
            obj = personalAgent.summarize(chatModel, string, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (String) obj;
        }
        this.label = 2;
        obj = this.this$0.summarizeLongEntry(this.$client, StringsKt.take(this.$s.getSummary(), 7000), this.$s.getMessages().get(this.$covered.element), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        str = (String) obj;
        if (str != null) {
            return null;
        }
        this.$covered.element++;
        return str;
    }
}
