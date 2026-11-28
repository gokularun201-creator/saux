package com.wangzan101.mika.task;

import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.learn.skills.PersonalSkills;
import com.wangzan101.mika.core.learn.skills.SkillOutcomes;
import com.wangzan101.mika.core.learn.skills.SkillResult;
import com.wangzan101.mika.core.learn.skills.SkillStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: RunLearning.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunLearning$recordOutcomes$4$next$1", f = "RunLearning.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunLearning$recordOutcomes$4$next$1 extends SuspendLambda implements Function1<Continuation<? super PersonalSkill>, Object> {
    final /* synthetic */ String $name;
    final /* synthetic */ SkillResult $result;
    int label;
    final /* synthetic */ RunLearning this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunLearning$recordOutcomes$4$next$1(RunLearning runLearning, String str, SkillResult skillResult, Continuation<? super RunLearning$recordOutcomes$4$next$1> continuation) {
        super(1, continuation);
        this.this$0 = runLearning;
        this.$name = str;
        this.$result = skillResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunLearning$recordOutcomes$4$next$1(this.this$0, this.$name, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PersonalSkill> continuation) {
        return ((RunLearning$recordOutcomes$4$next$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PersonalSkills personalSkills = this.this$0.skills;
            String str = this.$name;
            final SkillResult skillResult = this.$result;
            return personalSkills.update(str, new Function1() { // from class: com.wangzan101.mika.task.RunLearning$recordOutcomes$4$next$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RunLearning$recordOutcomes$4$next$1.invokeSuspend$lambda$0(skillResult, (PersonalSkill) obj2);
                }
            });
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PersonalSkill invokeSuspend$lambda$0(SkillResult skillResult, PersonalSkill personalSkill) {
        if (personalSkill.getStatus() == SkillStatus.active || personalSkill.getStatus() == SkillStatus.trial) {
            return SkillOutcomes.INSTANCE.record(personalSkill, skillResult, true);
        }
        return null;
    }
}
