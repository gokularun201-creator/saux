package com.wangzan101.mika.personal.ui;

import androidx.compose.runtime.ProduceStateScope;
import com.wangzan101.mika.core.personal.PersonalTask;
import com.wangzan101.mika.personal.PersonalRuntime;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: PersonalAgentScreen.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.personal.ui.PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1", f = "PersonalAgentScreen.kt", i = {0, 1}, l = {275, 276}, m = "invokeSuspend", n = {"$this$produceState", "$this$produceState"}, s = {"L$0", "L$0"})
final class PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1 extends SuspendLambda implements Function2<ProduceStateScope<Boolean>, Continuation<? super Unit>, Object> {
    final /* synthetic */ PersonalRuntime $runtime;
    final /* synthetic */ PersonalTask $task;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1(PersonalRuntime personalRuntime, PersonalTask personalTask, Continuation<? super PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1> continuation) {
        super(2, continuation);
        this.$runtime = personalRuntime;
        this.$task = personalTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1 personalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1 = new PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1(this.$runtime, this.$task, continuation);
        personalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1.L$0 = obj;
        return personalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<Boolean> produceStateScope, Continuation<? super Unit> continuation) {
        return ((PersonalAgentScreenKt$PersonalAgentScreen$8$hasReplay$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x007f A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0080 -> B:23:0x0081). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProduceStateScope produceStateScope;
        ProduceStateScope produceStateScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            produceStateScope = (ProduceStateScope) this.L$0;
            this.L$0 = produceStateScope;
            this.L$1 = produceStateScope;
            this.label = 1;
            obj = this.$runtime.replayFrames$app_release(this.$task.getConversationId(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            produceStateScope2 = produceStateScope;
            produceStateScope.setValue(Boxing.boxBoolean(!((Collection) obj).isEmpty()));
            if (!this.$task.getTerminal()) {
                this.L$0 = produceStateScope2;
                this.L$1 = null;
                this.label = 2;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            produceStateScope = produceStateScope2;
        } else if (i == 1) {
            produceStateScope = (ProduceStateScope) this.L$1;
            produceStateScope2 = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            produceStateScope.setValue(Boxing.boxBoolean(!((Collection) obj).isEmpty()));
            if (!this.$task.getTerminal() && !((Boolean) produceStateScope2.getValue()).booleanValue()) {
                this.L$0 = produceStateScope2;
                this.L$1 = null;
                this.label = 2;
                if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            produceStateScope = produceStateScope2;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            produceStateScope = (ProduceStateScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (!this.$task.getTerminal() || ((Boolean) produceStateScope.getValue()).booleanValue()) {
            return Unit.INSTANCE;
        }
        this.L$0 = produceStateScope;
        this.L$1 = produceStateScope;
        this.label = 1;
        obj = this.$runtime.replayFrames$app_release(this.$task.getConversationId(), this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        produceStateScope2 = produceStateScope;
        produceStateScope.setValue(Boxing.boxBoolean(!((Collection) obj).isEmpty()));
        if (!this.$task.getTerminal()) {
            this.L$0 = produceStateScope2;
            this.L$1 = null;
            this.label = 2;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        produceStateScope = produceStateScope2;
        if (!this.$task.getTerminal()) {
        }
        return Unit.INSTANCE;
    }
}
