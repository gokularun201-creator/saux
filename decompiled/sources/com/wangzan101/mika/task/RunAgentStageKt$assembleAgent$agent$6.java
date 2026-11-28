package com.wangzan101.mika.task;

import androidx.appcompat.app.AppCompatDelegate;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.SiteEntry;
import com.wangzan101.mika.cap.web.SiteRegistry;
import com.wangzan101.mika.cap.web.WebSites;
import com.wangzan101.mika.core.learn.knowledge.ChannelFacts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RunAgentStage.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/wangzan101/mika/core/learn/knowledge/ChannelFacts;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$6", f = "RunAgentStage.kt", i = {0}, l = {107, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"registry"}, s = {"L$0"})
final class RunAgentStageKt$assembleAgent$agent$6 extends SuspendLambda implements Function1<Continuation<? super ChannelFacts>, Object> {
    final /* synthetic */ List<Pair<String, String>> $apps;
    final /* synthetic */ TaskRun $this_assembleAgent;
    final /* synthetic */ LazyWebPort $web;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RunAgentStageKt$assembleAgent$agent$6(TaskRun taskRun, List<Pair<String, String>> list, LazyWebPort lazyWebPort, Continuation<? super RunAgentStageKt$assembleAgent$agent$6> continuation) {
        super(1, continuation);
        this.$this_assembleAgent = taskRun;
        this.$apps = list;
        this.$web = lazyWebPort;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RunAgentStageKt$assembleAgent$agent$6(this.$this_assembleAgent, this.$apps, this.$web, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ChannelFacts> continuation) {
        return ((RunAgentStageKt$assembleAgent$agent$6) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c9  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SiteRegistry siteRegistryRegistry;
        Set set;
        Object objWithContext;
        Set set2;
        int i;
        Set set3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            siteRegistryRegistry = WebSites.INSTANCE.registry(this.$this_assembleAgent.getService());
            List<Pair<String, String>> list = this.$apps;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((Pair) it.next()).getFirst());
            }
            set = CollectionsKt.toSet(arrayList);
            this.L$0 = siteRegistryRegistry;
            this.L$1 = set;
            this.label = 1;
            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(siteRegistryRegistry, null), this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 == 1) {
                Set set4 = (Set) this.L$1;
                siteRegistryRegistry = (SiteRegistry) this.L$0;
                ResultKt.throwOnFailure(obj);
                objWithContext = obj;
                set = set4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                set2 = (Set) this.L$1;
                set3 = (Set) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return new ChannelFacts(set3, set2, i != 0, (Set) obj);
        }
        set2 = (Set) objWithContext;
        int i3 = this.$web != null ? 1 : 0;
        this.L$0 = set;
        this.L$1 = set2;
        this.I$0 = i3;
        this.label = 2;
        Object objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(siteRegistryRegistry, null), this);
        if (objWithContext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        i = i3;
        Set set5 = set;
        obj = objWithContext2;
        set3 = set5;
        return new ChannelFacts(set3, set2, i != 0, (Set) obj);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$6$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$6$2", f = "RunAgentStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<? extends String>>, Object> {
        final /* synthetic */ SiteRegistry $registry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(SiteRegistry siteRegistry, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$registry = siteRegistry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$registry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Set<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Set<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<SiteEntry> list = this.$registry.list();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((SiteEntry) obj2).getLoggedInByUser()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((SiteEntry) it.next()).getHost());
            }
            return CollectionsKt.toSet(arrayList3);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$6$3, reason: invalid class name */
    /* JADX INFO: compiled from: RunAgentStage.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunAgentStageKt$assembleAgent$agent$6$3", f = "RunAgentStage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<? extends String>>, Object> {
        final /* synthetic */ SiteRegistry $registry;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(SiteRegistry siteRegistry, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$registry = siteRegistry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$registry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Set<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Set<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Set<String>> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$registry.challengedSites();
        }
    }
}
