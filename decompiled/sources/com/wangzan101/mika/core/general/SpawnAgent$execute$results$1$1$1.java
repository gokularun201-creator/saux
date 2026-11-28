package com.wangzan101.mika.core.general;

import androidx.core.app.NotificationCompat;
import com.wangzan101.mika.core.run.ChildRunHost;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.screen.observation.Untrusted;
import com.wangzan101.mika.core.tool.ToolExecution;
import com.wangzan101.mika.task.TaskService;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: SpawnAgent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/wangzan101/mika/core/tool/ToolExecution;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.core.general.SpawnAgent$execute$results$1$1$1", f = "SpawnAgent.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
final class SpawnAgent$execute$results$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends ToolExecution>>, Object> {
    final /* synthetic */ String $format;
    final /* synthetic */ String $goal;
    final /* synthetic */ ChildRunHost $host;
    final /* synthetic */ int $limit;
    final /* synthetic */ RunSpec $parent;
    final /* synthetic */ int $steps;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SpawnAgent$execute$results$1$1$1(String str, RunSpec runSpec, ChildRunHost childRunHost, String str2, int i, int i2, Continuation<? super SpawnAgent$execute$results$1$1$1> continuation) {
        super(2, continuation);
        this.$goal = str;
        this.$parent = runSpec;
        this.$host = childRunHost;
        this.$format = str2;
        this.$steps = i;
        this.$limit = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpawnAgent$execute$results$1$1$1(this.$goal, this.$parent, this.$host, this.$format, this.$steps, this.$limit, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends ToolExecution>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, ToolExecution>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, ToolExecution>> continuation) {
        return ((SpawnAgent$execute$results$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ToolExecution toolExecution;
        ?? r0;
        Object objRunOne;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = this.$goal;
                this.L$0 = str2;
                this.L$1 = str2;
                this.label = 1;
                objRunOne = SpawnAgent.INSTANCE.runOne(this.$goal, this.$parent, this.$host, this.$format, this.$steps, this.$limit, true, this);
                if (objRunOne == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
                r2 = str2;
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str3 = (String) this.L$1;
                String str4 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                objRunOne = obj;
                str = str3;
                r2 = str4;
            }
            toolExecution = (ToolExecution) objRunOne;
            r0 = str;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Redactor redactor = Redactor.INSTANCE;
            String message = e2.getMessage();
            if (message == null) {
                message = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
            }
            String strTake = StringsKt.take(redactor.text("子任务起不来: " + message), this.$limit);
            String str5 = this.$goal;
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(jsonObjectBuilder, TaskService.EXTRA_GOAL, StringsKt.take(str5, 200));
            JsonElementBuildersKt.put(jsonObjectBuilder, NotificationCompat.CATEGORY_STATUS, "failed");
            JsonElementBuildersKt.put(jsonObjectBuilder, "error", Untrusted.INSTANCE.wrap(strTake));
            toolExecution = new ToolExecution(jsonObjectBuilder.build(), null, null, null, null, null, null, null, null, null, null, 0L, null, null, 16382, null);
            r0 = r2;
        }
        return TuplesKt.to(r0, toolExecution);
    }
}
