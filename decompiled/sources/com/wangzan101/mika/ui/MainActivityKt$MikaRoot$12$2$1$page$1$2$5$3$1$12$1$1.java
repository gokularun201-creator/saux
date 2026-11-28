package com.wangzan101.mika.ui;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.core.frontdesk.DeskTaskPhase;
import com.wangzan101.mika.task.TaskRun;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.wangzan101.mika.ui.MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1", f = "MainActivity.kt", i = {}, l = {769}, m = "invokeSuspend", n = {}, s = {})
final class MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MikaApp $app;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $id;
    final /* synthetic */ NavStack $nav;
    final /* synthetic */ DeskTaskPhase $phase;
    final /* synthetic */ MutableState<String> $runId$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1(MikaApp mikaApp, String str, NavStack navStack, DeskTaskPhase deskTaskPhase, Context context, MutableState<String> mutableState, Continuation<? super MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1> continuation) {
        super(2, continuation);
        this.$app = mikaApp;
        this.$id = str;
        this.$nav = navStack;
        this.$phase = deskTaskPhase;
        this.$context = context;
        this.$runId$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1(this.$app, this.$id, this.$nav, this.$phase, this.$context, this.$runId$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String value;
        Object next;
        StateFlow<String> runId;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<TaskRun> value2 = this.$app.getTaskState().getRuns().getValue();
            String str = this.$id;
            Iterator<T> it = value2.iterator();
            do {
                value = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), str));
            TaskRun taskRun = (TaskRun) next;
            if (taskRun != null && (runId = taskRun.getRunId()) != null) {
                value = runId.getValue();
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            DeskTaskPhase deskTaskPhase = this.$phase;
            this.label = 1;
            obj = BuildersKt.withContext(io2, new MainActivityKt$MikaRoot$12$2$1$page$1$2$5$3$1$12$1$1$run$1(deskTaskPhase, value, this.$context, this.$id, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str2 = (String) obj;
        if (str2 == null) {
            this.$app.getChat().openConversation(this.$id);
        } else {
            this.$runId$delegate.setValue(str2);
            this.$nav.push(Route.Run);
        }
        return Unit.INSTANCE;
    }
}
