package com.wangzan101.mika.core.general;

import com.wangzan101.mika.core.run.ChildRunHost;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.tool.ToolExecution;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpawnAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.general.SpawnAgent$execute$results$1", f = "SpawnAgent.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
final class SpawnAgent$execute$results$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends ToolExecution>>>, Object> {
    final /* synthetic */ String $format;
    final /* synthetic */ List<String> $goals;
    final /* synthetic */ ChildRunHost $host;
    final /* synthetic */ int $limit;
    final /* synthetic */ RunSpec $parent;
    final /* synthetic */ int $steps;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpawnAgent$execute$results$1(List<String> list, RunSpec runSpec, ChildRunHost childRunHost, String str, int i, int i2, Continuation<? super SpawnAgent$execute$results$1> continuation) {
        super(2, continuation);
        this.$goals = list;
        this.$parent = runSpec;
        this.$host = childRunHost;
        this.$format = str;
        this.$steps = i;
        this.$limit = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SpawnAgent$execute$results$1 spawnAgent$execute$results$1 = new SpawnAgent$execute$results$1(this.$goals, this.$parent, this.$host, this.$format, this.$steps, this.$limit, continuation);
        spawnAgent$execute$results$1.L$0 = obj;
        return spawnAgent$execute$results$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends ToolExecution>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Pair<String, ToolExecution>>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<String, ToolExecution>>> continuation) {
        return ((SpawnAgent$execute$results$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        List<String> list = this.$goals;
        RunSpec runSpec = this.$parent;
        ChildRunHost childRunHost = this.$host;
        String str = this.$format;
        int i2 = this.$steps;
        int i3 = this.$limit;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = arrayList;
            arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SpawnAgent$execute$results$1$1$1((String) it.next(), runSpec, childRunHost, str, i2, i3, null), 3, null));
            arrayList = arrayList2;
            i2 = i2;
        }
        this.label = 1;
        Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
        return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
    }
}
