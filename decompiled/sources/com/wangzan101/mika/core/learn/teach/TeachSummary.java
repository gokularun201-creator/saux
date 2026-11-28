package com.wangzan101.mika.core.learn.teach;

import com.wangzan101.mika.core.learn.knowledge.KnowledgeIndex;
import com.wangzan101.mika.core.learn.skills.PersonalSkill;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TeachSummary.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jd\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u001e\u0010\t\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0086@¢\u0006\u0002\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSummary;", "", "<init>", "()V", "run", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "current", "Lkotlin/Function0;", "", "build", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/wangzan101/mika/core/learn/teach/TeachDraft$Result;", "store", "Lkotlin/Function2;", "", "newId", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Outcome", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TeachSummary {
    public static final TeachSummary INSTANCE = new TeachSummary();

    /* JADX INFO: renamed from: com.wangzan101.mika.core.learn.teach.TeachSummary$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: TeachSummary.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.learn.teach.TeachSummary", f = "TeachSummary.kt", i = {0, 0, 0}, l = {39}, m = "run", n = {"current", "store", "newId"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TeachSummary.this.run(null, null, null, null, this);
        }
    }

    private TeachSummary() {
    }

    /* JADX INFO: compiled from: TeachSummary.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "", "Drafted", "Failed", "Abandoned", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Abandoned;", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Drafted;", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Failed;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Outcome {

        /* JADX INFO: compiled from: TeachSummary.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Drafted;", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "draftId", "", KnowledgeIndex.SKILL, "Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "byModel", "", "<init>", "(Ljava/lang/String;Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;Z)V", "getDraftId", "()Ljava/lang/String;", "getSkill", "()Lcom/wangzan101/mika/core/learn/skills/PersonalSkill;", "getByModel", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Drafted implements Outcome {
            private final boolean byModel;
            private final String draftId;
            private final PersonalSkill skill;

            public static /* synthetic */ Drafted copy$default(Drafted drafted, String str, PersonalSkill personalSkill, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = drafted.draftId;
                }
                if ((i & 2) != 0) {
                    personalSkill = drafted.skill;
                }
                if ((i & 4) != 0) {
                    z = drafted.byModel;
                }
                return drafted.copy(str, personalSkill, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDraftId() {
                return this.draftId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PersonalSkill getSkill() {
                return this.skill;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getByModel() {
                return this.byModel;
            }

            public final Drafted copy(String draftId, PersonalSkill skill, boolean byModel) {
                Intrinsics.checkNotNullParameter(draftId, "draftId");
                Intrinsics.checkNotNullParameter(skill, "skill");
                return new Drafted(draftId, skill, byModel);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Drafted)) {
                    return false;
                }
                Drafted drafted = (Drafted) other;
                return Intrinsics.areEqual(this.draftId, drafted.draftId) && Intrinsics.areEqual(this.skill, drafted.skill) && this.byModel == drafted.byModel;
            }

            public int hashCode() {
                return (((this.draftId.hashCode() * 31) + this.skill.hashCode()) * 31) + Boolean.hashCode(this.byModel);
            }

            public String toString() {
                return "Drafted(draftId=" + this.draftId + ", skill=" + this.skill + ", byModel=" + this.byModel + ")";
            }

            public Drafted(String draftId, PersonalSkill skill, boolean z) {
                Intrinsics.checkNotNullParameter(draftId, "draftId");
                Intrinsics.checkNotNullParameter(skill, "skill");
                this.draftId = draftId;
                this.skill = skill;
                this.byModel = z;
            }

            public final boolean getByModel() {
                return this.byModel;
            }

            public final String getDraftId() {
                return this.draftId;
            }

            public final PersonalSkill getSkill() {
                return this.skill;
            }
        }

        /* JADX INFO: compiled from: TeachSummary.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Failed;", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements Outcome {
            public static final Failed INSTANCE = new Failed();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failed)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1933570003;
            }

            public String toString() {
                return "Failed";
            }

            private Failed() {
            }
        }

        /* JADX INFO: compiled from: TeachSummary.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome$Abandoned;", "Lcom/wangzan101/mika/core/learn/teach/TeachSummary$Outcome;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Abandoned implements Outcome {
            public static final Abandoned INSTANCE = new Abandoned();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Abandoned)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 559271908;
            }

            public String toString() {
                return "Abandoned";
            }

            private Abandoned() {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object run(Function0<Boolean> function0, Function1<? super Continuation<? super TeachDraft.Result>, ? extends Object> function1, Function2<? super String, ? super TeachDraft.Result, Boolean> function2, Function0<String> function3, Continuation<? super Outcome> continuation) {
        AnonymousClass1 anonymousClass1;
        TeachDraft.Result result;
        boolean zBooleanValue;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objInvoke);
                if (!function0.invoke().booleanValue()) {
                    return Outcome.Abandoned.INSTANCE;
                }
                anonymousClass1.L$0 = function0;
                anonymousClass1.L$1 = function2;
                anonymousClass1.L$2 = function3;
                anonymousClass1.label = 1;
                objInvoke = function1.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function3 = (Function0) anonymousClass1.L$2;
                function2 = (Function2) anonymousClass1.L$1;
                function0 = (Function0) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
            }
            result = (TeachDraft.Result) objInvoke;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            result = null;
        }
        if (result == null) {
            return function0.invoke().booleanValue() ? Outcome.Failed.INSTANCE : Outcome.Abandoned.INSTANCE;
        }
        if (!function0.invoke().booleanValue()) {
            return Outcome.Abandoned.INSTANCE;
        }
        String strInvoke = function3.invoke();
        try {
            zBooleanValue = function2.invoke(strInvoke, result).booleanValue();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return new Outcome.Drafted(strInvoke, result.getSkill(), result.getByModel());
        }
        return function0.invoke().booleanValue() ? Outcome.Failed.INSTANCE : Outcome.Abandoned.INSTANCE;
    }
}
