package com.wangzan101.mika.core.agent;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.cap.phone.shell.AppsAfterTask;
import com.wangzan101.mika.cap.phone.shell.MainScreenWatch;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.safety.verify.AnswerSource;
import com.wangzan101.mika.core.safety.verify.AnswerSources;
import com.wangzan101.mika.core.safety.verify.Criteria;
import com.wangzan101.mika.core.safety.verify.CriterionCheck;
import com.wangzan101.mika.core.safety.verify.Evidence;
import com.wangzan101.mika.core.safety.verify.Grounding;
import com.wangzan101.mika.core.safety.verify.Verdict;
import com.wangzan101.mika.core.safety.verify.Verification;
import com.wangzan101.mika.core.safety.verify.Verifier;
import com.wangzan101.mika.core.screen.observation.ObservationKt;
import com.wangzan101.mika.core.tool.ToolDispatcher;
import com.wangzan101.mika.task.TaskService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: AnswerReview.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001'B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ>\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00100\u0016H\u0086@¢\u0006\u0002\u0010\u0018Jd\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00100\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0086@¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u0013H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/wangzan101/mika/core/agent/AnswerReview;", "", "tools", "Lcom/wangzan101/mika/core/tool/ToolDispatcher;", "verifier", "Lcom/wangzan101/mika/core/safety/verify/Verifier;", "emit", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/run/record/RunEvent;", "", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "<init>", "(Lcom/wangzan101/mika/core/tool/ToolDispatcher;Lcom/wangzan101/mika/core/safety/verify/Verifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "sourcesOnly", "", "Lcom/wangzan101/mika/core/safety/verify/AnswerSource;", TaskService.EXTRA_GOAL, "", TaskService.EXTRA_ANSWER, "media", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "review", "Lcom/wangzan101/mika/core/agent/AnswerReview$Review;", "step", "facts", "Lcom/wangzan101/mika/core/agent/ReviewFacts;", "earlierGoals", "verifying", "(Ljava/lang/String;Ljava/lang/String;ILcom/wangzan101/mika/core/agent/ReviewFacts;Ljava/util/List;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detail", "s", "detailOf", "Lkotlinx/serialization/json/JsonObject;", "v", "Lcom/wangzan101/mika/core/safety/verify/Verification;", "Review", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerReview {
    private final Function1<RunEvent, Unit> emit;
    private final Function0<Long> now;
    private final ToolDispatcher tools;
    private final Verifier verifier;

    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Verdict.values().length];
            try {
                iArr[Verdict.Pass.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Verdict.Fail.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Verdict.CannotVerify.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AnswerReview$review$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AnswerReview", f = "AnswerReview.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2}, l = {66, 76, 77}, m = "review", n = {TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "facts", "earlierGoals", "media", "verifying", "v", "step", TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "facts", "earlierGoals", "v", "sources", "gaps", "step", "sources", "gaps", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerReview.this.review(null, null, 0, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.core.agent.AnswerReview$sourcesOnly$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.core.agent.AnswerReview", f = "AnswerReview.kt", i = {0, 0, 0}, l = {45}, m = "sourcesOnly", n = {TaskService.EXTRA_GOAL, TaskService.EXTRA_ANSWER, "media"}, s = {"L$0", "L$1", "L$2"})
    static final class C12441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12441(Continuation<? super C12441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnswerReview.this.sourcesOnly(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AnswerReview(ToolDispatcher tools, Verifier verifier, Function1<? super RunEvent, Unit> emit, Function0<Long> now) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(now, "now");
        this.tools = tools;
        this.verifier = verifier;
        this.emit = emit;
        this.now = now;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object sourcesOnly(String str, String str2, Map<Integer, ? extends List<Integer>> map, Continuation<? super List<AnswerSource>> continuation) {
        C12441 c12441;
        AnswerSources answerSources;
        if (continuation instanceof C12441) {
            c12441 = (C12441) continuation;
            if ((c12441.label & Integer.MIN_VALUE) != 0) {
                c12441.label -= Integer.MIN_VALUE;
            } else {
                c12441 = new C12441(continuation);
            }
        } else {
            c12441 = new C12441(continuation);
        }
        C12441 c12442 = c12441;
        Object obj = c12442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c12442.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnswerSources answerSources2 = AnswerSources.INSTANCE;
            ToolDispatcher toolDispatcher = this.tools;
            c12442.L$0 = str;
            c12442.L$1 = str2;
            c12442.L$2 = map;
            c12442.L$3 = answerSources2;
            c12442.label = 1;
            Object objEvidence$default = ToolDispatcher.evidence$default(toolDispatcher, false, false, c12442, 1, null);
            if (objEvidence$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objEvidence$default;
            answerSources = answerSources2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            answerSources = (AnswerSources) c12442.L$3;
            map = (Map) c12442.L$2;
            str2 = (String) c12442.L$1;
            str = (String) c12442.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return answerSources.of(((Evidence) obj).getLedger(), str, str2, map);
    }

    /* JADX INFO: compiled from: AnswerReview.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001Bc\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/wangzan101/mika/core/agent/AnswerReview$Review;", "", "gaps", "", "", "objections", "sources", "Lcom/wangzan101/mika/core/safety/verify/AnswerSource;", "reviewed", "", "verified", AppsAfterTask.KEY_NOTE, "verdict", "Lcom/wangzan101/mika/core/safety/verify/Verdict;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Lcom/wangzan101/mika/core/safety/verify/Verdict;)V", "getGaps", "()Ljava/util/List;", "getObjections", "getSources", "getReviewed", "()Z", "getVerified", "getNote", "()Ljava/lang/String;", "getVerdict", "()Lcom/wangzan101/mika/core/safety/verify/Verdict;", "unconfirmed", "getUnconfirmed", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Review {
        private final List<String> gaps;
        private final String note;
        private final List<String> objections;
        private final boolean reviewed;
        private final List<AnswerSource> sources;
        private final Verdict verdict;
        private final boolean verified;

        public Review() {
            this(null, null, null, false, false, null, null, 127, null);
        }

        public Review(List<String> gaps, List<String> objections, List<AnswerSource> sources, boolean z, boolean z2, String str, Verdict verdict) {
            Intrinsics.checkNotNullParameter(gaps, "gaps");
            Intrinsics.checkNotNullParameter(objections, "objections");
            Intrinsics.checkNotNullParameter(sources, "sources");
            this.gaps = gaps;
            this.objections = objections;
            this.sources = sources;
            this.reviewed = z;
            this.verified = z2;
            this.note = str;
            this.verdict = verdict;
        }

        public /* synthetic */ Review(List list, List list2, List list3, boolean z, boolean z2, String str, Verdict verdict, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : str, (i & 64) != 0 ? null : verdict);
        }

        public final List<String> getGaps() {
            return this.gaps;
        }

        public final List<String> getObjections() {
            return this.objections;
        }

        public final List<AnswerSource> getSources() {
            return this.sources;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getReviewed() {
            return this.reviewed;
        }

        public final Verdict getVerdict() {
            return this.verdict;
        }

        public final boolean getVerified() {
            return this.verified;
        }

        public final List<String> getUnconfirmed() {
            return CollectionsKt.distinct(CollectionsKt.plus((Collection) this.gaps, (Iterable) this.objections));
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x028e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x028f  */
    /* JADX WARN: Code duplicated, block: B:71:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:75:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:76:0x030e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0314  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x032f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0358  */
    /* JADX WARN: Code duplicated, block: B:88:0x033e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0329 A[SYNTHETIC] */
    public final Object review(String str, String str2, int i, ReviewFacts reviewFacts, List<String> list, Map<Integer, ? extends List<Integer>> map, Function0<Unit> function0, Continuation<? super Review> continuation) {
        AnonymousClass1 anonymousClass1;
        String str3;
        String str4;
        List<String> list2;
        Map<Integer, ? extends List<Integer>> map2;
        Function0<Unit> function1;
        Verifier verifier;
        ReviewFacts reviewFacts2;
        int i2;
        List<AnswerSource> listOf;
        List listDistinct;
        ReviewFacts reviewFacts3;
        List<String> list3;
        Object obj;
        List<AnswerSource> list4;
        Verification verification;
        int i3;
        ArrayList arrayList;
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
        Object objEvidence$default = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = anonymousClass1.I$0;
                verifier = (Verifier) anonymousClass1.L$6;
                function1 = (Function0) anonymousClass1.L$5;
                map2 = (Map) anonymousClass1.L$4;
                list2 = (List) anonymousClass1.L$3;
                reviewFacts2 = (ReviewFacts) anonymousClass1.L$2;
                String str5 = (String) anonymousClass1.L$1;
                String str6 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objEvidence$default);
                str4 = str5;
                str3 = str6;
            } else if (i4 == 2) {
                i2 = anonymousClass1.I$0;
                List list5 = (List) anonymousClass1.L$6;
                List<AnswerSource> list6 = (List) anonymousClass1.L$5;
                Verifier verifier2 = (Verifier) anonymousClass1.L$4;
                list3 = (List) anonymousClass1.L$3;
                reviewFacts3 = (ReviewFacts) anonymousClass1.L$2;
                String str7 = (String) anonymousClass1.L$1;
                String str8 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objEvidence$default);
                listDistinct = list5;
                verifier = verifier2;
                listOf = list6;
                obj = coroutine_suspended;
                str4 = str7;
                str3 = str8;
                Criteria criteriaOf = Criteria.INSTANCE.of(str3, reviewFacts3.getOutward());
                anonymousClass1.L$0 = listOf;
                anonymousClass1.L$1 = listDistinct;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.I$0 = i2;
                anonymousClass1.label = 3;
                objEvidence$default = verifier.verify(str3, criteriaOf, str4, (Evidence) objEvidence$default, list3, anonymousClass1);
                if (objEvidence$default == obj) {
                    return obj;
                }
                list4 = listOf;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = anonymousClass1.I$0;
                List list7 = (List) anonymousClass1.L$1;
                List<AnswerSource> list8 = (List) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objEvidence$default);
                list4 = list8;
                listDistinct = list7;
            }
            verification = (Verification) objEvidence$default;
            this.emit.invoke(new RunEvent.Verifier(this.now.invoke().longValue(), verification.getVerdict().getWire(), RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(detailOf(verification).toString())), Boxing.boxInt(i2)));
            i3 = WhenMappings.$EnumSwitchMapping$0[verification.getVerdict().ordinal()];
            if (i3 != 1) {
                return new Review(null, null, list4, false, false, null, verification.getVerdict(), 59, null);
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    return new Review(CollectionsKt.distinct(CollectionsKt.plus((Collection) listDistinct, (Iterable) verification.getNotFound())), null, list4, false, false, verification.getReason(), verification.getVerdict(), 10, null);
                }
                throw new NoWhenBranchMatchedException();
            }
            List listListOf = CollectionsKt.listOf(verification.getReason());
            arrayList = new ArrayList();
            for (Object obj2 : listListOf) {
                if (!StringsKt.isBlank((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            return new Review(listDistinct, arrayList, list4, false, false, null, verification.getVerdict(), 40, null);
        }
        ResultKt.throwOnFailure(objEvidence$default);
        if (!reviewFacts.getActed()) {
            return new Review(null, null, null, false, false, null, null, 103, null);
        }
        Verifier verifier3 = this.verifier;
        ToolDispatcher toolDispatcher = this.tools;
        str3 = str;
        anonymousClass1.L$0 = str3;
        str4 = str2;
        anonymousClass1.L$1 = str4;
        anonymousClass1.L$2 = reviewFacts;
        anonymousClass1.L$3 = list;
        anonymousClass1.L$4 = map;
        anonymousClass1.L$5 = function0;
        anonymousClass1.L$6 = verifier3;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 1;
        Object objEvidence$default2 = ToolDispatcher.evidence$default(toolDispatcher, false, false, anonymousClass1, 1, null);
        if (objEvidence$default2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        list2 = list;
        map2 = map;
        function1 = function0;
        verifier = verifier3;
        objEvidence$default = objEvidence$default2;
        reviewFacts2 = reviewFacts;
        i2 = i;
        Evidence evidence = (Evidence) objEvidence$default;
        listOf = AnswerSources.INSTANCE.of(evidence.getLedger(), str3, str4, map2);
        Grounding.Result resultCheck = Grounding.INSTANCE.check(str3, str4, evidence.sources(evidence.getLedger().forAnswer(str3, str4)), evidence.getToday());
        List<Grounding.Claim> unmatched = resultCheck.getUnmatched();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(unmatched, 10));
        Iterator<T> it = unmatched.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Grounding.Claim) it.next()).getText());
        }
        listDistinct = CollectionsKt.distinct(arrayList2);
        boolean z = reviewFacts2.getOutward() || reviewFacts2.getUnreadChange();
        Function1<RunEvent, Unit> function2 = this.emit;
        long jLongValue = this.now.invoke().longValue();
        int size = resultCheck.getClaims().size();
        List list9 = listDistinct;
        List<String> list10 = list2;
        ReviewFacts reviewFacts4 = reviewFacts2;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list9, 10));
        Iterator it2 = list9.iterator();
        while (it2.hasNext()) {
            arrayList3.add(detail((String) it2.next()));
        }
        function2.invoke(new RunEvent.AnswerCheck(jLongValue, i2, size, arrayList3, z));
        boolean z2 = listDistinct.isEmpty() && !resultCheck.getClaims().isEmpty();
        if (!z && listDistinct.isEmpty()) {
            return new Review(null, null, listOf, z2, z2, null, null, 99, null);
        }
        if (verifier == null) {
            return new Review(listDistinct, null, listOf, z2 || !listDistinct.isEmpty(), z2, null, null, 98, null);
        }
        function1.invoke();
        ToolDispatcher toolDispatcher2 = this.tools;
        boolean wantsImage = verifier.getWantsImage();
        anonymousClass1.L$0 = str3;
        anonymousClass1.L$1 = str4;
        reviewFacts3 = reviewFacts4;
        anonymousClass1.L$2 = reviewFacts3;
        list3 = list10;
        anonymousClass1.L$3 = list3;
        anonymousClass1.L$4 = verifier;
        anonymousClass1.L$5 = listOf;
        anonymousClass1.L$6 = listDistinct;
        anonymousClass1.I$0 = i2;
        anonymousClass1.label = 2;
        objEvidence$default = ToolDispatcher.evidence$default(toolDispatcher2, wantsImage, false, anonymousClass1, 2, null);
        obj = coroutine_suspended;
        if (objEvidence$default == obj) {
            return obj;
        }
        Criteria criteriaOf2 = Criteria.INSTANCE.of(str3, reviewFacts3.getOutward());
        anonymousClass1.L$0 = listOf;
        anonymousClass1.L$1 = listDistinct;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.L$5 = null;
        anonymousClass1.L$6 = null;
        anonymousClass1.I$0 = i2;
        anonymousClass1.label = 3;
        objEvidence$default = verifier.verify(str3, criteriaOf2, str4, (Evidence) objEvidence$default, list3, anonymousClass1);
        if (objEvidence$default == obj) {
            return obj;
        }
        list4 = listOf;
        verification = (Verification) objEvidence$default;
        this.emit.invoke(new RunEvent.Verifier(this.now.invoke().longValue(), verification.getVerdict().getWire(), RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(detailOf(verification).toString())), Boxing.boxInt(i2)));
        i3 = WhenMappings.$EnumSwitchMapping$0[verification.getVerdict().ordinal()];
        if (i3 != 1) {
            return new Review(null, null, list4, false, false, null, verification.getVerdict(), 59, null);
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return new Review(CollectionsKt.distinct(CollectionsKt.plus((Collection) listDistinct, (Iterable) verification.getNotFound())), null, list4, false, false, verification.getReason(), verification.getVerdict(), 10, null);
            }
            throw new NoWhenBranchMatchedException();
        }
        List listListOf2 = CollectionsKt.listOf(verification.getReason());
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        return new Review(listDistinct, arrayList, list4, false, false, null, verification.getVerdict(), 40, null);
    }

    private final String detail(String s) {
        return RunEvent.INSTANCE.clip(Redactor.INSTANCE.text(s));
    }

    private final JsonObject detailOf(Verification v) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, HelperHandoff.KEY_REASON, v.getReason());
        String groundedBy = v.getGroundedBy();
        if (groundedBy != null) {
            JsonElementBuildersKt.put(jsonObjectBuilder, "groundedBy", groundedBy);
        }
        if (!v.getNotFound().isEmpty()) {
            List<String> notFound = v.getNotFound();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(notFound, 10));
            Iterator<T> it = notFound.iterator();
            while (it.hasNext()) {
                arrayList.add(JsonElementKt.JsonPrimitive((String) it.next()));
            }
            jsonObjectBuilder.put("notFound", new JsonArray(arrayList));
        }
        List<CriterionCheck> checks = v.getChecks();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(checks, 10));
        for (CriterionCheck criterionCheck : checks) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder2, "criterion", criterionCheck.getCriterion());
            JsonElementBuildersKt.put(jsonObjectBuilder2, NotificationCompat.CATEGORY_STATUS, criterionCheck.getStatus());
            String quote = criterionCheck.getQuote();
            if (quote != null) {
                JsonElementBuildersKt.put(jsonObjectBuilder2, "quote", quote);
            }
            arrayList2.add(jsonObjectBuilder2.build());
        }
        jsonObjectBuilder.put("checks", new JsonArray(arrayList2));
        return jsonObjectBuilder.build();
    }
}
