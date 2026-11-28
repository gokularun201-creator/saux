package com.wangzan101.mika.task;

import android.util.Log;
import com.wangzan101.mika.core.learn.replay.Route;
import com.wangzan101.mika.core.learn.replay.RouteRecorder;
import com.wangzan101.mika.core.run.record.RunEvent;
import com.wangzan101.mika.core.tool.ToolIndex;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RunTeardown.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.task.RunTeardown$saveRoute$2", f = "RunTeardown.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class RunTeardown$saveRoute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ List<RunEvent> $events;
    final /* synthetic */ String $goal;
    final /* synthetic */ ToolIndex $tools;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RunTeardown this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    RunTeardown$saveRoute$2(String str, List<? extends RunEvent> list, ToolIndex toolIndex, RunTeardown runTeardown, Continuation<? super RunTeardown$saveRoute$2> continuation) {
        super(2, continuation);
        this.$goal = str;
        this.$events = list;
        this.$tools = toolIndex;
        this.this$0 = runTeardown;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RunTeardown$saveRoute$2 runTeardown$saveRoute$2 = new RunTeardown$saveRoute$2(this.$goal, this.$events, this.$tools, this.this$0, continuation);
        runTeardown$saveRoute$2.L$0 = obj;
        return runTeardown$saveRoute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((RunTeardown$saveRoute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM9749constructorimpl;
        Object objM9749constructorimpl2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$goal;
        List<RunEvent> list = this.$events;
        ToolIndex toolIndex = this.$tools;
        RunTeardown runTeardown = this.this$0;
        try {
            Result.Companion companion = Result.INSTANCE;
            Route routeRecord = RouteRecorder.INSTANCE.record(str, list, System.currentTimeMillis(), toolIndex);
            if (routeRecord != null) {
                List<String> packages = routeRecord.getPackages();
                ArrayList arrayList = new ArrayList();
                for (String str2 : packages) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(runTeardown.service.getPackageManager().getPackageInfo(str2, 0).versionName);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM9749constructorimpl2 = Result.m9749constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m9755isFailureimpl(objM9749constructorimpl2)) {
                        objM9749constructorimpl2 = null;
                    }
                    String str3 = (String) objM9749constructorimpl2;
                    Pair pair = str3 != null ? TuplesKt.to(str2, str3) : null;
                    if (pair != null) {
                        arrayList.add(pair);
                    }
                }
                runTeardown.routeStore.putReplacing(routeRecord.copy((1983 & 1) != 0 ? routeRecord.id : null, (1983 & 2) != 0 ? routeRecord.template : null, (1983 & 4) != 0 ? routeRecord.slots : 0, (1983 & 8) != 0 ? routeRecord.packages : null, (1983 & 16) != 0 ? routeRecord.appVersions : MapsKt.toMap(arrayList), (1983 & 32) != 0 ? routeRecord.steps : null, (1983 & 64) != 0 ? routeRecord.successes : 0, (1983 & 128) != 0 ? routeRecord.consecutiveMisses : 0, (1983 & 256) != 0 ? routeRecord.missStep : null, (1983 & 512) != 0 ? routeRecord.disabled : false, (1983 & 1024) != 0 ? routeRecord.lastUsedMs : 0L));
            }
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "route not saved", thM9752exceptionOrNullimpl);
        }
        return Result.m9748boximpl(objM9749constructorimpl);
    }
}
