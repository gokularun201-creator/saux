package com.wangzan101.mika.task;

import android.app.Application;
import android.util.DisplayMetrics;
import androidx.core.location.LocationRequestCompat;
import androidx.webkit.WebViewCompat;
import com.wangzan101.mika.MikaApp;
import com.wangzan101.mika.browser.PageLoans;
import com.wangzan101.mika.cap.phone.a11y.LazyPhoneScreen;
import com.wangzan101.mika.cap.web.LazyWebPort;
import com.wangzan101.mika.cap.web.WebStack;
import com.wangzan101.mika.cap.web.WebTab;
import com.wangzan101.mika.capsule.CapsuleController;
import com.wangzan101.mika.core.agent.ModelCaller;
import com.wangzan101.mika.core.agent.SpeedFlags;
import com.wangzan101.mika.core.agent.SystemPrompt;
import com.wangzan101.mika.core.agent.Turn;
import com.wangzan101.mika.core.assembly.TaskToolsKt;
import com.wangzan101.mika.core.cap.sandbox.SandboxGroupKt;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalog;
import com.wangzan101.mika.core.learn.knowledge.GuideCatalogKt;
import com.wangzan101.mika.core.learn.knowledge.KnowledgeStore;
import com.wangzan101.mika.core.learn.knowledge.LearnedNote;
import com.wangzan101.mika.core.learn.memory.MemoryStore;
import com.wangzan101.mika.core.learn.memory.TaskMemoryStore;
import com.wangzan101.mika.core.learn.memory.UserUtterances;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.core.prompt.PersonaPrompt;
import com.wangzan101.mika.core.run.ResourceScope;
import com.wangzan101.mika.core.run.RunId;
import com.wangzan101.mika.core.run.RunOrigin;
import com.wangzan101.mika.core.run.RunSpec;
import com.wangzan101.mika.core.run.record.Redactor;
import com.wangzan101.mika.core.run.record.RunSink;
import com.wangzan101.mika.core.run.trace.RunTrace;
import com.wangzan101.mika.core.screen.user.UserScreenSource;
import com.wangzan101.mika.core.tool.LegacyNames;
import com.wangzan101.mika.i18n.AppLanguage;
import com.wangzan101.mika.record.DetailedTraces;
import com.wangzan101.mika.record.RunHandle;
import com.wangzan101.mika.settings.FeatureFlags;
import com.wangzan101.mika.settings.MemorySwitches;
import com.wangzan101.mika.settings.Persona;
import com.wangzan101.mika.settings.ProviderStore;
import com.wangzan101.mika.skills.PersonalSkillFiles;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: RunPrepStages.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u0080@¢\u0006\u0002\u0010\u0003\u001a\u001a\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0080@¢\u0006\u0002\u0010\b\u001a\"\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u000e\u001a$\u0010\u000f\u001a\u0004\u0018\u00010\u0010*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0080@¢\u0006\u0002\u0010\u0011\u001a4\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0080@¢\u0006\u0002\u0010\u0015\u001a(\u0010\u0016\u001a\u00020\u0017*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0080@¢\u0006\u0002\u0010\u001b¨\u0006\u001c"}, d2 = {"assembleModels", "Lcom/wangzan101/mika/task/RunModels;", "Lcom/wangzan101/mika/task/TaskRun;", "(Lcom/wangzan101/mika/task/TaskRun;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assembleRecord", "Lcom/wangzan101/mika/task/RunRecord;", "a", "Lcom/wangzan101/mika/task/RunAssembly;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assembleMemory", "Lcom/wangzan101/mika/task/RunMemory;", "m", "ph", "Lcom/wangzan101/mika/task/RunPhone;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunModels;Lcom/wangzan101/mika/task/RunPhone;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assembleWeb", "Lcom/wangzan101/mika/cap/web/LazyWebPort;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/task/RunPhone;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lendPage", "", "web", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Lcom/wangzan101/mika/task/RunModels;Lcom/wangzan101/mika/task/RunPhone;Lcom/wangzan101/mika/cap/web/LazyWebPort;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "assemblePrompt", "Lcom/wangzan101/mika/task/RunPrompt;", "priorTurns", "", "Lcom/wangzan101/mika/core/agent/Turn;", "(Lcom/wangzan101/mika/task/TaskRun;Lcom/wangzan101/mika/task/RunAssembly;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RunPrepStagesKt {

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleMemory$1, reason: invalid class name */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt", f = "RunPrepStages.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {TarConstants.SPARSELEN_GNU, 102, 103, LocationRequestCompat.QUALITY_LOW_POWER}, m = "assembleMemory", n = {"$this$assembleMemory", "skills", "$this$assembleMemory", "skills", "apps", "speed", "switches", "$this$assembleMemory", "skills", "apps", "speed", "switches", "memory", "$this$assembleMemory", "skills", "apps", "speed", "switches", "memory", "taskMemory"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return RunPrepStagesKt.assembleMemory(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleModels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt", f = "RunPrepStages.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {44, CapsuleController.PILL_DP}, m = "assembleModels", n = {"$this$assembleModels", ProviderStore.USE_MODEL, ProviderStore.USE_MODEL, "pageLoan", ModelCaller.ROLE_LIGHT, "decision", "routedLight", "vision", "visionFallbacks", "lightFallbacks"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    static final class C17141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C17141(Continuation<? super C17141> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunPrepStagesKt.assembleModels(null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleRecord$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt", f = "RunPrepStages.kt", i = {0, 0, 0, 0, 1}, l = {73, 87}, m = "assembleRecord", n = {"record$delegate", "resources", "traces", "traceTicket", "sink"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C17151 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17151(Continuation<? super C17151> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunPrepStagesKt.assembleRecord(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$lendPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt", f = "RunPrepStages.kt", i = {0, 0, 0, 0, 0}, l = {168, 169}, m = "lendPage", n = {"$this$lendPage", "webStack$delegate", "dispatcher$delegate", "pageLoan", "phoneScreen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C17161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17161(Continuation<? super C17161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunPrepStagesKt.lendPage(null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0112  */
    /* JADX WARN: Code duplicated, block: B:34:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0187  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public static final Object assembleModels(TaskRun taskRun, Continuation<? super RunModels> continuation) {
        C17141 c17141;
        ChatModel chatModelInvoke;
        PageLoans.Loan loan;
        Object objWithContext;
        ChatModel chatModelInvoke2;
        DecisionModel decisionModel;
        ChatModel chatModel;
        ChatModel chatModelInvoke3;
        List<ChatModel> listInvoke;
        List<ChatModel> listInvoke2;
        Object objWithContext2;
        ChatModel chatModel2;
        ChatModel chatModel3;
        DecisionModel decisionModel2;
        PageLoans.Loan loan2;
        ChatModel chatModel4;
        ChatModel chatModel5;
        List<ChatModel> list;
        List<ChatModel> list2;
        TaskRun taskRun2 = taskRun;
        if (continuation instanceof C17141) {
            c17141 = (C17141) continuation;
            if ((c17141.label & Integer.MIN_VALUE) != 0) {
                c17141.label -= Integer.MIN_VALUE;
            } else {
                c17141 = new C17141(continuation);
            }
        } else {
            c17141 = new C17141(continuation);
        }
        Object obj = c17141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17141.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            chatModelInvoke = taskRun.getEnv().getModelFactory().invoke(taskRun.getService(), ModelSession.m7749boximpl(taskRun.getSession()));
            if (chatModelInvoke == null) {
                return null;
            }
            if (taskRun.getProvenance().getOrigin() == RunOrigin.Ui) {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                RunPrepStagesKt$assembleModels$pageLoan$1 runPrepStagesKt$assembleModels$pageLoan$1 = new RunPrepStagesKt$assembleModels$pageLoan$1(taskRun2, null);
                c17141.L$0 = taskRun2;
                c17141.L$1 = chatModelInvoke;
                c17141.label = 1;
                objWithContext = BuildersKt.withContext(main, runPrepStagesKt$assembleModels$pageLoan$1, c17141);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                loan = null;
            }
            chatModelInvoke2 = taskRun2.getEnv().getLightModelFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
            decisionModel = taskRun2.getEnv().decisionModel(taskRun2.getService());
            if (chatModelInvoke2 != null || ProviderStore.INSTANCE.get(taskRun2.getService()).getRoles().getValue().sameModel(ModelRole.Main, ModelRole.Light)) {
                chatModel = null;
            } else {
                chatModel = chatModelInvoke2;
            }
            chatModelInvoke3 = taskRun2.getEnv().getVisionModelFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
            listInvoke = taskRun2.getEnv().getVisionFallbackFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
            listInvoke2 = taskRun2.getEnv().getLightFallbackFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(taskRun2, null);
            c17141.L$0 = chatModelInvoke;
            c17141.L$1 = loan;
            c17141.L$2 = chatModelInvoke2;
            c17141.L$3 = decisionModel;
            c17141.L$4 = chatModel;
            c17141.L$5 = chatModelInvoke3;
            c17141.L$6 = listInvoke;
            c17141.L$7 = listInvoke2;
            c17141.label = 2;
            objWithContext2 = BuildersKt.withContext(io2, anonymousClass2, c17141);
            if (objWithContext2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            chatModel2 = chatModelInvoke;
            chatModel3 = chatModelInvoke2;
            decisionModel2 = decisionModel;
            loan2 = loan;
            chatModel4 = chatModel;
            chatModel5 = chatModelInvoke3;
            list = listInvoke;
            list2 = listInvoke2;
            obj = objWithContext2;
            Pair pair = (Pair) obj;
            return new RunModels(chatModel2, loan2, chatModel3, decisionModel2, chatModel4, chatModel5, list, list2, (KnowledgeStore) pair.component1(), (GuideCatalog) pair.component2());
        }
        if (i == 1) {
            ChatModel chatModel6 = (ChatModel) c17141.L$1;
            TaskRun taskRun3 = (TaskRun) c17141.L$0;
            ResultKt.throwOnFailure(obj);
            chatModelInvoke = chatModel6;
            taskRun2 = taskRun3;
            objWithContext = obj;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List<ChatModel> list3 = (List) c17141.L$7;
            List<ChatModel> list4 = (List) c17141.L$6;
            ChatModel chatModel7 = (ChatModel) c17141.L$5;
            ChatModel chatModel8 = (ChatModel) c17141.L$4;
            DecisionModel decisionModel3 = (DecisionModel) c17141.L$3;
            ChatModel chatModel9 = (ChatModel) c17141.L$2;
            PageLoans.Loan loan3 = (PageLoans.Loan) c17141.L$1;
            ChatModel chatModel10 = (ChatModel) c17141.L$0;
            ResultKt.throwOnFailure(obj);
            list2 = list3;
            chatModel2 = chatModel10;
            list = list4;
            chatModel5 = chatModel7;
            chatModel4 = chatModel8;
            decisionModel2 = decisionModel3;
            chatModel3 = chatModel9;
            loan2 = loan3;
        }
        Pair pair2 = (Pair) obj;
        return new RunModels(chatModel2, loan2, chatModel3, decisionModel2, chatModel4, chatModel5, list, list2, (KnowledgeStore) pair2.component1(), (GuideCatalog) pair2.component2());
        loan = (PageLoans.Loan) objWithContext;
        chatModelInvoke2 = taskRun2.getEnv().getLightModelFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
        decisionModel = taskRun2.getEnv().decisionModel(taskRun2.getService());
        if (chatModelInvoke2 != null) {
            chatModel = null;
        } else {
            chatModel = null;
        }
        chatModelInvoke3 = taskRun2.getEnv().getVisionModelFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
        listInvoke = taskRun2.getEnv().getVisionFallbackFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
        listInvoke2 = taskRun2.getEnv().getLightFallbackFactory().invoke(taskRun2.getService(), ModelSession.m7749boximpl(taskRun2.getSession()));
        CoroutineDispatcher io3 = Dispatchers.getIO();
        AnonymousClass2 anonymousClass3 = new AnonymousClass2(taskRun2, null);
        c17141.L$0 = chatModelInvoke;
        c17141.L$1 = loan;
        c17141.L$2 = chatModelInvoke2;
        c17141.L$3 = decisionModel;
        c17141.L$4 = chatModel;
        c17141.L$5 = chatModelInvoke3;
        c17141.L$6 = listInvoke;
        c17141.L$7 = listInvoke2;
        c17141.label = 2;
        objWithContext2 = BuildersKt.withContext(io3, anonymousClass3, c17141);
        if (objWithContext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        chatModel2 = chatModelInvoke;
        chatModel3 = chatModelInvoke2;
        decisionModel2 = decisionModel;
        loan2 = loan;
        chatModel4 = chatModel;
        chatModel5 = chatModelInvoke3;
        list = listInvoke;
        list2 = listInvoke2;
        obj = objWithContext2;
        Pair pair3 = (Pair) obj;
        return new RunModels(chatModel2, loan2, chatModel3, decisionModel2, chatModel4, chatModel5, list, list2, (KnowledgeStore) pair3.component1(), (GuideCatalog) pair3.component2());
    }

    /* JADX INFO: renamed from: com.wangzan101.mika.task.RunPrepStagesKt$assembleModels$2, reason: invalid class name */
    /* JADX INFO: compiled from: RunPrepStages.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/wangzan101/mika/core/learn/knowledge/KnowledgeStore;", "Lcom/wangzan101/mika/core/learn/knowledge/GuideCatalog;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.wangzan101.mika.task.RunPrepStagesKt$assembleModels$2", f = "RunPrepStages.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends KnowledgeStore, ? extends GuideCatalog>>, Object> {
        final /* synthetic */ TaskRun $this_assembleModels;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(TaskRun taskRun, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_assembleModels = taskRun;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_assembleModels, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends KnowledgeStore, ? extends GuideCatalog>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Pair<KnowledgeStore, GuideCatalog>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<KnowledgeStore, GuideCatalog>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map<String, String> mapLoadNotes = KnowledgeStore.INSTANCE.loadNotes(new File(this.$this_assembleModels.getService().getFilesDir(), GuideCatalogKt.PERSONAL_KIND));
            LegacyNames legacyNames = TaskToolsKt.legacyNames();
            Map<String, LearnedNote> mapNotes = this.$this_assembleModels.getMemoryRuntime().appKnowledge().notes();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapNotes.size()));
            Iterator<T> it = mapNotes.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), LearnedNote.copy$default((LearnedNote) entry.getValue(), legacyNames.rewrite(((LearnedNote) entry.getValue()).getText()), false, 2, null));
            }
            return TuplesKt.to(new KnowledgeStore(KnowledgeStore.Companion.loadBundled$default(KnowledgeStore.INSTANCE, null, 1, null), mapLoadNotes, linkedHashMap), GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object assembleRecord(TaskRun taskRun, RunAssembly runAssembly, Continuation<? super RunRecord> continuation) {
        C17151 c17151;
        DetailedTraces traces;
        ResourceScope resourceScope;
        Object obj;
        Long l;
        RunHandle none;
        RunSink runSink;
        if (continuation instanceof C17151) {
            c17151 = (C17151) continuation;
            if ((c17151.label & Integer.MIN_VALUE) != 0) {
                c17151.label -= Integer.MIN_VALUE;
            } else {
                c17151 = new C17151(continuation);
            }
        } else {
            c17151 = new C17151(continuation);
        }
        Object objAcquire = c17151.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17151.label;
        RunTrace runTrace = null;
        if (i == 0) {
            ResultKt.throwOnFailure(objAcquire);
            ResourceScope resources = runAssembly.getResources();
            traces = runAssembly.getTraces();
            Long traceTicket = runAssembly.getTraceTicket();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            RunPrepStagesKt$assembleRecord$sink$1 runPrepStagesKt$assembleRecord$sink$1 = new RunPrepStagesKt$assembleRecord$sink$1(taskRun, runAssembly, runAssembly, null);
            c17151.L$0 = runAssembly;
            c17151.L$1 = resources;
            c17151.L$2 = traces;
            c17151.L$3 = traceTicket;
            c17151.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, runPrepStagesKt$assembleRecord$sink$1, c17151);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            resourceScope = resources;
            obj = objWithContext;
            l = traceTicket;
        } else {
            if (i == 1) {
                l = (Long) c17151.L$3;
                DetailedTraces detailedTraces = (DetailedTraces) c17151.L$2;
                ResourceScope resourceScope2 = (ResourceScope) c17151.L$1;
                RunAssembly runAssembly2 = (RunAssembly) c17151.L$0;
                ResultKt.throwOnFailure(objAcquire);
                traces = detailedTraces;
                runAssembly = runAssembly2;
                resourceScope = resourceScope2;
                obj = objAcquire;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                runSink = (RunSink) c17151.L$0;
                ResultKt.throwOnFailure(objAcquire);
            }
            runTrace = (RunTrace) objAcquire;
            none = runSink;
            return new RunRecord(none, runTrace);
        }
        RunHandle runHandle = (RunHandle) obj;
        none = runHandle != null ? runHandle : RunSink.INSTANCE.getNONE();
        RunHandle record = runAssembly.getRecord();
        if (record != null) {
            if (l == null) {
                record = null;
            }
            if (record != null) {
                CoroutineDispatcher io3 = Dispatchers.getIO();
                RunPrepStagesKt$assembleRecord$trace$2$1 runPrepStagesKt$assembleRecord$trace$2$1 = new RunPrepStagesKt$assembleRecord$trace$2$1(traces.getStore());
                RunPrepStagesKt$assembleRecord$trace$2$2 runPrepStagesKt$assembleRecord$trace$2$2 = new RunPrepStagesKt$assembleRecord$trace$2$2(traces, l, record, null);
                c17151.L$0 = none;
                c17151.L$1 = null;
                c17151.L$2 = null;
                c17151.L$3 = null;
                c17151.label = 2;
                objAcquire = resourceScope.acquire(io3, runPrepStagesKt$assembleRecord$trace$2$1, runPrepStagesKt$assembleRecord$trace$2$2, c17151);
                if (objAcquire == coroutine_suspended) {
                    return coroutine_suspended;
                }
                runSink = none;
                runTrace = (RunTrace) objAcquire;
                none = runSink;
            }
        }
        return new RunRecord(none, runTrace);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0162  */
    /* JADX WARN: Code duplicated, block: B:51:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0184  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0194  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object assembleMemory(TaskRun taskRun, RunModels runModels, RunPhone runPhone, Continuation<? super RunMemory> continuation) {
        AnonymousClass1 anonymousClass1;
        GuideCatalog skills;
        TaskRun taskRun2;
        TaskRun taskRun3;
        List listEmptyList;
        TaskRun taskRun4;
        GuideCatalog guideCatalog;
        MemorySwitches memorySwitchesCopy$default;
        SpeedFlags speedFlags;
        MemorySwitches memorySwitches;
        MemoryStore memoryStore;
        MemorySwitches memorySwitches2;
        TaskMemoryStore taskMemoryStore;
        Object objWithContext;
        TaskMemoryStore taskMemoryStore2;
        List listEmptyList2;
        MemoryStore memoryStore2;
        MemorySwitches memorySwitches3;
        SpeedFlags speedFlags2;
        List list;
        Object objWithContext2;
        TaskMemoryStore taskMemoryStore3;
        MemorySwitches memorySwitches4;
        SpeedFlags speedFlags3;
        List list2;
        GuideCatalog guideCatalog2;
        TaskRun taskRun5;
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
        Object objListApps = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objListApps);
                skills = runModels.getSkills();
                LazyPhoneScreen phoneScreen = runPhone.getPhoneScreen();
                taskRun2 = taskRun;
                try {
                    anonymousClass1.L$0 = taskRun2;
                    anonymousClass1.L$1 = skills;
                    anonymousClass1.label = 1;
                    objListApps = phoneScreen.listApps(anonymousClass1);
                    if (objListApps == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    taskRun3 = taskRun2;
                } catch (Exception unused) {
                    listEmptyList = CollectionsKt.emptyList();
                    taskRun4 = taskRun2;
                    guideCatalog = skills;
                }
            } else {
                if (i == 1) {
                    skills = (GuideCatalog) anonymousClass1.L$1;
                    taskRun3 = (TaskRun) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objListApps);
                    } catch (Exception unused2) {
                        taskRun2 = taskRun3;
                        listEmptyList = CollectionsKt.emptyList();
                        taskRun4 = taskRun2;
                        guideCatalog = skills;
                    }
                } else {
                    if (i == 2) {
                        memorySwitchesCopy$default = (MemorySwitches) anonymousClass1.L$4;
                        speedFlags = (SpeedFlags) anonymousClass1.L$3;
                        listEmptyList = (List) anonymousClass1.L$2;
                        guideCatalog = (GuideCatalog) anonymousClass1.L$1;
                        taskRun4 = (TaskRun) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objListApps);
                        MemorySwitches memorySwitches5 = memorySwitchesCopy$default;
                        memoryStore = (MemoryStore) objListApps;
                        memorySwitches = memorySwitches5;
                        if (memorySwitches.getTaskMemoryEnabled()) {
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            RunPrepStagesKt$assembleMemory$taskMemory$1 runPrepStagesKt$assembleMemory$taskMemory$1 = new RunPrepStagesKt$assembleMemory$taskMemory$1(taskRun4, null);
                            anonymousClass1.L$0 = taskRun4;
                            anonymousClass1.L$1 = guideCatalog;
                            anonymousClass1.L$2 = listEmptyList;
                            anonymousClass1.L$3 = speedFlags;
                            anonymousClass1.L$4 = memorySwitches;
                            anonymousClass1.L$5 = memoryStore;
                            anonymousClass1.label = 3;
                            objWithContext = BuildersKt.withContext(io2, runPrepStagesKt$assembleMemory$taskMemory$1, anonymousClass1);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            memorySwitches2 = memorySwitches;
                            objListApps = objWithContext;
                            taskMemoryStore = (TaskMemoryStore) objListApps;
                        } else {
                            memorySwitches2 = memorySwitches;
                            taskMemoryStore = null;
                        }
                        if (memorySwitches2.getUseMemory()) {
                            CoroutineDispatcher io3 = Dispatchers.getIO();
                            RunPrepStagesKt$assembleMemory$profileSnapshot$1 runPrepStagesKt$assembleMemory$profileSnapshot$1 = new RunPrepStagesKt$assembleMemory$profileSnapshot$1(taskRun4, null);
                            anonymousClass1.L$0 = taskRun4;
                            anonymousClass1.L$1 = guideCatalog;
                            anonymousClass1.L$2 = listEmptyList;
                            anonymousClass1.L$3 = speedFlags;
                            anonymousClass1.L$4 = memorySwitches2;
                            anonymousClass1.L$5 = memoryStore;
                            anonymousClass1.L$6 = taskMemoryStore;
                            anonymousClass1.label = 4;
                            objWithContext2 = BuildersKt.withContext(io3, runPrepStagesKt$assembleMemory$profileSnapshot$1, anonymousClass1);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            taskMemoryStore3 = taskMemoryStore;
                            objListApps = objWithContext2;
                            memorySwitches4 = memorySwitches2;
                            speedFlags3 = speedFlags;
                            list2 = listEmptyList;
                            guideCatalog2 = guideCatalog;
                            taskRun5 = taskRun4;
                        } else {
                            taskMemoryStore2 = taskMemoryStore;
                            listEmptyList2 = CollectionsKt.emptyList();
                            memoryStore2 = memoryStore;
                            memorySwitches3 = memorySwitches2;
                            speedFlags2 = speedFlags;
                            list = listEmptyList;
                        }
                        UserUtterances userUtterances = new UserUtterances();
                        GuideCatalog.Companion companion = GuideCatalog.INSTANCE;
                        PersonalSkillFiles personalSkillFilesSkills = taskRun4.getMemoryRuntime().skills();
                        RunPrepStagesKt$assembleMemory$catalog$1 runPrepStagesKt$assembleMemory$catalog$1 = new RunPrepStagesKt$assembleMemory$catalog$1(TaskToolsKt.legacyNames());
                        Application application = taskRun4.getService().getApplication();
                        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                        return new RunMemory(list, speedFlags2, memorySwitches3, memoryStore2, taskMemoryStore2, listEmptyList2, userUtterances, companion.withPersonal(guideCatalog, personalSkillFilesSkills, runPrepStagesKt$assembleMemory$catalog$1, ((MikaApp) application).getPlugins().skillsSnapshot()));
                    }
                    if (i == 3) {
                        memoryStore = (MemoryStore) anonymousClass1.L$5;
                        memorySwitches2 = (MemorySwitches) anonymousClass1.L$4;
                        speedFlags = (SpeedFlags) anonymousClass1.L$3;
                        listEmptyList = (List) anonymousClass1.L$2;
                        guideCatalog = (GuideCatalog) anonymousClass1.L$1;
                        taskRun4 = (TaskRun) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objListApps);
                        taskMemoryStore = (TaskMemoryStore) objListApps;
                        if (memorySwitches2.getUseMemory()) {
                            CoroutineDispatcher io4 = Dispatchers.getIO();
                            RunPrepStagesKt$assembleMemory$profileSnapshot$1 runPrepStagesKt$assembleMemory$profileSnapshot$2 = new RunPrepStagesKt$assembleMemory$profileSnapshot$1(taskRun4, null);
                            anonymousClass1.L$0 = taskRun4;
                            anonymousClass1.L$1 = guideCatalog;
                            anonymousClass1.L$2 = listEmptyList;
                            anonymousClass1.L$3 = speedFlags;
                            anonymousClass1.L$4 = memorySwitches2;
                            anonymousClass1.L$5 = memoryStore;
                            anonymousClass1.L$6 = taskMemoryStore;
                            anonymousClass1.label = 4;
                            objWithContext2 = BuildersKt.withContext(io4, runPrepStagesKt$assembleMemory$profileSnapshot$2, anonymousClass1);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            taskMemoryStore3 = taskMemoryStore;
                            objListApps = objWithContext2;
                            memorySwitches4 = memorySwitches2;
                            speedFlags3 = speedFlags;
                            list2 = listEmptyList;
                            guideCatalog2 = guideCatalog;
                            taskRun5 = taskRun4;
                        } else {
                            taskMemoryStore2 = taskMemoryStore;
                            listEmptyList2 = CollectionsKt.emptyList();
                            memoryStore2 = memoryStore;
                            memorySwitches3 = memorySwitches2;
                            speedFlags2 = speedFlags;
                            list = listEmptyList;
                        }
                        UserUtterances userUtterances2 = new UserUtterances();
                        GuideCatalog.Companion companion2 = GuideCatalog.INSTANCE;
                        PersonalSkillFiles personalSkillFilesSkills2 = taskRun4.getMemoryRuntime().skills();
                        RunPrepStagesKt$assembleMemory$catalog$1 runPrepStagesKt$assembleMemory$catalog$2 = new RunPrepStagesKt$assembleMemory$catalog$1(TaskToolsKt.legacyNames());
                        Application application2 = taskRun4.getService().getApplication();
                        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                        return new RunMemory(list, speedFlags2, memorySwitches3, memoryStore2, taskMemoryStore2, listEmptyList2, userUtterances2, companion2.withPersonal(guideCatalog, personalSkillFilesSkills2, runPrepStagesKt$assembleMemory$catalog$2, ((MikaApp) application2).getPlugins().skillsSnapshot()));
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    taskMemoryStore3 = (TaskMemoryStore) anonymousClass1.L$6;
                    memoryStore = (MemoryStore) anonymousClass1.L$5;
                    memorySwitches4 = (MemorySwitches) anonymousClass1.L$4;
                    speedFlags3 = (SpeedFlags) anonymousClass1.L$3;
                    list2 = (List) anonymousClass1.L$2;
                    guideCatalog2 = (GuideCatalog) anonymousClass1.L$1;
                    taskRun5 = (TaskRun) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objListApps);
                }
                listEmptyList2 = (List) objListApps;
                taskRun4 = taskRun5;
                taskMemoryStore2 = taskMemoryStore3;
                memoryStore2 = memoryStore;
                memorySwitches3 = memorySwitches4;
                speedFlags2 = speedFlags3;
                list = list2;
                guideCatalog = guideCatalog2;
                UserUtterances userUtterances3 = new UserUtterances();
                GuideCatalog.Companion companion3 = GuideCatalog.INSTANCE;
                PersonalSkillFiles personalSkillFilesSkills3 = taskRun4.getMemoryRuntime().skills();
                RunPrepStagesKt$assembleMemory$catalog$1 runPrepStagesKt$assembleMemory$catalog$3 = new RunPrepStagesKt$assembleMemory$catalog$1(TaskToolsKt.legacyNames());
                Application application3 = taskRun4.getService().getApplication();
                Intrinsics.checkNotNull(application3, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
                return new RunMemory(list, speedFlags2, memorySwitches3, memoryStore2, taskMemoryStore2, listEmptyList2, userUtterances3, companion3.withPersonal(guideCatalog, personalSkillFilesSkills3, runPrepStagesKt$assembleMemory$catalog$3, ((MikaApp) application3).getPlugins().skillsSnapshot()));
            }
            guideCatalog = skills;
            taskRun4 = taskRun3;
            listEmptyList = (List) objListApps;
            SpeedFlags speedFlags4 = FeatureFlags.INSTANCE.get(taskRun4.getService()).speedFlags();
            MemorySwitches value = taskRun4.getMemoryRuntime().settings().getSwitches().getValue();
            Boolean learnSkills = taskRun4.getEnv().getEvalHooks().getLearnSkills();
            boolean zBooleanValue = learnSkills != null ? learnSkills.booleanValue() : value.getLearnSkills();
            Boolean rememberMemory = taskRun4.getEnv().getEvalHooks().getRememberMemory();
            memorySwitchesCopy$default = MemorySwitches.copy$default(value, false, rememberMemory != null ? rememberMemory.booleanValue() : value.getAutoRemember(), zBooleanValue, false, false, 25, null);
            if (memorySwitchesCopy$default.getUseMemory()) {
                CoroutineDispatcher io5 = Dispatchers.getIO();
                RunPrepStagesKt$assembleMemory$memory$1 runPrepStagesKt$assembleMemory$memory$1 = new RunPrepStagesKt$assembleMemory$memory$1(taskRun4, null);
                anonymousClass1.L$0 = taskRun4;
                anonymousClass1.L$1 = guideCatalog;
                anonymousClass1.L$2 = listEmptyList;
                anonymousClass1.L$3 = speedFlags4;
                anonymousClass1.L$4 = memorySwitchesCopy$default;
                anonymousClass1.label = 2;
                Object objWithContext3 = BuildersKt.withContext(io5, runPrepStagesKt$assembleMemory$memory$1, anonymousClass1);
                if (objWithContext3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                speedFlags = speedFlags4;
                objListApps = objWithContext3;
                MemorySwitches memorySwitches6 = memorySwitchesCopy$default;
                memoryStore = (MemoryStore) objListApps;
                memorySwitches = memorySwitches6;
            } else {
                speedFlags = speedFlags4;
                memorySwitches = memorySwitchesCopy$default;
                memoryStore = null;
            }
            if (memorySwitches.getTaskMemoryEnabled()) {
                CoroutineDispatcher io6 = Dispatchers.getIO();
                RunPrepStagesKt$assembleMemory$taskMemory$1 runPrepStagesKt$assembleMemory$taskMemory$2 = new RunPrepStagesKt$assembleMemory$taskMemory$1(taskRun4, null);
                anonymousClass1.L$0 = taskRun4;
                anonymousClass1.L$1 = guideCatalog;
                anonymousClass1.L$2 = listEmptyList;
                anonymousClass1.L$3 = speedFlags;
                anonymousClass1.L$4 = memorySwitches;
                anonymousClass1.L$5 = memoryStore;
                anonymousClass1.label = 3;
                objWithContext = BuildersKt.withContext(io6, runPrepStagesKt$assembleMemory$taskMemory$2, anonymousClass1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                memorySwitches2 = memorySwitches;
                objListApps = objWithContext;
                taskMemoryStore = (TaskMemoryStore) objListApps;
            } else {
                memorySwitches2 = memorySwitches;
                taskMemoryStore = null;
            }
            if (memorySwitches2.getUseMemory()) {
                CoroutineDispatcher io7 = Dispatchers.getIO();
                RunPrepStagesKt$assembleMemory$profileSnapshot$1 runPrepStagesKt$assembleMemory$profileSnapshot$3 = new RunPrepStagesKt$assembleMemory$profileSnapshot$1(taskRun4, null);
                anonymousClass1.L$0 = taskRun4;
                anonymousClass1.L$1 = guideCatalog;
                anonymousClass1.L$2 = listEmptyList;
                anonymousClass1.L$3 = speedFlags;
                anonymousClass1.L$4 = memorySwitches2;
                anonymousClass1.L$5 = memoryStore;
                anonymousClass1.L$6 = taskMemoryStore;
                anonymousClass1.label = 4;
                objWithContext2 = BuildersKt.withContext(io7, runPrepStagesKt$assembleMemory$profileSnapshot$3, anonymousClass1);
                if (objWithContext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                taskMemoryStore3 = taskMemoryStore;
                objListApps = objWithContext2;
                memorySwitches4 = memorySwitches2;
                speedFlags3 = speedFlags;
                list2 = listEmptyList;
                guideCatalog2 = guideCatalog;
                taskRun5 = taskRun4;
                listEmptyList2 = (List) objListApps;
                taskRun4 = taskRun5;
                taskMemoryStore2 = taskMemoryStore3;
                memoryStore2 = memoryStore;
                memorySwitches3 = memorySwitches4;
                speedFlags2 = speedFlags3;
                list = list2;
                guideCatalog = guideCatalog2;
            } else {
                taskMemoryStore2 = taskMemoryStore;
                listEmptyList2 = CollectionsKt.emptyList();
                memoryStore2 = memoryStore;
                memorySwitches3 = memorySwitches2;
                speedFlags2 = speedFlags;
                list = listEmptyList;
            }
            UserUtterances userUtterances4 = new UserUtterances();
            GuideCatalog.Companion companion4 = GuideCatalog.INSTANCE;
            PersonalSkillFiles personalSkillFilesSkills4 = taskRun4.getMemoryRuntime().skills();
            RunPrepStagesKt$assembleMemory$catalog$1 runPrepStagesKt$assembleMemory$catalog$4 = new RunPrepStagesKt$assembleMemory$catalog$1(TaskToolsKt.legacyNames());
            Application application4 = taskRun4.getService().getApplication();
            Intrinsics.checkNotNull(application4, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            return new RunMemory(list, speedFlags2, memorySwitches3, memoryStore2, taskMemoryStore2, listEmptyList2, userUtterances4, companion4.withPersonal(guideCatalog, personalSkillFilesSkills4, runPrepStagesKt$assembleMemory$catalog$4, ((MikaApp) application4).getPlugins().skillsSnapshot()));
        } catch (CancellationException e) {
            throw e;
        }
    }

    public static final Object assembleWeb(TaskRun taskRun, RunAssembly runAssembly, RunPhone runPhone, Continuation<? super LazyWebPort> continuation) {
        Object objM9749constructorimpl;
        ResourceScope resources = runAssembly.getResources();
        CoroutineScope side = runAssembly.getSide();
        DisplayMetrics metrics = runPhone.getMetrics();
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(Boxing.boxBoolean(WebViewCompat.getCurrentWebViewPackage(taskRun.getService()) != null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9749constructorimpl = Result.m9749constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m9755isFailureimpl(objM9749constructorimpl)) {
            objM9749constructorimpl = boolBoxBoolean;
        }
        if (((Boolean) objM9749constructorimpl).booleanValue()) {
            return new LazyWebPort(new RunPrepStagesKt$assembleWeb$web$1(resources, side, taskRun, metrics, runAssembly, runAssembly, null));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object lendPage(TaskRun taskRun, RunAssembly runAssembly, RunModels runModels, RunPhone runPhone, LazyWebPort lazyWebPort, Continuation<? super Unit> continuation) {
        C17161 c17161;
        RunAssembly runAssembly2;
        PageLoans.Loan<WebTab> loan;
        LazyPhoneScreen lazyPhoneScreen;
        TaskRun taskRun2;
        WebStack webStack;
        RunAssembly runAssembly3 = runAssembly;
        if (continuation instanceof C17161) {
            c17161 = (C17161) continuation;
            if ((c17161.label & Integer.MIN_VALUE) != 0) {
                c17161.label -= Integer.MIN_VALUE;
            } else {
                c17161 = new C17161(continuation);
            }
        } else {
            c17161 = new C17161(continuation);
        }
        Object objWithContext = c17161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c17161.label;
        if (i != 0) {
            if (i == 1) {
                LazyPhoneScreen lazyPhoneScreen2 = (LazyPhoneScreen) c17161.L$4;
                PageLoans.Loan<WebTab> loan2 = (PageLoans.Loan) c17161.L$3;
                RunAssembly runAssembly4 = (RunAssembly) c17161.L$2;
                RunAssembly runAssembly5 = (RunAssembly) c17161.L$1;
                TaskRun taskRun3 = (TaskRun) c17161.L$0;
                ResultKt.throwOnFailure(objWithContext);
                lazyPhoneScreen = lazyPhoneScreen2;
                loan = loan2;
                runAssembly2 = runAssembly4;
                runAssembly3 = runAssembly5;
                taskRun2 = taskRun3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objWithContext);
        PageLoans.Loan<WebTab> pageLoan = runModels.getPageLoan();
        LazyPhoneScreen phoneScreen = runPhone.getPhoneScreen();
        if (pageLoan != null && lazyWebPort != null) {
            c17161.L$0 = taskRun;
            c17161.L$1 = runAssembly3;
            c17161.L$2 = runAssembly3;
            c17161.L$3 = pageLoan;
            c17161.L$4 = phoneScreen;
            c17161.label = 1;
            Object objPrepare = lazyWebPort.prepare(c17161);
            if (objPrepare == coroutine_suspended) {
                return coroutine_suspended;
            }
            runAssembly2 = runAssembly3;
            loan = pageLoan;
            lazyPhoneScreen = phoneScreen;
            taskRun2 = taskRun;
            objWithContext = objPrepare;
        }
        return Unit.INSTANCE;
        if (((Boolean) objWithContext).booleanValue() && (webStack = runAssembly3.getWebStack()) != null) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            RunPrepStagesKt$lendPage$2$1 runPrepStagesKt$lendPage$2$1 = new RunPrepStagesKt$lendPage$2$1(webStack, loan, lazyPhoneScreen, taskRun2, runAssembly2, null);
            c17161.L$0 = null;
            c17161.L$1 = null;
            c17161.L$2 = null;
            c17161.L$3 = null;
            c17161.L$4 = null;
            c17161.label = 2;
            objWithContext = BuildersKt.withContext(main, runPrepStagesKt$lendPage$2$1, c17161);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object assemblePrompt(TaskRun taskRun, RunAssembly runAssembly, List<Turn> list, Continuation<? super RunPrompt> continuation) {
        Persona personaActive;
        String strText;
        Long tokenBudget = runAssembly.getTokenBudget();
        Application application = taskRun.getService().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
        UserScreenSource userScreenSourceSource = ((MikaApp) application).getUserScreens().source(taskRun.getConversationId());
        if (!taskRun.getConditionCheck$app_release() && FeatureFlags.INSTANCE.get(taskRun.getService()).persona() && taskRun.getEnv().getModelFactory() == TaskEnvironment.INSTANCE.getDefaultModelFactory()) {
            Application application2 = taskRun.getService().getApplication();
            Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.wangzan101.mika.MikaApp");
            personaActive = ((MikaApp) application2).getPersonas().active();
        } else {
            personaActive = null;
        }
        String strNickname = PersonaPrompt.INSTANCE.nickname(personaActive != null ? personaActive.getNickname() : null);
        String strLayer = personaActive != null ? PersonaPrompt.INSTANCE.layer(personaActive.getName(), personaActive.getPrompt(), personaActive.getStyle(), strNickname) : null;
        String strWithLanguage = SystemPrompt.INSTANCE.withLanguage(SystemPrompt.INSTANCE.withPersona(SystemPrompt.INSTANCE.identity(strNickname), strLayer), AppLanguage.INSTANCE.current(taskRun.getService()).getTag());
        if (personaActive == null || (strLayer == null && Intrinsics.areEqual(strNickname, "Mika"))) {
            strText = null;
        } else {
            strText = Redactor.INSTANCE.text(personaActive.getName() + " · v" + personaActive.getRevision());
        }
        return new RunPrompt(userScreenSourceSource, strWithLanguage, strText, new RunSpec(RunId.m7854constructorimpl(taskRun.getKey()), taskRun.getGoal(), taskRun.getConversationId(), list, taskRun.getProvenance(), taskRun.getConditionCheck$app_release() ? SetsKt.setOf((Object[]) new String[]{"web", SandboxGroupKt.SANDBOX}) : null, taskRun.getConditionCheck$app_release(), null, taskRun.getConditionCheck$app_release() ? null : FeatureFlags.INSTANCE.get(taskRun.getService()).taskStepLimit(), tokenBudget, false, 1152, null));
    }
}
