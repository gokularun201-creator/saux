package com.wangzan101.mika.task;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.wangzan101.mika.R;
import com.wangzan101.mika.cap.web.KeptPage;
import com.wangzan101.mika.chat.ConversationStore;
import com.wangzan101.mika.chat.SharedFile;
import com.wangzan101.mika.core.agent.Conversation;
import com.wangzan101.mika.core.agent.TaskState;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.cap.web.KeptPageClose;
import com.wangzan101.mika.core.chat.GeneratedAudio;
import com.wangzan101.mika.core.chat.GeneratedPhoto;
import com.wangzan101.mika.core.device.shell.HelperHandoff;
import com.wangzan101.mika.core.remote.RemoteStatus;
import com.wangzan101.mika.i18n.UiTextKt;
import com.wangzan101.mika.memory.MemoryRuntime;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: TaskRunEndOps.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a.\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0000\u001a,\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u001c\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0016\u0010\r\u001a\u00020\u0001*\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0000\u001a\u009e\u0001\u0010\u0015\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00192\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00192\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00192\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u00192\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u00192\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0000¨\u0006#"}, d2 = {"summarizeStop", "", "Lcom/wangzan101/mika/task/TaskService;", "run", "Lcom/wangzan101/mika/task/TaskRun;", "runId", "", "draft", "store", "Lcom/wangzan101/mika/chat/ConversationStore;", "summarizeFailure", HelperHandoff.KEY_REASON, "onRunEnded", "onKeptPage", "page", "Lcom/wangzan101/mika/cap/web/KeptPage;", "keptNotification", "Landroid/app/Notification;", "withKeptState", "Lcom/wangzan101/mika/core/agent/Turn;", "t", "recordTurn", "end", "Lcom/wangzan101/mika/core/agent/TaskState;", "files", "", "Lcom/wangzan101/mika/chat/SharedFile;", "audios", "Lcom/wangzan101/mika/core/chat/GeneratedAudio;", "photos", "Lcom/wangzan101/mika/core/chat/GeneratedPhoto;", "steers", "groups", "interrupted", "finished", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class TaskRunEndOpsKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeStop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TaskRunEndOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeStop$1", f = "TaskRunEndOps.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12, 44}, m = "invokeSuspend", n = {}, s = {})
    static final class C17551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $draft;
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ String $runId;
        final /* synthetic */ ConversationStore $store;
        final /* synthetic */ TaskService $this_summarizeStop;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17551(TaskService taskService, TaskRun taskRun, String str, ConversationStore conversationStore, String str2, Continuation<? super C17551> continuation) {
            super(2, continuation);
            this.$this_summarizeStop = taskService;
            this.$run = taskRun;
            this.$draft = str;
            this.$store = conversationStore;
            this.$runId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17551 c17551 = new C17551(this.$this_summarizeStop, this.$run, this.$draft, this.$store, this.$runId, continuation);
            c17551.L$0 = obj;
            return c17551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C17551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Set<String> value;
            Object objM9749constructorimpl;
            MutableStateFlow<Set<String>> mutableStateFlow;
            String str;
            Set<String> value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        mutableStateFlow = this.$this_summarizeStop.getTaskState$app_release().get_summarizing();
                        str = this.$runId;
                        do {
                            value2 = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value2, SetsKt.minus(value2, str)));
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    TaskRun taskRun = this.$run;
                    String str2 = this.$draft;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    obj = taskRun.stopSummary(str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objM9749constructorimpl = Result.m9749constructorimpl((String) obj);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w("MikaTask", "stop summary failed", thM9752exceptionOrNullimpl);
                }
                if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                    objM9749constructorimpl = null;
                }
                String str3 = (String) objM9749constructorimpl;
                if (str3 != null) {
                    this.label = 2;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new C02751(this.$store, this.$run, this.$runId, str3, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                mutableStateFlow = this.$this_summarizeStop.getTaskState$app_release().get_summarizing();
                str = this.$runId;
                do {
                    value2 = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value2, SetsKt.minus(value2, str)));
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                MutableStateFlow<Set<String>> mutableStateFlow2 = this.$this_summarizeStop.getTaskState$app_release().get_summarizing();
                String str4 = this.$runId;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, SetsKt.minus(value, str4)));
                throw th2;
            }
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeStop$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TaskRunEndOps.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeStop$1$1", f = "TaskRunEndOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ TaskRun $run;
            final /* synthetic */ String $runId;
            final /* synthetic */ ConversationStore $store;
            final /* synthetic */ String $text;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02751(ConversationStore conversationStore, TaskRun taskRun, String str, String str2, Continuation<? super C02751> continuation) {
                super(2, continuation);
                this.$store = conversationStore;
                this.$run = taskRun;
                this.$runId = str;
                this.$text = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02751 c02751 = new C02751(this.$store, this.$run, this.$runId, this.$text, continuation);
                c02751.L$0 = obj;
                return c02751;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
                return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return ((C02751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM9749constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ConversationStore conversationStore = this.$store;
                TaskRun taskRun = this.$run;
                String str = this.$runId;
                final String str2 = this.$text;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    conversationStore.updateTurn(taskRun.getConversationId(), str, new Function1() { // from class: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeStop$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TaskRunEndOpsKt.C17551.C02751.invokeSuspend$lambda$1$lambda$0(str2, (Turn) obj2);
                        }
                    });
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w("MikaTask", "could not save stop summary", thM9752exceptionOrNullimpl);
                }
                return Result.m9748boximpl(objM9749constructorimpl);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Turn invokeSuspend$lambda$1$lambda$0(String str, Turn turn) {
                return turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : str, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : null, (16777213 & 64) != 0 ? turn.usedMemory : null, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null);
            }
        }
    }

    public static final void summarizeStop(TaskService taskService, TaskRun run, String runId, String str, ConversationStore store) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(store, "store");
        BuildersKt__Builders_commonKt.launch$default(MemoryRuntime.INSTANCE.of(taskService).getScope(), store.meter(run.getConversationId()), null, new C17551(taskService, run, str, store, runId, null), 2, null);
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeFailure$1, reason: invalid class name */
    /* JADX INFO: compiled from: TaskRunEndOps.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeFailure$1", f = "TaskRunEndOps.kt", i = {}, l = {57, 59}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $reason;
        final /* synthetic */ TaskRun $run;
        final /* synthetic */ String $runId;
        final /* synthetic */ ConversationStore $store;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(TaskRun taskRun, ConversationStore conversationStore, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$run = taskRun;
            this.$store = conversationStore;
            this.$runId = str;
            this.$reason = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$run, this.$store, this.$runId, this.$reason, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM9749constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    TaskRun taskRun = this.$run;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    obj = taskRun.checkpointSummary(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                objM9749constructorimpl = Result.m9749constructorimpl((String) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
            if (thM9752exceptionOrNullimpl != null) {
                if (thM9752exceptionOrNullimpl instanceof CancellationException) {
                    throw thM9752exceptionOrNullimpl;
                }
                Log.w("MikaTask", "failure summary failed", thM9752exceptionOrNullimpl);
            }
            if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
                objM9749constructorimpl = null;
            }
            String str = (String) objM9749constructorimpl;
            if (str != null) {
                this.label = 2;
                if (BuildersKt.withContext(Dispatchers.getIO(), new C02741(this.$store, this.$run, this.$runId, this.$reason, str, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeFailure$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TaskRunEndOps.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeFailure$1$1", f = "TaskRunEndOps.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C02741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $reason;
            final /* synthetic */ TaskRun $run;
            final /* synthetic */ String $runId;
            final /* synthetic */ ConversationStore $store;
            final /* synthetic */ String $text;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02741(ConversationStore conversationStore, TaskRun taskRun, String str, String str2, String str3, Continuation<? super C02741> continuation) {
                super(2, continuation);
                this.$store = conversationStore;
                this.$run = taskRun;
                this.$runId = str;
                this.$reason = str2;
                this.$text = str3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02741 c02741 = new C02741(this.$store, this.$run, this.$runId, this.$reason, this.$text, continuation);
                c02741.L$0 = obj;
                return c02741;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C02741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM9749constructorimpl;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ConversationStore conversationStore = this.$store;
                TaskRun taskRun = this.$run;
                String str = this.$runId;
                final String str2 = this.$reason;
                final String str3 = this.$text;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    conversationStore.updateTurn(taskRun.getConversationId(), str, new Function1() { // from class: com.wangzan101.mika.task.TaskRunEndOpsKt$summarizeFailure$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TaskRunEndOpsKt.AnonymousClass1.C02741.invokeSuspend$lambda$1$lambda$0(str2, str3, (Turn) obj2);
                        }
                    });
                    objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
                if (thM9752exceptionOrNullimpl != null) {
                    Log.w("MikaTask", "could not save failure summary", thM9752exceptionOrNullimpl);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Turn invokeSuspend$lambda$1$lambda$0(String str, String str2, Turn turn) {
                return turn.copy((16777213 & 1) != 0 ? turn.userText : null, (16777213 & 2) != 0 ? turn.outcome : str + StringUtils.LF + str2, (16777213 & 4) != 0 ? turn.status : null, (16777213 & 8) != 0 ? turn.note : null, (16777213 & 16) != 0 ? turn.runId : null, (16777213 & 32) != 0 ? turn.memoryNotes : null, (16777213 & 64) != 0 ? turn.usedMemory : null, (16777213 & 128) != 0 ? turn.skillNotes : null, (16777213 & 256) != 0 ? turn.unconfirmed : null, (16777213 & 512) != 0 ? turn.result : null, (16777213 & 1024) != 0 ? turn.steers : null, (16777213 & 2048) != 0 ? turn.interruptedReplies : null, (16777213 & 4096) != 0 ? turn.finishedReplies : null, (16777213 & 8192) != 0 ? turn.groups : null, (16777213 & 16384) != 0 ? turn.keptPage : null, (16777213 & 32768) != 0 ? turn.keptPageClosed : null, (16777213 & 65536) != 0 ? turn.audios : null, (16777213 & 131072) != 0 ? turn.photos : null, (16777213 & 262144) != 0 ? turn.atMs : null, (16777213 & 524288) != 0 ? turn.verified : null, (16777213 & 1048576) != 0 ? turn.remoteTaskId : null, (16777213 & 2097152) != 0 ? turn.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn.deskTasks : null, (16777213 & 8388608) != 0 ? turn.callId : null);
            }
        }
    }

    public static final void summarizeFailure(TaskService taskService, TaskRun run, String runId, String reason, ConversationStore store) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(runId, "runId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(store, "store");
        BuildersKt__Builders_commonKt.launch$default(MemoryRuntime.INSTANCE.of(taskService).getScope(), null, null, new AnonymousClass1(run, store, runId, reason, null), 3, null);
    }

    public static final void onRunEnded(TaskService taskService, TaskRun run, ConversationStore store) {
        TaskRun taskRun;
        Object next;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(store, "store");
        int i = 0;
        boolean z = taskService.getTaskState$app_release().getShownRun() == run;
        List<TaskRun> listOnEnded = taskService.getCenter$app_release().onEnded(run);
        WakeLockPort wakeHandoff$app_release = run.getWakeHandoff();
        if (wakeHandoff$app_release != null) {
            run.setWakeHandoff$app_release(null);
            TaskRun taskRun2 = (TaskRun) CollectionsKt.firstOrNull((List) listOnEnded);
            if (taskRun2 != null) {
                taskRun2.setWakeHandoff$app_release(wakeHandoff$app_release);
            } else {
                wakeHandoff$app_release.release();
            }
        }
        taskService.publishRuns$app_release();
        if (z) {
            Iterator<T> it = listOnEnded.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((TaskRun) next).getConversationId(), run.getConversationId()));
            TaskRun taskRun3 = (TaskRun) next;
            if (taskRun3 != null) {
                taskRun3.show();
            }
        }
        List<QueuedFollowUp> listTakeReady = taskService.getCenter$app_release().takeReady(run.getConversationId());
        if (taskService.getCenter$app_release().runs().isEmpty()) {
            if (listTakeReady.isEmpty()) {
                KeptPage value = taskService.getKeeper$app_release().getPage().getValue();
                if (value != null) {
                    synchronized (taskService.getNotifyLock()) {
                        taskService.startForeground(4, keptNotification(taskService, value));
                        ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(1, run));
                        Unit unit = Unit.INSTANCE;
                    }
                    taskService.setForeground$app_release(null);
                    taskService.getTaskState$app_release().get_busy().setValue(false);
                    return;
                }
                if (taskService.getWorkflowStarts().get() > 0) {
                    taskService.setForeground$app_release(null);
                    taskService.getTaskState$app_release().get_busy().setValue(false);
                    TaskLaunchOpsKt.keepForeground(taskService);
                    return;
                } else {
                    taskService.stopForeground(1);
                    int lastStartId = taskService.getLastStartId();
                    taskService.getTaskState$app_release().get_busy().setValue(false);
                    taskService.stopSelf(lastStartId);
                    return;
                }
            }
            Iterator<T> it2 = listTakeReady.iterator();
            while (it2.hasNext()) {
                TaskQueueOpsKt.startFollowUp(taskService, (QueuedFollowUp) it2.next());
            }
            return;
        }
        List<TaskRun> list = listOnEnded;
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            ((TaskRun) it3.next()).dequeue();
        }
        if (taskService.getForeground() == run && (taskRun = (TaskRun) CollectionsKt.firstOrNull((List) taskService.getCenter$app_release().running())) != null) {
            taskService.setForeground$app_release(taskRun);
            TaskNotificationsKt.startInForeground(taskService, taskRun, TaskNotificationsKt.progressNotification(taskService, taskRun, taskRun.getState().getValue()));
        }
        synchronized (taskService.getNotifyLock()) {
            ((NotificationManager) taskService.getSystemService(NotificationManager.class)).cancel(taskService.id$app_release(1, run));
            Unit unit2 = Unit.INSTANCE;
        }
        for (TaskRun taskRun4 : list) {
            TaskLaunchOpsKt.launch(taskService, taskRun4, store);
            taskService.refreshNotifications$app_release(taskRun4);
        }
        for (Object obj : taskService.getCenter$app_release().queued()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((TaskRun) obj).queue(i2);
            i = i2;
        }
        Iterator<T> it4 = taskService.getCenter$app_release().running().iterator();
        while (it4.hasNext()) {
            taskService.refreshNotifications$app_release((TaskRun) it4.next());
        }
        Iterator<T> it5 = listTakeReady.iterator();
        while (it5.hasNext()) {
            TaskQueueOpsKt.startFollowUp(taskService, (QueuedFollowUp) it5.next());
        }
    }

    public static final void onKeptPage(TaskService taskService, KeptPage keptPage) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        NotificationManager notificationManager = (NotificationManager) taskService.getSystemService(NotificationManager.class);
        synchronized (taskService.getNotifyLock()) {
            boolean zIsEmpty = taskService.getCenter$app_release().runs().isEmpty();
            if (keptPage != null) {
                if (zIsEmpty && taskService.getForeground() == null) {
                    taskService.startForeground(4, keptNotification(taskService, keptPage));
                } else {
                    notificationManager.notify(4, keptNotification(taskService, keptPage));
                }
                return;
            }
            notificationManager.cancel(4);
            if (zIsEmpty && !taskService.getTaskState$app_release().get_busy().getValue().booleanValue() && taskService.getWorkflowStarts().get() <= 0) {
                taskService.stopForeground(1);
                taskService.stopSelf(taskService.getLastStartId());
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public static final Notification keptNotification(TaskService taskService, KeptPage page) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(page, "page");
        TaskService taskService2 = taskService;
        Notification notificationBuild = new Notification.Builder(taskService2, TaskService.CHANNEL_PROGRESS).setSmallIcon(R.drawable.ic_notification).setContentTitle(UiTextKt.tr(R.string.kept_notif_title, new Object[0])).setContentText(page.getHost()).setOngoing(true).setOnlyAlertOnce(true).setWhen(page.getClosesAt()).setShowWhen(true).setUsesChronometer(true).setChronometerCountDown(true).setContentIntent(TaskNotificationsKt.openApp(taskService, page.getConversationId())).addAction(new Notification.Action.Builder((Icon) null, UiTextKt.tr(R.string.kept_close, new Object[0]), PendingIntent.getService(taskService2, 99, new Intent(taskService2, (Class<?>) TaskService.class).setAction(TaskService.ACTION_CLOSE_KEPT_PAGE), 201326592)).build()).addAction(new Notification.Action.Builder((Icon) null, UiTextKt.tr(R.string.kept_open_chat, new Object[0]), TaskNotificationsKt.openApp(taskService, page.getConversationId())).build()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public static final Turn withKeptState(TaskService taskService, Turn t) {
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(t, "t");
        if (t.getKeptPage() != null && t.getKeptPageClosed() == null) {
            KeptPage value = taskService.getKeeper$app_release().getPage().getValue();
            if (!Intrinsics.areEqual(value != null ? value.getRunId() : null, t.getRunId())) {
                return t.copy((16777213 & 1) != 0 ? t.userText : null, (16777213 & 2) != 0 ? t.outcome : null, (16777213 & 4) != 0 ? t.status : null, (16777213 & 8) != 0 ? t.note : null, (16777213 & 16) != 0 ? t.runId : null, (16777213 & 32) != 0 ? t.memoryNotes : null, (16777213 & 64) != 0 ? t.usedMemory : null, (16777213 & 128) != 0 ? t.skillNotes : null, (16777213 & 256) != 0 ? t.unconfirmed : null, (16777213 & 512) != 0 ? t.result : null, (16777213 & 1024) != 0 ? t.steers : null, (16777213 & 2048) != 0 ? t.interruptedReplies : null, (16777213 & 4096) != 0 ? t.finishedReplies : null, (16777213 & 8192) != 0 ? t.groups : null, (16777213 & 16384) != 0 ? t.keptPage : null, (16777213 & 32768) != 0 ? t.keptPageClosed : KeptPageClose.AppExit.getWire(), (16777213 & 65536) != 0 ? t.audios : null, (16777213 & 131072) != 0 ? t.photos : null, (16777213 & 262144) != 0 ? t.atMs : null, (16777213 & 524288) != 0 ? t.verified : null, (16777213 & 1048576) != 0 ? t.remoteTaskId : null, (16777213 & 2097152) != 0 ? t.outcomeSystemType : null, (16777213 & 4194304) != 0 ? t.deskTasks : null, (16777213 & 8388608) != 0 ? t.callId : null);
            }
        }
        return t;
    }

    public static final void recordTurn(TaskService taskService, ConversationStore store, TaskRun run, TaskState end, String str, List<SharedFile> files, List<GeneratedAudio> audios, List<GeneratedPhoto> photos, List<String> steers, List<String> groups, List<String> interrupted, List<String> finished) {
        Turn turn;
        Turn turn2;
        Object objM9749constructorimpl;
        Turn turnCopy;
        Intrinsics.checkNotNullParameter(taskService, "<this>");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(audios, "audios");
        Intrinsics.checkNotNullParameter(photos, "photos");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(interrupted, "interrupted");
        Intrinsics.checkNotNullParameter(finished, "finished");
        String triggerCondition$app_release = run.getTriggerCondition();
        if (triggerCondition$app_release == null) {
            triggerCondition$app_release = run.getGoal();
        }
        String str2 = triggerCondition$app_release;
        if (end instanceof TaskState.Succeeded) {
            TaskState.Succeeded succeeded = (TaskState.Succeeded) end;
            if (succeeded.getDoubtful()) {
                turn2 = new Turn(str2, succeeded.getAnswer(), "unverified", succeeded.getNote(), null, null, null, null, succeeded.getUnconfirmed(), null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 16252656, null);
                turn = turn2;
            } else {
                String answer = succeeded.getAnswer();
                Boolean boolValueOf = Boolean.valueOf(succeeded.getVerified());
                boolValueOf.booleanValue();
                turn = new Turn(str2, answer, "succeeded", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, succeeded.getReviewed() ? boolValueOf : null, null, null, null, null, 16252920, null);
            }
        } else if (end instanceof TaskState.Failed) {
            turn2 = new Turn(str2, ((TaskState.Failed) end).getReason(), "failed", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777208, null);
            turn = turn2;
        } else if (!Intrinsics.areEqual(end, TaskState.Cancelled.INSTANCE)) {
            return;
        } else {
            turn = new Turn(str2, Conversation.CANCELLED_OUTCOME, RemoteStatus.CANCELLED, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "task_cancelled", null, null, 14680056, null);
        }
        Turn turn3 = turn;
        Turn turnCopy2 = turn3.copy((16777213 & 1) != 0 ? turn3.userText : null, (16777213 & 2) != 0 ? turn3.outcome : null, (16777213 & 4) != 0 ? turn3.status : null, (16777213 & 8) != 0 ? turn3.note : null, (16777213 & 16) != 0 ? turn3.runId : str, (16777213 & 32) != 0 ? turn3.memoryNotes : null, (16777213 & 64) != 0 ? turn3.usedMemory : null, (16777213 & 128) != 0 ? turn3.skillNotes : null, (16777213 & 256) != 0 ? turn3.unconfirmed : null, (16777213 & 512) != 0 ? turn3.result : null, (16777213 & 1024) != 0 ? turn3.steers : steers, (16777213 & 2048) != 0 ? turn3.interruptedReplies : interrupted, (16777213 & 4096) != 0 ? turn3.finishedReplies : finished, (16777213 & 8192) != 0 ? turn3.groups : groups, (16777213 & 16384) != 0 ? turn3.keptPage : null, (16777213 & 32768) != 0 ? turn3.keptPageClosed : null, (16777213 & 65536) != 0 ? turn3.audios : audios, (16777213 & 131072) != 0 ? turn3.photos : photos, (16777213 & 262144) != 0 ? turn3.atMs : null, (16777213 & 524288) != 0 ? turn3.verified : null, (16777213 & 1048576) != 0 ? turn3.remoteTaskId : run.getMcpExternalId(), (16777213 & 2097152) != 0 ? turn3.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turn3.deskTasks : null, (16777213 & 8388608) != 0 ? turn3.callId : null);
        Pair<String, String> pairRecordFor = taskService.getKeeper$app_release().recordFor(str);
        if (pairRecordFor != null && (turnCopy = turnCopy2.copy((16777213 & 1) != 0 ? turnCopy2.userText : null, (16777213 & 2) != 0 ? turnCopy2.outcome : null, (16777213 & 4) != 0 ? turnCopy2.status : null, (16777213 & 8) != 0 ? turnCopy2.note : null, (16777213 & 16) != 0 ? turnCopy2.runId : null, (16777213 & 32) != 0 ? turnCopy2.memoryNotes : null, (16777213 & 64) != 0 ? turnCopy2.usedMemory : null, (16777213 & 128) != 0 ? turnCopy2.skillNotes : null, (16777213 & 256) != 0 ? turnCopy2.unconfirmed : null, (16777213 & 512) != 0 ? turnCopy2.result : null, (16777213 & 1024) != 0 ? turnCopy2.steers : null, (16777213 & 2048) != 0 ? turnCopy2.interruptedReplies : null, (16777213 & 4096) != 0 ? turnCopy2.finishedReplies : null, (16777213 & 8192) != 0 ? turnCopy2.groups : null, (16777213 & 16384) != 0 ? turnCopy2.keptPage : pairRecordFor.component1(), (16777213 & 32768) != 0 ? turnCopy2.keptPageClosed : pairRecordFor.component2(), (16777213 & 65536) != 0 ? turnCopy2.audios : null, (16777213 & 131072) != 0 ? turnCopy2.photos : null, (16777213 & 262144) != 0 ? turnCopy2.atMs : null, (16777213 & 524288) != 0 ? turnCopy2.verified : null, (16777213 & 1048576) != 0 ? turnCopy2.remoteTaskId : null, (16777213 & 2097152) != 0 ? turnCopy2.outcomeSystemType : null, (16777213 & 4194304) != 0 ? turnCopy2.deskTasks : null, (16777213 & 8388608) != 0 ? turnCopy2.callId : null)) != null) {
            turnCopy2 = turnCopy;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            store.append(run.getConversationId(), turnCopy2, files);
            objM9749constructorimpl = Result.m9749constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM9752exceptionOrNullimpl = Result.m9752exceptionOrNullimpl(objM9749constructorimpl);
        if (thM9752exceptionOrNullimpl != null) {
            Log.w("MikaTask", "could not save conversation turn", thM9752exceptionOrNullimpl);
        }
    }
}
