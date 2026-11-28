package com.wangzan101.mika.task;

import android.content.Context;
import com.wangzan101.mika.core.model.ChatModel;
import com.wangzan101.mika.core.model.ModelRole;
import com.wangzan101.mika.core.model.ModelSession;
import com.wangzan101.mika.core.model.decision.DecisionModel;
import com.wangzan101.mika.settings.DecisionSettings;
import com.wangzan101.mika.settings.ProviderModelFactoryKt;
import com.wangzan101.mika.settings.ProviderStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: TaskEnvironment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010*2\u0006\u00100\u001a\u00020\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R.\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR.\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR2\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\"0\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR2\u0010%\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\"0\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR(\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010*0)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0011\u00101\u001a\u000202¢\u0006\b\n\u0000\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/wangzan101/mika/task/TaskEnvironment;", "", "<init>", "()V", "agentDisplayId", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getAgentDisplayId", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "agentAppShown", "", "getAgentAppShown", "webScreenOpen", "getWebScreenOpen", "previewOpen", "Lkotlinx/coroutines/flow/Flow;", "getPreviewOpen", "()Lkotlinx/coroutines/flow/Flow;", "modelFactory", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/wangzan101/mika/core/model/ModelSession;", "Lcom/wangzan101/mika/core/model/ChatModel;", "getModelFactory", "()Lkotlin/jvm/functions/Function2;", "setModelFactory", "(Lkotlin/jvm/functions/Function2;)V", "lightModelFactory", "getLightModelFactory", "setLightModelFactory", "visionModelFactory", "getVisionModelFactory", "setVisionModelFactory", "visionFallbackFactory", "", "getVisionFallbackFactory", "setVisionFallbackFactory", "lightFallbackFactory", "getLightFallbackFactory", "setLightFallbackFactory", "decisionModelFactory", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "getDecisionModelFactory", "()Lkotlin/jvm/functions/Function1;", "setDecisionModelFactory", "(Lkotlin/jvm/functions/Function1;)V", "decisionModel", "context", "evalHooks", "Lcom/wangzan101/mika/task/EvalHooks;", "getEvalHooks", "()Lcom/wangzan101/mika/task/EvalHooks;", "Owner", "Companion", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TaskEnvironment {
    private final MutableStateFlow<Boolean> agentAppShown;
    private final MutableStateFlow<Integer> agentDisplayId = StateFlowKt.MutableStateFlow(-1);
    private volatile Function1<? super Context, ? extends DecisionModel> decisionModelFactory;
    private final EvalHooks evalHooks;
    private volatile Function2<? super Context, ? super ModelSession, ? extends List<? extends ChatModel>> lightFallbackFactory;
    private volatile Function2<? super Context, ? super ModelSession, ? extends ChatModel> lightModelFactory;
    private volatile Function2<? super Context, ? super ModelSession, ? extends ChatModel> modelFactory;
    private final Flow<Boolean> previewOpen;
    private volatile Function2<? super Context, ? super ModelSession, ? extends List<? extends ChatModel>> visionFallbackFactory;
    private volatile Function2<? super Context, ? super ModelSession, ? extends ChatModel> visionModelFactory;
    private final MutableStateFlow<Boolean> webScreenOpen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Function2<Context, ModelSession, ChatModel> defaultModelFactory = new Function2<Context, ModelSession, ChatModel>() { // from class: com.wangzan101.mika.task.TaskEnvironment$Companion$defaultModelFactory$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ChatModel invoke(Context context, ModelSession modelSession) {
            return m8890invokegxaFmzQ(context, modelSession.m7755unboximpl());
        }

        /* JADX INFO: renamed from: invoke-gxaFmzQ, reason: not valid java name */
        public final ChatModel m8890invokegxaFmzQ(Context c, String s) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(s, "s");
            return ProviderModelFactoryKt.m8366modelForp1OjvMs(ProviderStore.INSTANCE.get(c), ModelRole.Main, s);
        }
    };
    private static final Function2<Context, ModelSession, ChatModel> defaultLightModelFactory = new Function2<Context, ModelSession, ChatModel>() { // from class: com.wangzan101.mika.task.TaskEnvironment$Companion$defaultLightModelFactory$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ChatModel invoke(Context context, ModelSession modelSession) {
            return m8889invokegxaFmzQ(context, modelSession.m7755unboximpl());
        }

        /* JADX INFO: renamed from: invoke-gxaFmzQ, reason: not valid java name */
        public final ChatModel m8889invokegxaFmzQ(Context c, String s) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(s, "s");
            return ProviderModelFactoryKt.m8366modelForp1OjvMs(ProviderStore.INSTANCE.get(c), ModelRole.Light, s);
        }
    };
    private static final Function2<Context, ModelSession, ChatModel> defaultVisionModelFactory = new Function2<Context, ModelSession, ChatModel>() { // from class: com.wangzan101.mika.task.TaskEnvironment$Companion$defaultVisionModelFactory$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ ChatModel invoke(Context context, ModelSession modelSession) {
            return m8892invokegxaFmzQ(context, modelSession.m7755unboximpl());
        }

        /* JADX INFO: renamed from: invoke-gxaFmzQ, reason: not valid java name */
        public final ChatModel m8892invokegxaFmzQ(Context c, String s) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(s, "s");
            return ProviderModelFactoryKt.m8366modelForp1OjvMs(ProviderStore.INSTANCE.get(c), ModelRole.Vision, s);
        }
    };
    private static final Function2<Context, ModelSession, List<ChatModel>> defaultVisionFallbackFactory = new Function2<Context, ModelSession, List<? extends ChatModel>>() { // from class: com.wangzan101.mika.task.TaskEnvironment$Companion$defaultVisionFallbackFactory$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends ChatModel> invoke(Context context, ModelSession modelSession) {
            return m8891invokegxaFmzQ(context, modelSession.m7755unboximpl());
        }

        /* JADX INFO: renamed from: invoke-gxaFmzQ, reason: not valid java name */
        public final List<ChatModel> m8891invokegxaFmzQ(Context c, String s) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(s, "s");
            return ProviderModelFactoryKt.m8372visionFallbackChaingxaFmzQ(ProviderStore.INSTANCE.get(c), s);
        }
    };
    private static final Function2<Context, ModelSession, List<ChatModel>> defaultLightFallbackFactory = new Function2<Context, ModelSession, List<? extends ChatModel>>() { // from class: com.wangzan101.mika.task.TaskEnvironment$Companion$defaultLightFallbackFactory$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ List<? extends ChatModel> invoke(Context context, ModelSession modelSession) {
            return m8888invokegxaFmzQ(context, modelSession.m7755unboximpl());
        }

        /* JADX INFO: renamed from: invoke-gxaFmzQ, reason: not valid java name */
        public final List<ChatModel> m8888invokegxaFmzQ(Context c, String s) {
            Intrinsics.checkNotNullParameter(c, "c");
            Intrinsics.checkNotNullParameter(s, "s");
            return ProviderModelFactoryKt.m8362lightFallbackChaingxaFmzQ(ProviderStore.INSTANCE.get(c), s);
        }
    };
    private static final Function1<Context, DecisionModel> defaultDecisionModelFactory = new Function1() { // from class: com.wangzan101.mika.task.TaskEnvironment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TaskEnvironment.defaultDecisionModelFactory$lambda$0((Context) obj);
        }
    };

    /* JADX INFO: compiled from: TaskEnvironment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/wangzan101/mika/task/TaskEnvironment$Owner;", "", "tasks", "Lcom/wangzan101/mika/task/TaskEnvironment;", "getTasks", "()Lcom/wangzan101/mika/task/TaskEnvironment;", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        TaskEnvironment getTasks();
    }

    public TaskEnvironment() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(false);
        this.agentAppShown = MutableStateFlow;
        MutableStateFlow<Boolean> MutableStateFlow2 = StateFlowKt.MutableStateFlow(false);
        this.webScreenOpen = MutableStateFlow2;
        this.previewOpen = FlowKt.combine(MutableStateFlow, MutableStateFlow2, new TaskEnvironment$previewOpen$1(null));
        this.modelFactory = defaultModelFactory;
        this.lightModelFactory = defaultLightModelFactory;
        this.visionModelFactory = defaultVisionModelFactory;
        this.visionFallbackFactory = defaultVisionFallbackFactory;
        this.lightFallbackFactory = defaultLightFallbackFactory;
        this.decisionModelFactory = defaultDecisionModelFactory;
        this.evalHooks = new EvalHooks();
    }

    public final MutableStateFlow<Integer> getAgentDisplayId() {
        return this.agentDisplayId;
    }

    public final MutableStateFlow<Boolean> getAgentAppShown() {
        return this.agentAppShown;
    }

    public final MutableStateFlow<Boolean> getWebScreenOpen() {
        return this.webScreenOpen;
    }

    public final Flow<Boolean> getPreviewOpen() {
        return this.previewOpen;
    }

    public final Function2<Context, ModelSession, ChatModel> getModelFactory() {
        return this.modelFactory;
    }

    public final void setModelFactory(Function2<? super Context, ? super ModelSession, ? extends ChatModel> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.modelFactory = function2;
    }

    public final Function2<Context, ModelSession, ChatModel> getLightModelFactory() {
        return this.lightModelFactory;
    }

    public final void setLightModelFactory(Function2<? super Context, ? super ModelSession, ? extends ChatModel> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.lightModelFactory = function2;
    }

    public final Function2<Context, ModelSession, ChatModel> getVisionModelFactory() {
        return this.visionModelFactory;
    }

    public final void setVisionModelFactory(Function2<? super Context, ? super ModelSession, ? extends ChatModel> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.visionModelFactory = function2;
    }

    public final Function2<Context, ModelSession, List<ChatModel>> getVisionFallbackFactory() {
        return this.visionFallbackFactory;
    }

    public final void setVisionFallbackFactory(Function2<? super Context, ? super ModelSession, ? extends List<? extends ChatModel>> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.visionFallbackFactory = function2;
    }

    public final Function2<Context, ModelSession, List<ChatModel>> getLightFallbackFactory() {
        return this.lightFallbackFactory;
    }

    public final void setLightFallbackFactory(Function2<? super Context, ? super ModelSession, ? extends List<? extends ChatModel>> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.lightFallbackFactory = function2;
    }

    public final Function1<Context, DecisionModel> getDecisionModelFactory() {
        return this.decisionModelFactory;
    }

    public final void setDecisionModelFactory(Function1<? super Context, ? extends DecisionModel> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.decisionModelFactory = function1;
    }

    public final DecisionModel decisionModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.modelFactory == defaultModelFactory || this.decisionModelFactory != defaultDecisionModelFactory) {
            return this.decisionModelFactory.invoke(context);
        }
        return null;
    }

    public final EvalHooks getEvalHooks() {
        return this.evalHooks;
    }

    /* JADX INFO: compiled from: TaskEnvironment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006R%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR%\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR%\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR)\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR)\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\nR\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/wangzan101/mika/task/TaskEnvironment$Companion;", "", "<init>", "()V", "defaultModelFactory", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/wangzan101/mika/core/model/ModelSession;", "Lcom/wangzan101/mika/core/model/ChatModel;", "getDefaultModelFactory", "()Lkotlin/jvm/functions/Function2;", "defaultLightModelFactory", "getDefaultLightModelFactory", "defaultVisionModelFactory", "getDefaultVisionModelFactory", "defaultVisionFallbackFactory", "", "getDefaultVisionFallbackFactory", "defaultLightFallbackFactory", "getDefaultLightFallbackFactory", "defaultDecisionModelFactory", "Lkotlin/Function1;", "Lcom/wangzan101/mika/core/model/decision/DecisionModel;", "getDefaultDecisionModelFactory", "()Lkotlin/jvm/functions/Function1;", "of", "Lcom/wangzan101/mika/task/TaskEnvironment;", "context", "app_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Function2<Context, ModelSession, ChatModel> getDefaultModelFactory() {
            return TaskEnvironment.defaultModelFactory;
        }

        public final Function2<Context, ModelSession, ChatModel> getDefaultLightModelFactory() {
            return TaskEnvironment.defaultLightModelFactory;
        }

        public final Function2<Context, ModelSession, ChatModel> getDefaultVisionModelFactory() {
            return TaskEnvironment.defaultVisionModelFactory;
        }

        public final Function2<Context, ModelSession, List<ChatModel>> getDefaultVisionFallbackFactory() {
            return TaskEnvironment.defaultVisionFallbackFactory;
        }

        public final Function2<Context, ModelSession, List<ChatModel>> getDefaultLightFallbackFactory() {
            return TaskEnvironment.defaultLightFallbackFactory;
        }

        public final Function1<Context, DecisionModel> getDefaultDecisionModelFactory() {
            return TaskEnvironment.defaultDecisionModelFactory;
        }

        public final TaskEnvironment of(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.wangzan101.mika.task.TaskEnvironment.Owner");
            return ((Owner) applicationContext).getTasks();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecisionModel defaultDecisionModelFactory$lambda$0(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return DecisionSettings.INSTANCE.get(c).createModel();
    }
}
