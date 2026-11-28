package com.wangzan101.mika.voice.cascade;

import com.wangzan101.mika.core.frontdesk.ReplyContext;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CascadeVoiceSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.cascade.CascadeVoiceSession$startReply$1$next$1", f = "CascadeVoiceSession.kt", i = {}, l = {347, 349, 351}, m = "invokeSuspend", n = {}, s = {})
final class CascadeVoiceSession$startReply$1$next$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ReplyContext, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Function1<Boolean, Unit> $ended;
    final /* synthetic */ List<Job> $previous;
    final /* synthetic */ Ref.BooleanRef $spoken;
    Object L$0;
    int label;
    final /* synthetic */ CascadeVoiceSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CascadeVoiceSession$startReply$1$next$1(List<? extends Job> list, CascadeVoiceSession cascadeVoiceSession, Function2<? super ReplyContext, ? super Continuation<? super Unit>, ? extends Object> function2, Function1<? super Boolean, Unit> function1, Ref.BooleanRef booleanRef, Continuation<? super CascadeVoiceSession$startReply$1$next$1> continuation) {
        super(2, continuation);
        this.$previous = list;
        this.this$0 = cascadeVoiceSession;
        this.$block = function2;
        this.$ended = function1;
        this.$spoken = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CascadeVoiceSession$startReply$1$next$1(this.$previous, this.this$0, this.$block, this.$ended, this.$spoken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CascadeVoiceSession$startReply$1$next$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f A[Catch: Exception -> 0x0021, CancellationException -> 0x0023, TryCatch #2 {CancellationException -> 0x0023, Exception -> 0x0021, blocks: (B:7:0x0011, B:29:0x0067, B:31:0x006f, B:34:0x0082, B:11:0x001d, B:27:0x0063, B:24:0x0050), top: B:40:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:29:0x0067->B:45:?, LOOP_END, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    it = (Iterator) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$ended != null) {
                        }
                        this.$spoken.element = true;
                        return Unit.INSTANCE;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                while (this.this$0.isAudible()) {
                    this.label = 3;
                    if (DelayKt.delay(this.this$0.chunkMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$spoken.element = true;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            it = this.$previous.iterator();
            while (it.hasNext()) {
                Job job = (Job) it.next();
                this.L$0 = it;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.L$0 = null;
            this.label = 2;
            if (this.this$0.speakReply(this.$block, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (this.$ended != null) {
                while (this.this$0.isAudible()) {
                    this.label = 3;
                    if (DelayKt.delay(this.this$0.chunkMs, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            this.$spoken.element = true;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.this$0.fatal(e2);
        }
        return Unit.INSTANCE;
    }
}
