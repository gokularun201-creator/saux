package com.wangzan101.mika.voice;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectImplementation;

/* JADX INFO: compiled from: LiveAsr.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.voice.LiveSpeech$runSession$2$3", f = "LiveAsr.kt", i = {0}, l = {323, 252, 252}, m = "invokeSuspend", n = {"sender"}, s = {"L$0"})
final class LiveSpeech$runSession$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ LiveAsrSocket $connection;
    final /* synthetic */ Ref.ObjectRef<LiveAsrUpdate.Text> $text;
    final /* synthetic */ LiveSpeech $this_run;
    private /* synthetic */ Object L$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LiveSpeech$runSession$2$3(LiveSpeech liveSpeech, LiveAsrSocket liveAsrSocket, Ref.ObjectRef<LiveAsrUpdate.Text> objectRef, Continuation<? super LiveSpeech$runSession$2$3> continuation) {
        super(2, continuation);
        this.$this_run = liveSpeech;
        this.$connection = liveAsrSocket;
        this.$text = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LiveSpeech$runSession$2$3 liveSpeech$runSession$2$3 = new LiveSpeech$runSession$2$3(this.$this_run, this.$connection, this.$text, continuation);
        liveSpeech$runSession$2$3.L$0 = obj;
        return liveSpeech$runSession$2$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((LiveSpeech$runSession$2$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00de  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job jobLaunch$default;
        Job job;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                job = (Job) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th) {
                    Job job2 = job;
                    th = th;
                    jobLaunch$default = job2;
                    this.L$0 = th;
                    this.label = 3;
                    if (JobKt.cancelAndJoin(jobLaunch$default, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th;
                }
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    throw th2;
                }
                z = this.Z$0;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(z);
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new LiveSpeech$runSession$2$3$result$1(this.$connection, this.$this_run, this.$text, null), 3, null);
        CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LiveSpeech$runSession$2$3$sender$1(this.$this_run, this.$connection, completableDeferredCompletableDeferred$default, null), 3, null);
        try {
            LiveSpeech liveSpeech = this.$this_run;
            SelectImplementation selectImplementation = new SelectImplementation(get$context());
            SelectImplementation selectImplementation2 = selectImplementation;
            selectImplementation2.invoke(deferredAsync$default.getOnAwait(), new LiveSpeech$runSession$2$3$finalText$1$1(null));
            selectImplementation2.invoke((SelectClause1) completableDeferredCompletableDeferred$default.getOnAwait(), (Function2) new LiveSpeech$runSession$2$3$finalText$1$2(liveSpeech, deferredAsync$default, null));
            this.L$0 = jobLaunch$default;
            this.label = 1;
            Object objDoSelect = selectImplementation.doSelect(this);
            if (objDoSelect == coroutine_suspended) {
                return coroutine_suspended;
            }
            job = jobLaunch$default;
            obj = objDoSelect;
        } catch (Throwable th3) {
            th = th3;
            this.L$0 = th;
            this.label = 3;
            if (JobKt.cancelAndJoin(jobLaunch$default, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw th;
        }
        boolean zFinish = this.$this_run.out.finish(new SpeechEvent.Final((String) obj));
        this.L$0 = null;
        this.Z$0 = zFinish;
        this.label = 2;
        if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        z = zFinish;
        return Boxing.boxBoolean(z);
    }
}
