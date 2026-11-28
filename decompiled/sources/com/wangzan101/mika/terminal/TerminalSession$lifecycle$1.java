package com.wangzan101.mika.terminal;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: TerminalSession.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.terminal.TerminalSession$lifecycle$1", f = "TerminalSession.kt", i = {0, 0}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 114}, m = "invokeSuspend", n = {"revocations", "reader"}, s = {"L$0", "L$1"})
final class TerminalSession$lifecycle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TerminalSession this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TerminalSession$lifecycle$1(TerminalSession terminalSession, Continuation<? super TerminalSession$lifecycle$1> continuation) {
        super(2, continuation);
        this.this$0 = terminalSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TerminalSession$lifecycle$1 terminalSession$lifecycle$1 = new TerminalSession$lifecycle$1(this.this$0, continuation);
        terminalSession$lifecycle$1.L$0 = obj;
        return terminalSession$lifecycle$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TerminalSession$lifecycle$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Job job2;
        Object value;
        TerminalSession.Phase phase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TerminalSession$lifecycle$1$revocations$1(this.this$0, null), 3, null);
                Job jobLaunch$default2 = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getIO(), null, new TerminalSession$lifecycle$1$reader$1(this.this$0, null), 2, null);
                this.L$0 = jobLaunch$default;
                this.L$1 = jobLaunch$default2;
                this.label = 1;
                Object objAwait = this.this$0.shell.getExited().await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch$default2;
                obj = objAwait;
                job2 = jobLaunch$default;
            } else {
                if (i == 1) {
                    job = (Job) this.L$1;
                    job2 = (Job) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.releaseShell();
                return Unit.INSTANCE;
            }
            this.this$0._exitCode.setValue(Boxing.boxInt(((Number) obj).intValue()));
            MutableStateFlow mutableStateFlow = this.this$0._phase;
            TerminalSession terminalSession = this.this$0;
            do {
                value = mutableStateFlow.getValue();
                phase = (TerminalSession.Phase) value;
                if (phase == TerminalSession.Phase.Running) {
                    phase = terminalSession.shell.getRevoked().getValue().booleanValue() ? TerminalSession.Phase.Revoked : TerminalSession.Phase.Exited;
                }
            } while (!mutableStateFlow.compareAndSet(value, phase));
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.releaseShell();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.releaseShell();
            throw th;
        }
    }
}
